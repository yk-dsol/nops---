package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] ユニット数取得対象フラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/26 伊藤正顕 CWK2-0151FC対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/05/26 伊藤正顕 CWK2-0151FC 故障改修
 */
public final class UnitSuSyutkFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitSuSyutkFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 非対象を表します。
     */
    public static final int FLAG_OFF = 0;

    /**
     * 対象を表します。
     */
    public static final int FLAG_ON = 1;

    //CWK2-0151FC 修正開始
    /**
     * 開始対象を表します。
     */
    public static final int FLAG_START = 2;

    /**
     * 終了対象を表します。
     */
    public static final int FLAG_END = 3;
    //CWK2-0151FC 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private UnitSuSyutkFlgConstants() {

    }
}

/*
 * $Log: UnitSuSyutkFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */