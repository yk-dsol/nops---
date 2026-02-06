package jp.co.ntt_f.ops.mediation.bizcomponent.base.measserverget;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.ServerInfo;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0063FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;

//CWK2-0063FC2 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;

/**
 * <p>[概 要] 接続先計測情報収集サーバ取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 接続先計測情報収集サーバ取得処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] CWK2-0063FC2 対応。<br>
 *            2017/07/10 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 重井 真
 * @author 2006/08/02 重井 真 CWK2-0063FC2 メッセージ種別変更
 * @author 2017/07/10 陳 ろ III-V1-5-1 変更。
 */
public final class MeasServerGetBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasServerGetBC.java,v 1.2 2017/07/10 04:40:31 chin Exp $";

    /**
     * 接続先計測情報収集サーバ情報をコンテキストにマップする際のキーです。
     */
    public static final String SERVER_INFO = "MEAS_SERVER_INFO";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "接続先計測情報収集サーバ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHintComment("MeasServerGetBC");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasServerGetBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public MeasServerGetBC(BusinessComponentContext context) {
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
     * <p>[概 要] 接続先計測情報収集サーバ取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // III-V1-5-1 変更開始
        //Integer opcSbtCd = (Integer)context.get(OPC_SBT_CD_KEY);
        int opcSbtCd = NullValueConstants.INT_NULL;
        try {
            // サーバ管理検索のため、自サーバの東西OPC識別CDを取得
            opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
        } catch (SQLException e1) {
            throw new BusinessComponentException(e1.getMessage(), e1);
        }
        // III-V1-5-1 変更終了

        // 接続先となる計測情報収集サーバの VIP アドレスを取得する
        // III-V1-5-1 変更行
        //String vipAddress = getMeasurementServerAddress(conn, opcSbtCd.intValue());
        String vipAddress = getMeasurementServerAddress(conn, opcSbtCd);

        if (vipAddress == null) {
            //CWK2-0063FC2 修正開始
            // 計測情報収集サーバの VIP アドレスを取得できなかった場合は、
            // システム異常ログを出力してこの処理を中止する
            //ErrorLogHelper logHelper = new ErrorLogHelper();
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            //CWK2-0063FC2 修正終了
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LJ01010");
            logHelper.writeLog();
            throw new EscapeBusinessComponentException();
        }

        ServerInfo serverInfo = new ServerInfo();
        serverInfo.setIpAddress(vipAddress);

        // VIP アドレスからホスト名を取得する。
        // あくまで VIP アドレスに対応するホスト名が欲しいので、サーバ管理テーブルに
        // 設定されているホスト名では用をなさない点に注意
        try {
            InetAddress address = InetAddress.getByName(vipAddress);
            serverInfo.setHostName(address.getHostName());
        } catch (UnknownHostException uhEx) {
            // ホスト名の取得に失敗した場合は VIP アドレスをホスト名とする
            serverInfo.setHostName(vipAddress);
        }

        // 接続先となる計測情報収集サーバの情報を処理結果としてコンテキストに設定する
        context.put(SERVER_INFO, serverInfo);

    }

    /**
     * <p>[概 要] 接続先となる計測情報収集サーバの VIP アドレスを取得します。</p>
     * <p>[詳 細] サーバ管理テーブルを検索し、計測情報収集サーバの VIP アドレスを取得します。</p>
     * <p>[備 考] 計測情報収集サーバの VIP アドレスを取得できなかった場合は
     *            null を返します。</p>
     * @param conn データベースコネクション
     * @param opcSbtCd 東西 OPC 識別 CD
     * @return 計測情報収集サーバの VIP アドレス
     * @throws BusinessComponentException データベースアクセスエラーが発生した場合
     */
    private String getMeasurementServerAddress(
        DBConnection conn,
        int opcSbtCd
    )   throws BusinessComponentException
    {

        SelectClause select = new SelectClause();
        select.clear();
        select.setDistinct(true);
        select.column("A_VIP_ADDRESS");

        WhereClause where = new WhereClause();
        where.clear();
        where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);
        where.stringColumn("A_SERVER_SBT").equal(ServerSbtConstants.MEASUREMENT);
        where.intColumn("A_SVR_JOTAI_FLG").equal(SvrJotaiFlgConstants.NORMAL);

        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment(HINT);

        Iterator it = null;

        try {
            it = SimpleSQLExecuter.select(conn, "E_SERVER", select, where, hint).iterator();
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        String vipAddress = null;

        // 検索結果は常に 1 件しか返らないものとする。
        // 複数件取得できた場合はデータ設定ミスとなるがそれは無視している点に注意
        if (it.hasNext()) {
            Map row = (Map)it.next();
            vipAddress = (String)row.get("A_VIP_ADDRESS");
        }

        return vipAddress;

    }

}

/*
 * $Log: MeasServerGetBC.java,v $
 * Revision 1.2  2017/07/10 04:40:31  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
