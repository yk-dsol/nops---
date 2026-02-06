package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.DivSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlSetupStartReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlSetupStartReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlStartReqBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 遠隔制御開始処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MACSAirconRemoteCtrlStartBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlStartBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconRemoteCtrlStartBC.class);

    /**
     * 選択設備異常により、制御が実行できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String SOTI_ABNORMAl_ERROR = "CD04012";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconRemoteCtrlStartBC(BusinessComponentContext componentContext) {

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

        ReqMACSAirconRemoteCtrlStartParamBO reqBO
                = (ReqMACSAirconRemoteCtrlStartParamBO)
                context.get(ReqMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("隔制御開始処理（開始）");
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

        ReplyMACSAirconRemoteCtrlStartParamBO replyBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO)
                context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("隔制御開始処理（終了）");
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

        // ＤＢコネクション
        DBConnection conn
                = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 共通パラメータ（要求）
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
                context.get(ReqMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconRemoteCtrlStartParamBO reqBO
                = (ReqMACSAirconRemoteCtrlStartParamBO)
                context.get(ReqMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconRemoteCtrlStartParamBO replyBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO)
                context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        /*
         * 遠隔制御設定の取得
         */
        // 起動区分
        if (reqBO.getStartKbn() == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_ACTBUTTONPUSH
                || reqBO.getStartKbn() == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_NOTMAINTESUPPORTSTART) {
            // （実行ボタン押下）、もしくは（保守支援開始以外）の場合

            // conditionBO
            RemoteCtrlSetupGetBO reqRemoteCtrlSetupGetBO = new RemoteCtrlSetupGetBO();
            // 監視装置ID
            reqRemoteCtrlSetupGetBO.setSotiId(reqBO.getSotiId());

            List resultList = null;
            try {
                // DAO
                RemoteCtrlSetupGetDAO remoteCtrlSetupGetDAO
                        = new RemoteCtrlSetupGetDAO(reqCommonBO.getPersonalUserId());
                resultList = (List) remoteCtrlSetupGetDAO.select(conn, reqRemoteCtrlSetupGetBO);
            } catch (SQLException e) {
                // データベースアクセスエラー

                throw new BusinessComponentException(e.getMessage(), e);
            }

            // 件数
            if (resultList.size() >= 1) {
                // １件以上の場合
                // 正常終了
                RemoteCtrlSetupGetBO replyRemoteCtrlSetupGetBO = (RemoteCtrlSetupGetBO) resultList.get(0);
                // 要求管理ID
                replyBO.setYoukyukId(replyRemoteCtrlSetupGetBO.getYoukyukId());
                // 遠隔制御設定ID
                replyBO.setEnkseId(replyRemoteCtrlSetupGetBO.getEnkseId());

                // 処理結果（正常）
                replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
                // ステータス（正常）
                replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
                // エラー内容（正常）
                replyCommonBO.setErrorNaiyo(
                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);

                return;
            }
        }

        /*
         * 遠隔制御設定（外部接続）
         * 遠隔制御設定開始要求電文
         */
        RemoteCtrlSetupStartReqBO remoteCtrlSetupStartReqBO = new RemoteCtrlSetupStartReqBO();
        // 東西OPC識別CD
        remoteCtrlSetupStartReqBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
        // ユーザID
        remoteCtrlSetupStartReqBO.setUserId(reqCommonBO.getUserId());
        // 個人ユーザID
        remoteCtrlSetupStartReqBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
        // 個人氏名（漢字）
        remoteCtrlSetupStartReqBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
        // 会社名
        remoteCtrlSetupStartReqBO.setCompanyNm(reqCommonBO.getCompanyNm());
        // 部署名
        remoteCtrlSetupStartReqBO.setBusyoNm(reqCommonBO.getBusyoNm());
        // 端末管理ID
        remoteCtrlSetupStartReqBO.setTermId(reqCommonBO.getTermId());
        // ユーザ区分CD
        remoteCtrlSetupStartReqBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
        // 送信元機能ID
        remoteCtrlSetupStartReqBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
        // 送信元機能名
        remoteCtrlSetupStartReqBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
        // 送信元IPアドレス
        remoteCtrlSetupStartReqBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
        // 画面ID
        remoteCtrlSetupStartReqBO.setGamenId(reqCommonBO.getGamenId());
        // セッションID
        remoteCtrlSetupStartReqBO.setSessionId(reqCommonBO.getSessId());
        // 保守Web識別フラグ
        remoteCtrlSetupStartReqBO.setHWebFlg(reqBO.getHwebFlg());
        // 監視装置ID
        remoteCtrlSetupStartReqBO.setSotiId(reqBO.getSotiId());
        // 制御区分（初期値）
        remoteCtrlSetupStartReqBO.setContlKbn(ContlKbnCdConstants.INITIAL_VALUE);
        // 制御・リレー番号（初期値）
        remoteCtrlSetupStartReqBO.setSeigyoRelayNo(RemoteCtrlSetupStartReqBO.SEIGYORELAYNO_IINITIAL_VALUE);
        // 遠隔制御項目（初期値）
        remoteCtrlSetupStartReqBO.setSeigyoKomoku(RemoteCtrlSetupStartReqBO.SEIGYOKOMOKU_IINITIAL_VALUE);
        // デバイス識別フラグ（初期値）
        remoteCtrlSetupStartReqBO.setDivSbtFlg(DivSbtFlgConstants.INITIAL_VALUE);
        // 実施者所属会社名称
        remoteCtrlSetupStartReqBO.setJissiKaiNm(reqBO.getCtrlKaiNm());
        // 実施者所属部署名称
        remoteCtrlSetupStartReqBO.setJissiBunmNm(reqBO.getCtrlBunmNm());
        // 実施者名
        remoteCtrlSetupStartReqBO.setJissiNm(reqBO.getCtrlTantouNm());
        // 実施者ID
        remoteCtrlSetupStartReqBO.setJissiId(reqBO.getCtrlUserId());
        // 端末種別名称
        remoteCtrlSetupStartReqBO.setTermSbtNm(reqBO.getTermSbtNm());
        // 要求管理ID
        remoteCtrlSetupStartReqBO.setYoukyukId(reqBO.getYoukyukId());
        context.put(RemoteCtrlSetupStartReqBO.PARAM_KEY, remoteCtrlSetupStartReqBO);

        try {
            // コンポーネント実行
            RemoteCtrlStartReqBC remoteCtrlStartReqBC = new RemoteCtrlStartReqBC(context);
            remoteCtrlStartReqBC.action();
        } catch (EscapeBusinessComponentException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 遠隔制御設定開始応答電文
        RemoteCtrlSetupStartReplyBO remoteCtrlSetupStartReplyBO =
            (RemoteCtrlSetupStartReplyBO) context.get(RemoteCtrlSetupStartReplyBO.PARAM_KEY);

        // 処理結果
        if (!RemoteCtrlSetupStartReplyBO.STATUS_NORMAL.equals(remoteCtrlSetupStartReplyBO.getStatus())) {
            // （異常）の場合
            doHandleError(remoteCtrlSetupStartReplyBO, context);

            throw new EscapeBusinessComponentException();
        }

        // 要求管理ID
        replyBO.setYoukyukId(remoteCtrlSetupStartReplyBO.getYoukyukId());
        // 遠隔制御設定ID
        replyBO.setEnkseId(remoteCtrlSetupStartReplyBO.getEnkseId());

        // 処理結果（正常）
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
        // ステータス（正常）
        replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
        // エラー内容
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
     * @param context コンテキスト
     * @param replyBo 遠隔制御設定開始応答電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doHandleError(RemoteCtrlSetupStartReplyBO replyBo, BusinessComponentContext context)
            throws BusinessComponentException {

        // ＤＢコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconRemoteCtrlStartParamBO reqBO
                = (ReqMACSAirconRemoteCtrlStartParamBO)
                context.get(ReqMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        // 保守Web識別フラグ
        if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
            // （保守支援Ｗｅｂ）の場合
            // ステータス（異常）
            replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
            // エラー内容
            replyCommonBO.setErrorNaiyo(Integer.toString(replyBo.getStatusKbn()));
        } else {
            // （設備監視）の場合
            // 処理結果（異常）
            replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
            // メッセージID（CD04012）
            replyCommonBO.setDialogMessageId(SOTI_ABNORMAl_ERROR);

            // メッセージ
            String statusKbn = null;
            try {
                statusKbn = MultipurpCodeManager.getMultipurpCode(conn, MultipurpCodeManager.REMOTE_CTRL_REPLY_CONTENTS,
                        Integer.toString(replyBo.getStatusKbn()), MultipurpCodeManager.CODE_PROP_NM);
            } catch (SQLException e) {
                // データベースアクセスエラー

                throw new BusinessComponentException(e.getMessage(), e);
            }
            replyCommonBO.setDialogMessage(
                    MessageHandlerUtil.getMessage(SOTI_ABNORMAl_ERROR, new String[] {statusKbn}));
        }
    }
}
/*
 * $Log: MACSAirconRemoteCtrlStartBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
