package jp.co.ntt_f.ops.base.services.healthcheck;

import java.util.Map;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] サーバ間ヘルスチェックマネージャに与えられたパラメータを検証します。</p>
 * <p>[詳 細] 与えられるパラメータの内容、およびチェック条件は以下のとおりです。</p>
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
 *         <td>EVENT_ID</td>
 *         <td>イベント ID</td>
 *         <td align="center">○</td>
 *         <td align="center">&nbsp;</td>
 *         <td>サーバ引継処理のイベント ID です。</td>
 *         <td>&nbsp;</td>
 *     </tr>
 *     <tr>
 *         <td>CONNECTION_FACTORY_PREFIX</td>
 *         <td>コネクションファクトリ名の接頭辞</td>
 *         <td align="center">○</td>
 *         <td align="center">&nbsp;</td>
 *         <td>ヘルスチェック専用の発呼コネクションを取得するための
 *             コネクションファクトリ名の接頭辞です。
 *         </td>
 *         <td>&nbsp;</td>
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
final class HealthCheckParametersValidator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckParametersValidator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ引継処理のイベント ID をパラメータマップから取得するためのキーです。
     */
    private static final String EVENT_ID = "EVENT_ID";

    /**
     * コネクションファクトリ名の接頭辞をパラメータマップから取得するためのキーです。
     */
    private static final String CONNECTION_FACTORY_PREFIX = "CONNECTION_FACTORY_PREFIX";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private HealthCheckParametersValidator() {
    }

    /**
     * <p>[概 要] サーバ間ヘルスチェックマネージャに与えられたパラメータを検証し、
     *            検証結果を返します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>サーバ間ヘルスチェックマネージャに与えられたパラメータを検証します。</li>
     * <li>不正なパラメータを検出しなかった場合は、パラメータオブジェクトを生成し、
     *     今回指定されたパラメータ値を設定します。</li>
     * <li>上記で生成したパラメータオブジェクトを返します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @return 今回指定されたパラメータ値を格納したオブジェクト
     * @throws ComwareAppInitFinException 不正なパラメータを検出した場合
     */
    static HealthCheckParameters validate(Map map) throws ComwareAppInitFinException {

        if (map == null) {
            throw new ComwareAppInitFinException("Parameter map is null");
        }

        validateNonNullityParam(map, EVENT_ID);

        validateNonNullityParam(map, CONNECTION_FACTORY_PREFIX);

        return createHealthCheckParameters(map);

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
     * <p>[概 要] 今回指定されたパラメータ値を格納したオブジェクトを生成します。</p>
     * <p>[詳 細] パラメータオブジェクトを生成し、今回指定されたパラメータ値を
     *            設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @return 今回指定されたパラメータ値を格納したオブジェクト
     */
    private static HealthCheckParameters createHealthCheckParameters(Map map) {

        String newEventId = (String)map.get(EVENT_ID);

        String newConnectionFactoryPrefix = (String)map.get(CONNECTION_FACTORY_PREFIX);

        HealthCheckParameters params = new HealthCheckParameters();

        params.setEventId(newEventId);
        params.setConnectionFactoryPrefix(newConnectionFactoryPrefix);

        return params;

    }

}

/*
 * $Log: HealthCheckParametersValidator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
