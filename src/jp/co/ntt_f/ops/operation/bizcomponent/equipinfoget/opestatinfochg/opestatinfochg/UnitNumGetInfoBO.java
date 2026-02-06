package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ユニット数取得情報電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class UnitNumGetInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitNumGetInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "UNITNUMGETINFOBO_PARAM_KEY";

    /**
     * 装置区分CDです。
     */
    private int sotikbnCd = NullValueConstants.INT_NULL;

    /**
     * 運転状態情報1です。
     */
    private String ope1;

    /**
     * ユニット数取得方法CDです。
     */
    private int unitgetmethodCd = NullValueConstants.INT_NULL;

    /**
     * ユニット数取得対象フラグです。
     */
    private int unitSyutkFlg = NullValueConstants.INT_NULL;

    /**
     * ユニット取得形式CDです。
     */
    private int unitgettypeCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 診断内容名称です。
     */
    private String sindanNaiyoNm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UnitNumGetInfoBO() {
    }

    /**
     * <p>[概 要] 運転状態情報1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報1
     */
    public String getOpe1() {
        return ope1;
    }

    /**
     * <p>[概 要] 診断内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断内容名称
     */
    public String getSindanNaiyoNm() {
        return sindanNaiyoNm;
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
     * <p>[概 要] 装置区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分CD
     */
    public int getSotikbnCd() {
        return sotikbnCd;
    }

    /**
     * <p>[概 要] ユニット数取得方法CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数取得方法CD
     */
    public int getUnitgetmethodCd() {
        return unitgetmethodCd;
    }

    /**
     * <p>[概 要] ユニット取得形式CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット取得形式CD
     */
    public int getUnitgettypeCd() {
        return unitgettypeCd;
    }

    /**
     * <p>[概 要] ユニット数取得対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数取得対象フラグ
     */
    public int getUnitSyutkFlg() {
        return unitSyutkFlg;
    }

    /**
     * <p>[概 要] 運転状態情報1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpe1 運転状態情報1
     */
    public void setOpe1(String newOpe1) {
        ope1 = newOpe1;
    }

    /**
     * <p>[概 要] 診断内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanNaiyoNm 診断内容名称
     */
    public void setSindanNaiyoNm(String newSindanNaiyoNm) {
        sindanNaiyoNm = newSindanNaiyoNm;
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
     * <p>[概 要] 装置区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCd 装置区分CD
     */
    public void setSotikbnCd(int newSotikbnCd) {
        sotikbnCd = newSotikbnCd;
    }

    /**
     * <p>[概 要] ユニット数取得方法CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitgetmethodCd ユニット数取得方法CD
     */
    public void setUnitgetmethodCd(int newUnitgetmethodCd) {
        unitgetmethodCd = newUnitgetmethodCd;
    }

    /**
     * <p>[概 要] ユニット取得形式CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitgettypeCd ユニット取得形式CD
     */
    public void setUnitgettypeCd(int newUnitgettypeCd) {
        unitgettypeCd = newUnitgettypeCd;
    }

    /**
     * <p>[概 要] ユニット数取得対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSyutkFlg ユニット数取得対象フラグ
     */
    public void setUnitSyutkFlg(int newUnitSyutkFlg) {
        unitSyutkFlg = newUnitSyutkFlg;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append("sotikbnCd = ");
        sb.append(sotikbnCd);
        sb.append(", ope1 = ");
        sb.append(ope1);
        sb.append(", unitgetmethodCd = ");
        sb.append(unitgetmethodCd);
        sb.append(", unitSyutkFlg = ");
        sb.append(unitSyutkFlg);
        sb.append(", unitgettypeCd = ");
        sb.append(unitgettypeCd);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sindanNaiyoNm = ");
        sb.append(sindanNaiyoNm);
        return sb.toString();
    }
}
/*
 * $Log: UnitNumGetInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
