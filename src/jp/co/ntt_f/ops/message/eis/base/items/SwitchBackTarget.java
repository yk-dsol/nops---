package jp.co.ntt_f.ops.message.eis.base.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 切戻対象となるサーバのIPアドレスを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class SwitchBackTarget extends AbstractSingleByteStringItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchBackTarget.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * この電文項目のサイズです。
     */
    public static final int SIZE = 39;

    /**
     * NULL オブジェクトです。
     */
    public static final SwitchBackTarget NULL = new SwitchBackTarget();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SwitchBackTarget() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newValue 任意のテキスト
     * @throws IllegalArgumentException value のサイズが内部で保持しているバイト配列の
     *         サイズを超えている場合
     */
    public SwitchBackTarget(String newValue) {
        super(SIZE, newValue);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SwitchBackTarget();
    }

}

/*
 * $Log: SwitchBackTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
