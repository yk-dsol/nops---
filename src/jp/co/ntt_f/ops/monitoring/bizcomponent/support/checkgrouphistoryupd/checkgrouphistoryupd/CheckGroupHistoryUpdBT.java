package jp.co.ntt_f.ops.monitoring.bizcomponent.support.checkgrouphistoryupd.checkgrouphistoryupd;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.eis.node.CheckInfoHitorySetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報履歴変更処理ビジネストランザクションです。</p>
 * <p>[詳 細] 診断情報収集機能から受信した電文を元に対応履歴更新を行う。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武正 貴嗣
 */
public class CheckGroupHistoryUpdBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckGroupHistoryUpdBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "診断情報履歴変更処理ＢＴ";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckGroupHistoryUpdBT.class);

    /**
     * 電文異常ログのメッセージID です。
     */
    private static final String BO_ERROR = "LZ00105";

    /**
     * 開始ログのメッセージID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージID です。
     */
    private static final String END = "LZ00107";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "CheckGroupHistoryUpdBT";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckGroupHistoryUpdBT() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CheckGroupHistoryUpdBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力する
        writeStartLog(FUNCTION_NAME, START, CLASSNAME);

        if (context.get(IEisMessage.RECEIVED_MESSAGE_KEY) instanceof CheckInfoHitorySetBO) {

            // データソースコントローラの取得
            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

            DBConnection conn = null;
            DBConnection shindanConn = null;

            CheckInfoHitorySetBO checkInfoBo =
                (CheckInfoHitorySetBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            try {

                // コネクションの取得
                conn = dscProxy.getDBConnection(checkInfoBo.getOpcSbtCd().getValue());

                if (conn == null) {
                    writeFatalLog(FUNCTION_NAME, CONNECTION_TIMEOUT_ERROR, null, CLASSNAME);

                    throw new EscapeBusinessComponentException();
                }

                // コネクションを退避させておく。
                shindanConn = (DBConnection)context.get(DB_CONNECTION_KEY);

                // ビジネスオブジェクトの格納
                context.put(IEisMessage.RECEIVED_MESSAGE_KEY, checkInfoBo);

                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);

                // 診断情報履歴変更処理ＢＣ実行
                CheckGroupHistoryUpdBC checkGroupBc = new CheckGroupHistoryUpdBC(context);
                checkGroupBc.action();

                conn.commit();

            } catch (BusinessComponentException e) {
                if (conn != null) {
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("■■BusinessComponentException rollback処理");
                        }
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } catch (EscapeBusinessComponentException e) {
                if (conn != null) {
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("■■EscapeBusinessComponentException rollback処理");
                        }
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new EscapeBusinessComponentException();
                    }
                }
                throw e;
            } catch (Exception e) {
                if (conn != null) {
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("■■Exception rollback処理");
                        }
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw new BusinessComponentException(e.getMessage(), e);
            } finally {
                if (conn != null) {
                    try {
                        // コネクションを元のものに戻す。
                        context.put(DB_CONNECTION_KEY, shindanConn);

                        conn.close();
                    } catch (SQLException e) {
                        throw new BusinessComponentException(e.getMessage(), e);
                    }
                }

                // 終了ログを出力する。
                writeEndLog(FUNCTION_NAME, END, CLASSNAME);
            }
        } else {
            // 不正電文受信ログを出力する。
            writeFatalLog(FUNCTION_NAME, BO_ERROR, null, CLASSNAME);

            // 終了ログを出力する。
            writeEndLog(FUNCTION_NAME, END, CLASSNAME);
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
     * <p>[概 要] 開始ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param messageId　メッセージID
     * @param className　クラスの名
     */
    private void writeStartLog(String functionName, String messageId, String className) {

        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名。
     * @param messageId　メッセージID
     * @param message メッセージ
     * @param className　クラスの名
     */
    private void writeFatalLog(String functionName,
            String messageId, String[] message, String className) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setMessageValues(valuse);
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(message);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名。
     * @param messageId　メッセージID
     * @param className　クラスの名
     */
    private void writeEndLog(String functionName,
            String messageId, String className) {

        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setMessageValues(valuse);
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }



}

/*
 * $Log: CheckGroupHistoryUpdBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
