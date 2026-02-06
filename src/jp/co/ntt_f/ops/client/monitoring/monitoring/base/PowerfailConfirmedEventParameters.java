package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

/**
 * <p>[概 要] 停電確認通知イベントのパラメータ情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 */
public class PowerfailConfirmedEventParameters implements IMonitoringEventParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailConfirmedEventParameters.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビルIDと監視装置IDを格納した停電確認用パラメータリストです。
     */
    private PowerfailConfirmedItem[] itemList;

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
     * <p>[概 要] 停電確認パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電確認パラメータ
     */
    public PowerfailConfirmedItem[] getItemList() {
        return this.itemList;
    }

    /**
     * <p>[概 要] 停電確認パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 停電確認パラメータ
     */
    public void setItemList(PowerfailConfirmedItem[] newParameter) {
        this.itemList = newParameter;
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
        sb.append(", itemList = {");
        int length = itemList.length;
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = {");
            sb.append(itemList[i]);
            sb.append("}");
        }
        sb.append("}");
        return sb.toString();
    }
}

/*
 * $Log: PowerfailConfirmedEventParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
