package jp.co.ntt_f.ops.base.message.eis.items;

import jp.co.ntt_f.ops.base.message.eis.IEisListSizeItem;

/**
 * <p>[概 要] 整数値 (short) の繰り返し数を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] このクラスのインスタンスは可変のため NULL オブジェクトは提供しません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ShortListSize extends AbstractShortItem implements IEisListSizeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ShortListSize.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 繰り返し数の最大値です。
     */
    private final short maxSize;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(Short.MAX_VALUE) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ShortListSize() {
        this(Short.MAX_VALUE);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 繰り返し数の最大値を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxSize 繰り返し数の最大値
     * @throws IllegalArgumentException newMaxSize が ゼロ以下の場合
     */
    public ShortListSize(short newMaxSize) {

        super((short)0);

        if (newMaxSize > 0) {
            maxSize = newMaxSize;
        } else {
            throw new IllegalArgumentException(
                "Invalid max size : " + String.valueOf(newMaxSize));
        }

    }

    /**
     * <p>[概 要] リスト内の要素数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素数
     */
    public int getSize() {
        return value;
    }

    /**
     * <p>[概 要] リスト内の要素数の最大値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素数
     */
    public int getMaxSize() {
        return maxSize;
    }

    /**
     * <p>[概 要] リスト内の要素数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize リスト内の要素数
     * @throws IllegalArgumentException newSize が 負の値、または最大値を超える場合
     */
    public void setSize(int newSize) {

        if ((newSize >= 0) && (newSize <= maxSize)) {
            updateValue((short)newSize);
        } else {
            throw new IllegalArgumentException(
                "Invalid size : " + String.valueOf(newSize));
        }

    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] リスト内の要素数の最大値はこのメソッドを実行するインスタンスの
     *            内容を引き継ぎます。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new ShortListSize(maxSize);
    }

}

/*
 * $Log: ShortListSize.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
