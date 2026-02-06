package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 抑止解除種別ＣＤの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変－このクラスのインスタンスは定数として扱えます。
 *            外部での同期の必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class YokukaiSbtCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: YokukaiSbtCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未設定を示す定数です。
     */
    public static final int NON_SETUP = 0;

    /**
     * 警報抑止を示す定数です。
     */
    public static final int ALARM_DETER = 1;

    /**
     * 停電抑止を示す定数です。
     */
    public static final int POWERFAIL_DETER = 2;

    /**
     * 多発抑止を示す定数です。
     */
    public static final int MANY_DETER = 3;

    /**
     * 遠隔試験を示す定数です。
     */
    public static final int REMOTE_TEST = 4;

    /**
     * 劣化試験を示す定数です。
     */
    public static final int LOST_TEST = 5;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private YokukaiSbtCdConstants() {
    }
}

/*
 * $Log: YokukaiSbtCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */