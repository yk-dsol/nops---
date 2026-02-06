package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.checkinfodisp.checkinfodisp;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.SubordntCheckInfo;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 従属診断情報取得結果ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-22 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/22 野崎 啓史 初版
 */

final class SubordntCheckInfoGetBO implements IBusinessObject {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SubordntCheckInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 診断IDです。
     */
    private long sindanId = NullValueConstants.LONG_NULL;

    /**
     * 時計情報です。
     */
    private Timestamp time = null;

    /**
     * 診断情報取得日時です。
     */
    private Timestamp sindanSyuMdt = null;

    /**
     * 継続フラグです。
     */
    private int kizokuFlg = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 子監視装置IDです。
     */
    private String koSotiId = null;

    /**
     * 装置番号です。
     */
    private String souchiNo = null;

    /**
     * 診断グループ識別です。
     */
    private String shindanG = null;

    /**
     * 監視装置履歴IDです。
     */
    private long ksouchiRid = NullValueConstants.LONG_NULL;

    /**
     * 子監視装置履歴IDです。
     */
    private long koSotiRid = NullValueConstants.LONG_NULL;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm = null;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm = null;

    /**
     * 監視装置名称(共有)です。
     */
    private String sotNm1 = null;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2 = null;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 診断情報2です。
     */
    private String sindan2 = null;

    /**
     * エラーCDです。
     */
    private String errorCd = null;

    /**
     * メッセージ内容です。
     */
    private String messageNyu = null;

    /**
     * 監視対象ビルIDです。
     */
    private String monitorBillId = null;

    /**
     * 監視対象資産管理会社CDです。
     */
    private int monitorSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SubordntCheckInfoGetBO() {

    }

    /**
     * <p>[概 要] 診断IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断ID
     */
    public long getSindanId() {

        return sindanId;
    }

    /**
     * <p>[概 要] 診断IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanId 診断ID
     */
    public void setSindanId(long newSindanId) {

        sindanId = newSindanId;
    }

    /**
     * <p>[概 要] 時計情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {

        return time;
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {

        time = newTime;
    }

    /**
     * <p>[概 要] 診断情報取得日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報取得日時
     */
    public Timestamp getSindanSyuMdt() {

        return sindanSyuMdt;
    }

    /**
     * <p>[概 要] 診断情報取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanSyuMdt 診断情報取得日時
     */
    public void setSindanSyuMdt(Timestamp newSindanSyuMdt) {

        sindanSyuMdt = newSindanSyuMdt;
    }

    /**
     * <p>[概 要] 継続フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続フラグ
     */
    public int getKizokuFlg() {

        return kizokuFlg;
    }

    /**
     * <p>[概 要] 継続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKizokuFlg 継続フラグ
     */
    public void setKizokuFlg(int newKizokuFlg) {

        kizokuFlg = newKizokuFlg;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {

        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 子監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子監視装置ID
     */
    public String getKoSotiId() {

        return koSotiId;
    }

    /**
     * <p>[概 要] 子監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKoSotiId 子監視装置ID
     */
    public void setKoSotiId(String newKoSotiId) {

        koSotiId = newKoSotiId;
    }

    /**
     * <p>[概 要] 装置番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置番号
     */
    public String getSouchiNo() {

        return souchiNo;
    }

    /**
     * <p>[概 要] 装置番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSouchiNo 装置番号
     */
    public void setSouchiNo(String newSouchiNo) {

        souchiNo = newSouchiNo;
    }

    /**
     * <p>[概 要] 診断グループ識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {

        return shindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {

        shindanG = newShindanG;
    }

    /**
     * <p>[概 要] 監視装置履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ID
     */
    public long getKsouchiRid() {

        return ksouchiRid;
    }

    /**
     * <p>[概 要] 監視装置履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ID
     */
    public void setKsouchiRid(long newKsouchiRid) {

        ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] 子監視装置履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子監視装置履歴ID
     */
    public long getKoSotiRid() {

        return koSotiRid;
    }

    /**
     * <p>[概 要] 子監視装置履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKoSotiRid 子監視装置履歴ID
     */
    public void setKoSotiRid(long newKoSotiRid) {

        koSotiRid = newKoSotiRid;
    }

    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {

        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {

        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {

        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {

        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 資産管理会社CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnkaiNm() {

        return sisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {

        sisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {

        return sisnjgshNm;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNm 資産管理事業所名称
     */
    public void setSisnjgshNm(String newSisnjgshNm) {

        sisnjgshNm = newSisnjgshNm;
    }

    /**
     * <p>[概 要] 監視装置名称(共有)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(共有)
     */
    public String getSotNm1() {

        return sotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称(共有)
     */
    public void setSotNm1(String newSotNm1) {

        sotNm1 = newSotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotNm2() {

        return sotNm2;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称(個別)
     */
    public void setSotNm2(String newSotNm2) {

        sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 号器を取得します。</p>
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
     * <p>[概 要] 診断情報2を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報2
     */
    public String getSindan2() {

        return sindan2;
    }

    /**
     * <p>[概 要] 診断情報2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindan2 診断情報2
     */
    public void setSindan2(String newSindan2) {

        sindan2 = newSindan2;
    }

    /**
     * <p>[概 要] エラーCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーCD
     */
    public String getErrorCd() {

        return errorCd;
    }

    /**
     * <p>[概 要] エラーCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラーCD
     */
    public void setErrorCd(String newErrorCd) {

        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] メッセージ内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ内容
     */
    public String getMessageNyu() {

        return messageNyu;
    }

    /**
     * <p>[概 要] メッセージ内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageNyu メッセージ内容
     */
    public void setMessageNyu(String newMessageNyu) {

        messageNyu = newMessageNyu;
    }

    /**
     * <p>[概 要] 監視対象ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視対象ビルID
     */
    public String getMonitorBillId() {
        return monitorBillId;
    }

    /**
     * <p>[概 要] 監視対象ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorBillId 監視対象ビルID
     */
    public void setMonitorBillId(String newMonitorBillId) {
        monitorBillId = newMonitorBillId;
    }

    /**
     * <p>[概 要] 監視対象資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視対象資産管理会社CD
     */
    public int getMonitorSisnkaiCd() {
        return monitorSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視対象資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorSisnkaiCd 監視対象資産管理会社CD
     */
    public void setMonitorSisnkaiCd(int newMonitorSisnkaiCd) {
        monitorSisnkaiCd = newMonitorSisnkaiCd;
    }

    /**
     * <p>[概 要] 従属診断情報取得です。</p>
     * <p>[詳 細] 各パラメータをコピーした従属診断情報を生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 従属診断情報
     */
    public SubordntCheckInfo getSubordntCheckInfo() {

        SubordntCheckInfo subordntCheckInfo = new SubordntCheckInfo();
        subordntCheckInfo.setSindanId(sindanId);
        subordntCheckInfo.setTime(time);
        subordntCheckInfo.setSindanSyuMdt(sindanSyuMdt);
        subordntCheckInfo.setKizokuFlg(kizokuFlg);
        subordntCheckInfo.setSotiId(sotiId);
        subordntCheckInfo.setKoSotiId(koSotiId);
        subordntCheckInfo.setSouchiNo(souchiNo);
        subordntCheckInfo.setShindanG(shindanG);
        subordntCheckInfo.setKsouchiRid(ksouchiRid);
        subordntCheckInfo.setKoSotiRid(koSotiRid);
        subordntCheckInfo.setFloorCd(floorCd);
        subordntCheckInfo.setFloorNm(floorNm);
        subordntCheckInfo.setSisnkaiCd(sisnkaiCd);
        subordntCheckInfo.setSisnjgshCd(sisnjgshCd);
        subordntCheckInfo.setSisnkaiNm(sisnkaiNm);
        subordntCheckInfo.setSisnjgshNm(sisnjgshNm);
        subordntCheckInfo.setSotNm1(sotNm1);
        subordntCheckInfo.setSotNm2(sotNm2);
        subordntCheckInfo.setGoki(goki);
        subordntCheckInfo.setSindan2(sindan2);
        return subordntCheckInfo;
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
        sb.append("sindanId = ");
        sb.append(sindanId);
        sb.append(", time = ");
        sb.append(time);
        sb.append(", sindanSyuMdt = ");
        sb.append(sindanSyuMdt);
        sb.append(", kizokuFlg = ");
        sb.append(kizokuFlg);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", koSotiId = ");
        sb.append(koSotiId);
        sb.append(", souchiNo = ");
        sb.append(souchiNo);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        sb.append(", koSotiRid = ");
        sb.append(koSotiRid);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnkaiNm = ");
        sb.append(sisnkaiNm);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        sb.append(", sotNm1 = ");
        sb.append(sotNm1);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sindan2 = ");
        sb.append(sindan2);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", messageNyu = ");
        sb.append(messageNyu);
        sb.append(", monitorBillId = ");
        sb.append(monitorBillId);
        sb.append(", monitorSisnkaiCd = ");
        sb.append(monitorSisnkaiCd);
        return sb.toString();
    }
}

/*
 * $Log: SubordntCheckInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */