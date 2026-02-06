package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] 警報種別ＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 警報種別ＣＤは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class KeihouSbtCd extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihouSbtCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＳＭＪを示す定数です。
     */
    private static final short FLG_SMJ = (short)1;

    /**
     * ＭＪを示す定数です。
     */
    private static final short FLG_MJ = (short)2;

    /**
     * 通信異常を示す定数です。
     */
    private static final short FLG_COMMTRBL = (short)3;

    /**
     * 停電を示す定数です。
     */
    private static final short FLG_POWERFAIL = (short)4;

    /**
     * ＭＮを示す定数です。
     */
    private static final short FLG_MN = (short)5;

    /**
     * ＳＴを示す定数です。
     */
    private static final short FLG_ST = (short)6;

    /**
     * ＤＴを示す定数です。
     */
    private static final short FLG_DT = (short)7;

    /**
     * ＤＩを示す定数です。
     */
    private static final short FLG_DI = (short)8;

    /**
     * ＵＳを示す定数です。
     */
    private static final short FLG_US = (short)9;

    /**
     * ＲＥ試験中を示す定数です。
     */
    private static final short FLG_RETEST = (short)100;

    /**
     * その他を示す定数です。
     */
    private static final short FLG_OTHER = (short)101;

    /**
     * Null オブジェクトです。
     */
    public static final KeihouSbtCd NULL = new KeihouSbtCd();

    /**
     * ＳＭＪを示すインスタンスです。
     */
    public static final KeihouSbtCd SMJ = new KeihouSbtCd(FLG_SMJ);

    /**
     * ＭＪを示すインスタンスです。
     */
    public static final KeihouSbtCd MJ = new KeihouSbtCd(FLG_MJ);

    /**
     * 通信異常を示すインスタンスです。
     */
    public static final KeihouSbtCd COMM_TRBL = new KeihouSbtCd(FLG_COMMTRBL);

    /**
     * 停電を示すインスタンスです。
     */
    public static final KeihouSbtCd POWERFAIL = new KeihouSbtCd(FLG_POWERFAIL);

    /**
     * ＭＮを示すインスタンスです。
     */
    public static final KeihouSbtCd MN = new KeihouSbtCd(FLG_MN);

    /**
     * ＳＴを示すインスタンスです。
     */
    public static final KeihouSbtCd ST = new KeihouSbtCd(FLG_ST);

    /**
     * ＤＴを示すインスタンスです。
     */
    public static final KeihouSbtCd DT = new KeihouSbtCd(FLG_DT);

    /**
     * ＤＩを示すインスタンスです。
     */
    public static final KeihouSbtCd DI = new KeihouSbtCd(FLG_DI);

    /**
     * ＵＳを示すインスタンスです。
     */
    public static final KeihouSbtCd US = new KeihouSbtCd(FLG_US);

    /**
     * ＲＥ＿ＴＥＳＴを示すインスタンスです。
     */
    public static final KeihouSbtCd RE_TEST = new KeihouSbtCd(FLG_RETEST);

    /**
     * ＯＴＨＥＲを示すインスタンスです。
     */
    public static final KeihouSbtCd OTHER = new KeihouSbtCd(FLG_OTHER);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeihouSbtCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 警報種別ＣＤ
     */
    public KeihouSbtCd(short cd) {
        super(cd);
    }

    /**
     * <p>[概 要] 警報種別ＣＤがＳＭＪであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＭＪなら true、そうでなければ false
     */
    public boolean isSMJ() {
        return (value == FLG_SMJ);
    }

    /**
     * <p>[概 要] 警報種別ＣＤがＭＪであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＪなら true、そうでなければ false
     */
    public boolean isMJ() {
        return (value == FLG_MJ);
    }

    /**
     * <p>[概 要] 警報種別ＣＤが通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常なら true、そうでなければ false
     */
    public boolean isCommTrbl() {
        return (value == FLG_COMMTRBL);
    }

    /**
     * <p>[概 要] 警報種別ＣＤが停電であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電なら true、そうでなければ false
     */
    public boolean isPowerfail() {
        return (value == FLG_POWERFAIL);
    }

    /**
     * <p>[概 要] 警報種別ＣＤがＭＮであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＮなら true、そうでなければ false
     */
    public boolean isMN() {
        return (value == FLG_MN);
    }

    /**
     * <p>[概 要] 警報種別ＣＤがＳＴであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＴなら true、そうでなければ false
     */
    public boolean isST() {
        return (value == FLG_ST);
    }

    /**
     * <p>[概 要] 警報種別ＣＤがＤＴであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＤＴなら true、そうでなければ false
     */
    public boolean isDT() {
        return (value == FLG_DT);
    }

    /**
     * <p>[概 要] 警報種別ＣＤがＤＩであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＤＩなら true、そうでなければ false
     */
    public boolean isDI() {
        return (value == FLG_DI);
    }

    /**
     * <p>[概 要] 警報種別ＣＤがＵＳであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＵＳなら true、そうでなければ false
     */
    public boolean isUS() {
        return (value == FLG_US);
    }

    /**
     * <p>[概 要] 警報識別ＣＤがＲＥ試験中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ試験中なら true、そうでなければ false
     */
    public boolean isRETest() {
        return (value == FLG_RETEST);
    }

    /**
     * <p>[概 要] 警報種別ＣＤがその他であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return その他なら true、そうでなければ false
     */
    public boolean isOther() {
        return (value == FLG_OTHER);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KeihouSbtCd();
    }

}

/*
 * $Log: KeihouSbtCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
