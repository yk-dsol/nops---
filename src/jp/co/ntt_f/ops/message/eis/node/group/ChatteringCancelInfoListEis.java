package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractListItem;

/**
 * <p>[概 要] 多発警報設定解除情報リストを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractListItem
 */
public final class ChatteringCancelInfoListEis extends AbstractListItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChatteringCancelInfoListEis.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ChatteringCancelInfoListEis() {

    }


    /**
     * <p>[概 要] このクラスの新しいインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスの新しいインスタンス
     */
    protected AbstractListItem newInstance() {

        return new ChatteringCancelInfoListEis();
    }


    /**
     * <p>[概 要] リスト内の要素を表現する電文項目オブジェクトの
     *            ファクトリオブジェクトを返します。</p>
     * <p>[詳 細] ChatteringCancelInfoEisの Null オブジェクトを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素を表現する電文項目オブジェクトのファクトリオブジェクト
     */
    protected IEisMessageItem getListElementItemFactory() {

        return ChatteringCancelInfoEis.NULL;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] リストの要素数、およびリストの要素を表現する電文項目オブジェクトの
     *            文字列表現をカンマ区切りで結合した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("[");
        sb.append("size = ");
        sb.append(this.size());

        int size = this.size();

        for (int i = 0; i < size; i++) {
            sb.append(", ");
            sb.append("list[");
            sb.append(String.valueOf(i));
            sb.append("] = ");
            sb.append(this.get(i).toString());
        }

        sb.append("]");

        return new String(sb);
    }
}

/*
 * $Log: ChatteringCancelInfoListEis.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
