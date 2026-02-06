package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 試験結果（Ｂ系）ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/17 伊藤正顕 CWK2-0260SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/05/17 伊藤正顕 CWK2-0260SI4 故障改修
 */
public final class SikenKBCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SikenKBCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 正常を表します。
     */
    public static final int NOMAL = 0;

    /**
     * ＭＪ試験異常を表します。
     */
    public static final int MJ = 1;

    /**
     * ＭＮ試験異常を表します。
     */
    public static final int MN = 2;

    /**
     * ＭＪ／ＭＮ試験異常を表します。
     */
    public static final int MJ_MN = 3;

    /**
     * 検出順序異常を表します。
     */
    public static final int ORDER = 4;

    /**
     * 旧Ｂ系接続を表します。
     */
    public static final int OLD_BSYSTEM = 5;

    /**
     * 通信異常を表します。
     */
    public static final int COMM_TROUBLE = 9;

    //CKW2-260SI4 追加開始
    /**
     * 初期値を表します。
     */
    public static final int INIT_VALUE = 10;
    //CKW2-260SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SikenKBCdConstants() {

    }
}

/*
 * $Log: SikenKBCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */