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
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.RmiCommonHeaderCheckBC;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0012SP 行削除
//import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ResStartRegIntMeas;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqStartRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResStartRemoteCtrl;


/**
 * <p>[概 要] 遠隔制御開始（保守支援Webシステム）制御クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/04/11 伊藤正顕 CWK2-0012SP対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/11 伊藤正顕 CWK2-0012SP 故障改修
 */
public final class RemoteCtrlStartMainteSupportBT extends
                AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlStartMainteSupportBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御";

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteCtrlStartMainteSupportBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteCtrlStartMainteSupportBT(BusinessComponentContext context) {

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
        ReqStartRemoteCtrl req = (ReqStartRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI要求電文の取得
        ResStartRemoteCtrl reply = (ResStartRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        if (retryPoint == 0) {

            try {
                // ヘッダ項目チェック
                IBusinessComponent rmiCommonHeaderCheckBC = new RmiCommonHeaderCheckBC(
                                context);
                rmiCommonHeaderCheckBC.action();

                // コネクションの取得
                conn = dscProxy.getDBConnection(Integer.parseInt(req.getOpcSbtCd()));
                if (conn == null) {
                    // ログ出力
                    GeneralEquipRemoteCtrlLogUtil.writeFatalLog(
                                    FUNCTION_NAME,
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
                RemoteCtrlStartMainteSupportBC remoteCtrlStartMainteSupportBC = new RemoteCtrlStartMainteSupportBC(
                                context);
                remoteCtrlStartMainteSupportBC.action();

                /*
                 * ２．定間隔計測管理ＩＤ取得要求処理
                 */
                RegIntMeasManageIdGetReqMainteSupportBC regIntMeasManageIdGetReqMainteSupportBC =
                    new RegIntMeasManageIdGetReqMainteSupportBC(
                                context);
                regIntMeasManageIdGetReqMainteSupportBC.action();

                // コミット
                conn.commit();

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

        if (!dbProblemRetryFlg) {
            // リトライポイント設定
            retryPoint = 1;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }

        //CWK2-0012SP 修正開始
        //if (retryPoint == 1) {
        if (retryPoint <= 1) {
        //CWK2-0012SP 修正終了

            // 遠隔制御開始応答パラメータ取得
            reply = (ResStartRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
            //CWK2-0012SP 修正開始
//            if (ResStartRegIntMeas.STAT_ERROR.equals(reply.getStat())) {
//                // ステータスが「異常」の場合
            if ((ResStartRemoteCtrl.STAT_SUCCESS.equals(reply.getStat())
                    && ResStartRemoteCtrl.ERRORNAIYO_REQUEST_OVER_GENERAL.equals(reply.getErrorNaiyo()))
                    || (ResStartRemoteCtrl.STAT_ERROR.equals(reply.getStat()))) {
                // 【ステータス「正常」かつエラー内容「同時実行要求数オーバ」】または【ステータス「異常」】の場合
            //CWK2-0012SP 修正終了
                // 処理終了
                return;
            }

            try {
                conn = dscProxy.getDBConnection(Integer.parseInt(req.getOpcSbtCd()));
                if (conn == null) {
                    // ログ出力
                    GeneralEquipRemoteCtrlLogUtil.writeFatalLog(
                                    FUNCTION_NAME,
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

                /*
                 * ３．定間隔計測開始処理
                 */
                RegIntMeasStartMainteSupportBC regIntMeasStartMainteSupportBC = new RegIntMeasStartMainteSupportBC(
                                context);
                regIntMeasStartMainteSupportBC.action();

                // コミット
                conn.commit();

                // 応答電文に正常ステータスをセット
                reply = (ResStartRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                reply.setStat(ResStartRemoteCtrl.STAT_SUCCESS);
                reply.setErrorNaiyo(ResStartRemoteCtrl.ERRORNAIYO_SUCCESS);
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
                                        GeneralEquipRemoteCtrlLogUtil.RELEASE_ERROR,
                                        closeEx);
                    }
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
 * $Log: RemoteCtrlStartMainteSupportBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

