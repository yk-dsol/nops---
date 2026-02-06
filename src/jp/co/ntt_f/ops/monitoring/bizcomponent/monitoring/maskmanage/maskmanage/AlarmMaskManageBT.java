package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.message.eis.node.AlarmMaskChgNoticeBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendStartPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl.AlarmMaskSynchroCtrlBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報マスク管理変更処理制御ビジネストランザクションです。</p>
 * <p>[詳 細] 警報マスク変更通知電文受信時にデータベース接続を管理します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/19 CWK2-0120 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/04/19 伴 宏瑛 CWK2-0120 SP バグ修正
 */
public final class AlarmMaskManageBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskManageBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME
        = FunctionConstants.MSK_MANAGE_NM + "(警報マスク管理変更処理)";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskManageBT.class);

    /**
     * コミット済みフラグです。
     */
    private boolean blnCommitted = false;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskManageBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public AlarmMaskManageBT(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力します。
        InformationLogHelper infoLogHelper = new InformationLogHelper();

        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId("LZ00106");
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();


        // DB障害によるリトライ時の場合
        if (dbProblemRetryFlg) {
            // リトライ不可の場合
            if (blnCommitted) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LA00014");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LA00013");
            logHelper.writeLog();
        }

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;

        // 受信した警報マスク変更通知電文です。
        AlarmMaskChgNoticeBO recvMsg
            = (AlarmMaskChgNoticeBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(recvMsg.getOpcSbtCd().getValue());

            // データベース接続の取得に失敗することはまずありえないのですが
            // 念のため、取得できたかどうかをチェックします。
            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);


            // 警報マスク管理変更処理を実行します。
            doAlarmMaskManage(context);


            // トランザクションをコミット
            conn.commit();

            // コミット済みフラグを設定
            blnCommitted = true;


            // サーバ間通信機能（監視・対配信）・電文送信開始処理を実行します。
            // *コミットしてから*
            IBusinessComponent bc = new MsgSendStartPublishingBC(context);
            bc.action();

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }

            // 終了ログを出力します。
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }
    }

    /**
     * <p>[概 要] 警報マスク管理変更処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    private void doAlarmMaskManage(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // コンテキストから警報マスク変更通知電文を取り出します。
        AlarmMaskChgNoticeBO msg
            = (AlarmMaskChgNoticeBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("受信電文: " + msg.toString());
        }


        // タイムアウト判定情報を生成します。
        TimeoutJudgeInfoBO judgeInfo = new TimeoutJudgeInfoBO();
        judgeInfo.setBillId(msg.getBillId().getValue());   // ビルID
        judgeInfo.setTimeoutSysDt(new Timestamp(msg.getManageMdt().getValue()));  // 基準日時

        context.put(MaskManageMsgKeyConstants.TIMEOUT_KEY, judgeInfo);


        // 電文から東西OPC識別CDを抜いてコンテキストに再マップします。
        //  -> 警報マスク設定情報通知処理、タイマ再設定処理、フラグ状態変更通知処理で使います。
        int opcSbtCd = msg.getOpcSbtCd().getValue();
        context.put(MaskManageMsgKeyConstants.OPC_KEY, new Integer(opcSbtCd));

        // 空のワークエリアをコンテキストにセットします。
        MaskManageWorkAreaBO workArea = new MaskManageWorkAreaBO();
        context.put(MaskManageWorkAreaBO.MESSAGE_KEY, workArea);


        // 子処理を実行するビジネスコンポーネントです。
        IBusinessComponent bc;

        // 監視処理同期制御機能の実行
        bc = new AlarmMaskSynchroCtrlBC(context);
        bc.action();

        // CWK2-0120 SP 削除開始
        //// 警報マスク設定情報通知処理
        //bc = new AlarmMaskSetupInfoNoticeBC(context);
        //bc.action();
        // CWK2-0120 SP 削除終了

        // 警報マスク開始処理
        bc = new AlarmMaskStartBC(context);
        bc.action();

        // 警報マスク終了処理
        bc = new AlarmMaskEndBC(context);
        bc.action();

        // タイマ再設定処理
        bc = new TimerResetupBC(context);
        bc.action();

        // 複合フラグ判定結果反映処理
        bc = new MultiFlagJudgeResultRefrectBC(context);
        bc.action();

        // フラグ状態変更通知処理
        bc = new FlagStatChgNoticeBC(context);
        bc.action();
    }

}

/*
 * $Log: AlarmMaskManageBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
