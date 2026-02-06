package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget;

import java.sql.Timestamp;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態登録情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class OpeStatEntryBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;

    /**
     * 運転状態IDです。
     */
    private long untnId = NullValueConstants.LONG_NULL;

    /**
     * 時計情報です。
     */
    private Timestamp time;

    /**
     * 運転状態測定日時です。
     */
    private Timestamp opeSokuMdt;

    /**
     * RE･UA番号です。
     */
    private int reUaNo = NullValueConstants.INT_NULL;

    /**
     * 予備です。
     */
    private String yobi = null;

    /**
     * 結果です。
     */
    private String kekka;

    /**
     * エラーCDです。
     */
    private String errorCd;

    /**
     * シリアルチャネル番号です。
     */
    private int serialChNo = NullValueConstants.INT_NULL;

    /**
     * 処理番号です。
     */
    private String shoriNo;

    /**
     * テキスト管理番号です。
     */
    private int textNo = NullValueConstants.INT_NULL;

    /**
     * 継続フラグです。
     */
    private int kizokuFlg = NullValueConstants.INT_NULL;

    /**
     * 識別フラグです。
     */
    private int sikibetuFlg = NullValueConstants.INT_NULL;

    /**
     * 運転状態情報１です。
     */
    private String ope1;

    /**
     * 運転状態情報２です。
     */
    private String ope2;

    /**
     * 装置番号です。
     */
    private String souchiNo;

    /**
     * 運転状態グループIDです。
     */
    private long untngId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * 監視装置ID又は子装置IDです。
     */
    private String koSotiId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatEntryBO() {
    }

    /**
     * <p>[概 要] 監視装置ID又は子装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID又は子装置ID
     */
    public String getKoSotiId() {
        return koSotiId;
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
     * <p>[概 要] 運転状態IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態ID
     */
    public long getUntnId() {
        return untnId;
    }

    /**
     * <p>[概 要] 運転状態グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループID
     */
    public long getUntngId() {
        return untngId;
    }

    /**
     * <p>[概 要] 装置番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置番号
     */
    public String getSouchiNo() {
        return souchiNo;
    }

    /**
     * <p>[概 要] 運転状態情報２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報２
     */
    public String getOpe2() {
        return ope2;
    }

    /**
     * <p>[概 要] 予備を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備
     */
    public String getYobi() {
        return yobi;
    }

    /**
     * <p>[概 要] 運転状態測定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態測定日時
     */
    public Timestamp getOpeSokuMdt() {
        return opeSokuMdt;
    }

    /**
     * <p>[概 要] エラーCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーCD
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public int getGenyouFlg() {
        return genyouFlg;
    }

    /**
     * <p>[概 要] 結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     */
    public String getKekka() {
        return kekka;
    }

    /**
     * <p>[概 要] 継続フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続フラグ
     */
    public int getKizokuFlg() {
        return kizokuFlg;
    }

    /**
     * <p>[概 要] 運転状態情報１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報１
     */
    public String getOpe1() {
        return ope1;
    }

    /**
     * <p>[概 要] RE･UA番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE･UA番号
     */
    public int getReUaNo() {
        return reUaNo;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return シリアルチャネル番号
     */
    public int getSerialChNo() {
        return serialChNo;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {
        return shoriNo;
    }

    /**
     * <p>[概 要] 識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 識別フラグ
     */
    public int getSikibetuFlg() {
        return sikibetuFlg;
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
     * <p>[概 要] テキスト管理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキスト管理番号
     */
    public int getTextNo() {
        return textNo;
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {
        return time;
    }

    /**
     * <p>[概 要] エラーCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラーCD
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {
        genyouFlg = newGenyouFlg;
    }

    /**
     * <p>[概 要] 結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKekka 結果
     */
    public void setKekka(String newKekka) {
        kekka = newKekka;
    }

    /**
     * <p>[概 要] 継続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKizokuFlg 継続フラグ
     */
    public void setKizokuFlg(int newKizokuFlg) {
        kizokuFlg = newKizokuFlg;
    }

    /**
     * <p>[概 要] 運転状態情報１を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpe1 運転状態情報１
     */
    public void setOpe1(String newOpe1) {
        ope1 = newOpe1;
    }

    /**
     * <p>[概 要] RE･UA番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReUaNo RE･UA番号
     */
    public void setReUaNo(int newReUaNo) {
        reUaNo = newReUaNo;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSerialChNo シリアルチャネル番号
     */
    public void setSerialChNo(int newSerialChNo) {
        serialChNo = newSerialChNo;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] 識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikibetuFlg 識別フラグ
     */
    public void setSikibetuFlg(int newSikibetuFlg) {
        sikibetuFlg = newSikibetuFlg;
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
     * <p>[概 要] テキスト管理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTextNo テキスト管理番号
     */
    public void setTextNo(int newTextNo) {
        textNo = newTextNo;
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {
        time = newTime;
    }

    /**
     * <p>[概 要] 運転状態測定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeSokuMdt 運転状態測定日時
     */
    public void setOpeSokuMdt(Timestamp newOpeSokuMdt) {
        opeSokuMdt = newOpeSokuMdt;
    }

    /**
     * <p>[概 要] 予備を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYobi 予備
     */
    public void setYobi(String newYobi) {
        yobi = newYobi;
    }

    /**
     * <p>[概 要] 運転状態情報２を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpe2 運転状態情報２
     */
    public void setOpe2(String newOpe2) {
        ope2 = newOpe2;
    }

    /**
     * <p>[概 要] 装置番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSouchiNo 装置番号
     */
    public void setSouchiNo(String newSouchiNo) {
        souchiNo = newSouchiNo;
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
     * <p>[概 要] 運転状態グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループID
     */
    public void setUntngId(long newUntngId) {
        untngId = newUntngId;
    }

    /**
     * <p>[概 要] 運転状態IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnId 運転状態ID
     */
    public void setUntnId(long newUntnId) {
        untnId = newUntnId;
    }

    /**
     * <p>[概 要] 監視装置ID又は子装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKoSotiId 監視装置ID又は子装置ID
     */
    public void setKoSotiId(String newKoSotiId) {
        koSotiId = newKoSotiId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("genyouFlg = ");
        sb.append(genyouFlg);
        sb.append(", koSotiId = ");
        sb.append(koSotiId);
        sb.append(", untnId = ");
        sb.append(untnId);
        sb.append(", time = ");
        sb.append(time);
        sb.append(", opeSokuMdt = ");
        sb.append(opeSokuMdt);
        sb.append(", reUaNo = ");
        sb.append(reUaNo);
        sb.append(", yobi = ");
        sb.append(yobi);
        sb.append(", kekka = ");
        sb.append(kekka);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", serialChNo = ");
        sb.append(serialChNo);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", textNo = ");
        sb.append(textNo);
        sb.append(", kizokuFlg = ");
        sb.append(kizokuFlg);
        sb.append(", sikibetuFlg = ");
        sb.append(sikibetuFlg);
        sb.append(", ope1 = ");
        sb.append(ope1);
        sb.append(", ope2 = ");
        sb.append(ope2);
        sb.append(", souchiNo = ");
        sb.append(souchiNo);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", untngId = ");
        sb.append(untngId);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        return sb.toString();
    }
}
/*
 * $Log: OpeStatEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
