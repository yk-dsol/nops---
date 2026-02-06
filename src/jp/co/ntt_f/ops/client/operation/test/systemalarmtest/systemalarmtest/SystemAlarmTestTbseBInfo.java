package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.util.List;

/**
 * <p>[概 要] TBSE-B情報を格納するためのクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
final class SystemAlarmTestTbseBInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestTbseBInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * MJ受信日時です。
     */
    private List receiveDateMj = null;

    /**
     * MN受信日時です。
     */
    private List receiveDateMn = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    SystemAlarmTestTbseBInfo() {
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] MJ受信日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MJ受信日時
     */
    List getReceiveDateMj() {
        return receiveDateMj;
    }

    /**
     * <p>[概 要] MJ受信日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceiveDateMj MJ受信日時
     */
    void setReceiveDateMj(List newReceiveDateMj) {
        receiveDateMj = newReceiveDateMj;
    }

    /**
     * <p>[概 要] MN受信日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MN受信日時
     */
    List getReceiveDateMn() {
        return receiveDateMn;
    }

    /**
     * <p>[概 要] MN受信日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceiveDateMn MN受信日時
     */
    void setReceiveDateMn(List newReceiveDateMn) {
        receiveDateMn = newReceiveDateMn;
    }

    /**
     * <p>[概 要] 警報通知有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報通知有無
     */
    boolean isAlarmNoticeUm() {

        if (receiveDateMj == null || receiveDateMn == null) {
            return false;
        }

        if (receiveDateMj.isEmpty() || receiveDateMn.isEmpty()) {
            return false;
        }

        int size = receiveDateMj.size();
        for (int i = 0; i < size; i++) {
            String s = (String) receiveDateMj.get(i);
            if (s == null || "".equals(s)) {
                return false;
            }
        }
        size = receiveDateMn.size();
        for (int i = 0; i < size; i++) {
            String s = (String) receiveDateMn.get(i);
            if (s == null || "".equals(s)) {
                return false;
            }
        }
        return true;
    }

    /**
     * <p>[概 要] TBSE-B情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void clear() {

        billNm = null;
        receiveDateMj = null;
        receiveDateMn = null;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // ビル名称
        sb.append("billNm = ");
        sb.append(billNm);
        // MJ受信日時
        int size = receiveDateMj.size();
        sb.append(", receiveDateMj = {");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append(receiveDateMj.get(i));
        }
        sb.append("}");
        // MN受信日時
        size = receiveDateMn.size();
        sb.append(", receiveDateMn = {");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append(receiveDateMn.get(i));
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: SystemAlarmTestTbseBInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
