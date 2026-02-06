package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

import java.text.SimpleDateFormat;
import java.util.Date;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.operation.common.util.misc.InputHistoryFileManager;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BillInfoBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 入力履歴ファイルの入出力処理の補助を行うクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class RemoteCtrlSetupHistoryIOHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupHistoryIOHelper.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RemoteCtrlSetupHistoryIOHelper.class);

    /**
     * 入力履歴ファイルの入出力に失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String INPUT_HISTORY_ERROR = "CZ00021";

    /**
     * 入力履歴ファイルの入出力に失敗した場合に出力するダイアログの埋め込み文字列です。
     */
    private static final String[] INPUT_HISTORY_FILE = {"入力履歴"};

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private RemoteCtrlSetupHistoryIOHelper() {

    }

    /**
     * <p>[概 要] 入力履歴ファイルを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param remoteCtrlSetupCL 遠隔制御設定画面
     * @param cp 次画面引継パラメータ
     * @throws ComwareConfigAccessException ファイル保存に失敗した場合
     */
    static synchronized void outputFile(RemoteCtrlSetupCL remoteCtrlSetupCL,
        RemoteCtrlSetupDelivParamCP cp) throws ComwareConfigAccessException {

        // 遠隔制御設定画面は JVM 上で1画面しか起動しないはずだが、
        // IOのスレッドの同期を取るための保険で synchronized static

        MHH.debug(" 入力履歴ファイルを出力処理");

        ConfigInformation configInfo = new ConfigInformation();

        // 東西ＯＰＣ識別ＣＤ
        configInfo.setParameter(InputHistoryFileManager.KEY_OPCSBTCD,
            String.valueOf(String.valueOf(cp.getOpssbtCd())));

        // ビルＩＤ
        configInfo.setParameter(InputHistoryFileManager.KEY_BILLID,
            cp.getBillId());

        RemoteCtrlSetupComboBoxItem sotign = remoteCtrlSetupCL.getSelectedSotign();
        if (sotign == null) {
            // 設備群ＣＤ「実行ボタンを押された時の選択されていたコンボボックスアイテムの設備群」
            configInfo.setParameter(InputHistoryFileManager.KEY_SOTIGNCD,
                String.valueOf(NullValueConstants.INT_NULL));
        } else {
            // 設備群ＣＤ「実行ボタンを押された時の選択されていたコンボボックスアイテムの設備群」
            configInfo.setParameter(InputHistoryFileManager.KEY_SOTIGNCD,
                String.valueOf(sotign.getICode()));
        }
        RemoteCtrlSetupComboBoxItem floor = remoteCtrlSetupCL.getSelectedFloor();
        if (floor == null) {
            // 設置フロアＣＤ「実行ボタンを押された時の選択されていたコンボボックスアイテムの設置フロア」
            configInfo.setParameter(InputHistoryFileManager.KEY_FLOORCD,
                String.valueOf(NullValueConstants.INT_NULL));
        } else {
            // 設置フロアＣＤ「実行ボタンを押された時の選択されていたコンボボックスアイテムの設置フロア」
            configInfo.setParameter(InputHistoryFileManager.KEY_FLOORCD,
                String.valueOf(floor.getICode()));
        }
        RemoteCtrlSetupComboBoxItem sisnkai = remoteCtrlSetupCL.getSelectedSisnkai();
        if (sisnkai == null) {
            // 資産管理会社ＣＤ（設備）「実行ボタンを押された時の選択されていたコンボボックスアイテムの資産管理会社」
            configInfo.setParameter(InputHistoryFileManager.KEY_SISNKAISOCD,
                String.valueOf(NullValueConstants.INT_NULL));
        } else {
            // 資産管理会社ＣＤ（設備）「実行ボタンを押された時の選択されていたコンボボックスアイテムの資産管理会社」
            configInfo.setParameter(InputHistoryFileManager.KEY_SISNKAISOCD,
                String.valueOf(sisnkai.getICode()));
        }

        // 監視装置ＩＤ(実行ボタンを押された時の選択行の監視装置ＩＤ)
        configInfo.setParameter(InputHistoryFileManager.KEY_SOTIID,
            cp.getSotiId());

        InputHistoryFileManager.storeConfig(remoteCtrlSetupCL,
            InputHistoryFileManager.REMOTECTRLSETUP_FILE, configInfo);
    }

    /**
     * <p>[概 要] 入力履歴ファイルの入力を行いそのファイルの情報のイベント処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param remoteCtrlSetupCL 遠隔制御設定画面
     */
    static synchronized void inputFile(RemoteCtrlSetupCL remoteCtrlSetupCL) {

        MHH.debug("入力履歴ファイルの入力処理");

        // 遠隔制御設定画面は JVM 上で1画面しか起動しないはずだが、
        // IOのスレッドの同期を取るための保険で synchronized static

        try {
            ConfigInformation configInfo = InputHistoryFileManager.inputLoadConfig(
                remoteCtrlSetupCL, InputHistoryFileManager.REMOTECTRLSETUP_FILE);

            if (InputHistoryFileManager.isUsable(configInfo)) {
                BillInfoBO billinfo = new BillInfoBO(BillInfoBO.OPTION_DIV_BILL);
                // 東西ＯＰＣ識別ＣＤ
                billinfo.setOpssbtCd(Integer.parseInt(configInfo.getParameter(InputHistoryFileManager.KEY_OPCSBTCD)));
                // ビルＩＤ
                billinfo.setBillId(configInfo.getParameter(InputHistoryFileManager.KEY_BILLID));
                // 設備群ＣＤ「実行ボタンを押された時の選択されていたコンボボックスアイテムの設備群」
                int sotignCd = Integer.parseInt(configInfo.getParameter(InputHistoryFileManager.KEY_SOTIGNCD));
                // 設置フロアＣＤ「実行ボタンを押された時の選択されていたコンボボックスアイテムの設置フロア」
                int floorCd = Integer.parseInt(configInfo.getParameter(InputHistoryFileManager.KEY_FLOORCD));
                // 資産管理会社ＣＤ（設備）「実行ボタンを押された時の選択されていたコンボボックスアイテムの資産管理会社」
                int sisnkaiCd = Integer.parseInt(configInfo.getParameter(InputHistoryFileManager.KEY_SISNKAISOCD));
                // 監視装置ＩＤ(実行ボタンを押された時の選択行の監視装置ＩＤ)
                String sotiId = configInfo.getParameter(InputHistoryFileManager.KEY_SOTIID);

                // 画面の情報をクリア
                remoteCtrlSetupCL.clearFrameData();
                remoteCtrlSetupCL.setBillSearch();

                InputHistoryEventThread eventThread = new InputHistoryEventThread(remoteCtrlSetupCL);
                eventThread.setBillInfo(billinfo);
                eventThread.setSelectedItemSotign(sotignCd);
                eventThread.setSelectedItemSisnkai(sisnkaiCd);
                eventThread.setSelectedItemFloor(floorCd);
                eventThread.setSelectedSotiId(sotiId);
                eventThread.start();
            }

        } catch (NumberFormatException e) {

            // 念のためプリミティブ型に戻す場合にダイアログ表示
            // 日付フォーマットを取得
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            // ダイアログを生成
            BaseDialog dialog = BaseDialog.createDialog(remoteCtrlSetupCL,
                remoteCtrlSetupCL.getTitle(), sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_WARNING, INPUT_HISTORY_ERROR,
                INPUT_HISTORY_FILE);

            // ダイアログを表示
            dialog.showDialog();

        } catch (ComwareConfigAccessException e) {

            // InputHistoryFileManager でファイルダイアログ表示されるので
            // 何も行わない。
        }
    }
}

/*
 * $Log: RemoteCtrlSetupHistoryIOHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */