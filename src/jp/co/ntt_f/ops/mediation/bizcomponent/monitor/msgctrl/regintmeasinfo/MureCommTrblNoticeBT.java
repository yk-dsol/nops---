package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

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
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup.AirconTemptSetupValMURECommTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest.AutoRemoteTestMureCommTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest.AutoRemoteTestMureCommTrblRecovBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect.CheckInfoCollectMureCommTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect.CheckInfoSendBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo.FixtimeMeasInfoCommTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo.FixtimeMeasInfoCommTrblRecovBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget.OpeStatInfoGetMureCommTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.relayctrl.RelayCtrlMURECommTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest.RemoteTestMureCommTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.serialctrl.SerialCtrlMURECommTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.systemalarmtest.SystemAlarmTestMureCommTrblBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.node.CheckInfoExtrEndBO;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.TestCheckInfoGetCompBO;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＭＵＲＥ通信異常処理ビジネストランザクションです。</p>
 * <p>[詳 細] ＭＵＲＥ通信異常処理ビジネスコンポーネントを起動します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
public final class MureCommTrblNoticeBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureCommTrblNoticeBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＵＲＥ通信異常処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 定間隔計測情報機能リトライポイントです。
     */
    private static final int REG_INT_MEAS_POINT = 0;

    /**
     * 定時計測情報機能リトライポイントです。
     */
    private static final int FIX_TIME_MEAS_POINT = 1;

    /**
     * 運転状態情報機能リトライポイントです。
     */
    private static final int OPE_STAT_POINT = 2;

    /**
     * 診断情報収集機能リトライポイントです。
     */
    private static final int CHECK_INFO_POINT = 3;


    /**
     * 遠隔試験機能リトライポイントです。
     */
    private static final int REMOTE_TEST_POINT = 4;

    /**
     * 自動遠隔試験機能リトライポイントです。
     */
    private static final int AUTO_REMOTE_POINT = 5;

    /**
     * システム警報試験機能リトライポイントです。
     */
    private static final int SYSTEM_ALARM_POINT = 6;

    /**
     * リレー制御機能リトライポイントです。
     */
    private static final int RELAY_CTRL_POINT = 7;

    /**
     * シリアル制御機能リトライポイントです。
     */
    private static final int SERIAL_CTRL_POINT = 8;

    /**
     * 空調温度設定機能リトライポイントです。
     */
    private static final int AIRCON_TEMPT_POINT = 9;

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MureCommTrblNoticeBT.class);

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureCommTrblNoticeBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public MureCommTrblNoticeBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] 発生・復旧フラグを基に各ＭＵＲＥ通信異常処理、
     *            ＭＵＲＥ通信回復処理ビジネスコンポーネントを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException ＭＵＲＥ通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                            EscapeBusinessComponentException {

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        AbstractNodeMessage req =
            (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {
            // 東西OPC識別CDからコネクションを取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd().getValue());
            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            if (MHH.isDebug()) {
                MHH.debug("ＭＵＲＥ通信異常処理 開始");
                MHH.debug("リトライポインタ [ " + retryPoint + " ]");
            }

            HeHuFlg heHuFlg = null;
            heHuFlg = ((MureCommTrblNoticeBO) req).getHeHuFlg();

            if (retryPoint == REG_INT_MEAS_POINT) {
                // 定間隔計測情報機能

                // 定間隔計測情報機能呼び出し
                callRegIntMeasInfo(context, heHuFlg);

                // コミット
                conn.commit();
                retryPoint++;   // リトライポイントを＋１
                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測情報機能呼び出し 終了");
                }
            }

            if (retryPoint == FIX_TIME_MEAS_POINT) {
                // 定時計測情報機能

                // 定時計測情報機能呼び出し
                callFixTimeMeasInfo(context, heHuFlg);

                // コミット
                conn.commit();
                retryPoint++;   // リトライポイントを＋１

                if (MHH.isDebug()) {
                    MHH.debug("定時計測情報機能呼び出し 終了");
                }
            }

            if (retryPoint == OPE_STAT_POINT) {
                // 運転状態情報取得機能

                // 運転状態情報取得機能呼び出し
                callOpeStatInfo(context, heHuFlg);

                // コミット
                conn.commit();
                retryPoint++;   // リトライポイントを＋１
                if (MHH.isDebug()) {
                    MHH.debug("運転状態情報取得機能呼び出し 終了");
                }

            }

            if (retryPoint == CHECK_INFO_POINT) {
                // 診断情報収集取得機能

                callCheckInfoCollect(context);

                // コミット
                conn.commit();

                if (context.get(CheckInfoExtrEndBO.MESSAGE_ID.toString()) != null
                  || context.get(TestCheckInfoGetCompBO.MESSAGE_ID.toString()) != null) {

                    // 診断情報送信処理を実行
                    IBusinessComponent sendBc = new CheckInfoSendBC(context);
                    sendBc.action();
                }
                conn.commit();

                retryPoint++;   // リトライポイントを＋１
                if (MHH.isDebug()) {
                    MHH.debug("診断情報収集ＭＵＲＥ通信異常処理呼び出し 終了");
                }

            }

            if (retryPoint == REMOTE_TEST_POINT) {
                // 遠隔試験機能

                callRemoteTest(context);

                // コミット
                conn.commit();
                retryPoint++;   // リトライポイントを＋１
                if (MHH.isDebug()) {
                    MHH.debug("遠隔試験ＭＵＲＥ通信異常処理呼び出し 終了");
                }

            }
            if (retryPoint == AUTO_REMOTE_POINT) {
                // 自動遠隔試験機能

                // 自動遠隔試験機能呼び出し
                callAutoRemoteTest(context, heHuFlg);

                // コミット
                conn.commit();
                retryPoint++;   // リトライポイントを＋１
                if (MHH.isDebug()) {
                    MHH.debug("自動遠隔試験機能呼び出し 終了");
                }

            }

            if (retryPoint == SYSTEM_ALARM_POINT) {
                // システム警報試験機能

                callSystemAlarmTest(context);
                // コミット
                conn.commit();
                retryPoint++;   // リトライポイントを＋１
                if (MHH.isDebug()) {
                    MHH.debug("システム警報試験ＭＵＲＥ通信異常処理呼び出し 終了");
                }


            }

            if (retryPoint == RELAY_CTRL_POINT) {
                // リレー制御機能

                callRelayCtrl(context);

                // コミット
                conn.commit();
                retryPoint++;   // リトライポイントを＋１

                // 業務サーバへ電文送信処理実行
                MessageSendBO msgBO = (MessageSendBO) context.get(MessageSendBO.PARAM_KEY);
                if (msgBO != null) {
                    if (MHH.isDebug()) {
                        MHH.debug("業務ＳＶへタイムアウト処理後電文を送信します");
                    }
                    IBusinessComponent sendBc = new MessageSendBC(context);
                    sendBc.action();
                    context.put(MessageSendBO.PARAM_KEY, null);
                }

                if (MHH.isDebug()) {
                    MHH.debug("リレー制御ＭＵＲＥ通信異常処理呼び出し 終了");
                }

            }

            if (retryPoint == SERIAL_CTRL_POINT) {
                // シリアル制御機能

                callSerialCtrl(context);

                // コミット
                conn.commit();
                retryPoint++;   // リトライポイントを＋１

                // 業務サーバへ電文送信処理実行
                MessageSendBO msgBO = (MessageSendBO) context.get(MessageSendBO.PARAM_KEY);
                if (msgBO != null) {
                    if (MHH.isDebug()) {
                        MHH.debug("業務ＳＶへタイムアウト処理後電文を送信します");
                    }
                    IBusinessComponent sendBc = new MessageSendBC(context);
                    sendBc.action();
                    context.put(MessageSendBO.PARAM_KEY, null);
                }

                if (MHH.isDebug()) {
                    MHH.debug("シリアル制御ＭＵＲＥ通信異常処理呼び出し 終了");
                }


            }

            if (retryPoint == AIRCON_TEMPT_POINT) {
                // 空調温度設定機能

                callAirconTemptSetup(context);
                // コミット
                conn.commit();

                // 業務サーバへ電文送信処理実行
                MessageSendBO msgBO = (MessageSendBO) context.get(MessageSendBO.PARAM_KEY);
                if (msgBO != null) {
                    if (MHH.isDebug()) {
                        MHH.debug("業務ＳＶへタイムアウト処理後電文を送信します");
                    }
                    IBusinessComponent sendBc = new MessageSendBC(context);
                    sendBc.action();
                    context.put(MessageSendBO.PARAM_KEY, null);
                }

                if (MHH.isDebug()) {
                    MHH.debug("空調温度設定ＭＵＲＥ通信異常処理呼び出し 終了");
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
     * <p>[概 要] 定間隔計測情報ＭＵＲＥ通信異常処理を呼び出します。</p>
     * <p>[詳 細] 発生・復旧フラグを基に定間隔計測情報ＭＵＲＥ通信異常処理、
     *             または定間隔計測情報ＭＵＲＥ通信異常回復処理を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param heHuFlg 発生・復旧フラグ
     * @throws BusinessComponentException 定間隔計測情報ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測情報ＭＵＲＥ通信異常処理に失敗した場合
     */
    private final void callRegIntMeasInfo(BusinessComponentContext context, HeHuFlg heHuFlg)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        if (heHuFlg.isGen()) {
            // 発生・復旧フラグが"発生"の場合

            if (MHH.isDebug()) {
                MHH.debug("定間隔計測情報ＭＵＲＥ通信異常処理呼び出し");
            }
            // 定間隔計測情報ＭＵＲＥ通信異常処理実行
            RegIntMeasInfoMureCommTrblBC trblBC = new RegIntMeasInfoMureCommTrblBC(context);
            trblBC.action();

        } else if (heHuFlg.isRest()) {
            // 発生・復旧フラグが"復旧"の場合

            if (MHH.isDebug()) {
                MHH.debug("定間隔計測情報ＭＵＲＥ通信異常回復処理呼び出し");
            }
            // 定間隔計測情報ＭＵＲＥ通信異常回復処理実行
            RegIntMeasInfoMureCommTrblRecovBC recovBC =
                                    new RegIntMeasInfoMureCommTrblRecovBC(context);
            recovBC.action();
        }

    }

    /**
     * <p>[概 要] 定時計測情報ＭＵＲＥ通信異常処理を呼び出します。</p>
     * <p>[詳 細] 発生・復旧フラグを基に定時計測情報ＭＵＲＥ通信異常処理、
     *             または定時計測情報ＭＵＲＥ通信異常回復処理を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param heHuFlg 発生・復旧フラグ
     * @throws BusinessComponentException 定時計測情報ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 定時計測情報ＭＵＲＥ通信異常処理に失敗した場合
     */
    private final void callFixTimeMeasInfo(BusinessComponentContext context, HeHuFlg heHuFlg)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        if (heHuFlg.isGen()) {
            // 発生・復旧フラグが"発生"の場合

            if (MHH.isDebug()) {
                MHH.debug("定時計測情報通信異常処理呼び出し");
            }
            // 定時計測情報通信異常処理実行
            FixtimeMeasInfoCommTrblBC trblBC = new FixtimeMeasInfoCommTrblBC(context);
            trblBC.action();

        } else if (heHuFlg.isRest()) {
            // 発生・復旧フラグが"復旧"の場合

            if (MHH.isDebug()) {
                MHH.debug("定時計測情報ＭＵＲＥ通信異常回復呼び出し");
            }
            // 定時計測情報ＭＵＲＥ通信異常回復処理実行
            FixtimeMeasInfoCommTrblRecovBC recovBC =
                                    new FixtimeMeasInfoCommTrblRecovBC(context);
            recovBC.action();

        }

    }

    /**
     * <p>[概 要] 運転状態情報ＭＵＲＥ通信異常処理を呼び出します。</p>
     * <p>[詳 細] 発生・復旧フラグを基に運転状態情報ＭＵＲＥ通信異常処理、
     *             または運転状態情報ＭＵＲＥ通信異常回復処理を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param heHuFlg 発生・復旧フラグ
     * @throws BusinessComponentException 運転状態情報ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 運転状態情報ＭＵＲＥ通信異常処理に失敗した場合
     */
    private final void callOpeStatInfo(BusinessComponentContext context, HeHuFlg heHuFlg)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        if (heHuFlg.isGen()) {
            // 発生・復旧フラグが"発生"の場合

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報ＭＵＲＥ通信異常処理呼び出し");
            }
            // 運転状態情報ＭＵＲＥ通信異常処理実行
            OpeStatInfoGetMureCommTrblBC trblBC = new OpeStatInfoGetMureCommTrblBC(context);
            trblBC.action();

        }

    }

    /**
     * <p>[概 要] 診断情報ＭＵＲＥ通信異常処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 診断情報ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 診断情報ＭＵＲＥ通信異常処理に失敗した場合
     */
    private final void callCheckInfoCollect(BusinessComponentContext context)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        // 診断情報収集ＭＵＲＥ通信異常処理実行
        CheckInfoCollectMureCommTrblBC trblBC = new CheckInfoCollectMureCommTrblBC(context);
        trblBC.action();

    }

    /**
     * <p>[概 要] 遠隔試験ＭＵＲＥ通信異常処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 遠隔試験ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔試験ＭＵＲＥ通信異常処理に失敗した場合
     */
    private final void callRemoteTest(BusinessComponentContext context)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        // 遠隔試験ＭＵＲＥ通信異常処理実行
        RemoteTestMureCommTrblBC trblBC = new RemoteTestMureCommTrblBC(context);
        trblBC.action();

    }

    /**
     * <p>[概 要] 自動遠隔試験ＭＵＲＥ通信異常処理を呼び出します。</p>
     * <p>[詳 細] 発生・復旧フラグを基に自動遠隔試験ＭＵＲＥ通信異常処理、
     *             または自動遠隔試験ＭＵＲＥ通信異常回復処理を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param heHuFlg 発生・復旧フラグ
     * @throws BusinessComponentException 自動遠隔試験ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験ＭＵＲＥ通信異常処理に失敗した場合
     */
    private final void callAutoRemoteTest(BusinessComponentContext context, HeHuFlg heHuFlg)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        if (heHuFlg.isGen()) {
            // 発生・復旧フラグが"発生"の場合

            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験ＭＵＲＥ通信異常処理呼び出し");
            }
            // 自動遠隔試験ＭＵＲＥ通信異常処理実行
            AutoRemoteTestMureCommTrblBC trblBC = new AutoRemoteTestMureCommTrblBC(context);
            trblBC.action();

        } else if (heHuFlg.isRest()) {
            // 発生・復旧フラグが"復旧"の場合

            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験ＭＵＲＥ通信異常回復処理呼び出し");
            }
            // 自動遠隔試験ＭＵＲＥ通信異常回復処理実行
            AutoRemoteTestMureCommTrblRecovBC recovBC =
                                    new AutoRemoteTestMureCommTrblRecovBC(context);
            recovBC.action();

        }

    }

    /**
     * <p>[概 要] システム警報試験ＭＵＲＥ通信異常処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException システム警報試験ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException システム警報試験ＭＵＲＥ通信異常処理に失敗した場合
     */
    private final void callSystemAlarmTest(BusinessComponentContext context)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        // システム警報試験ＭＵＲＥ通信異常処理実行
        SystemAlarmTestMureCommTrblBC trblBC = new SystemAlarmTestMureCommTrblBC(context);
        trblBC.action();

    }

    /**
     * <p>[概 要] リレー制御ＭＵＲＥ通信異常処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException リレー制御ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException リレー制御ＭＵＲＥ通信異常処理に失敗した場合
     */
    private final void callRelayCtrl(BusinessComponentContext context)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        // リレー制御ＭＵＲＥ通信異常処理実行
        RelayCtrlMURECommTrblBC trblBC = new RelayCtrlMURECommTrblBC(context);
        trblBC.action();
    }

    /**
     * <p>[概 要] シリアル制御ＭＵＲＥ通信異常処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException シリアル制御ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException シリアル制御ＭＵＲＥ通信異常処理に失敗した場合
     */
    private final void callSerialCtrl(BusinessComponentContext context)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        // シリアル制御ＭＵＲＥ通信異常処理実行
        SerialCtrlMURECommTrblBC recovBC = new SerialCtrlMURECommTrblBC(context);
        recovBC.action();

    }

    /**
     * <p>[概 要] 空調温度設定ＭＵＲＥ通信異常処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 空調温度設定ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調温度設定ＭＵＲＥ通信異常処理に失敗した場合
     */
    private final void callAirconTemptSetup(BusinessComponentContext context)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        // 空調温度設定ＭＵＲＥ通信異常処理実行
        AirconTemptSetupValMURECommTrblBC trblBC = new AirconTemptSetupValMURECommTrblBC(context);

        trblBC.action();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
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
 * $Log: MureCommTrblNoticeBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
