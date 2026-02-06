package jp.co.ntt_f.ops.message.eis.base.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractIntItem;

/**
 * <p>[概 要] 通信方式区分を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class CommMethodDiv extends AbstractIntItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommMethodDiv.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 片方向通信を示します。
     */
    private static final int VALUE_SIMPLEX = 1;

    /**
     * 双方向通信を示します。
     */
    private static final int VALUE_DUPLEX = 2;

    /**
     * Null オブジェクトです。
     */
    public static final CommMethodDiv NULL = new CommMethodDiv();

    /**
     * 片方向通信を示す定数オブジェクトです。
     */
    public static final CommMethodDiv SIMPLEX = new CommMethodDiv(VALUE_SIMPLEX);

    /**
     * 双方向通信を示す定数オブジェクトです。
     */
    public static final CommMethodDiv DUPLEX = new CommMethodDiv(VALUE_DUPLEX);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommMethodDiv() {
        this(0);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param commMethodDiv 通信方式区分
     */
    public CommMethodDiv(int commMethodDiv) {
        super(commMethodDiv);
    }

    /**
     * <p>[概 要] 片方向通信であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 片方向通信なら true、そうでなければ false
     */
    public boolean isSimplex() {
        return (value == VALUE_SIMPLEX);
    }

    /**
     * <p>[概 要] 双方向通信であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 双方向通信なら true、そうでなければ false
     */
    public boolean isDuplex() {
        return (value == VALUE_DUPLEX);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new CommMethodDiv();
    }

}

/*
 * $Log: CommMethodDiv.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
