package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.RmiCommonHeaderCheckBC;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ReqStartOpeStatGet;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ResStartOpeStatGet;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態取得開始制御処理ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/29 CWK2-0077 SI4 対応。
 *            2006/04/12 伊藤 正顕 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/3/29 藤本 薫 CWK2-0077 SI4 バグ修正
 * @author 2006/04/12 伊藤 正顕 CWK2-0009 SP 故障対応
 */
public class OpeStatGetStartCtrlBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGetStartCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatGetStartCtrlBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態取得開始制御処理ビジネストランザクション";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "C0902";

    /**
     * 項番ID(2)です。
     */
    private static final String ITEMNUMID_2 = "2";

    /**
     * 電文IDです。
     */
    private static final String MESSAGE_ID = "BC0501";

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatGetStartCtrlBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public OpeStatGetStartCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 運転状態取得開始制御処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        MHH.debug("運転状態取得開始制御処理ビジネストランザクション開始");

        ReqStartOpeStatGet req = (ReqStartOpeStatGet) context
                        .get(IRmiMessage.REQUEST_MESSAGE_KEY);

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy
                        .getInstance();
        DBConnection conn = null;

        if (retryPoint == 0) {
            try {

                // ヘッダ項目チェック
                IBusinessComponent bc = new RmiCommonHeaderCheckBC(context);
                bc.action();

                // 保守支援Ｗｅｂ電文個別項目確認処理
                MainteSupportMsgConfirmBC mainteSupportMsgConfirmBC = new MainteSupportMsgConfirmBC(
                                context);
                mainteSupportMsgConfirmBC.action();

                conn = dscProxy.getDBConnection(Integer.parseInt(req.getOpcSbtCd()));
                if (conn == null) {
                    OpeStatGetLogUtil.writeFatalLog(FUNCTION_NAME,
                                req.getUserId(),
                                OpeStatGetLogUtil.CONNECTION_TIMEOUT_ERROR);

                    // 応答電文の取得
                    ResStartOpeStatGet res = (ResStartOpeStatGet) context
                                    .get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                    // エラー情報を応答電文へ格納
                    res.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }

                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);

                // 運転状態グループＩＤ取得受付処理ビジネスコンポネント
                OpeStatGroupIdGetAcceptBC opeStatGroupIdGetAcceptBC
                                            = new OpeStatGroupIdGetAcceptBC(context);
                opeStatGroupIdGetAcceptBC.action();

                // コミット
                conn.commit();

            } catch (EscapeBusinessComponentException e) {
                // CWK2-0077 SI4 追加開始
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new EscapeBusinessComponentException();
                    }
                }
                // CWK2-0077 SI4 追加終了
                throw e;
            } catch (SQLException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (BusinessComponentException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        OpeStatGetLogUtil.writeWarningLog(FUNCTION_NAME,
                                            req.getUserId(),
                                            OpeStatGetLogUtil.RELEASE_ERROR, e);
                    }
                }
            }

        }

        if (!dbProblemRetryFlg) {
            //リトライポイント
            retryPoint = 1;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }

        //CWK2-0009SP 行修正
        //if (retryPoint == 1) {
        if (retryPoint <= 1) {
            try {

                conn = dscProxy.getDBConnection(Integer.parseInt(req.getOpcSbtCd()));
                if (conn == null) {
                    OpeStatGetLogUtil.writeFatalLog(FUNCTION_NAME,
                                req.getUserId(),
                                OpeStatGetLogUtil.CONNECTION_TIMEOUT_ERROR);

                    // 応答電文の取得
                    ResStartOpeStatGet res = (ResStartOpeStatGet) context
                                    .get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                    // エラー情報を応答電文へ格納
                    res.editAsFatalErrorMessage();
                    // 応答電文をコンポーネントコンテキストに格納
                    context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, res);

                    throw new EscapeBusinessComponentException();
                }

                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);

                // 運転状態情報取得開始受付処理ビジネスコンポネント
                OpeStatInfoGetStartAcceptBC opeStatInfoGetStartAcceptBC
                                            = new OpeStatInfoGetStartAcceptBC(context);
                opeStatInfoGetStartAcceptBC.action();

                // コミット
                conn.commit();

                // 操作履歴登録電文の編集
                EventHistoryManageBO sendBo = new EventHistoryManageBO();
                // 項番ID
                sendBo.setItemNumId(ITEMNUMID_2);
                // 電文ID
                sendBo.setMessageId(MESSAGE_ID);
                // 東西OPC識別CD
                sendBo.setOpcSbtCd(Integer.parseInt(req.getOpcSbtCd()));
                // ユーザID
                sendBo.setUserId(req.getUserId());
                // 個人ユーザID
                sendBo.setPersonalUserId(req.getUserId());
                // 個人氏名（漢字）
                sendBo.setPersonalUserName(req.getUserName());
                // 会社
                sendBo.setCompanyNm(req.getCompanyNm());
                // 部署
                sendBo.setBusyoNm(req.getBusyoNm());
                // 送信元機能ID
                sendBo.setSenderFunctionId(FUNCTION_ID);
                // 送信元機能名
                sendBo.setSenderFunctionName(req.getFrameId());
                // 送信元IPアドレス
                sendBo.setSenderIpAddress(req.getIpAddress());
                // 監視装置ID
                sendBo.setSotiId(req.getSotiId());

                if (MHH.isDebug()) {
                    MHH.debug("操作履歴登録電文[ " + sendBo.toString() + "]");
                }

                // イベント履歴管理機能に電文を送信
                EventHistoryUtil.addEventHistory(sendBo);

            //CWK2-0009 SP 修正開始
            //} catch (EscapeBusinessComponentException e) {
            //    throw e;
            } catch (EscapeBusinessComponentException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new EscapeBusinessComponentException();
                    }
                }
                throw e;
            //CWK2-0009 SP 修正終了
            } catch (SQLException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (BusinessComponentException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        OpeStatGetLogUtil.writeWarningLog(FUNCTION_NAME,
                                            req.getUserId(),
                                            OpeStatGetLogUtil.RELEASE_ERROR, e);
                    }
                }
            }
        }

        MHH.debug("運転状態取得開始制御処理ビジネストランザクション終了");
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }

}

/*
 * $Log: OpeStatGetStartCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */