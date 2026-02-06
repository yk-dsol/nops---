package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialization;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視サーバとのC/S間通信の初期接続トランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/31 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 大藪 有理
 * @author 2017/05/31 陳 ろ III-V1-5-1 変更。
 * @see AbstractPublishingBT
 */
public final class NotificationInitializerBT extends AbstractPublishingBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationInitializerBT.java,v 1.2 2017/05/31 01:45:43 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NotificationInitializerBT.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NotificationInitializerBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public NotificationInitializerBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理コンポーネントを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/31 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネントの実行に失敗した場合
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "開始");
        }

        // III-V1-5-1 変更開始
        //DBConnection conn = null;
        DBConnection eastConn = null;
        DBConnection westConn = null;
        // III-V1-5-1 変更終了
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        try {

            // III-V1-5-1 変更開始
            //conn = dscProxy.getPrimaryDBConnection();
            eastConn = dscProxy.getPrimaryDBConnection();
            westConn = dscProxy.getSecondaryDBConnection();
            // III-V1-5-1 変更終了
            // III-V1-5-1 変更行
            //if (conn == null) {
            if (eastConn == null || westConn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new BusinessComponentException("LZ00112");
            }

            // III-V1-5-1 変更開始
            //context.put(DB_CONNECTION_KEY, conn);
            context.put(EAST_DB_CONNECTION_KEY, eastConn);
            context.put(WEST_DB_CONNECTION_KEY, westConn);
            // III-V1-5-1 変更終了
            NotificationInitializerBC component = new NotificationInitializerBC(context);
            component.action();
            // III-V1-5-1 変更開始
            //conn.commit();
            eastConn.commit();
            westConn.commit();
            // III-V1-5-1 変更終了

        } catch (SQLException e) {
            // III-V1-5-1 変更開始
            //if (conn != null) {
                //try {
                    //conn.rollback();
                //} catch (SQLException rbEx) {
                    //throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                //}
            //}
            if (eastConn != null) {
                try {
                    eastConn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            if (westConn != null) {
                try {
                    westConn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // III-V1-5-1 変更終了
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException bcEx) {
            // III-V1-5-1 変更開始
            //if (conn != null) {
                //try {
                    //conn.rollback();
                //} catch (SQLException rbEx) {
                    //throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                //}
            //}
            if (eastConn != null) {
                try {
                    eastConn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            if (westConn != null) {
                try {
                    westConn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // III-V1-5-1 変更終了
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            // III-V1-5-1 変更開始
            //if (conn != null) {
                //try {
                    //conn.rollback();
                //} catch (SQLException rbEx) {
                    //throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                //}
            //}
            if (eastConn != null) {
                try {
                    eastConn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            if (westConn != null) {
                try {
                    westConn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // III-V1-5-1 変更終了
            throw escEx;
        } finally {
            // III-V1-5-1 変更開始
            //if (conn != null) {
                //try {
                    //conn.close();
                //} catch (SQLException es) {
                    //WarningLogHelper logHelper = new WarningLogHelper();
                    //logHelper.setExecutorName(getFunctionName());
                    //logHelper.setMessageId("LZ00110");
                    //logHelper.setException(es);
                    //logHelper.writeLog();
                //}
            //}
            if (eastConn != null) {
                try {
                    eastConn.close();
                } catch (SQLException es) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(es);
                    logHelper.writeLog();
                }
            }
            if (westConn != null) {
                try {
                    westConn.close();
                } catch (SQLException es) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(es);
                    logHelper.writeLog();
                }
            }
            // III-V1-5-1 変更終了
            if (MHH.isDebug()) {
                MHH.debug(getFunctionName() + "終了");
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
        return PublishingFunctionNameConstants.NOTIFICATION_INITIALIZER;
    }

}

/*
 * $Log: NotificationInitializerBT.java,v $
 * Revision 1.2  2017/05/31 01:45:43  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */