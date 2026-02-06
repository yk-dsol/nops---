package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.mure.RemoteTestStartReplyBO;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestCollectStartReplyBO;
import jp.co.ntt_f.ops.message.eis.node.items.EnsknId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] 遠隔試験応答処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 遠隔試験応答処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/18 CWK2-0095 SI4 対応。</p>
 * <p>[履 歴] 2006/09/19 CWK2-0105 FC2 対応。</p>
 * <p>[履 歴] 2008/03/03 故障管理ID:0000443 対応。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/04/18 藤本 薫 CWK2-0095 SI4 バグ修正
 * @author 2006/09/19 野崎 啓史 CWK2-0105 FC2 故障対応
 * @author 2008/03/03 野崎 啓史 故障管理ID:0000443 故障対応
 */
public final class RemoteTestReplyBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestReplyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1857";

    /**
     * 実行機能名（処理名）：遠隔試験応答処理
     */
    private static final String FUNCTION_NAME = "遠隔試験応答処理";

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
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteTestReplyBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestReplyBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestReplyBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RemoteTestReplyBC(BusinessComponentContext componentContext) {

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
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }


    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 遠隔試験開始応答電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 遠隔試験開始応答電文取得
        RemoteTestStartReplyBO recvBO = (RemoteTestStartReplyBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // RE・UA 番号
        if (recvBO.getReUaNo().isNull()) {
            // エラーログ出力
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // 時計情報
        if (recvBO.getClockInfo().isNull()) {
            // エラーログ出力
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // 処理結果
        if (recvBO.getProcResult().isNull()) {
            // エラーログ出力
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // エラーコード
        if (recvBO.getErrCd().isNull()) {
            // エラーログ出力
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // チャネル番号
        if (recvBO.getChNo().isNull()) {
            // エラーログ出力
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // 処理番号
        if (recvBO.getShoriNo().isNull()) {
            // エラーログ出力
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // テキスト管理番号
        if (recvBO.getTextNo().isNull()) {
            // エラーログ出力
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // 値の有効チェック
        if (!recvBO.isValid()) {
            // エラーログ出力
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 遠隔試験応答処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 遠隔試験応答処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔試験応答処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 遠隔試験開始応答電文取得
        RemoteTestStartReplyBO recvBO = (RemoteTestStartReplyBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        // 遠隔試験収集開始応答電文
        RemoteTestCollectStartReplyBO sendBO = new RemoteTestCollectStartReplyBO();

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 情報転送装置ID取得
            InfoTransEquipIdGetBO equipBO = selectInfoTransEquip(conn, recvBO);
            // 故障管理ID:0000443 追加開始
            if (equipBO == null) {
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ID取得無し（処理終了）");
                }
                return;
            }
            // 故障管理ID:0000443 追加終了

            // 遠隔試験収集開始応答電文の編集
            sendBO.setEnsknId(new EnsknId(equipBO.getEnsknId()));
            sendBO.setErrCd(recvBO.getErrCd());
            sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());
            sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
            sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            try {

                // 業務サーバへ電文を送信
                sendToOperationServer(sendBO);

                // CWK2-0095 SI4 削除開始
                // // 送信正常
                // // 応答受信タイムアウト通知電文作成
                // ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
                // timeoutBO.setUserId(recvBO.getUserId());
                // timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
                // timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_REMOTE_DT_GEN);
                // timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
                // timeoutBO.setXferId(equipBO.getXferId());
                // timeoutBO.setXferuaNo(recvBO.getReUaNo().getValue());
                // timeoutBO.setSerialChNo(recvBO.getChNo().toDBValue());
                // timeoutBO.setShoriNo(recvBO.getShoriNo().toDBValue());
                // timeoutBO.setEnsknId(equipBO.getEnsknId());
                // timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
                // timeoutBO.setTimeoutBC(new RemoteTestReplyTimeoutBC());
                // context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                // // 応答受信タイマ依頼処理
                // IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
                // bc.action();
                // CWK2-0095 SI4 削除終了

            } catch (ComwareEisConnectionException connEx) {

                // 送信異常
                // CWK2-0105FC2 修正行
                //writeFatalErrorLog(recvBO.getUserId(), ERR_COMMUNICATION,
                writeErrorLog(recvBO.getUserId(), ERR_COMMUNICATION,
                                new String[] {"通信サーバ～業務サーバ"}, connEx);

                throw new EscapeBusinessComponentException();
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
     * <p>[概 要] 情報転送装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param recvBO 遠隔試験開始応答電文
     * @return 情報転送装置ID取得結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private InfoTransEquipIdGetBO selectInfoTransEquip(DBConnection conn, RemoteTestStartReplyBO recvBO)
                                                                    throws SQLException {

        InfoTransEquipIdGetBO condBO = new InfoTransEquipIdGetBO();
        condBO.setCenterDivId(recvBO.getCenterDivId().getValue());
        condBO.setXferuaNo(recvBO.getReUaNo().getValue());
        condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        condBO.setSerialChNo(recvBO.getChNo().toDBValue());
        condBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);

        // 故障管理ID:0000443 修正開始
        //InfoTransEquipIdGetBO equipBO = (InfoTransEquipIdGetBO)
        //    ((List)new InfoTransEquipIdGetDAO(recvBO.getUserId()).select(conn, condBO)).get(0);
        InfoTransEquipIdGetBO equipBO = null;
        List lst = (List)new InfoTransEquipIdGetDAO(recvBO.getUserId()).select(conn, condBO);
        if (!lst.isEmpty()) {
            equipBO = (InfoTransEquipIdGetBO)lst.get(0);
        }
        // 故障管理ID:0000443 修正終了

        return equipBO;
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
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;

    }


    /**
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public static void writeErrorLogMsg(String functionName, String userId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
    }
}

/*
 * $Log: RemoteTestReplyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
