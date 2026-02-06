package jp.co.ntt_f.ops.client.support.support.alarm.alarmnotice;

import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] アラーム通知機能のクライアント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/20 CWK2-0146SP 新規作成。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/20 藤本 勇人 初版
 */
final class AlarmNoticeEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmNoticeEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * イベント管理番号：通知履歴表示
     */
    public static final int EVENT_CONTROL_DSP_ALARM_NOTICE_HISTORY = 0;

    /**
     * イベント管理番号
     */
    private int eventControl = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] イベント処理中に処理中ダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     */
    public AlarmNoticeEventThread(AbstractFrame newParentFrame) {
        super(newParentFrame);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame       処理中ダイアログの親フレーム
     * @param newDialogVisibleFlag 処理中ダイアログを表示するかどうかのフラグ
     */
    public AlarmNoticeEventThread(AbstractFrame newParentFrame, boolean newDialogVisibleFlag) {
        super(newParentFrame, newDialogVisibleFlag);
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        switch (eventControl) {
        case EVENT_CONTROL_DSP_ALARM_NOTICE_HISTORY:

            dspAlarmNoticeHistory();

        default:
            break;
        }

    }

    /**
     * <p>[概 要] アラーム通知画面より通知履歴表示ボタン押下で呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void dspAlarmNoticeHistory() {
        AlarmNoticeHistoryManage.getInstance().callAlarmNoticeHistoryFile(getParentFrame());
    }

    /**
     * <p>[概 要] イベント管理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event イベント管理番号
     */
    public void setEventControl(int event) {
        eventControl = event;
    }

}

/*
 * $Log: AlarmNoticeEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */