package jp.co.ntt_f.ops.base.services.healthcheck;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.event.NoSuchEventException;
import jp.co.ntt_f.ops.base.services.event.SystemEventManager;
import jp.co.ntt_f.ops.base.services.event.bizcomponent.common.GekijinFlgGetBT;
import jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent.HchkIntervalInfoBO;
import jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent.HealthCheckIntervalGetBT;
import jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent.PrimaryServerGetBT;
import jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent.PrimaryServerInfoBO;
import jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent.SecondaryServerInfoBO;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

//CWK2-0064FC2 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;

/**
 * <p>[概 要] サーバ間ヘルスチェックのためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0064FC2 対応。<br>
 *            CWK2-0065FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/08/04 重井 真 CWK2-0064FC2 メッセージ種別変更
 * @author 2006/08/04 重井 真 CWK2-0065FC2 メッセージ種別変更
 */
final class HealthCheckUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サーバ間ヘルスチェック";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private HealthCheckUtil() {
    }

    /**
     * <p>[概 要] プライマリサーバ情報を取得します。</p>
     * <p>[詳 細] プライマリサーバ情報取得処理を実行し、処理結果を返します。</p>
     * <p>[備 考] プライマリサーバ情報を取得できない場合は null を返します。</p>
     * @param secondaryServerInfo セカンダリサーバ情報
     * @return プライマリサーバ情報
     */
    static PrimaryServerInfoBO getPrimaryServerInfo(
        SecondaryServerInfoBO secondaryServerInfo
    ) {

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(SecondaryServerInfoBO.MAPPING_KEY, secondaryServerInfo);

        IBusinessComponent bc = new PrimaryServerGetBT(context);

        try {
            // プライマリサーバ取得処理を実行する
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            return null;
        } catch (BusinessComponentException bizEx) {
            // システム異常ログを出力する
            writeFatalErrorLog(bc.getFunctionName(), bizEx);
            return null;
        }

        // コンテキストに出力されたプライマリサーバ情報を返す
        return (PrimaryServerInfoBO)context.get(PrimaryServerInfoBO.MAPPING_KEY);

    }

    /**
     * <p>[概 要] ヘルスチェック間隔を取得します。</p>
     * <p>[詳 細] ヘルスチェック間隔取得処理を実行し、処理結果を返します。</p>
     * <p>[備 考] ヘルスチェック間隔を取得できない場合はデフォルト値を返します。</p>
     * @param primaryServerInfo プライマリサーバ情報
     * @return ヘルスチェック間隔
     */
    static HchkIntervalInfoBO getHealthCheckInterval(
        PrimaryServerInfoBO primaryServerInfo
    ) {

        HchkIntervalInfoBO intervalInfo = null;

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(PrimaryServerInfoBO.MAPPING_KEY, primaryServerInfo);

        IBusinessComponent bc = new HealthCheckIntervalGetBT(context);

        try {
            // ヘルスチェック間隔取得処理を実行する
            bc.action();

            // コンテキストに設定されたヘルスチェック間隔を取得する
            intervalInfo = (HchkIntervalInfoBO)context.get(HchkIntervalInfoBO.MAPPING_KEY);
        } catch (EscapeBusinessComponentException escEx) {
            // 何もしない
        } catch (BusinessComponentException bizEx) {
            // システム異常ログを出力する
            writeFatalErrorLog(bc.getFunctionName(), bizEx);
        }

        // ヘルスチェック間隔を取得できない場合はデフォルト値を採用する
        if (intervalInfo == null) {
            intervalInfo = new HchkIntervalInfoBO();
        }

        return intervalInfo;

    }

    /**
     * <p>[概 要] サーバ引継処理を実行します。</p>
     * <p>[詳 細] システムイベントとして定義されたサーバ引継処理を実行します。
     *            なお、サーバ引継処理を実行する際に指定するコンテキストには
     *            以下の情報を設定します。</p>
     * <table border="1" width="95%">
     *     <tr>
     *         <th>パラメータキー</th>
     *         <th>パラメータ値</th>
     *     </tr>
     *     <tr>
     *         <td>IBusinessComponent.OPC_SBT_CD_KEY</td>
     *         <td>プライマリの東西 OPC 識別 CD を設定します。</td>
     *     </tr>
     *     <tr>
     *         <td>IBusinessComponent.HOST_ADDRESS_KEY</td>
     *         <td>プライマリサーバの IP アドレスを設定します。</td>
     *     </tr>
     *     <tr>
     *         <td>IBusinessComponent.GEKIJIN_FLG_KEY</td>
     *         <td>東西 OPC 状態から取得した激甚状態を設定します。</td>
     *     </tr>
     *     <tr>
     *         <td>PrimaryNodeInfoBO.MAPPING_KEY</td>
     *         <td>引数に指定されたプライマリサーバ情報を設定します。</td>
     *     </tr>
     * </table>
     * <p>[備 考] 以下の異常が発生した場合は警告ログを出力します。</p>
     * <ol type="1">
     * <li>激甚状態を取得できない場合</li>
     * <li>サーバ引継処理のイベント ID がシステムイベント機能の設定ファイルに
     *     記述されていない場合</li>
     * <li>サーバ引継処理が完了しなかった場合</li>
     * </ol>
     * @param eventId サーバ引継処理のイベント ID
     * @param primaryServerInfo プライマリサーバ情報
     * @return サーバ引継処理が完了した場合は true、そうでなければ false
     */
    static boolean executeSwitchOverProcess(
        String eventId,
        PrimaryServerInfoBO primaryServerInfo
    ) {

        // 激甚状態を取得する
        int gekijinFlg = getGekijinFlg();

        // 激甚状態を取得できない場合は警告ログを出力して処理を終了する
        if (gekijinFlg == NullValueConstants.INT_NULL) {
            writeWarningLog("LJ01014", null, null);
            return false;
        }

        // 東西 OPC 識別 CD はデータベース接続機能から取得する
        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        int opcSbtCd = dsc.getPrimaryOpcSbtCd();

        // サーバ引継処理実行用のコンテキストを編集する
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(opcSbtCd));
        context.put(IBusinessComponent.HOST_ADDRESS_KEY, primaryServerInfo.getIpAddress());
        context.put(IBusinessComponent.HOST_NAME_KEY, primaryServerInfo.getHostNm());
        context.put(IBusinessComponent.SERVER_SBT_KEY, primaryServerInfo.getServerSbt());
        context.put(IBusinessComponent.GEKIJIN_FLG_KEY, new Integer(gekijinFlg));

        SystemEventManager manager = SystemEventManager.getInstance();
        boolean wasCompleted = false;

        try {
            wasCompleted = manager.executeEventFlow(eventId, context);
        } catch (NoSuchEventException eventEx) {
            // システムイベント機能の設定エラーが発生した場合は
            // 警告ログを出力して処理を終了する
            writeWarningLog("LJ01015", null, eventEx);
            return false;
        }

        // サーバ引継処理が完了しなかった場合は警告ログを出力する
        if (!wasCompleted) {
            writeWarningLog("LJ01016", null, null);
        }

        return wasCompleted;

    }

    /**
     * <p>[概 要] 激甚状態を取得します。</p>
     * <p>[詳 細] 激甚状態取得処理を実行し、処理結果として得られた激甚状態を返します。</p>
     * <p>[備 考] 激甚状態を取得できない場合は NullValueConstants.INT_NULL を返します。</p>
     * @return 激甚状態
     */
    private static int getGekijinFlg() {

        BusinessComponentContext context = new BusinessComponentContext();
        IBusinessComponent bc = new GekijinFlgGetBT(context);

        try {
            // 激甚状態取得処理を実行する
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            return NullValueConstants.INT_NULL;
        } catch (BusinessComponentException bizEx) {
            // システム異常ログを出力する
            writeFatalErrorLog(bc.getFunctionName(), bizEx);
            return NullValueConstants.INT_NULL;
        }

        // コンテキストに出力された激甚状態を返す
        return ((Integer)context.get(IBusinessComponent.GEKIJIN_FLG_KEY)).intValue();

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する値の配列
     * @param t 警告ログの出力原因となった例外
     */
    static void writeWarningLog(
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する値の配列
     */
    static void writeInformationLog(
        String messageId,
        String[] messageValues
    ) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param bizEx システム異常ログの出力原因となった BusinessComponentException
     */
    private static void writeFatalErrorLog(
        String functionName,
        BusinessComponentException bizEx
    ) {

        String userId = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);

        FatalErrorLogHelper logHelper
            = LogUtil.createFatalErrorLogHelper(functionName, userId, bizEx);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0064FC2 対応により追加。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する値の配列
     * @param t 処理異常ログの出力原因となった例外
     */
    static void writeErrorLog(
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0065FC2 対応により追加。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する値の配列
     * @param t システム異常ログの出力原因となった例外
     */
    static void writeFatalErrorLog(
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

}

/*
 * $Log: HealthCheckUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
