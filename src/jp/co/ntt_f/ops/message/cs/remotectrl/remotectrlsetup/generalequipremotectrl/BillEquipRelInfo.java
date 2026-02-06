package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル・設備関連情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2007/11/01 v3_2-365 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2007/11/01 原口 雅則 v3_2-365 変更
 */
public final class BillEquipRelInfo implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillEquipRelInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ブロック支店CD(ビル)です。
     */
    private int sitenCdKikiBill = NullValueConstants.INT_NULL;

    /**
     * 県域支店CD(ビル)です。
     */
    private int eigyoCdKikiBill = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCD(ビル)です。
     */
    private int scCdKikiBill = NullValueConstants.INT_NULL;

    /**
     * ビルID(ビル)です。
     */
    private String billIdKikiBill = null;

    /**
     * ビル名称(ビル)です。
     */
    private String billNmKikiBill = null;

    /**
     * ビル読み仮名称(ビル)です。
     */
    private String billKnmKikiBill = null;

    /**
     * ビルランクCD(ビル)です。
     */
    private int blrankCdKikiBill = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社CD(ビル)です。
     */
    private int sisnkaiCdKikiBill = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称(ブロック)です。
     */
    private String sitenNmSiten = null;

    /**
     * 県域支店名称(県域支店)です。
     */
    private String eigyoNmEigyo = null;

    /**
     * サービスセンタ名称(サービスセンタ)です。
     */
    private String scNmSc = null;

    /**
     * 資産管理会社名称(資産管理会社A)です。
     */
    private String sisnkaiNmSisnKaiA = null;

    /**
     * 資産管理会社名称(資産管理会社B)です。
     */
    private String sisnkaiNmSisnKaiB = null;

    /**
     * ビルランク名称(汎用コードマスタ)です。
     */
    private String blrankNmMultipurpCode = null;

    /**
     * 監視装置ID(監視装置)です。
     */
    private String sotiIdSoti = null;

    /**
     * 監視装置名称(共有)(監視装置)です。
     */
    private String sotNm1Soti = null;

    /**
     * 監視装置名称(個別)(監視装置)です。
     */
    private String sotNm2Soti = null;

    /**
     * 号器(監視装置)です。
     */
    private int gokiSoti = NullValueConstants.INT_NULL;

    /**
     * 機器品名CD(監視装置)です。
     */
    private long kikiCdSoti = NullValueConstants.INT_NULL;

    /**
     * 装置区分CD(監視装置)です。
     */
    private int sotikbnCdSoti = NullValueConstants.INT_NULL;

    /**
     * 設置フロアCD(監視装置)です。
     */
    private int floorCdSoti = NullValueConstants.INT_NULL;

    /**
     * 装置群CD(監視装置)です。
     */
    private int sotignCdSoti = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社CD(監視装置)です。
     */
    private int sisnkaiCdSoti = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所CD(監視装置)です。
     */
    private int sisnjgshCdSoti = NullValueConstants.INT_NULL;

    /**
     * 設備I/F種別(監視装置)です。
     */
    private int sotiIfCdSoti = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称(設置フロア)です。
     */
    private String floorNmStFoor = null;

    /**
     * 装置群名称(装置群)です。
     */
    private String sotignNmSotign = null;

    /**
     * 資産管理事業所名称(資産管理事業所)です。
     */
    private String sisnjgshNmSisnJgsh = null;

    /**
     * 制御設備グループＣＤです。
     */
    private int seigyoGrpCd = NullValueConstants.INT_NULL;

    /**
     * リレー制御有無フラグです。
     */
    private int relayFlg = NullValueConstants.INT_NULL;

    // v3_2-365 追加開始
    /**
     * ビル特異情報有無フラグです。
     */
    private int billTokuiUmFlg = NullValueConstants.INT_NULL;

    /**
     * 設備特異情報有無フラグです。
     */
    private int sotiTokuiUmFlg = NullValueConstants.INT_NULL;
    // v3_2-365 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BillEquipRelInfo() {

    }


    /**
     * <p>[概 要] ブロック支店CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD(ビル)
     */
    public int getSitenCdKikiBill() {

        return sitenCdKikiBill;
    }


    /**
     * <p>[概 要] ブロック支店CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCdKikiBill ブロック支店CD(ビル)
     */
    public void setSitenCdKikiBill(int newSitenCdKikiBill) {

        sitenCdKikiBill = newSitenCdKikiBill;
    }


    /**
     * <p>[概 要] 県域支店CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD(ビル)
     */
    public int getEigyoCdKikiBill() {

        return eigyoCdKikiBill;
    }


    /**
     * <p>[概 要] 県域支店CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCdKikiBill 県域支店CD(ビル)
     */
    public void setEigyoCdKikiBill(int newEigyoCdKikiBill) {

        eigyoCdKikiBill = newEigyoCdKikiBill;
    }


    /**
     * <p>[概 要] サービスセンタCD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD(ビル)
     */
    public int getScCdKikiBill() {

        return scCdKikiBill;
    }


    /**
     * <p>[概 要] サービスセンタCD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCdKikiBill サービスセンタCD(ビル)
     */
    public void setScCdKikiBill(int newScCdKikiBill) {

        scCdKikiBill = newScCdKikiBill;
    }


    /**
     * <p>[概 要] ビルID(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID(ビル)
     */
    public String getBillIdKikiBill() {

        return billIdKikiBill;
    }


    /**
     * <p>[概 要] ビルID(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillIdKikiBill ビルID(ビル)
     */
    public void setBillIdKikiBill(String newBillIdKikiBill) {

        billIdKikiBill = newBillIdKikiBill;
    }


    /**
     * <p>[概 要] ビル名称(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称(ビル)
     */
    public String getBillNmKikiBill() {

        return billNmKikiBill;
    }


    /**
     * <p>[概 要] ビル名称(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNmKikiBill ビル名称(ビル)
     */
    public void setBillNmKikiBill(String newBillNmKikiBill) {

        billNmKikiBill = newBillNmKikiBill;
    }


    /**
     * <p>[概 要] ビル読み仮名称(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称(ビル)
     */
    public String getBillKnmKikiBill() {

        return billKnmKikiBill;
    }


    /**
     * <p>[概 要] ビル読み仮名称(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnmKikiBill ビル読み仮名称(ビル)
     */
    public void setBillKnmKikiBill(String newBillKnmKikiBill) {

        billKnmKikiBill = newBillKnmKikiBill;
    }


    /**
     * <p>[概 要] ビルランクCD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD(ビル)
     */
    public int getBlrankCdKikiBill() {

        return blrankCdKikiBill;
    }


    /**
     * <p>[概 要] ビルランクCD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCdKikiBill ビルランクCD(ビル)
     */
    public void setBlrankCdKikiBill(int newBlrankCdKikiBill) {

        blrankCdKikiBill = newBlrankCdKikiBill;
    }


    /**
     * <p>[概 要] 資産管理会社CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(ビル)
     */
    public int getSisnkaiCdKikiBill() {

        return sisnkaiCdKikiBill;
    }


    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCdKikiBill 資産管理会社CD(ビル)
     */
    public void setSisnkaiCdKikiBill(int newSisnkaiCdKikiBill) {

        sisnkaiCdKikiBill = newSisnkaiCdKikiBill;
    }


    /**
     * <p>[概 要] ブロック支店名称(ブロック)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称(ブロック)
     */
    public String getSitenNmSiten() {

        return sitenNmSiten;
    }


    /**
     * <p>[概 要] ブロック支店名称(ブロック)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNmSiten ブロック支店名称(ブロック)
     */
    public void setSitenNmSiten(String newSitenNmSiten) {

        sitenNmSiten = newSitenNmSiten;
    }


    /**
     * <p>[概 要] 県域支店名称(県域支店)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称(県域支店)
     */
    public String getEigyoNmEigyo() {

        return eigyoNmEigyo;
    }


    /**
     * <p>[概 要] 県域支店名称(県域支店)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNmEigyo 県域支店名称(県域支店)
     */
    public void setEigyoNmEigyo(String newEigyoNmEigyo) {

        eigyoNmEigyo = newEigyoNmEigyo;
    }


    /**
     * <p>[概 要] サービスセンタ名称(サービスセンタ)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称(サービスセンタ)
     */
    public String getScNmSc() {

        return scNmSc;
    }


    /**
     * <p>[概 要] サービスセンタ名称(サービスセンタ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNmSc サービスセンタ名称(サービスセンタ)
     */
    public void setScNmSc(String newScNmSc) {

        scNmSc = newScNmSc;
    }


    /**
     * <p>[概 要] 資産管理会社名称(資産管理会社A)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称(資産管理会社A)
     */
    public String getSisnkaiNmSisnKaiA() {

        return sisnkaiNmSisnKaiA;
    }


    /**
     * <p>[概 要] 資産管理会社名称(資産管理会社A)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNmSisnKaiA 資産管理会社名称(資産管理会社A)
     */
    public void setSisnkaiNmSisnKaiA(String newSisnkaiNmSisnKaiA) {

        sisnkaiNmSisnKaiA = newSisnkaiNmSisnKaiA;
    }


    /**
     * <p>[概 要] 資産管理会社名称(資産管理会社B)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称(資産管理会社B)
     */
    public String getSisnkaiNmSisnKaiB() {

        return sisnkaiNmSisnKaiB;
    }


    /**
     * <p>[概 要] 資産管理会社名称(資産管理会社B)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNmSisnKaiB 資産管理会社名称(資産管理会社B)
     */
    public void setSisnkaiNmSisnKaiB(String newSisnkaiNmSisnKaiB) {

        sisnkaiNmSisnKaiB = newSisnkaiNmSisnKaiB;
    }


    /**
     * <p>[概 要] ビルランク名称(汎用コードマスタ)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称(汎用コードマスタ)
     */
    public String getBlrankNmMultipurpCode() {

        return blrankNmMultipurpCode;
    }


    /**
     * <p>[概 要] ビルランク名称(汎用コードマスタ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankNmMultipurpCode ビルランク名称(汎用コードマスタ)
     */
    public void setBlrankNmMultipurpCode(String newBlrankNmMultipurpCode) {

        blrankNmMultipurpCode = newBlrankNmMultipurpCode;
    }


    /**
     * <p>[概 要] 監視装置ID(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID(監視装置)
     */
    public String getSotiIdSoti() {

        return sotiIdSoti;
    }


    /**
     * <p>[概 要] 監視装置ID(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdSoti 監視装置ID(監視装置)
     */
    public void setSotiIdSoti(String newSotiIdSoti) {

        sotiIdSoti = newSotiIdSoti;
    }


    /**
     * <p>[概 要] 監視装置名称(共有)(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(共有)(監視装置)
     */
    public String getSotNm1Soti() {

        return sotNm1Soti;
    }


    /**
     * <p>[概 要] 監視装置名称(共有)(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1Soti 監視装置名称(共有)(監視装置)
     */
    public void setSotNm1Soti(String newSotNm1Soti) {

        sotNm1Soti = newSotNm1Soti;
    }


    /**
     * <p>[概 要] 監視装置名称(個別)(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)(監視装置)
     */
    public String getSotNm2Soti() {

        return sotNm2Soti;
    }


    /**
     * <p>[概 要] 監視装置名称(個別)(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2Soti 監視装置名称(個別)(監視装置)
     */
    public void setSotNm2Soti(String newSotNm2Soti) {

        sotNm2Soti = newSotNm2Soti;
    }


    /**
     * <p>[概 要] 号器(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器(監視装置)
     */
    public int getGokiSoti() {

        return gokiSoti;
    }


    /**
     * <p>[概 要] 号器(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGokiSoti 号器(監視装置)
     */
    public void setGokiSoti(int newGokiSoti) {

        gokiSoti = newGokiSoti;
    }


    /**
     * <p>[概 要] 機器品名CD(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名CD(監視装置)
     */
    public long getKikiCdSoti() {

        return kikiCdSoti;
    }


    /**
     * <p>[概 要] 機器品名CD(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCdSoti 機器品名CD(監視装置)
     */
    public void setKikiCdSoti(long newKikiCdSoti) {

        kikiCdSoti = newKikiCdSoti;
    }


    /**
     * <p>[概 要] 装置区分CD(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分CD(監視装置)
     */
    public int getSotikbnCdSoti() {

        return sotikbnCdSoti;
    }


    /**
     * <p>[概 要] 装置区分CD(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCdSoti 装置区分CD(監視装置)
     */
    public void setSotikbnCdSoti(int newSotikbnCdSoti) {

        sotikbnCdSoti = newSotikbnCdSoti;
    }


    /**
     * <p>[概 要] 設置フロアCD(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD(監視装置)
     */
    public int getFloorCdSoti() {

        return floorCdSoti;
    }


    /**
     * <p>[概 要] 設置フロアCD(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCdSoti 設置フロアCD(監視装置)
     */
    public void setFloorCdSoti(int newFloorCdSoti) {

        floorCdSoti = newFloorCdSoti;
    }


    /**
     * <p>[概 要] 装置群CD(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群CD(監視装置)
     */
    public int getSotignCdSoti() {

        return sotignCdSoti;
    }


    /**
     * <p>[概 要] 装置群CD(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCdSoti 装置群CD(監視装置)
     */
    public void setSotignCdSoti(int newSotignCdSoti) {

        sotignCdSoti = newSotignCdSoti;
    }


    /**
     * <p>[概 要] 資産管理会社CD(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(監視装置)
     */
    public int getSisnkaiCdSoti() {

        return sisnkaiCdSoti;
    }


    /**
     * <p>[概 要] 資産管理会社CD(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCdSoti 資産管理会社CD(監視装置)
     */
    public void setSisnkaiCdSoti(int newSisnkaiCdSoti) {

        sisnkaiCdSoti = newSisnkaiCdSoti;
    }


    /**
     * <p>[概 要] 資産管理事業所CD(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD(監視装置)
     */
    public int getSisnjgshCdSoti() {

        return sisnjgshCdSoti;
    }


    /**
     * <p>[概 要] 資産管理事業所CD(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCdSoti 資産管理事業所CD(監視装置)
     */
    public void setSisnjgshCdSoti(int newSisnjgshCdSoti) {

        sisnjgshCdSoti = newSisnjgshCdSoti;
    }


    /**
     * <p>[概 要] 設備I/F種別(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備I/F種別(監視装置)
     */
    public int getSotiIfCdSoti() {

        return sotiIfCdSoti;
    }


    /**
     * <p>[概 要] 設備I/F種別(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCdSoti 設備I/F種別(監視装置)
     */
    public void setSotiIfCdSoti(int newSotiIfCdSoti) {

        sotiIfCdSoti = newSotiIfCdSoti;
    }


    /**
     * <p>[概 要] 設置フロア名称(設置フロア)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称(設置フロア)
     */
    public String getFloorNmStFoor() {

        return floorNmStFoor;
    }


    /**
     * <p>[概 要] 設置フロア名称(設置フロア)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNmStFoor 設置フロア名称(設置フロア)
     */
    public void setFloorNmStFoor(String newFloorNmStFoor) {

        floorNmStFoor = newFloorNmStFoor;
    }


    /**
     * <p>[概 要] 装置群名称(装置群)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群名称(装置群)
     */
    public String getSotignNmSotign() {

        return sotignNmSotign;
    }


    /**
     * <p>[概 要] 装置群名称(装置群)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignNmSotign 装置群名称(装置群)
     */
    public void setSotignNmSotign(String newSotignNmSotign) {

        sotignNmSotign = newSotignNmSotign;
    }


    /**
     * <p>[概 要] 資産管理事業所名称(資産管理事業所)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称(資産管理事業所)
     */
    public String getSisnjgshNmSisnJgsh() {

        return sisnjgshNmSisnJgsh;
    }


    /**
     * <p>[概 要] 資産管理事業所名称(資産管理事業所)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNmSisnJgsh 資産管理事業所名称(資産管理事業所)
     */
    public void setSisnjgshNmSisnJgsh(String newSisnjgshNmSisnJgsh) {

        sisnjgshNmSisnJgsh = newSisnjgshNmSisnJgsh;
    }


    /**
     * <p>[概 要] リレー制御有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リレー制御有無フラグ
     */
    public int getRelayFlg() {

        return relayFlg;
    }


    /**
     * <p>[概 要] リレー制御有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelayFlg リレー制御有無フラグ
     */
    public void setRelayFlg(int newRelayFlg) {

        relayFlg = newRelayFlg;
    }


    /**
     * <p>[概 要] 制御設備グループＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御設備グループＣＤ
     */
    public int getSeigyoGrpCd() {

        return seigyoGrpCd;
    }


    /**
     * <p>[概 要] 制御設備グループＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoGrpCd 制御設備グループＣＤ
     */
    public void setSeigyoGrpCd(int newSeigyoGrpCd) {

        seigyoGrpCd = newSeigyoGrpCd;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
     * @return ビル特異情報有無フラグ
     */
    public int getBillTokuiUmFlg() {
        return billTokuiUmFlg;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
     * @param newBillTokuiUmFlg ビル特異情報有無フラグ
     */
    public void setBillTokuiUmFlg(int newBillTokuiUmFlg) {
        billTokuiUmFlg = newBillTokuiUmFlg;
    }

    /**
     * <p>[概 要] 設備特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
     * @return 設備特異情報有無フラグ
     */
    public int getSotiTokuiUmFlg() {
        return sotiTokuiUmFlg;
    }

    /**
     * <p>[概 要] 設備特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
     * @param newSotiTokuiUmFlg 設備特異情報有無フラグ
     */
    public void setSotiTokuiUmFlg(int newSotiTokuiUmFlg) {
        sotiTokuiUmFlg = newSotiTokuiUmFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index インデックス
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();
        sb.append("sitenCdKikiBill[" + index + "] = ");
        sb.append(sitenCdKikiBill);
        sb.append(", eigyoCdKikiBill[" + index + "] = ");
        sb.append(eigyoCdKikiBill);
        sb.append(", scCdKikiBill[" + index + "] = ");
        sb.append(scCdKikiBill);
        sb.append(", billIdKikiBill[" + index + "] = ");
        sb.append(billIdKikiBill);
        sb.append(", billNmKikiBill[" + index + "] = ");
        sb.append(billNmKikiBill);
        sb.append(", billKnmKikiBill[" + index + "] = ");
        sb.append(billKnmKikiBill);
        sb.append(", blrankCdKikiBill[" + index + "] = ");
        sb.append(blrankCdKikiBill);
        sb.append(", sisnkaiCdKikiBill[" + index + "] = ");
        sb.append(sisnkaiCdKikiBill);
        sb.append(", sitenNmSiten[" + index + "] = ");
        sb.append(sitenNmSiten);
        sb.append(", eigyoNmEigyo[" + index + "] = ");
        sb.append(eigyoNmEigyo);
        sb.append(", scNmSc[" + index + "] = ");
        sb.append(scNmSc);
        sb.append(", sisnkaiNmSisnKaiA[" + index + "] = ");
        sb.append(sisnkaiNmSisnKaiA);
        sb.append(", sisnkaiNmSisnKaiB[" + index + "] = ");
        sb.append(sisnkaiNmSisnKaiB);
        sb.append(", blrankNmMultipurpCode[" + index + "] = ");
        sb.append(blrankNmMultipurpCode);
        sb.append(", sotiIdSoti[" + index + "] = ");
        sb.append(sotiIdSoti);
        sb.append(", sotNm1Soti[" + index + "] = ");
        sb.append(sotNm1Soti);
        sb.append(", sotNm2Soti[" + index + "] = ");
        sb.append(sotNm2Soti);
        sb.append(", gokiSoti[" + index + "] = ");
        sb.append(gokiSoti);
        sb.append(", kikiCdSoti[" + index + "] = ");
        sb.append(kikiCdSoti);
        sb.append(", sotikbnCdSoti[" + index + "] = ");
        sb.append(sotikbnCdSoti);
        sb.append(", floorCdSoti[" + index + "] = ");
        sb.append(floorCdSoti);
        sb.append(", sotignCdSoti[" + index + "] = ");
        sb.append(sotignCdSoti);
        sb.append(", sisnkaiCdSoti[" + index + "] = ");
        sb.append(sisnkaiCdSoti);
        sb.append(", sisnjgshCdSoti[" + index + "] = ");
        sb.append(sisnjgshCdSoti);
        sb.append(", sotiIfCdSoti[" + index + "] = ");
        sb.append(sotiIfCdSoti);
        sb.append(", floorNmStFoor[" + index + "] = ");
        sb.append(floorNmStFoor);
        sb.append(", sotignNmSotign[" + index + "] = ");
        sb.append(sotignNmSotign);
        sb.append(", sisnjgshNmSisnJgsh[" + index + "] = ");
        sb.append(sisnjgshNmSisnJgsh);
        sb.append(", relayFlg[" + index + "] = ");
        sb.append(relayFlg);
        sb.append(", seigyoGrpCd[" + index + "] = ");
        sb.append(seigyoGrpCd);
        // v3_2-365 追加開始
        sb.append(", billTokuiUmFlg[" + index + "] = ");
        sb.append(billTokuiUmFlg);
        sb.append(", sotiTokuiUmFlg[" + index + "] = ");
        sb.append(sotiTokuiUmFlg);
        // v3_2-365 追加終了
        return sb.toString();
    }

}

/*
 * $Log: BillEquipRelInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

