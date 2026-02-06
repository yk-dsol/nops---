package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.AirconTemptSetupValGetReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.AirconTemptSetupValGetReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconRemoteCtrlAcceptBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＭＡＣＳ空調温度設定値取得開始要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/2/24 CWK2-0089 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/2/24 藤本 薫 CWK2-0089 SI3 JTEST改善
 */
public final class MACSAirconTemptSetupValGetStartReqBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconTemptSetupValGetStartReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconTemptSetupValGetStartReqBC.class);



    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconTemptSetupValGetStartReqBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }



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

        ReqMACSAirconTemptSetupValGetStartReqParamBO reqBO
                = (ReqMACSAirconTemptSetupValGetStartReqParamBO)
                context.get(ReqMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("ＭＡＣＳ空調温度設定値取得開始要求処理（開始）");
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

        ReplyMACSAirconTemptSetupValGetStartReqParamBO replyBO
                = (ReplyMACSAirconTemptSetupValGetStartReqParamBO)
                context.get(ReplyMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("ＭＡＣＳ空調温度設定値取得開始要求処理（終了）");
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
                context.get(ReqMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconTemptSetupValGetStartReqParamBO reqBO
                = (ReqMACSAirconTemptSetupValGetStartReqParamBO)
                context.get(ReqMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconTemptSetupValGetStartReqParamBO replyBO
                = (ReplyMACSAirconTemptSetupValGetStartReqParamBO)
                context.get(ReplyMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);
        /*
         * ＭＡＣＳ空調遠隔制御（外部接続）
         * ＭＡＣＳ空調温度設定値取得要求電文
         */
        AirconTemptSetupValGetReqBO airconTemptSetupValGetReqBO = new AirconTemptSetupValGetReqBO();
        // 東西OPC識別CD
        airconTemptSetupValGetReqBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
        // ユーザIDです。
        airconTemptSetupValGetReqBO.setUserId(reqCommonBO.getUserId());
        // 個人ユーザID
        airconTemptSetupValGetReqBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
        // 個人氏名（漢字）
        airconTemptSetupValGetReqBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
        // 会社名
        airconTemptSetupValGetReqBO.setCompanyNm(reqCommonBO.getCompanyNm());
        // 部署名
        airconTemptSetupValGetReqBO.setBusyoNm(reqCommonBO.getBusyoNm());
        // 端末管理ID
        airconTemptSetupValGetReqBO.setTermId(reqCommonBO.getTermId());
        // ユーザ区分CD
        airconTemptSetupValGetReqBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
        // 送信元機能ID
        airconTemptSetupValGetReqBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
        // 送信元機能名
        airconTemptSetupValGetReqBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
        // 送信元IPアドレス
        airconTemptSetupValGetReqBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
        // 振分区分（空調温度設定値取得要求）
        airconTemptSetupValGetReqBO.setDistrbDiv(AirconTemptSetupValGetReqBO.DISTRB_DIV);
        // 制御区分（温度取得）
        airconTemptSetupValGetReqBO.setContlKbn(ContlKbnCdConstants.TEMPT_GET);
        // 装置区分CD
        // CWK2-0089 SI3 修正行
        // airconTemptSetupValGetReqBO.setSotikbnCd((short) reqBO.getSotikbnCd());
        airconTemptSetupValGetReqBO.setSotikbnCd(reqBO.getSotikbnCd());
        // 要求管理ID
        airconTemptSetupValGetReqBO.setYoukyukId(reqBO.getYoukyukId());
        // 監視装置ID
        airconTemptSetupValGetReqBO.setSotiId(reqBO.getSotiId());
        // ゾーン番号
        airconTemptSetupValGetReqBO.setZoneNo(reqBO.getZoneNo());
        // 保守Web識別フラグ
        // CWK2-0089 SI3 修正行
        // airconTemptSetupValGetReqBO.setHwebFlg((short) reqBO.getHwebFlg());
        airconTemptSetupValGetReqBO.setHwebFlg(reqBO.getHwebFlg());
        context.put(AirconTemptSetupValGetReqBO.PARAM_KEY, airconTemptSetupValGetReqBO);

        try {
            // コンポーネント実行
            MacsAirconRemoteCtrlAcceptBC macsAirconRemoteCtrlAcceptBC
                    = new MacsAirconRemoteCtrlAcceptBC(context);
            macsAirconRemoteCtrlAcceptBC.action();
        } catch (EscapeBusinessComponentException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // ＭＡＣＳ空調温度設定値取得応答電文
        AirconTemptSetupValGetReplyBO airconTemptSetupValGetReplyBO
                = (AirconTemptSetupValGetReplyBO) context.get(AirconTemptSetupValGetReplyBO.PARAM_KEY);

        // 処理結果
        if (!AirconTemptSetupValGetReplyBO.STATUS_NORMAL.equals(airconTemptSetupValGetReplyBO.getStatus())) {
            doHadleError(airconTemptSetupValGetReplyBO, context);

            throw new EscapeBusinessComponentException();
        }

        // 温度情報グループID
        replyBO.setOndgId(airconTemptSetupValGetReplyBO.getOndgId());

        // 処理結果（正常）
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
        // ステータス（正常）
        replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
        // エラー内容
        replyCommonBO.setErrorNaiyo(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);
        context.put(ReplyMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY, replyBO);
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


    /**
     * <p>[概 要] エラー時の処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param replyBo 遠隔制御設定開始応答電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doHadleError(AirconTemptSetupValGetReplyBO replyBo, BusinessComponentContext context)
            throws BusinessComponentException {

        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconTemptSetupValGetStartReqParamBO reqBO
                = (ReqMACSAirconTemptSetupValGetStartReqParamBO)
                context.get(ReqMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);

        // 保守Webフラグ
        if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
            // （保守支援Web）の場合
            // ステータス（異常）
            replyCommonBO.setStatus(
                    AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
            // エラー内容
            replyCommonBO.setErrorNaiyo(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
        } else {
            // 上記以外（設備監視）の場合
            // 処理結果（異常）
            replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
            // メッセージID
            replyCommonBO.setDialogMessageId(replyBo.getDialogMessageId());
            // メッセージ
            replyCommonBO.setDialogMessage(
                    MessageHandlerUtil.getMessage(replyBo.getDialogMessageId()));
        }
    }
}

/*
 * $Log: MACSAirconTemptSetupValGetStartReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
