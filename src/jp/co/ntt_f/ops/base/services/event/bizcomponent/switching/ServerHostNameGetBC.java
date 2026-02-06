package jp.co.ntt_f.ops.base.services.event.bizcomponent.switching;

import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;

/**
 * <p>[概 要] 復旧サーバ名取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] コンテキストの設定内容に基づいてサーバ管理テーブルのホスト名を
 *            取得します。このビジネスコンポーネントが依存するコンテキストの
 *            設定内容については以下を参照して下さい。</p>
 * <b>このビジネスコンポーネントが依存するコンテキストの設定内容</b>
 * <table border="1" width="95%">
 *     <tr>
 *         <th width="40%">キー</th>
 *         <th width="15%">値の型</th>
 *         <th>値の説明</th>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.DB_CONNECTION_KEY</td>
 *         <td>DBConnection</td>
 *         <td>SQL 文を実行するためのデータベースコネクション</td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.HOST_ADDRESS_KEY</td>
 *         <td>String</td>
 *         <td>復旧サーバの IP アドレス</td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.SERVER_SBT_KEY</td>
 *         <td>String</td>
 *         <td>復旧サーバのサーバ種別</td>
 *     </tr>
 * </table>
 * <p>また、このビジネスコンポーネントを実行すると以下の内容がコンテキストに
 *    追加されます。</p>
 * <b>このビジネスコンポーネントがコンテキストへ追加する内容</b>
 * <table border="1" width="95%">
 *     <tr>
 *         <th width="40%">キー</th>
 *         <th width="15%">値の型</th>
 *         <th>値の説明</th>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.HOST_NAME_KEY</td>
 *         <td>Integer</td>
 *         <td>復旧サーバのホスト名</td>
 *     </tr>
 * </table>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ServerHostNameGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerHostNameGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "復旧サーバ名取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHintComment("ServerHostNameGetBC");

    /**
     * ログに出力するサーバ管理テーブルのテーブル名です。
     */
    private static final String TABLE_NAME = "E_SERVER";

    /**
     * ログに出力するサーバ管理テーブルの検索キーの書式です。
     */
    private static final String KEYS_FORMAT
        = "A_IP_ADDRESS = {0}"
        + ", A_SERVER_SBT = {1}";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ServerHostNameGetBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public ServerHostNameGetBC(BusinessComponentContext context) {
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
     * <p>[概 要] 復旧サーバ名取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // コンテキストから検索条件を取得する
        String ipAddress = (String)context.get(HOST_ADDRESS_KEY);
        String serverSbt = (String)context.get(SERVER_SBT_KEY);

        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment(HINT);

        SelectClause select = new SelectClause();
        select.clear();
        select.column("A_HOST_NM");

        WhereClause where = new WhereClause();
        where.clear();
        where.stringColumn("A_IP_ADDRESS").equal(ipAddress);
        where.stringColumn("A_SERVER_SBT").equal(serverSbt);

        Iterator it = null;

        try {
            // サーバ管理テーブルからホスト名を取得する
            it = SimpleSQLExecuter.select(conn, "E_SERVER", select, where, hint).iterator();
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // ホスト名を取得できない場合はデータ設定ミスなので、処理異常ログを
        // 出力して例外をスローする
        if (!it.hasNext()) {
            String keys = MessageFormat.format(
                KEYS_FORMAT, new Object[] {ipAddress, serverSbt});

            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LZ00108");
            logHelper.setMessageValues(new String[] {TABLE_NAME, keys});
            logHelper.writeLog();

            throw new EscapeBusinessComponentException();
        }

        // 取得したホスト名をコンテキストに追加する
        context.put(HOST_NAME_KEY, ((Map)it.next()).get("A_HOST_NM"));

    }

}

/*
 * $Log: ServerHostNameGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
