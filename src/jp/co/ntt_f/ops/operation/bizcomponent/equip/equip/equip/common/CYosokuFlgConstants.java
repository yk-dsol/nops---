package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

/**
 * <p>[概 要] 予測値フラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 青木 信孝
 */
public final class CYosokuFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CYosokuFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 初期情報を表します。
     */
    public static final int INITIAL_VALUE_INFO = 0;

    /**
     * 予測値情報を表します。
     */
    public static final int ESTIMATE_VALUE_INFO = -1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CYosokuFlgConstants() {

    }
}

/*
 * $Log: CYosokuFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
