package jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.tracert;

//v4-02 削除開始
//import java.io.InputStream;
//v4-02 削除終了
//v4-02 追加開始
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
//v4-02 追加終了

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通信状況確認機能を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 通信状況確認画面の表示情報をDOSコマンドから取得するためにRuntime.execを行います。
 *            そのため、通信状況確認画面とは別スレッドで動作します。</p>
 * <p>[備 考] スレッド（AbstractEventThread）クラスを継承していますので、
 *            AbstractEventThreadクラスも確認してください。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2010/12/03 v4-02 対応。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 安田 貴彦
 * @author 2010/12/03 宋 正訓 v4-02 対応
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public final class TraceRouteDispEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TraceRouteDispEventThread.java,v 1.2 2017/06/20 04:33:08 h-koike Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TraceRouteDispEventThread.class);

    /**
     * 機能名に通信状況確認の画面名を設定します。
     */
    private static final String EXECUTOR_NAME = "通信状況確認";

    /**
     * 呼び出し元画面です。
     */
    private AbstractFrame frame = null;

    /**
     * システムエラーの場合に場合に出力する異常ダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * トレースルートコマンドです。
     */
    private static final String TRACERT = "tracert.exe";

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     * @param ipAddress   IPアドレス
     */
    protected TraceRouteDispEventThread(AbstractFrame parentFrame, String ipAddress) {
        super(parentFrame);
        this.frame = parentFrame;
        this.ipAddress = ipAddress;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {
        getTraceRouteInfo();
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 監視画面管理情報に登録を行います。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {
        //ダイアログが存在すれば表示
        if (dialog != null) {
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    dialog.showDialog();
                }
            });
        }
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーダイアログを出します。</p>
     * <p>[備 考] タイトルにエラーが起きた時間を出します。</p>
     * @param e Exception（エラー）
     * @param messageId ダイアログメッセージ ID
     * @param logMessageId ログメッセージ ID
     */
    private void setErrorMsgDlg(Exception e,
            String messageId,
            String logMessageId) {
        if (MHH.isDebug()) {
            MHH.error(e);
        }
        // ダイアログを生成
        dialog = BaseDialog.createDialog(frame,
                EXECUTOR_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                messageId);
        // ダイアログを表示
        dialog.showDialog();
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(EXECUTOR_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(logMessageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] DOSコマンドから情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     */
    private void getTraceRouteInfo() {
        //v4-02 追加開始
        BufferedReader br = null;
        //v4-02 追加終了
        //III-V1-4 対応 追加開始
        Process process = null;
        //III-V1-4 対応 追加終了
        try {
            TraceRouteDispAttribute traceAttr = TraceRouteDispAttribute.getInstance();
            String option = traceAttr.getAttribute();
            StringBuffer sbTraceRoute = new StringBuffer(TRACERT);
            sbTraceRoute.append(option).append(" ").append(ipAddress);
            if (MHH.isDebug()) {
                MHH.debug("command =[" + sbTraceRoute.toString() + "]");
            }
            // tracertコマンドの起動を行う
            //III-V1-4 対応 変更開始
            //Process process = Runtime.getRuntime().exec(sbTraceRoute.toString());
            process = Runtime.getRuntime().exec(sbTraceRoute.toString());
            //III-V1-4 対応 変更終了
            // tracertコマンドの実行結果を取得する
            //v4-02 修正開始
            //InputStream is = process.getInputStream();
            br = new BufferedReader(new InputStreamReader(process.getInputStream(), "Shift_JIS"));
            //v4-02 修正終了
            StringBuffer buffer = new StringBuffer();
            int c = -1;
            //v4-02 修正開始
            //while ((c = is.read()) != -1) {
            while ((c = br.read()) != -1) {
            //v4-02 修正終了
                buffer.append((char) c);
            }
            //v4-02 削除開始
            //is.close();
            //v4-02 削除終了
            //通信状況確認画面の表示エリアに情報をセット
            ((TraceRouteDispCL)this.getParentFrame()).executeInfoDisp(buffer);
        } catch (Exception ex) {
            // 編集不可にする
            setErrorMsgDlg(ex, SYSTEM_ERROR_DIALOG, SYSTEM_ERROR_LOG);
        //v4-02 追加開始
        } finally {
            try {
                if (br != null) {
                    br.close();
                }
                //III-V1-4 対応 追加開始
                if(process != null){
                    if(process.getErrorStream() != null){
                        process.getErrorStream().close();
                    }
                    if(process.getInputStream() != null){
                        process.getInputStream().close();
                    }
                    if(process.getOutputStream() != null){
                        process.getOutputStream().close();
                    }
                }
                //III-V1-4 対応 追加終了
            } catch (IOException e) {
                //本Exceptionが発生した場合でも、業務へ影響はなく(ガベージされるなど)、
                //対処も不要なことなので空処理とする
            }
        }
        //v4-02 追加終了
    }
}

/*
 * $Log: TraceRouteDispEventThread.java,v $
 * Revision 1.2  2017/06/20 04:33:08  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
