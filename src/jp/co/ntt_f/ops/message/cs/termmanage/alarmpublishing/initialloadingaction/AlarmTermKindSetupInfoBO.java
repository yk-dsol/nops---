package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 警報・端子種別設定情報電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractCsMessage
 */
public final class AlarmTermKindSetupInfoBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmTermKindSetupInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報・端子種別設定情報電文の電文IDです。
     */
    public static final String MESSAGE_ID = "AB0036";

    /**
     * SMJ設定有無です。
     */
    private boolean smjFlg = false;

    /**
     * MJ設定有無です。
     */
    private boolean mjFlg = false;

    /**
     * 通信異常設定有無です。
     */
    private boolean commTroubleFlg = false;

    /**
     * 停電設定有無です。
     */
    private boolean powerFailureFlg = false;

    /**
     * MN設定有無です。
     */
    private boolean mnFlg = false;

    /**
     * ST設定有無です。
     */
    private boolean stFlg = false;

    /**
     * DT設定有無です。
     */
    private boolean dtFlg = false;

    /**
     * DI設定有無です。
     */
    private boolean diFlg = false;

    /**
     * US設定有無です。
     */
    private boolean usFlg = false;

    /**
     * RE試験中設定有無です。
     */
    private boolean reTestingFlg = false;

    /**
     * 蓄電池放電設定有無です。
     */
    private boolean batteryDischargeFlg = false;

    /**
     * 蓄電池充電設定有無です。
     */
    private boolean batteryChargeFlg = false;

    /**
     * エンジン運転設定有無です。
     */
    private boolean engineOperationFlg = false;

    /**
     * エンジン故障設定有無です。
     */
    private boolean engineTroubleFlg = false;

    /**
     * 劣化判定試験設定有無です。
     */
    private boolean rekkaTestFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmTermKindSetupInfoBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] SMJ設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SMJ設定有無
     */
    public boolean getSmjFlg() {
        return smjFlg;
    }

    /**
     * <p>[概 要] SMJ設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjFlg SMJ設定有無
     */
    public void setSmjFlg(boolean newSmjFlg) {
        smjFlg = newSmjFlg;
    }

    /**
     * <p>[概 要] MJ設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MJ設定有無
     */
    public boolean getMjFlg() {
        return mjFlg;
    }

    /**
     * <p>[概 要] MJ設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjFlg MJ設定有無
     */
    public void setMjFlg(boolean newMjFlg) {
        mjFlg = newMjFlg;
    }

    /**
     * <p>[概 要] 通信異常設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常設定有無
     */
    public boolean getCommTroubleFlg() {
        return commTroubleFlg;
    }

    /**
     * <p>[概 要] 通信異常設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTroubleFlg 通信異常設定有無
     */
    public void setCommTroubleFlg(boolean newCommTroubleFlg) {
        commTroubleFlg = newCommTroubleFlg;
    }

    /**
     * <p>[概 要] 停電設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電設定有無
     */
    public boolean getPowerFailureFlg() {
        return powerFailureFlg;
    }

    /**
     * <p>[概 要] 停電設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailureFlg 停電設定有無
     */
    public void setPowerFailureFlg(boolean newPowerFailureFlg) {
        powerFailureFlg = newPowerFailureFlg;
    }

    /**
     * <p>[概 要] MN設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MN設定有無
     */
    public boolean getMnFlg() {
        return mnFlg;
    }

    /**
     * <p>[概 要] MN設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnFlg MN設定有無
     */
    public void setMnFlg(boolean newMnFlg) {
        mnFlg = newMnFlg;
    }

    /**
     * <p>[概 要] ST設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ST設定有無
     */
    public boolean getStFlg() {
        return stFlg;
    }

    /**
     * <p>[概 要] ST設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStFlg ST設定有無
     */
    public void setStFlg(boolean newStFlg) {
        stFlg = newStFlg;
    }

    /**
     * <p>[概 要] DT設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DT設定有無
     */
    public boolean getDtFlg() {
        return dtFlg;
    }

    /**
     * <p>[概 要] DT設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDtFlg DT設定有無
     */
    public void setDtFlg(boolean newDtFlg) {
        dtFlg = newDtFlg;
    }

    /**
     * <p>[概 要] DI設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DI設定有無
     */
    public boolean getDiFlg() {
        return diFlg;
    }

    /**
     * <p>[概 要] DI設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDiFlg DI設定有無
     */
    public void setDiFlg(boolean newDiFlg) {
        diFlg = newDiFlg;
    }

    /**
     * <p>[概 要] US設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return US設定有無
     */
    public boolean getUsFlg() {
        return usFlg;
    }

    /**
     * <p>[概 要] US設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUsFlg US設定有無
     */
    public void setUsFlg(boolean newUsFlg) {
        usFlg = newUsFlg;
    }

    /**
     * <p>[概 要] RE試験中設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE試験中設定有無
     */
    public boolean getReTestingFlg() {
        return reTestingFlg;
    }

    /**
     * <p>[概 要] RE試験中設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReTestingFlg RE試験中設定有無
     */
    public void setReTestingFlg(boolean newReTestingFlg) {
        reTestingFlg = newReTestingFlg;
    }

    /**
     * <p>[概 要] 蓄電池放電設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池放電設定有無
     */
    public boolean getBatteryDischargeFlg() {
        return batteryDischargeFlg;
    }

    /**
     * <p>[概 要] 蓄電池放電設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBatteryDischargeFlg 蓄電池放電設定有無
     */
    public void setBatteryDischargeFlg(boolean newBatteryDischargeFlg) {
        batteryDischargeFlg = newBatteryDischargeFlg;
    }

    /**
     * <p>[概 要] 蓄電池充電設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池充電設定有無
     */
    public boolean getBatteryChargeFlg() {
        return batteryChargeFlg;
    }

    /**
     * <p>[概 要] 蓄電池充電設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBatteryChargeFlg 蓄電池充電設定有無
     */
    public void setBatteryChargeFlg(boolean newBatteryChargeFlg) {
        batteryChargeFlg = newBatteryChargeFlg;
    }

    /**
     * <p>[概 要] エンジン運転設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン運転設定有無
     */
    public boolean getEngineOperationFlg() {
        return engineOperationFlg;
    }

    /**
     * <p>[概 要] エンジン運転設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineOperationFlg エンジン運転設定有無
     */
    public void setEngineOperationFlg(boolean newEngineOperationFlg) {
        engineOperationFlg = newEngineOperationFlg;
    }

    /**
     * <p>[概 要] エンジン故障設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン故障設定有無
     */
    public boolean getEngineTroubleFlg() {
        return engineTroubleFlg;
    }

    /**
     * <p>[概 要] エンジン故障設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineTroubleFlg エンジン故障設定有無
     */
    public void setEngineTroubleFlg(boolean newEngineTroubleFlg) {
        engineTroubleFlg = newEngineTroubleFlg;
    }

    /**
     * <p>[概 要] 劣化判定試験設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 劣化判定試験設定有無
     */
    public boolean getRekkaTestFlg() {
        return rekkaTestFlg;
    }

    /**
     * <p>[概 要] 劣化判定試験設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRekkaTestFlg 劣化判定試験設定有無
     */
    public void setRekkaTestFlg(boolean newRekkaTestFlg) {
        rekkaTestFlg = newRekkaTestFlg;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", smjFlg = ");
        sb.append(smjFlg);
        sb.append(", mjFlg = ");
        sb.append(mjFlg);
        sb.append(", commTroubleFlg = ");
        sb.append(commTroubleFlg);
        sb.append(", powerFailureFlg = ");
        sb.append(powerFailureFlg);
        sb.append(", mnFlg = ");
        sb.append(mnFlg);
        sb.append(", stFlg = ");
        sb.append(stFlg);
        sb.append(", dtFlg = ");
        sb.append(dtFlg);
        sb.append(", diFlg = ");
        sb.append(diFlg);
        sb.append(", usFlg = ");
        sb.append(usFlg);
        sb.append(", reTestingFlg = ");
        sb.append(reTestingFlg);
        sb.append(", batteryDischargeFlg = ");
        sb.append(batteryDischargeFlg);
        sb.append(", batteryChargeFlg = ");
        sb.append(batteryChargeFlg);
        sb.append(", engineOperationFlg = ");
        sb.append(engineOperationFlg);
        sb.append(", engineTroubleFlg = ");
        sb.append(engineTroubleFlg);
        sb.append(", rekkaTestFlg = ");
        sb.append(rekkaTestFlg);

        return sb.toString();

    }
}

/*
 * $Log: AlarmTermKindSetupInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */