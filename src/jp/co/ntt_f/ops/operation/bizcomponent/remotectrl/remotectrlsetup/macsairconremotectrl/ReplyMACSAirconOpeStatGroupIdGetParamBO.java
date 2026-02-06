package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 運転状態グループID取得処理パラメータ（応答）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>[履 歴] CWK2-0011SP 対応により追加。
 *            2006/08/24 CWK2-0228PT2 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/06 伊藤 正顕 初版
 * @author 2006/08/24 瀧宮 善正 CWK2-0228PT2 故障対応
 */
public final class ReplyMACSAirconOpeStatGroupIdGetParamBO
        extends AbstractMACSAirconRemoteCtrlComponentReplyParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReplyMACSAirconOpeStatGroupIdGetParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから応答パラメータを取得するためのキーです。
     */
    public static final String PARAM_KEY = "REPLY_MACS_AIRCON_OPE_STAT_GROUPID_GET_BO";

    /**
     * 運転状態グループIDです。
     */
    private long untngId = NullValueConstants.LONG_NULL;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 要求数制限有無フラグです。
     */
    private boolean requestLimitFlg = false;

    /**
     * 要求数制限エラー内容です。
     */
    private String requestLimitErrorMessage = null;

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
    public ReplyMACSAirconOpeStatGroupIdGetParamBO() {
        super();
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
     * <p>[概 要] 要求数制限有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求数制限有無フラグ
     */
    public boolean isRequestLimitFlg() {
        return requestLimitFlg;
    }

    /**
     * <p>[概 要] 要求数制限有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestLimitFlg 要求数制限有無フラグ
     */
    public void setRequestLimitFlg(boolean newRequestLimitFlg) {
        requestLimitFlg = newRequestLimitFlg;
    }

    /**
     * <p>[概 要] 要求数制限エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public String getRequestLimitErrorMessage() {
        return requestLimitErrorMessage;
    }

    /**
     * <p>[概 要] 要求数制限エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestLimitErrorMessage 要求数制限エラー内容
     */
    public void setRequestLimitErrorMessage(String newRequestLimitErrorMessage) {
        requestLimitErrorMessage = newRequestLimitErrorMessage;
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
        sb.append(", untngId = ");
        sb.append(untngId);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", requestLimitFlg = ");
        sb.append(requestLimitFlg);
        sb.append(", requestLimitErrorMessage = ");
        sb.append(requestLimitErrorMessage);
        //CWK2-0228PT2 追加開始
        sb.append(", opeStatKomokuKekka = ");
        sb.append(opeStatKomokuKekka);
        //CWK2-0228PT2 追加終了

        return sb.toString();

    }
}
/*
 * $Log: ReplyMACSAirconOpeStatGroupIdGetParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
