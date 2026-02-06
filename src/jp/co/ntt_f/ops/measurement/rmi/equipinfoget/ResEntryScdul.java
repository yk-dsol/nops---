package jp.co.ntt_f.ops.measurement.rmi.equipinfoget;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;

/**
 * <p>[概 要] 定時計測採取スケジュール登録応答パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/4/6  CWK2-0010 SP  対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/4/6 野崎 啓史 CWK2-0010 SP 機能改善
 */
public final class ResEntryScdul extends AbstractRmiResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResEntryScdul.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 正常時のステータスです。
     */
    public static final String STAT_NORMAL = "0";

    /**
     * スケジュール重複時のステータスです。
     */
    public static final String STAT_DUPLICATED = "1";

    /**
     * 設定スケジュール上限値エラー時のステータスです。
     */
    public static final String STAT_OVERFLOWED = "2";

    /**
     * システム異常時のステータスです。
     */
    public static final String STAT_ABORTED = "3";

    // CWK2-0010 SP 追加開始
    /**
     * 同時実行要求数オーバー時のステータスです。
     */
    public static final String STAT_EXEOVER = "4";
    // CWK2-0010 SP 追加終了

    /**
     * ステータスです。
     */
    private String stat;

    /**
     * 定時計測スケジュール ID です。
     */
    private String teijiScheId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResEntryScdul() {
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
     * <p>[概 要] 定時計測スケジュール ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュール ID
     */
    public String getTeijiScheId() {
        return teijiScheId;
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
     * <p>[概 要] 定時計測スケジュール ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュール ID
     */
    public void setTeijiScheId(String newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    /**
     * <p>[概 要] この応答電文の内容がシステム異常発生を示すよう編集します。</p>
     * <p>[詳 細] ステータスにシステム異常、定間隔計測管理 ID に null を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void editAsFatalErrorMessage() {

        stat = STAT_ABORTED;
        teijiScheId = null;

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
        sb.append(", teijiScheId = ");
        sb.append(teijiScheId);

        return new String(sb);

    }

}

/*
 * $Log: ResEntryScdul.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
