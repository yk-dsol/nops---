package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 端末種別CDの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class TermSbtConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermSbtConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視端末の端末種別CDです。
     */
    public static final int MONITORING = 1;

    /**
     * 統制措置端末の端末種別CDです。
     */
    public static final int CONTROL = 2;

    /**
     * 災対/情報表示端末の端末種別CDです。
     */
    public static final int COUNTER_MEASURE = 3;

    /**
     * お客様監視端末の端末種別CDです。
     */
    public static final int CUSTOMER_MONITORING = 4;

    /**
     * お客様端末の端末種別CDです。
     */
    public static final int CUSTOMER = 5;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TermSbtConstants() {
    }

}

/*
 * $Log: TermSbtConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */