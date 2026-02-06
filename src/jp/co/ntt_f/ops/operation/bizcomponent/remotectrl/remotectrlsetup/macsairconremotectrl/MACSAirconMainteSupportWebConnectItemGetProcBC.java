package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0178PT2 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
//CWK2-0178PT2 追加終了
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 保守支援Ｗｅｂ接続項目取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/06/28 CWK2-0178 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/06/28 瀧宮 善正 CWK2-0178 PT2 故障対応
 */
public final class MACSAirconMainteSupportWebConnectItemGetProcBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconMainteSupportWebConnectItemGetProcBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconMainteSupportWebConnectItemGetProcBC.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconMainteSupportWebConnectItemGetProcBC(BusinessComponentContext componentContext) {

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

        ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO reqBO
                = (ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("保守支援Ｗｅｂ接続項目取得処理（開始）");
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

        ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO replyBO
                = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("保守支援Ｗｅｂ接続項目取得処理（終了）");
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
                context.get(ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO reqBO
                = (ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO replyBO
                = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);
        try {
            /*
             * 保守支援Ｗｅｂ接続項目の取得
             */
            // conditionBO
            MainteSupportWebConnectItemGetBO conditionBO = new MainteSupportWebConnectItemGetBO();
            // 起動元区分
            conditionBO.setStartKbn(reqBO.getStartKbn());
            // 要求管理ID
            conditionBO.setCondYoukyukId(reqBO.getYoukyukId());
            // 監視装置ID
            conditionBO.setCondSotiId(reqBO.getSotiId());
            // 温度情報グループＩＤ
            conditionBO.setOndgId(reqBO.getOndgId());

            // DAO
            MainteSupportWebConnectItemGetDAO dao
                = new MainteSupportWebConnectItemGetDAO(reqCommonBO.getUserId());
            List resultList = (List) dao.select(conn, conditionBO);

            // エラー判定
            if (resultList.size() <= 0) {
                // データなし
                // ステータス（異常）
                replyCommonBO.setStatus(
                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);

                //CWK2-0178PT2 修正開始
//                // エラー内容（システム異常）
//                replyCommonBO.setErrorNaiyo(
//                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
                // 起動元区分が遠隔制御終了でない
                if (conditionBO.getStartKbn() != AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_REMOTECTRLEND) {
                    // エラー内容（システム異常）
                    replyCommonBO.setErrorNaiyo(
                            AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
                }
                //CWK2-0178PT2 修正終了

                throw new EscapeBusinessComponentException();
            }

            // resultBO
            MainteSupportWebConnectItemGetBO resultBO
                    = (MainteSupportWebConnectItemGetBO) resultList.get(0);

            // 個別パラメータ（応答）
            // 要求管理ＩＤ
            replyBO.setYoukyukId(resultBO.getYoukyukId());
            // 要求管理ＩＤ（運転状態情報収集）
            replyBO.setOpeYoukyukId(resultBO.getOpeYoukyukId());
            // 監視装置ＩＤ
            replyBO.setSotiId(resultBO.getSotiId());
            // 遠隔制御設定ＩＤ
            replyBO.setEnkseId(resultBO.getEnkseId());
            // 運転状態グループＩＤ
            replyBO.setUntngId(resultBO.getUntngId());
            // 温度情報グループＩＤ
            replyBO.setOndgId(resultBO.getOndgId());
        } catch (SQLException e) {
            // データベースアクセスエラー

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // ステータス（正常）
        replyCommonBO.setStatus(
                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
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
 * $Log: MACSAirconMainteSupportWebConnectItemGetProcBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
