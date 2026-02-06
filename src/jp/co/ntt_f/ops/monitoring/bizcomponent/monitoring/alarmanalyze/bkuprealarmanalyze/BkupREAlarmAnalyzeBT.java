package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprealarmanalyze;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendStartPublishingBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易ＲＥ警報分析機能ビジネストランザクションです。</p>
 * <p>[詳 細] データベースコネクションを取得し、簡易ＲＥ警報分析機能を開始します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/5/29 CWK2-0154 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/05/29 鈴木 加奈 CWK2-0154 SP 機能改善
 */
public final class BkupREAlarmAnalyzeBT extends
        AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupREAlarmAnalyzeBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.BKUP_RE_ALARM_ANALYZE_NM;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BkupREAlarmAnalyzeBT.class);

    /**
     * コミット済みフラグです。
     */
    private boolean blnCommitted = false;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BkupREAlarmAnalyzeBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public BkupREAlarmAnalyzeBT(BusinessComponentContext context) {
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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力します。
        InformationLogHelper infoLogHelper = new InformationLogHelper();

        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId("LZ00106");
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

        //ＤＢ障害によるリトライの場合
        if (dbProblemRetryFlg) {

            //リトライ不可の場合
            if (blnCommitted) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                // CWK2-0154 SP 修正行
//                logHelper.setMessageId("LZ00114");
                logHelper.setMessageId("LA00014");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            // CWK2-0154 SP 修正行
//            logHelper.setMessageId("LZ00113");
            logHelper.setMessageId("LA00013");
            logHelper.writeLog();
        }

        //データソースコントローラ取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //ＤＢコネクション
        DBConnection conn = null;

        AbstractNodeMessage recvMsg =
            (AbstractNodeMessage)newContext.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {

            //コネクション取得
            conn = dscProxy.getDBConnection(recvMsg.getOpcSbtCd().getValue());

            //ＤＢ接続取得チェック
            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            //コネクションをコンテキストに設定
            newContext.put(DB_CONNECTION_KEY, conn);

            IBusinessComponent bca = new BkupREAlarmAnalyzeBC(newContext);
            bca.action();

            //コミット
            conn.commit();

            //コミット済みフラグを設定
            blnCommitted = true;

            //サーバ間通信機能（監視・対配信）電文送信開始処理実行
            IBusinessComponent bcb = new MsgSendStartPublishingBC(newContext);
            bcb.action();


        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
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
                    throw new EscapeBusinessComponentException();
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }

            // 終了ログを出力します。
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }
    }

}

/*
 * $Log: BkupREAlarmAnalyzeBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */