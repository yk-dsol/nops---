package jp.co.ntt_f.ops.message.eis.base.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractIntItem;

/**
 * <p>[概 要] メッセージ配達フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MsgDeliveryFlag extends AbstractIntItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgDeliveryFlag.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ配達しないことを示します。
     */
    private static final int VALUE_NOT_DELIVERED = 0;

    /**
     * メッセージ配達することを示します。
     */
    private static final int VALUE_DELIVERED = 1;

    /**
     * Null オブジェクトです。
     */
    public static final MsgDeliveryFlag NULL = new MsgDeliveryFlag();

    /**
     * メッセージ配達することを示す値が設定された定数オブジェクトです。
     */
    public static final MsgDeliveryFlag DELIVERED = new MsgDeliveryFlag(VALUE_DELIVERED);

    /**
     * メッセージ配達しないことを示す値が設定された定数オブジェクトです。
     */
    public static final MsgDeliveryFlag NOT_DELIVERED = NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MsgDeliveryFlag() {
        this(VALUE_NOT_DELIVERED);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgDeliveryFlag メッセージ配達フラグ
     */
    public MsgDeliveryFlag(int msgDeliveryFlag) {
        super(msgDeliveryFlag);
    }

    /**
     * <p>[概 要] メッセージ配達するかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ配達するなら true、そうでなければ false
     */
    public boolean isDelivered() {
        return (value == VALUE_DELIVERED);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new MsgDeliveryFlag();
    }

}

/*
 * $Log: MsgDeliveryFlag.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
