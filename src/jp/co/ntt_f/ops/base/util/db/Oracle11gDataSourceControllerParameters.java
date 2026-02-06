package jp.co.ntt_f.ops.base.util.db;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <p>[概 要] Oracle 11g 専用データソースコントローラのパラメータ情報です。</p>
 * <p>[詳 細] Oracle 11g 専用データソースコントローラの初期処理パラメータを
 *            格納するためのヘルパーオブジェクトです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, Oracle JDBC Driver 11.2.0.2.0</p>
 * <p>[履 歴] 2012/3/29 II-V1-4 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/3/29 水野 陽一 II-V1-4 初版
 */
final class Oracle11gDataSourceControllerParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Oracle11gDataSourceControllerParameters.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 接続プロパティのキー検索パターンです。
     */
    private static final Pattern CONNPROP_FIND_PATTERN
        = Pattern.compile("^CONNECTIONPROPERTIES\\.\\w*", Pattern.CASE_INSENSITIVE);

    /**
     * 接続プロパティのキー置換パターンです。
     */
    private static final Pattern CONNPROP_REPLACE_PATTERN
        = Pattern.compile("^CONNECTIONPROPERTIES\\.", Pattern.CASE_INSENSITIVE);

    /**
     * 接続キャッシュプロパティのキー検索パターンです。
     */
    private static final Pattern CACHEPROP_FIND_PATTERN
        = Pattern.compile("^CONNECTIONCACHEPROPERTIES\\.\\w*", Pattern.CASE_INSENSITIVE);

    /**
     * 接続キャッシュプロパティのキー置換パターンです。
     */
    private static final Pattern CACHEPROP_REPLACE_PATTERN
        = Pattern.compile("^CONNECTIONCACHEPROPERTIES\\.", Pattern.CASE_INSENSITIVE);

    /**
     * 接続 URL です。
     */
    private String url;

    /**
     * プライマリ東西 OPC 識別 CD です。
     */
    private int primaryOpcSbtCd;

    /**
     * セカンダリ東西 OPC 識別 CD です。
     */
    private int secondaryOpcSbtCd;

    /**
     * プライマリユーザです。
     */
    private String primaryUser;

    /**
     * プライマリパスワードです。
     */
    private String primaryPassword;

    /**
     * プライマリスキーマ名です。
     */
    private String primarySchema;

    /**
     * 接続有効確認リトライ回数です。
     */
    private int availableTestRetryCount;

    /**
     * 接続有効確認リトライ間隔です。
     */
    private long availableTestRetryInterval;

    /**
     * 接続取得リトライ回数です。
     */
    private int retryCount;

    /**
     * チェックモードです。
     */
    private boolean checkMode;

    /**
     * 接続プロパティです。
     */
    private Properties connProperties;

    /**
     * 接続キャッシュプロパティです。
     */
    private Properties connCacheProperties;

    /**
     * PreparedStatement のコンストラクタです。
     */
    private Constructor preparedStatementConstructor;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     * @param newParams 初期処理パラメータを格納したマップ
     * @param newPreparedStatementConstructor PreparedStatement のコンストラクタ
     */
    Oracle11gDataSourceControllerParameters(
        Map newParams,
        Constructor newPreparedStatementConstructor
    ) {
        setParameters(newParams);
        preparedStatementConstructor = newPreparedStatementConstructor;
    }

    /**
     * <p>[概 要] 接続 URL を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続 URL
     */
    String getUrl() {
        return url;
    }

    /**
     * <p>[概 要] プライマリ東西 OPC 識別 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プライマリ東西 OPC 識別 CD
     */
    int getPrimaryOpcSbtCd() {
        return primaryOpcSbtCd;
    }

    /**
     * <p>[概 要] プライマリユーザを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プライマリユーザ
     */
    String getPrimaryUser() {
        return primaryUser;
    }

    /**
     * <p>[概 要] プライマリパスワードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プライマリパスワード
     */
    String getPrimaryPassword() {
        return primaryPassword;
    }

    /**
     * <p>[概 要] プライマリスキーマ名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プライマリスキーマ名
     */
    String getPrimarySchema() {
        return primarySchema;
    }

    /**
     * <p>[概 要] セカンダリ東西 OPC 識別 CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セカンダリ東西 OPC 識別 CD
     */
    int getSecondaryOpcSbtCd() {
        return secondaryOpcSbtCd;
    }

    /**
     * <p>[概 要] 接続有効確認リトライ回数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続有効確認リトライ回数
     */
    int getAvailableTestRetryCount() {
        return availableTestRetryCount;
    }

    /**
     * <p>[概 要] 接続有効確認リトライ間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続有効確認リトライ間隔
     */
    long getAvailableTestRetryInterval() {
        return availableTestRetryInterval;
    }

    /**
     * <p>[概 要] 接続取得リトライ回数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続取得リトライ回数
     */
    int getRetryCount() {
        return retryCount;
    }

    /**
     * <p>[概 要] チェックモードかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェックモードなら true、そうでなければ false
     */
    boolean isCheckMode() {
        return checkMode;
    }

    /**
     * <p>[概 要] 接続プロパティを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続プロパティ
     */
    Properties getConnectionProperties() {
        return new Properties(connProperties);
    }

    /**
     * <p>[概 要] 接続キャッシュプロパティを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続キャッシュプロパティ
     */
    Properties getConnectionCacheProperties() {
        return new Properties(connCacheProperties);
    }

    /**
     * <p>[概 要] PreparedStatement のコンストラクタを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return PreparedStatement のコンストラクタ
     */
    Constructor getPreparedStatementConstructor() {
        return preparedStatementConstructor;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("url = ");
        sb.append(url);
        sb.append(", primaryOpcSbtCd = ");
        sb.append(primaryOpcSbtCd);
        sb.append(", primaryUser = ");
        sb.append(primaryUser);
        sb.append(", primaryPassword = ");
        sb.append(primaryPassword);
        sb.append(", primarySchema = ");
        sb.append(primarySchema);
        sb.append(", secondaryOpcSbtCd = ");
        sb.append(secondaryOpcSbtCd);
        sb.append(", availableTestRetryCount = ");
        sb.append(availableTestRetryCount);
        sb.append(", availableTestRetryInterval = ");
        sb.append(availableTestRetryInterval);
        sb.append(", retryCount = ");
        sb.append(retryCount);
        sb.append(", checkMode = ");
        sb.append(checkMode);
        sb.append(", connProperties = ");
        sb.append(connProperties);
        sb.append(", connCacheProperties = ");
        sb.append(connCacheProperties);
        sb.append(", preparedStatementConstructor = ");
        sb.append(preparedStatementConstructor);

        return new String(sb);

    }

    /**
     * <p>[概 要] マップに格納されている初期処理パラメータの内容を
     *            インスタンスフィールドに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParams 初期処理パラメータを格納したマップ
     */
    private void setParameters(Map newParams) {

        // 接続 URL
        url = (String)newParams.get(Oracle11gDataSourceController.URL);

        // プライマリ東西 OPC 識別 CD
        primaryOpcSbtCd = Integer.parseInt(
            (String)newParams.get(Oracle11gDataSourceController.PRIMARY_OPCSBTCD));

        // プライマリユーザ
        primaryUser = (String)newParams.get(Oracle11gDataSourceController.PRIMARY_USER);

        // プライマリパスワード
        primaryPassword = (String)newParams.get(Oracle11gDataSourceController.PRIMARY_PASSWORD);

        // プライマリスキーマ名
        primarySchema = (String)newParams.get(Oracle11gDataSourceController.PRIMARY_SCHEMA);

        // セカンダリ東西 OPC 識別 CD
        secondaryOpcSbtCd = Integer.parseInt(
            (String)newParams.get(Oracle11gDataSourceController.SECONDARY_OPCSBTCD));

        // 接続有効確認リトライ回数
        String newAvailableTestRetryCount
            = (String)newParams.get(Oracle11gDataSourceController.AVAILABLE_TEST_RETRY_COUNT);

        if ((newAvailableTestRetryCount == null) || (newAvailableTestRetryCount.length() == 0)) {
            availableTestRetryCount = 0;
        } else {
            availableTestRetryCount = Integer.parseInt(newAvailableTestRetryCount);
        }

        // 接続有効確認リトライ間隔
        String newAvailableTestInterval
            = (String)newParams.get(Oracle11gDataSourceController.AVAILABLE_TEST_RETRY_INTERVAL);

        if ((newAvailableTestInterval == null)  || (newAvailableTestInterval.length() == 0)) {
            availableTestRetryInterval = 0;
        } else {
            availableTestRetryInterval = Long.parseLong(newAvailableTestInterval);
        }

        // 接続取得リトライ回数
        retryCount = Integer.parseInt(
            (String)newParams.get(Oracle11gDataSourceController.RETRYCOUNT));

        // チェックモード
        checkMode = Boolean.valueOf(
            (String)newParams.get(Oracle11gDataSourceController.CHECKMODE)).booleanValue();

        // 接続プロパティ、および接続キャッシュプロパティ
        connProperties = new Properties();
        connCacheProperties = new Properties();
        Iterator it = newParams.keySet().iterator();
        Matcher matcher = null;

        while (it.hasNext()) {
            String key = (String)it.next();

            matcher = CONNPROP_FIND_PATTERN.matcher(key);

            if (matcher.matches()) {
                matcher = CONNPROP_REPLACE_PATTERN.matcher(key);
                connProperties.setProperty(
                    matcher.replaceFirst(""), (String)newParams.get(key));
            }

            matcher = CACHEPROP_FIND_PATTERN.matcher(key);

            if (matcher.matches()) {
                matcher = CACHEPROP_REPLACE_PATTERN.matcher(key);
                connCacheProperties.setProperty(
                    matcher.replaceFirst(""), (String)newParams.get(key));
            }
        }

    }

}

/*
 * $Log: Oracle11gDataSourceControllerParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
