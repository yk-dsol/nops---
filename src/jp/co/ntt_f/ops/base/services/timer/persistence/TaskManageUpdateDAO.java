package jp.co.ntt_f.ops.base.services.timer.persistence;

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] タスク管理テーブルのレコードを更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class TaskManageUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaskManageUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SELECT 文のヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "TaskManageUpdateDAO");

    /**
     * UPDATE 文のヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "TaskManageUpdateDAO");

    /**
     * SELECT 文です。
     */
    private static final String SQL_SEL
        = "SELECT "
        + HINT_SEL + " "
        + "A_TASK_ID "
        + "FROM E_TASK "
        + "WHERE "
        + "A_TASK_ID = ? "
        + "FOR UPDATE NOWAIT";

    /**
     * UPDATE 文です。
     */
    private static final String SQL_UPD
        = "UPDATE "
        + HINT_UPD + " "
        + "E_TASK SET "
        + "A_TASK = ?, "
        + "A_SCHEDULE = ?, "
        + "A_REC_TIMESTAMP = SYSDATE, "
        + "A_REC_UPDATE_ID = ? "
        + "WHERE "
        + "A_TASK_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザ ID
     */
    TaskManageUpdateDAO(String functionName, String userId) {
        super(functionName, userId);
    }

    /**
     * <p>[概 要] レコードロック用の SQL 文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return レコードロック用の SQL 文
     */
    protected String createLockSql(IBusinessObject bo) {
        return SQL_SEL;
    }

    /**
     * <p>[概 要] レコードロック用の SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatement オブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatement オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(
        PreparedStatement ps,
        IBusinessObject bo
    )   throws SQLException
    {

        TaskManageBO concreteBO = (TaskManageBO)bo;

        int index = 1;
        ps.setString(index++, concreteBO.getTaskId());

        return ps;

    }

    /**
     * <p>[概 要] 実行する SQL 文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL 文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL_UPD;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatement オブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatement オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
        PreparedStatement ps,
        IBusinessObject bo
    )   throws SQLException
    {

        TaskManageBO concreteBO = (TaskManageBO)bo;

        Serializable schedulerTask = (Serializable)concreteBO.getSchedulerTask();
        Serializable scheduleIterator = (Serializable)concreteBO.getScheduleIterator();

        // タスクを直列化し、BLOB 列に値を設定するための入力ストリームを生成する
        ByteArrayInputStream schedulerTaskIn
            = TaskPersistenceUtil.createBinaryStream(schedulerTask);

        // スケジュール情報を直列化し、BLOB 列に値を設定するための入力ストリームを生成する
        ByteArrayInputStream scheduleIteratorIn
            = TaskPersistenceUtil.createBinaryStream(scheduleIterator);

        int index = 1;
        ps.setBinaryStream(index++, schedulerTaskIn, schedulerTaskIn.available());
        ps.setBinaryStream(index++, scheduleIteratorIn, scheduleIteratorIn.available());
        ps.setString(index++, concreteBO.getRecUpdateId());
        ps.setString(index++, concreteBO.getTaskId());

        return ps;

    }

}

/*
 * $Log: TaskManageUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
