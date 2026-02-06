package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.alarmtimemanage;

import java.net.InetAddress;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SpecificTimeScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmTimerManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmSetBC;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmSetReqBO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLogUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム登録機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/07/05 CWK2-0255PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/07/05 内海 淳 CWK2-0255PT2 対応
 */
public class AlarmTimerSetBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmTimerSetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム登録機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmTimerSetBC.class);

    /**
     * 開始ログのメッセージID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージID です。
     */
    private static final String END = "LZ00107";

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "AlarmTimerSetBC";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHintComment(CLASSNAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmTimerSetBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public AlarmTimerSetBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        SComAlarmTimerManageBO alarmTimerManage = (SComAlarmTimerManageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug(context.get(ICsMessage.REQUEST_MESSAGE_KEY).getClass().getName() + "ビオを取得します。");
            MHH.debug(context.get(ICsMessage.REQUEST_MESSAGE_KEY).getClass().getName() + "の情報は"
                    + context.get(ICsMessage.REQUEST_MESSAGE_KEY).toString());
        }

        // タイムアウト電文を作成します。
        AlarmTimeoutBO message = new AlarmTimeoutBO();
        message.setOpcSbtCd(alarmTimerManage.getOpcSbtCd());
        message.setUserId(alarmTimerManage.getUserId());
        message.setAlmsId(alarmTimerManage.getAlmsId());

        // ビジネスコンポーネント起動タスクを作成します。
        AbstractSchedulerTask schedulerTask
            = new BusinessComponentRunner(new AlarmChangeBT(), message);
        // タスクを永続化設定します。
        schedulerTask.setPersistable(true);

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // タイマ管理機能へタスクを登録します。
        TimerService timer = TimerService.getInstance();
        String taskId = null;
        int count = 0;

        // サーバ管理ID取得
        long lngServermId = getServermId(conn);

        try {
            // アラーム管理機能より、該当の警報情報がアラーム通知対象であった場合
            if (alarmTimerManage.getTaskId() == null) {

                if (MHH.isDebug()) {
                    MHH.debug("タスクID　：　" + alarmTimerManage.getTaskId());
                    MHH.debug("通知時間　：　" + alarmTimerManage.getTuchiMtm());
                    MHH.debug("通知間隔　：　" + alarmTimerManage.getTuchiIntval());
                    MHH.debug("繰り返し有効フラグ　：　" + alarmTimerManage.getOrikaeFlg());
                    MHH.debug("アラームタイマ登録処理をする");
                }

                // スケジュール情報を編集します。
                IScheduleIterator iteratorA = null;
                // 繰り返し設定の場合
                if (alarmTimerManage.getOrikaeFlg() != null
                  && alarmTimerManage.getOrikaeFlg().equals("1")) {
                    ITimeSpan iterator = new SimpleTimeSpan(0,
                            Integer.parseInt(alarmTimerManage.getTuchiIntval().substring(0, 2)),
                            Integer.parseInt(alarmTimerManage.getTuchiIntval().substring(2, 4)), 0);
                    iteratorA = new SpecificTimeScheduleIterator(
                                  alarmTimerManage.getTuchiMtm(), iterator);

                // １度のみの設定の場合
                } else {
                    iteratorA = new SpecificTimeScheduleIterator(alarmTimerManage.getTuchiMtm());
                }

                // タイマ管理機能からタスク管理ＩＤを取得する。
                taskId = timer.schedule(alarmTimerManage.getOpcSbtCd(), schedulerTask, iteratorA, conn);
                if (taskId == null || taskId.equals("")) {
                    count = deleteAlarm(conn, alarmTimerManage);

                    if (MHH.isDebug()) {
                        if (count == 0) {
                            MHH.debug("アラーム設定テーブルで該当レコードの削除が失敗します。");
                        } else {
                            MHH.debug("アラーム設定テーブルの該当レコードを削除します。");
                        }
                    }
                    // 終了ログを出力する。
                    log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
                    return;
                }
                // アラーム設定登録を呼びだす
                if (MHH.isDebug()) {
                    MHH.debug("タイマ管理機能からタスク管理ＩＤを取得した新タスクID　：　" + taskId);
                }

                SComAlarmSetReqBO sComAlarmBo = new SComAlarmSetReqBO();
                sComAlarmBo.setAlmsId(Long.parseLong(alarmTimerManage.getAlmsId()));   // アラーム設定ＩＤ
                sComAlarmBo.setTaiouId(Long.parseLong(alarmTimerManage.getTaiouId())); // 対応基本ＩＤ
                sComAlarmBo.setTaskId(taskId);                                         // タスクＩＤ
                if (lngServermId != NullValueConstants.LONG_NULL) {
                    sComAlarmBo.setServermId(lngServermId);                            // サーバＩＤ
                }
                sComAlarmBo.setTuchiIntval(alarmTimerManage.getTuchiIntval());         // 通知間隔

                // ビジネスオブジェクトの格納
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, sComAlarmBo);

                SComAlarmSetBC sComAlarmSetBc = new SComAlarmSetBC(context);
                sComAlarmSetBc.action();

            } else { // 業務サーバ上のアラーム設定変更処理が発行される際に起動。

                if (MHH.isDebug()) {
                    MHH.debug("タスクID　：　" + alarmTimerManage.getTaskId());
                    MHH.debug("アラームタイマ変更処理をする");
                }

                IScheduleIterator iteratorB = null;
                if (alarmTimerManage.getTuchiMtm() != null) {

                    if (MHH.isDebug()) {
                        MHH.debug("通知時間　：　" + alarmTimerManage.getTuchiMtm());
                        MHH.debug("通知時間をそのまま設定");
                    }

                    //CWK2-0255PT2 修正開始
                    //// スケジュール情報を編集します。
                    //ITimeSpan iterator = new SimpleTimeSpan(0,
                    //        Integer.parseInt(alarmTimerManage.getTuchiIntval().substring(0, 2)),
                    //        Integer.parseInt(alarmTimerManage.getTuchiIntval().substring(2, 4)), 0);
                    //
                    //iteratorB = new SpecificTimeScheduleIterator(
                    //        alarmTimerManage.getTuchiMtm(), iterator, 0);
                    // 繰り返し設定の場合
                    if (alarmTimerManage.getOrikaeFlg() != null
                      && alarmTimerManage.getOrikaeFlg().equals("1")) {
                        if (MHH.isDebug()) {
                            MHH.debug("繰り返し判定の場合。");
                        }
                        // スケジュール情報を編集します。
                        ITimeSpan iterator = new SimpleTimeSpan(0,
                                Integer.parseInt(alarmTimerManage.getTuchiIntval().substring(0, 2)),
                                Integer.parseInt(alarmTimerManage.getTuchiIntval().substring(2, 4)), 0);

                        iteratorB = new SpecificTimeScheduleIterator(
                                alarmTimerManage.getTuchiMtm(), iterator, 0);

                    // １度のみの設定の場合
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("一度のみ判定の場合。");
                        }
                        iteratorB = new SpecificTimeScheduleIterator(
                                alarmTimerManage.getTuchiMtm());
                    }
                    //CWK2-0255PT2 修正終了

                } else {

                    //CWK2-0255PT2 修正開始
                    //// スケジュール情報を編集します。
                    //ITimeSpan iterator = new SimpleTimeSpan(0,
                    //        Integer.parseInt(alarmTimerManage.getTuchiIntval().substring(0, 2)),
                    //        Integer.parseInt(alarmTimerManage.getTuchiIntval().substring(2, 4)), 0);
                    //
                    //Calendar cal = Calendar.getInstance();
                    //
                    //iteratorB = new SpecificTimeScheduleIterator(
                    //        cal.getTime(), iterator, 0);
                    Calendar cal = Calendar.getInstance();

                    // 繰り返し設定の場合
                    if (alarmTimerManage.getOrikaeFlg() != null
                      && alarmTimerManage.getOrikaeFlg().equals("1")) {
                        if (MHH.isDebug()) {
                            MHH.debug("繰り返し判定の場合。");
                        }
                        // スケジュール情報を編集します。
                        ITimeSpan iterator = new SimpleTimeSpan(0,
                                Integer.parseInt(alarmTimerManage.getTuchiIntval().substring(0, 2)),
                                Integer.parseInt(alarmTimerManage.getTuchiIntval().substring(2, 4)), 0);

                        iteratorB = new SpecificTimeScheduleIterator(
                                cal.getTime(), iterator, 0);

                    // １度のみの設定の場合
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("一度のみ判定の場合。");
                        }
                        iteratorB = new SpecificTimeScheduleIterator(
                                cal.getTime());
                    }
                    //CWK2-0255PT2 修正終了

                    if (MHH.isDebug()) {
                        MHH.debug("通知時間　：　" + alarmTimerManage.getTuchiMtm());
                        MHH.debug("現在時刻　：  " + cal.getTime());
                        MHH.debug("現在時刻＋通知間隔設定");
                    }

                }

                if (!timer.reschedule(alarmTimerManage.getTaskId(), iteratorB, conn)) {

                    count = deleteAlarm(conn, alarmTimerManage);
                    if (MHH.isDebug()) {
                        if (count == 0) {
                            MHH.debug("アラーム設定テーブルで該当レコードの削除が失敗します。");
                        } else {
                            MHH.debug("アラーム設定テーブルの該当レコードを削除します。");
                        }
                    }
                }
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);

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
     * <p>[概 要] アラーム設定テーブルの該当レコードを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param alarmTimerManage リクエストBO
     * @throws SQLException データベースアクセスエラー
     * @return 削除件数
     */
    private int deleteAlarm (DBConnection conn, SComAlarmTimerManageBO alarmTimerManage) throws SQLException {
        int count = 0;

        // ヒント句の設定
        HintClause hintClauseDele = new HintClause();
        hintClauseDele.clear();
        hintClauseDele.setComment(HINT);

        // where節
        WhereClause whereClause = new WhereClause();
        whereClause.clear();
        whereClause.longColumn("A_ALMS_ID").equal(Long.parseLong(alarmTimerManage.getAlmsId()));

        count = SimpleSQLExecuter.delete(conn, "E_ALM", whereClause, hintClauseDele);
        return count;
    }

    /**
     * <p>[概 要] ホストのIPアドレスを取得し対応するサーバ管理IDの取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @return サーバ管理ID
     */
    private long getServermId(DBConnection conn) {

        if (MHH.isDebug()) {
            MHH.debug("●●サーバ管理ID取得処理");
        }
        InetAddress inetAddress = null;
        String strIpAddress = null;

        try {
            inetAddress = InetAddress.getLocalHost();
            strIpAddress = inetAddress.getHostAddress();

            return getSelectServer(conn, strIpAddress);
        } catch (Exception e) {
            // IPアドレス取得処理失敗
            return NullValueConstants.LONG_NULL;
        }
    }

    /**
     * <p>[概 要] サーバ管理エンティティーより対応するIPアドレスのサーバ管理IDの取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param strIpAddress IPアドレス
     * @return 検索結果
     * @throws SQLException データベースアクセスエラー
     */
    private long getSelectServer(DBConnection conn, String strIpAddress) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("●●●サーバＩＰアドレス：strIpAddress = " + strIpAddress);
        }
        long lngServerId = NullValueConstants.LONG_NULL;
        ArrayList lst = null;
        HashMap map = null;

        // ヒント句の設定
        HintClause hintClause = new HintClause();
        hintClause.clear();
        hintClause.setComment(HINT);

        // where節
        WhereClause whereClause = new WhereClause();
        whereClause.clear();
        whereClause.stringColumn("A_IP_ADDRESS").equal(strIpAddress);

        // select節
        SelectClause selClause = new SelectClause();
        selClause.clear();
        // SELECT文の項目です。
        selClause.column("A_SERVERM_ID");

        lst = (ArrayList)SimpleSQLExecuter.select(conn, "E_SERVER", selClause, whereClause, hintClause);

        if (lst.size() != 0) {

            map = (HashMap)lst.get(0);
            lngServerId = Long.parseLong(map.get("A_SERVERM_ID").toString());

        }

        if (MHH.isDebug()) {
            MHH.debug("●●●サーバ管理ID：lngServerId = " + lngServerId);
        }
        return lngServerId;

    }
}

/*
 * $Log: AlarmTimerSetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
