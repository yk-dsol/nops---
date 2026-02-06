package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.mure.RegIntMeasStartReplyBO;
import jp.co.ntt_f.ops.message.eis.mure.group.RegIntMeasStartReplyGroup;
import jp.co.ntt_f.ops.message.eis.node.RegIntMeasCollectStartReplyBO;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasCollectStartReplyGroup;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasCollectStartReplyGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測情報開始応答受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定間隔計測情報開始応答受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/14 CWK2-0023 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/3/14 藤本 薫 CWK2-0023 SI3 バグ修正
 */
final class RegIntMeasInfoStartReplyAcceptBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasInfoStartReplyAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "A1851";

    /**
     * 実行機能名（処理名）：定間隔計測情報開始応答受付処理
     */
    private static final String FUNCTION_NAME = "定間隔計測情報開始応答受付処理";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージ ID です。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasInfoStartReplyAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasInfoStartReplyAcceptProcBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasInfoStartReplyAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasInfoStartReplyAcceptBC(BusinessComponentContext componentContext) {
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
     * <p>[詳 細] 定間隔計測開始応答電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage =
            (IValidatable) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        //不正電文の場合は処理異常ログを出力し処理終了
        if (!receivedMessage.isValid()) {
            // CWK2-0023 SI3 修正行
            // writeErrorLogMsg(FUNCTION_NAME, ((RegIntMeasInfoBO)receivedMessage).getUserId());
            writeErrorLogMsg(FUNCTION_NAME, ((AbstractMureMessage)receivedMessage).getUserId());
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 定間隔計測情報開始応答受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測情報開始応答受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測情報開始応答受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 定間隔計測開始応答電文取得
        RegIntMeasStartReplyBO recvBO = (RegIntMeasStartReplyBO)context.get
                                        (IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測開始応答電文：" + recvBO.toString());
        }

        // 定間隔計測収集開始応答電文
        RegIntMeasCollectStartReplyBO sendBO = new RegIntMeasCollectStartReplyBO();
        RegIntMeasCollectStartReplyGroupList groupList = new RegIntMeasCollectStartReplyGroupList();

        try {

            // DB コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // RE・UA 番号より、情報転送装置 ID を取得する
            RegIntMeasInfoTransEquipIdGetBO equipIdGetBO = new RegIntMeasInfoTransEquipIdGetBO();
            String centerDivId = recvBO.getCenterDivId().getValue(); // センタ接続装置 ID を取得
            equipIdGetBO.setCenterDivId(centerDivId);
            equipIdGetBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

            RegIntMeasInfoTransEquipIdGetDAO equipIdGetDAO =
                        new RegIntMeasInfoTransEquipIdGetDAO(recvBO.getUserId());

            // 応答 RE ごとに処理
            int reUaNo;
            String xferId = null;
            String billId = null;
            for (int i = 0; i < recvBO.getGroupList().size(); i++) {

                reUaNo = ((RegIntMeasStartReplyGroup) recvBO.getGroupList().get(i))
                            .getReUaNo().getValue();
                equipIdGetBO.setReUaNo(reUaNo);
                if (MHH.isDebug()) {
                    MHH.debug("応答 RE 処理回数：" + (i + 1) + "回目");
                    MHH.debug("情報転送装置 ID 取得条件：" + equipIdGetBO.toString());
                }

                // 検索結果は1レコードのみ
                List equipIdGetList = (List) equipIdGetDAO.select(conn, equipIdGetBO);
                RegIntMeasCollectStartReplyGroup group = new RegIntMeasCollectStartReplyGroup();
                if (!equipIdGetList.isEmpty()) {

                    xferId = ((RegIntMeasInfoTransEquipIdGetBO) equipIdGetList.get(0))
                                            .getXferId();
                    if (MHH.isDebug()) {
                        MHH.debug("情報転送装置 ID ：xferId = " + xferId);
                    }
                    // 定間隔計測収集開始応答電文作成
                    // ビル ID
                    billId = ((RegIntMeasInfoTransEquipIdGetBO) equipIdGetList.get(0))
                    .getBillId();
                    if (MHH.isDebug()) {
                        MHH.debug("ビル ID ：billId = " + billId);
                    }

                    sendBO.setBillId(new BillId(billId));

                    // 情報転送装置 ID
                    group.setXferId(new XferId(xferId));
                }

                // エラーコード
                group.setErrCd(((RegIntMeasStartReplyGroup) recvBO.getGroupList().get(i))
                                .getErrCd());

                // 繰り返し部のリストに追加
                groupList.add(group);
            }

            // 繰り返し部
            sendBO.setGroupList(groupList);


            // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
            // 取得します。
            sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());

            // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
            sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
            sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
            sendBO.setCenterDivId(recvBO.getCenterDivId());

            if (MHH.isDebug()) {
                MHH.debug("定間隔計測収集開始応答電文：" + sendBO.toString());
            }

            // 計測情報収集サーバへ電文を送信
            sendToMeasurementServer(recvBO.getIpAddress(), sendBO);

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
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME });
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
    private static void writeErrorLogMsg(String functionName, String userId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
    }
}

/*
 * $Log: RegIntMeasInfoStartReplyAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
