package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.util.Calendar;
import java.awt.BorderLayout;
import java.time.LocalDate;
import java.awt.Dimension;
import javax.swing.JFormattedTextField;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;

/**
 * <p>[概 要] カレンダー作成する</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>[履 歴] 2026/02/10 松山勝彦 IV-V1-2-1新規
 * @author 2026/02/10 松山勝彦 IV-V1-2-1 初版
 */
public class DateTimeChooser extends JPanel{
    private JTable table;
    private JSpinner yearSpinner;
    private JSpinner monthSpinner;
    private DefaultTableModel model;
    private LocalDate first;
    private Object[][] data;
    private CalendarTable calendarTable;
    private Calendar cal;
    private int year;
    private int month;
    //月スピナーの横幅を設定するための定数
    private static final int MON_COL = 5;
    //年スピナーの横幅を設定するための定数
    private static final int YEAR_COL = 5;
    //年スピナーの最小年数の定数
    private static final int YEAR_MIN = 1900;
    //年スピナーの最大年数の定数
    private static final int YEAR_MAX = 2100;
    //スピナーの加算定数
    private static final int STEP_SIZE = 1;
    //月スピナーの最小年数の定数
    private static final int MONTH_MIN = 1;
    //月スピナーの最大年数の定数
    private static final int MONTH_MAX = 12;
    //テーブルモデルの行数の定数
    private static final int MODEL_ROW = 0;
    //テーブルモデルの列数の定数
    private static final int MODEL_COL = 7;
    //セルの高さの定数
    private static final int ROW_HEIGHT = 25;
    //JScrollPaneのサイズ横幅の定数
    private static final int JSCROLL_WIDHT = 180;
    //JScrollPaneのサイズ縦幅の定数
    private static final int JSCROLL_HEIGT = 150;
    //最初に表示される月の定数
    private static final int DAY_OF_MONTH = 1;
    //セル単位の選択を有効にするかの定数
    private static final boolean CELL_SELECTION_ENABLED = true;
    //行単位の選択を有効にするかの定数
    private static final boolean ROW_SELECTION_ENABLED = false;
    //列単位の選択を有効にするかの定数
    private static final boolean COL_SELECTION_ENABLED = false;
    //グリッドの表示を有効にするかの定数
    private static final boolean SHOWGRID_ENABLED = false;

    /**
    * <p>[概 要] コンストラクタ。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    *
    */
  
    public DateTimeChooser() {
        setLayout(new BorderLayout());
        year = Calendar.getInstance().get(Calendar.YEAR);
        month = Calendar.getInstance().get(Calendar.MONTH) + 1;
        // 年スピナーの作成
        yearSpinner = new JSpinner(
            new SpinnerNumberModel(year, YEAR_MIN, YEAR_MAX, STEP_SIZE)
        );
        //スピナーのフォーマットを設定する
        JSpinner.NumberEditor yeareditor = new JSpinner.NumberEditor(yearSpinner, "0") ;
        yeareditor.getTextField().setColumns(YEAR_COL); 
        yearSpinner.setEditor(yeareditor);
        // 月スピナーの作成
        monthSpinner = new JSpinner(
            new SpinnerNumberModel(month, MONTH_MIN, MONTH_MAX, STEP_SIZE)
        );
        JSpinner.NumberEditor montheditor =(JSpinner.NumberEditor) monthSpinner.getEditor();
        //スピナーのフォーマットを設定する
        montheditor = new JSpinner.NumberEditor(monthSpinner, "0'月'");
        //スピナーの横幅を設定する
        montheditor.getTextField().setColumns(MON_COL);
        monthSpinner.setEditor(montheditor);
        //スピナーの文字位置を設定する。
        alignSpinnerLeft(yearSpinner);
        alignSpinnerLeft(monthSpinner);
        //パネルを作成しスピナーを登録する。
        JPanel top = new JPanel();
        top.add(yearSpinner);
        top.add(monthSpinner);
        add(top, BorderLayout.NORTH);

        //デーブルモデルを作成
        model = new DefaultTableModel(MODEL_ROW, MODEL_COL){
            //セル編集を禁止にする
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;  
            }
        };
        //曜日ラベルを設定
        String[] youbi = {"日","月","火","水","木","金","土"};
        model.setColumnIdentifiers(youbi);
        //最初に表示される年月をスピナーから取得
        first = LocalDate.of((int)yearSpinner.getValue(), (int)monthSpinner.getValue(), DAY_OF_MONTH);
        // カレンダー部分を作成
        calendarTable= new CalendarTable();
        data = calendarTable.createCalendarData(first);
        for (Object[] row : data) {
            model.addRow(row);
        }
        //テーブルの見た目を設定する
        table = new JTable(model);
        //フォーカスの設定
        table.setFocusable(true);
        table.requestFocusInWindow();
        //セルの高さ
        table.setRowHeight(ROW_HEIGHT);
        //グリッドの非表示
        table.setShowGrid(SHOWGRID_ENABLED);
        //セル選択時の挙動
        table.setCellSelectionEnabled(CELL_SELECTION_ENABLED);
        table.setRowSelectionAllowed(ROW_SELECTION_ENABLED);
        table.setColumnSelectionAllowed(COL_SELECTION_ENABLED);
        //テーブルの背景色
        table.setBackground(getBackground());
        //セルのレイアウト設定
        table.setDefaultRenderer(Object.class, new CalendarRenderer());
        //JScrollPaneのサイズ
        table.setPreferredScrollableViewportSize(new Dimension(JSCROLL_WIDHT, JSCROLL_HEIGT));
        add(new JScrollPane(table), BorderLayout.CENTER);

        // スピナー変更処理 
        ChangeListener listener = e -> {
            int rowcount = 0;      
            year = (int) yearSpinner.getValue();
            month = (int) monthSpinner.getValue();
            first = LocalDate.of(year,month, DAY_OF_MONTH);
            data = calendarTable.createCalendarData(first);
            model.setRowCount(rowcount);
            for (Object[] row : data) {
                model.addRow(row);
            }
            revalidate();
            repaint();
        };
        yearSpinner.addChangeListener(listener);
        monthSpinner.addChangeListener(listener);
    }
  
    /**
    * <p>[概 要] スピナーの文字位置を設定する。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */

    private void alignSpinnerLeft(JSpinner spinner) {
        JFormattedTextField tf = ((JSpinner.DefaultEditor) spinner.getEditor()).getTextField();
        tf.setHorizontalAlignment(SwingConstants.LEFT);
    }

    /**
     * <p>[概 要] テーブルを取得する</p>
    * <p>[詳 細] 特にありません</p>
    * <p>[備 考] 特にありません </p>
    *
    * @return テーブル
    */

    public  JTable getJtable(){
        return table;
    }

    /**
     * <p>[概 要] 日付を格納する</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     *
     * @param c 日付
     */

    public void setValue(Calendar c) {
        cal = c;
        
    }

    /**
     * <p>[概 要] 日付を取得する</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません </p>
     *
     * @return Calendar 日付
     */
    
    public Calendar getValue() {
        return cal;
    }

    /**
     * <p>[概 要] レイアウトの更新を行い描画を実施。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param show
     */

    public void setShowTimeComponent() {
        revalidate();
        repaint();
    }

    /**
     * <p>[概 要] 年スピナーの値を取得する</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません </p>
     *
     * @return 年スピナーの値
     */
    public int getYearSpinnerValue() {
        return (int) yearSpinner.getValue();
    }
    /**
     * <p>[概 要] 年スピナーの値を設定する</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません </p>
     *
     * @return 年スピナーの値
     */

    public void setYearSpinnerValue(int year) {
        yearSpinner.setValue(year);
    }

    /**
     * <p>[概 要] 月スピナーの値を取得する</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません </p>
     *
     * @return 月スピナーの値
     */
    public int getMonthSpinnerValue() {
        return (int) monthSpinner.getValue();
    }

    /**
     * <p>[概 要] 月スピナーの値を設定する</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません </p>
     *
     * @return 月スピナーの値
     */

    public void setMonthSpinnerValue(int month) {
        monthSpinner.setValue(month);
    }
}
