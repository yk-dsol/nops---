package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetEndReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetEndReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 運転状態取得終了要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MACSAirconOpeStatGetEndReqBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconOpeStatGetEndReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconOpeStatGetEndReqBC.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconOpeStatGetEndReqBC(BusinessComponentContext componentContext) {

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

        ReqMACSAirconOpeStatGetEndReqParamBO reqBO
                = (ReqMACSAirconOpeStatGetEndReqParamBO)
                context.get(ReqMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態取得終了要求処理（開始）");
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

        ReplyMACSAirconOpeStatGetEndReqParamBO replyBO
                = (ReplyMACSAirconOpeStatGetEndReqParamBO)
                context.get(ReplyMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態取得終了要求処理（終了）");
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
                context.get(ReqMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconOpeStatGetEndReqParamBO reqBO
                = (ReqMACSAirconOpeStatGetEndReqParamBO)
                context.get(ReqMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY);

        /*
         * 運転状態取得表示（外部接続）機能
         * 運転状態取得終了要求電文
         */
        OpeStatInfoGetEndReqMsgBO opeStatInfoGetEndReqMsgBO = new OpeStatInfoGetEndReqMsgBO();
        // 東西OPC識別CD
        opeStatInfoGetEndReqMsgBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
        // ユーザID
        opeStatInfoGetEndReqMsgBO.setUserId(reqCommonBO.getUserId());
        // 個人ユーザID
        opeStatInfoGetEndReqMsgBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
        // 個人氏名（漢字）
        opeStatInfoGetEndReqMsgBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
        // 会社名
        opeStatInfoGetEndReqMsgBO.setCompanyNm(reqCommonBO.getCompanyNm());
        // 部署名
        opeStatInfoGetEndReqMsgBO.setBusyoNm(reqCommonBO.getBusyoNm());
        // 端末管理ID
        opeStatInfoGetEndReqMsgBO.setTermId(reqCommonBO.getTermId());
        // ユーザ区分CD
        opeStatInfoGetEndReqMsgBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
        // 送信元機能ID
        opeStatInfoGetEndReqMsgBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
        // 送信元機能名
        opeStatInfoGetEndReqMsgBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
        // 送信元IPアドレス
        opeStatInfoGetEndReqMsgBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
        // 運転状態グループID
        opeStatInfoGetEndReqMsgBO.setUntngId(reqBO.getUntngId());
        // 要求管理ID
        opeStatInfoGetEndReqMsgBO.setYoukyukId(reqBO.getYoukyukId());
        context.put(OpeStatInfoGetEndReqMsgBO.PARAM_KEY, opeStatInfoGetEndReqMsgBO);

        // コンポーネント実行
        try {
            OpeStatInfoGetEndReqBC opeStatInfoGetEndReqBC = new OpeStatInfoGetEndReqBC(context);
            opeStatInfoGetEndReqBC.action();
        } catch (EscapeBusinessComponentException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 共通パラメータ（応答）
        // 処理結果（正常）
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
        // ステータス（正常）
        replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
        // エラー内容（正常）
        replyCommonBO.setErrorNaiyo(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);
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
 * $Log: MACSAirconOpeStatGetEndReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
