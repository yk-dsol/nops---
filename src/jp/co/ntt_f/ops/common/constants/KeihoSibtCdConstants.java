package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 警報識別CDの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class KeihoSibtCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoSibtCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 地気変化通知であることを示します。
     */
    public static final int CHANGE_GROUND = 1;

    /**
     * 計測しきい値警報であることを示します。
     */
    public static final int MEAS_THRESHOLD = 2;

    /**
     * 時間しきい値警報であることを示します。
     */
    public static final int TIME_THRESHOLD = 3;

    /**
     * マクロ警報であることを示します。
     */
    public static final int MACRO = 4;

    /**
     * 通信異常警報であることを示します。
     */
    public static final int COMM_TROUBLE = 5;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KeihoSibtCdConstants() {
    }

}

/*
 * $Log: KeihoSibtCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */