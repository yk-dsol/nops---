package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 識別フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
public final class SikibetuFlg extends AbstractSingleByteStringItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SikibetuFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 2;

    /**
     * Null オブジェクトです。
     */
    public static final SikibetuFlg NULL = new SikibetuFlg();

    /**
     * 遠隔試験診断を示します。
     */
    private static final String FLG_ENKAKU = "13";

    /**
     * 故障診断を示します。
     */
    private static final String FLG_KOSHO = "11";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SikibetuFlg() {
        super(SIZE);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikibetuFlg 識別フラグ
     */
    public SikibetuFlg(byte sikibetuFlg) {
        super(sikibetuFlg);
    }


    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SikibetuFlg();
    }

    /**
     * <p>[概 要] 遠隔試験診断かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了なら true、継続情報ありなら false
     */
    public boolean isEnkaku() {
        return (value.equals(FLG_ENKAKU));
    }

    /**
     * <p>[概 要] 故障診断かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続情報ありなら true、終了なら false
     */
    public boolean isKosho() {
        return (value.equals(FLG_KOSHO));
    }
}

/*
 * $Log: SikibetuFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

