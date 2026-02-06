package jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch;

import java.util.HashMap;
import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <P>[概 要] ビル検索情報取得用レスポンスBOです。</P>
 * <P>[詳 細] 特にありません。</P>
 * <P>[備 考] 特にありません。</P>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class BilDataResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilDataResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * APエラー：支店データありません。
     */
    public static final String RESULT_NO_AREA_DATA = "AE01";

    /**
     * APエラー：ビルデータありません。
     */
    public static final String RESULT_NO_BILL_DATA = "AE02";

    /**
     * 業拡用監視フラグです。
     */
    public static final String GYKKNS_FLG = "A_GYKKNS_FLG";

    /**
     * ブロック支店ＣＤです。
     */
    public static final String SITEN_CD = "A_SITEN_CD";

    /**
     * ブロック支店名称です。
     */
    public static final String SITEN_NM = "A_SITEN_NM";

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    public static final String OPSSBT_CD = "A_OPSSBT_CD";

    /**
     * 県域支店ＣＤです。
     */
    public static final String EIGYO_CD = "A_EIGYO_CD";

    /**
     * 県域支店名称です。
     */
    public static final String EIGYO_NM = "A_EIGYO_NM";

    /**
     * サービスセンタＣＤです。
     */
    public static final String SC_CD = "A_SC_CD";

    /**
     * サービスセンタ名称です。
     */
    public static final String SC_NM = "A_SC_NM";

    /**
     * 資産管理会社ＣＤです。
     */
    public static final String SISNKAI_CD = "A_SISNKAI_CD";

    /**
     * 資産管理会社名称です。
     */
    public static final String SISNKAI_NM = "A_SISNKAI_NM";

    /**
     * ビルＩＤです。
     */
    public static final String BILL_ID = "A_BILL_ID";

    /**
     * ビル名称です。
     */
    public static final String BILL_NM = "A_BILL_NM";

    /**
     * ビル読み仮名称です。
     */
    public static final String BILL_KNM = "A_BILL_KNM";

    /**
     * ビルランクＣＤです。
     */
    public static final String BLRANK_CD = "A_BLRANK_CD";

    /**
     * ビルランク名称です。
     */
    public static final String BLRANK_NM = "A_BLRANK_NM";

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
     * 資産管理会社CDです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * 検索種別です。
     */
    private String srchType;

    /**
     * 検索パターンです。
     */
    private int srchPattern = NullValueConstants.INT_NULL;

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
     * ビル資産管理会社検索結果レコード保持リストです。
     */
    private List mngCompResultList = null;

    /**
     * <P>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param requestMessage コピーの基になるメッセージ
     */
    public BilDataResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <P>[概 要] ビル情報検索結果を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult ビル情報検索結果
     */
    public void setBilResultList(List newResult) {
        bilResultList = newResult;
    }

    /**
     * <P>[概 要] ビル情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return ビル情報検索結果
     */
    public List getBilResultList() {
        return bilResultList;
    }


    /**
     * <P>[概 要] エリア検索結果を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult エリア情報検索結果
     */
    public void setAreaResultList(List newResult) {
        areaResultList = newResult;
    }

    /**
     * <P>[概 要] エリア情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return エリア情報検索結果
     */
    public List getAreaResultList() {
        return areaResultList;
    }

    /**
     * <P>[概 要] 県域情報検索結果を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 県域情報検索結果
     */
    public void setPreRegResultList(List newResult) {
        preRegResultList = newResult;
    }

    /**
     * <P>[概 要] 県域情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 県域情報検索結果
     */
    public List getPreRegResultList() {
        return preRegResultList;
    }

    /**
     * <P>[概 要] サービスセンタ情報検索結果を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult サービスセンタ情報検索結果
     */
    public void setServCntResultList(List newResult) {
        servCntResultList = newResult;
    }

    /**
     * <P>[概 要] サービスセンタ情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return サービスセンタ情報検索結果
     */
    public List getServCntResultList() {
        return servCntResultList;
    }

    /**
     * <P>[概 要] ビル資産管理会社情報検索結果を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult ビル資産管理会社情報検索結果
     */
    public void setMngCompResultList(List newResult) {
        mngCompResultList = newResult;
    }

    /**
     * <P>[概 要] ビル資産管理会社情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return ビル資産管理会社情報検索結果
     */
    public List getMngCompResultList() {
        return mngCompResultList;
    }

    /**
     * <P>[概 要] ブロック支店CDを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <P>[概 要] ブロック支店CDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <P>[概 要] 県域支店CDを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <P>[概 要] 県域支店CDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <P>[概 要] サービスセンタCDを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <P>[概 要] サービスセンタCDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <P>[概 要] 資産管理会社CDを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <P>[概 要] 資産管理会社CDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <P>[概 要] ビル名称を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <P>[概 要] ビル名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <P>[概 要] 検索タイプを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 検索タイプ
     */
    public String getSrchType() {
        return srchType;
    }

    /**
     * <P>[概 要] 検索タイプを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSrchType 検索タイプ
     */
    public void setSrchType(String newSrchType) {
        srchType = newSrchType;
    }

    /**
     * <p>[概 要] 検索パターンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索パターン
     */
    public int getSrchPattern() {
        return srchPattern;
    }


    /**
     * <p>[概 要] 検索パターンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrchPattern 検索パターン
     */
    public void setSrchPattern(int newSrchPattern) {
        srchPattern = newSrchPattern;
    }

    /**
     * <P>[概 要] 本オブジェクトの文字列表現を返却します。</P>
     * <P>[詳 細] クラス内に設定されている情報をダンプします。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", srchType = ");
        sb.append(srchType);
        sb.append(", srchPattern = ");
        sb.append(srchPattern);
        if (bilResultList != null) {
            sb.append(", {");
                for (int i = 0; i < bilResultList.size(); i++) {

                    HashMap map = (HashMap) bilResultList.get(i);

                    if (i != 0) {
                        sb.append(", ");
                    }
                    sb.append("bilResultList[" + i + "] = {");
                    sb.append("sitenCd = ");
                    sb.append(map.get(BilDataResBO.SITEN_CD));
                    sb.append(", opssbtCd = ");
                    sb.append(map.get(BilDataResBO.OPSSBT_CD));
                    sb.append(", sitenNm = ");
                    sb.append(map.get(BilDataResBO.SITEN_NM));
                    sb.append(", eigyoCd = ");
                    sb.append(map.get(BilDataResBO.EIGYO_CD));
                    sb.append(", eigyoNm = ");
                    sb.append(map.get(BilDataResBO.EIGYO_NM));
                    sb.append(", scCd = ");
                    sb.append(map.get(BilDataResBO.SC_CD));
                    sb.append(", scNm = ");
                    sb.append(map.get(BilDataResBO.SC_NM));
                    sb.append(", sisnkaiCd = ");
                    sb.append(map.get(BilDataResBO.SISNKAI_CD));
                    sb.append(", sisnkaiNm = ");
                    sb.append(map.get(BilDataResBO.SISNKAI_NM));
                    sb.append(", billId = ");
                    sb.append(map.get(BilDataResBO.BILL_ID));
                    sb.append(", billNm = ");
                    sb.append(map.get(BilDataResBO.BILL_NM));
                    sb.append(", billKnm = ");
                    sb.append(map.get(BilDataResBO.BILL_KNM));
                    sb.append(", bilrankCd = ");
                    sb.append(map.get(BilDataResBO.BLRANK_CD));
                    sb.append(", bilrankNm = ");
                    sb.append(map.get(BilDataResBO.BLRANK_NM));
                    sb.append("}");
                }
            sb.append("}");
        }
        if (areaResultList != null) {
            sb.append(", {");
                for (int i = 0; i < areaResultList.size(); i++) {

                    HashMap map = (HashMap) areaResultList.get(i);

                    if (i != 0) {
                        sb.append(", ");
                    }
                    sb.append("sitenResultList[" + i + "] = {");
                    sb.append("sitenCd = ");
                    sb.append(map.get(BilDataResBO.SITEN_CD));
                    sb.append(", opssbtCd = ");
                    sb.append(map.get(BilDataResBO.OPSSBT_CD));
                    sb.append(", sitenNm = ");
                    sb.append(map.get(BilDataResBO.SITEN_NM));
                    sb.append("}");
                }
            sb.append("}");
        }
        if (preRegResultList != null) {
            sb.append(", {");
                for (int i = 0; i < preRegResultList.size(); i++) {

                    HashMap map = (HashMap) preRegResultList.get(i);

                    if (i != 0) {
                        sb.append(", ");
                    }
                    sb.append("eigyoResultList[" + i + "] = {");
                    sb.append("eigyoCd = ");
                    sb.append(map.get(BilDataResBO.EIGYO_CD));
                    sb.append(", eigyoNm = ");
                    sb.append(map.get(BilDataResBO.EIGYO_NM));
                    sb.append("}");
                }
            sb.append("}");
        }
        if (servCntResultList != null) {
            sb.append(", {");
                for (int i = 0; i < servCntResultList.size(); i++) {

                    HashMap map = (HashMap) servCntResultList.get(i);

                    if (i != 0) {
                        sb.append(", ");
                    }
                    sb.append("scResultList[" + i + "] = {");
                    sb.append("eigyoCd = ");
                    sb.append(map.get(BilDataResBO.EIGYO_CD));
                    sb.append(", scCd = ");
                    sb.append(map.get(BilDataResBO.SC_CD));
                    sb.append(", scNm = ");
                    sb.append(map.get(BilDataResBO.SC_NM));
                    sb.append("}");
                }
            sb.append("}");
        }
        if (mngCompResultList != null) {
            sb.append(", {");
                for (int i = 0; i < mngCompResultList.size(); i++) {

                    HashMap map = (HashMap) mngCompResultList.get(i);

                    if (i != 0) {
                        sb.append(", ");
                    }
                    sb.append("mngCompResultList[" + i + "] = {");
                    sb.append("sisnkaiCd = ");
                    sb.append(map.get(BilDataResBO.SISNKAI_CD));
                    sb.append(", sisnkaiNm = ");
                    sb.append(map.get(BilDataResBO.SISNKAI_NM));
                    sb.append("}");
                }
            sb.append("}");
        }

        return sb.toString();
    }
}

/*
 * $Log: BilDataResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
