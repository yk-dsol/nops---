
package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.operation.common.constants.AlarmMaskResultConstants;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReplyBO;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 業務サーバーのトランザクションコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class AlarmMaskBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskBT.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskBT.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "警報マスク管理機能";

    /**
     * コミット済みフラグ
     */
    private boolean blnCommitted = false;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmMaskBT(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug("[AMBT_Start] " + this.getClass().getName());
        }

        //BOの作成
        AlarmMaskSetupReqBO reqMsg = (AlarmMaskSetupReqBO)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        // DB障害によるリトライ時の場合
        if (dbProblemRetryFlg) {
            // リトライの場合、警報マスク設定応答電文の設定を初期化する
            setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.NORMAL);
            // リトライ不可の場合
            if (blnCommitted) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(reqMsg.getUserId());
                logHelper.setMessageId("LA00014");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(reqMsg.getUserId());
            logHelper.setMessageId("LA00013");
            logHelper.writeLog();
        }

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        try {

            // データベース接続を取得します。
            conn = dscProxy.getPrimaryDBConnection();

            // データベース接続の取得に失敗することはまずありえないのですが
            // 念のため、取得できたかどうかをチェックします。
            if (conn == null) {
                //警報マスク設定応答電文の設定
                setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.DBERR);
                //ログの設定
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setUserId(reqMsg.getUserId());
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            context.put(DB_CONNECTION_KEY, conn);

            //BC実行
            //チェック処理
            IBusinessComponent cbc = new ManageSttnChkBC(context);
            cbc.action();

            conn.close();
            conn = null;
            // データベース接続を取得します。
            conn = dscProxy.getDBConnection(Integer.valueOf(reqMsg.getOpcSbtCd().trim()).intValue());

            // データベース接続の取得に失敗することはまずありえないのですが
            // 念のため、取得できたかどうかをチェックします。
            if (conn == null) {
                //警報マスク設定応答電文の設定
                setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.DBERR);
                //ログの設定
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setUserId(reqMsg.getUserId());
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);

            //BC実行
            //警報マスク設定編集処理
            IBusinessComponent sbc = new AlarmMaskSetupBC(context);
            sbc.action();
            //警報マスク管理編集処理
            IBusinessComponent abc = new AlarmMaskManageBC(context);
            abc.action();
            //コミット
            conn.commit();

            // コミット済みフラグを設定
            blnCommitted = true;

            //監視ＳＶ送信処理
            IBusinessComponent mbc = new MonitoringSVSendBC(context);
            mbc.action();

            // イベント履歴設定処理
            IBusinessComponent ehs = new EventHistorySetupBC(context);
            ehs.action();

        } catch (IllegalStateException bcEx) {
            //警報マスク設定応答電文の設定
            setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.DBERR);
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(bcEx.getMessage(), bcEx);
        } catch (SQLException sqlEx) {
            //警報マスク設定応答電文の設定
            setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.DBERR);
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            // コミット前の場合エラーを返す
            if (!blnCommitted) {
                //警報マスク設定応答電文の設定
                setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.DBERR);
            }
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    //警報マスク設定応答電文の設定
                    setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.DBERR);
                    // ログの設定
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setUserId(reqMsg.getUserId());
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("[AMBT_End]   " + this.getClass().getName());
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
     * <p>[概 要] 警報マスク設定応答電文の設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param errNo エラー番号
     */
    private void setAlarmMaskSetupReplyBO(BusinessComponentContext context, String errNo) {

        //警報マスク設定応答電文の設定
        AlarmMaskSetupReplyBO res
            = (AlarmMaskSetupReplyBO)context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
        // 処理結果
        res.setProcResult(errNo);
    }
}

/*
 * $Log: AlarmMaskBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

