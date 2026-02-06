package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetEndReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetEndReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetEndReqBC;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ReqEndOpeStatGet;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ResEndOpeStatGet;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態情報取得終了受付処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/17 CWK2-0034 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/08/17 野崎 啓史 CWK2-0034 FC2 故障対応
 */
public class OpeStatInfoGetEndAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetEndAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoGetEndAcceptBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得終了受付処理ビジネスコンポネント";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0902";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public OpeStatInfoGetEndAcceptBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 運転状態情報取得終了受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {


        MHH.debug("運転状態情報取得終了受付処理ビジネスコンポネント開始");

        try {

            // 運転状態取得終了要求電文取得
            ReqEndOpeStatGet reqEndOpeStatGet = (ReqEndOpeStatGet) context
                            .get(IRmiMessage.REQUEST_MESSAGE_KEY);

            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 激甚状態を取得
            int gekijin = OpcStateManager.getGekijinFlg(conn, Integer.parseInt(reqEndOpeStatGet.getOpcSbtCd()));
            if (MHH.isDebug()) {
                MHH.debug("激甚状態 [ " + gekijin + "]");
            }

            if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
               || (gekijin == GekijinFlgConstants.RETURN_RECEIPT)) {
                // 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合

                // エラーログ出力
                // CWK2-0034FC2 修正開始
                //OpeStatGetLogUtil.writeErrorLog(FUNCTION_NAME, reqEndOpeStatGet.getUserId(),
                //                OpeStatGetLogUtil.GEKIJIN_STAT_ERROR);
                OpeStatGetLogUtil.writeInfoLog(FUNCTION_NAME, reqEndOpeStatGet.getUserId(),
                                OpeStatGetLogUtil.GEKIJIN_STAT_ERROR);
                // CWK2-0034FC2 修正終了

                throw new EscapeBusinessComponentException();
            }

            // 運転状態取得終了応答電文取得
            ResEndOpeStatGet resEndOpeStatGet = (ResEndOpeStatGet) context
                            .get(IRmiMessage.RESPONSE_MESSAGE_KEY);


            if (MHH.isDebug()) {
                MHH.debug("運転状態取得終了要求電文 [" + reqEndOpeStatGet.toString() + "]");
            }

            // 運転状態情報取得終了要求電文
            OpeStatInfoGetEndReqMsgBO requestBO = new OpeStatInfoGetEndReqMsgBO();

            // 電文ＩＤを設定
            requestBO.setMessageId(null);
            // 東西ＯＰＣ識別ＣＤを設定
            requestBO.setOpcSbtCd(Integer.parseInt(reqEndOpeStatGet.getOpcSbtCd()));
            // ユーザＩＤを設定
            requestBO.setUserId(reqEndOpeStatGet.getUserId());
            // 個人ユーザＩＤを設定
            requestBO.setPersonalUserId(reqEndOpeStatGet.getUserId());
            // 個人氏名（漢字）を設定
            requestBO.setPersonalUserName(reqEndOpeStatGet.getUserName());
            // 会社を設定
            requestBO.setCompanyNm(reqEndOpeStatGet.getCompanyNm());
            // 部署を設定
            requestBO.setBusyoNm(reqEndOpeStatGet.getBusyoNm());
            // 送信元機能名を設定
            requestBO.setSenderFunctionName(reqEndOpeStatGet.getFrameId());
            // 送信元ＩＰアドレスを設定
            requestBO.setSenderIpAddress(reqEndOpeStatGet.getIpAddress());
            // 送信元機能ID
            requestBO.setSenderFunctionId(FUNCTION_ID);

            // 運転状態グループＩＤを設定
            requestBO.setUntngId(Long.parseLong(reqEndOpeStatGet.getUntngId()));
            // 要求管理ＩＤを設定
            requestBO.setYoukyukId(Long.parseLong(reqEndOpeStatGet.getYoukyukId()));

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得終了要求電文 [" + requestBO.toString() + "]");
            }

            // 要求電文をコンポーネントコンテキストに格納
            context.put(OpeStatInfoGetEndReqMsgBO.PARAM_KEY, requestBO);

            // 運転状態情報取得終了応答電文
            OpeStatInfoGetEndReplyMsgBO responseBO
                            = new OpeStatInfoGetEndReplyMsgBO(requestBO);
            responseBO.setSenderFunctionId(FUNCTION_ID);
            responseBO.setSenderFunctionName(FUNCTION_NAME);
            context.put(OpeStatInfoGetEndReplyMsgBO.PARAM_KEY, responseBO);


            // 運転状態情報取得終了要求処理(運転状態情報表示(外部接続)機能)ビジネスコンポネント
            OpeStatInfoGetEndReqBC bc = new OpeStatInfoGetEndReqBC(context);
            bc.action();

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得終了応答電文 ["
                + ((OpeStatInfoGetEndReplyMsgBO)context.get(OpeStatInfoGetEndReplyMsgBO.PARAM_KEY)).toString()
                + "]");
            }

            resEndOpeStatGet.setStat(ResEndOpeStatGet.STAT_NORMAL);
            context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, resEndOpeStatGet);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (BusinessComponentException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            // 運転状態取得開始応答電文取得
            ResEndOpeStatGet resEndOpeStatGet = (ResEndOpeStatGet) context
                            .get(IRmiMessage.RESPONSE_MESSAGE_KEY);
            resEndOpeStatGet.editAsFatalErrorMessage();
            context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, resEndOpeStatGet);

            throw e;
        }

        MHH.debug("運転状態情報取得終了受付処理ビジネスコンポネント終了");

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
 * $Log: OpeStatInfoGetEndAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */