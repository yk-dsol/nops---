package jp.co.ntt_f.ops.client.monitoring.monitoring.base;


/**
 * <p>[概 要] 特定作業中更新イベントのパラメータ情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class TokuteiFlgEventParameters implements IMonitoringEventParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TokuteiFlgEventParameters.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル ID です。
     */
    private String[] billIdList;

    /**
     * <p>[概 要] ビル ID を返します。</p>
     * <p>[詳 細] このイベントオブジェクトでは実装されていません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null
     */
    public String getBillId() {

        return null;
    }

    /**
     * <p>[概 要] 発生警報 ID のリストを返します。</p>
     * <p>[詳 細] このイベントオブジェクトでは実装されていません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null
     */
    public long[] getGenIdList() {

        return null;
    }

    /**
     * <p>[概 要] ビルIDの配列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルIDの配列
     */
    public String[] getBillIdList() {
        return this.billIdList;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillIdList ビルID
     */
    public void setBillIdList(String[] newBillIdList) {
        this.billIdList = newBillIdList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = null");
        sb.append(", genId = null");
        if (billIdList != null) {
            sb.append("{");
            for (int i = 0; i < billIdList.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(billIdList[i]);
            }
            sb.append("}");
        } else {
            sb.append(billIdList);
        }
        return sb.toString();
    }
}

/*
 * $Log: TokuteiFlgEventParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */