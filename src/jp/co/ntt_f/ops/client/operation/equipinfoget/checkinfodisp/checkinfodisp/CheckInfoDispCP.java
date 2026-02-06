package jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 診断情報表示画面受取パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public final class CheckInfoDispCP implements ICheckInfoDispCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoDispCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * 資産管理会社ＣＤです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビル読み仮名です。
     */
    private String billKnm;

    /**
     * ビルランクＣＤです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビルランク名称です。
     */
    private String blrankNm;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 子監視装置ＩＤです。
     */
    private String koSotiId;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 監視装置名称（共有）です。
     */
    private String sotNm1;

    /**
     * 監視装置名称（個別）です。
     */
    private String sotNm2;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 設備資産管理会社ＣＤです。
     */
    private int sisnkaiCd2 = NullValueConstants.INT_NULL;

    /**
     * 設備資産管理会社名称です。
     */
    private String sisnkaiNm2;

    /**
     * 設備資産管理事業所ＣＤです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 設備資産管理事業所名称です。
     */
    private String sisnjgshNm;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;


    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSitenCd() {

        return sitenCd;
    }


    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {

        sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] ブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {

        return sitenNm;
    }


    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {

        sitenNm = newSitenNm;
    }


    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getOpssbtCd() {

        return opssbtCd;
    }


    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpssbtCd 東西ＯＰＣ識別ＣＤ
     */
    public void setOpssbtCd(int newOpssbtCd) {

        opssbtCd = newOpssbtCd;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {

        return eigyoCd;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {

        eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {

        return eigyoNm;
    }


    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {

        eigyoNm = newEigyoNm;
    }


    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {

        return scCd;
    }


    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {

        scCd = newScCd;
    }


    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {

        return scNm;
    }


    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {

        scNm = newScNm;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public int getSisnkaiCd() {

        return sisnkaiCd;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
     */
    public void setSisnkaiCd(int newSisnkaiCd) {

        sisnkaiCd = newSisnkaiCd;
    }


    /**
     * <p>[概 要] 資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnkaiNm() {

        return sisnkaiNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {

        sisnkaiNm = newSisnkaiNm;
    }


    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
    }


    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {

        return billNm;
    }


    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {

        billNm = newBillNm;
    }


    /**
     * <p>[概 要] ビル読み仮名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getBillKnm() {

        return billKnm;
    }


    /**
     * <p>[概 要] ビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名
     */
    public void setBillKnm(String newBillKnm) {

        billKnm = newBillKnm;
    }


    /**
     * <p>[概 要] ビルランクＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public int getBlrankCd() {

        return blrankCd;
    }


    /**
     * <p>[概 要] ビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクＣＤ
     */
    public void setBlrankCd(int newBlrankCd) {

        blrankCd = newBlrankCd;
    }


    /**
     * <p>[概 要] ビルランク名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    public String getBlrankNm() {

        return blrankNm;
    }


    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankNm ビルランク名称
     */
    public void setBlrankNm(String newBlrankNm) {

        blrankNm = newBlrankNm;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 子監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子監視装置ＩＤ
     */
    public String getKoSotiId() {

        return koSotiId;
    }


    /**
     * <p>[概 要] 子監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKoSotiId 子監視装置ＩＤ
     */
    public void setKoSotiId(String newKoSotiId) {

        koSotiId = newKoSotiId;
    }


    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {

        return floorCd;
    }


    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {

        floorCd = newFloorCd;
    }


    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {

        return floorNm;
    }


    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {

        floorNm = newFloorNm;
    }


    /**
     * <p>[概 要] 監視装置名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    public String getSotNm1() {

        return sotNm1;
    }


    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称（共有）
     */
    public void setSotNm1(String newSotNm1) {

        sotNm1 = newSotNm1;
    }


    /**
     * <p>[概 要] 監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public String getSotNm2() {

        return sotNm2;
    }


    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称（個別）
     */
    public void setSotNm2(String newSotNm2) {

        sotNm2 = newSotNm2;
    }


    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {

        return goki;
    }


    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {

        goki = newGoki;
    }


    /**
     * <p>[概 要] 設備資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社ＣＤ
     */
    public int getSisnkaiCd2() {

        return sisnkaiCd2;
    }


    /**
     * <p>[概 要] 設備資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd2 設備資産管理会社ＣＤ
     */
    public void setSisnkaiCd2(int newSisnkaiCd2) {

        sisnkaiCd2 = newSisnkaiCd2;
    }


    /**
     * <p>[概 要] 設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社名称
     */
    public String getSisnkaiNm2() {

        return sisnkaiNm2;
    }


    /**
     * <p>[概 要] 設備資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm2 設備資産管理会社名称
     */
    public void setSisnkaiNm2(String newSisnkaiNm2) {

        sisnkaiNm2 = newSisnkaiNm2;
    }


    /**
     * <p>[概 要] 設備資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理事業所ＣＤ
     */
    public int getSisnjgshCd() {

        return sisnjgshCd;
    }


    /**
     * <p>[概 要] 設備資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 設備資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(int newSisnjgshCd) {

        sisnjgshCd = newSisnjgshCd;
    }


    /**
     * <p>[概 要] 設備資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理事業所名称
     */
    public String getSisnjgshNm() {

        return sisnjgshNm;
    }


    /**
     * <p>[概 要] 設備資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNm 設備資産管理事業所名称
     */
    public void setSisnjgshNm(String newSisnjgshNm) {

        sisnjgshNm = newSisnjgshNm;
    }


    /**
     * <p>[概 要] 診断グループ識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {

        return shindanG;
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
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", opssbtCd = ");
        sb.append(opssbtCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnkaiNm = ");
        sb.append(sisnkaiNm);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", billKnm = ");
        sb.append(billKnm);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", blrankNm = ");
        sb.append(blrankNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", koSotiId = ");
        sb.append(koSotiId);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sotNm1 = ");
        sb.append(sotNm1);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sisnkaiCd2 = ");
        sb.append(sisnkaiCd2);
        sb.append(", sisnkaiNm2 = ");
        sb.append(sisnkaiNm2);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        return sb.toString();
    }
}

/*
 * $Log: CheckInfoDispCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */