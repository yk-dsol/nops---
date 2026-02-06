package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.epccontactlist;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 監視区域情報取得用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/10 CWK2-0077 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/08/10 武正 貴嗣 CWK2-0077 MA 対応
 */
public class EPCContactListAreaGetBO
        extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListAreaGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    // CWK2-0077 MA 追加開始
    /**
     * 共有オブジェクト格納用リクエストキーです。
     */
    public static final String PARAM_REQUEST_KEY = "EPCCONTACTLISTAREAGETBO_REQ";

    /**
     * 共有オブジェクト格納用レスポンスキーです。
     */
    public static final String PARAM_RESPONSE_KEY = "EPCCONTACTLISTAREAGETBO_RES";
    // CWK2-0077 MA 追加終了

    /**
     * 全国フラグです（基本監視エリアの場合のみ指定可）。
     */
    private boolean allOpcFlg = false;

    /**
     * 現用でないデータ検索フラグ。
     */
    private boolean invalidDataGetFlg = false;

    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * 激甚状態です。
     */
    private int gekijinFlg = NullValueConstants.INT_NULL;

    /**
     * ブロック支店存在フラグです。
     */
    private int sitenFlg = NullValueConstants.INT_NULL;

    /**
     * 業拡用監視フラグです。
     */
    private int gykknsFlg = NullValueConstants.INT_NULL;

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
     * 検索パターンです。
     */
    private int srchPattern = NullValueConstants.INT_NULL;

    /**
     * 検索結果用List内のマップから現用フラグを取得するためのキーです。
     */
    public static final String GENYOU_FLG = "GENYOU_FLG";

    /**
     * 検索結果用List内のマップから東西ＯＰＣ識別ＣＤを取得するためのキーです。
     */
    public static final String OPSSBT_CD = "OPSSBT_CD";

    /**
     * 検索結果用List内のマップから業拡用監視フラグを取得するためのキーです。
     */
    public static final String GYKKNS_FLG = "GYKKNS_FLG";

    /**
     * 検索結果用List内のマップからブロック支店コードを取得するためのキーです。
     */
    public static final String SITEN_CD = "SITEN_CD";

    /**
     * 検索結果用List内のマップからブロック支店名称を取得するためのキーです。
     */
    public static final String SITEN_NM = "SITEN_NM";

    /**
     * 検索結果用List内のマップから県域支店コードを取得するためのキーです。
     */
    public static final String EIGYO_CD = "EIGYO_CD";

    /**
     * 検索結果用List内のマップから県域支店名称を取得するためのキーです。
     */
    public static final String EIGYO_NM = "EIGYO_NM";

    /**
     * 検索結果用List内のマップからサービスセンタコードを取得するためのキーです。
     */
    public static final String SC_CD = "SC_CD";

    /**
     * 検索結果用List内のマップからサービスセンタ名称を取得するためのキーです。
     */
    public static final String SC_NM = "SC_NM";

    /**
     * 検索結果用List内のマップからビルＩＤを取得するためのキーです。
     */
    public static final String BILL_ID = "BILL_ID";

    /**
     * 検索結果用List内のマップからビル名称を取得するためのキーです。
     */
    public static final String BILL_NM = "BILL_NM";

    /**
     * 検索結果を保持するブロック支店Listです。
     */
    private List sitenList = null;

    /**
     * 検索結果を保持する県域支店Listです。
     */
    private List eigyoList = null;

    /**
     * 検索結果を保持するサービスセンタListです。
     */
    private List scList = null;

    /**
     * 検索結果を保持するビルListです。
     */
    private List billList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EPCContactListAreaGetBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public EPCContactListAreaGetBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public EPCContactListAreaGetBO(EPCContactListAreaGetBO requestMessage) {
        super((AbstractCsMessage)requestMessage);
        this.allOpcFlg = requestMessage.isAllOpcFlg();
        this.invalidDataGetFlg = requestMessage.isInvalidDataGetFlg();
        this.kansiFlg = requestMessage.getKansiFlg();
        this.gykknsFlg = requestMessage.getGykknsFlg();
        this.gekijinFlg = requestMessage.getGekijinFlg();
        this.sitenFlg = requestMessage.getSitenFlg();
        this.sitenCd = requestMessage.getSitenCd();
        this.eigyoCd = requestMessage.getEigyoCd();
        this.scCd = requestMessage.getScCd();
        this.billId = requestMessage.getBillId();
        this.srchPattern = requestMessage.getSrchPattern();
    }

    /**
     * <p>[概 要] 全国フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全国フラグ
     */
    public boolean isAllOpcFlg() {
        return allOpcFlg;
    }
    /**
     * <p>[概 要] 全国フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAllOpcFlg 全国フラグ
     */
    public void setAllOpcFlg(boolean newAllOpcFlg) {
        allOpcFlg = newAllOpcFlg;
    }

    /**
     * <p>[概 要] 現用でないデータ検索フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用でないデータ検索フラグ
     */
    public boolean isInvalidDataGetFlg() {
        return invalidDataGetFlg;
    }

    /**
     * <p>[概 要] 現用でないデータ検索フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInvalidDataGetFlg 現用でないデータ検索フラグ
     */
    public void setInvalidDataGetFlg(boolean newInvalidDataGetFlg) {
        invalidDataGetFlg = newInvalidDataGetFlg;
    }

    /**
     * <p>[概 要] 個別監視フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別監視フラグ
     */
    public int getKansiFlg() {
        return kansiFlg;
    }

    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiFlg 個別監視フラグ
     */
    public void setKansiFlg(int newKansiFlg) {
        kansiFlg = newKansiFlg;
    }

    /**
     * <p>[概 要] 業拡用監視フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡用監視フラグ
     */
    public int getGykknsFlg() {
        return gykknsFlg;
    }

    /**
     * <p>[概 要] 業拡用監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGykknsFlg 業拡用監視フラグ
     */
    public void setGykknsFlg(int newGykknsFlg) {
        gykknsFlg = newGykknsFlg;
    }

    /**
     * <p>[概 要] 激甚状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態
     */
    public int getGekijinFlg() {
        return gekijinFlg;
    }

    /**
     * <p>[概 要] 激甚状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGekijinFlg 激甚状態
     */
    public void setGekijinFlg(int newGekijinFlg) {
        gekijinFlg = newGekijinFlg;
    }

    /**
     * <p>[概 要] ブロック支店存在フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店存在フラグ
     */
    public int getSitenFlg() {
        return sitenFlg;
    }

    /**
     * <p>[概 要] ブロック支店存在フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenFlg ブロック支店存在フラグ
     */
    public void setSitenFlg(int newSitenFlg) {
        sitenFlg = newSitenFlg;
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
     * <p>[概 要] 検索結果のMapを格納したListを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenList 検索結果のMapを格納したList
     */
    public void setSitenList(List newSitenList) {
        sitenList = newSitenList;
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果のMapを格納したList
     */
    public List getSitenList() {
        return sitenList;
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoList 検索結果のMapを格納したList
     */
    public void setEigyoList(List newEigyoList) {
        eigyoList = newEigyoList;
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果のMapを格納したList
     */
    public List getEigyoList() {
        return eigyoList;
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScList 検索結果のMapを格納したList
     */
    public void setScList(List newScList) {
        scList = newScList;
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果のMapを格納したList
     */
    public List getScList() {
        return scList;
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillList 検索結果のMapを格納したList
     */
    public void setBillList(List newBillList) {
        billList = newBillList;
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果のMapを格納したList
     */
    public List getBillList() {
        return billList;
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
        sb.append(", allOpcFlg = ");
        sb.append(allOpcFlg);
        sb.append(", invalidDataGetFlg = ");
        sb.append(invalidDataGetFlg);
        sb.append(", kansiFlg = ");
        sb.append(kansiFlg);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);

        return sb.toString();

    }
}

/*
 * $Log: EPCContactListAreaGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
