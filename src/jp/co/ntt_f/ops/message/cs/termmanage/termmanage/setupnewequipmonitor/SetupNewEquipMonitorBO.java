package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 新設中設備監視設定画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2_05, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/18 v2_2-20 変更 </p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2007/01/18 小西仁志 v2_2-20変更
 */
public final class SetupNewEquipMonitorBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0011";

    /**
     * 遷移元画面判別フラグです
     */
    private int calledProcessId = NullValueConstants.INT_NULL;

    /**
     * 監視状況表示画面から遷移した状態を表す値です。
     */
    public static final int STTN_MONITOR_TERM = 1;

    /**
     * 監視区域表示（災対・情報表示・お客様監視）画面から遷移した状態を表す値です。
     */
    public static final int AREA_MESR_INFO_CUST_TERM = 2;

    /**
     * 選択されたエリアコードです。
     */
    private int selectedBlockCd = NullValueConstants.INT_NULL;

    /**
     * 選択された県域コードです。
     */
    private int selectedPreCd = NullValueConstants.INT_NULL;

    /**
     * 新設中設備デフォルト設定の選択状態を表す値です。
     */
    private int sinsetuStatus = NullValueConstants.INT_NULL;

    /**
     * 設定状況CDです。(監視区域表示遷移時に発行するSQLを区別するために使用します)
     */
    private int setteiCd = NullValueConstants.INT_NULL;

    /**
     * 新設中設備デフォルト設定です。(設定状況CDです)
     */
    private int setteiCdRadio = NullValueConstants.INT_NULL;

    /**
     * ブロックコンボボックス情報です。
     */
    private List blockComboList = null;

    /**
     * 県域コンボボックス情報です。
     */
    private List preComboList  = null;

    /**
     * 設定設備一覧情報です。
     */
    private List setUpTableDetail = null;

    /**
     * 検索結果一覧情報です。
     */
    private List searchTableDetail = null;

    /**
     * ブロック支店ＣＤ(コンボ用)です。
     */
    private int blockCdCombo = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称(コンボ用)です。
     */
    private String blockNameCombo = null;

    /**
     * 県域支店ＣＤ(コンボ用)です。
     */
    private int prefCdCombo = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称(コンボ用)です。
     */
    private String prefNameCombo = null;

    /**
     * ブロック支店ＣＤです。
     */
    private int blockCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String blockName = null;

    /**
     * 県域支店ＣＤです。
     */
    private int prefCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String prefName = null;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scName = null;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * ビルランク名称です。
     */
    private String billRankName = null;

    /**
     * ビル名称です。
     */
    private String billName = null;

    //v2_2-20追加開始
    /**
     * ビル読み仮名です。
     */
    private String billKnm = null;
    //v2_2-20追加終了

    /**
     * フロアコードです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * フロア名称です。
     */
    private String floorName = null;

    /**
     * 装置IDです。
     */
    private String sotiId = null;

    /**
     * 監視装置名称(共有)です。
     */
    private String sotiName1 = null;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotiName2 = null;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称です。
     */
    private String sisnKanName = null;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnJgshName = null;

    /**
     * 機器品名ＣＤです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 運用状態フラグです。
     */
    private boolean operationFlg;

    /**
     * 処理IDです。
     */
    private String processId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupNewEquipMonitorBO() {
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  requestMessage  CS間電文
     */
    public SetupNewEquipMonitorBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 遷移元画面判別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遷移元画面判別フラグ
     */
    public int getCalledProcessId() {
        return calledProcessId;
    }

    /**
     * <p>[概 要] 選択されたブロックコードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択されたブロックコード
     */
    public int getSelectedBlockCd() {
        return selectedBlockCd;
    }

    /**
     * <p>[概 要] 選択された県域コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された県域コード
     */
    public int getSelectedPreCd() {
        return selectedPreCd;
    }

    /**
     * <p>[概 要] 新設中設備デフォルト設定の選択状態を表す値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中設備デフォルト設定の選択状態を表す値
     */
    public int getSinsetuStatus() {
        return sinsetuStatus;
    }

    /**
     * <p>[概 要] 設定状況コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定状況コード
     */
    public int getSetteiCd() {
        return setteiCd;
    }

    /**
     * <p>[概 要] 新設中設備デフォルト設定の値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中設備デフォルト設定の値
     */
    public int getSetteiCdRadio() {
        return setteiCdRadio;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getBlockCd() {
        return blockCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤ(コンボ用)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ(コンボ用)
     */
    public int getBlockCdCombo() {
        return blockCdCombo;
    }

    /**
     * <p>[概 要] ブロック支店名称(コンボ用)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称(コンボ用)
     */
    public String getBlockNameCombo() {
        return blockNameCombo;
    }

    /**
     * <p>[概 要] 県域支店ＣＤ(コンボ用)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ(コンボ用)
     */
    public int getPrefCdCombo() {
        return prefCdCombo;
    }

    /**
     * <p>[概 要] 県域支店名称(コンボ用)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称(コンボ用)
     */
    public String getPrefNameCombo() {
        return prefNameCombo;
    }

    /**
     * <p>[概 要] ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getBlockName() {
        return blockName;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getPrefCd() {
        return prefCd;
    }

    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getPrefName() {
        return prefName;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScName() {
        return scName;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillName() {
        return billName;
    }

    //v2_2-20追加開始
    /**
     * <p>[概 要] ビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getBillKnm() {
        return billKnm;
    }
    //v2_2-20追加終了

    /**
     * <p>[概 要] ビルランク名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    public String getBillRankName() {
        return billRankName;
    }

    /**
     * <p>[概 要] フロアコードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコード
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロア名称
     */
    public String getFloorName() {
        return floorName;
    }

    /**
     * <p>[概 要] 装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置名称(共有)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(共有)
     */
    public String getSotiName1() {
        return sotiName1;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotiName2() {
        return sotiName2;
    }

    /**
     * <p>[概 要] 号機を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号機
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnKanName() {
        return sisnKanName;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnJgshName() {
        return sisnJgshName;
    }

    /**
     * <p>[概 要] 運用状態フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運用状態フラグ
     */
    public boolean getOperationFlg() {
        return operationFlg;
    }

    /**
     * <p>[概 要] 処理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理ID
     */
    public String getProcessId() {
        return processId;
    }

    /**
     * <p>[概 要] ブロックコンボボックス情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロックコンボボックス情報
     */
    public List getBlockComboList() {
        return blockComboList;
    }

    /**
     * <p>[概 要] 県域コンボボックス情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域コンボボックス情報
     */
    public List getPreComboList() {
        return preComboList;
    }

    /**
     * <p>[概 要] 検索結果一覧情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果一覧情報
     */
    public List getSearchTableDetail() {
        return searchTableDetail;
    }

    /**
     * <p>[概 要] 設定設備一覧情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定設備一覧情報
     */
    public List getSetUpTableDetail() {
        return setUpTableDetail;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    public long getKikiCd() {
        return kikiCd;
    }

    /**
     * <p>[概 要] 遷移元画面判別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCalledProcessId 遷移元画面判別フラグ
     */
    public void setCalledProcessId(int newCalledProcessId) {
        calledProcessId = newCalledProcessId;
    }

    /**
     * <p>[概 要] 選択されたブロックコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedBlockCd 選択されたブロックコード
     */
    public void setSelectedBlockCd(int newSelectedBlockCd) {
        selectedBlockCd = newSelectedBlockCd;
    }

    /**
     * <p>[概 要] 選択された県域コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedPreCd 選択された県域コード
     */
    public void setSelectedPreCd(int newSelectedPreCd) {
        selectedPreCd = newSelectedPreCd;
    }

    /**
     * <p>[概 要] 新設中設備デフォルト設定の選択状態を表す値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuStatus 新設中設備デフォルト設定の選択状態を表す値
     */
    public void setSinsetuStatus(int newSinsetuStatus) {
        sinsetuStatus = newSinsetuStatus;
    }

    /**
     * <p>[概 要] 設定状況コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteiCd 設定状況コード
     */
    public void setSetteiCd(int newSetteiCd) {
        setteiCd = newSetteiCd;
    }

    /**
     * <p>[概 要] 新設中設備デフォルト設定の値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteiCdRadio 新設中設備デフォルト設定の値
     */
    public void setSetteiCdRadio(int newSetteiCdRadio) {
        setteiCdRadio = newSetteiCdRadio;
    }

    /**
     * <p>[概 要] ブロック支店名称(コンボ用)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlockNameCombo ブロック支店名称(コンボ用)
     */
    public void setBlockNameCombo(String newBlockNameCombo) {
        blockNameCombo = newBlockNameCombo;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤ(コンボ用)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlockCdCombo ブロック支店ＣＤ(コンボ用)
     */
    public void setBlockCdCombo(int newBlockCdCombo) {
        blockCdCombo = newBlockCdCombo;
    }

    /**
     * <p>[概 要] 県域支店ＣＤ(コンボ用)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPrefCdCombo 県域支店ＣＤ(コンボ用)
     */
    public void setPrefCdCombo(int newPrefCdCombo) {
        prefCdCombo = newPrefCdCombo;
    }

    /**
     * <p>[概 要] 県域支店名称(コンボ用)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPrefNameCombo 県域支店名称(コンボ用)
     */
    public void setPrefNameCombo(String newPrefNameCombo) {
        prefNameCombo = newPrefNameCombo;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlockCd ブロック支店CD
     */
    public void setBlockCd(int newBlockCd) {
        blockCd = newBlockCd;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlockName ブロック支店名称
     */
    public void setBlockName(String newBlockName) {
        blockName = newBlockName;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPrefCd 県域支店CD
     */
    public void setPrefCd(int newPrefCd) {
        prefCd = newPrefCd;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPrefName 県域支店名称
     */
    public void setPrefName(String newPrefName) {
        prefName = newPrefName;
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
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScName サービスセンタ名称
     */
    public void setScName(String newScName) {
        scName = newScName;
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
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillName ビル名称
     */
    public void setBillName(String newBillName) {
        billName = newBillName;
    }

    //v2_2-20追加開始
    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル名称
     */
    public void setBillKnm(String newBillKnm) {
        billKnm = newBillKnm;
    }
    //v2_2-20追加終了

    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRankName ビルランク名称
     */
    public void setBillRankName(String newBillRankName) {
        billRankName = newBillRankName;
    }

    /**
     * <p>[概 要] フロアコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd フロアコード
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorName フロア名称
     */
    public void setFloorName(String newFloorName) {
        floorName = newFloorName;
    }

    /**
     * <p>[概 要] 装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiName1 監視装置名称(共有)
     */
    public void setSotiName1(String newSotiName1) {
        sotiName1 = newSotiName1;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiName2 監視装置名称(個別)
     */
    public void setSotiName2(String newSotiName2) {
        sotiName2 = newSotiName2;
    }

    /**
     * <p>[概 要] 号機を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号機
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnKanName 資産管理会社名称
     */
    public void setSisnKanName(String newSisnKanName) {
        sisnKanName = newSisnKanName;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnJgshName 資産管理事業所名称
     */
    public void setSisnJgshName(String newSisnJgshName) {
        sisnJgshName = newSisnJgshName;
    }

    /**
     * <p>[概 要] 運用状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOperationFlg 運用状態
     */
    public void setOperationFlg(boolean newOperationFlg) {
        operationFlg = newOperationFlg;
    }

    /**
     * <p>[概 要] 処理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessId 処理ID
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] ブロックコンボボックス情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlockComboList ブロックコンボボックス情報
     */
    public void setBlockComboList(List newBlockComboList) {
        blockComboList = newBlockComboList;
    }

    /**
     * <p>[概 要] 県域コンボボックス情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPreComboList 県域コンボボックス情報
     */
    public void setPreComboList(List newPreComboList) {
        preComboList = newPreComboList;
    }

    /**
     * <p>[概 要] 検索結果一覧情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSearchTableDetail 検索結果一覧情報
     */
    public void setSearchTableDetail(List newSearchTableDetail) {
        searchTableDetail = newSearchTableDetail;
    }

    /**
     * <p>[概 要] 設定設備一覧情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetUpTableDetail 設定設備一覧情報
     */
    public void setSetUpTableDetail(List newSetUpTableDetail) {
        setUpTableDetail = newSetUpTableDetail;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd kikiCd 機器品名ＣＤ
     */
    public void setKikiCd(long newKikiCd) {
        kikiCd = newKikiCd;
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
        sb.append(", blockCd = ");
        sb.append(blockCd);
        sb.append(", blockName = ");
        sb.append(blockName);
        sb.append(", prefCd = ");
        sb.append(prefCd);
        sb.append(", prefName = ");
        sb.append(prefName);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scName = ");
        sb.append(scName);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billRankName = ");
        sb.append(billRankName);
        sb.append(", billName = ");
        sb.append(billName);
        //v2_2-20追加開始
        sb.append(", billKnm = ");
        sb.append(billKnm);
        //v2_2-20追加終了
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", calledProcessId = ");
        sb.append(calledProcessId);
        sb.append(", selectedBlockCd = ");
        sb.append(selectedBlockCd);
        sb.append(", setteiCd = ");
        sb.append(setteiCd);
        sb.append(", setteiCdRadio = ");
        sb.append(setteiCdRadio);
        sb.append(", selectedPreCd = ");
        sb.append(selectedPreCd);
        sb.append(", sinsetuStatus = ");
        sb.append(sinsetuStatus);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorName = ");
        sb.append(floorName);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sotiName1 = ");
        sb.append(sotiName1);
        sb.append(", sotiName2 = ");
        sb.append(sotiName2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sisnKanName = ");
        sb.append(sisnKanName);
        sb.append(", sisnJgshName = ");
        sb.append(sisnJgshName);
        sb.append(", operationFlg = ");
        sb.append(operationFlg);
        sb.append(", blockCdCombo = ");
        sb.append(blockCdCombo);
        sb.append(", blockNameCombo = ");
        sb.append(blockNameCombo);
        sb.append(", prefCdCombo = ");
        sb.append(prefCdCombo);
        sb.append(", prefNameCombo = ");
        sb.append(prefNameCombo);
        sb.append(", blockComboList = {");
        if (blockComboList != null) {
            for (int i = 0; i < blockComboList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(blockComboList.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", preComboList = {");
        if (preComboList != null) {
            for (int i = 0; i < preComboList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(preComboList.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", setUpTableDetail = {");
        if (setUpTableDetail != null) {
            for (int i = 0; i < setUpTableDetail.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(setUpTableDetail.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", searchTableDetail = {");
        if (searchTableDetail != null) {
            for (int i = 0; i < searchTableDetail.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(searchTableDetail.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: SetupNewEquipMonitorBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */