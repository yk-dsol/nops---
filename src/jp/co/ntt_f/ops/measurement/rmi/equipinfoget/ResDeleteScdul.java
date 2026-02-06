package jp.co.ntt_f.ops.measurement.rmi.equipinfoget;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;

/**
 * <p>[概 要] 定時計測採取スケジュール削除応答パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>[履 歴] 2012/06/27 故障管理ID:0001408-2 対応。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2012/06/27 舘洞 道雄 故障管理ID:0001408-2 対応
*/
public final class ResDeleteScdul extends AbstractRmiResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResDeleteScdul.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 正常時のステータスです。
     */
    public static final String STAT_NORMAL = "0";

    /**
     * 現在記録中状態の時のステータスです。
     */
    public static final String STAT_RECORDING = "1";

    // 故障管理ID:0001408-2 修正開始
    /**
     * 定時計測スケジュール ID が不正な時のステータスです。
     */
    public static final String STAT_ILLEGAL_SCHE_ID = "2";

    /**
     * システム異常時のステータスです。
     */
    public static final String STAT_ABORTED = "3";
    // 故障管理ID:0001408-2 修正終了

    /**
     * ステータスです。
     */
    private String stat;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResDeleteScdul() {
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
     * <p>[詳 細] ステータスに正常を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void editAsFatalErrorMessage() {

        // 故障管理ID:0001408-2 修正開始
        //stat = STAT_NORMAL;
        stat = STAT_ABORTED;
        // 故障管理ID:0001408-21 修正終了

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
 * $Log: ResDeleteScdul.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
