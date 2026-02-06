package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.accominfodetail.accominfodetail;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 収容情報詳細検索条件格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ReceptInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReceptInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * センタ接続装置(En)を表す値です。
     */
    public static final int ID_CENT = 0;

    /**
     * 情報転送装置(En)を表す値です。
     */
    public static final int ID_XFER = 1;

    /**
     * 情報転送装置ユニット(En)を表す値です。
     */
    public static final int ID_XFERUNIT = 2;

    /**
     * 監視装置(En)を表す値です。
     */
    public static final int ID_MONITOR = 3;

    /**
     * 簡易ＲＥ(En)を表す値です。
     */
    public static final int ID_KANNIRE = 4;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 装置IDです。
     */
    private String sotiId;

    /**
     * 警報IDです。
     */
    private int alarmId;

    /**
     * センタ接続装置IDです。
     */
    private String centerConEquipId;

    /**
     * 情報転送装置ＩＤです。
     */
    private String infoTransEquipId;

    /**
     * 情報転送装置ユニットＩＤです。
     */
    private String infoTransEquipUnitId;

    /**
     * 装置識別IDです。
     */
    private int sotiDistingId;

    /**
     * En識別IDです。
     */
    private int enDistingId;

    /**
     * 配下Ｂ系装置情報付加判定用フラグです。
     */
    private boolean enDistingIdBkup = false;

    /**
     * ビルＩＤです。
     */
    private String bilId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReceptInfoBO() {
    }

    /**
     * <p>[機 能] ユーザIDを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[機 能] ユーザIDを返します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] 装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[機 能] 警報IDを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmId 警報ID
     */
    public void setAlarmId(int newAlarmId) {
        alarmId = newAlarmId;
    }

    /**
     * <p>[機 能] 警報IDを返します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public int getAlarmId() {
        return alarmId;
    }

    /**
     * <p>[機 能] センタ接続装置IDを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterConEquipId センタ接続装置ID
     */
    public void setCenterConEquipId(String newCenterConEquipId) {
        centerConEquipId = newCenterConEquipId;
    }

    /**
     * <p>[機 能] センタ接続装置IDを返します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterConEquipId() {
        return centerConEquipId;
    }

    /**
     * <p>[機 能] 情報転送装置IDを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipId 情報転送装置ID
     */
    public void setInfoTransEquipId(String newInfoTransEquipId) {
        infoTransEquipId = newInfoTransEquipId;
    }

    /**
     * <p>[機 能] 情報転送装置IDを返します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getInfoTransEquipId() {
        return infoTransEquipId;
    }

    /**
     * <p>[機 能] 情報転送装置ユニットIDを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipUnitId 情報転送装置ユニットID
     */
    public void setInfoTransEquipUnitId(String newInfoTransEquipUnitId) {
        infoTransEquipUnitId = newInfoTransEquipUnitId;
    }

    /**
     * <p>[機 能] 情報転送装置ユニットIDを返します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ユニットID
     */
    public String getInfoTransEquipUnitId() {
        return infoTransEquipUnitId;
    }

    /**
     * <p>[機 能] 装置識別IDを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiDistingId 装置識別ID
     */
    public void setSotiDistingId(int newSotiDistingId) {
        sotiDistingId = newSotiDistingId;
    }

    /**
     * <p>[機 能] 装置識別IDを返します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置識別ID
     */
    public int getSotiDistingId() {
        return sotiDistingId;
    }

    /**
     * <p>[機 能] En識別IDを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnDistingId En識別ID
     */
    public void setEnDistingId(int newEnDistingId) {
        enDistingId = newEnDistingId;
    }

    /**
     * <p>[機 能] En識別IDを返します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return En識別ID
     */
    public int getEnDistingId() {
        return enDistingId;
    }

    /**
     * <p>[機 能] 配下Ｂ系装置情報付加判定用ＩＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnDistingIdBkup 配下Ｂ系装置情報付加判定用ＩＤ
     */
    public void setEnDistingIdBkup(boolean newEnDistingIdBkup) {
        enDistingIdBkup = newEnDistingIdBkup;
    }

    /**
     * <p>[機 能] 配下Ｂ系装置情報付加判定用ＩＤを返します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配下Ｂ系装置情報付加判定用ＩＤ
     */
    public boolean getEnDistingIdBkup() {
        return enDistingIdBkup;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        bilId = newBillId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return bilId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("userId = ");
        sb.append(userId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", alarmId = ");
        sb.append(alarmId);
        sb.append(", centerConEquipId = ");
        sb.append(centerConEquipId);
        sb.append(", infoTransEquipId = ");
        sb.append(infoTransEquipId);
        sb.append(", infoTransEquipUnitId = ");
        sb.append(infoTransEquipUnitId);
        sb.append(", sotiDistingId = ");
        sb.append(sotiDistingId);
        sb.append(", enDistingId = ");
        sb.append(enDistingId);
        sb.append(", enDistingIdBkup = ");
        sb.append(enDistingIdBkup);
        sb.append(", bilId = ");
        sb.append(bilId);

        return sb.toString();
    }
 }


/*
 * $Log: ReceptInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


