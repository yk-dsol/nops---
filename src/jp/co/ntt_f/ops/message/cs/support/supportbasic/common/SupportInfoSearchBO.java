package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応情報検索のための要求／応答BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/4/20  CWK2-0053 SI4 対応。
 *            2006/5/23  CWK2-0271 SI3 SQL改善。 
 *            2006/12/26 v2_2-32 変更。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学 初版
 * @author 2006/4/20 山中 泉 CWK2-0053 SI4 バグ修正
 * @author 2006/5/23 山中 泉 CWK2-0282 SI3 SQL改善
 * @author 2006/12/26 田中 正晃 v2_2-32 変更
 */
public class SupportInfoSearchBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoSearchBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西ＯＰＣ識別ＣＤ
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応番号です。
     */
    private String taiouNo;

    /**
     * 対応装置種別CD
     */
    private int taiouSotiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 情報種別CD1です。
     */
    private int taiouSbtCd1 = NullValueConstants.INT_NULL;

    /**
     * 情報種別CD2です。
     */
    private int taiouSbtCd2 = NullValueConstants.INT_NULL;

    /**
     * 情報種別CD3です。
     */
    private int taiouSbtCd3 = NullValueConstants.INT_NULL;

    /**
     * 情報種別CD4です。
     */
    private int taiouSbtCd4 = NullValueConstants.INT_NULL;

    /**
     * 対応状態CD1です。
     */
    private int taiouJotaiCd1 = NullValueConstants.INT_NULL;

    /**
     * 対応状態CD2です。
     */
    private int taiouJotaiCd2 = NullValueConstants.INT_NULL;

    /**
     * 対応状態CD3です。
     */
    private int taiouJotaiCd3 = NullValueConstants.INT_NULL;

    /**
     * 対応優先CD1です。
     */
    private int taiouYusenCd1 = NullValueConstants.INT_NULL;

    /**
     * 対応優先CD2です。
     */
    private int taiouYusenCd2 = NullValueConstants.INT_NULL;

    /**
     * 対応優先CD3です。
     */
    private int taiouYusenCd3 = NullValueConstants.INT_NULL;

    /**
     * 情報区分CDです。
     */
    private int johokbnCd = NullValueConstants.INT_NULL;

    /**
     * SC引継ぎフラグです。
     */
    private int scHikitugiFlg = NullValueConstants.INT_NULL;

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
     * ビルIDです。
     */
    private String billId;

    /**
     * ビル名称（混在）です。
     */
    private String billTaNm;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称（混在）
     */
    private String floorTaNm;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 装置名称
     */
    private String sotNm;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiTaNm;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm;

    /**
     * 警報種別CD1です。
     */
    private int keihoSbtCd1 = NullValueConstants.INT_NULL;

    /**
     * 警報種別CD2です。
     */
    private int keihoSbtCd2 = NullValueConstants.INT_NULL;

    /**
     * 警報種別CD3です。
     */
    private int keihoSbtCd3 = NullValueConstants.INT_NULL;

    /**
     * 警報種別CD4です。
     */
    private int keihoSbtCd4 = NullValueConstants.INT_NULL;

    /**
     * 警報種別CD5です。
     */
    private int keihoSbtCd5 = NullValueConstants.INT_NULL;

    /**
     * 警報種別CD6です。
     */
    private int keihoSbtCd6 = NullValueConstants.INT_NULL;

    /**
     * 警報種別CD7です。
     */
    private int keihoSbtCd7 = NullValueConstants.INT_NULL;

    /**
     * 警報種別CD8です。
     */
    private int keihoSbtCd8 = NullValueConstants.INT_NULL;

    /**
     * 警報種別CD9です。
     */
    private int keihoSbtCd9 = NullValueConstants.INT_NULL;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 停電原因CDです。
     */
    private int tidenGeinCd = NullValueConstants.INT_NULL;

    /**
     * 集計区分です。
     */
    private String syukeiKbn;

    // v2_2-32 追加開始
    /**
     * OPC表示状態です。
     */
    private int opcHyoji = NullValueConstants.INT_NULL;

    /**
     * OPC表示名称です。
     */
    private String opcHyojiNm;
    // v2_2-32 追加終了

    /**
     * 0報連絡状態CDです。
     */
    private int zerohouCd = NullValueConstants.INT_NULL;

    /**
     * 電力会社連絡状態CDです。
     */
    private int renDenCd = NullValueConstants.INT_NULL;

    /**
     * 駆付要請状態CDです。
     */
    private int kaketukeReCd = NullValueConstants.INT_NULL;

    /**
     * 駆付状態CDです。
     */
    private int kaketukeCd = NullValueConstants.INT_NULL;

    /**
     * 修理措置状態CDです。
     */
    private int syuuriCd = NullValueConstants.INT_NULL;

    /**
     * 終報連絡状態CDです。
     */
    private int renEndCd = NullValueConstants.INT_NULL;

    /**
     * 最終検査状態CDです。
     */
    private int eknsaCd = NullValueConstants.INT_NULL;

    /**
     * 警報発生日時(開始)です。
     */
    private String keihoHasseiDtSt;

    /**
     * 警報発生日時(終了)です。
     */
    private String keihoHasseiDtEn;

    /**
     * 警報復旧日時(開始)です。
     */
    private String keihoHukkyuDtSt;

    /**
     * 警報復旧日時(終了)です。
     */
    private String keihoHukkyuDtEd;

    // CWK2-0053 SI4 追加開始
    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;
    // CWK2-0053 SI4 追加終了

    // CWK2-0282 SI3 追加開始
    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;
    // CWK2-0282 SI3 追加終了

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西ＯＰＣ識別ＣＤ
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 対応番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号
     */
    public String getTaiouNo() {
        return taiouNo;
    }

    /**
     * <p>[概 要] 対応番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNo 対応番号
     */
    public void setTaiouNo(String newTaiouNo) {
        taiouNo = newTaiouNo;
    }

    /**
     * <p>[概 要] 対応装置種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置種別CD
     */
    public int getTaiouSotiSbtCd() {
        return taiouSotiSbtCd;
    }

    /**
     * <p>[概 要] 対応装置種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotiSbtCd 対応装置種別CD
     */
    public void setTaiouSotiSbtCd(int newTaiouSotiSbtCd) {
        taiouSotiSbtCd = newTaiouSotiSbtCd;
    }

    /**
     * <p>[概 要] 情報種別CD1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別CD1
     */
    public int getTaiouSbtCd1() {
        return taiouSbtCd1;
    }

    /**
     * <p>[概 要] 情報種別CD1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSbtCd1 情報種別CD1
     */
    public void setTaiouSbtCd1(int newTaiouSbtCd1) {
        taiouSbtCd1 = newTaiouSbtCd1;
    }

    /**
     * <p>[概 要] 情報種別CD2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別CD2
     */
    public int getTaiouSbtCd2() {
        return taiouSbtCd2;
    }

    /**
     * <p>[概 要] 情報種別CD2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSbtCd2 情報種別CD2
     */
    public void setTaiouSbtCd2(int newTaiouSbtCd2) {
        taiouSbtCd2 = newTaiouSbtCd2;
    }

    /**
     * <p>[概 要] 情報種別CD3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別CD3
     */
    public int getTaiouSbtCd3() {
        return taiouSbtCd3;
    }

    /**
     * <p>[概 要] 情報種別CD3を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSbtCd3 情報種別CD3
     */
    public void setTaiouSbtCd3(int newTaiouSbtCd3) {
        taiouSbtCd3 = newTaiouSbtCd3;
    }

    /**
     * <p>[概 要] 情報種別CD4を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別CD4
     */
    public int getTaiouSbtCd4() {
        return taiouSbtCd4;
    }

    /**
     * <p>[概 要] 情報種別CD4を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSbtCd4 情報種別CD4
     */
    public void setTaiouSbtCd4(int newTaiouSbtCd4) {
        taiouSbtCd4 = newTaiouSbtCd4;
    }

    /**
     * <p>[概 要] 対応状態CD1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応状態CD1
     */
    public int getTaiouJotaiCd1() {
        return taiouJotaiCd1;
    }

    /**
     * <p>[概 要] 対応状態CD1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouJotaiCd1 対応状態CD1
     */
    public void setTaiouJotaiCd1(int newTaiouJotaiCd1) {
        taiouJotaiCd1 = newTaiouJotaiCd1;
    }

    /**
     * <p>[概 要] 対応状態CD2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応状態CD2
     */
    public int getTaiouJotaiCd2() {
        return taiouJotaiCd2;
    }

    /**
     * <p>[概 要] 対応状態CD2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouJotaiCd2 対応状態CD2
     */
    public void setTaiouJotaiCd2(int newTaiouJotaiCd2) {
        taiouJotaiCd2 = newTaiouJotaiCd2;
    }

    /**
     * <p>[概 要] 対応状態CD3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応状態CD3
     */
    public int getTaiouJotaiCd3() {
        return taiouJotaiCd3;
    }

    /**
     * <p>[概 要] 対応状態CD3を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouJotaiCd3 対応状態CD3
     */
    public void setTaiouJotaiCd3(int newTaiouJotaiCd3) {
        taiouJotaiCd3 = newTaiouJotaiCd3;
    }

    /**
     * <p>[概 要] 対応優先CD1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先CD1
     */
    public int getTaiouYusenCd1() {
        return taiouYusenCd1;
    }

    /**
     * <p>[概 要] 対応優先CD1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouYusenCd1 対応優先CD1
     */
    public void setTaiouYusenCd1(int newTaiouYusenCd1) {
        taiouYusenCd1 = newTaiouYusenCd1;
    }

    /**
     * <p>[概 要] 対応優先CD2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先CD2
     */
    public int getTaiouYusenCd2() {
        return taiouYusenCd2;
    }

    /**
     * <p>[概 要] 対応優先CD2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouYusenCd2 対応優先CD2
     */
    public void setTaiouYusenCd2(int newTaiouYusenCd2) {
        taiouYusenCd2 = newTaiouYusenCd2;
    }

    /**
     * <p>[概 要] 対応優先CD3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先CD3
     */
    public int getTaiouYusenCd3() {
        return taiouYusenCd3;
    }

    /**
     * <p>[概 要] 対応優先CD3を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouYusenCd3 対応優先CD3
     */
    public void setTaiouYusenCd3(int newTaiouYusenCd3) {
        taiouYusenCd3 = newTaiouYusenCd3;
    }

    /**
     * <p>[概 要] 情報区分CDを返します。</p>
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
        johokbnCd = newJohokbnCd;
    }

    /**
     * <p>[概 要] SC引継ぎフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SC引継ぎフラグ
     */
    public int getScHikitugiFlg() {
        return scHikitugiFlg;
    }

    /**
     * <p>[概 要] SC引継ぎフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScHikitugiFlg SC引継ぎフラグ
     */
    public void setScHikitugiFlg(int newScHikitugiFlg) {
        scHikitugiFlg = newScHikitugiFlg;
    }

    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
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
     * <p>[概 要] 県域支店CDを返します。</p>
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
     * <p>[概 要] サービスセンタCDを返します。</p>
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
     * <p>[概 要] ビルIDを返します。</p>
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
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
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
     * <p>[概 要] 資産管理会社CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 警報種別CD1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD1
     */
    public int getKeihoSbtCd1() {
        return keihoSbtCd1;
    }

    /**
     * <p>[概 要] 警報種別CD1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd1 警報種別CD1
     */
    public void setKeihoSbtCd1(int newKeihoSbtCd1) {
        keihoSbtCd1 = newKeihoSbtCd1;
    }

    /**
     * <p>[概 要] 警報種別CD2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD2
     */
    public int getKeihoSbtCd2() {
        return keihoSbtCd2;
    }

    /**
     * <p>[概 要] 警報種別CD2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd2 警報種別CD2
     */
    public void setKeihoSbtCd2(int newKeihoSbtCd2) {
        keihoSbtCd2 = newKeihoSbtCd2;
    }

    /**
     * <p>[概 要] 警報種別CD3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD3
     */
    public int getKeihoSbtCd3() {
        return keihoSbtCd3;
    }

    /**
     * <p>[概 要] 警報種別CD3を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd3 警報種別CD3
     */
    public void setKeihoSbtCd3(int newKeihoSbtCd3) {
        keihoSbtCd3 = newKeihoSbtCd3;
    }

    /**
     * <p>[概 要] 警報種別CD4を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD4
     */
    public int getKeihoSbtCd4() {
        return keihoSbtCd4;
    }

    /**
     * <p>[概 要] 警報種別CD4を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd4 警報種別CD4
     */
    public void setKeihoSbtCd4(int newKeihoSbtCd4) {
        keihoSbtCd4 = newKeihoSbtCd4;
    }

    /**
     * <p>[概 要] 警報種別CD5を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD5
     */
    public int getKeihoSbtCd5() {
        return keihoSbtCd5;
    }

    /**
     * <p>[概 要] 警報種別CD5を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd5 警報種別CD5
     */
    public void setKeihoSbtCd5(int newKeihoSbtCd5) {
        keihoSbtCd5 = newKeihoSbtCd5;
    }

    /**
     * <p>[概 要] 警報種別CD6を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD6
     */
    public int getKeihoSbtCd6() {
        return keihoSbtCd6;
    }

    /**
     * <p>[概 要] 警報種別CD6を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd6 警報種別CD6
     */
    public void setKeihoSbtCd6(int newKeihoSbtCd6) {
        keihoSbtCd6 = newKeihoSbtCd6;
    }

    /**
     * <p>[概 要] 警報種別CD7を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD7
     */
    public int getKeihoSbtCd7() {
        return keihoSbtCd7;
    }

    /**
     * <p>[概 要] 警報種別CD7を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd7 警報種別CD7
     */
    public void setKeihoSbtCd7(int newKeihoSbtCd7) {
        keihoSbtCd7 = newKeihoSbtCd7;
    }

    /**
     * <p>[概 要] 警報種別CD8を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD8
     */
    public int getKeihoSbtCd8() {
        return keihoSbtCd8;
    }

    /**
     * <p>[概 要] 警報種別CD8を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd8 警報種別CD8
     */
    public void setKeihoSbtCd8(int newKeihoSbtCd8) {
        keihoSbtCd8 = newKeihoSbtCd8;
    }

    /**
     * <p>[概 要] 警報種別CD9を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD9
     */
    public int getKeihoSbtCd9() {
        return keihoSbtCd9;
    }

    /**
     * <p>[概 要] 警報種別CD9を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd9 警報種別CD9
     */
    public void setKeihoSbtCd9(int newKeihoSbtCd9) {
        keihoSbtCd9 = newKeihoSbtCd9;
    }

    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 停電原因CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因CD
     */
    public int getTidenGeinCd() {
        return tidenGeinCd;
    }

    /**
     * <p>[概 要] 停電原因CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenGeinCd 停電原因CD
     */
    public void setTidenGeinCd(int newTidenGeinCd) {
        tidenGeinCd = newTidenGeinCd;
    }

    /**
     * <p>[概 要] 集計区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 集計区分
     */
    public String getSyukeiKbn() {
        return syukeiKbn;
    }

    /**
     * <p>[概 要] 集計区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyukeiKbn 集計区分
     */
    public void setSyukeiKbn(String newSyukeiKbn) {
        syukeiKbn = newSyukeiKbn;
    }

    /**
     * <p>[概 要] OPC表示を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32追加。</p>
     * @return OPC表示
     */
    public int getOpcHyoji() {
        return opcHyoji;
    }

    /**
     * <p>[概 要] OPC表示を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32追加。</p>
     * @param newOpcHyoji OPC表示
     */
    public void setOpcHyoji(int newOpcHyoji) {
        opcHyoji = newOpcHyoji;
    }

    /**
     * <p>[概 要] OPC表示名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32追加。</p>
     * @return OPC表示名称
     */
    public String getOpcHyojiNm() {
        return opcHyojiNm;
    }

    /**
     * <p>[概 要] OPC表示名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32追加。</p>
     * @param newOpcHyojiNm OPC表示名称
     */
    public void setOpcHyoji(String newOpcHyojiNm) {
        opcHyojiNm = newOpcHyojiNm;
    }
    /**
     * <p>[概 要] 0報連絡状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 0報連絡状態CD
     */
    public int getZerohouCd() {
        return zerohouCd;
    }

    /**
     * <p>[概 要] 0報連絡状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZerohouCd 0報連絡状態CD
     */
    public void setZerohouCd(int newZerohouCd) {
        zerohouCd = newZerohouCd;
    }

    /**
     * <p>[概 要] 電力会社連絡状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社連絡状態CD
     */
    public int getRenDenCd() {
        return renDenCd;
    }

    /**
     * <p>[概 要] 電力会社連絡状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenDenCd 電力会社連絡状態CD
     */
    public void setRenDenCd(int newRenDenCd) {
        renDenCd = newRenDenCd;
    }

    /**
     * <p>[概 要] 駆付要請状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付要請状態CD
     */
    public int getKaketukeReCd() {
        return kaketukeReCd;
    }

    /**
     * <p>[概 要] 駆付要請状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaketukeReCd 駆付要請状態CD
     */
    public void setKaketukeReCd(int newKaketukeReCd) {
        kaketukeReCd = newKaketukeReCd;
    }

    /**
     * <p>[概 要] 駆付状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付状態CD
     */
    public int getKaketukeCd() {
        return kaketukeCd;
    }

    /**
     * <p>[概 要] 駆付状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaketukeCd 駆付状態CD
     */
    public void setKaketukeCd(int newKaketukeCd) {
        kaketukeCd = newKaketukeCd;
    }

    /**
     * <p>[概 要] 修理措置状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 修理措置状態CD
     */
    public int getSyuuriCd() {
        return syuuriCd;
    }

    /**
     * <p>[概 要] 修理措置状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyuuriCd 修理措置状態CD
     */
    public void setSyuuriCd(int newSyuuriCd) {
        syuuriCd = newSyuuriCd;
    }

    /**
     * <p>[概 要] 終報連絡状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終報連絡状態CD
     */
    public int getRenEndCd() {
        return renEndCd;
    }

    /**
     * <p>[概 要] 終報連絡状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenEndCd 終報連絡状態CD
     */
    public void setRenEndCd(int newRenEndCd) {
        renEndCd = newRenEndCd;
    }

    /**
     * <p>[概 要] 最終検査状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最終検査状態CD
     */
    public int getEknsaCd() {
        return eknsaCd;
    }

    /**
     * <p>[概 要] 最終検査状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEknsaCd 最終検査状態CD
     */
    public void setEknsaCd(int newEknsaCd) {
        eknsaCd = newEknsaCd;
    }

    /**
     * <p>[概 要] 警報発生日時(開始)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時(開始)
     */
    public String getKeihoHasseiDtSt() {
        return keihoHasseiDtSt;
    }

    /**
     * <p>[概 要] 警報発生日時(開始)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoHasseiDtSt 警報発生日時(開始)
     */
    public void setKeihoHasseiDtSt(String newKeihoHasseiDtSt) {
        keihoHasseiDtSt = newKeihoHasseiDtSt;
    }

    /**
     * <p>[概 要] 警報発生日時(終了)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時(終了)
     */
    public String getKeihoHasseiDtEn() {
        return keihoHasseiDtEn;
    }

    /**
     * <p>[概 要] 警報発生日時(終了)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoHasseiDtEn 警報発生日時(終了)
     */
    public void setKeihoHasseiDtEn(String newKeihoHasseiDtEn) {
        keihoHasseiDtEn = newKeihoHasseiDtEn;
    }

    /**
     * <p>[概 要] 警報復旧日時(開始)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報復旧日時(開始)
     */
    public String getKeihoHukkyuDtSt() {
        return keihoHukkyuDtSt;
    }

    /**
     * <p>[概 要] 警報復旧日時(開始)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoHukkyuDtSt 警報復旧日時(開始)
     */
    public void setKeihoHukkyuDtSt(String newKeihoHukkyuDtSt) {
        keihoHukkyuDtSt = newKeihoHukkyuDtSt;
    }

    /**
     * <p>[概 要] 警報復旧日時(終了)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報復旧日時(終了)
     */
    public String getKeihoHukkyuDtEd() {
        return keihoHukkyuDtEd;
    }

    /**
     * <p>[概 要] 警報復旧日時(終了)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoHukkyuDtEd 警報復旧日時(終了)
     */
    public void setKeihoHukkyuDtEd(String newKeihoHukkyuDtEd) {
        keihoHukkyuDtEd = newKeihoHukkyuDtEd;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {
        return sisnjgshNm;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNm 資産管理事業所名称
     */
    public void setSisnjgshNm(String newSisnjgshNm) {
        sisnjgshNm = newSisnjgshNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnkaiTaNm() {
        return sisnkaiTaNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiTaNm 資産管理会社名称
     */
    public void setSisnkaiTaNm(String newSisnkaiTaNm) {
        sisnkaiTaNm = newSisnkaiTaNm;
    }

    /**
     * <p>[概 要] ビル名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称（混在）
     */
    public String getBillTaNm() {
        return billTaNm;
    }

    /**
     * <p>[概 要] ビル名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTaNm ビル名称（混在）
     */
    public void setBillTaNm(String newBillTaNm) {
        billTaNm = newBillTaNm;
    }

    /**
     * <p>[概 要] 設置フロア名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称（混在）
     */
    public String getFloorTaNm() {
        return floorTaNm;
    }

    /**
     * <p>[概 要] 設置フロア名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorTaNm 設置フロア名称（混在）
     */
    public void setFloorTaNm(String newFloorTaNm) {
        floorTaNm = newFloorTaNm;
    }

    /**
     * <p>[概 要] 装置名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置名称 を戻します。
     */
    public String getSotNm() {
        return sotNm;
    }
    /**
     * <p>[概 要] 装置名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm 装置名称 を設定。
     */
    public void setSotNm(String newSotNm) {
        sotNm = newSotNm;
    }

    // CWK2-0053 SI4 追加開始
    /**
     * <p>[概 要] 警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID keihoId
     */
    public long getKeihoId() {
        return keihoId;
    }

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

    // CWK2-0282 SI3 追加開始
    /**
     * <p>[概 要] 対応基本IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }
    // CWK2-0282 SI3 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", taiouNo = ");
        sb.append(taiouNo);
        sb.append(", taiouSbtCd1 = ");
        sb.append(taiouSbtCd1);
        sb.append(", taiouSbtCd2 = ");
        sb.append(taiouSbtCd2);
        sb.append(", taiouSbtCd3 = ");
        sb.append(taiouSbtCd3);
        sb.append(", taiouSbtCd4 = ");
        sb.append(taiouSbtCd4);
        sb.append(", taiouJotaiCd1 = ");
        sb.append(taiouJotaiCd1);
        sb.append(", taiouJotaiCd2 = ");
        sb.append(taiouJotaiCd2);
        sb.append(", taiouJotaiCd3 = ");
        sb.append(taiouJotaiCd3);
        sb.append(", taiouYusenCd1 = ");
        sb.append(taiouYusenCd1);
        sb.append(", taiouYusenCd2 = ");
        sb.append(taiouYusenCd2);
        sb.append(", taiouYusenCd3 = ");
        sb.append(taiouYusenCd3);
        sb.append(", johokbnCd = ");
        sb.append(johokbnCd);
        sb.append(", scHikitugiFlg = ");
        sb.append(scHikitugiFlg);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billTaNm = ");
        sb.append(billTaNm);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorTaNm = ");
        sb.append(floorTaNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sotNm = ");
        sb.append(sotNm);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnkaiTaNm = ");
        sb.append(sisnkaiTaNm);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        sb.append(", keihoSbtCd1 = ");
        sb.append(keihoSbtCd1);
        sb.append(", keihoSbtCd2 = ");
        sb.append(keihoSbtCd2);
        sb.append(", keihoSbtCd3 = ");
        sb.append(keihoSbtCd3);
        sb.append(", keihoSbtCd4 = ");
        sb.append(keihoSbtCd4);
        sb.append(", keihoSbtCd5 = ");
        sb.append(keihoSbtCd5);
        sb.append(", keihoSbtCd6 = ");
        sb.append(keihoSbtCd6);
        sb.append(", keihoSbtCd7 = ");
        sb.append(keihoSbtCd7);
        sb.append(", keihoSbtCd8 = ");
        sb.append(keihoSbtCd8);
        sb.append(", keihoSbtCd9 = ");
        sb.append(keihoSbtCd9);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", tidenGeinCd = ");
        sb.append(tidenGeinCd);
        sb.append(", syukeiKbn = ");
        sb.append(syukeiKbn);
        sb.append(", zerohouCd = ");
        sb.append(zerohouCd);
        sb.append(", renDenCd = ");
        sb.append(renDenCd);
        sb.append(", kaketukeReCd = ");
        sb.append(kaketukeReCd);
        sb.append(", kaketukeCd = ");
        sb.append(kaketukeCd);
        sb.append(", syuuriCd = ");
        sb.append(syuuriCd);
        sb.append(", renEndCd = ");
        sb.append(renEndCd);
        sb.append(", eknsaCd = ");
        sb.append(eknsaCd);
        sb.append(", keihoHasseiDtSt = ");
        sb.append(keihoHasseiDtSt);
        sb.append(", keihoHasseiDtEn = ");
        sb.append(keihoHasseiDtEn);
        sb.append(", keihoHukkyuDtSt = ");
        sb.append(keihoHukkyuDtSt);
        sb.append(", keihoHukkyuDtEd = ");
        sb.append(keihoHukkyuDtEd);
        // CWK2-0053 SI4 追加開始
        sb.append(", keihoId = ");
        sb.append(keihoId);
        // CWK2-0053 SI4 追加終了
        // CWK2-0282 SI3 追加開始
        sb.append(", taiouId = ");
        sb.append(taiouId);
        // CWK2-0282 SI3 追加終了
        // v2_2-32 追加開始
        sb.append(", opcHyoji = ");
        sb.append(opcHyoji);
        // v2_2-32 追加終了
        return sb.toString();

    }
}

/*
 * $Log: SupportInfoSearchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
