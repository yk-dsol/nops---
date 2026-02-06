package jp.co.ntt_f.ops.common.bizcomponent.sotitree;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 装置階層取得処理業務ロジッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武正 貴嗣
 */
public class SComSotiTreeGetBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSotiTreeGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置階層取得処理業務ロジック";

    /**
     * クラス名です。
     */
    private static final String CLASSNAME = "SotiTreeGetBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSotiTreeGetBC.class);

    /**
     * 電文異常ログのメッセージ ID です。
     */
    private static final String BO_ERROR = "LZ00105";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END = "LZ00107";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SComSotiTreeGetBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 開始ログを出力する
        writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        // 変数の設定
        List parentSotiIdLst = null;

        // 装置階層情報管理情報
        SComSotiTreeGetBO sotiReq = null;

        try {

            if (context.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof SComSotiTreeGetBO) {

                if (MHH.isDebug()) {
                    MHH.debug("装置階層情報管理情報を取得しました。(SotiTreeGetBC)");
                }

                // 装置階層情報管理情報を受け取る。
                sotiReq = (SComSotiTreeGetBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

                // データコネクション
                DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

                // 装置階層情報管理情報を元に、装置階層情報管理Ｅｎから親監視装置を取得する。
                SComSotiTreeGetDAO sotiDao = new SComSotiTreeGetDAO();
                parentSotiIdLst = (ArrayList)sotiDao.select(conn, sotiReq);

                // 対象データが存在する場合
                if (parentSotiIdLst != null && parentSotiIdLst.size() > 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("親監視装置IDを" + parentSotiIdLst.size() + "件取得しました(SotiTreeGetBC)");
                    }

                    // 親監視装置IDにデータを1件設定する。
                    sotiReq.setParentSotiId((String) parentSotiIdLst.get(0));

                // 対象データが存在しない場合
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("親監視装置IDは存在しません。");
                    }

                    // 親監視装置IDにNULLを設定する。
                    sotiReq.setParentSotiId(null);
                }

            } else {
                // 不正電文受信ログを出力する。
                writeFatalLog(context, FUNCTION_NAME, BO_ERROR, null);
            }

        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLExceptionが発生しました。(SotiTreeGetBC)");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exceptionが発生しました。(SotiTreeGetBC)");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            // コンテキストをレスポンス情報につめる。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, sotiReq);

            // 終了ログを出力する。
            writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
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
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId　メッセージID
     * @param className　クラスの名
     */
    private void writeStartLog(BusinessComponentContext context,
            String functionName, String messageId, String className) {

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
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名。
     * @param messageId　メッセージID
     * @param message メッセージ
     */
    private void writeFatalLog(BusinessComponentContext context, String functionName,
            String messageId, String[] message) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(message);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名。
     * @param messageId　メッセージID
     * @param className　クラスの名
     */
    private void writeEndLog(BusinessComponentContext context, String functionName,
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
 * $Log: SComSotiTreeGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
