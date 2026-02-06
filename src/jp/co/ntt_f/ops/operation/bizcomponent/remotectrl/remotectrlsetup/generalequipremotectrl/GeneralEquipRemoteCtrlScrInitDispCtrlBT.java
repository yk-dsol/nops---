package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlScrInitDispReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlScrInitDispReqMsgBO;
import jp.co.ntt_f.ops.message.mdb.equipinfoget.regintmeasreq.regintmeasreq.EndReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq.EndReqAcceptBC;


/**
 * <p>[概 要] 一般設備遠隔制御画面初期表示制御クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/04/11 伊藤正顕 CWK2-0012SP対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0012SP 故障改修
 */
public final class GeneralEquipRemoteCtrlScrInitDispCtrlBT extends
                AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlScrInitDispCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御";

    /**
     * 端末管理IDコンテキスト格納用定義です。
     */
    public static final String CONTEXT_TERMID = "CONTEXT_TERMID";

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipRemoteCtrlScrInitDispCtrlBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GeneralEquipRemoteCtrlScrInitDispCtrlBT(BusinessComponentContext context) {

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
        GeneralEquipRemoteCtrlScrInitDispReqMsgBO req =
            (GeneralEquipRemoteCtrlScrInitDispReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文の取得
        GeneralEquipRemoteCtrlScrInitDispReplyMsgBO reply =
            (GeneralEquipRemoteCtrlScrInitDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        if (retryPoint == 0) {
            try {
                // コネクションの取得
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    // ログ出力
                    GeneralEquipRemoteCtrlLogUtil.writeFatalLog(
                                    FUNCTION_NAME,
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
                 * １．画面初期情報取得処理
                 */
                // ビジネスコンポーネントの実行
                ScrInitInfoGetBC scrInitInfoGetBC = new ScrInitInfoGetBC(context);
                scrInitInfoGetBC.action();

                /*
                 * ２．要求管理レコード等の削除処理
                 */
                // 保守WEB識別フラグを判定
                requestDelReq(req, conn, context);

                /*
                 * ３．一般設備遠隔制御開始処理
                 */
                // ビジネスコンポーネントの実行
                GeneralEquipRemoteCtrlStartReqBC generalEquipRemoteCtrlStartBC = new GeneralEquipRemoteCtrlStartReqBC(
                                context);
                generalEquipRemoteCtrlStartBC.action();

                /*
                 * ４．定間隔計測管理ＩＤ取得要求処理
                 */
                // ビジネスコンポーネントの実行
                RegIntMeasManageIdGetBC regIntMeasManageIdGetReqBC = new RegIntMeasManageIdGetBC(
                                context);
                regIntMeasManageIdGetReqBC.action();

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

            // 応答電文の取得
            reply = (GeneralEquipRemoteCtrlScrInitDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            String processResult = reply.getProcessResult();
            if ((ProcessResultConstants.ERROR).equals(processResult)) {
                // 処理結果が「異常」の場合
                // 処理終了
                return;
            }

            try {
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    // ログ出力
                    GeneralEquipRemoteCtrlLogUtil.writeFatalLog(
                                    FUNCTION_NAME,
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
                 * ５．定間隔計測開始処理
                 */
                // ビジネスコンポーネントの実行
                RegIntMeasStartBC regIntMeasStartBC = new RegIntMeasStartBC(context);
                regIntMeasStartBC.action();

                /*
                 * ６．定間隔計測結果取得処理
                 */
                // ビジネスコンポーネントの実行
                RegIntMeasResultGetBC regIntMeasResultGetBC = new RegIntMeasResultGetBC(
                                context);
                regIntMeasResultGetBC.action();

                // コミット
                conn.commit();

                // 応答電文に正常ステータスを格納
                reply = (GeneralEquipRemoteCtrlScrInitDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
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
    }

    /**
     * <p>[概 要] 要求管理レコード等の削除処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req クライアント要求電文
     * @param conn DBコネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void requestDelReq(GeneralEquipRemoteCtrlScrInitDispReqMsgBO req,
            DBConnection conn, BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        BusinessComponentContext reqContext = new BusinessComponentContext();
        // コネクションの格納
        reqContext.put(DB_CONNECTION_KEY, conn);

        // 要求電文の作成
        EndReqBO bo = new EndReqBO();
        bo.setClientId(req.getClientId());
        bo.setOpcSbtCd(req.getOpcSbtCd());
        bo.setTermId(req.getTermId());
        bo.setSenderFunctionId(req.getSenderFunctionId());
        bo.setSenderFunctionName(FUNCTION_NAME);
        bo.setSenderIpAddress(req.getSenderIpAddress());
        bo.setSotiId(req.getSotiId());
        reqContext.put(ICsMessage.REQUEST_MESSAGE_KEY, bo);

        // 要求管理レコード等の削除処理を呼び出し
        EndReqAcceptBC bc = new EndReqAcceptBC(reqContext);
        bc.action();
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
 * $Log: GeneralEquipRemoteCtrlScrInitDispCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

