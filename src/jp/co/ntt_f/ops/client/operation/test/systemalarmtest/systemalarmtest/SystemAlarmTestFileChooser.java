package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileFilter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.event.MouseInputAdapter;

import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 修正開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 修正終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCSelectAdapter;
//import com.klg.jclass.table.JCSelectEvent;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] システム警報試験ファイル選択画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, JClass 6.3</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>[履 歴] 2026/02/26 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 * @author 2026/02/26 竹村 昇丸 IV-V1-2-1 削除
 */
final class SystemAlarmTestFileChooser extends AbstractDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestFileChooser.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 拡張子です。
     */
    public static final String EXTENSION = ".csv";

    /**
     * テーブルです。
     */
    private BaseTable table = null;

    /**
     * パネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 開くボタンです。
     */
    private BaseButton openBtn = null;

    /**
     * キャンセルボタンです。
     */
    private BaseButton cancelBtn = null;

    /**
     * ファイルのパスです。
     */
    private String fileDir = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 呼び出し画面
     * @param newFileDir ファイルパス
     */
    SystemAlarmTestFileChooser(AbstractFrame newParentFrame, String newFileDir) {

        super(newParentFrame);
        fileDir = newFileDir;

        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

      //IV-V1-2-1 削除開始
//        // タイトル設定
//        setTitle("ファイル選択");
//        // サイズを設定
//        this.setSize(410, 306);
//        // 所有者の中心に表示位置を設定
//        this.setLocationRelativeTo(this.getParentFrame());
//        // ウィンドウリスナーを登録
//        this.addWindowListener(new DialogWindowAdapter());
//        // コンテントペインを設定
//        this.setContentPane(getMainPanel());
//
//        BaseFocusTraversalPolicy policy = new BaseFocusTraversalPolicy();
//        policy.addOrderComponent(getCancelButton());
//        policy.addOrderComponent(getOpenButton());
//        this.setFocusTraversalPolicy(policy);
      //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ファイル選択画面の初期情報を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームを使用不可能に設定します。</p>
     */
    public void showDialog() {

      //IV-V1-2-1 削除開始
//        // ファイルリスト取得
//        List fileList = getFileList();
//        int size = fileList.size();
//
//        if (size != 0) {
//
//            List tableList = new ArrayList(size);
//            BaseTableRow tableRow = null;
//
//            BaseCellStyle cellStyle1 = new BaseCellStyle();
//            BaseCellStyle cellStyle2 = new BaseCellStyle();
//
//            int line1 = JCTableEnum.BORDERSIDE_RIGHT;
//            int line2 = JCTableEnum.BORDERSIDE_LEFT;
//
//            cellStyle1.setCellBorderSides(line1);
//            cellStyle2.setCellBorderSides(line2);
//
//            cellStyle2.setHorizontalAlignment(JCTableEnum.CENTER);
//
//            for (int i = 0; i < size; i++) {
//
//                // ファイルの更新日時を取得
//                File file = (File) fileList.get(i);
//                String fileName = file.getName();
//                long time = file.lastModified();
//
//                // 更新日時のフォーマット(yyyy/mm/dd HH:mm:ss 形式)
//                SimpleDateFormat ff = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
//                String fileDate = ff.format(new Date(time));
//
//                // ファイル名と更新日時を行に設定
//                tableRow = new BaseTableRow(3);
//                tableRow.setValueAt(fileName, 0);
//                tableRow.setValueAt(fileDate, 1);
//                tableRow.setValueAt(file, 2);
//
//                // セルスタイル設定
//                tableRow.setCellStyleAt(cellStyle1, 0);
//                tableRow.setCellStyleAt(cellStyle2, 1);
//
//                // ファイル名をツールチップ設定
//                tableRow.addToolTipText(
//                        new JCCellRange(0, 0, 0, 0),
//                        createToolTipText(fileName));
//
//                // リストに行を追加
//                tableList.add(tableRow);
//            }
//            // テーブルに行追加
//            getTable().addTableRowGroups(tableList);
//        }
//        super.showDialog();
      //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 指定されたファイルパス直下にある、".csv" ファイルのファイルリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 拡張子の ".csv" は、大文字小文字を区別しません。</p>
     * @return List ファイルリスト
     */
    private List getFileList() {

      //IV-V1-2-1 変更開始
//        File file = new File(fileDir);
//        List fileList = new ArrayList();
//
//        if (file.isDirectory()) {
//
//            File[] fileArray = file.listFiles(new FileFilter() {
//               public boolean accept(File f) {
//                   return f.getName().toLowerCase().endsWith(EXTENSION);
//               }
//            });
//            fileList = Arrays.asList(fileArray);
//        }
//        return fileList;
      return null;
      //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
     * @param event アクションイベント
     */
    protected void buttonActionPerformed(ActionEvent event) {

      //IV-V1-2-1 削除開始
//        if (event.getSource() == openBtn) {
//
//            List rowList = table.getSelectedTableRowGroup();
//            IBaseTableRow tableRowGroup = (IBaseTableRow) rowList.get(0);
//            IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();
//            // callback
//            callBack(group);
//        }
//
//        // ファイル選択画面を終了
//        this.closeDialog();
      //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event ウインドウイベント
     */
    protected void closeActionPerformed(WindowEvent event) {

        // ファイル選択画面を終了
        //IV-V1-2-1 削除行
        //this.closeDialog();
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {

      //IV-V1-2-1 変更開始
//        if (mainPanel == null) {
//            mainPanel = new BasePanel();
//            mainPanel.setLayout(null);
//            mainPanel.add(getTable(), null);
//            mainPanel.add(getOpenButton(), null);
//            mainPanel.add(getCancelButton(), null);
//        }
//        return mainPanel;
      return null;
      //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 開くボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開くボタン
     */
    private BaseButton getOpenButton() {

      //IV-V1-2-1 変更開始
//        if (openBtn == null) {
//            openBtn = new BaseButton("開く");
//            openBtn.setLocation(135, 241);
//            openBtn.addActionListener(new DialogButtonAdapter(this));
//            // 開くボタンはデフォルトは非活性状態
//            openBtn.setEnabled(false);
//        }
//        return openBtn;
      return null;
      //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] キャンセルボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キャンセルボタン
     */
    private BaseButton getCancelButton() {

      //IV-V1-2-1 変更開始
//        if (cancelBtn == null) {
//            cancelBtn = new BaseButton("キャンセル");
//            cancelBtn.setLocation(265, 241);
//            cancelBtn.addActionListener(new DialogButtonAdapter(this));
//        }
//        return cancelBtn;
      return null;
      //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {

      //IV-V1-2-1 変更開始
//        if (table == null) {
//
//            table = new BaseTable();
//            table.setLocation(5, 5);
//            table.setSize(396, 231);
//            table.setVertSBDisplay(JCTableEnum.SCROLLBAR_ALWAYS);
//            table.setHorizSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
//            // セルタイプを設定
//            table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//            // 枠線
//            table.setBorder(BorderFactory.createEtchedBorder());
//
//            // カラムサイズ設定
//            int[] width = {248, 130, 0};
//
//            // カラムヘッダを生成
//            IBaseTableRowGroup header = createColumnHeader();
//
//            // テーブルにカラムヘッダーを設定
//            table.setColumnHeader(header, width);
//
//            // テーブルにリスナ追加
//            SystemAlarmTestFileChooserMouseInputAdapter mouseInputAdapter =
//                new SystemAlarmTestFileChooserMouseInputAdapter();
//            table.addMouseListener(mouseInputAdapter);
//
//            SystemAlarmTestFileChooserJCSelectAdapter selectAdapter =
//                new SystemAlarmTestFileChooserJCSelectAdapter();
//            table.addSelectListener(selectAdapter);
//        }
//        return table;
      return null;
      //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ファイル選択ダイアログのコールバック関数です。</p>
     * <p>[詳 細] 呼び出し元へ選択されたファイルのオブジェクトを返却します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroup 選択された行グループ
     */
    private void callBack(IBaseTableRowGroup rowGroup) {

      //IV-V1-2-1 削除開始
//        File file = (File) rowGroup.getTableRow(0).getValueAt(2);
//
//        // コールバック関数を実装していない場合は何もせず終了
//        if (this.getParentFrame() instanceof ISystemAlarmTestFileChooserCallBack) {
//            ((ISystemAlarmTestFileChooserCallBack) this.getParentFrame()).fileChooserCallBack(file);
//        }
//        this.closeDialog();
      //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] カラムヘッダを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラムヘッダ
     */
    private static IBaseTableRowGroup createColumnHeader() {

      //IV-V1-2-1 変更開始
//        BaseTableRow row = new BaseTableRow(3);
//
//        //カラムヘッダ行のセルスタイルの設定
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        // 編集不可を設定
//        cellStyle.setEditable(false);
//        // ボーダーサイドを生成
//        int cellBorderSide = 0;
//        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_ALL;
//        // セルスタイルにセルボーダーを設定
//        cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
//        // セルスタイルにセルボーダーサイドを設定
//        cellStyle.setCellBorderSides(cellBorderSide);
//        cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//        row.setValueAt("ファイル名", 0);
//        row.setValueAt("更新日時", 1);
//
//        row.setCellStyleAt(cellStyle, 0);
//        row.setCellStyleAt(cellStyle, 1);
//        return row;
      return null;
      //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ファイル名ツールチップテキストを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fileName ファイル名
     * @return ファイル名ツールチップテキスト
     */
    private String createToolTipText(String fileName) {

      //IV-V1-2-1 変更開始
//        StringBuffer tooltipText = new StringBuffer();
//
//        tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
//        tooltipText.append(fileName);
//        tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
//
//        return tooltipText.toString();
      return null;
      //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] システム警報試験ファイル選択ダイアログ「テーブル」マウスアダプタです。</p>
     * <p>[詳 細] システム警報試験ファイル選択ダイアログの「テーブル」がマウスでダブルクリックされた場合に
     *            「開く」ボタンと同じ動作をします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2007/11/08 v3-56 新規</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/11/08 原口 雅則 初版
     */
    private class SystemAlarmTestFileChooserMouseInputAdapter extends MouseInputAdapter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SystemAlarmTestFileChooser.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event マウスイベント
         */
        public void mousePressed(MouseEvent event) {

          //IV-V1-2-1 削除開始
//            if (event.getButton() == MouseEvent.BUTTON1 && event.getClickCount() == 2) {
//                // 左ボタンのダブルクリックの場合
//
//                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
//                JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
//                int cpRow = cp.row;
//                int cpColumn = cp.column;
//                if ((JCTableEnum.NOTFOUND == cpRow) || (JCTableEnum.NOTFOUND == cpColumn)) {
//                    return;
//                }
//                // テーブルからデータソースを取得
//                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
//                // マウスでクリックされたテーブル行のインスタンスを取得
//                IBaseTableRow tableRowGroup = tableDataModel.getTableRow(cpRow);
//                // 行が所属する行グループを取得
//                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();
//
//                // callback
//                callBack(group);
          //IV-V1-2-1 削除終了
            }
        }
    }

    /**
     * <p>[概 要] システム警報試験ファイル選択ダイアログ「テーブル」選択アダプタです。</p>
     * <p>[詳 細] システム警報試験ファイル選択ダイアログの「テーブル」で選択状態が変更された場合、
     *            テーブルの行が選択されていなければ開くボタンを非活性に変更します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2007/11/08 v3-56 新規</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/11/08 原口 雅則 初版
     */
    //IV-V1-2-1 削除開始
//    private class SystemAlarmTestFileChooserJCSelectAdapter extends JCSelectAdapter {
//
//        /**
//         * <p>[概 要] テーブル上で選択イベントが発生すると呼び出されます。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param event 選択イベント
//         */
//        public void select(JCSelectEvent event) {
//
//            if (event.getAction() == JCSelectEvent.DESELECT) {
//                // 選択解除された場合
//
//                if (table.getSelectedTableRowGroup().size() == 0) {
//
//                    // 開くボタンを非活性にする
//                    openBtn.setEnabled(false);
//                }
//
//            } else if (event.getAction() == JCSelectEvent.ADD) {
//                // 選択された場合
//
//                // 開くボタンを活性にする
//                openBtn.setEnabled(true);
//            }
//        }
//    }
//}
    //IV-V1-2-1 削除終了

/*
 * $Log: SystemAlarmTestFileChooser.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
