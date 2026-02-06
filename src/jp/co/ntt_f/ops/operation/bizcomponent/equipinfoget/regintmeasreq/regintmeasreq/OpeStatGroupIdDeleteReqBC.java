package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.message.mdb.equipinfoget.regintmeasreq.regintmeasreq.EndReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 運転状態グループID削除要求処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class OpeStatGroupIdDeleteReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGroupIdDeleteReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "運転状態グループID削除要求処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
                = MessageHandlerUtil.getMessageHandlingHelper(OpeStatGroupIdDeleteReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public OpeStatGroupIdDeleteReqBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeEndLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 運転状態グループID削除要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 要求管理情報取得
        ReqManageInfoBO reqManageBO = (ReqManageInfoBO)context.get(ReqManageInfoBO.PARAM_KEY);

        // 終了要求電文取得
        EndReqBO recvBO = (EndReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 運転状態グループID削除要求編集
        OpeStatGroupIdDeleteReqBO deleteReqBO = new OpeStatGroupIdDeleteReqBO(recvBO);
        deleteReqBO.setMessageId(null);
        deleteReqBO.setSenderFunctionId(RegIntMeasReqConstants.FUNCTION_ID);
        deleteReqBO.setSenderFunctionName(FUNCTION_NAME);
        deleteReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        deleteReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_DELETE);
        deleteReqBO.setGamenId(reqManageBO.getGamenId());
        deleteReqBO.setUntngId(reqManageBO.getUntngId());
        deleteReqBO.setYoukyukId(reqManageBO.getYoukyukId());
        context.put(OpeStatGroupIdDeleteReqBO.PARAM_KEY, deleteReqBO);
        if (MHH.isDebug()) {
            MHH.debug("運転状態グループID削除要求電文：" + deleteReqBO);
        }
        // 設備状態管理機能へ運転状態グループID削除要求を行う
        EquipStatManageDistrbBC distrbBC = new EquipStatManageDistrbBC(context);
        distrbBC.action();

        OpeStatGroupIdDeleteReplyBO deleteReplyBO
                = (OpeStatGroupIdDeleteReplyBO)context.get(OpeStatGroupIdDeleteReplyBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("運転状態グループID削除応答電文：" + deleteReplyBO);
        }

        if (deleteReplyBO.getProcResult() == OpeStatGroupIdDeleteReplyBO.PROCRESULT_INCORRECT) {
            // 処理結果が「運転状態グループID不正」の場合
            // ログ出力
            RegIntMeasReqLogUtil.writeErrorLogEquipStat(FUNCTION_NAME, recvBO.getUserId(),
                                 "運転状態グループID削除要求", deleteReplyBO.getProcResult());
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
 * $Log: OpeStatGroupIdDeleteReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
