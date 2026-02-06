package jp.co.ntt_f.ops.client.support.general.login.login;

import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;

/**
 * <p>[概 要] ログイン処理で使用する処理中ダイアログを管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/02/14 CWK2-0260 PT 対応により追加。</p>
 * <p>[履 歴] 2017/08/07 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2006,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2006/02/14 西村 正英 初版
 * @author 2017/05/26 飯島 健一 III-V1-5-1 変更
 */
final class LoginProcessDialogHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LoginProcessDialogHelper.java,v 1.2 2017/08/07 08:35:31 k-iijima Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static LoginProcessDialogHelper thisInstance = new LoginProcessDialogHelper();

    /**
     * 処理中ダイアログの親フレームです。
     */
    private AbstractFrame parentFrame;

    /**
     * 処理中ダイアログです。
     */
    private BaseDialog processDialog;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private LoginProcessDialogHelper() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] パッケージ外からのインスタンスの取得を禁止します。</p>
     * @return このクラスのインスタンス
     */
    static LoginProcessDialogHelper getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] 処理中ダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのこのメソッドの使用を禁止します。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     */
    void createProcessDialog(AbstractFrame newParentFrame) {

        this.parentFrame = newParentFrame;

        // 処理中ダイアログを生成
        processDialog = BaseDialog.createDialog(
                parentFrame,
                // III-V1-5-1 修正行
                //parentFrame.getTitle(),
                ((LoginCL) parentFrame).getDisplayName(),
                null,
                DialogConstants.BUTTON_KIND_NOTHING,
                DialogConstants.MESSAGE_KIND_PROCESS,
                "CZ00107");
    }

    /**
     * <p>[概 要] 処理中ダイアログを表示します。</p>
     * <p>[詳 細] 処理中ダイアログの親フレームを使用不可能に設定します。</p>
     * <p>[備 考] パッケージ外からのこのメソッドの使用を禁止します。</p>
     */
    void showProcessDialog() {

        try {

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    // 処理中ダイアログを表示
                    processDialog.showDialog();
                }
            });
        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }
    }

    /**
     * <p>[概 要] 処理中ダイアログを終了し、消去します。</p>
     * <p>[詳 細] 処理中ダイアログの親フレームを使用可能に設定し、最前面に移動します。</p>
     * <p>[備 考] パッケージ外からのこのメソッドの使用を禁止します。</p>
     * @param disposed 親フレームを消去するかどうかを示します
     */
    void closeProcessDialog(final boolean disposed) {

        // 処理中ダイアログが存在する場合
        if (processDialog != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // 処理中ダイアログを終了
                        processDialog.closeDialog();
                        // 親フレームを消去する場合
                        if (parentFrame != null && disposed) {
                            parentFrame.dispose();
                        }
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    }
}

/*
 * $Log: LoginProcessDialogHelper.java,v $
 * Revision 1.2  2017/08/07 08:35:31  k-iijima
 * 穴あけ試験故障027（ログイン時のダイアログのタイトルバーに「通信ビル監視」が2回表示される）修正
 *
 */