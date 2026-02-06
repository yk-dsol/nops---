package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
/**
 * <p>[概 要] 対応情報初期表示ビジネスオブジェクトクラスです。</p>
 * <p>[詳 細] 初期表示のためにＤＢから取得したコンポーネント情報を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class SupportEntryComboBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportEntryComboBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 資産管理事業所名称です。
     */
    public static final String SISNJGSH_NM = "A_SISNJGSH_NM";

    /**
     * 資産管理事業所CDです。
     */
    public static final String SISNJGSH_CD = "A_SISNJGSH_CD";

    /**
     * 資産管理会社名称です。
     */
    public static final String SISNKAI_NM = "A_SISNKAI_NM";

    /**
     * 資産管理会社CDです。
     */
    public static final String SISNKAI_CD = "A_SISNKAI_CD";

    /**
     * 資産管理会社業務拡フラグです。
     */
    public static final String GYK_FLG = "A_GYK_FLG";

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    public static final String OPSSBT_CD = "A_OPSSBT_CD";

    /**
     * ブロック支店ＣＤです。
     */
    public static final String SITEN_CD = "A_SITEN_CD";

    /**
     * ブロック支店名称です。
     */
    public static final String SITEN_NM = "A_SITEN_NM";

    /**
     * 県域支店名称です。
     */
    public static final String EIGYO_NM = "A_EIGYO_NM";

    /**
     * 県域支店ＣＤです。
     */
    public static final String EIGYO_CD = "A_EIGYO_CD";

    /**
     * サービスセンタＣＤです。
     */
    public static final String SC_CD = "A_SC_CD";

    /**
     * サービスセンタ名称です。
     */
    public static final String SC_NM = "A_SC_NM";

    /**
     * ビルＩＤです。
     */
    public static final String BILL_ID = "A_BILL_ID";

    /**
     * ビル名称です。
     */
    public static final String BILL_NM = "A_BILL_NM";

    /**
     * 設置フロア名称です。
     */
    public static final String FLOOR_NM = "A_FLOOR_NM";

    /**
     * 設置フロアCDです。
     */
    public static final String FLOOR_CD = "A_FLOOR_CD";

    /**
     * 監視設備共通名称です。
     */
    public static final String SOT_NM1 = "A_SOT_NM1";

    /**
     * 監視設備個人名称です。
     */
    public static final String SOT_NM2 = "A_SOT_NM2";

    /**
     * 号器です。
     */
    public static final String GOKI = "A_GOKI";

    /**
     * 監視装置IDです。
     */
    public static final String SOTI_ID = "A_SOTI_ID";

    /**
     * 情報種別名称です。
     */
    public static final String JOHOSBT_NM = "A_JOHOSBT_NM";

    /**
     * 情報種別ＣＤです。
     */
    public static final String JOHOSBT_CD = "A_JOHOSBT_CD";

    /**
     * 情報区分名称です。
     */
    public static final String JOHOKBN_NM = "A_JOHOKBN_NM";

    /**
     * 情報区分ＣＤです。
     */
    public static final String JOHOKBN_CD = "A_JOHOKBN_CD";

    /**
     * 対応優先名称です。
     */
    public static final String TAIOU_YUSEN_NM = "A_TAIOU_YUSEN_NM";

    /**
     * 対応優先ＣＤです。
     */
    public static final String TAIOU_YUSEN_CD = "A_TAIOU_YUSEN_CD";

    /**
     * 対応分類CDです。
     */
    public static final String TAIOUBUNRUI_CD = "A_TAIOUBUNRUI_CD";

    /**
     * 対応分類名称です。
     */
    public static final String TAIOUBUNRUI_NM = "A_TAIOUBUNRUI_NM";

    /**
     * 警報種別名称です。
     */
    public static final String KEIHOUSBT_NM = "A_KEIHOUSBT_NM";

    /**
     * 警報種別CDです。
     */
    public static final String KEIHOUSBT_CD = "A_KEIHOUSBT_CD";

    /**
     * 停電原因名称名称です。
     */
    public static final String TIDEN_GEIN = "A_TIDEN_GEIN";

    /**
     * 停電原因CDです。
     */
    public static final String TIDEN_GEIN_CD = "A_TIDEN_GEIN_CD";

    /**
     * ビル情報検索結果レコード保持リストです。
     */
    private List bilResultList = null;

    /**
     * エリア検索結果レコード保持リストです。
     */
    private List areaResultList = null;

    /**
     * 県域検索結果レコード保持リストです。
     */
    private List preRegResultList = null;

    /**
     * サービスセンタ検索結果レコード保持リストです。
     */
    private List servCntResultList = null;

    /**
     * 設備フロア検索結果レコード保持リストです。
     */
    private List floorCntResultList = null;

    /**
     * 設備情報検索結果レコード保持リストです。
     */
    private List setubiGoukiCntResultList = null;

    /**
     * 情報種別結果レコード保持リストです。
     */
    private List jyohoSbtResultList = null;

    /**
     * 情報区分結果レコード保持リストです。
     */
    private List jyohoKbnResultList = null;

    /**
     * 対応優先結果レコード保持リストです。
     */
    private List taiouUsenResultList = null;

    /**
     * 警報種別結果レコード保持リストです。
     */
    private List keihouSbtResultList = null;

    /**
     * 対応分類結果レコード保持リストです。
     */
    private List taiouBnriResultList = null;

    /**
     * 資産管理会社結果レコード保持リストです。
     */
    private List sisanKResultList = null;

    /**
     * 資産管理事業所結果レコード保持リストです。
     */
    private List sisanJResultList = null;

    /**
     * 停電原因情報検索結果レコード保持リストです。
     */
    private List teidenResultList = null;

    /**
     * 対応区分リストです。
     */
    private List supportTypeList;

    /**
     * 連絡手段リストです。
     */
    private List contactMethodList;

    /**
     * 連絡結果リストです。
     */
    private List contactResultList;

    /**
     * NG要因リストです。
     */
    private List nGFactorList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportEntryComboBO() {
        super();
    }

    /**
     * <p>[概 要] エリア検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult エリア情報検索結果
     */
    public void setAreaResultList(List newResult) {
        areaResultList = newResult;
    }

    /**
     * <p>[概 要] エリア情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリア情報検索結果
     */
    public List getAreaResultList() {
        return areaResultList;
    }

    /**
     * <p>[概 要] 県域情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 県域情報検索結果
     */
    public void setPreRegResultList(List newResult) {
        preRegResultList = newResult;
    }

    /**
     * <p>[概 要] 県域情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域情報検索結果
     */
    public List getPreRegResultList() {
        return preRegResultList;
    }

    /**
    * <p>[概 要] サービスセンタ情報検索結果を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newResult サービスセンタ情報検索結果
    */
   public void setServCntResultList(List newResult) {
       servCntResultList = newResult;
   }

    /**
     * <p>[概 要] サービスセンタ情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ情報検索結果
     */
    public List getServCntResultList() {
        return servCntResultList;
    }

    /**
     * <p>[概 要] 設置フロア検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設置フロア検索結果
     */
    public void setFloorCntResultList(List newResult) {
        floorCntResultList = newResult;
    }

    /**
     * <p>[概 要] 設置フロア検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア検索結果
     */
    public List getFloorCntResultList() {
        return floorCntResultList;
    }

    /**
     * <p>[概 要] 設備号器名称情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設備号器名称情報検索結果
     */
    public void setSetubiGoukiCntResultList(List newResult) {
        setubiGoukiCntResultList = newResult;
    }

    /**
     * <p>[概 要] 設備号器名称情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備号器名称情報検索結果
     */
    public List getSetubiGoukiCntResultList() {
        return setubiGoukiCntResultList;
    }

    /**
     * <p>[概 要] ビル情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult ビル情報検索結果
     */
    public void setBillCntResultList(List newResult) {
        bilResultList = newResult;
    }

    /**
     * <p>[概 要] ビル情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報検索結果
     */
    public List getBillCntResultList() {
        return bilResultList;
    }

    /**
     * <p>[概 要] 情報種別検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 情報種別検索結果
     */
    public void setJyohoSbtResultList(List newResult) {
        jyohoSbtResultList = newResult;
    }

    /**
     * <p>[概 要] 情報種別検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別検索結果
     */
    public List getJyohoSbtResultList() {
        return jyohoSbtResultList;
    }

    /**
     * <p>[概 要] 情報区分検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 情報区分検索結果
     */
    public void setJyohoKbnResultList(List newResult) {
        jyohoKbnResultList = newResult;
    }

    /**
     * <p>[概 要] 情報区分検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分検索結果
     */
    public List getJyohoKbnResultList() {
        return jyohoKbnResultList;
    }

    /**
     * <p>[概 要] 対応優先検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 対応優先検索結果
     */
    public void setTaiouUsenResultList(List newResult) {
        taiouUsenResultList = newResult;
    }

    /**
     * <p>[概 要] 対応優先検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先検索結果
     */
    public List getTaiouUsenResultList() {
        return taiouUsenResultList;
    }

    /**
     * <p>[概 要] 警報種別検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 警報種別検索結果
     */
    public void setKeihouSbtResultList(List newResult) {
        keihouSbtResultList = newResult;
    }

    /**
     * <p>[概 要] 警報種別検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別検索結果
     */
    public List getKeihouSbtResultList() {
        return keihouSbtResultList;
    }

    /**
     * <p>[概 要] 対応分類検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 対応分類検索結果
     */
    public void setTaiouBnriResultList(List newResult) {
        taiouBnriResultList = newResult;
    }

    /**
     * <p>[概 要] 対応分類検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類検索結果
     */
    public List getTaiouBnriResultList() {
        return taiouBnriResultList;
    }

    /**
     * <p>[概 要] 資産管理会社検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 資産管理会社検索結果
     */
    public void setSisanKResultList(List newResult) {
        sisanKResultList = newResult;
    }

    /**
     * <p>[概 要] 資産管理会社検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社検索結果
     */
    public List getSisanKResultList() {
        return sisanKResultList;
    }

    /**
     * <p>[概 要] 資産管理事業所検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 資産管理事業所検索結果
     */
    public void setSisanJResultList(List newResult) {
        sisanJResultList = newResult;
    }

    /**
     * <p>[概 要] 資産管理事業所検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所検索結果
     */
    public List getSisanJResultList() {
        return sisanJResultList;
    }

    /**
     * <p>[概 要] 停電原因情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 停電原因情報検索結果
     */
    public void setTeidenResultList(List newResult) {
        teidenResultList = newResult;
    }

    /**
     * <p>[概 要] 停電原因情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因情報検索結果
     */
    public List getTeidenResultList() {
        return teidenResultList;
    }

    /**
     * <p>[概 要] 対応区分リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応区分リスト
     */
    public List getSupportTypeList() {
        return supportTypeList;
    }

    /**
     * <p>[概 要] 対応区分リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSupportTypeList 対応区分リスト
     */
    public void setSupportTypeList(List newSupportTypeList) {
        supportTypeList = newSupportTypeList;
    }

    /**
     * <p>[概 要] 連絡手段リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡手段リスト
     */
    public List getContactMethodList() {
        return contactMethodList;
    }

    /**
     * <p>[概 要] 連絡手段リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContactMethodList 連絡手段リスト
     */
    public void setContactMethodList(List newContactMethodList) {
        contactMethodList = newContactMethodList;
    }

    /**
     * <p>[概 要] 連絡結果リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果リスト
     */
    public List getContactResultList() {
        return contactResultList;
    }

    /**
     * <p>[概 要] 連絡結果リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContactResultList 連絡結果リスト
     */
    public void setContactResultList(List newContactResultList) {
        contactResultList = newContactResultList;
    }

    /**
     * <p>[概 要] NG要因リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return NG要因リスト
     */
    public List getNGFactorList() {
        return nGFactorList;
    }

    /**
     * <p>[概 要] NG要因リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNGFactorList NG要因リスト
     */
    public void setNGFactorList(List newNGFactorList) {
        nGFactorList = newNGFactorList;
    }
}

/*
 * $Log: SupportEntryComboBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
