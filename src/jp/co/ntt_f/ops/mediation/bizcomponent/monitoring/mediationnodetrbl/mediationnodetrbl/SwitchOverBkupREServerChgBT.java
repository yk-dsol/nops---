package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 切替時簡易ＲＥ・収容通信サーバ変更処理のビジネストランザクションを表現します。</p>
 * <p>[詳 細] データベースに接続し、切替時簡易ＲＥ・収容通信サーバ変更処理の
 *            ビジネスコンポーネントを実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 伴 宏瑛
 * @author 2017/06/02 李 恵真 III-V1-5-1 変更
 */
public final class SwitchOverBkupREServerChgBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchOverBkupREServerChgBT.java,v 1.5 2017/06/20 09:47:27 h-lee Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.TRBL_SUPPORT_NM;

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
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SwitchOverBkupREServerChgBT.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SwitchOverBkupREServerChgBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext コンテキスト
     */
    public SwitchOverBkupREServerChgBT(BusinessComponentContext newContext) {
        super(newContext);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
            MHH.debug("引数IPアドレス:" + newContext.get(HOST_ADDRESS_KEY));
            MHH.debug("自IPアドレス:" + AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
            // III-V1-5-1 削除行
            //MHH.debug("激甚状態:" + newContext.get(GEKIJIN_FLG_KEY));
        }

        DataSourceControllerProxy dscProxy = null;
        DBConnection conn = null;
        IBusinessComponent bc = null;

        try {
            // III-V1-5-1 変更開始
            //// 激甚状態による処理の実行可否チェック
            //int intGekijinFlg = ((Integer)newContext.get(GEKIJIN_FLG_KEY)).intValue();
            //switch (intGekijinFlg) {
            //case GekijinFlgConstants.USUALLY_OPERATION: // 0
            //case GekijinFlgConstants.SEVERE_OPERATION:  // 1
            //case GekijinFlgConstants.CHANGE_RECEIPT:    // 2
            //case GekijinFlgConstants.RETURN_DELIVERY:   // 4
            //case GekijinFlgConstants.RETURN_RECEIPT:    // 5
            //break;
            //default:
            //if (MHH.isDebug()) {
            //MHH.debug("激甚切り替え中のため処理を行いませんでした。(" + intGekijinFlg + ")");
            //}
            //return;
            //}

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
            // III-V1-5-1 変更終了

            dscProxy = DataSourceControllerProxy.getInstance();

            // III-V1-5-1 追加開始
            if (!eBlnCommitted) {

                if (MHH.isDebug()) {
                    MHH.debug("東の処理を実行します。");
                }
            // III-V1-5-1 追加終了
                conn = dscProxy.getPrimaryDBConnection();

                if (conn == null) {

                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00112");
                    logHelper.writeLog();
                    return;

                }

                newContext.put(DB_CONNECTION_KEY, conn);

                bc = new SwitchOverBkupREServerChgBC(newContext);
                bc.action();

                conn.commit();
                eBlnCommitted = true;
                conn.close();
                conn = null;
            }
            // III-V1-5-1 変更開始
            //// 激甚状態フラグが「激甚運用中」の場合は、セカンダリ分も処理します。
            // if (intGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {

            // if (MHH.isDebug()) {
            // MHH.debug("激甚運用中なので、セカンダリ側も処理を行います。");
            // }

            if (!wBlnCommitted) {
                if (MHH.isDebug()) {
                    MHH.debug("西の処理を実行します。");
                }
            // III-V1-5-1 変更終了
                conn = dscProxy.getSecondaryDBConnection();

                if (conn == null) {

                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00112");
                    logHelper.writeLog();
                    return;

                }

                newContext.put(DB_CONNECTION_KEY, conn);

                bc = new SwitchOverBkupREServerChgBC(newContext);
                bc.action();

                conn.commit();
                // III-V1-5-1 追加行
                wBlnCommitted = true;
                conn.close();
                conn = null;
            }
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
                    // リソースの解放に失敗した場合は警告ログを出力しなければ
                    // ならない点に注意して下さい。
                    // また、リソースの解放に失敗した場合のみ例外を上位にスロー
                    // してはならない点にも注意して下さい。
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "終了");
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

}

/*
 * $Log: SwitchOverBkupREServerChgBT.java,v $
 * Revision 1.5  2017/06/20 09:47:27  h-lee
 * III-V1-5-1 変更CDレビュー反映（1.DB障害判定if文修正 )
 *
 */
