package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0247PT2 追加開始
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
// CWK2-0247PT2 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.KekkaConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
// CWK2-0247PT2 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0247PT2 追加終了
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.CheckInfoCollectReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 診断情報収集要求電文送信処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/05/26 CWK2-0306 SI4 対応。
 *            2006/06/14 CWK2-0168 PT2 対応。
 *            2006/06/22 CWK2-0247 PT2 対応。
 *            2006/09/20 CWK2-0100 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/05/26 野崎 啓史 CWK2-0306 SI4 バグ修正
 * @author 2006/06/14 野崎 啓史 CWK2-0168 PT2 故障対応
 * @author 2006/06/22 野崎 啓史 CWK2-0247 PT2 故障対応
 * @author 2006/09/20 野崎 啓史 CWK2-0100 FC2 故障対応
 */
public final class CheckInfoCollectReqMessageSendBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectReqMessageSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1856";

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "診断情報収集要求電文送信処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoCollectReqMessageSendBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CheckInfoCollectReqMessageSendBC";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

// CWK2-0247PT2 追加開始
    /**
     * シリアルチャンネル番号がNULLの場合のメッセージIDです。
     */
    private static final String INFO_CHNO_NULL = "LC09001";
// CWK2-0247PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectReqMessageSendBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckInfoCollectReqMessageSendBC(BusinessComponentContext context) {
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

        CheckGetReqBO req = (CheckGetReqBO)context.get(CheckGetReqBO.PARAM_KEY);

        CheckInfoCollectLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 診断情報収集要求電文送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 診断取得依頼取得
        CheckGetReqBO reqBO = (CheckGetReqBO)context.get(CheckGetReqBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("診断取得依頼：" + reqBO);
        }

        try {

            CheckInfoCollectMonitorEquipInfoGetDAO getDAO
                        = new CheckInfoCollectMonitorEquipInfoGetDAO(reqBO.getUserId());

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
// CWK2-0168PT2 修正開始
//            for (int i = 0; i < reqBO.getGroupList().length; i++) {
//
//                CheckGetReqGroup group = reqBO.getGroupList()[i];
                CheckGetReqGroup group = reqBO.getGroupList()[((Integer)context
                        .get(CheckInfoCollectAlarmInfoAcceptBT.GROUPINDEXKEY)).intValue()];
// CWK2-0168PT2 修正終了
                if (group.getReqFlg() == CheckGetReqGroup.REQ_FLG_NG) {
                    // 要求可否が「否」の場合
                    // 次レコードへ
// CWK2-0168PT2 修正開始
//                    continue;
                    return;
// CWK2-0168PT2 修正終了
                }

                // 監視装置情報取得
                CheckInfoCollectMonitorEquipInfoGetBO condBO = new CheckInfoCollectMonitorEquipInfoGetBO();
                condBO.setShoriKbn(CheckInfoCollectMonitorEquipInfoGetBO.SQL_NGUPD);
                condBO.setSotiId(group.getSotiId());
                Iterator it = getDAO.select(conn, condBO).iterator();

                if (!it.hasNext()) {
                    // 監視装置情報が取得できない場合
                    // エラーログ出力
                    CheckInfoCollectLogUtil.writeDBErrorLog(reqBO.getUserId(),
                                    "E_SOTI, E_XFER, E_KIKIBILL, E_SITEN, E_EIGYO, E_SC F"
                                    + ", E_STFOOR, E_SISNKAI, E_SISNKAI, E_SISNJGSH",
                                    "A_SOTI_ID = " + group.getSotiId());
                    // 処理終了
                    return;
                }

                CheckInfoCollectMonitorEquipInfoGetBO equipBO = (CheckInfoCollectMonitorEquipInfoGetBO)it.next();
                if (MHH.isDebug()) {
                    MHH.debug("監視装置情報：" + equipBO);
                }

                // 診断情報採取要求電文作成
                CheckInfoCollectReqBO sendBO = new CheckInfoCollectReqBO();
                // RE・UA 番号
                sendBO.setReUaNo(new REUANo((short)equipBO.getXferuaNo()));
                // チャネル番号
                sendBO.setChNo(new ChNo(equipBO.getSerialChNo()));

                // CWK2-0247PT2 追加開始
                if (equipBO.getSerialChNo() == NullValueConstants.INT_NULL) {
                    // INFOログ出力
                    InformationLogHelper infoLogHelper = new InformationLogHelper();
                    infoLogHelper.setExecutorName(FUNCTION_NAME);
                    infoLogHelper.setUserId(reqBO.getUserId());
                    infoLogHelper.setMessageId(INFO_CHNO_NULL);
                    infoLogHelper.setMessageValues(new Object[]{equipBO.getSotiId()});
                    infoLogHelper.writeLog();

                    // 診断情報取得依頼削除
                    deleteCheckInfoGetReq(conn, equipBO.getSotiId());
                    return;
                }
                // CWK2-0247PT2 追加終了

                // ※処理番号、テキスト管理番号は電文生成時のデフォルト値を使用

                try {

                    if (MHH.isDebug()) {
                        MHH.debug("診断情報採取要求電文：" + sendBO);
                    }

// CWK2-0168PT2 修正開始
//                    // 電文送信
//                    sendToMureIndirectly(equipBO.getCenterDivId(), sendBO);
                    Boolean mureSendFlg = (Boolean)context.get(CheckInfoCollectAlarmInfoAcceptBT.MURESENDFLG);
                    if (mureSendFlg == null || !mureSendFlg.booleanValue()) {
                        // 電文送信
                        sendToMureIndirectly(equipBO.getCenterDivId(), sendBO);
                        context.put(CheckInfoCollectAlarmInfoAcceptBT.MURESENDFLG, new Boolean(true));
                    }
// CWK2-0168PT2 修正終了
                    // 送信正常
                    // 応答受信タイムアウト通知電文作成
                    ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
                    timeoutBO.setUserId(reqBO.getUserId());
                    timeoutBO.setOpcSbtCd(reqBO.getOpcSbtCd());
                    timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_CHECK);
                    timeoutBO.setCenterDivId(equipBO.getCenterDivId());
                    timeoutBO.setXferId(equipBO.getXferId());
                    timeoutBO.setXferuaNo(equipBO.getXferuaNo());
                    timeoutBO.setSotiId(equipBO.getSotiId());
                    timeoutBO.setSerialChNo(equipBO.getSerialChNo());
                    timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
                    timeoutBO.setTimeoutBC(new CheckInfoCollectReplyTimeoutBT());
                    context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                    // 応答受信タイマ依頼処理
                    IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
                    bc.action();

                    // 戻り値取得
                    String taskId = timeoutBO.getTaskId();

                    // 診断情報取得依頼更新
                    updateCheckInfoGetReq(conn, group.getSotiId(), taskId);

                } catch (ComwareEisConnectionException connEx) {
                    // 送信異常の場合

                    // 診断テーブル異常登録
                    // CWK2-0306SI4 修正開始
                    // insertCheckCommTrbl(conn, reqBO, equipBO, sendBO);
                    insertCheckCommTrbl(conn, reqBO, equipBO, sendBO, group.getDtDiFlg());
                    // CWK2-0306SI4 修正終了

                    // 診断情報取得依頼削除
                    deleteCheckInfoGetReq(conn, group.getSotiId());

                    // CWK2-0100FC2 修正行
                    //writeFatalErrorLog(reqBO.getUserId(), CheckInfoCollectLogUtil.ERR_COMMUNICATION,
                    writeWarningLog(reqBO.getUserId(), CheckInfoCollectLogUtil.ERR_COMMUNICATION,
                                    new String[] {"通信サーバ～ＭＵＲＥ"}, connEx);

                }
// CWK2-0168PT2 削除開始
//            }
// CWK2-0168PT2 削除終了
        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        }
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
     * @param reqBO 診断取得依頼
     * @param equipBO 監視装置情報
     * @param sendBO 診断情報採取要求電文
     * @param dtDiFlg DT/DIフラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertCheckCommTrbl(DBConnection conn, CheckGetReqBO reqBO,
                                       CheckInfoCollectMonitorEquipInfoGetBO equipBO,
                                       // CWK2-0306SI4 修正開始
                                       // CheckInfoCollectReqBO sendBO) throws SQLException {
                                       CheckInfoCollectReqBO sendBO, int dtDiFlg) throws SQLException {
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
        istBO.setShoriNo(sendBO.getShoriNo().toDBValue());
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

        new CheckEntryDAO(reqBO.getUserId()).insert(conn, istBO);
    }

    /**
     * <p>[概 要] 診断情報取得依頼テーブルから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteCheckInfoGetReq(DBConnection conn, String sotiId) throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        SimpleSQLExecuter.delete(conn, "E_SINDAN_REQ", where, hint);

    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        CheckGetReqBO req = (CheckGetReqBO)context.get(CheckGetReqBO.PARAM_KEY);

        CheckInfoCollectLogUtil.writeEndLog(FUNCTION_NAME, req.getUserId());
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
 * $Log: CheckInfoCollectReqMessageSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
