package jp.co.ntt_f.ops.base.message.eis.items.mure;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 業務識別子を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 本来、業務識別子は業務 ID、処理 ID、電文 ID の集約ですが、
 *            業務処理においてそれらの項目を使用することがないため
 *            単一の文字列として扱います。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class BusinessId extends AbstractSingleByteStringItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BusinessId.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final BusinessId NULL = new BusinessId();

    /**
     * バイト配列のサイズです。
     */
    public static final int SIZE = 8;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BusinessId() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param businessId 業務識別子
     */
    public BusinessId(String businessId) {
        super(SIZE, businessId);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new BusinessId();
    }

}

/*
 * $Log: BusinessId.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
