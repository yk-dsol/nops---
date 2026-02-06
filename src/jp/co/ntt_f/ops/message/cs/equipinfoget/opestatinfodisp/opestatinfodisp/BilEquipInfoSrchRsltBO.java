package jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.math.BigDecimal;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル・設備情報検索結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class BilEquipInfoSrchRsltBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilEquipInfoSrchRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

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
     * ビル資産管理会社ＣＤです。
     */
    private int bilSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ビル資産管理会社名称です。
     */
    private String bilSisnkaiNm;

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
     * ビルランクです。
     */
    private String blrankNm;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 機器品名ＣＤです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 設備Ｉ／Ｆ種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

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
     * 装置群ＣＤです。
     */
    private int sotignCd = NullValueConstants.INT_NULL;

    /**
     * 装置群名称です。
     */
    private String sotignNm;

    /**
     * 設備資産管理会社ＣＤです。
     */
    private int equipSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 設備資産管理会社名称です。
     */
    private String equipSisnkaiNm;

    /**
     * 設備資産管理事業所ＣＤです。
     */
    private int equipSisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 設備資産管理事業所名称です。
     */
    private String equipSisnjgshNm;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BilEquipInfoSrchRsltBO() {

    }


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
    public void setSitenCd(BigDecimal newSitenCd) {

        if (newSitenCd != null) {
            sitenCd = newSitenCd.intValue();
        } else {
            sitenCd = NullValueConstants.INT_NULL;
        }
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
    public void setEigyoCd(BigDecimal newEigyoCd) {

        if (newEigyoCd != null) {
            eigyoCd = newEigyoCd.intValue();
        } else {
            eigyoCd = NullValueConstants.INT_NULL;
        }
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
    public void setScCd(BigDecimal newScCd) {

        if (newScCd != null) {
            scCd = newScCd.intValue();
        } else {
            scCd = NullValueConstants.INT_NULL;
        }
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
     * <p>[概 要] ビル資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社ＣＤ
     */
    public int getBilSisnkaiCd() {
        return bilSisnkaiCd;
    }


    /**
     * <p>[概 要] ビル資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilSisnkaiCd ビル資産管理会社ＣＤ
     */
    public void setBilSisnkaiCd(BigDecimal newBilSisnkaiCd) {

        if (newBilSisnkaiCd != null) {
            bilSisnkaiCd = newBilSisnkaiCd.intValue();
        } else {
            bilSisnkaiCd = NullValueConstants.INT_NULL;
        }
    }


    /**
     * <p>[概 要] ビル資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社名称
     */
    public String getBilSisnkaiNm() {
        return bilSisnkaiNm;
    }


    /**
     * <p>[概 要] ビル資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilSisnkaiNm ビル資産管理会社名称
     */
    public void setBilSisnkaiNm(String newBilSisnkaiNm) {
        bilSisnkaiNm = newBilSisnkaiNm;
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
    public void setBlrankCd(BigDecimal newBlrankCd) {

        if (newBlrankCd != null) {
            blrankCd = newBlrankCd.intValue();
        } else {
            blrankCd = NullValueConstants.INT_NULL;
        }
    }


    /**
     * <p>[概 要] ビルランクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク
     */
    public String getBlrankNm() {
        return blrankNm;
    }


    /**
     * <p>[概 要] ビルランクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankNm ビルランク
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
     * <p>[概 要] 機器品名ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    public long getKikiCd() {
        return kikiCd;
    }


    /**
     * <p>[概 要] 機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名ＣＤ
     */
    public void setKikiCd(BigDecimal newKikiCd) {

        if (newKikiCd != null) {
            kikiCd = newKikiCd.longValue();
        } else {
            kikiCd = NullValueConstants.LONG_NULL;
        }
    }


    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備Ｉ／Ｆ種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }


    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備Ｉ／Ｆ種別
     */
    public void setSotiIfCd(BigDecimal newSotiIfCd) {

        if (newSotiIfCd != null) {
            sotiIfCd = newSotiIfCd.intValue();
        } else {
            sotiIfCd = NullValueConstants.INT_NULL;
        }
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
    public void setFloorCd(BigDecimal newFloorCd) {

        if (newFloorCd != null) {
            floorCd = newFloorCd.intValue();
        } else {
            floorCd = NullValueConstants.INT_NULL;
        }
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
    public void setGoki(BigDecimal newGoki) {

        if (newGoki != null) {
            goki = newGoki.intValue();
        } else {
            goki = NullValueConstants.INT_NULL;
        }
    }


    /**
     * <p>[概 要] 装置群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群ＣＤ
     */
    public int getSotignCd() {
        return sotignCd;
    }


    /**
     * <p>[概 要] 装置群ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCd 装置群ＣＤ
     */
    public void setSotignCd(BigDecimal newSotignCd) {

        if (newSotignCd != null) {
            sotignCd = newSotignCd.intValue();
        } else {
            sotignCd = NullValueConstants.INT_NULL;
        }
    }


    /**
     * <p>[概 要] 装置群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群名称
     */
    public String getSotignNm() {
        return sotignNm;
    }


    /**
     * <p>[概 要] 装置群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignNm 装置群名称
     */
    public void setSotignNm(String newSotignNm) {
        sotignNm = newSotignNm;
    }


    /**
     * <p>[概 要] 設備資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社ＣＤ
     */
    public int getEquipSisnkaiCd() {
        return equipSisnkaiCd;
    }


    /**
     * <p>[概 要] 設備資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipSisnkaiCd 設備資産管理会社ＣＤ
     */
    public void setEquipSisnkaiCd(BigDecimal newEquipSisnkaiCd) {

        if (newEquipSisnkaiCd != null) {
            equipSisnkaiCd = newEquipSisnkaiCd.intValue();
        } else {
            equipSisnkaiCd = NullValueConstants.INT_NULL;
        }
    }


    /**
     * <p>[概 要] 設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社名称
     */
    public String getEquipSisnkaiNm() {
        return equipSisnkaiNm;
    }


    /**
     * <p>[概 要] 設備資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipSisnkaiNm 設備資産管理会社名称
     */
    public void setEquipSisnkaiNm(String newEquipSisnkaiNm) {
        equipSisnkaiNm = newEquipSisnkaiNm;
    }


    /**
     * <p>[概 要] 設備資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理事業所ＣＤ
     */
    public int getEquipSisnjgshCd() {
        return equipSisnjgshCd;
    }


    /**
     * <p>[概 要] 設備資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipSisnjgshCd 設備資産管理事業所ＣＤ
     */
    public void setEquipSisnjgshCd(BigDecimal newEquipSisnjgshCd) {

        if (newEquipSisnjgshCd != null) {
            equipSisnjgshCd = newEquipSisnjgshCd.intValue();
        } else {
            equipSisnjgshCd = NullValueConstants.INT_NULL;
        }
    }


    /**
     * <p>[概 要] 設備資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理事業所名称
     */
    public String getEquipSisnjgshNm() {
        return equipSisnjgshNm;
    }


    /**
     * <p>[概 要] 設備資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipSisnjgshNm 設備資産管理事業所名称
     */
    public void setEquipSisnjgshNm(String newEquipSisnjgshNm) {
        equipSisnjgshNm = newEquipSisnjgshNm;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(" sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", bilSisnkaiCd = ");
        sb.append(bilSisnkaiCd);
        sb.append(", bilSisnkaiNm = ");
        sb.append(bilSisnkaiNm);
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
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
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
        sb.append(", sotignCd = ");
        sb.append(sotignCd);
        sb.append(", sotignNm = ");
        sb.append(sotignNm);
        sb.append(", equipSisnkaiCd = ");
        sb.append(equipSisnkaiCd);
        sb.append(", equipSisnkaiNm = ");
        sb.append(equipSisnkaiNm);
        sb.append(", equipSisnjgshCd = ");
        sb.append(equipSisnjgshCd);
        sb.append(", equipSisnjgshNm = ");
        sb.append(equipSisnjgshNm);

        return sb.toString();

    }

}

/*
 * $Log: BilEquipInfoSrchRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */