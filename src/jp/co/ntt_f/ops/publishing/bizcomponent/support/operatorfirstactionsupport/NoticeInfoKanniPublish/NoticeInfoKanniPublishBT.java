package jp.co.ntt_f.ops.publishing.bizcomponent.support.operatorfirstactionsupport.NoticeInfoKanniPublish;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム・簡易しきい値配信機能ビジネストランザクションです。</p>
 * <p>[詳 細] データベースコネクションを取得し、アラーム・簡易しきい値配信機能を開始します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/18 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/18 宮澤 宇寛 初版
 */
public final class NoticeInfoKanniPublishBT extends
        AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoKanniPublishBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム・簡易しきい値配信機能";

    /**
     * 通信異常時に表示するメッセージの値です。
     */
    private static final String MESSAGE_VALUE = "配信サーバ～端末";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "M0501";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoKanniPublishBT.class);

    /**
     * データベース異常ログのメッセージID です。
     */
    private static final String DB_ERROR = "LZ00101";

    /**
     * 通信異常ログのメッセージID です。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * システム異常ログのメッセージID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * 開始ログのメッセージID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージID です。
     */
    private static final String END = "LZ00107";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeInfoKanniPublishBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public NoticeInfoKanniPublishBT(BusinessComponentContext context) {
        super(context);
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
            MHH.debug("Start " + this.getClass().getName());
        }

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        // 子処理を実行していきます。
        IBusinessComponent bc = null;
        try {

            //コンテキストから配信要求電文を取得する。
            AbstractCsMessage reqBO = (AbstractCsMessage)newContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            //データベース接続機能から、電文の東西OPC識別に対応するＤＢコネクションを取得する。
            //ＤＢコネクションと東西ＯＰＣ識別をコンテキストに設定する。
            conn = dscProxy.getDBConnection(reqBO.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog();
                return;
            }

            newContext.put(DB_CONNECTION_KEY, conn);

            //取得した配信要求電文の電文ＩＤが”CM0001”(アラーム配信要求電文)の場合
            if (reqBO.getMessageId().equals(NoticeInfoPublishBO.MONITORING_MESSAGE_ID)) {

                //アラーム配信ＢＣ（Ｓ）を呼び出す
                bc = new NoticeInfoPublishBC(newContext);

                if (MHH.isDebug()) {
                    MHH.debug("NoticeInfoPublishBCを呼び出す");
                }

            //取得した配信要求電文の電文ＩＤが”CM0002”(簡易しきい値配信要求電文)の場合
            } else {
                //簡易しきい値配信ＢＣ（Ｓ）を呼び出す
                bc = new KanniPublishBC(newContext);

                if (MHH.isDebug()) {
                    MHH.debug("KanniPublishBCを呼び出す");
                }
            }
            //BCの実行
            bc.setBusinessComponentContext(newContext);
            bc.action();

            //本トランザクションをコミットする。
            conn.commit();

        //アラーム配信ＢＣ，簡易しきい値配信ＢＣが異常終了した場合
        } catch (BusinessComponentException bcEx) {


            if (conn != null) {

                //ERRORレベルのログの出力を行う。
                writeSystemErrorLog(bcEx);

                try {
                    //本トランザクションをロールバックする。
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;

        //通信異常の場合
        } catch (EscapeBusinessComponentException escEx) {

            //通信異常のログの出力を行う。
            writeConnectionWarningLog(escEx);

            if (conn != null) {
                try {
                    //本トランザクションをロールバックする。
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw escEx;

        //データベース異常の場合
        } catch (SQLException sqlEx) {

            //データベース異常のログの出力を行う。
            writeDataBaseWarningLog(sqlEx);

            if (conn != null) {
                try {
                    //本トランザクションをロールバックする。
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);

        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    throw new BusinessComponentException(closeEx.getMessage(), closeEx);
                }
            }
            // 終了ログを出力する。
            if (MHH.isDebug()) {
                MHH.debug("End " + this.getClass().getName());
            }
        }
    }

    /**
     * <p>[概 要] ERRORレベルのシステム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void writeFatalLog() {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] WARNINGレベルの通信異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeConnectionWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        String[] valuse = new String[1];
        valuse[0] = MESSAGE_VALUE;
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(CONNECTION_ERROR_LOG);
        logHelper.setMessageValues(valuse);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] WARNINGレベルのデータベース異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeDataBaseWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        String[] valuse = new String[1];
        valuse[0] = DB_ERROR;
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(DB_ERROR);
        logHelper.setMessageValues(valuse);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeSystemErrorLog(Exception e) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(SYSTEM_ERROR);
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
 * $Log: NoticeInfoKanniPublishBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */