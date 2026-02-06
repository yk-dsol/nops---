package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

// CWK2-0168 SI4 追加開始
import java.sql.Timestamp;
// CWK2-0168 SI4 追加終了

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御」実行ボタン押下要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/04/15 梅崎 聡 CWK2-0011 SP 対応。
              2006/05/09 梅崎 聡 CWK2-0168 SI4 対応。
              2006/05/19 梅崎 聡 CWK2-0083 SP 対応。
              2006/08/24 瀧宮 善正 CWK2-0228 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/15 梅崎 聡 CWK2-0011 SP 故障対応
 * @author 2006/05/09 梅崎 聡 CWK2-0168 SI4 故障対応
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/08/24 瀧宮 善正 CWK2-0228 PT2 故障対応
 */
public class MACSAirconActButtonPushReqMsgBO extends
                AbstractMACSAirconRemoteCtrlRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconActButtonPushReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 制御用ユーザIDです。
     */
    private String ctrlUserId;

    /**
     * 制御用担当者名です。
     */
    private String ctrlUserNm;

    /**
     * 制御用会社名称です。
     */
    private String ctrlCompNm;

    /**
     * 制御用部署名称です。
     */
    private String ctrlUserBumnNm;

    /**
     * 端末種別名称です。
     */
    private String termKindName;

    /**
     * セッションIDです。
     */
    private String sessionId;

    /**
     * 画面IDです。
     */
    private String gamenId;

    /**
     * 保守Web識別フラグです。
     */
    private int hwebFlg = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 遠隔制御設定IDです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * 装置区分CDです。
     */
    private int sotikbnCd = NullValueConstants.INT_NULL;

    /**
     * 温度情報グループIDです。
     */
    private long ondgId = NullValueConstants.LONG_NULL;

    /**
     * 運転状態グループIDです。
     */
    private long untngId = NullValueConstants.LONG_NULL;

    /**
     * 運転モードCDです。
     */
    private int untnCd = NullValueConstants.INT_NULL;

    /**
     * 変更要求運転状態情報繰り返し数です。
     */
    private int chgReqOpeStatInfoGroupNum = 0;

    /**
     * 変更要求運転状態情報です。
     */
    private ChgReqOpeStatInfoGroup[] chgReqOpeStatInfoGroup;

    /**
     * 変更要求温度設定値情報繰り返し数です。
     */
    private int chgReqTemptSetupValInfoGroupNum = 0;

    /**
     * 変更要求温度設定値情報です。
     */
    private ChgReqTemptSetupValInfoGroup[] chgReqTemptSetupValInfoGroup;

    /**
     * 強制実行フラグです。
     */
    private boolean compleActFlg = false;

    // CWK2-0011SP 追加開始
    /**
     * 要求制限有無フラグです。
     */
    private boolean requestLimitFlg = false;
    // CWK2-0011SP 追加終了

    // CWK2-0168 SI4 追加開始
    /**
     * 前回取得日時です。
     */
    private Timestamp beforeGetTime;
    // CWK2-0168 SI4 追加終了

    // CWK2-0083 SP 追加開始
    /**
     * ユニット設定値情報です。
     */
    private UnitSetupStatGroup[] unitSetupStatGroup;
    // CWK2-0083 SP 追加終了

    //CWK2-0228PT2 追加開始
    /**
     * 運転状態項目取得結果です。
     */
    private int opeStatKomokuKekka = NullValueConstants.INT_NULL;
    //CWK2-0228PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconActButtonPushReqMsgBO() {

        super();

        // メッセージID「BD0401」
        setMessageId(AbstractMACSAirconRemoteCtrlRequestMsgBO.MESSAGE_ID);
        // 分岐タイプ「実行ボタン押下処理」
        super.setDesisionType(AbstractMACSAirconRemoteCtrlRequestMsgBO.DESISION_TYPE_P_2);
    }


    /**
     * <p>[概 要] 制御用ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用ユーザID
     */
    public String getCtrlUserId() {

        return ctrlUserId;
    }


    /**
     * <p>[概 要] 制御用ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtrlUserId 制御用ユーザID
     */
    public void setCtrlUserId(String newCtrlUserId) {

        ctrlUserId = newCtrlUserId;
    }


    /**
     * <p>[概 要] 制御用担当者名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用担当者名
     */
    public String getCtrlUserNm() {

        return ctrlUserNm;
    }


    /**
     * <p>[概 要] 制御用担当者名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtrlUserNm 制御用担当者名
     */
    public void setCtrlUserNm(String newCtrlUserNm) {

        ctrlUserNm = newCtrlUserNm;
    }


    /**
     * <p>[概 要] 制御用会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用会社名称
     */
    public String getCtrlCompNm() {

        return ctrlCompNm;
    }


    /**
     * <p>[概 要] 制御用会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtrlCompNm 制御用会社名称
     */
    public void setCtrlCompNm(String newCtrlCompNm) {

        ctrlCompNm = newCtrlCompNm;
    }


    /**
     * <p>[概 要] 制御用部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用部署名称
     */
    public String getCtrlUserBumnNm() {

        return ctrlUserBumnNm;
    }


    /**
     * <p>[概 要] 制御用部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtrlUserBumnNm 制御用部署名称
     */
    public void setCtrlUserBumnNm(String newCtrlUserBumnNm) {

        ctrlUserBumnNm = newCtrlUserBumnNm;
    }


    /**
     * <p>[概 要] 端末種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末種別名称
     */
    public String getTermKindName() {

        return termKindName;
    }


    /**
     * <p>[概 要] 端末種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermKindName 端末種別名称
     */
    public void setTermKindName(String newTermKindName) {

        termKindName = newTermKindName;
    }


    /**
     * <p>[概 要] セッションIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セッションID
     */
    public String getSessionId() {

        return sessionId;
    }


    /**
     * <p>[概 要] セッションIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSessionId セッションID
     */
    public void setSessionId(String newSessionId) {

        sessionId = newSessionId;
    }


    /**
     * <p>[概 要] 画面IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ID
     */
    public String getGamenId() {

        return gamenId;
    }


    /**
     * <p>[概 要] 画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ID
     */
    public void setGamenId(String newGamenId) {

        gamenId = newGamenId;
    }


    /**
     * <p>[概 要] 保守Web識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守Web識別フラグ
     */
    public int getHwebFlg() {

        return hwebFlg;
    }


    /**
     * <p>[概 要] 保守Web識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHwebFlg 保守Web識別フラグ
     */
    public void setHwebFlg(int newHwebFlg) {

        hwebFlg = newHwebFlg;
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
     * <p>[概 要] 遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ID
     */
    public long getEnkseId() {

        return enkseId;
    }


    /**
     * <p>[概 要] 遠隔制御設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ID
     */
    public void setEnkseId(long newEnkseId) {

        enkseId = newEnkseId;
    }


    /**
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {

        youkyukId = newYoukyukId;
    }


    /**
     * <p>[概 要] 装置区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分CD
     */
    public int getSotikbnCd() {

        return sotikbnCd;
    }


    /**
     * <p>[概 要] 装置区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCd 装置区分CD
     */
    public void setSotikbnCd(int newSotikbnCd) {

        sotikbnCd = newSotikbnCd;
    }


    /**
     * <p>[概 要] 温度情報グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度情報グループID
     */
    public long getOndgId() {

        return ondgId;
    }


    /**
     * <p>[概 要] 温度情報グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndgId 温度情報グループID
     */
    public void setOndgId(long newOndgId) {

        ondgId = newOndgId;
    }


    /**
     * <p>[概 要] 運転状態グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループID
     */
    public long getUntngId() {

        return untngId;
    }


    /**
     * <p>[概 要] 運転状態グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループID
     */
    public void setUntngId(long newUntngId) {

        untngId = newUntngId;
    }


    /**
     * <p>[概 要] 運転モードCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転モードCD
     */
    public int getUntnCd() {

        return untnCd;
    }


    /**
     * <p>[概 要] 運転モードCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnCd 運転モードCD
     */
    public void setUntnCd(int newUntnCd) {

        untnCd = newUntnCd;
    }


    /**
     * <p>[概 要] 変更要求運転状態情報繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更要求運転状態情報繰り返し数
     */
    public int getChgReqOpeStatInfoGroupNum() {

        return chgReqOpeStatInfoGroupNum;
    }


    /**
     * <p>[概 要] 変更要求運転状態情報繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChgReqOpeStatInfoGroupNum 変更要求運転状態情報繰り返し数
     */
    public void setChgReqOpeStatInfoGroupNum(int newChgReqOpeStatInfoGroupNum) {

        chgReqOpeStatInfoGroupNum = newChgReqOpeStatInfoGroupNum;
    }


    /**
     * <p>[概 要] 変更要求運転状態情を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更要求運転状態情
     */
    public ChgReqOpeStatInfoGroup[] getChgReqOpeStatInfoGroup() {

        return chgReqOpeStatInfoGroup;
    }


    /**
     * <p>[概 要] 変更要求運転状態情を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChgReqOpeStatInfoGroup 変更要求運転状態情
     */
    public void setChgReqOpeStatInfoGroup(
                    ChgReqOpeStatInfoGroup[] newChgReqOpeStatInfoGroup) {

        chgReqOpeStatInfoGroup = newChgReqOpeStatInfoGroup;
    }


    /**
     * <p>[概 要] 変更要求温度設定値情報繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更要求温度設定値情報繰り返し数
     */
    public int getChgReqTemptSetupValInfoGroupNum() {

        return chgReqTemptSetupValInfoGroupNum;
    }


    /**
     * <p>[概 要] 変更要求温度設定値情報繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChgReqTemptSetupValInfoGroupNum 変更要求温度設定値情報繰り返し数
     */
    public void setChgReqTemptSetupValInfoGroupNum(int newChgReqTemptSetupValInfoGroupNum) {

        chgReqTemptSetupValInfoGroupNum = newChgReqTemptSetupValInfoGroupNum;
    }


    /**
     * <p>[概 要] 変更要求温度設定値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更要求温度設定値情報
     */
    public ChgReqTemptSetupValInfoGroup[] getChgReqTemptSetupValInfoGroup() {

        return chgReqTemptSetupValInfoGroup;
    }


    /**
     * <p>[概 要] 変更要求温度設定値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChgReqTemptSetupValInfoGroup 変更要求温度設定値情報
     */
    public void setChgReqTemptSetupValInfoGroup(
                    ChgReqTemptSetupValInfoGroup[] newChgReqTemptSetupValInfoGroup) {

        chgReqTemptSetupValInfoGroup = newChgReqTemptSetupValInfoGroup;
    }


    /**
     * <p>[概 要] 強制実行フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 強制実行フラグ
     */
    public boolean getCompleActFlg() {

        return compleActFlg;
    }


    /**
     * <p>[概 要] 強制実行フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompleActFlg 強制実行フラグ
     */
    public void setCompleActFlg(boolean newCompleActFlg) {

        compleActFlg = newCompleActFlg;
    }


    /**
     * <p>[概 要] 要求制限有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0011SP対応により追加。</p>
     * @return 要求制限有無フラグ
     */
    public boolean isRequestLimitFlg() {

        return requestLimitFlg;
    }


    /**
     * <p>[概 要] 要求制限有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0011SP対応により追加。</p>
     * @param newRequestLimitFlg 要求制限有無フラグ
     */
    public void setRequestLimitFlg(boolean newRequestLimitFlg) {

        requestLimitFlg = newRequestLimitFlg;
    }


    /**
     * <p>[概 要] 前回取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0168SI4対応により追加。</p>
     * @return 前回取得日時
     */
    public Timestamp getBeforeGetTime() {

        return beforeGetTime;
    }


    /**
     * <p>[概 要] 前回取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0168SI4対応により追加。</p>
     * @param newBeforeGetTime 前回取得日時
     */
    public void setBeforeGetTime(Timestamp newBeforeGetTime) {

        beforeGetTime = newBeforeGetTime;
    }


    /**
     * <p>[概 要] MACS空調制御結果情報（温度取得）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return MACS空調制御結果情報（温度取得）
     */
    public UnitSetupStatGroup[] getUnitSetupStatGroup() {

        return unitSetupStatGroup;
    }


    /**
     * <p>[概 要] ユニット設定値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newUnitSetupStatGroup ユニット設定値情報
     */
    public void setUnitSetupStatGroup(
            UnitSetupStatGroup[] newUnitSetupStatGroup) {

        unitSetupStatGroup = newUnitSetupStatGroup;
    }


    //CWK2-0228PT2 追加開始
    /**
     * <p>[概 要] 運転状態項目取得結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態項目取得結果
     */
    public int getOpeStatKomokuKekka() {

        return opeStatKomokuKekka;
    }


    /**
     * <p>[概 要] 運転状態項目取得結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatKomokuKekka 運転状態項目取得結果
     */
    public void setOpeStatKomokuKekka(int newOpeStatKomokuKekka) {

        opeStatKomokuKekka = newOpeStatKomokuKekka;
    }
    //CWK2-0228PT2 追加終了


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());

        sb.append(", ctrlUserId = ");
        sb.append(ctrlUserId);
        sb.append(", ctrlUserNm = ");
        sb.append(ctrlUserNm);
        sb.append(", ctrlCompNm = ");
        sb.append(ctrlCompNm);
        sb.append(", ctrlUserBumnNm = ");
        sb.append(ctrlUserBumnNm);
        sb.append(", termKindName = ");
        sb.append(termKindName);
        sb.append(", sessionId = ");
        sb.append(sessionId);
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", hwebFlg = ");
        sb.append(hwebFlg);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", sotikbnCd = ");
        sb.append(sotikbnCd);
        sb.append(", ondgId = ");
        sb.append(ondgId);
        sb.append(", untngId = ");
        sb.append(untngId);
        sb.append(", untnCd = ");
        sb.append(untnCd);
        sb.append(", chgReqOpeStatInfoGroupNum = ");
        sb.append(chgReqOpeStatInfoGroupNum);
        if (chgReqOpeStatInfoGroup != null) {
            for (int i = 0; i < chgReqOpeStatInfoGroup.length; i++) {
                sb.append(", ");
                if (i == 0) {
                    sb.append("{");
                }
                sb.append(chgReqOpeStatInfoGroup[i].toString(i));
                if (i == (chgReqOpeStatInfoGroup.length - 1)) {
                    sb.append("}");
                }
            }
        }
        sb.append(", chgReqTemptSetupValInfoGroupNum = ");
        sb.append(chgReqTemptSetupValInfoGroupNum);
        if (chgReqTemptSetupValInfoGroup != null) {
            for (int i = 0; i < chgReqTemptSetupValInfoGroup.length; i++) {
                sb.append(", ");
                if (i == 0) {
                    sb.append("{");
                }
                sb.append(chgReqTemptSetupValInfoGroup[i].toString(i));
                if (i == (chgReqTemptSetupValInfoGroup.length - 1)) {
                    sb.append("}");
                }
            }
        }
        sb.append(", compleActFlg = ");
        sb.append(compleActFlg);
        // CWK2-0011SP 追加開始
        sb.append(", requestLimitFlg = ");
        sb.append(requestLimitFlg);
        // CWK2-0011SP 追加終了
        // CWK2-0168 SI4 追加開始
        sb.append(", beforeGetTime = ");
        sb.append(beforeGetTime);
        // CWK2-0168 SI4 追加終了
        // CWK2-0228PT2 追加開始
        sb.append(", opeStatKomokuKekka");
        sb.append(opeStatKomokuKekka);
        // CWK2-0228PT2 追加終了
        // CWK2-0083 SP 追加開始
        sb.append(", macsAirconCtrlTemptRsltGroup = ");
        if (unitSetupStatGroup != null) {
            for (int i = 0; i < unitSetupStatGroup.length; i++) {
                if (i == 0) {
                    sb.append("{");
                }
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(unitSetupStatGroup[i].toString(i));
                if (i == (unitSetupStatGroup.length - 1)) {
                    sb.append("}");
                }
            }
        }
        // CWK2-0083 SP 追加終了

        return sb.toString();
    }
}
/*
 * $Log: MACSAirconActButtonPushReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
