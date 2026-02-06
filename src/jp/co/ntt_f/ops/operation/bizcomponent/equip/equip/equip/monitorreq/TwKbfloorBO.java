package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;

/**
 * <p>[概 要] ビル・フロア対応のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwKbfloorBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKbfloorBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     *  レコードIDです。
     */
    private String recId;

    /**
     *  タイムスタンプです。
     */
    private String timestamp;

    /**
     *  県域支店コードです。
     */
    private String eigyoCd;

    /**
     *  ビルID(レコードID)です。
     */
    private String billId;

    /**
     *  設置フロアコードです。
     */
    private String floorCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成要求管理テーブル格納クラス
     */
    public TwKbfloorBO(DataSakuseiBO dataSakuseiBo) {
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
     * <p>[概 要] ビルID(レコードID)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID(レコードID)
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] ビルID(レコードID)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID(レコードID)
     */
    public String getBillId() {
        return this.billId;
    }

    /**
     * <p>[概 要] 設置フロアコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアコード
     */
    public void setFloorCd(String newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロアコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアコード
     */
    public String getFloorCd() {
        return this.floorCd;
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

        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);

        sb.append(", billId = ");
        sb.append(billId);

        sb.append(", floorCd = ");
        sb.append(floorCd);

        return sb.toString();
    }

}

/*
 * $Log: TwKbfloorBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

