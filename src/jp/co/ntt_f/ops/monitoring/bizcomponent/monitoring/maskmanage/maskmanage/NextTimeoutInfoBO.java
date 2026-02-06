package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 次回タイムアウト日時の情報を格納します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class NextTimeoutInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NextTimeoutInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 次回タイムアウト日時です。
     */
    private Timestamp timeoutDt = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NextTimeoutInfoBO() {
    }


    /**
     * <p>[概 要] ビルIDを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] 次回タイムアウト日時を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次回タイムアウト日時
     */
    public Timestamp getTimeoutDt() {
        return timeoutDt;
    }

    /**
     * <p>[概 要] 次回タイムアウト日時を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeoutDt 次回タイムアウト日時
     */
    public void setTimeoutDt(Timestamp newTimeoutDt) {
        this.timeoutDt = newTimeoutDt;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("NextTimeoutInfoBO = [");
        sb.append("billId = ");
        sb.append(billId);
        sb.append(", timeoutDt = ");
        sb.append(timeoutDt);
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: NextTimeoutInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
