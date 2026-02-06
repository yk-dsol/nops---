package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteArrayItem;

/**
 * <p>[概 要] RE状態を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] RE状態は MURE/IMRE によって設定される項目であり、通信サーバ上の
 *            業務プログラムは常に値を参照するのみとなります。
 *            このため、このクラスでは明示的な初期値を与えることが可能となる
 *            コンストラクタは提供しません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public final class REStat extends AbstractByteArrayItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: REStat.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final REStat NULL = new REStat();

    /**
     * バイト配列のサイズです。
     */
    public static final int SIZE = 2;

    /**
     * データ未採取フラグを示す値です。
     */
    private static final byte FLG_DATA_UNEXTR = (byte)0x80;

    /**
     * 現在ＲＥ通信異常発生中フラグを示す値です。
     */
    private static final byte FLG_NOW_COMM_ERROR = (byte)0x40;

    /**
     * 終日ＲＥ通信異常発生中フラグを示す値です。
     */
    private static final byte FLG_FULLTIME_COMM_ERROR = (byte)0x20;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public REStat() {
        super(SIZE);
    }

    /**
     * <p>[概 要] データ未採取であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ未採取なら true、そうでなければ false
     */
    public boolean isDataUnExtr() {
        return ((bytes[0] & FLG_DATA_UNEXTR) == FLG_DATA_UNEXTR);
    }

    /**
     * <p>[概 要] 現在ＲＥ通信異常発生中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在ＲＥ通信異常発生中なら true、そうでなければ false
     */
    public boolean isNowCommError() {
        return ((bytes[0] & FLG_NOW_COMM_ERROR) == FLG_NOW_COMM_ERROR);
    }

    /**
     * <p>[概 要] 終日ＲＥ通信異常発生中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終日ＲＥ通信異常発生中なら true、そうでなければ false
     */
    public boolean isFullTimeCommError() {
        return ((bytes[0] & FLG_FULLTIME_COMM_ERROR) == FLG_FULLTIME_COMM_ERROR);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new REStat();
    }

}

/*
 * $Log: REStat.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
