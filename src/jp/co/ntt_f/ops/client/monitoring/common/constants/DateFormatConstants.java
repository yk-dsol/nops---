package jp.co.ntt_f.ops.client.monitoring.common.constants;

/**
 * <p>[概 要] 日付をあらわす文字列の書式を定義したクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class DateFormatConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DateFormatConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 監視画面で一般的に扱う日付型のフォーマットです。
     */
    public static final String DATE_FORMAT = "yyyy/MM/dd HH:mm:ss";

    /**
     * 監視画面で表示時に扱う日付型のフォーマットです。
     */
    public static final String DISP_DATE_FORMAT = "MM/dd HH:mm";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private DateFormatConstants() {
    }

}


/*
 * $Log: DateFormatConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
