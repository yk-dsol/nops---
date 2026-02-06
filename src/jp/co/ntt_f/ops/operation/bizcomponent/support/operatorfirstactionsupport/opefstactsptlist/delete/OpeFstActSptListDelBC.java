package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.delete;

import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KanninStsCdConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListDelReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListDelResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispEndReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasEndReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComLockReqResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComRecLockKanniThrhldDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComRecLockSyalmDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComRecLockTaioubunruiMeiDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] オペレータ初動サポート一覧削除処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 富永　賢士 初版
 */
public class OpeFstActSptListDelBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "オペレータ初動サポート一覧削除BC";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListDelBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(OpeFstActSptListDelBC.class);

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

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
    public OpeFstActSptListDelBC(BusinessComponentContext context) {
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
        OpeFstActSptListDelReqBO req = null;
        // レスポンスBO
        OpeFstActSptListDelResBO res = null;

        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            //電文からリクエストBOを取得
            req = (OpeFstActSptListDelReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new OpeFstActSptListDelResBO(req);
            // 結果異常に設定
            res.setReqSbt(req.getReqSbt());
            res.setDelDataTaioubunrui(req.getDelDataTaioubunrui());
            res.setDelDataSysalm(req.getDelDataSysalm());
            res.setDelDataKanniThrhld(req.getDelDataKanniThrhld());
            res.setDelListTaioubunruiJoken(req.getDelListTaioubunruiJoken());
            res.setDelListSysalmJoken(req.getDelListSysalmJoken());
            res.setDelDataKanniThrhldJoken(req.getDelDataKanniThrhldJoken());
            res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.ERROR);

            switch (req.getReqSbt()) {
            case OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI:
                // 対応分類削除BC
                res = deleteTaiou(conn, req);
                break;
            case OpeFstActSptListDelReqBO.REQSBT_SYSALM:
                // アラーム削除BC
                res = deleteNotice(conn, req);
                break;
            case OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD:
            case OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD_JOKEN:
                // 簡易しきい値・簡易しきい値詳細で同処理のためcaseを並べている
                // 簡易しきい値削除BC
                res = deleteKanniThrhld(context, conn, req);
                break;
            case OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI_JOKEN:
                // 対応分類条件削除BC
                res = deleteTaiouJoken(conn, req);
                break;
            case OpeFstActSptListDelReqBO.REQSBT_SYSALM_JOKEN:
                // アラーム条件削除BC
                res = deleteNoticeJoken(conn, req);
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
     * <p>[概 要] 対応分類削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListDelResBO deleteTaiou(DBConnection conn, OpeFstActSptListDelReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListDelResBO res = new OpeFstActSptListDelResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setDelDataTaioubunrui(req.getDelDataTaioubunrui());
        res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // 対応分類名称レコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockTaioubunruiMeiDAO(req.getUserId());
        List result = null;
        // ロックリクエストに対応分類CDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO();
        lockReq.setLockId(req.getDelDataTaioubunrui().getTaioubunruiCd());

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
            // 削除済(存在なし)エラー
            res.setProcResult(OpeFstActSptListDelResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // 対応分類名称削除(DELETE)
        WhereClause whereClause = new WhereClause();
        HintClause hintClauseDel = new HintClause();

        hintClauseDel.setAccessPath("INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_P)");
        hintClauseDel.setComment(DBUtil.createDelHintComment(PROGRAM_NAME));
        whereClause.intColumn("A_TAIOUBUNRUI_CD").equal(req.getDelDataTaioubunrui().getTaioubunruiCd());

        SimpleSQLExecuter.delete(conn, "E_TAIOUBUNRUI_MEI", whereClause, hintClauseDel);

        // 対応分類設定条件削除(DELETE)
        whereClause.clear();
        hintClauseDel.clear();

        hintClauseDel.setAccessPath("INDEX(E_TAIOUBUNRUI_SET_JO E_TAIOUBUNRUI_SET_JO_N3)");
        hintClauseDel.setComment(DBUtil.createDelHintComment(PROGRAM_NAME));
        whereClause.longColumn("A_TAIOUBUNRUI_CD").equal(req.getDelDataTaioubunrui().getTaioubunruiCd());

        SimpleSQLExecuter.delete(conn, "E_TAIOUBUNRUI_SET_JO", whereClause, hintClauseDel);

        // 結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] アラーム削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListDelResBO deleteNotice(DBConnection conn, OpeFstActSptListDelReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListDelResBO res = new OpeFstActSptListDelResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setDelDataSysalm(req.getDelDataSysalm());
        res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // アラームレコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockSyalmDAO(req.getUserId());
        List result = null;
        // ロックリクエストにアラームIDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO();
        lockReq.setLockId(req.getDelDataSysalm().getAlmID());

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
            // 削除済(存在なし)エラー
            res.setProcResult(OpeFstActSptListDelResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // アラーム削除(DELETE)
        WhereClause whereClause = new WhereClause();
        HintClause hintClauseDel = new HintClause();

        hintClauseDel.setAccessPath("INDEX(E_SYALM E_SYALM_P)");
        hintClauseDel.setComment(DBUtil.createDelHintComment(PROGRAM_NAME));
        whereClause.longColumn("A_ALM_ID").equal(req.getDelDataSysalm().getAlmID());

        SimpleSQLExecuter.delete(conn, "E_SYALM", whereClause, hintClauseDel);

        // アラーム設定条件削除(DELETE)
        whereClause.clear();
        hintClauseDel.clear();

        hintClauseDel.setAccessPath("INDEX(E_SYALM_SET_JO E_SYALM_SET_U2)");
        hintClauseDel.setComment(DBUtil.createDelHintComment(PROGRAM_NAME));
        whereClause.longColumn("A_ALM_ID").equal(req.getDelDataSysalm().getAlmID());

        SimpleSQLExecuter.delete(conn, "E_SYALM_SET_JO", whereClause, hintClauseDel);

        // 結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] 簡易しきい値削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト(定間隔計測用)
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListDelResBO deleteKanniThrhld(BusinessComponentContext context,
            DBConnection conn, OpeFstActSptListDelReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListDelResBO res = new OpeFstActSptListDelResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // 削除対象の簡易しきい値管理IDを取得
        long delKanniSikiiId = 0;
        // 簡易しきい値一覧からの削除
        if (req.getReqSbt() == OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD) {
            res.setDelDataKanniThrhld(req.getDelDataKanniThrhld());
            delKanniSikiiId = req.getDelDataKanniThrhld().getKanniShikiiId();
        // 簡易しきい値条件詳細からの削除
        } else {
            res.setDelDataKanniThrhldJoken(req.getDelDataKanniThrhldJoken());
            delKanniSikiiId = req.getDelDataKanniThrhldJoken().getKanniShikiiId();
        }

        // 簡易しきい値ステータスコードが
        // 8:定間隔計測開始時エラー（システム異常）
        // 9:定間隔計測開始時エラー（対象装置なし）
        // 11:定間隔計測開始時エラー（要求数制限エラー）
        // 以外の場合簡易しきい値の停止
        if (req.getDelDataKanniThrhld().getKanniStsCd() != KanninStsCdConstants.REGINT_MEAS_ERR_SYSTEM_TRBL
                && req.getDelDataKanniThrhld().getKanniStsCd() != KanninStsCdConstants.REGINT_MEAS_ERR_NO_TARGET_EQUIP
                && req.getDelDataKanniThrhld().getKanniStsCd() != KanninStsCdConstants.REGINT_MEAS_ERR_REQ_NUM_ERR) {

            // 定間隔計測終了要求パラメータ
            RegIntMeasDispEndReqMsgBO endReqBO = new RegIntMeasDispEndReqMsgBO();

            // クライアントＩＤ
            endReqBO.setClientId(req.getClientId());
            // 電文ＩＤ
            endReqBO.setMessageId(req.getMessageId());
            // 東西ＯＰＣ識別ＣＤ
            endReqBO.setOpcSbtCd(req.getSelectOpcSbtCd());
            // ユーザＩＤ
            endReqBO.setUserId(req.getUserId());
            // 個人ユーザＩＤ
            endReqBO.setPersonalUserId(req.getPersonalUserId());
            // 個人氏名（漢字）
            endReqBO.setPersonalUserName(null);
            // 会社
            endReqBO.setCompanyNm(null);
            // 部署
            endReqBO.setBusyoNm(null);
            // 端末管理ＩＤ
            endReqBO.setTermId("300.300.300.300");
            // ユーザ区分コード
            endReqBO.setUserKbnCd(11);
            // 送信元機能ＩＤ
            endReqBO.setSenderFunctionId("M0101");
            // 送信元機能名
            endReqBO.setSenderFunctionName("オペレータ初動サポート一覧");
            // 送信元ＩＰアドレス
            endReqBO.setSenderIpAddress(req.getSenderIpAddress());
            // 処理結果
            endReqBO.setProcessResult(null);
            // メッセージＩＤ
            endReqBO.setDialogMessageId(null);
            // メッセージ
            endReqBO.setDialogMessage(null);
            // 発生時刻 AbstractCsMessageコンストラクタで設定
            // ログトレースキー
            endReqBO.setLogTraceKey(req.getLogTraceKey());
            // セッションＩＤ
            endReqBO.setSessionId(null);
            // 画面ＩＤ
            DecimalFormat format = new DecimalFormat("0000000000000000");
            String strKanniId = format.format(delKanniSikiiId);
            endReqBO.setGamenId("M020200" + strKanniId.substring(strKanniId.length() - 6));
            // 保守Ｗｅｂ識別フラグ
            endReqBO.setHwebFlg(0);

            // パラメーター格納
            context.put(RegIntMeasDispEndReqMsgBO.PARAM_KEY, endReqBO);
            // 定間隔計測停止を呼出す
            RegIntMeasEndReqBC endReqBC = new RegIntMeasEndReqBC(context);
            endReqBC.action();
        }

        // 簡易しきい値レコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockKanniThrhldDAO(req.getUserId());
        List result = null;
        // ロックリクエストに簡易しきい値管理IDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO();
        lockReq.setLockId(delKanniSikiiId);

        // 簡易しきい値レコードロック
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
            res.setProcResult(OpeFstActSptListDelResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // 簡易しきい値削除(DELETE)
        WhereClause whereClause = new WhereClause();
        HintClause hintClauseDel = new HintClause();

        hintClauseDel.setAccessPath("INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_P)");
        hintClauseDel.setComment(DBUtil.createDelHintComment(PROGRAM_NAME));
        whereClause.longColumn("A_KANNI_SHIKII_ID").equal(delKanniSikiiId);

        SimpleSQLExecuter.delete(conn, "E_KANNI_THRHLD", whereClause, hintClauseDel);

        // 結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] 対応分類条件削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListDelResBO deleteTaiouJoken(DBConnection conn, OpeFstActSptListDelReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListDelResBO res = new OpeFstActSptListDelResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setDelDataTaioubunrui(req.getDelDataTaioubunrui());
        res.setDelListTaioubunruiJoken(req.getDelListTaioubunruiJoken());
        res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // 対応分類名称（親）レコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockTaioubunruiMeiDAO(req.getUserId());
        List result = null;
        // ロックリクエストに親の対応分類CDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO();
        lockReq.setLockId(req.getDelDataTaioubunrui().getTaioubunruiCd());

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
            res.setProcResult(OpeFstActSptListDelResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        List delKeyList = req.getDelListTaioubunruiJoken();
        List delResultList = new ArrayList();
        int delCount = 0;
        for (int i = 0; i < delKeyList.size(); i++) {
            // 削除対象キーリストの削除対象キーをリクエストBOに設定
            OpeFstActSptListTaioubunruiJokenListBO delKeyData =
                (OpeFstActSptListTaioubunruiJokenListBO) delKeyList.get(i);
            OpeFstActSptListTaioubunruiJokenListBO delResultData = delKeyData;

            // 対応分類設定条件削除(DELETE)
            WhereClause whereClause = new WhereClause();
            HintClause hintClauseDel = new HintClause();

            hintClauseDel.setAccessPath("INDEX(E_TAIOUBUNRUI_SET_JO E_TAIOUBUNRUI_SET_JO_N2)");
            hintClauseDel.setComment(DBUtil.createDelHintComment(PROGRAM_NAME));
            whereClause.longColumn("A_TAIOUBUNRUI_JOKEN_ID").equal(delKeyData.getTaioubunruiJokenId());

            delCount = SimpleSQLExecuter.delete(conn, "E_TAIOUBUNRUI_SET_JO", whereClause, hintClauseDel);
            if (delCount <= 0) {
                delResultData.setDelFlg(false);
            } else {
                delResultData.setDelFlg(true);
            }
            delResultList.add(delResultData);
        }

        // 検索結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] アラーム条件削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListDelResBO deleteNoticeJoken(DBConnection conn, OpeFstActSptListDelReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListDelResBO res = new OpeFstActSptListDelResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setDelDataSysalm(req.getDelDataSysalm());
        res.setDelListSysalmJoken(req.getDelListSysalmJoken());
        res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // アラーム（親）レコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockSyalmDAO(req.getUserId());
        List result = null;
        // ロックリクエストに親のアラームIDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO();
        lockReq.setLockId(req.getDelDataSysalm().getAlmID());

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
            // 削除済(存在なし)エラー
            res.setProcResult(OpeFstActSptListDelResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        List delKeyList = req.getDelListSysalmJoken();
        List delResultList = new ArrayList();
        int delCount = 0;
        for (int i = 0; i < delKeyList.size(); i++) {
            // 削除対象キーリストの削除対象キーをリクエストBOに設定
            OpeFstActSptListNoticeInfoJokenListBO delKeyData =
                (OpeFstActSptListNoticeInfoJokenListBO) delKeyList.get(i);
            OpeFstActSptListNoticeInfoJokenListBO delResultData = delKeyData;

            // アラーム設定条件削除(DELETE)
            WhereClause whereClause = new WhereClause();
            HintClause hintClauseDel = new HintClause();

            hintClauseDel.setAccessPath("INDEX(E_SYALM_SET_JO E_SYALM_SET_N1)");
            hintClauseDel.setComment(DBUtil.createDelHintComment(PROGRAM_NAME));
            whereClause.longColumn("A_ALM_SET_JO_ID").equal(delKeyData.getAlmSetJoId());

            delCount = SimpleSQLExecuter.delete(conn, "E_SYALM_SET_JO", whereClause, hintClauseDel);
            if (delCount <= 0) {
                delResultData.setDelFlg(false);
            } else {
                delResultData.setDelFlg(true);
            }
            delResultList.add(delResultData);
        }

        // 結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_OK);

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
 * $Log: OpeFstActSptListDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
