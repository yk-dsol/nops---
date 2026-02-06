package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;


/**
 * <p>[概 要] 温度設定取得開始応答パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class ResStartTemptSetupValGet extends AbstractRmiResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResStartTemptSetupValGet.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ステータス（正常）です。
     */
    public static final String STAT_SUCCESS = "0";

    /**
     * ステータス（異常）です。
     */
    public static final String STAT_ERROR = "1";

    /**
     * エラー内容（正常）です。
     */
    public static final String ERRORNAIYO_SUCCESS = "0";

    /**
     * エラー内容（作業警報マスク）です。
     */
    public static final String ERRORNAIYO_KEIHOU_MASK = "1";

    /**
     * エラー内容（ビル入局中）です。
     */
    public static final String ERRORNAIYO_BILL_ENTER = "2";

    /**
     * エラー内容（特定作業）です。
     */
    public static final String ERRORNAIYO_SPECIFY = "3";

    /**
     * エラー内容（ＲＥ試験中）です。
     */
    public static final String ERRORNAIYO_RE_TEST = "4";

    /**
     * エラー内容（システム異常）です。
     */
    public static final String ERRORNAIYO_SYSTEMERROR = "8";

    /**
     * エラー内容（対象監視装置なし）です。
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
     * 要求管理ＩＤです。
     */
    private String youkyukId;

    /**
     * 温度情報グループＩＤです。
     */
    private String ondgId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResStartTemptSetupValGet() {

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
     * <p>[概 要] ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStat ステータス
     */
    public void setStat(String newStat) {

        stat = newStat;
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
     * <p>[概 要] エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorNaiyo エラー内容
     */
    public void setErrorNaiyo(String newErrorNaiyo) {

        errorNaiyo = newErrorNaiyo;
    }


    /**
     * <p>[概 要] 要求管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ＩＤ
     */
    public String getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 要求管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ＩＤ
     */
    public void setYoukyukId(String newYoukyukId) {

        youkyukId = newYoukyukId;
    }


    /**
     * <p>[概 要] 温度情報グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度情報グループＩＤ
     */
    public String getOndgId() {

        return ondgId;
    }


    /**
     * <p>[概 要] 温度情報グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndgId 温度情報グループＩＤ
     */
    public void setOndgId(String newOndgId) {

        ondgId = newOndgId;
    }


    /**
     * <p>[概 要] この応答電文の内容がシステム異常発生を示すよう編集します。</p>
     * <p>[詳 細] ステータスに異常、エラー内容にシステム異常、要求管理ＩＤに null 、
     *            温度情報グループＩＤに null を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void editAsFatalErrorMessage() {

        // ステータスに異常を設定
        this.stat = STAT_ERROR;
        // エラー内容にシステム異常を設定
        this.errorNaiyo = ERRORNAIYO_SYSTEMERROR;
        // 要求管理ＩＤに null を設定
        youkyukId = null;
        // 温度情報グループＩＤに null を設定
        ondgId = null;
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
        sb.append("errorNaiyo = ");
        sb.append(errorNaiyo);
        sb.append("youkyukId = ");
        sb.append(youkyukId);
        sb.append("ondgId = ");
        sb.append(ondgId);
        return new String(sb);
    }
}

/*
 * $Log: ResStartTemptSetupValGet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */