package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

/**
 * <p>[概 要] 自動遠隔試験対象フラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class CAutosikenFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CAutosikenFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 対象外を表します。
     */
    public static final int FLAG_OFF = 0;

    /**
     * 対象を表します。
     */
    public static final int FLAG_ON = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CAutosikenFlgConstants() {

    }
}

/*
 * $Log: CAutosikenFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
