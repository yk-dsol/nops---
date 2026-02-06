package jp.co.ntt_f.ops.operation.rmi.equipinfoget;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;

/**
 * <p>[概 要] 運転状態取得開始応答パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/10 伊藤 正顕 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/04/10 伊藤 正顕 CWK2-0009 SP 故障対応
 */
public final class ResStartOpeStatGet extends AbstractRmiResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResStartOpeStatGet.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 正常時のステータスです。
     */
    public static final String STAT_NORMAL = "0";

    /**
     * 異常時のステータスです。
     */
    public static final String STAT_ABORTED = "1";

    /**
     * 正常時のエラー内容です。
     */
    public static final String ERRORNAIYO_NORMAL = "0";

    /**
     * DI 発生中のエラー内容です。
     */
    public static final String ERRORNAIYO_DI = "1";

    /**
     * 手動遠隔試験中のエラー内容です。
     */
    public static final String ERRORNAIYO_HAND_REMOTE_TEST = "3";

    /**
     * 手元試験中のエラー内容です。
     */
    public static final String ERRORNAIYO_HAND_TEST = "4";

    /**
     * 自動遠隔試験中のエラー内容です。
     */
    public static final String ERRORNAIYO_AUTO_REMOTE_TEST = "5";

    //CWK2-0009SP 追加開始
    /**
     * 同時実行要求数オーバのエラー内容です。
     */
    public static final String ERRORNAIYO_REQUEST_OVER = "7";
    //CWK2-0009SP 追加終了

    /**
     * システム異常のエラー内容です。
     */
    public static final String ERRORNAIYO_ABORTED = "8";

    /**
     * 対象監視装置なしのエラー内容です。
     */
    public static final String ERRORNAIYO_NO_TARGET = "9";

    /**
     * ステータスです。
     */
    private String stat;

    /**
     * エラー内容です。
     */
    private String errorNaiyo;

    /**
     * 要求管理 ID です。
     */
    private String youkyukId;

    /**
     * 運転状態グループ ID です。
     */
    private String untngId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResStartOpeStatGet() {
    }

    /**
     * <p>[概 要] ステータスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータス
     */
    public String getStat() {
        return stat;
    }

    /**
     * <p>[概 要] エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public String getErrorNaiyo() {
        return errorNaiyo;
    }

    /**
     * <p>[概 要] 要求管理 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理 ID
     */
    public String getYoukyukId() {
        return youkyukId;
    }

    /**
     * <p>[概 要] 運転状態グループ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループ ID
     */
    public String getUntngId() {
        return untngId;
    }

    /**
     * <p>[概 要] ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStat ステータス
     */
    public void setStat(String newStat) {
        stat = newStat;
    }

    /**
     * <p>[概 要] エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorNaiyo エラー内容
     */
    public void setErrorNaiyo(String newErrorNaiyo) {
        errorNaiyo = newErrorNaiyo;
    }

    /**
     * <p>[概 要] 要求管理 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理 ID
     */
    public void setYoukyukId(String newYoukyukId) {
        youkyukId = newYoukyukId;
    }

    /**
     * <p>[概 要] 運転状態グループ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループ ID
     */
    public void setUntngId(String newUntngId) {
        untngId = newUntngId;
    }

    /**
     * <p>[概 要] この応答電文の内容がシステム異常発生を示すよう編集します。</p>
     * <p>[詳 細] ステータスに異常、エラー内容にシステム異常、要求 ID に null 、
     *            運転状態グループ ID に null を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void editAsFatalErrorMessage() {

        stat = STAT_ABORTED;
        errorNaiyo = ERRORNAIYO_ABORTED;
        youkyukId = null;
        untngId = null;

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

        sb.append("stat = ");
        sb.append(stat);
        sb.append(", errorNaiyo = ");
        sb.append(errorNaiyo);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", untngId = ");
        sb.append(untngId);

        return new String(sb);

    }

}

/*
 * $Log: ResStartOpeStatGet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
