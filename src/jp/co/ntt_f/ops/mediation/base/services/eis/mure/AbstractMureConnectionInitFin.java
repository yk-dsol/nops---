package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import java.util.TimerTask;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.IDisconnectCompletion;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IEisInboundConnection;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionInitiator;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.simple.ISimpleEisInboundConnection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//CWK2-0060FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.mediation.base.constants.MediationServerConstants;
import jp.co.ntt_f.ops.mediation.base.services.eis.measurement.MeasurementStationedPathManager;
import jp.co.ntt_f.ops.mediation.base.services.eis.monitoring.MonitoringStationedPathManager;
import jp.co.ntt_f.ops.mediation.base.services.timer.HchkReqTimer;
import jp.co.ntt_f.ops.mediation.base.services.timer.HchkReqTimerTask;
import jp.co.ntt_f.ops.mediation.base.services.timer.HighLoadMonitorParams;
import jp.co.ntt_f.ops.mediation.base.services.timer.HighLoadReleaseTimer;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.mureimreconnect.OPCJudgementBT;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.mureimreconnect.PathFlgGetBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.mureimreconnect.PathFlgGetBT;

//CWK2-0057FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] MURE/IMRE との着呼コネクションの初期処理、および終了処理の骨格実装です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>MURE/IMRE が通信サーバに接続された場合の初期処理と、通信サーバが MURE/IMRE
 *     との接続を切断する場合の終了処理の骨格実装です。</li>
 * <li>初期処理については、まずシステム基盤の初期処理を実行し、その後業務固有の
 *     初期処理を実行します。</li>
 * <li>終了処理については、まず業務固有の終了処理を実行し、その後システム基盤の
 *     終了処理を実行します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0091PT  対応。<br>
 *            CWK2-0135SI3 対応。<br>
 *            CWK2-0004SP  対応。<br>
 *            CWK2-0057FC2 対応。<br>
 *            CWK2-0060FC2 対応。<br>
 *            CWK2-0068FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/01 重井 真 CWK2-0135SI3 バグ修正
 * @author 2006/03/07 重井 真 CWK2-0004SP  バグ修正
 * @author 2006/08/01 重井 真 CWK2-0057FC2 メッセージ種別変更
 * @author 2006/08/01 重井 真 CWK2-0060FC2 メッセージ種別変更
 * @author 2006/08/01 重井 真 CWK2-0068FC2 メッセージ種別変更
 */
public abstract class AbstractMureConnectionInitFin
    implements IInboundConnectionInitiator, IDisconnectCompletion
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMureConnectionInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE/IMRE接続機能";

    /**
     * ユーザ ID です。
     */
    private final String userId = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AbstractMureConnectionInitFin.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractMureConnectionInitFin() {
    }

    /**
     * <p>[概 要] 着呼コネクションの初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>二重接続でないかどうかを検証します。二重接続の場合は異常とみなします。</li>
     * <li>MURE/IMRE が管理対象かどうか（東西どちらの OPC で管理されているか）を
     *     判定します。なお、管理対象外だった場合は情報ログを出力します。</li>
     * <li>MURE/IMRE が管理対象である場合、センタ接続装置・通信サーバ管理テーブルの
     *     パス状態フラグをチェックします。パス状態フラグが接続中だった場合は
     *     二重接続とみなします。</li>
     * <li>高負荷状態判定処理で使用する高負荷しきい値を取得します。</li>
     * <li>監視サーバ、および計測情報収集サーバとの常駐パスについてどの常駐パスを
     *     使用するかを決定します。これによって電文の送信順序を保証します。</li>
     * <li>MURE/IMRE 共通情報を生成してキャッシュします。</li>
     * <li>MURE/IMRE が管理対象である場合、サブクラスで実装された業務固有の
     *     初期処理を実行します。</li>
     * <li>ヘルスチェック要求タイマタスクをスケジュールします。</li>
     * </ol>
     * <p>[備 考] 初期処理の実行中に異常を検出した場合は今回接続された
     *            着呼コネクションを切断します。</p>
     * @param connection 着呼コネクション
     */
    public final void initiate(IEisInboundConnection connection) {

        IInboundConnectionPathInfo pathInfo = connection.getInboundConnectionPathInfo();
        String ipAddress = pathInfo.getIpAddress().getHostAddress();
        boolean isDebug = MHH.isDebug();

        if (isDebug) {
            MHH.debug(MureUtil.editTraceLog(MureUtil.CON001, new Object[] {ipAddress}));
        }

        // 二重接続かどうかを検証する
        if (alreadyConnected(ipAddress)) {
            //CWK2-0057FC2 修正開始
            // 二重接続だった場合は警告ログを出力し、着呼コネクションを切断する
            //writeFatalErrorLog("LJ01001", new String[] {pathInfo.toString()}, null);
            writeWarningLog("LJ01001", new String[] {pathInfo.toString()});
            //CWK2-0057FC2 修正終了
            connection.disconnect();
            return;
        }

        // MURE/IMRE 共通情報を生成し、接続パス情報を設定する
        MureCommonInfo mureInfo = new MureCommonInfo();
        mureInfo.setPathInfo(pathInfo);
        mureInfo.setIpAddress(ipAddress);
        mureInfo.setPort(pathInfo.getPort());

        // MURE/IMRE 共通情報に常駐パスクライアント ID を設定する
        setStationedPathClientId(mureInfo);

        // センタ接続装置情報を取得する
        if (!getCenterDivInfo(mureInfo)) {
            // センタ接続装置情報の取得に失敗した場合は着呼コネクションを切断する
            connection.disconnect();
            return;
        }

        if (mureInfo.isManaged()) {
            //CWK2-0135 SI3 修正開始
            // パス状態フラグを取得する
            //if (getPathFlg(mureInfo)) {
            //    if (mureInfo.isConnected()) {
                    // パス状態フラグが接続中なら二重接続とみなしてシステム異常ログを
                    // 出力し、着呼コネクションを切断する
                    //writeFatalErrorLog(
                        //"LJ01028", new String[] {pathInfo.toString()}, null);
                    //connection.disconnect();
                    //return;
                //}
            //} else {
                // パス状態フラグの取得に失敗した場合は着呼コネクションを切断する
                //connection.disconnect();
                //return;
            //}
            switch (getPathFlg(mureInfo)) {
            case PathFlgConstants.CONNECT:
                //CWK2-0068FC2 修正開始
                // パス状態フラグが接続中なら二重接続とみなして警告ログを出力し、
                // 着呼コネクションを切断する
                //writeFatalErrorLog("LJ01028", new String[] {pathInfo.toString()}, null);
                writeWarningLog("LJ01028", new String[] {pathInfo.toString()});
                //CWK2-0068FC2 修正終了
                connection.disconnect();
                return;
            case PathFlgConstants.DISCONNECT:
                // パス状態フラグが切断中なら二重接続ではないので処理を継続する
                break;
            default:
                // パス状態フラグの取得に失敗した場合は着呼コネクションを切断する
                connection.disconnect();
                return;
            }
            //CWK2-0135 SI3 修正終了
        }

        // 負荷情報の初期設定を行う
        setUpLoadInfo(mureInfo);

        // 今回の接続で生成した MURE/IMRE 共通情報をキャッシュする。
        // この時点で前回の接続で生成した MURE/IMRE 共通情報が破棄される
        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        holder.put(mureInfo);

        if (mureInfo.isManaged()) {
            // 業務固有の初期処理を実行する
            try {
                performInitialization(connection, mureInfo);
            } catch (BusinessComponentException bizEx) {
                FatalErrorLogHelper logHelper
                    = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, userId, bizEx);
                logHelper.writeLog();
                // 業務固有の初期処理に失敗した場合は着呼コネクションを切断する
                connection.disconnect();
                return;
            } catch (EscapeBusinessComponentException escEx) {
                // 業務固有の初期処理に失敗した場合は着呼コネクションを切断する
                connection.disconnect();
                return;
            }
        }

        // ヘルスチェック要求タイマタスクをスケジュールする
        HchkReqTimer reqTimer = HchkReqTimer.getInstance();
        HchkReqTimerTask reqTimerTask = reqTimer.schedule(ipAddress);

        HealthCheckInfo hchkInfo = mureInfo.getHealthCheckInfo();
        hchkInfo.setRequestTimerTask(reqTimerTask);

        // これ以降、MURE/IMRE 共通情報のパス状態フラグを接続とする。
        // この状態は着呼コネクションの終了処理が実行されるまで継続される
        //CWK2-0135 SI3 削除行
        //mureInfo.setPathFlg(PathFlgConstants.CONNECT);

        if (isDebug) {
            MHH.debug(MureUtil.editTraceLog(MureUtil.CON002, new Object[] {ipAddress}));
        }

    }

    /**
     * <p>[概 要] 着呼コネクションの終了処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>高負荷状態の監視を停止します。</li>
     * <li>ヘルスチェックを停止します。</li>
     * <li>サブクラスで実装された業務固有の終了処理を実行します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @param disconnectCause 切断理由
     */
    public final void complete(IConnectionPathInfo pathInfo, int disconnectCause) {

        String ipAddress = pathInfo.getIpAddress().getHostAddress();
        boolean isDebug = MHH.isDebug();

        if (isDebug) {
            MHH.debug(MureUtil.editTraceLog(MureUtil.DCN001, new Object[] {ipAddress}));
        }

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo mureInfo = holder.get(ipAddress);

        // MURE/IMRE 共通情報を取得できないケースは、初回接続時の初期処理で
        // 異常が発生したために着呼コネクションを切断した契機で終了処理が
        // 実行された場合に発生する。
        // このケースでは、終了処理を行う必要はないのでこの時点で処理を終了する
        if (mureInfo == null) {
            if (isDebug) {
                MHH.debug(MureUtil.editTraceLog(
                    MureUtil.DCN003, new Object[] {ipAddress, "1"}));
            }
            return;
        }

        int port = pathInfo.getPort();

        // MURE/IMRE 共通情報を取得できても、ポート番号が着呼コネクションのポート
        // 番号と一致しないケースは、二重接続の検出によって着呼コネクションを切断
        // した契機で終了処理が実行された場合に発生する。
        // このケースでは、終了処理を行う必要はないのでこの時点で処理を終了する
        if (port != mureInfo.getPort()) {
            if (isDebug) {
                MHH.debug(MureUtil.editTraceLog(
                    MureUtil.DCN003, new Object[] {ipAddress, "2"}));
            }
            return;
        }

        //CWK2-0135 SI3 削除開始
        // MURE/IMRE 共通情報を取得できても、パス状態フラグが切断となるケースは
        // 2 回目以降の接続時の初期処理で異常が発生したために着呼コネクションを
        // 切断した契機で終了処理が実行された場合、または複数のスレッドから終了
        // 処理を実行した場合に他のスレッドによってすでに終了処理が実行されてい
        // る場合に発生する。
        // このケースでは、終了処理を行う必要はないのでこの時点で処理を終了する
        //synchronized (mureInfo) {
        //    if (!mureInfo.isConnected()) {
        //        if (MHH.isDebug()) {
        //            MHH.debug(MureUtil.editTraceLog(
        //                MureUtil.DCN003, new Object[] {ipAddress, "3"}));
        //        }
        //        return;
        //    }
        //
        //    mureInfo.setPathFlg(PathFlgConstants.DISCONNECT);
        //}
        //CWK2-0135 SI3 削除終了

        // 高負荷状態の監視を停止する
        stopPerformanceMonitoring(mureInfo);

        // ヘルスチェックを停止する
        stopHealthCheck(mureInfo);

        //CWK2-0004 SP 追加開始
        // 初期情報取得要求を停止する
        MureInitialLoadingManager manager = MureInitialLoadingManager.getInstance();
        manager.endInitialLoading(ipAddress);
        //CWK2-0004 SP 追加終了

        if (mureInfo.isManaged()) {
            // 業務固有の終了処理を実行する
            try {
                performTermination(mureInfo);
            } catch (BusinessComponentException bizEx) {
                FatalErrorLogHelper logHelper
                    = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, userId, bizEx);
                logHelper.writeLog();
            } catch (EscapeBusinessComponentException escEx) {
                // 何もする必要がない
            }
        }

        // MURE/IMRE 共通情報はキャッシュから削除しない。これは接続時に取得した
        // 常駐パスクライアント ID を次回の接続でも引き継がせるためである。
        // ただし、接続パス情報をクリアするので、これ以降は業務処理における
        // MURE/IMRE への電文送信は不可能となる
        //CWK2-0135 SI3 修正開始
        //mureInfo.setPathInfo(null);
        //mureInfo.setPort(0);
        synchronized (mureInfo) {
            mureInfo.setPathInfo(null);
            mureInfo.setPort(0);
        }
        //CWK2-0135 SI3 修正終了

        if (isDebug) {
            MHH.debug(MureUtil.editTraceLog(MureUtil.DCN002, new Object[] {ipAddress}));
        }

    }

    /**
     * <p>[概 要] 業務固有の着呼コネクション初期処理を実行します。</p>
     * <p>[詳 細] 業務仕様に基づく着呼コネクションの初期処理はこのメソッドを
     *            オーバーライドして実装して下さい。</p>
     * <p>[備 考] 異常を検知した場合は速やかに例外をスローして下さい。</p>
     * @param connection 着呼コネクション
     * @param mureInfo MURE/IMRE 共通情報
     * @throws BusinessComponentException 初期処理に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理を中止する場合
     */
    protected abstract void performInitialization(
        IEisInboundConnection connection,
        MureCommonInfo mureInfo
    )   throws BusinessComponentException, EscapeBusinessComponentException;

    /**
     * <p>[概 要] 業務固有の着呼コネクション終了処理を実行します。</p>
     * <p>[詳 細] 業務仕様に基づく着呼コネクションの終了処理はこのメソッドを
     *            オーバーライドして実装して下さい。</p>
     * <p>[備 考] 異常を検知した場合は速やかに例外をスローして下さい。</p>
     * @param mureInfo MURE/IMRE 共通情報
     * @throws BusinessComponentException 終了処理に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理を中止する場合
     */
    protected abstract void performTermination(MureCommonInfo mureInfo)
        throws BusinessComponentException, EscapeBusinessComponentException;

    /**
     * <p>[概 要] すでに MURE/IMRE との着呼コネクションが存在するかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     * @return 存在すれば true、そうでなければ false
     */
    private boolean alreadyConnected(String ipAddress) {

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo mureInfo = holder.get(ipAddress);

        // MURE/IMRE 共通情報が存在しない場合は初回の接続であることが確定する
        if (mureInfo == null) {
            return false;
        }

        IInboundConnectionPathInfo pathInfo = mureInfo.getPathInfo();

        // 接続パス情報を取得できない場合はすでに切断されていることが確定する
        if (pathInfo == null) {
            return false;
        }

        // 接続パス情報を取得できた場合はその接続パス情報から着呼コネクションを
        // 取得できるかどうかをチェックする
        CommonEisManager em = CommonEisManager.getInstance();
        ISimpleEisInboundConnection simpleConn = null;

        try {
            simpleConn = em.getInboundConnection(
                MediationServerConstants.INBOUND_MURE, pathInfo);
        } catch (ComwareEisConnectionException connEx) {
            // 着呼コネクションを取得できない場合はすでに切断されていることが
            // 確定する。ただし、高負荷状態の監視とヘルスチェックは念のため
            // 停止を試みておく
            stopPerformanceMonitoring(mureInfo);
            stopHealthCheck(mureInfo);
        }

        return (simpleConn != null);

    }

    /**
     * <p>[概 要] MURE/IMRE 共通情報に常駐パスクライアント ID を設定します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>前回の接続で生成した MURE/IMRE 共通情報がキャッシュされている場合は
     *     前回に取得した常駐パスクライアント ID を引き継ぎます。
     *     これは常駐パスによる電文の送信順序を保証するためです。</li>
     * <li>前回の接続で生成した MURE/IMRE 共通情報がキャッシュされていない場合は
     *     初回の接続となるため、常駐パスクライアントマネージャから新たに
     *     常駐パスクライアント ID を取得します。</li>
     * <li>上記で取得したクライアント ID を MURE/IMRE 共通情報に設定します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     */
    private void setStationedPathClientId(MureCommonInfo mureInfo) {

        String monitoringClientId = null;
        String measurementClientId = null;

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo oldMureInfo = holder.get(mureInfo.getIpAddress());

        if (oldMureInfo == null) {
            // 監視サーバ常駐パスクライアントマネージャから、この MURE/IMRE が
            // 使用する常駐パスクライアント ID を取得する
            MonitoringStationedPathManager monitoringManager
                = MonitoringStationedPathManager.getInstance();
            monitoringClientId = monitoringManager.nextClientId();

            // 計測情報収集サーバ常駐パスクライアントマネージャから、
            // この MURE/IMRE が使用する常駐パスクライアント ID を取得する
            MeasurementStationedPathManager measurementManager
                = MeasurementStationedPathManager.getInstance();
            measurementClientId = measurementManager.nextClientId();
        } else {
            // 前回の接続で取得した常駐パスクライアント ID を取得する
            monitoringClientId = oldMureInfo.getMonitoringClientId();
            measurementClientId = oldMureInfo.getMeasurementClientId();
        }

        mureInfo.setMonitoringClientId(monitoringClientId);
        mureInfo.setMeasurementClientId(measurementClientId);

    }

    /**
     * <p>[概 要] センタ接続装置に関する情報を取得し、MURE/IMRE 共通情報に設定します。</p>
     * <p>[詳 細] 東西 OPC 判定処理を実行し、センタ接続装置に関する情報を取得します。
     *            取得した情報の MURE/IMRE 共通情報への反映については東西 OPC 判定処理で
     *            行われます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     * @return 東西 OPC 判定処理が正常終了した場合は true、そうでなければ false
     */
    private boolean getCenterDivInfo(MureCommonInfo mureInfo) {

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(MureCommonInfo.BINDING_KEY, mureInfo);

        IBusinessComponent bc = new OPCJudgementBT(context);

        try {
            bc.action();
        } catch (BusinessComponentException bizEx) {
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, userId, bizEx);
            logHelper.writeLog();
            return false;
        } catch (EscapeBusinessComponentException escEx) {
            return false;
        }

        if (!mureInfo.isManaged()) {
            IInboundConnectionPathInfo pathInfo = mureInfo.getPathInfo();

            //CWK2-0060FC2 修正開始
            //InformationLogHelper logHelper = new InformationLogHelper();
            //logHelper.setExecutorName(FUNCTION_NAME);
            //logHelper.setUserId(userId);
            //logHelper.setMessageId("LJ01005");
            //logHelper.setMessageValues(new String[] {pathInfo.toString()});
            //logHelper.writeLog();
            writeWarningLog("LJ01005", new String[] {pathInfo.toString()});
            //CWK2-0060FC2 修正終了
        }

        return true;

    }

    /**
     * <p>[概 要] パス状態フラグを取得します。</p>
     * <p>[詳 細] パス状態フラグ取得処理を実行し、パス状態フラグを取得します。</p>
     * <p>[備 考] パス状態フラグを取得できなかった場合は Integer.MIN_VALUE を返します。</p>
     * @param mureInfo MURE/IMRE 共通情報
     * @return パス状態フラグ
     */
    //CWK2-0135 SI3 修正行
    //private boolean getPathFlg(MureCommonInfo mureInfo) {
    private int getPathFlg(MureCommonInfo mureInfo) {

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(MureCommonInfo.BINDING_KEY, mureInfo);

        IBusinessComponent bc = new PathFlgGetBT(context);

        try {
            bc.action();

            //CWK2-0135 SI3 追加開始
            Number pathFlg = (Number)context.get(PathFlgGetBC.PATH_FLG_KEY);
            return pathFlg.intValue();
            //CWK2-0135 SI3 追加終了
        } catch (BusinessComponentException bizEx) {
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, userId, bizEx);
            logHelper.writeLog();
            //CWK2-0135 SI3 修正行
            //return false;
            return Integer.MIN_VALUE;
        } catch (EscapeBusinessComponentException escEx) {
            //CWK2-0135 SI3 修正行
            //return false;
            return Integer.MIN_VALUE;
        }

        //CWK2-0135 SI3 削除行
        //return true;

    }

    /**
     * <p>[概 要] 負荷情報の初期設定を行います。</p>
     * <p>[詳 細] 高負荷状態解除タイマ管理機能から取得した以下の情報を負荷情報に設定します。</p>
     * <ol type="1">
     * <li>最大負荷量</li>
     * <li>1 電文あたりの負荷量</li>
     * <li>高負荷状態解除タイマ設定値</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     */
    private void setUpLoadInfo(MureCommonInfo mureInfo) {

        HighLoadReleaseTimer releaseTimer = HighLoadReleaseTimer.getInstance();
        HighLoadMonitorParams params
            = (HighLoadMonitorParams)releaseTimer.getParticularParameters();

        LoadInfo loadInfo = mureInfo.getLoadInfo();
        loadInfo.setMaxLoadAmount(params.getMaxLoadAmount());
        loadInfo.setLoadAmount(params.getLoadAmount());
        loadInfo.setReleaseTimerDelay(params.getReleaseTimerDelay());

    }

    /**
     * <p>[概 要] 高負荷状態の監視を停止します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>高負荷状態解除タイマタスクをキャンセルします。</li>
     * <li>負荷情報を無効にします。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     */
    private void stopPerformanceMonitoring(MureCommonInfo mureInfo) {

        LoadInfo loadInfo = mureInfo.getLoadInfo();

        synchronized (loadInfo) {
            TimerTask releaseTimerTask = loadInfo.getReleaseTimerTask();

            // 高負荷状態解除タイマはもう不要なのでキャンセルする
            if (releaseTimerTask != null) {
                boolean cancelled = releaseTimerTask.cancel();

                if (cancelled && MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(MureUtil.RLS002,
                        new Object[] {mureInfo.getIpAddress(), releaseTimerTask}));
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(
                        MureUtil.RLS003, new Object[] {mureInfo.getIpAddress()}));
                }
            }

            // 負荷情報を無効にする
            loadInfo.invalidate();
        }

    }

    /**
     * <p>[概 要] ヘルスチェックを停止します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>ヘルスチェック要求タイマタスクをキャンセルします。</li>
     * <li>ヘルスチェック応答タイマタスクをキャンセルします。</li>
     * <li>ヘルスチェック情報を無効にします。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     */
    private void stopHealthCheck(MureCommonInfo mureInfo) {

        HealthCheckInfo hchkInfo = mureInfo.getHealthCheckInfo();

        synchronized (hchkInfo) {
            TimerTask requestTimerTask = hchkInfo.getRequestTimerTask();
            TimerTask replyTimerTask = hchkInfo.getReplyTimerTask();
            boolean cancelled = false;

            // ヘルスチェック要求タイマタスクはもう不要なのでキャンセルする
            if (requestTimerTask != null) {
                cancelled = requestTimerTask.cancel();

                if (cancelled && MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(MureUtil.REQ002,
                        new Object[] {mureInfo.getIpAddress(), requestTimerTask}));
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(
                        MureUtil.REQ003, new Object[] {mureInfo.getIpAddress()}));
                }
            }

            // ヘルスチェック応答タイマタスクはもう不要なのでキャンセルする
            if (replyTimerTask != null) {
                cancelled = replyTimerTask.cancel();

                if (cancelled && MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(MureUtil.REP002,
                        new Object[] {mureInfo.getIpAddress(), replyTimerTask}));
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(
                        MureUtil.REP003, new Object[] {mureInfo.getIpAddress()}));
                }
            }

            // ヘルスチェック情報を無効にする
            hchkInfo.invalidate();
        }

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0057FC2 対応により削除。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    //private void writeFatalErrorLog(
    //    String messageId,
    //    String[] messageValues,
    //    Throwable t
    //) {
    //
    //    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setUserId(userId);
    //    logHelper.setMessageId(messageId);
    //    logHelper.setMessageValues(messageValues);
    //    logHelper.setException(t);
    //    logHelper.writeLog();
    //
    //}

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0057FC2 対応により追加。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     */
    private void writeWarningLog(String messageId, String[] messageValues) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();

    }

}

/*
 * $Log: AbstractMureConnectionInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
