package jp.co.ntt_f.ops.mediation.bizcomponent.base.monitorserverget;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.ServerInfo;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
//CWK2-0061FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;

//CWK2-0061FC2 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;

/**
 * <p>[概 要] 接続先監視サーバ取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 接続先監視サーバ取得処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0061FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/08/01 重井 真 CWK2-0061FC2 メッセージ種別変更
 */
public final class MonitorServerGetBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorServerGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 接続先監視サーバ情報をコンテキストにマップする際のキーです。
     */
    public static final String SERVER_INFO = "MONITOR_SERVER_INFO";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "接続先監視サーバ取得処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorServerGetBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public MonitorServerGetBC(BusinessComponentContext context) {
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
     * <p>[概 要] 接続先監視サーバ取得処理を実行します。</p>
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

        String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);

        // 通常時の接続先となる監視サーバを取得する
        ServerManageInfoBO ordinaryServer = getOrdinaryServer(conn, ipAddress);

        if (ordinaryServer == null) {
            //CWK2-0061FC2 修正開始
            // 通常時の接続先を取得できない場合はシステム異常ログを出力する
            //writeErrorLog();
            writeFatalErrorLog();
            //CWK2-0061FC2 修正終了
            throw new EscapeBusinessComponentException();
        }

        ServerInfo serverInfo = new ServerInfo();

        if (ordinaryServer.isSvrJotaiFlgNormal()) {
            // 監視サーバの状態が正常であれば通常時の接続先が今回の接続先となる
            serverInfo.setIpAddress(ordinaryServer.getIpAddress());
            serverInfo.setHostName(ordinaryServer.getHostNm());
        } else {
            // 監視サーバの状態が異常であれば、監視サーバの代替サーバの中から
            // 接続可能な監視サーバを取得する
            ServerManageInfoBO availableServer
                = getAvailableServer(conn, ordinaryServer.getServermId());

            if (availableServer == null) {
                // 接続可能な監視サーバを取得できない場合はシステム異常ログを出力する
                //CWK2-0061FC2 修正行
                //writeErrorLog();
                writeFatalErrorLog();
                throw new EscapeBusinessComponentException();
            }

            // 接続可能な監視サーバが存在すればその監視サーバが今回の接続先となる
            serverInfo.setIpAddress(availableServer.getIpAddress());
            serverInfo.setHostName(availableServer.getHostNm());
        }

        // 接続先となる監視サーバの情報を処理結果としてコンテキストに設定する
        context.put(SERVER_INFO, serverInfo);

    }

    /**
     * <p>[概 要] 通常時の接続先となる監視サーバを取得します。</p>
     * <p>[詳 細] サーバ管理テーブルを検索し、自ホストに対応するレコードに登録されている
     *            接続先サーバ管理 ID から監視サーバの情報を取得します。</p>
     * <p>[備 考] 監視サーバの情報を取得できなかった場合は null を返します。</p>
     * @param conn データベースコネクション
     * @param ipAddress 通信サーバの IP アドレス
     * @return 通常時の接続先となる監視サーバの情報を格納したビジネスオブジェクト
     * @throws BusinessComponentException データベースアクセスエラーが発生した場合
     */
    private ServerManageInfoBO getOrdinaryServer(
        DBConnection conn,
        String ipAddress
    )   throws BusinessComponentException
    {

        // ビジネスオブジェクトにサーバ管理テーブルの検索条件を設定する
        ServerManageInfoBO condition = new ServerManageInfoBO();
        condition.setIpAddress(ipAddress);
        condition.setServerSbt(ServerSbtConstants.MEDIATION);

        ISelectDataAccessObject dao = new OrdinaryMonitorServerGetDAO();

        List list = null;

        // サーバ管理テーブルを検索する
        try {
            list = (List)dao.select(conn, condition);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        ServerManageInfoBO result = null;

        if (list.size() > 0) {
            // 検索結果は最大 1 件しか返らないのでイテレートは不要である
            result = (ServerManageInfoBO)list.get(0);
        }

        return result;

    }

    /**
     * <p>[概 要] 接続可能な監視サーバを取得します。</p>
     * <p>[詳 細] サーバ管理テーブルを検索し、通常時の接続先となる監視サーバの
     *            代替サーバの中から、接続可能な監視サーバの情報を取得します。</p>
     * <p>[備 考] 監視サーバの情報を取得できなかった場合は null を返します。</p>
     * @param conn データベースコネクション
     * @param servermId 通常時の接続先となる監視サーバのサーバ管理 ID
     * @return 接続可能な監視サーバの情報を格納したビジネスオブジェクト
     * @throws BusinessComponentException データベースアクセスエラーが発生した場合
     */
    private ServerManageInfoBO getAvailableServer(
        DBConnection conn,
        long servermId
    )   throws BusinessComponentException
    {

        // ビジネスオブジェクトにサーバ管理テーブルの検索条件を設定する
        ServerManageInfoBO condition = new ServerManageInfoBO();
        condition.setServermId(servermId);
        condition.setSubId(servermId);
        condition.setSvrJotaiFlg(SvrJotaiFlgConstants.NORMAL);

        ISelectDataAccessObject dao = new AvailableMonitorServerGetDAO();

        List list = null;

        // サーバ管理テーブルを検索する
        try {
            list = (List)dao.select(conn, condition);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        ServerManageInfoBO result = null;

        if (list.size() > 0) {
            // 検索結果は最大 1 件しか返らないのでイテレートは不要である
            result = (ServerManageInfoBO)list.get(0);
        }

        return result;

    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 接続先となる監視サーバが存在しない場合の処理異常ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0061FC2 対応により削除。</p>
     */
    //private void writeErrorLog() {
    //
    //    ErrorLogHelper logHelper = new ErrorLogHelper();
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setMessageId("LJ01006");
    //    logHelper.writeLog();
    //
    //}

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 接続先となる監視サーバが存在しない場合のシステム異常ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0061FC2 対応により追加。</p>
     */
    private void writeFatalErrorLog() {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId("LJ01006");
        logHelper.writeLog();

    }

}

/*
 * $Log: MonitorServerGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
