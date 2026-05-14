package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz;

import java.awt.Component;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Vector;

import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JSpinner;
import javax.swing.ScrollPaneConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseSpinner;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.SingleKanaNoinputPlainDocument;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizardFrame;
import jp.co.ntt_f.ops.common.constants.TermTuchiConstants;

/**
 * <p>[概 要] 簡易しきい値通知情報設定画面の画面実装</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/27 CW32-0409 SI修正。
 *            2017/07/06 III-V1-4 対応。
 *            2026/03/23 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2007/12/18 胡　佳平  初版
 * @author 2008/03/27 胡　佳平  CW32-0409 SI修正
 * @author 2017/07/06 田頭 翼 III-V1-4 変更
 * @author 2026/03/23 竹村 昇丸 IV-V1-2-1 変更
 */
public class KanniThrhldWizNoticeInfoSetupPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizNoticeInfoSetupPanel.java,v 1.2 2017/07/06 08:46:38 t.tagashira Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020201";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "簡易しきい値通知情報設定";
    /**
     * 簡易しきい値のラベルです。
     */
    protected BaseLabel kanishikichimeiLabel = null;
    /**
     * 簡易しきい値のラベルです。
     */
    protected BaseLabel kanishikichimeiMemoLabel  = null;
    /**
     * 連絡先のラベルです。
     */
    protected BaseLabel renrakusakiLabel  = null;
    /**
     * 通知のラベルです。
     */
    protected BaseLabel tsuuchiLabel  = null;
    /**
     * 簡易しきい値名のテキストフィールドです。
     */
    protected BaseTextField kanishikichiMnTextField = null;

    /**
     * 連絡先のラベルです。
     */
    protected BaseLabel renrakusakiMemoLabel  = null;
    /**
     * 連絡先のテキストフィールドです。
     */
    protected BaseTextField renrakusakiTextField = null;

    /**
     * 通知(必須)のラベルです。
     */
    protected BaseLabel tsuuchiMemoLabel  = null;
    /**
     * 通知のテキストエリアです。
     */
    protected BaseTextArea tsuuchiTextArea = null;
    /**
     * 終了予定のラベルです。
     */
    protected BaseLabel huuryouyoteiLabel  = null;
    /**
     * 終了予定(必須)のラベルです。
     */
    protected BaseLabel shuuryouyoteiMenoLabel  = null;
    /**
     * 終了予定のカレンダーパネルです。
     */
    protected BaseCalendarPanel shuuryouyoteiCalendar = null;

    /**
     * 時間のスピンボタンです。
     */
    protected BaseSpinner jikanSpinner = null;
    /**
     * 時間のラベルです。
     */
    protected BaseLabel jikanLabel = null;
    /**
     * 分のスピンボタンです。
     */
    protected BaseSpinner funSpinner = null;
    /**
     * 分のラベルです。
     */
    protected BaseLabel funLabel = null;
    /**
     * 通知端末のラベルです。
     */
    protected BaseLabel suuchitanmatsuLabel = null;
    /**
     * 通知端末のコンボボックスです。
     */
    protected BaseComboBox tsuuchitanmatsuComboBox = null;
    /**
     * 入力エリアのDocumentListenerです。
     */
    protected NoticeInfoDocumentListener docListener = new NoticeInfoDocumentListener();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL 簡易しきい値作成ウィザード画面持ち回データ
     */
    public KanniThrhldWizNoticeInfoSetupPanel(AbstractWizardFrame newWizCL) {
        super(newWizCL);
        //画面実装
        initPanel();
    }
    /**
     * <p>[概 要] 画面実装を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initPanel() {
        this.setBounds(200, 40, 6017, 540 - 180);
        this.setLayout(null);
        kanishikichimeiLabel = new BaseLabel();
        kanishikichimeiLabel.setBounds(10, 10, 105, 20);
        kanishikichimeiLabel.setText("簡易しきい値名：");
        kanishikichimeiMemoLabel = new BaseLabel();
        kanishikichimeiMemoLabel.setBounds(10, 25, 50, 20);
        kanishikichimeiMemoLabel.setText("(必須)");
        this.add(kanishikichimeiLabel, null);
        this.add(kanishikichimeiMemoLabel, null);
        this.add(getKanishikichiMnTextField());
        renrakusakiLabel = new BaseLabel();
        renrakusakiLabel.setText("連絡先：");
        renrakusakiLabel.setBounds(10, 45, 80, 20);
        renrakusakiMemoLabel = new BaseLabel();
        renrakusakiMemoLabel.setText("(必須)");
        renrakusakiMemoLabel.setBounds(10, 60, 50, 20);
        this.add(renrakusakiLabel, null);
        this.add(renrakusakiMemoLabel, null);
        this.add(getRenrakusakiTextField());
        tsuuchiLabel = new BaseLabel("通知内容：");
        tsuuchiMemoLabel = new BaseLabel("(必須)");
        tsuuchiLabel.setBounds(10, 80, 80, 20);
        tsuuchiMemoLabel.setBounds(10, 95, 50, 20);
        this.add(tsuuchiLabel, null);
        this.add(tsuuchiMemoLabel, null);
        this.add(getTsuuchiTextArea(), null);
        huuryouyoteiLabel = new BaseLabel("終了予定：");
        shuuryouyoteiMenoLabel = new BaseLabel("(必須)");
        huuryouyoteiLabel.setBounds(10, 175 + 95, 80, 20);
        shuuryouyoteiMenoLabel.setBounds(10, 190 + 95, 50, 20);
        this.add(huuryouyoteiLabel, null);
        this.add(shuuryouyoteiMenoLabel, null);
        this.add(getShuuryouyoteiCalendar());
        this.add(getJikanSpinner());
        this.add(getJikanLabel());
        this.add(getFunSpinner());
        this.add(getFunLabel());
        this.add(getSuuchitanmatsuLabel());
        this.add(getTsuuchitanmatsuComboBox());
        BaseLabel temp = new BaseLabel("(必須)");
        temp.setBounds(10, 225 + 95, 80, 20);
        this.add(temp, null);
        temp = new BaseLabel("です");
        temp.setBounds(280, 210 + 95, 50, 20);
        this.add(temp, null);
    }

    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
        //chkFlgです。
        boolean chkFlg = true;
        //簡易しきい値名です。
        String kanishikichimei;
        //連絡先です。
        String renrakusen;
        //通知内容
        String tasuuchi;
        //終了予定
        String shuuryouyotei;

        //簡易しきい値名チェック
        kanishikichimei = getKanishikichiMnTextField().getText();
        if (kanishikichimei == null || kanishikichimei.length() == 0) {
            //簡易しきい値名未入力の場合
            chkFlg = false;
        }

        //連絡先チェック
        renrakusen = getRenrakusakiTextField().getText();
        if (renrakusen == null || renrakusen.length() == 0) {
            //連絡先未入力の場合
            chkFlg = false;
        }

        //通知内容チェック
        tasuuchi = getTsuuchiTextArea().getText();
        if (tasuuchi == null || tasuuchi.length() == 0) {
            //連絡先未入力の場合
            chkFlg = false;
        }

        //終了予定チェック
        shuuryouyotei = getShuuryouyoteiCalendar().getDateTxtFld().getText();
        if (shuuryouyotei == null || shuuryouyotei.length() == 0) {
            //終了予定未入力の場合
            chkFlg = false;
        }

        //「次へ」設定
        if (chkFlg) {
            wizCL.enableNextButton();
        } else {
            wizCL.disableNextButton();
        }
        //「戻る」は選択可能を設定
        wizCL.disablePreviewButton();
        //「登録」は選択不可能設定
        wizCL.disableRegisterButton();

    }


    /**
     * <p>[概 要] 簡易しきい値名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値名
     */
    protected BaseTextField getKanishikichiMnTextField() {
        if (kanishikichiMnTextField == null) {
            kanishikichiMnTextField = new BaseTextField();
            kanishikichiMnTextField.setBounds(106, 10, 188, 20);
            kanishikichiMnTextField.setDocument(new SingleKanaNoinputPlainDocument(30, false));
            // 簡易しきい値名テキストフィールドへDocumentListenerの追加
            kanishikichiMnTextField.getDocument().addDocumentListener(docListener);
        }
        return kanishikichiMnTextField;
    }

    /**
     * <p>[概 要] 連絡先を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先
     */
    protected BaseTextField getRenrakusakiTextField() {
        if (renrakusakiTextField == null) {
            renrakusakiTextField = new BaseTextField();
            renrakusakiTextField.setBounds(106, 45, 605 + 21, 20);
            renrakusakiTextField.setDocument(new SingleKanaNoinputPlainDocument(100, false));
            // 連絡先テキストフィールドへDocumentListenerの追加
            renrakusakiTextField.getDocument().addDocumentListener(docListener);

        }
        return renrakusakiTextField;
    }

    /**
     * <p>[概 要] 通知内容のテキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容のテキストエリア
     */
    protected BaseTextArea getTsuuchiTextArea() {
        if (tsuuchiTextArea == null) {
            tsuuchiTextArea = new BaseTextArea();
            tsuuchiTextArea.setBounds(106, 80, 605 + 21, 175);
            tsuuchiTextArea.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            tsuuchiTextArea.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            tsuuchiTextArea.getTextArea().setDocument(new SingleKanaNoinputPlainDocument(1000, false));
            // 通知内容テキストエリアへDocumentListenerの追加
            tsuuchiTextArea.getTextArea().getDocument().addDocumentListener(docListener);

        }
        return tsuuchiTextArea;
    }

    /**
     * <p>[概 要] 終了予定のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了予定のテキストフィールド
     */
    protected BaseCalendarPanel getShuuryouyoteiCalendar() {
        if (shuuryouyoteiCalendar == null) {
            shuuryouyoteiCalendar = new BaseCalendarPanel();
            shuuryouyoteiCalendar.setLocation(103, 175 + 95);
            // 終了予定テキストフィールドへDocumentListenerの追加
            shuuryouyoteiCalendar.getDateTxtFld().getDocument().addDocumentListener(docListener);
        }
        return shuuryouyoteiCalendar;
    }

    /**
     * <p>[概 要] 分のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分のラベル
     */
    protected BaseLabel getFunLabel() {
        if (funLabel == null) {

            // CW32-0409 SI修正開始
            // funLabel = new BaseLabel("分 です");
            funLabel = new BaseLabel("分です");
            // CW32-0409 SI修正終了

            funLabel.setBounds(395, 175 + 95, 100, 25);
        }
        return funLabel;
    }

    /**
     * <p>[概 要] 分のスピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分のスピンボタン
     */
    protected BaseSpinner getFunSpinner() {
        if (funSpinner == null) {
            funSpinner = new BaseSpinner();
            funSpinner.setBounds(345, 175  + 95, 45, 25);
            funSpinner.setDefinition(0, 0, 59, 1, "#00");
            funSpinner.setSize(45, 25);
        }
        return funSpinner;
    }

    /**
     * <p>[概 要] 時間のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間のラベル
     */
    protected BaseLabel getJikanLabel() {
        if (jikanLabel == null) {
            jikanLabel = new BaseLabel("時");
            jikanLabel.setBounds(328, 175  + 95, 12, 25);
        }
        return jikanLabel;
    }

    /**
     * <p>[概 要] 時間のスピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間のスピンボタン
     */
    protected BaseSpinner getJikanSpinner() {
        if (jikanSpinner == null) {
            jikanSpinner = new BaseSpinner();
            jikanSpinner.setBounds(278, 175  + 95, 45, 25);
            jikanSpinner.setDefinition(0, 0, 23, 1, "#00");
            jikanSpinner.setSize(45, 25);
        }
        return jikanSpinner;
    }

    /**
     * <p>[概 要] 通知端末のコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末のコンボボックス
     */
    protected BaseComboBox getTsuuchitanmatsuComboBox() {
        if (tsuuchitanmatsuComboBox == null) {
            tsuuchitanmatsuComboBox = new BaseComboBox();
            tsuuchitanmatsuComboBox.setBounds(99, 210 + 95, 170, 20);
            Vector temp = new Vector();
            BaseComboBoxItem item;
            item = new BaseComboBoxItem("監視端末", String.valueOf(TermTuchiConstants.MONITORING));
            temp.add(item);
            item = new BaseComboBoxItem("統制措置者端末", String.valueOf(TermTuchiConstants.CONTROL));
            temp.add(item);

            // CW32-0409 SI修正開始
            // item = new BaseComboBoxItem("監視端末と統制搭置者端末", String.valueOf(TermTuchiConstants.MONITORING_CONTROL));
            item = new BaseComboBoxItem("監視端末と統制措置者端末", String.valueOf(TermTuchiConstants.MONITORING_CONTROL));
            // CW32-0409 SI修正終了

            temp.add(item);
            ComboBoxModel cbm = new DefaultComboBoxModel(temp);
            tsuuchitanmatsuComboBox.setModel(cbm);
            NoticeInfoListDataListener listener = new NoticeInfoListDataListener();
            cbm.addListDataListener(listener);
            // デフォルト
            tsuuchitanmatsuComboBox.setSelectedIndex(0);
            tsuuchitanmatsuComboBox.setMaximumRowCount(20);
        }
        return tsuuchitanmatsuComboBox;
    }

    /**
     * <p>[概 要] 通知端末のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 通知端末のラベル
     */
    protected BaseLabel getSuuchitanmatsuLabel() {
        if (suuchitanmatsuLabel == null) {
            suuchitanmatsuLabel = new BaseLabel("通知する端末は");
            suuchitanmatsuLabel.setBounds(10, 210 + 95, 100, 20);
        }
        return suuchitanmatsuLabel;
    }
    /**
     * <p>[概 要] コンボボックス内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class NoticeInfoListDataListener implements ListDataListener {

        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void contentsChanged(ListDataEvent newE) {
            //通知端末を更新するの場合
            if (newE.getSource().equals(getTsuuchitanmatsuComboBox().getModel())) {
                chkPanel();
            }
        }

        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void intervalAdded(ListDataEvent newE) {
        }

        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void intervalRemoved(ListDataEvent newE) {
        }
    }

    /**
     * <p>[概 要] 終了予定日時チェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * @return 終了予定日時チェック結果
     */
    private boolean chkShuuryouyotei() {
        boolean result = false;

        // III-V1-4 修正行
        //DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss", Locale.JAPAN);
        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.JAPAN);
        String dateString = getShuuryouyoteiCalendar().getDate();
        dateString = dateString + " " + getJikanSpinner().getValue();
        dateString = dateString + ":" + getFunSpinner().getValue();
        dateString = dateString + ":00";
        dateFormat.setLenient(false);

        Date now = new GregorianCalendar().getTime();
        try {
            result = dateFormat.parse(dateString).after(now);
        } catch (ParseException e) {
            result = false;
        }
      return result;
   }


    /**
     * <p>[概 要] テキストフィールド内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class NoticeInfoDocumentListener implements DocumentListener {

        /**
         * <p>[概 要] テキストフィールド内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void changedUpdate(DocumentEvent newE) {
        }

        /**
         * <p>[概 要] テキストフィールド内容追加処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void insertUpdate(DocumentEvent newE) {
            chkPanel();
        }

        /**
         * <p>[概 要] テキストフィールド内容削除処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void removeUpdate(DocumentEvent newE) {
            Component ownerTextField = null;
            //簡易しきい値名を更新の場合
            if (newE.getDocument().equals(getKanishikichiMnTextField().getDocument())) {
                ownerTextField = getKanishikichiMnTextField();
            }
            //連絡先を更新するの場合
            if (newE.getDocument().equals(getRenrakusakiTextField().getDocument())) {
                ownerTextField = getRenrakusakiTextField();
            }
            //通知内容を更新するの場合
            if (newE.getDocument().equals(getTsuuchiTextArea().getTextArea().getDocument())) {
                ownerTextField = getTsuuchiTextArea().getTextArea();
            }
            //終了予定を更新するの場合
            if (newE.getDocument().equals(getShuuryouyoteiCalendar().getDateTxtFld().getDocument())) {
                ownerTextField = getShuuryouyoteiCalendar().getDateTxtFld();
             }
            if (ownerTextField != null && ownerTextField.isFocusOwner()) {
                chkPanel();
            }
        }
     }

    /**
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setCarryData() {
        // 簡易しきい値名称
        getKanniThrhldWizCLBO().getEnData().setKanniShikiiNm(getKanishikichiMnTextField().getText());
        // 連絡先
        getKanniThrhldWizCLBO().getEnData().setRenrakuNm(getRenrakusakiTextField().getText());
        // 通知内容
        getKanniThrhldWizCLBO().getEnData().setTuchiNm(getTsuuchiTextArea().getText());

        // III-V1-4 修正行
        //DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss", Locale.JAPAN);
        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.JAPAN);
        String dateString = getShuuryouyoteiCalendar().getDate();
        dateString = dateString + " " + getJikanSpinner().getValue();
        dateString = dateString + ":" + getFunSpinner().getValue();
        dateString = dateString + ":00";
        dateFormat.setLenient(false);
        Date timeDate = null;
        try {
            timeDate = dateFormat.parse(dateString);
        } catch (ParseException e) {
            // 何もしない
        }
        // 終了予定日時
        Timestamp endYtiTime = new Timestamp(timeDate.getTime());
        getKanniThrhldWizCLBO().getEnData().setEndYtiTime(endYtiTime);
        // 通知端末種別CD
        int termTuchi = Integer.parseInt(getTsuuchitanmatsuComboBox().getSelectedCode());
        getKanniThrhldWizCLBO().getEnData().setTermTuchi(termTuchi);
        // 通知端末
        getKanniThrhldWizCLBO().setTermTuchi(
                getTsuuchitanmatsuComboBox().getBaseComboBoxItemAt(
                        getTsuuchitanmatsuComboBox().getSelectedIndex())
                        .toString());
    }

    /**
     * <p>[概 要] 「次へ」ボタン押下時、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws NumberFormatException チェックエラー
     */
    public void nextBtnActionPerfomced() throws NumberFormatException {
        // 終了予定日時チェック
        if (!chkShuuryouyotei()) {
            // ッセージ種別：W、メッセージＩＤ：MK07003のダイアログを画面中央にモーダル表示する
            // 処理結果異常（正常以外）の場合
            BaseDialog dialog = null;
            // 返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
            dialog = BaseDialog.createDialog(wizCL,
                                             wizCL.getFunctionName(),
                                             null,
                                             DialogConstants.BUTTON_KIND_OK,
                                             DialogConstants.MESSAGE_KIND_WARNING,
                                             "CM07003");
            dialog.showDialog();
            throw new NumberFormatException();
        }
        setCarryData();
        getKanniThrhldWizCLBO().setTransitionEvent(true);
    }


    /**
     * <p>[概 要] パネル表示の場合、ボタン選択可能を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void dispPanel() {
        // title設定する
        wizCL.getHead1Label().setText("簡易しきい値の通知情報を設定します");
        wizCL.getHead1Label().setForeground(ScreenColorConstants.CHAR_BASE);
        wizCL.getHead2Label().setText("");
        // 初期表示の時
        if (initFlg) {
            // 終了予定日時
            Timestamp endYtiTime = getKanniThrhldWizCLBO().getEnData().getEndYtiTime();
            Calendar cale = Calendar.getInstance();
            cale.setTime(endYtiTime);
            DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.JAPAN);
            StringBuffer timeString = new StringBuffer();
            timeString.append(String.valueOf(dateFormat.format(endYtiTime)));
            // 日付
            getShuuryouyoteiCalendar().setDate(timeString.toString());
            // 時
            getJikanSpinner().setValue(new Integer(cale.get(Calendar.HOUR_OF_DAY)));
            // 分
            getFunSpinner().setValue(new Integer(cale.get(Calendar.MINUTE)));
            if (getKanniThrhldWizCLBO().getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE
                    || getKanniThrhldWizCLBO().getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_ALARM_NOTICE_RESETUP) {
                // 簡易しきい値名称
                getKanishikichiMnTextField().setText(getKanniThrhldWizCLBO().getEnData().getKanniShikiiNm());
                getKanishikichiMnTextField().setCaretPosition(0);
                // 連絡先
                getRenrakusakiTextField().setText(getKanniThrhldWizCLBO().getEnData().getRenrakuNm());
                // 通知内容
                getTsuuchiTextArea().setText(getKanniThrhldWizCLBO().getEnData().getTuchiNm());
                // 通知端末
                int index = 0;
                for (int i = 0; i < getTsuuchitanmatsuComboBox().getModel()
                        .getSize(); i++) {
                    int termTuchi = Integer
                            .parseInt((getTsuuchitanmatsuComboBox()
                                    .getBaseComboBoxItemAt(i)).getCode());
                    if (getKanniThrhldWizCLBO().getEnData().getTermTuchi() == termTuchi) {
                        index = i;
                        break;
                    }
                }
                getTsuuchitanmatsuComboBox().setSelectedIndex(index);
            }
        }
        chkPanel();
        setFocusControl();
        initFlg = false;
    }

    /**
     * <p>[概 要] フォーカス移動順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setFocusControl() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 簡易しきい値名
        order.addOrderComponent(getKanishikichiMnTextField());
        // 連絡先
        order.addOrderComponent(getRenrakusakiTextField());
        // 通知内容
        order.addOrderComponent(getTsuuchiTextArea().getTextArea());
        // 終了予定日付
        order.addOrderComponent(getShuuryouyoteiCalendar().getDateTxtFld());
        // 日付ボタン
        order.addOrderComponent(getShuuryouyoteiCalendar().getCalendarBtn());
        // 時間のスピンボタン
        order.addOrderComponent(((JSpinner.NumberEditor)getJikanSpinner().getEditor()).getTextField());
        // 分のスピンボタン
        order.addOrderComponent(((JSpinner.NumberEditor)getFunSpinner().getEditor()).getTextField());
        // 通知端末のコンボボックス
        order.addOrderComponent(getTsuuchitanmatsuComboBox());
        // キャンセル
        order.addOrderComponent(wizCL.getCancelButton());
        // 戻るボタン
        order.addOrderComponent(wizCL.getPreviewButton());
        // 次へボタン
        order.addOrderComponent(wizCL.getNextButton());
        // 登録ボタン
        order.addOrderComponent(wizCL.getRegisterButton());
        wizCL.setFocusTraversalPolicy(order);
        // デフォルトフォーカス設定
        getKanishikichiMnTextField().requestFocus();
    }

    /**
     * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void previewActionPerfomced() {
        getKanniThrhldWizCLBO().setTransitionEvent(false);
    }


    /**
     * <p>[概 要] コンボ・一覧リスト取得後、画面実装。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage コンボ・一覧リスト取得結果BO
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {
    }
    /**
     * <p>[概 要] 画面持ち回りデータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return kanniThrhldWizCLBO を戻します。
     */
    protected KanniThrhldWizCLBO getKanniThrhldWizCLBO() {
        return ((KanniThrhldWizCL)wizCL).getKanniThrhldWizCLBO();
    }
}

/*
 * $Log: KanniThrhldWizNoticeInfoSetupPanel.java,v $
 * Revision 1.2  2017/07/06 08:46:38  t.tagashira
 * 時刻のフォーマットを修正
 *
 */
