package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

// CWK2-0306SI4 追加開始
import java.math.BigDecimal;
// CWK2-0306SI4 追加終了
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.KekkaConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryTimeoutNoticeBO;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.CheckInfoCollectReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 診断情報収集リトライタイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/05/29 CWK2-0306 SI4 対応。
 *            2006/06/22 CWK2-0246 PT2 対応。
 *            2006/09/20 CWK2-0100 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/05/29 野崎 啓史 CWK2-0306 SI4 バグ修正
 * @author 2006/06/22 野崎 啓史 CWK2-0246 PT2 故障対応
 * @author 2006/09/20 野崎 啓史 CWK2-0100 FC2 故障対応
 */
public final class CheckInfoCollectRetryTimeoutBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectRetryTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1856";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "診断情報収集リトライタイムアウト処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CheckInfoCollectRetryTimeoutBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoCollectRetryTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectRetryTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckInfoCollectRetryTimeoutBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeStartLog(FUNCTION_NAME, message.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeEndLog(FUNCTION_NAME, message.getUserId());
    }

    /**
     * <p>[概 要] 診断情報収集応答タイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        RetryTimeoutNoticeBO timeoutBO = (RetryTimeoutNoticeBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("リトライタイムアウト通知電文：" + timeoutBO);
        }

        String sotiId;
        // CWK2-0306SI4 追加開始
        int dtDiFlg;
        // CWK2-0306SI4 追加終了

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // CWK2-0306SI4 修正開始
            // 診断情報取得依頼から監視装置ID取得
            // if ((sotiId = getMonitorEquipId(conn, timeoutBO.getTaskId())) != null) {
            Map map;
            if ((map = getMonitorEquipId(conn, timeoutBO.getTaskId())) != null) {
                sotiId = (String)map.get("A_SOTI_ID");
                dtDiFlg = ((BigDecimal)map.get("A_DT_DI_FLG")).intValue();
            // CWK2-0306SI4 修正終了
                // 診断情報取得依頼が存在する場合

                // 診断情報採取要求電文作成
                CheckInfoCollectReqBO sendBO = new CheckInfoCollectReqBO();
                // RE・UA 番号
                sendBO.setReUaNo(new REUANo((short)timeoutBO.getReUaNo()));
                // チャネル番号
                sendBO.setChNo(new ChNo(timeoutBO.getChNo()));

                // ※処理番号、テキスト管理番号は電文生成時のデフォルト値を使用

                try {

                    if (MHH.isDebug()) {
                        MHH.debug("診断情報採取要求電文：" + sendBO);
                    }

                    // 電文送信
                    sendToMureIndirectly(timeoutBO.getCenterDivId(), sendBO);

                    // 送信正常
                    // 応答受信タイムアウト通知電文作成
                    ReplyRecvTimeoutNoticeBO replyTimeoutBO = new ReplyRecvTimeoutNoticeBO();
                    replyTimeoutBO.setUserId(timeoutBO.getUserId());
                    replyTimeoutBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
                    replyTimeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_CHECK);
                    replyTimeoutBO.setCenterDivId(timeoutBO.getCenterDivId());
                    replyTimeoutBO.setXferId(timeoutBO.getXferId());
                    replyTimeoutBO.setXferuaNo(timeoutBO.getReUaNo());
                    replyTimeoutBO.setSotiId(sotiId);
                    replyTimeoutBO.setSerialChNo(timeoutBO.getChNo());
                    replyTimeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
                    replyTimeoutBO.setTimeoutBC(new CheckInfoCollectReplyTimeoutBT());
                    context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, replyTimeoutBO);

                    // 応答受信タイマ依頼処理
                    IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
                    bc.action();

                    // 戻り値取得
                    String taskId = replyTimeoutBO.getTaskId();

                    // 診断情報取得依頼更新
                    updateCheckInfoGetReq(conn, sotiId, taskId);

                } catch (ComwareEisConnectionException connEx) {
                    // 送信異常の場合

                    // 監視装置情報取得
                    CheckInfoCollectMonitorEquipInfoGetBO condBO = new CheckInfoCollectMonitorEquipInfoGetBO();
                    condBO.setShoriKbn(CheckInfoCollectMonitorEquipInfoGetBO.SQL_NGUPD);
                    condBO.setSotiId(sotiId);
                    Iterator it = new CheckInfoCollectMonitorEquipInfoGetDAO
                                      (timeoutBO.getUserId()).select(conn, condBO).iterator();

                    if (!it.hasNext()) {
                        // 監視装置情報が取得できない場合
                        // エラーログ出力
                        CheckInfoCollectLogUtil.writeDBErrorLog(timeoutBO.getUserId(),
                                        "E_SOTI, E_XFER, E_KIKIBILL, E_SITEN, E_EIGYO, E_SC F"
                                        + ", E_STFOOR, E_SISNKAI, E_SISNKAI, E_SISNJGSH",
                                        "A_SOTI_ID = " + condBO.getSotiId());
                        // 処理終了
                        return;
                    }

                    CheckInfoCollectMonitorEquipInfoGetBO equipBO = (CheckInfoCollectMonitorEquipInfoGetBO)it.next();
                    if (MHH.isDebug()) {
                        MHH.debug("監視装置情報：" + equipBO);
                    }

                    // 診断テーブル異常登録
                    // CWK2-0306SI4 修正開始
                    // insertCheckCommTrbl(conn, timeoutBO, equipBO);
                    insertCheckCommTrbl(conn, timeoutBO, equipBO, dtDiFlg);
                    // CWK2-0306SI4 修正終了

                    // 診断情報取得依頼削除
                    // CWK2-0246PT2 修正開始
                    // deleteCheckInfoGetReq(conn, sotiId);
                    deleteCheckInfoGetReq(conn, timeoutBO.getTaskId());
                    // CWK2-0246PT2 修正終了

                    // CWK2-0100FC2 修正行
                    //writeFatalErrorLog(timeoutBO.getUserId(), CheckInfoCollectLogUtil.ERR_COMMUNICATION,
                    writeWarningLog(timeoutBO.getUserId(), CheckInfoCollectLogUtil.ERR_COMMUNICATION,
                                    new String[] {"通信サーバ～ＭＵＲＥ"}, connEx);

                }
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 診断情報取得依頼の監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param taskId タスクID
     * @return 診断情報取得依頼情報。診断情報取得依頼が存在しない場合はnull
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    // CWK2-0306SI4 修正開始
    // private String getMonitorEquipId(DBConnection conn, String taskId) throws SQLException {
    private Map getMonitorEquipId(DBConnection conn, String taskId) throws SQLException {
    // CWK2-0306SI4 修正終了

        SelectClause select = new SelectClause();
        select.column("A_SOTI_ID");
        // CWK2-0306SI4 追加開始
        select.column("A_DT_DI_FLG");
        // CWK2-0306SI4 追加終了
        WhereClause where = new WhereClause();
        where.stringColumn("A_TASK_ID").equal(taskId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        // CWK2-0306SI4 修正開始
        // String sotiId = null;
        Map map = null;
        // CWK2-0306SI4 修正終了
        Iterator it = SimpleSQLExecuter.select(conn, "E_SINDAN_REQ", select, where, hint).iterator();
        if (it.hasNext()) {
            // CWK2-0306SI4 修正開始
            // sotiId = (String)((Map)it.next()).get("A_SOTI_ID");
            map = (Map)it.next();
            // CWK2-0306SI4 修正終了
        }

        // CWK2-0306SI4 修正開始
        // return sotiId;
        return map;
        // CWK2-0306SI4 修正終了
    }

    /**
     * <p>[概 要] 診断情報取得依頼テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param taskId タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateCheckInfoGetReq(DBConnection conn, String sotiId, String taskId) throws SQLException {

        UpdateClause update = new UpdateClause();
        update.stringColumn("A_TASK_ID").setValue(taskId);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        SimpleSQLExecuter.update(conn, "E_SINDAN_REQ", update, where, hint, true);

    }

    /**
     * <p>[概 要] 診断テーブルに異常として登録します。</p>
     * <p>[詳 細] エラーCD「MURE通信異常」として登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param timeoutBO リトライタイムアウト通知電文
     * @param equipBO 監視装置情報
     * @param dtDiFlg DT/DIフラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertCheckCommTrbl(DBConnection conn, RetryTimeoutNoticeBO timeoutBO,
            // CWK2-0306SI4 修正開始
            //                            CheckInfoCollectMonitorEquipInfoGetBO equipBO) throws SQLException {
            CheckInfoCollectMonitorEquipInfoGetBO equipBO, int dtDiFlg) throws SQLException {
            // CWK2-0306SI4 修正終了

        CheckEntryBO istBO = new CheckEntryBO();
        // 処理区分
        istBO.setShoriKbn(CheckEntryBO.SQL_NGUPD);
        // 診断ＩＤ
        istBO.setSindanId(OracleSequenceGenerator.nextLongValue(conn, "A_SINDAN_ID_SEQ"));
        // ブロック支店ＣＤ
        istBO.setSitenCd(equipBO.getSitenCd());
        // ブロック支店履歴ＩＤ
        istBO.setSitenRid(equipBO.getSitenRid());
        // 県域支店ＣＤ
        istBO.setEigyoCd(equipBO.getEigyoCd());
        // 県域支店履歴ＩＤ
        istBO.setEigyoRid(equipBO.getEigyoRid());
        // サービスセンタＣＤ
        istBO.setScCd(equipBO.getScCd());
        // サービスセンタ履歴ＩＤ
        istBO.setScRid(equipBO.getScRid());
        // ビルＩＤ
        istBO.setBillId(equipBO.getBillId());
        // ビル履歴ＩＤ
        istBO.setBillRid(equipBO.getBillRid());
        // 設置フロアＣＤ
        istBO.setFloorCd(equipBO.getFloorCd());
        // 設置フロア名称
        istBO.setFloorNm(equipBO.getFloorNm());
        // 監視装置ＩＤ
        istBO.setSotiId(equipBO.getSotiId());
        // 監視装置履歴ＩＤ
        istBO.setKsouchiRid(equipBO.getKsouchiRid());
        // 資産管理会社履歴ＩＤ（ビル）
        istBO.setSisnkaiBkRid(equipBO.getSisnkaiBkRid());
        // 資産管理会社履歴ＩＤ（装置）
        istBO.setSisnkaiSoRid(equipBO.getSisnkaiSoRid());
        // 資産管理事業所履歴ＩＤ
        istBO.setSisnjgshRid(equipBO.getSisnjgshRid());
        // 診断情報取得日時
        // (システム番号)
        // 遠隔試験管理ＩＤ
        //（未設定）
        // ＲＥ・ＵＡ番号
        istBO.setReUaNo(equipBO.getXferuaNo());
        // シリアルチャネル番号
        istBO.setSerialChNo(equipBO.getSerialChNo());
        // 予備
        //（未設定）
        // 時計情報
        //（システム番号）
        // 処理番号
        istBO.setShoriNo(timeoutBO.getShoriNo());
        // テキスト管理番号
        istBO.setTextNo(0);
        // 継続フラグ
        istBO.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
        // 識別フラグ
        // CWK2-0306SI4 修正開始
        // istBO.setSikibetuFlg(SikibetuFlgConstants.TROUBLE_CHECK);
        istBO.setSikibetuFlg(dtDiFlg == CheckGetReqGroup.DTDI_FLG_ON
                ? SikibetuFlgConstants.REMOTE_TEST_CHECK : SikibetuFlgConstants.TROUBLE_CHECK);
        // CWK2-0306SI4 修正終了
        // 診断情報１
        //（未設定）
        // 診断情報２
        //（未設定）
        // 診断グループ識別
        istBO.setShindanG(OracleSequenceGenerator.nextStringValue(conn, "A_SHINDAN_G_SEQ", 12));
        // 装置番号
        istBO.setSouchiNo("00");
        // 結果
        istBO.setKekka(KekkaConstants.ERROR);
        // エラーＣＤ
        istBO.setErrorCd(ErrorCdConstants.MURE_COMM_ERROR);
        // CWK2-0306SI4 修正開始
        // 子監視装置ＩＤ
        // //（未設定）
        istBO.setKoSotiId(equipBO.getSotiId());
        // 子監視装置履歴ＩＤ
        // //（未設定）
        istBO.setKoSotiRid(equipBO.getKsouchiRid());
        // CWK2-0306SI4 修正終了
        // レコード更新日時
        //（システム日付）
        // レコード更新者
        istBO.setRecUpdateId(FUNCTION_ID);

        new CheckEntryDAO(timeoutBO.getUserId()).insert(conn, istBO);
    }

// CWK2-0246PT2 修正開始
//    /**
//     * <p>[概 要] 診断情報取得依頼テーブルから削除します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn DBコネクション
//     * @param sotiId 監視装置ID
//     * @throws SQLException データベースアクセスエラーが発生した場合
//     */
//    private void deleteCheckInfoGetReq(DBConnection conn, String sotiId) throws SQLException {
//
//        WhereClause where = new WhereClause();
//        where.stringColumn("A_SOTI_ID").equal(sotiId);
//
//        HintClause hint = new HintClause();
//        hint.setComment(HINT_DEL);
//
//        SimpleSQLExecuter.delete(conn, "E_SINDAN_REQ", where, hint);
//
//    }
    /**
     * <p>[概 要] 診断情報取得依頼テーブルから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param taskId タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteCheckInfoGetReq(DBConnection conn, String taskId) throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_TASK_ID").equal(taskId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        SimpleSQLExecuter.delete(conn, "E_SINDAN_REQ", where, hint);

    }
// CWK2-0246PT2 修正終了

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
 * $Log: CheckInfoCollectRetryTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
