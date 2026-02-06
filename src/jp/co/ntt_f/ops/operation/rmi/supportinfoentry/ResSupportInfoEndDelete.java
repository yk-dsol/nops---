package jp.co.ntt_f.ops.operation.rmi.supportinfoentry;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;

/**
 * <p>[概 要] 対応情報完了／削除応答パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public final class ResSupportInfoEndDelete extends AbstractRmiResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResSupportInfoEndDelete.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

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
     * 必須項目不足のエラー内容です。
     */
    public static final String ERRORNAIYO_INPUT_REQUIRED = "1";

    /**
     * 激甚中更新不可のエラー内容です。
     */
    public static final String ERRORNAIYO_GEKIJIN = "2";

    /**
     * 更新権限なしのエラー内容です。
     */
    public static final String ERRORNAIYO_NOAUTH = "3";

    /**
     * DB更新競合のエラー内容です。
     */
    public static final String ERRORNAIYO_LOCK = "4";

    /**
     * DBエラーのエラー内容です。
     */
    public static final String ERRORNAIYO_DB = "7";

    /**
     * システム異常のエラー内容です。
     */
    public static final String ERRORNAIYO_ABORTED = "8";

    /**
     * 該当データなしのエラー内容です。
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
     * <p>[概 要] ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ステータス
     */
    public void setStat(String value) {
        stat = value;
    }

    /**
     * <p>[概 要] エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value エラー内容
     */
    public void setErrorNaiyo(String value) {
        errorNaiyo = value;
    }

    /**
     * <p>[概 要] ステータスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータス
     */
    public String getStat() {
        return stat;
    }
    /**
     * <p>[概 要] エラー内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public String getErrorNaiyo() {
        return errorNaiyo;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResSupportInfoEndDelete() {
    }

    /**
     * <p>[概 要] この応答電文の内容がシステム異常発生を示すよう編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void editAsFatalErrorMessage() {

        // ステータスに異常を設定
        this.stat = STAT_ABORTED;
        // エラー内容にシステム異常を設定
        this.errorNaiyo = ERRORNAIYO_ABORTED;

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

        return new String(sb);

    }

}

/*
 * $Log: ResSupportInfoEndDelete.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
