package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

// CWK2-0142 FC 追加開始
import java.math.BigDecimal;
// CWK2-0142 FC 追加終了
import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// CWK2-0142 FC 削除開始
//import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
// CWK2-0142 FC 削除終了
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＭＡＣＳ空調設備状態チェック処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/05/03 CWK2-0142 FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/05/03 梅崎 聡 CWK2-0142 FC 故障対応
 */
public final class MACSAirconEquipStatConfirmBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconEquipStatConfirmBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconEquipStatConfirmBC.class);

    /**
     * 制御依頼情報が残っている場合に出力する画面用メッセージＩＤです。
     */
    public static final String INFO_REMAIN_ERROR = "CD04011";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconEquipStatConfirmBC(BusinessComponentContext componentContext) {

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

        ReqMACSAirconEquipStatConfirmParamBO reqBO
                = (ReqMACSAirconEquipStatConfirmParamBO)
                context.get(ReqMACSAirconEquipStatConfirmParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("ＭＡＣＳ空調設備状態チェック処理（開始）");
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

        ReplyMACSAirconEquipStatConfirmParamBO replyBO
                = (ReplyMACSAirconEquipStatConfirmParamBO)
                context.get(ReplyMACSAirconEquipStatConfirmParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("ＭＡＣＳ空調設備状態チェック処理（終了）");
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
                context.get(ReqMACSAirconEquipStatConfirmParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconEquipStatConfirmParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconEquipStatConfirmParamBO reqBO
                = (ReqMACSAirconEquipStatConfirmParamBO)
                context.get(ReqMACSAirconEquipStatConfirmParamBO.PARAM_KEY);

        /*
         * 空調運転状態変更前チェック
         */
        // conditionBO
        AirconOpeStatChgBeforeBO conditionBO = new AirconOpeStatChgBeforeBO();
        // 監視装置ID
        conditionBO.setSotiId(reqBO.getSotiId());

        List resultList = null;
        try {
            // DAO
            AirconOpeStatChgBeforeDAO dao = new AirconOpeStatChgBeforeDAO(reqCommonBO.getUserId());
            resultList = (List) dao.select(conn, conditionBO);
        } catch (SQLException e) {
            // データベースアクセスエラー

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 結果
        // CWK2-0142 FC 修正開始
//      if (resultList.size() > 0) {
//          // 結果ありの場合
//          // conditionBO
//          AirconOpeStatChgBeforeBO resultBO
//                  = (AirconOpeStatChgBeforeBO) resultList.get(0);
//          // 警報履歴・装置試験中フラグ
//          if (resultBO.getSikenFlg() == SikenFlgConstants.FLAG_ON) {
//              // （発生中）の場合
        int count = ((BigDecimal)resultList.get(0)).intValue();
        if (count > 0) {
        // CWK2-0142 FC 修正終了
                // 保守Web識別フラグ
                if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                    // （保守支援ＷＥＢ）の場合
                    // ステータス（異常）
                    replyCommonBO.setStatus(
                            AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
                    // エラー内容（システム異常）
                    replyCommonBO.setErrorNaiyo(
                            AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
                } else {
                    // 上記以外（設備監視）の場合
                    // 処理結果（異常）
                    replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
                    // メッセージＩＤ（CD04011）
                    replyCommonBO.setDialogMessageId(INFO_REMAIN_ERROR);
                    // メッセージ
                    replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(INFO_REMAIN_ERROR));
                }

                throw new EscapeBusinessComponentException();
        // CWK2-0142 FC 修正開始
//          }
//      }
        }
        // CWK2-0142 FC 修正終了
        // 結果なしの場合

        // 共通パラメータ（応答）
        // 処理結果（正常）
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
        // ステータス（正常）
        replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
        // エラー内容（システム異常）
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
 * $Log: MACSAirconEquipStatConfirmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
