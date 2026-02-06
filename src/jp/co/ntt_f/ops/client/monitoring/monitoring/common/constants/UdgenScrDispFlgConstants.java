package jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants;


/**
 * <p>[概 要] 警報キャッシュ警報情報の発生中画面表示フラグの定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class UdgenScrDispFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenScrDispFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 表示しないを表します。
     */
    public static final int DISP_NONE = 0;

    /**
     * 表示するを表します。
     */
    public static final int DISP_YES = 1;

    /**
     * 削除対象警報を表します。
     */
    public static final int DELETE_ALARM = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private UdgenScrDispFlgConstants() {
    }

}


/*
 * $Log: UdgenScrDispFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
