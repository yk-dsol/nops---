package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 蓄電池計測情報索引登録情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/20 v3_1-437 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/20 野崎 啓史 初版
 */
final class BattInfoIdxEntryBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BattInfoIdxEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 取得結果 正常を表します。
     */
    public static final int NORMAL = 0;

    /**
     * 取得結果 異常（BMU通信異常）を表します。
     */
    public static final int BMUCONNECTERROR = 1;

    /**
     * 取得結果 異常の配列を表します。
     */
    public static final int[] SYUKEKKA = {2, 4, 8, 16, 32};

    /**
     * 蓄電池計測情報索引登録情報格納オブジェクトをコンテキストに格納するキー名です。
     */
    static final String MAP_KEY = "BATTERYINFOIDXENTRYBO_MAP_KEY";

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * ゾーンです。
     */
    private int zone = NullValueConstants.INT_NULL;

    /**
     * CH番号です。
     */
    private int chNo = NullValueConstants.INT_NULL;

    /**
     * 取得日時です。
     */
    private Timestamp syuMdt = null;

    /**
     * 取得結果です。
     */
    private int syuKekka = NORMAL;

    /**
     * 総電圧です。
     */
    private double souBattVlt = NullValueConstants.LONG_NULL;

    /**
     * 総電圧・単位です。
     */
    private String souBattVltTni = null;

    /**
     * 蓄電池計測情報記録情報格納オブジェクトです。
     */
    private HashMap battInfoMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BattInfoIdxEntryBO() {
    }

    /**
     * <p>[概 要] CH番号を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CH番号
     */
    public int getChNo() {
        return chNo;
    }

    /**
     * <p>[概 要] CH番号を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChNo CH番号
     */
    public void setChNo(int newChNo) {
        chNo = newChNo;
    }

    /**
     * <p>[概 要] 県域支店CDを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 取得結果を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得結果
     */
    public int getSyuKekka() {
        return syuKekka;
    }

    /**
     * <p>[概 要] 取得結果を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyuKekka 取得結果
     */
    public void setSyuKekka(int newSyuKekka) {
        syuKekka = newSyuKekka;
    }

    /**
     * <p>[概 要] 取得日時を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得日時
     */
    public Timestamp getSyuMdt() {
        return syuMdt;
    }

    /**
     * <p>[概 要] 取得日時を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyuMdt 取得日時
     */
    public void setSyuMdt(Timestamp newSyuMdt) {
        syuMdt = newSyuMdt;
    }

    /**
     * <p>[概 要] ゾーンを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン
     */
    public int getZone() {
        return zone;
    }

    /**
     * <p>[概 要] ゾーンを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZone ゾーン
     */
    public void setZone(int newZone) {
        zone = newZone;
    }

    /**
     * <p>[概 要] 蓄電池計測情報記録情報格納オブジェクトを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池計測情報記録情報格納オブジェクト
     */
    public Map getBattInfoMap() {
        return battInfoMap;
    }

    /**
     * <p>[概 要] 蓄電池計測情報記録登録情報を取得します。 </p>
     * <p>[詳 細] 該当するセル番号の蓄電池計測情報記録登録情報が存在しない場合、作成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellNo セル番号
     * @return 蓄電池計測情報記録登録情報
     */
    public BattInfoEntryBO getBattInfoEntryBO(String cellNo) {
        BattInfoEntryBO battEntBO = (BattInfoEntryBO)battInfoMap.get(cellNo);
        if (battEntBO == null) {
            battEntBO = new BattInfoEntryBO();
        }
        return battEntBO;
    }

    /**
     * <p>[概 要] 蓄電池計測情報記録登録情報を格納します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellNo セル番号
     * @param battInfoEntryBO 蓄電池計測情報記録登録情報
     */
    public void putBattInfoEntryBO(String cellNo, BattInfoEntryBO battInfoEntryBO) {
        battInfoMap.put(cellNo, battInfoEntryBO);
    }

    /**
     * <p>[概 要] 総電圧を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 総電圧
     */
    public double getSouBattVlt() {
        return souBattVlt;
    }

    /**
     * <p>[概 要] 総電圧を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSouBattVlt 総電圧
     */
    public void setSouBattVlt(double newSouBattVlt) {
        souBattVlt = newSouBattVlt;
    }

    /**
     * <p>[概 要] 総電圧・単位を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 総電圧・単位
     */
    public String getSouBattVltTni() {
        return souBattVltTni;
    }

    /**
     * <p>[概 要] 総電圧・単位を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSouBattVltTni 総電圧・単位
     */
    public void setSouBattVltTni(String newSouBattVltTni) {
        souBattVltTni = newSouBattVltTni;
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", zone = ");
        sb.append(zone);
        sb.append(", chNo = ");
        sb.append(chNo);
        sb.append(", syuMdt = ");
        sb.append(syuMdt);
        sb.append(", syuKekka = ");
        sb.append(syuKekka);
        sb.append(", souBattVlt = ");
        sb.append(souBattVlt);
        sb.append(", souBattVltTni = ");
        sb.append(souBattVltTni);
        sb.append(", battInfoEntryMap = ");
        sb.append(battInfoMap.toString());
        return sb.toString();
    }
}

/*
 * $Log: BattInfoIdxEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
