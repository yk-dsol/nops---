package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.AbstractOperatorFirstActionBT;
import jp.co.ntt_f.ops.monitoring.common.message.NoticeInfoTimeoutBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラームタイマタイムアウト時処理のビジネストランザクションを表現します。</p>
 * <p>[詳 細] データベースに接続し、アラームタイマタイムアウト時処理の
 *            ビジネスコンポーネントを実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/08 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/08 山田 直樹 初版
 */
public class NoticeInfoTimerTimeoutBT extends AbstractOperatorFirstActionBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoTimerTimeoutBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラームタイマタイムアウト機能";

    /**
     * エラーメッセージＩＤ「LZ00102」の埋め込み文字です。
     */
    private static final String LZ00102_WORD = "監視サーバ～配信サーバ";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoTimerTimeoutBT.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeInfoTimerTimeoutBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext コンテキスト
     */
    public NoticeInfoTimerTimeoutBT(BusinessComponentContext newContext) {
        super(newContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        DataSourceControllerProxy dscProxy = null;
        DBConnection conn = null;
        IBusinessComponent bc = null;
        int intOPC;

        try {

            NoticeInfoTimeoutBO timeoutBO = new NoticeInfoTimeoutBO();

            // タイムアウト電文取得
            timeoutBO = (NoticeInfoTimeoutBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

            dscProxy = DataSourceControllerProxy.getInstance();

            // DBコネクション取得
            conn = dscProxy.getDBConnection(timeoutBO.getOpcSbtCd());

            if (conn == null) {

                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                return;

            }

            context.put(DB_CONNECTION_KEY, conn);

            // アラームタイマタイムアウト機能ＢＣ呼び出し
            bc = new NoticeInfoTimerTimeoutBC(context);
            bc.action();

            conn.commit();

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // LZ00101メッセージを警告レベルで出力します。
            writeWarningLog("LZ00101", new String[]{sqlEx.getSQLState()}, sqlEx);
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // LZ00104メッセージをエラーレベルで出力します。
            writeErrorLog("LZ00104", bcEx);
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // LZ00102メッセージをエラーレベルで出力します。
            writeErrorLog("LZ00102", new String[]{LZ00102_WORD}, escEx);
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    // LZ00101メッセージを警告レベルで出力します。
                    writeWarningLog("LZ00101", new String[]{closeEx.getSQLState()}, closeEx);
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
 * $Log: NoticeInfoTimerTimeoutBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
