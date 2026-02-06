package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;


/**
 * <p>[概 要] 温度設定値取得終了応答パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class ResEndTemptSetupValGet extends AbstractRmiResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResEndTemptSetupValGet.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ステータス（正常）です。
     */
    public static final String STAT_SUCCESS = "0";

    /**
     * ステータス（異常）です。
     */
    public static final String STAT_ERROR = "1";

    /**
     * ステータスです。
     */
    private String stat;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResEndTemptSetupValGet() {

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
     * <p>[概 要] この応答電文の内容がシステム異常発生を示すよう編集します。</p>
     * <p>[詳 細] ステータスに異常を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void editAsFatalErrorMessage() {

        // ステータスに異常を設定
        stat = STAT_ERROR;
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
        return new String(sb);
    }
}

/*
 * $Log: ResEndTemptSetupValGet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */