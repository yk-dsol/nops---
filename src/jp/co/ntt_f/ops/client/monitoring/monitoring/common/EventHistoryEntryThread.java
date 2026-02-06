package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.client.support.common.EventHistoryEntryHelper;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;


/**
 * <p>[概 要] イベント履歴を非同期で登録する為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 大畑 康一
 * @author 2017/06/01 土屋 裕児  III-V1-5-1 追加
 */
public final class EventHistoryEntryThread extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryEntryThread.java,v 1.3 2017/06/14 04:42:09 y-tuchiya Exp $";

    /**
     * イベント履歴登録要求電文です。
     */
    private final MoniterinigEventHistoryBO requestMessage;
    
    // III-V1-5-1追加開始
    /**
     * 運用中サイトフラグ。
     * ※デフォルトは2(現用、予備のどちらでもない)
     */
    private int osflg = 2;
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage イベント履歴登録要求電文
     * @param osflg 運用中サイトフラグ
     */
    public EventHistoryEntryThread(MoniterinigEventHistoryBO newRequestMessage, int osflg) {
        this.requestMessage = newRequestMessage;
        this.osflg = osflg;
    }
    // III-V1-5-1追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage イベント履歴登録要求電文
     */
    public EventHistoryEntryThread(MoniterinigEventHistoryBO newRequestMessage) {
        this.requestMessage = newRequestMessage;
    }
    
    /**
     * <p>[概 要] スレッド処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void run() {
        // イベント履歴を登録
        // III-V1-5-1 変更開始
//        EventHistoryEntryHelper.entry(requestMessage);
        EventHistoryEntryHelper.entry(requestMessage, osflg);
        // III-V1-5-1 変更終了
    }
}

/*
 * $Log: EventHistoryEntryThread.java,v $
 * Revision 1.3  2017/06/14 04:42:09  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */