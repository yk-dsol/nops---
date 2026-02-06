package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.util.Date;

import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥ収容テーブル格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EsKanniSyuuBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKanniSyuuBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 簡易RE収容情報IDです。
     */
    private String knnniSyuuId;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 簡易REIDです。
     */
    private String kannireId;

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * SNMP監視装置IDです。
     */
    private String snmpSotiId;

    /**
     * データ作成日時です。
     */
    private Date dataTimestanp;

    /**
     * レコード更新日時です。
     */
    private Date recTimestamp;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成BO
     */
    public EsKanniSyuuBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] 簡易RE収容情報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE収容情報ID
     */
    public String getKnnniSyuuId() {
        return knnniSyuuId;
    }

    /**
     * <p>[概 要] 簡易RE収容情報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnnniSyuuId 簡易RE収容情報ID
     */
    public void setKnnniSyuuId(String newKnnniSyuuId) {
        knnniSyuuId = newKnnniSyuuId;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 簡易REIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易REID
     */
    public String getKannireId() {
        return kannireId;
    }

    /**
     * <p>[概 要] 簡易REIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKannireId 簡易REID
     */
    public void setKannireId(String newKannireId) {
        kannireId = newKannireId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] SNMP監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMP監視装置ID
     */
    public String getSnmpSotiId() {
        return snmpSotiId;
    }

    /**
     * <p>[概 要] SNMP監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnmpSotiId SNMP監視装置ID
     */
    public void setSnmpSotiId(String newSnmpSotiId) {
        snmpSotiId = newSnmpSotiId;
    }

    /**
     * <p>[概 要] データ作成日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成日時
     */
    public Date getDataTimestanp() {
        return dataTimestanp;
    }

    /**
     * <p>[概 要] データ作成日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataTimestanp データ作成日時
     */
    public void setDataTimestanp(Date newDataTimestanp) {
        dataTimestanp = newDataTimestanp;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Date getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Date newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("knnniSyuuId = ");
        sb.append(knnniSyuuId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", kannireId = ");
        sb.append(kannireId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", snmpSotiId = ");
        sb.append(snmpSotiId);
        sb.append(", dataTimestanp = ");
        sb.append(dataTimestanp);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();

    }

}

/*
 * $Log: EsKanniSyuuBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
