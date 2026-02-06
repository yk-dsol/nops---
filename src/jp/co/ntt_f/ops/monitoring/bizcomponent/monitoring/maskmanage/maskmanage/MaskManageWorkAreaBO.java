package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マスク管理機能ワークエリアを表現します。</p>
 * <p>[詳 細] マスク管理機能内で使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class MaskManageWorkAreaBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaskManageWorkAreaBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このワークエリアをコンテキストにマッピングする際のキーです。
     */
    public static final String MESSAGE_KEY = "MASK_MANAGE_WORK_AREA_KEY";

    /**
     * 電力共有ビル情報ワークエリアです。
     */
    private ComElecBilInfoWorkAreaBO comElecBilInfo = new ComElecBilInfoWorkAreaBO();

    /**
     * エンジン共有ビル情報ワークエリアです。
     */
    private ComEngBilInfoWorkAreaBO comEngBilInfo = new ComEngBilInfoWorkAreaBO();

    /**
     * 下位方向装置共有ワークエリアです。
     */
    private LowerComEquipInfoWorkAreaBO lowerEquipInfo = new LowerComEquipInfoWorkAreaBO();

    /**
     * マスク状態ワークエリアです。
     */
    private MaskStatWorkAreaBO maskStat = new MaskStatWorkAreaBO();

    /**
     * タイマ設定値ワークエリアです。
     */
    private TimerValWorkAreaBO timerVal = new TimerValWorkAreaBO();

    /**
     * フラグ状態変更通知情報ワークエリアです。
     */
    private FlagStatChgInfoWorkAreaBO flagChgInfo = new FlagStatChgInfoWorkAreaBO();

    /**
     * 複合フラグ判定情報ワークエリアです。
     */
    private MultiFlagJudgeInfoWorkAreaBO multiFlagInfo = new MultiFlagJudgeInfoWorkAreaBO();

    /**
     * システム確認警報情報ワークエリアです。
     */
    private ConfirmAlarmWorkAreaBO confirmAlarm = new ConfirmAlarmWorkAreaBO();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MaskManageWorkAreaBO() {
    }


    /**
     * <p>[概 要] 電力共有ビル情報ワークエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力共有ビル情報ワークエリア
     */
    public ComElecBilInfoWorkAreaBO getComElecBilInfo() {
        return comElecBilInfo;
    }

    /**
     * <p>[概 要] 電力共有ビル情報ワークエリアを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComElecBilInfo 電力共有ビル情報ワークエリア
     */
    public void setComElecBilInfo(
            ComElecBilInfoWorkAreaBO newComElecBilInfo) {
        comElecBilInfo = newComElecBilInfo;
    }

    /**
     * <p>[概 要] エンジン共有ビル情報ワークエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン共有ビル情報ワークエリア
     */
    public ComEngBilInfoWorkAreaBO getComEngBilInfo() {
        return comEngBilInfo;
    }

    /**
     * <p>[概 要] エンジン共有ビル情報ワークエリアを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComEngBilInfo エンジン共有ビル情報ワークエリア
     */
    public void setComEngBilInfo(ComEngBilInfoWorkAreaBO newComEngBilInfo) {
        comEngBilInfo = newComEngBilInfo;
    }

    /**
     * <p>[概 要] 下位方向装置共有ワークエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下位方向装置共有ワークエリア
     */
    public LowerComEquipInfoWorkAreaBO getLowerSotiInfo() {
        return lowerEquipInfo;
    }

    /**
     * <p>[概 要] 下位方向装置共有ワークエリアを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLowerEquipInfo 下位方向装置共有ワークエリア
     */
    public void setLowerSotiInfo(LowerComEquipInfoWorkAreaBO newLowerEquipInfo) {
        lowerEquipInfo = newLowerEquipInfo;
    }

    /**
     * <p>[概 要] マスク状態ワークエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マスク状態ワークエリア
     */
    public MaskStatWorkAreaBO getMskPos() {
        return maskStat;
    }

    /**
     * <p>[概 要] マスク状態ワークエリアを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaskStat マスク状態ワークエリア
     */
    public void setMskPos(MaskStatWorkAreaBO newMaskStat) {
        maskStat = newMaskStat;
    }

    /**
     * <p>[概 要] タイマ設定値ワークエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマ設定値ワークエリア
     */
    public TimerValWorkAreaBO getTimerVal() {
        return timerVal;
    }

    /**
     * <p>[概 要] タイマ設定値ワークエリアを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimerVal タイマ設定値ワークエリア
     */
    public void setTimerVal(TimerValWorkAreaBO newTimerVal) {
        timerVal = newTimerVal;
    }

    /**
     * <p>[概 要] フラグ状態変更通知情報ワークエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フラグ状態変更通知情報ワークエリア
     */
    public FlagStatChgInfoWorkAreaBO getFlgPosChgNoticeInfo() {
        return flagChgInfo;
    }

    /**
     * <p>[概 要] フラグ状態変更通知情報ワークエリアを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlagChgInfo フラグ状態変更通知情報ワークエリア
     */
    public void setFlgPosChgNoticeInfo(
            FlagStatChgInfoWorkAreaBO newFlagChgInfo) {
        flagChgInfo = newFlagChgInfo;
    }

    /**
     * <p>[概 要] 複合フラグ判定情報ワークエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 複合フラグ判定情報ワークエリア
     */
    public MultiFlagJudgeInfoWorkAreaBO getMultiFlgJudgeInfo() {
        return multiFlagInfo;
    }

    /**
     * <p>[概 要] 複合フラグ判定情報ワークエリアを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMultiFlagInfo 複合フラグ判定情報ワークエリア
     */
    public void setMultiFlgJudgeInfo(
            MultiFlagJudgeInfoWorkAreaBO newMultiFlagInfo) {
        multiFlagInfo = newMultiFlagInfo;
    }

    /**
     * <p>[概 要] システム確認警報情報ワークエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム確認警報情報ワークエリア
     */
    public ConfirmAlarmWorkAreaBO getConfirmAlarm() {
        return confirmAlarm;
    }

    /**
     * <p>[概 要] システム確認警報情報ワークエリアを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComfirmAlarm システム確認警報情報ワークエリア
     */
    public void setConfirmAlarm(ConfirmAlarmWorkAreaBO newComfirmAlarm) {
        confirmAlarm = newComfirmAlarm;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("MaskManageWorkAreaBO = {");
        sb.append(comElecBilInfo);
        sb.append(",");
        sb.append(comEngBilInfo);
        sb.append(",");
        sb.append(lowerEquipInfo);
        sb.append(",");
        sb.append(maskStat);
        sb.append(",");
        sb.append(timerVal);
        sb.append(",");
        sb.append(flagChgInfo);
        sb.append(",");
        sb.append(multiFlagInfo);
        sb.append(",");
        sb.append(confirmAlarm);
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: MaskManageWorkAreaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
