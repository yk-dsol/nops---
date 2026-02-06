package jp.co.ntt_f.ops.client.common.constants;

/**
 * <p>[概 要] アラーム通知種別の定数を管理します。</p>
 * <p>[詳 細] アラーム通知、逸脱簡易しきい値通知、簡易しきい値終了通知を表す定数。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/03/26 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/03/26 方 頴慧 初版
 */
public final class NoticeInfoKanniKindConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoKanniKindConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 1:アラーム通知を表します。
     */
    public static final int NOTICE_FLG = 1;

    /**
     * 2:逸脱簡易しきい値通知を表します。
     */
    public static final int KANNI_FLG = 2;

    /**
     * 3:簡易しきい値終了通知を表します。
     */
    public static final int KANNIEND_FLG = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private NoticeInfoKanniKindConstants() {
    }
}

/*
 * $Log: NoticeInfoKanniKindConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */