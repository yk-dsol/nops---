package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備詳細情報取得結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0075SP 対応により追加。
 *            2006/06/07 伊藤正顕 CWK2-0105PT2 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕 初版
 * @author 2006/06/07 伊藤正顕 CWK2-0105PT2 故障改修
 */
public class EquipDetailInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipDetailInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    //CWK2-0105PT2 削除開始
//    /**
//     * 新設中試験モードフラグです。
//     */
//    private int sinsetuFlg = NullValueConstants.INT_NULL;
    //CWK2-0105PT2 削除終了

    /**
     * 装置区分CDです。
     */
    private int sotikbnCd = NullValueConstants.INT_NULL;

    /**
     * 親監視装置IDです。
     */
    private String oyaSotiId = null;

    /**
     * 子監視装置IDです。
     */
    private String koSotiId = null;

    /**
     * 処理番号(最小)です。
     */
    private String shoriNoMin = null;

    /**
     * 処理番号(最大)です。
     */
    private String shoriNoMax = null;

    /**
     * 試験項目名称です。
     */
    private String sknkomokuNm = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipDetailInfoBO() {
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
     * <p>[概 要] 新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0105PT2対応により削除。</p>
     * @return 新設中試験モードフラグ
     */
//    public int getSinsetuFlg() {
//        return sinsetuFlg;
//    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0105PT2対応により削除。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
//    public void setSinsetuFlg(int newSinsetuFlg) {
//        sinsetuFlg = newSinsetuFlg;
//    }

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
     * <p>[概 要] 装置区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCd 装置区分CD
     */
    public void setSotikbnCd(int newSotikbnCd) {
        sotikbnCd = newSotikbnCd;
    }

    /**
     * <p>[概 要] 親監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親監視装置ID
     */
    public String getOyaSotiId() {
        return oyaSotiId;
    }

    /**
     * <p>[概 要] 親監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOyaSotiId 親監視装置ID
     */
    public void setOyaSotiId(String newOyaSotiId) {
        oyaSotiId = newOyaSotiId;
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
     * <p>[概 要] 処理番号(最小)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号(最小)
     */
    public String getShoriNoMin() {
        return shoriNoMin;
    }

    /**
     * <p>[概 要] 処理番号(最小)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNoMin 処理番号(最小)
     */
    public void setShoriNoMin(String newShoriNoMin) {
        shoriNoMin = newShoriNoMin;
    }

    /**
     * <p>[概 要] 処理番号(最大)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号(最大)
     */
    public String getShoriNoMax() {
        return shoriNoMax;
    }

    /**
     * <p>[概 要] 処理番号(最大)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNoMax 処理番号(最大)
     */
    public void setShoriNoMax(String newShoriNoMax) {
        shoriNoMax = newShoriNoMax;
    }

    /**
     * <p>[概 要] 試験項目名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験項目名称
     */
    public String getSknkomokuNm() {
        return sknkomokuNm;
    }

    /**
     * <p>[概 要] 試験項目名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknkomokuNm 試験項目名称
     */
    public void setSknkomokuNm(String newSknkomokuNm) {
        sknkomokuNm = newSknkomokuNm;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("sotiId = ");
        sb.append(sotiId);
        //CWK2-0105PT2 削除開始
//        sb.append(", sinsetuFlg = ");
//        sb.append(sinsetuFlg);
        //CWK2-0105PT2 削除終了
        sb.append(", sotikbnCd = ");
        sb.append(sotikbnCd);
        sb.append(", oyaSotiId = ");
        sb.append(oyaSotiId);
        sb.append(", koSotiId = ");
        sb.append(koSotiId);
        sb.append(", shoriNoMin = ");
        sb.append(shoriNoMin);
        sb.append(", shoriNoMax = ");
        sb.append(shoriNoMax);
        sb.append(", sknkomokuNm = ");
        sb.append(sknkomokuNm);

        return sb.toString();

    }
}

/*
 * $Log: EquipDetailInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */