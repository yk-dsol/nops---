package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] MURE通信状態判定CDの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class MureTushinCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureTushinCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * 未接続であることを示します。
     */
    public static final int DISCONNECT = 0;

    /**
     * MURE接続であることを示します。
     */
    public static final int MURE_CONNECT = 1;

    /**
     * 要求中であることを示します。
     */
    public static final int REQUEST = 2;

    /**
     * 接続済であることを示します。
     */
    public static final int CONNECTED = 3;

    /**
     * 規制中であることを示します。
     */
    public static final int REGULATION = 4;

    /**
     * 通信異常であることを示します。
     */
    public static final int COMM_TROUBLE = 5;

    /**
     * 未設置であることを示します。
     */
    public static final int NOT_INSTALLED = 6;

    /**
     * 要求待ちであることを示します。
     */
    public static final int WAIT_FOR_REQUEST = 7;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MureTushinCdConstants() {
    }

}

/*
 * $Log: MureTushinCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
