package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.AbstractOpeStatInfoDispRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.BilEquipInfoSrchRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.InitInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.InitInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatGroupIdGetReqCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatGroupIdGetReplyCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetStartReqCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetStartReplyCSMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 画面初期表示処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2005/11/18 CWK2-0078PT 対応。
 *            2006/04/10 伊藤 正顕 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/10 伊藤 正顕 CWK2-0009 SP 故障対応
 */
public final class ScrInitCtrlEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitCtrlEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ScrInitCtrlEventThread.class);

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
     * 運転状態情報の取得間隔が該当データなしの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_NODATA = "CC05004";

    //CWK2-0009SP 追加開始
    /**
     * 同時実行要求数オーバーの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_REQUEST_OVER = "CC05006";
    //CWK2-0009SP 追加終了

    /**
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    private BaseDialog dialog;

    /**
     * 運転状態情報表示画面です。
     */
    private OpeStatInfoDispCL frameCL;

    /**
     * 初期フラグです。
     */
    private boolean initFlg = true;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL 運転状態情報表示画面
     */
    public ScrInitCtrlEventThread(OpeStatInfoDispCL newframeCL) {

        super(newframeCL);
        this.frameCL = newframeCL;
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            this.requestInitInfoGet();

        } catch (ClientTimeoutException e) {
            // タイムアウトの発生

            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(OpeStatInfoDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(LOG_MESSAGE_VALUES);
            logHelper.setException(e);
            logHelper.writeLog();

            if (initFlg) {
                this.dialog = BaseDialog.createDialog(frameCL, OpeStatInfoDispCL.FUNCTION_NAME,
                        (String) null, DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_TIMEOUT,
                        MESSAGE_VALUES);
            } else {
                // メッセージを取得
                String message = MessageHandlerUtil.getMessage(
                                MESSAGE_ID_CONNECT_TIMEOUT, MESSAGE_VALUES);
                // メッセージパネルへメッセージを設定
                this.frameCL.setMessage(message);
            }

        } catch (ConnectException e) {
            // 通信異常の発生

            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(OpeStatInfoDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(LOG_MESSAGE_VALUES);
            logHelper.setException(e);
            logHelper.writeLog();

            if (initFlg) {
                this.dialog = BaseDialog.createDialog(frameCL, OpeStatInfoDispCL.FUNCTION_NAME,
                        (String) null, DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_EXCEPTION,
                        MESSAGE_VALUES);
            } else {
                // メッセージを取得
                String message = MessageHandlerUtil.getMessage(
                                MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_VALUES);
                // メッセージパネルへメッセージを設定
                this.frameCL.setMessage(message);
            }
        } catch (Exception e) {
            // 上記以外の異常が発生

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(OpeStatInfoDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            if (initFlg) {
                this.dialog = BaseDialog.createDialog(frameCL, OpeStatInfoDispCL.FUNCTION_NAME,
                        (String) null, DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
            } else {
                // メッセージを取得
                String message = MessageHandlerUtil.getMessage(
                                MESSAGE_ID_EXCEPTION, null);
                // メッセージパネルへメッセージを設定
                this.frameCL.setMessage(message);
            }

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
     * <p>[概 要] 初期情報取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestInitInfoGet()
                    throws ClientTimeoutException, ConnectException {

        // 初期情報取得要求電文を生成
        InitInfoGetReqMsgBO requestMessage = new InitInfoGetReqMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(InitInfoGetReqMsgBO.MESSAGE_ID);

        // 運転状態情報表示画面受取パラメータ
        OpeStatInfoCP cp = frameCL.getOpeStatInfoCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(OpeStatInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(OpeStatInfoDispCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_1);

        if (MHH.isDebug()) {
            MHH.debug("初期情報取得要求電文 [" + requestMessage.toString() + "]");
        }

        // 接続
        // 常駐パスの接続(商用及びサーバ接続中は使用しない)

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 初期情報取得応答電文を取得
        final InitInfoGetReplyMsgBO rsltMessage = (InitInfoGetReplyMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                InitInfoGetReqMsgBO.MESSAGE_ID)) {

            if (rsltMessage.isProcessResultNormal()) {
                // 結果が正常のとき

                // 運転状態取得間隔を設定
                frameCL.setOpeStatGetInterval(rsltMessage.getOpeStatGetInterval());

                // 運転状態情報項目取得処理
                return requestOpeStatInfoItemGet();

            } else {
                // 結果が正常以外のとき
                MHH.debug("初期情報取得結果が異常です");

                int messageKind;
                if (rsltMessage.getDialogMessageId() != null
                        && rsltMessage.getDialogMessageId().equals(MESSAGE_ID_NODATA)) {
                    messageKind = DialogConstants.MESSAGE_KIND_WARNING;
                } else {
                    messageKind = DialogConstants.MESSAGE_KIND_ERROR;
                }

                // ダイアログを設定
                this.dialog = BaseDialog.createDialog(frameCL, OpeStatInfoDispCL.FUNCTION_NAME,
                        rsltMessage.getOccurenceTimeStamp(), DialogConstants.BUTTON_KIND_OK,
                        messageKind, rsltMessage.getDialogMessageId(),
                        rsltMessage.getDialogMessage());
                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }


    /**
     * <p>[概 要] 運転状態情報項目取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestOpeStatInfoItemGet()
                    throws ClientTimeoutException, ConnectException {

        // 運転状態情報項目取得要求電文を生成
        OpeStatInfoItemGetReqMsgBO requestMessage = new OpeStatInfoItemGetReqMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(OpeStatInfoItemGetReqMsgBO.MESSAGE_ID);

        // 運転状態情報表示画面受取パラメータ
        OpeStatInfoCP cp = frameCL.getOpeStatInfoCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(OpeStatInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(OpeStatInfoDispCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_1);

        // 処理番号を設定
        requestMessage.setShoriNo(cp.getShoriNo());

        // 監視装置ＩＤを設定
        requestMessage.setSotiId(cp.getSotiId());

        if (MHH.isDebug()) {
            MHH.debug("運転状態情報項目取得要求電文 [" + requestMessage.toString() + "]");
        }

        // 接続
        // 常駐パスの接続(商用及びサーバ接続中は使用しない)

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 運転状態情報項目取得応答電文を取得
        final OpeStatInfoItemGetReplyMsgBO rsltMessage
                    = (OpeStatInfoItemGetReplyMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                OpeStatInfoItemGetReqMsgBO.MESSAGE_ID)) {

            if (rsltMessage.isProcessResultNormal()) {
                // 結果が正常のとき

                initFlg = false;

                // 運転状態情報項目を設定
                frameCL.setOpeStatInfoItem(rsltMessage.getProcessResult(),
                        rsltMessage.getBilEquipInfoSrchRsltBO(),
                        rsltMessage.getOpeStatInfoItemSrchRsltBO());

                // 運転状態グループＩＤ取得処理
                return requestOpeStatGroupIdGet();

            } else {
                // 結果が正常以外のとき
                MHH.debug("運転状態情報項目取得結果が正常以外です ["
                        + rsltMessage.getProcessResult() + "]");

                int messageKind;
                if (rsltMessage.isProcessResultError()) {
                    // 結果が異常のとき
                    messageKind = DialogConstants.MESSAGE_KIND_ERROR;

                } else {
                    // 結果が「監視エリア対象外」、「該当データなし」、
                    // 「運転状態情報項目該当なし」のとき
                    messageKind = DialogConstants.MESSAGE_KIND_WARNING;
                }

                // ダイアログを設定
                this.dialog = BaseDialog.createDialog(frameCL, OpeStatInfoDispCL.FUNCTION_NAME,
                        rsltMessage.getOccurenceTimeStamp(), DialogConstants.BUTTON_KIND_OK,
                        messageKind, rsltMessage.getDialogMessageId(),
                        rsltMessage.getDialogMessage());
                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }


    /**
     * <p>[概 要] 運転状態グループＩＤ取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestOpeStatGroupIdGet()
                    throws ClientTimeoutException, ConnectException {

        // 運転状態グループＩＤ取得要求CS間電文を生成
        OpeStatGroupIdGetReqCSMsgBO requestMessage = new OpeStatGroupIdGetReqCSMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(OpeStatGroupIdGetReqCSMsgBO.MESSAGE_ID);

        // 運転状態情報表示画面受取パラメータ
        OpeStatInfoCP cp = frameCL.getOpeStatInfoCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(OpeStatInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(OpeStatInfoDispCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_1);

        // 画面ＩＤを設定
        requestMessage.setGamenId(OpeStatInfoDispCL.FUNCTION_ID + ClientUtil.getSequence());

        // 保守Ｗｅｂ識別フラグを設定
        requestMessage.setHwebFlg(HWebFlgConstants.FLAG_OFF);

        // 処理番号を設定
        requestMessage.setShoriNo(cp.getShoriNo());

        // 監視装置ＩＤを設定
        requestMessage.setSotiId(cp.getSotiId());

        //CWK2-0009SP 追加開始
        // 上限値チェック要否フラグを設定
        requestMessage.setLimitCheckFlg(true);
        //CWK2-0009SP 追加終了

        if (MHH.isDebug()) {
            MHH.debug("運転状態グループＩＤ取得要求CS間電文 [" + requestMessage.toString() + "]");
        }

        // 接続
        // 常駐パスの接続(商用及びサーバ接続中は使用しない)

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 運転状態グループＩＤ取得応答CS間電文を取得
        final OpeStatGroupIdGetReplyCSMsgBO rsltMessage
                    = (OpeStatGroupIdGetReplyCSMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                OpeStatGroupIdGetReqCSMsgBO.MESSAGE_ID)) {

            if (rsltMessage.isProcessResultNormal()) {
                // 結果が正常のとき

                // 運転状態グループＩＤを設定
                frameCL.setUntngId(rsltMessage.getUntngId());

                // 要求管理ＩＤを設定
                frameCL.setYoukyukId(rsltMessage.getYoukyukId());

                // 運転状態情報取得開始処理
                return requestOpeStatInfoGetStart(rsltMessage.getUntngId());

            } else {
                // 結果が正常以外のとき
                MHH.debug("運転状態グループＩＤ取得結果が正常以外です");

                //CWK2-0009SP 修正開始
//                SwingUtilities.invokeLater(new Runnable() {
//                    public void run() {
//                        // 画面に反映
//                        frameCL.updateOpeStatInfoDisp(false, 0, rsltMessage.getDialogMessage());
//                    }
//                });

                String dialogMessageId = rsltMessage.getDialogMessageId();
                if (dialogMessageId != null && dialogMessageId.equals(MESSAGE_ID_REQUEST_OVER)) {
                    // 同時実行要求数オーバの場合

                    // ダイアログを設定
                    this.dialog = BaseDialog.createDialog(frameCL, OpeStatInfoDispCL.FUNCTION_NAME,
                            rsltMessage.getOccurenceTimeStamp(), DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_WARNING, rsltMessage.getDialogMessageId(),
                            rsltMessage.getDialogMessage());

                } else {
                    // 上記以外の場合

                    SwingUtilities.invokeLater(new Runnable() {
                        public void run() {
                            // 画面に反映
                            frameCL.updateOpeStatInfoDisp(false, 0, rsltMessage.getDialogMessage());
                        }
                    });
                }
                //CWK2-0009SP 修正終了

                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }


    /**
     * <p>[概 要] 運転状態情報取得開始処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  newUntngId 運転状態グループＩＤ
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestOpeStatInfoGetStart(long newUntngId)
                    throws ClientTimeoutException, ConnectException {

        // 運転状態情報取得開始要求CS間電文を生成
        OpeStatInfoGetStartReqCSMsgBO requestMessage = new OpeStatInfoGetStartReqCSMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(OpeStatInfoGetStartReqCSMsgBO.MESSAGE_ID);

        // 運転状態情報表示画面受取パラメータ
        OpeStatInfoCP cp = frameCL.getOpeStatInfoCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(OpeStatInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(OpeStatInfoDispCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_1);

        // ユーザ区分名称を設定
        requestMessage.setUserkbnNm((ClientCommonInfo.getInstance()).getTermKindName());

        // ビル・設備情報検索結果を取得
        BilEquipInfoSrchRsltBO bilEquipInfoSrchRsltBO = frameCL.getBilEquipInfoSrchRslt();

        // ブロック支店CDを設定
        requestMessage.setSitenCd(bilEquipInfoSrchRsltBO.getSitenCd());

        // 県域支店CDを設定
        requestMessage.setEigyoCd(bilEquipInfoSrchRsltBO.getEigyoCd());

        // サービスセンタCDを設定
        requestMessage.setScCd(bilEquipInfoSrchRsltBO.getScCd());

        // ビルIDを設定
        requestMessage.setBillId(bilEquipInfoSrchRsltBO.getBillId());

        // ビル名称（混在）を設定
        requestMessage.setBillTaNm(bilEquipInfoSrchRsltBO.getBillNm());

        // 設置フロアCDを設定
        requestMessage.setFloorCd(bilEquipInfoSrchRsltBO.getFloorCd());

        // 設置フロア名称を設定
        requestMessage.setFloorNm(bilEquipInfoSrchRsltBO.getFloorNm());

        // 資産管理会社CD（ビル）を設定
        requestMessage.setSisnkaiBiCd(bilEquipInfoSrchRsltBO.getBilSisnkaiCd());

        // 資産管理会社CD（装置・混在）を設定
        requestMessage.setSisnkaiSotaCd(bilEquipInfoSrchRsltBO.getEquipSisnkaiCd());

        // 資産管理会社名称（混在）を設定
        requestMessage.setSisnkaiTaNm(bilEquipInfoSrchRsltBO.getEquipSisnkaiNm());

        // 資産管理事業所CDを設定
        requestMessage.setSisnjgshCd(bilEquipInfoSrchRsltBO.getEquipSisnjgshCd());

        // 運転状態グループＩＤを設定を設定
        requestMessage.setUntngId(newUntngId);

        // 監視装置ＩＤを設定
        requestMessage.setSotiId(cp.getSotiId());

        if (MHH.isDebug()) {
            MHH.debug("運転状態情報取得開始要求CS間電文 [" + requestMessage.toString() + "]");
        }

        // 接続
        // 常駐パスの接続(商用及びサーバ接続中は使用しない)

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 運転状態情報取得開始応答CS間電文を取得
        final OpeStatInfoGetStartReplyCSMsgBO rsltMessage
                    = (OpeStatInfoGetStartReplyCSMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                OpeStatInfoGetStartReqCSMsgBO.MESSAGE_ID)) {

            MHH.debug("運転状態情報取得開始結果 [" + rsltMessage.getProcessResult() + "]");

            // 結果が正常でも異常でも画面に反映
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    // 画面に反映
                    frameCL.updateOpeStatInfoDisp(
                            rsltMessage.isProcessResultNormal(), 0, rsltMessage.getDialogMessage());
                }
            });

            return true;
        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }


}


/*
 * $Log: ScrInitCtrlEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */