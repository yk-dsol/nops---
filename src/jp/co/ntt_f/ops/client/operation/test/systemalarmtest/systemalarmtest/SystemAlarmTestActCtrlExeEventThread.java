package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 試験実施制御処理の実行を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class SystemAlarmTestActCtrlExeEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestActCtrlExeEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestActCtrlExeEventThread.class);

    /**
     * システム警報試験画面です。
     */
    private SystemAlarmTestCL frameCL;

    /**
     * テーブル行の配列です。
     */
    private List tableRowList;

    /**
     * 初期フラグです。
     */
    private boolean initFlg = true;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameCL システム警報試験画面
     * @param newTableRowList テーブル行の配列
     * @param newInitFlg 初期フラグ
     */
    public SystemAlarmTestActCtrlExeEventThread(
            SystemAlarmTestCL newFrameCL, List newTableRowList, boolean newInitFlg) {

        super(newFrameCL);
        this.frameCL = newFrameCL;
        this.tableRowList = newTableRowList;
        this.initFlg = newInitFlg;
    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {
    }


    /**
     * <p>[概 要] イベント前処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preAction() {
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {
        MHH.debug("試験実施制御処理のイベント処理を実行します");

        frameCL.setEnabled(false);

        // 試験実施制御処理を実行
        SystemAlarmTestActCtrlEventThread eventThread
                    = new SystemAlarmTestActCtrlEventThread(frameCL, tableRowList, initFlg);
        eventThread.start();
    }


    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {
    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {
    }


}


/*
 * $Log: SystemAlarmTestActCtrlExeEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */