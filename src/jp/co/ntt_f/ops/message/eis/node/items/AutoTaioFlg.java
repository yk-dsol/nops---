package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 自動対応管理フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動対応管理フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class AutoTaioFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoTaioFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対象外を示す変数です。
     */
    private static final byte FLG_NON = (byte)0;

    /**
     * 自動対応を示す変数です。
     */
    private static final byte FLG_AUTO = (byte)1;

    /**
     * 対応外を示すインスタンスです。
     */
    public static final AutoTaioFlg NON_CORRESPOND = new AutoTaioFlg(FLG_NON);

    /**
     * 自動対応を示すインスタンスです。
     */
    public static final AutoTaioFlg AUTO_CORRESPOND = new AutoTaioFlg(FLG_AUTO);

    /**
     * Null オブジェクトです。
     */
    public static final AutoTaioFlg NULL = new AutoTaioFlg();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoTaioFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 自動対応管理フラグ
     */
    public AutoTaioFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 対応外であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応外なら true、そうでなければ false
     */
    public boolean isNonCorrespond() {
        return (value == FLG_NON);
    }

    /**
     * <p>[概 要] 自動対応であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動対応なら true、そうでなければ false
     */
    public boolean isAutoCorrespond() {
        return (value == FLG_AUTO);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new AutoTaioFlg();
    }

}

/*
 * $Log: AutoTaioFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
