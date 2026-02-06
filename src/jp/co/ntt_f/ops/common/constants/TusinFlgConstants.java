package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 通信ＳＶ状態フラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変－このクラスのインスタンスは定数として扱えます。
 *            外部での同期の必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/15 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/15 鈴木 加奈 初版
 */
public final class TusinFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TusinFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視中を示す定数です。
     */
    public static final int MONITORING = 0;

    /**
     * 監視待機を示す定数です。
     */
    public static final int MONITOR_WAIT = 1;

    /**
     * 接続待機を示す定数です。
     */
    public static final int CONNECT_WAIT = 2;

    /**
     * 切断待機を示す定数です。
     */
    public static final int DISCNCT_WAIT = 3;

    /**
     * 閉塞を示す定数です。
     */
    public static final int CLOSE = 9;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TusinFlgConstants() {
    }
}

/*
 * $Log: TusinFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
