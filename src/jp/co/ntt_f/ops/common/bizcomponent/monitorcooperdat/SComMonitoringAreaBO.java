package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.util.HashMap;
import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 監視区域情報取得用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SComMonitoringAreaBO
        extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComMonitoringAreaBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 全国フラグです。
     */
    private boolean allOpcFlg = false;

    /**
     * 履歴対象フラグです。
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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComMonitoringAreaBO() {
        super();
    }


    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComMonitoringAreaBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }


    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComMonitoringAreaBO(SComMonitoringAreaBO requestMessage) {
        super(requestMessage);
        this.allOpcFlg = requestMessage.isAllOpcFlg();
        this.invalidDataGetFlg = requestMessage.isInvalidDataGetFlg();
        this.kansiFlg = requestMessage.getKansiFlg();
        this.gykknsFlg = requestMessage.getGykknsFlg();
        this.gekijinFlg = requestMessage.getGekijinFlg();
        this.sitenFlg = requestMessage.getSitenFlg();
        this.sitenCd = requestMessage.getSitenCd();
        this.eigyoCd = requestMessage.getEigyoCd();
        this.scCd = requestMessage.getScCd();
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
     * <p>[概 要] 履歴対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴対象フラグ
     */
    public boolean isInvalidDataGetFlg() {
        return invalidDataGetFlg;
    }


    /**
     * <p>[概 要] 履歴対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInvalidDataGetFlg 履歴対象フラグ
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
        sb.append(", gekijinFlg = ");
        sb.append(gekijinFlg);
        sb.append(", sitenFlg = ");
        sb.append(sitenFlg);
        sb.append(", gykknsFlg = ");
        sb.append(gykknsFlg);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", srchPattern = ");
        sb.append(srchPattern);
        if (sitenList != null) {
            sb.append(", {");
                for (int i = 0; i < sitenList.size(); i++) {

                    HashMap map = (HashMap) sitenList.get(i);

                    if (i != 0) {
                        sb.append(", ");
                    }
                    sb.append("sitenList[" + i + "] = {");
                    sb.append("sitenCd = ");
                    sb.append(map.get(SComMonitoringAreaBO.SITEN_CD));
                    sb.append(", opssbtCd = ");
                    sb.append(map.get(SComMonitoringAreaBO.OPSSBT_CD));
                    sb.append(", sitenNm = ");
                    sb.append(map.get(SComMonitoringAreaBO.SITEN_NM));
                    sb.append("}");
                }
            sb.append("}");
        }
        if (eigyoList != null) {
            sb.append(", {");
                for (int i = 0; i < eigyoList.size(); i++) {

                    HashMap map = (HashMap) eigyoList.get(i);

                    if (i != 0) {
                        sb.append(", ");
                    }
                    sb.append("eigyoList[" + i + "] = {");
                    sb.append("eigyoCd = ");
                    sb.append(map.get(SComMonitoringAreaBO.EIGYO_CD));
                    sb.append(", eigyoNm = ");
                    sb.append(map.get(SComMonitoringAreaBO.EIGYO_NM));
                    sb.append("}");
                }
            sb.append("}");
        }
        if (scList != null) {
            sb.append(", {");
                for (int i = 0; i < scList.size(); i++) {

                    HashMap map = (HashMap) scList.get(i);

                    if (i != 0) {
                        sb.append(", ");
                    }
                    sb.append("scList[" + i + "] = {");
                    sb.append("eigyoCd = ");
                    sb.append(map.get(SComMonitoringAreaBO.EIGYO_CD));
                    sb.append(", scCd = ");
                    sb.append(map.get(SComMonitoringAreaBO.SC_CD));
                    sb.append(", scNm = ");
                    sb.append(map.get(SComMonitoringAreaBO.SC_NM));
                    sb.append("}");
                }
            sb.append("}");
        }

        return sb.toString();
    }
}

/*
 * $Log: SComMonitoringAreaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
