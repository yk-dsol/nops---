package jp.co.ntt_f.ops.base.services.timer;

import java.util.Map;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] タイマ管理機能の動作パラメータを検証するためのヘルパークラスです。</p>
 * <p>[詳 細] タイマ管理機能の動作パラメータについては以下のとおりとなります。</p>
 * <b>パラメータ詳細</b>
 * <table width="95%" border="1">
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
 *         <td>スケジューラが同時に使用するタイマの個数です。</td>
 *         <td align="center">&nbsp;</td>
 *         <td align="center">1</td>
 *         <td>スケジューラがタスクをスケジュールするために内部で使用する
 *             java.util.Timer の個数です。<br>
 *             2 以上の値を指定した場合、スケジューラはラウンドロビン形式で
 *             個々の Timer に対してタスクをスケジュールします。<br>
 *             1 つの Timer に登録されるタスクの数を減少させたい場合は、
 *             この値を増加させて下さい。</td>
 *         <td>1 以上 2^31 - 1 以下であること</td>
 *     </tr>
 *     <tr>
 *         <td>THREAD_POOL_SIZE</td>
 *         <td>タスク実行スレッドプールのスレッド数です。</td>
 *         <td align="center">&nbsp;</td>
 *         <td align="center">1</td>
 *         <td>スケジュールされたタスクを実行するスレッドプールのスレッド数です。</td>
 *         <td>1 以上 2^31 - 1 以下であること</td>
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
final class TimerServiceParametersValidator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerServiceParametersValidator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スケジューラが同時に使用するタイマの個数をパラメータマップから取得するためのキーです。
     */
    private static final String CONCURRENCY_LEVEL = "CONCURRENCY_LEVEL";

    /**
     * タスク実行スレッドプールのスレッド数をパラメータマップから取得するためのキーです。
     */
    private static final String THREAD_POOL_SIZE = "THREAD_POOL_SIZE";

    /**
     * スケジューラが同時に使用するタイマの個数の最小値です。
     */
    private static final int MIN_CONCURRENCY_LEVEL = 1;

    /**
     * タスク実行スレッドプールのスレッド数の最小値です。
     */
    private static final int MIN_THREAD_POOL_SIZE = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TimerServiceParametersValidator() {
    }

    /**
     * <p>[概 要] タイマ管理機能の動作パラメータを検証し、検証結果を返します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>タイマ管理機能の動作パラメータを検証します。</li>
     * <li>不正なパラメータを検出しなかった場合は、パラメータオブジェクトを生成し、
     *     今回指定されたパラメータ値を設定します。</li>
     * <li>上記で生成したパラメータオブジェクトを返します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @return 今回指定されたパラメータ値を格納したオブジェクト
     * @throws ComwareAppInitFinException 不正なパラメータを検出した場合
     */
    static TimerServiceParameters validate(Map map) throws ComwareAppInitFinException {

        if (map == null) {
            throw new ComwareAppInitFinException("Parameter map is null");
        }

        validateIntegerParam(
            map, CONCURRENCY_LEVEL, MIN_CONCURRENCY_LEVEL, Integer.MAX_VALUE);

        validateIntegerParam(
            map, THREAD_POOL_SIZE, MIN_THREAD_POOL_SIZE, Integer.MAX_VALUE);

        return createTimerServiceParameters(map);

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
                    + ") must be greater than or equal to " + minValue);
            } else if (intValue > maxValue) {
                throw new ComwareAppInitFinException("Parameter(" + name
                    + ") must be less than or equal to " + maxValue);
            }
        }

    }

    /**
     * <p>[概 要] 今回指定されたパラメータ値を格納したオブジェクトを生成します。</p>
     * <p>[詳 細] パラメータオブジェクトを生成し、今回指定されたパラメータ値を
     *            設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @return 今回指定されたパラメータ値を格納したオブジェクト
     */
    private static TimerServiceParameters createTimerServiceParameters(Map map) {

        int newConcurrencyLevel
            = convertToIntegerValue(map, CONCURRENCY_LEVEL, MIN_CONCURRENCY_LEVEL);

        int newThreadPoolSize
            = convertToIntegerValue(map, THREAD_POOL_SIZE, MIN_THREAD_POOL_SIZE);

        TimerServiceParameters params = new TimerServiceParameters();

        params.setConcurrencyLevel(newConcurrencyLevel);
        params.setThreadPoolSize(newThreadPoolSize);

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
 * $Log: TimerServiceParametersValidator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
