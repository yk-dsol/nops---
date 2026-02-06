package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] RE設備管理のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.<p>
 * <p>$Revision: 1.1.1.1 $<p>
 * @author 鈴木 加奈
 */

public class TwReBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwReBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * レコードIDです。
     */
    private String reaId;

    /**
     * タイムスタンプです。
     */
    private Timestamp timestamp;

    /**
     * 削除済フラグです。
     */
    private int deleteFlg = NullValueConstants.INT_NULL;

    /**
     * 県域支店コードです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * フロアコードです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * RE種別コードです。
     */
    private int resbtCd = NullValueConstants.INT_NULL;

    /**
     * RE名称(共有)です。
     */
    private String reNm1;

    /**
     * RE名称(個別)です。
     */
    private String reNm2;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * REUAです。
     */
    private int reua = NullValueConstants.INT_NULL;

    /**
     * 物理チャネル番号です。
     */
    private int channelNo = NullValueConstants.INT_NULL;

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * 対応分類コードです。
     */
    private int taiobunruiCd = NullValueConstants.INT_NULL;

    /**
     * 設備IDです。
     */
    private String setubiId;

    /**
     * 機器品名コードです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * CTALCE接続です。
     */
    private int ctalce = NullValueConstants.INT_NULL;

    /**
     * データ転送ステータスです。
     */
    private int status = NullValueConstants.INT_NULL;

    /**
     * 通知対象フラグです。
     */
    private int tutiFlg = NullValueConstants.INT_NULL;

    /**
     * 登録済フラグです。
     */
    private int registFlg = NullValueConstants.INT_NULL;

    /**
     * 整合性フラグです。
     */
    private int adjustFlg = NullValueConstants.INT_NULL;

    /**
     * 更改フラグです。
     */
    private int kokaiFlg = NullValueConstants.INT_NULL;

    /**
     * 登録ユーザIDです。
     */
    private String insertUid;

    /**
     * 登録日時です。
     */
    private Timestamp insertDt;

    /**
     * 更新ユーザIDです。
     */
    private String updateUid;

    /**
     * 更新日時です。
     */
    private Timestamp updateDt;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TwReBO() {
    }

    /**
     * <p>[概 要] レコードIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコードID
     */
    public String getReaId() {
        return reaId;
    }

    /**
     * <p>[概 要] レコードIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReaId レコードID
     */
    public void setReaId(String newReaId) {
        reaId = newReaId;
    }

    /**
     * <p>[概 要] タイムスタンプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイムスタンプ
     */
    public Timestamp getTimestamp() {
        return timestamp;
    }

    /**
     * <p>[概 要] タイムスタンプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimestamp タイムスタンプ
     */
    public void setTimestamp(Timestamp newTimestamp) {
        timestamp = newTimestamp;
    }

    /**
     * <p>[概 要] 削除済フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除済フラグ
     */
    public int getDeleteFlg() {
        return deleteFlg;
    }

    /**
     * <p>[概 要] 削除済フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDeleteFlg 削除済フラグ
     */
    public void setDeleteFlg(int newDeleteFlg) {
        deleteFlg = newDeleteFlg;
    }

    /**
     * <p>[概 要] 県域支店コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店コード
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店コード
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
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
     * <p>[概 要] フロアコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコード
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] フロアコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd フロアコード
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] RE種別コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE種別コード
     */
    public int getResbtCd() {
        return resbtCd;
    }

    /**
     * <p>[概 要] RE種別コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResbtCd RE種別コード
     */
    public void setResbtCd(int newResbtCd) {
        resbtCd = newResbtCd;
    }

    /**
     * <p>[概 要] RE名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE名称(共有)
     */
    public String getReNm1() {
        return reNm1;
    }

    /**
     * <p>[概 要] RE名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReNm1 RE名称(共有)
     */
    public void setReNm1(String newReNm1) {
        reNm1 = newReNm1;
    }

    /**
     * <p>[概 要] RE名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE名称(個別)
     */
    public String getReNm2() {
        return reNm2;
    }

    /**
     * <p>[概 要] RE名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReNm2 RE名称(個別)
     */
    public void setReNm2(String newReNm2) {
        reNm2 = newReNm2;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] REUAを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return REUA
     */
    public int getReua() {
        return reua;
    }

    /**
     * <p>[概 要] REUAを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReua REUA
     */
    public void setReua(int newReua) {
        reua = newReua;
    }

    /**
     * <p>[概 要] 物理チャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 物理チャネル番号
     */
    public int getChannelNo() {
        return channelNo;
    }

    /**
     * <p>[概 要] 物理チャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChannelNo 物理チャネル番号
     */
    public void setChannelNo(int newChannelNo) {
        channelNo = newChannelNo;
    }

    /**
     * <p>[概 要] IPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 対応分類コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類コード
     */
    public int getTaiobunruiCd() {
        return taiobunruiCd;
    }

    /**
     * <p>[概 要] 対応分類コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiobunruiCd 対応分類コード
     */
    public void setTaiobunruiCd(int newTaiobunruiCd) {
        taiobunruiCd = newTaiobunruiCd;
    }

    /**
     * <p>[概 要] 設備IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備ID
     */
    public String getSetubiId() {
        return setubiId;
    }

    /**
     * <p>[概 要] 設備IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiId 設備ID
     */
    public void setSetubiId(String newSetubiId) {
        setubiId = newSetubiId;
    }

    /**
     * <p>[概 要] 機器品名コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名コード
     */
    public long getKikiCd() {
        return kikiCd;
    }

    /**
     * <p>[概 要] 機器品名コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名コード
     */
    public void setKikiCd(long newKikiCd) {
        kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] CTALCE接続を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CTALCE接続
     */
    public int getCtalce() {
        return ctalce;
    }

    /**
     * <p>[概 要] CTALCE接続を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtalce CTALCE接続
     */
    public void setCtalce(int newCtalce) {
        ctalce = newCtalce;
    }

    /**
     * <p>[概 要] データ転送ステータスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ転送ステータス
     */
    public int getStatus() {
        return status;
    }

    /**
     * <p>[概 要] データ転送ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatus データ転送ステータス
     */
    public void setStatus(int newStatus) {
        status = newStatus;
    }

    /**
     * <p>[概 要] 通知対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知対象フラグ
     */
    public int getTutiFlg() {
        return tutiFlg;
    }

    /**
     * <p>[概 要] 通知対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTutiFlg 通知対象フラグ
     */
    public void setTutiFlg(int newTutiFlg) {
        tutiFlg = newTutiFlg;
    }

    /**
     * <p>[概 要] 登録済フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録済フラグ
     */
    public int getRegistFlg() {
        return registFlg;
    }

    /**
     * <p>[概 要] 登録済フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegistFlg 登録済フラグ
     */
    public void setRegistFlg(int newRegistFlg) {
        registFlg = newRegistFlg;
    }

    /**
     * <p>[概 要] 整合性フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 整合性フラグ
     */
    public int getAdjustFlg() {
        return adjustFlg;
    }

    /**
     * <p>[概 要] 整合性フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAdjustFlg 整合性フラグ
     */
    public void setAdjustFlg(int newAdjustFlg) {
        adjustFlg = newAdjustFlg;
    }

    /**
     * <p>[概 要] 更改フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更改フラグ
     */
    public int getKokaiFlg() {
        return kokaiFlg;
    }

    /**
     * <p>[概 要] 更改フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKokaiFlg 更改フラグ
     */
    public void setKokaiFlg(int newKokaiFlg) {
        kokaiFlg = newKokaiFlg;
    }

    /**
     * <p>[概 要] 登録ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録ユーザID
     */
    public String getInsertUid() {
        return insertUid;
    }

    /**
     * <p>[概 要] 登録ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInsertUid 登録ユーザID
     */
    public void setInsertUid(String newInsertUid) {
        insertUid = newInsertUid;
    }

    /**
     * <p>[概 要] 登録日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録日時
     */
    public Timestamp getInsertDt() {
        return insertDt;
    }

    /**
     * <p>[概 要] 登録日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInsertDt 登録日時
     */
    public void setInsertDt(Timestamp newInsertDt) {
        insertDt = newInsertDt;
    }

    /**
     * <p>[概 要] 更新ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新ユーザID
     */
    public String getUpdateUid() {
        return updateUid;
    }

    /**
     * <p>[概 要] 更新ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateUid 更新ユーザID
     */
    public void setUpdateUid(String newUpdateUid) {
        updateUid = newUpdateUid;
    }

    /**
     * <p>[概 要] 更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新日時
     */
    public Timestamp getUpdateDt() {
        return updateDt;
    }

    /**
     * <p>[概 要] 更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateDt 更新日時
     */
    public void setUpdateDt(Timestamp newUpdateDt) {
        updateDt = newUpdateDt;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("reaId = ");
        sb.append(reaId);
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
        sb.append(", resbtCd = ");
        sb.append(resbtCd);
        sb.append(", reNm1 = ");
        sb.append(reNm1);
        sb.append(", reNm2 = ");
        sb.append(reNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", reua = ");
        sb.append(reua);
        sb.append(", channelNo = ");
        sb.append(channelNo);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", taiobunruiCd = ");
        sb.append(taiobunruiCd);
        sb.append(", setubiId = ");
        sb.append(setubiId);
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", ctalce = ");
        sb.append(ctalce);
        sb.append(", status = ");
        sb.append(status);
        sb.append(", tutiFlg = ");
        sb.append(tutiFlg);
        sb.append(", registFlg = ");
        sb.append(registFlg);
        sb.append(", adjustFlg = ");
        sb.append(adjustFlg);
        sb.append(", kokaiFlg = ");
        sb.append(kokaiFlg);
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
 * $Log: TwReBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

