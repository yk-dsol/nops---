package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 遠隔制御開始処理パラメータ（要求）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class ReqMACSAirconRemoteCtrlStartParamBO
        extends AbstractMACSAirconRemoteCtrlComponentReqParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqMACSAirconRemoteCtrlStartParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから応答パラメータを取得するためのキーです。
     */
    public static final String PARAM_KEY = "REQ_MACS_AIRCON_REMOTE_CTRL_START_BO";

    /**
     * 制御用ユーザIDです。
     */
    private String ctrlUserId = null;

    /**
     * 制御用担当者名です。
     */
    private String ctrlTantouNm = null;

    /**
     * 制御用会社名称です。
     */
    private String ctrlKaiNm = null;

    /**
     * 制御用部署名称です。
     */
    private String ctrlBunmNm = null;

    /**
     * 保守Web識別フラグです。
     */
    private int hwebFlg = NullValueConstants.INT_NULL;

    /**
     * 起動元区分です。
     */
    private int startKbn = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 端末種別名称です。
     */
    private String termSbtNm = null;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 対象のＣＳ電文からノード間通信に必要な項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象のＣＳ電文
     */
    public ReqMACSAirconRemoteCtrlStartParamBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 対象のＲＭＩ電文からノード間通信に必要な項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象のＲＭＩ電文
     */
    public ReqMACSAirconRemoteCtrlStartParamBO(AbstractRmiRequestMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 制御用ユーザＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用ユーザＩＤ
     */
    public String getCtrlUserId() {
        return ctrlUserId;
    }

    /**
     * <p>[概 要] 制御用ユーザＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtrlUserId 制御用ユーザＩＤ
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
    public String getCtrlTantouNm() {
        return ctrlTantouNm;
    }

    /**
     * <p>[概 要] 制御用担当者名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtrlTantouNm 制御用担当者名
     */
    public void setCtrlTantouNm(String newCtrlTantouNm) {
        ctrlTantouNm = newCtrlTantouNm;
    }

    /**
     * <p>[概 要] 制御用会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用会社名称
     */
    public String getCtrlKaiNm() {
        return ctrlKaiNm;
    }

    /**
     * <p>[概 要] 制御用会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtrlKaiNm 制御用会社名称
     */
    public void setCtrlKaiNm(String newCtrlKaiNm) {
        ctrlKaiNm = newCtrlKaiNm;
    }

    /**
     * <p>[概 要] 制御用部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用部署名称
     */
    public String getCtrlBunmNm() {
        return ctrlBunmNm;
    }

    /**
     * <p>[概 要] 制御用部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtrlBunmNm 制御用部署名称
     */
    public void setCtrlBunmNm(String newCtrlBunmNm) {
        ctrlBunmNm = newCtrlBunmNm;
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
     * <p>[概 要] 起動元区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元区分
     */
    public int getStartKbn() {
        return startKbn;
    }

    /**
     * <p>[概 要] 起動元区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartKbn 起動元区分
     */
    public void setStartKbn(int newStartKbn) {
        startKbn = newStartKbn;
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
     * <p>[概 要] 端末種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末種別名称
     */
    public String getTermSbtNm() {
        return termSbtNm;
    }

    /**
     * <p>[概 要] 端末種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermSbtNm 端末種別名称
     */
    public void setTermSbtNm(String newTermSbtNm) {
        termSbtNm = newTermSbtNm;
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
        sb.append(", ctrlTantouNm = ");
        sb.append(ctrlTantouNm);
        sb.append(", ctrlKaiNm = ");
        sb.append(ctrlKaiNm);
        sb.append(", ctrlBunmNm = ");
        sb.append(ctrlBunmNm);
        sb.append(", hwebFlg = ");
        sb.append(hwebFlg);
        sb.append(", startKbn = ");
        sb.append(startKbn);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", termSbtNm = ");
        sb.append(termSbtNm);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);

        return sb.toString();

    }
}
/*
 * $Log: ReqMACSAirconRemoteCtrlStartParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
