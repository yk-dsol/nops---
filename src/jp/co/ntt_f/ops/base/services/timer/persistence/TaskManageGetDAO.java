package jp.co.ntt_f.ops.base.services.timer.persistence;

import java.sql.Blob;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] 永続化されたタスクとスケジュール情報を取得します。</p>
 * <p>[詳 細] タスク管理テーブルを検索する SQL 文を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class TaskManageGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaskManageGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "TaskManageGetDAO");

    /**
     * SQL 文です。
     */
    private static final String SQL
        = "SELECT "
        + HINT + " "
        + "A_TASK, "
        + "A_SCHEDULE "
        + "FROM "
        + "E_TASK "
        + "WHERE "
        + "A_IP_ADDRESS = ? "
        + "AND "
        + "A_SERVER_SBT = ? "
        + "ORDER BY "
        + "A_TASK_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザ ID
     */
    TaskManageGetDAO(String functionName, String userId) {
        super(functionName, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] タスク管理テーブルを検索する SQL を作成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 文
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

        int index = 1;
        ps.setString(index++, concreteBO.getIpAddress());
        ps.setString(index++, concreteBO.getServerSbt());

        return ps;

    }

    /**
     * <p>[概 要] SQL 実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSet オブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        while (rs.next()) {
            Blob taskBlob = rs.getBlob("A_TASK");
            Blob scheduleBlob = rs.getBlob("A_SCHEDULE");

            AbstractSchedulerTask schedulerTask
                = (AbstractSchedulerTask)TaskPersistenceUtil.deserialize(taskBlob);

            IScheduleIterator scheduleIterator
                = (IScheduleIterator)TaskPersistenceUtil.deserialize(scheduleBlob);

            TaskManageBO row = new TaskManageBO();
            row.setSchedulerTask(schedulerTask);
            row.setScheduleIterator(scheduleIterator);

            list.add(row);
        }

        return list;

    }

}

/*
 * $Log: TaskManageGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
