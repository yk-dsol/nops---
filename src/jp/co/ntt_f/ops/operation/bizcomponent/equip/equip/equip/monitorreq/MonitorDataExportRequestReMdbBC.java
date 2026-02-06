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
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateReMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.ISophiaMonitorDataExportReRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.SophiaMonitorDataExportReRmiRequestBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.SophiaMonitorDataExportReRmiResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 監視依頼要求ＲＥのＭＤＢビジネスコンポーネントです。</p>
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
public final class MonitorDataExportRequestReMdbBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataExportRequestReMdbBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataExportRequestReMdbBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視依頼要求REＭＤＢ機能";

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
    public MonitorDataExportRequestReMdbBC(BusinessComponentContext context) {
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

        MonitorDataCreateReMdbMessageBO mdbReMessageBO =
                    (MonitorDataCreateReMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // リモートオブジェクトの取得
        ISophiaMonitorDataExportReRMI rmiObj = (ISophiaMonitorDataExportReRMI)
                            getRemoteObject(ISophiaMonitorDataExportReRMI.SOPHIAMONITORDATAEXPORTRE_RMI);

        // 依頼電文(BO)
        SophiaMonitorDataExportReRmiRequestBO reReqBo = new SophiaMonitorDataExportReRmiRequestBO();
        // 応答電文(BO)
        SophiaMonitorDataExportReRmiResponseBO reResBo = new SophiaMonitorDataExportReRmiResponseBO();

        DataSakuseiBO dbo = mdbReMessageBO.getDataSakuseiBO();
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

        reReqBo.setDataSaId(dbo.getDataSaId());             // データ作成要求ＩＤ
        reReqBo.setKansiIraiId(dbo.getKansiIraiId());       // 監視依頼ＩＤ
        reReqBo.setUserId(dbo.getDataYoukyuId());           // データ作成要求者ＩＤ
        reReqBo.setDataSaNm(dbo.getDataSaNm());             // データ作成スキーマ名
        reReqBo.setOpcSbtCd(dbo.getOpcSbtCd());             // 東西ＯＰＣ識別ＣＤ
        reReqBo.setDataSatblId(dbo.getDataSatblId());       // データ作成対象ＩＤ
        reReqBo.setDataSaFlg(dbo.getDataSaFlg());           // データ作成フラグ
        reReqBo.setRecTimestamp(dbo.getRecTimestamp());     // レコード更新日時

        try {
            reResBo = (SophiaMonitorDataExportReRmiResponseBO)rmiObj.getData(reReqBo);

            // 処理結果
            String processResult = reResBo.getProcessResult();

            // リモート側でエラーの場合
            if (processResult.equals((ProcessResultConstants.ERROR))) {
                writeFatalLog(context);
                mdbReMessageBO.setReCSVFileName(null);
                mdbReMessageBO.setRekouseiCSVFileName(null);
                mdbReMessageBO.setIfuniCSVFileName(null);
                mdbReMessageBO.setKansiCSVFileName(null);
                mdbReMessageBO.setTikiinfoCSVFileName(null);
                mdbReMessageBO.setKeisokuinfoCSVFileName(null);
                mdbReMessageBO.setMacroCSVFileName(null);
                mdbReMessageBO.setMacrojyokenCSVFileName(null);
                mdbReMessageBO.setRelayCSVFileName(null);
                mdbReMessageBO.setSerialCSVFileName(null);
                mdbReMessageBO.setKansikaisoCSVFileName(null);
                mdbReMessageBO.setSensorCSVFileName(null);
                mdbReMessageBO.setKaniresyuyoCSVFileName(null);
                mdbReMessageBO.setKbfloorCSVFileName(null);
                mdbReMessageBO.setSotihCSVFileName(null);
                mdbReMessageBO.setSotiuCSVFileName(null);
                mdbReMessageBO.setSotikCSVFileName(null);
                mdbReMessageBO.setSotiengineCSVFileName(null);
                mdbReMessageBO.setHojikanriCSVFileName(null);
                mdbReMessageBO.setKsksetteiCSVFileName(null);
                mdbReMessageBO.setBatinfoCSVFileName(null);
                mdbReMessageBO.setKansikoseiCSVFileName(null);
                // CWK2-0026S後 削除開始
                //// CWK2-0063MA 追加開始
                //// mdbReMessageBO.setComnVerCSVFileName(null);
                //// CWK2-0063MA 追加終了
                // CWK2-0026S後 削除終了
                mdbReMessageBO.setProcessResult(processResult);
            } else {
                mdbReMessageBO.setReCSVFileName(reResBo.getReCSVFileName());
                mdbReMessageBO.setRekouseiCSVFileName(reResBo.getRekouseiCSVFileName());
                mdbReMessageBO.setIfuniCSVFileName(reResBo.getIfuniCSVFileName());
                mdbReMessageBO.setKansiCSVFileName(reResBo.getKansiCSVFileName());
                mdbReMessageBO.setTikiinfoCSVFileName(reResBo.getTikiinfoCSVFileName());
                mdbReMessageBO.setKeisokuinfoCSVFileName(reResBo.getKeisokuinfoCSVFileName());
                mdbReMessageBO.setMacroCSVFileName(reResBo.getMacroCSVFileName());
                mdbReMessageBO.setMacrojyokenCSVFileName(reResBo.getMacrojyokenCSVFileName());
                mdbReMessageBO.setRelayCSVFileName(reResBo.getRelayCSVFileName());
                mdbReMessageBO.setSerialCSVFileName(reResBo.getSerialCSVFileName());
                mdbReMessageBO.setKansikaisoCSVFileName(reResBo.getKansikaisoCSVFileName());
                mdbReMessageBO.setSensorCSVFileName(reResBo.getSensorCSVFileName());
                mdbReMessageBO.setKaniresyuyoCSVFileName(reResBo.getKaniresyuyoCSVFileName());
                mdbReMessageBO.setKbfloorCSVFileName(reResBo.getKbfloorCSVFileName());
                mdbReMessageBO.setSotihCSVFileName(reResBo.getSotihCSVFileName());
                mdbReMessageBO.setSotiuCSVFileName(reResBo.getSotiuCSVFileName());
                mdbReMessageBO.setSotikCSVFileName(reResBo.getSotikCSVFileName());
                mdbReMessageBO.setSotiengineCSVFileName(reResBo.getSotiengineCSVFileName());
                mdbReMessageBO.setHojikanriCSVFileName(reResBo.getHojikanriCSVFileName());
                mdbReMessageBO.setKsksetteiCSVFileName(reResBo.getKsksetteiCSVFileName());
                mdbReMessageBO.setBatinfoCSVFileName(reResBo.getBatinfoCSVFileName());
                mdbReMessageBO.setKansikoseiCSVFileName(reResBo.getKansikoseiCSVFileName());
                // CWK2-0026S後 削除開始
                //// CWK2-0063MA 追加開始
                //// mdbReMessageBO.setComnVerCSVFileName(reResBo.getComnVerCSVFileName());
                //// CWK2-0063MA 追加終了
                // CWK2-0026S後 削除終了
                mdbReMessageBO.setProcessResult(processResult);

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
 * $Log: MonitorDataExportRequestReMdbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
