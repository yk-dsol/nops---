package jp.co.ntt_f.ops.client.support.common;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 故障カード発行VBアプリケーションを非同期で実行するためのスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して 使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class TroubleCardEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TroubleCardEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(TroubleCardEventThread.class);

    /**
     * 実行機能名称です。
     */
    private static final String FUNCTION_NAME = "故障カード発行機能非同期実行スレッド";

    /**
     * 故障カード発行アプリケーションのプログラムIDです。
     */
    private String programId = "SophiaFDC.clsKansi";

    /**
     * 故障カード発行アプリケーションの実行メソッドです。
     */
    private String methodName = "KansiFDC";

    /**
     * 故障カード発行アプリケーションに渡すパラメータです。
     */
    private String[] parameter = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param newParameter 起動パラメータ
     */
    public TroubleCardEventThread(AbstractFrame parentFrame, String[] newParameter) {
        super(parentFrame);
        this.parameter = newParameter;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 例外の場合はシステム異常ログを出力し、ダイアログを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void action() {

        String[] vbReturn = null;
        try {
            // デバッグログ出力
            if (MHH.isDebug()) {
                MHH.debug("TroubleCardEventThread#action start");
            }

            // デバッグログ出力
            if (MHH.isDebug()) {
                MHH.debug("故障カード発行VBへのパラメータ");
                MHH.debug("パラメータの要素数の要素数 = " + parameter.length);
                for (int i = 0; i < parameter.length; i++) {
                    MHH.debug("Parameter[" + i + "] = [" + parameter[i] + "]");
                }
            }

            // Jacobで故障カード発行VBアプリケーションを呼び出す。
            vbReturn = ComJacob.call2(programId, methodName, parameter);

        } catch (Exception ex) {
            if (MHH.isDebug()) {
                MHH.debug("故障カード発行ＶＢアプリケーションの呼び出しに失敗しました。");
                MHH.error(ex);
            }

        } finally {

            // VB戻り値を呼び出し元画面に返す。
            if (getParentFrame() instanceof IVbCallBack) {
                IVbCallBack frame = (IVbCallBack)getParentFrame();
                frame.vbCallBack(vbReturn);
            }

            // デバッグログ出力
            if (MHH.isDebug()) {

                // 戻り値の出力
                if (vbReturn != null) {
                    MHH.debug("VB戻り値の要素数 = " + vbReturn.length);
                    for (int i = 0; i < vbReturn.length; i++) {
                        MHH.debug("VB戻り値[" + i + "] = " + vbReturn[i]);
                    }
                }

                // 戻り値が正常な要素数の場合、処理結果をログに出力
                if (vbReturn != null && vbReturn.length == 24) {
                    MHH.debug("処理結果コード" + vbReturn[20]);
                    MHH.debug("処理結果詳細コード" + vbReturn[21]);
                    MHH.debug("処理結果詳細" + vbReturn[22]);
                    MHH.debug("API戻り値" + vbReturn[23]);
                }

                // デバッグログ出力
                if (MHH.isDebug()) {
                    MHH.debug("TroubleCardEventThread#action end");
                }
            }
        }
    }
}

/*
 * $Log: TroubleCardEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
