package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

/**
 * <p>[概 要] 警報・端子種別設定情報の共通化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class CommonAlarmTermKindInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonAlarmTermKindInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static CommonAlarmTermKindInfo thisInstance = new CommonAlarmTermKindInfo();

    /**
     * SMJ設定有無です。
     */
    private boolean smjFlg = true;

    /**
     * MJ設定有無です。
     */
    private boolean mjFlg = true;

    /**
     * 通信異常設定有無です。
     */
    private boolean commTroubleFlg = true;

    /**
     * 停電設定有無です。
     */
    private boolean powerFailureFlg = true;

    /**
     * MN設定有無です。
     */
    private boolean mnFlg = true;

    /**
     * ST設定有無です。
     */
    private boolean stFlg = true;

    /**
     * DT設定有無です。
     */
    private boolean dtFlg = true;

    /**
     * DI設定有無です。
     */
    private boolean diFlg = true;

    /**
     * US設定有無です。
     */
    private boolean usFlg = true;

    /**
     * RE試験中設定有無です。
     */
    private boolean reTestingFlg = true;

    /**
     * 蓄電池放電設定有無です。
     */
    private boolean batteryDischargeFlg = true;

    /**
     * 蓄電池充電設定有無です。
     */
    private boolean batteryChargeFlg = true;

    /**
     * エンジン運転設定有無です。
     */
    private boolean engineOperationFlg = true;

    /**
     * エンジン故障設定有無です。
     */
    private boolean engineTroubleFlg = true;

    /**
     * 劣化判定試験設定有無です。
     */
    private boolean lostJudgeTestFlg = true;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CommonAlarmTermKindInfo() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static CommonAlarmTermKindInfo getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] SMJ設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SMJ設定有無
     */
    public boolean isSmjFlg() {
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
    public boolean isMjFlg() {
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
    public boolean isCommTroubleFlg() {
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
    public boolean isPowerFailureFlg() {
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
    public boolean isMnFlg() {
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
    public boolean isStFlg() {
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
    public boolean isDtFlg() {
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
    public boolean isDiFlg() {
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
    public boolean isUsFlg() {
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
    public boolean isReTestingFlg() {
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
     * <p>[概 要] 蓄電池充電設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池充電設定有無
     */
    public boolean isBatteryChargeFlg() {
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
     * <p>[概 要] 蓄電池放電設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池放電設定有無
     */
    public boolean isBatteryDischargeFlg() {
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
     * <p>[概 要] エンジン運転設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン運転設定有無
     */
    public boolean isEngineOperationFlg() {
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
    public boolean isEngineTroubleFlg() {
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
    public boolean isLostJudgeTestFlg() {
        return lostJudgeTestFlg;
    }

    /**
     * <p>[概 要] 劣化判定試験設定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLostJudgeTestFlg 劣化判定試験設定有無
     */
    public void setLostJudgeTestFlg(boolean newLostJudgeTestFlg) {
        lostJudgeTestFlg = newLostJudgeTestFlg;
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
 * $Log: CommonAlarmTermKindInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */