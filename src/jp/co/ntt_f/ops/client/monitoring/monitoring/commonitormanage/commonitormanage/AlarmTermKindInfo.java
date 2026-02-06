package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

/**
 * <p>[概 要] 警報・端子種別設定情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class AlarmTermKindInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmTermKindInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
    private boolean lostJudgeTestFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmTermKindInfo() {
    }

    /**
     * <p>[概 要] SMJ設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SMJ設定有無の判定結果
     */
    public boolean isSmjFlg() {
        return this.smjFlg;
    }

    /**
     * <p>[概 要] SMJ設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjFlg SMJ設定有無
     */
    public void setSmjFlg(boolean newSmjFlg) {
        this.smjFlg = newSmjFlg;
    }

    /**
     * <p>[概 要] MJ設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MJ設定有無の判定結果
     */
    public boolean isMjFlg() {
        return this.mjFlg;
    }

    /**
     * <p>[概 要] MJ設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjFlg MJ設定有無
     */
    public void setMjFlg(boolean newMjFlg) {
        this.mjFlg = newMjFlg;
    }

    /**
     * <p>[概 要] 通信異常設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常設定有無の判定結果
     */
    public boolean isCommTroubleFlg() {
        return this.commTroubleFlg;
    }

    /**
     * <p>[概 要] 通信異常設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTroubleFlg 通信異常設定有無
     */
    public void setCommTroubleFlg(boolean newCommTroubleFlg) {
        this.commTroubleFlg = newCommTroubleFlg;
    }

    /**
     * <p>[概 要] 停電設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電設定有無の判定結果
     */
    public boolean isPowerFailureFlg() {
        return this.powerFailureFlg;
    }

    /**
     * <p>[概 要] 停電設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailureFlg 停電設定有無
     */
    public void setPowerFailureFlg(boolean newPowerFailureFlg) {
        this.powerFailureFlg = newPowerFailureFlg;
    }

    /**
     * <p>[概 要] MN設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MN設定有無の判定結果
     */
    public boolean isMnFlg() {
        return this.mnFlg;
    }

    /**
     * <p>[概 要] MN設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnFlg MN設定有無
     */
    public void setMnFlg(boolean newMnFlg) {
        this.mnFlg = newMnFlg;
    }

    /**
     * <p>[概 要] ST設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ST設定有無の判定結果
     */
    public boolean isStFlg() {
        return this.stFlg;
    }

    /**
     * <p>[概 要] ST設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStFlg ST設定有無
     */
    public void setStFlg(boolean newStFlg) {
        this.stFlg = newStFlg;
    }

    /**
     * <p>[概 要] DT設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DT設定有無の判定結果
     */
    public boolean isDtFlg() {
        return this.dtFlg;
    }

    /**
     * <p>[概 要] DT設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDtFlg DT設定有無
     */
    public void setDtFlg(boolean newDtFlg) {
        this.dtFlg = newDtFlg;
    }

    /**
     * <p>[概 要] DI設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DI設定有無の判定結果
     */
    public boolean isDiFlg() {
        return this.diFlg;
    }

    /**
     * <p>[概 要] DI設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDiFlg DI設定有無
     */
    public void setDiFlg(boolean newDiFlg) {
        this.diFlg = newDiFlg;
    }

    /**
     * <p>[概 要] US設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return US設定有無の判定結果
     */
    public boolean isUsFlg() {
        return this.usFlg;
    }

    /**
     * <p>[概 要] US設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUsFlg US設定有無
     */
    public void setUsFlg(boolean newUsFlg) {
        this.usFlg = newUsFlg;
    }

    /**
     * <p>[概 要] RE試験中設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE試験中設定有無の判定結果
     */
    public boolean isReTestingFlg() {
        return this.reTestingFlg;
    }

    /**
     * <p>[概 要] RE試験中設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReTestingFlg RE試験中設定有無
     */
    public void setReTestingFlg(boolean newReTestingFlg) {
        this.reTestingFlg = newReTestingFlg;
    }

    /**
     * <p>[概 要] 蓄電池放電設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池放電設定有無の判定結果
     */
    public boolean isBatteryDischargeFlg() {
        return this.batteryDischargeFlg;
    }

    /**
     * <p>[概 要] 蓄電池放電設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBatteryDischargeFlg 蓄電池放電設定有無
     */
    public void setBatteryDischargeFlg(boolean newBatteryDischargeFlg) {
        this.batteryDischargeFlg = newBatteryDischargeFlg;
    }

    /**
     * <p>[概 要] 蓄電池充電設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池充電設定有無の判定結果
     */
    public boolean isBatteryChargeFlg() {
        return this.batteryChargeFlg;
    }

    /**
     * <p>[概 要] 蓄電池充電設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBatteryChargeFlg 蓄電池充電設定有無
     */
    public void setBatteryChargeFlg(boolean newBatteryChargeFlg) {
        this.batteryChargeFlg = newBatteryChargeFlg;
    }

    /**
     * <p>[概 要] エンジン運転設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン運転設定有無の判定結果
     */
    public boolean isEngineOperationFlg() {
        return this.engineOperationFlg;
    }

    /**
     * <p>[概 要] エンジン運転設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineOperationFlg エンジン運転設定有無
     */
    public void setEngineOperationFlg(boolean newEngineOperationFlg) {
        this.engineOperationFlg = newEngineOperationFlg;
    }

    /**
     * <p>[概 要] エンジン故障設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン故障設定有無の判定結果
     */
    public boolean isEngineTroubleFlg() {
        return this.engineTroubleFlg;
    }

    /**
     * <p>[概 要] エンジン故障設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineTroubleFlg エンジン故障設定有無
     */
    public void setEngineTroubleFlg(boolean newEngineTroubleFlg) {
        this.engineTroubleFlg = newEngineTroubleFlg;
    }

    /**
     * <p>[概 要] 劣化判定試験設定有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 劣化判定試験設定有無の判定結果
     */
    public boolean isLostJudgeTestFlg() {
        return this.lostJudgeTestFlg;
    }

    /**
     * <p>[概 要] 劣化判定試験設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLostJudgeTestFlg 劣化判定試験設定有無
     */
    public void setLostJudgeTestFlg(boolean newLostJudgeTestFlg) {
        this.lostJudgeTestFlg = newLostJudgeTestFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // SMJ設定有無
        sb.append("smjFlg = ");
        sb.append(smjFlg);
        // MJ設定有無
        sb.append(", mjFlg = ");
        sb.append(mjFlg);
        // 通信異常設定有無
        sb.append(", commTroubleFlg = ");
        sb.append(commTroubleFlg);
        // 停電設定有無
        sb.append(", powerFailureFlg = ");
        sb.append(powerFailureFlg);
        // MN設定有無
        sb.append(", mnFlg = ");
        sb.append(mnFlg);
        // ST設定有無
        sb.append(", stFlg = ");
        sb.append(stFlg);
        // DT設定有無
        sb.append(", dtFlg = ");
        sb.append(dtFlg);
        // DI設定有無
        sb.append(", diFlg = ");
        sb.append(diFlg);
        // US設定有無
        sb.append(", usFlg = ");
        sb.append(usFlg);
        // RE試験中設定有無
        sb.append(", reTestingFlg = ");
        sb.append(reTestingFlg);
        // 蓄電池放電設定有無
        sb.append(", batteryDischargeFlg = ");
        sb.append(batteryDischargeFlg);
        // 蓄電池充電設定有無
        sb.append(", batteryChargeFlg = ");
        sb.append(batteryChargeFlg);
        // エンジン運転設定有無
        sb.append(", engineOperationFlg = ");
        sb.append(engineOperationFlg);
        // エンジン故障設定有無
        sb.append(", engineTroubleFlg = ");
        sb.append(engineTroubleFlg);
        // 劣化判定試験設定有無
        sb.append(", lostJudgeTestFlg = ");
        sb.append(lostJudgeTestFlg);

        return sb.toString();
    }
}

/*
 * $Log: AlarmTermKindInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */