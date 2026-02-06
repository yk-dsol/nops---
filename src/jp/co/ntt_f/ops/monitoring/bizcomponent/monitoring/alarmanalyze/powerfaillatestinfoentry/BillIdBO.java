package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.powerfaillatestinfoentry;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビルＩＤ情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class BillIdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillIdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BillIdBO() {
        super();
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = ");
        sb.append(billId);

        return sb.toString();
    }

}

/*
 * $Log: BillIdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
