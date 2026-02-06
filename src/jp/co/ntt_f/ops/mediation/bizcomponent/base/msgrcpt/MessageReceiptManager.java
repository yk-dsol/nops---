package jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.event.bizcomponent.common.GekijinFlgGetBT;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl.InitInfoMsgSendBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] 受信電文管理機能の終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[履 歴] 2012/02/10 II-V1-5-2 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/02/10 林 範そく 初版
 */
public class MessageReceiptManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageReceiptManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MessageReceiptManager.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "受信電文管理機能";

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>通信サーバを閉塞状態に設定します。</li>
     * <li>すでに通信サーバの終了処理が実行されている場合は何もせずに終了します。</li>
     * <li>自通信サーバへ接続中のすべてのセンタ接続装置の切断を行います。</li>
     * <li>電文業務呼出しスレッドに中断を通知します。</li>
     * <li>通信サーバ終了処理を呼び出します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate() throws ComwareAppInitFinException {

        MessageReceiptManagerCache msgRcptManager =
                                                MessageReceiptManagerCache.getInstance();

        synchronized (lock) {

            // 当サーバの終了処理の実行状態を判定します。
            if (msgRcptManager.isShutdownRequested()) {
                // すでに終了処理が実行されている場合は当処理を終了します。
                return;
            }
            // 自サーバの閉塞フラグを閉塞状態へ更新します。
            msgRcptManager.setShutdownRequestedFlg(true);
        }

        BusinessComponentContext context  = new BusinessComponentContext();

        // 激甚状態を取得します。
        Integer gekijinFlg = this.getGekijinContext();
        context.put(IBusinessComponent.GEKIJIN_FLG_KEY, gekijinFlg);

        // 接続中の全てのセンタ接続装置を切断します。
        IBusinessComponent bc = new InitInfoMsgSendBT(context);
        try {
            bc.action();
        } catch (BusinessComponentException e) {
            // センタ接続装置の切断処理において、処理異常発生時はログを出力し、
            // 処理を継続します。
            this.writeWarningLog(e);
        } catch (EscapeBusinessComponentException e) {
            this.writeWarningLog(e);
        }

        // すべてのスレッドに対して中断を通知します。
        MessageReceiptThreadGroupManager threadGroupManager =
                                        MessageReceiptThreadGroupManager.getInstance();
        threadGroupManager.shutdownRequest();

        // 1秒毎にすべてのスレッドが終了済みになっているかをチェックします。
        while (true) {
            if (!threadGroupManager.isStopping()) {
                // 終了済みでないスレッドが存在する場合、再度チェック待ちに入ります。
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                }
            } else {
                // すべてのスレッドが終了済みの場合、通信サーバ終了処理を呼出し処理に
                // 遷移します。
                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + " すべてのスレッド終了済み");
                }
                break;
            }
        }

        // 通信サーバ終了処理を呼出します。
        System.exit(0);
    }

    /**
     * <p>[概 要] 激甚状態を取得します。</p>
     * <p>[詳 細] 激甚状態取得処理を実行し、処理結果として得られた激甚状態を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態
     * @throws ComwareAppInitFinException 激甚状態の取得に失敗した場合
     */
    private Integer getGekijinContext() throws ComwareAppInitFinException {

        BusinessComponentContext context = new BusinessComponentContext();
        IBusinessComponent bc = new GekijinFlgGetBT(context);

        try {
            // 激甚状態取得処理を実行します。
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            // 何もしません。
        } catch (BusinessComponentException bizEx) {
            throw new ComwareAppInitFinException(bizEx, bizEx.getMessage());
        }

        Integer gekijinFlg = (Integer)context.get(IBusinessComponent.GEKIJIN_FLG_KEY);

        // コンテキストに出力された激甚状態が null 値ならエラーとします。
        if (gekijinFlg.intValue() == NullValueConstants.INT_NULL) {
            throw new ComwareAppInitFinException("Could not get the 'GekijinFlg'");
        }

        return gekijinFlg;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param exception 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception exception) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId("LA02043");
        logHelper.setException(exception);
        logHelper.writeLog();
    }
}

/*
 * $Log: MessageReceiptManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
