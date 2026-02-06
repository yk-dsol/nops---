package jp.co.ntt_f.ops.base.services.event.bizcomponent.switching;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.healthcheck.ServerHealthCheckManager;
import jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent.SecondaryServerInfoBO;

/**
 * <p>[概 要] プライマリサーバ変更処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] コンテキスト、およびシステム定数マップの設定内容に基づいて、
 *            サーバ間ヘルスチェックマネージャへプライマリサーバ変更を要求します。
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
 *         <td>PrimaryServerChangeBC.SWITCH_OVER_FLG_KEY</td>
 *         <td>String</td>
 *         <td>サーバ引継処理フラグです。このビジネスコンポーネントを「サーバ引継処理」の
 *             一環として実行する場合は &quot;true&quot;、「サーバ復旧処理」の一環として
 *             実行する場合は &quot;false&quot; となります。</td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.HOST_ADDRESS_KEY</td>
 *         <td>String</td>
 *         <td>障害サーバの IP アドレス</td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.HOST_NAME_KEY</td>
 *         <td>String</td>
 *         <td>障害サーバのホスト名</td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.SERVER_SBT_KEY</td>
 *         <td>String</td>
 *         <td>障害サーバのサーバ種別</td>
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
 *         <td>AdhocConfigMapKeys.HOST_NAME</td>
 *         <td>String</td>
 *         <td>自ホストのホスト名</td>
 *     </tr>
 *     <tr>
 *         <td>AdhocConfigMapKeys.SERVER_SBT</td>
 *         <td>String</td>
 *         <td>自ホストのサーバ種別</td>
 *     </tr>
 * </table>
 * <br>
 * <b>SWITCH_OVER_FLG_KEY について</b>
 * <p>このパラメータはサーバ間ヘルスチェックマネージャのプライマリサーバ変更 API の
 *    引数となる「セカンダリサーバ」をどのサーバとするかを決定するために使用します。
 *    詳細については以下を参照して下さい。</p>
 * <ol type="1">
 * <li>サーバ引継処理でプライマリサーバを変更する場合、新しいプライマリサーバは
 *     「障害サーバにとってのプライマリサーバ」となります。このため、コンテキストに
 *     設定されている障害サーバがセカンダリサーバとなります。</li>
 * <li>サーバ復旧処理でプライマリサーバを変更する場合、新しいプライマリサーバは
 *     「自ホストにとってのプライマリサーバ」となります。このため、自ホストが
 *     セカンダリサーバとなります。なお、自ホストに関する情報はシステム定数マップに
 *     あらかじめ設定されています。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class PrimaryServerChangeBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PrimaryServerChangeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ引継処理フラグをコンテキストにマップするためのキーです。
     */
    public static final String SWITCH_OVER_FLG_KEY = "SWITCH_OVER_FLG_KEY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "プライマリサーバ変更処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PrimaryServerChangeBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public PrimaryServerChangeBC(BusinessComponentContext context) {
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
     * <p>[概 要] プライマリサーバ変更処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        // コンテキストからサーバ引継処理フラグを取得する
        String s = (String)context.get(SWITCH_OVER_FLG_KEY);
        boolean calledBySwitchOverProcess = Boolean.valueOf(s).booleanValue();

        String ipAddress = null;
        String hostName = null;
        String serverSbt = null;

        if (calledBySwitchOverProcess) {
            // サーバ引継処理から実行された場合はコンテキストに設定されている
            // 障害サーバをセカンダリサーバとする
            ipAddress = (String)context.get(HOST_ADDRESS_KEY);
            hostName = (String)context.get(HOST_NAME_KEY);
            serverSbt = (String)context.get(SERVER_SBT_KEY);
        } else {
            // サーバ復旧処理から実行された場合は自ホストをセカンダリサーバとする
            ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
            hostName = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_NAME);
            serverSbt = AdhocConfigMap.get(AdhocConfigMapKeys.SERVER_SBT);
        }

        // セカンダリサーバ情報を編集する
        SecondaryServerInfoBO newSecondaryServer = new SecondaryServerInfoBO();
        newSecondaryServer.setIpAddress(ipAddress);
        newSecondaryServer.setHostNm(hostName);
        newSecondaryServer.setServerSbt(serverSbt);

        // サーバ間ヘルスチェックマネージャに対してプライマリサーバ変更を要求する
        ServerHealthCheckManager manager = ServerHealthCheckManager.getInstance();
        manager.changePrimaryServer(newSecondaryServer);

    }

}

/*
 * $Log: PrimaryServerChangeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
