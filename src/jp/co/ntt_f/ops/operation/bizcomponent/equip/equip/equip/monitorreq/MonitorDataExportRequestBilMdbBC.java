package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateBilMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.ISophiaMonitorDataExportBilRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.SophiaMonitorDataExportBilRmiRequestBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.SophiaMonitorDataExportBilRmiResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視依頼要求ビルのＭＤＢビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/06 CWK2-0063MA 対応。
 *            2006/12/22 CWK2-026S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/10/06 広瀬 直之 CWK2-0063MA
 * @author 2006/12/15 中村 哲也 CWK2-0026S後
 */
public final class MonitorDataExportRequestBilMdbBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataExportRequestBilMdbBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataExportRequestBilMdbBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視依頼要求ビルＭＤＢ機能";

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
    public MonitorDataExportRequestBilMdbBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        MonitorDataCreateBilMdbMessageBO mdbBilMessageBO =
                    (MonitorDataCreateBilMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // リモートオブジェクトの取得
        ISophiaMonitorDataExportBilRMI rmiObj = (ISophiaMonitorDataExportBilRMI)
                            getRemoteObject(ISophiaMonitorDataExportBilRMI.SOPHIAMONITORDATAEXPORTBIL_RMI);

        // 依頼電文(BO)
        SophiaMonitorDataExportBilRmiRequestBO bilReqBo = new SophiaMonitorDataExportBilRmiRequestBO();
        // 応答電文(BO)
        SophiaMonitorDataExportBilRmiResponseBO bilResBo = new SophiaMonitorDataExportBilRmiResponseBO();

        DataSakuseiBO dbo = mdbBilMessageBO.getDataSakuseiBO();
        if (MHH.isDebug()) {
            MHH.debug("@@@@@DataSaIdデータ作成要求ＩＤ: " + dbo.getDataSaId() + "@@@@@");
            MHH.debug("@@@@@KansiIraiId監視依頼ＩＤ: " + dbo.getKansiIraiId() + "@@@@@");
            MHH.debug("@@@@@DataYoukyuIdデータ作成要求者ＩＤ: " + dbo.getDataYoukyuId() + "@@@@@");
            MHH.debug("@@@@@DataSaNmデータ作成スキーマ名: " + dbo.getDataSaNm() + "@@@@@");
            MHH.debug("@@@@@OpssbtCd東西ＯＰＣ識別ＣＤ: " + dbo.getOpcSbtCd() + "@@@@@");
            MHH.debug("@@@@@DataSatblIdデータ作成対象ＩＤ: " + dbo.getDataSatblId() + "@@@@@");
            MHH.debug("@@@@@DataSaFlgデータ作成フラグ: " + dbo.getDataSaFlg() + "@@@@@");
            MHH.debug("@@@@@RecTimestampレコード更新日時: " + dbo.getRecTimestamp() + "@@@@@");
        }

        bilReqBo.setDataSaId(dbo.getDataSaId());             // データ作成要求ＩＤ
        bilReqBo.setKansiIraiId(dbo.getKansiIraiId());       // 監視依頼ＩＤ
        bilReqBo.setUserId(dbo.getDataYoukyuId());           // データ作成要求者ＩＤ
        bilReqBo.setDataSaNm(dbo.getDataSaNm());             // データ作成スキーマ名
        bilReqBo.setOpcSbtCd(dbo.getOpcSbtCd());             // 東西ＯＰＣ識別ＣＤ
        bilReqBo.setDataSatblId(dbo.getDataSatblId());       // データ作成対象ＩＤ
        bilReqBo.setDataSaFlg(dbo.getDataSaFlg());           // データ作成フラグ
        bilReqBo.setRecTimestamp(dbo.getRecTimestamp());     // レコード更新日時

        try {
            bilResBo = (SophiaMonitorDataExportBilRmiResponseBO)rmiObj.getData(bilReqBo);

            // 処理結果
            String processResult = bilResBo.getProcessResult();

            // リモート側でエラーの場合
            if (processResult.equals((ProcessResultConstants.ERROR))) {
                writeFatalLog(context);
                mdbBilMessageBO.setKikiCSVFileName(null);
                mdbBilMessageBO.setKanCSVFileName(null);
                mdbBilMessageBO.setKaniresCSVFileName(null);
                mdbBilMessageBO.setShareCSVFileName(null);
                mdbBilMessageBO.setKbfloorCSVFileName(null);
                mdbBilMessageBO.setSotihCSVFileName(null);
                mdbBilMessageBO.setSotiuCSVFileName(null);
                mdbBilMessageBO.setSotikCSVFileName(null);
                // CWK2-0026S後 削除開始
                //// CWK2-0063MA 追加開始
                //// mdbBilMessageBO.setComnVerCSVFileName(null);
                //// CWK2-0063MA 追加終了
                // CWK2-0026S後 削除終了
                mdbBilMessageBO.setProcessResult(processResult);
            } else {
                mdbBilMessageBO.setKikiCSVFileName(bilResBo.getKikiCSVFileName());
                mdbBilMessageBO.setKanCSVFileName(bilResBo.getKanCSVFileName());
                mdbBilMessageBO.setKaniresCSVFileName(bilResBo.getKaniresCSVFileName());
                mdbBilMessageBO.setShareCSVFileName(bilResBo.getShareCSVFileName());
                mdbBilMessageBO.setKbfloorCSVFileName(bilResBo.getKbfloorCSVFileName());
                mdbBilMessageBO.setSotihCSVFileName(bilResBo.getSotihCSVFileName());
                mdbBilMessageBO.setSotiuCSVFileName(bilResBo.getSotiuCSVFileName());
                mdbBilMessageBO.setSotikCSVFileName(bilResBo.getSotikCSVFileName());
                // CWK2-0026S後 削除開始
                //// CWK2-0063MA 追加開始
                //// mdbBilMessageBO.setComnVerCSVFileName(bilResBo.getComnVerCSVFileName());
                //// CWK2-0063MA 追加終了
                // CWK2-0026S後 削除終了
                mdbBilMessageBO.setProcessResult(processResult);

            }
        } catch (RemoteException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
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
 * $Log: MonitorDataExportRequestBilMdbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
