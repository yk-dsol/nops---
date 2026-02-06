package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.IVersionExportRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.VersionExportRmiRequestBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.VersionExportRmiResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 共通データバージョン情報のＭＤＢビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松田 哲郎
 */
public final class VersionExportRequestBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: VersionExportRequestBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(VersionExportRequestBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共通データバージョン情報ＭＤＢ機能";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";
    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public VersionExportRequestBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // ビル messageBo
        ComDataCreateMdbMessageBO commdbMessageBO =
                    (ComDataCreateMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("&&&&&& IVersionExportRMI------->start  &&&&&&");
        }

        // リモートオブジェクトの取得
        IVersionExportRMI verObj = (IVersionExportRMI)
                            getRemoteObject(IVersionExportRMI.VERSIONEXPORT_RMI);
        // 依頼電文(BO)
        VersionExportRmiRequestBO reqBo = new VersionExportRmiRequestBO();
        // 応答電文(BO)
        VersionExportRmiResponseBO resBo = new VersionExportRmiResponseBO();

        if (MHH.isDebug()) {
            MHH.debug("OpssbtCd東西ＯＰＣ識別ＣＤ: " + commdbMessageBO.getOpcSbtCd());
        }

        reqBo.setUserId(commdbMessageBO.getUserId());            // データ作成要求者ＩＤ
        reqBo.setOpcSbtCd(commdbMessageBO.getOpcSbtCd());        // 東西ＯＰＣ識別ＣＤ
        reqBo.setDataSaFlg(1);                                   // データ作成フラグ
        try {
            resBo = (VersionExportRmiResponseBO)verObj.getData(reqBo);

            // 処理結果
            String processResult = resBo.getProcessResult();
            if (processResult.equals((ProcessResultConstants.ERROR))) {
                writeFatalLog(context);
                commdbMessageBO.setProcessResult(processResult);
            } else {
                commdbMessageBO.setComnVerCSVFileName(resBo.getComnVerCSVFileName());
                commdbMessageBO.setProcessResult(processResult);
            }
        } catch (RemoteException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
             MHH.debug("End   " + this.getClass().getName());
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

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }
}

/*
 * $Log: VersionExportRequestBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
