package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;


/**
 * <p>[概 要] 遠隔制御開始応答パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/11 伊藤正顕 CWK2-0011SP,CWK2-0012SP対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0011SP,CWK2-0012SP 故障改修
 */
public final class ResStartRemoteCtrl extends AbstractRmiResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResStartRemoteCtrl.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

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

    //CWK2-0011SP,CWK2-0012SP 修正開始
    /**
     * エラー内容（同時実行要求数オーバ：一般設備遠隔制御）です。
     */
    public static final String ERRORNAIYO_REQUEST_OVER_GENERAL = "1";

    /**
     * エラー内容（同時実行要求数オーバ：MACS空調遠隔制御）です。
     */
    public static final String ERRORNAIYO_REQUEST_OVER_MACS = "2";
    //CWK2-0011SP,CWK2-0012SP 修正終了

    /**
     * エラー内容（手動遠隔試験中）です。
     */
    public static final String ERRORNAIYO_MANUAL_REMOTE_TEST = "3";

    /**
     * エラー内容（手元試験中）です。
     */
    public static final String ERRORNAIYO_LOCAL_TEST = "4";

    /**
     * エラー内容（自動遠隔試験中）です。
     */
    public static final String ERRORNAIYO_AUTO_REMOTE_TEST = "5";

    /**
     * エラー内容（遠隔制御中）です。
     */
    public static final String ERRORNAIYO_REMOTE_CONTROL = "6";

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
     * 定間隔計測管理ＩＤです。
     */
    private String teikankId;

    /**
     * 運転状態グループＩＤです。
     */
    private String untngId;

    /**
     * 遠隔制御設定ＩＤです。
     */
    private String enkseId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResStartRemoteCtrl() {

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
     * <p>[概 要] 定間隔計測管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ＩＤ
     */
    public String getTeikankId() {

        return teikankId;
    }


    /**
     * <p>[概 要] 定間隔計測管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikankId 定間隔計測管理ＩＤ
     */
    public void setTeikankId(String newTeikankId) {

        teikankId = newTeikankId;
    }


    /**
     * <p>[概 要] 運転状態グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループＩＤ
     */
    public String getUntngId() {

        return untngId;
    }


    /**
     * <p>[概 要] 運転状態グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループＩＤ
     */
    public void setUntngId(String newUntngId) {

        untngId = newUntngId;
    }


    /**
     * <p>[概 要] 遠隔制御設定ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ＩＤ
     */
    public String getEnkseId() {

        return enkseId;
    }


    /**
     * <p>[概 要] 遠隔制御設定ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ＩＤ
     */
    public void setEnkseId(String newEnkseId) {

        enkseId = newEnkseId;
    }


    /**
     * <p>[概 要] この応答電文の内容がシステム異常発生を示すよう編集します。</p>
     * <p>[詳 細] ステータスに異常、エラー内容にシステム異常、要求管理ＩＤに null 、
     *            定間隔計測管理ＩＤに null 、運転状態グループＩＤに null、
     *            遠隔制御設定ＩＤに null を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void editAsFatalErrorMessage() {

        // ステータスに異常を設定
        this.stat = STAT_ERROR;
        // エラー内容にシステム異常を設定
        this.errorNaiyo = ERRORNAIYO_SYSTEMERROR;
        // 要求管理ＩＤに null を設定
        youkyukId = null;
        // 定間隔計測管理ＩＤに null を設定
        teikankId = null;
        // 運転状態グループＩＤに null を設定
        untngId = null;
        // 遠隔制御設定ＩＤに null を設定
        enkseId = null;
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
        sb.append(", teikankId = ");
        sb.append(teikankId);
        sb.append(", untngId = ");
        sb.append(untngId);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        return new String(sb);
    }
}

/*
 * $Log: ResStartRemoteCtrl.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */