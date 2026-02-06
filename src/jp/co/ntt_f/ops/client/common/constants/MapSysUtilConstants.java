package jp.co.ntt_f.ops.client.common.constants;

/**
 * <p>[概 要] 地図システム画面表示メソッドの処理結果コードを定義したクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 安田 貴彦
 */
public final class MapSysUtilConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MapSysUtilConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 正常終了コードです。
     */
    public static final String NORMAL = "0";

    /**
     * 未起動エラーです。
     */
    public static final String NOT_EXEC_ERR = "1";

    /**
     * 起動中エラーです。
     */
    public static final String STARTING_ERR = "10";

    /**
     * DB接続エラーです。
     */
    public static final String DB_CONNECT_ERR = "11";

    /**
     * ２重呼び出しエラーです。
     */
    public static final String DUPLICATE_CALL_ERR = "20";

    /**
     * パラメータエラーです。
     */
    public static final String PARAMETER_ERR = "21";

    /**
     * 終了中エラーです。
     */
    public static final String TERMINATE_ERR = "90";

    /**
     * 再起動中エラーです。
     */
    public static final String RESTARTING_ERR = "91";

    /**
     * その他エラーです。
     */
    public static final String OTHER_ERR = "100";

    /**
     * パラメータエラー（サイズ０）です。
     */
    public static final String ZERO_LNG_ERR = "1001";

    /**
     * パラメータエラー（桁数異常）です。
     */
    public static final String MAX_LNG_ERR = "1002";

    /**
     * 地図システム再起動エラーです。
     */
    public static final String START_MAP_ERR = "1003";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MapSysUtilConstants() {
    }

}

/*
 * $Log: MapSysUtilConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
