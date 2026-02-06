package jp.co.ntt_f.ops.client.support.common;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴を登録する為のヘルパークラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 西村 正英
 * @author 2017/06/01 土屋 裕児  III-V1-5-1 追加
 */
public final class EventHistoryEntryHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryEntryHelper.java,v 1.3 2017/06/14 04:42:11 y-tuchiya Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(EventHistoryEntryHelper.class);

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージ ID です。 ( クライアント側 )
     */
    private static final String SYSTEM_ERROR_LOG = "CZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージ ID です。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private EventHistoryEntryHelper() {
    }

    /**
     * <p>[概 要] イベント履歴を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessege イベント履歴登録要求電文
     * @param osflg 運用中サイトフラグ
     */
    // III-V1-5-1 変更開始
//    public static void entry(MoniterinigEventHistoryBO requestMessege) {
    public static void entry(MoniterinigEventHistoryBO requestMessege, int osflg) {
    // III-V1-5-1 変更終了
        
        // 通信クライアントのインスタンスを取得
        CommunicationClient commClient = CommunicationClient.getInstance();

        try {
            
            // III-V1-5-1 変更開始
            // 要求した応答電文を取得
//            ICsMessage responseMessege = commClient.sendReceiveByTempraryPath(requestMessege);
            ICsMessage responseMessege = null;
            if (osflg < 2) {
                responseMessege = commClient.sendReceiveByTempraryPath(requestMessege, osflg);
            } else {
                responseMessege = commClient.sendReceiveByTempraryPath(requestMessege);
            }
            // III-V1-5-1 変更終了

            // 応答電文がない場合
            if (responseMessege == null) {

                // システム異常ログを出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(requestMessege.getSenderFunctionName());
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.writeLog();
            // 処理結果が異常の場合
            } else if (responseMessege.isProcessResultError()) {

                // メッセージがない場合
                if (((AbstractCsMessage) responseMessege).getDialogMessage() == null) {

                    // システム異常ログを出力
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(requestMessege.getSenderFunctionName());
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    logHelper.setMessageId(((AbstractCsMessage) responseMessege).getDialogMessageId());
                    logHelper.writeLog();
                } else {

                    // システム異常ログを出力
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(requestMessege.getSenderFunctionName());
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    logHelper.setMessageId(((AbstractCsMessage) responseMessege).getDialogMessageId());
                    logHelper.setMessageValues(new String[]{((AbstractCsMessage) responseMessege).getDialogMessage()});
                    logHelper.writeLog();
                }
            }
        } catch (ConnectException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(requestMessege.getSenderFunctionName());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();
        } catch (ClientTimeoutException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(requestMessege.getSenderFunctionName());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();
        } catch (Exception e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(requestMessege.getSenderFunctionName());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();
        }
    }
}

/*
 * $Log: EventHistoryEntryHelper.java,v $
 * Revision 1.3  2017/06/14 04:42:11  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */