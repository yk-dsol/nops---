package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] ユニット取得形式ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class UnitGetTypeCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitGetTypeCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 指定無しを表します。
     */
    public static final int NONE = 0;

    /**
     * 運転状態を表します。
     */
    public static final int OPERATION_STATE = 1;

    /**
     * 搭載数を表します。
     */
    public static final int LOAD_NUMBER = 2;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private UnitGetTypeCdConstants() {

    }
}

/*
 * $Log: UnitGetTypeCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */