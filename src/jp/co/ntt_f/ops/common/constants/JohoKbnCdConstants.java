package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 情報区分ＣＤの定数を管理します。</p>
 * <p>[詳 細] 情報区分ＣＤは対応情報登録時に設定され、対応履歴の自動追加の判断に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public final class JohoKbnCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JohoKbnCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＢＬ（監視対象）を表します。
     */
    public static final int BL_MONITOR_ON = 1;

    /**
     * ＢＬ（監視対象外）を表します。
     */
    public static final int BL_MONITOR_OFF = 2;

    /**
     * 業拡（監視対象）を表します。
     */
    public static final int EXBIZ_MONITOR_ON = 3;

    /**
     * 業拡（監視対象外）を表します。
     */
    public static final int EXBIZ_MONITOR_OFF = 4;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private JohoKbnCdConstants() {
    }

}

/*
 * $Log: JohoKbnCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */