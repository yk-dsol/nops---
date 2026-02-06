package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.search;

import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易しきい値作成ウィザード参照BCです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/26 CW32-0494SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 * @author 2008/04/26 富永 賢士 CW32-0494SI修正
 */

public class KanniThrhldWizSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizSrchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値作成ウィザード参照BC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(KanniThrhldWizSrchBC.class);

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00121";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_GYK = "CM07002";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO2 = "CM07001";

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KanniThrhldWizSrchBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード要求BO
        KanniThrhldWizReqBO req = null;
        // 簡易しきい値ウィザード結果BO
        KanniThrhldWizResBO res = null;

        try {
            // コネクションの取得をします。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            // 電文からリクエストBOを取得
            req = (KanniThrhldWizReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new KanniThrhldWizResBO();
            // 処理結果に9（異常）をデフォルト設定する
            res.setStartUpSbt(req.getStartUpSbt());
            res.setReqSbt(req.getReqSbt());
            res.setChkSbt(req.getChkSbt());
            res.setProcResult(KanniThrhldWizResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.ERROR);

            // 要求種別より処理を振り分ける
            // 要求種別が1（初期表示）の場合
            if (req.getReqSbt() == KanniThrhldWizReqBO.REQSBT_INIT) {
                // 起動元種別が2（オペレータ初動サポート一覧画面 変更）の場合
                if (req.getStartUpSbt() == KanniThrhldWizReqBO.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE) {
                    // 簡易しきい値簡易しきい値管理ID検索処理の呼出し
                    res = kanniShikiiIdSrch(conn, req);
                // 起動元種別が3（定間隔計測表示画面 新規追加）の場合
                } else if (req.getStartUpSbt() == KanniThrhldWizReqBO.STARTUPSBT_REGINTMEASDISP_ADD) {
                    // 簡易しきい値監視装置ID検索処理の呼出し
                    res = sotiIdSrch(conn, req);
                }
            // 要求種別が4（現用チェック）の場合
            } else if  (req.getReqSbt() == KanniThrhldWizReqBO.REQSBT_GENYOCHK) {
                // チェック種別が1（計測）の場合のみ、簡易しきい値現用チェック処理の呼出し
                if (req.getChkSbt() == KanniThrhldWizReqBO.CHKSBT_KEISOKU) {
                    res = genyouChk(conn, req);
                }
            // 要求種別が2（重複チェック）の場合
            } else if (req.getReqSbt() == KanniThrhldWizReqBO.REQSBT_REPEATCHK) {
                //簡易しきい値ウィザード重複チェック処理の呼出し
                res = repeatChk(conn, req);
            }

        } catch (SQLException sqle) {
            // 競合発生の場合
            if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // 応答電文
                res.setDialogMessageId(LOCK_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
            } else {
                // 応答電文
                res.setDialogMessageId(SQL_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR,
                        new String[] {String.valueOf(sqle.getErrorCode())}));
            }
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] 簡易しきい値簡易しきい値管理ID検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected KanniThrhldWizResBO kanniShikiiIdSrch(DBConnection conn, KanniThrhldWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        KanniThrhldWizResBO res = new KanniThrhldWizResBO(req);
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // メソッドの返却値格納領域
        List resultKanni = null;
        List resultKeisoku = null;
        // 簡易しきい値情報の取得
        dao = new KanniThrhldWizKanniShikiiIdSrchDAO(req.getUserId());
        resultKanni = (List) dao.select(conn, req);

        // 取得が出来なかった場合、メッセージを出力して、処理終了
        if (resultKanni.size() <= 0) {
            // 応答電文
            res.setDialogMessageId(SEARCH_RESULT_ZERO);
            res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO));
            res.setProcResult(KanniThrhldWizResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }
        // 検索結果が正常の場合
        KanniThrhldWizResBO daoRes = (KanniThrhldWizResBO) resultKanni.get(0);
        // 結果情報(KanniThrhldEnBOの情報)の格納
        res.setResultEnData(daoRes.getResultEnData());
        // 監視装置・監視装置名称（共通）+（個別）の格納
        res.setSotNm(daoRes.getSotNm());
        // 監視装置・号器の格納
        res.setGoki(daoRes.getGoki());
        // 県域支店・県域支店名称の格納
        res.setEigyoNm(daoRes.getEigyoNm());
        // サービスセンタ・サービスセンタ名称の格納
        res.setScNm(daoRes.getScNm());
        // ビル・ビル名称の格納
        res.setBillNm(daoRes.getBillNm());
        // CW32-0494 SI追加開始
        // ビル・ビルランク名称の格納
        res.setBlrankNm(daoRes.getBlrankNm());
        // CW32-0494 SI追加終了
        // 設置フロア・設置フロア名称の格納
        res.setFloorNm(daoRes.getFloorNm());
        // 計測内容・計測内容名称の格納
        res.setKeisokuNm(daoRes.getKeisokuNm());

        // 要求BOの計測内容CDに、取得結果の監視装置ID・計測内容CDを設定する
        req.getKeyEnData().setSotiId(daoRes.getResultEnData().getSotiId());
        req.getKeyEnData().setKeisokuCd(daoRes.getResultEnData().getKeisokuCd());

        // 計測単位の取得
        dao = new KanniThrhldWizGetKeisokuTaniDAO(req.getUserId());
        resultKeisoku = (List) dao.select(conn, req);

        // 取得が出来なかった場合、極性、計測単位名称に半角スペースを設定する
        if (resultKeisoku.size() <= 0) {
            // 極性の設定
            res.setKyokuseiNm(PaddingCharConstants.PADDING_CHAR);
            // 計測単位名称の設定
            res.setKeisokutaniNm(PaddingCharConstants.PADDING_CHAR);
        // 取得できた場合、取得結果から極性、計測単位名称を設定する
        } else {
            KanniThrhldWizResBO daoRes2 = (KanniThrhldWizResBO) resultKeisoku.get(0);

            // 返却リストの極性が"0"の場合、極性に半角スペースを設定
            if (daoRes2.getKyokuseiNm().equals(KyokuseiConstants.PLUS)) {
                res.setKyokuseiNm(PaddingCharConstants.PADDING_CHAR);
            // 返却リストの極性が"1"の場合、極性に"-"を設定
            } else if (daoRes2.getKyokuseiNm().equals(KyokuseiConstants.MINUS)) {
                res.setKyokuseiNm(PaddingCharConstants.SINGLE_HYPHEN);
            // 返却リストの極性がNULLの場合、極性に半角スペースを設定
            } else {
                res.setKyokuseiNm(PaddingCharConstants.PADDING_CHAR);
            }

            // 返却リストの計測端子種別CDが2の場合、計測単位名称に"分"を設定
            if (daoRes2.getKeisokutansisbtCd() == KeisokuTansiSbtCdConstants.TIME) {
                res.setKeisokutaniNm("分");
            // 簡易しきい値情報DAOにて計測内容名称が取得出来ている場合、計測単位名称を設定
            } else if (daoRes.getKeisokuNm() != null) {
                res.setKeisokutaniNm(daoRes2.getKeisokutaniNm());
            // 簡易しきい値情報DAOにて計測内容名称が取得出来ていない場合、計測単位名称に半角スペースを設定
            } else {
                res.setKeisokutaniNm(PaddingCharConstants.PADDING_CHAR);
            }
        }

        //検索結果-正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] 簡易しきい値監視装置ID検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected KanniThrhldWizResBO sotiIdSrch(DBConnection conn, KanniThrhldWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        KanniThrhldWizResBO res = new KanniThrhldWizResBO(req);
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        dao = new KanniThrhldWizSotiIdSrchDAO(req.getUserId());
        result = (List) dao.select(conn, req);
        // 取得が出来なかった場合、メッセージを出力して、処理終了
        if (result.size() <= 0) {
            // 応答電文
            res.setDialogMessageId(SEARCH_RESULT_ZERO2);
            res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO2));
            res.setProcResult(KanniThrhldWizResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }
        // 検索結果が正常の場合
        KanniThrhldWizResBO daoRes = (KanniThrhldWizResBO) result.get(0);

        // 業拡用組織フラグが0以外（業拡対象）の場合、エラー
        if (daoRes.getGykFlg() != 0) {
            // 応答電文
            res.setDialogMessageId(SEARCH_RESULT_GYK);
            res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_GYK));
            res.setProcResult(KanniThrhldWizResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // 結果情報(KanniThrhldEnBOの情報)の格納
        res.setResultEnData(daoRes.getResultEnData());
        // 監視装置・監視装置名称（共通）+（個別）の格納
        res.setSotNm(daoRes.getSotNm());
        // 監視装置・号器の格納
        res.setGoki(daoRes.getGoki());
        // 県域支店・県域支店名称の格納
        res.setEigyoNm(daoRes.getEigyoNm());
        // サービスセンタ・サービスセンタ名称の格納
        res.setScNm(daoRes.getScNm());
        // ビル・ビル名称の格納
        res.setBillNm(daoRes.getBillNm());
        // 設置フロア・設置フロア名称の格納
        res.setFloorNm(daoRes.getFloorNm());

        //検索結果-正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] 簡易しきい値計測現用チェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected KanniThrhldWizResBO genyouChk(DBConnection conn, KanniThrhldWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        KanniThrhldWizResBO res = new KanniThrhldWizResBO(req);
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        dao = new KanniThrhldWizGenyouChkKeisokuDAO(req.getUserId());
        result = (List) dao.select(conn, req);
        // レコードが取得出来ない場合
        if (result.size() <= 0) {
            // 処理結果に2（現用チェックエラー）を設定する
            res.setProcResult(KanniThrhldWizResBO.PROC_RESULT_GENYOCHKERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        //検索結果-正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] 簡易しきい値ウィザード重複チェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected KanniThrhldWizResBO repeatChk(DBConnection conn, KanniThrhldWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        KanniThrhldWizResBO res = new KanniThrhldWizResBO(req);
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        dao = new KanniThrhldWizRepeatChkDAO(req.getUserId());
        result = (List) dao.select(conn, req);
        // レコードが取得出来た場合（同一レコード有り）
        if (result.size() > 0) {
            // 処理結果に1（重複チェックエラー）を設定する
            res.setProcResult(KanniThrhldWizResBO.PROCRESULT_REPEATCHKERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        //検索結果-正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: KanniThrhldWizSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
