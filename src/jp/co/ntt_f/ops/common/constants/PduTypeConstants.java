package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] ＰＤＵタイプの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public final class PduTypeConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PduTypeConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＧｅｔＲｅｑｕｅｓｔであることを示します。
     */
    public static final String GETREQUEST = "0";

    /**
     * ＧｅｔＮｅｘｔＲｅｑｕｅｓｔであることを示します。
     */
    public static final String GETNEXTREQUEST = "1";

    /**
     * ＧｅｔＲｅｓｐｏｎｓｅであることを示します。
     */
    public static final String GETRESPONSE = "2";

    /**
     * ＧｅｔＮｅｘｔＲｅｑｕｅｓｔであることを示します。
     */
    public static final String SETREQUEST = "3";

    /**
     * Ｔｒａｐであることを示します。
     */
    public static final String TRAP = "4";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private PduTypeConstants() {
    }

}

/*
 * $Log: PduTypeConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */