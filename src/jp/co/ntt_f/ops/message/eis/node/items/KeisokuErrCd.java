package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 計測値エラーＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 計測値エラーＣＤは通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class KeisokuErrCd extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeisokuErrCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未取得(初期値)を示す定数です。
     */
    private static final byte FLG_NON_GET = (byte)0;

    /**
     * 正常を示す定数です。
     */
    private static final byte FLG_NORMAL = (byte)1;

    /**
     * 計測不能を示す定数です。
     */
    private static final byte FLG_MEAS_IMPOSSIBLE = (byte)2;

    /**
     * 計測値異常を示す定数です。
     */
    private static final byte FLG_MEAS_VAL_TRBL = (byte)3;

    /**
     * 通信異常を示す定数です。
     */
    private static final byte FLG_COMM_TRBL = (byte)4;

    /**
     * 業務規制中を示す定数です。
     */
    private static final byte FLG_RGLT = (byte)5;

    /**
     * 計測端子なしを示す定数です。
     */
    private static final byte FLG_TERM_NONEXIST = (byte)9;

    /**
     * NULLオブジェクトです。
     */
    public static final KeisokuErrCd NULL = new KeisokuErrCd();

    /**
     * 未取得(初期値)を示すインスタンスです。
     */
    public static final KeisokuErrCd NON_GET = new KeisokuErrCd(FLG_NON_GET);

    /**
     * 正常を示すインスタンスです。
     */
    public static final KeisokuErrCd NORMAL = new KeisokuErrCd(FLG_NORMAL);

    /**
     * 計測不能を示すインスタンスです。
     */
    public static final KeisokuErrCd MEAS_IMPOSSIBLE = new KeisokuErrCd(FLG_MEAS_IMPOSSIBLE);

    /**
     * 計測値異常を示すインスタンスです。
     */
    public static final KeisokuErrCd MEAS_VAL_TRBL = new KeisokuErrCd(FLG_MEAS_VAL_TRBL);

    /**
     * 通信異常を示すインスタンスです。
     */
    public static final KeisokuErrCd COMM_TRBL = new KeisokuErrCd(FLG_COMM_TRBL);

    /**
     * 業務規制中を示すインスタンスです。
     */
    public static final KeisokuErrCd RGLT = new KeisokuErrCd(FLG_RGLT);

    /**
     * 計測端子なしを示すインスタンスです。
     */
    public static final KeisokuErrCd TERM_NONEXIST = new KeisokuErrCd(FLG_TERM_NONEXIST);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 初期値「nul(-1)」です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeisokuErrCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 計測値エラーＣＤ
     */
    public KeisokuErrCd(byte cd) {
        super(cd);
    }

    /**
     * <p>[概 要] 計測値エラーＣＤが未取得(初期値)かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーＣＤが未取得(初期値)なら true、そうでなければ false
     */
    public boolean isNonGet() {
        return (value == FLG_NON_GET);
    }

    /**
     * <p>[概 要] 計測値エラーＣＤが正常かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーＣＤが正常なら true、そうでなければ false
     */
    public boolean isNormal() {
        return (value == FLG_NORMAL);
    }

    /**
     * <p>[概 要] 計測値エラーＣＤが計測不能かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーＣＤが計測不能なら true、そうでなければ false
     */
    public boolean isMeasimpposible() {
        return (value == FLG_MEAS_IMPOSSIBLE);
    }

    /**
     * <p>[概 要] 計測値エラーＣＤが計測値異常かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーＣＤが計測値異常なら true、そうでなければ false
     */
    public boolean isMeasValTrbl() {
        return (value == FLG_MEAS_VAL_TRBL);
    }

    /**
     * <p>[概 要] 計測値エラーＣＤが通信異常かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーＣＤが通信異常なら true、そうでなければ false
     */
    public boolean isCommTrbl() {
        return (value == FLG_COMM_TRBL);
    }

    /**
     * <p>[概 要] 計測値エラーＣＤが業務規制中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーＣＤが業務規制中なら true、そうでなければ false
     */
    public boolean isRglt() {
        return (value == FLG_RGLT);
    }

    /**
     * <p>[概 要] 計測値エラーＣＤが計測端子なしかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーＣＤが計測端子なしなら true、そうでなければ false
     */
    public boolean isTermNonexist() {
        return (value == FLG_TERM_NONEXIST);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KeisokuErrCd();
    }

}

/*
 * $Log: KeisokuErrCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */