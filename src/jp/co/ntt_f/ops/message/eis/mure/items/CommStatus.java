package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] 通信状態を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class CommStatus extends AbstractShortItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommStatus.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通信異常復旧を示す値です。
     */
    private static final short FLG_NORMAL = (short)0;

    /**
     * 通信異常発生を示す値です。
     */
    private static final short FLG_ABNORMAL = (short)1;

    /**
     * Null オブジェクトです。
     */
    public static final CommStatus NULL = new CommStatus();

    /**
     * 通信異常復旧を示すインスタンスです。
     */
    public static final CommStatus NORMAL = new CommStatus(FLG_NORMAL);

    /**
     * 通信異常発生を示すインスタンスです。
     */
    public static final CommStatus ABNORMAL = new CommStatus(FLG_ABNORMAL);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommStatus() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。
     * <p>[詳 細] 指定された初期値でインスタンス化します。
     * <p>[備 考] 特にありません。
     * @param commStatus 通信状態
     */
    public CommStatus(short commStatus) {
        super(commStatus);
    }

    /**
     * <p>[概 要] 通信異常復旧であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常なら true、そうでなければ false
     */
    public boolean isNormal() {
        return (value == FLG_NORMAL);
    }

    /**
     * <p>[概 要] 通信異常発生であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 異常なら true、そうでなければ false
     */
    public boolean isAbnormal() {
        return (value == FLG_ABNORMAL);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new CommStatus();
    }

    /**
     * <p>[概 要] 値が範囲内であるか判定します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return (value == FLG_NORMAL || value == FLG_ABNORMAL);
    }

}

/*
 * $Log: CommStatus.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

