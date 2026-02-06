package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.mure.AutoRemoteTestCheckInfoExtrReqBO;
import jp.co.ntt_f.ops.message.eis.mure.AutoRemoteTestEndBO;
import jp.co.ntt_f.ops.message.eis.mure.items.TextNo;
import jp.co.ntt_f.ops.message.eis.node.AutoRemoteTestCollectEndBO;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.ShindanG;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
// CWK2-0113MA 追加開始
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
// CWK2-0113MA 追加終了
// CWK2-0122FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;


/**
 * <p>[概 要] 自動遠隔試験終了応答処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動遠隔試験終了応答処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/04 CWK2-0113 MA 対応。
 *            2006/09/15 CWK2-0099 FC2, CWK2-0122 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/09/04 野崎 啓史 CWK2-0113 MA 故障対応
 * @author 2006/09/15 野崎 啓史 CWK2-0099 FC2, CWK2-0122 FC2 故障対応
 */
final class AutoRemoteTestEndReplyBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestEndReplyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1858";

    /**
     * 実行機能名（処理名）：自動遠隔試験終了応答処理
     */
    private static final String FUNCTION_NAME = "自動遠隔試験終了応答処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 該当データなしのメッセージIDです。
     */
    private static final String ERR_NOTFOUND = "LZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AutoRemoteTestEndReplyBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestEndReplyBC";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    // CWK2-0113MA 追加開始
    /**
     * ヒント句（UPDATE）です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);
    // CWK2-0113MA 追加終了

    /**
     * テキスト管理番号です。
     */
    private static final String INIT_COLLECT = "0";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestEndReplyBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestEndReplyBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractMureMessage req = (AbstractMureMessage) context
        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 自動遠隔試験応答電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage = (IValidatable) context
        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (!receivedMessage.isValid()) {
            // 不正電文の場合は処理異常ログを出力し処理終了
            writeErrorLogMsg(FUNCTION_NAME, ((AutoRemoteTestEndBO) receivedMessage).getUserId(),
                ERR_ABNORMAL_MSG_RECEIPT, null);
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 自動遠隔試験終了応答処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験終了応答処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験終了応答処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 自動遠隔試験終了応答電文取得
        AutoRemoteTestEndBO recvBO = (AutoRemoteTestEndBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験終了応答電文：" + recvBO.toString());
        }

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 情報転送装置を取得
            List infoTransEquip = selectInfoTransEquipTableGet(conn, recvBO);

            // 該当データなしの場合
            if (infoTransEquip.isEmpty()) {

                String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置ID
                int reUANo = recvBO.getReUaNo().getValue();                 // RE・UA 番号

                // エラーログ出力
                String table = "E_XFER";
                StringBuffer key = new StringBuffer();
                key.append("A_CENTER_DIV_ID = ");
                key.append(centerDivId);
                key.append(", A_XFERUA_NO = ");
                key.append(reUANo);
                key.append(", A_GENYOU_FLG = 1");
                // CWK2-0122FC2 修正開始
                //writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(), ERR_NOTFOUND,
                //        new Object[] {table, key.toString()});
                writeWarningLogMsg(FUNCTION_NAME, recvBO.getUserId(), ERR_NOTFOUND,
                        new Object[] {table, key.toString()});
                // CWK2-0122FC2 修正終了

                throw new EscapeBusinessComponentException();
            }

            // 情報転送装置情報
            InfoTransEquipTableGetBO equipBO = (InfoTransEquipTableGetBO)infoTransEquip.get(0);

            // 診断情報有無が「あり」の場合
            if (recvBO.getSindanUmFlg().isAri()) {

                // 自動遠隔試験スケジュールを更新する。
                updateAutoRemoteTestScdul(conn, recvBO, SknJisCdConstants.CHECK_ON);

                // 自動遠隔試験診断情報採取要求を送信する。
                sendAutoRemoteTestCheckInfoExtr(conn, recvBO, context, equipBO);

            } else if (recvBO.getSindanUmFlg().isNasi()) {

                // 自動遠隔試験スケジュールを更新する。
                updateAutoRemoteTestScdul(conn, recvBO, SknJisCdConstants.TEST_ON);

                // 自動遠隔収集終了を送信する。
                sendAutoRemoteTestCollectEnd(recvBO, equipBO);

            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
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

        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 自動遠隔試験診断情報採取電文の送信を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験終了応答電文
     * @param context コンテキスト
     * @param equipBO 情報転送装置情報
     * @throws SQLException 自動遠隔試験スケジュールの更新に失敗した場合
     * @throws BusinessComponentException 応答受信タイマ依頼処理に失敗した場合
     * @throws EscapeBusinessComponentException 応答受信タイマ依頼処理に失敗した場合
     */
    private void sendAutoRemoteTestCheckInfoExtr(
            DBConnection conn,
            AutoRemoteTestEndBO recvBO, BusinessComponentContext context, InfoTransEquipTableGetBO equipBO)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        try {

            // 自動遠隔試験診断情報採取要求電文作成
            AutoRemoteTestCheckInfoExtrReqBO sendMureBO =
                new AutoRemoteTestCheckInfoExtrReqBO();

            // RE・UA 番号
            sendMureBO.setReUaNo(recvBO.getReUaNo());

            // チャネル番号
            sendMureBO.setChNo(recvBO.getChNo());

            // 処理番号
            sendMureBO.setShoriNo(new ShoriNo((byte)0x30));

            // テキスト管理番号
            sendMureBO.setTextNo(new TextNo(INIT_COLLECT));

            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験診断情報採取要求電文：" + sendMureBO.toString());
            }

            // MURE/IMREへ電文送信
            sendToMureIndirectly(recvBO.getCenterDivId().getValue(), sendMureBO);

            // 送信正常
            // 応答受信タイムアウト通知電文作成
            ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
            timeoutBO.setUserId(recvBO.getUserId());
            timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
            timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_AUTO_REMOTE_CHECK);
            timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
            timeoutBO.setXferId(equipBO.getXferId());
            timeoutBO.setXferuaNo(recvBO.getReUaNo().getValue());
            timeoutBO.setSerialChNo(recvBO.getChNo().toDBValue());
            timeoutBO.setShoriNo(recvBO.getShoriNo().toDBValue());
            timeoutBO.setAutoRemId(equipBO.getAutoRemId());
            timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
            timeoutBO.setTimeoutBC(new AutoRemoteTestReplyTimeoutBC());
            context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

            // 応答受信タイマ依頼処理
            IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
            bc.action();

            // CWK2-0113MA 追加開始
            updateRequest(conn, equipBO.getAutoRemId());
            // CWK2-0113MA 追加終了

        } catch (ComwareEisConnectionException e) {

            // CWK2-0099FC2 修正行
            //writeFatalErrorLog(recvBO.getUserId(),
            writeWarningLog(recvBO.getUserId(),
                    ERR_COMMUNICATION,
                    new String[] {"通信サーバ～ＭＵＲＥ"},
                    e);

            // 自動遠隔試験スケジュールを更新する
            updateAutoRemoteTestScdulTrbl(conn, recvBO);

            // 要求管理削除
            deleteReqManage(conn, equipBO.getAutoRemId());

        }
    }


    /**
     * <p>[概 要] 自動遠隔試験収集終了電文の送信を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param recvBO 自動遠隔試験終了応答電文
     * @param equipBO 情報転送装置情報
     * @throws BusinessComponentException 自動遠隔試験収集終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験収集終了処理の実行に失敗した場合
     */
    private void sendAutoRemoteTestCollectEnd(AutoRemoteTestEndBO recvBO, InfoTransEquipTableGetBO equipBO)
                               throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // 自動遠隔試験収集終了電文作成
            AutoRemoteTestCollectEndBO sendBO = new AutoRemoteTestCollectEndBO();

            // 返却電文の編集
            String billId = equipBO.getBillId();
            String xferId = equipBO.getXferId();

            sendBO.setBillId(new BillId(billId));
            sendBO.setXferId(new XferId(xferId));
            sendBO.setSotiId(SotiId.NULL);
            sendBO.setShindanG(ShindanG.NULL);
            sendBO.setClockInfo(recvBO.getClockInfo());
            sendBO.setErrCd(recvBO.getErrCd());
            sendBO.setSerialChNo(new SerialChNo(recvBO.getChNo().toSerialChNo()));
            sendBO.setSindanUmFlg(recvBO.getSindanUmFlg());

            // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
            // 取得します。
            sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());

            // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
            sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
            sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験収集終了電文：" + sendBO.toString());
            }
            // 業務サーバへ電文を送信
            sendToOperationServer(sendBO);

        } catch (ComwareEisConnectionException e) {

            // CWK2-0099FC2 修正行
            //writeFatalErrorLog(recvBO.getUserId(),
            writeErrorLog(recvBO.getUserId(),
                    ERR_COMMUNICATION,
                    new String[] {"通信サーバ～業務サーバ"},
                    e);

            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 自動遠隔試験スケジュールの更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験終了応答電文
     * @param sknjisCd 試験状態
     * @return 更新件数
     * @throws SQLException 自動遠隔試験スケジュールの更新に失敗した場合
     */
    private int updateAutoRemoteTestScdul(
            DBConnection conn,
            AutoRemoteTestEndBO recvBO,
            int sknjisCd)
    throws SQLException {

        AutoRemoteTestScdulUpdBO scdulUpdBO = new AutoRemoteTestScdulUpdBO();

        String centerDivId = recvBO.getCenterDivId().getValue();
        String sknKekka = recvBO.getTestResultInfo().getValue();
        int reUANo = recvBO.getReUaNo().getValue();
        int serialChNo = recvBO.getChNo().toDBValue();

        scdulUpdBO.setSknjisCd(sknjisCd);
        scdulUpdBO.setSknKekka(sknKekka);
        scdulUpdBO.setCenterDivId(centerDivId);
        scdulUpdBO.setXferuaNo(reUANo);
        scdulUpdBO.setSerialChNo(serialChNo);
        scdulUpdBO.setRecUpdateId(FUNCTION_ID);

        AutoRemoteTestScdulUpdDAO scdulUpdDAO =
                new AutoRemoteTestScdulUpdDAO(recvBO.getUserId());

        return scdulUpdDAO.update(conn, scdulUpdBO, true);

    }


    /**
     * <p>[概 要] 自動遠隔試験スケジュールの異常更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験終了応答電文
     * @return 更新件数
     * @throws SQLException 自動遠隔試験スケジュールの異常更新に失敗した場合
     */
    private int updateAutoRemoteTestScdulTrbl(
            DBConnection conn,
            AutoRemoteTestEndBO recvBO)
    throws SQLException {

        AutoRemoteTestScdulTrblUpdBO scdulTrblUpdBO = new AutoRemoteTestScdulTrblUpdBO();

        String centerDivId = recvBO.getCenterDivId().getValue();
        int reUANo = recvBO.getReUaNo().getValue();
        int serialChNo = recvBO.getChNo().toDBValue();

        scdulTrblUpdBO.setCenterDivId(centerDivId);
        scdulTrblUpdBO.setXferuaNo(reUANo);
        scdulTrblUpdBO.setSerialChNo(serialChNo);
        scdulTrblUpdBO.setRecUpdateId(FUNCTION_ID);

        AutoRemoteTestScdulTrblUpdDAO scdulTrblUpdDAO =
                new AutoRemoteTestScdulTrblUpdDAO(recvBO.getUserId());

        return scdulTrblUpdDAO.update(conn, scdulTrblUpdBO, true);

    }


    /**
     * <p>[概 要] 情報転送装置の検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験応答電文
     * @return 情報転送装置
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectInfoTransEquipTableGet(
            DBConnection conn,
            AutoRemoteTestEndBO recvBO)
    throws SQLException {

        // センタ接続装置 ID と RE・UA 番号から情報転送装置を検索し情報転送装置IDを取得する。
        InfoTransEquipTableGetBO infoTransEquipBO = new InfoTransEquipTableGetBO();

        infoTransEquipBO.setCenterDivId(recvBO.getCenterDivId().getValue());
        infoTransEquipBO.setXferuaNo(recvBO.getReUaNo().getValue());
        infoTransEquipBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        infoTransEquipBO.setSerialChNo(recvBO.getChNo().toDBValue());
        infoTransEquipBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);

        InfoTransEquipTableGetDAO intoTransEquipDAO =
                    new InfoTransEquipTableGetDAO(recvBO.getUserId());

        return (List) intoTransEquipDAO.select(conn, infoTransEquipBO);
    }


    /**
     * <p>[概 要] 要求管理を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteReqManage(DBConnection conn, String autoRemId) throws SQLException {

        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);
        SimpleSQLExecuter.delete(conn, "E_REQUEST", where, hint);

    }

    /**
     * <p>[概 要] 要求管理を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0113 MA 対応により追加。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int updateRequest(DBConnection conn, String autoRemId) throws SQLException {

        int updCnt = 0;

        UpdateClause update = new UpdateClause();
        update.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.MID);
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);

        updCnt = SimpleSQLExecuter.update(conn, "E_REQUEST", update, where, hint, false);
        if (MHH.isDebug()) {
            MHH.debug("要求管理更新件数 : " + updCnt);
        }

        return updCnt;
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

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0122 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    private static void writeWarningLogMsg(String functionName, String userId, String msgCode, Object[] msgValue) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    private static void writeErrorLogMsg(String functionName, String userId, String msgCode, Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: AutoRemoteTestEndReplyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
