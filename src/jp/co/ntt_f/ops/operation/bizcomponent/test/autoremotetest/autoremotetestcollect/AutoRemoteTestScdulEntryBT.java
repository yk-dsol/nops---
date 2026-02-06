package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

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
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 自動遠隔試験スケジュール登録処理ビジネストランザクションです。</p>
 * <p>[詳 細] 自動遠隔試験スケジュール登録処理ビジネスコンポーネントを起動します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/20 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 長野 初美
 * @author 2017/06/20 陳 ろ III-V1-5-1 変更
 */
public final class AutoRemoteTestScdulEntryBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestScdulEntryBT.java,v 1.7 2017/06/27 04:49:45 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験スケジュール登録処理";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "E0201";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestScdulEntryBT.class);

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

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
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestScdulEntryBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタ。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestScdulEntryBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] ビジネスコンポーネントを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/20 III-V1-5-1 変更。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 自動遠隔試験スケジュール登録処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験スケジュール登録処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // III-V1-5-1 追加開始
        // DB障害によるリトライ時の場合
        if (dbProblemRetryFlg) {
            // リトライ不可の場合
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
        // III-V1-5-1 追加終了

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;
        // III-V1-5-1 追加開始
        int opcSbtCd = NullValueConstants.INT_NULL;
        IBusinessComponent bc = null;
        // III-V1-5-1 追加終了
        try {
            // III-V1-5-1 追加開始
            if(!eBlnCommitted) {
                if (MHH.isDebug()) {
                    MHH.debug("東の処理を実行します。");
                }
            // III-V1-5-1 追加終了
                // III-V1-5-1 変更開始
                // 東の東西ＯＰＣ識別ＣＤとＤＢコネクションの取得
                //conn = dscProxy.getDBConnection(((Integer) context
                                //.get(IBusinessComponent.OPC_SBT_CD_KEY)).intValue());
                opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
                context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(opcSbtCd));
                conn = dscProxy.getDBConnection(opcSbtCd);
                // III-V1-5-1 変更終了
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
                // 東の要求受付処理実行
                // III-V1-5-1 変更行
                //IBusinessComponent bc = new AutoRemoteTestScdulEntryBC(context);
                bc = new AutoRemoteTestScdulEntryBC(context);
                bc.action();
                // コミット
                conn.commit();
                // III-V1-5-1 追加開始
                // コミット済みフラグを設定
                eBlnCommitted = true;

                conn.close();
                conn = null;
            }

            if(!wBlnCommitted) {
                if (MHH.isDebug()) {
                    MHH.debug("西の処理を実行します。");
                }
                // 西の東西ＯＰＣ識別ＣＤとＤＢコネクションの取得
                opcSbtCd = dscProxy.getSecondaryOpcSbtCd();
                context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(opcSbtCd));
                conn = dscProxy.getDBConnection(opcSbtCd);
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
                // 西の要求受付処理実行
                bc = new AutoRemoteTestScdulEntryBC(context);
                bc.action();
                // コミット
                conn.commit();
                // コミット済みフラグを設定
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
 * $Log: AutoRemoteTestScdulEntryBT.java,v $
 * Revision 1.7  2017/06/27 04:49:45  chin
 * III-V1-5-1 変更 CDレビュー反映（debuglog追加）
 *
 */
