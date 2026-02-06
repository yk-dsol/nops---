package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SpecificTimeScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0031MA 追加開始
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
// CWK2-0031MA 追加終了

/**
 * <p>[概 要] 定時隔計測採取機能のユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/08 CWK2-0031 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/08 野崎 啓史 CWK2-0031 MA 故障対応
 */
final class FixtimeMeasExtrUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrUtil.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private FixtimeMeasExtrUtil() {
    }

    /**
     * <p>[概 要] 指定された文字列をTimestamp型に変換して返します。</p>
     * <p>[詳 細] dateの書式は「yyyyMMddHHmmss」です。書式が不正な場合はnullを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 日付書式の文字列
     * @return Timestampオブジェクト
     */
    public static Timestamp convertToTimestamp(String date) {

        SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");

        try {

            return new Timestamp(df.parse(date).getTime());

        } catch (ParseException e) {
            // 日付の書式が不正な場合
            return null;
        }
    }

    /**
     * <p>[概 要] 登録済みスケジュールとの重複チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param billId ビルID
     * @param scheStrtMdt スケジュール開始日時
     * @param scheEndMdt スケジュール終了日時
     * @param teijiScheId 定時計測スケジュールID
     * @param userId ユーザID
     * @return スケジュール重複がある場合はtrue、ない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static boolean isScdulDuplicated(DBConnection conn, String billId, Timestamp scheStrtMdt,
                                               Timestamp scheEndMdt, long teijiScheId, String userId)
                                               throws SQLException {
        // 検索条件設定
        ScdulDuplicateCheckBO condBO = new ScdulDuplicateCheckBO();
        condBO.setBillId(billId);
        condBO.setScheStrtMdt(scheStrtMdt);
        condBO.setScheEndMdt(scheEndMdt);
        condBO.setStatus(StatusFlgConstants.FIN);
        condBO.setTeijiScheId(teijiScheId);

        // 重複件数を取得
        ScdulDuplicateCheckDAO checkDAO = new ScdulDuplicateCheckDAO(userId);
        int duplicateCnt = ((ScdulDuplicateCheckBO)
                            ((List)checkDAO.select(conn, condBO)).get(0)).getDuplicateCnt();

        if (MHH.isDebug()) {
            MHH.debug("スケジュール重複件数：" + duplicateCnt);
        }

        return (duplicateCnt > 0);
    }

    /**
     * <p>[概 要] スケジュール開始日時を調整して起動開始時間を返します。</p>
     * <p>[詳 細] 汎用コードマスタの定時計測起動調整時間をスケジュール開始日時から
     *            引いたものを起動開始時間とします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param scdulStartTime スケジュール開始日時
     * @return タスク実行時間
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static Date calcStartTime(DBConnection conn, long scdulStartTime) throws SQLException {

        // 汎用コードマスタから定時計測起動調整時間を取得
        int ctrlTime = MultipurpCodeManager.getTimerProperty
                            (conn, MultipurpCodeManager.FIXTIME_MEAS_CONTROL_TIME,
                             FixtimeMeasExtrConstants.CODE_VALUE_CTRL, MultipurpCodeManager.CODE_PROP1,
                             FixtimeMeasExtrConstants.DEFAULT_START_CONTROL_TIME);

        GregorianCalendar startTime = new GregorianCalendar();
        startTime.setTimeInMillis(scdulStartTime);

        // スケジュール開始日時－定時計測起動調整時間
        startTime.add(Calendar.SECOND, -ctrlTime);

        if (MHH.isDebug()) {
            MHH.debug("起動開始時間計算 起動開始時間：" + startTime.getTime());
        }

        return startTime.getTime();
    }

    /**
     * <p>[概 要] 再定時計測のタスク実行時間を返します。</p>
     * <p>[詳 細] 汎用コードマスタの再要求開始時間間隔から計算してタスク実行時間を求めます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param startTime 起動開始時間
     * @param execInterval スケジュール実行間隔
     * @return タスク実行時間
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static Date calcReScdulTaskExecTime(DBConnection conn, long startTime, int execInterval)
                                                                            throws SQLException {

        // 汎用コードマスタから再要求開始時間間隔を取得
        int interval = MultipurpCodeManager.getTimerProperty
                            (conn, MultipurpCodeManager.FIXTIME_MEAS_TIMER_VALUE,
                             FixtimeMeasExtrConstants.CODE_VALUE_TIMER, MultipurpCodeManager.CODE_PROP1,
                             FixtimeMeasExtrConstants.DEFAULT_TIMER_SET_VAL);

        // スケジュール実行間隔の繰り返し数(n)を計算
        int execCnt = (int)Math.ceil
                    ((double)(((System.currentTimeMillis() - startTime) / 1000) + interval) / execInterval);

        // タスク実行時間を計算
        GregorianCalendar execTime = new GregorianCalendar();
        execTime.setTimeInMillis(startTime);                         // 起動開始時間
        execTime.add(Calendar.SECOND, execInterval * execCnt);       // + スケジュール実行間隔 * n

        if (MHH.isDebug()) {
            MHH.debug("タスク実行時間計算 タスク実行時間：" + execTime.getTime());
        }

        // タスク実行時間を返す
        return execTime.getTime();
    }

    /**
     * <p>[概 要] タイマ管理機能へタスクとスケジュール情報を登録します。</p>
     * <p>[詳 細] タイマ開始要求の起動開始時間に一度だけ実行されるタスクを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param bc 起動するビジネスコンポーネント(ビジネストランザクション)
     * @param timeoutBO タイマ開始要求
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String schedule(DBConnection conn, IBusinessComponent bc, TimerStartReqBO timeoutBO)
                                                                        throws SQLException {

        return schedule(conn, bc, timeoutBO, null, timeoutBO.getStartTime());

    }

// CWK2-0031MA 削除開始
//    /**
//     * <p>[概 要] タイマ管理機能へタスクとスケジュール情報を登録します。</p>
//     * <p>[詳 細] タイマ開始要求の起動開始時間から一定の間隔をおいて一度だけ実行されるタスクを登録します。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn DBコネクション
//     * @param bc 起動するビジネスコンポーネント(ビジネストランザクション)
//     * @param timeoutBO タイマ開始要求
//     * @param timeSpan タスク実行間隔
//     * @return タスクID
//     * @throws SQLException データベースアクセスエラーが発生した場合
//     */
//    public static String schedule(DBConnection conn, IBusinessComponent bc, TimerStartReqBO timeoutBO,
//                                                    ITimeSpan timeSpan) throws SQLException {
//
//        return schedule(conn, bc, timeoutBO, timeSpan, timeoutBO.getStartTime());
//
//    }
//
//    /**
//     * <p>[概 要] タイマ管理機能へ再定時計測のタスクを登録します。</p>
//     * <p>[詳 細] 指定された時間に一度だけ実行されるタスクを登録します。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn DBコネクション
//     * @param bc 起動するビジネスコンポーネント(ビジネストランザクション)
//     * @param timeoutBO タイマ開始要求
//     * @param execTime タスク実行時間
//     * @return タスクID
//     * @throws SQLException データベースアクセスエラーが発生した場合
//     */
//    public static String reSchedule(DBConnection conn, IBusinessComponent bc, TimerStartReqBO timeoutBO,
//                                                         Date execTime) throws SQLException {
//
//        return schedule(conn, bc, timeoutBO, null, execTime);
//
//    }
//  CWK2-0031MA 削除終了

    /**
     * <p>[概 要] タイマ管理機能へタスクとスケジュール情報を登録します。</p>
     * <p>[詳 細] 指定された時間か指定された時間から一定の間隔をおいて一度だけ実行されるタスクを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param bc 起動するビジネスコンポーネント(ビジネストランザクション)
     * @param timeoutBO タイマ開始要求
     * @param timeSpan タスク実行間隔
     * @param execTime タスク実行時間
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String schedule(DBConnection conn, IBusinessComponent bc, TimerStartReqBO timeoutBO,
                                     ITimeSpan timeSpan, Date execTime) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("タイマ開始要求：" + timeoutBO.toString());
        }

        // タスク生成
        AbstractSchedulerTask task = new BusinessComponentRunner(bc, timeoutBO);

        // 永続化可能として設定
        task.setPersistable(true);

        IScheduleIterator iterator;
        if (timeSpan == null) {
            // 指定時間に一度だけ実行
            iterator = new SpecificTimeScheduleIterator(execTime);
        } else {
            // 指定時間から一定の間隔をおいて一度だけ実行
            iterator = new SpecificTimeScheduleIterator(execTime, timeSpan, 1L);
        }

        if (MHH.isDebug()) {
            MHH.debug("タスク実行時間の反復子：" + iterator);
        }

        TimerService timer = TimerService.getInstance();
        // タイマ管理機能にタスクを登録
        String scheTaskId = timer.schedule(timeoutBO.getOpcSbtCd(), task, iterator, conn);

        // タスクIDを返す
        return scheTaskId;

    }

    /**
     * <p>[概 要] タイマ管理機能へタスクとスケジュール情報を登録します。</p>
     * <p>[詳 細] 指定された時間と指定された時間から一定の間隔をおいて実行されるタスクを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0031 MA 対応により追加。</p>
     * @param conn DBコネクション
     * @param bc 起動するビジネスコンポーネント(ビジネストランザクション)
     * @param timeoutBO タイマ開始要求
     * @param span タスク実行間隔
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String schedule(DBConnection conn, IBusinessComponent bc, TimerStartReqBO timeoutBO,
                                                    int span) throws SQLException {

        ITimeSpan timeSpan = new SimpleTimeSpan(0, 0, 0, span);
        return schedule(conn, bc, timeoutBO, timeSpan, timeoutBO.getStartTime(), 0L);

    }

    /**
     * <p>[概 要] タイマ管理機能へタスクとスケジュール情報を登録します。</p>
     * <p>[詳 細] 指定された時間と指定された時間から一定の間隔をおいて実行されるタスクを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0031 MA 対応により追加。</p>
     * @param conn DBコネクション
     * @param bc 起動するビジネスコンポーネント(ビジネストランザクション)
     * @param timeoutBO タイマ開始要求
     * @param timeSpan タスク実行間隔
     * @param execTime タスク実行時間
     * @param count タスク実行回数
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String schedule(DBConnection conn, IBusinessComponent bc, TimerStartReqBO timeoutBO,
                                     ITimeSpan timeSpan, Date execTime, long count) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("タイマ開始要求：" + timeoutBO.toString());
        }

        // タスク生成
        AbstractSchedulerTask task = new BusinessComponentRunner(bc, timeoutBO);

        // 永続化可能として設定
        task.setPersistable(true);

        // 指定時間から一定の間隔をおいて指定回数実行
        IScheduleIterator iterator = new SpecificTimeScheduleIterator(execTime, timeSpan, count);

        if (MHH.isDebug()) {
            MHH.debug("タスク実行時間の反復子：" + iterator);
        }

        TimerService timer = TimerService.getInstance();
        // タイマ管理機能にタスクを登録
        String scheTaskId = timer.schedule(timeoutBO.getOpcSbtCd(), task, iterator, conn);

        // タスクIDを返す
        return scheTaskId;

    }

    /**
     * <p>[概 要] タイマ管理機能へ再定時計測のタスクを登録します。</p>
     * <p>[詳 細] 指定された時間と指定された時間から一定の間隔をおいて実行されるタスクを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0031 MA 対応により追加。</p>
     * @param conn DBコネクション
     * @param bc 起動するビジネスコンポーネント(ビジネストランザクション)
     * @param timeoutBO タイマ開始要求
     * @param execTime タスク実行時間
     * @param span タスク実行間隔
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String reSchedule(DBConnection conn, IBusinessComponent bc, TimerStartReqBO timeoutBO,
                                                         Date execTime, int span) throws SQLException {

        ITimeSpan timeSpan = new SimpleTimeSpan(0, 0, 0, span);
        return schedule(conn, bc, timeoutBO, timeSpan, execTime, 0L);

    }

    /**
     * <p>[概 要] 定時計測端子IDを取得して返します。</p>
     * <p>[詳 細] Oracleシーケンスから定時計測端子IDを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @return 定時計測端子ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static long getTeijiKeisokuTermId(DBConnection conn)throws SQLException {

        return OracleSequenceGenerator.nextLongValue(conn, "A_TEIJI_KEISOKU_TERM_ID_SEQ");
    }


    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 指定された個人ユーザIDがnullの場合は機能IDを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param personalUserId 個人ユーザID
     * @return レコード更新者
     */
    public static String getRecUpdateId(String personalUserId) {

        return (personalUserId == null ? FixtimeMeasExtrConstants.FUNCTION_ID : personalUserId);
    }


    /**
     * <p>[概 要] 激甚切替／切戻中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @return 激甚状態が「切り替え・引き渡し中」または「切り戻し・引き取り中」の場合はtrue、
     *          それ以外の場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static boolean isChangeGekijin(DBConnection conn, int opcSbtCd) throws SQLException {

        // 激甚状態を取得
        int gekijinFlg = OpcStateManager.getGekijinFlg(conn, opcSbtCd);
        if (MHH.isDebug()) {
            MHH.debug("激甚状態：" + gekijinFlg);
        }

        return (gekijinFlg == GekijinFlgConstants.CHANGE_DELIVERY
              || gekijinFlg == GekijinFlgConstants.RETURN_RECEIPT);

    }

}

/*
 * $Log: FixtimeMeasExtrUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
