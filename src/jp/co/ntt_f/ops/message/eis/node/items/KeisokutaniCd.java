package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] 計測単位ＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 計測単位ＣＤは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class KeisokutaniCd extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeisokutaniCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Vを示す定数です。
     */
    private static final short FLG_V = (short)1;

    /**
     * (-)V(極性マイナス)を示す定数です。
     */
    private static final short FLG_MINUS_V = (short)2;

    /**
     * kVを示す定数です。
     */
    private static final short FLG_KV = (short)3;

    /**
     * Aを示す定数です。
     */
    private static final short FLG_A = (short)4;

    /**
     * kAを示す定数です。
     */
    private static final short FLG_KA = (short)5;

    /**
     * VAを示す定数です。
     */
    private static final short FLG_VA = (short)6;

    /**
     * kVAを示す定数です。
     */
    private static final short FLG_KVA = (short)7;

    /**
     * Wを示す定数です。
     */
    private static final short FLG_W = (short)8;

    /**
     * kWを示す定数です。
     */
    private static final short FLG_KW = (short)9;

    /**
     * kvarを示す定数です。
     */
    private static final short FLG_LVAR = (short)10;

    /**
     * kwhを示す定数です。
     */
    private static final short FLG_KWH = (short)11;

    /**
     * Hzを示す定数です。
     */
    private static final short FLG_HZ = (short)12;

    /**
     * Ahを示す定数です。
     */
    private static final short FLG_AH = (short)13;

    /**
     * ℃を示す定数です。
     */
    private static final short FLG_C = (short)14;

    /**
     * lを示す定数です。
     */
    private static final short FLG_L = (short)15;

    /**
     * klを示す定数です。
     */
    private static final short FLG_KL = (short)16;

    /**
     * degを示す定数です。
     */
    private static final short FLG_DEG = (short)17;

    /**
     * Hを示す定数です。
     */
    private static final short FLG_H = (short)18;

    /**
     * _を示す定数です。
     */
    private static final short FLG_UNDERBAR = (short)19;

    /**
     * %を示す定数です。
     */
    private static final short FLG_PERCENT = (short)20;

    /**
     * mAを示す定数です。
     */
    private static final short FLG_MA = (short)21;

    /**
     * %rpmを示す定数です。
     */
    private static final short FLG_PERCENT_RPM = (short)22;

    /**
     * Paを示す定数です。
     */
    private static final short FLG_PA = (short)23;

    /**
     * NULLオブジェクトです。
     */
    public static final KeisokutaniCd NULL = new KeisokutaniCd();

    /**
     * Ｖを示すインスタンスです。
     */
    public static final KeisokutaniCd V = new KeisokutaniCd(FLG_V);

    /**
     * （－）Ｖ（極性マイナス）を示すインスタンスです。
     */
    public static final KeisokutaniCd MINUS_V = new KeisokutaniCd(FLG_MINUS_V);

    /**
     * ｋＶを示すインスタンスです。
     */
    public static final KeisokutaniCd KV = new KeisokutaniCd(FLG_KV);

    /**
     * Ａを示すインスタンスです。
     */
    public static final KeisokutaniCd A = new KeisokutaniCd(FLG_A);

    /**
     * ｋＡを示すインスタンスです。
     */
    public static final KeisokutaniCd KA = new KeisokutaniCd(FLG_KA);

    /**
     * ＶＡを示すインスタンスです。
     */
    public static final KeisokutaniCd VA = new KeisokutaniCd(FLG_VA);

    /**
     * ｋＶＡを示すインスタンスです。
     */
    public static final KeisokutaniCd KVA = new KeisokutaniCd(FLG_KVA);

    /**
     * Ｗを示すインスタンスです。
     */
    public static final KeisokutaniCd W = new KeisokutaniCd(FLG_W);

    /**
     * ｋＷを示すインスタンスです。
     */
    public static final KeisokutaniCd KW = new KeisokutaniCd(FLG_KW);

    /**
     * ｋｖａｒを示すインスタンスです。
     */
    public static final KeisokutaniCd KVAR = new KeisokutaniCd(FLG_LVAR);

    /**
     * ｋｗｈを示すインスタンスです。
     */
    public static final KeisokutaniCd KWH = new KeisokutaniCd(FLG_KWH);

    /**
     * Ｈｚを示すインスタンスです。
     */
    public static final KeisokutaniCd HZ = new KeisokutaniCd(FLG_HZ);

    /**
     * Ａｈを示すインスタンスです。
     */
    public static final KeisokutaniCd AH = new KeisokutaniCd(FLG_AH);

    /**
     * ℃を示すインスタンスです。
     */
    public static final KeisokutaniCd C = new KeisokutaniCd(FLG_C);

    /**
     * ｌを示すインスタンスです。
     */
    public static final KeisokutaniCd L = new KeisokutaniCd(FLG_L);

    /**
     * ｋｌを示すインスタンスです。
     */
    public static final KeisokutaniCd KL = new KeisokutaniCd(FLG_KL);

    /**
     * ｄｅｇを示すインスタンスです。
     */
    public static final KeisokutaniCd DEG = new KeisokutaniCd(FLG_DEG);

    /**
     * Ｈを示すインスタンスです。
     */
    public static final KeisokutaniCd H = new KeisokutaniCd(FLG_H);

    /**
     * ＿を示すインスタンスです。
     */
    public static final KeisokutaniCd UNDERBAR = new KeisokutaniCd(FLG_UNDERBAR);

    /**
     * ％を示すインスタンスです。
     */
    public static final KeisokutaniCd PERCENT = new KeisokutaniCd(FLG_PERCENT);

    /**
     * ｍＡを示すインスタンスです。
     */
    public static final KeisokutaniCd MA = new KeisokutaniCd(FLG_MA);

    /**
     * ％ｒｐｍを示すインスタンスです。
     */
    public static final KeisokutaniCd PERCENT_RPM = new KeisokutaniCd(FLG_PERCENT_RPM);

    /**
     * Ｐａを示すインスタンスです。
     */
    public static final KeisokutaniCd PA = new KeisokutaniCd(FLG_PA);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeisokutaniCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 計測単位ＣＤ
     */
    public KeisokutaniCd(short cd) {
        super(cd);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがＶであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがＶなら true、そうでなければ false
     */
    public boolean isV() {
        return (value == FLG_V);
    }

    /**
     * <p>[概 要] 計測単位ＣＤが(-)Ｖ(極性マイナス)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤが(-)Ｖ(極性マイナス)なら true、そうでなければ false
     */
    public boolean isMinusV() {
        return (value == FLG_MINUS_V);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがｋＶであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがｋＶなら true、そうでなければ false
     */
    public boolean isKV() {
        return (value == FLG_KV);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがＡであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがＡなら true、そうでなければ false
     */
    public boolean isA() {
        return (value == FLG_A);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがｋＡであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがｋＡなら true、そうでなければ false
     */
    public boolean isKA() {
        return (value == FLG_KA);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがＶＡであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがＶＡなら true、そうでなければ false
     */
    public boolean isVA() {
        return (value == FLG_VA);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがｋＶＡであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがｋＶＡなら true、そうでなければ false
     */
    public boolean isKVA() {
        return (value == FLG_KVA);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがＷであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがＷなら true、そうでなければ false
     */
    public boolean isW() {
        return (value == FLG_W);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがｋＷであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがｋＷなら true、そうでなければ false
     */
    public boolean isKW() {
        return (value == FLG_KW);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがｋｖａｒであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがｋｖａｒなら true、そうでなければ false
     */
    public boolean isKVAR() {
        return (value == FLG_LVAR);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがｋｗｈであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがｋｗｈなら true、そうでなければ false
     */
    public boolean isKWH() {
        return (value == FLG_KWH);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがＨｚであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがＨｚなら true、そうでなければ false
     */
    public boolean isHZ() {
        return (value == FLG_HZ);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがＡｈであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがＡｈなら true、そうでなければ false
     */
    public boolean isAH() {
        return (value == FLG_AH);
    }

    /**
     * <p>[概 要] 計測単位ＣＤが℃であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤが℃なら true、そうでなければ false
     */
    public boolean isC() {
        return (value == FLG_C);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがｌであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがｌなら true、そうでなければ false
     */
    public boolean isL() {
        return (value == FLG_L);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがｋｌであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがｋｌなら true、そうでなければ false
     */
    public boolean isKL() {
        return (value == FLG_KL);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがｄｅｇであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがｄｅｇなら true、そうでなければ false
     */
    public boolean isDEG() {
        return (value == FLG_DEG);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがＨであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがＨなら true、そうでなければ false
     */
    public boolean isH() {
        return (value == FLG_H);
    }

    /**
     * <p>[概 要] 計測単位ＣＤが＿であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤが＿なら true、そうでなければ false
     */
    public boolean isUnderbar() {
        return (value == FLG_UNDERBAR);
    }

    /**
     * <p>[概 要] 計測単位ＣＤが％であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤが％なら true、そうでなければ false
     */
    public boolean isPercent() {
        return (value == FLG_PERCENT);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがｍＡであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがｍＡなら true、そうでなければ false
     */
    public boolean isMA() {
        return (value == FLG_MA);
    }

    /**
     * <p>[概 要] 計測単位ＣＤが％ｒｐｍであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤが％ｒｐｍなら true、そうでなければ false
     */
    public boolean isPercentRPM() {
        return (value == FLG_PERCENT_RPM);
    }

    /**
     * <p>[概 要] 計測単位ＣＤがＰａであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤがＰａなら true、そうでなければ false
     */
    public boolean isPA() {
        return (value == FLG_PA);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KeisokutaniCd();
    }

}

/*
 * $Log: KeisokutaniCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
