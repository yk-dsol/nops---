package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup;

import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.gui.menu.ISupportInfoSearchCondSetupCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 対応情報検索設定一覧の画面間パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/4/10  CWK2-0053 SI4 対応。
 *              2026/02/02 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2026 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 遠藤 充浩
 * @author 2006/4/10 山中 泉 CWK2-0053 SI4 バグ修正
 * @author 2026/02/02 金 スヒョン IV-V1-2-3 変更
 */
// IV-V1-2-3 変更行
//public class SupportInfoSearchCondSetupCP{
public class SupportInfoSearchCondSetupCP implements ISupportInfoSearchCondSetupCP{
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";
    
    // IV-V1-2-3 追加行
    /**
     * 外部システムを URL 起動処理の例外及びエラーを通知する対象です。
     */
    private IExternalSystemUrlCallBack externalSystemUrlCallBack;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /** 情報区分ＣＤです。 */
    private int johokbnCd = NullValueConstants.INT_NULL;

    /** ブロック支店ＣＤです。 */
    private int sitenCd = NullValueConstants.INT_NULL;

    /** ブロック支店名称です。 */
    private String sitenNm = null;

    /** 県域支店ＣＤです。 */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /** 県域支店名称です。 */
    private String eigyoNm = null;

    /** サービスセンタＣＤです。 */
    private int scCd = NullValueConstants.INT_NULL;

    /** サービスセンタ名称です。 */
    private String scNm = null;

    /** ビルＩＤです。 */
    private String billId = null;

    /** ビル名称（混在）です。 */
    private String billTaNm = null;

    /** 設置フロアＣＤです。 */
    private int floorCd = NullValueConstants.INT_NULL;

    /** 設置フロア名称（混在）です。 */
    private String floorTaNm = null;

    /** 対応装置種別ＣＤです。 */
    private int taiouSotisbtCd = NullValueConstants.INT_NULL;

    /** 監視装置ＩＤです。 */
    private String sotiId = null;

    /** 対応装置名称。 */
    private String taiouSotNm = null;

    /** 監視装置名称（個別）です。 */
    private String sotNm2 = null;

    /** 号器です。 */
    private int goki = NullValueConstants.INT_NULL;

    /** 資産管理会社ＣＤ（装置・混在）です。 */
    private int sisnkaiSotaCd = NullValueConstants.INT_NULL;

    /** 資産管理会社名称（設備）です。 */
    private String sisnkaiNm = null;

    /** 資産管理事業所ＣＤです。 */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /** 資産管理事業所名称（設備）です。 */
    private String sisnjgshNm = null;

    // CWK2-0053 SI4 追加開始
    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;
    // CWK2-0053 SI4 追加終了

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
     * <p>[概 要] 情報区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分CD
     */
    public int getJohokbnCd() {
        return johokbnCd;
    }

    /**
     * <p>[概 要] 情報区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJohokbnCd 情報区分CD
     */
    public void setJohokbnCd(int newJohokbnCd) {
        this.johokbnCd = newJohokbnCd;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  ビル名称（混在）
     */
    public String getBillTaNm() {
        return billTaNm;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  県域支店ＣＤ
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  設置フロアＣＤ
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  設置フロア名称（混在）
     */
    public String getFloorTaNm() {
        return floorTaNm;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  号器
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  サービスセンタＣＤ
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  資産管理事業所ＣＤ
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所名称（設備）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  資産管理事業所名称（設備）
     */
    public String getSisnjgshNm() {
        return sisnjgshNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（設備）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  資産管理会社名称（設備）
     */
    public String getSisnkaiNm() {
        return sisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  資産管理会社ＣＤ（装置・混在）
     */
     public int getSisnkaiSotaCd() {
        return sisnkaiSotaCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  ブロック支店ＣＤ
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  ブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  監視装置名称（個別）
     */
    public String getSotNm2() {
        return sotNm2;
    }

    /**
     * <p>[概 要] 対応装置種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  対応装置種別ＣＤ
     */
    public int getTaiouSotisbtCd() {
        return taiouSotisbtCd;
    }

    /**
     * <p>[概 要] 対応装置名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  対応装置名称
     */
    public String getTaiouSotNm() {
        return taiouSotNm;
    }

    // CWK2-0053 SI4 追加開始
    /**
    * <p>[概 要] 警報IDを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return keihoId
    */
   public long getKeihoId() {
       return keihoId;
   }
   // CWK2-0053 SI4 追加開始

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId  ビルＩＤ
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTaNm  ビル名称（混在）
     */
    public void setBillTaNm(String newBillTaNm) {
        billTaNm = newBillTaNm;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd  県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm  県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd  設置フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorTaNm  設置フロア名称（混在）
     */
    public void setFloorTaNm(String newFloorTaNm) {
        floorTaNm = newFloorTaNm;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki  号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd  サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm  サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd  資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所名称（設備）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNm  資産管理事業所名称（設備）
     */
    public void setSisnjgshNm(String newSisnjgshNm) {
        sisnjgshNm = newSisnjgshNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（設備）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm  資産管理会社名称（設備）
     */
    public void setSisnkaiNm(String newSisnkaiNm) {
        sisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSotaCd  資産管理会社ＣＤ（装置・混在）
     */
    public void setSisnkaiSotaCd(int newSisnkaiSotaCd) {
        sisnkaiSotaCd = newSisnkaiSotaCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd  ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm  ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId  監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2  監視装置名称（個別）
     */
    public void setSotNm2(String newSotNm2) {
        sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 対応装置種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotisbtCd  対応装置種別ＣＤ
     */
    public void setTaiouSotisbtCd(int newTaiouSotisbtCd) {
        taiouSotisbtCd = newTaiouSotisbtCd;
    }

    /**
     * <p>[概 要] 対応装置名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotNm  対応装置名称
     */
    public void setTaiouSotNm(String newTaiouSotNm) {
        taiouSotNm = newTaiouSotNm;
    }

    // CWK2-0053 SI4 追加開始
    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }
    // CWK2-0053 SI4 追加終了

    /**
      * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
      * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 文字列
      */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("opcSbtCd=" + opcSbtCd + ",");               // 東西OPC識別CD
        sb.append("sitenCd=" + sitenCd + ",");                 // ブロック支店ＣＤ
        sb.append("sitenNm=" + sitenNm + ",");                 // ブロック支店名称
        sb.append("eigyoCd=" + eigyoCd + ",");                 // 県域支店ＣＤ
        sb.append("eigyoNm=" + eigyoNm + ",");                 // 県域支店名称
        sb.append("scCd=" + scCd + ",");                       // サービスセンタＣＤ
        sb.append("scNm=" + scNm + ",");                       // サービスセンタ名称
        sb.append("billId=" + billId + ",");                   // ビルＩＤ
        sb.append("billTaNm=" + billTaNm + ",");               // ビル名称（混在）
        sb.append("floorCd=" + floorCd + ",");                 // 設置フロアＣＤ
        sb.append("floorTaNm=" + floorTaNm + ",");             // 設置フロア名称（混在）
        sb.append("taiouSotisbtCd=" + taiouSotisbtCd + ",");   // 対応装置種別ＣＤ
        sb.append("sotiId=" + sotiId + ",");                   // 監視装置ＩＤ
        sb.append("taiouSotNm=" + taiouSotNm + ",");           // 対応装置名称
        sb.append("sotNm2=" + sotNm2 + ",");                   // 監視装置名称（個別）
        sb.append("goki=" + goki + ",");                       // 号器
        sb.append("sisnkaiSotaCd=" + sisnkaiSotaCd + ",");     // 資産管理会社ＣＤ（装置・混在）
        sb.append("sisnkaiNm=" + sisnkaiNm + ",");             // 資産管理会社名称（設備）
        sb.append("sisnjgshCd=" + sisnjgshCd + ",");           // 資産管理事業所ＣＤ
        sb.append("sisnjgshNm=" + sisnjgshNm);                 // 資産管理事業所名称（設備）
        // CWK2-0053 SI4 追加開始
        sb.append("keihoId=" + keihoId);                       // 警報ID
        // CWK2-0053 SI4 追加終了

        return sb.toString();
     }

    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    public IExternalSystemUrlCallBack getExternalSystemUrlCallBack() {

        return externalSystemUrlCallBack;
    }


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExternalSystemUrlCallBack 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    public void setExternalSystemUrlCallBack(
                    IExternalSystemUrlCallBack newExternalSystemUrlCallBack) {

        externalSystemUrlCallBack = newExternalSystemUrlCallBack;
    }
    // IV-V1-2-3 追加終了
}

/*
 * $Log$
 */

