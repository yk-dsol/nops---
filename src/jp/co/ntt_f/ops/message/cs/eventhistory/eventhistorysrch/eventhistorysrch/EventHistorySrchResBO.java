package jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <P>[概 要] イベント履歴検索設定機能のレスポンスBOです。</P>
 * <P>[詳 細] 特にありません。</P>
 * <P>[備 考] 特にありません。</P>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <P>[履 歴] 2006/05/22 CWK2-0109SP対応。
 * 　  　　　 2012/02/16 故障管理ID:0001405 対応。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/05/22 山口 優 CWK2-0109SP 画面表示件数閾値対応
 * @author 2012/02/16 方 頴慧 故障管理ID:0001405 対応
 */
public class EventHistorySrchResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * APエラー：支店データありません。
     */
    public static final String RESULT_NO_AREA_DATA = "AE01";

    /**
     * APエラー：件数オーバーエラーメッセージID。
     */
    public static final String OVER_MAXCOUNT_MSG = "AE02";

    /**
     * 最大検索データ件数。
     */
    public static final int SEARCH_DATA_MAX = 1000;

    // CWK2-0109SP 追加開始
    /**
     * 画面表示制限件数
     */
    public static final int DISP_LIMIT_CNT = 5000;
    // CWK2-0109SP 追加終了

    /**
     * 業拡用組織フラグです。
     */
    public static final String GYK_FLG = "A_GYK_FLG";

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
     * 資産管理事務所ＣＤです。
     */
    public static final String SISNJGSH_CD = "A_SISNJGSH_CD";

    /**
     * 資産管理事務所名称です。
     */
    public static final String SISNJGSH_NM = "A_SISNJGSH_NM";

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
     * フロアＣＤです。
     */
    public static final String FLOOR_CD = "A_FLOOR_CD";

    /**
     * フロア名称です。
     */
    public static final String FLOOR_NM = "A_FLOOR_NM";

    /**
     * 監視装置IDを取得するためのキーです。
     */
    public static final String SOTI_ID = "SOUTI_ID";

    /**
     * 監視装置名称(共有)を取得するためのキーです。
     */
    public static final String SOTI_NAME1 = "SOTI_NAME1";

    /**
     * 監視装置名称(個別)を取得するためのキーです。
     */
    public static final String SOTI_NAME2 = "SOTI_NAME2";

    /**
     * 監視装置名称(共有)を取得するためのキーです。
     */
    public static final String SOTI_NM1 = "SOTI_NM1";

    /**
     * 監視装置名称(個別)を取得するためのキーです。
     */
    public static final String SOTI_NM2 = "SOTI_NM2";

    /**
     * 対応装置種別ＣＤを取得するためのキーです。
     */
    public static final String TAIOU_SOTI_SHUBETU_CODE = "TAIOU_SOTI_SHUBETU_CODE";

    /**
     * 号器を取得するためのキーです。
     */
    public static final String GOKI = "A_GOKI";

    /**
     * 設備群ＣＤです。
     */
    public static final String SOTIGN_CD = "A_SOTIGN_CD";

    /**
     * 設備群名称です。
     */
    public static final String SOTIGN_NM = "A_SOTIGN_NM";

    /**
     * 警報（故障）の小区分名称です。
     */
    public static final String TROUBLESKBN_NM = "TROUBLESKBN_NM";

    /**
     * 警報（閾値）の小区分名称です。
     */
    public static final String SIKISKBN_NM = "SIKISKBN_NM";

    /**
     * 警報（通信異常）の小区分名称です。
     */
    public static final String COMMERRSKBN_NM = "COMMERRSKBN_NM";

    /**
     * イベント中区分ＣＤです。
     */
    public static final String EVENT_M_CD = "A_EVENT_M_CD";

    /**
     * イベント中区分名称です。
     */
    public static final String EVENT_M_NM = "A_EVENT_M_NM";

    /**
     * イベント小区分ＣＤです。
     */
    public static final String EVENT_S_CD = "A_EVENT_S_CD";

    /**
     * イベント小区分名称です。
     */
    public static final String EVENT_S_NM = "A_EVENT_S_NM";

    /**
     * 汎用項目ＣＤです。
     */
    public static final String CD = "CD";

    /**
     * 汎用項目名称です。
     */
    public static final String NM = "NM";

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
     * 設備資産管理会社検索結果レコード保持リストです。
     */
    private List mngCompResultList = null;

    /**
     * 設備資産管理事務所検索結果レコード保持リストです。
     */
    private List equipMngOfficeResultList = null;

    /**
     * 設備フロア検索結果レコード保持リストです。
     */
    private List floorResultList = null;

    /**
     * 設備・号器検索結果レコード保持リストです。
     */
    private List setubiResultList = null;

    /**
     * 設備群検索結果レコード保持リストです。
     */
    private List equiGroupResultList = null;

    /**
     * 故障小区分検索結果レコード保持リストです。
     */
    private List troubleSKbnResultList = null;

    /**
     * しきい値小区分検索結果レコード保持リストです。
     */
    private List sikiSKbnResultList = null;

    /**
     * 通信異常小区分検索結果レコード保持リストです。
     */
    private List commErrSKbnResultList = null;

    /**
     * 対応中、小区分検索結果レコード保持リストです。
     */
    private List supportMSKbnResultList = null;

    /**
     * 連絡配信小区分検索結果レコード保持リストです。
     */
    private List contactSKbnResultList = null;

    /**
     * 遠隔制御中区分検索結果レコード保持リストです。
     */
    private List remoteMKbnResultList = null;

    /**
     * 操作中区分検索結果レコード保持リストです。
     */
    private List eventMKbnResultList = null;

    /**
     * 情報連絡配信リストです。
     */
    private List contactInfoPublishList = null;

    /**
     * システム警報試験リストです。
     */
    private List systemAlarmTestList = null;

    /**
     * MACS設備制御リストです。
     */
    private List macsEqipOperaList = null;

    /**
     * 対応履歴リストです。
     */
    private List supportHistoryList = null;

    /**
     * 対応基本リストです。
     */
    private List supportBasicList = null;

    /**
     * 警報情報リストです。
     */
    private List alamHistoryList = null;

    /**
     * 一般遠隔制御リストです。
     */
    private List generalRemoteOperaList = null;

    /**
     * 操作履歴項目(機能起動・データ操作)のリストです。
     */
    private List eventHistoryList = null;

    /**
     * 操作履歴項目(警報確認)のリストです。
     */
    private List eventHistoryAlarmGetList = null;

    /**
     * アラーム通知のリストです。
     */
    private List alarmNotificationGetList = null;

    /**
     * 警報マスクのリストです。
     */
    private List alarmMaskGetList = null;

    /**
     * 診断情報のリストです。
     */
    private List sindanInfoList = null;

    /**
     * 警報情報リストのデータ存在フラグです。
     */
    private boolean alamHistoryListFlg = false;

    /**
     * 警報マスクリストのデータ存在フラグです。
     */
    private boolean alarmMaskGetListFlg = false;

    /**
     * 診断情報リストのデータ存在フラグです。
     */
    private boolean sindanInfoListFlg = false;

    /**
     * 対象データの件数です。
     */
    private int count = 0;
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
     * コンボボックス用検索タイプです。
     */
    private String srchType;

    /**
     * <P>[概 要] コンストラクタです。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     */
    public EventHistorySrchResBO() {}

    /**
     * <P>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param requestMessage コピーの基になるメッセージ
     */
    public EventHistorySrchResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <P>[概 要] 処理結果が異常でtrueを返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 処理結果
     */
    public boolean isProcessResultError() {
        if (!getProcessResult().equals(ProcessResultConstants.NORMAL)) {
            return true;
        }
        return false;
    }

    /**
     * <P>[概 要] ビル情報検索結果を取得します。</P>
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
        // エリア検索結果を保存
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
        // 県域検索結果を保存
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
        // サービスセンタ検索結果を保存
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
     * <P>[概 要] 設備資産管理会社情報検索結果を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 設備資産管理会社情報検索結果
     */
    public void setMngCompResultList(List newResult) {
        // 設備資産管理会社検索結果を保存
        mngCompResultList = newResult;
    }

    /**
     * <P>[概 要] 設備資産管理会社情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設備資産管理会社情報検索結果
     */
    public List getMngCompResultList() {
        return mngCompResultList;
    }

    /**
     * <P>[概 要] 設備資産管理事務所情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設備資産管理事務所情報検索結果
     */
    public List getEquipMngOfficeResultList() {
        return equipMngOfficeResultList;
    }

    /**
     * <P>[概 要] 設備資産管理事務所情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 設備資産管理事務所情報検索結果
     */
    public void setEquipMngOfficeResultList(List newResult) {
        equipMngOfficeResultList = newResult;
    }

    /**
     * <P>[概 要] フロア情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return フロア情報検索結果
     */
    public List getFloorResultList() {
        return floorResultList;
    }

    /**
     * <P>[概 要] フロア情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult フロア情報検索結果
     */
    public void setFloorResultList(List newResult) {
        floorResultList = newResult;
    }

    /**
     * <P>[概 要] 設備・号器情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設備・号器情報検索結果
     */
    public List getSetubiResultList() {
        return setubiResultList;
    }

    /**
     * <P>[概 要] 設備・号器情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 設備・号器情報検索結果
     */
    public void setSetubiResultList(List newResult) {
        setubiResultList = newResult;
    }

    /**
     * <P>[概 要] 設備群情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設備群情報検索結果
     */
    public List getEquiGroupResultList() {
        return equiGroupResultList;
    }

    /**
     * <P>[概 要] 設備群情報検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 設備群情報検索結果
     */
    public void setEquiGroupResultList(List newResult) {
        equiGroupResultList = newResult;
    }

    /**
     * <P>[概 要] 故障小区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 故障小区分検索結果
     */
    public List getTroubleSKbnResultList() {
        return troubleSKbnResultList;
    }

    /**
     * <P>[概 要] 故障小区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 故障小区分検索結果
     */
    public void setTroubleSKbnResultList(List newResult) {
        troubleSKbnResultList = newResult;
    }

    /**
     * <P>[概 要] しきい値小区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return しきい値小区分検索結果
     */
    public List getSikiSKbnResultList() {
        return sikiSKbnResultList;
    }

    /**
     * <P>[概 要] しきい値小区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult しきい値小区分検索結果
     */
    public void setSikiSKbnResultList(List newResult) {
        sikiSKbnResultList = newResult;
    }

    /**
     * <P>[概 要] 通信異常小区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 通信異常小区分検索結果
     */
    public List getCommErrSKbnResultList() {
        return commErrSKbnResultList;
    }

    /**
     * <P>[概 要] 通信異常小区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 通信異常小区分検索結果
     */
    public void setCommErrSKbnResultList(List newResult) {
        commErrSKbnResultList = newResult;
    }

    /**
     * <P>[概 要] 対応中、小区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 対応中、小区分検索結果
     */
    public List getSupportMSKbnResultList() {
        return supportMSKbnResultList;
    }

    /**
     * <P>[概 要] 対応中、小区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 対応中、小区分検索結果
     */
    public void setSupportMSKbnResultList(List newResult) {
        supportMSKbnResultList = newResult;
    }

    /**
     * <P>[概 要] 連絡配信小区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 連絡配信小区分検索結果
     */
    public List getContactSKbnResultList() {
        return contactSKbnResultList;
    }

    /**
     * <P>[概 要] 連絡配信小区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 連絡配信小区分検索結果
     */
    public void setContactSKbnResultList(List newResult) {
        contactSKbnResultList = newResult;
    }

    /**
     * <P>[概 要] 遠隔制御中区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 遠隔制御中区分検索結果
     */
    public List getRemoteMKbnResultList() {
        return remoteMKbnResultList;
    }

    /**
     * <P>[概 要] 遠隔制御中区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 遠隔制御中区分検索結果
     */
    public void setRemoteMKbnResultList(List newResult) {
        remoteMKbnResultList = newResult;
    }

    /**
     * <P>[概 要] 操作中区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 操作中区分検索結果
     */
    public List getEventMKbnResultList() {
        return eventMKbnResultList;
    }

    /**
     * <P>[概 要] 操作中区分検索結果を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newResult 操作中区分検索結果
     */
    public void setEventMKbnResultList(List newResult) {
        eventMKbnResultList = newResult;
    }

    /**
     * <P>[概 要] 情報連絡配信を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 情報連絡配信
     */
    public List getContactInfoPublishList() {
        return contactInfoPublishList;
    }

    /**
     * <P>[概 要] 情報連絡配信を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newContactInfoPublishList 情報連絡配信
     */
    public void setContactInfoPublishList(List newContactInfoPublishList) {
        contactInfoPublishList = newContactInfoPublishList;
    }

    /**
     * <P>[概 要] システム警報試験リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return システム警報試験リスト
     */
    public List getSystemAlarmTestList() {
        return systemAlarmTestList;
    }

    /**
     * <P>[概 要] システム警報試験リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSystemAlarmTestList システム警報試験リスト
     */
    public void setSystemAlarmTestList(List newSystemAlarmTestList) {
        systemAlarmTestList = newSystemAlarmTestList;
    }

    /**
     * <P>[概 要] MACS設備制御リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return MACS設備制御リスト
     */
    public List getMACSEqipOperaList() {
        return macsEqipOperaList;
    }

    /**
     * <P>[概 要] MACS設備制御リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newMACSEqipOperaList MACS設備制御リスト
     */
    public void setMACSEqipOperaList(List newMACSEqipOperaList) {
        macsEqipOperaList = newMACSEqipOperaList;
    }

    /**
     * <P>[概 要] 対応履歴リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 対応履歴リスト
     */
    public List getSupportHistoryList() {
        return supportHistoryList;
    }

    /**
     * <P>[概 要] 対応履歴リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSupportHistoryList 対応履歴リスト
     */
    public void setSupportHistoryList(List newSupportHistoryList) {
        supportHistoryList = newSupportHistoryList;
    }

    /**
     * <P>[概 要] 対応基本リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 対応基本リスト
     */
    public List getSupportBasicList() {
        return supportBasicList;
    }

    /**
     * <P>[概 要] 対応基本リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSupportBasicList 対応基本リスト
     */
    public void setSupportBasicList(List newSupportBasicList) {
        supportBasicList = newSupportBasicList;
    }

    /**
     * <P>[概 要] 警報履歴リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 警報履歴リスト
     */
    public List getAlamHistoryList() {
        return alamHistoryList;
    }

    /**
     * <P>[概 要] 警報履歴リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newAlamHistoryList 警報履歴リスト
     */
    public void setAlamHistoryList(List newAlamHistoryList) {
        alamHistoryList = newAlamHistoryList;
    }

    /**
     * <P>[概 要] 一般遠隔制御リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 一般遠隔制御リスト
     */
    public List getGeneralRemoteOperaList() {
        return generalRemoteOperaList;
    }

    /**
     * <P>[概 要] 一般遠隔制御リストを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newGeneralRemoteOperaList 一般遠隔制御リスト
     */
    public void setGeneralRemoteOperaList(List newGeneralRemoteOperaList) {
        generalRemoteOperaList = newGeneralRemoteOperaList;
    }

    /**
     * <P>[概 要] イベント履歴リストを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return イベント履歴リスト
     */
    public List getEventHistoryList() {
        return eventHistoryList;
    }

    /**
     * <P>[概 要] イベント履歴リストを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newEventHistoryList イベント履歴リスト
     */
    public void setEventHistoryList(List newEventHistoryList) {
        eventHistoryList = newEventHistoryList;
    }

    /**
     * <p>[概 要] アラーム通知を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム通知
     */
    public List getAlarmeNotificationGetList() {
        return alarmNotificationGetList;
    }

    /**
     * <p>[概 要] アラーム通知を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmeNotificationGetList アラーム通知
     */
    public void setAlarmeNotificationGetList(
            List newAlarmeNotificationGetList) {
        alarmNotificationGetList = newAlarmeNotificationGetList;
    }

    /**
     * <p>[概 要] 操作履歴項目(警報確認)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 操作履歴項目(警報確認)
     */
    public List getEventHistoryAlarmGetList() {
        return eventHistoryAlarmGetList;
    }

    /**
     * <p>[概 要] 操作履歴項目(警報確認)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventHistoryAlarmGetList 操作履歴項目(警報確認)
     */
    public void setEventHistoryAlarmGetList(
            List newEventHistoryAlarmGetList) {
        eventHistoryAlarmGetList = newEventHistoryAlarmGetList;
    }

    /**
     * <p>[概 要] 警報マスクリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクリスト
     */
    public List getAlarmMaskGetList() {
        return alarmMaskGetList;
    }

    /**
     * <p>[概 要] 警報マスクリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newList 警報マスクリスト
     */
    public void setAlarmMaskGetList(List newList) {
        alarmMaskGetList = newList;
    }

    /**
     * <p>[概 要] 診断情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報リスト
     */
    public List getSindanInfoList() {
        return sindanInfoList;
    }

    /**
     * <p>[概 要] 診断情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanInfoList 診断情報リスト
     */
    public void setSindanInfoList(List newSindanInfoList) {
        sindanInfoList = newSindanInfoList;
    }

    /**
     * <p>[概 要] 警報情報リストのデータ存在フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報リスト
     */
    public boolean isAlamHistoryListFlg() {
        return alamHistoryListFlg;
    }

    /**
     * <p>[概 要] 警報情報リストのデータ存在フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlamHistoryListFlg 警報情報リストのデータ存在フラグ
     */
    public void setAlamHistoryListFlg(boolean newAlamHistoryListFlg) {
        alamHistoryListFlg = newAlamHistoryListFlg;
    }

    /**
     * <p>[概 要] 警報マスクリストのデータ存在フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクリストのデータ存在フラグ
     */
    public boolean isAlarmMaskGetListFlg() {
        return alarmMaskGetListFlg;
    }

    /**
     * <p>[概 要] 警報マスクリストのデータ存在フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmMaskGetListFlg 警報マスクリストのデータ存在フラグ
     */
    public void setAlarmMaskGetListFlg(boolean newAlarmMaskGetListFlg) {
        alarmMaskGetListFlg = newAlarmMaskGetListFlg;
    }

    /**
     * <p>[概 要] 診断情報リストのデータ存在フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報リストのデータ存在フラグ
     */
    public boolean isSindanInfoListFlg() {
        return sindanInfoListFlg;
    }

    /**
     * <p>[概 要] 診断情報リストのデータ存在フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanInfoListFlg 診断情報リストのデータ存在フラグ
     */
    public void setSindanInfoListFlg(boolean newSindanInfoListFlg) {
        sindanInfoListFlg = newSindanInfoListFlg;
    }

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
    // 故障管理ID:0001405 修正開始
    /**
     * <P>[概 要]  画面表示必要データ総件数を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return  画面表示必要データ総件数
     */
    // 故障管理ID:0001405 修正終了
    public int getCountDataMax() {
        return countDataMax;
    }
    // 故障管理ID:0001405 修正開始
    /**
     * <P>[概 要]  画面表示必要データ総件数を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newInt  画面表示必要データ総件数
     */
    // 故障管理ID:0001405 修正終了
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
     * <P>[概 要] 連動用の検索タイプを取得します。</P>
     * <P>[詳 細] 通常の検索タイプと異なり、下位のコンボボックスが１件の場合に
     * 　　　　　 選択済みにする為のコンボボックス検索タイプを取得します。</P>
     * <P>[備 考] 下位のコンボボックスが１件の場合の連動用です。</P>
     * @return 検索タイプ
     */
    public String getSrchType() {
        return srchType;
    }

    /**
     * <P>[概 要] 連動用の検索タイプを設定します。</P>
     * <P>[詳 細] 通常の検索タイプと異なり、下位のコンボボックスが１件の場合に
     * 　　　　　 選択済みにする為のコンボボックス検索タイプを格納します。</P>
     * <P>[備 考] 下位のコンボボックスが１件の場合の連動用です。</P>
     * @param newSrchType 検索タイプ
     */
    public void setSrchType(String newSrchType) {
        srchType = newSrchType;
    }
}

/*
 * $Log: EventHistorySrchResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
