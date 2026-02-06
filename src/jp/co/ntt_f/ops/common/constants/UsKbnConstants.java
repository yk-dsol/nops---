package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 運転・試験区分の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class UsKbnConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UsKbnConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 遠隔試験を表します。
     */
    public static final int REMOTE_TEST = 1;

    /**
     * 遠隔警報試験を表します。
     */
    public static final int REMOTE_ALARM_TEST = 2;

    /**
     * 運転状態情報を表します。
     */
    public static final int STATE_INFO = 3;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private UsKbnConstants() {

    }
}

/*
 * $Log: UsKbnConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */