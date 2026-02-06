package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.search;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.common.TaiouNoticeInfoWizComUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応分類・アラーム作成初期表示BCです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 鄭 宰奉 初版
 */
public class TaiouNoticeInfoWizSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizSrchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "OpefstactsptListUpdSysalmEntryBC";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応分類・アラーム作成初期表示BC";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO_SEARCH = "CZ00121";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CM06001";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO_ALRAM = "CM06002";

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    /**
     * 該当データなしメッセージ ID です。
     */
    private static final String EXIST_ERROR = "CZ00121";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(TaiouNoticeInfoWizSrchBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TaiouNoticeInfoWizSrchBC(BusinessComponentContext context) {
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

        // リクエストBO
        TaiouNoticeInfoWizReqBO req = null;
        // レスポンスBO
        TaiouNoticeInfoWizResBO res = null;

        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            //電文からリクエストBOを取得
            req = (TaiouNoticeInfoWizReqBO) context
            .get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new TaiouNoticeInfoWizResBO(req);

            // 処理結果に9（異常）をデフォルト設定する
            res.setReqSbt(req.getReqSbt());
            res.setChkSbt(req.getChkSbt());
            res.setStartUpSbt(req.getStartUpSbt());
            res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.ERROR);

            // 要求種別でBC振分
            switch (req.getReqSbt()) {
            // 対応分類・アラーム作成の初期表示の場合
            case TaiouNoticeInfoWizReqBO.REQSBT_INIT:
                // 起動元種別で振分ける
                if (req.getStartUpSbt() == TaiouNoticeInfoWizReqBO.STARTUPSBT_TAIOUBUNRUI_ADD
                        || req.getStartUpSbt() == TaiouNoticeInfoWizReqBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
                    // 起動元種別が1または2の場合、対応分類初期表示処理へ
                    res = taiouInit(conn, req);
                } else {
                    // 起動元種別が3または4の場合、アラーム初期表示処理へ
                    res = sysalmInit(conn, req);
                }
            break;
            // 対応分類・アラーム作成の現用チェックの場合
            case TaiouNoticeInfoWizReqBO.REQSBT_GENYOCHK:
                // 要求種別により処理を振り分ける
                switch (req.getChkSbt()) {
                case TaiouNoticeInfoWizReqBO.CHKSBT_BILL:
                    // チェック種別が２（ビルの場合）、対応分類・アラーム作成ビル現用チェック処理
                    res = genyouChkBill(conn, req);
                    break;
                case TaiouNoticeInfoWizReqBO.CHKSBT_SOTI:
                    // チェック種別が３（装置の場合）、対応分類・アラーム作成装置現用チェック処理
                    res = genyouChkSoti(conn, req);
                    break;
                case TaiouNoticeInfoWizReqBO.CHKSBT_KEIHOU:
                    // チェック種別が４（警報の場合）、対応分類・アラーム作成警報現用チェック処理
                    res = genyouChkKeiho(conn, req);
                break;
                default:
                    break;
                }
            break;
            // 対応分類・アラーム条件の重複チェックの場合
            case TaiouNoticeInfoWizReqBO.REQSBT_REPEATCHK:
                // ウィザード条件設定の項目に未設定値（ALL9）を設定
                TaiouNoticeInfoWizComUtil.setNodataWizCond(req);

                // 起動元種別で振分
                if (req.getStartUpSbt() == TaiouNoticeInfoWizReqBO.STARTUPSBT_TAIOUBUNRUI_ADD
                        || req.getStartUpSbt() == TaiouNoticeInfoWizReqBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
                    // 起動元種別が１または２の場合、対応分類条件重複チェック処理を行う
                    res = repeatChkTaiou(conn, req);
                } else {
                    // 起動元種別が３または４の場合、アラーム条件重複チェック処理を行う
                    res = repeatChkSysalm(conn, req);
                }
                break;
            default:
                break;
            }

        } catch (SQLException sqle) {
            // 競合発生の場合
            if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // エラー電文
                res.setDialogMessageId(LOCK_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
            } else {
                // エラー電文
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
     * <p>[概 要] 対応分類初期表示処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO taiouInit(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 対応分類・アラーム作成ウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // 対応分類CDのチェック
        // SimpleSQLの実行
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        WhereClause whereClause = new WhereClause();

        //ヒント句の設定
        hintClauseSel.setAccessPath("INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PGNAME));

        //SELECT句の設定
        selClause.column(" A_TAIOUBUNRUI_CD");
        selClause.column(" A_TAIOUBUNRUI_NM");
        // WHERE句の設定（対応分類CD）
        whereClause.longColumn("A_TAIOUBUNRUI_CD").equal(req.getKeyData().getTaioubunruiCdAlmId());

        //検索を開始
        Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOUBUNRUI_MEI",
                selClause, whereClause, hintClauseSel).iterator();

        List resultList = new ArrayList();
        HashMap itReslt = new HashMap();

        while (it.hasNext()) {
            itReslt = (HashMap)it.next();
            resultList.add(itReslt.get("A_TAIOUBUNRUI_CD"));  // 対応分類CD
            resultList.add(itReslt.get("A_TAIOUBUNRUI_NM"));  // 対応分類名称
        }
        if (resultList.size() <= 0) {
            // エラー電文(CM06001)
            res.setDialogMessageId(SEARCH_RESULT_ZERO);
            res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO));
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // 対応分類名称をレスポンスBOに設定
        res.setTaioubunruiAlmNm(resultList.get(1).toString());

        // 対応分類（変更）の場合
        if (req.getStartUpSbt() == TaiouNoticeInfoWizReqBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
            // 対応分類初期表示変更検索DAO
            dao = new TaiouNoticeInfoWizTaiouInitChgDAO(req.getUserId());
            // SQL実行及び、参照結果の取得
            result = (List) dao.select(conn, req);
            // 取得が出来なかった場合、メッセージの設定を行い、終了する
            if (result.size() <= 0) {
                // エラー電文(CZ00121)
                res.setDialogMessageId(SEARCH_RESULT_ZERO_SEARCH);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO_SEARCH));
                res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR_JOKEN);
                res.setProcessResult(ProcessResultConstants.NORMAL);
                return res;
            }
            // 検索結果が正常の場合
            for (int i = 0; i < result.size(); i++) {
                // リストからBO取得
                TaiouNoticeInfoWizResBO daoRes = (TaiouNoticeInfoWizResBO) result.get(i);
                // 対応分類名称
                res.setTaioubunruiAlmNm(daoRes.getTaioubunruiAlmNm());
                // 結果情報
                res.setResEnData(daoRes.getResEnData());
                // 資産管理会社・ビル資産管理会社名称
                res.setSisnkaiBillNm(daoRes.getSisnkaiBillNm());
                // 資産管理会社・装置資産管理会社名称
                res.setSisnkaiSotNm(daoRes.getSisnkaiSotNm());
                // 警報内容リスト
                res.setSetupKeihouList(daoRes.getSetupKeihouList());
            }
        }

        // 結果正常
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
        res.setProcessResult(ProcessResultConstants.NORMAL);

        return res;
    }

    /**
     * <p>[概 要] アラーム初期表示処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO sysalmInit(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // アラームIDのチェック
        // SimpleSQLの実行
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        WhereClause whereClause = new WhereClause();

        //ヒント句の設定
        hintClauseSel.setAccessPath("INDEX(E_SYALM E_SYALM_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PGNAME));

        //SELECT句の設定
        selClause.column(" A_ALM_ID");          // アラームID
        selClause.column(" A_ALM_TUCHI_TIME");  // 通知開始時間
        selClause.column(" A_TUCHI_INTV");      // 繰り返し通知間隔
        selClause.column(" A_TUCHI_KAIJO");     // 通知解除条件
        selClause.column(" A_ALM_NM");          // アラーム名称

        // WHERE句の設定（アラームID（電文中の対応分類CD））
        whereClause.longColumn("A_ALM_ID").equal(req.getKeyData().getTaioubunruiCdAlmId());
        //検索を開始
        Iterator it = SimpleSQLExecuter.select(conn, "E_SYALM",
                selClause, whereClause, hintClauseSel).iterator();

        List resultList = new ArrayList();
        HashMap itReslt = new HashMap();

        while (it.hasNext()) {
            itReslt = (HashMap)it.next();
            resultList.add(itReslt.get("A_ALM_ID"));          // アラームID
            resultList.add(itReslt.get("A_ALM_TUCHI_TIME"));  // 通知開始時間
            resultList.add(itReslt.get("A_TUCHI_INTV"));      // 繰り返し通知間隔
            resultList.add(itReslt.get("A_TUCHI_KAIJO"));     // 通知解除条件
            resultList.add(itReslt.get("A_ALM_NM"));          // アラーム名称
        }

        if (resultList.size() <= 0) {
            // エラー電文(CM06002)
            res.setDialogMessageId(SEARCH_RESULT_ZERO_ALRAM);
            res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO_ALRAM));
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // アラーム名称をレスポンスBOに設定
        res.setTaioubunruiAlmNm(resultList.get(4).toString());

        // アラーム（変更）の場合
        if (req.getStartUpSbt() == TaiouNoticeInfoWizReqBO.STARTUPSBT_SYSALM_CHANGE) {
            dao = new TaiouNoticeInfoWizNoticeInitChgDAO(req.getUserId());
            // SQL実行及び、参照結果の取得
            result = (List) dao.select(conn, req);
            // 取得が出来なかった場合、メッセージの設定を行い、終了する
            if (result.size() <= 0) {
                // エラー電文(CZ00121)
                res.setDialogMessageId(SEARCH_RESULT_ZERO_SEARCH);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO_SEARCH));
                res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR_JOKEN);
                res.setProcessResult(ProcessResultConstants.NORMAL);
                return res;
            }
            // 検索結果が正常の場合
            for (int i = 0; i < result.size(); i++) {
                // リストからBO取得
                TaiouNoticeInfoWizResBO daoRes = (TaiouNoticeInfoWizResBO) result.get(i);
                // 結果情報
                res.setResEnData(daoRes.getResEnData());
                // アラーム名称
                res.setTaioubunruiAlmNm(daoRes.getTaioubunruiAlmNm());
                // 資産管理会社・ビル資産管理会社名称
                res.setSisnkaiBillNm(daoRes.getSisnkaiBillNm());
                // 資産管理会社・装置資産管理会社名称
                res.setSisnkaiSotNm(daoRes.getSisnkaiSotNm());
                // 警報内容リスト
                res.setSetupKeihouList(daoRes.getSetupKeihouList());
            }
        }

        // 結果正常
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
        res.setProcessResult(ProcessResultConstants.NORMAL);

        return res;
    }

    /**
     * <p>[概 要] 対応分類・アラーム作成のビル現用チェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO genyouChkBill(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // ビル現用チェック・ビル情報DAO
        dao = new TaiouNoticeInfoWizGenyouChkBillDAO(req.getUserId());
        result = (List) dao.select(conn, req);
        // 取得結果が0件の場合、現用フラグを0に設定し、現用チェックエラーで終了
        if (result.size() <= 0) {
            // エラー電文
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            // 削除済みエラー
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            return res;
        }
        // 検索結果が正常の場合、取得項目を設定する
        TaiouNoticeInfoWizResBO daoResBill = (TaiouNoticeInfoWizResBO) result.get(0);
        // 結果BO・ビルID
        res.setBillId(daoResBill.getBillId());
        // 結果BO・ビル名称
        res.setBillNm(daoResBill.getBillNm());
        // 結果BO・現用フラグ
        res.setGenyouFlg(daoResBill.getGenyouFlg());
        // 結果BO・ビルランク名称
        res.setBlrankNm(daoResBill.getBlrankNm());
        // 要求BO・県域支店CD
        req.setEigyoCd(daoResBill.getEigyoCd());
        // 要求BO・サービスセンタCD
        req.setScCd(daoResBill.getScCd());

        // ビル現用チェック・県域名称情報DAO
        dao = new TaiouNoticeInfoWizGenyouChkBillEigyoDAO(req.getUserId());
        result = null;
        result = (List) dao.select(conn, req);
        // 取得結果が0件の場合、現用フラグを0に設定し、現用チェックエラーで終了
        if (result.size() <= 0) {
            // エラー電文
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            // 削除済みエラー
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            return res;
        }
        // 検索結果が正常の場合、取得項目を設定する
        TaiouNoticeInfoWizResBO daoResEigyo = (TaiouNoticeInfoWizResBO) result.get(0);
        // 結果BO・県域支店CD
        res.setEigyoCd(daoResEigyo.getEigyoCd());
        // 結果BO・県域支店名称
        res.setEigyoNm(daoResEigyo.getEigyoNm());

        // ビル現用チェック・サービスセンタ名称情報DAO
        dao = new TaiouNoticeInfoWizGenyouChkBillScDAO(req.getUserId());
        result = null;
        result = (List) dao.select(conn, req);
        // 取得結果が0件の場合、現用フラグを0に設定し、現用チェックエラーで終了
        if (result.size() <= 0) {
            // エラー電文
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            // 削除済みエラー
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            return res;
        }
        // 検索結果が正常の場合、取得項目を設定する
        TaiouNoticeInfoWizResBO daoResSc = (TaiouNoticeInfoWizResBO) result.get(0);
        // 結果BO・サービスセンタCD
        res.setScCd(daoResSc.getScCd());
        // 結果BO・サービスセンタ名称
        res.setScNm(daoResSc.getScNm());

        // 現用フラグチェック（フラグが1以外の場合、処理結果に2（現用チェックエラー）を設定）
        if (res.getGenyouFlg() != GenyouFlgConstants.FLAG_ON) {
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR);
        // 現用フラグチェック（フラグが1の場合、処理結果に0（正常）を設定）
        } else {
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
        }
        return res;
    }

    /**
     * <p>[概 要] 対応分類・アラーム作成の装置現用チェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO genyouChkSoti(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        TaiouNoticeInfoWizResBO daoRes = null;
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;
        // 処理飛ばし用フラグ
        boolean skipFlg = false;

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        if (!skipFlg) {
            // 装置現用チェック・監視装置情報DAO
            req.setSotiCd(1);
            dao = new TaiouNoticeInfoWizGenyouChkSotiDAO(req.getUserId());
            result = (List) dao.select(conn, req);
            // レコードが存在する場合の処理（レコードが存在しない場合は、次DAOへ）
            if (result.size() > 0) {
                // 検索結果が正常の場合
                daoRes = (TaiouNoticeInfoWizResBO) result.get(0);
                // 処理飛ばし用フラグをtrueにする
                skipFlg = true;
                // 現用フラグが1、且つ、業拡用組織フラグが1以外の場合、処理結果に正常を設定し、処理終了
                if (daoRes.getGenyouFlg() == GenyouFlgConstants.FLAG_ON
                        && daoRes.getGykFlg() != GykFlgConstants.FLAG_ON) {
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
                    // その他の場合、現用チェックエラーを設定し、処理終了
                } else {
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR);
                }
            }
        }

        if (!skipFlg) {
            // 装置現用チェック・センタ接続装置情報DAO
            req.setSotiCd(2);
            dao = new TaiouNoticeInfoWizGenyouChkSotiDAO(req.getUserId());
            result = (List) dao.select(conn, req);
            // レコードが存在する場合の処理（レコードが存在しない場合は、次DAOへ）
            if (result.size() > 0) {
                // 検索結果が正常の場合
                daoRes = (TaiouNoticeInfoWizResBO) result.get(0);
                // 処理飛ばし用フラグをtrueにする
                skipFlg = true;
                // 現用フラグが1、且つ、業拡用組織フラグが1以外の場合、処理結果に正常を設定し、処理継続
                if (daoRes.getGenyouFlg() == GenyouFlgConstants.FLAG_ON
                        && daoRes.getGykFlg() != GykFlgConstants.FLAG_ON) {
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
                    // その他の場合、現用チェックエラーを設定し、処理終了
                } else {
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR);
                }
            }
        }

        if (!skipFlg) {
            // 装置現用チェック・情報転送装置情報DAO
            req.setSotiCd(3);
            dao = new TaiouNoticeInfoWizGenyouChkSotiDAO(req.getUserId());
            result = (List) dao.select(conn, req);
            // レコードが存在する場合の処理（レコードが存在しない場合は、次DAOへ）
            if (result.size() > 0) {
                // 検索結果が正常の場合
                daoRes = (TaiouNoticeInfoWizResBO) result.get(0);
                // 処理飛ばし用フラグをtrueにする
                skipFlg = true;
                // 現用フラグが1、且つ、業拡用組織フラグが1以外の場合、処理結果に正常を設定し、処理継続
                if (daoRes.getGenyouFlg() == GenyouFlgConstants.FLAG_ON
                        && daoRes.getGykFlg() != GykFlgConstants.FLAG_ON) {
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
                    // その他の場合、現用チェックエラーを設定し、処理終了
                } else {
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR);
                }
            }
        }

        if (!skipFlg) {
            // 装置現用チェック・情報転送装置ユニット情報DAO
            req.setSotiCd(4);
            dao = new TaiouNoticeInfoWizGenyouChkSotiDAO(req.getUserId());
            result = (List) dao.select(conn, req);
            // レコードが存在する場合の処理（レコードが存在しない場合は、次DAOへ）
            if (result.size() > 0) {
                // 検索結果が正常の場合
                daoRes = (TaiouNoticeInfoWizResBO) result.get(0);
                // 処理飛ばし用フラグをtrueにする
                skipFlg = true;
                // 現用フラグが1、且つ、業拡用組織フラグが1以外の場合、処理結果に正常を設定し、処理継続
                if (daoRes.getGenyouFlg() == GenyouFlgConstants.FLAG_ON
                        && daoRes.getGykFlg() != GykFlgConstants.FLAG_ON) {
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
                    // その他の場合、現用チェックエラーを設定し、処理終了
                } else {
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR);
                }
            }
        }
        // 検索結果が全滅した場合、現用チェックエラーとする
        if (!skipFlg) {
            // エラー電文
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            // 削除済みエラー
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
        } else {
            // 処理が正常な場合、DAOにて取得した先頭レコードを結果BOに設定する
            if (res.getProcResult() == TaiouNoticeInfoWizResBO.PROCRESULT_OK
                    || res.getProcResult() == TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR) {
                // 結果情報
                res.setResEnData(daoRes.getResEnData());
                // 現用フラグ
                res.setGenyouFlg(daoRes.getGenyouFlg());
                // 業拡用組織フラグ
                res.setGykFlg(daoRes.getGykFlg());
                // 設置フロアCD
                res.setFloorCd(daoRes.getFloorCd());
                // 設置フロア名称
                res.setFloorNm(daoRes.getFloorNm());
                // 号器
                res.setGoki(daoRes.getGoki());
                // 監視装置名称(共有 + 個別) ※DAOにて編集済
                res.setSotNm(daoRes.getSotNm());
            }
        }
        return res;
    }

    /**
     * <p>[概 要] 対応分類・アラーム作成警報現用チェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO genyouChkKeiho(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        List result = null;
        // 警報リスト
        List keihouList = new ArrayList();

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // 設定警報内容数分繰り返す
        for (int i = 0; i < req.getSetupKeihouList().size(); i++) {
            // 設定警報内容一覧リスト
            OpeFstActSptComKeihouNaiyoListBO keihouBO
                       = (OpeFstActSptComKeihouNaiyoListBO) req.getSetupKeihouList().get(i);

            // 警報情報を設定する
            // 警報種別CD
            req.getKeyData().setKeihousbtCdw(keihouBO.getKeihousbtCd());
            // 警報内容CD
            req.getKeyData().setKeihouCdw(keihouBO.getKeihouCd());
            // 警報識別CD
            req.getKeyData().setKeihoSibtCdw(keihouBO.getKeihouSibtCd());
            // 警報識別詳細CD
            req.getKeyData().setKeihoSistCdw(keihouBO.getKeihouSistCd());

            // 条件区分によって処理を振り分ける
            // 条件区分がビル別（1）の場合
            if (req.getKeyData().getJokenKbn() == 1) {
                // 警報現用チェックビルのDAOを呼び出す
                result = callBillDao(conn, req, keihouBO);
            // 条件区分が装置別（2）の場合
            } else if (req.getKeyData().getJokenKbn() == 2) {
                // 警報現用チェック装置DAOを呼び出す
                result = callSotiDao(conn, req, keihouBO);
            } else {
                // 正常で返す
                res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
                res.setProcessResult(ProcessResultConstants.NORMAL);
                break;
            }

            // レコードが見つかった場合、現用フラグをtrue、見つからなかったらfalseに設定
            if (result.size() > 0) {
                keihouBO.setGenyoFlg(true);
            } else {
                keihouBO.setGenyoFlg(false);
            }

            // 結果BOに警報情報を設定する
            keihouList.add(keihouBO);
            res.setSetupKeihouList(keihouList);

            // 処理結果設定
            // レコードが見つかった場合、正常を設定
            if (keihouBO.getGenyoFlg()) {
                // すでに、現用チェックエラーが設定されている場合は、設定しない
                if (res.getProcResult() != TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR) {
                    res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                }
            // レコードが見つかったら、現用チェックエラーを設定
            } else {
                res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR);
                res.setProcessResult(ProcessResultConstants.NORMAL);
            }

        // ループ終端
        }

        return res;
    }

    /**
     * <p>[概 要] 警報現用チェックビルのDAOを呼び出す処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @param keihouBO 設定警報内容一覧リスト
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List callBillDao
                    (DBConnection conn, TaiouNoticeInfoWizReqBO req, OpeFstActSptComKeihouNaiyoListBO keihouBO)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;

        // 警報識別CDが1（地気変化通知）の場合
        if (keihouBO.getKeihouSibtCd() == 1) {
            // 警報現用チェック・地気変化通知DAO
            req.setKeihoCd(1);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報識別CDが3（時間しきい値警報）、警報識別詳細CDが5（時間しきい値1）の場合
        } else if (keihouBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && keihouBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID1) {
            // 警報現用チェック・時間しきい値1DAO
            req.setKeihoCd(2);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報識別CDが3（時間しきい値警報）、警報識別詳細CDが6（時間しきい値2）の場合
        } else if (keihouBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && keihouBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID2) {
            // 警報現用チェック・時間しきい値2DAO
            req.setKeihoCd(3);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報識別CDが2（計測しきい値警報）、警報識別詳細CDが1（監視上限）の場合
        } else if (keihouBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && keihouBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MAX) {
            // 警報現用チェック・監視上限DAO
            req.setKeihoCd(4);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報識別CDが2（計測しきい値警報）、警報識別詳細CDが2（監視下限）の場合
        } else if (keihouBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && keihouBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MIN) {
            // 警報現用チェック・監視下限DAO
            req.setKeihoCd(5);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報識別CDが4（マクロ警報）の場合
        } else if (keihouBO.getKeihouSibtCd() == KeihoSibtCdConstants.MACRO) {
            // 警報現用チェック・マクロ警報DAO
            req.setKeihoCd(6);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報内容CDが999999の場合（警報種別のみを指定されている場合）
        } else if (keihouBO.getKeihouCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            // 1回しか回りません
            while (true) {
                req.setKeihoCd(1);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                req.setKeihoCd(2);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                req.setKeihoCd(3);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                req.setKeihoCd(4);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                req.setKeihoCd(5);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                req.setKeihoCd(6);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoBillDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                break;
            }
        }

        return result;
    }

    /**
     * <p>[概 要] 警報現用チェック装置のDAOを呼び出す処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @param keihouBO 設定警報内容一覧リスト
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List callSotiDao
                  (DBConnection conn, TaiouNoticeInfoWizReqBO req, OpeFstActSptComKeihouNaiyoListBO keihouBO)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;

        // 警報識別CDが1（地気変化通知）の場合
        if (keihouBO.getKeihouSibtCd() == 1) {
            // 警報現用チェック・地気変化通知DAO
            req.setKeihoCd(1);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報識別CDが3（時間しきい値警報）、警報識別詳細CDが5（時間しきい値1）の場合
        } else if (keihouBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && keihouBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID1) {
            // 警報現用チェック・時間しきい値1DAO
            req.setKeihoCd(2);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報識別CDが3（時間しきい値警報）、警報識別詳細CDが6（時間しきい値2）の場合
        } else if (keihouBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && keihouBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID2) {
            // 警報現用チェック・時間しきい値2DAO
            req.setKeihoCd(3);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報識別CDが2（計測しきい値警報）、警報識別詳細CDが1（監視上限）の場合
        } else if (keihouBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && keihouBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MAX) {
            // 警報現用チェック・監視上限DAO
            req.setKeihoCd(4);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報識別CDが2（計測しきい値警報）、警報識別詳細CDが2（監視下限）の場合
        } else if (keihouBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && keihouBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MIN) {
            // 警報現用チェック・監視下限DAO
            req.setKeihoCd(5);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報識別CDが4（マクロ警報）の場合
        } else if (keihouBO.getKeihouSibtCd() == KeihoSibtCdConstants.MACRO) {
            // 警報現用チェック・マクロ警報DAO
            req.setKeihoCd(6);
            dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
            result = (List) dao.select(conn, req);
        // 警報内容CDが999999の場合（警報種別のみを指定されている場合）
        } else if (keihouBO.getKeihouCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            // 1回しか回りません
            while (true) {
                req.setKeihoCd(1);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                req.setKeihoCd(2);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                req.setKeihoCd(3);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                req.setKeihoCd(4);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                req.setKeihoCd(5);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                req.setKeihoCd(6);
                dao = new TaiouNoticeInfoWizGenyouChkKeihoSotiDAO(req.getUserId());
                result = (List) dao.select(conn, req);
                if (result.size() > 0) {
                    break;
                }
                break;
            }
        }
        return result;
    }

    /**
     * <p>[概 要] 対応分類条件重複チェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO repeatChkTaiou(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // SimpleSQLの実行
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        WhereClause whereClause = new WhereClause();

        //ヒント句の設定
        hintClauseSel.setAccessPath("INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PGNAME));

        //SELECT句の設定
        selClause.column(" A_TAIOUBUNRUI_NM");
        // WHERE句の設定（対応分類CD）
        whereClause.longColumn("A_TAIOUBUNRUI_CD").equal(req.getKeyData().getTaioubunruiCdAlmId());
        //検索を開始
        Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOUBUNRUI_MEI",
                                 selClause, whereClause, hintClauseSel).iterator();
        List resultList = new ArrayList();
        while (it.hasNext()) {
            resultList.add(((HashMap)it.next()).get("A_TAIOUBUNRUI_NM"));
        }

        // 取得レコードが存在しない場合、処理を終了する
        if (resultList.size() <= 0) {
            // エラー電文
            res.setDialogMessageId(SEARCH_RESULT_ZERO);
            res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO));
            // 削除済みエラー
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            return res;
        }

        // 設定警報内容数分、繰返す
        for (int i = 0; i < req.getSetupKeihouList().size(); i++) {
            OpeFstActSptComKeihouNaiyoListBO keihouBO = (OpeFstActSptComKeihouNaiyoListBO) req
            .getSetupKeihouList().get(i);

            // SimpleSQL実行
            SelectClause selClauseKeihou = new SelectClause();
            HintClause hintClauseKeihou = new HintClause();
            WhereClause whereClauseKeihou = new WhereClause();

            //ヒント句の設定
            hintClauseSel.setAccessPath("INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_P");
            hintClauseSel.setComment(DBUtil.createSelHintComment(PGNAME));

            //SELECT句の設定（対応分類条件管理ID）
            selClauseKeihou.column("A_TAIOUBUNRUI_REC_ID");

            // WHERE句の設定（ビル資産管理会社CD（ウィザード条件設定））
            whereClauseKeihou.intColumn("A_SISNKAI_BILL_CDW").equal(req.getKeyData().getSisnkaiBillCdw());
            // WHERE句の設定（装置資産管理会社CD（ウィザード条件設定））
            whereClauseKeihou.intColumn("A_SISNKAI_SOT_CDW").equal(req.getKeyData().getSisnkaiSotCdw());
            // WHERE句の設定（装置群CD（ウィザード条件設定））
            whereClauseKeihou.intColumn("A_SOTIGN_CDW").equal(req.getKeyData().getSotignCdw());
            // WHERE句の設定（装置種別群CD（ウィザード条件設定））
            whereClauseKeihou.intColumn("A_SOTISBT_CDW").equal(req.getKeyData().getSotisbtCdw());
            // WHERE句の設定（ビルID（ウィザード条件設定））
            whereClauseKeihou.stringColumn("A_BILL_IDW").equal(req.getKeyData().getBillIdw());
            // WHERE句の設定（監視装置ID（ウィザード条件設定））
            whereClauseKeihou.stringColumn("A_SOTI_IDW").equal(req.getKeyData().getSotiIdw());
            // WHERE句の設定（警報種別CD（ウィザード条件設定））
            whereClauseKeihou.intColumn("A_KEIHOUSBT_CDW").equal(keihouBO.getKeihousbtCd());
            // WHERE句の設定（警報内容CD（ウィザード条件設定））
            whereClauseKeihou.intColumn("A_KEIHOU_CDW").equal(keihouBO.getKeihouCd());
            // WHERE句の設定（警報識別CD（ウィザード条件設定））
            whereClauseKeihou.intColumn("A_KEIHO_SIBT_CDW").equal(keihouBO.getKeihouSibtCd());
            // WHERE句の設定（警報識別詳細CD（ウィザード条件設定））
            whereClauseKeihou.intColumn("A_KEIHO_SIST_CDW").equal(keihouBO.getKeihouSistCd());
            // 電文中の対応分類設定条件IDがnullでない場合
            if (req.getKeyData().getJokenId() != NullValueConstants.LONG_NULL) {
                whereClauseKeihou.longColumn("A_TAIOUBUNRUI_JOKEN_ID").notEqual(req.getKeyData().getJokenId());
            }

            //検索を開始(対応分類条件En)
            Iterator itKeihou = SimpleSQLExecuter.select(conn, "E_TAIOUBUNRUI_SET_JO",
                    selClauseKeihou, whereClauseKeihou, hintClauseKeihou).iterator();
            resultList = new ArrayList();
            while (itKeihou.hasNext()) {
                resultList.add(((HashMap)itKeihou.next()).get("A_TAIOUBUNRUI_REC_ID"));
            }

            // 取得レコードが存在しない場合、次のデータをセットして処理を継続する
            if (resultList.size() <= 0) {
                continue;

                // 取得レコードが存在する場合、処理を終了する
            } else {
                // 重複チェックエラー
                res.setProcessResult(ProcessResultConstants.NORMAL);
                res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_REPEATCHKERR);
                return res;
            }
        }

        // 結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] アラーム条件重複チェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO repeatChkSysalm(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;

        // 処理結果に9（異常）をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // SimpleSQLの実行
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        WhereClause whereClause = new WhereClause();

        //ヒント句の設定
        hintClauseSel.setAccessPath("INDEX(EJ E_SYALM_SET_JO_U1 INDEX(ET E_SYALM_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PGNAME));

        //SELECT句の設定
        selClause.column("A_ALM_ID");          // アラームID
        selClause.column("A_ALM_TUCHI_TIME");  // 通知開始時間
        selClause.column("A_TUCHI_INTV");      // 繰り返し通知時間
        selClause.column("A_TUCHI_KAIJO");     // 通知解除条件
        selClause.column("A_ALM_NM");          // アラーム名称

        // WHERE句の設定（アラームID（電文中の対応分類CD））
        whereClause.longColumn("A_ALM_ID").equal(req.getKeyData().getTaioubunruiCdAlmId());
        //検索を開始
        Iterator it = SimpleSQLExecuter.select(conn, "E_SYALM",
                                 selClause, whereClause, hintClauseSel).iterator();

        List resultList = new ArrayList();
        HashMap itReslt = new HashMap();

        while (it.hasNext()) {

            itReslt = (HashMap)it.next();
            resultList.add(itReslt.get("A_ALM_ID"));         // アラームID
            resultList.add(itReslt.get("A_ALM_TUCHI_TIME")); // 通知開始時間
            resultList.add(itReslt.get("A_TUCHI_INTV"));     // 繰り返し通知時間
            resultList.add(itReslt.get("A_TUCHI_KAIJO"));    // 通知解除条件
            resultList.add(itReslt.get("A_ALM_NM"));         // アラーム名称
        }
        // 取得レコードが存在しない場合、処理を終了する
        if (resultList.size() <= 0) {
            // エラー電文
            res.setDialogMessageId(SEARCH_RESULT_ZERO);
            res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO));
            // 削除済みエラー
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            return res;
        }

        // DAOの処理で使用する為、リクエストBOに、取得項目を設定する
        req.setAlmId(Long.parseLong(resultList.get(0).toString()));          // アラームID
        req.setAlmTuchiTime(Integer.parseInt(resultList.get(1).toString())); // 通知開始時間
        req.setTuchiIntv(Integer.parseInt(resultList.get(2).toString()));    // 繰り返し通知時間
        req.setTuchiKaijo(Integer.parseInt(resultList.get(3).toString()));   // 通知解除条件
        req.setAlmNm(resultList.get(4).toString());                          // アラーム名称

        // 設定警報内容数分、繰返す
        for (int i = 0; i < req.getSetupKeihouList().size(); i++) {
            OpeFstActSptComKeihouNaiyoListBO keihouBO = (OpeFstActSptComKeihouNaiyoListBO) req
            .getSetupKeihouList().get(i);

            // DAOの処理で使用する為、リクエストBOに、取得項目を設定する
            // 警報種別CD
            req.getKeyData().setKeihousbtCdw(keihouBO.getKeihousbtCd());
            // 警報内容CD
            req.getKeyData().setKeihouCdw(keihouBO.getKeihouCd());
            // 警報識別CD
            req.getKeyData().setKeihoSibtCdw(keihouBO.getKeihouSibtCd());
            // 警報識別詳細CD
            req.getKeyData().setKeihoSistCdw(keihouBO.getKeihouSistCd());

            // アラーム条件重複チェック用DAO
            dao = new TaiouNoticeInfoWizRepeatChkNoticeInfoDAO(req.getUserId());

            // SQL実行及び、参照結果の取得
            result = (List) dao.select(conn, req);
            // ヒット無しの場合、処理継続
            if (result.size() <= 0) {
                continue;
            } else {
                // 重複エラーを返却
                res.setProcessResult(ProcessResultConstants.NORMAL);
                res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_REPEATCHKERR);
                return res;
            }
        }

        // 結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);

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
 * $Log: TaiouNoticeInfoWizSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
