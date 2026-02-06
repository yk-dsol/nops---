package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipFunctionConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.GetComVersionCheckListBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComDataExportRequestMdbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComDataImportBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComDataMergeBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComDataWkCsvDeleteBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComExclusCheckBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComExclusCheckBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.VersionDataImportBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.VersionDataMergeBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.VersionExportRequestBC;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 監視依頼全国共通データ変更要求ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/14 CWK2-0026S後 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/15 中村 哲也 初版
 */
public final class MonitorDataComDataCtrlBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataComDataCtrlBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataComDataCtrlBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視依頼全国共通データ変更要求応答機能";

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
    public MonitorDataComDataCtrlBC(BusinessComponentContext context) {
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
            MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        }

        DBConnection conn = null;

        conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        if (conn == null) {
            writeFatalLog(context);
            throw new EscapeBusinessComponentException();
        }
        GetComVersionCheckListBO chkBO =
            (GetComVersionCheckListBO) context.get(GetComVersionCheckListBO.PARAM_KEY);

        ComExclusCheckBO excBO = new ComExclusCheckBO();
        excBO.setUserId(chkBO.getUserId());
        excBO.setExclusSbt(ComExclusCheckBO.EXCLUS_WAIT);
        context.put(ComExclusCheckBO.PARAM_KEY, excBO);

        // 排他制御
        IBusinessComponent comExclusCheckBC = new ComExclusCheckBC(context);
        comExclusCheckBC.action();

        try {
            // 全国共通データ変更要求メッセージ
            ComDataCreateMdbMessageBO commdbMessageBO = new ComDataCreateMdbMessageBO();
            commdbMessageBO.setSenderFunctionId(EquipFunctionConstants.FUNCTION_ID);
            commdbMessageBO.setSenderFunctionName(FUNCTION_NAME);
            commdbMessageBO.setOpcSbtCd(chkBO.getOpcSbtCd());
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, commdbMessageBO);

            // バージョン情報の検索
            IBusinessComponent bbc = new VersionExportRequestBC(context);
            bbc.action();

            if (commdbMessageBO.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

                // 共通バージョンデータのロード
                IBusinessComponent verDIbc = new VersionDataImportBC(context);
                verDIbc.action();

                // バージョン比較
                IBusinessComponent verDMbc = new VersionDataMergeBC(context);
                verDMbc.action();

                // 全国共通データの抽出
                IBusinessComponent comdermBc = new ComDataExportRequestMdbBC(context);
                comdermBc.action();

                if (commdbMessageBO.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

                    // 全国共通データのロード
                    IBusinessComponent comDIbc = new ComDataImportBC(context);
                    comDIbc.action();

                    // 差分比較
                    IBusinessComponent comDMbc = new ComDataMergeBC(context);
                    comDMbc.action();

                }

            }

            if (MHH.isDebug()) {
                MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
            }

        } finally {

            // WKデータ・CSVファイル削除
            IBusinessComponent wcbc = new ComDataWkCsvDeleteBC(context);
            wcbc.action();

        }

    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req =
                (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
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
 * $Log
 */

