package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

//CWK2-0228PT2 追加開始
import java.sql.SQLException;

import java.util.List;
//CWK2-0228PT2 追加終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//CWK2-0228PT2 追加終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
//CWK2-0228PT2 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
//CWK2-0228PT2 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.IOpeStatGetInfo;
//CWK2-0228PT2 追加終了
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReqMsgBO;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResStartRemoteCtrl;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 運転状態グループID取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] CWK2-0011SP 対応により追加。
 *            2006/08/22 CWK2-0228PT2 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/06 伊藤 正顕 初版
 * @author 2006/08/22 瀧宮 善正 CWK2-0228PT2 故障対応
 */
public final class MACSAirconOpeStatGroupIdGetBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconOpeStatGroupIdGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconOpeStatGroupIdGetBC.class);

    /**
     * 要求装置数が上限を超えた場合に出力する画面用メッセージＩＤです。
     */
    private static final String REQUEST_LIMIT_OVER_INFOMATION = "CD04021";

    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconOpeStatGroupIdGetBC(BusinessComponentContext componentContext) {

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

        ReqMACSAirconOpeStatGroupIdGetParamBO reqBO
                = (ReqMACSAirconOpeStatGroupIdGetParamBO)
                context.get(ReqMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態グループID取得処理（開始）");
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

        ReplyMACSAirconOpeStatGroupIdGetParamBO replyBO
                = (ReplyMACSAirconOpeStatGroupIdGetParamBO)
                context.get(ReplyMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態グループID取得処理（終了）");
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

        //CWK2-0228PT2 追加開始
        // DBコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        //CWK2-0228PT2 追加終了

        // 共通パラメータ（要求）
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
                context.get(ReqMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconOpeStatGroupIdGetParamBO reqBO
                = (ReqMACSAirconOpeStatGroupIdGetParamBO)
                context.get(ReqMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconOpeStatGroupIdGetParamBO replyBO
                = (ReplyMACSAirconOpeStatGroupIdGetParamBO)
                context.get(ReplyMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);

        /*
         * 運転状態情報表示（外部接続）
         * 運転状態グループID取得要求電文
         */
        OpeStatGroupIdGetReqMsgBO opeStatGroupIdGetReqMsgBO = new OpeStatGroupIdGetReqMsgBO();
        // 東西OPC識別CD
        opeStatGroupIdGetReqMsgBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
        // ユーザID
        opeStatGroupIdGetReqMsgBO.setUserId(reqCommonBO.getUserId());
        // 個人ユーザID
        opeStatGroupIdGetReqMsgBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
        // 個人氏名（漢字）
        opeStatGroupIdGetReqMsgBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
        // 会社名
        opeStatGroupIdGetReqMsgBO.setCompanyNm(reqCommonBO.getCompanyNm());
        // 部署名
        opeStatGroupIdGetReqMsgBO.setBusyoNm(reqCommonBO.getBusyoNm());
        // 端末管理ID
        opeStatGroupIdGetReqMsgBO.setTermId(reqCommonBO.getTermId());
        // ユーザ区分CD
        opeStatGroupIdGetReqMsgBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
        // 送信元機能ID
        opeStatGroupIdGetReqMsgBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
        // 送信元機能名
        opeStatGroupIdGetReqMsgBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
        // 送信元IPアドレス
        opeStatGroupIdGetReqMsgBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
        // 画面ID
        opeStatGroupIdGetReqMsgBO.setGamenId(reqCommonBO.getGamenId());
        // セッションID
        opeStatGroupIdGetReqMsgBO.setSessionId(reqCommonBO.getSessId());
        // 保守Web識別フラグ
        opeStatGroupIdGetReqMsgBO.setHwebFlg(reqBO.getHwebFlg());
        // 処理番号（0xB3）
        opeStatGroupIdGetReqMsgBO.setShoriNo(new ShoriNo((byte) 0xB3).toDBValue());
        // 監視装置ID
        opeStatGroupIdGetReqMsgBO.setSotiId(reqBO.getSotiId());
        // 遠隔制御要求管理ID
        opeStatGroupIdGetReqMsgBO.setEnkseYoukyukId(reqBO.getYoukyukId());
        // 上限値チェック要否フラグ
        opeStatGroupIdGetReqMsgBO.setLimitCheckFlg(true);
        context.put(OpeStatGroupIdGetReqMsgBO.PARAM_KEY, opeStatGroupIdGetReqMsgBO);

        //CWK2-0228PT2 追加開始
        try {
            /*
             * 運転状態情報項目(試験項目)のチェック
             */
            this.isOpeStatInfoItem(conn, reqCommonBO.getUserId(), reqBO, replyBO);
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (replyBO.getOpeStatKomokuKekka() == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI) {
        //CWK2-0228PT2 追加終了

            // コンポーネント実行
            try {
                OpeStatGroupIdGetReqBC opeStatGroupIdGetReqBC = new OpeStatGroupIdGetReqBC(context);
                opeStatGroupIdGetReqBC.action();
            } catch (EscapeBusinessComponentException e) {
                // 処理を行なわない
            }

            // 運転状態グループID取得応答電文
            OpeStatGroupIdGetReplyMsgBO opeStatGroupIdGetReplyMsgBO
                    = (OpeStatGroupIdGetReplyMsgBO)
                    context.get(OpeStatGroupIdGetReplyMsgBO.PARAM_KEY);

            // 処理結果
            if (opeStatGroupIdGetReplyMsgBO.getShoriKekka() == OpeStatGroupIdGetReplyMsgBO.SHORIKEKKA_NORMAL
                    || opeStatGroupIdGetReplyMsgBO.getShoriKekka() == OpeStatGroupIdGetReplyMsgBO.SHORIKEKKA_YOKYU) {
                // （正常）または（既に要求中）の場合

                // 運転状態グループID
                replyBO.setUntngId(opeStatGroupIdGetReplyMsgBO.getUntngId());
                // 要求管理ID
                replyBO.setYoukyukId(opeStatGroupIdGetReplyMsgBO.getYoukyukId());
                // 処理結果（正常）
                replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
                // ステータス（正常）
                replyCommonBO.setStatus(ResStartRemoteCtrl.STAT_SUCCESS);
                // エラー内容（正常）
                replyCommonBO.setErrorNaiyo(ResStartRemoteCtrl.ERRORNAIYO_SUCCESS);

            } else if (opeStatGroupIdGetReplyMsgBO.getShoriKekka()
                        == OpeStatGroupIdGetReplyMsgBO.DISPLAY_LIMIT_ERROR
                    || opeStatGroupIdGetReplyMsgBO.getShoriKekka()
                        == OpeStatGroupIdGetReplyMsgBO.REQUEST_LIMIT_ERROR) {
                //（表示制限エラー）または（要求数制限エラー）の場合

                if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                    // （保守支援Ｗｅｂ）の場合

                    // ステータス（正常）
                    replyCommonBO.setStatus(ResStartRemoteCtrl.STAT_ERROR);
                    // エラー内容（同時実行要求数オーバ：MACS空調遠隔制御）
                    replyCommonBO.setErrorNaiyo(ResStartRemoteCtrl.ERRORNAIYO_REQUEST_OVER_MACS);
                    // 要求数制限有無フラグ
                    replyBO.setRequestLimitFlg(true);
                } else {
                    // 上記以外（設備監視）の場合

                    // 処理結果
                    replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
                    // 要求数制限有無フラグ
                    replyBO.setRequestLimitFlg(true);
                    // 要求制限エラーメッセージ
                    replyBO.setRequestLimitErrorMessage(MessageHandlerUtil.getMessage(REQUEST_LIMIT_OVER_INFOMATION));
                }

            } else {
                // 上記以外の場合

                if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                    // （保守支援Ｗｅｂ）の場合
                    // ステータス（異常）
                    replyCommonBO.setStatus(ResStartRemoteCtrl.STAT_ERROR);
                    // エラー内容（システム異常）
                    replyCommonBO.setErrorNaiyo(ResStartRemoteCtrl.ERRORNAIYO_SYSTEMERROR);
                } else {
                    // 上記以外（設備監視）の場合
                    // 処理結果（異常）
                    replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
                    // メッセージID
                    replyCommonBO.setDialogMessageId(opeStatGroupIdGetReplyMsgBO.getDialogMessageId());
                    // メッセージ
                    replyCommonBO.setDialogMessage(
                            MessageHandlerUtil.getMessage(opeStatGroupIdGetReplyMsgBO.getDialogMessageId()));
                }

                throw new EscapeBusinessComponentException();
            }

        //CWK2-0228PT2 追加開始
        }

        // 共通パラメータ（応答）に処理結果"正常"を設定
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
        //CWK2-0228PT2 追加終了
    }


    /**
     * <p>[概 要] 運転状態項目を取得をチェックします。</p>
     * <p>[詳 細] 運転状態項目を取得し、全ゾーンであるかチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0228PT2対応により追加。
     * @param conn DBConnectionオブジェクト
     * @param userId ユーザID
     * @param reqBO 運転状態グループID取得処理パラメータ
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void isOpeStatInfoItem(DBConnection conn, String userId,
            ReqMACSAirconOpeStatGroupIdGetParamBO reqBO, ReplyMACSAirconOpeStatGroupIdGetParamBO replyBO)
            throws SQLException {

        //運転状態項目の取得チェック
        OpeStatInfoItemGetCheckDAO dao = new OpeStatInfoItemGetCheckDAO(userId);

        List list = null;

        list = (List)dao.select(conn, reqBO);

        int count = ((Integer)list.get(0)).intValue();

        if (count > 0) {
            replyBO.setOpeStatKomokuKekka(IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI);

        } else {
            replyBO.setOpeStatKomokuKekka(IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_NASHI);
        }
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
 * $Log: MACSAirconOpeStatGroupIdGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
