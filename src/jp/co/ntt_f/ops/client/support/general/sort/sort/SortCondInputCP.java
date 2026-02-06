package jp.co.ntt_f.ops.client.support.general.sort.sort;


/**
 * <p>[概 要] 所有者／並べ替え条件入力画面間の遷移パラメータ情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public final class SortCondInputCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SortCondInputCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 前回の遷移パラメータ情報です。
     */
    private final SelectionInfo previous = new SelectionInfo();

    /**
     * 現在の遷移パラメータ情報です。
     */
    private final SelectionInfo current = new SelectionInfo();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SortCondInputCP() {
    }

    /**
     * <p>[概 要] 現在の遷移パラメータ情報が変更されたかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在の遷移パラメータ情報が変更されているなら true、そうでなければ false
     */
    public boolean hasChanged() {

        return !(previous.equals(current));
    }

    /**
     * <p>[概 要] 現在の遷移パラメータ情報を前回の遷移パラメータ情報として保有します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void save() {

        previous.setFirstSelectedIndex(current.getFirstSelectedIndex());
        previous.setSecondSelectedIndex(current.getSecondSelectedIndex());
        previous.setThirdSelectedIndex(current.getThirdSelectedIndex());
        previous.setFirstOrderFlag(current.isFirstOrderAscending());
        previous.setSecondOrderFlag(current.isSecondOrderAscending());
        previous.setThirdOrderFlag(current.isThirdOrderAscending());
    }

    /**
     * <p>[概 要] 1 番目に優先されるキーとして選択されたリスト項目のインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 1 番目に優先されるキーとして選択されたリスト項目のインデックス
     */
    public int getFirstSelectedIndex() {

        return current.getFirstSelectedIndex();
    }

    /**
     * <p>[概 要] 2 番目に優先されるキーとして選択されたリスト項目のインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 2 番目に優先されるキーとして選択されたリスト項目のインデックス
     */
    public int getSecondSelectedIndex() {

        return current.getSecondSelectedIndex();
    }

    /**
     * <p>[概 要] 3 番目に優先されるキーとして選択されたリスト項目のインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 3 番目に優先されるキーとして選択されたリスト項目のインデックス
     */
    public int getThirdSelectedIndex() {

        return current.getThirdSelectedIndex();
    }

    /**
     * <p>[概 要] 1 番目に優先されるキーの並べ替え順序を示すフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 1 番目に優先されるキーの並べ替え順序を示すフラグ
     */
    public boolean isFirstOrderAscending() {

        return current.isFirstOrderAscending();
    }

    /**
     * <p>[概 要] 2 番目に優先されるキーの並べ替え順序を示すフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 2 番目に優先されるキーの並べ替え順序を示すフラグ
     */
    public boolean isSecondOrderAscending() {

        return current.isSecondOrderAscending();
    }

    /**
     * <p>[概 要] 3 番目に優先されるキーの並べ替え順序を示すフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 3 番目に優先されるキーの並べ替え順序を示すフラグ
     */
    public boolean isThirdOrderAscending() {

        return current.isThirdOrderAscending();
    }

    /**
     * <p>[概 要] 1 番目に優先されるキーとして選択されたリスト項目のインデックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstSelectedIndex 1 番目に優先されるキーとして選択されたリスト項目のインデックス
     */
    public void setFirstSelectedIndex(int newFirstSelectedIndex) {

        current.setFirstSelectedIndex(newFirstSelectedIndex);
    }

    /**
     * <p>[概 要] 2 番目に優先されるキーとして選択されたリスト項目のインデックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSecondSelectedIndex 2 番目に優先されるキーとして選択されたリスト項目のインデックス
     */
    public void setSecondSelectedIndex(int newSecondSelectedIndex) {

        current.setSecondSelectedIndex(newSecondSelectedIndex);
    }

    /**
     * <p>[概 要] 3 番目に優先されるキーとして選択されたリスト項目のインデックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newThirdSelectedIndex 3 番目に優先されるキーとして選択されたリスト項目のインデックス
     */
    public void setThirdSelectedIndex(int newThirdSelectedIndex) {

        current.setThirdSelectedIndex(newThirdSelectedIndex);
    }

    /**
     * <p>[概 要] 1 番目に優先されるキーの並べ替え順序を示すフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstOrderFlag 1 番目に優先されるキーの並べ替え順序を示すフラグ
     */
    void setFirstOrderFlag(boolean newFirstOrderFlag) {

        current.setFirstOrderFlag(newFirstOrderFlag);
    }

    /**
     * <p>[概 要] 2 番目に優先されるキーの並べ替え順序を示すフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSecondOrderFlag 2 番目に優先されるキーの並べ替え順序を示すフラグ
     */
    void setSecondOrderFlag(boolean newSecondOrderFlag) {

        current.setSecondOrderFlag(newSecondOrderFlag);
    }

    /**
     * <p>[概 要] 3 番目に優先されるキーの並べ替え順序を示すフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newThirdOrderFlag 3 番目に優先されるキーの並べ替え順序を示すフラグ
     */
    void setThirdOrderFlag(boolean newThirdOrderFlag) {

        current.setThirdOrderFlag(newThirdOrderFlag);
    }

    /**
     * <p>[概 要] 所有者／並べ替え条件入力画面での選択結果を保有します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 西村 正英
     */
    private static class SelectionInfo {

        /**
         * 1 番目に優先されるキーとして選択されたリスト項目のインデックスです。
         */
        private int firstSelectedIndex = -1;

        /**
         * 2 番目に優先されるキーとして選択されたリスト項目のインデックスです。
         */
        private int secondSelectedIndex = -1;

        /**
         * 3 番目に優先されるキーとして選択されたリスト項目のインデックスです。
         */
        private int thirdSelectedIndex = -1;

        /**
         * 1 番目に優先されるキーの並べ替え順序を示すフラグです。
         * true は昇順、false は降順を示すものとします。
         */
        private boolean firstOrderFlag;

        /**
         * 2 番目に優先されるキーの並べ替え順序を示すフラグです。
         * true は昇順、false は降順を示すものとします。
         */
        private boolean secondOrderFlag;

        /**
         * 3 番目に優先されるキーの並べ替え順序を示すフラグです。
         * true は昇順、false は降順を示すものとします。
         */
        private boolean thirdOrderFlag;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public SelectionInfo() {
        }

        /**
         * <p>[概 要] 1 番目に優先されるキーとして選択されたリスト項目のインデックスを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 1 番目に優先されるキーとして選択されたリスト項目のインデックス
         */
        public int getFirstSelectedIndex() {

            return firstSelectedIndex;
        }

        /**
         * <p>[概 要] 2 番目に優先されるキーとして選択されたリスト項目のインデックスを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 2 番目に優先されるキーとして選択されたリスト項目のインデックス
         */
        public int getSecondSelectedIndex() {

            return secondSelectedIndex;
        }

        /**
         * <p>[概 要] 3 番目に優先されるキーとして選択されたリスト項目のインデックスを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 3 番目に優先されるキーとして選択されたリスト項目のインデックス
         */
        public int getThirdSelectedIndex() {

            return thirdSelectedIndex;
        }

        /**
         * <p>[概 要] 1 番目に優先されるキーの並べ替え順序を示すフラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 1 番目に優先されるキーの並べ替え順序を示すフラグ
         */
        public boolean isFirstOrderAscending() {

            return firstOrderFlag;
        }

        /**
         * <p>[概 要] 2 番目に優先されるキーの並べ替え順序を示すフラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 2 番目に優先されるキーの並べ替え順序を示すフラグ
         */
        public boolean isSecondOrderAscending() {

            return secondOrderFlag;
        }

        /**
         * <p>[概 要] 3 番目に優先されるキーの並べ替え順序を示すフラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 3 番目に優先されるキーの並べ替え順序を示すフラグ
         */
        public boolean isThirdOrderAscending() {

            return thirdOrderFlag;
        }

        /**
         * <p>[概 要] 1 番目に優先されるキーとして選択されたリスト項目のインデックスを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newFirstSelectedIndex 1 番目に優先されるキーとして選択されたリスト項目のインデックス
         */
        public void setFirstSelectedIndex(int newFirstSelectedIndex) {

            firstSelectedIndex = newFirstSelectedIndex;
        }

        /**
         * <p>[概 要] 2 番目に優先されるキーとして選択されたリスト項目のインデックスを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSecondSelectedIndex 2 番目に優先されるキーとして選択されたリスト項目のインデックス
         */
        public void setSecondSelectedIndex(int newSecondSelectedIndex) {

            secondSelectedIndex = newSecondSelectedIndex;
        }

        /**
         * <p>[概 要] 3 番目に優先されるキーとして選択されたリスト項目のインデックスを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newThirdSelectedIndex 3 番目に優先されるキーとして選択されたリスト項目のインデックス
         */
        public void setThirdSelectedIndex(int newThirdSelectedIndex) {

            thirdSelectedIndex = newThirdSelectedIndex;
        }

        /**
         * <p>[概 要] 1 番目に優先されるキーの並べ替え順序を示すフラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newFirstOrderFlag 1 番目に優先されるキーの並べ替え順序を示すフラグ
         */
        public void setFirstOrderFlag(boolean newFirstOrderFlag) {

            firstOrderFlag = newFirstOrderFlag;
        }

        /**
         * <p>[概 要] 2 番目に優先されるキーの並べ替え順序を示すフラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSecondOrderFlag 2 番目に優先されるキーの並べ替え順序を示すフラグ
         */
        public void setSecondOrderFlag(boolean newSecondOrderFlag) {

            secondOrderFlag = newSecondOrderFlag;
        }

        /**
         * <p>[概 要] 3 番目に優先されるキーの並べ替え順序を示すフラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newThirdOrderFlag 3 番目に優先されるキーの並べ替え順序を示すフラグ
         */
        public void setThirdOrderFlag(boolean newThirdOrderFlag) {

            thirdOrderFlag = newThirdOrderFlag;
        }

        /**
         * <p>[概 要] このオブジェクトと他のオブジェクトが等しいかどうかを示します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param o 比較対象のオブジェクト
         * @return このオブジェクトと等しい場合は true、そうでなければ false
         */
        public boolean equals(Object o) {

            if (o == this) {
                return true;
            }

            if (!(o instanceof SelectionInfo)) {
                return false;
            }

            SelectionInfo info = (SelectionInfo)o;

            return ((firstSelectedIndex == info.firstSelectedIndex)
                    && (secondSelectedIndex == info.secondSelectedIndex)
                    && (thirdSelectedIndex == info.thirdSelectedIndex)
                    && (firstOrderFlag == info.firstOrderFlag)
                    && (secondOrderFlag == info.secondOrderFlag)
                    && (thirdOrderFlag == info.thirdOrderFlag));

        }

        /**
         * <p>[概 要] オブジェクトのハッシュコード値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return このオブジェクトのハッシュコード値
         */
        public int hashCode() {

            int result = 17;

            result = 37 * result + firstSelectedIndex;
            result = 37 * result + secondSelectedIndex;
            result = 37 * result + thirdSelectedIndex;
            result = 37 * result + (firstOrderFlag ? 0 : 1);
            result = 37 * result + (secondOrderFlag ? 0 : 1);
            result = 37 * result + (thirdOrderFlag ? 0 : 1);

            return result;

        }

        /**
         * <p>[概 要] オブジェクトの文字列表現を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return このオブジェクトの文字列表現
         */
        public String toString() {

            StringBuffer sb = new StringBuffer();

            sb.append("firstSelectedIndex = ");
            sb.append(firstSelectedIndex);
            sb.append(", secondSelectedIndex = ");
            sb.append(secondSelectedIndex);
            sb.append(", thirdSelectedIndex = ");
            sb.append(thirdSelectedIndex);
            sb.append(", firstOrderFlag = ");
            sb.append(firstOrderFlag);
            sb.append(", secondOrderFlag = ");
            sb.append(secondOrderFlag);
            sb.append(", thirdOrderFlag = ");
            sb.append(thirdOrderFlag);

            return new String(sb);

        }

    }

}

/*
 * $Log: SortCondInputCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */