package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測要求ID情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/9 CWK2-0305PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/3/9 藤本 薫 CWK2-0305PT バグ修正
 */
final class FixtimeMeasReqIdGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasReqIdGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定時計測スケジュールIDです。
     */
    private long teijiScheId = NullValueConstants.LONG_NULL;

    /**
     * 状態種別フラグです。
     */
    private int jyotaisbtFlg = NullValueConstants.INT_NULL;

    // CWK2-0305PT 削除開始
    // /**
    //  * 要求状態フラグです。
    //  */
    // private int yokyuPosFlg = NullValueConstants.INT_NULL;

    // /**
    //  * 現用フラグです。
    //  */
    // private int genyouFlg = NullValueConstants.INT_NULL;

    // /**
    //  * 設備I/F種別です。
    //  */
    // private int sotiIfCd = NullValueConstants.INT_NULL;
    // CWK2-0305PT 削除終了

    /**
     * 定時計測要求IDです。
     */
    private long teijiYoukyuId = NullValueConstants.LONG_NULL;

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasReqIdGetBO() {
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュールID
     */
    public long getTeijiScheId() {
        return teijiScheId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュールID
     */
    public void setTeijiScheId(long newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    /**
     * <p>[概 要] 状態種別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態種別フラグ
     */
    public int getJyotaisbtFlg() {
        return jyotaisbtFlg;
    }

    /**
     * <p>[概 要] 状態種別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaisbtFlg 状態種別フラグ
     */
    public void setJyotaisbtFlg(int newJyotaisbtFlg) {
        jyotaisbtFlg = newJyotaisbtFlg;
    }

    // CWK2-0305PT 削除開始
    // /**
    //  * <p>[概 要] 要求状態フラグを返します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @return 要求状態フラグ
    //  */
    // public int getYokyuPosFlg() {
    //     return yokyuPosFlg;
    // }

    // /**
    //  * <p>[概 要] 要求状態フラグを設定します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @param newYokyuPosFlg 要求状態フラグ
    //  */
    // public void setYokyuPosFlg(int newYokyuPosFlg) {
    //     yokyuPosFlg = newYokyuPosFlg;
    // }

    // /**
    //  * <p>[概 要] 現用フラグを返します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @return 現用フラグ
    //  */
    // public int getGenyouFlg() {
    //     return genyouFlg;
    // }

    // /**
    //  * <p>[概 要] 現用フラグを設定します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @param newGenyouFlg 現用フラグ
    //  */
    // public void setGenyouFlg(int newGenyouFlg) {
    //     genyouFlg = newGenyouFlg;
    // }

    // /**
    //  * <p>[概 要] 設備I/F種別を返します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @return 設備I/F種別
    //  */
    // public int getSotiIfCd() {
    //     return sotiIfCd;
    // }

    // /**
    //  * <p>[概 要] 設備I/F種別を設定します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @param newSotiIfCd 設備I/F種別
    //  */
    // public void setSotiIfCd(int newSotiIfCd) {
    //     sotiIfCd = newSotiIfCd;
    // }
    // CWK2-0305PT 削除終了

    /**
     * <p>[概 要] 定時計測要求IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測要求ID
     */
    public long getTeijiYoukyuId() {
        return teijiYoukyuId;
    }

    /**
     * <p>[概 要] 定時計測要求IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiYoukyuId 定時計測要求ID
     */
    public void setTeijiYoukyuId(long newTeijiYoukyuId) {
        teijiYoukyuId = newTeijiYoukyuId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("teijiScheId = ");
        sb.append(teijiScheId);
        sb.append(", jyotaisbtFlg = ");
        sb.append(jyotaisbtFlg);
        // CWK2-0305PT 削除開始
        // sb.append(", yokyuPosFlg = ");
        // sb.append(yokyuPosFlg);
        // sb.append(", genyouFlg = ");
        // sb.append(genyouFlg);
        // sb.append(", sotiIfCd = ");
        // sb.append(sotiIfCd);
        // CWK2-0305PT 削除終了
        sb.append(", teijiYoukyuId = ");
        sb.append(teijiYoukyuId);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);

        return sb.toString();

    }
}

/*
 * $Log: FixtimeMeasReqIdGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
