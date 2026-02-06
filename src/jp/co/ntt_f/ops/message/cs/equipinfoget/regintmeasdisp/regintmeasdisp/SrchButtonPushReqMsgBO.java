package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;


/**
 * <p>[概 要] 検索ボタン押下処理要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/23 CWK2-0126PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/3/23 伊藤正顕 CWK2-0126PT 故障改修
 */
public class SrchButtonPushReqMsgBO extends RegIntMeasRedispReqMsgBO implements
    ISystemNumGetBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SrchButtonPushReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * セッションIDです。
     */
    private String sessionId;

    /**
     * 画面ＩＤ＋枝番（６桁）です。
     */
    private String gamenId;

    /**
     * 保守Web識別フラグです。
     */
    private int hwebFlg;

    //CWK2-0126PT 追加開始
    /**
     * システム番号取得処理フラグです。
     */
    private boolean systemNumGetFlg = false;
    //CWK2-0126PT 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SrchButtonPushReqMsgBO() {

    }


    /**
     * <p>[概 要] ビル検索結果電文を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索結果電文
     */
    public AbstractRegIntMeasDispReplyMsgBO getResponseMessage() {

        return new SrchButtonPushReplyMsgBO(this);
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
     * <p>[概 要] 画面ＩＤ＋枝番（６桁）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ＩＤ＋枝番（６桁）
     */
    public String getGamenId() {

        return gamenId;
    }


    /**
     * <p>[概 要] 画面ＩＤ＋枝番（６桁）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ＩＤ＋枝番（６桁）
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
     * <p>[概 要] システム番号取得処理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @return システム番号取得処理フラグ
     */
    public boolean getSystemNumGetFlg() {

        return systemNumGetFlg;

    }


    /**
     * <p>[概 要] システム番号取得処理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @param newSystemNumGetFlg システム番号取得処理フラグ
     */
    public void setSystemNumGetFlg(boolean newSystemNumGetFlg) {

        systemNumGetFlg = newSystemNumGetFlg;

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
        //CWK2-0126PT 追加開始
        sb.append(", systemNumGetFlg = ");
        sb.append(systemNumGetFlg);
        //CWK2-0126PT 追加終了
        return sb.toString();
    }

}

/*
 * $Log: SrchButtonPushReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */