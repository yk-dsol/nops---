package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 診断情報有無を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class SindanUmFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SindanUmFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 1;

    /**
     * Null オブジェクトです。
     */
    public static final SindanUmFlg NULL = new SindanUmFlg();

    /**
     * 診断情報なしを示す値です。
     */
    private static final byte FLG_NASI = (byte)0x30;

    /**
     * 診断情報ありを示す値です。
     */
    private static final byte FLG_ARI = (byte)0x31;

    /**
     * 診断情報なしを示すインスタンスです。
     */
    public static final SindanUmFlg SINDANUM_NASI = new SindanUmFlg(FLG_NASI);

    /**
     * 診断情報ありを示すインスタンスです。
     */
    public static final SindanUmFlg SINDANUM_ARI = new SindanUmFlg(FLG_ARI);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SindanUmFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sindanUmFlg 診断情報有無
     */
    public SindanUmFlg(byte sindanUmFlg) {
        super(sindanUmFlg);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sindanUmFlg 診断情報有無
     */
    public SindanUmFlg(int sindanUmFlg) {
        super((byte)(0x30 + sindanUmFlg));
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SindanUmFlg();
    }

    /**
     * <p>[概 要] 診断情報有無がありかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報ありなら true、診断情報なしなら false
     */
    public boolean isAri() {
        return (value == FLG_ARI);
    }

    /**
     * <p>[概 要] 診断情報有無がなしかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報なしなら true、診断情報ありなら false
     */
    public boolean isNasi() {
        return (value == FLG_NASI);
    }

    /**
     * <p>[概 要] この電文項目の値をDBの型に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報なしなら 0、診断情報ありなら 1
     */
    public int toDBValue() {
        return value & 0x01;
    }

}

/*
 * $Log: SindanUmFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
