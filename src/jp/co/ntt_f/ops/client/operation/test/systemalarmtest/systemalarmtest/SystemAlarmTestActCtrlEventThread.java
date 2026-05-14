package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

//v3_1-56 追加開始
import java.text.SimpleDateFormat;
import java.util.Date;
// v3_1-56 追加終了
import java.util.List;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
// v3_1-56 追加行
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
// v3_1-56 追加開始
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
// v3_1-56 追加終了
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.AbstractSystemAlarmTestRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestActReqMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestActReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestRsltGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestRsltGetReplyMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 試験実施制御処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, JClass 6.3</p>
 * <p>[履 歴] 2006/04/07 CWK2-0084 SI4 対応。</p>
 * <p>[履 歴] 2006/04/25 CWK2-0131 SI4 対応。</p>
 * <p>[履 歴] 2006/05/17 CWK2-0260 SI4 対応。</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更。</p>
 * <p>[履 歴] 2026/02/26 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/07 藤本 薫 CWK2-0084 SI4 バグ修正
 * @author 2006/04/25 梅崎 聡 CWK2-0131 SI4 故障対応
 * @author 2006/05/17 伊藤 正顕 CWK2-0260 SI4 故障改修
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 * @author 2026/02/26 竹村 昇丸 IV-V1-2-1 削除
 */
public final class SystemAlarmTestActCtrlEventThread extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestActCtrlEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestActCtrlEventThread.class);

    /**
     * 接続の取得に失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 接続時タイムアウトの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

    /**
     * 処理例外の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * メッセージに埋め込む値です。
     */
    private static final String[] MESSAGE_VALUES = {"端末", "業務サーバ"};

    /**
     * 接続の取得に失敗した場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_CONNECT_EXCEPTION = "LZ00102";

    /**
     * 接続時タイムアウトの場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_CONNECT_TIMEOUT = "LZ00103";

    /**
     * 処理例外の場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_EXCEPTION = "LZ00104";

    /**
     * ログ出力メッセージに埋め込む値です。
     */
    private static final String[] LOG_MESSAGE_VALUES = {"端末～業務サーバ"};

    /**
     * 試験終了のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_TEST_END = "CE01006";

    /**
     * 試験中止のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_TEST_CANCEL = "CE01007";

    /**
     * 試験一時停止のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_TEST_STOP = "CE01008";

    /**
     * 試験結果ＣＤ（通信異常）です。
     */
    private static final int SIKENKCD_COMMTRBL = 9;

    /**
     * 起動タイミング（試験結果取得）です。
     */
    private static final int KIDOTIMING_GET = 1;

    /**
     * 起動タイミング（試験結果待ちタイムアウト）です。
     */
    private static final int KIDOTIMING_TIMEOUT = 2;

    // CWK2-0131 SI4 追加開始
    /**
     * 新Ｂ系接続有無フラグ（無）です。
     */
    private static final int NBLINE_FLAG_OFF = 0;

    /**
     * 新Ｂ系接続有無フラグ（有）です。
     */
    private static final int NBLINE_FLAG_ON = 1;
    // CWK2-0131 SI4 追加終了

    /**
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    // v3_1-56 変更行
    //private BaseDialog dialog;
    private BaseDialog dialog = null;

    /**
     * システム警報試験画面です。
     */
    private SystemAlarmTestCL frameCL;

    /**
     * テーブル行の配列です。
     */
    // v3_1-56 変更行
    //private List tableRowList;
    private List tableRowList = null;

    /**
     * テーブル行です。
     */
    // v3_1-56 変更行
    //private SystemAlarmTestTableRow tableRow;
    private SystemAlarmTestTableRow tableRow = null;

    // CWK2-0131 SI4 追加開始
    /**
     * 電文インターフェイスです。
     */
    // v3_1-56 変更行
    //private ICsMessage csMsg;
    private ICsMessage csMsg = null;
    // CWK2-0131 SI4 追加終了

    /**
     * 初期フラグです。
     */
    private boolean initFlg = true;

    /**
     * システム警報試験実施依頼応答電文です。
     */
    // v3_1-56 変更行
    //private SystemAlarmTestActReplyMsgBO systemAlarmTestActReplyMsgBO;
    private SystemAlarmTestActReplyMsgBO systemAlarmTestActReplyMsgBO = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameCL システム警報試験画面
     * @param newTableRowList テーブル行の配列
     * @param newInitFlg 初期フラグ
     */
    public SystemAlarmTestActCtrlEventThread(
            SystemAlarmTestCL newFrameCL, List newTableRowList, boolean newInitFlg) {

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

      //IV-V1-2-1 削除開始
//        if (MHH.isDebug()) {
//            MHH.debug("試験実施制御処理の初期処理です");
//        }
//
//        frameCL.setEnabled(true);
//        // ボタンの活性状態を設定
//        frameCL.setEnabledButton(1);
//        // v3_1-56 追加開始
//        // 実施ＲＥ数を設定
//        frameCL.setExecReNum(frameCL.getSelectedNum());
//        // v3_1-56 追加終了
//        // 実施／表示ＲＥ数を設定
//        // v3_1-56 変更開始
//        //frameCL.getTextFieldJissiHyoujiReNum().setText(frameCL.getSelectedNum() + "／"
//        //                                        + tableRowList.size());
//        frameCL.getTextFieldJissiHyoujiReNum().setText(frameCL.createJissiHyoujiReNum());
//        // v3_1-56 変更終了
//        // メッセージを表示（空欄）
//        frameCL.setMessage("");
//
//        for (int i = 0; i < tableRowList.size(); i++) {
//            SystemAlarmTestTableRow row = (SystemAlarmTestTableRow) tableRowList.get(i);
//            // 選択チェックボックスを非活性に設定
//            row.setEnabledSelChkBox(false);
//            // 試験実施日時のセルスタイルを設定
//            row.setSikenMdtCellStyle(2);
//            // 実行フラグを設定（実行前）
//            row.setExecuteFlg(false);
//            // テーブル再描画
//            frameCL.getVisibleTable().repaint();
//        }
      //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

      //IV-V1-2-1 削除開始
//        try {
//
//            for (int i = 0; i < tableRowList.size(); i++) {
//
//                dialog = null;
//                tableRow = (SystemAlarmTestTableRow) tableRowList.get(i);
//
//                // 強制実行フラグを初期化
//                tableRow.setCompulExecuteFlg(0);
//
//                if (frameCL.isCancel()) {
//                    // 中止ボタンが押下された場合
//
//                    // ボタンの活性状態を設定
//                    frameCL.setEnabledButton(2);
//                    // 選択チェックボックスを活性に設定
//                    frameCL.setEnabledSelChkBox(true);
//                    // テーブル再描画
//                    frameCL.getVisibleTable().repaint();
//                    // メッセージを表示
//                    frameCL.setMessage(MessageHandlerUtil.getMessage(
//                                            MESSAGE_ID_TEST_CANCEL, null));
//
//                    return;
//                } else if (frameCL.isStopResume()) {
//                    // 一時停止ボタンが押下された場合
//
//                    // ボタンの活性状態を設定
//                    // v3_1-56 変更行
//                    //frameCL.setEnabledButton(1);
//                    frameCL.setEnabledButton(6);
//                    // 選択チェックボックスを活性に設定
//                    frameCL.setEnabledSelChkBox(true);
//                    // テーブル再描画
//                    frameCL.getVisibleTable().repaint();
//                    // メッセージを表示
//                    frameCL.setMessage(MessageHandlerUtil.getMessage(
//                                            MESSAGE_ID_TEST_STOP, null));
//                    frameCL.getButtonStopResume().setText("再開");
//                    // 再開ボタンにフォーカス移動
//                    frameCL.getButtonStopResume().requestFocus();
//
//                    return;
//                }
//
//                // v3_1-56 追加開始
//                if (checkGekijin()) {
//                    // 激甚状態により試験実施抑止判定
//
//                    // ボタンの活性状態を設定
//                    frameCL.setEnabledButton(2);
//                    // 選択チェックボックスを活性に設定
//                    frameCL.setEnabledSelChkBox(true);
//                    // テーブル再描画
//                    frameCL.getVisibleTable().repaint();
//                    return;
//                }
//                // v3_1-56 追加終了
//
//                if (tableRow.isSelectedSelChkBox() && !tableRow.isExecuteFlg()) {
//                    // 選択チェックボックスが選択状態で、実行フラグが
//                    // "実行前"の場合
//
//                    if (!initFlg) {
//                        // 強制実行フラグを設定（強制実行）
//                        tableRow.setCompulExecuteFlg(1);
//                    }
//
//                    boolean result = requestSystemAlarmTestActReq();
//
//                    if (!result) {
//                        return;
//                    }
//                }
//            }
//
//            // 選択チェックボックスを活性に設定
//            frameCL.setEnabledSelChkBox(true);
//            // テーブル再描画
//            frameCL.getVisibleTable().repaint();
//
//            // メッセージを表示
//            frameCL.setMessage(MessageHandlerUtil.getMessage(
//                                    MESSAGE_ID_TEST_END, null));
//            // ボタンの活性状態を設定
//            frameCL.setEnabledButton(2);
//            frameCL.getButtonStopResume().setText("一時停止");
//            // 実行ボタンにフォーカス移動
//            frameCL.getButtonExecute().requestFocus();
//
//        } catch (ClientTimeoutException e) {
//            // タイムアウトの発生
//
//            // システム異常ログを出力
//            ErrorLogHelper logHelper = new ErrorLogHelper();
//            logHelper.setExecutorName(SystemAlarmTestCL.FUNCTION_NAME);
//            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_TIMEOUT);
//            logHelper.setMessageValues(LOG_MESSAGE_VALUES);
//            logHelper.setException(e);
//            logHelper.writeLog();
//
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // 選択チェックボックスを活性に設定
//                    frameCL.setEnabledSelChkBox(true);
//                    // 試験実施日時を設定（空欄）
//                    tableRow.setSikenMdtColumn("", 2);
//                    // テーブル再描画
//                    frameCL.getVisibleTable().repaint();
//                    // メッセージを表示
//                    frameCL.setMessage(MessageHandlerUtil.getMessage(
//                            MESSAGE_ID_CONNECT_TIMEOUT, MESSAGE_VALUES));
//                    // ボタンの活性状態を設定
//                    frameCL.setEnabledButton(2);
//                }
//            });
//
//
//        } catch (ConnectException e) {
//            // 通信異常の発生
//
//            // システム異常ログを出力
//            ErrorLogHelper logHelper = new ErrorLogHelper();
//            logHelper.setExecutorName(SystemAlarmTestCL.FUNCTION_NAME);
//            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_EXCEPTION);
//            logHelper.setMessageValues(LOG_MESSAGE_VALUES);
//            logHelper.setException(e);
//            logHelper.writeLog();
//
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // 選択チェックボックスを活性に設定
//                    frameCL.setEnabledSelChkBox(true);
//                    // 試験実施日時を設定（空欄）
//                    tableRow.setSikenMdtColumn("", 2);
//                    // テーブル再描画
//                    frameCL.getVisibleTable().repaint();
//                    // メッセージを表示
//                    frameCL.setMessage(MessageHandlerUtil.getMessage(
//                            MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_VALUES));
//                    // ボタンの活性状態を設定
//                    frameCL.setEnabledButton(2);
//                }
//            });
//
//        } catch (Exception e) {
//            // 上記以外の異常が発生
//
//            // システム異常ログを出力
//            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//            logHelper.setExecutorName(SystemAlarmTestCL.FUNCTION_NAME);
//            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            logHelper.setMessageId(LOG_MESSAGE_ID_EXCEPTION);
//            logHelper.setException(e);
//            logHelper.writeLog();
//
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // 選択チェックボックスを活性に設定
//                    frameCL.setEnabledSelChkBox(true);
//                    // 試験実施日時を設定（空欄）
//                    tableRow.setSikenMdtColumn("", 2);
//                    // テーブル再描画
//                    frameCL.getVisibleTable().repaint();
//                    // メッセージを表示
//                    frameCL.setMessage(MessageHandlerUtil.getMessage(
//                            MESSAGE_ID_EXCEPTION, null));
//                    // ボタンの活性状態を設定
//                    frameCL.setEnabledButton(2);
//                }
//            });
//        }
      //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {

      //IV-V1-2-1 削除開始
//        if (this.dialog != null) {
//            // ダイアログが存在するとき
//            // AWTイベントディスパッチスレッドで非同期的に実行
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // ダイアログを表示
//                    dialog.showDialog();
//                }
//            });
//        }
      //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] システム警報試験実施依頼処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestSystemAlarmTestActReq()
                    throws ClientTimeoutException, ConnectException {

      //IV-V1-2-1 削除開始
//        // システム警報試験実施依頼要求電文を生成
//        SystemAlarmTestActReqMsgBO requestMessage = new SystemAlarmTestActReqMsgBO();
//
//        // メッセージＩＤを設定
//        requestMessage.setMessageId(SystemAlarmTestActReqMsgBO.MESSAGE_ID);
//
//        // ビル検索画面受取パラメータ
//        BilDataCP cp = frameCL.getBilDataCP();
//
//        // 東西ＯＰＣ識別ＣＤを設定
//        requestMessage.setOpcSbtCd(cp.getOpssbtCd());
//
//        // 送信元機能ＩＤを設定
//        requestMessage.setSenderFunctionId(SystemAlarmTestCL.FUNCTION_ID);
//
//        // 送信元機能名を設定
//        requestMessage.setSenderFunctionName(SystemAlarmTestCL.FUNCTION_NAME);
//
//        // デシジョンポイントの分岐を設定
//        requestMessage.setDesisionType(AbstractSystemAlarmTestRequestMsgBO.DESISION_TYPE_P_3);
//
//        // ユーザ区分名称を設定
//        requestMessage.setUserkbnNm(ClientCommonInfo.getInstance().getTermKindName());
//        // サービスセンタ情報を設定
//        requestMessage.setServcntInfoBO(tableRow.getServcntInfoBO());
//        // 情報転送装置情報を設定
//        requestMessage.setInfoTransEquipInfoBO(tableRow.getInfoTransEquipInfoBO());
//        // 強制実行フラグを設定
//        requestMessage.setCompulActFlag(tableRow.getCompulExecuteFlg());
//
//        // v3_1-56 追加開始
//        // 日付テキストボックスの日付を設定
//        requestMessage.setYukoFromDate(frameCL.getCalendar().getDate());
//
//        // M/Bの警報通知があったREは試験をスキップするチェックボックスの選択状態を設定
//        requestMessage.setAlarmNoticeTestSkipFlg(frameCL.getCheckBoxSkip().isSelected());
//
//        // TBSE-B警報通知有無を設定
//        requestMessage.setTbseBAlarmNoticeUm(tableRow.getTbseBInfo().isAlarmNoticeUm());
//        // v3_1-56 追加終了
//
//        if (MHH.isDebug()) {
//            MHH.debug("システム警報試験実施依頼要求電文 [" + requestMessage.toString() + "]");
//        }
//
//        // 非常駐パスの同期処理
//        ICsMessage csMessage = CommunicationClient.getInstance()
//                        .sendReceiveByTempraryPath(requestMessage);
//
//        // システム警報試験実施依頼応答電文を取得
//        systemAlarmTestActReplyMsgBO = (SystemAlarmTestActReplyMsgBO) csMessage;
//
//        // メッセージIDを判定
//        if (systemAlarmTestActReplyMsgBO.getMessageId().equals(
//                SystemAlarmTestActReqMsgBO.MESSAGE_ID)) {
//
//            String result = systemAlarmTestActReplyMsgBO.getProcessResult();
//
//            if (result.equals(ProcessResultConstants.NORMAL)) {
//                // 結果が正常の場合
//                if (MHH.isDebug()) {
//                    MHH.debug("システム警報試験実施依頼結果が正常です");
//                }
//
//                // 試験結果情報をクリア
//                tableRow.clearSystemAlarmTestRsltInfo();
//
//                // システム警報試験実施依頼結果を画面に反映
//                tableRow.updateTableRow(systemAlarmTestActReplyMsgBO, 0);
//
//                // テーブル再描画
//                frameCL.getVisibleTable().repaint();
//
//                // v3_1-56 追加開始
//                // 前回試験実施日管理ファイルの更新
//                storeConfig();
//                // v3_1-56 追加終了
//
//                boolean status = false;
//                if (systemAlarmTestActReplyMsgBO.getNblineFlg() == NBLINE_FLAG_ON) {
//                    // 新Ｂ系接続有無が1(有り)の場合
//                    status = requestSystemAlarmTestRsltGetCtrl();
//
//                } else if (systemAlarmTestActReplyMsgBO.getNblineFlg() == NBLINE_FLAG_OFF) {
//                    // 新Ｂ系接続有無が0(無し)の場合
//                    status = requestSystemAlarmTestRsltOldBGetCtrl();
//                }
//                return status;
//
//            } else if (result.equals(AbstractSystemAlarmTestRequestMsgBO.RESULT_CONFLCT)
//                    || result.equals(AbstractSystemAlarmTestRequestMsgBO.RESULT_NO_XFER)
//                    || result.equals(AbstractSystemAlarmTestRequestMsgBO.RESULT_NO_BKUPCONNECT)
//                    || result.equals(AbstractSystemAlarmTestRequestMsgBO.RESULT_COMMTRBL)) {
//                // 結果が"競合"、"情報転送装置なし"、"Ｂ系接続装置なし"、"通信異常"の場合
//
//                if (MHH.isDebug()) {
//                    MHH.debug("システム警報試験実施依頼結果が｢競合｣または｢情報転送装置なし｣"
//                                    + "または｢Ｂ系接続装置なし｣または｢通信異常｣です");
//                }
//
//                // 試験結果情報をクリア
//                tableRow.clearSystemAlarmTestRsltInfo();
//
//                // システム警報試験実施依頼結果を画面に反映
//                tableRow.updateTableRow(systemAlarmTestActReplyMsgBO, 1);
//
//                // テーブル再描画
//                frameCL.getVisibleTable().repaint();
//
//                // v3_1-56 追加開始
//                // 前回試験実施日管理ファイルの更新
//                storeConfig();
//                // v3_1-56 追加終了
//
//                return true;
//
//            // v3_1-56 追加開始
//            } else if (result.equals(AbstractSystemAlarmTestRequestMsgBO.RESULT_SKIP)) {
//                // 結果が"試験スキップ"の場合
//
//                if (MHH.isDebug()) {
//                    MHH.debug("システム警報試験実施依頼結果が「試験スキップ」です");
//                }
//
//                // 試験結果情報をクリア
//                tableRow.clearSystemAlarmTestRsltInfo();
//
//                // システム警報試験実施依頼結果を画面に反映
//                tableRow.updateTableRow(systemAlarmTestActReplyMsgBO, 2);
//
//                // チェックボックスを非選択状態にする
//                tableRow.setSelectedSelChkBox(false);
//
//                // 選択ＲＥ数を減算する
//                frameCL.decSelectedNum();
//
//                // 実施ＲＥ数を減算する
//                frameCL.decExecReNum();
//
//                // 実施／表示ＲＥ数を更新
//                frameCL.getTextFieldJissiHyoujiReNum().setText(frameCL.createJissiHyoujiReNum());
//
//                // テーブル再描画
//                frameCL.getVisibleTable().repaint();
//
//                // 前回試験実施日管理ファイルの更新
//                storeConfig();
//
//                return true;
//            // v3_1-56 追加終了
//
//            } else {
//                // 結果が上記以外のとき
//                if (MHH.isDebug()) {
//                    MHH.debug("システム警報試験実施依頼結果が異常です");
//                }
//
//                SwingUtilities.invokeLater(new Runnable() {
//                    public void run() {
//                        // 選択チェックボックスを活性に設定
//                        frameCL.setEnabledSelChkBox(true);
//                        // テーブル再描画
//                        frameCL.getVisibleTable().repaint();
//                        // メッセージを表示
//                        frameCL.setMessage(systemAlarmTestActReplyMsgBO.getDialogMessage());
//                        // ボタンの活性状態を設定
//                        frameCL.setEnabledButton(2);
//                        // 実行ボタンにフォーカス移動
//                        frameCL.getButtonExecute().requestFocus();
//                    }
//                });
      //IV-V1-2-1 削除終了
                return false;
          //IV-V1-2-1 削除開始
//            }
//        } else {
//            throw new ConnectException("no such message id ["
//                            + systemAlarmTestActReplyMsgBO.getMessageId() + "]");
//        }
          //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] 試験結果取得制御処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestSystemAlarmTestRsltGetCtrl()
            throws ClientTimeoutException, ConnectException {

      //IV-V1-2-1 削除開始
//        // 試験結果取得タイマ時間
//        long sknKekkaGetTimerTm = frameCL.getInitInfo().getSknKekkaGetTimerTm() * 1000;
//        // 試験結果待ちタイマ時間
//        long sknKekkaMatiTimerTm = frameCL.getInitInfo().getSknKekkaMatiTimerTm() * 1000;
//        long startTm = System.currentTimeMillis();
//        long passTm = 0;
//
//        while (passTm <= sknKekkaMatiTimerTm) {
//            // 試験結果待ちタイマがタイムアウトするまで処理を繰り返す
//
//            if (MHH.isDebug()) {
//                MHH.debug("***** システム警報試験結果取得処理  実行 *****");
//            }
//
//            // 試験結果取得処理実行
//            boolean result = requestSystemAlarmTestRsltGet(KIDOTIMING_GET);
//
//            if (!result) {
//                return false;
//            } else {
//                if (tableRow.isExecuteFlg()) {
//                    // 実行フラグが"実行済"の場合、処理終了
//                    return true;
//                }
//            }
//
//            try {
//                // 試験結果取得タイマ時間待機する
//                Thread.sleep(sknKekkaGetTimerTm);
//            } catch (InterruptedException e) {
//                // 何も行わない
//            }
//
//            passTm = System.currentTimeMillis() - startTm;
//
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("***** タイムアウト後のシステム警報試験結果取得処理  実行 *****");
//        }
//
//        // 試験結果取得処理実行
//        this.requestSystemAlarmTestRsltGet(KIDOTIMING_TIMEOUT);
      //IV-V1-2-1 削除終了

        return true;
    }


    /**
     * <p>[概 要] 試験結果取得制御処理（旧B系）を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0131 SI4対応により追加。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestSystemAlarmTestRsltOldBGetCtrl()
            throws ClientTimeoutException, ConnectException {

      //IV-V1-2-1 削除開始
//        // 試験結果取得タイマ時間
//        long sknKekkaGetTimerTm = frameCL.getInitInfo().getSknKekkaGetTimerTm() * 1000;
//        // 試験結果待ちタイマ時間
//        long sknKekkaMatiTimerTm = frameCL.getInitInfo().getSknKekkaMatiTimerTm() * 1000;
//        // 旧B系結果確認待ちタイマ時間
//        long oldBKekkaMatiTimerTm = frameCL.getInitInfo().getOldBKekkaMatiTimerTm() * 1000;
//        long startTm = System.currentTimeMillis();
//        long passTm = 0;
//
//        while (passTm <= oldBKekkaMatiTimerTm) {
//            // 旧B系結果確認待ちタイマがタイムアウトするまで処理を繰り返す
//
//            if (MHH.isDebug()) {
//                MHH.debug("***** システム警報試験結果取得処理(旧B系)  実行 *****");
//            }
//
//            // 試験結果取得処理実行
//            boolean result1 = requestSystemAlarmTestRsltGet(KIDOTIMING_GET);
//
//            if (!result1) {
//                return false;
//            } else {
//                if (tableRow.isExecuteFlg()) {
//                    // 実行フラグが"実行済"の場合
//
//                    // システム警報試験結果取得応答電文を取得
//                    final SystemAlarmTestRsltGetReplyMsgBO rsltMessage
//                                = (SystemAlarmTestRsltGetReplyMsgBO) csMsg;
//                    String result = rsltMessage.getProcessResult();
//                    if (result.equals(ProcessResultConstants.NORMAL)) {
//                        // 結果が正常（完了）の場合
//
//                        try {
//                            // 旧Ｂ系結果確認待ちタイマ終了まで待機する
//                            Thread.sleep(oldBKekkaMatiTimerTm - (System.currentTimeMillis() - startTm));
//                        } catch (InterruptedException e) {
//                            // 何も行わない
//                        }
//                    }
//                    // 試験実施日時を設定
//                    rsltMessage.setSikenMdt(systemAlarmTestActReplyMsgBO.getSikenYokyuDt());
//
//                    // 試験実施日時を画面に反映
//                    tableRow.updateTableRow(rsltMessage, 0);
//
//                    // テーブル再描画
//                    frameCL.getVisibleTable().repaint();
//                    //CWK2-0260SI4 修正終了
//
//                    return true;
//                }
//            }
//
//            try {
//                // 試験結果取得タイマ時間待機する
//                Thread.sleep(sknKekkaGetTimerTm);
//            } catch (InterruptedException e) {
//                // 何も行わない
//            }
//
//            passTm = System.currentTimeMillis() - startTm;
//
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("***** 旧B系結果確認待ちタイマ時間タイムアウト後のシステム警報試験結果取得処理(旧B系)  実行 *****");
//        }
//
//        // 試験結果取得処理実行
//        boolean result2 = requestSystemAlarmTestRsltGet(KIDOTIMING_GET);
//
//        if (!result2) {
//            return false;
//        } else {
//            if (tableRow.isExecuteFlg()) {
//                // 実行フラグが"実行済"の場合、処理終了
//
//                final SystemAlarmTestRsltGetReplyMsgBO rsltMessage
//                = (SystemAlarmTestRsltGetReplyMsgBO) csMsg;
//
//                // 試験実施日時を設定
//                rsltMessage.setSikenMdt(systemAlarmTestActReplyMsgBO.getSikenYokyuDt());
//
//                // 試験実施日時を画面に反映
//                tableRow.updateTableRow(rsltMessage, 0);
//
//                // テーブル再描画
//                frameCL.getVisibleTable().repaint();
//
//                return true;
//            }
//        }
//
//        try {
//            // 試験結果取得タイマ時間待機する
//            Thread.sleep(sknKekkaGetTimerTm);
//        } catch (InterruptedException e) {
//            // 何も行わない
//        }
//
//        while (passTm <= sknKekkaMatiTimerTm) {
//            // 試験結果待ちタイマがタイムアウトするまで処理を繰り返す
//
//            if (MHH.isDebug()) {
//                MHH.debug("***** システム警報試験結果取得処理(旧B系)  実行 *****");
//            }
//
//            // 試験結果取得処理実行
//            boolean result3 = requestSystemAlarmTestRsltGet(KIDOTIMING_GET);
//
//            if (!result3) {
//                return false;
//            } else {
//                if (tableRow.isExecuteFlg()) {
//                    // 実行フラグが"実行済"の場合、処理終了
//
//                    final SystemAlarmTestRsltGetReplyMsgBO rsltMessage
//                    = (SystemAlarmTestRsltGetReplyMsgBO) csMsg;
//
//                    // 試験実施日時を設定
//                    rsltMessage.setSikenMdt(systemAlarmTestActReplyMsgBO.getSikenYokyuDt());
//
//                    // 試験実施日時を画面に反映
//                    tableRow.updateTableRow(rsltMessage, 0);
//
//                    // テーブル再描画
//                    frameCL.getVisibleTable().repaint();
//
//                    return true;
//                }
//            }
//
//            try {
//                // 試験結果取得タイマ時間待機する
//                Thread.sleep(sknKekkaGetTimerTm);
//            } catch (InterruptedException e) {
//                // 何も行わない
//            }
//
//            passTm = System.currentTimeMillis() - startTm;
//
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("***** 試験結果待ちタイマ時間タイムアウト後のシステム警報試験結果取得処理(旧B系)  実行 *****");
//        }
//
//        // 試験結果取得処理実行
//        this.requestSystemAlarmTestRsltGet(KIDOTIMING_TIMEOUT);
      //IV-V1-2-1 削除終了

        return true;
    }


    /**
     * <p>[概 要] 試験結果取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kidoTiming 起動タイミング
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestSystemAlarmTestRsltGet(int kidoTiming)
            throws ClientTimeoutException, ConnectException {

      //IV-V1-2-1 削除開始
//        // システム警報試験結果取得要求電文を生成
//        SystemAlarmTestRsltGetReqMsgBO requestMessage = new SystemAlarmTestRsltGetReqMsgBO();
//
//        // メッセージＩＤを設定
//        requestMessage.setMessageId(SystemAlarmTestRsltGetReqMsgBO.MESSAGE_ID);
//
//        // ビル検索画面受取パラメータ
//        BilDataCP cp = frameCL.getBilDataCP();
//
//        // 東西ＯＰＣ識別ＣＤを設定
//        requestMessage.setOpcSbtCd(cp.getOpssbtCd());
//
//        // 送信元機能ＩＤを設定
//        requestMessage.setSenderFunctionId(SystemAlarmTestCL.FUNCTION_ID);
//
//        // 送信元機能名を設定
//        requestMessage.setSenderFunctionName(SystemAlarmTestCL.FUNCTION_NAME);
//
//        // デシジョンポイントの分岐を設定
//        requestMessage.setDesisionType(AbstractSystemAlarmTestRequestMsgBO.DESISION_TYPE_P_4);
//
//        // 情報転送装置ＩＤを設定
//        requestMessage.setXferId(tableRow.getInfoTransEquipInfoBO().getXferId());
//
//        // 試験要求開始日時を設定
//        requestMessage.setSikenYokyuDt(systemAlarmTestActReplyMsgBO.getSikenYokyuDt());
//        // 起動タイミングを設定
//        requestMessage.setKidoTiming(kidoTiming);
//        // 新Ｂ系接続有無を設定
//        requestMessage.setNblineFlg(systemAlarmTestActReplyMsgBO.getNblineFlg());
//
//        if (systemAlarmTestActReplyMsgBO.getSikenkbCd() == SIKENKCD_COMMTRBL) {
//            // 試験結果（Ｂ系）ＣＤを設定
//            requestMessage.setSikenkbCd(SIKENKCD_COMMTRBL);
//        }
//
//        // システム警報試験管理IDを設定
//        requestMessage.setSytskId(systemAlarmTestActReplyMsgBO.getSytskId());
//
//        if (MHH.isDebug()) {
//            MHH.debug("システム警報試験結果取得要求電文 [" + requestMessage.toString() + "]");
//        }
//
//        // 非常駐パスの同期処理
//        csMsg = CommunicationClient.getInstance()
//                        .sendReceiveByTempraryPath(requestMessage);
//
//        // システム警報試験結果取得応答電文を取得
//        final SystemAlarmTestRsltGetReplyMsgBO rsltMessage
//                    = (SystemAlarmTestRsltGetReplyMsgBO) csMsg;
//
//        // メッセージIDを判定
//        if (rsltMessage.getMessageId().equals(
//                SystemAlarmTestRsltGetReqMsgBO.MESSAGE_ID)) {
//
//            String result = rsltMessage.getProcessResult();
//
//            if (result.equals(ProcessResultConstants.NORMAL)
//                    || result.equals(AbstractSystemAlarmTestRequestMsgBO.RESULT_CONFLCT)) {
//                // 結果が正常（完了）、または競合の場合
//                if (MHH.isDebug()) {
//                    MHH.debug("システム警報試験結果取得結果が[" + result + "]です");
//                }
//
//                if (rsltMessage.getServcntInfoBO() != null
//                        && rsltMessage.getInfoTransEquipInfoBO() != null) {
//                    // ビルパネルを更新
//                    frameCL.updateBillInfo(rsltMessage.getServcntInfoBO(),
//                                            rsltMessage.getInfoTransEquipInfoBO());
//                }
//
//                // システム警報試験結果取得結果を画面に反映
//                tableRow.updateTableRow(rsltMessage, 0);
//
//                // テーブル再描画
//                frameCL.getVisibleTable().repaint();
//
//                // 実行フラグを設定（実行済）
//                tableRow.setExecuteFlg(true);
//
//                return true;
//
//            } else if (result.equals(AbstractSystemAlarmTestRequestMsgBO.RESULT_KIZOKU)) {
//                // 結果が"継続"の場合
//                if (MHH.isDebug()) {
//                    MHH.debug("システム警報試験結果取得結果が継続です");
//                }
//
//                // システム警報試験結果取得結果を画面に反映
//                tableRow.updateTableRow(rsltMessage, 1);
//
//                // テーブル再描画
//                frameCL.getVisibleTable().repaint();
//
//                return true;
//
//            } else {
//                // 結果が上記以外のとき
//                if (MHH.isDebug()) {
//                    MHH.debug("システム警報試験結果取得結果が異常です");
//                }
//
//                SwingUtilities.invokeLater(new Runnable() {
//                    public void run() {
//                        // 選択チェックボックスを活性に設定
//                        frameCL.setEnabledSelChkBox(true);
//                        // 試験実施日時を設定（空欄）
//                        tableRow.setSikenMdtColumn("", 2);
//                        // テーブル再描画
//                        frameCL.getVisibleTable().repaint();
//                        // メッセージを表示
//                        frameCL.setMessage(rsltMessage.getDialogMessage());
//                        // ボタンの活性状態を設定
//                        frameCL.setEnabledButton(2);
//                    }
//                });
      //IV-V1-2-1 削除終了
                return false;
        //IV-V1-2-1 削除開始
//            }
//        } else {
//            throw new ConnectException("no such message id ["
//                            + rsltMessage.getMessageId() + "]");
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 激甚状態による試験実施抑止判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 抑止する場合 true 抑止しない場合 false
     */
    private boolean checkGekijin() {

      //IV-V1-2-1 削除開始
//        // 端末共通情報
//        ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
//        // 接続先 OPC 区分
//        int connOpcKbn = Integer.parseInt(clientCommonInfo.getConnOpcKbn());
//        // 端末の激甚状態
//        int gekijinFlg = NullValueConstants.INT_NULL;
//
//        // 監視端末と統制措置端末以外の場合はチェックしない
//        if (!clientCommonInfo.isMonitoringTerminalUser()
//                && !clientCommonInfo.isRegulationTerminalUser()) {
//            return false;
//        }
//
//        if (connOpcKbn == OpsSbtCdConstants.EAST) {
//            // 東接続の場合
//
//            // 東 OPC 激甚フラグを取得
//            gekijinFlg = clientCommonInfo.getEastOpcSvreFlag();
//        } else if (connOpcKbn == OpsSbtCdConstants.WEST) {
//            // 西接続の場合
//
//            // 西 OPC 激甚フラグを取得
//            gekijinFlg = clientCommonInfo.getWestOpcSvreFlag();
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("接続先OPC = " + clientCommonInfo.getConnOpcKbn() + ", 激甚フラグ = " + gekijinFlg);
//        }
//
//        // 端末共通情報の接続先 OPC 区分 ≠ ビル検索画面受取東西OPC識別CD
//        if ((connOpcKbn != frameCL.getBilDataCP().getOpssbtCd())
//                && ((gekijinFlg == GekijinFlgConstants.USUALLY_OPERATION)
//                        || (gekijinFlg == GekijinFlgConstants.RETURN_DELIVERY))) {
//
//            dialog = BaseDialog.createDialog(frameCL, frameCL.getTitle(), null,
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_INFORMATION,
//                    SystemAlarmTestConstants.MESSAGE_ID_GEKIJIN_RETURN);
//
//            return true;
//        }
      //IV-V1-2-1 削除終了

        return false;
    }

    /**
     * <p>[概 要] 前回試験実施日管理ファイルに試験実施日を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    private void storeConfig() {

      //IV-V1-2-1 削除開始
//        BilDataCP cp = frameCL.getBilDataCP();
//
//        if (cp.getBillId() == null) {
//
//            SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
//            String testExecDate = df.format(new Date());
//
//            SystemAlarmTestLastTestExecIOHelper.outputFile(frameCL, cp.getScCd(), testExecDate);
//        }
      //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] スレッド処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void run() {

      //IV-V1-2-1 削除開始
//        if (initFlg) {
//            initialize();
//        }
//        action();
//        terminate();
      //IV-V1-2-1 削除終了
    }

}


/*
 * $Log: SystemAlarmTestActCtrlEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */