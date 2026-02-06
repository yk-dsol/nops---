package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;


import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.AbstractOpeStatInfoDispRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.BilEquipInfoSrchRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetEndReqCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetEndReplyCSMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 画面終了処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class ScrEndCtrlEventThread  extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrEndCtrlEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ScrEndCtrlEventThread.class);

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
     * 運転状態情報表示画面です。
     */
    private OpeStatInfoDispCL frameCL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL 運転状態情報表示画面
     */
    public ScrEndCtrlEventThread(OpeStatInfoDispCL newframeCL) {

        super(newframeCL);
        this.frameCL = newframeCL;
    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {

        this.frameCL.setEnabledComponent(false);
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

        try {

            this.requestOpeStatInfoGetEnd();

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

        } catch (Exception e) {
            // 上記以外の異常が発生

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(OpeStatInfoDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

        }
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
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

    }


    /**
     * <p>[概 要] 運転状態情報取得終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestOpeStatInfoGetEnd()
                    throws ClientTimeoutException, ConnectException {

        // 運転状態情報取得終了要求CS間電文を生成
        OpeStatInfoGetEndReqCSMsgBO requestMessage = new OpeStatInfoGetEndReqCSMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(OpeStatInfoGetEndReqCSMsgBO.MESSAGE_ID);

        // 運転状態情報表示画面受取パラメータ
        OpeStatInfoCP cp = frameCL.getOpeStatInfoCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(OpeStatInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(OpeStatInfoDispCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_4);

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

        // 監視装置ＩＤを設定
        requestMessage.setSotiId(cp.getSotiId());

        // 運転状態グループＩＤを設定
        requestMessage.setUntngId(frameCL.getUntngId());

        // 要求管理ＩＤを設定
        requestMessage.setYoukyukId(frameCL.getYoukyukId());

        if (MHH.isDebug()) {
            MHH.debug("運転状態情報取得終了要求CS間電文 [" + requestMessage.toString() + "]");
        }

        // 接続
        // 常駐パスの接続(商用及びサーバ接続中は使用しない)

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 運転状態情報取得終了応答CS間電文を取得
        final OpeStatInfoGetEndReplyCSMsgBO rsltMessage = (OpeStatInfoGetEndReplyCSMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                OpeStatInfoGetEndReqCSMsgBO.MESSAGE_ID)) {

            MHH.debug("運転状態情報取得終了結果 [" + rsltMessage.getProcessResult() + "]");

            return true;
        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }

}


/*
 * $Log: ScrEndCtrlEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */