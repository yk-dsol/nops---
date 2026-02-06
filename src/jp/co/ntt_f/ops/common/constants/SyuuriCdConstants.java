package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 修理措置状態ＣＤの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public final class SyuuriCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SyuuriCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未実施（初期状態）を表します。
     */
    public static final int YET = 0;

    /**
     * 修理・措置中（保守支援ＷＥＢから変更依頼時）を表します。
     */
    public static final int EXECUTING = 1;

    /**
     * 仮回復（保守支援ＷＥＢから変更依頼時）を表します。
     */
    public static final int SUB_RECOVERY = 2;

    /**
     * 本回復（保守支援ＷＥＢから変更依頼時）を表します。
     */
    public static final int RECOVERY = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SyuuriCdConstants() {
    }
}

/*
 * $Log: SyuuriCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */