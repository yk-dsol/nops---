package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

/**
 * <p>[概 要] 多発マスク設定イベントのパラメータ情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class ManyAlrmMskSetEventParameters implements IMonitoringEventParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlrmMskSetEventParameters.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル ID です。
     */
    private String billId;

    /**
     * 発生警報 ID のリストです。
     */
    private long[] genIdList;

    /**
     * <p>[概 要] ビル ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル ID
     */
    public String getBillId() {

        return this.billId;
    }

    /**
     * <p>[概 要] 発生警報 ID のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報 ID のリスト
     */
    public long[] getGenIdList() {

        return this.genIdList;
    }

    /**
     * <p>[概 要] ビル ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビル ID
     */
    public void setBillId(String newBillId) {

        this.billId = newBillId;
    }

    /**
     * <p>[概 要] 発生警報 ID のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenIdList 発生警報 ID のリスト
     */
    public void setGenIdList(long[] newGenIdList) {

        this.genIdList = newGenIdList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = ");
        sb.append(billId);
        sb.append(", genId = ");
        if (genIdList != null) {
            sb.append("{");
            for (int i = 0; i < genIdList.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(genIdList[i]);
            }
            sb.append("}");
        } else {
            sb.append(genIdList);
        }
        return sb.toString();
    }
}

/*
 * $Log: ManyAlrmMskSetEventParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */