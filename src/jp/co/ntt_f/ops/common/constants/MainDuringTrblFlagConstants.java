package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] Ｍ系異常中フラグの定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスは定数のみを定義します。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/5 v3_1-43 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2007/11/5 宮澤 宇寛 v3_1-43 変更
 */
public final class MainDuringTrblFlagConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainDuringTrblFlagConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 正常を表します。
     */
    public static final int NORMAL = 0;

    /**
     * 異常中を表します。
     */
    public static final int TROUBLE = 1;

    //v3_1-43 追加開始
    /**
     * Ｂ系監視中を表します。
     */
    public static final int BKUP_MONITORING = 2;
    //v3_1-43 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MainDuringTrblFlagConstants() {
    }

}

/*
 * $Log: MainDuringTrblFlagConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */