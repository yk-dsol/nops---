package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// CWK2-0026S後 追加行
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 全国共通データ変更要求ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/11 CWK2-0063MA 対応。
 *            2006/12/15 CWK2-0026S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松田 哲郎
 * @author 2006/10/11 広瀬 直之 CWK2-0063MA
 * @author 2006/12/15 中村 哲也 CWK2-0026S後
 */
public final class ComDataCreateMdbBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComDataCreateMdbBT.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ComDataCreateMdbBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "全国共通データ変更要求応答機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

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
    public ComDataCreateMdbBT(BusinessComponentContext context) {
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

        AbstractCsMessage req =
                (ComDataCreateMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        try {
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());

            if (conn == null) {
                writeFatalLog(context);
                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);

            // CWK2-0026S後 追加開始
            ComExclusCheckBO chkBO = new ComExclusCheckBO();
            chkBO.setUserId(req.getUserId());
            chkBO.setExclusSbt(ComExclusCheckBO.EXCLUS_NOWAIT);
            context.put(ComExclusCheckBO.PARAM_KEY, chkBO);
            // CWK2-0026S後 追加終了

            // CWK2-0063MA 追加開始
            // 排他制御
            IBusinessComponent comExclusCheckBC = new ComExclusCheckBC(context);
            comExclusCheckBC.action();
            ComExclusCheckBO comExclusCheckBO = (ComExclusCheckBO) context.get(ComExclusCheckBO.PARAM_KEY);
            if (!comExclusCheckBO.getContinueFlg()) {
                if (MHH.isDebug()) {
                    MHH.debug("▼" + FUNCTION_NAME + " 終了▼(排他制御⇒未処理)");
                }
                return;
            }
            // CWK2-0063MA 追加終了

            try {

                // バージョン情報の検索
                IBusinessComponent bbc = new VersionExportRequestBC(context);
                bbc.action();

                if (req.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

                    // 共通バージョンデータのロード
                    IBusinessComponent verDIbc = new VersionDataImportBC(context);
                    verDIbc.action();

                    // バージョン比較
                    IBusinessComponent verDMbc = new VersionDataMergeBC(context);
                    verDMbc.action();

                    // 全国共通データの抽出
                    IBusinessComponent comdermBc = new ComDataExportRequestMdbBC(context);
                    comdermBc.action();

                    if (req.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

                        // 全国共通データのロード
                        IBusinessComponent comDIbc = new ComDataImportBC(context);
                        comDIbc.action();

                        // 差分比較
                        IBusinessComponent comDMbc = new ComDataMergeBC(context);
                        comDMbc.action();
                    }
                }

            } finally {

                // WKデータ・CSVファイル削除
                IBusinessComponent wcbc = new ComDataWkCsvDeleteBC(context);
                wcbc.action();

                conn.commit();
            }

            if (MHH.isDebug()) {
                MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
            }

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            // CWK2-0026S後 追加開始
            EquipLogUtil.writeComCreateErrorLogMsg(FUNCTION_NAME, req.getUserId(), e);
            // CWK2-0026S後 追加終了
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            // CWK2-0026S後 追加開始
            EquipLogUtil.writeComCreateErrorLogMsg(FUNCTION_NAME, req.getUserId(), e);
            // CWK2-0026S後 追加終了
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            // CWK2-0026S後 追加開始
            EquipLogUtil.writeComCreateErrorLogMsg(FUNCTION_NAME, req.getUserId(), e);
            // CWK2-0026S後 追加終了
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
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
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req =
            (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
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
 * $Log: ComDataCreateMdbBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

