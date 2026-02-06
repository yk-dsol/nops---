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
import jp.co.ntt_f.ops.common.bizcomponent.rmi.RmiCommonHeaderCheckBC;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqEndRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResEndRemoteCtrl;


/**
 * <p>[概 要] 遠隔制御終了（保守支援Webシステム）制御クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class RemoteCtrlEndMainteSupportBT extends
                AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlEndMainteSupportBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteCtrlEndMainteSupportBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteCtrlEndMainteSupportBT(BusinessComponentContext context) {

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
        ReqEndRemoteCtrl req = (ReqEndRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文の取得
        ResEndRemoteCtrl reply = (ResEndRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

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
             * １．定間隔計測終了処理
             */
            RegIntMeasEndMainteSupportBC regIntMeasEndMainteSupportBC = new RegIntMeasEndMainteSupportBC(
                            context);
            regIntMeasEndMainteSupportBC.action();

            /*
             * ２．一般設備遠隔制御終了処理
             */
            RemoteCtrlEndMainteSupportBC remoteCtrlEndMainteSupportBC = new RemoteCtrlEndMainteSupportBC(
                            context);
            remoteCtrlEndMainteSupportBC.action();

            // コミット
            conn.commit();

            // 応答電文に正常ステータスをセット
            reply = (ResEndRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
            reply.setStat(ResEndRemoteCtrl.STAT_SUCCESS);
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
 * $Log: RemoteCtrlEndMainteSupportBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

