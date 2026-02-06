package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 同時実行要求数チェック処理パラメータ格納オブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/11 CWK2-0011 SP 新規。</p>
 * <p>[履 歴] 2007/11/05 v3_2-35 変更。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/11 野崎 啓史 初版
 * @author 2007/11/05 野崎 啓史 v3_2-35 変更
 */

public class SimExeReqCheckBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimExeReqCheckBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    static final String PARAM_KEY = "SIMEXEREQCHECKBO_PARAM_KEY";

    /**
     * 正常(=0)を表す処理結果です。
     */
    public static final int PROCRESULT_NORMAL = OpeStatGroupIdExpenReplyBO.PROCRESULT_NORMAL;

    /**
     * 表示数上限エラー(=10)を表す処理結果です。
     */
    public static final int DISPLAY_LIMIT_ERROR = OpeStatGroupIdExpenReplyBO.DISPLAY_LIMIT_ERROR;

    /**
     * 要求数上限エラー(=11)を表す処理結果です。
     */
    public static final int REQUEST_LIMIT_ERROR = OpeStatGroupIdExpenReplyBO.REQUEST_LIMIT_ERROR;

    /**
     * その他の異常(=9)を表す処理結果です。
     */
    public static final int ERROR = 9;

    // v3_2-35 追加開始
    /**
     * 表示画面数制限チェック不要(=0)です。
     */
    public static final int DISPLAY_LIMIT_NOCHECK = 0;

    /**
     * 表示画面数制限チェック要(=1)です。
     */
    public static final int DISPLAY_LIMIT_CHECK = 1;
    // v3_2-35 追加終了

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 激甚フラグです。
     */
    private int gekijinFlg = NullValueConstants.INT_NULL;

    /**
     * 要求種別CDです。
     */
    private int youkyuSbt = NullValueConstants.INT_NULL;

    /**
     * 保守支援Web識別フラグです。
     */
    private int hwebFlg = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    // v3_2-35 変更行
    //private String billId;
    private String billId = null;

    /**
     * 監視装置IDです。
     */
    // v3_2-35 変更行
    //private String sotiId;
    private String sotiId = null;

    /**
     * 親要求管理IDです。
     */
    private long youkyupId = NullValueConstants.LONG_NULL;

    /**
     * 処理結果です。
     */
    private int chkResult = NullValueConstants.INT_NULL;

    // v3_2-35 追加開始
    /**
     * 表示画面数制限チェックフラグです。
     */
    private int dispLimChkFlg = DISPLAY_LIMIT_CHECK;
    // v3_2-35 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SimExeReqCheckBO() {
        super();
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 激甚フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return gekijinFlg 激甚フラグ
     */
    public int getGekijinFlg() {
        return gekijinFlg;
    }

    /**
     * <p>[概 要] 激甚フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGekijinFlg 激甚フラグ
     */
    public void setGekijinFlg(int newGekijinFlg) {
        gekijinFlg = newGekijinFlg;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return billId ビルID
     */
    public String getBillId() {
        return billId;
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
     * <p>[概 要] 保守Web識別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return hwebFlg 保守Web識別フラグ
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
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotiId 監視装置ID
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
     * <p>[概 要] 親要求管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return youkyupId 親要求管理ID
     */
    public long getYoukyupId() {
        return youkyupId;
    }

    /**
     * <p>[概 要] 親要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyupId 親要求管理ID
     */
    public void setYoukyupId(long newYoukyupId) {
        youkyupId = newYoukyupId;
    }

    /**
     * <p>[概 要] 要求種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return youkyuSbt 要求種別CD
     */
    public int getYoukyuSbt() {
        return youkyuSbt;
    }

    /**
     * <p>[概 要] 要求種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyuSbt 要求種別CD
     */
    public void setYoukyuSbt(int newYoukyuSbt) {
        youkyuSbt = newYoukyuSbt;
    }

    /**
     * <p>[概 要] 処理結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return chkResult 処理結果
     */
    public int getChkResult() {
        return chkResult;
    }

    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChkResult 処理結果
     */
    public void setChkResult(int newChkResult) {
        chkResult = newChkResult;
    }

    /**
     * <p>[概 要] 表示画面数制限チェックフラグを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/05 v3_2-35 追加。</p>
     * @return 表示画面数制限チェックフラグ
     */
    public int getDispLimChkFlg() {
        return dispLimChkFlg;
    }

    /**
     * <p>[概 要] 表示画面数制限チェックフラグを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/05 v3_2-35 追加。</p>
     * @param newDispLimChkFlg 表示画面数制限チェックフラグ
     */
    public void setDispLimChkFlg(int newDispLimChkFlg) {
        dispLimChkFlg = newDispLimChkFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", youkyuSbt = ");
        sb.append(youkyuSbt);
        sb.append(", hwebFlg = ");
        sb.append(hwebFlg);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", youkyupId = ");
        sb.append(youkyupId);
        sb.append(", chkResult = ");
        sb.append(chkResult);
        // v3_2-35 追加開始
        sb.append(", dispLimChkFlg = ");
        sb.append(dispLimChkFlg);
        // v3_2-35 追加終了

        return sb.toString();

    }
}

/*
 * $Log: SimExeReqCheckBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */