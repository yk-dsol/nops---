package jp.co.ntt_f.ops.base.services.control;

import jp.co.nttcom.parts.io.MessageHandler;

import jp.co.ntt_f.ops.base.services.initfin.InitFinManager;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;

/**
 * <p>[概 要] メインプロセスのシャットダウンフックです。</p>
 * <p>[詳 細] 通信サーバ、およびクライアントの Java VM 終了時に実行する処理を
 *            定義します。具体的な内容については以下のとおりです。</p>
 * <ol type="1">
 * <li>InitFinManager#runFinalizer による終了処理を行います。</li>
 * <li>メッセージハンドリング機能の終了処理を行います。</li>
 * </ol>
 * </p>
 * <p>[備 考] Java VM 異常終了時にはこのシャットダウンフックは実行されません。</p>
 * <p>[同 期] スレッド互換 - シャットダウンフックは Java VM 終了時にのみ
 *            実行されるため、特にスレッド安全性に関する考慮は行っていません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ShutdownThread extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ShutdownThread.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ShutdownThread() {
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] クラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {

        try {
            InitFinManager manager = InitFinManager.getInstance();
            manager.runFinalizer();
        } catch (Exception ex) {
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(
                AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
            logHelper.setUserId(
                AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            logHelper.setMessageId("LZ00104");
            logHelper.setException(ex);
            logHelper.writeLog();
        } finally {
            MessageHandler.terminate();
        }

    }

}

/*
 * $Log: ShutdownThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
