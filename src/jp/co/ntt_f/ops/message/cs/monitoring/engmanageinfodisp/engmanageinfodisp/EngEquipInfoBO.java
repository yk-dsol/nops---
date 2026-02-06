package jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp;

// CWK2-0279 PT2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＥＮＧ管理情報結果電文のためのクラスです。</p>
 * <p>[詳 細] ＥＮＧ管理情報の結果のメインとなる検索をアシストするクラスです。
 *            ＥＮＧ管理情報の結果がこのクラスを通じてクライアント側へ返されます。</p>
 * <p>[備 考] ＣＳ送信、受信クラスから呼び出されます。
 *            ＢＣ、ＤＡＯクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/13 CWK2-0279 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/07/13 原口 雅則 CWK2-0279 PT2 バグ修正
 */
public class EngEquipInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngEquipInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 装置状態です。
     */
    private int iEquipStat;

    /**
     * 運転可能日時です。
     */
    private String dtOpeEnableDate = null;

    /**
     * 運転可能初期時間です。
     */
    private int iOpeEnableInitTime;

    /**
     * ENG運転状態です。
     */
    private String equipStat;

    /**
     * ENG運転開始時間です。
     */
    private String opeEnableDate;

    /**
     * ENG運転可能残時間です。
     */
    private String opeEnableInitTime;

    /**
     * 監視装置名称（共有）です。
     */
    private String kanniReCnm;

    /**
     * 監視装置名称（個別）です。
     */
    private String kanniReKnm;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd;

    /**
     * 資産管理会社名称です。
     */
    private String sisnKaiCdBill;

    /**
     * 装置IDです。
     */
    private String sotiId;

    /**
     * 警報発生日時です。
     */
    private String alarmGenDate;

    /**
     * 地気端子種別CDです。
     */
    private int groundTermKindCd;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 号器です。
     */
    private String goki;

    // CWK2-0279 PT2 追加開始
    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = NullValueConstants.INT_NULL;
    // CWK2-0279 PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EngEquipInfoBO() {
    }

    /**
     * <p>[概 要] 装置状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIEquipStat 装置状態
     */
    public void setIEquipStat(int newIEquipStat) {
        iEquipStat = newIEquipStat;
    }

    /**
     * <p>[概 要] ENG運転状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipStat ENG運転状態
     */
    public void setEquipStat(String newEquipStat) {
        equipStat = newEquipStat;
    }

    /**
     * <p>[概 要] 運転可能日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDtOpeEnableDate 運転可能日時
     */
    public void setDtOpeEnableDate(String newDtOpeEnableDate) {
        dtOpeEnableDate = newDtOpeEnableDate;
    }

    /**
     * <p>[概 要] ENG運転開始時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeEnableDate ENG運転開始時間
     */
    public void setOpeEnableDate(String newOpeEnableDate) {
        opeEnableDate = newOpeEnableDate;
    }

    /**
     * <p>[概 要] 運転可能初期時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIOpeEnableInitTime 運転可能初期時間
     */
    public void setIOpeEnableInitTime(int newIOpeEnableInitTime) {
        iOpeEnableInitTime = newIOpeEnableInitTime;
    }

    /**
     * <p>[概 要] ENG運転可能残時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeEnableInitTime ENG運転可能残時間
     */
    public void setOpeEnableInitTime(String newOpeEnableInitTime) {
        opeEnableInitTime = newOpeEnableInitTime;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniReCnm 監視装置名称（共有）
     */
    public void setKanniReCnm(String newKanniReCnm) {
        kanniReCnm = newKanniReCnm;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniReKnm 監視装置名称（個別）
     */
    public void setKanniReKnm(String newKanniReKnm) {
        kanniReKnm = newKanniReKnm;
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
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnKaiCdBill 資産管理会社名称（ビル）
     */
    public void setSisnKaiCdBill(String newSisnKaiCdBill) {
        sisnKaiCdBill = newSisnKaiCdBill;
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
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDate 警報発生日時
     */
    public void setAlarmGenDate(String newAlarmGenDate) {
        alarmGenDate = newAlarmGenDate;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroundTermKindCd 地気端子種別CD
     */
    public void setGroundTermKindCd(int newGroundTermKindCd) {
        groundTermKindCd = newGroundTermKindCd;
    }

    /**
     * <p>[概 要] 装置状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置状態
     */
    public int getIEquipStat() {
        return iEquipStat;
    }

    /**
     * <p>[概 要] ENG運転状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG運転状態
     */
    public String getEquipStat() {
        return equipStat;
    }

    /**
     * <p>[概 要] 運転可能日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転可能日時
     */
    public String getDtOpeEnableDate() {
        return dtOpeEnableDate;
    }

    /**
     * <p>[概 要] ENG運転開始時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG運転開始時間
     */
    public String getOpeEnableDate() {
        return opeEnableDate;
    }

    /**
     * <p>[概 要] 運転可能初期時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転可能初期時間
     */
    public int getIOpeEnableInitTime() {
        return iOpeEnableInitTime;
    }

    /**
     * <p>[概 要] ENG運転可能残時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG運転可能残時間
     */
    public String getOpeEnableInitTime() {
        return opeEnableInitTime;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    public String getKanniReCnm() {
        return kanniReCnm;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public String getKanniReKnm() {
        return kanniReKnm;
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
     * <p>[概 要] 資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル）
     */
    public String getSisnKaiCdBill() {
        return sisnKaiCdBill;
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
     * <p>[概 要] 警報発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public String getAlarmGenDate() {
        return alarmGenDate;
    }

    /**
     * <p>[概 要] 地気端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別CD
     */
    public int getGroundTermKindCd() {
        return groundTermKindCd;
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
     * <p>[機 能] 警報日時識別を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279 PT2 対応により追加。</p>
     * @return 警報日時識別
     */
    public int getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * <p>[機 能] 警報日時識別を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279 PT2 対応により追加。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(int newKeihodtSbt) {
        keihodtSbt = newKeihodtSbt;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("iEquipStat = ");
        sb.append(iEquipStat);
        sb.append(", equipStat = ");
        sb.append(equipStat);
        sb.append(", dtOpeEnableDate = ");
        sb.append(dtOpeEnableDate);
        sb.append(", opeEnableDate = ");
        sb.append(opeEnableDate);
        sb.append(", iOpeEnableInitTime = ");
        sb.append(iOpeEnableInitTime);
        sb.append(", opeEnableInitTime = ");
        sb.append(opeEnableInitTime);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", kanniReCnm = ");
        sb.append(kanniReCnm);
        sb.append(", kanniReKnm = ");
        sb.append(kanniReKnm);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnKaiCdBill = ");
        sb.append(sisnKaiCdBill);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", alarmGenDate = ");
        sb.append(alarmGenDate);
        sb.append(", groundTermKindCd = ");
        sb.append(groundTermKindCd);
        // CWK2-0279 PT2 追加開始
        sb.append(", keihodtSbt = ");
        sb.append(keihodtSbt);
        // CWK2-0279 PT2 追加終了
        return sb.toString();
    }
}

/*
 * $Log: EngEquipInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
