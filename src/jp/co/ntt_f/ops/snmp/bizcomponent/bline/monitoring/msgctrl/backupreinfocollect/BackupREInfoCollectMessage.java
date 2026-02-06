package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;


/**
 * <p>[概 要] 簡易ＲＥ装置接続応答情報インターフェイスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */

public final class BackupREInfoCollectMessage {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: BackupREInfoCollectMessage.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * コンテキストからレスポンス情報を取得するためのキーです。
     */
    public static final String RESPONSE_MESSAGE_KEY = "BACKUPRE_RESPONSE_MESSAGE";


}

/*
 * $Log: BackupREInfoCollectMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */