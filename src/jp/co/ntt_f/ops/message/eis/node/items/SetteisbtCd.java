package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 設定値識別ＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 設定値識別ＣＤは通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/21 v2_2-28 変更</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/12/21 田中 壮一 v2_2-28 変更
 */
public final class SetteisbtCd extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetteisbtCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * (値なし)を示す定数です。
     */
    private static final byte FLG_NON_VAL = (byte)0;

    /**
     * 設定値１を示す定数です。
     */
    private static final byte FLG_SETUP_VAL_1 = (byte)1;

    /**
     * 設定値２を示す定数です。
     */
    private static final byte FLG_SETUP_VAL_2 = (byte)2;

    /**
     * 設定値(上限)を示す定数です。
     */
    private static final byte FLG_SETUP_VAL_MAX = (byte)3;

    /**
     * 設定値(下限)を示す定数です。
     */
    private static final byte FLG_SETUP_VAL_MIN = (byte)4;

    //v2_2-28追加開始
    //（byte型は、-128～127）
    /**
     * (値なし)[データ作成中]を示す定数です。
     */
    private static final byte FLG_NON_VAL_D = (byte)100;

    /**
     * 設定値１[データ作成中]を示す定数です。
     */
    private static final byte FLG_SETUP_VAL_1_D = (byte)101;

    /**
     * 設定値２[データ作成中]を示す定数です。
     */
    private static final byte FLG_SETUP_VAL_2_D = (byte)102;

    /**
     * 設定値(上限)[データ作成中]を示す定数です。
     */
    private static final byte FLG_SETUP_VAL_MAX_D = (byte)103;

    /**
     * 設定値(下限)[データ作成中]を示す定数です。
     */
    private static final byte FLG_SETUP_VAL_MIN_D = (byte)104;
    //v2_2-28追加終了
    
    /**
     * NULLオブジェクトです。
     */
    public static final SetteisbtCd NULL = new SetteisbtCd();

    /**
     * (値なし)を示すインスタンスです。
     */
    public static final SetteisbtCd NON_VAL = new SetteisbtCd(FLG_NON_VAL);

    /**
     * 設定値１を示すインスタンスです。
     */
    public static final SetteisbtCd SETUP_VAL_1 = new SetteisbtCd(FLG_SETUP_VAL_1);

    /**
     * 設定値２を示すインスタンスです。
     */
    public static final SetteisbtCd SETUP_VAL_2 = new SetteisbtCd(FLG_SETUP_VAL_2);

    /**
     * 設定値(上限)を示すインスタンスです。
     */
    public static final SetteisbtCd SETUP_VAL_MAX = new SetteisbtCd(FLG_SETUP_VAL_MAX);

    /**
     * 設定値(下限)を示すインスタンスです。
     */
    public static final SetteisbtCd SETUP_VAL_MIN = new SetteisbtCd(FLG_SETUP_VAL_MIN);


    //v2_2-28追加開始
    /**
     * (値なし)[データ作成中]を示すインスタンスです。
     */
    public static final SetteisbtCd NON_VAL_D = new SetteisbtCd(FLG_NON_VAL_D);

    /**
     * 設定値１[データ作成中]を示すインスタンスです。
     */
    public static final SetteisbtCd SETUP_VAL_1_D = new SetteisbtCd(FLG_SETUP_VAL_1_D);

    /**
     * 設定値２[データ作成中]を示すインスタンスです。
     */
    public static final SetteisbtCd SETUP_VAL_2_D = new SetteisbtCd(FLG_SETUP_VAL_2_D);

    /**
     * 設定値(上限)[データ作成中]を示すインスタンスです。
     */
    public static final SetteisbtCd SETUP_VAL_MAX_D = new SetteisbtCd(FLG_SETUP_VAL_MAX_D);

    /**
     * 設定値(下限)[データ作成中]を示すインスタンスです。
     */
    public static final SetteisbtCd SETUP_VAL_MIN_D = new SetteisbtCd(FLG_SETUP_VAL_MIN_D);
    //v2_2-28追加終了
    

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetteisbtCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 設定値識別ＣＤ
     */
    public SetteisbtCd(byte cd) {
        super(cd);
    }

    /**
     * <p>[概 要] 設定値識別ＣＤが(値なし)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤが(値なし)ならば true、そうでなければ false
     */
    public boolean isNonVal() {
        return (value == FLG_NON_VAL);
    }

    /**
     * <p>[概 要] 設定値識別ＣＤが設定値１であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤが設定値１ならば true、そうでなければ false
     */
    public boolean isSetupVal1() {
        return (value == FLG_SETUP_VAL_1);
    }

    /**
     * <p>[概 要] 設定値識別ＣＤが設定値２であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤが設定値２ならば true、そうでなければ false
     */
    public boolean isSetupVal2() {
        return (value == FLG_SETUP_VAL_2);
    }

    /**
     * <p>[概 要] 設定値識別ＣＤが設定値(上限)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤが設定値(上限)ならば true、そうでなければ false
     */
    public boolean isSetupValMax() {
        return (value == FLG_SETUP_VAL_MAX);
    }

    /**
     * <p>[概 要] 設定値識別ＣＤが設定値(下限)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤが設定値(下限)ならば true、そうでなければ false
     */
    public boolean isSetupValMin() {
        return (value == FLG_SETUP_VAL_MIN);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SetteisbtCd();
    }

}

/*
 * $Log: SetteisbtCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */