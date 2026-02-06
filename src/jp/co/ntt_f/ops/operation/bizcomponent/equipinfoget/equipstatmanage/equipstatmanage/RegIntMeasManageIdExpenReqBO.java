package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 定間隔計測管理ID払出要求電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/05 v3_2-35 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之 初版
 * @author 2007/11/05 野崎 啓史 v3_2-35 変更
 */
public class RegIntMeasManageIdExpenReqBO extends AbstractEquipStatManageBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageIdExpenReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 画面IDです。
     */
    // v3_2-35 変更行
    //private String gamenId;
    private String gamenId = null;

    /**
     * セッションIDです。
     */
    // v3_2-35 変更行
    //private String sessionId;
    private String sessionId = null;

    /**
     * 保守WEB識別フラグです。
     */
    private int hwebFlg = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    // v3_2-35 変更行
    //private String billId;
    private String billId = null;

    /**
     * 親要求管理IDです。
     */
    private long yokyupId = NullValueConstants.LONG_NULL;


    // v3_2-35 追加開始
    /**
     * 表示画面数制限チェックフラグです。
     */
    private int dispLimChkFlg = SimExeReqCheckBO.DISPLAY_LIMIT_CHECK;
    // v3_2-35 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasManageIdExpenReqBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public RegIntMeasManageIdExpenReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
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
     * @param nweGamenId 画面ID
     */
    public void setGamenId(String nweGamenId) {
        this.gamenId = nweGamenId;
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
        this.sessionId = newSessionId;
    }

    /**
     * <p>[概 要] 保守WEB識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守WEB識別フラグ
     */
    public int getHwebFlg() {
        return hwebFlg;
    }

    /**
     * <p>[概 要] 保守WEB識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHwebFlg 保守WEB識別フラグ
     */
    public void setHwebFlg(int newHwebFlg) {
        this.hwebFlg = newHwebFlg;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] 親要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return yokyupId 親要求管理ID
     */
    public long getYokyupId() {
        return yokyupId;
    }

    /**
     * <p>[概 要] 親要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokyupId 親要求管理ID
     */
    public void setYokyupId(long newYokyupId) {
        this.yokyupId = newYokyupId;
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", sessionId = ");
        sb.append(sessionId);
        sb.append(", hwebFlg = ");
        sb.append(hwebFlg);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", yokyupId = ");
        sb.append(yokyupId);
        // v3_2-35 追加開始
        sb.append(", dispLimChkFlg = ");
        sb.append(dispLimChkFlg);
        // v3_2-35 追加終了

        return sb.toString();
    }

}

/*
 * $Log: RegIntMeasManageIdExpenReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */