package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御」画面終了要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/04/15 梅崎 聡 CWK2-0011 SP 対応。
 *            2006/08/22 瀧宮 善正 CWK2-0228 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/15 梅崎 聡 CWK2-0011 SP 故障対応
 * @author 2006/08/22 瀧宮 善正 CWK2-0228 PT2 故障対応
 */
public class MACSAirconRemoteCtrlScrEndReqMsgBO extends
                AbstractMACSAirconRemoteCtrlRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlScrEndReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 再処理フラグ(１回目)です。
     */
    public static final int REPROCFLG_FIRST = 1;

    /**
     * 再処理フラグ(２回目)です。
     */
    public static final int REPROCFLG_SECOND = 2;

    /**
     * 画面IDです。
     */
    private String gamenId;

    /**
     * 保守Web識別フラグです。
     */
    private int hwebFlg = NullValueConstants.INT_NULL;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 要求管理IDです。
     */
    private long opeYoukyukId = NullValueConstants.LONG_NULL;

    /**
     * 温度情報グループIDです。
     */
    private long ondgId = NullValueConstants.LONG_NULL;

    /**
     * 運転状態グループIDです。
     */
    private long untngId = NullValueConstants.LONG_NULL;

    /**
     * 遠隔制御設定IDです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * 再処理フラグです。
     */
    private int reprocFlg = NullValueConstants.INT_NULL;

    /**
     * 制御依頼グループIDです。
     */
    private long seigyogId = NullValueConstants.LONG_NULL;

    // CWK2-0011SP 追加開始
    /**
     * 要求制限有無フラグです。
     */
    private boolean requestLimitFlg = false;
    // CWK2-0011SP 追加終了

    //CWK2-0228PT2 追加開始
    /**
     * 運転状態取得有無です。
     */
    private int opeStatKomokuKekka = NullValueConstants.INT_NULL;
    //CWK2-0228PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconRemoteCtrlScrEndReqMsgBO() {

        super();

        // メッセージID「BD0401」
        setMessageId(AbstractMACSAirconRemoteCtrlRequestMsgBO.MESSAGE_ID);
        // 分岐タイプ「画面終了処理」
        super.setDesisionType(AbstractMACSAirconRemoteCtrlRequestMsgBO.DESISION_TYPE_P_5);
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
     * <p>[概 要] 要求管理ID（運転状態情報収集）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID（運転状態情報収集）
     */
    public long getOpeYoukyukId() {

        return opeYoukyukId;
    }


    /**
     * <p>[概 要] 要求管理ID（運転状態情報収集）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeYoukyukId 要求管理ID（運転状態情報収集）
     */
    public void setOpeYoukyukId(long newOpeYoukyukId) {

        opeYoukyukId = newOpeYoukyukId;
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
     * <p>[概 要] 再処理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再処理フラグ
     */
    public int getReprocFlg() {

        return reprocFlg;
    }


    /**
     * <p>[概 要] 再処理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReprocFlg 再処理フラグ
     */
    public void setReprocFlg(int newReprocFlg) {

        reprocFlg = newReprocFlg;
    }


    /**
     * <p>[概 要] 制御依頼グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御依頼グループID
     */
    public long getSeigyogId() {
        return seigyogId;
    }

    /**
     * <p>[概 要] 制御依頼グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyogId 制御依頼グループID
     */
    public void setSeigyogId(long newSeigyogId) {
        seigyogId = newSeigyogId;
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

        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", hwebFlg = ");
        sb.append(hwebFlg);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", opeYoukyukId = ");
        sb.append(opeYoukyukId);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", ondgId = ");
        sb.append(ondgId);
        sb.append(", untngId = ");
        sb.append(untngId);
        sb.append(", reprocFlg = ");
        sb.append(reprocFlg);
        sb.append(", seigyogId = ");
        sb.append(seigyogId);
        // CWK2-0011SP 追加開始
        sb.append(", requestLimitFlg = ");
        sb.append(requestLimitFlg);
        // CWK2-0011SP 追加終了
        //CWK2-0228PT2 追加開始
        sb.append(", opeStatKomokuKekka = ");
        sb.append(opeStatKomokuKekka);
        //CWK2-0228PT2 追加終了

        return sb.toString();
    }
}
/*
 * $Log: MACSAirconRemoteCtrlScrEndReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
