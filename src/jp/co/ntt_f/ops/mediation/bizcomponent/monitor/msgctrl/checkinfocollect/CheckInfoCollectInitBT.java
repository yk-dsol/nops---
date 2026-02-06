package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報収集初期処理ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <P>[履 歴] 2017/06/02 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 藤本 薫
 * @author 2017/06/02 李 恵真 III-V1-5-1 変更
 */
public final class CheckInfoCollectInitBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectInitBT.java,v 1.5 2017/06/20 09:41:13 h-lee Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報収集初期処理";

    // III-V1-5-1 追加開始
    /**
     * 東のコミット済みフラグ
     */
    private boolean eBlnCommitted = false;

    /**
     * 西のコミット済みフラグ
     */
    private boolean wBlnCommitted = false;
    // III-V1-5-1 追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoCollectInitBT.class);

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectInitBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタ。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckInfoCollectInitBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 診断情報収集初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;
        // III-V1-5-1 追加行
        IBusinessComponent bc = null;
        try {

            // III-V1-5-1 変更開始
            //// コネクションの取得
            // int opcSbtCd = ((Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY)).intValue();
            // conn = dscProxy.getDBConnection(opcSbtCd);
            // DB障害によるリトライ時の場合
            if (dbProblemRetryFlg) {
                if (eBlnCommitted && wBlnCommitted) {
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LA00014");
                    logHelper.writeLog();
                    throw new EscapeBusinessComponentException();
                }
                InformationLogHelper logHelper = new InformationLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LA00013");
                logHelper.writeLog();
            }

            if (!eBlnCommitted) {

                if (MHH.isDebug()) {
                    MHH.debug("東の処理を実行します。");
                }
                // III-V1-5-1 変更終了
                conn = dscProxy.getPrimaryDBConnection();
            
                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(null);
                    logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
                    logHelper.writeLog();
                    throw new EscapeBusinessComponentException();
                }
                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);
                // 要求受付処理実行
                // III-V1-5-1 変更行
                // IBusinessComponent bc = new CheckInfoCollectInitBC(context);
                bc = new CheckInfoCollectInitBC(context);
                bc.action();
                // コミット
                conn.commit();
                // III-V1-5-1 追加開始
                eBlnCommitted = true;
                conn.close();
                conn = null;
            }
            if (!wBlnCommitted) {
                conn = dscProxy.getSecondaryDBConnection();

                if (MHH.isDebug()) {
                    MHH.debug("西の処理を実行します。");
                }

                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(null);
                    logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
                    logHelper.writeLog();
                    throw new EscapeBusinessComponentException();
                }
                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);
                // 要求受付処理実行
                bc = new CheckInfoCollectInitBC(context);
                bc.action();
                // コミット
                conn.commit();
                wBlnCommitted = true;
                conn.close();
                conn = null;
            }
            // III-V1-5-1 追加終了
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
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
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(null);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: CheckInfoCollectInitBT.java,v $
 * Revision 1.5  2017/06/20 09:41:13  h-lee
 * III-V1-5-1 変更CDレビュー反映（1. データソース取得修正 2.DB障害判定if文修正)
 *
 */
