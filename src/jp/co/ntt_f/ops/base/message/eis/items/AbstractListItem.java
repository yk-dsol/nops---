package jp.co.ntt_f.ops.base.message.eis.items;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.message.eis.IEisListSizeItem;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;

/**
 * <p>[概 要] リストを表現する電文項目オブジェクトの骨格実装です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>繰り返し数とその繰り返し数と対になる繰り返し項目との集約によって
 *     表現される電文項目オブジェクトの骨格実装です。</li>
 * <li>標準的なリスト操作についての骨格実装を提供します。</li>
 * <li>入力ストリームの内容からのインスタンス生成についての骨格実装を提供します。</li>
 * <li>出力ストリームへのインスタンス内容の出力についての骨格実装を提供します。</li>
 * </ol>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>このクラスでは、繰り返し数をリスト内の要素数、繰り返し項目をリスト内の要素として
 *     扱っています。</li>
 * <li>繰り返し数を表現する電文項目オブジェクトについては ShortListSize、および
 *     NumericStringListSize が提供されているので、特に問題がなければこれらのクラスを
 *     使用して下さい。</li>
 * <li>繰り返し項目については完全にサブクラスに依存するため、サブクラスで適切な
 *     オブジェクトを選択して下さい。</li>
 * <li>このクラスの実装はリストを変更不可能にしません。
 *     リストを変更不可能にしたい場合は EisUtil.unmodifiableListItem を実行して
 *     リストの変更不可能なビューを取得するようにして下さい。</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @see jp.co.ntt_f.ops.base.message.eis.util.EisUtil
 */
public abstract class AbstractListItem implements IEisListItem, IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractListItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 繰り返し数を表現する電文項目オブジェクトです。
     */
    private IEisListSizeItem listSize;

    /**
     * 繰り返し項目を表現する電文項目オブジェクトのリストです。
     */
    private List list = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 繰り返し数を表現する電文項目オブジェクトは ShortListSize クラスの
     *            デフォルトコンストラクタで生成されたインスタンスとなります。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractListItem() {
        this(new ShortListSize());
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 繰り返し数を表現する電文項目オブジェクトを指定してインスタンスを
     *            初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newListSize 繰り返し数を表現する電文項目オブジェクト
     * @throws IllegalArgumentException newListSize が null の場合
     */
    protected AbstractListItem(IEisListSizeItem newListSize) {

        if (newListSize != null) {
            listSize = newListSize;
        } else {
            throw new IllegalArgumentException("Null listSize");
        }

    }

    /**
     * <p>[概 要] 入力ストリームの内容からサブクラスのインスタンスを生成します。</p>
     * <p>[詳 細] (以下を参照)
     * <ol type="1">
     * <li>サブクラスの新しいインスタンスを生成します。</li>
     * <li>サブクラスの新しいインスタンス上で、リスト内の要素数を表現する電文項目
     *     オブジェクトの新しいインスタンスを生成します。
     *     インスタンスの生成は電文項目オブジェクトの createItem メソッドによって
     *     行われるため、生成されたインスタンスには入力ストリームから読み込んだ
     *     リスト内の要素数が設定されています。</li>
     * <li>上記で取得したリスト内の要素数について、リスト内の要素を表現する電文項目
     *     オブジェクトの新しいインスタンスを繰り返し生成します。
     *     インスタンスの生成は電文項目オブジェクトの createItem メソッドによって
     *     行われるため、生成されたインスタンスには入力ストリームから読み込んだ
     *     リスト内の要素の内部状態が設定されています。</li>
     * <li>サブクラスの新しいインスタンス上のインスタンスフィールドに設定されている
     *     オブジェクトへの参照を、このメソッドで生成したオブジェクトへの参照に
     *     更新します。</li>
     * </ol>
     * <p>[備 考] サブクラスでは以下のメソッドをオーバーライドして適切な処理を
     *            実装する必要があります。詳細についてはクラス説明、および
     *            以下のメソッドのメソッド説明を参照して下さい。</p>
     * <ol type="1">
     * <li>newInstance</li>
     * <li>getListElementItemFactory</li>
     * </ol>
     * @param in 入力ストリーム
     * @return サブクラスの新しいインスタンス
     * @throws IndexOutOfBoundsException リストの要素数が負の値、または最大値を超えている場合
     */
    public IEisMessageItem createItem(ByteArrayInputStream in) {

        AbstractListItem newItem = newInstance();

        IEisListSizeItem newListSize
            = (IEisListSizeItem)newItem.listSize.createItem(in);

        int size = newListSize.getSize();
        int maxSize = newListSize.getMaxSize();

        if ((size < 0) || (size > maxSize)) {
            throw new IndexOutOfBoundsException(
                "Invalid size : " + String.valueOf(size));
        }

        IEisMessageItem elementItemFactory = newItem.getListElementItemFactory();
        List newList = new ArrayList();

        for (int i = 0; i < size; i++) {
            IEisMessageItem newElementItem = elementItemFactory.createItem(in);
            newList.add(newElementItem);
        }

        newItem.listSize = newListSize;

        newItem.list.clear();
        newItem.list = newList;

        return newItem;

    }

    /**
     * <p>[概 要] 出力ストリームへ電文項目の内容を出力します。</p>
     * <p>[詳 細] (以下を参照)
     * <ol type="1">
     * <li>リスト内の要素数を表現する電文項目オブジェクトの内容を出力ストリームへ
     *     出力します。</li>
     * <li>リスト内の要素数について、リスト内の要素を表現する電文項目オブジェクトの
     *     内容を繰り返し出力ストリームへ出力します。</li>
     * </ol>
     * <p>[備 考] リスト内の要素数がゼロの場合は、リスト内の要素については何も出力
     *            されないので注意して下さい。</p>
     * @param out 出力ストリーム
     */
    public void writeItem(ByteArrayOutputStream out) {

        listSize.writeItem(out);

        int size = list.size();

        for (int i = 0; i < size; i++) {
            IEisMessageItem item = (IEisMessageItem)list.get(i);
            item.writeItem(out);
        }

    }

    /**
     * <p>[概 要] リスト内の要素数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素数
     */
    public final int size() {
        return list.size();
    }

    /**
     * <p>[概 要] リスト内の要素数の最大値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素数の最大値
     */
    public final int maxSize() {
        return listSize.getMaxSize();
    }

    /**
     * <p>[概 要] リストに要素がないかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リストに要素がない場合は true、そうでない場合は false
     */
    public final boolean isEmpty() {
        return (list.size() == 0);
    }

    /**
     * <p>[概 要] リスト内の指定された位置にある要素を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リストの最初の位置はゼロとします。</p>
     * @param index 返される要素のインデックス
     * @return リスト内の指定された位置にある要素
     * @throws IndexOutOfBoundsException インデックスが範囲外の場合
     */
    public final IEisMessageItem get(int index) {
        return (IEisMessageItem)list.get(index);
    }

    /**
     * <p>[概 要] 指定された要素をリストの末尾に追加します。</p>
     * <p>[詳 細] 追加後のリスト内の要素数が最大値以下の場合のみ、指定された要素を
     *            リストの末尾に追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param item リストに追加される要素
     * @return true (java.util.Collection.add の一般規約に従っています）
     * @throws IndexOutOfBoundsException 追加後のリスト内の要素数が最大値を超える場合
     */
    public boolean add(IEisMessageItem item) {

        int size = list.size() + 1;
        int maxSize = listSize.getMaxSize();

        if (size > maxSize) {
            throw new IndexOutOfBoundsException("Can not add any more");
        }

        boolean b = list.add(item);

        listSize.setSize(size);

        return b;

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
    public IEisMessageItem set(int index, IEisMessageItem item) {
        return (IEisMessageItem)list.set(index, item);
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
    public IEisMessageItem remove(int index) {

        IEisMessageItem oldItem = (IEisMessageItem)list.remove(index);

        listSize.setSize(list.size());

        return oldItem;

    }

    /**
     * <p>[概 要] リストからすべての要素を削除します。この呼び出しが戻ると、
     *            このリストは空になります。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {

        list.clear();

        listSize.setSize(0);

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] リストの要素を表現する電文項目オブジェクトの文字列表現を
     *            カンマ区切りで結合した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(1024);

        sb.append("{");

        int size = list.size();

        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }

            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append(list.get(i));
        }

        sb.append("}");

        return new String(sb);

    }

    /**
     * <p>[概 要] この電文項目オブジェクトの妥当性を検証します。</p>
     * <p>[詳 細] 検証可能なリスト内の要素について妥当性の検証を行い、
     *            その結果を返します。</p>
     * <p>[備 考] リストが空であったり、検証可能なリスト内の要素が存在しない場合は
     *            true を返します。</p>
     * @return 正しい電文項目なら true、そうでなければ false
     */
    public boolean isValid() {

        Object item = null;
        int size = list.size();

        for (int i = 0; i < size; i++) {
            item = list.get(i);

            if (item instanceof IValidatable) {
                if (!((IValidatable)item).isValid()) {
                    return false;
                }
            }
        }

        return true;

    }

    /**
     * <p>[概 要] サブクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 入力ストリームの内容からインスタンスを生成する際に実行されます。
     *            サブクラスはこのメソッドをオーバーライドして自分自身の新しい
     *            インスタンスを返さなければなりません。</p>
     * <p>[備 考] サブクラスは特に意味がない限り this 参照を返さないよう
     *            実装して下さい。</p>
     * @return サブクラスのインスタンス
     */
    protected abstract AbstractListItem newInstance();

    /**
     * <p>[概 要] リスト内の要素を表現する電文項目オブジェクトのファクトリ
     *            オブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] サブクラスは特に意味がない限りリスト内の要素を表現する電文項目
     *            オブジェクトの Null オブジェクトを返すよう実装して下さい。</p>
     * @return リスト内の要素を表現する電文項目オブジェクトのファクトリオブジェクト
     */
    protected abstract IEisMessageItem getListElementItemFactory();

}

/*
 * $Log: AbstractListItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
