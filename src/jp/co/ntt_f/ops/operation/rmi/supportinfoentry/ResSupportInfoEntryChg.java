package jp.co.ntt_f.ops.operation.rmi.supportinfoentry;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;

/**
 * <p>[概 要] 対応基本情報登録／変更応答パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public final class ResSupportInfoEntryChg extends AbstractRmiResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResSupportInfoEntryChg.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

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
     * システム異常のエラー内容です。
     */
    public static final String ERRORNAIYO_ABORTED = "8";

    /**
     * 対象監視装置なしのエラー内容です。
     */
    public static final String ERRORNAIYO_NO_TARGET = "9";

    /**
     *  ステータスです。
     */
    private String stat;

    /**
     * エラー内容です。
     */
    private String errorNaiyo;

    /**
     * 対応基本ＩＤです。
     */
    private String taiouId;

    /**
     * 対応履歴ＩＤです。
     */
    private String taiouRid;

    /**
     * <p>[概 要]ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ステータス
     */
    public void setStat(String value) {
        stat = value;
    }

    /**
     * <p>[概 要]エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value エラー内容
     */
    public void setErrorNaiyo(String value) {
        errorNaiyo = value;
    }

    /**
     * <p>[概 要]対応基本ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応基本ＩＤ
     */
    public void setTaiouId(String value) {
        taiouId = value;
    }

    /**
     * <p>[概 要]対応履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応履歴ＩＤ
     */
    public void setTaiouRid(String value) {
        taiouRid = value;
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
     * <p>[概 要] 対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ
     */
    public String getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ＩＤ
     */
    public String getTaiouRid() {
        return taiouRid;
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResSupportInfoEntryChg() {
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
        // 対応基本ID に null を設定
        this.taiouId = null;
        // 対応履歴IDに null を設定
        this.taiouRid = null;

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
        sb.append("taiouId = ");
        sb.append(taiouId);
        sb.append("taiouRid = ");
        sb.append(taiouRid);

        return new String(sb);

    }

}

/*
 * $Log: ResSupportInfoEntryChg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
