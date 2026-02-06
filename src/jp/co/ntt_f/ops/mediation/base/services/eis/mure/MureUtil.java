package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.TimerTask;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.simple.ISimpleEisInboundConnection;

import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
// CWK2-0141FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0141FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.mediation.base.constants.MediationServerConstants;
import jp.co.ntt_f.ops.mediation.base.services.timer.HighLoadReleaseTimer;
import jp.co.ntt_f.ops.mediation.base.services.timer.HighLoadReleaseTimerTask;
import jp.co.ntt_f.ops.message.eis.mure.AsynchroLateReqBO;
import jp.co.ntt_f.ops.message.eis.mure.items.Kind;

/**
 * <p>[概 要] MURE/IMRE のためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/01/10 CWK2-0091PT 対応。
 *            2005/05/11 CWK2-0004SP 対応。
 *            2006/09/14 CWK2-0141FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/05/11 重井 真 CWK2-0004SP 性能改善
 * @author 2006/09/14 西村 正英 CWK2-0141FC2 ログレベル変更
 */
public final class MureUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String CON001 = "CON001";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String CON002 = "CON002";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String DCN001 = "DCN001";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String DCN002 = "DCN002";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String DCN003 = "DCN003";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String DCN004 = "DCN004";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String REQ001 = "REQ001";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String REQ002 = "REQ002";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String REQ003 = "REQ003";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String REQ004 = "REQ004";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String REP001 = "REP001";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String REP002 = "REP002";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String REP003 = "REP003";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String REP004 = "REP004";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String RLS001 = "RLS001";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String RLS002 = "RLS002";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String RLS003 = "RLS003";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String RLS004 = "RLS004";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String SND001 = "SND001";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String RUN001 = "RUN001";

    /**
     * トレースログのメッセージ ID です。
     */
    public static final String MON001 = "MON001";

    /**
     * 実行機能名です。
     */
    private static final String FNAME_MURE_CONN = "MURE/IMRE接続機能";

    /**
     * 実行機能名です。
     */
    private static final String FNAME_HIGH_LOAD = "高負荷状態判定処理";

    /**
     * ユーザ ID です。
     */
    private static final String USER_ID
        = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MureUtil.class);

    /**
     * トレースログのメッセージ ID とメッセージのマップです。
     */
    private static final Map TRACE_MESSAGES = new HashMap();

    static {
        TRACE_MESSAGES.put(CON001, "CON001: MURE/IMRE({0}) ==> Connection process is started");
        TRACE_MESSAGES.put(CON002, "CON002: MURE/IMRE({0}) ==> Connection process is completed");
        TRACE_MESSAGES.put(DCN001, "DCN001: MURE/IMRE({0}) ==> Disconnection process is started");
        TRACE_MESSAGES.put(DCN002, "DCN002: MURE/IMRE({0}) ==> Disconnection process is completed");
        TRACE_MESSAGES.put(DCN003, "DCN003: MURE/IMRE({0}) ==> Disconnection process is skipped #{1}");
        TRACE_MESSAGES.put(DCN004, "DCN004: MURE/IMRE({0}) ==> DisconnectEvent was dispatched");
        TRACE_MESSAGES.put(REQ001, "REQ001: MURE/IMRE({0}) ==> HchkReqTimerTask was scheduled. task = {1}");
        TRACE_MESSAGES.put(REQ002, "REQ002: MURE/IMRE({0}) ==> HchkReqTimerTask was cancelled. task = {1}");
        TRACE_MESSAGES.put(REQ003, "REQ003: MURE/IMRE({0}) ==> HchkReqTimerTask was not found");
        TRACE_MESSAGES.put(REQ004, "REQ004: MURE/IMRE({0}) ==> HchkReqTimerTask was broken. task = {1}");
        TRACE_MESSAGES.put(REP001, "REP001: MURE/IMRE({0}) ==> HchkReplyTimerTask was scheduled. task = {1}");
        TRACE_MESSAGES.put(REP002, "REP002: MURE/IMRE({0}) ==> HchkReplyTimerTask was cancelled. task = {1}");
        TRACE_MESSAGES.put(REP003, "REP003: MURE/IMRE({0}) ==> HchkReplyTimerTask was not found");
        TRACE_MESSAGES.put(REP004, "REP004: MURE/IMRE({0}) ==> HchkReplyTimerTask was broken #{1}. task = {2}");
        TRACE_MESSAGES.put(RLS001, "RLS001: MURE/IMRE({0}) ==> HighLoadReleaseTimerTask was scheduled. task = {1}");
        TRACE_MESSAGES.put(RLS002, "RLS002: MURE/IMRE({0}) ==> HighLoadReleaseTimerTask was cancelled. task = {1}");
        TRACE_MESSAGES.put(RLS003, "RLS003: MURE/IMRE({0}) ==> HighLoadReleaseTimerTask was not found");
        TRACE_MESSAGES.put(RLS004, "RLS004: MURE/IMRE({0}) ==> HighLoadReleaseTimerTask was broken #{1}. task = {2}");
        TRACE_MESSAGES.put(SND001, "SND001: MURE/IMRE({0}) ==> Could not send (ConnectionPathInfo is null)");
        TRACE_MESSAGES.put(RUN001, "RUN001: MURE/IMRE({0}) ==> Could not run (MureCommonInfo is null). task = {1}");
        TRACE_MESSAGES.put(MON001, "MON001: MURE/IMRE({0}) ==> Performance monitoring was already disabled");
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MureUtil() {
    }

    /**
     * <p>[概 要] ヘルスチェック応答タイマタスクをキャンセルします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     * @return ヘルスチェック応答タイマタスクをキャンセルした場合は true、そうでなければ false
     */
    public static boolean cancelReplyTimerTask(MureCommonInfo mureInfo) {

        HealthCheckInfo hchkInfo = mureInfo.getHealthCheckInfo();
        boolean cancelled = false;

        synchronized (hchkInfo) {
            TimerTask replyTimerTask = hchkInfo.getReplyTimerTask();

            if (replyTimerTask == null) {
                if (MHH.isDebug()) {
                    MHH.debug(editTraceLog(REP003,
                        new Object[] {mureInfo.getIpAddress()}));
                }
                return false;
            }

            cancelled = replyTimerTask.cancel();

            if (cancelled && MHH.isDebug()) {
                MHH.debug(editTraceLog(REP002,
                    new Object[] {mureInfo.getIpAddress(), replyTimerTask}));
            }

            hchkInfo.setReplyTimerTask(null);
            hchkInfo.setReplyTimeOutCount(0);
        }

        return cancelled;

    }

    /**
     * <p>[概 要] 高負荷状態判定処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     */
    public static void monitorPerformance(MureCommonInfo mureInfo) {

        long currentTime = System.currentTimeMillis();
        String ipAddress = mureInfo.getIpAddress();
        LoadInfo loadInfo = mureInfo.getLoadInfo();

        synchronized (loadInfo) {
            // すでに MURE/IMRE との着呼コネクションが切断されている場合は
            // 何もせずに処理を終了する
            if (!loadInfo.isAvailable()) {
                if (MHH.isDebug()) {
                    MHH.debug(editTraceLog(MON001, new Object[] {ipAddress}));
                }
                return;
            }

            // 負荷情報の総負荷量を更新する
            loadInfo.updateTotalLoadAmount(currentTime);

            HighLoadReleaseTimerTask oldReleaseTimerTask = loadInfo.getReleaseTimerTask();

            if (oldReleaseTimerTask != null) {
                // すでにスケジュールされている高負荷状態解除タイマタスクは
                // 不要となるのでキャンセルする
                boolean cancelled = oldReleaseTimerTask.cancel();

                if (cancelled && MHH.isDebug()) {
                    MHH.debug(editTraceLog(
                        RLS002, new Object[] {ipAddress, oldReleaseTimerTask}));
                }
            } else if (loadInfo.isHighLoadState()) {
                // 最初に高負荷状態へ突入したことを検知した時点で MURE/IMRE に
                // 非同期遅延要求（開始）電文を送信する
                AsynchroLateReqBO message = new AsynchroLateReqBO();
                message.setKind(Kind.START);

                if (!sendMessage(FNAME_HIGH_LOAD, mureInfo, message)) {
                    return;
                }

                // 非同期遅延要求 (開始) 電文を送信したことを示す情報ログを出力する
                InformationLogHelper logHelper = new InformationLogHelper();
                logHelper.setExecutorName(FNAME_HIGH_LOAD);
                logHelper.setUserId(USER_ID);
                logHelper.setMessageId("LJ01022");
                logHelper.setMessageValues(new Object[] {mureInfo.getPathInfo()});
                logHelper.writeLog();
            } else {
                // 高負荷状態でない場合は処理を終了する
                return;
            }

            HighLoadReleaseTimer releaseTimer = HighLoadReleaseTimer.getInstance();
            long releaseTimerDelay = loadInfo.getReleaseTimerDelay();

            // 高負荷状態解除タイマタスクをスケジュールする
            HighLoadReleaseTimerTask newReleaseTimerTask
                = releaseTimer.schedule(ipAddress, releaseTimerDelay);

            // 負荷情報に今回スケジュールした高負荷状態解除タイマタスクを格納する
            loadInfo.setReleaseTimerTask(newReleaseTimerTask);
        }

    }

    /**
     * <p>[概 要] トレースログとして出力するメッセージを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues トレースログのプレースホルダに埋め込む内容の配列
     * @return トレースログとして出力するメッセージ
     */
    public static String editTraceLog(String messageId, Object[] messageValues) {

        String template = (String)TRACE_MESSAGES.get(messageId);

        if (template == null) {
            throw new IllegalArgumentException("Unknown message ID : " + messageId);
        }

        return MessageFormat.format(template, messageValues);

    }

    /**
     * <p>[概 要] MURE/IMRE に電文を送信します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>MURE/IMRE に電文を送信します。</li>
     * <li>電文の送信に成功した場合は true を返します。</li>
     * <li>電文の送信に失敗した場合は以下の処理を実行します。</li>
     * <ul>
     * <li>通信異常発生を示すシステム異常ログを出力します。</li>
     * <li>false を返します。</li>
     * </ul>
     * </ol>
     * <p>[備 考] 特にありません。。</p>
     * @param functionName 実行機能名
     * @param mureInfo MURE/IMRE 共通情報
     * @param message 送信する電文
     * @return 電文を送信できた場合は true、そうでなければ false
     */
    public static boolean sendMessage(
        String functionName,
        MureCommonInfo mureInfo,
        AbstractMureMessage message
    ) {

        if (AdhocConfigMap.isMureOffline()) {
            MHH.debug("invoked sendMessage. message = [" + message.toString() + "]");
            return true;
        }

        // 電文長を設定する
        message.refreshIndividualPartLength();
        message.refreshMessageLength();

        // 接続パス情報を取得する
        IInboundConnectionPathInfo pathInfo = mureInfo.getPathInfo();

        // 接続パス情報が存在しない場合はすでに MURE/IMRE との着呼コネクションが
        // 切断されていることが確定するので何もせずに処理を終了する。
        if (pathInfo == null) {
            if (MHH.isDebug()) {
                MHH.debug(MureUtil.editTraceLog(
                    MureUtil.SND001, new Object[] {mureInfo.getIpAddress()}));
            }
            return false;
        }

        CommonEisManager em = CommonEisManager.getInstance();
        ISimpleEisInboundConnection simpleConn = null;

        try {
            // MURE/IMRE との着呼コネクションを取得する
            simpleConn = em.getInboundConnection(
                MediationServerConstants.INBOUND_MURE, pathInfo);

            // MURE/IMRE に電文を送信する
            simpleConn.send(message);
        } catch (ComwareEisConnectionException connEx) {
            // CWK2-0141FC2 修正開始
//            // 通信異常発生を示すシステム異常ログを出力する
//            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            // 通信異常発生を示す警告ログを出力する
            WarningLogHelper logHelper = new WarningLogHelper();
            // CWK2-0141FC2 修正終了
            logHelper.setExecutorName(functionName);
            logHelper.setUserId(USER_ID);
            logHelper.setMessageId("LZ00102");
            logHelper.setMessageValues(new String[] {"通信サーバ～ＭＵＲＥ"});
            logHelper.setException(connEx);
            logHelper.writeLog();
            return false;
        }

        return true;

    }

    /**
     * <p>[概 要] MURE/IMRE との着呼コネクションを切断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 着呼コネクションがすでに切断されている場合は何もせずに処理を終了します。</p>
     * <p>[履 歴] CWK2-0004SP 対応により追加。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     */
    public static void disconnect(String ipAddress) {

        // MURE/IMRE 共通情報を取得する
        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo mureInfo = holder.get(ipAddress);

        if (mureInfo == null) {
            // MURE/IMRE 共通情報が存在しない場合はすでに着呼コネクションが
            // 切断されているので何もせずに処理を終了する
            return;
        }

        // MURE/IMRE 共通情報から接続パス情報を取得する
        IInboundConnectionPathInfo pathInfo = mureInfo.getPathInfo();

        if (pathInfo == null) {
            // 接続パス情報が存在しない場合はすでに着呼コネクションが
            // 切断されているので何もせずに処理を終了する
            return;
        }

        CommonEisManager em = CommonEisManager.getInstance();

        try {
            // MURE/IMRE との着呼コネクションを取得する
            ISimpleEisInboundConnection simpleConn
                = em.getInboundConnection(MediationServerConstants.INBOUND_MURE, pathInfo);

            // 取得した着呼コネクションを切断する
            simpleConn.disconnectAsync();
        } catch (ComwareEisConnectionException connEx) {
            // MURE/IMRE との着呼コネクションを取得できない場合は
            // すでに着呼コネクションが切断されているので何もしない
        }

    }

}

/*
 * $Log: MureUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
