package jp.co.ntt_f.ops.mediation.bizcomponent.base.mureimreconnect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;

/**
 * <p>[概 要] パス状態フラグ取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] コンテキストの設定内容に基づいてセンタ接続装置・通信サーバ管理
 *            テーブルを検索し、パス状態フラグを取得します。</p>
 * <p>このビジネスコンポーネントが依存するコンテキストの設定内容については以下を
 *    参照して下さい。</p>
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
 *         <td>MureCommonInfo.BINDING_KEY</td>
 *         <td>MureCommonInfo</td>
 *         <td>MURE/IMRE 共通情報オブジェクト</td>
 *     </tr>
 * </table>
 * <p>また、このビジネスコンポーネントを実行すると以下の内容が
 *    コンテキストに追加されます。</p>
 * <b>このビジネスコンポーネントがコンテキストへ追加する内容</b>
 * <table border="1" width="95%">
 *     <tr>
 *         <th width="40%">キー</th>
 *         <th width="15%">値の型</th>
 *         <th>値の説明</th>
 *     </tr>
 *     <tr>
 *         <td>PathFlgGetBC.PATH_FLG_KEY</td>
 *         <td>Number</td>
 *         <td>センタ接続装置・通信サーバ管理テーブルから
 *             取得したパス状態フラグ
 *         </td>
 *     </tr>
 * </table>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2005/03/01 重井 真 CWK2-0135 SI3 バグ修正
 */
public final class PathFlgGetBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PathFlgGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    //CWK2-0135 SI3 追加開始
    /**
     * パス状態フラグをコンテキストに設定する際のキーです。
     */
    public static final String PATH_FLG_KEY = "PATH_FLG_KEY";
    //CWK2-0135 SI3 追加終了

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "パス状態フラグ取得処理";

    /**
     * SELECT 文のヒント句です。
     */
    private static final String HINT_CLAUSE
        = DBUtil.createSelHintComment("PathFlgGetBC");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PathFlgGetBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public PathFlgGetBC(BusinessComponentContext context) {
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
     * <p>[概 要] パス状態フラグ取得処理を実行します。</p>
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

        MureCommonInfo mureInfo
            = (MureCommonInfo)context.get(MureCommonInfo.BINDING_KEY);

        SelectClause selClause = new SelectClause();
        WhereClause whereClause = new WhereClause();
        HintClause hintClause = new HintClause();

        selClause.clear();
        whereClause.clear();
        hintClause.clear();

        selClause.column("A_PATH_FLG");

        whereClause.stringColumn("A_CENTER_DIV_ID").equal(mureInfo.getCenterDivId());

        hintClause.setComment(HINT_CLAUSE);

        Collection records = null;

        try {
            records = SimpleSQLExecuter.select(
                conn, "E_CENT_TUSIN", selClause, whereClause, hintClause);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        int size = records.size();

        // センタ接続装置・通信サーバ管理テーブルのユニークインデックスである
        // センタ接続装置 ID で検索するので、該当レコードの件数は常に0、または
        // 1 のどちらかとなる
        if (size == 1) {
            Iterator it = records.iterator();
            Map record = (Map)it.next();
            BigDecimal pathFlg = (BigDecimal)record.get("A_PATH_FLG");
            //CWK2-0135 SI3 修正行
            //mureInfo.setPathFlg(pathFlg.intValue());
            context.put(PATH_FLG_KEY, pathFlg);
        } else {
            // 該当レコードが存在しない場合は切断中とみなす
            //CWK2-0135 SI3 修正行
            //mureInfo.setPathFlg(PathFlgConstants.DISCONNECT);
            context.put(PATH_FLG_KEY, new Integer(PathFlgConstants.DISCONNECT));
        }

    }

}

/*
 * $Log: PathFlgGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
