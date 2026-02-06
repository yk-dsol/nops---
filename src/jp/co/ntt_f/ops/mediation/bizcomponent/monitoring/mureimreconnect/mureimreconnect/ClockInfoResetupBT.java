package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 削除開始
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
//import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
// III-V1-5-1 削除終了
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 時計情報再設定制御ビジネストランザクションです。</p>
 * <p>[詳 細] データベース接続の取得と時計情報再設定を実行するためのクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/31 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 榎本 只広
 * @author 2017/05/31 陳 ろ III-V1-5-1 変更。
 */
public final class ClockInfoResetupBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClockInfoResetupBT.java,v 1.4 2017/07/27 08:24:24 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.MURE_CONNECT_NM;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ClockInfoResetupBT.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ClockInfoResetupBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public ClockInfoResetupBT(BusinessComponentContext context) {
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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/31 III-V1-5-1 変更。
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力します。
        InformationLogHelper infoLogHelper = new InformationLogHelper();

        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId("LZ00106");
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        try {
            // III-V1-5-1 変更開始
            //// データベース接続を取得します。
            //conn = dscProxy.getPrimaryDBConnection();
            // タイムアウト電文でデータベース接続を取得します。
            ClockInfoResetupTimeoutBO timeoutMsg = (ClockInfoResetupTimeoutBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
            int opcSbtCd = timeoutMsg.getOpcSbtCd();
            conn = dscProxy.getDBConnection(opcSbtCd);
            // III-V1-5-1 変更終了

            // データベース接続の取得に失敗することはまずありえないのですが
            // 念のため、取得できたかどうかをチェックします。
            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            context.put(DB_CONNECTION_KEY, conn);

            IBusinessComponent bc = new ClockInfoResetupBC(context);
            bc.action();

            // III-V1-5-1 削除開始
            //if (OpcStateManager.getGekijinFlg(conn, dscProxy.getPrimaryOpcSbtCd())
                    //== GekijinFlgConstants.SEVERE_OPERATION) {

                //conn.close();
                //conn = null;

                //if (MHH.isDebug()) {
                    //MHH.debug("激甚運用中なので、セカンダリ側の時計設定処理を行います。");
                //}

                //// データベース接続を取得します。
                //conn = dscProxy.getSecondaryDBConnection();

                //// データベース接続の取得に失敗することはまずありえないのですが
                //// 念のため、取得できたかどうかをチェックします。
                //if (conn == null) {
                    //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    //logHelper.setExecutorName(getFunctionName());
                    //logHelper.setMessageId("LZ00112");
                    //logHelper.writeLog();
                    //throw new EscapeBusinessComponentException();
                //}

                //context.put(DB_CONNECTION_KEY, conn);

                //bc = new ClockInfoResetupBC(context);
                //bc.action();

            //}
            // III-V1-5-1 削除終了

            conn.close();
            conn = null;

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

            // 終了ログを出力します。
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }

    }

}

/*
 * $Log: ClockInfoResetupBT.java,v $
 * Revision 1.4  2017/07/27 08:24:24  chin
 * III-V1-5-1 変更 UTバグNo015(タイムアウト電文クラス名が間違った不具合を修正)
 *
 */
