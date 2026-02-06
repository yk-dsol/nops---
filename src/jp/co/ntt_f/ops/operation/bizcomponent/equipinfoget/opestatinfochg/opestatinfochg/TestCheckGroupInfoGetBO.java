package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 試験･診断グループ情報取得情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class TestCheckGroupInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TestCheckGroupInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 試験設備グループCDです。
     */
    private int sikengrpCd = NullValueConstants.INT_NULL;

    /**
     * 処理番号です。
     */
    private String shoriNo;

    /**
     * 診断設備グループCDです。
     */
    private int sindangrpCd = NullValueConstants.INT_NULL;

    /**
     * 劣化判定フラグです。
     */
    private int rekkaFlg = NullValueConstants.INT_NULL;

    /**
     * ユニット取得対象判定フラグです。
     */
    private int unitSyutkFlg = NullValueConstants.INT_NULL;

    /**
     * ユニット数取得方法CDです。
     */
    private int unitgetmethodCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TestCheckGroupInfoGetBO() {
    }

    /**
     * <p>[概 要] 劣化判定フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 劣化判定フラグ
     */
    public int getRekkaFlg() {
        return rekkaFlg;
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
     * <p>[概 要] 試験設備グループCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験設備グループCD
     */
    public int getSikengrpCd() {
        return sikengrpCd;
    }

    /**
     * <p>[概 要] 診断設備グループCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断設備グループCD
     */
    public int getSindangrpCd() {
        return sindangrpCd;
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
     * <p>[概 要] ユニット数取得方法CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数取得方法CD
     */
    public int getUnitgetmethodCd() {
        return unitgetmethodCd;
    }

    /**
     * <p>[概 要] ユニット取得対象判定フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット取得対象判定フラグ
     */
    public int getUnitSyutkFlg() {
        return unitSyutkFlg;
    }

    /**
     * <p>[概 要] 劣化判定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRekkaFlg 劣化判定フラグ
     */
    public void setRekkaFlg(int newRekkaFlg) {
        this.rekkaFlg = newRekkaFlg;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        this.shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] 試験設備グループCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikengrpCd 試験設備グループCD
     */
    public void setSikengrpCd(int newSikengrpCd) {
        sikengrpCd = newSikengrpCd;
    }

    /**
     * <p>[概 要] 診断設備グループCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindangrpCd 診断設備グループCD
     */
    public void setSindangrpCd(int newSindangrpCd) {
        sindangrpCd = newSindangrpCd;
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
     * <p>[概 要] ユニット数取得方法CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitgetmethodCd ユニット数取得方法CD
     */
    public void setUnitgetmethodCd(int newUnitgetmethodCd) {
        unitgetmethodCd = newUnitgetmethodCd;
    }

    /**
     * <p>[概 要] ユニット取得対象判定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSyutkFlg ユニット取得対象判定フラグ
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
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", sikengrpCd = ");
        sb.append(sikengrpCd);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", sindangrpCd = ");
        sb.append(sindangrpCd);
        sb.append(", rekkaFlg = ");
        sb.append(rekkaFlg);
        sb.append(", unitSyutkFlg = ");
        sb.append(unitSyutkFlg);
        sb.append(", unitgetmethodCd = ");
        sb.append(unitgetmethodCd);
        return sb.toString();
    }
}
/*
 * $Log: TestCheckGroupInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
