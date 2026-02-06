package jp.co.ntt_f.ops.base.services.event.bizcomponent.severe;

import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.rmi.severe.SevereDestructionContextConstants;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;

/**
 * <p>[概 要] 被災サーバ情報取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] コンテキスト、およびシステム定数マップの設定内容に基づいて
 *            サーバ管理テーブルから被災サーバに関する情報を取得します。
 *            このビジネスコンポーネントが依存するコンテキスト、および
 *            システム定数マップの設定内容については以下を参照して下さい。</p>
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
 * </table>
 * <br>
 * <b>このビジネスコンポーネントが依存するシステム定数マップの設定内容</b>
 * <table border="1" width="95%">
 *     <tr>
 *         <th width="40%">キー</th>
 *         <th width="15%">値の型</th>
 *         <th>値の説明</th>
 *     </tr>
 *     <tr>
 *         <td>AdhocConfigMapKeys.HOST_ADDRESS</td>
 *         <td>String</td>
 *         <td>自ホストの IP アドレス</td>
 *     </tr>
 *     <tr>
 *         <td>AdhocConfigMapKeys.SERVER_SBT</td>
 *         <td>String</td>
 *         <td>自ホストのサーバ種別</td>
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
 *         <td>DisasterServerInfoBO.MAPPING_KEY</td>
 *         <td>List</td>
 *         <td>被災サーバ情報オブジェクトを格納したリスト</td>
 *     </tr>
 * </table>
 * <p>[備 考] 激甚センタ側でサーバ障害が発生している場合、自ホストが代替すべき
 *            被災サーバは、あらかじめサーバ管理テーブルで関連付けられたサーバ
 *            だけではなく、現在自ホストが代替している障害サーバに関連付けられた
 *            被災サーバも含めなければなりません。
 *            このビジネスコンポーネントでは上記を踏まえて、自ホストが代替すべき
 *            全ての被災サーバに関する情報を取得するため、コンテキストには必ず
 *            リストが追加される点に注意して下さい。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class DisasterServerGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DisasterServerGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "被災サーバ情報取得処理";

    /**
     * ログに出力するサーバ管理テーブルのテーブル名です。
     */
    private static final String TABLE_NAME = "E_SERVER";

    /**
     * ログに出力するサーバ管理テーブルの検索キーの書式です。
     */
    private static final String KEYS_FORMAT
        = "A_IP_ADDRESS = {0}"
        + ", A_SERVER_SBT = {1}"
        + ", A_SVR_JOTAI_FLG = " + SvrJotaiFlgConstants.TROUBLE;

    /**
     * ユーザ ID です。
     */
    private final String userId;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DisasterServerGetBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public DisasterServerGetBC(BusinessComponentContext context) {

        super(context);

        if (context != null) {
            userId = (String)context.get(SevereDestructionContextConstants.USER_ID_KEY);
        } else {
            userId = null;
        }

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
     * <p>[概 要] 被災サーバ情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        // 激甚切替・切戻対象となる被災サーバの情報を取得する
        List disasterServers = getDisasterServers(context);

        // 取得した被災サーバの情報をコンテキストへ追加する
        context.put(DisasterServerInfoBO.MAPPING_KEY, disasterServers);

    }

    /**
     * <p>[概 要] 激甚切替・切戻対象となる被災サーバを取得します。</p>
     * <p>[詳 細] サーバ管理テーブルを検索し、自ホストが代替すべき全ての被災サーバを
     *            取得します。</p>
     * <p>[備 考] 被災サーバが存在しない場合は例外をスローします。</p>
     * @param context コンテキスト
     * @return 被災サーバ情報オブジェクトを格納したリスト
     * @throws BusinessComponentException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 被災サーバが存在しない場合
     */
    private List getDisasterServers(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 自ホストの情報はシステム定数マップから取得する
        String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        String serverSbt = AdhocConfigMap.get(AdhocConfigMapKeys.SERVER_SBT);

        // サーバ管理テーブルの検索条件を編集する
        DisasterServerInfoBO conditionBO = new DisasterServerInfoBO();
        conditionBO.setIpAddress(ipAddress);
        conditionBO.setServerSbt(serverSbt);

        ISelectDataAccessObject dao = new DisasterServerGetDAO(FUNCTION_NAME, userId);

        List rows = null;

        try {
            // サーバ管理テーブルを検索する
            rows = (List)dao.select(conn, conditionBO);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // サーバ管理テーブルに該当レコードが存在しない場合はデータ設定ミスなので
        // 処理異常ログを出力して例外をスローする
        if (rows.size() == 0) {
            String keys = MessageFormat.format(
                KEYS_FORMAT, new Object[] {ipAddress, serverSbt});

            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(userId);
            logHelper.setMessageId("LZ00108");
            logHelper.setMessageValues(new String[] {TABLE_NAME, keys});
            logHelper.writeLog();

            throw new EscapeBusinessComponentException();
        }

        return rows;

    }

}

/*
 * $Log: DisasterServerGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
