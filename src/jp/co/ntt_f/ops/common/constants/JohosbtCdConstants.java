package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 情報種別CDの定数定義クラスです。</p>
 * <p>[詳 細] 情報種別CDは対応情報の発行契機を表します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public final class JohosbtCdConstants {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JohosbtCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報を表します。
     */
    public static final int ALARM = 0;

    /**
     * 申告を表します。Declaration
     */
    public static final int DECLARATION = 1;

    /**
     * 問い合わせを表します。
     */
    public static final int INQUIRY = 2;

    /**
     * 作業発見を表します。Work discovery
     */
    public static final int WORK_DISCOVERY = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private JohosbtCdConstants() {

    }
}

/*
 * $Log: JohosbtCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
