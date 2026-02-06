package jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent;

import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;

/**
 * <p>[概 要] ヘルスチェック間隔取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] ヘルスチェック間隔取得処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class HealthCheckIntervalGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckIntervalGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ヘルスチェック間隔取得処理";

    /**
     * 汎用コードマスタのテーブル名です。
     */
    private static final String TABLE_NAME = "E_MULTIPURP_CODE";

    /**
     * ログに出力する汎用コードマスタ検索キーの書式です。
     */
    private static final String KEYS_FORMAT
        = "A_MULTCODE_ID = "
        + MultipurpCodeManager.HEALTH_CHECK_INTERVAL
        + ", A_CODE_PROP = {0}";

    /**
     * ログに出力するコード属性設定内容の書式です。
     */
    private static final String VALUE_FORMAT = "{0} = {1}";

    /**
     * ヘルスチェック間隔をミリ秒に変換するための係数です。
     */
    private static final long MILLIS_IN_SECOND = 1000L;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HealthCheckIntervalGetBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public HealthCheckIntervalGetBC(BusinessComponentContext context) {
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
     * <p>[概 要] ヘルスチェック間隔取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        // 汎用コードマスタからヘルスチェック間隔を取得する
        HchkIntervalInfoBO bo = getHealthCheckInterval(context);

        // 取得したヘルスチェック間隔を処理結果としてコンテキストに設定する
        context.put(HchkIntervalInfoBO.MAPPING_KEY, bo);

    }

    /**
     * <p>[概 要] ヘルスチェック間隔を取得します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>コンテキストからプライマリサーバ情報を取得します。</li>
     * <li>プライマリサーバ情報にて、汎用コードマスタを検索します。</li>
     * <li>汎用コードマスタから取得したヘルスチェック間隔を返します。</li>
     * </ol>
     * <p>[備 考] ヘルスチェック間隔を取得できない場合はデフォルト値を採用します。</p>
     * @param context コンテキスト
     * @return ヘルスチェック間隔を格納したビジネスオブジェクト
     * @throws BusinessComponentException データベースアクセスエラーが発生した場合
     */
    private HchkIntervalInfoBO getHealthCheckInterval(
        BusinessComponentContext context
    )   throws BusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        PrimaryServerInfoBO primaryServerInfo
            = (PrimaryServerInfoBO)context.get(PrimaryServerInfoBO.MAPPING_KEY);

        String multCodeId = MultipurpCodeManager.HEALTH_CHECK_INTERVAL;
        String codeProp = primaryServerInfo.getServerSbt();

        Iterator rows = null;

        // 汎用コードマスタからヘルスチェック間隔を取得する
        try {
            rows = MultipurpCodeManager.getMultipurpCodeIt(conn, multCodeId, codeProp);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // この時点でビジネスオブジェクトの通常間隔、初期間隔にはデフォルト値が
        // 設定されている点に注意
        HchkIntervalInfoBO intervalInfo = new HchkIntervalInfoBO();

        if (rows != null) {
            // 汎用コードマスタから取得できるレコードは 1 件だけなのでループは不要
            Map row = (Map)rows.next();

            intervalInfo.setOrdinaryInterval(convertCodePropToMillis(
                row, MultipurpCodeManager.CODE_PROP1, intervalInfo.getOrdinaryInterval()));
            intervalInfo.setInitialInterval(convertCodePropToMillis(
                row, MultipurpCodeManager.CODE_PROP2, intervalInfo.getInitialInterval()));
        } else {
            // 汎用コードマスタからヘルスチェック間隔を取得できなかった場合は
            // 処理異常ログを出力する
            String keys = MessageFormat.format(KEYS_FORMAT, new String[] {codeProp});
            String[] messageValues = new String[] {TABLE_NAME, keys};
            writeErrorLog("LZ00108", messageValues);
        }

        return intervalInfo;

    }

    /**
     * <p>[概 要] コード属性をミリ秒値に変換します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>コード属性に指定された秒値をミリ秒値に変換して返します。</li>
     * <li>ミリ秒値への変換に失敗した場合は処理異常ログを出力し、引数に指定された
     *     省略値を返します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param row 汎用コードマスタの検索結果が格納されたマップ
     * @param columnName 変換対象となるコード属性の列名
     * @param defaultValue 省略値
     * @return コード属性を変換して得られたミリ秒値
     */
    private long convertCodePropToMillis(
        Map row,
        String columnName,
        long defaultValue
    ) {

        String columnValue = (String)row.get(columnName);
        int intValue = 0;
        long longValue = 0L;

        try {
            intValue = Integer.parseInt(columnValue);
        } catch (NumberFormatException nfEx) {
            // 後続の処理でエラーを検知するので何もしない
        }

        if (intValue > 0) {
            longValue = intValue * MILLIS_IN_SECOND;
        } else {
            longValue = defaultValue;

            // 変換に失敗したり、0 以下の値が指定された場合は処理異常ログを出力する
            String keys = MessageFormat.format(
                KEYS_FORMAT, new Object[] {row.get(MultipurpCodeManager.CODE_PROP)});
            String value = MessageFormat.format(
                VALUE_FORMAT, new Object[] {columnName, columnValue});

            String[] messageValues
                = new String[] {"ヘルスチェック間隔", value, TABLE_NAME, keys};

            writeErrorLog("LZ00109", messageValues);
        }

        return longValue;

    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する値の配列
     */
    private void writeErrorLog(String messageId, String[] messageValues) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();

    }

}

/*
 * $Log: HealthCheckIntervalGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
