package jp.co.ntt_f.ops.base.services.timer.persistence;

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;

/**
 * <p>[概 要] タスク管理テーブルに新規レコードを追加します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class TaskManageEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaskManageEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TaskManageEntryDAO");

    /**
     * SQL 文です。
     */
    private static final String SQL
        = "INSERT "
        + HINT + " "
        + "INTO E_TASK ("
        + "A_TASK_ID, "
        + "A_IP_ADDRESS, "
        + "A_SERVER_SBT, "
        + "A_TASK, "
        + "A_SCHEDULE, "
        + "A_REC_TIMESTAMP, "
        + "A_REC_UPDATE_ID"
        + ") VALUES ("
        + "?, ?, ?, ?, ?, SYSDATE, ?"
        + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     * @param functionName 実行機能名
     * @param userId ユーザ ID
     */
    TaskManageEntryDAO(String functionName, String userId) {
        super(functionName, userId);
    }

    /**
     * <p>[概 要] 実行する SQL 文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL 文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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
        ps.setString(index++, concreteBO.getTaskId());
        ps.setString(index++, concreteBO.getIpAddress());
        ps.setString(index++, concreteBO.getServerSbt());
        ps.setBinaryStream(index++, schedulerTaskIn, schedulerTaskIn.available());
        ps.setBinaryStream(index++, scheduleIteratorIn, scheduleIteratorIn.available());
        ps.setString(index++, concreteBO.getRecUpdateId());

        return ps;

    }

}

/*
 * $Log: TaskManageEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
