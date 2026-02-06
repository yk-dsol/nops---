package jp.co.ntt_f.ops.base.services.eis.stationedpath.client;

import java.util.Map;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.message.eis.conversion.IStringEncoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.MS932Encoder;

/**
 * <p>[概 要] 常駐パスクライアントのパラメータを検証します。</p>
 * <p>[詳 細] パラメータの内容、およびチェック条件は以下のとおりです。</p>
 * <b>常駐パスクライアントパラメータ</b>
 * <table width="100%" border="1">
 *     <tr>
 *         <th>パラメータキー</th>
 *         <th>パラメータ名</th>
 *         <th>必須</th>
 *         <th>デフォルト値</th>
 *         <th>パラメータ説明</th>
 *         <th>チェック条件</th>
 *     </tr>
 *     <tr>
 *         <td>CONCURRENCY_LEVEL</td>
 *         <td>同時接続数</td>
 *         <td align="center">&nbsp;</td>
 *         <td align="center">1</td>
 *         <td>サーバとの常駐パスの本数です。</td>
 *         <td>1 以上 99 以下であること</td>
 *     </tr>
 *     <tr>
 *         <td>RECONNECTION_INTERVAL</td>
 *         <td>再接続間隔</td>
 *         <td align="center">&nbsp;</td>
 *         <td align="center">60</td>
 *         <td>単位は秒です。サーバとの常駐パス接続に失敗した場合は、パラメータ値に
 *             指定された時間だけウェイトしてから再接続を試みます。
 *         </td>
 *         <td>1 以上 2^31 - 1 以下であること</td>
 *     </tr>
 *     <tr>
 *         <td>CLIENT_ID_PREFIX</td>
 *         <td>クライアント ID の接頭辞</td>
 *         <td align="center">○</td>
 *         <td align="center">&nbsp;</td>
 *         <td>常駐パスクライアント ID の接頭辞です。サーバ種別ごとに異なる値を
 *             指定しなければなりません。
 *         </td>
 *         <td>2 バイトの英数字であること</td>
 *     </tr>
 *     <tr>
 *         <td>INITREQ_TIMEOUT</td>
 *         <td>常駐パス初期設定要求電文の受信タイムアウト時間</td>
 *         <td align="center">&nbsp;</td>
 *         <td align="center">60</td>
 *         <td>単位は秒です。サーバとの常駐パス接続時にサーバから送信される
 *             常駐パス初期設定要求電文の受信タイムアウト時間を指定します。
 *         </td>
 *         <td>1 以上 2^31 - 1 以下であること</td>
 *     </tr>
 *     <tr>
 *         <td>REQUIRES_DOWNSTREAM</td>
 *         <td>下り接続の有無</td>
 *         <td align="center">&nbsp;</td>
 *         <td align="center">false</td>
 *         <td>下り接続を使用して電文を受信するかどうかを指定します。</td>
 *         </td>
 *         <td>なし（Boolean.valueOf(String)の規則に従います）</td>
 *     </tr>
 *     <tr>
 *         <td>DOWNSTREAM_TIMEOUT</td>
 *         <td>下り接続の受信タイムアウト時間</td>
 *         <td align="center">&nbsp;</td>
 *         <td align="center">60</td>
 *         <td>単位は秒です。下り接続を使用して電文を受信する際の
 *             受信タイムアウト時間を指定します。
 *         </td>
 *         <td>1 以上 2^31 - 1 以下であること</td>
 *     </tr>
 *     <tr>
 *         <td>DOWNSTREAM_RECEIPT_CLIENT_ID</td>
 *         <td>電文リスナのクライアント ID</td>
 *         <td align="center">&nbsp;</td>
 *         <td align="center">&nbsp;</td>
 *         <td>下り接続を使用して受信した電文を受け取るリスナのクライアント ID です。
 *             サーバ種別ごとに異なる値を指定しなければなりません。
 *         </td>
 *         <td>下り接続の有無が true の場合に省略されていないこと</td>
 *     </tr>
 * </table>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class StationedPathParametersValidator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StationedPathParametersValidator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 同時接続数をパラメータマップから取得するためのキーです。
     */
    private static final String CONCURRENCY_LEVEL = "CONCURRENCY_LEVEL";

    /**
     * 再接続間隔をパラメータマップから取得するためのキーです。
     */
    private static final String RECONNECTION_INTERVAL = "RECONNECTION_INTERVAL";

    /**
     * クライアント ID の接頭辞をパラメータマップから取得するためのキーです。
     */
    private static final String CLIENT_ID_PREFIX = "CLIENT_ID_PREFIX";

    /**
     * 常駐パス初期設定要求電文の受信タイムアウト時間をパラメータマップから
     * 取得するためのキーです。
     */
    private static final String INITREQ_TIMEOUT = "INITREQ_TIMEOUT";

    /**
     * 下り接続の有無をパラメータマップから取得するためのキーです。
     */
    private static final String REQUIRES_DOWNSTREAM = "REQUIRES_DOWNSTREAM";

    /**
     * 下り接続の受信タイムアウト時間をパラメータマップから取得するためのキーです。
     */
    private static final String DOWNSTREAM_TIMEOUT = "DOWNSTREAM_TIMEOUT";

    /**
     * 下り接続で受信した電文を受け取るリスナのクライアント ID を
     * パラメータマップから取得するためのキーです。
     */
    private static final String DOWNSTREAM_RECEIPT_CLIENT_ID = "DOWNSTREAM_RECEIPT_CLIENT_ID";

    /**
     * 同時接続数の最小値です。
     */
    private static final int MIN_CONCURRENCY_LEVEL = 1;

    /**
     * 同時接続数の最大値です。
     */
    private static final int MAX_CONCURRENCY_LEVEL = 99;

    /**
     * クライアント ID 接頭辞の長さです。
     */
    private static final int CLIENT_ID_PREFIX_LENGTH = 2;

    /**
     * 再接続間隔の最小値です。
     */
    private static final int MIN_RECONNECTION_INTERVAL = 1;

    /**
     * 再接続間隔のデフォルト値です。
     */
    private static final int DEFAULT_RECONNECTION_INTERVAL = 60;

    /**
     * 常駐パス初期設定要求電文の受信タイムアウト時間の最小値です。
     */
    private static final int MIN_INITREQ_TIMEOUT = 1;

    /**
     * 常駐パス初期設定要求電文の受信タイムアウト時間のデフォルト値です。
     */
    private static final int DEFAULT_INITREQ_TIMEOUT = 60;

    /**
     * 下り接続の受信タイムアウト時間の最小値です。
     */
    private static final int MIN_DOWNSTREAM_TIMEOUT = 1;

    /**
     * 下り接続の受信タイムアウト時間のデフォルト値です。
     */
    private static final int DEFAULT_DOWNSTREAM_TIMEOUT = 60;

    /**
     * 秒あたりのミリ秒数です。
     */
    private static final long MILLIS_IN_SECOND = 1000L;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private StationedPathParametersValidator() {
    }

    /**
     * <p>[概 要] 常駐パスクライアントのパラメータを検証し、検証結果を返します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>常駐パスクライアントのパラメータを検証します。</li>
     * <li>不正なパラメータを検出しなかった場合は、パラメータオブジェクトを生成し、
     *     今回指定されたパラメータ値を設定します。省略されたパラメータについては
     *     省略値を設定します。</li>
     * <li>上記で生成したパラメータオブジェクトを返します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @return 今回指定されたパラメータ値を格納したオブジェクト
     * @throws ComwareAppInitFinException 不正なパラメータを検出した場合
     */
    static StationedPathParameters validate(Map map) throws ComwareAppInitFinException {

        if (map == null) {
            throw new ComwareAppInitFinException("Parameter map is null");
        }

        validateIntegerParam(
            map, CONCURRENCY_LEVEL, MIN_CONCURRENCY_LEVEL, MAX_CONCURRENCY_LEVEL);

        validateIntegerParam(
            map, RECONNECTION_INTERVAL, MIN_RECONNECTION_INTERVAL, Integer.MAX_VALUE);

        validateClientIdPrefix(map);

        validateIntegerParam(
            map, INITREQ_TIMEOUT, MIN_INITREQ_TIMEOUT, Integer.MAX_VALUE);

        validateIntegerParam(
            map, DOWNSTREAM_TIMEOUT, MIN_DOWNSTREAM_TIMEOUT, Integer.MAX_VALUE);

        boolean requiresDownstream
            = Boolean.valueOf((String)map.get(REQUIRES_DOWNSTREAM)).booleanValue();

        if (requiresDownstream) {
            validateNonNullityParam(map, DOWNSTREAM_RECEIPT_CLIENT_ID);
        }

        return createStationedPathParameters(map);

    }

    /**
     * <p>[概 要] パラメータの必須チェックを行います。</p>
     * <p>[詳 細] パラメータの値が null、または長さゼロの文字列の場合、パラメータ
     *            エラーとして例外をスローします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @param name パラメータの名前
     * @throws ComwareAppInitFinException パラメータの値が不正だった場合
     */
    private static void validateNonNullityParam(Map map, String name)
        throws  ComwareAppInitFinException
    {

        String value = (String)map.get(name);

        if ((value == null) || (value.length() == 0)) {
            throw new ComwareAppInitFinException(
                "Parameter(" + name + ") is not omissible");
        }

    }

    /**
     * <p>[概 要] クライアント ID の接頭辞をチェックします。</p>
     * <p>[詳 細] パラメータが指定されていない、またはパラメータの値が 2 桁の半角
     *            文字でない場合、パラメータエラーとして例外をスローします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @throws ComwareAppInitFinException パラメータの値が不正だった場合
     */
    private static void validateClientIdPrefix(Map map)
        throws ComwareAppInitFinException
    {

        validateNonNullityParam(map, CLIENT_ID_PREFIX);

        String clientIdPrefix = (String)map.get(CLIENT_ID_PREFIX);
        boolean isValid = false;

        if (clientIdPrefix.length() == CLIENT_ID_PREFIX_LENGTH) {
            IStringEncoder encoder = new MS932Encoder();
            byte[] bytes = encoder.encode(clientIdPrefix);

            if (bytes.length == CLIENT_ID_PREFIX_LENGTH) {
                isValid = true;
            }
        }

        if (!isValid) {
            throw new ComwareAppInitFinException("Length of client ID prefix must be "
                + String.valueOf(CLIENT_ID_PREFIX_LENGTH));
        }

    }

    /**
     * <p>[概 要] 整数の文字列表現として指定されるパラメータを検証します。</p>
     * <p>[詳 細] パラメータの値が以下の条件のいずれかを満たす場合、パラメータ
     *            エラーとして例外をスローします。</p>
     * <ol type="1">
     * <li>整数の文字列表現でない</li>
     * <li>最小値以上でない</li>
     * <li>最大値以下でない</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @param name パラメータの名前
     * @param minValue パラメータの最小値
     * @param maxValue パラメータの最大値
     * @throws ComwareAppInitFinException パラメータの値が不正だった場合
     */
    private static void validateIntegerParam(
        Map map,
        String name,
        int minValue,
        int maxValue
    )   throws  ComwareAppInitFinException
    {

        String value = (String)map.get(name);

        if ((value != null) && (value.length() > 0)) {
            int intValue = 0;

            try {
                intValue = Integer.parseInt(value);
            } catch (NumberFormatException nfEx) {
                throw new ComwareAppInitFinException(nfEx,
                    "Parameter(" + name + ") could not convert to an integer value");
            }

            if (intValue < minValue) {
                throw new ComwareAppInitFinException("Parameter(" + name
                    + ") must be greater than or equal to " + String.valueOf(minValue));
            } else if (intValue > maxValue) {
                throw new ComwareAppInitFinException("Parameter(" + name
                    + ") must be less than or equal to " + String.valueOf(maxValue));
            }
        }

    }

    /**
     * <p>[概 要] 今回指定されたパラメータ値を格納したオブジェクトを生成します。</p>
     * <p>[詳 細] パラメータオブジェクトを生成し、今回指定されたパラメータ値を
     *            設定します。省略されたパラメータについては省略値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @return 今回指定されたパラメータ値を格納したオブジェクト
     */
    private static StationedPathParameters createStationedPathParameters(Map map) {

        int newConcurrencyLevel = convertToIntegerValue(
            map, CONCURRENCY_LEVEL, MIN_CONCURRENCY_LEVEL);

        int newReconnectionInterval = convertToIntegerValue(
            map, RECONNECTION_INTERVAL, DEFAULT_RECONNECTION_INTERVAL);

        String newClientIdPrefix = (String)map.get(CLIENT_ID_PREFIX);

        int newInitReqTimeout = convertToIntegerValue(
            map, INITREQ_TIMEOUT, DEFAULT_INITREQ_TIMEOUT);

        boolean newDownstreamRequirement
            = Boolean.valueOf((String)map.get(REQUIRES_DOWNSTREAM)).booleanValue();

        int newDownstreamTimeout = convertToIntegerValue(
            map, DOWNSTREAM_TIMEOUT, DEFAULT_DOWNSTREAM_TIMEOUT);

        String newDownstreamReceiptClientId
            = (String)map.get(DOWNSTREAM_RECEIPT_CLIENT_ID);

        StationedPathParameters params = new StationedPathParameters();

        params.setConcurrencyLevel(newConcurrencyLevel);
        params.setReconnectionInterval(newReconnectionInterval * MILLIS_IN_SECOND);
        params.setClientIdPrefix(newClientIdPrefix);
        params.setInitReqTimeout(newInitReqTimeout * MILLIS_IN_SECOND);
        params.setDownstreamRequirement(newDownstreamRequirement);
        params.setDownstreamTimeout(newDownstreamTimeout * MILLIS_IN_SECOND);
        params.setDownstreamReceiptClientId(newDownstreamReceiptClientId);

        return params;

    }

    /**
     * <p>[概 要] パラメータを int 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @param name パラメータの名前
     * @param defaultValue パラメータのデフォルト値
     * @return パラメータを変換した int 値
     */
    private static int convertToIntegerValue(Map map, String name, int defaultValue) {

        String strValue = (String)map.get(name);
        int intValue = defaultValue;

        if ((strValue != null) && (strValue.length() > 0)) {
            intValue = Integer.parseInt(strValue);
        }

        return intValue;

    }

}

/*
 * $Log: StationedPathParametersValidator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
