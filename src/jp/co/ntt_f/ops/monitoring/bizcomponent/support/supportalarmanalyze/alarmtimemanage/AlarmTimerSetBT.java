package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.alarmtimemanage;

import java.sql.SQLException;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmTimerManageBO;
import jp.co.ntt_f.ops.message.eis.node.SComAlarmTimerManageEisBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLogUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラームタイマ管理機能のトランザクションクラスです。</p>
 * <p>[詳 細] アラームタイマ(Javaタイマー)を設定するクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2017/06/20 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 二田 貴志
 * @author 2017/06/20 陳 ろ III-V1-5-1 変更。
 */
public final class AlarmTimerSetBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmTimerSetBT.java,v 1.3 2017/06/20 08:32:25 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラームタイマ管理機能";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmTimerSetBT.class);

    /**
     * データベース異常ログのメッセージID です。
     */
    private static final String DB_ERROR = "LZ00101";

    /**
     * 開始ログのメッセージID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージID です。
     */
    private static final String END = "LZ00107";

    /**
     * 結果か０です。
     */
    private static final String ZERO = "0";

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "AlarmTimerSetBT";
    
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
     */
    public AlarmTimerSetBT() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmTimerSetBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/20 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        DBConnection conn = null;

        try {
            // III-V1-5-1 削除開始
            ////データベース接続を取得
            //conn = dscProxy.getPrimaryDBConnection();
            //if (conn == null) {
                //writeFatalLog();
                //throw new EscapeBusinessComponentException();
            //}
            // III-V1-5-1 削除終了

            // 電文からリクエストを取得
            Object reqObj = null;

            SComAlarmTimerManageEisBO eisbo = null;
            SComAlarmTimerManageBO reqBO = null;
            
            reqObj = context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
            if (reqObj instanceof SComAlarmTimerManageEisBO) {            

                if (MHH.isDebug()) {
                    MHH.debug(this.getClass().getName() + ".EIS電文の取得");
                }

                eisbo = (SComAlarmTimerManageEisBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
                reqBO = new SComAlarmTimerManageBO();
                
                reqBO.setUserId(eisbo.getEisUserId().getValue());
                reqBO.setOpcSbtCd(eisbo.getOpcSbtCd().getValue());
                
                reqBO.setAlmsId(eisbo.getAlmsId().getValue());
                reqBO.setOrikaeFlg(eisbo.getOrikaeFlg().getValue());
                reqBO.setTaiouId(eisbo.getTaiouId().getValue());
                reqBO.setTaskId(eisbo.getTaskId().getValue());
                reqBO.setTuchiIntval(eisbo.getTuchiIntval().getValue());
                reqBO.setTuchiMtm(new Date(eisbo.getTuchiMtm().getValue()));
                // III-V1-5-1 追加開始
                // データベース接続を取得
                conn = dscProxy.getDBConnection(reqBO.getOpcSbtCd());
                if (conn == null) {
                    writeFatalLog();
                    throw new EscapeBusinessComponentException();
                }
                // III-V1-5-1 追加終了

            } else if (reqObj instanceof SComAlarmTimerManageBO) {                

                if (MHH.isDebug()) {
                    MHH.debug(this.getClass().getName() + ".CS電文の取得");
                }

                reqBO = (SComAlarmTimerManageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
                // III-V1-5-1 追加開始
                // データベース接続を取得
                conn = dscProxy.getDBConnection(reqBO.getOpcSbtCd());
                if (conn == null) {
                    writeFatalLog();
                    throw new EscapeBusinessComponentException();
                }
                // III-V1-5-1 追加終了

            } else {               
                
                if (MHH.isDebug()) {
                    MHH.debug(this.getClass().getName() + ".電文の取得失敗");
                }
                
            }

            // 引数に値を設定
            context.put(DB_CONNECTION_KEY, conn);               // データベースコネクション
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO); // リクエスト電文

            // ビジネスコンポーネントの呼出
            AlarmTimerSetBC alarmTimerSetBC = new AlarmTimerSetBC(context);
            alarmTimerSetBC.action();

            conn.commit();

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
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw escEx;

        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(closeEx);
                }
            }
            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);            
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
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
 * $Log: AlarmTimerSetBT.java,v $
 * Revision 1.3  2017/06/20 08:32:25  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
