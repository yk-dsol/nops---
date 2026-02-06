package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 配信SV引継機能のトランザクションクラスです。</p>
 * <p>[詳 細] 特にありません</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <P>[履 歴] 2017/06/02 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 戸谷 孝太郎
 * @author 2017/06/02 李 恵真 III-V1-5-1 変更
 * @see AbstractPublishingBT
 */
public final class PublishingSwitchOverBT extends AbstractPublishingBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingSwitchOverBT.java,v 1.5 2017/06/20 09:40:21 h-lee Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.HEALTHCHECK_MANAGER;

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
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(PublishingSwitchOverBT.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishingSwitchOverBT() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PublishingSwitchOverBT(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] 配信SV引継機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        // III-V1-5-1 追加行
        IBusinessComponent bc = null;

        try {
            // III-V1-5-1 追加開始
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
            // III-V1-5-1 追加終了
                conn = dscProxy.getPrimaryDBConnection();

                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00112");
                    logHelper.writeLog();

                    throw new BusinessComponentException("LZ00112");
                }

                context.put(DB_CONNECTION_KEY, conn);

                // III-V1-5-1 変更行
                //IBusinessComponent bc = new PublishingSwitchOverBC(context);
                bc = new PublishingSwitchOverBC(context);
                bc.action();

                conn.commit();
                // III-V1-5-1 追加開始
                eBlnCommitted = true;
                conn.close();
                conn = null;
            }
            if (!wBlnCommitted) {

                if (MHH.isDebug()) {
                    MHH.debug("西の処理を実行します。");
                }
                conn = dscProxy.getSecondaryDBConnection();

                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00112");
                    logHelper.writeLog();

                    throw new BusinessComponentException("LZ00112");
                }

                context.put(DB_CONNECTION_KEY, conn);

                bc = new PublishingSwitchOverBC(context);
                bc.action();

                conn.commit();
                wBlnCommitted = true;
                conn.close();
                conn = null;
            }
            // III-V1-5-1 追加終了

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();

                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);

        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();

                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;

        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();

                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw escEx;

        } finally {
            if (conn != null) {
                try {
                    conn.close();

                } catch (SQLException closeEx) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }
}

/*
 * $Log: PublishingSwitchOverBT.java,v $
 * Revision 1.5  2017/06/20 09:40:21  h-lee
 * III-V1-5-1 変更CDレビュー反映（1. データソース取得修正 2.DB障害判定if文修正)
 *
 */
