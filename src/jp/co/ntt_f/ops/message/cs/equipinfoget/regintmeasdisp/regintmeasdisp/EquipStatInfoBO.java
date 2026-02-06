package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

//CWK2-0075SP 削除開始
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0075SP 削除終了
//CWK2-0105PT2 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0105PT2 追加終了
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設備状態情報取得結果の一件です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25 伊藤正顕 CWK2-0075SP 対応。
 *            2006/06/07 伊藤正顕 CWK2-0105PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/25 伊藤正顕 CWK2-0075SP 故障改修
 * @author 2006/06/07 伊藤正顕 CWK2-0105PT2 故障改修
 */
public class EquipStatInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 「なし」を表します。
     */
    public static final int FLG_OFF = 0;

    /**
     * 「有り」を表します。
     */
    public static final int FLG_ON = 1;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    //CWK2-0075SP 追加開始
    /**
     * 合計（警報マスク中件数）です。
     */
    private int alarmMaskNum;

    /**
     * 合計（装置試験中件数）です。
     */
    private int equipTestNum;
    //CWK2-0075SP 追加終了

    //CWK2-0105PT2 追加開始
    /**
     * 設備状態(新設中)です。
     */
    private int equipStatNew = NullValueConstants.INT_NULL;
    //CWK2-0105PT2 追加終了

    //CWK2-0075SP 削除開始
//    /**
//     * 設備状態(警報マスク中)です。
//     */
//    private int equipStatAlarmMask = NullValueConstants.INT_NULL;
//
//    /**
//     * 設備状態(試験中)です。
//     */
//    private int equipStatTest = NullValueConstants.INT_NULL;
//
//    /**
//     * 設備状態(新設中)です。
//     */
//    private int equipStatNew = NullValueConstants.INT_NULL;
//
//    /**
//     * 親監視装置IDです。
//     */
//    private String oyaSotiId;
//
//    /**
//     * 子監視装置IDです。
//     */
//    private String koSotiId;
//
//    /**
//     * 装置区分CDです。
//     */
//    private int sotikbnCd = NullValueConstants.INT_NULL;
//
//    /**
//     * 処理番号(最小)です。
//     */
//    private String shoriNoMin;
//
//    /**
//     * 処理番号(最大)です。
//     */
//    private String shoriNoMax;
//
//    /**
//     * 試験項目名称です。
//     */
//    private String sknkomokuNm;
    //CWK2-0075SP 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatInfoBO() {

    }


    /**
     * <p>[概 要] 合計（警報マスク中件数）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return 合計（警報マスク中件数）
     */
    public int getAlarmMaskNum() {

        return alarmMaskNum;
    }


    /**
     * <p>[概 要] 合計（警報マスク中件数）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newAlarmMaskNum 合計（警報マスク中件数）
     */
    public void setAlarmMaskNum(int newAlarmMaskNum) {

        alarmMaskNum = newAlarmMaskNum;
    }


    /**
     * <p>[概 要] 合計（装置試験中件数）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return 合計（装置試験中件数）
     */
    public int getEquipTestNum() {

        return equipTestNum;
    }


    /**
     * <p>[概 要] 合計（装置試験中件数）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newEquipTestNum 合計（装置試験中件数）
     */
    public void setEquipTestNum(int newEquipTestNum) {

        equipTestNum = newEquipTestNum;
    }


    /**
     * <p>[概 要] 監視装置IDを返します。</p>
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
     * <p>[概 要] 設備状態(警報マスク中)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @return 設備状態(警報マスク中)
     */
//    public int getEquipStatAlarmMask() {
//
//        return equipStatAlarmMask;
//    }


    /**
     * <p>[概 要] 設備状態(警報マスク中)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @param newEquipStatAlarmMask 設備状態(警報マスク中)
     */
//    public void setEquipStatAlarmMask(int newEquipStatAlarmMask) {
//
//        equipStatAlarmMask = newEquipStatAlarmMask;
//    }


    /**
     * <p>[概 要] 設備状態(試験中)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @return 設備状態(試験中)
     */
//    public int getEquipStatTest() {
//
//        return equipStatTest;
//    }


    /**
     * <p>[概 要] 設備状態(試験中)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @param newEquipStatTest 設備状態(試験中)
     */
//    public void setEquipStatTest(int newEquipStatTest) {
//
//        equipStatTest = newEquipStatTest;
//    }


    /**
     * <p>[概 要] 設備状態(新設中)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @return 設備状態(新設中)
     */
//    public int getEquipStatNew() {
//
//        return equipStatNew;
//    }


    /**
     * <p>[概 要] 設備状態(新設中)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @param newEquipStatNew 設備状態(新設中)
     */
//    public void setEquipStatNew(int newEquipStatNew) {
//
//        equipStatNew = newEquipStatNew;
//    }


    /**
     * <p>[概 要] 親監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @return 親監視装置ID
     */
//    public String getOyaSotiId() {
//
//        return oyaSotiId;
//    }


    /**
     * <p>[概 要] 親監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @param newOyaSotiId 親監視装置ID
     */
//    public void setOyaSotiId(String newOyaSotiId) {
//
//        oyaSotiId = newOyaSotiId;
//    }


    /**
     * <p>[概 要] 子監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @return 子監視装置ID
     */
//    public String getKoSotiId() {
//
//        return koSotiId;
//    }


    /**
     * <p>[概 要] 子監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @param newKoSotiId 子監視装置ID
     */
//    public void setKoSotiId(String newKoSotiId) {
//
//        koSotiId = newKoSotiId;
//    }


    /**
     * <p>[概 要] 装置区分CDを返します。</p>
     * <p>[詳 細] 装置IDが子装置IDの場合は親装置の装置区分CDが設定されています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @return 装置区分CD
     */
//    public int getSotikbnCd() {
//
//        return sotikbnCd;
//    }


    /**
     * <p>[概 要] 装置区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @param newSotikbnCd 装置区分CD
     */
//    public void setSotikbnCd(int newSotikbnCd) {
//
//        sotikbnCd = newSotikbnCd;
//    }


    /**
     * <p>[概 要] 処理番号(最小)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @return 処理番号(最小)
     */
//    public String getShoriNoMin() {
//
//        return shoriNoMin;
//    }


    /**
     * <p>[概 要] 処理番号(最小)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @param newShoriNoMin 処理番号(最小)
     */
//    public void setShoriNoMin(String newShoriNoMin) {
//
//        shoriNoMin = newShoriNoMin;
//    }


    /**
     * <p>[概 要] 処理番号(最大)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @return 処理番号(最大)
     */
//    public String getShoriNoMax() {
//
//        return shoriNoMax;
//    }


    /**
     * <p>[概 要] 処理番号(最大)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @param newShoriNoMax 処理番号(最大)
     */
//    public void setShoriNoMax(String newShoriNoMax) {
//
//        shoriNoMax = newShoriNoMax;
//    }


    /**
     * <p>[概 要] 試験項目名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @return 試験項目名称
     */
//    public String getSknkomokuNm() {
//
//        return sknkomokuNm;
//    }


    /**
     * <p>[概 要] 試験項目名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により削除。</p>
     * @param newSknkomokuNm 試験項目名称
     */
//    public void setSknkomokuNm(String newSknkomokuNm) {
//
//        sknkomokuNm = newSknkomokuNm;
//    }


    /**
     * <p>[概 要] 設備状態(新設中)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0105PT2対応により追加。</p>
     * @return 設備状態(新設中)
     */
    public int getEquipStatNew() {

        return equipStatNew;
    }


    /**
     * <p>[概 要] 設備状態(新設中)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0105PT2対応により追加。</p>
     * @param newEquipStatNew 設備状態(新設中)
     */
    public void setEquipStatNew(int newEquipStatNew) {

        equipStatNew = newEquipStatNew;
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
        sb.append("sotiId = ");
        sb.append(sotiId);
        //CWK2-0075SP 修正開始
        //sb.append(", equipStatAlarmMask = ");
        //sb.append(equipStatAlarmMask);
        //sb.append(", equipStatTest = ");
        //sb.append(equipStatTest);
        //sb.append(", equipStatNew = ");
        //sb.append(equipStatNew);
        //sb.append(", oyaSotiId = ");
        //sb.append(oyaSotiId);
        //sb.append(", koSotiId = ");
        //sb.append(koSotiId);
        //sb.append(", sotikbnCd = ");
        //sb.append(sotikbnCd);
        //sb.append(", shoriNoMin = ");
        //sb.append(shoriNoMin);
        //sb.append(", shoriNoMax = ");
        //sb.append(shoriNoMax);
        //sb.append(", sknkomokuNm = ");
        //sb.append(sknkomokuNm);

        sb.append(", alarmMaskNum = ");
        sb.append(alarmMaskNum);
        sb.append(", equipTestNum = ");
        sb.append(equipTestNum);
        //CWK2-0075SP 修正終了

        //CWK2-0105PT2 追加開始
        sb.append(", equipStatNew = ");
        sb.append(equipStatNew);
        //CWK2-0105PT2 追加終了

        return sb.toString();

    }
}

/*
 * $Log: EquipStatInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */