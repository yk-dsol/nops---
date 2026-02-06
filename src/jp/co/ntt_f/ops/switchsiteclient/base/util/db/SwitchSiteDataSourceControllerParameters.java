package jp.co.ntt_f.ops.switchsiteclient.base.util.db;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <p>[概 要] Oracle 12c 専用データソースコントローラのパラメータ情報です。</p>
 * <p>[詳 細] Oracle 12c 専用データソースコントローラの初期処理パラメータを
 *           格納するためのヘルパーオブジェクトです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1 $</p>
 * @author 2017/05/11 土屋 裕児 初版
 */
final class SwitchSiteDataSourceControllerParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchSiteDataSourceControllerParameters.java,v 1.1 2017/06/14 04:42:10 y-tuchiya Exp $";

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
     * 現用サイトの接続 URL です。
     */
    private String genyouUrl;
    
    /**
     * 予備サイトの接続 URL です。
     */
    private String yobiUrl;

    /**
     * 現用サイトのユーザです。
     */
    private String genyouUser;

    /**
     * 現用サイトのパスワードです。
     */
    private String genyouPassword;

    /**
     * 予備サイトのユーザです。
     */
    private String yobiUser;

    /**
     * 予備サイトのパスワードです。
     */
    private String yobiPassword;
    
    /**
     * 東スキーマ名です。
     */
    private String eastSchema;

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
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param newParams 初期処理パラメータを格納したマップ
     * @param newPreparedStatementConstructor PreparedStatement のコンストラクタ
     */
    SwitchSiteDataSourceControllerParameters(
        Map newParams,
        Constructor newPreparedStatementConstructor
    ) {
        setParameters(newParams);
        preparedStatementConstructor = newPreparedStatementConstructor;
    }

    /**
     * <p>[概 要] 現用サイトの接続 URL を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 現用サイトの接続 URL
     */
    String getGenyouUrl() {
        return genyouUrl;
    }
    
    /**
     * <p>[概 要] 予備サイトの接続 URL を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 予備サイトの接続 URL
     */
    String getYobiUrl() {
        return yobiUrl;
    }

    /**
     * <p>[概 要] 現用サイトのユーザを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 現用サイトのユーザ
     */
    String getGenyouUser() {
        return genyouUser;
    }

    /**
     * <p>[概 要] プライマリパスワードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 現用サイトのパスワード
     */
    String getGenyouPassword() {
        return genyouPassword;
    }

    /**
     * <p>[概 要] 予備サイトのユーザを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 予備サイトのユーザ
     */
    String getYobiUser() {
        return yobiUser;
    }

    /**
     * <p>[概 要] 予備サイトのパスワードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 予備サイトのパスワード
     */
    String getYobiPassword() {
        return yobiPassword;
    }

    /**
     * <p>[概 要] 東スキーマ名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 東スキーマ名
     */
    String getEastSchema() {
        return eastSchema;
    }

    /**
     * <p>[概 要] 接続有効確認リトライ回数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 接続有効確認リトライ回数
     */
    int getAvailableTestRetryCount() {
        return availableTestRetryCount;
    }

    /**
     * <p>[概 要] 接続有効確認リトライ間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 接続有効確認リトライ間隔
     */
    long getAvailableTestRetryInterval() {
        return availableTestRetryInterval;
    }

    /**
     * <p>[概 要] 接続取得リトライ回数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 接続取得リトライ回数
     */
    int getRetryCount() {
        return retryCount;
    }

    /**
     * <p>[概 要] チェックモードかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return チェックモードなら true、そうでなければ false
     */
    boolean isCheckMode() {
        return checkMode;
    }

    /**
     * <p>[概 要] 接続プロパティを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 接続プロパティ
     */
    Properties getConnectionProperties() {
        return new Properties(connProperties);
    }

    /**
     * <p>[概 要] 接続キャッシュプロパティを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return 接続キャッシュプロパティ
     */
    Properties getConnectionCacheProperties() {
        return new Properties(connCacheProperties);
    }

    /**
     * <p>[概 要] PreparedStatement のコンストラクタを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return PreparedStatement のコンストラクタ
     */
    Constructor getPreparedStatementConstructor() {
        return preparedStatementConstructor;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("genyouUrl = ");
        sb.append(genyouUrl);
        sb.append(", yobiUrl = ");
        sb.append(yobiUrl);
        sb.append(", genyouUser = ");
        sb.append(genyouUser);
        sb.append(", genyouPassword = ");
        sb.append(genyouPassword);
        sb.append(", yobiUser = ");
        sb.append(yobiUser);
        sb.append(", yobiPassword = ");
        sb.append(yobiPassword);
        sb.append(", eastSchema = ");
        sb.append(eastSchema);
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
     * インスタンスフィールドに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param newParams 初期処理パラメータを格納したマップ
     */
    private void setParameters(Map newParams) {

        // 現用サイトおよび予備サイトの接続 URL
        genyouUrl = (String) newParams.get(SwitchSiteDataSourceController.GENYOU_URL);
        yobiUrl = (String) newParams.get(SwitchSiteDataSourceController.YOBI_URL);

        // 現用サイトおよび予備サイトのユーザ名とパスワード
        genyouUser = (String) newParams.get(SwitchSiteDataSourceController.GENYOU_USER);
        genyouPassword = (String) newParams.get(SwitchSiteDataSourceController.GENYOU_PASSWORD);
        yobiUser = (String) newParams.get(SwitchSiteDataSourceController.YOBI_USER);
        yobiPassword = (String) newParams.get(SwitchSiteDataSourceController.YOBI_PASSWORD);

        // 東スキーマ名
        eastSchema = (String) newParams.get(SwitchSiteDataSourceController.EAST_SCHEMA);

        // 接続有効確認リトライ回数
        String newAvailableTestRetryCount = (String) newParams
                .get(SwitchSiteDataSourceController.AVAILABLE_TEST_RETRY_COUNT);

        if ((newAvailableTestRetryCount == null) || (newAvailableTestRetryCount.length() == 0)) {
            availableTestRetryCount = 0;
        } else {
            availableTestRetryCount = Integer.parseInt(newAvailableTestRetryCount);
        }

        // 接続有効確認リトライ間隔
        String newAvailableTestInterval = (String) newParams
                .get(SwitchSiteDataSourceController.AVAILABLE_TEST_RETRY_INTERVAL);

        if ((newAvailableTestInterval == null) || (newAvailableTestInterval.length() == 0)) {
            availableTestRetryInterval = 0;
        } else {
            availableTestRetryInterval = Long.parseLong(newAvailableTestInterval);
        }

        // 接続取得リトライ回数
        retryCount = Integer.parseInt(
                (String) newParams.get(SwitchSiteDataSourceController.RETRYCOUNT));

        // チェックモード
        checkMode = Boolean
                .valueOf((String) newParams.get(SwitchSiteDataSourceController.CHECKMODE))
                .booleanValue();

        // 接続プロパティ、および接続キャッシュプロパティ
        connProperties = new Properties();
        connCacheProperties = new Properties();
        Iterator it = newParams.keySet().iterator();
        Matcher matcher = null;

        while (it.hasNext()) {
            String key = (String) it.next();

            matcher = CONNPROP_FIND_PATTERN.matcher(key);

            if (matcher.matches()) {
                matcher = CONNPROP_REPLACE_PATTERN.matcher(key);
                connProperties.setProperty(matcher.replaceFirst(""),
                        (String) newParams.get(key));
            }

            matcher = CACHEPROP_FIND_PATTERN.matcher(key);

            if (matcher.matches()) {
                matcher = CACHEPROP_REPLACE_PATTERN.matcher(key);
                connCacheProperties.setProperty(matcher.replaceFirst(""),
                        (String) newParams.get(key));
            }
        }
    }
}

/*
 * $Log: SwitchSiteDataSourceControllerParameters.java,v $
 * Revision 1.1  2017/06/14 04:42:10  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */
