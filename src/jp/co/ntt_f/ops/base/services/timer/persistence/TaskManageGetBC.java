package jp.co.ntt_f.ops.base.services.timer.persistence;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;

/**
 * <p>[概 要] タスク管理テーブル取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] タスク管理テーブル取得処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class TaskManageGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaskManageGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * タスク管理テーブルから取得した情報をコンテキストにマッピングするためのキーです。
     */
    static final String MAPPING_KEY = "TaskManageGetBC";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = TimerService.FUNCTION_NAME;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     * @param context コンテキスト
     */
    TaskManageGetBC(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] タスク管理テーブル取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 処理結果として、定数 MAPPING_KEY をキー、タスク管理テーブルから
     *            取得した情報を格納したリストを値とするペアをコンテキストに出力します。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        TaskManageBO bo = (TaskManageBO)context.get(TaskManageBO.MAPPING_KEY);

        TaskManageGetDAO dao = new TaskManageGetDAO(FUNCTION_NAME, null);

        try {
            List list = (List)dao.select(conn, bo);

            // タスク管理テーブルの検索結果をコンテキストにマッピングする
            context.put(MAPPING_KEY, list);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

    }

}

/*
 * $Log: TaskManageGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
