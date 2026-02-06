package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 警報日時識別を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 警報日時識別は、通信サーバ、監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソッドを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class KeihodtSbt extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihodtSbt.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 初期情報を示す定数です。
     */
    private static final byte FLG_INIT = (byte)0;

    /**
     * 変化情報を示す定数です。
     */
    private static final byte FLG_CHG = (byte)1;

    /**
     * 初期情報を示すインスタンスです。
     */
    public static final KeihodtSbt INIT = new KeihodtSbt(FLG_INIT);

    /**
     * 変化情報を示すインスタンスです。
     */
    public static final KeihodtSbt CHG = new KeihodtSbt(FLG_CHG);

    /**
     * NULLオブジェクトです。
     */
    public static final KeihodtSbt NULL = new KeihodtSbt();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeihodtSbt() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 警報日時識別
     */
    public KeihodtSbt(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 初期情報であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期情報なら true、そうでなければ false
     */
    public boolean isInit() {
        return (value == FLG_INIT);
    }

    /**
     * <p>[概 要] 変化情報であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変化情報なら true、そうでなければ false
     */
    public boolean isChg() {
        return (value == FLG_CHG);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KeihodtSbt();
    }

}

/*
 * $Log: KeihodtSbt.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */