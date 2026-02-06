package jp.co.ntt_f.ops.common.util.db;

import java.sql.PreparedStatement;
import java.sql.SQLException;
//III-V1-4 対応 追加開始
import java.sql.ResultSet;
//III-V1-4 対応 追加終了

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] DBLINKのセッションをクローズするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/15 III-V1-4 対応。
 *           2017/06/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 大藪 有理
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 */
public final class AlterSessionCloseDblinkDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlterSessionCloseDblinkDAO.java,v 1.3 2017/06/23 07:45:45 t.tagashira Exp $";

    /**
     * DBLINKセッションクローズ用SQLです。
     */
    private static final String ALTER_SESSION = "ALTER SESSION CLOSE DATABASE LINK ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AlterSessionCloseDblinkDAO() {
    }

    /**
     * <p>[概 要] DBLINKのセッションクローズを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] トランザクション内でDBLINKを使用した場合は、必ず当メソッドを実行してください。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param functionName 機能名
     * @param userId ユーザID
     * @param conn DBコネクション
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static void execute(String functionName, String userId, DBConnection conn)
        throws SQLException {

        PreparedStatement ps = null;
        //III-V1-4 対応 追加開始
        ResultSet rs = null;
        //III-V1-4 対応 追加終了

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // III-V1-5-1 修正行
        //String dblinkName = dscProxy.getEastAndWestDbLinkName();
        String dblinkName = conn.getDbLinkName();

        try {
            ps = conn.prepareStatement(ALTER_SESSION + dblinkName);
            //III-V1-4 対応 変更開始
            //ps.executeQuery();
            rs = ps.executeQuery();
            //III-V1-4 対応 変更終了
        } finally {
            //III-V1-4 対応 追加開始
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(functionName);
                    logHelper.setUserId(userId);
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(e);
                    logHelper.writeLog();
                }
            }
            //III-V1-4 対応 追加終了
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(functionName);
                    logHelper.setUserId(userId);
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(e);
                    logHelper.writeLog();
                }
            }
        }
    }
}

/*
 * $Log: AlterSessionCloseDblinkDAO.java,v $
 * Revision 1.3  2017/06/23 07:45:45  t.tagashira
 * コーディング完了
 * DBLink名が2個取得可能となったため、コネクションから適正なDBLink名を取得するように処理を修正
 *
 */