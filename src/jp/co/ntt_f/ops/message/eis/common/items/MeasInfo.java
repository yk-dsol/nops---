package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] 計測情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class MeasInfo extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測不能であることを示す値です。
     */
    private static final short UNMEASURABLE = (short)0x3FF;

    /**
     * 通知内容としての有効数値の最小値です。
     */
    private static final short MIN = (short)0x004;

   /**
     * Null オブジェクトです。
     */
    public static final MeasInfo NULL = new MeasInfo();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasInfo() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンス化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measInfo 計測情報
     */
    public MeasInfo(short measInfo) {
        super(measInfo);
    }

    /**
     * <p>[概 要] 値が計測不能かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 値が計測不能なら true、そうでなければ false
     */
    public boolean isUnmeasurable() {
        return (value == UNMEASURABLE);
    }

    /**
     * <p>[概 要] 値が通知内容としての有効数値(4以上)かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 値が有効数値なら true、そうでなければ false
     */
    public boolean isAvailable() {
        return (value >= MIN);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new MeasInfo();
    }

}

/*
 * $Log: MeasInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
