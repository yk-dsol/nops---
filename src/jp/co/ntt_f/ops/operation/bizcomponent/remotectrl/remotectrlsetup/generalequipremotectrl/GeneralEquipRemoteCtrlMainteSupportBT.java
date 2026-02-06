package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.RmiCommonHeaderCheckBC;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBC;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBO;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqDoGeneralEquipRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResDoGeneralEquipRemoteCtrl;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 一般設備遠隔制御（保守支援Webシステム）制御クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class GeneralEquipRemoteCtrlMainteSupportBT extends
                AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlMainteSupportBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(GeneralEquipRemoteCtrlMainteSupportBT.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipRemoteCtrlMainteSupportBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GeneralEquipRemoteCtrlMainteSupportBT(BusinessComponentContext context) {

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
        // RMI要求電文の取得
        ReqDoGeneralEquipRemoteCtrl req = (ReqDoGeneralEquipRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文の取得
        ResDoGeneralEquipRemoteCtrl reply = (ResDoGeneralEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        try {
            // ヘッダ項目チェック
            IBusinessComponent rmiCommonHeaderCheckBC = new RmiCommonHeaderCheckBC(
                            context);
            rmiCommonHeaderCheckBC.action();

            // コネクションの取得
            conn = dscProxy.getDBConnection(Integer.parseInt(req.getOpcSbtCd()));
            if (conn == null) {
                // ログ出力
                GeneralEquipRemoteCtrlLogUtil.writeFatalLog(FUNCTION_NAME,
                                req.getUserId(),
                                GeneralEquipRemoteCtrlLogUtil.CONNECTION_TIMEOUT_ERROR);

                // エラー情報をRMI応答電文へ格納
                reply.editAsFatalErrorMessage();
                // RMI応答電文をコンポーネントコンテキストに格納
                context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
                throw new EscapeBusinessComponentException();
            }

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            // 個別項目チェック
            IBusinessComponent mainteSupportMsgConfirmBC = new MainteSupportMsgConfirmBC(
                            context);
            mainteSupportMsgConfirmBC.action();

            /*
             * １．一般設備遠隔制御開始処理
             */
            // ビジネスコンポーネントの実行
            RemoteCtrlStartMainteSupportBC remoteCtrlStartMainteSupportBC = new RemoteCtrlStartMainteSupportBC(context);
            remoteCtrlStartMainteSupportBC.action();

            /*
             * ２．一般設備遠隔制御依頼処理
             */
            GeneralEquipRemoteCtrlReqMainteSupportBC generalEquipRemoteCtrlReqMainteSupportBC =
                new GeneralEquipRemoteCtrlReqMainteSupportBC(context);
            generalEquipRemoteCtrlReqMainteSupportBC.action();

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

            // 応答電文に正常ステータスをセット
            reply = (ResDoGeneralEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
            reply.setStat(ResDoGeneralEquipRemoteCtrl.STAT_SUCCESS);
            reply.setErrorNaiyo(ResDoGeneralEquipRemoteCtrl.ERRORNAIYO_SUCCESS);
            context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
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
                                    GeneralEquipRemoteCtrlLogUtil.RELEASE_ERROR, closeEx);
                }
            }
        }
    }


    /**
     * <p>[概 要] long を String へ変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] long が 16 桁に満たない場合は、左側を 0 埋めします。</p>
     * @param value 対象値
     * @return 変換文字列
     */
    static String longToString(long value) {

        String convertedValue = null;
        if (value != NullValueConstants.LONG_NULL) {

            convertedValue = StringUtil.leftPadding(Long.toString(value), "0", 16);
        }
        return convertedValue;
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
 * $Log: GeneralEquipRemoteCtrlMainteSupportBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

