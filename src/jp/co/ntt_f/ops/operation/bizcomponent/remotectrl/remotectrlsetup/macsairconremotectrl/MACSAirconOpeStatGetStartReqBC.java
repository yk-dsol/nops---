package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
//CWK2-0011SP 削除開始
//import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
//import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReplyMsgBO;
//import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReqBC;
//import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReqMsgBO;
//CWK2-0011SP 削除終了
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetStartReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetStartReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetStartReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 運転状態取得開始要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/04/10 伊藤 正顕 CWK2-0011 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/10 伊藤 正顕 CWK2-0011 SP 故障対応
 */
public final class MACSAirconOpeStatGetStartReqBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconOpeStatGetStartReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconOpeStatGetStartReqBC.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconOpeStatGetStartReqBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ReqMACSAirconOpeStatGetStartReqParamBO reqBO
                = (ReqMACSAirconOpeStatGetStartReqParamBO)
                context.get(ReqMACSAirconOpeStatGetStartReqParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態取得開始要求処理（開始）");
            MHH.debug(reqBO.toString());
        }
    }


    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyMACSAirconOpeStatGetStartReqParamBO replyBO
                = (ReplyMACSAirconOpeStatGetStartReqParamBO)
                context.get(ReplyMACSAirconOpeStatGetStartReqParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態取得開始要求処理（終了）");
            MHH.debug(replyBO.toString());
        }
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 共通パラメータ（要求）
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
                context.get(ReqMACSAirconOpeStatGetStartReqParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconOpeStatGetStartReqParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconOpeStatGetStartReqParamBO reqBO
                = (ReqMACSAirconOpeStatGetStartReqParamBO)
                context.get(ReqMACSAirconOpeStatGetStartReqParamBO.PARAM_KEY);
        //CWK2-0011SP 削除開始
//      // 個別パラメータ（応答）
//      ReplyMACSAirconOpeStatGetStartReqParamBO replyBO
//              = (ReplyMACSAirconOpeStatGetStartReqParamBO)
//              context.get(ReplyMACSAirconOpeStatGetStartReqParamBO.PARAM_KEY);
        //CWK2-0011SP 削除終了

        //CWK2-0011SP 削除開始
//      /*
//       * 運転状態情報表示（外部接続）
//       * 運転状態グループID取得要求電文
//       */
//      OpeStatGroupIdGetReqMsgBO opeStatGroupIdGetReqMsgBO = new OpeStatGroupIdGetReqMsgBO();
//      // 東西OPC識別CD
//      opeStatGroupIdGetReqMsgBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
//      // ユーザID
//      opeStatGroupIdGetReqMsgBO.setUserId(reqCommonBO.getUserId());
//      // 個人ユーザID
//      opeStatGroupIdGetReqMsgBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
//      // 個人氏名（漢字）
//      opeStatGroupIdGetReqMsgBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
//      // 会社名
//      opeStatGroupIdGetReqMsgBO.setCompanyNm(reqCommonBO.getCompanyNm());
//      // 部署名
//      opeStatGroupIdGetReqMsgBO.setBusyoNm(reqCommonBO.getBusyoNm());
//      // 端末管理ID
//      opeStatGroupIdGetReqMsgBO.setTermId(reqCommonBO.getTermId());
//      // ユーザ区分CD
//      opeStatGroupIdGetReqMsgBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
//      // 送信元機能ID
//      opeStatGroupIdGetReqMsgBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
//      // 送信元機能名
//      opeStatGroupIdGetReqMsgBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
//      // 送信元IPアドレス
//      opeStatGroupIdGetReqMsgBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
//      // 画面ID
//      opeStatGroupIdGetReqMsgBO.setGamenId(reqCommonBO.getGamenId());
//      // セッションID
//      opeStatGroupIdGetReqMsgBO.setSessionId(reqCommonBO.getSessId());
//      // 保守Web識別フラグ
//      opeStatGroupIdGetReqMsgBO.setHwebFlg(reqBO.getHwebFlg());
//      // 処理番号（0xB3）
//      opeStatGroupIdGetReqMsgBO.setShoriNo(new ShoriNo((byte) 0xB3).toDBValue());
//      // 監視装置ID
//      opeStatGroupIdGetReqMsgBO.setSotiId(reqBO.getSotiId());
//      // 遠隔制御要求管理ID
//      opeStatGroupIdGetReqMsgBO.setEnkseYoukyukId(reqBO.getYoukyukId());
//      context.put(OpeStatGroupIdGetReqMsgBO.PARAM_KEY, opeStatGroupIdGetReqMsgBO);
//
//      // コンポーネント実行
//      try {
//          OpeStatGroupIdGetReqBC opeStatGroupIdGetReqBC = new OpeStatGroupIdGetReqBC(context);
//          opeStatGroupIdGetReqBC.action();
//      } catch (EscapeBusinessComponentException e) {
//
//          throw new BusinessComponentException(e.getMessage(), e);
//      }
//
//      // 運転状態グループID取得応答電文
//      OpeStatGroupIdGetReplyMsgBO opeStatGroupIdGetReplyMsgBO
//              = (OpeStatGroupIdGetReplyMsgBO)
//              context.get(OpeStatGroupIdGetReplyMsgBO.PARAM_KEY);
//
//      // 処理結果
//      if (opeStatGroupIdGetReplyMsgBO.getShoriKekka() != OpeStatGroupIdGetReplyMsgBO.SHORIKEKKA_NORMAL
//              && opeStatGroupIdGetReplyMsgBO.getShoriKekka() != OpeStatGroupIdGetReplyMsgBO.SHORIKEKKA_YOKYU) {
//          // （正常）以外、かつ（既に要求中）以外の場合
//          // 保守Webフラグ
//          if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
//              // （保守支援Ｗｅｂ）の場合
//              // ステータス（異常）
//              replyCommonBO.setStatus(
//                      AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
//              // エラー内容（システム異常）
//              replyCommonBO.setErrorNaiyo(
//                      AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
//          } else {
//              // 上記以外（設備監視）の場合
//              // 処理結果（異常）
//              replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
//              // メッセージID
//              replyCommonBO.setDialogMessageId(opeStatGroupIdGetReplyMsgBO.getDialogMessageId());
//              // メッセージ
//              replyCommonBO.setDialogMessage(
//                      MessageHandlerUtil.getMessage(replyCommonBO.getDialogMessageId()));
//          }
//
//          throw new EscapeBusinessComponentException();
//      }
        //CWK2-0011SP 削除終了

        //CWK2-0011SP 追加開始
        // 運転状態グループID取得処理（応答）パラメータ
        ReplyMACSAirconOpeStatGroupIdGetParamBO replyMACSAirconOpeStatGroupIdGetParamBO =
            (ReplyMACSAirconOpeStatGroupIdGetParamBO)context.get(ReplyMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);
        //CWK2-0011SP 追加終了

        /*
         * 運転状態情報表示（外部接続）
         * 運転状態情報取得開始要求電文
         */
        OpeStatInfoGetStartReqMsgBO opeStatInfoGetStartReqMsgBO = new OpeStatInfoGetStartReqMsgBO();
        // 東西OPC識別CD
        opeStatInfoGetStartReqMsgBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
        // ユーザID
        opeStatInfoGetStartReqMsgBO.setUserId(reqCommonBO.getUserId());
        // 個人ユーザID
        opeStatInfoGetStartReqMsgBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
        // 個人氏名（漢字）
        opeStatInfoGetStartReqMsgBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
        // 会社名
        opeStatInfoGetStartReqMsgBO.setCompanyNm(reqCommonBO.getCompanyNm());
        // 部署名
        opeStatInfoGetStartReqMsgBO.setBusyoNm(reqCommonBO.getBusyoNm());
        // 端末管理ID
        opeStatInfoGetStartReqMsgBO.setTermId(reqCommonBO.getTermId());
        // ユーザ区分CD
        opeStatInfoGetStartReqMsgBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
        // 送信元機能ID
        opeStatInfoGetStartReqMsgBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
        // 送信元機能名
        opeStatInfoGetStartReqMsgBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
        // 送信元IPアドレス
        opeStatInfoGetStartReqMsgBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
        // 運転状態グループID
        //CWK2-0011SP 行修正
        //opeStatInfoGetStartReqMsgBO.setUntngId(opeStatGroupIdGetReplyMsgBO.getUntngId());
        opeStatInfoGetStartReqMsgBO.setUntngId(replyMACSAirconOpeStatGroupIdGetParamBO.getUntngId());
        // 監視装置ID
        opeStatInfoGetStartReqMsgBO.setSotiId(reqBO.getSotiId());
        context.put(OpeStatInfoGetStartReqMsgBO.PARAM_KEY, opeStatInfoGetStartReqMsgBO);

        // コンポーネント実行
        try {
            OpeStatInfoGetStartReqBC opeStatInfoGetStartReqBC = new OpeStatInfoGetStartReqBC(context);
            opeStatInfoGetStartReqBC.action();
        } catch (EscapeBusinessComponentException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 運転状態情報取得開始応答電文
        OpeStatInfoGetStartReplyMsgBO opeStatInfoGetStartReplyMsgBO
                = (OpeStatInfoGetStartReplyMsgBO)
                context.get(OpeStatInfoGetStartReplyMsgBO.PARAM_KEY);

        // エラー判定
        if (!ProcessResultConstants.NORMAL.equals(opeStatInfoGetStartReplyMsgBO.getProcessResult())) {
            // （異常）の場合
            // 保守Webフラグ
            if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                // （保守支援Ｗｅｂ）の場合
                // ステータス（異常）
                replyCommonBO.setStatus(
                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
                // エラー内容（システム異常）
                replyCommonBO.setErrorNaiyo(
                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
            } else {
                // 上記以外（設備監視）の場合
                replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
                // メッセージID
                replyCommonBO.setDialogMessageId(opeStatInfoGetStartReplyMsgBO.getDialogMessageId());
                // メッセージ
                replyCommonBO.setDialogMessage(
                        MessageHandlerUtil.getMessage(replyCommonBO.getDialogMessageId()));
            }

            throw new EscapeBusinessComponentException();
        }

        //CWK2-0011SP 削除開始
        //// 運転状態グループID
        //replyBO.setUntngId(replyMACSAirconOpeStatGroupIdGetParamBO.getUntngId());
        //// 要求管理ID
        //replyBO.setYoukyukId(replyMACSAirconOpeStatGroupIdGetParamBO.getYoukyukId());
        //CWK2-0011SP 削除終了

        // 処理結果（正常）
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
        // ステータス（正常）
        replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
        // エラー内容（正常）
        replyCommonBO.setErrorNaiyo(
                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);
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
 * $Log: MACSAirconOpeStatGetStartReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
