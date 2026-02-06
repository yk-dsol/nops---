package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御」画面初期表示要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public class MACSAirconRemoteCtrlInitScrDispReqMsgBO extends
                AbstractMACSAirconRemoteCtrlRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlInitScrDispReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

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
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * 装置区分CD
     */
    private int sotikbnCd = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconRemoteCtrlInitScrDispReqMsgBO() {

        super();

        // メッセージID「BD0401」
        setMessageId(AbstractMACSAirconRemoteCtrlRequestMsgBO.MESSAGE_ID);
        // 分岐タイプ「画面初期表示処理」
        super.setDesisionType(AbstractMACSAirconRemoteCtrlRequestMsgBO.DESISION_TYPE_P_1);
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
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String getZoneNo() {

        return zoneNo;
    }


    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String newZoneNo) {

        zoneNo = newZoneNo;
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
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", sotikbnCd = ");
        sb.append(sotikbnCd);

        return sb.toString();
    }
}
/*
 * $Log: MACSAirconRemoteCtrlInitScrDispReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
