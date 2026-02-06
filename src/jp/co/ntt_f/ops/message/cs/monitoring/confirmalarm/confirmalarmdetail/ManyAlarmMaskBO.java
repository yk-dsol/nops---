package jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 多発警報マスク設定要求電文クラスです。</p>
 * <p>[詳 細] 多発警報マスク設定の要求のためのＣＳ電文クラスです。</p>
 * <p>[備 考] 多発警報マスク設定の要求がこのクラスを通じてサーバ側へ渡されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class ManyAlarmMaskBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文IDです。
     */
    public static final String MASK_SET_MESSAGE_ID = "BA02002";

    /**
     * 多発警報設定IDです。
     */
    private long chatteringID = NullValueConstants.LONG_NULL;

    /**
     * 発生警報IDです。
     */
    private long genID = NullValueConstants.LONG_NULL;

    /**
     * 復旧警報IDです。
     */
    private long restID = NullValueConstants.LONG_NULL;

    /**
     * 警報確認詳細のSYSDATE(確認ボタン押下日時)です。
     */
    private String sysDate;

    /**
     * 警報内容CDです。
     */
    private int alarmContentCD = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String alarmContentNM;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm;

    /**
     * 警報種別CDです。
     */
    private int alarmKindCD = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int alarmJudgeCD = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int alarmJudgeDetailCD = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String monitorEquipID;

    /**
     * ビルIDです。
     */
    private String buildID;

    /**
     * 発行者ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyAlarmMaskBO() {
        super();
    }

    /**
     * <p>[概 要] 多発警報設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報設定ID
     */
    public long getChatteringID() {
        return chatteringID;
    }

    /**
     * <p>[概 要] 多発警報設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChatteringID 多発警報設定ID
     */
    public void setChatteringID(long newChatteringID) {
        chatteringID = newChatteringID;
    }

    /**
     * <p>[概 要] 発生警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ID
     */
    public long getGenID() {
        return genID;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenID 発生警報ID
     */
    public void setGenID(long newGenID) {
        genID = newGenID;
    }

    /**
     * <p>[概 要] 復旧警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧警報ID
     */
    public long getRestID() {
        return restID;
    }

    /**
     * <p>[概 要] 復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestID 復旧警報ID
     */
    public void setRestID(long newRestID) {
        restID = newRestID;
    }

    /**
     * <p>[概 要] SYSDATE(「はい」ボタン押下日時)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SYSDATE(「はい」ボタン押下日時)
     */
    public String getSysDate() {
        return sysDate;
    }

    /**
     * <p>[概 要] SYSDATE(「はい」ボタン押下日時)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysDate SYSDATE(「はい」ボタン押下日時)
     */
    public void setSysDate(String newSysDate) {
        sysDate = newSysDate;
    }

    /**
     * <p>[概 要] 警報内容CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getAlarmContentCD() {
        return alarmContentCD;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmContentCD 警報内容CD
     */
    public void setAlarmContentCD(int newAlarmContentCD) {
        alarmContentCD = newAlarmContentCD;
    }

    /**
     * <p>[概 要] 警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getAlarmContentNM() {
        return alarmContentNM;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmContentNM 警報内容名称
     */
    public void setAlarmContentNM(String newAlarmContentNM) {
        alarmContentNM = newAlarmContentNM;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getAlarmKindCD() {
        return alarmKindCD;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmKindCD 警報種別CD
     */
    public void setAlarmKindCD(int newAlarmKindCD) {
        alarmKindCD = newAlarmKindCD;
    }

    /**
     * <p>[概 要] 警報識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getAlarmJudgeCD() {
        return alarmJudgeCD;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmJudgeCD 警報識別CD
     */
    public void setAlarmJudgeCD(int newAlarmJudgeCD) {
        alarmJudgeCD = newAlarmJudgeCD;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public int getAlarmJudgeDetailCD() {
        return alarmJudgeDetailCD;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmJudgeDetailCD 警報識別詳細CD
     */
    public void setAlarmJudgeDetail(int newAlarmJudgeDetailCD) {
        alarmJudgeDetailCD = newAlarmJudgeDetailCD;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getMonitorEquipID() {
        return monitorEquipID;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorEquipID 監視装置ID
     */
    public void setMonitorEquipID(String newMonitorEquipID) {
        monitorEquipID = newMonitorEquipID;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBuildID() {
        return buildID;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBuildID ビルID
     */
    public void setBuildID(String newBuildID) {
        buildID = newBuildID;
    }

    /**
     * <p>[概 要] 発行者ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] 発行者ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd 発行者ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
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
        sb.append(", chatteringID = ");
        sb.append(chatteringID);
        sb.append(", genID = ");
        sb.append(genID);
        sb.append(", restID = ");
        sb.append(restID);
        sb.append(", sysDate = ");
        sb.append(sysDate);
        sb.append(", alarmContentCD = ");
        sb.append(alarmContentCD);
        sb.append(", alarmContentNM = ");
        sb.append(alarmContentNM);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", alarmKindCD = ");
        sb.append(alarmKindCD);
        sb.append(", alarmJudgeCD = ");
        sb.append(alarmJudgeCD);
        sb.append(", alarmJudgeDetailCD = ");
        sb.append(alarmJudgeDetailCD);
        sb.append(", monitorEquipID = ");
        sb.append(monitorEquipID);
        sb.append(", buildID = ");
        sb.append(buildID);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);

        return sb.toString();
    }
}

/*
 * $Log: ManyAlarmMaskBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */