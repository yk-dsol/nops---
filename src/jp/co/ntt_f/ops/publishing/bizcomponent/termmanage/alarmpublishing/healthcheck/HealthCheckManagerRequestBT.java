package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck;

// CWK2-0102MA 削除行
//import java.sql.SQLException;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//CWK2-0102MA 削除開始
//import jp.co.ntt_f.ops.base.util.db.DBConnection;
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//CWK2-0102MA 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0102MA 削除行
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;

/**
 * <p>[概 要] ヘルスチェック管理機能応答要求トランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/08/16  CWK2-0102MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/08/16  上間 祐芳 CWK2-0102MA 不要なコネクション取得の削除
 * @see AbstractPublishingBT
 */
public final class HealthCheckManagerRequestBT extends AbstractPublishingBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckManagerRequestBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HealthCheckManagerRequestBT.class);

    // CWK2-0102MA 削除開始
//    /**
//     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
//     */
//    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

//    /**
//     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
//     */
//    private static final String RELEASE_ERROR = "LZ00110";
    // CWK2-0102MA 削除終了

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.HEALTHCHECK_MANAGER;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HealthCheckManagerRequestBT() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public HealthCheckManagerRequestBT(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] ヘルスチェック管理機能応答コンポーネントを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // CWK2-0102MA 削除開始
//        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
//
//        DBConnection conn = null;
//
//        try {
//            conn = dscProxy.getPrimaryDBConnection();
//            if (conn == null) {
//                writeFatalLog();
//                return;
//            }
//
//            context.put(DB_CONNECTION_KEY, conn);
        // CWK2-0102MA 削除終了

            HealthCheckManagerRequestBC bc = new HealthCheckManagerRequestBC(context);
            bc.action();

        // CWK2-0102MA 削除開始
//            conn.commit();
//
//        } catch (SQLException sqlEx) {
//            if (conn != null) {
//                try {
//                    conn.rollback();
//                } catch (SQLException rbEx) {
//                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
//                }
//            }
//            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//
//        } catch (BusinessComponentException bcEx) {
//            if (conn != null) {
//                try {
//                    conn.rollback();
//                } catch (SQLException rbEx) {
//                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
//                }
//            }
//            throw bcEx;
//
//        } catch (EscapeBusinessComponentException escEx) {
//            if (conn != null) {
//                try {
//                    conn.rollback();
//                } catch (SQLException rbEx) {
//                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
//                }
//            }
//            throw escEx;
//
//        } finally {
//            if (conn != null) {
//                try {
//                    conn.close();
//                } catch (SQLException closeEx) {
//                    writeWarningLog(closeEx);
//                }
//            }
//        }
            // CWK2-0102MA 削除終了

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102MA対応により削除。</p>
     */
//    private void writeFatalLog() {
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102MA対応により削除。</p>
     * @param e 警告ログの出力原因となった例外
     */
//    private void writeWarningLog(Exception e) {
//        WarningLogHelper logHelper = new WarningLogHelper();
//        logHelper.setException(e);
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setMessageId(RELEASE_ERROR);
//        logHelper.writeLog();
//    }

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
 * $Log: HealthCheckManagerRequestBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */