package jp.co.ntt_f.ops.client.base.control;

import java.util.Hashtable;

import javax.swing.ImageIcon;
import javax.swing.UIManager;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;

/**
 * <p>[概 要] クライアント UIManager の初期処理及び終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2011/02/22 CW42-1287 PT 対応</p>
 * <p>        2012/12/18 CWII-1789 PT 対応</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2011/02/22 方 頴慧  CW42-1287 PT 対応
 * @author 2012/12/18 水野 陽一 CWII-1789 PT 対応
 */
public final class ClientUIInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClientUIInitFin.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ClientUIInitFin.class);

    /**
     * Hashtable から設定 LookAndFeel を取得するためのキーです。
     */
    private static final String KEY_LOOK_AND_FEEL = "LOOK_AND_FEEL";

    /**
     * Hashtable から設定 ToolTip.font を取得するためのキーです。
     */
    private static final String KEY_TOOL_TIP_FONT = "TOOL_TIP_FONT";

    /**
     * Hashtable から設定 Button.font を取得するためのキーです。
     */
    private static final String KEY_BUTTON_FONT = "BUTTON_FONT";

    /**
     * Hashtable から設定 Label.font を取得するためのキーです。
     */
    private static final String KEY_LABEL_FONT = "LABEL_FONT";

    /**
     * Hashtable から設定 TextField.font を取得するためのキーです。
     */
    private static final String KEY_TEXT_FIELD_FONT = "TEXT_FIELD_FONT";

    /**
     * Hashtable から設定 TextArea.font を取得するためのキーです。
     */
    private static final String KEY_TEXT_AREA_FONT = "TEXT_AREA_FONT";

    /**
     * Hashtable から設定 TabbedPane.font を取得するためのキーです。
     */
    private static final String KEY_TABBED_PANE_FONT = "TABBED_PANE_FONT";

    /**
     * Hashtable から設定 Table.font を取得するためのキーです。
     */
    private static final String KEY_TABLE_FONT = "TABLE_FONT";

    /**
     * Hashtable から設定 TableHeader.font を取得するためのキーです。
     */
    private static final String KEY_TABLE_HEADER_FONT = "TABLE_HEADER_FONT";

    /**
     * Hashtable から設定 RadioButton.font を取得するためのキーです。
     */
    private static final String KEY_RADIO_BUTTON_FONT = "RADIO_BUTTON_FONT";

    /**
     * Hashtable から設定 CheckBox.font を取得するためのキーです。
     */
    private static final String KEY_CHECK_BOX_FONT = "CHECK_BOX_FONT";

    /**
     * Hashtable から設定 ComboBox.font を取得するためのキーです。
     */
    private static final String KEY_COMBO_BOX_FONT = "COMBO_BOX_FONT";

    /**
     * Hashtable から設定 PasswordField.font を取得するためのキーです。
     */
    private static final String KEY_PASSWORD_FIELD_FONT = "PASSWORD_FIELD_FONT";

    /**
     * Hashtable から設定 TitledBorder.font を取得するためのキーです。
     */
    private static final String KEY_TITLE_BORDER_FONT = "TITLE_BORDER_FONT";

    /**
     * Hashtable から設定 Spinner.font を取得するためのキーです。
     */
    private static final String KEY_SPINNER_FONT = "SPINNER_FONT";

    /**
     * Hashtable から設定 PopupMenu.font を取得するためのキーです。
     */
    private static final String KEY_POPUP_MENU_FONT = "POPUP_MENU_FONT";

    /**
     * Hashtable から設定 OptionPane.messageFont を取得するためのキーです。
     */
    private static final String KEY_OP_MESSAGE_FONT = "OP_MESSAGE_FONT";

    /**
     * Hashtable から設定 OptionPane.buttonFont を取得するためのキーです。
     */
    private static final String KEY_OP_BUTTON_FONT = "OP_BUTTON_FONT";

    /**
     * Hashtable から設定 OptionPane.okButtonText を取得するためのキーです。
     */
    private static final String KEY_OP_OK_BUTTON_TEXT = "OP_OK_BUTTON_TEXT";

    /**
     * Hashtable から設定 OptionPane.yesButtonText を取得するためのキーです。
     */
    private static final String KEY_OP_YES_BUTTON_TEXT = "OP_YES_BUTTON_TEXT";

    /**
     * Hashtable から設定 OptionPane.noButtonText を取得するためのキーです。
     */
    private static final String KEY_OP_NO_BUTTON_TEXT = "OP_NO_BUTTON_TEXT";

    /**
     * Hashtable から設定 "ＯＫ"を取得するためのキーです。
     */
    private static final String KEY_OP_OK_BUTTON_VALUE = "OP_OK_BUTTON_VALUE";

    /**
     * Hashtable から設定 "はい"を取得するためのキーです。
     */
    private static final String KEY_OP_YES_BUTTON_VALUE = "OP_YES_BUTTON_VALUE";

    /**
     * Hashtable から設定 "いいえ"を取得するためのキーです。
     */
    private static final String KEY_OP_NO_BUTTON_VALUE = "OP_NO_BUTTON_VALUE";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ClientUIInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable に UIManager の初期設定値を格納しています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("クライアント UIManager 処理開始");
        }

        try {

            // LookAndFeelを変更
            UIManager.setLookAndFeel((String) args.get(KEY_LOOK_AND_FEEL));
        } catch (Exception e) {

            // システム異常ログを出力
            FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
            fatalLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            fatalLogHelper.setMessageId("LZ00104");
            fatalLogHelper.setException(e);
            fatalLogHelper.writeLog();
        }

        // UIDefaultsを変更
        UIManager.put(args.get(KEY_TOOL_TIP_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_BUTTON_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_LABEL_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_TEXT_FIELD_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_TEXT_AREA_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_TABBED_PANE_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_TABLE_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_TABLE_HEADER_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_RADIO_BUTTON_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_CHECK_BOX_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_COMBO_BOX_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_PASSWORD_FIELD_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_TITLE_BORDER_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_SPINNER_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_POPUP_MENU_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_OP_MESSAGE_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_OP_BUTTON_FONT), FontFactory.getDefaultPlainFont());
        UIManager.put(args.get(KEY_OP_OK_BUTTON_TEXT), args.get(KEY_OP_OK_BUTTON_VALUE));
        UIManager.put(args.get(KEY_OP_YES_BUTTON_TEXT), args.get(KEY_OP_YES_BUTTON_VALUE));
        UIManager.put(args.get(KEY_OP_NO_BUTTON_TEXT), args.get(KEY_OP_NO_BUTTON_VALUE));

        // CWII-1789 PT 削除開始
        // // CW42-1287 PT 追加開始
        // // UIFileChooserを変更
        // UIManager.put("FileChooser.upFolderIcon", new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
        //         + ClientUtil.FILE_SEPARATOR + "upFolderIcon.png"));
        // UIManager.put("FileChooser.newFolderIcon", new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
        //         + ClientUtil.FILE_SEPARATOR + "newFolderIcon.png"));
        // UIManager.put("FileChooser.listViewIcon", new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
        //         + ClientUtil.FILE_SEPARATOR + "listViewIcon.png"));
        // UIManager.put("FileChooser.detailsViewIcon", new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
        //         + ClientUtil.FILE_SEPARATOR + "detailsViewIcon.png"));
        // // CW42-1287 PT 追加終了
        // CWII-1789 PT 削除終了
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
    }
}

/*
 * $Log: ClientUIInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */