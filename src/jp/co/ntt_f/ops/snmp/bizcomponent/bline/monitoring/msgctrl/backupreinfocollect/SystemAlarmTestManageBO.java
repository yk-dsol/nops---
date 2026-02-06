package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] システム警報試験管理のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class SystemAlarmTestManageBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestManageBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 簡易REIDです。
     */
    private String kannireId;

    /**
     * 取得日時です。
     */
    private Timestamp getdate;

    /**
     * システム警報試験管理IDです。
     */
    private long sytskId;

    /**
     * 試験結果(M系)CDです。
     */
    private int sikenkmCd;

    /**
     * 試験結果(B系)CDです。
     */
    private int sikenkbCd;

    /**
     * 試験終了(タイムアウト)日時です。
     */
    private Timestamp sikenEndDt;

    /**
     * 状態種別フラグです。
     */
    private int jyotaiSbtFlg;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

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
     * <p>[概 要] 取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得日時
     */
    public Timestamp getGetdate() {
        return getdate;
    }

    /**
     * <p>[概 要] 取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGetdate 取得日時
     */
    public void setGetdate(Timestamp newGetdate) {
        getdate = newGetdate;
    }

    /**
     * <p>[概 要] システム警報試験管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験管理ID
     */
    public long getSytskId() {
        return sytskId;
    }

    /**
     * <p>[概 要] システム警報試験管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSytskId システム警報試験管理ID
     */
    public void setSytskId(long newSytskId) {
        sytskId = newSytskId;
    }

    /**
     * <p>[概 要] 試験結果(M系)CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果(M系)CD
     */
    public int getSikenkmCd() {
        return sikenkmCd;
    }

    /**
     * <p>[概 要] 試験結果(M系)CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkmCd 試験結果(M系)CD
     */
    public void setSikenkmCd(int newSikenkmCd) {
        sikenkmCd = newSikenkmCd;
    }

    /**
     * <p>[概 要] 試験結果(B系)CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果(B系)CD
     */
    public int getSikenkbCd() {
        return sikenkbCd;
    }

    /**
     * <p>[概 要] 試験結果(B系)CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkbCd 試験結果(B系)CD
     */
    public void setSikenkbCd(int newSikenkbCd) {
        sikenkbCd = newSikenkbCd;
    }

    /**
     * <p>[概 要] 試験終了(タイムアウト)日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験終了(タイムアウト)日時
     */
    public Timestamp getSikenEndDt() {
        return sikenEndDt;
    }

    /**
     * <p>[概 要] 試験終了(タイムアウト)日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenEndDt 試験終了(タイムアウト)日時
     */
    public void setSikenEndDt(Timestamp newSikenEndDt) {
        sikenEndDt = newSikenEndDt;
    }

    /**
     * <p>[概 要] 状態種別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態種別フラグ
     */
    public int getJyotaiSbtFlg() {
        return jyotaiSbtFlg;
    }

    /**
     * <p>[概 要] 状態種別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaiSbtFlg 状態種別フラグ
     */
    public void setJyotaiSbtFlg(int newJyotaiSbtFlg) {
        jyotaiSbtFlg = newJyotaiSbtFlg;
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
        sb.append("SystemAlarmTestManageBO = [");
        sb.append("kannireId = ");
        sb.append(kannireId);
        sb.append(", getdate = ");
        sb.append(getdate);
        sb.append(", sytskId = ");
        sb.append(sytskId);
        sb.append(", sikenkmCd = ");
        sb.append(sikenkmCd);
        sb.append(", sikenkbCd = ");
        sb.append(sikenkbCd);
        sb.append(", sikenEndDt = ");
        sb.append(sikenEndDt);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: SystemAlarmTestManageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
