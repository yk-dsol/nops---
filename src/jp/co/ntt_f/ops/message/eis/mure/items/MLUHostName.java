package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概要] M/L-Uホスト名を表現します。</p>
 * <p>[詳細] 特にありません。</p>
 * <p>[備考] M/L-Uホスト名は MURE/IMREによって設定される項目であり、通信サーバ上の
 *           業務プログラムは常に値を参照するのみとなります。
 *           このため、このクラスでは明示的な初期値を与えることが可能となる
 *           コンストラクタは提供しません。</p>
 * <p>[環境] Java2SDK 1.4.2,Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class MLUHostName extends AbstractSingleByteStringItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MLUHostName.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 16;

    /**
     * Nullオブジェクトです。
     */
    public static final MLUHostName NULL = new MLUHostName();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MLUHostName() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mluHostName M/L-Uホスト名
     */
    public MLUHostName(String mluHostName) {
        super(SIZE, mluHostName);
    }


    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new MLUHostName();
    }

}

/*
 * $Log: MLUHostName.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

