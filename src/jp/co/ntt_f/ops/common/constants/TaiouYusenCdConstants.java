package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 対応優先ＣＤの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 馬場 宝伯
 */
public final class TaiouYusenCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouYusenCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 重要（停電警報、ＳＭＪ）を表します。
     */
    public static final int IMPORTANT = 0;

    /**
     * 一般（初期値）を表します。
     */
    public static final int GENERAL = 1;

    /**
     * 保全（保全ＵＳしきい値警報の時）を表します。
     */
    public static final int PRESERVATION = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TaiouYusenCdConstants() {
    }

}

/*
 * $Log: TaiouYusenCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */