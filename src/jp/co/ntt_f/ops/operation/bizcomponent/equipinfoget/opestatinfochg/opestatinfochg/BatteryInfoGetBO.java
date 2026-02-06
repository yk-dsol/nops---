package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 蓄電池計測情報取得情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/20 v3_1-437 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/20 野崎 啓史 初版
 */
final class BatteryInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BatteryInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "BATTERYINFOGETBO_PARAM_KEY";

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 運転状態情報１です。
     */
    private String ope1 = null;

    /**
     * 処理番号（ゾーン番号）です。
     */
    private String shoriNo = null;

    /**
     * 診断計測単位です。
     */
    private String sindanKeisokuTani = null;

    /**
     * 診断内容CDです。
     */
    private int sindanNaiyoCd = NullValueConstants.INT_NULL;

    /**
     * 取得日時です。
     */
    private String syuMdt = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BatteryInfoGetBO() {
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
     * <p>[概 要] 運転状態情報１を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報１
     */
    public String getOpe1() {
        return ope1;
    }

    /**
     * <p>[概 要] 運転状態情報１を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpe1 運転状態情報１
     */
    public void setOpe1(String newOpe1) {
        ope1 = newOpe1;
    }

    /**
     * <p>[概 要] 処理番号を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {
        return shoriNo;
    }

    /**
     * <p>[概 要] 処理番号を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] 診断計測単位を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断計測単位
     */
    public String getSindanKeisokuTani() {
        return sindanKeisokuTani;
    }

    /**
     * <p>[概 要] 診断計測単位を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanKeisokuTani 診断計測単位
     */
    public void setSindanKeisokuTani(String newSindanKeisokuTani) {
        sindanKeisokuTani = newSindanKeisokuTani;
    }

    /**
     * <p>[概 要] 診断内容CDを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断内容CD
     */
    public int getSindanNaiyoCd() {
        return sindanNaiyoCd;
    }

    /**
     * <p>[概 要] 診断内容CDを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanNaiyoCd 診断内容CD
     */
    public void setSindanNaiyoCd(int newSindanNaiyoCd) {
        sindanNaiyoCd = newSindanNaiyoCd;
    }

    /**
     * <p>[概 要] 取得日時を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得日時
     */
    public String getSyuMdt() {
        return syuMdt;
    }

    /**
     * <p>[概 要] 取得日時を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyuMdt 取得日時
     */
    public void setSyuMdt(String newSyuMdt) {
        syuMdt = newSyuMdt;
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
        sb.append(", ope1 = ");
        sb.append(ope1);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", sindanKeisokuTani = ");
        sb.append(sindanKeisokuTani);
        sb.append(", sindanNaiyoCd = ");
        sb.append(sindanNaiyoCd);
        sb.append(", syuMdt = ");
        sb.append(syuMdt);
        return sb.toString();
    }
}

/*
 * $Log: BatteryInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
