package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 診断情報採取状態フラグの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/8/16 CWK2-0144PT2 対応。
 *            2006/12/20 v2_2-22 変更。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/8/16 広瀬 直之 初版
 * @author 2006/12/20 鄭林琳 v2_2-22 変更
 */
public final class ShindanStateFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ShindanStateFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 採取中を表します。
     */
    public static final int DURING  = 1;

    /**
     * 採取済を表します。
     */
    public static final int FINISHED = 2;
 
    //v2_2-22 追加開始
    /**
     * 他装置診断有を表します。
     */
    public static final int OTHER = 3;
    //v2_2-22 追加終了
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ShindanStateFlgConstants() {
    }

}

/*
 * $Log: ShindanStateFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */