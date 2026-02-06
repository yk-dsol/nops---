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
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ReqEndOpeStatGet;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ResEndOpeStatGet;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態取得終了制御処理ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/12 伊藤 正顕 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/12 伊藤 正顕 CWK2-0009 SP 故障対応
 */
public class OpeStatGetEndCtrlBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGetEndCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatGetEndCtrlBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態取得終了制御処理ビジネストランザクション";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "C0902";

    /**
     * 項番ID(4)です。
     */
    private static final String ITEMNUMID_4 = "4";

    /**
     * 電文IDです。
     */
    private static final String MESSAGE_ID = "BC0501";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatGetEndCtrlBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public OpeStatGetEndCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 運転状態取得終了制御処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        MHH.debug("運転状態取得終了制御処理ビジネストランザクション開始");

        ReqEndOpeStatGet req = (ReqEndOpeStatGet) context
                        .get(IRmiMessage.REQUEST_MESSAGE_KEY);

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy
                        .getInstance();
        DBConnection conn = null;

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
                ResEndOpeStatGet res = (ResEndOpeStatGet) context
                                .get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                // エラー情報を応答電文へ格納
                res.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            // 運転状態情報取得終了受付処理ビジネスコンポネント
            OpeStatInfoGetEndAcceptBC opeStatInfoGetEndAcceptBC = new OpeStatInfoGetEndAcceptBC(
                            context);
            opeStatInfoGetEndAcceptBC.action();

            // コミット
            conn.commit();

            // 操作履歴登録電文の編集
            EventHistoryManageBO sendBo = new EventHistoryManageBO();
            // 項番ID
            sendBo.setItemNumId(ITEMNUMID_4);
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
        MHH.debug("運転状態取得終了制御処理ビジネストランザクション終了");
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
 * $Log: OpeStatGetEndCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */