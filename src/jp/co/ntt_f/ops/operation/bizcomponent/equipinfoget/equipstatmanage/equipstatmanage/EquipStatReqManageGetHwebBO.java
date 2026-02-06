package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備状態要求管理取得(保守支援WEB)格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
class EquipStatReqManageGetHwebBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatReqManageGetHwebBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 要求種別CDです。
     */
    private int youkyuSbt = NullValueConstants.INT_NULL;

    /**
     * セッションIDです。
     */
    private String sessionId;

    /**
     * 画面IDです。
     */
    private String gamenId;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatReqManageGetHwebBO() {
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
     * <p>[概 要] 要求種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求種別CD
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
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", youkyuSbt = ");
        sb.append(youkyuSbt);
        sb.append(", sessionId = ");
        sb.append(sessionId);
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);

        return sb.toString();

    }
}

/*
 * $Log: EquipStatReqManageGetHwebBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
