package jp.co.ntt_f.ops.client.support.support.alarm.alarmsetuplist;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmsetuplist.AlarmAllDeleteReqBO;


/**
 * <p>[概 要] アラーム全削除処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class AlarmAllDelete {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: AlarmAllDelete.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(AlarmAllDelete.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final AlarmAllDelete instance = new AlarmAllDelete();

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "F0406";

    /**
     * 機能名称です。
     */
    private static final String FUNCTION_NAME = "アラーム全削除処理";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * メッセージ出力の為の置換文字列です。
     */
    private static final String[] MESSAGE_VALUES = {"端末～業務サーバ"};


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AlarmAllDelete() {

    }


    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static AlarmAllDelete getInstance() {

        return instance;
    }


    /**
     * <p>[概 要] アラーム全削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 初期処理 or 終了処理に失敗した場合の例外
     */
    public void executeAlarmAllDelete() throws ComwareAppInitFinException {

        // 端末共通情報を取得
        ClientCommonInfo commonInfo = ClientCommonInfo.getInstance();
        // 通信クライアントを取得
        CommunicationClient commClient = CommunicationClient.getInstance();

        // アラーム全削除処理要求電文を生成
        AlarmAllDeleteReqBO requestBO = new AlarmAllDeleteReqBO();
        // 東西OPC識別をセット
        requestBO.setOpcSbtCd(Integer.parseInt(commonInfo.getConnOpcKbn()));
        // 送信元機能IDをセット
        requestBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名をセット
        requestBO.setSenderFunctionName(FUNCTION_NAME);

        // 応答電文
        AbstractCsMessage responseBO = null;

        try {
            // 非常中パスの同期処理
            responseBO = (AbstractCsMessage) commClient.sendReceiveByTempraryPath(requestBO);

            if (responseBO.isProcessResultNormal()) {
                // 正常電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("正常電文を受信しました。");
                }

            } else {
                // エラー電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("エラー電文を受信しました。");
                }
                BusinessComponentException e = new BusinessComponentException(responseBO.getDialogMessage());
                throw new ComwareAppInitFinException(e, e.getMessage());
            }
        } catch (ConnectException e) {

            writeFatalErrorLog(e, commonInfo.getUserId(), CONNECTION_ERROR_LOG);
            throw new ComwareAppInitFinException(e, e.getMessage());
        } catch (ClientTimeoutException e) {

            writeFatalErrorLog(e, commonInfo.getUserId(), TIMEOUT_ERROR_LOG);
            throw new ComwareAppInitFinException(e, e.getMessage());
        }
    }


    /**
     * <p>[概 要] CS間異常のログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外
     * @param userId ユーザID
     * @param messageId メッセージID
     */
    private void writeFatalErrorLog(Exception e, String userId, String messageId) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(MESSAGE_VALUES);
        logHelper.writeLog();
    }
}

/*
 * $Log: AlarmAllDelete.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
