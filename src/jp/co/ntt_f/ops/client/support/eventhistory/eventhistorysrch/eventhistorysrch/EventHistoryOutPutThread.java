package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴情報表示を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して 使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 千葉 哲也
 */
public class EventHistoryOutPutThread
        extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryOutPutThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = 
        MessageHandlerUtil.getMessageHandlingHelper(EventHistorySrchExecThread.class);

    /**
     * 処理中ダイアログを表示するかどうかのフラグです。
     */
    boolean dialogVisibleFlag = true;

    /**
     * 呼び出し元画面のフレームです。
     */
    AbstractFrame parentFrame = null;

    /**
     * 呼び出し元画面のフレームです。
     */
    EventHistorySrchResBO[] resBO = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     * @param reflectFlag 処理結果返却フラグ
     */
    public EventHistoryOutPutThread(AbstractFrame parentFrame,
            EventHistorySrchResBO[] bo, boolean reflectFlag) {

        super(parentFrame);
        this.resBO = bo;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            // デバック出力の場合
            if (MHH.isDebug()) {
                MHH.debug("イベント履歴検索：全国検索時の印刷、ファイル出力を非同期で行う為のスレッド開始");
            }

            // イベント履歴印刷、ファイル出力
            ((EventHistorySrchCL) this.getParentFrame()).showEventHistoryDisp(resBO);

            // デバック出力の場合
            if (MHH.isDebug()) {
                MHH.debug("イベント履歴表示：全国検索時の印刷、ファイル出力を非同期で行う為のスレッド終了");
            }

        } finally {
            if (MHH.isDebug()) {
                MHH.debug("EventHistorySrchExecThread#action end");
            }
        }
    }
}

/*
 * $Log: EventHistoryOutPutThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */