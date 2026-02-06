package jp.co.ntt_f.ops.message.eis.base.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractIntItem;

/**
 * <p>[概 要] 通信方向区分を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class CommDirectionDiv extends AbstractIntItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommDirectionDiv.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 上りを示します。
     */
    private static final int VALUE_UPSTREAM = 1;

    /**
     * 下りを示します。
     */
    private static final int VALUE_DOWNSTREAM = 2;

    /**
     * Null オブジェクトです。
     */
    public static final CommDirectionDiv NULL = new CommDirectionDiv();

    /**
     * 上りを示す定数オブジェクトです。
     */
    public static final CommDirectionDiv UPSTREAM = new CommDirectionDiv(VALUE_UPSTREAM);

    /**
     * 下りを示す定数オブジェクトです。
     */
    public static final CommDirectionDiv DOWNSTREAM = new CommDirectionDiv(VALUE_DOWNSTREAM);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommDirectionDiv() {
        this(0);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param commDirectionDiv 通信方向区分
     */
    public CommDirectionDiv(int commDirectionDiv) {
        super(commDirectionDiv);
    }

    /**
     * <p>[概 要] 上りであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上りなら true、そうでなければ false
     */
    public boolean isUpstream() {
        return (value == VALUE_UPSTREAM);
    }

    /**
     * <p>[概 要] 下りであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下りなら true、そうでなければ false
     */
    public boolean isDownstream() {
        return (value == VALUE_DOWNSTREAM);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new CommDirectionDiv();
    }

}

/*
 * $Log: CommDirectionDiv.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
