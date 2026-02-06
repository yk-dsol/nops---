package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
// v3_1-56 追加開始
import java.awt.event.MouseEvent;
// v3_1-56 追加終了
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFormattedTextField;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
// v3_1-56 追加開始
import javax.swing.event.MouseInputAdapter;
// v3_1-56 追加終了
import javax.swing.text.DateFormatter;
import javax.swing.text.DefaultFormatterFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import com.klg.jclass.swing.DateTimeChooser;
import com.klg.jclass.swing.JCPopupCalendar;
import com.klg.jclass.util.calendar.DayTable;
import com.klg.jclass.util.calendar.JCCalendar;
import com.klg.jclass.util.swing.JCAlignLayout;
import com.klg.jclass.util.swing.JCBox;
import com.klg.jclass.util.swing.JCBrace;
import com.klg.jclass.util.swing.JCColumnLayout;

/**
 * <p>[概 要] 汎用カレンダーパネルです。</p>
 * <p>[詳 細] カレンダーダイアログを制御するパネルです。</p>
 * <p>[備 考] 日付テキストフィールド及びカレンダーボタンが付いています。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
 * <p>[履 歴] 2006/12/28 v2_2-52 変更
 *            2008/01/10 v3_1-56 変更</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/12/28 重井 真 v2_2-52 変更
 * @author 2008/01/10 井堀 亮佑 v3_1-56 変更
 */
public class BaseCalendarPanel extends BasePanel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseCalendarPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * カレンダーボタンの文字列です。
     */
    private static final String BUTTON_TEXT_CALENDAR = "日付";

    /**
     * キャンセルボタンの文字列です。
     */
    private static final String BUTTON_TEXT_CANCEL = "CANCEL";

    /**
     * OK ボタンの文字列です。
     */
    private static final String BUTTON_TEXT_OK = "OK";

    /**
     * デフォルトの幅です。
     */
    private static final int DEFAULT_WIDTH = 170;

    /**
     * デフォルトの高さです。
     */
    private static final int DEFAULT_HEIGHT = 30;

    /**
     * カレンダーダイアログのタイトルです。
     */
    private static final String DIALOG_TITLE = "日付選択画面";

    /**
     * カレンダーボタンです。
     */
    protected BaseButton calendarBtn;

    /**
     * カレンダーダイアログです。
     */
    protected BaseCalendarDialog calendarDialog;

    /**
     * 日付テキストフィールドです。
     */
    protected JFormattedTextField dateTxtFld;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseCalendarPanel() {

        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        JCAlignLayout mgr = new JCAlignLayout(2, 2, 0);
        this.setLayout(mgr);
        this.setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        this.setBackground(BaseColorConstants.BACK_WIDGETS);
        this.setForeground(BaseColorConstants.FORE_WIDGETS);
        this.add(getDateTxtFld());
        this.add(getCalendarBtn());
    }

    /**
     * <p>[概 要] 日付テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日付テキストフィールド
     */
    public JFormattedTextField getDateTxtFld() {

        if (dateTxtFld == null) {

            // 日付入力テキストフィールドの作成
            dateTxtFld = new JFormattedTextField();
            DateFormat df = JCPopupCalendar.getDefaultDateFormat(JCPopupCalendar.DATE,
                                                                 Locale.getDefault());
            DateFormatter formatter = new DateFormatter(df) {
                public Object stringToValue(String text) throws ParseException {
                    Object representation = super.stringToValue(text);
                    if (representation instanceof Date) {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime((Date) representation);
                        if (calendar.get(Calendar.YEAR) > 9999) {
                            throw new ParseException("invalid date format", -1);
                        }
                    }
                    return representation;
                 }
            };
            formatter.setValueClass(Date.class);
            DefaultFormatterFactory factory = new DefaultFormatterFactory(formatter);
            dateTxtFld.setFormatterFactory(factory);
            dateTxtFld.setColumns(8);
            dateTxtFld.setHorizontalAlignment(JTextField.CENTER);
            dateTxtFld.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
            dateTxtFld.setOpaque(true);
            dateTxtFld.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {

                    dateTxtFld.setCaretPosition(0);
                    // v3_1-56 追加開始
                    dateTxtFld.getInputContext().setCharacterSubsets(null);
                    // v3_1-56 追加終了

                }

                // v3_1-56 追加開始
                /**
                 * <p>[概 要] 日付入力フィールドがキーボードフォーカスを失うと呼び出されます。</p>
                 * <p>[詳 細] 特にありません。</p>
                 * <p>[備 考] 特にありません。</p>
                 * @param ev フォーカスイベント
                 */
                public void focusLost(FocusEvent ev) {
                    String str = "";
                    str = dateTxtFld.getText();
                    // 日付入力フィールドが未設定
                    if ((str == null)               // getText失敗時
                      || str.equals("")) {           // フィールド未設定
                        dateTxtFld.setValue(null);
                    }
                }
                // v3_1-56 追加終了

            });
        }
        return dateTxtFld;
    }

    /**
     * <p>[概 要] カレンダーボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カレンダーボタン
     */
    public BaseButton getCalendarBtn() {

        if (calendarBtn == null) {

            calendarBtn = new BaseButton(BUTTON_TEXT_CALENDAR);
            calendarBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // カレンダーボタン実行処理
                    calendarBtnActionPerformed(e);
                }
            });
        }
        return calendarBtn;
    }

    /**
     * <p>[概 要] カレンダーボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] カレンダーダイアログを生成して表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void calendarBtnActionPerformed(ActionEvent e) {

        if (calendarDialog == null) {

            calendarDialog = new BaseCalendarDialog();
        }

        //v2_2-52 追加開始
        // カレンダーダイアログの初期選択日付は、すでに日付入力フィールドに正しい
        // 日付が入力されていればその日付、そうでなければマシン日付とする
        Object o = null;

        try {
            o = dateTxtFld.getFormatter().stringToValue(dateTxtFld.getText());
        } catch (ParseException parseEx) {
            // falls through
        }

        Calendar c = null;

        if (o instanceof Calendar) {
            c = (Calendar)o;
        } else if (o instanceof Date) {
            c = Calendar.getInstance();
            c.setTime((Date)o);
        } else {
            c = Calendar.getInstance();
        }
        //v2_2-52 追加終了

        //v2_2-52 削除行
        //Calendar c = Calendar.getInstance();
        calendarDialog.dateTimeChooser.setValue(c);

        calendarDialog.pack();
        setDialogLocation();
        calendarDialog.setVisible(true);
    }

    /**
     * <p>[概 要] 日付入力テキストフィールドに設定された日付を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日付入力テキストフィールドに設定された日付
     */
    public String getDate() {

        return dateTxtFld.getText();
    }

    /**
     * <p>[概 要] 日付入力テキストフィールドに日付を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 日付
     */
    public void setDate(String date) {

        dateTxtFld.setText(date);
    }

    /**
     * <p>[概 要] カレンダーダイアログの位置を設定します。</p>
     * <p>[詳 細] カレンダーボタンの下に設定しています。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setDialogLocation() {

        Dimension editorSize = calendarDialog.getSize();
        Dimension calendarBtnSize = calendarBtn.getSize();
        Point calendarBtnLoc = calendarBtn.getLocationOnScreen();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        Point editorLoc = new Point(calendarBtnLoc.x - (editorSize.width - calendarBtnSize.width)
                        / 2, calendarBtnLoc.y + calendarBtn.getHeight());

        int buffer = 25;
        if ((editorLoc.x + editorSize.width) > screenSize.width - buffer) {

            editorLoc.x = screenSize.width - buffer - editorSize.width;
        }
        if (editorLoc.x < buffer) {

            editorLoc.x = buffer;
        }
        if ((editorLoc.y + editorSize.height) > screenSize.height - buffer) {

            editorLoc.y = screenSize.height - buffer - editorSize.height;
        }
        if (editorLoc.y < buffer) {

            editorLoc.y = buffer;
        }
        calendarDialog.setLocation(editorLoc);
    }

    /**
     * <p>[概 要] カレンダーダイアログです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 鎌田 佳代子
     */
    protected class BaseCalendarDialog extends JDialog {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BaseCalendarPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 日付選択です。
         */
        protected DateTimeChooser dateTimeChooser;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public BaseCalendarDialog() {

            super((Frame) SwingUtilities.getWindowAncestor(BaseCalendarPanel.this), DIALOG_TITLE, true);

            setSize(400, 200);
            setResizable(false);
            setLocationRelativeTo(dateTxtFld);
            Container container = getContentPane();
            container.setLayout(new JCColumnLayout(SwingConstants.CENTER));

            // カレンダーダイアログの作成
            dateTimeChooser = new DateTimeChooser();
            dateTimeChooser.setShowTimeComponent(false);

            // 土日を色表示
            JCCalendar specialDates = new JCCalendar();
            specialDates.addSpecialDate(new JCCalendar.DayOfWeek(0));
            specialDates.addSpecialDate(new JCCalendar.DayOfWeek(6));
            dateTimeChooser.setSpecialDates(specialDates);

            // テーブルにフォーカスが移らないように設定
            DayTable table = ((DayTable) dateTimeChooser.getDateChooser().getDayComponent());
            table.setFocusCycleRoot(false);
            table.setFocusable(false);
            ((JTable)(table.getViewport().getComponent(0))).setFocusTraversalPolicy(null);
            ((JTable)(table.getViewport().getComponent(0))).setFocusCycleRoot(false);
            ((JTable)(table.getViewport().getComponent(0))).setFocusable(false);

            // v3_1-56 追加開始
            ((JTable)(table.getViewport().getComponent(0))).addMouseListener(new MouseInputAdapter() {
                Calendar before_date;
                public void mouseClicked(MouseEvent me){
                    // シングルクリック（ダブルクリック1回目）
                    if (me.getClickCount()==1){
                        before_date = (Calendar) calendarDialog.dateTimeChooser.getValue();
                    }
                    // ダブルクリック
                    if (me.getClickCount()>=2){
                        Calendar c = (Calendar) calendarDialog.dateTimeChooser.getValue();
                      if (c.equals(before_date)){
                          dateTxtFld.setValue(c.getTime());
                          dispose();
                          (BaseCalendarPanel.this).repaint();
                      }
                    }
                }
            });
            // v3_1-56 追加終了

            container.add(dateTimeChooser);
            container.add(JCBrace.createVerticalBrace(5));

            container.add(createButtonPanel(this, BaseCalendarPanel.this));
            container.add(JCBrace.createVerticalBrace(10));
        }

        /**
         * <p>[概 要] ボタンパネルを作成して返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param dialog    カレンダーダイアログ
         * @param container 親コンテナ
         * @return 作成したボタンパネル
         */
        protected JPanel createButtonPanel(JDialog dialog, Container container) {

            JPanel panel = JCBox.createHorizontalBox();

            JButton okayButton = new JButton();
            okayButton.setText(BUTTON_TEXT_OK);
            okayButton.addActionListener(new OkayListener(dialog, container));

            JButton cancelButton = new JButton();
            cancelButton.setText(BUTTON_TEXT_CANCEL);
            cancelButton.addActionListener(new CancelListener(dialog, container));

            panel.add(okayButton);
            panel.add(JCBrace.createHorizontalBrace(10));
            panel.add(cancelButton);

            return panel;
        }
    }

    /**
     * <p>[概 要] キャンセルボタンのアクションイベントを受け取ります。</p>
     * <p>[詳 細] キャンセルボタンの押下時の処理を実装しています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 鎌田 佳代子
     */
    protected class CancelListener implements ActionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BaseCalendarPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * コンテナです。
         */
        protected Container container;

        /**
         * ダイアログです。
         */
        protected JDialog dialog;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDialog    カレンダーダイアログ
         * @param newContainer 親コンテナ
         */
        public CancelListener(JDialog newDialog, Container newContainer) {

            this.dialog = newDialog;
            this.container = newContainer;
        }

        /**
         * <p>[概 要] キャンセルボタンのアクションが発生すると呼び出されます。</p>
         * <p>[詳 細] カレンダーダイアログを破棄して親コンテナを再描画します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e アクションイベント
         */
        public void actionPerformed(ActionEvent e) {

            dialog.dispose();
            container.repaint();
        }
    }

    /**
     * <p>[概 要] OK ボタンのアクションイベントを受け取ります。</p>
     * <p>[詳 細] OK ボタンの押下時の処理を実装しています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 鎌田 佳代子
     */
    protected class OkayListener extends CancelListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BaseCalendarPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDialog    カレンダーダイアログ
         * @param newContainer 親コンテナ
         */
        public OkayListener(JDialog newDialog, Container newContainer) {

            super(newDialog, newContainer);
        }

        /**
         * <p>[概 要] OK ボタンのアクションが発生すると呼び出されます。</p>
         * <p>[詳 細] カレンダーダイアログで選択された日付をカレンダーパネルの
         *            日付入力テキストフィールドに設定します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e アクションイベント
         */
        public void actionPerformed(ActionEvent e) {

            Calendar c = (Calendar) calendarDialog.dateTimeChooser.getValue();
            dateTxtFld.setValue(c.getTime());
            super.actionPerformed(e);
        }
    }
}

/*
 * $Log: BaseCalendarPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */