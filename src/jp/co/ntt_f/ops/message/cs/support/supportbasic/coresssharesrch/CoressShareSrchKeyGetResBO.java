package jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 対応先検索のKey情報取得用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/01 CWK2-0297 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/01 森 美也子 CWK2-0297 SI4 対応
 */
public class CoressShareSrchKeyGetResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CoressShareSrchKeyGetResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 検索結果レコード保持リストです。
     */
    List result = new ArrayList();

    /**
     * 検索結果レコード数です。
     */
    private long resultcount = NullValueConstants.LONG_NULL;

    /**
     * コード属性１(連絡先名称)です。
     */
    public static final String CODE_PROP1 = "A_CODE_PROP1";

    /**
     * コード属性２(連絡先区分)です。
     */
    public static final String CODE_PROP3 = "A_CODE_PROP3";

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
     * フロア名称です。
     */
    public static final String FLOOR_NM = "A_FLOOR_NM";

    /**
     * フロアCDです。
     */
    public static final String FLOOR_CD = "A_FLOOR_CD";

    /**
     * 監視装置IDを取得するためのキーです。
     */
    public static final String SOTI_ID = "SOUTI_ID";

    /**
     * 監視装置名称(共有)を取得するためのキーです。
     */
    public static final String SOTI_NAME1 = "SOTI_NAME1";

    /**
     * 号器を取得するためのキーです。
     */
    public static final String GOKI = "A_GOKI";

    /**
     * 対応装置種別ＣＤを取得するためのキーです。
     */
    public static final String TAIOU_SOTI_SHUBETU_CODE = "TAIOU_SOTI_SHUBETU_CODE";

    /**
     * 連絡先区分リストです。
     */
    private List renrakuKbnList;

    /**
     *  ブロック支店リストです。
     */
    private List siteList;

    /**
     * 県域支店リストです。
     */
    private List eigyoList;

    /**
     * サービスセンタリストです。
     */
    private List scList;

    /**
     * ビルリストです。
     */
    private List billList;

    /**
     * フロアリストです。
     */
    private List floorList;

    /**
     * 設備・号器リストです。
     */
    private List setubiResultList;

    /**
     * ビル名称です。
     */
    public static final String BILL_NM = "C_BILL_NM";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CoressShareSrchKeyGetResBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public CoressShareSrchKeyGetResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 検索結果レコード数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果レコード数
     */
    public long getResultCount() {
        return resultcount;
    }

    /**
     * <p>[概 要] 検索結果レコード数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultcount 検索結果レコード数
     */
    public void setResultCount(int newResultcount) {
        resultcount = newResultcount;
    }

    /**
     * <p>[概 要] 連絡先区分リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応区分リスト
     */
    public List getRenrakuKbnList() {
        return renrakuKbnList;
    }

    /**
     * <p>[概 要] 連絡先区分リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKbnList 連絡先区分リスト
     */
    public void setRenrakuKbnList(List newRenrakuKbnList) {
        renrakuKbnList = newRenrakuKbnList;
    }

    /**
     * <p>[概 要] ブロック支店リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応区分リスト
     */
    public List getSiteList() {
        return siteList;
    }

    /**
     * <p>[概 要] ブロック支店リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSiteList ブロック支店リスト
     */
    public void setSiteList(List newSiteList) {
        siteList = newSiteList;
    }

    /**
     * <p>[概 要] 県域支店リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店リスト
     */
    public List getEigyoList() {
        return eigyoList;
    }

    /**
     * <p>[概 要] 県域支店リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoList 県域支店リスト
     */
    public void setEigyoList(List newEigyoList) {
        eigyoList = newEigyoList;
    }

    /**
     * <p>[概 要] サービスセンタリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタリスト
     */
    public List getScList() {
        return scList;
    }

    /**
     * <p>[概 要] サービスセンタリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScList サービスセンタリスト
     */
    public void setScList(List newScList) {
        scList = newScList;
    }

    /**
     * <p>[概 要] ビルリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルリスト
     */
    public List getBillList() {
        return billList;
    }

    /**
     * <p>[概 要] ビルリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillList ビルリスト
     */
    public void setBillList(List newBillList) {
        billList = newBillList;
    }

    /**
     * <p>[概 要] フロアリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアリスト
     */
    public List getFloorList() {
        return floorList;
    }

    /**
     * <p>[概 要] フロアリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorList フロアリスト
     */
    public void setFloorList(List newFloorList) {
        floorList = newFloorList;
    }

    /**
     * <p>[概 要] 設備・号器リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器リスト
     */
    public List getSetubiResultList() {
        return setubiResultList;
    }

    /**
     * <p>[概 要] 設備・号器リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiResultList 設備・号器リスト
     */
    public void setSetubiResultList(List newSetubiResultList) {
        setubiResultList = newSetubiResultList;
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

        return sb.toString();

    }

    /**
     * <p>[概 要] 検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果
     */
    public void setResult(List newResult) {
        // 検索結果を保存
        result = newResult;

        // 取得件数を更新
        resultcount = result.size();
    }

    /**
     * <p>[概 要] 検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     */
    public List getResult() {
        return result;
    }

    
}

/*
 * $Log: CoressShareSrchKeyGetResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
