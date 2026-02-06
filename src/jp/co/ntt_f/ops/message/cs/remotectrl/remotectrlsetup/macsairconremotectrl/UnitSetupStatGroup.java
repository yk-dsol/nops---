package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ユニット設定値情報クラスです。</p>
 * <p>[詳 細] ユニット設定値情報の繰り返し部です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/08/18 CWK2-0041MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/08/18 瀧宮 善正 CWK2-0041MA 故障対応
 */
public class UnitSetupStatGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitSetupStatGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ゾーン結果です。
     */
    private String zoneKekka;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * 運転モードです。
     */
    private int untn = NullValueConstants.INT_NULL;

    /**
     * ユニットです。
     */
    private String unit;

    /**
     * ユニット番号です。
     */
    private String unitNo;

    //CWK2-0041MA 追加開始
    /**
     * 受付結果CDです。
     */
    private int uketukeCd = NullValueConstants.INT_NULL;
    //CWK2-0041MA 追加終了

    /**
     * 状態情報です。
     */
    private String jyotai;

    /**
     * 状態情報CDです。
     */
    private int jyotaiCd = NullValueConstants.INT_NULL;

    /**
     * 吸込温度設定値です。
     */
    private String ondoSetS;

    /**
     * 吹出温度設定値です。
     */
    private String ondoSetH;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UnitSetupStatGroup() {

        super();
    }


    /**
     * <p>[概 要] ゾーン結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン結果
     */
    public String getZoneKekka() {

        return zoneKekka;
    }


    /**
     * <p>[概 要] ゾーン結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneKekka ゾーン結果
     */
    public void setZoneKekka(String newZoneKekka) {

        zoneKekka = newZoneKekka;
    }


    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String getZoneNo() {

        return zoneNo;
    }


    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String newZoneNo) {

        zoneNo = newZoneNo;
    }


    /**
     * <p>[概 要] 運転モードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転モード
     */
    public int getUntn() {

        return untn;
    }


    /**
     * <p>[概 要] 運転モードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntn 運転モード
     */
    public void setUntn(int newUntn) {

        untn = newUntn;
    }


    /**
     * <p>[概 要] ユニットを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット
     */
    public String getUnit() {

        return unit;
    }


    /**
     * <p>[概 要] ユニットを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnit ユニット
     */
    public void setUnit(String newUnit) {

        unit = newUnit;
    }


    /**
     * <p>[概 要] ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット番号
     */
    public String getUnitNo() {

        return unitNo;
    }


    /**
     * <p>[概 要] ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo ユニット番号
     */
    public void setUnitNo(String newUnitNo) {

        unitNo = newUnitNo;
    }

    //CWK2-0041MA 追加開始
    /**
     * <p>[概 要] 受付結果CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受付結果CD
     */
    public int getUketukeCd() {

        return uketukeCd;
    }

    /**
     * <p>[概 要] 受付結果CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUketukeCd 受付結果CD
     */
    public void setUketukeCd(int newUketukeCd) {

        uketukeCd = newUketukeCd;
    }
    //CWK2-0041MA 追加終了


    /**
     * <p>[概 要] 状態情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態情報
     */
    public String getJyotai() {

        return jyotai;
    }


    /**
     * <p>[概 要] 状態情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotai 状態情報
     */
    public void setJyotai(String newJyotai) {

        jyotai = newJyotai;
    }


    /**
     * <p>[概 要] 状態情報CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態情報CD
     */
    public int getJyotaiCd() {

        return jyotaiCd;
    }


    /**
     * <p>[概 要] 状態情報CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaiCd 状態情報CD
     */
    public void setJyotaiCd(int newJyotaiCd) {

        jyotaiCd = newJyotaiCd;
    }


    /**
     * <p>[概 要] 吸込温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吸込温度設定値
     */
    public String getOndoSetS() {

        return ondoSetS;
    }


    /**
     * <p>[概 要] 吸込温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetS 吸込温度設定値
     */
    public void setOndoSetS(String newOndoSetS) {

        ondoSetS = newOndoSetS;
    }


    /**
     * <p>[概 要] 吹出温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吹出温度設定値
     */
    public String getOndoSetH() {

        return ondoSetH;
    }


    /**
     * <p>[概 要] 吹出温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetH 吹出温度設定値
     */
    public void setOndoSetH(String newOndoSetH) {

        ondoSetH = newOndoSetH;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 配列添字
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();

        sb.append("zoneKekka[" + index + "] = ");
        sb.append(zoneKekka);
        sb.append(", zoneNo[" + index + "] = ");
        sb.append(zoneNo);
        sb.append(", untn[" + index + "] = ");
        sb.append(untn);
        sb.append(", unit[" + index + "] = ");
        sb.append(unit);
        sb.append("unitNo[" + index + "] = ");
        sb.append(unitNo);
        //CWK2-0041MA 追加開始
        sb.append(", uketukeCd[" + index + "] = ");
        sb.append(uketukeCd);
        //CWK2-0041MA 追加終了
        sb.append(", jyotai[" + index + "] = ");
        sb.append(jyotai);
        sb.append(", jyotaiCd[" + index + "] = ");
        sb.append(jyotaiCd);
        sb.append(", ondoSetS[" + index + "] = ");
        sb.append(ondoSetS);
        sb.append(", ondoSetH[" + index + "] = ");
        sb.append(ondoSetH);

        return sb.toString();

    }
}
/*
 * $Log: UnitSetupStatGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
