package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 自動配信対象フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動配信対象フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class AutoDevFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoDevFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対象外を示す変数です。
     */
    private static final byte FLG_NONTARGET = (byte)0;

    /**
     * 対象を示す変数です。
     */
    private static final byte FLG_TARGET = (byte)1;

    /**
     * 対象外を示すインスタンスです。
     */
    public static final AutoDevFlg NONTARGET = new AutoDevFlg(FLG_NONTARGET);

    /**
     * 対象を示すインスタンスです。
     */
    public static final AutoDevFlg TARGET = new AutoDevFlg(FLG_TARGET);

    /**
     * Null オブジェクトです。
     */
    public static final AutoDevFlg NULL = new AutoDevFlg();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoDevFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 自動配信対象フラグ
     */
    public AutoDevFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 対象外であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象外なら true、そうでなければ false
     */
    public boolean isNonTarget() {
        return (value == FLG_NONTARGET);
    }

    /**
     * <p>[概 要] 対象であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象なら true、そうでなければ false
     */
    public boolean isTarget() {
        return (value == FLG_TARGET);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new AutoDevFlg();
    }

}

/*
 * $Log: AutoDevFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

