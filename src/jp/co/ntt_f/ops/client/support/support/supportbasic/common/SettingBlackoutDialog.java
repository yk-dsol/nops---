package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JScrollPane;
// CWK2-0152PT2 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0089 SI3 リソース改善 対応により追加
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0152PT2 削除行
//import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// CWK2-0089 SI3 リソース改善 対応により追加
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.support.common.ReadComboValueManager;
// CWK2-0152PT2 削除行
//import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoListComboBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
// CWK2-0152PT2 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 記事等一括設定です。</p>
 * <p>[詳 細] 指定された対応基本ID（複数）を元に対応基本の停電原因CD、集計区分、記事について<BR>
 *            一括更新を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/02/16 リソース改善 対応。
 * <p>        2006/04/13 CWK2-0117 SI4 対応。
 *            2006/06/13 CWK2-0152PT2 対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長谷川 太郎 初版
 * @author 2006/02/16 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/04/13 山口 優 CWK2-0117 SI4 対応
 * @author 2006/06/13 西村 正英 CWK2-0152PT2 対応
 */
public class SettingBlackoutDialog extends AbstractDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SettingBlackoutDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0117 SI4 修正開始
//    // CWK2-0089 SI3 リソース改善 追加開始
//    /**
//     * 機能名に画面名を設定します。
//     */
//    private static final String FUNCTION_NAME = "停電・記事一括設定";
//    // CWK2-0089 SI3 リソース改善 追加終了
    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "記事等一括設定";
    // CWK2-0117 SI4 修正終了

    // CWK2-0152PT2 削除開始
//    /**
//     * メッセージ出力変数です。
//     */
//    private static final MessageHandlingHelper MHH
//            = MessageHandlerUtil.getMessageHandlingHelper(SComEventThread.class);
    // CWK2-0152PT2 削除終了

    /**
     * ボタンの横幅の最大です。
     */
    protected static final int BUTTON_WIDTH = 100;

    /**
     * ボタンの縦幅の最大です。
     */
    protected static final int BUTTON_HEIGHT = 25;

    /**
     * 停電原因リストです。
     */
    private List condList;

    /**
     * 画面間パラメータです。
     */
    private BlackoutNewsPackageDelivCP cp = null;

    /**
     * 登録処理フラグです。
     */
    private boolean tourokuUm = false;

    /**
     * ボタン表示用パネルです。
     */
    private BasePanel buttonPanel;

    /**
     * 停電原因マップキーです。
     */
    public static final String TIDEN_GENIN   = "TIDENGENIN";

    /**
     * 集計区分マップキーです。
     */
    public static final String SYUKEI_KBN   = "SYUKEIKBN";

    /**
     * 記事マップキーです。
     */
    public static final String KIJI   = "KIJI";

    /**
     * 更新フラグキーです。
     */
    public static final String UPDATE_FLG   = "UPDATEFLG";

    /**
     * 登録ボタンのラベルテキストです。
     */
    private static final String LBL_TXT_TRK   = "登録";

    /**
     * 閉じるボタンのラベルテキストです。
     */
    private static final String LBL_TXT_CLOSE = "閉じる";

    /**
     * 登録ボタンです。
     */
    private BaseButton trkButton;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton;

    /**
     * 停電原因チェックボックスです。
     */
    private BaseCheckBox blackOutCheckBox = null;

    /**
     * 集計区分チェックボックスです。
     */
    private BaseCheckBox sumCheckBox = null;

    /**
     * 記事チェックボックスです。
     */
    private BaseCheckBox wordsCheckBox = null;

    /**
     * 停電原因コンボボックスです。
     */
    private BaseComboBox blackOutComboBox = null;

    /**
     * 集計コンボボックスです。
     */
    private BaseComboBox sumComboBox = null;

    /**
     * 記事テキストフィールドです。
     */
    private BaseTextArea wordsTextArea = null;

    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに入力結果を返してダイアログを破棄します。</p>
     * @param e アクションイベント
     */
    protected void buttonActionPerformed(ActionEvent e) {

        // 押下されたダイアログボタンを判定
        if (e.getSource() == trkButton) {
            // 登録処理を行います。
            tourokuEvent();
        }
        if (e.getSource() == closeButton) {
            // 終了処理を行います。
            closeEvent();
        }
    }

    /**
     * <p>[概 要] ダイアログでキーを離したときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームにキーを離された結果を返してダイアログを破棄します。</p>
     * @param e キーイベント
     */
    protected void dialogKeyReleased(KeyEvent e) {
        // 離されたキーコードを判定
        if ((e.getKeyCode() == KeyEvent.VK_ENTER)
            || (e.getKeyCode() == KeyEvent.VK_ESCAPE)) {

            // 離されたダイアログボタンを判定
            if (e.getSource() == trkButton) {
                tourokuEvent();
            }
            if (e.getSource() == closeButton) {
                closeEvent();
            }
        }
    }

    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    protected void closeActionPerformed(WindowEvent e) {
        // 親フレームを判定
        if (getParentFrame() != null) {
            // 親フレームを使用可能に設定
            getParentFrame().setEnabled(true);
        }
        // ダイアログを破棄
        dispose();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親フレーム
     * @param o パラメータクラス
     */
    public SettingBlackoutDialog(AbstractFrame newParentFrame, Object o) {
        super(newParentFrame);
        cp = (BlackoutNewsPackageDelivCP)o;
        condList = cp.getSelectList();
        initialize();
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録ボタン
     */
    private BaseButton getTrkBtn() {
        if (trkButton == null) {
            trkButton = new BaseButton(LBL_TXT_TRK);
            trkButton.setLocation(18, 239);
            trkButton.addActionListener(new DialogButtonAdapter(this));
            trkButton.addKeyListener(new DialogButtonAdapter(this));
        }
        return trkButton;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseBtn() {
        if (closeButton == null) {
            closeButton = new BaseButton(LBL_TXT_CLOSE);
            closeButton.setLocation(315, 239);
            closeButton.addActionListener(new DialogButtonAdapter(this));
            closeButton.addKeyListener(new DialogButtonAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] ボタンパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ボタンパネル
     */
    private BasePanel getButtonPanel() {
        if (buttonPanel == null) {
            buttonPanel = new BasePanel();
            buttonPanel.setLayout(null);
            buttonPanel.setSize(468, 275);
            buttonPanel.add(getTrkBtn(), null);

            buttonPanel.add(getBlackOutCheckBox(), null);
            buttonPanel.add(getSumCheckBox(), null);
            buttonPanel.add(getWordsCheckBox(), null);
            buttonPanel.add(getBlackOutComboBox(), null);
            buttonPanel.add(getSumComboBox(), null);
            buttonPanel.add(getWordsTextArea(), null);
            buttonPanel.add(getCloseBtn(), null);
        }
        return buttonPanel;
    }

    /**
     * <p>[概 要] 初期化処理をおこないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // ダイアログサイズ
        this.setSize(450, 308);
        // タイトルを設定
        // CWK2-0117 SI4 修正行
//        this.setTitle("停電・記事一括設定");
        this.setTitle(FUNCTION_NAME);
        // ウィンドウリスナーを登録(必ず DialogWindowAdapter クラスを使用して下さい。)
        this.addWindowListener(new DialogWindowAdapter());
        // 親フレームの中心に表示位置を設定
        this.setLocationRelativeTo(getParentFrame());
        this.getContentPane().setLayout(null);
        // パネルをダイアログに登録
        this.getContentPane().add(getButtonPanel());
        // コンボボックス初期データのセット
        setComboData();
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        // 「停電原因チェックボックス」をフォーカスオーダーの最初に設定
        order.addOrderComponent(blackOutCheckBox);
        // 「停電原因コンボボックス」をフォーカスオーダーの最初に設定
        order.addOrderComponent(blackOutComboBox);
        // 「集計区分チェックボックス」をフォーカスオーダーの最初に設定
        order.addOrderComponent(sumCheckBox);
        // 「集計区分コンボボックス」をフォーカスオーダーの最初に設定
        order.addOrderComponent(sumComboBox);
        // 「記事チェックボックス」をフォーカスオーダーの最初に設定
        order.addOrderComponent(wordsCheckBox);
        // 「記事テキストフィールド」をフォーカスオーダーの最初に設定
        order.addOrderComponent(wordsTextArea);
        // 「登録ボタン」をフォーカスオーダーの最初に設定
        order.addOrderComponent(trkButton);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);
        // フォーカストラヴァーサルポリシーをダイアログに設定
        this.setFocusTraversalPolicy(order);
        // 「登録ボタン」を操作不可
        trkButton.setEnabled(false);
        // 登録フラグを初期化
        tourokuUm = false;
    }

    /**
     * <p>[概 要] 停電原因チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因チェックボックス
     */
    private BaseCheckBox getBlackOutCheckBox() {
        if (blackOutCheckBox == null) {
            blackOutCheckBox = new BaseCheckBox();
            blackOutCheckBox.setText("停電原因：");
            blackOutCheckBox.setLocation(12, 15);
            blackOutCheckBox.setSize(90, 25);
            blackOutCheckBox.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                    check();
                }
            });
        }
        return blackOutCheckBox;
    }

    /**
     * <p>[概 要] チェックボックスのチェックのステートが変化した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void check() {
        if (!blackOutCheckBox.isSelected()
            && !sumCheckBox.isSelected()
            && !wordsCheckBox.isSelected()) {
            trkButton.setEnabled(false);
        } else {
            trkButton.setEnabled(true);
        }
    }

    /**
     * <p>[概 要] 集計区分チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 集計区分チェックボックス
     */
    private BaseCheckBox getSumCheckBox() {
        if (sumCheckBox == null) {
            sumCheckBox = new BaseCheckBox();
            sumCheckBox.setLocation(12, 46);
            sumCheckBox.setText("集計区分：");
            sumCheckBox.setSize(90, 25);
            sumCheckBox.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                    check();
                }
            });
        }
        return sumCheckBox;
    }

    /**
     * <p>[概 要] 記事テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事テキストフィールド
     */
    private BaseCheckBox getWordsCheckBox() {
        if (wordsCheckBox == null) {
            wordsCheckBox = new BaseCheckBox();
            wordsCheckBox.setLocation(12, 77);
            wordsCheckBox.setText("記事：");
            wordsCheckBox.setSize(70, 25);
            wordsCheckBox.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                    check();
                }
            });
        }
        return wordsCheckBox;
    }

    /**
     * <p>[概 要] 停電原因コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因コンボボックス
     */
    private BaseComboBox getBlackOutComboBox() {
        if (blackOutComboBox == null) {
            blackOutComboBox = new BaseComboBox();
            blackOutComboBox.setLocation(119, 16);
            blackOutComboBox.setSize(150, 25);
        }
        return blackOutComboBox;
    }

    /**
     * <p>[概 要] 集計区分コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 集計区分コンボボックス
     */
    private BaseComboBox getSumComboBox() {
        if (sumComboBox == null) {
            sumComboBox = new BaseComboBox();
            sumComboBox.setLocation(119, 47);
            sumComboBox.setSize(150, 25);
        }
        return sumComboBox;
    }

    /**
     * <p>[概 要] 記事テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事テキストフィールド
     */
    private BaseTextArea getWordsTextArea() {
        if (wordsTextArea == null) {
            wordsTextArea = new BaseTextArea();
            wordsTextArea.setBounds(119, 85, 306, 145);
            wordsTextArea.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
            wordsTextArea.setLimitLen(400);
        }
        return wordsTextArea;
    }

    /**
     * <p>[概 要] 親画面から渡された対応基本ID情報（リスト形式）から<BR>
     *            更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void tourokuEvent() {
        Map rtnMap = new HashMap();
        // 停電原因をセットします。
        if (blackOutCheckBox.isSelected()) {
            rtnMap.put(TIDEN_GENIN, blackOutComboBox.getSelectedCode());
        }
        // 集計区分をセットします。
        if (sumCheckBox.isSelected()) {
            rtnMap.put(SYUKEI_KBN, sumComboBox.getSelectedItem());
        }
        // 記事内容をセットします。
        if (wordsCheckBox.isSelected()) {
            // CWK2-0152PT2 修正開始
//            rtnMap.put(KIJI, trimAll(wordsTextArea.getText()));
            rtnMap.put(KIJI, wordsTextArea.getText());
            // CWK2-0152PT2 修正終了
        }
        // 更新フラグ
        String tidenFlg = (blackOutCheckBox.isSelected()) ? "1" : "0";
        String syukeiFlg = (sumCheckBox.isSelected()) ? "1" : "0";
        String kijiFlg = (wordsCheckBox.isSelected()) ? "1" : "0";
        rtnMap.put(UPDATE_FLG, tidenFlg + syukeiFlg + kijiFlg);

        // 終了処理を行います。
        closeEvent();
        // 設定内容を登録します。
        if (getParentFrame() != null) {
            ((ISettingBlackoutCallBack) getParentFrame()).settingBlackoutCallBack(rtnMap);
        }
        tourokuUm = true;
    }

    /**
     * <p>[概 要] ダイアログを閉じます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void closeEvent() {
        closeDialog();
        dispose();
    }

    /**
     * <p>[概 要] 画面上のプルダウンの初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setComboData() {
        // 集計区分コンボボックス
        String[][] strs = null;
        try {
            strs = ReadComboValueManager.getComboValues(getParentFrame(), "totaldiv.xml", false);
        } catch (ComwareConfigAccessException e) {
            // CWK2-0089 SI3 リソース改善 追加開始
            // 警告ログを出力
            WarningLogHelper warningLogHelper = new WarningLogHelper();
            warningLogHelper.setExecutorName(FUNCTION_NAME);
            warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            warningLogHelper.setMessageId("LF16002");
            warningLogHelper.setMessageValues(new String[] {"集計区分コンボボックス作成"});
            warningLogHelper.setException(e);
            warningLogHelper.writeLog();
            // CWK2-0089 SI3 リソース改善 追加終了
        }
        sumComboBox.addBaseComboBoxItem(new BaseComboBoxItem(""));
        for (int i = 0; i < strs.length; i++) {
            // CWK2-0152PT2 修正開始
//            String view = trimAll(strs[i][1]);
            String view = strs[i][1];
            // CWK2-0152PT2 修正終了
            if (view != null && view.length() > 0) {
                if (view.getBytes().length > 20) {
                    String[] temp = StringSplitter.split(view, 20);
                    view = temp[0];
                }
            } else {
                view = "";
            }
            // アイテムを追加。
            sumComboBox.addBaseComboBoxItem(new BaseComboBoxItem(
                    view, strs[i][0]));
        }
        // 停電原因
        if (condList != null && condList.size() > 0) {
            setComboBoxList(blackOutComboBox, condList, SupportInfoListComboBO.TIDEN_GEIN_CD,
                    SupportInfoListComboBO.TIDEN_GEIN, true);
        }
    }

    /**
     * <p>[概 要] コンボボックスにデータセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox 設定対象コンボボックス
     * @param comboData コンボボックスに設定するリスト
     * @param codeKey コードを取得するキー
     * @param nameKey 名称を取得するキー
     * @param addBlank 空欄のあるかどうか
     */
    private void setComboBoxList(BaseComboBox comboBox, List comboData,
            String codeKey, String nameKey, boolean addBlank) {
        // 一旦すべて削除
        comboBox.setEnabled(true);
        comboBox.removeAllItems();

        if (addBlank) {
        // 空の要素を追加
            BaseComboBoxItem empty = new BaseComboBoxItem("");
            comboBox.addBaseComboBoxItem(empty);
        }
        for (int i = 0; i < comboData.size(); i++) {
            Map record = (Map) comboData.get(i);
            BaseComboBoxItem item = null;
            String code = null;
            String view = null;

            // コンボボックスのコードを取得
            if (record.get(codeKey) != null) {
                code = record.get(codeKey).toString();
            }

            // コンボボックスの値を取得
            if (record.get(nameKey) != null) {
                view = record.get(nameKey).toString();
            }
            item = new BaseComboBoxItem(view, code);
            comboBox.addBaseComboBoxItem(item);
        }
    }

    /**
     * <p>[概 要] 登録処理が行われたか判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録有無
     */
    public boolean isTourokuUm() {
        return tourokuUm;
    }

    /**
     * <p>[概 要] Stringの半角、全角スペースをTrimして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0152PT2 対応により削除。</p>
     * @param string Trim変換したいString
     * @return Trim後値
     */
//    private String trimAll(String string) {
//        String rtn = null;
//        if (string != null) {
//            rtn = StringUtil.rtrim(StringUtil.ltrim(string));
//            if (rtn == null || rtn.length() == 0) {
//                rtn = null;
//            }
//        }
//        return rtn;
//    }
}

/*
 * $Log: SettingBlackoutDialog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
