package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

/**
 * <p>[概 要] 警報マスク設定フラグ変更イベントのパラメータ情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class KeihoMskChangeEventParameters implements IMonitoringEventParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoMskChangeEventParameters.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル ID です。
     */
    private String billId;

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
     * <p>[詳 細] このイベントオブジェクトでは実装されていません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報 ID のリスト
     */
    public long[] getGenIdList() {

        return null;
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
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = ");
        sb.append(billId);
        sb.append(", genId = null");
        return sb.toString();
    }
}

/*
 * $Log: KeihoMskChangeEventParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */