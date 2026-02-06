package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;


/**
 * <p>[概 要] 装置番号を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 装置番号は MURE/IMRE によって設定される項目であり、通信サーバ上の
 *            業務プログラムは常に値を参照するのみとなります。
 *            このため、このクラスでは明示的な初期値を与えることが可能となる
 *            コンストラクタは提供しません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
public final class SouchiNo extends AbstractSingleByteStringItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SouchiNo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 2;

    /**
     * Null オブジェクトです。
     */
    public static final SouchiNo NULL = new SouchiNo();

    /**
     * 親装置を示します。
     */
    private static final String FLG_PARENT = "00";

    /**
     * 子装置の開始番号を示します。
     */
    private static final String FLG_CHILD_MIN = "01";

    /**
     * 子装置の終了番号を示します。
     */
    private static final String FLG_CHILD_MAX = "99";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SouchiNo() {
        super(SIZE);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SouchiNo();
    }

    /**
     * <p>[概 要] 装置が親装置かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親装置なら true、子装置なら false
     */
    public boolean isParent() {
        return value.equals(FLG_PARENT);
    }

    /**
     * <p>[概 要] 装置が親装置かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子装置なら true、親装置なら false
     */
    public boolean isChild() {
        return ((Integer.parseInt(value) >= Integer.parseInt(FLG_CHILD_MIN)) && (Integer
                        .parseInt(value) <= Integer.parseInt(FLG_CHILD_MAX)));
    }
}
/*
 * $Log: SouchiNo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
