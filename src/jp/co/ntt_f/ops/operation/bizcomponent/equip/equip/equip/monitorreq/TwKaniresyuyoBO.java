package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥ収容情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwKaniresyuyoBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKaniresyuyoBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     *  レコードIDです。
     */
    private String recId;

    /**
     *  タイムスタンプです。
     */
    private String timestamp;

    /**
     *  削除済フラグです。
     */
    private String deleteFlg;

    /**
     *  県域支店コードです。
     */
    private String eigyoCd;

    /**
     *  ビルIDです。
     */
    private String billId;

    /**
     *  簡易REIDです。
     */
    private String kanireId;

    /**
     *  SNMP設備IDです。
     */
    private String snmpId;

    /**
     *  REIDです。
     */
    private String reId;

    /**
     * <p>[概 要] 簡易ＲＥ収容情報です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成要求管理テーブル格納クラス
     */
    public TwKaniresyuyoBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] レコードIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecId レコードID
     */
    public void setRecId(String newRecId) {
        this.recId = newRecId;
    }

    /**
     * <p>[概 要] レコードIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコードID
     */
    public String getRecId() {
        return this.recId;
    }

    /**
     * <p>[概 要] タイムスタンプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimestamp タイムスタンプ
     */
    public void setTimestamp(String newTimestamp) {
        this.timestamp = newTimestamp;
    }

    /**
     * <p>[概 要] タイムスタンプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイムスタンプ
     */
    public String getTimestamp() {
        return this.timestamp;
    }

    /**
     * <p>[概 要] 削除済フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDeleteFlg 削除済フラグ
     */
    public void setDeleteFlg(String newDeleteFlg) {
        this.deleteFlg = newDeleteFlg;
    }

    /**
     * <p>[概 要] 削除済フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除済フラグ
     */
    public String getDeleteFlg() {
        return this.deleteFlg;
    }

    /**
     * <p>[概 要] 県域支店コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店コード
     */
    public void setEigyoCd(String newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店コード
     */
    public String getEigyoCd() {
        return this.eigyoCd;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return this.billId;
    }

    /**
     * <p>[概 要] 簡易REIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanireId 簡易REID
     */
    public void setKanireId(String newKanireId) {
        this.kanireId = newKanireId;
    }

    /**
     * <p>[概 要] 簡易REIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易REID
     */
    public String getKanireId() {
        return this.kanireId;
    }

    /**
     * <p>[概 要] SNMP設備IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnmpId SNMP設備ID
     */
    public void setSnmpId(String newSnmpId) {
        this.snmpId = newSnmpId;
    }

    /**
     * <p>[概 要] SNMP設備IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMP設備ID
     */
    public String getSnmpId() {
        return this.snmpId;
    }

    /**
     * <p>[概 要] REIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReId REID
     */
    public void setReId(String newReId) {
        this.reId = newReId;
    }

    /**
     * <p>[概 要] REIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return REID
     */
    public String getReId() {
        return this.reId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("recId= ");
        sb.append(recId);

        sb.append(", timestamp = ");
        sb.append(timestamp);

        sb.append(", deleteFlg = ");
        sb.append(deleteFlg);

        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);

        sb.append(", billId = ");
        sb.append(billId);

        sb.append(", kanireId = ");
        sb.append(kanireId);

        sb.append(", snmpId = ");
        sb.append(snmpId);

        sb.append(", reId = ");
        sb.append(reId);


        return sb.toString();
    }

}

/*
 * $Log: TwKaniresyuyoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

