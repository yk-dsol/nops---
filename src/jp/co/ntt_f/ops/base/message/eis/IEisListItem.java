package jp.co.ntt_f.ops.base.message.eis;

/**
 * <p>[概 要] リストを表現する電文項目を記述するためのインターフェースです。</p>
 * <p>[詳 細] サーバ・EIS 間通信機能で使用される電文内の電文項目のうち、リストを
 *            表現する電文項目を記述するためのインターフェースです。</p>
 * <p>[備 考] このインターフェースでのリストとは、電文内の繰り返し項目とその繰り返し
 *            項目に対応する繰り返し数の集約として表現されるオブジェクトを指しています。
 *            Java2SDK のコレクションフレームワークが提供するリストの概念と必ずしも
 *            一致していない点に注意して下さい。
 *            このため、java.util.List インターフェースは継承していません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public interface IEisListItem extends IEisMessageItem {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEisListItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] リスト内の要素数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素数
     */
    int size();

    /**
     * <p>[概 要] リスト内の要素数の最大値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素数の最大値
     */
    int maxSize();

    /**
     * <p>[概 要] リスト内の指定された位置にある要素を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リストの最初の位置はゼロとします。</p>
     * @param index 返される要素のインデックス
     * @return リスト内の指定された位置にある要素
     * @throws IndexOutOfBoundsException インデックスが範囲外の場合
     */
    IEisMessageItem get(int index);

    /**
     * <p>[概 要] 指定された要素をリストの末尾に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param item リストに追加される要素
     * @return true (java.util.Collection.add の一般規約に従っています）
     * @throws UnsupportedOperationException このメソッドがサポートされていない場合
     */
    boolean add(IEisMessageItem item);

    /**
     * <p>[概 要] リスト内の指定された位置にある要素を、指定された要素に置き換えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リストの最初の位置はゼロとします。</p>
     * @param index 置換される要素のインデックス
     * @param item 指定された位置に格納される要素
     * @return 指定された位置に以前あった要素
     * @throws IndexOutOfBoundsException インデックスが範囲外の場合
     * @throws UnsupportedOperationException このメソッドがサポートされていない場合
     */
    IEisMessageItem set(int index, IEisMessageItem item);

    /**
     * <p>[概 要] リスト内の指定された位置から要素を削除します。そして、後続の要素を
     *            左側に移動し、それぞれのインデックスから 1 を減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リストの最初の位置はゼロとします。</p>
     * @param index 削除される要素のインデックス
     * @return リストから削除した要素
     * @throws IndexOutOfBoundsException インデックスが範囲外の場合
     * @throws UnsupportedOperationException このメソッドがサポートされていない場合
     */
    IEisMessageItem remove(int index);

    /**
     * <p>[概 要] リストからすべての要素を削除します。この呼び出しが戻ると、
     *            このリストは空になります。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws UnsupportedOperationException このメソッドがサポートされていない場合
     */
    void clear();

}

/*
 * $Log: IEisListItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
