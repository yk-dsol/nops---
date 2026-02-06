package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipActButtonPushReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipActButtonPushReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBC;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 一般設備実行ボタン押下制御クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class GeneralEquipActButtonPushCtrlBT extends
                AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipActButtonPushCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(GeneralEquipActButtonPushCtrlBT.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipActButtonPushCtrlBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GeneralEquipActButtonPushCtrlBT(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] トランザクションのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;
        // クライアント要求電文の取得
        GeneralEquipActButtonPushReqMsgBO req =
            (GeneralEquipActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文の取得
        GeneralEquipActButtonPushReplyMsgBO reply =
            (GeneralEquipActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                // ログ出力
                GeneralEquipRemoteCtrlLogUtil.writeFatalLog(FUNCTION_NAME,
                                req.getUserId(),
                                GeneralEquipRemoteCtrlLogUtil.CONNECTION_TIMEOUT_ERROR);

                // エラー情報をクライアント応答電文へ格納
                GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                                context,
                                GeneralEquipRemoteCtrlDialogMsgSetter.CONNECTION_TIMEOUT_ERROR,
                                ProcessResultConstants.ERROR);
                throw new EscapeBusinessComponentException();
            }

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            /*
             * １．一般設備遠隔制御開始処理
             */
            // ビジネスコンポーネントの実行
            GeneralEquipRemoteCtrlStartReqBC generalEquipRemoteCtrlStartBC = new GeneralEquipRemoteCtrlStartReqBC(
                            context);
            generalEquipRemoteCtrlStartBC.action();

            /*
             * ２．一般設備遠隔制御依頼処理
             */
            // ビジネスコンポーネントの実行
            GeneralEquipRemoteCtrlReqBC generalEquipRemoteCtrlReqBC = new GeneralEquipRemoteCtrlReqBC(
                            context);
            generalEquipRemoteCtrlReqBC.action();

            /*
             * ３．定間隔計測結果取得処理
             */
            // ビジネスコンポーネントの実行
            RegIntMeasResultGetBC regIntMeasResultGetBC = new RegIntMeasResultGetBC(
                            context);
            regIntMeasResultGetBC.action();

            /*
             * ４．警報履歴取得処理
             */
            // ビジネスコンポーネントの実行
            AlarmHistoryGetBC alarmHistoryGetBC = new AlarmHistoryGetBC(context);
            alarmHistoryGetBC.action();

            /*
             * ５．画面初期情報取得処理
             */
            // ビジネスコンポーネントの実行
            ScrInitInfoGetBC scrInitInfoGetBC = new ScrInitInfoGetBC(context);
            scrInitInfoGetBC.action();

            // コミット
            conn.commit();

            if (MHH.isDebug()) {
                MHH.debug("コミット終了");
            }

            // JMSキューへ送信処理実行
            SendJmsQueueBO msgBO = (SendJmsQueueBO) context.get(SendJmsQueueBO.PARAM_KEY);
            if (msgBO != null) {
                IBusinessComponent sendBc = new SendJmsQueueBC(context);
                sendBc.action();
            }

            // 応答電文に正常ステータスを格納
            reply = (GeneralEquipActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            reply.setProcessResult(ProcessResultConstants.NORMAL);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);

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
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    GeneralEquipRemoteCtrlLogUtil.writeWarningLog(FUNCTION_NAME,
                                    req.getUserId(),
                                    GeneralEquipRemoteCtrlLogUtil.RELEASE_ERROR,
                                    closeEx);
                }
            }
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
 * $Log: GeneralEquipActButtonPushCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

