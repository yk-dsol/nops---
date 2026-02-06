package jp.co.ntt_f.ops.operation.common.bizcomponent.checkinfochg;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class CheckInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * 診断IDです。
     */
    private long sindanId = NullValueConstants.LONG_NULL;

    /**
     * 診断情報１です。
     */
    private String sindan1;

    /**
     * 診断設備グループCDです。
     */
    private int sindangrpCd = NullValueConstants.INT_NULL;

    /**
     * 装置区分CDです。
     */
    private int sotikbnCd = NullValueConstants.INT_NULL;

    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;

    /**
     * 子監視装置IDです。
     */
    private String koSotiId;

    /**
     * 装置番号です。
     */
    private String souchiNo;

    /**
     * <p>[概 要] 診断IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断ID
     */
    public long getSindanId() {
        return sindanId;
    }

    /**
     * <p>[概 要] 診断情報１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報１
     */
    public String getSindan1() {
        return sindan1;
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
     * <p>[概 要] 装置区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分CD
     */
    public int getSotikbnCd() {
        return sotikbnCd;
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
     * <p>[概 要] 診断グループ識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 診断IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanId 診断ID
     */
    public void setSindanId(long newSindanId) {
        sindanId = newSindanId;
    }

    /**
     * <p>[概 要] 診断情報１を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindan1 診断情報１
     */
    public void setSindan1(String newSindan1) {
        sindan1 = newSindan1;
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
     * <p>[概 要] 装置区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCd 装置区分CD
     */
    public void setSotikbnCd(int newSotikbnCd) {
        sotikbnCd = newSotikbnCd;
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
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {
        shindanG = newShindanG;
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
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {
        genyouFlg = newGenyouFlg;
    }

    /**
     * <p>[概 要] 子監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子監視装置ID
     */
    public String getKoSotiId() {

        return koSotiId;
    }

    /**
     * <p>[概 要] 子監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKoSotiId 子監視装置ID
     */
    public void setKoSotiId(String newKoSotiId) {

        koSotiId = newKoSotiId;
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
     * <p>[概 要] 装置番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSouchiNo 装置番号
     */
    public void setSouchiNo(String newSouchiNo) {

        souchiNo = newSouchiNo;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", sindanId = ");
        sb.append(sindanId);
        sb.append(", sindan1 = ");
        sb.append(sindan1);
        sb.append(", sindangrpCd = ");
        sb.append(sindangrpCd);
        sb.append(", sotikbnCd = ");
        sb.append(sotikbnCd);
        sb.append(", genyouFlg = ");
        sb.append(genyouFlg);
        sb.append(", koSotiId = ");
        sb.append(koSotiId);
        sb.append(", souchiNo = ");
        sb.append(souchiNo);

        return sb.toString();
    }

}

/*
 * $Log: CheckInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
