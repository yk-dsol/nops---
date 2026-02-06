package jp.co.ntt_f.ops.base.message.eis.items.mure;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteArrayItem;

/**
 * <p>[概 要] RE・ID を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 本来、RE・ID は処理 ID と処理種別の集約ですが、業務処理において
 *            それらの項目を使用することがないため単一のバイト配列として扱います。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ReId extends AbstractByteArrayItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReId.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final ReId NULL = new ReId();

    /**
     * バイト配列のサイズです。
     */
    public static final int SIZE = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReId() {
        super(SIZE);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reId RE・ID
     */
    public ReId(byte[] reId) {
        super(SIZE, reId);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new ReId();
    }

}

/*
 * $Log: ReId.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
