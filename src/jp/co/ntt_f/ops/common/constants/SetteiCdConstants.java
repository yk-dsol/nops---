package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 設定状況CDの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class SetteiCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetteiCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ブロック支店までであることを示します。
     */
    public static final int BLOC = 1;

    /**
     * 県域支店までであることを示します。
     */
    public static final int REGION = 2;

    /**
     * サービスセンタまでであることを示します。
     */
    public static final int SC = 3;

    /**
     * ビルまでであることを示します。
     */
    public static final int BUILDING = 4;

    /**
     * 装置までであることを示します。
     */
    public static final int EQUIPMENT = 5;

    /**
     * 全表示であることを示します。
     */
    public static final int ALL = 6;

    /**
     * 個別設定であることを示します。
     */
    public static final int INDIVIDUAL = 7;

    /**
     * 業拡設備有りであることを示します。
     */
    public static final int EXBIZ_EQUIP_ON = 8;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SetteiCdConstants() {
    }

}

/*
 * $Log: SetteiCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
