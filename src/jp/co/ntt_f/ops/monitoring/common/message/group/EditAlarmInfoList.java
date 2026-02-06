package jp.co.ntt_f.ops.monitoring.common.message.group;

import java.util.ArrayList;
// 故障管理ID:0001204 追加行
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;

/**
 * <p>[概 要] 警報情報のリストを表現する電文項目です。</p>
 * <p>[詳 細] EditAlarmInfoListに格納される要素は、
 *            必ずAbstractEditAlarmInfoGroupを継承したサブクラスでなければなりません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2010/10/27 故障管理ID:0001204 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2010/10/27 方 頴慧 故障管理ID:0001204 対応
 */
public final class EditAlarmInfoList {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EditAlarmInfoList.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 編集用電文項目オブジェクトのリストです。
     */
    private List list = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EditAlarmInfoList() {
    }

    /**
     * <p>[概 要] リスト内の要素数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素数
     */
    public int size() {
        return list.size();
    }

    /**
     * <p>[概 要] リストに要素がないかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リストに要素がない場合は true、そうでない場合は false
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * <p>[概 要] リスト内の指定された位置にある要素を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リストの最初の位置はゼロとします。</p>
     * @param index 返される要素のインデックス
     * @return リスト内の指定された位置にある要素
     * @throws IndexOutOfBoundsException インデックスが範囲外の場合
     */
    public AbstractEditAlarmInfoGroup get(int index) {
        return (AbstractEditAlarmInfoGroup)list.get(index);
    }

    /**
     * <p>[概 要] リストの指定された位置に、指定された要素を挿入します。
     *            現在その位置にある要素と後続の要素は右に移動します (インデックス値に 1 を加算)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 要素が挿入されるインデックス
     * @param item 挿入される要素
     * @throws IndexOutOfBoundsException インデックスが範囲外の場合
     */
    public void add(int index, AbstractEditAlarmInfoGroup item) {
        list.add(index, item);
    }

    /**
     * <p>[概 要] 指定された要素をリストの末尾に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param item リストに追加される要素
     * @return true (java.util.Collection.add の一般規約に従っています）
     */
    public boolean add(AbstractEditAlarmInfoGroup item) {
        return list.add(item);
    }

    /**
     * <p>[概 要] リスト内の指定された位置にある要素を、指定された要素に置き換えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リストの最初の位置はゼロとします。</p>
     * @param index 置換される要素のインデックス
     * @param item 指定された位置に格納される要素
     * @return 指定された位置に以前あった要素
     * @throws IndexOutOfBoundsException インデックスが範囲外の場合
     */
    public AbstractEditAlarmInfoGroup set(int index, AbstractEditAlarmInfoGroup item) {
        return (AbstractEditAlarmInfoGroup)list.set(index, item);
    }

    /**
     * <p>[概 要] リスト内の指定された位置から要素を削除します。そして、後続の要素を
     *            左側に移動し、それぞれのインデックスから 1 を減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リストの最初の位置はゼロとします。</p>
     * @param index 削除される要素のインデックス
     * @return リストから削除した要素
     * @throws IndexOutOfBoundsException インデックスが範囲外の場合
     */
    public AbstractEditAlarmInfoGroup remove(int index) {
        return (AbstractEditAlarmInfoGroup)list.remove(index);
    }

    /**
     * <p>[概 要] リストからすべての要素を削除します。この呼び出しが戻ると、
     *            このリストは空になります。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {
        list.clear();
    }

    /**
     * <p>[概 要] リスト内の要素を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0001204 新規。</p>
     * @return リスト内の要素
     */
    public Iterator iterator() {
        return list.iterator();
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");

        if (size() > 0) {
            sb.append("[0] = ");
            sb.append(get(0));
            for (int i = 1; i < size(); i++) {
                sb.append(", [");
                sb.append(i);
                sb.append("] = ");
                sb.append(get(i));
            }
        }

        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: EditAlarmInfoList.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
