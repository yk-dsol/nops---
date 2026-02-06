package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck;

import java.sql.SQLException;
import java.util.Timer;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalLockBC;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalNoWaitLockBC;
//CWK2-0056FC2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
//CWK2-0133SP 削除開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
//import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;
//CWK2-0133SP 削除終了
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
//CWK2-0133SP 削除行
//import jp.co.ntt_f.ops.publishing.util.db.ManyMaskHistoryEntryUtil;

/**
 * <p>[概 要] ヘルスチェック管理機能端末異常監視トランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0063PT 対応。<br>
 *            2006/04/21 CWK2-0133SP 対応。<br>
 *            2006/8/7   CWK2-0056FC2 対応。<br>
 *            2010/07/15 故障管理ID：0001193 対応<br>
 *            2017/06/13 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 笹本 雅也
 * @author 2006/4/21 西田 淳 CWK2-0133SP 性能改善
 * @author 2006/8/7  上間 祐芳 CWK2-0056FC2 メッセージ種別修正
 * @author 2010/07/15 方  頴慧 故障管理ID：0001193 修正
 * @author 2017/06/13 陳 ろ III-V1-5-1 変更。
 * @see AbstractPublishingBT
 */
public final class HealthCheckManagerTroubleBT extends AbstractPublishingBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckManagerTroubleBT.java,v 1.6 2017/06/23 07:02:26 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HealthCheckManagerTroubleBT.class);

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.HEALTHCHECK_MANAGER;
    // 故障管理ID：0001193 追加開始
    /**
     * 端末管理IDコンテキスト格納用定義です。
     */
    private static final String CURRENT_TIMER = "CURRENT_TIMER";
    // 故障管理ID：0001193 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HealthCheckManagerTroubleBT() {
        super(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public HealthCheckManagerTroubleBT(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] ヘルスチェック管理機能端末異常監視コンポーネントを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/13 III-V1-5-1 変更。</p>
     * @param  context 共有オブジェクト格納オブジェクト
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
        
        try {
            // III-V1-5-1 追加開始
            // 端末管理IDを取得
            String termId = (String)(context.get(HealthCheckManagerTroubleBC.CONTEXT_TERMID));
            AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
            // 東西OPC識別CDを取得
            int opcSbtCd = publishManager.getOpcSbtCd(termId);
            if (opcSbtCd == NullValueConstants.INT_NULL) {
                if (MHH.isDebug()) {
                    MHH.debug("ヘルスチェック管理機能端末異常監視トランザクション実行時、東西OPC識別CDを取得失敗");
                }
                throw new EscapeBusinessComponentException();
            }
            eastConn = dscProxy.getPrimaryDBConnection();
            westConn = dscProxy.getSecondaryDBConnection();
            if (opcSbtCd == OpsSbtCdConstants.WEST) {
                // 西側端末のコネクション取得
                conn = westConn;
            } else {
                // 東側端末のコネクション取得
                conn = eastConn;
            }
            // III-V1-5-1 追加終了
            // III-V1-5-1 削除行
            //conn = dscProxy.getPrimaryDBConnection();
            
            // III-V1-5-1 変更行
            //if (conn == null) {
            if (conn == null || eastConn == null || westConn == null) {
                writeFatalLog();
                return;
            }

            context.put(DB_CONNECTION_KEY, conn);
            // III-V1-5-1 追加開始
            context.put(EAST_DB_CONNECTION_KEY, eastConn);
            context.put(WEST_DB_CONNECTION_KEY, westConn);
            context.put(OPC_SBT_CD_KEY, new Integer(opcSbtCd));
            // III-V1-5-1 追加終了

            // ユーザ区分ＣＤを取得する
            // III-V1-5-1 削除開始
            //String termId = (String)(context.get(HealthCheckManagerTroubleBC.CONTEXT_TERMID));
            //AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
            // III-V1-5-1 削除終了
            int userKbnCd = publishManager.getUserkbnCd(termId);
            //CWK2-0056FC2 追加開始
            if (userKbnCd == NullValueConstants.INT_NULL) {
                if (MHH.isDebug()) {
                    MHH.debug("ヘルスチェック管理機能端末異常監視トランザクション実行時、ユーザ区分CD取得失敗");
                }
                throw new EscapeBusinessComponentException();
            }
            //CWK2-0056FC2 追加終了
            // 故障管理ID：0001193 修正開始
            //if (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
            //        || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            //    TerminalLockBC lockBC = new TerminalLockBC(context);
            //    lockBC.action();
            //}
            // 監視・統制措置者端末の場合は、端末管理をロック
            if (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                TerminalLockBC lockBC = new TerminalLockBC(context);
                lockBC.action();
            } else {
                // 検索パラメータを設定
                TerminalBO param = new TerminalBO();

                param.setTermId(termId);
                param.setTermSbt(userKbnCd);
                context.put(TerminalNoWaitLockBC.SELECT_PARAM, param);

                // 監視・統制措置端末以外の場合、端末管理をロック(NOWAIT)
                TerminalNoWaitLockBC lockBC  = new TerminalNoWaitLockBC(context);
                try {
                    lockBC.action();
                } catch (BusinessComponentException bcEx) {
                    if (isCauseSqlEx(bcEx)) {
                        if (MHH.isDebug()) {
                            MHH.debug("リソースビジー(ORA-0054)の為、端末異常監視タイマ再設定する");
                        }
                        // 端末異常監視タイマが判断と再設定する(実行中タイマと設定済みタイマが一致するか判断)
                        HealthCheckManager healthCheckManager = HealthCheckManager.getInstance();
                        Timer timer = (Timer)(context.get(CURRENT_TIMER));
                        healthCheckManager.startNoWaitTroubleCheck(termId, timer);
                        // III-V1-5-1 変更開始
                        // rollbackする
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
                        // 当処理を終了する。
                        return;
                    }
                }
            }
            // 故障管理ID：0001193 修正終了
            HealthCheckManagerTroubleBC bc = new HealthCheckManagerTroubleBC(context);
            bc.action();

            conn.commit();
            // III-V1-5-1 追加開始
            eastConn.commit();
            westConn.commit();
            // III-V1-5-1 追加終了

// CWK2-0133SP 削除開始
//            conn.close();
//            conn = null;
//
//            Object chatInfoHealthObj
//                    = context.get(HealthCheckManagerTroubleBC.CANCEL_CHATTERING_INFO_HEALTH_CHECK_TROUBLE);
//            if (chatInfoHealthObj != null) {
//                if (MHH.isDebug()) {
//                    MHH.debug("多発警報設定解除情報 = " + ((ManyMaskInfoListBO)chatInfoHealthObj).toString());
//                }
//                // 多発警報設定の解除情報を対応履歴に登録
//                ManyMaskHistoryEntryUtil.addManyMaskHistory((ManyMaskInfoListBO)chatInfoHealthObj);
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
// CWK2-0133SP 削除終了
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
                    conn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(closeEx);
                }
            }
            // III-V1-5-1 追加開始
            if (eastConn != null) {
                try {
                    eastConn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(closeEx);
                }
            }
            if (westConn != null) {
                try {
                    westConn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(closeEx);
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
     * <p>[概 要] システム異常ログを出力します。</p>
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
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(RELEASE_ERROR);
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
 * $Log: HealthCheckManagerTroubleBT.java,v $
 * Revision 1.6  2017/06/23 07:02:26  chin
 * III-V1-5-1 変更 CDレビュー反映（DBLink復元によるDBコネクション修正）
 *
 */