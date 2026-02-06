package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;

/**
 * <p>[概 要] 簡易ＲＥのビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwKanireBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKanireBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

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
     *  フロアコードです。
     */
    private String floorCd;

    /**
     *  簡易RE名称（共有）です。
     */
    private String kanreNm1;

    /**
     *  簡易RE名称（個別）です。
     */
    private String kanreNm2;

    /**
     *  号器です。
     */
    private String goki;

    /**
     *  IPアドレスです。
     */
    private String ipAddress;

    /**
     *  設備IDです。
     */
    private String setubiId;

    /**
     *  機器品名コードです。
     */
    private String kikiCd;

    /**
     *  通知対象フラグです。
     */
    private String tutiFlg;

    /**
     *  登録済フラグです。
     */
    private String registFlg;

    /**
     *  登録ユーザＩＤです。
     */
    private String insertUid;

    /**
     *  登録日時です。
     */
    private String insertDt;

    /**
     *  更新ユーザＩＤです。
     */
    private String updateUid;

    /**
     *  更新日時です。
     */
    private String updateDt;

    /**
     * <p>[概 要] 簡易ＲＥです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成要求管理テーブル格納クラス
     */
    public TwKanireBO(DataSakuseiBO dataSakuseiBo) {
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
     * <p>[概 要] フロアコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd フロアコード
     */
    public void setFloorCd(String newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] フロアコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコード
     */
    public String getFloorCd() {
        return this.floorCd;
    }

    /**
     * <p>[概 要] 簡易RE名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanreNm1 簡易RE名称（共有）
     */
    public void setKanreNm1(String newKanreNm1) {
        this.kanreNm1 = newKanreNm1;
    }

    /**
     * <p>[概 要] 簡易RE名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE名称（共有）
     */
    public String getKanreNm1() {
        return this.kanreNm1;
    }

    /**
     * <p>[概 要] 簡易RE名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanreNm2 簡易RE名称（個別）
     */
    public void setKanreNm2(String newKanreNm2) {
        this.kanreNm2 = newKanreNm2;
    }

    /**
     * <p>[概 要] 簡易RE名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE名称（個別）
     */
    public String getKanreNm2() {
        return this.kanreNm2;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(String newGoki) {
        this.goki = newGoki;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public String getGoki() {
        return this.goki;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        this.ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] IPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return this.ipAddress;
    }

    /**
     * <p>[概 要] 設備IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiId 設備ID
     */
    public void setSetubiId(String newSetubiId) {
        this.setubiId = newSetubiId;
    }

    /**
     * <p>[概 要] 設備IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備ID
     */
    public String getSetubiId() {
        return this.setubiId;
    }

    /**
     * <p>[概 要] 機器品名コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名コード
     */
    public void setKikiCd(String newKikiCd) {
        this.kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] 機器品名コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名コード
     */
    public String getKikiCd() {
        return this.kikiCd;
    }

    /**
     * <p>[概 要] 通知対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTutiFlg 通知対象フラグ
     */
    public void setTutiFlg(String newTutiFlg) {
        this.tutiFlg = newTutiFlg;
    }

    /**
     * <p>[概 要] 通知対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知対象フラグ
     */
    public String getTutiFlg() {
        return this.tutiFlg;
    }

    /**
     * <p>[概 要] 登録済フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegistFlg 登録済フラグ
     */
    public void setRegistFlg(String newRegistFlg) {
        this.registFlg = newRegistFlg;
    }

    /**
     * <p>[概 要] 登録済フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録済フラグ
     */
    public String getRegistFlg() {
        return this.registFlg;
    }

    /**
     * <p>[概 要] 登録ユーザＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInsertUid 登録ユーザＩＤ
     */
    public void setInsertUid(String newInsertUid) {
        this.insertUid = newInsertUid;
    }

    /**
     * <p>[概 要] 登録ユーザＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録ユーザＩＤ
     */
    public String getInsertUid() {
        return this.insertUid;
    }

    /**
     * <p>[概 要] 登録日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInsertDt 登録日時
     */
    public void setInsertDt(String newInsertDt) {
        this.insertDt = newInsertDt;
    }

    /**
     * <p>[概 要] 登録日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録日時
     */
    public String getInsertDt() {
        return this.insertDt;
    }

    /**
     * <p>[概 要] 更新ユーザＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateUid 更新ユーザＩＤ
     */
    public void setUpdateUid(String newUpdateUid) {
        this.updateUid = newUpdateUid;
    }

    /**
     * <p>[概 要] 更新ユーザＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新ユーザＩＤ
     */
    public String getUpdateUid() {
        return this.updateUid;
    }

    /**
     * <p>[概 要] 更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateDt 更新日時
     */
    public void setUpdateDt(String newUpdateDt) {
        this.updateDt = newUpdateDt;
    }

    /**
     * <p>[概 要] 更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新日時
     */
    public String getUpdateDt() {
        return this.updateDt;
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

        sb.append(", floorCd = ");
        sb.append(floorCd);

        sb.append(", kanreNm1 = ");
        sb.append(kanreNm1);

        sb.append(", kanreNm2 = ");
        sb.append(kanreNm2);

        sb.append(", goki = ");
        sb.append(goki);

        sb.append(", ipAddress = ");
        sb.append(ipAddress);

        sb.append(", setubiId = ");
        sb.append(setubiId);

        sb.append(", kikiCd = ");
        sb.append(kikiCd);

        sb.append(", tutiFlg = ");
        sb.append(tutiFlg);

        sb.append(", registFlg = ");
        sb.append(registFlg);

        sb.append(", insertUid = ");
        sb.append(insertUid);

        sb.append(", insertDt = ");
        sb.append(insertDt);

        sb.append(", updateUid = ");
        sb.append(updateUid);

        sb.append(", updateDt = ");
        sb.append(updateDt);

        return sb.toString();
    }

}

/*
 * $Log: TwKanireBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

