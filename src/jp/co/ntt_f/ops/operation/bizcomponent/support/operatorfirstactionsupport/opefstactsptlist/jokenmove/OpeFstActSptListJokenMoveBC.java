package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.jokenmove;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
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
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListJokenMoveReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListJokenMoveResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComLockReqResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComRecLockSyalmDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComRecLockTaioubunruiMeiDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.update.OpeFstActSptListUpdNoticeInfoRepeatChkDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.update.OpeFstActSptListUpdNoticeInfoRepeatChkReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
* <p>[概 要] オペレータ初動サポート一覧条件移動処理です。</p>
* <p>[詳 細] 特にありません。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
* <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
* <p>[履 歴] 2008/03/26 CW32-0420SIバグ修正</p>
* <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2007/12/20 富永　賢士 初版
* @author 2008/03/26 富永　賢士 CW32-0420SI修正
*/
public class OpeFstActSptListJokenMoveBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListJokenMoveBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "オペレータ初動サポート一覧条件移動BC";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListJokenMoveBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(OpeFstActSptListJokenMoveBC.class);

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
     * 重複エラーメッセージ ID です。
     */
    private static final String REPEAT_ERROR = "CM05001";

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライ回数です。
     */
    private static final int RE_TRY_NUMBER_OF_TIMES = 3;

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライまでの待機時間(ミリ秒)です。
     */
    private static final int RE_TRY_WAIT_TIME = 100;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeFstActSptListJokenMoveBC(BusinessComponentContext context) {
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
        OpeFstActSptListJokenMoveReqBO req = null;
        // レスポンスBO
        OpeFstActSptListJokenMoveResBO res = null;

        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            //電文からリクエストBOを取得
            req = (OpeFstActSptListJokenMoveReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new OpeFstActSptListJokenMoveResBO(req);
            // 結果異常に設定
            res.setReqSbt(req.getReqSbt());
            res.setProcResult(OpeFstActSptListJokenMoveResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.ERROR);

            // 要求種別が対応分類の場合
            if (req.getReqSbt() == OpeFstActSptListJokenMoveReqBO.REQSBT_TAIOUBUNRUI) {
                // 対応分類条件移動BC
                res = jokenMoveTaiou(conn, req);
            // 要求種別がアラームの場合
            } else if (req.getReqSbt() == OpeFstActSptListJokenMoveReqBO.REQSBT_SYSALM) {
                // アラーム条件移動BC
                res = jokenMoveNotice(conn, req);
            }

        } catch (SQLException sqle) {
            // 競合発生の場合
            if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // エラー電文
                res.setDialogMessageId(LOCK_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
                res.setProcessResult(ProcessResultConstants.ERROR);
            } else {
                // エラー電文
                res.setDialogMessageId(SQL_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR,
                        new String[] {String.valueOf(sqle.getErrorCode())}));
                res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
                res.setProcessResult(ProcessResultConstants.ERROR);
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
     * <p>[概 要] 対応分類条件移動処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListJokenMoveResBO jokenMoveTaiou(DBConnection conn, OpeFstActSptListJokenMoveReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListJokenMoveResBO res = new OpeFstActSptListJokenMoveResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setProcResult(OpeFstActSptListJokenMoveResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // 対応分類名称レコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockTaioubunruiMeiDAO(req.getUserId());
        List result = null;
        // ロックリクエストに移動先対応分類CDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO();
        lockReq.setLockId(req.getMoveToTaioubunruiCdAlmId());

        // 移動先対応分類名称レコードロック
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
            // 削除済(存在なし)エラー
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setProcResult(OpeFstActSptListJokenMoveResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        List moveKeyList = req.getTaioubunruiJokenList();
        OpeFstActSptListTaioubunruiJokenListBO moveKeyData;

        for (int i = 0; i < moveKeyList.size(); i++) {
            // 移動対象対応分類条件一覧リストから対象データを取得
            moveKeyData = (OpeFstActSptListTaioubunruiJokenListBO) moveKeyList.get(i);

            // 対応分類条件移動(UPDATE)
            HintClause hintClause = new HintClause();
            UpdateClause updateClause = new UpdateClause();
            WhereClause whereClause = new WhereClause();

            hintClause.setAccessPath("INDEX(E_TAIOUBUNRUI_SET_JO E_TAIOUBUNRUI_SET_JO_N2)");
            hintClause.setComment(DBUtil.createUpdHintComment(PROGRAM_NAME));

            updateClause.longColumn("A_TAIOUBUNRUI_CD").setValue(req.getMoveToTaioubunruiCdAlmId());
            updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updateClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
            whereClause.longColumn("A_TAIOUBUNRUI_JOKEN_ID").equal(moveKeyData.getTaioubunruiJokenId());
            whereClause.longColumn("A_TAIOUBUNRUI_CD").equal(req.getMoveFromTaioubunruiCdAlmId());

            int count = SimpleSQLExecuter.update(
                    conn, "E_TAIOUBUNRUI_SET_JO", updateClause, whereClause, hintClause, false);

            if (count <= 0) {
                // 削除済(存在なし)エラー
                res.setDialogMessageId(EXIST_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
                res.setProcResult(OpeFstActSptListJokenMoveResBO.PROC_RESULT_EXISTERR);
                res.setProcessResult(ProcessResultConstants.NORMAL);
                return res;
            }
        }

        // 結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListJokenMoveResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] アラーム条件移動処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListJokenMoveResBO jokenMoveNotice(DBConnection conn, OpeFstActSptListJokenMoveReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListJokenMoveResBO res = new OpeFstActSptListJokenMoveResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setProcResult(OpeFstActSptListJokenMoveResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // アラームレコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockSyalmDAO(req.getUserId());
        List result = null;
        // ロックリクエストに移動先アラームIDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO(req);
        lockReq.setLockId(req.getMoveToTaioubunruiCdAlmId());

        // 移動先アラームレコードロック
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
            // 削除済(存在なし)エラー
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setProcResult(OpeFstActSptListJokenMoveResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // 移動先アラームIDからアラーム情報取得
        // アラーム名称Enから、データ取得
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        WhereClause whereClauseSel = new WhereClause();

        hintClauseSel.setAccessPath("INDEX(E_SYALM E_SYALM_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PROGRAM_NAME));
        selClause.column("A_ALM_TUCHI_TIME");
        selClause.column("A_TUCHI_INTV");
        selClause.column("A_TUCHI_KAIJO");
        whereClauseSel.longColumn("A_ALM_ID").equal(req.getMoveToTaioubunruiCdAlmId());

        List ret = (List) SimpleSQLExecuter.select(conn, "E_SYALM", selClause, whereClauseSel, hintClauseSel);

        int almTuchiTime = 0;
        int tuchiIntv    = 0;
        int tuchiKaijo   = 0;

        // P-KEY検索のため返却されるのは１件、かつロックするので０件はなし
        for (int i = 0; i < ret.size(); i++) {
            HashMap hash = (HashMap) ret.get(i);

            almTuchiTime = Integer.parseInt(hash.get("A_ALM_TUCHI_TIME").toString());
            tuchiIntv    = Integer.parseInt(hash.get("A_TUCHI_INTV").toString());
            tuchiKaijo   = Integer.parseInt(hash.get("A_TUCHI_KAIJO").toString());
        }

        List moveKeyList = req.getSysalmJokenList();
        OpeFstActSptListNoticeInfoJokenListBO moveKeyData = null;

        // 移動条件分ループ
        for (int i = 0; i < moveKeyList.size(); i++) {

            // 移動対象アラーム条件一覧リストから対象データを取得
            moveKeyData = (OpeFstActSptListNoticeInfoJokenListBO) moveKeyList.get(i);

            // アラーム重複チェック
            // 重複チェック要求を設定
            OpeFstActSptListUpdNoticeInfoRepeatChkReqBO almChkReq =
                new OpeFstActSptListUpdNoticeInfoRepeatChkReqBO();

            // アラーム重複チェック要求パラメータ設定
            // CW32-0420 SI修正開始
            //almChkReq.setAlmId(req.getMoveToTaioubunruiCdAlmId());
            // 移動元以外に重複がないかチェックするため移動元を設定
            almChkReq.setAlmId(req.getMoveFromTaioubunruiCdAlmId());
            // CW32-0420 SI修正終了
            almChkReq.setAlmTuchiTime(almTuchiTime);
            almChkReq.setTuchiIntv(tuchiIntv);
            almChkReq.setTuchiKaijo(tuchiKaijo);
            almChkReq.setAlmChkEnWizSetData(moveKeyData.getResEnData());

            List keihouList = null;
            keihouList = moveKeyData.getKeihouList();
            boolean repeatChkNgFlg = false;

            // 移動条件の警報数分ループ
            for (int k = 0; k < keihouList.size(); k++) {

                OpeFstActSptComKeihouNaiyoListBO keihouData = (OpeFstActSptComKeihouNaiyoListBO) keihouList.get(k);

                // アラーム重複チェック要求パラメータ設定
                almChkReq.getAlmChkEnWizSetData().setKeihousbtCdw(keihouData.getKeihousbtCd());
                almChkReq.getAlmChkEnWizSetData().setKeihouCdw(keihouData.getKeihouCd());
                almChkReq.getAlmChkEnWizSetData().setKeihoSibtCdw(keihouData.getKeihouSibtCd());
                almChkReq.getAlmChkEnWizSetData().setKeihoSistCdw(keihouData.getKeihouSistCd());

                // アラーム重複チェック一覧検索DAO
                ISelectDataAccessObject chkDao = new OpeFstActSptListUpdNoticeInfoRepeatChkDAO(req.getUserId());
                List cntList = null;
                cntList = (List) chkDao.select(conn, almChkReq);
                long cnt = ((BigDecimal) cntList.get(0)).longValue();
                if (cnt > 0) {
                    repeatChkNgFlg = true;
                    break;
                }

            }
            if (repeatChkNgFlg) {
                // 重複エラー
                res.setDialogMessageId(REPEAT_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(REPEAT_ERROR));
                res.setProcResult(OpeFstActSptListJokenMoveResBO.PROCRESULT_REPEATCHKERR);
                res.setProcessResult(ProcessResultConstants.NORMAL);
                return res;
            }
            // アラーム条件移動(UPDATE)
            HintClause hintClause = new HintClause();
            UpdateClause updateClause = new UpdateClause();
            WhereClause whereClause = new WhereClause();

            hintClause.setAccessPath("INDEX(E_SYALM_SET_JO E_SYALM_SET_JO_N1)");
            hintClause.setComment(DBUtil.createUpdHintComment(PROGRAM_NAME));

            updateClause.longColumn("A_ALM_ID").setValue(req.getMoveToTaioubunruiCdAlmId());
            updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updateClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
            whereClause.longColumn("A_ALM_SET_JO_ID").equal(moveKeyData.getAlmSetJoId());
            whereClause.longColumn("A_ALM_ID").equal(req.getMoveFromTaioubunruiCdAlmId());

            int count = SimpleSQLExecuter.update(
                    conn, "E_SYALM_SET_JO", updateClause, whereClause, hintClause, false);

            if (count <= 0) {
                // 削除済(存在なし)エラー
                res.setDialogMessageId(EXIST_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
                res.setProcResult(OpeFstActSptListJokenMoveResBO.PROC_RESULT_EXISTERR);
                res.setProcessResult(ProcessResultConstants.NORMAL);
                return res;
            }
        }

        // 検索結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListJokenMoveResBO.PROCRESULT_OK);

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
 * $Log: OpeFstActSptListJokenMoveBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
