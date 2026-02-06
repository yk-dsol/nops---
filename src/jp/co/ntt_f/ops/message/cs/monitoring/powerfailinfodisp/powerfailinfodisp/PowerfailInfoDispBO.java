package jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電情報表示のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 機能名称が「停電」→「受電形態」に変更されています。(v2_2-05)。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/xx/xx 初版。
 *            2007/01/26 v2_2-05 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 * @author 2007/01/26 鄭林琳 v2_2-05 変更
 */
public class PowerfailInfoDispBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailInfoDispBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置名称（共有)です。
     */
    private String monitorEquipNm1;

    /**
     * 監視装置名称（個別)です。
     */
    private String monitorEquipNm2;

    /**
     * ビルＩＤです。
     */
    private String bilId;

    /**
     * ビル名称です。
     */
    private String bilNm;

    /**
     * ビル読み仮名です。
     */
    private String bilKana;

    /**
     * ビルランクＣＤです。
     */
    private int bilRankCd;

    /**
     * ビルランク記号です。
     */
    private String bilRankNm;

    /**
     * 資産管理会社名称（ビル)です。
     */
    private String asstManageNmBill;

    /**
     * 資産管理会社名称（設備)です。
     */
    private String asstManageNmEquip;

    /**
     * 警報発生日時です。
     */
    private Timestamp alarmGenDt;

    /**
     * 警報日時識別です。
     */
    private int alarmDtFlg;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 号器です。
     */
    private String goki;

    //v2_2-05 追加開始
    /**
     * 受電形態名称CD
     */
    private int jyudennKeitaiNmCd;

    /**
     * 受電形態
     */
    private String jyudennKeitai;
    //v2_2-05 追加終了

    /**
     * <p>[概 要] ビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    public String getBilRankNm() {
        return bilRankNm;
    }

    /**
     * <p>[概 要] ビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilRankNm ビルランク記号
     */
    public void setBilRankNm(String newBilRankNm) {
        bilRankNm = newBilRankNm;
    }

    /**
     * <p>[機 能] 資産管理会社名称（ビル)を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル)
     */
    public String getAsstManageNmBill() {
        return asstManageNmBill;
    }

    /**
     * <p>[機 能] 資産管理会社名称（ビル)を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strAsstManageNmBill 資産管理会社名称（ビル)
     */
    public void setAsstManageNmBill(String strAsstManageNmBill) {
        this.asstManageNmBill = strAsstManageNmBill;
    }

    /**
     * <p>[機 能] 資産管理会社名称（設備)を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（設備)
     */
    public String getAsstManageNmEquip() {
        return asstManageNmEquip;
    }

    /**
     * <p>[機 能] 資産管理会社名称（設備)を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strAsstManageNmEquip 資産管理会社名称（設備)
     */
    public void setAsstManageNmEquip(String strAsstManageNmEquip) {
        this.asstManageNmEquip = strAsstManageNmEquip;
    }

    /**
     * <p>[機 能] ビルＩＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBilId() {
        return bilId;
    }

    /**
     * <p>[機 能] ビルＩＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilId ビルＩＤ
     */
    public void setBilId(String newBilId) {
        this.bilId = newBilId;
    }

    /**
     * <p>[機 能] ビル読み仮名を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getBilKana() {
        return bilKana;
    }

    /**
     * <p>[機 能] ビル読み仮名を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strBilKana ビル読み仮名
     */
    public void setBilKana(String strBilKana) {
        this.bilKana = strBilKana;
    }

    /**
     * <p>[機 能] ビル名称を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBilNm() {
        return bilNm;
    }

    /**
     * <p>[機 能] ビル名称を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strBilNm ビル名称
     */
    public void setBilNm(String strBilNm) {
        this.bilNm = strBilNm;
    }

    /**
     * <p>[機 能] ビルランクＣＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public int getBilRankCd() {
        return bilRankCd;
    }

    /**
     * <p>[機 能] ビルランクＣＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param intBilRankCd ビルランクＣＤ
     */
    public void setBilRankCd(int intBilRankCd) {
        this.bilRankCd = intBilRankCd;
    }

    /**
     * <p>[機 能] 監視装置名称（共有)を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有)
     */
    public String getMonitorEquipNm1() {
        return monitorEquipNm1;
    }

    /**
     * <p>[機 能] 監視装置名称（共有)を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strMonitorEquipNm1 監視装置名称（共有)
     */
    public void setMonitorEquipNm1(String strMonitorEquipNm1) {
        this.monitorEquipNm1 = strMonitorEquipNm1;
    }

    /**
     * <p>[機 能] 監視装置名称（個別)を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別)
     */
    public String getMonitorEquipNm2() {
        return monitorEquipNm2;
    }

    /**
     * <p>[機 能] 監視装置名称（個別)を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strMonitorEquipNm2 監視装置名称（個別)
     */
    public void setMonitorEquipNm2(String strMonitorEquipNm2) {
        this.monitorEquipNm2 = strMonitorEquipNm2;
    }

    /**
     * <p>[機 能] 警報発生日時を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public Timestamp getAlarmGenDt() {
        return alarmGenDt;
    }

    /**
     * <p>[機 能] 警報発生日時を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDt 警報発生日時
     */
    public void setAlarmGenDt(Timestamp newAlarmGenDt) {
        this.alarmGenDt = newAlarmGenDt;
    }

    /**
     * <p>[機 能] 警報日時識別を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public int getAlarmDtFlg() {
        return alarmDtFlg;
    }

    /**
     * <p>[機 能] 警報日時識別を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmDtFlg 警報日時識別
     */
    public void setAlarmDtFlg(int newAlarmDtFlg) {
        this.alarmDtFlg = newAlarmDtFlg;
    }

    /**
     * <p>[機 能] 設置フロア名称を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[機 能] 設置フロア名称を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[機 能] 号器を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public String getGoki() {
        return goki;
    }

    /**
     * <p>[機 能] 号器を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(String newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[機 能] 受電形態名称CDを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 追加</p>
     * @return 受電形態名称CD
     */
    public int getJyudennKeitaiNmCd() {
        return jyudennKeitaiNmCd;
    }

    /**
     * <p>[機 能] 受電形態名称CDを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 追加</p>
     * @param newJyudennKeitaiNmCd 受電形態名称CD
     */
    public void setJyudennKeitaiNmCd(int newJyudennKeitaiNmCd) {
        jyudennKeitaiNmCd = newJyudennKeitaiNmCd;
    }

    /**
     * <p>[機 能] 受電形態を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 追加</p>
     * @return 受電形態
     */
    public String getJyudennKeitai() {
        return jyudennKeitai;
    }

    /**
     * <p>[機 能] 受電形態を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 追加</p>
     * @param newJyudennKeitai 受電形態
     */
    public void setJyudennKeitai(String newJyudennKeitai) {
        jyudennKeitai = newJyudennKeitai;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailInfoDispBO() {
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("bilNm = ");
        sb.append(bilNm);
        sb.append(", bilId = ");
        sb.append(bilId);
        sb.append(" ,bilKana = ");
        sb.append(bilKana);
        sb.append(" ,bilRankCd = ");
        sb.append(bilRankCd);
        sb.append(" ,bilRankNm = ");
        sb.append(bilRankNm);
        sb.append(" ,asstManageNmBill = ");
        sb.append(asstManageNmBill);
        sb.append(" ,alarmGenDt = ");
        sb.append(alarmGenDt);
        sb.append(" ,alarmDtFlg = ");
        sb.append(alarmDtFlg);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(" ,monitorEquipNm1 = ");
        sb.append(monitorEquipNm1);
        sb.append(" ,monitorEquipNm2 = ");
        sb.append(monitorEquipNm2);
        sb.append(" ,asstManageNmEquip = ");
        sb.append(asstManageNmEquip);
        sb.append(", goki = ");
        sb.append(goki);
        //v2_2-05 追加開始
        sb.append(", jyudennKeitaiNmCd = ");
        sb.append(jyudennKeitaiNmCd);
        sb.append(", jyudennKeitai = ");
        sb.append(jyudennKeitai);
        //v2_2-05 追加終了
        return sb.toString();
    }
 }

/*
 * $Log: PowerfailInfoDispBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


