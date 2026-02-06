package jp.co.ntt_f.ops.client.support.support.supportbasic.coresssharesrch;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 遷移パラメータ情報を表現します。</p>
 * <p>[詳 細] 画面間の遷移パラメータ受け渡しを実装する場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 張 健
 */
public class CoressShareSrchCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CoressShareSrchCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 連絡先区分です。
     */
    private int renrakuKbn = NullValueConstants.INT_NULL;
    /**
     * 顧客IDです。
     */
    private String kokyakuId;
    /**
     * 会社コードです。
     */
    private String kaishaCd;
    /**
     * 部署名です。
     */
    private String bushoNm;
    /**
     * 担当者名です。
     */
    private String tantouNm;
    /**
     * 顧客区分です。
     */
    private int kokyakuKbn = NullValueConstants.INT_NULL;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビルIdです。
     */
    private String billId;

    /**
     * フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設備･号器です。
     */
    private String setubigouki;

    /**
     * 電話番号です。
     */
    private String telno;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 検索タイプです（検索しない）。
     */
    public static final String SEARCH_TYPE_0 = "0";

    /**
     * 検索タイプです（検索します、タイプ１）。
     */
    public static final String SEARCH_TYPE_1 = "1";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CoressShareSrchCP() {
        super();
    }

    /**
     * <p>[概 要] 連絡先区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先区分
     */
    public int getRenrakuKbn() {
        return renrakuKbn;
    }

    /**
     * <p>[概 要] 連絡先区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKbn 連絡先区分
     */
    public void setRenrakuKbn(int newRenrakuKbn) {
        renrakuKbn = newRenrakuKbn;
    }
    /**
     * <p>[概 要] 顧客IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客ID
     */
    public String getKokyakuId() {
        return kokyakuId;
    }

    /**
     * <p>[概 要] 顧客区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKokyakuId 顧客区分
     */
    public void setKokyakuId(String newKokyakuId) {
        kokyakuId = newKokyakuId;
    }
    /**
     * <p>[概 要] 会社コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社コード
     */
    public String getKaishaCd() {
        return kaishaCd;
    }

    /**
     * <p>[概 要] 会社コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaishaCd 会社コード
     */
    public void setKaishaCd(String newKaishaCd) {
        kaishaCd = newKaishaCd;
    }
    /**
     * <p>[概 要] 部署名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署名
     */
    public String getBushoNm() {
        return bushoNm;
    }

    /**
     * <p>[概 要] 部署名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBushoNm 部署名
     */
    public void setBushoNm(String newBushoNm) {
        bushoNm = newBushoNm;
    }
    /**
     * <p>[概 要] 担当者名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 担当者名
     */
    public String getTantouNm() {
        return tantouNm;
    }

    /**
     * <p>[概 要] 担当者名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTantouNm 担当者名
     */
    public void setTantouNm(String newTantouNm) {
        tantouNm = newTantouNm;
    }
    /**
     * <p>[概 要] 顧客区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客区分
     */
    public int getKokyakuKbn() {
        return kokyakuKbn;
    }

    /**
     * <p>[概 要] 顧客区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKokyakuKbn 顧客区分
     */
    public void setKokyakuKbn(int newKokyakuKbn) {
        kokyakuKbn = newKokyakuKbn;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] フロアCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設備･号器を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備･号器
     */
    public String getSetubigouki() {
        return setubigouki;
    }

    /**
     * <p>[概 要] 設備･号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubigouki 設備･号器
     */
    public void setSetubigouki(String newSetubigouki) {
        setubigouki = newSetubigouki;
    }

    /**
     * <p>[概 要] 電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号
     */
    public String getTelno() {
        return telno;
    }

    /**
     * <p>[概 要] 電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTelno 電話番号
     */
    public void setTelno(String newTelno) {
        telno = newTelno;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", kokyakuId = ");
        sb.append(kokyakuId);
        sb.append(", kaishaCd = ");
        sb.append(kaishaCd);
        sb.append(", bushoNm = ");
        sb.append(bushoNm);
        sb.append(", tantouNm = ");
        sb.append(tantouNm);
        sb.append(", renrakuKbn = ");
        sb.append(renrakuKbn);
        sb.append(", kokyakuKbn = ");
        sb.append(kokyakuKbn);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", setubigouki = ");
        sb.append(setubigouki);
        sb.append(", telno = ");
        sb.append(telno);

        return sb.toString();

    }

}

/*
 * $Log: CoressShareSrchCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */