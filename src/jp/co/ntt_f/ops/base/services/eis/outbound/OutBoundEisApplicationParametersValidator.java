package jp.co.ntt_f.ops.base.services.eis.outbound;

import java.util.Map;

/**
 * <p>[概 要] Eis発呼の初期処理終了処理マネージャに与えられたパラメータを検証します。</p>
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
 *         <td>SERVER_SBT</td>
 *         <td>サーバ種別</td>
 *         <td align="center">△</td>
 *         <td align="center">&nbsp;</td>
 *         <td>発呼先のサーバ種別を設定します。<BR>
 *             初期処理のみ必須</td>
 *         <td>&nbsp;</td>
 *     </tr>
 *     <tr>
 *         <td>EIS_APPLICATION_PREFIX</td>
 *         <td>EISアプリケーション名の接頭辞</td>
 *         <td align="center">○</td>
 *         <td align="center">&nbsp;</td>
 *         <td>RaspberryがEIS接続を管理する単位の
 *            EISアプリケーション名の接頭辞です。
 *         </td>
 *         <td>&nbsp;</td>
 *     </tr>
 *     <tr>
 *         <td>CONNECTION_FACTORY_PREFIX</td>
 *         <td>コネクションファクトリ名の接頭辞</td>
 *         <td align="center">△</td>
 *         <td align="center">&nbsp;</td>
 *         <td>発呼先の発呼コネクションを取得するための
 *             コネクションファクトリ名の接頭辞です。
 *             設定ファイルのXMLの名前と同じになります。
 *            一時パスによるEIS発呼の場合はこの接頭辞は
 *            コネクションファクトリに付きません。<BR>
 *            初期処理のみ必須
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
 * @author 上田 友彦
 */
final class OutBoundEisApplicationParametersValidator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OutBoundEisApplicationParametersValidator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ種別をパラメータマップから取得するためのキーです。
     */
    private static final String SERVER_SBT = "SERVER_SBT";

    /**
     * EISアプリケーション名の接頭辞をパラメータマップから取得するためのキーです。
     */
    private static final String EIS_APPLICATION_PREFIX = "EIS_APPLICATION_PREFIX";

    /**
     * コネクションファクトリ名の接頭辞をパラメータマップから取得するためのキーです。
     */
    private static final String CONNECTION_FACTORY_PREFIX = "CONNECTION_FACTORY_PREFIX";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OutBoundEisApplicationParametersValidator() {
    }

    /**
     * <p>[概 要] Eis発呼の初期処理終了処理マネージャの初期処理に与えられたパラメータを検証し、
     *            検証結果を返します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>Eis発呼の初期処理終了処理マネージャに与えられたパラメータを検証します。</li>
     * <li>不正なパラメータを検出しなかった場合は、パラメータオブジェクトを生成し、
     *     今回指定されたパラメータ値を設定します。</li>
     * <li>上記で生成したパラメータオブジェクトを返します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @return 今回指定されたパラメータ値を格納したオブジェクト
     * @throws OutBoundManagerException 不正なパラメータを検出した場合
     */
    static OutBoundEisApplicationParameters validateInit(Map map) throws OutBoundManagerException {

        if (map == null) {
            throw new OutBoundManagerException("Parameter map is null");
        }

        validateNonNullityParam(map, SERVER_SBT);
        validateNonNullityParam(map, EIS_APPLICATION_PREFIX);
        validateNonNullityParam(map, CONNECTION_FACTORY_PREFIX);

        return createHealthCheckParameters(map);

    }

    /**
     * <p>[概 要] Eis発呼の初期処理終了処理マネージャの終了処理に与えられたパラメータを検証し、
     *            検証結果を返します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>Eis発呼の初期処理終了処理マネージャに与えられたパラメータを検証します。</li>
     * <li>不正なパラメータを検出しなかった場合は、パラメータオブジェクトを生成し、
     *     今回指定されたパラメータ値を設定します。</li>
     * <li>上記で生成したパラメータオブジェクトを返します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @return 今回指定されたパラメータ値を格納したオブジェクト
     * @throws OutBoundManagerException 不正なパラメータを検出した場合
     */
    static OutBoundEisApplicationParameters validateTerm(Map map) throws OutBoundManagerException {

        if (map == null) {
            throw new OutBoundManagerException("Parameter map is null");
        }

        validateNonNullityParam(map, EIS_APPLICATION_PREFIX);

        return createHealthCheckParameters(map);

    }
    /**
     * <p>[概 要] パラメータの必須チェックを行います。</p>
     * <p>[詳 細] パラメータの値が null、または長さゼロの文字列の場合、パラメータ
     *            エラーとして例外をスローします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @param name パラメータの名前
     * @throws OutBoundManagerException パラメータの値が不正だった場合
     */
    private static void validateNonNullityParam(Map map, String name)
        throws  OutBoundManagerException
    {

        String value = (String)map.get(name);

        if ((value == null) || (value.length() == 0)) {
            throw new OutBoundManagerException(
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
    private static OutBoundEisApplicationParameters createHealthCheckParameters(Map map) {

        String newServerSbt = (String)map.get(SERVER_SBT);
        String newEisApplicationPrefix = (String)map.get(EIS_APPLICATION_PREFIX);
        String newConnectionFactoryPrefix = (String)map.get(CONNECTION_FACTORY_PREFIX);

        OutBoundEisApplicationParameters params = new OutBoundEisApplicationParameters();

        params.setServerSbt(newServerSbt);
        params.setEisApplicationPrefix(newEisApplicationPrefix);
        params.setConnectionFactoryPrefix(newConnectionFactoryPrefix);

        return params;

    }

}

/*
 * $Log: OutBoundEisApplicationParametersValidator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
