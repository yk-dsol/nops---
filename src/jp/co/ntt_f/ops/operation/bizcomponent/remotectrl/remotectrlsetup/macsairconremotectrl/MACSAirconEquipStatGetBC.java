package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteCtrlSetupStatGetReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.EquipStatGetReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.EquipStatGetReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconRemoteCtrlAcceptBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備状態取得要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MACSAirconEquipStatGetBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconEquipStatGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconEquipStatGetBC.class);

    /**
     * 強制実行確認時に出力する画面用メッセージＩＤです。
     */
    public static final String COMPUL_ACT_CONFIRM = "CD04002";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconEquipStatGetBC(BusinessComponentContext componentContext) {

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

        ReqMACSAirconEquipStatGetParamBO reqBO
                = (ReqMACSAirconEquipStatGetParamBO)
                context.get(ReqMACSAirconEquipStatGetParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("設備状態取得要求処理（開始）");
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

        ReplyMACSAirconEquipStatGetParamBO replyBO
                = (ReplyMACSAirconEquipStatGetParamBO)
                context.get(ReplyMACSAirconEquipStatGetParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("設備状態取得要求処理（終了）");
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
                context.get(ReqMACSAirconEquipStatGetParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconEquipStatGetParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconEquipStatGetParamBO reqBO
                = (ReqMACSAirconEquipStatGetParamBO)
                context.get(ReqMACSAirconEquipStatGetParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconEquipStatGetParamBO replyBO
                = (ReplyMACSAirconEquipStatGetParamBO)
                context.get(ReplyMACSAirconEquipStatGetParamBO.PARAM_KEY);

        /*
         * ＭＡＣＳ空調遠隔制御（外部接続）
         * 設備状態取得要求電文
         */
        EquipStatGetReqBO equipStatGetReqBO = new EquipStatGetReqBO();
        // 東西OPC識別CD
        equipStatGetReqBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
        // ユーザIDです。
        equipStatGetReqBO.setUserId(reqCommonBO.getUserId());
        // 個人ユーザID
        equipStatGetReqBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
        // 個人氏名（漢字）
        equipStatGetReqBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
        // 会社名
        equipStatGetReqBO.setCompanyNm(reqCommonBO.getCompanyNm());
        // 部署名
        equipStatGetReqBO.setBusyoNm(reqCommonBO.getBusyoNm());
        // 端末管理ID
        equipStatGetReqBO.setTermId(reqCommonBO.getTermId());
        // ユーザ区分CD
        equipStatGetReqBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
        // 送信元機能ID
        equipStatGetReqBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
        // 送信元機能名
        equipStatGetReqBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
        // 送信元IPアドレス
        equipStatGetReqBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
        // 画面ID
        equipStatGetReqBO.setGamenId(reqCommonBO.getGamenId());
        // 端末管理ID
        equipStatGetReqBO.setTermId(reqCommonBO.getTermId());
        // 振分区分（設備状態取得要求）
        equipStatGetReqBO.setDistrbDiv(EquipStatGetReqBO.DISTRB_DIV);
        // 装置区分CD
        equipStatGetReqBO.setSotikbnCd(reqBO.getSotikbnCd());
        // 監視装置ID
        equipStatGetReqBO.setSotiId(reqBO.getSotiId());
        context.put(EquipStatGetReqBO.PARAM_KEY, equipStatGetReqBO);

        try {
            // コンポーネント実行
            MacsAirconRemoteCtrlAcceptBC macsAirconRemoteCtrlAcceptBC
                    = new MacsAirconRemoteCtrlAcceptBC(context);
            macsAirconRemoteCtrlAcceptBC.action();
        } catch (EscapeBusinessComponentException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 設備状態取得応答電文
        EquipStatGetReplyBO equipStatGetReplyBO
                = (EquipStatGetReplyBO) context.get(EquipStatGetReplyBO.PARAM_KEY);

        // 状態区分が異常の場合
        if (equipStatGetReplyBO.getStatKbn() != RemoteCtrlSetupStatGetReplyBO.PROCRESULT_NORMAL) {
            doHadleError(equipStatGetReplyBO, context);
            return;
        }

        // 状態区分
        replyBO.setStatKbn(equipStatGetReplyBO.getStatKbn());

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


    /**
     * <p>[概 要] エラー時の処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyBO 設備状態取得応答電文
     * @param context コンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 画面からの遠隔制御処理の場合Exceptionを発生させる
     */
    private void doHadleError(EquipStatGetReplyBO replyBO, BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // ＤＢコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconEquipStatGetParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconEquipStatGetParamBO reqBO
                = (ReqMACSAirconEquipStatGetParamBO)
                context.get(ReqMACSAirconEquipStatGetParamBO.PARAM_KEY);

        // 保守Web識別フラグ
        if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
            // （保守支援Web）の場合
            // ステータス（異常）
            replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
            // エラー内容（状態区分）
            replyCommonBO.setErrorNaiyo(Integer.toString(replyBO.getStatKbn()));
        } else {
            // （設備監視）の場合
            // 処理結果（異常）
            replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
            // メッセージＩＤ（CD04002）
            replyCommonBO.setDialogMessageId(COMPUL_ACT_CONFIRM);

            // メッセージ
            String status = null;
            try {
                status = MultipurpCodeManager.getMultipurpCode(conn, MultipurpCodeManager.EQUIPMENT_STATUS,
                        Integer.toString(replyBO.getStatKbn()), MultipurpCodeManager.CODE_PROP_NM);
            } catch (SQLException e) {
                // データベースアクセスエラー

                throw new BusinessComponentException(e.getMessage(), e);
            }
            replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(COMPUL_ACT_CONFIRM,
                    new String[] {status}));

            throw new EscapeBusinessComponentException();
        }
    }
}
/*
 * $Log: MACSAirconEquipStatGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
