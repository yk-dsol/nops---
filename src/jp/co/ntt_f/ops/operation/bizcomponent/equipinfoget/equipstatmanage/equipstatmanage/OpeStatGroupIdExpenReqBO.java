package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 運転状態グループID払出要求電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/16 CWK2-0077 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/3/16 山中 泉 CWK2-0077 SI4 バグ修正
 */
public class OpeStatGroupIdExpenReqBO extends AbstractEquipStatManageBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGroupIdExpenReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 画面IDです。
     */
    private String gamenId;

    /**
     * セッションIDです。
     */
    private String sessionId;

    /**
     * 保守WEB識別フラグです。
     */
    private int hwebFlg = NullValueConstants.INT_NULL;

    /**
     * 処理番号です。
     */
    private String shoriNo;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 親要求管理IDです。
     */
    private long yokyupId = NullValueConstants.LONG_NULL;

    // CWK2-0077 SI4 修正開始
    /**
     * ロック指定有無です。
     */
    private boolean lockFlg = false;
    // CWK2-0077 SI4 修正開始

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatGroupIdExpenReqBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public OpeStatGroupIdExpenReqBO(AbstractCsMessage requestMessage) {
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
     * @param newGamenId 画面ID
     */
    public void setGamenId(String newGamenId) {
        this.gamenId = newGamenId;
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
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {
        return shoriNo;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        this.shoriNo = newShoriNo;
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
        this.sotiId = newSotiId;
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

    // CWK2-0077 SI4 修正開始
    /**
     * <p>[概 要] ロック指定有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return lockFlg ロック指定有無
     */
    public boolean getLockFlg() {
        return lockFlg;
    }

    /**
     * <p>[概 要] ロック指定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLockFlg ロック指定有無
     */
    public void setLockFlg(boolean newLockFlg) {
        this.lockFlg = newLockFlg;
    }
    // CWK2-0077 SI4 修正終了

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
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", yokyupId = ");
        sb.append(yokyupId);
        // CWK2-0077 SI4 修正開始
        sb.append(", lockFlg = ");
        sb.append(lockFlg);
        // CWK2-0077 SI4 修正開始
        return sb.toString();
    }
}

/*
 * $Log: OpeStatGroupIdExpenReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */