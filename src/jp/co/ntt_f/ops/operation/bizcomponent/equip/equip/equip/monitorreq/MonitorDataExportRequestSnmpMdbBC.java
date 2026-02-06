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
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateSnmpMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.ISophiaMonitorDataExportSnmpRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.SophiaMonitorDataExportSnmpRmiRequestBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.SophiaMonitorDataExportSnmpRmiResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視依頼要求SNMPのＭＤＢビジネスコンポーネントです。</p>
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
public final class MonitorDataExportRequestSnmpMdbBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataExportRequestSnmpMdbBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataExportRequestSnmpMdbBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視依頼要求SNMPＭＤＢ機能";

    /**
     * リクエストデータから受信電文を取得するKEYです。
     */
    private static final String REQUEST_DATA_ROW = "REQUEST_DATA_ROW";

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
    public MonitorDataExportRequestSnmpMdbBC(BusinessComponentContext context) {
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

        MonitorDataCreateSnmpMdbMessageBO mdbSnmpMessageBO =
                    (MonitorDataCreateSnmpMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // リモートオブジェクトの取得
        ISophiaMonitorDataExportSnmpRMI snmpobj = (ISophiaMonitorDataExportSnmpRMI)
                            getRemoteObject(ISophiaMonitorDataExportSnmpRMI.SOPHIAMONITORDATAEXPORTSNMP_RMI);

        // 依頼電文(BO)
        SophiaMonitorDataExportSnmpRmiRequestBO snmprqbo = new SophiaMonitorDataExportSnmpRmiRequestBO();
        // 応答電文(BO)
        SophiaMonitorDataExportSnmpRmiResponseBO snmprpbo = new SophiaMonitorDataExportSnmpRmiResponseBO();

        DataSakuseiBO dbo = mdbSnmpMessageBO.getDataSakuseiBO();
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

        snmprqbo.setDataSaId(dbo.getDataSaId());             // データ作成要求ＩＤ
        snmprqbo.setKansiIraiId(dbo.getKansiIraiId());       // 監視依頼ＩＤ
        snmprqbo.setUserId(dbo.getDataYoukyuId());           // データ作成要求者ＩＤ
        snmprqbo.setDataSaNm(dbo.getDataSaNm());             // データ作成スキーマ名
        snmprqbo.setOpcSbtCd(dbo.getOpcSbtCd());             // 東西ＯＰＣ識別ＣＤ
        snmprqbo.setDataSatblId(dbo.getDataSatblId());       // データ作成対象ＩＤ
        snmprqbo.setDataSaFlg(dbo.getDataSaFlg());           // データ作成フラグ
        snmprqbo.setRecTimestamp(dbo.getRecTimestamp());     // レコード更新日時

        try {
            snmprpbo = (SophiaMonitorDataExportSnmpRmiResponseBO)snmpobj.getData(snmprqbo);

            // 処理結果
            String processResult = snmprpbo.getProcessResult();

            // リモート側でエラーの場合
            if (processResult.equals((ProcessResultConstants.ERROR))) {
                writeFatalLog(context);
                mdbSnmpMessageBO.setKansiCSVFileName(null);
                mdbSnmpMessageBO.setSnmpJotaiCSVFileName(null);
                mdbSnmpMessageBO.setSnmpMngCSVFileName(null);
                mdbSnmpMessageBO.setTikiinfoCSVFileName(null);
                mdbSnmpMessageBO.setKeisokuinfoCSVFileName(null);
                mdbSnmpMessageBO.setMacroCSVFileName(null);
                mdbSnmpMessageBO.setMacrojyokenCSVFileName(null);
                mdbSnmpMessageBO.setKbfloorCSVFileName(null);
                mdbSnmpMessageBO.setBattInfoCSVFileName(null);
                mdbSnmpMessageBO.setSotiHCSVFileName(null);
                mdbSnmpMessageBO.setSotiEngineCSVFileName(null);
                mdbSnmpMessageBO.setHojiKanriCSVFileName(null);
                mdbSnmpMessageBO.setKskSetteiCSVFileName(null);
                mdbSnmpMessageBO.setKaniresyuyoCSVFileName(null);
                mdbSnmpMessageBO.setKansikoseiCSVFileName(null);
                // CWK2-0026S後 削除開始
                //// CWK2-0063MA 追加開始
                //// mdbSnmpMessageBO.setComnVerCSVFileName(null);
                //// // CWK2-0026S後 削除開始CWK2-0063MA 追加終了
                // CWK2-0026S後 削除終了
                mdbSnmpMessageBO.setProcessResult(processResult);
            } else {
                mdbSnmpMessageBO.setKansiCSVFileName(snmprpbo.getKansiCSVFileName());
                mdbSnmpMessageBO.setSnmpJotaiCSVFileName(snmprpbo.getSnmpJotaiCSVFileName());
                mdbSnmpMessageBO.setSnmpMngCSVFileName(snmprpbo.getSnmpMngCSVFileName());
                mdbSnmpMessageBO.setTikiinfoCSVFileName(snmprpbo.getTikiinfoCSVFileName());
                mdbSnmpMessageBO.setKeisokuinfoCSVFileName(snmprpbo.getKeisokuinfoCSVFileName());
                mdbSnmpMessageBO.setMacroCSVFileName(snmprpbo.getMacroCSVFileName());
                mdbSnmpMessageBO.setMacrojyokenCSVFileName(snmprpbo.getMacrojyokenCSVFileName());
                mdbSnmpMessageBO.setKbfloorCSVFileName(snmprpbo.getKbfloorCSVFileName());
                mdbSnmpMessageBO.setBattInfoCSVFileName(snmprpbo.getBattInfoCSVFileName());
                mdbSnmpMessageBO.setSotiHCSVFileName(snmprpbo.getSotiHCSVFileName());
                mdbSnmpMessageBO.setSotiEngineCSVFileName(snmprpbo.getSotiEngineCSVFileName());
                mdbSnmpMessageBO.setHojiKanriCSVFileName(snmprpbo.getHojiKanriCSVFileName());
                mdbSnmpMessageBO.setKskSetteiCSVFileName(snmprpbo.getKskSetteiCSVFileName());
                mdbSnmpMessageBO.setKaniresyuyoCSVFileName(snmprpbo.getKaniresyuyoCSVFileName());
                mdbSnmpMessageBO.setKansikoseiCSVFileName(snmprpbo.getKansikoseiCSVFileName());
                // CWK2-0026S後 削除開始
                //// CWK2-0063MA 追加開始
                //// mdbSnmpMessageBO.setComnVerCSVFileName(snmprpbo.getComnVerCSVFileName());
                //// CWK2-0063MA 追加終了
                // CWK2-0026S後 削除終了
                mdbSnmpMessageBO.setProcessResult(processResult);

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
 * $Log: MonitorDataExportRequestSnmpMdbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
