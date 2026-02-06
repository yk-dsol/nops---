package jp.co.ntt_f.ops.operation.rmi.equipinfoget;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;


/**
 * <p>[概 要] 定間隔計測開始応答パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/12 伊藤正顕 CWK2-0023SP対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/12 伊藤正顕 CWK2-0023SP 故障改修
 */
public final class ResStartRegIntMeas extends AbstractRmiResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResStartRegIntMeas.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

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
     * エラー内容（既に要求中）です。
     */
    public static final String ERRORNAIYO_ALREADY_REQUESTING = "1";

    //CWK2-0009SP 追加開始
    /**
     * 同時実行要求数オーバのエラー内容です。
     */
    public static final String ERRORNAIYO_REQUEST_OVER = "7";
    //CWK2-0009SP 追加終了

    /**
     * エラー内容（システム異常）です。
     */
    public static final String ERRORNAIYO_SYSTEMERROR = "8";

    /**
     * エラー内容（対象情報転送装置なし）です。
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
     * 繰り返し数です。
     */
    private String reqRENums;

    /**
     * 定間隔計測管理ＩＤです。
     */
    private String[] teikankId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResStartRegIntMeas() {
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
     * <p>[概 要] 繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し数
     */
    public String getReqRENums() {

        return reqRENums;
    }


    /**
     * <p>[概 要] 繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqRENums 繰り返し数
     */
    public void setReqRENums(String newReqRENums) {

        reqRENums = newReqRENums;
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
     * <p>[概 要] 定間隔計測管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ＩＤ
     */
    public String[] getTeikankId() {

        return teikankId;
    }


    /**
     * <p>[概 要] 定間隔計測管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikankId 定間隔計測管理ＩＤ
     */
    public void setTeikankId(String[] newTeikankId) {

        teikankId = newTeikankId;
    }


    /**
     * <p>[概 要] この応答電文の内容がシステム異常発生を示すよう編集します。</p>
     * <p>[詳 細] ステータスに異常、エラー内容にシステム異常、繰り返し数に null 、
     *            定間隔計測管理ＩＤに null を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void editAsFatalErrorMessage() {

        // ステータスに異常を設定
        this.stat = STAT_ERROR;
        // エラー内容にシステム異常を設定
        this.errorNaiyo = ERRORNAIYO_SYSTEMERROR;
        // 繰り返し数に null を設定
        reqRENums = null;
        // 定間隔計測管理ＩＤに null を設定
        teikankId = null;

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
        sb.append(", reqRENums = ");
        sb.append(reqRENums);

        if (teikankId != null) {
            int length = teikankId.length;
            for (int i = 0; i < length; i++) {
                sb.append(", teikankId[");
                sb.append(i);
                sb.append("] = ");
                sb.append(teikankId[i]);
            }
        } else {
            sb.append(", teikankId[] = ");
            sb.append(teikankId);
        }
        return new String(sb);
    }
}


/*
 * $Log: ResStartRegIntMeas.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */