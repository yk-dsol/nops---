package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] データ作成識別ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class DataSasbtCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSasbtCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 更新対象Ｅｎ群（ビル）を表します。
     */
    public static final int BILL_EN = 1;

    /**
     * 更新対象Ｅｎ群（ＲＥ）を表します。
     */
    public static final int RE_EN = 2;

    /**
     * 更新対象Ｅｎ群（ＳＮＭＰ）を表します。
     */
    public static final int SNMP_EN = 3;

    /**
     * 通常監視依頼を表します。
     */
    public static final int NTRL_EN = 9;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DataSasbtCdConstants() {
    }
}

/*
 * $Log: DataSasbtCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */