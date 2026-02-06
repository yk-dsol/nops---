package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.telcontact;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComContactResultListDAO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactInitReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactInitResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電話連絡初期表示処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public class TelContactInitBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電話連絡初期表示処理BC";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "TelContactInitBC";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * システム異常ログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * 汎用コードマスタ、タイマ値のコード値です。
     */
    private static final String CODE_PROP_TIMER = "1";

    /**
     * 汎用コードマスタ、リトライ回数のコード値です。
     */
    private static final String CODE_PROP_RETRY = "2";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(TelContactInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TelContactInitBC(BusinessComponentContext context) {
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
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        // ユーザーID格納用です。
        String userId = "";

        // リクエストBOです。
        TelContactInitReqBO req = (TelContactInitReqBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBOです。
        TelContactInitResBO res = null;

        // 開始ログを出力します。
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // レスポンスBOを設定します。
            res = new TelContactInitResBO(req);

            // 連絡結果リストを取得します。
            List contactResultList = (new SComContactResultListDAO())
                    .getList(conn);

            // タイマー値を取得します。
            String retryTime = getRetryTime(conn);
            // リトライ回数です。
            String retryCount = getRetryCount(conn);

            if (contactResultList == null || contactResultList.isEmpty()
                    || retryTime == null || retryTime.equals("")
                    || retryCount == null || retryCount.equals("")
                    ) {
                //エラー電文
                res.setDialogMessageId(SEARCH_RESULT_ZERO);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO));
                res.setProcessResult(TelContactInitResBO.RESULT_NO_MASTER_DATA);
                throw new EscapeBusinessComponentException();
            }

            // 検索結果をセットします。
            res.setContactresultList(contactResultList);
            // リトライタイマ値を設定します。
            res.setRetryTime(retryTime);
            // リトライ回数を設定します。
            res.setRetryCount(retryCount);

            if (MHH.isDebug()) {
                MHH.debug("TelContactInitResBO = " + res);
            }

            // 正常終了を設定します。
            res.setProcessResult(ProcessResultConstants.NORMAL);

            // 終了ログを出力します。
            writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] タイマー値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @return タイマー値
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public String getRetryTime(DBConnection conn) throws BusinessComponentException {
        // タイマー値です。
        String retryTime = null;
        try {
            // タイマー値を取得します。
            // 汎用コードマスタクラスを使用してタイマー値を取得します。
            retryTime = MultipurpCodeManager.getMultipurpCode(conn,
                    MultipurpCodeManager.RETRY_TIMER,
                    CODE_PROP_TIMER,
                    MultipurpCodeManager.CODE_PROP1);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // タイマー値を返します。
        return retryTime;
    }

    /**
     * <p>[概 要] リトライ回数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @return リトライ回数
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public String getRetryCount(DBConnection conn) throws BusinessComponentException {
        // リトライ回数です。
        String retryCount = null;
        try {
            // リトライ回数を取得します。
            // 汎用コードマスタクラスを使用してタイマー値を取得します。
            retryCount = MultipurpCodeManager.getMultipurpCode(conn,
                    MultipurpCodeManager.RETRY_TIMER,
                    CODE_PROP_RETRY,
                    MultipurpCodeManager.CODE_PROP1);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // リトライ回数を返します。
        return retryCount;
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
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
     * @param userId ユーザID
     */
    public void writeLog(BusinessComponentContext context, String functionName,
            String messageId, String className, String userId) {
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param userId ユーザID
     */
    public void writeErrorLog(Exception e, String functionName,
            String messageId, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }
}

/*
 * $Log: TelContactInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */