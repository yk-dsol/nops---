package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 停電監視更新ビル一覧機能で使用するビル情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 */
final class PowerfailMonitorUpdBilListBillInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorUpdBilListBillInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビルランク記号の文字列長です。
     */
    private static final int LEN_BILRANK_NM = 2;

    /**
     * ビル名称の文字列長です。
     */
    private static final int LEN_BIL_NM = 24;

    /**
     * ビル情報のビルＩＤです。
     */
    private String billId = null;

    /**
     * ビル情報のブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報の県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のサービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のビルランクＣＤです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のビルランク記号です。
     */
    private String billRk = null;

    /**
     * ビル情報のビル名称です。
     */
    private String billNm = null;

    /**
     * ビル情報のビル読み仮名です。
     */
    private String billKnm = null;

    /**
     * ビル情報のビル資産管理会社ＣＤです。
     */
    private int kSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ソート用日付です。
     */
    private Date sortDate = null;

    /**
     * 画面表示用発生・復旧識別フラグです。
     */
    private int genRestDisting = NullValueConstants.INT_NULL;

    /**
     * 停電情報です。
     */
    private List powerfailInfoList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    PowerfailMonitorUpdBilListBillInfo() {
    }

    /**
     * <p>[概 要] ビル情報のビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビルID
     */
    String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル情報のビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビル情報のビルID
     */
    void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のブロック支店ＣＤ
     */
    int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ビル情報のブロック支店ＣＤ
     */
    void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ビル情報の県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の県域支店ＣＤ
     */
    int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] ビル情報の県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd ビル情報の県域支店ＣＤ
     */
    void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のサービスセンタＣＤ
     */
    int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] ビル情報のビルランクＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビルランクＣＤ
     */
    int getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] ビル情報のビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビル情報のビルランクＣＤ
     */
    void setBlrankCd(int newBlrankCd) {
        blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] ビル情報のビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビルランク記号
     */
    String getBillRk() {
        return billRk;
    }

    /**
     * <p>[概 要] ビル情報のビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRk ビル情報のビルランク記号
     */
    void setBillRk(String newBillRk) {
        billRk = newBillRk;
    }

    /**
     * <p>[概 要] テーブル表示用ビルランク記号を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したビルランク記号を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    String getTableBillRk() {

        return TextHelper.nullToQuestion(billRk, LEN_BILRANK_NM);
    }

    /**
     * <p>[概 要] ビル情報のビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビル名称
     */
    String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル情報のビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル情報のビル名称
     */
    void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] テーブル表示用ビル名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したビル名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    String getTableBillNm() {

        return TextHelper.nullToQuestion(billNm, LEN_BIL_NM);
    }

    /**
     * <p>[概 要] ビル情報のビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビル読み仮名
     */
    String getBillKnm() {
        return billKnm;
    }

    /**
     * <p>[概 要] ビル情報のビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル情報のビル読み仮名
     */
    void setBillKnm(String newBillKnm) {
        billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    int getKSisnkaiCd() {
        return kSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
     */
    void setKSisnkaiCd(int newSisnkaiCd) {
        kSisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] ソート用日付を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ソート用日付
     */
    Date getSortDate() {
        return sortDate;
    }

    /**
     * <p>[概 要] ソート用日付を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortDate ソート用日付
     */
    void setSortDate(Date newSortDate) {
        sortDate = newSortDate;
    }

    /**
     * <p>[概 要] 画面表示用発生・復旧識別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面表示用発生・復旧識別フラグ
     */
    int getGenRestDisting() {
        return genRestDisting;
    }

    /**
     * <p>[概 要] 画面表示用発生・復旧識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenRestDisting 画面表示用発生・復旧識別フラグ
     */
    void setGenRestDisting(int newGenRestDisting) {
        genRestDisting = newGenRestDisting;
    }

    /**
     * <p>[概 要] 停電情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電情報
     */
    List getPowerfailInfoList() {
        return powerfailInfoList;
    }

    /**
     * <p>[概 要] 停電情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerfailInfoList 停電情報
     */
    void setPowerfailInfoList(List newPowerfailInfoList) {
        powerfailInfoList = newPowerfailInfoList;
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

        // ビルＩＤ
        sb.append("billId = ");
        sb.append(billId);
        // ブロック支店ＣＤ
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        // 県域支店ＣＤ
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        // サービスセンタＣＤ
        sb.append(", scCd = ");
        sb.append(scCd);
        // ビルランクＣＤ
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        // ビルランク記号
        sb.append(", billRk = ");
        sb.append(billRk);
        // ビル名称
        sb.append(", billNm = ");
        sb.append(billNm);
        // ビル読み仮名
        sb.append(", billKnm = ");
        sb.append(billKnm);
        // ビル資産管理会社ＣＤ
        sb.append(", kSisnkaiCd = ");
        sb.append(kSisnkaiCd);
        // ソート用日時
        sb.append(", sortDate = ");
        sb.append(sortDate);
        // 画面表示用発生・復旧識別
        sb.append(", genRestDisting = ");
        sb.append(genRestDisting);
        // 停電情報
        sb.append(", powerfailInfoList = {");
        for (int i = 0; i < powerfailInfoList.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = {");
            sb.append(powerfailInfoList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: PowerfailMonitorUpdBilListBillInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
