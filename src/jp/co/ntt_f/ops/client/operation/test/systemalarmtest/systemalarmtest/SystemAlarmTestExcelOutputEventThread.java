package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.base.util.ExcelHelper;
import jp.co.ntt_f.ops.client.base.util.ExcelHelperException;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.AbstractSystemAlarmTestRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.KeihorInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.KeihorInfoGetReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] Excel出力を行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
final class SystemAlarmTestExcelOutputEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestExcelOutputEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * システム警報試験の帳票テンプレート名称です。
     */
    private static final String TEMPLATE_NAME = "Systemalarmtest_format.xls";

    /**
     * 処理例外の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * 接続の取得に失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 接続時タイムアウトの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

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
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(SystemAlarmTestExcelOutputEventThread.class);

    /**
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    private BaseDialog dialog = null;

    /**
     * 行グループのリストです。
     */
    private List tableRowList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param newTableRowList テーブルの行リスト
     */
    SystemAlarmTestExcelOutputEventThread(SystemAlarmTestCL parentFrame, List newTableRowList) {
        super(parentFrame);
        tableRowList = newTableRowList;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            List rowList = tableRowList;

            // 警報情報取得要求
            if (!requestKeihoInfoGet(rowList)) {
                return;
            }

            // テーブルリストを出力順にソート
            Collections.sort(rowList, new OutputListComparator());

            // csvリスト作成
            SystemAlarmTestCL frame = (SystemAlarmTestCL) getParentFrame();
            List dataList = frame.createDataList(rowList);

            // パラメータ生成
            String outputReadTbseB = null;
            Date nowDate = Calendar.getInstance().getTime();
            if (frame.getReadInDate() == null) {
                outputReadTbseB = "";
            } else {
                outputReadTbseB = formatStringDate(frame.getReadInDate())
                                + "～" + formatDate(nowDate)
                                + "までのTBSE-B情報";
            }

            String[] option = new String[]{
                    "出力日時：" + formatDateTime(nowDate),
                    frame.getBilInfoBO().getEigyoNm(),
                    frame.getBilInfoBO().getScNm(),
                    formatStringDate(frame.getCalendar().getDate())
                        + "～" + formatDate(nowDate)
                        + "までの警報履歴",
                    outputReadTbseB
            };

            if (MHH.isDebug()) {
                for (int i = 0; i < option.length; i++) {
                    MHH.debug("execReport option[" + i + "] = " + option[i]);
                }
            }

            // 帳票出力
            ExcelHelper.execReport(dataList,
                    TEMPLATE_NAME,
                    FileNameMaker.makeCsvFileName(getParentFrame().getTitle()),
                    option);

        } catch (ClientTimeoutException e) {
            // タイムアウトの発生

            // 異常ログを出力
            writeErroLog(LOG_MESSAGE_ID_CONNECT_TIMEOUT, LOG_MESSAGE_VALUES, e);

            this.dialog = BaseDialog.createDialog(this.getParentFrame(), SystemAlarmTestCL.FUNCTION_NAME,
                    (String) null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_TIMEOUT,
                    MESSAGE_VALUES);

        } catch (ConnectException e) {
            // 通信異常の発生

            // 異常ログを出力
            writeErroLog(LOG_MESSAGE_ID_CONNECT_EXCEPTION, LOG_MESSAGE_VALUES, e);

            this.dialog = BaseDialog.createDialog(this.getParentFrame(), SystemAlarmTestCL.FUNCTION_NAME,
                    (String) null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_EXCEPTION,
                    MESSAGE_VALUES);

        } catch (ExcelHelperException e) {
            // Excel出力異常

            // ダイアログ生成
            this.dialog = BaseDialog.createDialog(this.getParentFrame(), SystemAlarmTestCL.FUNCTION_NAME,
                    (String) null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING, SystemAlarmTestConstants.MESSAGE_ID_OUTPUT_ERROR);

        } catch (Exception e) {
            // 上記以外の異常が発生

            // システム異常ログを出力
            writeFatalErroLog(LOG_MESSAGE_ID_EXCEPTION, e);

            this.dialog = BaseDialog.createDialog(this.getParentFrame(), SystemAlarmTestCL.FUNCTION_NAME,
                    (String) null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {

        if (this.dialog != null) {
            // ダイアログが存在するとき
            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    // ダイアログを表示
                    dialog.showDialog();
                }
            });
        }
    }

    /**
     * <p>[概 要] 警報履歴情報取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowList 行グループのリスト
     * @return 取得結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestKeihoInfoGet(List rowList)
    throws ClientTimeoutException, ConnectException {

        int size = rowList.size();

        // 警報情報取得要求電文を生成
        KeihorInfoGetReqMsgBO request = new KeihorInfoGetReqMsgBO();

        // メッセージＩＤを設定
        request.setMessageId(KeihorInfoGetReqMsgBO.MESSAGE_ID);

        SystemAlarmTestCL frame = (SystemAlarmTestCL) getParentFrame();

        // ビル検索画面受取パラメータ
        BilDataCP cp = frame.getBilDataCP();

        // 東西ＯＰＣ識別ＣＤを設定
        request.setOpcSbtCd(cp.getOpssbtCd());

        // 送信元機能ＩＤを設定
        request.setSenderFunctionId(SystemAlarmTestCL.FUNCTION_ID);

        // 送信元機能名を設定
        request.setSenderFunctionName(SystemAlarmTestCL.FUNCTION_NAME);

        // 検索用日付を設定
        request.setSrchDate(frame.getCalendar().getDate());

        // デシジョンポイントの分岐を設定
        request.setDesisionType(AbstractSystemAlarmTestRequestMsgBO.DESISION_TYPE_P_5);

        for (int i = 0; i < size; i++) {

            SystemAlarmTestTableRow row = (SystemAlarmTestTableRow) rowList.get(i);
            InfoTransEquipInfoBO bo = row.getInfoTransEquipInfoBO();

            // システム警報試験対象のレコードの場合は処理しない
            if (bo.isSystemAlarmTestTargetFlg()) {
                continue;
            }

            // 情報転送装置ＩＤを設定
            request.setXferId(bo.getXferId());

            // 簡易ＲＥＩＤを設定
            request.setKanniReId(bo.getKanniReId());

            if (MHH.isDebug()) {
                MHH.debug("警報履歴情報取得要求電文 [" + request.toString() + "]");
            }

            // 非常駐パスの同期処理
            ICsMessage csMessage = CommunicationClient.getInstance()
                            .sendReceiveByTempraryPath(request);

            // 警報履歴情報取得応答電文
            KeihorInfoGetReplyMsgBO response =
                (KeihorInfoGetReplyMsgBO) csMessage;

            // メッセージＩＤを判定
            if (!KeihorInfoGetReqMsgBO.MESSAGE_ID.equals(response.getMessageId())) {

                throw new ConnectException("no such message id ["
                        + csMessage.getMessageId() + "]");
            }

            // 結果が正常以外の場合
            if (!response.isProcessResultNormal()) {

                // ダイアログを設定
                dialog = BaseDialog.createDialog(frame,
                        SystemAlarmTestCL.FUNCTION_NAME,
                        response.getOccurenceTimeStamp(),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        response.getDialogMessageId(),
                        response.getDialogMessage());
                return false;
            }

            // 警報履歴情報を設定
            row.setKeihorInfoMKei(response.getKeihorInfoMKei());
            row.setKeihorInfoBKei(response.getKeihorInfoBKei());
        }

        return true;
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param exception 例外
     */
    private void writeFatalErroLog(String messageId, Exception exception) {

        // 異常ログを出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(SystemAlarmTestCL.FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(exception);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param message メッセージのプレースホルダーに埋め込む内容
     * @param exception 例外
     */
    private void writeErroLog(String messageId, String[] message, Exception exception) {

        // 異常ログを出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(SystemAlarmTestCL.FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        if (message != null) {
            logHelper.setMessageValues(message);
        }
        logHelper.setException(exception);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] "yyyy/MM/dd" パターンの文字列を
     *            月、日の前ゼロは半角スペースに変換した文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param stringDate yyyy/MM/dd 形式の文字列
     * @return YYYY/MM/DD に編集した文字列
     */
    private String formatStringDate(String stringDate) {

        char[] charArray = stringDate.toCharArray();
        if (charArray[5] == '0') {
            charArray[5] = ' ';
        }
        if (charArray[8] == '0') {
            charArray[8] = ' ';
        }
        return new String(charArray);
    }

    /**
     * <p>[概 要] 指定された Date を "yyyy/MM/dd" パターンに編集した文字列から
     *            月、日の前ゼロは半角スペースに変換した文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date Date
     * @return YYYY/MM/DD に編集した文字列
     */
    private String formatDate(Date date) {

        if (date == null) {
            return "";
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
        String stringDate = dateFormat.format(date);

        return formatStringDate(stringDate);
    }

    /**
     * <p>[概 要] 指定された Date を "yyyy/MM/dd HH:mm" パターンに編集した文字列から
     *            月、日、時の前ゼロは半角スペースに変換した文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date Date
     * @return YYYY/MM/DD△HH:MM に編集した文字列
     */
    private String formatDateTime(Date date) {

        if (date == null) {
            return "";
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm");
        String stringDate = dateFormat.format(date);
        char[] charArray = stringDate.toCharArray();
        if (charArray[5] == '0') {
            charArray[5] = ' ';
        }
        if (charArray[8] == '0') {
            charArray[8] = ' ';
        }
        if (charArray[11] == '0') {
            charArray[11] = ' ';
        }
        return new String(charArray);
    }

    /**
     * <p>[概 要] SystemAlarmTestTableRow のコレクションで「全体順序付け」を行う比較関数です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/11/08 原口 雅則 初版
     */
    private final class OutputListComparator implements Comparator {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SystemAlarmTestExcelOutputEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] 順序付けのために 2 つの SystemAlarmTestTableRow を比較します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param o1 SystemAlarmTestTableRow 1
         * @param o2 SystemAlarmTestTableRow 2
         * @return 最初の引数が 2 番目の引数より小さい場合は負の整数、
         *          両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
         */
        public int compare(Object o1, Object o2) {

            InfoTransEquipInfoBO bo1 = ((SystemAlarmTestTableRow) o1).getInfoTransEquipInfoBO();
            InfoTransEquipInfoBO bo2 = ((SystemAlarmTestTableRow) o2).getInfoTransEquipInfoBO();

            // ビル読み仮名で比較
            int result = StringUtil.toEmptyString(bo1.getBillKnm()).compareTo(
                    StringUtil.toEmptyString(bo2.getBillKnm()));
            if (result != 0) {
                return result;
            }
            // フロアコードで比較
            result = intCompare(bo1.getFloorCd(), bo2.getFloorCd());
            if (result != 0) {
                return result;
            }
            // 機器品名コードで比較
            result = longCompare(bo1.getKikiCd(), bo2.getKikiCd());
            if (result != 0) {
                return result;
            }
            // 号器で比較
            return intCompare(bo1.getGoki(), bo2.getGoki());
        }

        /**
         * <p>[概 要] 2 つの int を比較します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param code1 int 1
         * @param code2 int 2
         * @return 最初の int が 2 番目の int より小さい場合は負の整数、両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
         */
        private int intCompare(int code1, int code2) {

            if (code1 == NullValueConstants.INT_NULL
                && code2 == NullValueConstants.INT_NULL) {
                // 共に null のときは等しい
                return 0;
            }
            if (code2 == NullValueConstants.INT_NULL) {
                // code2 が null なので大とする（code1 が上）
                return -1;
            }
            if (code1 == NullValueConstants.INT_NULL) {
                // code1 が null なので大とする（code1 が下）
                return 1;
            }
            return code1 - code2;
        }

        /**
         * <p>[概 要] 2 つの long を比較します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param code1 long 1
         * @param code2 long 2
         * @return 最初の long が 2 番目の long より小さい場合は負の整数、両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
         */
        private int longCompare(long code1, long code2) {

            if (code1 == NullValueConstants.LONG_NULL
                && code2 == NullValueConstants.LONG_NULL) {
                // 共に null のときは等しい
                return 0;
            }
            if (code2 == NullValueConstants.LONG_NULL) {
                // code2 が null なので大とする（code1 が上）
                return -1;
            }
            if (code1 == NullValueConstants.LONG_NULL) {
                // code1 が null なので大とする（code1 が下）
                return 1;
            }
            long result = code1 - code2;
            if (0 < result) {
                return 1;
            } else if (result < 0) {
                return -1;
            } else {
                return 0;
            }
        }
    }
}

/*
 * $Log: SystemAlarmTestExcelOutputEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
