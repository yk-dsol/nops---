package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 計測値エラーコードの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class KeisokuErrCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeisokuErrCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未取得（初期値）を表します。
     */
    public static final int INITIAL_VALUE = 0;

    /**
     * 正常を表します。
     */
    public static final int NORMAL = 1;

    /**
     * 計測不能を表します。
     */
    public static final int MEASUREMENT_BAD = 2;

    /**
     * 計測値異常を表します。
     */
    public static final int MEASUREMENT_VALUE_TROUBLE = 3;

    /**
     * 通信異常を表します。
     */
    public static final int COMMUNICATION_TROUBLE = 4;

    /**
     * 業務規制中を表します。
     */
    public static final int REGULATION_DURING = 5;

    /**
     * 計測端子なしを表します。
     */
    public static final int NO_MEASUREMENT_TERMINAL = 9;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KeisokuErrCdConstants() {
    }

}

/*
 * $Log: KeisokuErrCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */