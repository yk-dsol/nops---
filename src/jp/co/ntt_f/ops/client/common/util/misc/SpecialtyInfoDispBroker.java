package jp.co.ntt_f.ops.client.common.util.misc;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.util.ComUtil;
import jp.co.ntt_f.ops.client.base.util.ComUtilException;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 特異情報管理機能との表示連携を仲介します。</p>
 * <p>[詳 細] Java-COM Bridgeを用い、他システム：特異情報管理機能（ＣＯＭアプリケーション）との連携を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/05 v3_2-365 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/05 米谷 幸城 初版
 */
final class SpecialtyInfoDispBroker {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpecialtyInfoDispBroker.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SpecialtyInfoDispBroker.class);

    /**
     * 特異情報管理機能のプログラム ID です。
     */
    private static final String SPCIALTY_DISP_PROGID = "TokuiControl.clsTokuiView";

    /**
     * 特異情報管理機能の表示処理名です。
     */
    private static final String SPCIALTY_DISP_METHOD = "fncTokuiView_Open";

    /**
     * 実行機能名です。
     */
    private static final String EXECUTOR_NAME = "特異情報管理機能";

    /**
     * 特異情報機能起動で失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_WARNING = "CZ00131";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static SpecialtyInfoDispBroker thisInstance = new SpecialtyInfoDispBroker();

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * 特異情報表示連携機能が処理中かどうかのフラグです。
     */
    private boolean isBusy = false;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からインスタンスを禁止します。</p>
     */
    private SpecialtyInfoDispBroker() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected static SpecialtyInfoDispBroker getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] 特異情報管理機能の表示処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqKind 要求種別
     * @param opcDistingCd 東西ＯＰＣ識別ＣＤ
     * @param dispTargetKey 表示対象キー１
     * @return 特異情報管理機能の表示処理が実行されたなら true、そうでなければ false
     */
    final boolean callSpecialtyInfoDisp(String reqKind, String opcDistingCd, String dispTargetKey) {

        if (MHH.isDebug()) {
            MHH.debug("【特異情報管理機能の起動を開始します】");
            MHH.debug("【要求種別】：" + reqKind);
            MHH.debug("【東西ＯＰＣ識別ＣＤ】：" + opcDistingCd);
            MHH.debug("【表示対象キー１】：" + dispTargetKey);
        }

        synchronized (lock) {

            // 特異情報管理機能が表示処理中の場合
            if (isBusy) {

                if (MHH.isDebug()) {
                    MHH.debug("特異情報管理機能は既に表示処理中です。");
                }

                // 特異情報管理機能が既に表示処理中なら要求を無視
                return false;
            } else {

                isBusy = true;
            }
        }

        // 特異情報管理機能の表示処理を開始
        SpecialtyInfoDispCallerThread thread = new SpecialtyInfoDispCallerThread(reqKind, opcDistingCd, dispTargetKey);
        thread.start();

        // 特異情報管理機能の表示処理開始完了
        return true;

    }

    /**
     * <p>[概 要] 特異情報管理機能の表示処理が終了した際に通知されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private final void notifyCallingTermination() {

        synchronized (lock) {

            isBusy = false;
        }
    }

    /**
     * <p>[概 要] 特異情報管理機能の表示処理のスレッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2007/12/04 v3_2-365 新規</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/12/04 米谷 幸城 初版
     */
    private final class SpecialtyInfoDispCallerThread extends Thread {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SpecialtyInfoDispBroker.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 特異情報管理機能に引き渡すパラメータ「要求種別」を格納する変数です。
         */
        private String reqKind;

        /**
         * 特異情報管理機能に引き渡すパラメータ「東西ＯＰＣ識別ＣＤ」を格納する変数です。
         */
        private String opcDistingCd;

        /**
         * 特異情報管理機能に引き渡すパラメータ「表示対象キー１」を格納する変数です。
         */
        private String dispTargetKey;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
         * @param reqKind 要求種別
         * @param opcDistingCd 東西ＯＰＣ識別ＣＤ
         * @param dispTargetKey 表示対象キー１
         */
        private SpecialtyInfoDispCallerThread(String reqKind, String opcDistingCd, String dispTargetKey) {

            super();
            this.reqKind = reqKind;
            this.opcDistingCd = opcDistingCd;
            this.dispTargetKey = dispTargetKey;
        }

        /**
         * <p>[概 要] 処理を実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public final void run() {

            try {

                // 特異情報管理機能に引き渡すパラメータ(要求種別、東西ＯＰＣ識別ＣＤ、表示対象キー１)
                String[] args = {reqKind, opcDistingCd, dispTargetKey};

                // 特異情報管理機能の呼び出し
                ComUtil.call(SPCIALTY_DISP_PROGID, SPCIALTY_DISP_METHOD, args);
            } catch (ComUtilException ex) {

                // 警告ダイアログを生成
                BaseDialog dialog = BaseDialog.createDialog(
                                                null,
                                                EXECUTOR_NAME,
                                                null,
                                                DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_WARNING,
                                                MESSAGE_ID_WARNING);

                // 生成したエラーダイアログを表示
                dialog.showDialog();

                // デバックログ情報を出力
                if (MHH.isDebug()) {

                    MHH.debug("特異情報管理機能の呼び出しが異常終了しました。");
                    MHH.debug("VB側のエラーナンバー：" + ex.getVbErrorNumber());
                }

            } finally {

                notifyCallingTermination();
            }
        }
    }
}

/*
 * $Log: SpecialtyInfoDispBroker.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
