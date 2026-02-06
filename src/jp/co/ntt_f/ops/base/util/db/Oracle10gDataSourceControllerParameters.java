package jp.co.ntt_f.ops.base.util.db;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <p>[概 要] Oracle 10g 専用データソースコントローラのパラメータ情報です。</p>
 * <p>[詳 細] Oracle 10g 専用データソースコントローラの初期処理パラメータを
 *            格納するためのヘルパーオブジェクトです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[履 歴] 2017/06/21 III-V1-5-1 変更</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 重井 真
 * @author 2017/06/21 田頭 翼 III-V1-5-1 変更
 */
final class Oracle10gDataSourceControllerParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Oracle10gDataSourceControllerParameters.java,v 1.4 2017/06/28 00:18:01 t.tagashira Exp $";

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
     * セカンダリユーザです。
     */
    private String secondaryUser;

    /**
     * セカンダリパスワードです。
     */
    private String secondaryPassword;

    /**
     * セカンダリスキーマ名です。
     */
    private String secondarySchema;

    /**
     * 東西 DBLink 名です。
     */
    private String dbLinkName;

    // III-V1-5-1 追加開始
    /**
     * 東 DBLink 名です。
     */
    private String dbLinkEastName;

    /**
     * 西 DBLink 名です。
     */
    private String dbLinkWestName;
    // III-V1-5-1 追加終了 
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
    Oracle10gDataSourceControllerParameters(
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
     * <p>[概 要] セカンダリユーザを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セカンダリユーザ
     */
    String getSecondaryUser() {
        return secondaryUser;
    }

    /**
     * <p>[概 要] セカンダリパスワードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セカンダリパスワード
     */
    String getSecondaryPassword() {
        return secondaryPassword;
    }

    /**
     * <p>[概 要] セカンダリスキーマ名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セカンダリスキーマ名
     */
    String getSecondarySchema() {
        return secondarySchema;
    }

    // III-V1-5-1 修正開始
    ///**
    // * <p>[概 要] 東西 DBLink 名を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 東西 DBLink 名
    // */
    //String getEastAndWestDbLinkName() {
    //    return dbLinkName;
    //}

    /**
     * <p>[概 要] 東側スキーマに接続するためのDBLink名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東 DBLink 名
     */
    String getEastDbLinkName() {
        return dbLinkEastName;
    }

    /**
     * <p>[概 要] 西側スキーマに接続するためのDBLink名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 西 DBLink 名
     */
    String getWestDbLinkName() {
        return dbLinkWestName;
    }
    // III-V1-5-1 修正終了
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
        sb.append(", secondaryUser = ");
        sb.append(secondaryUser);
        sb.append(", secondaryPassword = ");
        sb.append(secondaryPassword);
        sb.append(", secondarySchema = ");
        sb.append(secondarySchema);
        sb.append(", dbLinkName = ");
        sb.append(dbLinkName);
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
        // III-V1-5-1 追加開始
        sb.append(", dbLinkEastName = ");
        sb.append(dbLinkEastName);
        sb.append(", dbLinkWestName = ");
        sb.append(dbLinkWestName);
        // III-V1-5-1 追加終了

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
        url = (String)newParams.get(Oracle10gDataSourceController.URL);

        // プライマリ東西 OPC 識別 CD
        primaryOpcSbtCd = Integer.parseInt(
            (String)newParams.get(Oracle10gDataSourceController.PRIMARY_OPCSBTCD));

        // プライマリユーザ
        primaryUser = (String)newParams.get(Oracle10gDataSourceController.PRIMARY_USER);

        // プライマリパスワード
        primaryPassword = (String)newParams.get(Oracle10gDataSourceController.PRIMARY_PASSWORD);

        // プライマリスキーマ名
        primarySchema = (String)newParams.get(Oracle10gDataSourceController.PRIMARY_SCHEMA);

        // セカンダリ東西 OPC 識別 CD
        secondaryOpcSbtCd = Integer.parseInt(
            (String)newParams.get(Oracle10gDataSourceController.SECONDARY_OPCSBTCD));

        // セカンダリユーザ
        secondaryUser = (String)newParams.get(Oracle10gDataSourceController.SECONDARY_USER);

        // セカンダリパスワード
        secondaryPassword = (String)newParams.get(Oracle10gDataSourceController.SECONDARY_PASSWORD);

        // セカンダリスキーマ名
        secondarySchema = (String)newParams.get(Oracle10gDataSourceController.SECONDARY_SCHEMA);

        // 東西 DBLink 名
        dbLinkName = (String)newParams.get(Oracle10gDataSourceController.EAST_AND_WEST_DB_LINK_NAME);

        // III-V1-5-1 追加開始
        // 東 DBLink 名
        dbLinkEastName = (String)newParams.get(Oracle10gDataSourceController.EAST_DB_LINK_NAME);

        // 西 DBLink 名
        dbLinkWestName = (String)newParams.get(Oracle10gDataSourceController.WEST_DB_LINK_NAME);
        // III-V1-5-1 追加終了

        // 接続有効確認リトライ回数
        String newAvailableTestRetryCount
            = (String)newParams.get(Oracle10gDataSourceController.AVAILABLE_TEST_RETRY_COUNT);

        if ((newAvailableTestRetryCount == null) || (newAvailableTestRetryCount.length() == 0)) {
            availableTestRetryCount = 0;
        } else {
            availableTestRetryCount = Integer.parseInt(newAvailableTestRetryCount);
        }

        // 接続有効確認リトライ間隔
        String newAvailableTestInterval
            = (String)newParams.get(Oracle10gDataSourceController.AVAILABLE_TEST_RETRY_INTERVAL);

        if ((newAvailableTestInterval == null)  || (newAvailableTestInterval.length() == 0)) {
            availableTestRetryInterval = 0;
        } else {
            availableTestRetryInterval = Long.parseLong(newAvailableTestInterval);
        }

        // 接続取得リトライ回数
        retryCount = Integer.parseInt(
            (String)newParams.get(Oracle10gDataSourceController.RETRYCOUNT));

        // チェックモード
        checkMode = Boolean.valueOf(
            (String)newParams.get(Oracle10gDataSourceController.CHECKMODE)).booleanValue();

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
 * $Log: Oracle10gDataSourceControllerParameters.java,v $
 * Revision 1.4  2017/06/28 00:18:01  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - DBLinkを2つにする対応.xls No7の対応
 *
 */
