package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.AbstractRmiCheckBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 装置区分取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MACSAirconEquipDivGetProcBC
        extends AbstractRmiCheckBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconEquipDivGetProcBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconEquipDivGetProcBC.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MACSAirconEquipDivGetProcBC(BusinessComponentContext context) {

        super(context);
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

        ReqMACSAirconEquipDivGetProcParamBO reqBO
                = (ReqMACSAirconEquipDivGetProcParamBO)
                context.get(ReqMACSAirconEquipDivGetProcParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("装置区分取得処理（開始）");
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

        ReplyMACSAirconEquipDivGetProcParamBO replyBO
                = (ReplyMACSAirconEquipDivGetProcParamBO)
                context.get(ReplyMACSAirconEquipDivGetProcParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("装置区分取得処理（終了）");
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

        // DBコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 共通パラメータ（要求）
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
                context.get(ReqMACSAirconEquipDivGetProcParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconEquipDivGetProcParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconEquipDivGetProcParamBO reqBO
                = (ReqMACSAirconEquipDivGetProcParamBO)
                context.get(ReqMACSAirconEquipDivGetProcParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconEquipDivGetProcParamBO replyBO
                = (ReplyMACSAirconEquipDivGetProcParamBO)
                context.get(ReplyMACSAirconEquipDivGetProcParamBO.PARAM_KEY);

        try {
            /*
             * 装置区分の取得
             */
            // conditionBO
            EquipDivGetBO conditionBO = new EquipDivGetBO();
            // 監視装置ID
            conditionBO.setSotiId(reqBO.getSotiId());
            // DAO
            EquipDivGetDAO dao = new EquipDivGetDAO(reqCommonBO.getUserId());
            List resultList = (List) dao.select(conn, conditionBO);

            // 結果
            if (resultList.size() <= 0) {
                // ０件の場合
                // ステータス（異常）
                replyCommonBO.setStatus(
                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
                // エラー内容（システム異常）
                replyCommonBO.setErrorNaiyo(
                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);

                throw new EscapeBusinessComponentException();
            }

            // resultBO
            EquipDivGetBO resultBO = (EquipDivGetBO) resultList.get(0);

            // 装置区分CD
            replyBO.setSotikbnCd(resultBO.getSotikbnCd());
        } catch (SQLException e) {
            // データベースアクセスエラー

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // ステータス（正常）
        replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
        // エラー内容（正常）
        replyCommonBO.setErrorNaiyo(
                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);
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
 * $Log: MACSAirconEquipDivGetProcBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
