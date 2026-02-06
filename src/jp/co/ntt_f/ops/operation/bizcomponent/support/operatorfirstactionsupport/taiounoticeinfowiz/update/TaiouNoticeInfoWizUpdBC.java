package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.update;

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
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComLockReqResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComRecLockSyalmDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComRecLockTaioubunruiMeiDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.common.TaiouNoticeInfoWizComUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.search.TaiouNoticeInfoWizRepeatChkNoticeInfoDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応分類・アラームウィザード更新処理BCです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSD6 1.6.0, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0417SIバグ修正</p>
 * <p>[履 歴] 2008/04/25 CW32-0487SIバグ修正</p>
 * <p>[履 歴] 2012/07/24 CWII-1474SIバグ修正</p>
 * <p>Copyright(c) 2007,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 鄭 宰奉 初版
 * @author 2008/04/01 胡 佳平 CW32-0417SI修正
 * @author 2008/04/25 富永 賢士 CW32-0487SI修正
 * @author 2012/07/24 水野 陽一 CWII-1474SI修正
 **/
public class TaiouNoticeInfoWizUpdBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 該当データなしメッセージ ID です。
     */
    private static final String EXIST_ERROR = "CM06001";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "TaiouSysalmWizUpdSysalmEntryBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応分類・アラームウィザード更新処理BC";

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライ回数です。
     */
    private static final int RE_TRY_NUMBER_OF_TIMES = 3;

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライまでの待機時間(ミリ秒)です。
     */
    private static final int RE_TRY_WAIT_TIME = 100;

    /**
     * ORA-00001 「ORA-00001 一意制約：(XXXXXXX)に反しています。」のエラーコード値を示します。
     */
    public static final int ORA_00001 = 1;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(TaiouNoticeInfoWizUpdBC.class);

    /**
    * <p>[概 要] コンストラクタです。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param context 共有オブジェクト格納オブジェクト
    */
    public TaiouNoticeInfoWizUpdBC(BusinessComponentContext context) {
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
            // コネクションの取り出しを行う
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 電文からリクエストBOを取得
            req = (TaiouNoticeInfoWizReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new TaiouNoticeInfoWizResBO(req);
            // 処理結果に ９：異常 をデフォルト設定する
            res.setReqSbt(req.getReqSbt());
            res.setChkSbt(req.getChkSbt());
            res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.ERROR);

            // ウィザード条件設定の項目に未設定値（ALL9）を設定
            TaiouNoticeInfoWizComUtil.setNodataWizCond(req);

            // 起動元種別で振分
            switch (req.getStartUpSbt()) {
            case TaiouNoticeInfoWizReqBO.STARTUPSBT_TAIOUBUNRUI_ADD:
                // 対応分類条件追加処理
                res = updTaiouEntry(conn, req);
                break;
            case TaiouNoticeInfoWizReqBO.STARTUPSBT_TAIOUBUNRUI_CHANGE:
                // 対応分類条件更新処理
                res = updTaiouUpd(conn, req);
                break;
            case TaiouNoticeInfoWizReqBO.STARTUPSBT_SYSALM_ADD:
                // アラーム設定条件追加処理
                res = updNoticeEntry(conn, req);
                break;
            case TaiouNoticeInfoWizReqBO.STARTUPSBT_SYSALM_CHANGE:
                // アラーム設定条件更新処理
                res = updNoticeUpd(conn, req);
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
            } else if (sqle.getErrorCode() == ORA_00001) {
                // 処理結果に1（重複チェックエラー）を設定する
                res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_REPEATCHKERR);
                res.setProcessResult(ProcessResultConstants.NORMAL);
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
     * <p>[概 要] 対応分類条件追加処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/07/24 CWII-1474SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO updTaiouEntry(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 対応分類・アラームウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        List result = null;

        // 処理結果に ９：異常 をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);
        // CW32-0417 SI追加開始
        res.setResEnData(req.getKeyData());
        // CW32-0417 SI追加終了

        // 紐付けを行う対応分類の取得とロックを行う
        // ロックリクエストに対応分類CDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO(req);
        lockReq.setLockId(req.getKeyData().getTaioubunruiCdAlmId());

        // 対応分類名称レコードロックDAO
        ISelectDataAccessObject lockDao = null;
        lockDao = new OpeFstActSptComRecLockTaioubunruiMeiDAO(req.getUserId());

        // 対応分類名称レコードロック
        for (int i = 0; i < RE_TRY_NUMBER_OF_TIMES; i++) {
            try {
                // ロック実行
                result = (List) lockDao.select(conn, lockReq);
                // ロック成功の場合
                break;
            } catch (SQLException sqle) {
                if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                    if (i == (RE_TRY_NUMBER_OF_TIMES - 1)) {
                        throw sqle;
                    }
                    try {
                        // リソース・ビジーの場合に指定ミリ秒待機させる
                        Thread.sleep(RE_TRY_WAIT_TIME);
                    } catch (InterruptedException ie) {
                        // 何もしない
                    }
                } else {
                    // リソース・ビジー以外は例外スローを行なう
                    throw sqle;
                }
            }
        }

        // ロック０件の場合
        if (result.size() <= 0) {
            // 削除済(存在なし)エラー（正常扱い）
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // 対応分類条件ＩＤの払い出しを行う
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句です。
        hintClauseSel.setComment(HINT_SEL);
        // SELECT文の項目です。
        selClause.column("A_TAIOUBUNRUI_JOKEN_ID_SEQ.NEXTVAL AS TAIOUBUNRUI_CD_NEXT");
        // 検索を開始
        Iterator it = SimpleSQLExecuter.select(conn, "DUAL",
            selClause, hintClauseSel).iterator();

        List resultList = new ArrayList();

        while (it.hasNext()) {
            // 対応分類条件ＩＤ
            resultList.add(((HashMap)it.next()).get("TAIOUBUNRUI_CD_NEXT"));
        }

        // 対応分類条件ＩＤを要求BOと結果BOに設定
        // CWII-1474 SI 修正開始
        // req.getKeyData().setJokenId(Integer.parseInt(resultList.get(0).toString()));
        req.getKeyData().setJokenId(Long.parseLong(resultList.get(0).toString()));
        // res.getResEnData().setJokenId(Integer.parseInt(resultList.get(0).toString()));
        res.getResEnData().setJokenId(Long.parseLong(resultList.get(0).toString()));
        // CWII-1474 SI 修正終了

        // 設定警報内容数分繰り返す
        TaiouNoticeInfoWizUpdTaiouInsertDAO dao = null;
        for (int i = 0; i < req.getSetupKeihouList().size(); i++) {

            OpeFstActSptComKeihouNaiyoListBO keihouBO = (OpeFstActSptComKeihouNaiyoListBO) req
                    .getSetupKeihouList().get(i);

            //  対応分類条件追加DAO
            dao = new TaiouNoticeInfoWizUpdTaiouInsertDAO(req.getUserId());
            // 警報種別ＣＤ
            req.getKeyData().setKeihousbtCdw(keihouBO.getKeihousbtCd());
            // 警報内容ＣＤ
            req.getKeyData().setKeihouCdw(keihouBO.getKeihouCd());
            // 警報識別ＣＤ
            req.getKeyData().setKeihoSibtCdw(keihouBO.getKeihouSibtCd());
            // 警報識別詳細ＣＤ
            req.getKeyData().setKeihoSistCdw(keihouBO.getKeihouSistCd());

            // 対応分類条件の登録を行う
            dao.insert(conn, req);
        }

        // 結果正常
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
        res.setProcessResult(ProcessResultConstants.NORMAL);

        return res;
    }
    /**
     * <p>[概 要] 対応分類条件更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO updTaiouUpd(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 対応分類・アラームウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        List result = null;

        // 処理結果に ９：異常 をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);
        // CW32-0417 SI追加開始
        res.setResEnData(req.getKeyData());
        // CW32-0417 SI追加終了

        // 紐付けを行う対応分類の取得とロックを行う
        // ロックリクエストに対応分類CDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO(req);
        lockReq.setLockId(req.getKeyData().getTaioubunruiCdAlmId());

        // 対応分類名称レコードロックDAO
        ISelectDataAccessObject lockDao = null;
        lockDao = new OpeFstActSptComRecLockTaioubunruiMeiDAO(lockReq.getUserId());

        // 対応分類名称レコードロック
        for (int i = 0; i < RE_TRY_NUMBER_OF_TIMES; i++) {
            try {
                // ロック実行
                result = (List) lockDao.select(conn, lockReq);
                // ロック成功の場合
                break;
            } catch (SQLException sqle) {
                if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                    if (i == (RE_TRY_NUMBER_OF_TIMES - 1)) {
                        throw sqle;
                    }
                    try {
                        // リソース・ビジーの場合に指定ミリ秒待機させる
                        Thread.sleep(RE_TRY_WAIT_TIME);
                    } catch (InterruptedException ie) {
                        // 何もしない
                    }
                } else {
                    // リソース・ビジー以外は例外スローを行なう
                    throw sqle;
                }
            }
        }

        // ロック０件の場合
        if (result.size() <= 0) {
            // 削除済(存在なし)エラー（正常扱い）
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // 対応分類条件の削除を行う
        TaiouNoticeInfoWizUpdTaiouDeleteDAO delDao = new TaiouNoticeInfoWizUpdTaiouDeleteDAO(req.getUserId());
        delDao.delete(conn, req);

        // 設定警報内容数分繰り返す
        TaiouNoticeInfoWizUpdTaiouInsertDAO dao = null;
        for (int i = 0; i < req.getSetupKeihouList().size(); i++) {

            OpeFstActSptComKeihouNaiyoListBO keihouBO = (OpeFstActSptComKeihouNaiyoListBO) req
                    .getSetupKeihouList().get(i);

            dao = new TaiouNoticeInfoWizUpdTaiouInsertDAO(req.getUserId());
            // 警報種別ＣＤ
            req.getKeyData().setKeihousbtCdw(keihouBO.getKeihousbtCd());
            // 警報内容ＣＤ
            req.getKeyData().setKeihouCdw(keihouBO.getKeihouCd());
            // 警報識別ＣＤ
            req.getKeyData().setKeihoSibtCdw(keihouBO.getKeihouSibtCd());
            // 警報識別詳細ＣＤ
            req.getKeyData().setKeihoSistCdw(keihouBO.getKeihouSistCd());

            // 対応分類条件の登録を行う
            dao.insert(conn, req);

        }
        // 結果正常
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
        res.setProcessResult(ProcessResultConstants.NORMAL);
        // 返却電文に、要求電文の条件IDを設定
        res.getResEnData().setJokenId(req.getKeyData().getJokenId());

        return res;
    }
    /**
     * <p>[概 要] アラーム設定条件追加処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/07/24 CWII-1474SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO updNoticeEntry(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 対応分類・アラームウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        // DAOの返却値格納領域
        List result = null;

        // 処理結果に ９：異常 をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);
        // CW32-0417 SI追加開始
        res.setResEnData(req.getKeyData());
        // CW32-0417 SI追加終了

        // 紐付けを行う対応分類の取得とロックを行う
        // ロックリクエストにアラームIDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO(req);
        lockReq.setLockId(req.getKeyData().getTaioubunruiCdAlmId());

        // アラームレコードロックDAO
        ISelectDataAccessObject lockDao = null;
        lockDao = new OpeFstActSptComRecLockSyalmDAO(lockReq.getUserId());

        // アラームレコードロック
        for (int i = 0; i < RE_TRY_NUMBER_OF_TIMES; i++) {
            try {
                // ロック実行
                result = (List) lockDao.select(conn, lockReq);
                // ロック成功の場合
                break;
            } catch (SQLException sqle) {
                if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                    if (i == (RE_TRY_NUMBER_OF_TIMES - 1)) {
                        throw sqle;
                    }
                    try {
                        // リソース・ビジーの場合に指定ミリ秒待機させる
                        Thread.sleep(RE_TRY_WAIT_TIME);
                    } catch (InterruptedException ie) {
                        // 何もしない
                    }
                } else {
                    // リソース・ビジー以外は例外スローを行なう
                    throw sqle;
                }
            }
        }

        // ロック０件の場合
        if (result.size() <= 0) {
            // 削除済(存在なし)エラー（正常扱い）
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // アラーム条件の重複チェックを行う
        res = repeatChkSysalm(conn, req);
        // 重複している場合、処理を終了する
        if (res.getProcResult() != TaiouNoticeInfoWizResBO.PROCRESULT_OK) {
             return res;
        }

        // アラーム条件ＩＤの払い出しを行う
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句です。
        hintClauseSel.setComment(HINT_SEL);
        // SELECT文の項目です。
        selClause.column("A_ALM_SET_JO_ID_SEQ.NEXTVAL AS SYALM_CD_NEXT");
        // 検索を開始
        Iterator it = SimpleSQLExecuter.select(conn, "DUAL",
            selClause, hintClauseSel).iterator();

        List resultList = new ArrayList();

        while (it.hasNext()) {
            // アラーム条件ＩＤ
            resultList.add(((HashMap)it.next()).get("SYALM_CD_NEXT"));
        }

        // アラーム条件ＩＤを要求BOと結果BOに設定
        // CWII-1474 SI 修正開始
        // req.getKeyData().setJokenId(Integer.parseInt(resultList.get(0).toString()));
        req.getKeyData().setJokenId(Long.parseLong(resultList.get(0).toString()));
        // res.getResEnData().setJokenId(Integer.parseInt(resultList.get(0).toString()));
        res.getResEnData().setJokenId(Long.parseLong(resultList.get(0).toString()));
        // CWII-1474 SI 修正終了

        // 設定警報内容数分繰り返す
        TaiouNoticeInfoWizUpdNoticeInfoInsertDAO dao = null;
        for (int i = 0; i < req.getSetupKeihouList().size(); i++) {

            OpeFstActSptComKeihouNaiyoListBO keihouBO = (OpeFstActSptComKeihouNaiyoListBO) req
                    .getSetupKeihouList().get(i);

            dao = new TaiouNoticeInfoWizUpdNoticeInfoInsertDAO(req.getUserId());
            // 警報種別ＣＤ
            req.getKeyData().setKeihousbtCdw(keihouBO.getKeihousbtCd());
            // 警報内容ＣＤ
            req.getKeyData().setKeihouCdw(keihouBO.getKeihouCd());
            // 警報識別ＣＤ
            req.getKeyData().setKeihoSibtCdw(keihouBO.getKeihouSibtCd());
            // 警報識別詳細ＣＤ
            req.getKeyData().setKeihoSistCdw(keihouBO.getKeihouSistCd());

            // アラーム条件の登録を行う
            dao.insert(conn, req);
        }

        // 結果正常
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
        res.setProcessResult(ProcessResultConstants.NORMAL);

        return res;
    }
    /**
     * <p>[概 要] アラーム設定条件更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ(要求BO)
     * @return res 結果パラメータ(結果BO)
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected TaiouNoticeInfoWizResBO updNoticeUpd(DBConnection conn, TaiouNoticeInfoWizReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値ウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        // DAOの返却値格納領域
        List result = null;

        // 処理結果に ９：異常 をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);
        // CW32-0417 SI追加開始
        res.setResEnData(req.getKeyData());
        // CW32-0417 SI追加終了

        // 紐付けを行うアラームの取得とロックを行う
        // ロックリクエストにアラームIDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO(req);
        lockReq.setLockId(req.getKeyData().getTaioubunruiCdAlmId());

        // アラームレコードロックDAO
        ISelectDataAccessObject lockDao = null;
        lockDao = new OpeFstActSptComRecLockSyalmDAO(lockReq.getUserId());

        // アラームレコードロック
        for (int i = 0; i < RE_TRY_NUMBER_OF_TIMES; i++) {
            try {
                // ロック実行
                result = (List) lockDao.select(conn, lockReq);
                // ロック成功の場合
                break;
            } catch (SQLException sqle) {
                if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                    if (i == (RE_TRY_NUMBER_OF_TIMES - 1)) {
                        throw sqle;
                    }
                    try {
                        // リソース・ビジーの場合に指定ミリ秒待機させる
                        Thread.sleep(RE_TRY_WAIT_TIME);
                    } catch (InterruptedException ie) {
                        // 何もしない
                    }
                } else {
                    // リソース・ビジー以外は例外スローを行なう
                    throw sqle;
                }
            }
        }

        // ロック０件の場合
        if (result.size() <= 0) {
            // 削除済(存在なし)エラー（正常扱い）
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setProcResult(TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // アラーム条件の重複チェックを行う
        res = repeatChkSysalm(conn, req);
        // 重複している場合、処理を終了する
        if (res.getProcResult() != TaiouNoticeInfoWizResBO.PROCRESULT_OK) {
            return res;
        }

        // アラーム条件の削除を行う
        TaiouNoticeInfoWizUpdNoticeInfoDeleteDAO delDao = new TaiouNoticeInfoWizUpdNoticeInfoDeleteDAO(req.getUserId());
        delDao.delete(conn, req);
        if (MHH.isDebug()) {
            MHH.debug("<<<<アラーム条件更新処理>>>>OK : アラーム条件を削除する");
        }

        // 設定警報内容数分繰り返す
        TaiouNoticeInfoWizUpdNoticeInfoInsertDAO dao = null;
        for (int i = 0; i < req.getSetupKeihouList().size(); i++) {

            OpeFstActSptComKeihouNaiyoListBO keihouBO = (OpeFstActSptComKeihouNaiyoListBO) req
                    .getSetupKeihouList().get(i);

            dao = new TaiouNoticeInfoWizUpdNoticeInfoInsertDAO(req.getUserId());
            // 警報種別ＣＤ
            req.getKeyData().setKeihousbtCdw(keihouBO.getKeihousbtCd());
            // 警報内容ＣＤ
            req.getKeyData().setKeihouCdw(keihouBO.getKeihouCd());
            // 警報識別ＣＤ
            req.getKeyData().setKeihoSibtCdw(keihouBO.getKeihouSibtCd());
            // 警報識別詳細ＣＤ
            req.getKeyData().setKeihoSistCdw(keihouBO.getKeihouSistCd());

            // アラーム条件の登録を行う
            dao.insert(conn, req);

        }

        // 結果正常
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
        res.setProcessResult(ProcessResultConstants.NORMAL);
        // 返却電文に、要求電文の条件IDを設定
        res.getResEnData().setJokenId(req.getKeyData().getJokenId());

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

        // 対応分類・アラームウィザード結果BO
        TaiouNoticeInfoWizResBO res = new TaiouNoticeInfoWizResBO(req);
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        List result = null;

        // 処理結果に ９：異常 をデフォルト設定する
        res.setReqSbt(req.getReqSbt());
        res.setChkSbt(req.getChkSbt());
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);
        // CW32-0417 SI追加開始
        res.setResEnData(req.getKeyData());
        // CW32-0417 SI追加終了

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
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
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

            // CW32-0482 SI追加開始
            // DAOの処理で使用する為、リクエストBOに、取得項目を設定する
            // 警報種別CD
            req.getKeyData().setKeihousbtCdw(keihouBO.getKeihousbtCd());
            // 警報内容CD
            req.getKeyData().setKeihouCdw(keihouBO.getKeihouCd());
            // 警報識別CD
            req.getKeyData().setKeihoSibtCdw(keihouBO.getKeihouSibtCd());
            // 警報識別詳細CD
            req.getKeyData().setKeihoSistCdw(keihouBO.getKeihouSistCd());
            // CW32-0482 SI追加開始

            // アラーム条件重複チェック用DAO
            dao = new TaiouNoticeInfoWizRepeatChkNoticeInfoDAO(req.getUserId());

            // SQL実行及び、参照結果の取得
            result = (List) dao.select(conn, req);
            // ヒット無しの場合、処理継続
            if (result.size() <= 0) {
                // CW32-0482 SI削除開始
                //// 警報種別CD
                //req.getKeyData().setKeihousbtCdw(keihouBO.getKeihousbtCd());
                //// 警報内容CD
                //req.getKeyData().setKeihouCdw(keihouBO.getKeihouCd());
                //// 警報識別CD
                //req.getKeyData().setKeihoSibtCdw(keihouBO.getKeihouSibtCd());
                //// 警報識別詳細CD
                //req.getKeyData().setKeihoSistCdw(keihouBO.getKeihouSistCd());
                // CW32-0482 SI削除終了
                continue;

            } else {
                // 重複エラーを返却
                res.setProcessResult(ProcessResultConstants.NORMAL);
                res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_REPEATCHKERR);
                return res;
            }
        }

        // 結果正常
        res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
        res.setProcessResult(ProcessResultConstants.NORMAL);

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
 * $Log: TaiouNoticeInfoWizUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
