package jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <P>[概 要] イベント履歴検索設定機能用リクエストBOです。</P>
 * <P>[詳 細] 特にありません。</P>
 * <P>[備 考] 特にありません。</P>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/22 CWK2-0109SP対応。
 * 　  　　　 2012/02/16 故障管理ID:0001405 対応。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川 初版
 * @author 2006/05/22 山口 優 CWK2-0109SP 画面表示件数閾値対応
 * @author 2012/02/16 方 頴慧 故障管理ID:0001405 対応
 */
public class EventHistorySrchReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ブロック支店存在フラグ(存在しない)です。
     */
    public static final int SITEN_FLG_NO = 0;

    /**
     * ブロック支店存在フラグ(存在する)です。
     */
    public static final int SITEN_FLG_EXIST = 1;

    /**
     * コンボボックス用検索タイプです（検索しない）。
     */
    public static final String SEARCH_TYPE_0 = "0";

    /**
     * コンボボックス用検索タイプです（検索します、タイプ１）。
     */
    public static final String SEARCH_TYPE_1 = "1";

    /**
     * コンボボックス用検索タイプです（検索します、タイプ２）。
     */
    public static final String SEARCH_TYPE_2 = "2";

    /**
     * 指定検索方式です（データ件数を取得）。
     */
    public static final int SEARCH_KBN_COUNT = 0;

    /**
     * 指定検索方式です（詳細情報を取得）。
     */
    public static final int SEARCH_KBN_DETAIL = 1;

    /**
     * 処理区分の実行ボタン
     */
    public static final int SYORI_JIKKO = 1;

    /**
     * 処理区分の印刷
     */
    public static final int SYORI_PRINT = 2;

    /**
     * 処理区分のファイル出力
     */
    public static final int SYORI_FILE  = 3;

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
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 設備群CDです。
     */
    private int sotignCd = NullValueConstants.INT_NULL;

    /**
     * 日付(開始)です。
     */
    private Timestamp startDt;

    /**
     * 日付(終了)です。
     */
    private Timestamp overDt;

    /**
     * 出力条件です。
     */
    private int outJoken;

    /**
     * 遷移元フラグです。
     */
    private int gamenFlg = NullValueConstants.INT_NULL;

    /**
     * 初期処理フラグです。
     */
    private int initFlg = NullValueConstants.INT_NULL;

    /**
     * 警報履歴検索フラグです。
     */
    private boolean alarmSrchFlg = false;

    /**
     * 診断情報検索フラグです。
     */
    private boolean sindanSrchFlg = false;

    /**
     * 試験情報検索フラグです。
     */
    private boolean testSrchFlg = false;

    /**
     * 対応検索フラグです。
     */
    private boolean taiouSrchFlg = false;

    /**
     * 連絡･情報配信検索フラグです。
     */
    private boolean contactSrchFlg = false;

    /**
     * 遠隔制御検索フラグです。
     */
    private boolean remoteSrchFlg = false;

    /**
     * 操作履歴検索フラグです。
     */
    private boolean eventSrchFlg = false;

    /**
     * システム警報試験検索フラグです。
     */
    private boolean sysAlarmSrchFlg = false;

    /**
     * 故障検索フラグです。
     */
    private boolean troubleSrchFlg = false;

    /**
     * 故障検索名称（小区分）です。
     */
    private String troubleSSrchNm;

    /**
     * 停電検索フラグです。
     */
    private boolean teiDenSrchFlg = false;

    /**
     * 故障、停電のB系検索フラグです。
     */
    private boolean teiDenBSrchFlg = false;

    /**
     * 閾値検索フラグです。
     */
    private boolean sikiSrchFlg = false;

    /**
     * 閾値検索名称（小区分）です。
     */
    private String sikiSSrchNm;

    /**
     * 通信異常検索フラグです。
     */
    private boolean commErrSrchFlg = false;

    /**
     * 通信異常検索名称（小区分）です。
     */
    private String commErrSSrchNm;

    /**
     * 通信異常のB系検索フラグです。
     */
    private boolean commErrBSrchFlg = false;

    /**
     * 連絡･情報配信検索タイプです。
     */
    private String contactSrchType;

    /**
     * 連絡･情報配信検索名称（小区分）です。
     */
    private String contactSSrchNm;

    /**
     * 遠隔制御検索タイプです。
     */
    private String remoteSrchType;

    /**
     * 遠隔制御検索名称（小区分）です。
     */
    private String remoteMSrchNm;

    /**
     * 操作履歴検索タイプです。
     */
    private String eventSrchType;

    /**
     * 操作履歴検索名称（小区分）です。
     */
    private String eventMSrchNm;

    /**
     * 対応検索タイプ（中区分）です。
     */
    private String taiouMSrchType;

    /**
     * 対応検索名称（中区分）です。
     */
    private String taiouMSrchNm;

    /**
     * 対応検索タイプ（小区分）です。
     */
    private String taiouSSrchType;

    /**
     * 対応検索名称（小区分）です。
     */
    private String taiouSSrchNm;

    /**
     * 閾値検索タイプです。
     */
    private String sikiSrchType;

    /**
     * 通信異常検索タイプです。
     */
    private String commErrSrchType;

    /**
     * 故障検索タイプです。
     */
    private String troubleSrchType;

    /**
     * コンボボックス用検索タイプです。
     */
    private String srchType;

    /**
     * 東西OPC識別CDです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * 指定検索件数です。
     */
    private int srchCount = 0;

    /**
     * 指定検索件方式です。
     */
    private int srchKbn = 0;
    // 故障管理ID:0001405 修正開始
    /**
     * 画面表示必要データ総件数です。
     */
    // 故障管理ID:0001405 修正終了
    private int countDataMax = NullValueConstants.INT_NULL;

    // CWK2-0109SP 追加開始
    /**
     * 画面表示制限件数です。
     */
    private int countDispLimit = NullValueConstants.INT_NULL;
    // CWK2-0109SP 追加終了

    /**
     * 対象データの件数です。
     */
    private int count = 0;

    /**
     * 全国端末判断フラグです。
     */
    private boolean allAreasClientFlg = false;

    /**
     * ブロック支店存在フラグです。
     */
    private int sitenFlg = 0;

    /**
     * 激甚状態です。
     */
    private int gekijinFlg = NullValueConstants.INT_NULL;

    /**
     * ビル名称(混在)です。
     */
    private String billTaNm;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 資産管理会社名称(混在)です。
     */
    private String sisnkaiTaNm;

    /**
     * 画面のボタンをあらわす処理区分です。
     */
    private int syoriKbn;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * 監視装置名称です。
     */
    private String sotiNm;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm;

    /**
     * 設備群名称です。
     */
    private String sotignNm;

    /**
     * <P>[概 要] コンストラクタです。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     */
    public EventHistorySrchReqBO() {
        super();
    }

    /**
     * <P>[概 要] コピーコンストラクタです。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param requestMessage 対象の電文
     */
    public EventHistorySrchReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <P>[概 要] 初期処理フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 初期処理フラグ
     */
    public int getInitFlg() {
        return initFlg;
    }

    /**
     * <P>[概 要] 初期処理フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newInitFlg 初期処理フラグ
     */
    public void setInitFlg(int newInitFlg) {
        initFlg = newInitFlg;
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
     * <P>[概 要] ブロック支店CDを返します。</P>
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
     * <P>[概 要] 県域支店CDを返します。</P>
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
     * <P>[概 要] サービスセンタCDを返します。</P>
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
     * <P>[概 要] ビルIDを返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <P>[概 要] ビルIDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <P>[概 要] 設置フロアCDを返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <P>[概 要] 設置フロアCDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <P>[概 要] 監視装置IDを返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <P>[概 要] 監視装置IDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <P>[概 要] 資産管理会社CDを返します。</P>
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
     * <P>[概 要] 資産管理事業所CDを返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <P>[概 要] 資産管理事業所CDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <P>[概 要] 設備群CDを返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設備群CD
     */
    public int getSotignCd() {
        return sotignCd;
    }

    /**
     * <P>[概 要] 設備群CDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newsotignCd 設備群CD
     */
    public void setSotignCd(int newsotignCd) {
        sotignCd = newsotignCd;
    }

    /**
     * <P>[概 要] 日付(開始)を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 日付(開始)
     */
    public Timestamp getStartDt() {
        return startDt;
    }

    /**
     * <P>[概 要] 日付(開始)を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newstartDt 日付(開始)
     */
    public void setStartDt(Timestamp newstartDt) {
        startDt = newstartDt;
    }

    /**
     * <P>[概 要] 日付(終了)を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 日付(終了)
     */
    public Timestamp getOverDt() {
        return overDt;
    }

    /**
     * <P>[概 要] 日付(終了)を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newoverDt 日付(終了)
     */
    public void setOverDt(Timestamp newoverDt) {
        overDt = newoverDt;
    }

    /**
     * <P>[概 要] 出力条件を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 出力条件
     */
    public int getOutJoken() {
        return outJoken;
    }

    /**
     * <P>[概 要] 出力条件を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newoutJoken 出力条件
     */
    public void setOutJoken(int newoutJoken) {
        outJoken = newoutJoken;
    }
    /**
     * <p>[概 要] 遷移元フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遷移元フラグ
     */
    public int getGamenFlg() {
        return gamenFlg;
    }

    /**
     * <p>[概 要] 遷移元フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenFlg 遷移元フラグ
     */
    public void setGamenFlg(int newGamenFlg) {
        gamenFlg = newGamenFlg;
    }

    /**
     * <P>[概 要] 警報履歴検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 警報履歴検索フラグ
     */
    public boolean getAlarmSrchFlg() {
        return alarmSrchFlg;
    }

    /**
     * <P>[概 要] 警報履歴検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newAlarmSrchFlg 警報履歴検索フラグ
     */
    public void setAlarmSrchFlg(boolean newAlarmSrchFlg) {
        alarmSrchFlg = newAlarmSrchFlg;
    }

    /**
     * <P>[概 要] 診断情報検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 診断情報検索フラグ
     */
    public boolean getSindanSrchFlg() {
        return sindanSrchFlg;
    }

    /**
     * <P>[概 要] 診断情報検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSindanSrchFlg 診断情報検索フラグ
     */
    public void setSindanSrchFlg(boolean newSindanSrchFlg) {
        sindanSrchFlg = newSindanSrchFlg;
    }

    /**
     * <P>[概 要] 試験情報検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 試験情報検索フラグ
     */
    public boolean getTestSrchFlg() {
        return testSrchFlg;
    }

    /**
     * <P>[概 要] 試験情報検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newTestSrchFlg 試験情報検索フラグ
     */
    public void setTestSrchFlg(boolean newTestSrchFlg) {
        testSrchFlg = newTestSrchFlg;
    }

    /**
     * <P>[概 要] 対応検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 対応検索フラグ
     */
    public boolean getTaiouSrchFlg() {
        return taiouSrchFlg;
    }

    /**
     * <P>[概 要] 対応検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newTaiouSrchFlg 対応検索フラグ
     */
    public void setTaiouSrchFlg(boolean newTaiouSrchFlg) {
        taiouSrchFlg = newTaiouSrchFlg;
    }

    /**
     * <P>[概 要] 連絡･情報配信検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 連絡･情報配信検索フラグ
     */
    public boolean getContactSrchFlg() {
        return contactSrchFlg;
    }

    /**
     * <P>[概 要] 連絡･情報配信検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newContactSrchFlg 連絡･情報配信検索フラグ
     */
    public void setContactSrchFlg(boolean newContactSrchFlg) {
        contactSrchFlg = newContactSrchFlg;
    }

    /**
     * <P>[概 要] 遠隔制御検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 遠隔制御検索フラグ
     */
    public boolean getRemoteSrchFlg() {
        return remoteSrchFlg;
    }

    /**
     * <P>[概 要] 遠隔制御検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newRemoteSrchFlg 遠隔制御検索フラグ
     */
    public void setRemoteSrchFlg(boolean newRemoteSrchFlg) {
        remoteSrchFlg = newRemoteSrchFlg;
    }

    /**
     * <P>[概 要] 操作履歴検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 操作履歴検索フラグ
     */
    public boolean getEventSrchFlg() {
        return eventSrchFlg;
    }

    /**
     * <P>[概 要] 操作履歴検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newEventSrchFlg 操作履歴検索フラグ
     */
    public void setEventSrchFlg(boolean newEventSrchFlg) {
        eventSrchFlg = newEventSrchFlg;
    }

    /**
     * <P>[概 要] システム警報試験検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return システム警報試験検索フラグ
     */
    public boolean getSysAlarmSrchFlg() {
        return sysAlarmSrchFlg;
    }

    /**
     * <P>[概 要] システム警報試験検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSysAlarmSrchFlg システム警報試験検索フラグ
     */
    public void setSysAlarmSrchFlg(boolean newSysAlarmSrchFlg) {
        sysAlarmSrchFlg = newSysAlarmSrchFlg;
    }

    /**
     * <P>[概 要] 故障検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 故障検索フラグ
     */
    public boolean getTroubleSrchFlg() {
        return troubleSrchFlg;
    }

    /**
     * <P>[概 要] 故障検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newFlg 故障検索フラグ
     */
    public void setTroubleSrchFlg(boolean newFlg) {
        troubleSrchFlg = newFlg;
    }

    /**
     * <P>[概 要] 停電検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 停電検索フラグ
     */
    public boolean getTeiDenSrchFlg() {
        return teiDenSrchFlg;
    }

    /**
     * <P>[概 要] システム警報試験検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newFlg システム警報試験検索フラグ
     */
    public void setTeiDenSrchFlg(boolean newFlg) {
        teiDenSrchFlg = newFlg;
    }

    /**
     * <P>[概 要] 故障、停電のB系検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 故障、停電のB系検索フラグ
     */
    public boolean getTeiDenBSrchFlg() {
        return teiDenBSrchFlg;
    }

    /**
     * <P>[概 要] 故障、停電のB系検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newFlg 故障、停電のB系検索フラグ
     */
    public void setTeiDenBSrchFlg(boolean newFlg) {
        teiDenBSrchFlg = newFlg;
    }

    /**
     * <P>[概 要] 閾値検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 閾値検索フラグ
     */
    public boolean getSikiSrchFlg() {
        return sikiSrchFlg;
    }

    /**
     * <P>[概 要] 閾値検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newFlg 閾値検索フラグ
     */
    public void setSikiSrchFlg(boolean newFlg) {
        sikiSrchFlg = newFlg;
    }

    /**
     * <P>[概 要] 通信異常検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 通信異常検索フラグ
     */
    public boolean getCommErrSrchFlg() {
        return commErrSrchFlg;
    }

    /**
     * <P>[概 要] 通信異常検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newFlg 通信異常検索フラグ
     */
    public void setCommErrSrchFlg(boolean newFlg) {
        commErrSrchFlg = newFlg;
    }

    /**
     * <P>[概 要] 通信異常のB系検索フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 通信異常のB系検索フラグ
     */
    public boolean getCommErrBSrchFlg() {
        return commErrBSrchFlg;
    }

    /**
     * <P>[概 要] 通信異常のB系検索フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newFlg 通信異常のB系検索フラグ
     */
    public void setCommErrBSrchFlg(boolean newFlg) {
        commErrBSrchFlg = newFlg;
    }

    /**
     * <P>[概 要] 連絡･情報配信検索タイプを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 連絡･情報配信検索タイプ
     */
    public String getContactSrchType() {
        return contactSrchType;
    }

    /**
     * <P>[概 要] 連絡･情報配信検索タイプを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSrchType 連絡･情報配信検索タイプ
     */
    public void setContactSrchType(String newSrchType) {
        contactSrchType = newSrchType;
    }

    /**
     * <P>[概 要] 遠隔制御検索タイプを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 遠隔制御検索タイプ
     */
    public String getRemoteSrchType() {
        return remoteSrchType;
    }

    /**
     * <P>[概 要] 遠隔制御検索タイプを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSrchType 遠隔制御検索タイプ
     */
    public void setRemoteSrchType(String newSrchType) {
        remoteSrchType = newSrchType;
    }

    /**
     * <P>[概 要] 操作履歴検索タイプを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 操作履歴検索タイプ
     */
    public String getEventSrchType() {
        return eventSrchType;
    }

    /**
     * <P>[概 要] 操作履歴検索タイプを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSrchType 操作履歴検索タイプ
     */
    public void setEventSrchType(String newSrchType) {
        eventSrchType = newSrchType;
    }

    /**
     * <P>[概 要] 対応検索タイプ（中区分）を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 対応検索タイプ（中区分）
     */
    public String getTaiouMSrchType() {
        return taiouMSrchType;
    }

    /**
     * <P>[概 要] 対応検索タイプ（中区分）を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSrchType 対応検索タイプ（中区分）
     */
    public void setTaiouMSrchType(String newSrchType) {
        taiouMSrchType = newSrchType;
    }

    /**
     * <P>[概 要] 対応検索タイプ（小区分）を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 対応検索タイプ（小区分）
     */
    public String getTaiouSSrchType() {
        return taiouSSrchType;
    }

    /**
     * <P>[概 要] 対応検索タイプ（小区分）を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSrchType 対応検索タイプ（小区分）
     */
    public void setTaiouSSrchType(String newSrchType) {
        taiouSSrchType = newSrchType;
    }

    /**
     * <P>[概 要] 閾値検索タイプを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 閾値検索タイプ
     */
    public String getSikiSrchType() {
        return sikiSrchType;
    }

    /**
     * <P>[概 要] 閾値検索タイプを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSrchType 閾値検索タイプ
     */
    public void setSikiSrchType(String newSrchType) {
        sikiSrchType = newSrchType;
    }

    /**
     * <P>[概 要] 通信異常検索タイプを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 通信異常検索タイプ
     */
    public String getCommErrSrchType() {
        return commErrSrchType;
    }

    /**
     * <P>[概 要] 通信異常検索タイプを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSrchType 通信異常検索タイプ
     */
    public void setCommErrSrchType(String newSrchType) {
        commErrSrchType = newSrchType;
    }

    /**
     * <P>[概 要] 故障検索タイプを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 故障検索タイプ
     */
    public String getTroubleSrchType() {
        return troubleSrchType;
    }

    /**
     * <P>[概 要] 故障検索タイプを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSrchType 故障検索タイプ
     */
    public void setTroubleSrchType(String newSrchType) {
        troubleSrchType = newSrchType;
    }

    /**
     * <P>[概 要] 東西OPC識別CDを返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 東西OPC識別CD
     */
    public int getOpssbtCd() {
        return opssbtCd;
    }

    /**
     * <P>[概 要] 東西OPC識別CDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newOpssbtCd 東西OPC識別CD
     */
    public void setOpssbtCd(int newOpssbtCd) {
        opssbtCd = newOpssbtCd;
    }

    /**
     * <P>[概 要] 指定検索件数を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 指定検索件数
     */
    public int getSrchCount() {
        return srchCount;
    }

    /**
     * <P>[概 要] 指定検索件数を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newInt 指定検索件数
     */
    public void setSrchCount(int newInt) {
        srchCount = newInt;
    }

    /**
     * <P>[概 要] 指定検索方式を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 指定検索方式
     */
    public int getSrchKbn() {
        return srchKbn;
    }

    /**
     * <P>[概 要] 指定検索方式を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newInt 指定検索方式
     */
    public void setSrchKbn(int newInt) {
        srchKbn = newInt;
    }
    // 故障管理ID:0001405 修正開始
    /**
     * <P>[概 要] 画面表示必要データ総件数を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 画面表示必要データ総件数
     */
    // 故障管理ID:0001405 修正終了
    public int getCountDataMax() {
        return countDataMax;
    }
    // 故障管理ID:0001405 修正開始
    /**
     * <P>[概 要]画面表示必要データ総件数を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newInt 画面表示必要データ総件数
     */
    // 故障管理ID:0001405 修正開始
    public void setCountDataMax(int newInt) {
        countDataMax = newInt;
    }

    // CWK2-0109SP 追加開始
    /**
     * <P>[概 要] 画面表示制限件数を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] CWK2-0109SP 対応により追加。</P>
     * @return 画面表示制限件数
     */
    public int getCountDispLimit() {
        return countDispLimit;
    }

    /**
     * <P>[概 要] 画面表示制限件数を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] CWK2-0109SP 対応により追加。</P>
     * @param newInt 画面表示制限件数
     */
    public void setCountDispLimit(int newInt) {
        countDispLimit = newInt;
    }
    // CWK2-0109SP 追加終了

    /**
     * <P>[概 要] 対象データの件数を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 対象データの件数
     */
    public int getCount() {
        return count;
    }

    /**
     * <P>[概 要] 対象データの件数を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newInt 対象データの件数
     */
    public void setCount(int newInt) {
        count = newInt;
    }

    /**
     * <P>[概 要] 全国端末判断フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 全国端末判断フラグ
     */
    public boolean getAllAreasClient() {
        return allAreasClientFlg;
    }

    /**
     * <P>[概 要] 全国端末判断フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newBoolean 全国端末判断フラグの値
     */
    public void setAllAreasClient(boolean newBoolean) {
        allAreasClientFlg = newBoolean;
    }

    /**
     * <P>[概 要] ブロック支店存在フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return ブロック支店存在フラグ
     */
    public int getSitenFlg() {
        return sitenFlg;
    }

    /**
     * <P>[概 要] ブロック支店存在フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newInt ブロック支店存在フラグの値
     */
    public void setSitenFlg(int newInt) {
        sitenFlg = newInt;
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
     * <p>[概 要] ビル名称(混在)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称(混在)
     */
    public String getBillTaNm() {
        return billTaNm;
    }

    /**
     * <p>[概 要] ビル名称(混在)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTaNm ビル名称(混在)
     */
    public void setBillTaNm(String newBillTaNm) {
        billTaNm = newBillTaNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称(混在)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称(混在)
     */
    public String getSisnkaiTaNm() {
        return sisnkaiTaNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称(混在)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiTaNm 資産管理会社名称(混在)
     */
    public void setSisnkaiTaNm(String newSisnkaiTaNm) {
        sisnkaiTaNm = newSisnkaiTaNm;
    }

    /**
     * <p>[概 要] 処理区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理区分
     */
    public int getSyoriKbn() {
        return syoriKbn;
    }

    /**
     * <p>[概 要] 処理区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyoriKbn 処理区分
     */
    public void setSyoriKbn(int newSyoriKbn) {
        syoriKbn = newSyoriKbn;
    }

    /**
     * <P>[概 要] ブロック支店名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return ブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <P>[概 要] ブロック支店名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        sitenNm = newSitenNm;
    }

    /**
     * <P>[概 要] 県域支店名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <P>[概 要] 県域支店名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <P>[概 要] サービスセンタ名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <P>[概 要] サービスセンタ名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <P>[概 要] ビル名称を返します。</P>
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
     * <P>[概 要] 設置フロア名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <P>[概 要] 設置フロア名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <P>[概 要] 監視装置名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 監視装置名称
     */
    public String getSotiNm() {
        return sotiNm;
    }

    /**
     * <P>[概 要] 監視装置名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSotiNm 監視装置名称
     */
    public void setSotiNm(String newSotiNm) {
        sotiNm = newSotiNm;
    }

    /**
     * <P>[概 要] 資産管理会社名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 資産管理会社名称
     */
    public String getSisnkaiNm() {
        return sisnkaiNm;
    }

    /**
     * <P>[概 要] 資産管理会社名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSisnkaiNm 資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {
        sisnkaiNm = newSisnkaiNm;
    }

    /**
     * <P>[概 要] 資産管理事業所名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {
        return sisnjgshNm;
    }

    /**
     * <P>[概 要] 資産管理事業所名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSisnjgshNm 資産管理事業所名称
     */
    public void setSisnjgshNm(String newSisnjgshNm) {
        sisnjgshNm = newSisnjgshNm;
    }

    /**
     * <P>[概 要] 設備群名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設備群名称
     */
    public String getSotignNm() {
        return sotignNm;
    }

    /**
     * <P>[概 要] 設備群名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSotignNm 設備群名称
     */
    public void setSotignNm(String newSotignNm) {
        sotignNm = newSotignNm;
    }

    /**
     * <P>[概 要] 故障検索名称（小区分）を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 故障検索名称（小区分）
     */
    public String getTroubleSSrchNm() {
        return troubleSSrchNm;
    }

    /**
     * <P>[概 要] 故障検索名称（小区分）を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newTroubleSSrchNm 故障検索名称（小区分）
     */
    public void setTroubleSSrchNm(String newTroubleSSrchNm) {
        troubleSSrchNm = newTroubleSSrchNm;
    }

    /**
     * <P>[概 要] 閾値検索名称（小区分）を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 閾値検索名称（小区分）
     */
    public String getSikiSSrchNm() {
        return sikiSSrchNm;
    }

    /**
     * <P>[概 要] 閾値検索名称（小区分）を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSikiSSrchNm 閾値検索名称（小区分）
     */
    public void setSikiSSrchNm(String newSikiSSrchNm) {
        sikiSSrchNm = newSikiSSrchNm;
    }

    /**
     * <P>[概 要] 通信異常検索名称（小区分）を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 通信異常検索名称（小区分）
     */
    public String getCommErrSSrchNm() {
        return commErrSSrchNm;
    }

    /**
     * <P>[概 要] 通信異常検索名称（小区分）を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newCommErrSSrchNm 通信異常検索名称（小区分）
     */
    public void setCommErrSSrchNm(String newCommErrSSrchNm) {
        commErrSSrchNm = newCommErrSSrchNm;
    }

    /**
     * <P>[概 要] 対応検索タイプ名称（中区分）を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 対応検索タイプ名称（中区分）
     */
    public String getTaiouMSrchNm() {
        return taiouMSrchNm;
    }

    /**
     * <P>[概 要] 対応検索タイプ名称（中区分）を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newTaiouMSrchNm 対応検索タイプ名称（中区分）
     */
    public void setTaiouMSrchNm(String newTaiouMSrchNm) {
        taiouMSrchNm = newTaiouMSrchNm;
    }

    /**
     * <P>[概 要] 対応検索タイプ名称（小区分）を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 対応検索タイプ名称（小区分）
     */
    public String getTaiouSSrchNm() {
        return taiouSSrchNm;
    }

    /**
     * <P>[概 要] 対応検索タイプ名称（小区分）を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newTaiouSSrchNm 対応検索タイプ名称（小区分）
     */
    public void setTaiouSSrchNm(String newTaiouSSrchNm) {
        taiouSSrchNm = newTaiouSSrchNm;
    }

    /**
     * <P>[概 要] 連絡･情報配信検索名称（小区分）を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 連絡･情報配信検索名称（小区分）
     */
    public String getContactSSrchNm() {
        return contactSSrchNm;
    }

    /**
     * <P>[概 要] 連絡･情報配信検索名称（小区分）を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newContactSSrchNm 連絡･情報配信検索名称（小区分）
     */
    public void setContactSSrchNm(String newContactSSrchNm) {
        contactSSrchNm = newContactSSrchNm;
    }

    /**
     * <P>[概 要] 遠隔制御検索名称（小区分）を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 遠隔制御検索名称（小区分）
     */
    public String getRemoteMSrchNm() {
        return remoteMSrchNm;
    }

    /**
     * <P>[概 要] 遠隔制御検索名称（小区分）を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newRemoteMSrchNm 遠隔制御検索名称（小区分）
     */
    public void setRemoteMSrchNm(String newRemoteMSrchNm) {
        remoteMSrchNm = newRemoteMSrchNm;
    }

    /**
     * <P>[概 要] 操作履歴検索名称（小区分）を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 操作履歴検索名称（小区分）
     */
    public String getEventMSrchNm() {
        return eventMSrchNm;
    }

    /**
     * <P>[概 要] 操作履歴検索名称（小区分）を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newEventMSrchNm 操作履歴検索名称（小区分）
     */
    public void setEventMSrchNm(String newEventMSrchNm) {
        eventMSrchNm = newEventMSrchNm;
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
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sotignCd = ");
        sb.append(sotignCd);
        sb.append(", startDt = ");
        sb.append(startDt);
        sb.append(", overtDt = ");
        sb.append(overDt);
        sb.append(", outJoken = ");
        sb.append(outJoken);
        sb.append(", alarmSrchFlg = ");
        sb.append(alarmSrchFlg);
        sb.append(", sindanSrchFlg = ");
        sb.append(sindanSrchFlg);
        sb.append(", testSrchFlg = ");
        sb.append(testSrchFlg);
        sb.append(", taiouSrchFlg = ");
        sb.append(taiouSrchFlg);
        sb.append(", contactSrchFlg = ");
        sb.append(contactSrchFlg);
        sb.append(", remoteSrchFlg = ");
        sb.append(remoteSrchFlg);
        sb.append(", eventSrchFlg = ");
        sb.append(eventSrchFlg);
        sb.append(", sysAlarmSrchFlg = ");
        sb.append(sysAlarmSrchFlg);
        sb.append(", remoteSrchType = ");
        sb.append(remoteSrchType);
        sb.append(", eventSrchType = ");
        sb.append(eventSrchType);
        sb.append(", taiouSrchType = ");
        sb.append(taiouMSrchType);
        sb.append(", countDataMax = ");
        sb.append(countDataMax);
        // CWK2-0109SP 追加開始
        sb.append(", countDispLimit = ");
        sb.append(countDispLimit);
        // CWK2-0109SP 追加終了
        sb.append(", count = ");
        sb.append(count);
        sb.append(", allAreasClientFlg = ");
        sb.append(allAreasClientFlg);
        sb.append(", sitenFlg = ");
        sb.append(sitenFlg);
        sb.append(", gekijinFlg = ");
        sb.append(gekijinFlg);
        sb.append(", billTaNm = ");
        sb.append(billTaNm);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sisnkaiTaNm = ");
        sb.append(sisnkaiTaNm);
        sb.append(", syoriKbn = ");
        sb.append(syoriKbn);
        return sb.toString();
    }
}

/*
 * $Log: EventHistorySrchReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
