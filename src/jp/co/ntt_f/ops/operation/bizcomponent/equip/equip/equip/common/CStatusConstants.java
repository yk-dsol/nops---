package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

/**
 * <p>[概 要] 依頼承認ステータスの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class CStatusConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CStatusConstants.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * データ作成中を表します。
     */
    public static final int DATA_MAKING = 0;

    /**
     * データ登録済を表します。
     */
    public static final int DATA_REGISTERED = 1;

    /**
     * 通常監視依頼済を表します。
     */
    public static final int MONITOR_REQUEST = 2;

    /**
     * 通常監視承認を表します。
     */
    public static final int MONITOR_APPROVAL = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CStatusConstants() {

    }
}

/*
 * $Log: CStatusConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */