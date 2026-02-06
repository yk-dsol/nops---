package jp.co.ntt_f.ops.base.services.timer.persistence;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.services.timer.TimerServiceException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;

/**
 * <p>[概 要] タスク永続化のためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/02/13 重井 真 CWK2-0089 SI3 バグ修正
 */
public final class TaskPersistenceUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaskPersistenceUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = TimerService.FUNCTION_NAME;

    /**
     * レコード更新者です。
     */
    private static final String REC_UPDATE_ID = "J0204";

    /**
     * DELETE 文のヒント句です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment("TaskPersistenceUtil");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TaskPersistenceUtil() {
    }

    /**
     * <p>[概 要] タスク管理テーブルからタスク、およびスケジュール情報をロードします。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>タスク管理テーブルを検索し、IP アドレス、およびサーバ種別に該当する
     *     レコードを取得します。</li>
     * <li>取得したレコードに BLOB として登録されているタスク、およびスケジュール
     *     情報をオブジェクトとして復元します。</li>
     * <li>復元したタスク、およびスケジュールをリストに格納して返します。
     *     なお、リストに格納されるオブジェクトの型については
     *     jp.co.ntt_f.ops.base.services.timer.persistence.TaskManageBO とします。</li>
     * </ol>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>データベースコネクションの取得、およびトランザクション管理はこのメソッドの
     *     内部で行うため、外部でのトランザクション管理は必要ありません。</li>
     * <li>タスク管理テーブルに該当レコードが存在しない場合は空のリストを返します。</li>
     * </ol>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @param ipAddress IP アドレス
     * @param serverSbt サーバ種別
     * @return ロードしたタスク、およびスケジュール情報を格納したタスク管理情報
     *         ビジネスオブジェクトのリスト
     * @throws TimerServiceException ロードに失敗した場合
     */
    public static List loadTaskManage(int opcSbtCd, String ipAddress, String serverSbt)
        throws TimerServiceException
    {

        TaskManageBO bo = createTaskManageBO(null, ipAddress, serverSbt, null, null);

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(opcSbtCd));
        context.put(TaskManageBO.MAPPING_KEY, bo);

        try {
            IBusinessComponent bc = new TaskManageGetBT(context);
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            throw new TimerServiceException("Task loading was escaped", escEx);
        } catch (BusinessComponentException bizEx) {
            throw new TimerServiceException(bizEx.getMessage(), bizEx);
        }

        return (List)context.get(TaskManageGetBC.MAPPING_KEY);

    }

    /**
     * <p>[概 要] タスク管理テーブルへ新規レコードを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドではトランザクション管理は行いません。</p>
     * @param conn データベースコネクション
     * @param taskId タスク ID
     * @param ipAddress IP アドレス
     * @param serverSbt サーバ種別
     * @param schedulerTask タスク
     * @param scheduleIterator スケジュール情報
     * @throws SQLException 新規レコードの追加に失敗した場合
     */
    public static void insertTaskManage(
        DBConnection conn,
        String taskId,
        String ipAddress,
        String serverSbt,
        AbstractSchedulerTask schedulerTask,
        IScheduleIterator scheduleIterator
    )   throws SQLException
    {

        TaskManageBO bo = createTaskManageBO(
            taskId, ipAddress, serverSbt, schedulerTask, scheduleIterator);

        TaskManageEntryDAO dao = new TaskManageEntryDAO(FUNCTION_NAME, null);
        dao.insert(conn, bo);

    }

    /**
     * <p>[概 要] タスク管理テーブルのレコードを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドではトランザクション管理は行いません。</p>
     * @param conn データベースコネクション
     * @param taskId タスク ID
     * @param schedulerTask タスク
     * @param scheduleIterator スケジュール情報
     * @throws SQLException レコードの更新に失敗した場合
     */
    public static void updateTaskManage(
        DBConnection conn,
        String taskId,
        AbstractSchedulerTask schedulerTask,
        IScheduleIterator scheduleIterator
    )   throws SQLException
    {

        TaskManageBO bo = createTaskManageBO(
            taskId, null, null, schedulerTask, scheduleIterator);

        TaskManageUpdateDAO dao = new TaskManageUpdateDAO(FUNCTION_NAME, null);
        dao.update(conn, bo, true);

    }

    /**
     * <p>[概 要] タスク管理テーブルのレコードを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データベースコネクションの取得、およびトランザクション管理は
     *            このメソッドの内部で行うため、外部でのトランザクション管理は
     *            必要ありません。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @param taskId タスク ID
     * @param schedulerTask タスク
     * @param scheduleIterator スケジュール情報
     */
    public static void updateTaskManage(
        int opcSbtCd,
        String taskId,
        AbstractSchedulerTask schedulerTask,
        IScheduleIterator scheduleIterator
    ) {

        TaskManageBO bo = createTaskManageBO(
            taskId, null, null, schedulerTask, scheduleIterator);

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(opcSbtCd));
        context.put(TaskManageBO.MAPPING_KEY, bo);

        IBusinessComponent bc = new TaskManageUpdateBT(context);

        try {
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            // 何もする必要がない
        } catch (BusinessComponentException bizEx) {
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, null, bizEx);
            logHelper.writeLog();
        }

    }

    /**
     * <p>[概 要] タスク管理テーブルのレコードを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドではトランザクション管理は行いません。</p>
     * @param conn データベースコネクション
     * @param taskId タスク ID
     * @throws SQLException レコードの削除に失敗した場合
     */
    public static void deleteTaskManage(DBConnection conn, String taskId)
        throws SQLException
    {

        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment(HINT_DEL);

        WhereClause where = new WhereClause();
        where.clear();
        where.stringColumn("A_TASK_ID").equal(taskId);

        SimpleSQLExecuter.delete(conn, "E_TASK", where, hint);

    }

    /**
     * <p>[概 要] タスク管理テーブルのレコードを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データベースコネクションの取得、およびトランザクション管理は
     *            このメソッドの内部で行うため、外部でのトランザクション管理は
     *            必要ありません。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @param taskId タスク ID
     */
    public static void deleteTaskManage(int opcSbtCd, String taskId) {

        TaskManageBO bo = createTaskManageBO(taskId, null, null, null, null);

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(opcSbtCd));
        context.put(TaskManageBO.MAPPING_KEY, bo);

        IBusinessComponent bc = new TaskManageDeleteBT(context);

        try {
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            // 何もする必要がない
        } catch (BusinessComponentException bizEx) {
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, null, bizEx);
            logHelper.writeLog();
        }

    }

    /**
     * <p>[概 要] BLOB 列の更新内容を読み取るための入力ストリームを生成します。</p>
     * <p>[詳 細] 指定されたオブジェクトを直列化し、直列化したオブジェクトの
     *            バイトシーケンスから新しい入力ストリームを生成します。</p>
     * <p>[備 考] 例外処理を簡素にするためにストリーム操作で発生した IOException は
     *            SQLException にラップしてからスローします。</p>
     * @param o 直列化可能なオブジェクト
     * @return 直列化されたオブジェクトを読み取ることができるストリーム
     * @throws SQLException ストリームの生成に失敗した場合
     */
    static ByteArrayInputStream createBinaryStream(Serializable o) throws SQLException {

        ByteArrayOutputStream bOut = new ByteArrayOutputStream();
        ObjectOutputStream oOut = null;

        try {
            oOut = new ObjectOutputStream(bOut);

            // オブジェクトを直列化し、そのバイトシーケンスを取得する
            oOut.writeObject(o);
            //CWK2-0089 SI3 追加行
            oOut.reset();

            // オブジェクトのバイトシーケンスを読み込む入力ストリームを返す
            return new ByteArrayInputStream(bOut.toByteArray());
        } catch (IOException ioEx) {
            SQLException sqlEx = createSQLException(
                "encountered a serialization error", ioEx);
            throw sqlEx;
        } finally {
            if (oOut != null) {
                try {
                    oOut.close();
                } catch (IOException closeEx) {
                    SQLException sqlEx = createSQLException(
                        "encountered an output stream closing error", closeEx);
                    throw sqlEx;
                }
            }
        }

    }

    /**
     * <p>[概 要] BLOB 列の内容からオブジェクトを生成して返します。</p>
     * <p>[詳 細] 指定された BLOB オブジェクトから直列化されたオブジェクトのバイト
     *            シーケンスを取得し、そのバイトシーケンスから復元したオブジェクトを
     *            返します。</p>
     * <p>[備 考] 例外処理を簡素にするためにストリーム操作で発生した IOException は
     *            SQLException にラップしてからスローします。</p>
     * @param blob BLOB 列の内容を格納した Blob オブジェクト
     * @return BLOB 列の内容から復元した新しいオブジェクト
     * @throws SQLException オブジェクトの復元に失敗した場合
     */
    static Object deserialize(Blob blob) throws SQLException {

        Object o = null;
        ObjectInputStream oIn = null;

        try {
            // BLOB 列に格納されたバイトシーケンスのサイズを取得する。
            // 本来なら long から int へのキャストは値の切り捨てが発生する可能性が
            // あるので避ける必要があるが、タスクやスケジュール情報のサイズは
            // 最大でも 4K バイト程度なので、値の切り捨てについては特に考慮しない
            int length = (int)blob.length();

            // BLOB 列に格納されたバイトシーケンスを取得する。
            // 前述のコメントと重複するが、タスクやスケジュール情報のサイズは
            // 最大でも 4K バイト程度なので、特に分割読み込みは行わない
            byte[] bytes = blob.getBytes(1L, length);

            // 取得したバイトシーケンスからオブジェクトを復元する
            oIn = new ObjectInputStream(new ByteArrayInputStream(bytes));
            o = oIn.readObject();
        } catch (IOException ioEx) {
            SQLException sqlEx = createSQLException(
                "encountered a deserialization error", ioEx);
            throw sqlEx;
        } catch (ClassNotFoundException classEx) {
            SQLException sqlEx = createSQLException(
                "encountered a runtime environment error", classEx);
            throw sqlEx;
        } finally {
            if (oIn != null) {
                try {
                    oIn.close();
                } catch (IOException closeEx) {
                    SQLException sqlEx = createSQLException(
                        "encountered an input stream closing error", closeEx);
                    throw sqlEx;
                }
            }
        }

        return o;

    }

    /**
     * <p>[概 要] タスク管理情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param taskId タスク ID
     * @param ipAddress IP アドレス
     * @param serverSbt サーバ種別
     * @param schedulerTask タスク
     * @param scheduleIterator スケジュール情報
     * @return 新しいタスク管理情報のインスタンス
     */
    private static TaskManageBO createTaskManageBO(
        String taskId,
        String ipAddress,
        String serverSbt,
        AbstractSchedulerTask schedulerTask,
        IScheduleIterator scheduleIterator
    ) {

        TaskManageBO bo = new TaskManageBO();

        bo.setTaskId(taskId);
        bo.setIpAddress(ipAddress);
        bo.setServerSbt(serverSbt);
        bo.setSchedulerTask(schedulerTask);
        bo.setScheduleIterator(scheduleIterator);
        bo.setRecUpdateId(REC_UPDATE_ID);

        return bo;

    }

    /**
     * <p>[概 要] 指定された詳細メッセージと原因から新しい SQLException を構築します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 詳細メッセージ
     * @param cause 原因
     * @return 指定された詳細メッセージと原因を持つ SQLException
     */
    private static SQLException createSQLException(
        String message,
        Throwable cause
    ) {

        SQLException sqlEx = new SQLException(message);
        sqlEx.initCause(cause);

        return sqlEx;

    }

}

/*
 * $Log: TaskPersistenceUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
