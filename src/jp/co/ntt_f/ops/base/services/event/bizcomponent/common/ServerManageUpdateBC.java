package jp.co.ntt_f.ops.base.services.event.bizcomponent.common;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;

/**
 * <p>[概 要] サーバ状態フラグ更新処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] コンテキストの設定内容に基づいてサーバ管理テーブルのサーバ状態フラグを
 *            更新します。このビジネスコンポーネントが依存するコンテキストの設定内容に
 *            ついては以下を参照して下さい。</p>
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
 *         <td>更新対象となるサーバの IP アドレス</td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.SERVER_SBT_KEY</td>
 *         <td>String</td>
 *         <td>更新対象となるサーバのサーバ種別</td>
 *     </tr>
 *     <tr>
 *         <td>ServerManageUpdateBC.SVR_JOTAI_FLG_KEY</td>
 *         <td>String</td>
 *         <td>サーバ状態フラグに設定する値</td>
 *     </tr>
 * </table>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ServerManageUpdateBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerManageUpdateBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにサーバ状態フラグをマップするためのキーです。
     */
    public static final String SVR_JOTAI_FLG_KEY = "SVR_JOTAI_FLG_KEY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サーバ状態フラグ更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHintComment("ServerManageUpdateBC");

    /**
     * レコード更新者 ID です。
     */
    private static final String REC_UPDATE_ID = "J0206";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ServerManageUpdateBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public ServerManageUpdateBC(BusinessComponentContext context) {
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
     * <p>[概 要] サーバ状態フラグ更新処理を実行します。</p>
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

        // コンテキストから更新条件、および更新内容を取得する
        String ipAddress = (String)context.get(HOST_ADDRESS_KEY);
        String serverSbt = (String)context.get(SERVER_SBT_KEY);
        String svrJotaiFlg = (String)context.get(SVR_JOTAI_FLG_KEY);

        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment(HINT);

        UpdateClause update = new UpdateClause();
        update.clear();
        update.intColumn("A_SVR_JOTAI_FLG").setValue(Integer.parseInt(svrJotaiFlg));
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(REC_UPDATE_ID);

        WhereClause where = new WhereClause();
        where.clear();
        where.stringColumn("A_IP_ADDRESS").equal(ipAddress);
        where.stringColumn("A_SERVER_SBT").equal(serverSbt);

        try {
            // サーバ管理テーブルのサーバ状態フラグを更新する
            SimpleSQLExecuter.update(conn, "E_SERVER", update, where, hint, true);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

    }

}

/*
 * $Log: ServerManageUpdateBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
