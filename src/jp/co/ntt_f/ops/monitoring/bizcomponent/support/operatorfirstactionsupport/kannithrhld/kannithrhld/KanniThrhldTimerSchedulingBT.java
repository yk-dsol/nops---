package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// III-V1-5-1 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
// III-V1-5-1 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.AbstractOperatorFirstActionBT;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易しきい値逸脱チェックタイマ登録のビジネストランザクションです。</p>
 * <p>[詳 細] 簡易しきい値逸脱チェックタイマを起動するビジネストランザクションを実装します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規<br>
 *            2017/06/21 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 2007/12/18 米谷 幸城 初版
 * @author 2017/06/21 陳 ろ III-V1-5-1 変更
 */
public final class KanniThrhldTimerSchedulingBT extends AbstractOperatorFirstActionBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldTimerSchedulingBT.java,v 1.6 2017/06/28 01:29:39 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.KANNI_THRHLD_TIMER_SCHEDULING_NM;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(KanniThrhldTimerSchedulingBT.class);

    /**
     * 簡易しきい値チェックタイマの起動に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    protected static final String TIMER_START_ERROR = "LM01002";

    // III-V1-5-1 追加開始
    /**
     * 東のコミット済みフラグ
     */
    private boolean eBlnCommitted = false;

    /**
     * 西のコミット済みフラグ
     */
    private boolean wBlnCommitted = false;
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KanniThrhldTimerSchedulingBT() {
        super(null);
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
     * <p>[履 歴] 2017/06/21 III-V1-5-1 変更。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("▼" + FUNCTION_NAME + " 開始▼");
        }

        // III-V1-5-1 追加開始
        // DB障害によるリトライ時の場合
        if (dbProblemRetryFlg) {
            // リトライ不可の場合
            if (eBlnCommitted && wBlnCommitted) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LA00014");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LA00013");
            logHelper.writeLog();
        }
        // III-V1-5-1 追加終了

        // 各種変数宣言
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        // III-V1-5-1 追加開始
        Integer opcSbtCd = null;
        IBusinessComponent bc = null;
        // III-V1-5-1 追加終了
        try {
            // III-V1-5-1 追加開始
            if(!eBlnCommitted) {
                if (MHH.isDebug()) {
                    MHH.debug("東の処理を実行します。");
                }
            // III-V1-5-1 追加終了
                // データベース接続機能から東のＤＢコネクションを取得し、
                // コンテキストに設定します。
                conn = dscProxy.getPrimaryDBConnection();
                if (conn == null) {
                    // データベース接続の取得に失敗した場合はログを出力します。
                    writeFatalErrorLog(CONNECTION_TIMEOUT_ERROR);
                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

                // データベース接続機能から東の東西OPC識別を取得し、
                // コンテキストに設定します。
                // III-V1-5-1 変更行
                //Integer opcSbtCd = new Integer(dscProxy.getPrimaryOpcSbtCd());
                opcSbtCd = new Integer(dscProxy.getPrimaryOpcSbtCd());
                context.put(IBusinessComponent.OPC_SBT_CD_KEY, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("　東西OPC識別：" + opcSbtCd);
                }

                // 東の簡易しきい値逸脱チェックタイマ登録BCを呼び出します。
                // III-V1-5-1 変更行
                //IBusinessComponent bc = new KanniThrhldTimerSchedulingBC(context);
                bc = new KanniThrhldTimerSchedulingBC(context);
                bc.action();

                // 処理が正常終了した場合、コミットします。
                conn.commit();
                // III-V1-5-1 追加開始
                // コミット済みフラグを設定
                eBlnCommitted = true;
                conn.close();
                conn = null;
            }

            if(!wBlnCommitted) {
                if (MHH.isDebug()) {
                    MHH.debug("西の処理を実行します。");
                }
                // データベース接続機能から西のＤＢコネクションを取得し、
                // コンテキストに設定します。
                conn = dscProxy.getSecondaryDBConnection();
                if (conn == null) {
                    // データベース接続の取得に失敗した場合はログを出力します。
                    writeFatalErrorLog(CONNECTION_TIMEOUT_ERROR);
                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

                // データベース接続機能から西の東西OPC識別を取得し、
                // コンテキストに設定します。
                opcSbtCd = new Integer(dscProxy.getSecondaryOpcSbtCd());
                context.put(IBusinessComponent.OPC_SBT_CD_KEY, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("　東西OPC識別：" + opcSbtCd);
                }

                // 西の簡易しきい値逸脱チェックタイマ登録BCを呼び出します。
                bc = new KanniThrhldTimerSchedulingBC(context);
                bc.action();

                // 処理が正常終了した場合、コミットします。
                conn.commit();
                // コミット済みフラグを設定
                wBlnCommitted = true;
                conn.close();
                conn = null;
            }
            // III-V1-5-1 追加終了
        } catch (SQLException ex) {

            // トランザクションをロールバックします。
            rollbackDBConnection(conn);

            // LM01002メッセージをエラーレベルで出力します。
            writeErrorLog(TIMER_START_ERROR);

            throw new BusinessComponentException(ex.getMessage(), ex);

        } catch (BusinessComponentException ex) {

            // トランザクションをロールバックします。
            rollbackDBConnection(conn);

            // LM01002メッセージをエラーレベルで出力します。
            writeErrorLog(TIMER_START_ERROR);

            throw ex;

        } catch (EscapeBusinessComponentException ex) {

            // トランザクションをロールバックします。
            rollbackDBConnection(conn);

            throw ex;

        } finally {
            // コネクションのクローズを行う。
            closeDBConnection(conn);
        }
    }
}

/*
 * $Log: KanniThrhldTimerSchedulingBT.java,v $
 * Revision 1.6  2017/06/28 01:29:39  chin
 * III-V1-5-1 変更 CDレビュー反映（debuglog追加）
 *
 */
