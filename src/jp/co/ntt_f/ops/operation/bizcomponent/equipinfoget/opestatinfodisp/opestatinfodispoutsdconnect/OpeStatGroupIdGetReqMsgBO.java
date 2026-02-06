package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 運転状態グループＩＤ取得要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 伊藤 正顕 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/10 伊藤 正顕 CWK2-0009 SP 故障対応
 */
public final class OpeStatGroupIdGetReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGroupIdGetReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "OPESTATGROUPIDGETREQMSGBO_PARAM_KEY";

    /**
     * セッションＩＤです。
     */
    private String sessionId = null;

    /**
     * 画面ＩＤです。
     */
    private String gamenId = null;

    /**
     * 保守ＷＥＢ識別フラグです。
     */
    private int hwebFlg = NullValueConstants.INT_NULL;

    /**
     * 処理番号です。
     */
    private String shoriNo = null;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 遠隔制御要求管理ＩＤです。
     */
    private long enkseYoukyukId = NullValueConstants.LONG_NULL;

    //CWK2-0009SP 追加開始
    /**
     * 上限値チェック要否フラグです。
     */
    private boolean limitCheckFlg = true;
    //CWK2-0009SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public OpeStatGroupIdGetReqMsgBO() {
        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage 要求電文
     */
    public OpeStatGroupIdGetReqMsgBO(AbstractCsMessage newRequestMessage) {

        super(newRequestMessage);
    }


    /**
     * <p>[概 要] セッションＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セッションＩＤ
     */
    public String getSessionId() {

        return sessionId;
    }


    /**
     * <p>[概 要] セッションＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSessionId セッションＩＤ
     */
    public void setSessionId(String newSessionId) {

        sessionId = newSessionId;
    }


    /**
     * <p>[概 要] 画面ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ＩＤ
     */
    public String getGamenId() {

        return gamenId;
    }


    /**
     * <p>[概 要] 画面ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ＩＤ
     */
    public void setGamenId(String newGamenId) {

        gamenId = newGamenId;
    }


    /**
     * <p>[概 要] 保守ＷＥＢ識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守ＷＥＢ識別フラグ
     */
    public int getHwebFlg() {

        return hwebFlg;
    }


    /**
     * <p>[概 要] 保守ＷＥＢ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHwebFlg 保守ＷＥＢ識別フラグ
     */
    public void setHwebFlg(int newHwebFlg) {

        hwebFlg = newHwebFlg;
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

        shoriNo = newShoriNo;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 遠隔制御要求管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御要求管理ＩＤ
     */
    public long getEnkseYoukyukId() {

        return enkseYoukyukId;
    }


    /**
     * <p>[概 要] 遠隔制御要求管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseYoukyukId 遠隔制御要求管理ＩＤ
     */
    public void setEnkseYoukyukId(long newEnkseYoukyukId) {

        enkseYoukyukId = newEnkseYoukyukId;
    }


    /**
     * <p>[概 要] 上限値チェック要否フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0009SP対応により追加。</p>
     * @return 上限値チェック要否フラグ
     */
    public boolean isLimitCheckFlg() {

        return limitCheckFlg;
    }


    /**
     * <p>[概 要] 上限値チェック要否フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0009SP対応により追加。</p>
     * @param newLimitCheckFlg 上限値チェック要否フラグ
     */
    public void setLimitCheckFlg(boolean newLimitCheckFlg) {

        limitCheckFlg = newLimitCheckFlg;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", sessionId = ");
        sb.append(sessionId);
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", hwebFlg = ");
        sb.append(hwebFlg);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", enkseYoukyukId = ");
        sb.append(enkseYoukyukId);
        //CWK2-0009SP 追加開始
        sb.append(", limitCheckFlg = ");
        sb.append(limitCheckFlg);
        //CWK2-0009SP 追加終了

        return sb.toString();
    }

}

/*
 * $Log: OpeStatGroupIdGetReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */