package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl.IGeneralEquipRemoteCtrlReceParamCP;
import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.macsairconremotectrl.IMACSAirconRemoteCtrlReceParamCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 一般設備遠隔制御画面、ＭＡＣＳ空調遠隔制御画面起動時の
 *            引渡パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class RemoteCtrlSetupDelivParamCP implements
                IGeneralEquipRemoteCtrlReceParamCP,
                IMACSAirconRemoteCtrlReceParamCP, Cloneable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupDelivParamCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ＭＡＣＳ装置判定区分のコード（ＭＡＣＳⅢ）を表します。
     */
    public static final String MACS_EQUIP_KBN_MACS_3 = "3";

    /**
     * ＭＡＣＳ装置判定区分のコード（ＭＡＣＳⅣ）を表します。
     */
    public static final String MACS_EQUIP_KBN_MACS_4 = "4";

    /**
     * バーコード番号です。
     */
    private String barcodeNum;

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * 制御用ユーザＩＤです。
     */
    private String ctrlUserId;

    /**
     * 制御用会社名称です。
     */
    private String ctrlCompNm;

    /**
     * 制御用部署名称です。
     */
    private String ctrlUserBumnNm;

    /**
     * 制御用担当者名称です。
     */
    private String ctrlUserNm;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 機器品名ＣＤです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * エリアＣＤ（ブロック支店ＣＤ）です。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * エリア名称（ブロック支店名称）です。
     */
    private String sitenNm;

    /**
     * 県域名称（県域支店名称）です。
     */
    private String eigyoNm;

    /**
     * 県域ＣＤ（県域支店ＣＤ）です。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * ビル読み仮名称です。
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
     * 資産管理会社名称（ビル）です。
     */
    private String sisnkaiNm1;

    /**
     * 資産管理会社ＣＤ（ビル）です。
     */
    private int sisnkaiCd1 = NullValueConstants.INT_NULL;

    /**
     * 設備群名称（装置群名称）です。
     */
    private String sotignNm;

    /**
     * 設備群ＣＤ（装置群ＣＤ）です。
     */
    private int sotignCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称（設備）です。
     */
    private String sisnkaiNm2;

    /**
     * 資産管理会社ＣＤ（設備）です。
     */
    private int sisnkaiCd2 = NullValueConstants.INT_NULL;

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
     * 装置区分ＣＤです。
     */
    private int sotikbnCd = NullValueConstants.INT_NULL;

    /**
     * ＭＡＣＳ装置判定区分のコードです。
     */
    private String macsEquipKbn;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp 遠隔制御設定画面起動引継ぎパラメータ
     */
    public RemoteCtrlSetupDelivParamCP(IRemoteCtrlSetupReceParamCP cp) {

        if (cp != null) {
            ctrlUserId = cp.getCtrlUserId();
            ctrlCompNm = cp.getCtrlCompNm();
            ctrlUserBumnNm = cp.getCtrlUserBumnNm();
            ctrlUserNm = cp.getCtrlUserNm();
        }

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
     * <p>[概 要] ビル読み仮名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称
     */
    public String getBillKnm() {

        return billKnm;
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
     * <p>[概 要] ビルランクＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public int getBlrankCd() {

        return blrankCd;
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
     * <p>[概 要] 制御用会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用会社名称
     */
    public String getCtrlCompNm() {

        return ctrlCompNm;
    }


    /**
     * <p>[概 要] 制御用部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用部署名称
     */
    public String getCtrlUserBumnNm() {

        return ctrlUserBumnNm;
    }


    /**
     * <p>[概 要] 制御用ユーザＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用ユーザＩＤ
     */
    public String getCtrlUserId() {

        return ctrlUserId;
    }


    /**
     * <p>[概 要] 制御用担当者名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用担当者名称
     */
    public String getCtrlUserNm() {

        return ctrlUserNm;
    }


    /**
     * <p>[概 要] 県域ＣＤ（県域支店ＣＤ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ＣＤ（県域支店ＣＤ）
     */
    public int getEigyoCd() {

        return eigyoCd;
    }


    /**
     * <p>[概 要] 県域名称（県域支店名称）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域名称（県域支店名称）
     */
    public String getEigyoNm() {

        return eigyoNm;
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
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {

        return floorNm;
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
     * <p>[概 要] 機器品名ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    public long getKikiCd() {

        return kikiCd;
    }


    /**
     * <p>[概 要] ＭＡＣＳ装置判定区分のコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＡＣＳ装置判定区分のコード
     */
    public String getMacsEquipKbn() {

        return macsEquipKbn;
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
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {

        return scCd;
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
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（ビル）
     */
    public int getSisnkaiCd1() {

        return sisnkaiCd1;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤ（設備）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（設備）
     */
    public int getSisnkaiCd2() {

        return sisnkaiCd2;
    }


    /**
     * <p>[概 要] 資産管理会社名称（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル）
     */
    public String getSisnkaiNm1() {

        return sisnkaiNm1;
    }


    /**
     * <p>[概 要] 資産管理会社名称（設備）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（設備）
     */
    public String getSisnkaiNm2() {

        return sisnkaiNm2;
    }


    /**
     * <p>[概 要] エリアＣＤ（ブロック支店ＣＤ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアＣＤ（ブロック支店ＣＤ）
     */
    public int getSitenCd() {

        return sitenCd;
    }


    /**
     * <p>[概 要] エリア名称（ブロック支店名称）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリア名称（ブロック支店名称）
     */
    public String getSitenNm() {

        return sitenNm;
    }


    /**
     * <p>[概 要] 設備群ＣＤ（装置群ＣＤ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群ＣＤ（装置群ＣＤ）
     */
    public int getSotignCd() {

        return sotignCd;
    }


    /**
     * <p>[概 要] 設備群名称（装置群名称）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群名称（装置群名称）
     */
    public String getSotignNm() {

        return sotignNm;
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
     * <p>[概 要] 装置区分ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分ＣＤ
     */
    public int getSotikbnCd() {

        return sotikbnCd;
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
     * <p>[概 要] 監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public String getSotNm2() {

        return sotNm2;
    }


    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {

        this.billId = newBillId;
    }


    /**
     * <p>[概 要] ビル読み仮名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名称
     */
    public void setBillKnm(String newBillKnm) {

        this.billKnm = newBillKnm;
    }


    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {

        this.billNm = newBillNm;
    }


    /**
     * <p>[概 要] ビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクＣＤ
     */
    public void setBlrankCd(int newBlrankCd) {

        this.blrankCd = newBlrankCd;
    }


    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankNm ビルランク名称
     */
    public void setBlrankNm(String newBlrankNm) {

        this.blrankNm = newBlrankNm;
    }


    /**
     * <p>[概 要] 県域ＣＤ（県域支店ＣＤ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域ＣＤ（県域支店ＣＤ）
     */
    public void setEigyoCd(int newEigyoCd) {

        this.eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] 県域名称（県域支店名称）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域名称（県域支店名称）
     */
    public void setEigyoNm(String newEigyoNm) {

        this.eigyoNm = newEigyoNm;
    }


    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {

        this.floorCd = newFloorCd;
    }


    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {

        this.floorNm = newFloorNm;
    }


    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {

        this.goki = newGoki;
    }


    /**
     * <p>[概 要] 機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名ＣＤ
     */
    public void setKikiCd(long newKikiCd) {

        this.kikiCd = newKikiCd;
    }


    /**
     * <p>[概 要] ＭＡＣＳ装置判定区分のコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsEquipKbn ＭＡＣＳ装置判定区分のコード
     */
    public void setMacsEquipKbn(String newMacsEquipKbn) {

        macsEquipKbn = newMacsEquipKbn;
    }


    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpssbtCd 東西ＯＰＣ識別ＣＤ（ビル）
     */
    public void setOpssbtCd(int newOpssbtCd) {

        opssbtCd = newOpssbtCd;
    }


    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {

        this.scCd = newScCd;
    }


    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {

        this.scNm = newScNm;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd1 資産管理会社ＣＤ（ビル）
     */
    public void setSisnkaiCd1(int newSisnkaiCd1) {

        this.sisnkaiCd1 = newSisnkaiCd1;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤ（設備）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd2 資産管理会社ＣＤ（設備）
     */
    public void setSisnkaiCd2(int newSisnkaiCd2) {

        this.sisnkaiCd2 = newSisnkaiCd2;
    }


    /**
     * <p>[概 要] 資産管理会社名称（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm1 資産管理会社名称（ビル）
     */
    public void setSisnkaiNm1(String newSisnkaiNm1) {

        this.sisnkaiNm1 = newSisnkaiNm1;
    }


    /**
     * <p>[概 要] 資産管理会社名称（設備）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm2 資産管理会社名称（設備）
     */
    public void setSisnkaiNm2(String newSisnkaiNm2) {

        this.sisnkaiNm2 = newSisnkaiNm2;
    }


    /**
     * <p>[概 要] エリアＣＤ（ブロック支店ＣＤ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd エリアＣＤ（ブロック支店ＣＤ）
     */
    public void setSitenCd(int newSitenCd) {

        this.sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] エリア名称（ブロック支店名称）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm エリア名称（ブロック支店名称）
     */
    public void setSitenNm(String newSitenNm) {

        this.sitenNm = newSitenNm;
    }


    /**
     * <p>[概 要] 設備群ＣＤ（装置群ＣＤ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCd 設備群ＣＤ（装置群ＣＤ）
     */
    public void setSotignCd(int newSotignCd) {

        this.sotignCd = newSotignCd;
    }


    /**
     * <p>[概 要] 設備群名称（装置群名称）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignNm 設備群名称（装置群名称）
     */
    public void setSotignNm(String newSotignNm) {

        this.sotignNm = newSotignNm;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {

        this.sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 装置区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCd 装置区分ＣＤ
     */
    public void setSotikbnCd(int newSotikbnCd) {

        this.sotikbnCd = newSotikbnCd;
    }


    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称（共有）
     */
    public void setSotNm1(String newSotNm1) {

        this.sotNm1 = newSotNm1;
    }


    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称（個別）
     */
    public void setSotNm2(String newSotNm2) {

        this.sotNm2 = newSotNm2;
    }


    /**
     * <p>[概 要] バーコード番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バーコード番号
     */
    public String getBarcodeNum() {

        return barcodeNum;
    }


    /**
     * <p>[概 要] バーコード番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBarcodeNum バーコード番号
     */
    public void setBarcodeNum(String newBarcodeNum) {

        barcodeNum = newBarcodeNum;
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

        sb.append("opssbtCd = ");
        sb.append(opssbtCd);
        sb.append(", ctrlUserId = ");
        sb.append(ctrlUserId);
        sb.append(", ctrlCompNm = ");
        sb.append(ctrlCompNm);
        sb.append(", ctrlUserBumnNm = ");
        sb.append(ctrlUserBumnNm);
        sb.append(", ctrlUserNm = ");
        sb.append(ctrlUserNm);
        // 監視装置ＩＤ
        sb.append(", sotiId = ");
        sb.append(sotiId);
        // 機器品名ＣＤ
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        // エリア名称（ブロック支店名称）
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        // エリアＣＤ（ブロック支店ＣＤ）
        sb.append(", sitenCd = ");
        sb.append(sitenCd);

        // 県域名称（県域支店名称）
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        // 県域ＣＤ（県域支店ＣＤ）
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);

        // サービスセンタ名称
        sb.append(", scNm = ");
        sb.append(scNm);
        // サービスセンタＣＤ
        sb.append(", scCd = ");
        sb.append(scCd);
        // ビル名称
        sb.append(", billNm = ");
        sb.append(billNm);
        // ビルＩＤ
        sb.append(", billId = ");
        sb.append(billId);

        // ビル読み仮名称
        sb.append(", billKnm = ");
        sb.append(billKnm);
        // ビルランクＣＤ
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        // ビルランク名称
        sb.append(", blrankNm = ");
        sb.append(blrankNm);
        // 資産管理会社名称（ビル）
        sb.append(", sisnkaiNm1 = ");
        sb.append(sisnkaiNm1);
        // 資産管理会社ＣＤ（ビル）
        sb.append(", sisnkaiCd1 = ");
        sb.append(sisnkaiCd1);
        // 設備群名称（装置群名称）
        sb.append(", sotignNm = ");
        sb.append(sotignNm);
        // 設備群ＣＤ（装置群ＣＤ）
        sb.append(", sotignCd = ");
        sb.append(sotignCd);
        // 設置フロア名称
        sb.append(", floorNm = ");
        sb.append(floorNm);
        // 設置フロアＣＤ
        sb.append(", floorCd = ");
        sb.append(floorCd);
        // 資産管理会社名称（設備）
        sb.append(", sisnkaiNm2 = ");
        sb.append(sisnkaiNm2);
        // 資産管理会社ＣＤ（設備）
        sb.append(", sisnkaiCd2 = ");
        sb.append(sisnkaiCd2);
        // 監視装置名称（共有）
        sb.append(", sotNm1 = ");
        sb.append(sotNm1);
        // 監視装置名称（個別）
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        // 号器
        sb.append(", goki = ");
        sb.append(goki);
        // 装置区分ＣＤ
        sb.append(", sotikbnCd = ");
        sb.append(sotikbnCd);
        // バーコード番号
        sb.append(", barcodeNum = ");
        sb.append(barcodeNum);
        // ＭＡＣＳ装置判定区分のコード
        sb.append(", macsEquipKbn = ");
        sb.append(macsEquipKbn);

        return new String(sb);
    }

}

/*
 * $Log: RemoteCtrlSetupDelivParamCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */