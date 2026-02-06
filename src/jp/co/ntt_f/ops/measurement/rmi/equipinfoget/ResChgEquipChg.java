package jp.co.ntt_f.ops.measurement.rmi.equipinfoget;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;

/**
 * <p>[概 要] 定時計測採取設備変更応答パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class ResChgEquipChg extends AbstractRmiResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResChgEquipChg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 正常時のステータスです。
     */
    public static final String STAT_NORMAL = "0";

    /**
     * 監視装置 ID が不正な時のステータスです。
     */
    public static final String STAT_ILLEGAL_SOTI_ID = "1";

    /**
     * 定時計測スケジュール ID が不正な時のステータスです。
     */
    public static final String STAT_ILLEGAL_SCHE_ID = "2";

    /**
     * システム異常時のステータスです。
     */
    public static final String STAT_ABORTED = "3";

    /**
     * ステータスです。
     */
    private String stat;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResChgEquipChg() {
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
     * <p>[詳 細] ステータスにシステム異常を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void editAsFatalErrorMessage() {

        stat = STAT_ABORTED;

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
 * $Log: ResChgEquipChg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
