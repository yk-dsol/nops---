package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0110FC2 修正開始
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0110FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.message.eis.node.AutoRemoteTestCollectReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AutoRemoteTestScdulIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AutoRemoteTestScdulIdDeleteReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 自動遠隔試験要求送信処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動遠隔試験要求送信処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/09/20 CWK2-0110 FC2 対応。
 *            2006/10/03 CWK2-0149 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/09/20 野崎 啓史 CWK2-0110 FC2 故障対応
 * @author 2006/10/03 野崎 啓史 CWK2-0149 FC2 故障対応
 */
public class AutoRemoteTestReqSendBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestReqSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "AUTOREMOTETESTREQSENDBC_PARAM_KEY";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験要求送信処理";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "E0201";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestReqSendBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestReqSendBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    // CWK2-0149FC2 追加開始
    /**
     * 通信サーバのIPアドレスが取得できなかった場合のメッセージ ID です。
     */
    private static final String NO_MEDIATIONSERVERIP = "LZ00122";
    // CWK2-0149FC2 追加終了

    /**
     * 自動遠隔試験収集機能のエラーメッセージ ID です。
     */
    private static final String ERR_AUTOREMOTETEST = "LE02001";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestReqSendBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestReqSendBC(BusinessComponentContext context) {
        super(context);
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
        AbstractTimeoutMessage req = (AbstractTimeoutMessage) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 自動遠隔試験要求送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AutoRemoteTestCollectReqBO[] sendBO = (AutoRemoteTestCollectReqBO[])context.get(PARAM_KEY);

        try {

            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            for (int i = 0; i < sendBO.length; i++) {

                if (MHH.isDebug()) {
                    MHH.debug("自動遠隔試験収集要求電文：" + sendBO[i].toString());
                }
                // 通信サーバのＩＰアドレスを取得
                String ipAdress = MediationServerResolver.resolveByCenterDivId(
                                    conn, sendBO[i].getCenterDivId().getValue());

                if (MHH.isDebug()) {
                    MHH.debug("通信サーバのＩＰアドレス：" + ipAdress);
                }

                // CWK2-0149FC2 追加開始
                if (ipAdress == null) {

                    if (MHH.isDebug()) {
                        MHH.debug("通信SVのIPアドレスが取得できなかったため自動遠隔試験収集要求電文を送信しません");
                    }
                    // 自動遠隔試験スケジュール異常更新
                    autoRemoteTestScdulTrblUpd(conn, sendBO[i].getAutoRemId().getValue(),
                                               SknJisCdConstants.TEST_ERROR,
                                               ErrorCdConstants.SERVER_RES_NONE, FUNCTION_ID);

                    // 自動遠隔試験スケジュールID削除要求
                    deleteReqAutoRemoteTestScdulId(context, sendBO[i].getOpcSbtCd().getValue(), sendBO[i]
                                    .getAutoRemId().getValue());

                    writeWarnLogNoMediationServerIp(FUNCTION_NAME, sendBO[i].getUserId(),
                            sendBO[i].getCenterDivId().toString());
                } else {
                // CWK2-0149FC2 追加終了

                try {
                    // 電文送信
                    sendMessage(ipAdress, sendBO[i]);
                } catch (ComwareEisConnectionException connEx) {
                    // EIS通信異常
                    // 自動遠隔試験スケジュール異常更新
                    autoRemoteTestScdulTrblUpd(conn, sendBO[i].getAutoRemId().getValue(),
                                               SknJisCdConstants.TEST_ERROR,
                                               ErrorCdConstants.SERVER_RES_NONE, FUNCTION_ID);

                    // 自動遠隔試験スケジュールID削除要求
                    deleteReqAutoRemoteTestScdulId(context, sendBO[i].getOpcSbtCd().getValue(), sendBO[i]
                                    .getAutoRemId().getValue());

                    // 致命的エラーログ出力
                    writeFatalLogComm(FUNCTION_NAME, sendBO[i].getUserId(),
                                      new String[]{"配信・業務サーバ～通信サーバ"}, connEx);

                    // 更新結果をコミットさせるため、EscapeBusinessComponentException
                    // は、スローしません。処理を終了します。
                }

                // CWK2-0149FC2 追加行
                }

            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールテーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @param sknJisCd 試験状態CD
     * @param errorCd エラーCD
     * @param personalUserId 個人ユーザID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void autoRemoteTestScdulTrblUpd(DBConnection conn, String autoRemId, int sknJisCd,
                    String errorCd, String personalUserId) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験スケジュールテーブル更新");
        }
        UpdateClause updClause = new UpdateClause();

        updClause.timestampColumn("A_END_MDT").setSysdate();
        updClause.intColumn("A_SKNJIS_CD").setValue(sknJisCd);
        updClause.stringColumn("A_ERROR_CD").setValue(errorCd);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(personalUserId);
        // 更新条件
        WhereClause where = new WhereClause();
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // SQL発行
        SimpleSQLExecuter.update(conn, "E_AUTO_REMSIKEN", updClause, where, hint, true);

    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールID削除を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param opcSbtCd 東西OPC識別コード
     * @param autoRemId 自動遠隔試験スケジュールID
     * @throws BusinessComponentException 業務処理に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    private void deleteReqAutoRemoteTestScdulId(BusinessComponentContext context, int opcSbtCd, String autoRemId)
                                 throws BusinessComponentException, EscapeBusinessComponentException {

        // 自動遠隔試験スケジュールID削除要求
        AutoRemoteTestScdulIdDeleteReqBO scdulIdDelReqBO = new AutoRemoteTestScdulIdDeleteReqBO();
        scdulIdDelReqBO.setOpcSbtCd(opcSbtCd);
        scdulIdDelReqBO.setSenderFunctionId(FUNCTION_ID);
        scdulIdDelReqBO.setSenderFunctionName(FUNCTION_NAME);
        scdulIdDelReqBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        scdulIdDelReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_DELETE);
        scdulIdDelReqBO.setAutoRemId(autoRemId);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験スケジュールID削除要求：" + scdulIdDelReqBO.toString());
        }
        // コンテキストにセット
        context.put(AbstractEquipStatManageBO.PARAM_KEY, scdulIdDelReqBO);
        EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(context);
        equipStatManageDistrbBC.action();

        // 設備状態管理機能から自動遠隔試験スケジュールID削除応答を受信
        context.get(AutoRemoteTestScdulIdDeleteReplyBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験スケジュールID削除応答：" + context.toString());
        }
    }

    /**
     * <p>[概 要] 通信エラー時の致命的エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param e 致命的エラーログの出力原因となった例外
     */
    private static void writeFatalLogComm(String functionName, String userId,
                    String[] messageValues, Throwable e) {

        // CWK2-0110FC2 修正行
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_COMMUNICATION);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信SVのIPが取得できなかった（null）場合の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/03 CWK2-0149 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param centDivId センタ接続装置ID
     */
    private static void writeWarnLogNoMediationServerIp(String functionName, String userId, String centDivId) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_MEDIATIONSERVERIP);
        logHelper.setMessageValues(new Object[]{centDivId});
        logHelper.writeLog();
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
        AbstractTimeoutMessage req = (AbstractTimeoutMessage) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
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
 * $Log: AutoRemoteTestReqSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */