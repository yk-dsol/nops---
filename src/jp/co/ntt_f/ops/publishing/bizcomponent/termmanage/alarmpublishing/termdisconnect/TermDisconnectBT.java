package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termdisconnect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
// CWK2-0135SP 削除開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
//import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;
// CWK2-0135SP 削除終了
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
// CWK2-0135SP 削除行
//import jp.co.ntt_f.ops.publishing.util.db.ManyMaskHistoryEntryUtil;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalLockBC;
// 故障管理ID：0001193 追加行
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalNoWaitLockBC;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingdisconnect.PublishingDisconnectBO;

/**
 * <p>[概 要] 端末切断機能のトランザクションクラスです。</p>
 * <p>[詳 細] 特にありません</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0063PT 対応。
 *            2006/04/21 CWK2-0135SP 対応。
 *            2010/07/15 故障管理ID：0001193 対応
 *            2017/06/07 III-V1-5-1 変更
 *            2017/09/22 CWIII-0051SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/21 西田 淳 CWK2-0135SP 性能改善
 * @author 2010/07/15 方  頴慧 故障管理ID：0001193 修正
 * @author 2017/06/07 田頭 翼 III-V1-5-1 変更
 * @author 2017/09/22 田頭 翼 CWIII-0051SI 修正
 * @see AbstractPublishingBT
 */
public final class TermDisconnectBT extends AbstractPublishingBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermDisconnectBT.java,v 1.7 2017/06/26 00:11:45 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.TERMINAL_DISCNCT;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TermDisconnectBT.class);

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TermDisconnectBT(BusinessComponentContext context) {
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
     * <p>[概 要] 端末切断機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        DBConnection conn = null;
        // III-V1-5-1 追加開始
        DBConnection eastConn = null;
        DBConnection westConn = null;
        // III-V1-5-1 追加終了

        AbstractCsMessage reqMessage
                = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            // III-V1-5-1 修正開始
            // conn = dscProxy.getPrimaryDBConnection();
            // if (conn == null) {
            // 端末IDを取得
            String strTermID = reqMessage.getTermId();
            // 端末配信機能を取得
            AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
            int opcSbtCd = publisherManager.getOpcSbtCd(strTermID);
            if (opcSbtCd == OpsSbtCdConstants.OTHERS) {
                // 全国端末の東側のコネクション取得
                conn = dscProxy.getPrimaryDBConnection();
            } else if (opcSbtCd == OpsSbtCdConstants.EAST) {
                // 東側端末のコネクション取得
                conn = dscProxy.getPrimaryDBConnection();
            } else {
                // 西側端末のコネクション取得
                conn = dscProxy.getSecondaryDBConnection();
            }
            eastConn = dscProxy.getPrimaryDBConnection();
            westConn = dscProxy.getSecondaryDBConnection();

            if (conn == null || eastConn == null || westConn == null ) {
            // III-V1-5-1 修正終了

                writeFatalLog(reqMessage);

                // エラー電文を作成
                PublishingDisconnectBO errorResMessage
                        = new PublishingDisconnectBO(reqMessage);
                errorResMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                errorResMessage.setDialogMessage(
                        MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                errorResMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, errorResMessage);

                throw new EscapeBusinessComponentException();
            }

            context.put(DB_CONNECTION_KEY, conn);
            // III-V1-5-1 追加開始
            context.put(EAST_DB_CONNECTION_KEY, eastConn);
            context.put(WEST_DB_CONNECTION_KEY, westConn);
            // III-V1-5-1 追加終了
            // CWIII-0051SI 追加行
            context.put(OPC_SBT_CD_KEY, new Integer(opcSbtCd));
            // 故障管理ID：0001193 修正開始
            // 監視・統制措置者端末の場合は、端末管理をロック
            //if (reqMessage.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
            //        || reqMessage.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            //    TerminalLockBC lockBC = new TerminalLockBC(context);
            //    lockBC.action();
            //}
            // 監視・統制措置者端末の場合は、端末管理をロック
            if (reqMessage.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || reqMessage.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                TerminalLockBC lockBC = new TerminalLockBC(context);
                lockBC.action();
            } else {
                // 検索パラメータを設定
                TerminalBO param = new TerminalBO();

                param.setTermId(reqMessage.getTermId());
                param.setTermSbt(reqMessage.getUserKbnCd());
                context.put(TerminalNoWaitLockBC.SELECT_PARAM, param);

                // 監視・統制措置端末以外の場合、端末管理をロック(NOWAIT)
                TerminalNoWaitLockBC lockBC  = new TerminalNoWaitLockBC(context);
                try {
                    lockBC.action();
                } catch (BusinessComponentException bcEx) {
                    if (isCauseSqlEx(bcEx)) {
                        if (MHH.isDebug()) {
                            MHH.debug("リソースビジー(ORA-0054)の為、端末切断処理終了する");
                        }
                        // 切断端末の電文送信異常フラグを「true」に設定する
                        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
                        publishManager.putMsgSendTrblFlg(reqMessage.getTermId(), true);
                        // rollbackする
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        // 当処理終了する。
                        return;
                    }
                }
            }
            // 故障管理ID：0001193 修正終了
            TermDisconnectBC bc = new TermDisconnectBC(context);
            bc.action();

            conn.commit();
            // III-V1-5-1 追加開始
            eastConn.commit();
            westConn.commit();
            // III-V1-5-1 追加終了
// CWK2-0135SP 削除開始
//            conn.close();
//            conn = null;
//
//            Object chatInfoDisconnectObj = context.get(TermDisconnectBC.CANCEL_CHATTERING_INFO_DISCONNECT);
//            if (chatInfoDisconnectObj != null) {
//                if (MHH.isDebug()) {
//                    MHH.debug("多発警報設定解除情報 = " + ((ManyMaskInfoListBO)chatInfoDisconnectObj).toString());
//                }
//                // 多発警報設定の解除情報を対応履歴に登録
//                ManyMaskHistoryEntryUtil.addManyMaskHistory((ManyMaskInfoListBO)chatInfoDisconnectObj);
//            }
//
//            Object chatInfoRemakeObj = context.get(RemakeKtermKoAreaBC.CANCEL_CHATTERING_INFO_REMAKE);
//            if (chatInfoRemakeObj != null) {
//                if (MHH.isDebug()) {
//                    MHH.debug("多発警報設定解除情報 = " + ((ManyMaskInfoListBO)chatInfoRemakeObj).toString());
//                }
//                // 多発警報設定の解除情報を対応履歴に登録
//                ManyMaskHistoryEntryUtil.addManyMaskHistory((ManyMaskInfoListBO)chatInfoRemakeObj);
//            }
// CWK2-0135SP 削除終了
        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // III-V1-5-1 追加開始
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
            // III-V1-5-1 追加終了
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);

        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // III-V1-5-1 追加開始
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
            // III-V1-5-1 追加終了
            throw bcEx;

        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // III-V1-5-1 追加開始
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
            // III-V1-5-1 追加終了
            throw escEx;

        } finally {
            if (conn != null) {
                try {
                    // III-V1-5-1 削除行
                    // closeDblinkCursor(context);
                    conn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(reqMessage, closeEx);
                }
            }
            // III-V1-5-1 追加終了
            if (eastConn != null) {
                try {
                    eastConn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(reqMessage, closeEx);
                }
            }
            if (westConn != null) {
                try {
                    westConn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(reqMessage, closeEx);
                }
            }
            // III-V1-5-1 追加終了
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 例外の原因がSQLExceptionでかつ、データベース障害(リソース・ビジー)かどうかを返します。</p>
     * <p>[詳 細] 例外の原因がデータベース障害(リソース・ビジー)かどうかを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2010/07/15 故障管理ID:0001193 新規。</p>
     * @param e 調査する例外
     * @return 例外の原因がデータベース障害(リソース・ビジー)なら true、そうでなければ false
     */
    public static boolean isCauseSqlEx(Exception e) {

        Throwable cause = e;
        SQLException se = null;

        while (cause != null) {
            if (cause instanceof SQLException) {
                // Exceptionの種類がSQLExceptionの場合
                se = (SQLException)cause;

                if (isDbLockSQLException(se)) {
                    // データベース障害(リソース・ビジー)の場合
                    return true;
                }

                se = se.getNextException();

                while (se != null) {
                    if (isDbLockSQLException(se)) {
                        return true;
                    }

                    se = se.getNextException();
                }
            }

            cause = cause.getCause();
        }

        return false;

    }

    /**
     * <p>[概 要] SQLException がデータベース障害(リソース・ビジー)ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2010/07/15 故障管理ID:0001193 新規。</p>
     * @param e 調査する SQLException
     * @return SQLException がデータベース障害(リソース・ビジー)かどうか
     */
    private static boolean isDbLockSQLException(SQLException e) {

        return e.getErrorCode() == OracleErrCdConstants.ORA_00054;

    }

    /**
     * <p>[概 要] 接続異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     */
    private void writeFatalLog(AbstractCsMessage reqMessage) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqMessage.getPersonalUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);

        logHelper.writeLog();
    }

    /**
     * <p>[概 要] コネクション切断異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(AbstractCsMessage reqMessage, Exception e) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqMessage.getPersonalUserId());
        logHelper.setMessageId(RELEASE_ERROR);

        logHelper.writeLog();
    }
}

/*
 * $Log: TermDisconnectBT.java,v $
 * Revision 1.7  2017/06/26 00:11:45  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xls No62の対応
 *
 */
