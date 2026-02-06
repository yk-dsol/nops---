package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0034FC2 修正開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
// CWK2-0034FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReqMsgBO;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ReqStartRegIntMeas;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ResStartRegIntMeas;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測管理ID取得受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/18 CWK2-0023 SP 対応。<br>
 *            2006/08/17 CWK2-0034 FC2 対応。<br>
 *            2017/05/15 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 藤本 薫
 * @author 2006/04/18 伊藤正顕 CWK2-0023SP 故障改修
 * @author 2006/08/17 野崎 啓史 CWK2-0034 FC2 故障対応
 * @author 2017/05/15 李 恵真 III-V1-5-1 変更
 */
public final class RegIntMeasManageIdGetAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageIdGetAcceptBC.java,v 1.3 2017/05/16 07:50:18 h-lee Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測管理ID取得受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0801";


    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
          = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasManageIdGetAcceptBC.class);

    /**
     * 激甚状態チェックエラーの場合に出力するメッセージIDです。
     */
    private static final String GEKIJIN_ERROR = "LZ00114";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RegIntMeasManageIdGetAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定間隔計測管理ID取得受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 定間隔計測開始要求パラメータ取得
        ReqStartRegIntMeas reqMsg = (ReqStartRegIntMeas)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

        // DBコネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        try {
            // III-V1-5-1 変更開始
            //// 激甚状態を取得
            //int gekijin = OpcStateManager.getGekijinFlg(conn, Integer.parseInt(reqMsg.getOpcSbtCd()));
            //if (MHH.isDebug()) {
            //    MHH.debug("激甚状態 [ " + gekijin + "]");
            //}

            //if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
            //   || (gekijin == GekijinFlgConstants.RETURN_RECEIPT)) {
                //// 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合
            // 自サーバが運用中サイトサーバであるかをチェック 
            boolean isOperatingSite = OperatingSiteStateManager.isOperatingSite(conn);
            if(!isOperatingSite) {
                //自サーバが運用中サイトサーバではない場合
            // III-V1-5-1 変更終了
                // エラーログ出力
                writeGekinjinErrorLog(reqMsg.getUserId());

                // 応答電文がシステム異常発生を示すよう編集する
                AbstractRmiResponseMessage resMsg = (AbstractRmiResponseMessage)
                                                     context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                resMsg.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }

        // 定間隔計測管理ID取得要求電文
        RegIntMeasManageIdGetReqMsgBO reqBO = new RegIntMeasManageIdGetReqMsgBO();
        reqBO.setOpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd()));
        reqBO.setUserId(reqMsg.getUserId());
        reqBO.setPersonalUserId(reqMsg.getUserId());
        reqBO.setPersonalUserName(reqMsg.getUserName());
        reqBO.setCompanyNm(reqMsg.getCompanyNm());
        reqBO.setBusyoNm(reqMsg.getBusyoNm());
        reqBO.setSenderFunctionName(reqMsg.getFrameId());
        reqBO.setSenderFunctionId(FUNCTION_ID);
        reqBO.setSenderIpAddress(reqMsg.getIpAddress());
        reqBO.setSessionId(reqMsg.getSessionId());
        reqBO.setGamenId(reqMsg.getFrameId());
        reqBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
        reqBO.setBillId(reqMsg.getBillId());
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測管理ID取得要求電文：" + reqBO);
        }
        context.put(RegIntMeasManageIdGetReqMsgBO.PARAM_KEY, reqBO);

        // 定間隔計測管理ID取得要求処理
        IBusinessComponent bc = new RegIntMeasManageIdGetReqBC(context);
        bc.action();

        // 定間隔計測管理ID取得応答電文
        RegIntMeasManageIdGetReplyMsgBO resBO = (RegIntMeasManageIdGetReplyMsgBO)
                                            context.get(RegIntMeasManageIdGetReplyMsgBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測管理ID取得応答電文：" + resBO);
        }

        // ステータス取得
        String stat;
        if (resBO.getErrorNaiyo() == RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_NORMAL
            || resBO.getErrorNaiyo() == RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_DEMANDING) {
            // エラー内容が「正常」または「既に要求中」の場合
            stat = ResStartRegIntMeas.STAT_SUCCESS;
        //CWK2-0023SP 追加開始
        } else if (resBO.getErrorNaiyo() == RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_DISPLAY_LIMIT
            || resBO.getErrorNaiyo() == RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_REQUEST_LIMIT) {
            // エラー内容が「表示数上限エラー」または「要求数上限エラー」の場合
            stat = ResStartRegIntMeas.STAT_SUCCESS;
            resBO.setErrorNaiyo(Integer.parseInt(ResStartRegIntMeas.ERRORNAIYO_REQUEST_OVER));
        //CWK2-0023SP 追加終了
        } else {
            // 上記以外の場合
            stat = ResStartRegIntMeas.STAT_ERROR;
        }
        // 定間隔計測管理ID取得
        String[] teikankId = new String[resBO.getGroupNum()];
        for (int i = 0; i < teikankId.length; i++) {
            // 16桁まで左に0埋め
            teikankId[i] = StringUtil.leftPadding
                           (String.valueOf(resBO.getGroupList()[i].getTeikanKid()), "0", 16);
        }

        // 定間隔計測開始応答パラメータ編集
        ResStartRegIntMeas resMsg = (ResStartRegIntMeas)context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
        resMsg.setStat(stat);
        resMsg.setErrorNaiyo(String.valueOf(resBO.getErrorNaiyo()));
        resMsg.setReqRENums(String.valueOf(resBO.getGroupNum()));
        resMsg.setTeikankId(teikankId);

    }

    /**
     * <p>[概 要] 激甚チェックのエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    private void writeGekinjinErrorLog(String userId) {
        // CWK2-0034FC2 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        // CWK2-0034FC2 修正終了
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(GEKIJIN_ERROR);
        logHelper.writeLog();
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
 * $Log: RegIntMeasManageIdGetAcceptBC.java,v $
 * Revision 1.3  2017/05/16 07:50:18  h-lee
 * III-V1-5-1 変更CDレビュー反映（1.コメント修正　2.不要処理削除)
 *
 */
