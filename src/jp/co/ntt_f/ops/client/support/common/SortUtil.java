package jp.co.ntt_f.ops.client.support.common;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <p>[概 要] Listに格納されたMapのソートを行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SortUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SortUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 並べ替えキーリストです。
     */
    private List orderList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SortUtil() {
    }


    /**
     * <p>[概 要] 昇順ソート項目を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key キー項目
     */
    public void addAscOrder(Object key) {
        orderList.add(new OrderObject(key, true));
    }

    /**
     * <p>[概 要] 降順ソート項目を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key キー項目
     */
    public void addDescOrder(Object key) {
        orderList.add(new OrderObject(key, false));
    }

    /**
     * <p>[概 要] 並べ替えを実行した新しいListを返します。</p>
     * <p>[詳 細]<br>
     * ・Listに存在するMapオブジェクトをキーに基づいてソートします。<br>
     * ・Map以外のオブジェクトが存在する場合、これらはソート後のListの末尾に追加されます。<br>
     * ・指定されたキーを持たないMapが存在した場合、ソートは中断され、もとのListが返されます。</p>
     * <p>[備 考] <br>
     * ・ソートのアルゴリズムはクイックソートです。<br>
     * ・比較にはString#compareToメソッドを用いています。したがって、Unicode値に基づいた文字列比較になります。</p>
     * @param list 並べ替え対象リスト
     * @return 並べ替え後のリスト
     */
    public List sort (List list) {

        List copy = list.subList(0, list.size());

        OrderObject order = null;
        Object[] o = {copy};
        List invalidData = new ArrayList();

        /*
         * Mapでないオブジェクトのチェック
         */
        for (int i = 0; i < copy.size(); i++) {
            Object obj = copy.get(i);
            if (!(obj instanceof Map)) {
                // Mapでないオブジェクトだった場合
                copy.remove(i);
                i--;
                invalidData.add(obj);
            }
        }

        try {
            if (copy.size() != 0 &&  !orderList.isEmpty()) {
                for (int i = 0; i < orderList.size(); i++) {
                    List tmp = new ArrayList();
                    for (int j = 0; j < o.length; j++) {
                        order = (OrderObject)orderList.get(i);
                        List subList = (List)o[j];
                        qsort(subList, 0, subList.size() - 1, order.value(), order.isAsc());
                        tmp.addAll(equalKey(subList, order.value()));
                    }
                    o = tmp.toArray();
                }
            }
        } catch (Exception e) {
            return list;
        }

        // ソート対象外リストを連結
        copy.addAll(invalidData);
        return copy;
    }

    /**
     * <p>[概 要] List内にキーが連続して同じ値を持つ部分がある場合、これをサブリストとして分割し、サブリストが格納されたリストを返します。</p>
     * <p>[詳 細] 特にありません。<br>
     * <p>[備 考] 特にありません。</p>
     * @param list 並べ替え対象リスト
     * @param key 値を取り出すためのキー
     * @return 指定されたキー値に対して同一の値を持つMapを格納したリスト
     */
    private List equalKey(List list, Object key) {

        List workList = new ArrayList();

        Object fromIndexObj = null;
        Object endIndexObj = null;

        int fromIndex = 0;
        int endIndex = 0;

        for (endIndex = 0; endIndex < list.size(); endIndex++) {
            Map map = (Map)list.get(endIndex);
            if (endIndex == 0) {
                fromIndexObj = map.get(key);

            } else {
                endIndexObj = map.get(key);

                if (!fromIndexObj.equals(endIndexObj)) {
                    workList.add(list.subList(fromIndex, endIndex));
                    fromIndex = endIndex;
                    fromIndexObj = endIndexObj;
                }

                if (endIndex == list.size() - 1) {
                    workList.add(list.subList(fromIndex, endIndex + 1));
                }
            }
        }

        return workList;
    }

    /**
     * <p>[概 要] ソートを行います。</p>
     * <p>[詳 細] ソートを実行します。アルゴリズムはクイックソートです。<br>
     * <p>[備 考] 特にありません。</p>
     * @param target 並べ替え対象リスト
     * @param start 並べ替え対象の範囲の開始インデックス
     * @param end 並べ替え対象の範囲の開始インデックス
     * @param key Mapから値を取り出すためのキー
     * @param orderFlg 昇順降順を表すフラグ
     * @throws Exception Mapにキーが存在しなかった場合、またはキーにマップされた値がnullだった場合
     */
    private void qsort(List target, int start, int end, Object key, final boolean orderFlg) throws Exception {

        int leftIndex  = start;
        int rightIndex = end;
        String pivot = transForString(((Map)target.get(start)).get(key));

        // 検索が交差するまで繰り返します
        while (leftIndex <= rightIndex) {

            // 軸要素以上（以下）のデータを探します
            while (leftIndex <= end) {
                String leftObject = transForString(((Map)target.get(leftIndex)).get(key));
                if (orderFlg && leftObject.compareTo(pivot) >= 0) {
                    break;
                } else if (!orderFlg && leftObject.compareTo(pivot) <= 0) {
                    break;
                }
                leftIndex++;
            }

            // 軸要素以下（以上）のデータを探します
            while (rightIndex >= start) {
                String rightObject = transForString(((Map)target.get(rightIndex)).get(key));
                if (orderFlg && rightObject.compareTo(pivot) <= 0) {
                    break;
                } else if (!orderFlg && rightObject.compareTo(pivot) >= 0) {
                    break;
                }
                rightIndex--;
            }

            if (leftIndex <= rightIndex) {
                Object l = target.get(leftIndex);
                Object r = target.get(rightIndex);

                target.set(leftIndex, r);
                target.set(rightIndex, l);

                leftIndex++;
                rightIndex--;
            }
        }

        if (start < leftIndex - 1) {
            qsort(target, start, leftIndex - 1, key, orderFlg);
        }
        if (leftIndex < end) {
            qsort(target, leftIndex, end, key, orderFlg);
        }
    }

    /**
     * <p>[概 要] オブジェクトを文字列に変換します。</p>
     * <p>[詳 細] オブジェクトがStringのインスタンスであるならば、そのStringを返します。<br>
     * その他のオブジェクトの場合はtoString()を実行した結果と等かになります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 対象オブジェクト
     * @return 変換後の文字列
     * @throws Exception Mapにキーが存在しなかった場合
     */
    private String transForString(Object obj) throws Exception {
        return obj instanceof String ? (String)obj : obj.toString();
    }

    /**
     * <p>[概 要] ソートの昇順／降順を表すオブジェクトです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 遠藤 充浩
     */
    private class OrderObject {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SortUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 並べ替えオーダーオブジェクトです。
         */
        private Object[] obj = new Object[2];

        /**
         * 昇順を表す文字列です。
         */
        private static final String ASC = "ASC";

        /**
         * 降順を表す文字列です。
         */
        private static final String DESC = "DESC";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param arg ソートのキー項目です。
         * @param isAscFlg 昇順／降順を表すフラグ
         */
        public OrderObject(Object arg, boolean isAscFlg) {
            obj[0] = arg;
            if (isAscFlg) {
                obj[1] = ASC;
            } else {
                obj[1] = DESC;
            }
        }

        /**
         * <p>[概 要] ソート項目の値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ソートのためのキー
         */
        public Object value() {
            return obj[0];
        }

        /**
         * <p>[概 要] オーダーオブジェクトが昇順を表すかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 昇順並べ替えの場合はtrue、そうでなければfalse
         */
        public boolean isAsc() {
            String str = (String)obj[1];
            return str.equals(ASC);
        }
    }
}

/*
 * $Log: SortUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */