package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp;

import java.sql.Timestamp;
import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchReqBO;

/**
 * <p>[概 要] イベント履歴情報表示の画面間パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <P>[履 歴] 2005/09/03 H0102-0026 対応。</P>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public class EventHistoryDispCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryDispCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面フラグ０：他画面です。
     */
    public static final int GAMEN_FLG_OTHER = 0;

    /**
     * 画面フラグ１：対応基本です。
     */
    public static final int GAMEN_FLG_BASIC = 1;

    /**
     * 画面フラグ２：対応履歴です。
     */
    public static final int GAMEN_FLG_HISTORY = 2;

    /**
     * 出力条件（①発生・復旧時間での時系列）の定数です。
     */
    public static final int OUTPUT_HAHUDT_TIME_SERIES = 1;

    /**
     * 出力条件（②警報画面表示時間での時系列）の定数です。
     */
    public static final int OUTPUT_DISPDT_TIME_SERIES = 2;

    /**
     * 出力条件（③発生・復旧ペアで発生時間による時系列）の定数です。
     */
    public static final int OUTPUT_HAHUDT_PAIR = 3;

    /**
     * 画面フラグです。
     */
    private int gamenFlg = NullValueConstants.INT_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 警報履歴項目のリストです。
     */
    private List eventAlarmHistoryGetList = null;

    /**
     * 警報マスク履歴項目のリストです。
     */
    private List eventAlarmMaskHistoryGetList = null;

    /**
     * 対応基本項目のリストです。
     */
    private List eventSupportBasicGetList = null;

    /**
     * 対応履歴項目のリストです。
     */
    private List eventSupportHistoryGetList = null;

    /**
     * 連絡・情報配信項目のリストです。
     */
    private List eventContactInfoPublishGetList = null;

    /**
     * 一般遠隔制御項目のリストです。
     */
    private List eventGeneralRemoteOperaGetList = null;

    /**
     * MACS空調設備制御項目のリストです。
     */
    private List eventMACSEqipOperaGetList = null;

    /**
     * システム警報試験項目のリストです。
     */
    private List eventSystemAlarmTestGetList = null;

    /**
     * 操作履歴項目(機能起動・データ操作)のリストです。
     */
    private List eventHistoryGetList = null;

    /**
     * 操作履歴項目(警報確認)のリストです。
     */
    private List eventHistoryAlarmGetList = null;

    /**
     * アラーム通知のリストです。
     */
    private List alarmeNotificationGetList = null;

    /**
     * 診断情報のリストです。
     */
    private List sindanInfoGetList = null;

    /**
     * 出力条件です。
     */
    private int outputCondition = 0;

    /**
     * 東西OPC判別フラグです。
     */
    private int weOpcFlg = NullValueConstants.INT_NULL;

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
     * 設置フロア名称です。
     */
    private String floorNm;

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
     * 日付(開始)です。
     */
    private Timestamp startDt;

    /**
     * 日付(終了)です。
     */
    private Timestamp overDt;

    /**
     * 検索条件です。
     */
    private EventHistorySrchReqBO eventSrchBO = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistoryDispCP() {
        super();
    }

    /**
     * <p>[概 要] 画面フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面フラグ
     */
    public int getGamenFlg() {
        return gamenFlg;
    }

    /**
     * <p>[概 要] 画面フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenFlg 画面フラグ
     */
    public void setGamenFlg(int newGamenFlg) {
        gamenFlg = newGamenFlg;
    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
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

    /**
     * <p>[概 要] 警報履歴項目を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴項目
     */
    public List getEventAlarmHistoryGetList() {
        return eventAlarmHistoryGetList;
    }

    /**
     * <p>[概 要] 警報履歴項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventAlarmHistoryGetList 警報履歴項目
     */
    public void setEventAlarmHistoryGetList(List newEventAlarmHistoryGetList) {
        eventAlarmHistoryGetList = newEventAlarmHistoryGetList;
    }

    /**
     * <p>[概 要] 警報マスク履歴項目を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク履歴項目
     */
    public List getEventAlarmMaskHistoryGetList() {
        return eventAlarmMaskHistoryGetList;
    }

    /**
     * <p>[概 要] 警報マスク履歴項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventAlarmMaskHistoryGetList 警報マスク履歴項目
     */
    public void setEventAlarmMaskHistoryGetList(List newEventAlarmMaskHistoryGetList) {
        eventAlarmMaskHistoryGetList = newEventAlarmMaskHistoryGetList;
    }

    /**
     * <p>[概 要] 対応基本項目を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本項目
     */
    public List getEventSupportBasicGetList() {
        return eventSupportBasicGetList;
    }

    /**
     * <p>[概 要] 対応基本項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventSupportBasicGetList 対応基本項目
     */
    public void setEventSupportBasicGetList(List newEventSupportBasicGetList) {
        eventSupportBasicGetList = newEventSupportBasicGetList;
    }

    /**
     * <p>[概 要] 対応履歴項目を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴項目
     */
    public List getEventSupportHistoryGetList() {
        return eventSupportHistoryGetList;
    }

    /**
     * <p>[概 要] 対応履歴項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventSupportHistoryGetList 対応履歴項目
     */
    public void setEventSupportHistoryGetList(List newEventSupportHistoryGetList) {
        eventSupportHistoryGetList = newEventSupportHistoryGetList;
    }

    /**
     * <p>[概 要] 連絡・情報配信項目を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡・情報配信項目
     */
    public List getEventContactInfoPublishGetList() {
        return eventContactInfoPublishGetList;
    }

    /**
     * <p>[概 要] 連絡・情報配信項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventContactInfoPublishGetList 連絡・情報配信項目
     */
    public void setEventContactInfoPublishGetList(List newEventContactInfoPublishGetList) {
        eventContactInfoPublishGetList = newEventContactInfoPublishGetList;
    }

    /**
     * <p>[概 要] 一般遠隔制御項目を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一般遠隔制御項目
     */
    public List getEventGeneralRemoteOperaGetList() {
        return eventGeneralRemoteOperaGetList;
    }

    /**
     * <p>[概 要] 一般遠隔制御項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventGeneralRemoteOperaGetList 一般遠隔制御項目
     */
    public void setEventGeneralRemoteOperaGetList(List newEventGeneralRemoteOperaGetList) {
        eventGeneralRemoteOperaGetList = newEventGeneralRemoteOperaGetList;
    }

    /**
     * <p>[概 要] MACS空調設備制御項目を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調設備制御項目
     */
    public List getEventMACSEqipOperaGetList() {
        return eventMACSEqipOperaGetList;
    }

    /**
     * <p>[概 要] MACS空調設備制御項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventMACSEqipOperaGetList MACS空調設備制御項目
     */
    public void setEventMACSEqipOperaGetList(List newEventMACSEqipOperaGetList) {
        eventMACSEqipOperaGetList = newEventMACSEqipOperaGetList;
    }

    /**
     * <p>[概 要] システム警報試験項目を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験項目
     */
    public List getEventSystemAlarmTestGetList() {
        return eventSystemAlarmTestGetList;
    }

    /**
     * <p>[概 要] システム警報試験項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventSystemAlarmTestGetList システム警報試験項目
     */
    public void setEventSystemAlarmTestGetList(List newEventSystemAlarmTestGetList) {
        eventSystemAlarmTestGetList = newEventSystemAlarmTestGetList;
    }

    /**
     * <p>[概 要] 操作履歴項目(機能起動・データ操作)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 操作履歴項目(機能起動・データ操作)
     */
    public List getEventHistoryGetList() {
        return eventHistoryGetList;
    }

    /**
     * <p>[概 要] 操作履歴項目(機能起動・データ操作)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventHistoryGetList 操作履歴項目(機能起動・データ操作)
     */
    public void setEventHistoryGetList(List newEventHistoryGetList) {
        eventHistoryGetList = newEventHistoryGetList;
    }

    /**
     * <p>[概 要] アラーム通知を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム通知
     */
    public List getAlarmeNotificationGetList() {
        return alarmeNotificationGetList;
    }

    /**
     * <p>[概 要] アラーム通知を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmeNotificationGetList アラーム通知
     */
    public void setAlarmeNotificationGetList(
            List newAlarmeNotificationGetList) {
        alarmeNotificationGetList = newAlarmeNotificationGetList;
    }

    /**
     * <p>[概 要] 診断情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報
     */
    public List getSindanInfoGetList() {
        return sindanInfoGetList;
    }

    /**
     * <p>[概 要] 診断情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanInfoGetList 診断情報
     */
    public void setSindanInfoGetList(
            List newSindanInfoGetList) {
        sindanInfoGetList = newSindanInfoGetList;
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
     * <p>[概 要] 出力条件を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 出力条件
     */
    public int getOutputCondition() {
        return outputCondition;
    }

    /**
     * <p>[概 要] 出力条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOutputCondition 出力条件
     */
    public void setOutputCondition(int newOutputCondition) {
        outputCondition = newOutputCondition;
    }

//    /**
//     * <p>[概 要] 検索条件のＢＯを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 検索条件のＢＯ
//     */
//    public EventHistorySrchReqBO getEventSrchBO() {
//        return eventSrchBO;
//    }
//
//    /**
//     * <p>[概 要] 検索条件のＢＯを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newEventSrchBO 検索条件のＢＯ
//     */
//    public void setEventSrchBO(EventHistorySrchReqBO newEventSrchBO) {
//        eventSrchBO = newEventSrchBO;
//    }

    /**
     * <p>[概 要] 東西OPC判別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC判別フラグ
     */
    public int getWeOpcFlg() {
        return weOpcFlg;
    }

    /**
     * <p>[概 要] 東西OPC判別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWeOpcFlg 東西OPC判別フラグ
     */
    public void setWeOpcFlg(int newWeOpcFlg) {
        weOpcFlg = newWeOpcFlg;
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
     * <p>[概 要] 検索条件のＢＯを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索条件のＢＯ
     */
    public EventHistorySrchReqBO getEventSrchBO() {
        return eventSrchBO;
    }

    /**
     * <p>[概 要] 検索条件のＢＯを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventSrchBO 検索条件のＢＯ
     */
    public void setEventSrchBO(EventHistorySrchReqBO newEventSrchBO) {
        eventSrchBO = newEventSrchBO;
    }
}

/*
 * $Log: EventHistoryDispCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */