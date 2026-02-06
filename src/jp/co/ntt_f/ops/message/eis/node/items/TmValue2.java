package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractIntItem;

/**
 * <p>[概 要] 時間しきい値２設定値を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 時間しきい値２設定値は通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽　秀樹
 */
public final class TmValue2 extends AbstractIntItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TmValue2.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * NULLオブジェクトです。
     */
    public static final TmValue2 NULL = new TmValue2();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TmValue2() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 時間しきい値２設定値
     */
    public TmValue2(int val) {
        super(val);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return　このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new TmValue2();
    }

}

/*
 * $Log: TmValue2.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
