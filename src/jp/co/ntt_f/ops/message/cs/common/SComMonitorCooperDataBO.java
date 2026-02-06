package jp.co.ntt_f.ops.message.cs.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 監視装置連係情報取得用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComMonitorCooperDataBO extends AbstractSupportRequestMsgBO {

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF0001";

    /**
     * ブロック支店を表す取得モードです。
     */
    public static final String GET_MODE_BLOCK_BRANCH = "1";

    /**
     * 県域を表す取得モードです。
     */
    public static final String GET_MODE_PREREGI = "2";

    /**
     * サービスセンタを表す取得モードです。
     */
    public static final String GET_MODE_SERVICE_CENTER = "3";

    /**
     * ビルを表す取得モードです。
     */
    public static final String GET_MODE_BUILDING = "4";

    /**
     * フロアを表す取得モードです。
     */
    public static final String GET_MODE_FLOOR = "5";

    /**
     * 監視設備を表す取得モードです。
     */
    public static final String GET_MODE_EQUIP = "6";

    /**
     * 対応分類のコードと名称を取得するモードを示します。
     */
    public static final String MODE_SUPPORT_CLASSIFICATION = "7";

    /**
     * 停電原因のコードと名称を取得するモードを示します。
     */
    public static final String MODE_BLACKOUT_CAUSE = "8";

    /**
     * 情報区分のコードと名称を取得するモードを示します。
     */
    public static final String MODE_INFO_DIVISION = "9";

    /**
     * ０報連絡のコードと名称を取得するモードを示します。
     */
    public static final String MODE_0REPORT_CONTACT = "10";

    /**
     * 電力会社連絡のコードと名称を取得するモードを示します。
     */
    public static final String MODE_ELECTRIC_POWER_COMPANY_CONTACT = "11";

    /**
     * 駆付要請のコードと名称を取得するモードを示します。
     */
    public static final String MODE_HASTEN_DEMAND = "12";

    /**
     * 駆付のコードと名称を取得するモードを示します。
     */
    public static final String MODE_HASTEN = "13";

    /**
     * 修理・措置のコードと名称を取得するモードを示します。
     */
    public static final String MODE_REPAIR_MEASURE = "14";

    /**
     * 終報連絡のコードと名称を取得するモードを示します。
     */
    public static final String MODE_END_REPORT_CONTACT = "15";

    /**
     * 最終検査のコードと名称を取得するモードを示します。
     */
    public static final String MODE_LAST_INSPECT = "16";

    /**
     * 資産管理会社のコードと名称を取得するモードを示します。
     */
    public static final String MODE_ASSETS_CONTROL_CAMPANY = "17";

    /**
     * 資産管理事業所のコードと名称を取得するモードを示します。
     */
    public static final String MODE_ASSETS_CONTROL_ENTERPRISE = "18";

    /**
     * ＳＣ引継のコードと名称を取得するモードを示します。
     */
    public static final String MODE_SC_TRACKING_OVER = "19";

    /**
     * 情報種別のコードと名称を取得するモードを示します。
     */
    public static final String MODE_JOHO_SBT = "20";

    /**
     * 対応優先のコードと名称を取得するモードを示します。
     */
    public static final String MODE_TAIOU_YUSEN = "21";

    /**
     * 警報種別のコードと名称を取得するモードを示します。
     */
    public static final String MODE_KEIHOU_SBT = "22";

    /**
     * ブロック支店を表す取得モード（拡張：現用でなくなったものを含む）です。（2005/5/21 宋）
     */
    public static final String GET_MODE_BLOCK_BRANCH_EXT = "23";

    /**
     * 対応状態のコードと名称を取得するモードを示します。
     */
    public static final String MODE_TAIOU_JYOUTAI = "24";

    /**
     * 結果のリストから取得モードを取得するためのキーです。
     */
    public static final String KEY_MODE = "MODE";

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComMonitorCooperDataBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 取得モードです。
     */
    private String getMode;

    /**
     * 現用でないデータ検索フラグ。
     */
    private boolean invalidDataGetFlg = false;

    /**
     * 東西OPC識別CDです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店CD(キー)です。
     */
    private int sitenKeyCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CD(キー)です。
     */
    private int eigyoKeyCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCD(キー)です。
     */
    private int scKeyCd = NullValueConstants.INT_NULL;

    /**
     * ビルID(キー)です。
     */
    private String billKeyId;

    /**
     * 設置フロアCD(キー)です。
     */
    private int floorKeyCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置ID(キー)です。
     */
    private String sotiKeyId;

    /**
     * 資産管理会社CD（キー）です。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 業拡用組織フラグです。
     */
    private int gykFlg = NullValueConstants.INT_NULL;

    /**
     * 検索結果を保持するArrayListです。
     */
    private ArrayList result = null;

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
     * 検索結果用ArrayList内のマップから現用フラグを取得するためのキーです。
     */
    public static final String GENYOU_FLG = "GENYOU_FLG";

    /**
     * 検索結果用ArrayList内のマップからブロック支店CDを取得するためのキーです。
     */
    public static final String SITEN_CODE = "SITEN_CODE";

    /**
     * 検索結果用ArrayList内のマップから東西ＯＰＣ識別ＣＤを取得するためのキーです。
     */
    public static final String OPSSBT_CD = "OPSSBT_CD";

    /**
     * 検索結果用ArrayList内のマップからブロック支店名称を取得するためのキーです。
     */
    public static final String SITEN_NAME = "SHITEN_NAME";

    /**
     * 検索結果用ArrayList内のマップから県域支店CDを取得するためのキーです。
     */
    public static final String EIGYO_CODE = "EIGYO_CODE";

    /**
     * 検索結果用ArrayList内のマップから県域支店名称を取得するためのキーです。
     */
    public static final String EIGYO_NAME = "EIGYO_NAME";

    /**
     * 検索結果用ArrayList内のマップからサービスセンタCDを取得するためのキーです。
     */
    public static final String SC_CODE = "SC_CODE";

    /**
     * 検索結果用ArrayList内のマップからサービスセンタ名称を取得するためのキーです。
     */
    public static final String SC_NAME = "SC_NAME";

    /**
     * 検索結果用ArrayList内のマップからビルIDを取得するためのキーです。
     */
    public static final String BUILDING_ID = "BUILDING_ID";

    /**
     * 検索結果用ArrayList内のマップからビルランクCDを取得するためのキーです。
     */
    public static final String BUILDING_RANK_CODE = "BUILDING_RANK_CODE";

    /**
     * 検索結果用ArrayList内のマップからビルランクを取得するためのキーです。
     */
    public static final String BUILDING_RANK = "BUILDING_RANK";

    /**
     * 検索結果用ArrayList内のマップからビル名を取得するためのキーです。
     */
    public static final String BUILDING_NAME = "BUILDING_NAME";

    /**
     * 検索結果用ArrayList内のマップからビル読み仮名称を取得するためのキーです。
     */
    public static final String BUILDING_KANA_NAME = "BUILDING_KANA_NAME";

    /**
     * 検索結果用ArrayList内のマップから設置フロアCDを取得するためのキーです。
     */
    public static final String FLOOR_CODE = "FLOOR_CODE";

    /**
     * 検索結果用ArrayList内のマップから設置フロア名称を取得するためのキーです。
     */
    public static final String FLOOR_NAME = "FLOOR_NAME";

    /**
     * 検索結果用ArrayList内のマップから監視装置IDを取得するためのキーです。
     */
    public static final String SOTI_ID = "SOUTI_ID";

    /**
     * 検索結果用ArrayList内のマップから対応装置種別CDを取得するためのキーです。
     */
    public static final String TAIOU_SOTI_SHUBETU_CODE = "TAIOU_SOTI_SHUBETU_CODE";

    /**
     * 検索結果用ArrayList内のマップから監視装置名称(共有)を取得するためのキーです。
     */
    public static final String SOTI_NAME1 = "SOTI_NAME1";

    /**
     * 検索結果用ArrayList内のマップから監視装置名称(個別)を取得するためのキーです。
     */
    public static final String SOTI_NAME2 = "SOTI_NAME2";

    /**
     * 検索結果用ArrayList内のマップから号器を取得するためのキーです。
     */
    public static final String GOKI = "GOKI";
    /**
     * 検索結果用ArrayList内のマップからコンボボックスのキーを取得するためのキーです。
     */
    public static final String COMBO_CODE = "COMBO_CODE";
    /**
     * 検索結果用ArrayList内のマップからコンボボックスの値を取得するためのキーです。
     */
    public static final String COMBO_VIEW = "COMBO_VIEW";

    /**
     * 検索結果用ArrayList内のマップから資産管理会社履歴ＩＤを取得するためのキーです。
     */
    public static final String SISNKAI_RID = "A_SISNKAI_RID";

    /**
     * 検索結果用ArrayList内のマップから資産管理会社ＩＤを取得するためのキーです。
     */
    public static final String SISNKAI_CD = "A_SISNKAI_CD";

    /**
     * 検索結果用ArrayList内のマップから資産管理会社名称を取得するためのキーです。
     */
    public static final String SISNKAI_NM = "A_SISNKAI_NM";

    /**
     * 検索結果用ArrayList内のマップから資産管理事業所を取得するためのキーです。
     */
    public static final String SISNJGSH_CD = "SISNJGSH_CD";

    /**
     * 検索結果用ArrayList内のマップから資産管理事業所を取得するためのキーです。
     */
    public static final String SISNJGSH_NM = "SISNJGSH_NM";

    /**
     * 検索結果用ArrayList内のマップから業拡用組織フラグを取得するためのキーです。
     */
    public static final String GYK_FLG = "A_GYK_FLG";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComMonitorCooperDataBO() {
        super();
        result = new ArrayList();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComMonitorCooperDataBO(AbstractCsMessage requestMessage) {
        super(requestMessage);

        // 同じ型がパラメータとして渡された場合は必要なフィールドをコピー
        if (requestMessage instanceof SComMonitorCooperDataBO) {
            SComMonitorCooperDataBO monitorCooper = (SComMonitorCooperDataBO) requestMessage;
            setMessageId(MESSAGE_ID);
            this.getMode = monitorCooper.getGetMode();
            this.invalidDataGetFlg = monitorCooper.isInvalidDataGetFlg();
            this.sitenKeyCd = monitorCooper.getSitenKeyCd();
            this.eigyoKeyCd = monitorCooper.getEigyoKeyCd();
            this.scKeyCd = monitorCooper.getScKeyCd();
            this.billKeyId = monitorCooper.getBillKeyId();
            this.floorKeyCd = monitorCooper.getFloorKeyCd();
        }
        result = new ArrayList();
    }

    /**
     * <p>[概 要] 取得モードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得モード
     */
    public String getGetMode() {
        return getMode;
    }

    /**
     * <p>[概 要] 取得モードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGetMode 取得モード
     */
    public void setGetMode(String newGetMode) {
        getMode = newGetMode;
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
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpssbtCd() {
        return opssbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpssbtCd 東西OPC識別CD
     */
    public void setOpssbtCd(int newOpssbtCd) {
        opssbtCd = newOpssbtCd;
    }

    /**
     * <p>[概 要] ブロック支店CD(キー)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD(キー)
     */
    public int getSitenKeyCd() {
        return sitenKeyCd;
    }

    /**
     * <p>[概 要] ブロック支店CD(キー)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenKeyCd ブロック支店CD(キー)
     */
    public void setSitenKeyCd(int newSitenKeyCd) {
        sitenKeyCd = newSitenKeyCd;
    }

    /**
     * <p>[概 要] 県域支店CD(キー)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD(キー)
     */
    public int getEigyoKeyCd() {
        return eigyoKeyCd;
    }

    /**
     * <p>[概 要] 県域支店CD(キー)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoKeyCd 県域支店CD(キー)
     */
    public void setEigyoKeyCd(int newEigyoKeyCd) {
        eigyoKeyCd = newEigyoKeyCd;
    }

    /**
     * <p>[概 要] サービスセンタCD(キー)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD(キー)
     */
    public int getScKeyCd() {
        return scKeyCd;
    }

    /**
     * <p>[概 要] サービスセンタCD(キー)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScKeyCd サービスセンタCD(キー)
     */
    public void setScKeyCd(int newScKeyCd) {
        scKeyCd = newScKeyCd;
    }

    /**
     * <p>[概 要] ビルID(キー)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID(キー)
     */
    public String getBillKeyId() {
        return billKeyId;
    }

    /**
     * <p>[概 要] ビルID(キー)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKeyId ビルID(キー)
     */
    public void setBillKeyId(String newBillKeyId) {
        billKeyId = newBillKeyId;
    }

    /**
     * <p>[概 要] 設置フロアCD(キー)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD(キー)
     */
    public int getFloorKeyCd() {
        return floorKeyCd;
    }

    /**
     * <p>[概 要] 設置フロアCD(キー)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorKeyCd 設置フロアCD(キー)
     */
    public void setFloorKeyCd(int newFloorKeyCd) {
        floorKeyCd = newFloorKeyCd;
    }

    /**
     * <p>[概 要] 監視装置ID(キー)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID(キー)
     */
    public String getSotiKeyId() {
        return sotiKeyId;
    }

    /**
     * <p>[概 要] 監視装置ID(キー)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiKeyId 監視装置ID(キー)
     */
    public void setSotiKeyId(String newSotiKeyId) {
        sotiKeyId = newSotiKeyId;
    }

    /**
     * <p>[概 要] 資産管理会社CD(キー)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(キー)
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CD(キー)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD(キー)
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 業拡用組織フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡用組織フラグ
     */
    public int getGykFlg() {
        return gykFlg;
    }

    /**
     * <p>[概 要] 業拡用組織フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGykFlg 業拡用組織フラグ
     */
    public void setGykFlg(int newGykFlg) {
        gykFlg = newGykFlg;
    }

    /**
     * <p>[概 要] 検索結果１レコード分のMapを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] キーにはこのクラスの定数を使用してください。</p>
     * @param map 検索結果１レコード分のMap
     */
    public void addResult(Map map) {
        result.add(map);
    }

    /**
     * <p>[概 要] 検索結果部分をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clearResult() {
        result.clear();
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return List 検索結果のMapを格納したList
     */
    public List getResult() {
        return result;
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果のMapを格納したList
     */
    public void setResult(List newResult) {
        result = (ArrayList)newResult;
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", getMode = ");
        sb.append(getMode);
        sb.append(", opssbtCd = ");
        sb.append(opssbtCd);
        sb.append(", sitenKeyCd = ");
        sb.append(sitenKeyCd);
        sb.append(", eigyoKeyCd = ");
        sb.append(eigyoKeyCd);
        sb.append(", scKeyCd = ");
        sb.append(scKeyCd);
        sb.append(", billKeyId = ");
        sb.append(billKeyId);
        sb.append(", floorKeyCd = ");
        sb.append(floorKeyCd);
        sb.append(", sotiKeyId = ");
        sb.append(sotiKeyId);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);

        if (result != null) {
            for (Iterator it = result.iterator(); it.hasNext();) {
                HashMap row = (HashMap) it.next();
                if (row != null) {
                    sb.append("\n\t" + row.toString());
                }
            }
        }

        return sb.toString();

    }

}

/*
 * $Log: SComMonitorCooperDataBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
