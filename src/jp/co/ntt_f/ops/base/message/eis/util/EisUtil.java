package jp.co.ntt_f.ops.base.message.eis.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;

/**
 * <p>[概 要] サーバ・EIS 間通信機能のためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class EisUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EisUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private EisUtil() {
    }

    /**
     * <p>[概 要] リストを表現する電文項目の変更不可能なビューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list リストを表現する電文項目
     * @return リストを表現する電文項目の変更不可能なビュー
     */
    public static IEisListItem unmodifiableListItem(IEisListItem list) {

        IEisListItem view = null;

        if (list instanceof IValidatable) {
            view = new ValidatableListView(list);
        } else {
            view = new NonValidatableListView(list);
        }

        return view;

    }

    /**
     * <p>[概 要] リストを表現する電文項目の変更不可能なビューです。</p>
     * <p>[詳 細] リストを表現する電文項目が検証不可能である場合はこのクラスを用いて
     *            ビューを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
     *            外部での同期は必要ありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     */
    private static class NonValidatableListView implements IEisListItem {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: EisUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * リストを表現する電文項目です。
         */
        protected final IEisListItem list;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newList リストを表現する電文項目
         */
        public NonValidatableListView(IEisListItem newList) {
            list = newList;
        }

        /**
         * <p>[概 要] 入力ストリームの内容からこのビューがラップしているオブジェクトの
         *            新しいインスタンスを生成します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param in 入力ストリーム
         * @return このビューがラップしているオブジェクトの新しいインスタンス
         * @throws IndexOutOfBoundsException リストの要素数が負の値だった場合
         */
        public IEisMessageItem createItem(ByteArrayInputStream in) {
            return list.createItem(in);
        }

        /**
         * <p>[概 要] 出力ストリームへこのビューがラップしているオブジェクトの内容を
         *            出力します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param out 出力ストリーム
         */
        public void writeItem(ByteArrayOutputStream out) {
            list.writeItem(out);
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
         * <p>[概 要] リスト内の要素数の最大値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return リスト内の要素数の最大値
         */
        public int maxSize() {
            return list.maxSize();
        }

        /**
         * <p>[概 要] リスト内の指定された位置にある要素を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] リストの最初の位置はゼロとします。</p>
         * @param index 返される要素のインデックス
         * @return リスト内の指定された位置にある要素
         * @throws IndexOutOfBoundsException インデックスが範囲外の場合
         */
        public IEisMessageItem get(int index) {
            return list.get(index);
        }

        /**
         * <p>[概 要] 指定された要素をリストの末尾に追加します。</p>
         * <p>[詳 細] このメソッドはサポートされません。このメソッドが呼び出された場合は
         *            直ちに java.lang.UnsupportedOperationException をスローします。</p>
         * <p>[備 考] 特にありません。</p>
         * @param item リストに追加される要素
         * @return true (java.util.Collection.add の一般規約に従っています）
         * @throws UnsupportedOperationException このメソッドを呼び出した場合
         */
        public boolean add(IEisMessageItem item) {
            throw new UnsupportedOperationException();
        }

        /**
         * <p>[概 要] リスト内の指定された位置にある要素を、指定された要素に置き換えます。</p>
         * <p>[詳 細] このメソッドはサポートされません。このメソッドが呼び出された場合は
         *            直ちに java.lang.UnsupportedOperationException をスローします。</p>
         * <p>[備 考] 特にありません。</p>
         * @param index 置換される要素のインデックス
         * @param item 指定された位置に格納される要素
         * @return 指定された位置に以前あった要素
         * @throws UnsupportedOperationException このメソッドを呼び出した場合
         */
        public IEisMessageItem set(int index, IEisMessageItem item) {
            throw new UnsupportedOperationException();
        }

        /**
         * <p>[概 要] リスト内の指定された位置から要素を削除します。そして、後続の要素を
         *            左側に移動し、それぞれのインデックスから 1 を減算します。</p>
         * <p>[詳 細] このメソッドはサポートされません。このメソッドが呼び出された場合は
         *            直ちに java.lang.UnsupportedOperationException をスローします。</p>
         * <p>[備 考] 特にありません。</p>
         * @param index 削除される要素のインデックス
         * @return リストから削除した要素
         * @throws UnsupportedOperationException このメソッドを呼び出した場合
         */
        public IEisMessageItem remove(int index) {
            throw new UnsupportedOperationException();
        }

        /**
         * <p>[概 要] リストからすべての要素を削除します。この呼び出しが戻ると、
         *            このリストは空になります。 </p>
         * <p>[詳 細] このメソッドはサポートされません。このメソッドが呼び出された場合は
         *            直ちに java.lang.UnsupportedOperationException をスローします。</p>
         * <p>[備 考] 特にありません。</p>
         * @throws UnsupportedOperationException このメソッドを呼び出した場合
         */
        public void clear() {
            throw new UnsupportedOperationException();
        }

        /**
         * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
         * <p>[詳 細] このビューがラップしているオブジェクトの文字列表現を返します。</p>
         * <p>[備 考] 特にありません。</p>
         * @return オブジェクトの文字列表現
         */
        public String toString() {
            return list.toString();
        }

    }

    /**
     * <p>[概 要] リストを表現する電文項目の変更不可能なビューです。</p>
     * <p>[詳 細] リストを表現する電文項目が検証可能である場合はこのクラスを用いて
     *            ビューを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
     *            外部での同期は必要ありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     */
    private static class ValidatableListView
        extends NonValidatableListView
        implements IValidatable
    {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: EisUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newList リストを表現する電文項目
         */
        public ValidatableListView(IEisListItem newList) {
            super(newList);
        }

        /**
         * <p>[概 要] このビューがラップしている電文項目の妥当性を検証します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 正しい電文項目なら true、そうでなければ false
         */
        public boolean isValid() {
            return ((IValidatable)list).isValid();
        }

    }

}

/*
 * $Log: EisUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
