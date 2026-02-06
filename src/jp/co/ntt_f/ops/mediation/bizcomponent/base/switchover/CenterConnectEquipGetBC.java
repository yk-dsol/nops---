package jp.co.ntt_f.ops.mediation.bizcomponent.base.switchover;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;

/**
 * <p>[概 要] センタ接続装置取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] コンテキストの設定内容に基づいて、切替対象となるセンタ接続装置を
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
 *         <td>障害サーバの IP アドレス</td>
 *     </tr>
 * </table>
 * <p>また、このビジネスコンポーネントを実行すると以下の内容がコンテキストに
 *    追加されます。</p>
 * <b>このビジネスコンポーネントがコンテキストへ追加する内容</b>
 * <table border="1" width="95%">
 *     <tr>
 *         <th>キー</th>
 *         <th width="10%">値の型</th>
 *         <th>値の説明</th>
 *     </tr>
 *     <tr>
 *         <td>CenterConnectEquipGetBO.MAPPING_KEY</td>
 *         <td>List</td>
 *         <td>センタ接続装置取得処理のビジネスオブジェクトを格納したリスト</td>
 *     </tr>
 * </table>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class CenterConnectEquipGetBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CenterConnectEquipGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置取得処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CenterConnectEquipGetBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CenterConnectEquipGetBC(BusinessComponentContext context) {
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
     * <p>[概 要] センタ接続装置取得処理を実行します。</p>
     * <p>[詳 細] センタ接続装置・通信サーバ管理テーブルを検索し、障害サーバに
     *            接続されていたセンタ接続装置を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        String hostAddress = (String)context.get(HOST_ADDRESS_KEY);

        // センタ接続装置・通信サーバ管理テーブルの検索条件を設定する
        CenterConnectEquipGetBO bo = new CenterConnectEquipGetBO();
        bo.setIpAddress(hostAddress);

        List rows = null;

        ISelectDataAccessObject dao
            = new CenterConnectEquipGetDAO(FUNCTION_NAME, null);

        try {
            // センタ接続装置・通信サーバ管理テーブルを検索する
            rows = (List)dao.select(conn, bo);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        context.put(CenterConnectEquipGetBO.MAPPING_KEY, rows);

    }

}

/*
 * $Log: CenterConnectEquipGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
