package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReqBO;
// CWK2-009SP 削除行
// import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RegIntMeasManageIdDeleteReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態情報取得終了要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25 野崎 啓史 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/25 野崎 啓史 CWK2-0009 SP 故障対応
 */
public final class OpeStatInfoGetEndReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetEndReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得終了要求処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0903";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(OpeStatInfoGetEndReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeStatInfoGetEndReqBC(BusinessComponentContext context) {

        super(context);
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

        // 運転状態情報取得終了要求電文の取得
        OpeStatInfoGetEndReqMsgBO opeStatInfoGetEndReqMsgBO =
            (OpeStatInfoGetEndReqMsgBO) context.get(OpeStatInfoGetEndReqMsgBO.PARAM_KEY);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態情報取得終了要求電文 *****");
            MHH.debug(opeStatInfoGetEndReqMsgBO.toString());
        }

        // 運転状態グループID削除要求電文の編集
        OpeStatGroupIdDeleteReqBO opeStatGroupIdDeleteReqBO = new OpeStatGroupIdDeleteReqBO(
                        opeStatInfoGetEndReqMsgBO);
        opeStatGroupIdDeleteReqBO.setSenderFunctionId(FUNCTION_ID);
        opeStatGroupIdDeleteReqBO.setSenderFunctionName(FUNCTION_NAME);
        opeStatGroupIdDeleteReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        opeStatGroupIdDeleteReqBO.setProcSbt(OpeStatGroupIdDeleteReqBO.PROCSBT_DELETE);
        opeStatGroupIdDeleteReqBO.setUntngId(opeStatInfoGetEndReqMsgBO.getUntngId());
        opeStatGroupIdDeleteReqBO.setYoukyukId(opeStatInfoGetEndReqMsgBO.getYoukyukId());
        // CWK2-0009 SP 修正開始
        // context.put(RegIntMeasManageIdDeleteReqBO.PARAM_KEY, opeStatGroupIdDeleteReqBO);
        context.put(OpeStatGroupIdDeleteReqBO.PARAM_KEY, opeStatGroupIdDeleteReqBO);
        // CWK2-0009 SP 修正終了

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態グループID削除要求電文 *****");
            MHH.debug(opeStatGroupIdDeleteReqBO.toString());
        }
        // 設備状態管理機能 設備状態管理振分処理の実行
        EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(
                        context);
        equipStatManageDistrbBC.action();

        // 運転状態グループID削除応答電文の取得
        OpeStatGroupIdDeleteReplyBO opeStatGroupIdDeleteReplyBO =
            (OpeStatGroupIdDeleteReplyBO) context.get(OpeStatGroupIdDeleteReplyBO.PARAM_KEY);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態グループID削除応答電文 *****");
            MHH.debug(opeStatGroupIdDeleteReplyBO.toString());
        }

        // 運転状態情報取得終了応答電文の編集
        OpeStatInfoGetEndReplyMsgBO opeStatInfoGetEndReplyMsgBO = new OpeStatInfoGetEndReplyMsgBO(
                        opeStatInfoGetEndReqMsgBO);
        opeStatInfoGetEndReplyMsgBO.setSenderFunctionId(FUNCTION_ID);
        opeStatInfoGetEndReplyMsgBO.setSenderFunctionName(FUNCTION_NAME);
        opeStatInfoGetEndReplyMsgBO.setProcessResult(ProcessResultConstants.NORMAL);
        opeStatInfoGetEndReplyMsgBO.setShoriKekka(opeStatGroupIdDeleteReplyBO.getProcResult());

        // コンポーネントコンテキストへ運転状態情報取得終了応答電文を設定
        context.put(OpeStatInfoGetEndReplyMsgBO.PARAM_KEY, opeStatInfoGetEndReplyMsgBO);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態情報取得終了応答電文 *****");
            MHH.debug(opeStatInfoGetEndReplyMsgBO.toString());
        }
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
 * $Log: OpeStatInfoGetEndReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
