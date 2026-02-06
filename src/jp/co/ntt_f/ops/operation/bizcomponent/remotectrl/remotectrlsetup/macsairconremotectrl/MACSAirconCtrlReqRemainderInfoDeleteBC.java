package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 遠隔制御依頼残情報削除処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MACSAirconCtrlReqRemainderInfoDeleteBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconCtrlReqRemainderInfoDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconCtrlReqRemainderInfoDeleteBC.class);

    /**
     * 制御依頼情報が残っている場合に出力する画面用メッセージＩＤです。
     */
    public static final String INFO_REMAIN_ERROR = "CD04014";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconCtrlReqRemainderInfoDeleteBC(BusinessComponentContext componentContext) {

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

        ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO reqBO
                = (ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO)
                context.get(ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("制御依頼残情報削除処理（開始）");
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

        ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO replyBO
                = (ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO)
                context.get(ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("制御依頼残情報削除処理（終了）");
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
                context.get(ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO reqBO
                = (ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO)
                context.get(ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO replyBO
                = (ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO)
                context.get(ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO.PARAM_KEY);

        try {
            // 制御依頼グループID
            long seigyogId = reqBO.getSeigyogId();
            // 再処理フラグ
            int reProcFlg = reqBO.getReProcFlg();

            if (reProcFlg == ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO.REPROC_FLG_FIRST) {
                // １回目の場合
                /*
                 * 制御依頼情報残チェック
                 */
                // conditionBO
                CtrlReqInfoRemainderConfirmBO conditionBO
                        = new CtrlReqInfoRemainderConfirmBO();
                // 要求管理ID
                conditionBO.setYoukyukId(reqBO.getYoukyukId());

                //DAO
                CtrlReqInfoRemainderConfirmDAO ctrlReqInfoRemainderConfirmDAO
                        = new CtrlReqInfoRemainderConfirmDAO(reqCommonBO.getUserId());
                List resultList
                        = (List) ctrlReqInfoRemainderConfirmDAO.select(conn, conditionBO);

                // 待ち状態の制御依頼あり
                if (resultList.size() >= 1) {
                    // １件以上の場合
                    // resultBO
                    CtrlReqInfoRemainderConfirmBO resultBO
                            = (CtrlReqInfoRemainderConfirmBO) resultList.get(0);
                    // 制御依頼グループID
                    seigyogId = resultBO.getSeigyoGid();

                    // 起動元区分
                    if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_OFF) {
                        // （保守支援Ｗｅｂ起動受付処理）以外の場合
                        // 処理結果（異常）
                        replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
                        // メッセージＩＤ（CD04014）
                        replyCommonBO.setDialogMessageId(INFO_REMAIN_ERROR);
                        // メッセージ
                        replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(
                                INFO_REMAIN_ERROR));
                        // 制御依頼グループID
                        replyBO.setSeigyogId(seigyogId);

                        throw new EscapeBusinessComponentException();
                    } else {
                        // 上記以外の場合
                        // 再処理フラグ（２回目）
                        reProcFlg = ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO.REPROC_FLG_SECOND;
                    }
                }
            }


            if (reProcFlg == ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO.REPROC_FLG_SECOND
                    || reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                // ２回目　または　保守支援ｗｅｂの場合
                // 制御依頼グループID
                if (seigyogId != NullValueConstants.LONG_NULL) {
                    // 設定されている場合
                    /*
                     * 制御依頼残情報の削除
                     */
                    // conditionBO
                    CtrlReqRemainderInfoDeleteBO conditionBO = new CtrlReqRemainderInfoDeleteBO();
                    // 制御依頼グループID
                    conditionBO.setSeigyoGid(seigyogId);

                    //DAO
                    CtrlReqRemainderInfoDeleteDAO ctrlReqRemainderInfoDeleteDAO
                            = new CtrlReqRemainderInfoDeleteDAO(reqCommonBO.getUserId());
                    ctrlReqRemainderInfoDeleteDAO.delete(conn, conditionBO);

                    // 結果
                    // エラー判定は行わない
                }
            }

            // 処理結果（正常）
            replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
            // ステータス（正常）
            replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
            // エラー内容（正常）
            replyCommonBO.setErrorNaiyo(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);
        } catch (SQLException e) {
            // データベースアクセスエラー

            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: MACSAirconCtrlReqRemainderInfoDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
