package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.systemalarmtest;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
// CWK2-0131SI4 追加開始
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// CWK2-0131SI4 追加終了
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] システム警報試験ＭＵＲＥ通信異常処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] システム警報試験ＭＵＲＥ通信異常処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/24 CWK2-0131 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/5/24 野崎 啓史 CWK2-0131 SI4 バグ修正
 */
public final class SystemAlarmTestMureCommTrblBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestMureCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "A1859";

    /**
     * 実行機能名（処理名）：システム警報試験ＭＵＲＥ通信異常処理
     */
    private static final String FUNCTION_NAME = "システム警報試験 MURE 通信異常処理";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestMureCommTrblBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SystemAlarmTestMureCommTrblBC";

    // CWK2-0131SI4 追加開始
    /**
     * コード値（旧Ｂ系結果確認待ち）です。
     */
    private static final String CODE_PROP = "53";

    /**
     * 旧Ｂ系結果確認待ち時間のデフォルト値です。
     */
    private static final int DEFAULT_WAIT_TIME = 15;
    // CWK2-0131SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmTestMureCommTrblBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SystemAlarmTestMureCommTrblBC(BusinessComponentContext componentContext) {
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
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
     * <p>[概 要] システム警報試験ＭＵＲＥ通信異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException システム警報試験ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException システム警報試験ＭＵＲＥ通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            // メッセージ ID を取得
            IEisMessage eisMessage = (IEisMessage) context
                            .get(IEisMessage.RECEIVED_MESSAGE_KEY);
            String messageId = eisMessage.getMessageId();

            if (messageId.equals(MureCommTrblNoticeBO.MESSAGE_ID.getValue())) {

                //  MURE 通信異常通知電文
                MureCommTrblNoticeBO recvBO = (MureCommTrblNoticeBO) context
                                .get(IEisMessage.RECEIVED_MESSAGE_KEY);
                if (MHH.isDebug()) {
                    MHH.debug("ＭＵＲＥ通信異常通知電文：" + recvBO.toString());
                }

                if (recvBO.getHeHuFlg().isGen()
                 && (recvBO.getCenterDivId().getValue() != null || recvBO.getXferId().getValue() != null)) {
                    // MURE 通信異常通知・発生･復旧フラグが"発生"、かつ、MURE通信異常通知電文の
                    // センタ接続装置IDまたは情報転送装置IDに設定がある場合のみ処理を行います。

                    // DB コネクションの取得
                    DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

                    String centerDivId = recvBO.getCenterDivId().getValue();
                    String xferId = recvBO.getXferId().getValue();

                    // システム警報試験 MURE 通信異常更新
                    SystemAlarmTestManageMureCommTrblUpdBO updBO = new SystemAlarmTestManageMureCommTrblUpdBO();
                    if (centerDivId != null) {
                        // センタ接続装置IDが設定されている場合
                        updBO.setCenterDivId(centerDivId);
                        updBO.setErrorCd(ErrorCdConstants.MURE_COMM_ERROR);

                    } else if (xferId != null) {
                        // 情報転送装置IDが設定されている場合
                        String errorCd;
                        if (recvBO.getKeihoSistCd().getValue() == KeihoSistCdConstants.BIZ_RGLT) {
                            // 警報種別詳細が「業務規制中」の場合
                            errorCd = ErrorCdConstants.BIZ_RGLT;
                        } else {
                            // 警報種別詳細が「通信異常」の場合
                            errorCd = ErrorCdConstants.RE_COMM_ERROR;
                        }
                        updBO.setXferId(xferId);
                        updBO.setErrorCd(errorCd);
                    }
                    updBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                    updBO.setJyotaisbtFlg(JyotaiSbtFlgConstants.MID);
                    // レコード更新者には機能IDを設定する
                    updBO.setRecUpdateId(FUNCTION_ID);

                    // CWK2-0131SI4 追加開始
                    updBO.setWaitTime(MultipurpCodeManager.getTimerProperty(conn,
                            MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL, CODE_PROP,
                            MultipurpCodeManager.CODE_PROP1, DEFAULT_WAIT_TIME));
                    // CWK2-0131SI4 追加終了

                    SystemAlarmTestManageMureCommTrblUpdDAO updDAO
                              = new SystemAlarmTestManageMureCommTrblUpdDAO(recvBO.getUserId());
                    if (MHH.isDebug()) {
                        MHH.debug("システム警報試験 MURE 通信異常更新条件：" + updBO.toString());
                    }

                    updDAO.update(conn, updBO, true);
                }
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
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
}

/*
 * $Log: SystemAlarmTestMureCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
