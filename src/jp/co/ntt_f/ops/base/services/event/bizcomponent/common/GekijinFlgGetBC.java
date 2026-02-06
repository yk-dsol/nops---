package jp.co.ntt_f.ops.base.services.event.bizcomponent.common;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;

/**
 * <p>[概 要] 激甚状態取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] コンテキストの設定内容に基づいて東西 OPC 状態テーブルの激甚状態を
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
 *         <td>IBusinessComponent.OPC_SBT_CD_KEY</td>
 *         <td>Integer</td>
 *         <td>取得対象となる OPC の東西 OPC 識別 CD</td>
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
 *         <td>IBusinessComponent.GEKIJIN_FLG_KEY</td>
 *         <td>Integer</td>
 *         <td>東西 OPC 状態テーブルから取得した激甚状態</td>
 *     </tr>
 * </table>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class GekijinFlgGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GekijinFlgGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚状態取得処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GekijinFlgGetBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public GekijinFlgGetBC(BusinessComponentContext context) {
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
     * <p>[概 要] 激甚状態取得処理を実行します。</p>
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

        // 東西 OPC 識別 CD は呼び出し元によってあらかじめコンテキストに
        // 設定されているので、それをそのまま使用する
        int opcSbtCd = ((Integer)context.get(OPC_SBT_CD_KEY)).intValue();

        int gekijinFlg = NullValueConstants.INT_NULL;

        // 東西 OPC 状態から激甚状態を取得する。
        try {
            gekijinFlg = OpcStateManager.getGekijinFlg(conn, opcSbtCd);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 取得した激甚状態を処理結果としてコンテキストに設定する
        context.put(GEKIJIN_FLG_KEY, new Integer(gekijinFlg));

    }

}

/*
 * $Log: GekijinFlgGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
