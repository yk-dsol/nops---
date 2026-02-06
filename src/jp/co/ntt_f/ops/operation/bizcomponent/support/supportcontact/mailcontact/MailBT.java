package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.mailcontact;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailSendInformation;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メール送信のビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/18 CWK2-0145 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 * @author 2006/05/18 辻本 雅章 CWK2-0145SI4 対応
 */
public class MailBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MailBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "メール送信ビジネストランザクションクラス";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "MailBT";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MailBT.class);

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    // CWK2-0145 SI4 追加開始
//    /**
//     * 機能のメッセージ ID です。
//     */
//    private static final String MESSAGEID = "BF06001";
    // CWK2-0145 SI4 追加終了

    // CWK2-0145 SI4 追加開始
    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR_CZ00101 = "CZ00101";

    /**
     * ORA-00001 「ORA-00001 一意制約：(XXXXXXX)に反しています。」のエラーコード値を示します。
     */
    public static final int ORA_00001 = 1;

    /**
     * ORA-00054 「ORA-00054 リソースビジー。」のエラーコード値を示します。
     */
    public static final int ORA_00054 = 54;
    // CWK2-0145 SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MailBT(BusinessComponentContext context) {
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

        // データソースコントローラの取得します。
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクションを宣言します。
        DBConnection conn = null;
        // リクエストオブジェクトを取得します。
        MailReqBO req = (MailReqBO)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // CWK2-0145 SI4 修正開始
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, req.getUserId());

        if (MHH.isDebug()) {
            MHH.debug("## リクエスト情報|" + req.getClass().getName() + "|" + req.toString());
        }
        // CWK2-0145 SI4 修正終了


        try {
            // コネクションを取得します。
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                //エラー電文を取得します。
                MailResBO res = new MailResBO(
                    (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));

                // エラーメッセージの設定します。
                res.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                res.setDialogMessage(
                    MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録します。
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();

            } else if (OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd())
                    == GekijinFlgConstants.CHANGE_DELIVERY) {
                // 激甚エラー

                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // エラー電文
                MailResBO res =
                    new MailResBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                // エラーメッセージの設定
                res.setDialogMessageId("CZ00116");
                res.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();

            }
            // コネクションを格納します。
            context.put(DB_CONNECTION_KEY, conn);

            // CWK2-0145 SI4 修正開始
            // メール情報送信、登録処理を実行します。
//            IBusinessComponent ibc = new MailBC(context);
//            ibc.action();
//
//            conn.commit();

            // 送信するメールアドレス（チェックボックスと突合する）
            String[] mAddressArry = getSenadMainAddressArray(req);

            // 送信するメールアドレスの件数分、メール送信＆送信情報登録処理を行います。
            for (int adrsIdx = 0; adrsIdx < mAddressArry.length; adrsIdx++) {

                String sendAddress = mAddressArry[adrsIdx];
                sendMailPerMailAddress(context, req, sendAddress, adrsIdx);
            }

            // CWK2-0145 SI4 修正終了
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
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }
        // CWK2-0145 SI4 修正開始
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, req.getUserId());
        // CWK2-0145 SI4 修正終了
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
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
     * @param userId ユーザＩＤ
     */
    // CWK2-0145 SI4 修正開始
//      public void writeLog(BusinessComponentContext context, String functionName, String messageId, String className) {
    public void writeLog(
            BusinessComponentContext context,
            String functionName,
            String messageId,
            String className,
            String userId) {
    // CWK2-0145 SI4 修正終了
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] メール送信処理を行うメールアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param req メール送信登録リクエスト情報
     * @return 送信処理を行うメールアドレス（チェック済）
     */
    private String[] getSenadMainAddressArray(MailReqBO req) {

        List list = new ArrayList();

        // チェックボックスとメールアドレスを突合し、メールアドレスの配列を作成する。
        String[] address = req.getMailAddress();
        for (int i = 0; i < address.length; i++) {
            if (req.getSendMailCheck()[i]) {
                list.add(address[i]);
            }
        }

        String[] editMAddress = (String[]) list.toArray(new String[list.size()]);
        if (MHH.isDebug()) {
            for (int i = 0; i < editMAddress.length; i++) {
                MHH.debug("## 送信メールアドレス[" + i + "]：" + editMAddress[i]);
            }
        }
        return editMAddress;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req リクエスト情報
     * @param sendAddress 送信メールアドレス
     * @param adrsIdx メールアドレス何件目（０から始まります）
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException コミット、或いはロールバック処理に失敗した場合
     */
    private void sendMailPerMailAddress(
            BusinessComponentContext context,
            MailReqBO req,
            String sendAddress,
            int adrsIdx)
                throws BusinessComponentException,
                        EscapeBusinessComponentException,
                        SQLException {

        // ＤＢコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        IBusinessComponent ibc = null;
        // メールの送信情報の件数分、送信＆登録処理を行う。
        MailSendInformation[] mailSendInfo = req.getMailSendInfo();
        for (int j = 0; j < mailSendInfo.length; j++) {

            // メール送信登録処理に引き渡すリクエスト情報をセットアップ
            setUpReqest(req, j, sendAddress, adrsIdx);
            // リクエスト情報をコンテキスト情報に再設定する（キーが上書きされる可能性があるため）。
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);

            ibc = new MailEntryBC(context);

            try {
                // ＦＡＸ送信登録処理実行
                ibc.action();

                conn.commit();

            } catch (BusinessComponentException e) {
                Throwable thw = e.getCause();

                // 例外発生の原因を解析。
                if (thw != null && thw instanceof SQLException) {
                    SQLException sqlException = (SQLException) thw;

                    // 一意制約違反、リソースビジーの場合はロールバックして処理を続行
                    if (sqlException.getErrorCode() == ORA_00001
                            || sqlException.getErrorCode() == ORA_00054) {

                        if (MHH.isDebug()) {
                            MHH.debug("## メール送信登録処理にてORA_00001或いは、ORA_00054が発生しました。"
                                    + "|対応基本ＩＤ = " + req.getTaiouId());
                        }

                        // ロールバック処理を行う。
                        conn.rollback();

                        // 一意制約違反、リソースビジーの場合は正常処理とする。
                        // レスポンス情報を編集する（正常処理）。
                        MailResBO resBo = new MailResBO(req);
                        resBo.setProcessResult(ProcessResultConstants.NORMAL);
                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                        // 処理続行
                    } else {
                        // その他ＳＱＬ例外の場合
                        MailResBO resBo = new MailResBO(req);
                        resBo.setProcessResult(ProcessResultConstants.ERROR);
                        resBo.setDialogMessageId(SQL_ERROR_CZ00101);
                        resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR_CZ00101,
                                new String[] {String.valueOf(sqlException.getErrorCode())}));
                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                        throw new EscapeBusinessComponentException();
                    }
                } else {
                    // SQL例外の場合以外はそのままスロー。
                    throw e;
                }
            } finally {
                // メール送信登録処理に引き渡すリクエスト情報をティアダウン
                tearDownReqest(req, j);
            }

        }
    }


    /**
     * <p>[概 要] メール送信登録処理のリクエスト情報を登録用に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param req メール送信登録リクエスト情報
     * @param j 送信情報の何件目かを保持
     * @param mailAddress 送信メールアドレス
     * @param mSendCnt チェックされているメールアドレスの何件目かを保持
     */
    private void setUpReqest(MailReqBO req, int j, String mailAddress, int mSendCnt) {
        MailSendInformation info = req.getMailSendInfo()[j];

        long taiouId;
        long keihouId;
        // 送信情報がＮＵＬＬでないかを判定する（NULLはありえない）。
        if (info != null) {
            taiouId = info.getTaiouId();
            keihouId = info.getKeihouId();
        } else {
            taiouId = NullValueConstants.LONG_NULL;
            keihouId = NullValueConstants.LONG_NULL;
        }

        // 対応基本ＩＤ
        req.setTaiouId(taiouId);
        // 警報ＩＤ
        req.setKeihoId(keihouId);
        // 送信メールアドレス
        req.setSendMailAddress(mailAddress);
        // 情報・配信履歴ＩＤ（論理ＮＵＬＬ値で初期化）
        req.setRenHaisnSId(NullValueConstants.LONG_NULL);

        // 最初の送信処理か否かを判断（送信情報の1件目でメール送信処理は実行する。）
        req.setFirstSendFlg(j == 0);
        // 最初の登録処理か否かを判断（メールアドレスの1件目で対応基本登録処理は実行する。）
        req.setFirstInsertFlg(mSendCnt == 0);

    }

    /**
     * <p>[概 要] メール送信登録処理のリクエスト情報を登録後に再設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param req メール送信登録リクエスト情報
     * @param j 送信情報の何件目かを保持
     */
    private void tearDownReqest(MailReqBO req, int j) {
        MailSendInformation info = req.getMailSendInfo()[j];

        if (MHH.isDebug()
                && req.getTaiouId() != info.getTaiouId()) {
            MHH.debug("## メール送信履歴登録処理にて対応履歴が発行、或いは削除されました。"
                    + "（実施前：" + info.getTaiouId() + "、実施後：" + req.getTaiouId() + "）");
        }

        // 対応基本が再発行・削除されている可能性があるので送信情報に再設定する。
        info.setTaiouId(req.getTaiouId());
    }
}

/*
 * $Log: MailBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
