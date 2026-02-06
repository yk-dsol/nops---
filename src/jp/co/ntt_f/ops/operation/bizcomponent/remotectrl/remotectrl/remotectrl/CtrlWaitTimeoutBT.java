package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0113FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0113FC2 追加終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.MessageSendBC;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.MessageSendBO;

/**
 * <p>[概 要] 制御待ちタイムアウト処理ビジネストランザクションです。</p>
 * <p>[詳 細] 制御待ちタイムアウト処理ビジネスコンポーネントを起動します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/26 CWK2-0083 SP 対応により追加。
 *            2006/09/12 CWK2-0113 FC2 対応。
 *            2006/10/03 CWK2-0148 FC2 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史 初版
 * @author 2006/09/12 内海 淳 CWK2-0113 FC2 対応
 * @author 2006/10/03 野崎 啓史 CWK2-0148 FC2 故障対応
 */
public class CtrlWaitTimeoutBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlWaitTimeoutBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "制御待ちタイムアウト処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 通信異常発生時のメッセージ ID です。
     */
    public static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CtrlWaitTimeoutBT";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CtrlWaitTimeoutBT() {
        this(null);

    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CtrlWaitTimeoutBT(BusinessComponentContext context) {
        super(context);

    }


    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] ビジネスコンポーネントを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 遠隔制御機能要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔制御機能要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        /*
         * コンテキストからタイムアウト電文を取得し、さらにタイムアウト電文から
         * 東西 OPC 識別コードを取得します。
         */
        ITimeoutMessage message = (ITimeoutMessage) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        int opcSbtCd = message.getOpcSbtCd();
        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        try {
            conn = dsc.getDBConnection(opcSbtCd);
            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(message.getUserId());
                logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);

            IBusinessComponent bc = new CtrlWaitTimeoutBC(context);
            bc.action();

            conn.commit();

            MessageSendBO bo = (MessageSendBO) context.get(MessageSendBO.PARAM_KEY);
            if (bo != null) {
                // CWK2-0148FC2 追加開始
                if (bo.getIpAddress() == null) {
                    deleteSeigyoReq(context);
                    conn.commit();
                } else {
                // CWK2-0148FC2 追加終了
                try {
                    IBusinessComponent sendBc = new MessageSendBC(context);
                    sendBc.action();
                    context.put(MessageSendBO.PARAM_KEY, null);
                } catch (EscapeBusinessComponentException e) {
                    writeLog(ERR_COMMUNICATION, bo, e);
                    deleteSeigyoReq(context);
                    conn.commit();
                    throw new EscapeBusinessComponentException();
                }
                // CWK2-0148FC2 追加行
                }
            }
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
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
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
       }
    }

    /**
     * <p>[概 要] 制御依頼レコードを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException SQL実行時の例外
     */
    private void deleteSeigyoReq(BusinessComponentContext context)
            throws SQLException {

        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        CtrlWaitTimeoutBO timeoutBo = (CtrlWaitTimeoutBO) context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        long seigyoGid = timeoutBo.getSeigyoGid();

        // 制御依頼レコードを削除する
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);
        where.longColumn("A_SEIGYO_GID").equal(seigyoGid);
        SimpleSQLExecuter.delete(conn, "E_SEIGYO_REQ", where, hint);
    }

    //CWK2-0113FC2 削除開始
    ///**
    // * <p>[概 要] 異常ログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param context 共有オブジェクト格納オブジェクト
    // */
    //private void writeFatalLog(BusinessComponentContext context) {
    //    AbstractNodeMessage req = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
    //    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setUserId(req.getUserId());
    //    logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
    //    logHelper.writeLog();
    //}
    //CWK2-0113FC2 削除終了

    /**
     * <p>[概 要] 業務サーバ～通信サーバ間通信異常用ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 通信サーバ送信用電文
     * @param messageId メッセージＩＤ
     * @param e 発生した例外
     */
    private void writeLog(String messageId, MessageSendBO bo, EscapeBusinessComponentException e) {
        // ログハンドラー
        //CWK2-0113FC2 修正開始
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        ErrorLogHelper logHelper = new ErrorLogHelper();
        //CWK2-0113FC2 修正終了
        logHelper.setExecutorName(bo.getFunctionName());
        logHelper.setUserId(bo.getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(new String[] {"業務サーバ～通信サーバ"});
        logHelper.setException(e);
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
        AbstractNodeMessage req =
            (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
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
 * $Log: CtrlWaitTimeoutBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
