package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴情報表示テーブルの更新を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/11 v2_2-33 変更。
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 * @author 松島 寿    v2_2-33 変更
 */
public final class EventHistoryDispTableUpdThread extends AbstractEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryDispTableUpdThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EventHistoryDispTableUpdThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 初期表示の際に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     */
    public EventHistoryDispTableUpdThread(AbstractFrame parentFrame) {
        super(parentFrame);
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("イベント履歴表示：初期情報表示を非同期で行う為のスレッド開始");
        }

        // イベント履歴表示（複合）の場合です。
        if (this.getParentFrame() instanceof EventHistoryDispMultiCL) {
            // イベント履歴表示（複合）テーブルを更新
            ((EventHistoryDispMultiCL) this.getParentFrame()).updEventHistoryDispTable();
        // v2_2-33 追加開始
        } else if (this.getParentFrame() instanceof EventHistoryDispPairCL) {
            // イベント履歴表示（発生・復旧ペア）の場合
            ((EventHistoryDispPairCL) this.getParentFrame()).updEventHistoryDispTable();
        // v2_2-33 追加終了
        // イベント履歴表示（警報）の場合です。
        } else {
            // イベント履歴表示（警報）テーブルを更新
            ((EventHistoryDispAlarmCL) this.getParentFrame()).updEventHistoryDispTable();
        }

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("イベント履歴表示：初期情報表示を非同期で行う為のスレッド終了");
        }
    }

}

/*
 * $Log: EventHistoryDispTableUpdThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */