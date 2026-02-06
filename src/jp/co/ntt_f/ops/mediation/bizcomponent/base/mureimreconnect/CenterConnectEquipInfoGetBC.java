package jp.co.ntt_f.ops.mediation.bizcomponent.base.mureimreconnect;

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
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;

/**
 * <p>[概 要] センタ接続装置情報取得処理です。</p>
 * <p>[詳 細] doMain メソッドのメソッド説明を参照して下さい。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class CenterConnectEquipInfoGetBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CenterConnectEquipInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置情報取得処理";

    /**
     * SELECT 文のヒント句です。
     */
    private static final String HINT_CLAUSE
        = DBUtil.createSelHintComment("CenterConnectEquipInfoGetBC");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CenterConnectEquipInfoGetBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CenterConnectEquipInfoGetBC(BusinessComponentContext context) {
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
     * <p>[概 要] センタ接続装置情報取得処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>コンテキストに設定されている MURE/IMRE 共通情報から MURE/IMRE の
     *     IP アドレスを取得します。</li>
     * <li>MURE/IMRE の IP アドレスをキーにセンタ接続装置テーブルを検索し、
     *     センタ接続装置 ID を取得します。</li>
     * <li>取得したセンタ接続装置 ID をコンテキストに設定されている MURE/IMRE
     *     共通情報へ設定します。</li>
     * </ol>
     * <p>[備 考] センタ接続装置テーブルに同じ IP アドレスを持つレコードが
     *            複数存在する場合はエラーログを出力し、EscapeBusinessComponentException
     *            をスローします。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        MureCommonInfo info
            = (MureCommonInfo)context.get(MureCommonInfo.BINDING_KEY);

        SelectClause selClause = new SelectClause();
        WhereClause whereClause = new WhereClause();
        OrderByClause orderClause = new OrderByClause();
        HintClause hintClause = new HintClause();

        selClause.clear();
        whereClause.clear();
        orderClause.clear();
        hintClause.clear();

        selClause.column("A_CENTER_DIV_ID");

        whereClause.stringColumn("A_IP_ADDRESS").equal(info.getIpAddress());
        whereClause.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        hintClause.setComment(HINT_CLAUSE);

        Collection records = null;

        try {
            records = SimpleSQLExecuter.select(
                conn, "E_CENTER_DIV", selClause, whereClause, orderClause, hintClause);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        int size = records.size();

        if (size == 1) {
            Iterator it = records.iterator();
            Map record = (Map)it.next();
            info.setCenterDivId(((String)record.get("A_CENTER_DIV_ID")).trim());
        } else if (size > 0) {
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LJ01004");
            logHelper.setMessageValues(new String[] {info.getPathInfo().toString()});
            logHelper.writeLog();
            throw new EscapeBusinessComponentException();
        }

    }

}

/*
 * $Log: CenterConnectEquipInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
