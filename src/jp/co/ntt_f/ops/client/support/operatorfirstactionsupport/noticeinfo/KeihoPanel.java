package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;


import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.BaseJTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.JTableCellBorderFactory;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;

/**
 * <p>[概 要] アラーム通知機能で使用する警報テーブルクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/14 v3_2-35 新規。</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/14 方 頴慧 初版
 */

public class KeihoPanel extends AbstractTablePanel {

    /**
     * テーブルです
     */
    private BaseJTable table = null;

    /**
     * 特異情報マークです。
     */
    private static final ImageIcon IMAGE_ICON_UPDATE = new ImageIcon(
            ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR
                    + "tokui_mark_s.gif");
    /**
     * ツールチップに表示させる項目（特異情報有り）です。
     */
    private static final String TOUKUI_INFO = "特異情報有り";

    /**
     * カラム名称です。
     */
    private String[] columnNames =
           {"<HTML>&nbsp;県域<BR>&nbsp;サービスセンタ</HTML>",
            "<HTML>&nbsp;ビル<BR>&nbsp;フロア</HTML>", "", // ビル特異情報表示カラム
            " 設備・号器", "", // 装置特異情報表示カラム
            " 警報", "", // 警報特異情報表示カラム
            " 通知日時"};

    /**
     * データ切替テーブルのモデルです。
     */
    private KeihoListTableModel refFronttableModel;

    /**
     * データ切替テーブルのモデルです。
     */
    private KeihoListTableModel refBacktabletModel;

    /**
     * アラーム通知画面です。
     */
    private NoticeInfoCL noticeInfoCL = null;
    /**
     * アラーム通知画面です。
     */
    private int selectRow = -1;

    /**
     * <p>
     * [概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません。</p>
     * @param mouseAdapter マウスアダプタ
     * @param parentInfoCL 親フレーム
     */
    public KeihoPanel(NoticeInfoMouseAdapter mouseAdapter, NoticeInfoCL parentInfoCL) {
        super();
        this.noticeInfoCL = parentInfoCL;
        refFronttableModel = new KeihoListTableModel(columnNames);
        refBacktabletModel = new KeihoListTableModel(columnNames);
        table = new BaseJTable(refFronttableModel);
        table.setFocusable(true);

        this.add(table);
        this.setViewportView(table);

        super.setTable(table);
        // マウスアダプター設定
        table.addMouseListener(mouseAdapter);

        table.addMouseMotionListener(new MouseMotionListener() {

            public void mouseDragged(MouseEvent event) {
            }
            // 警報ペイン特異情報アイコン上の指マーク表示
            public void mouseMoved(MouseEvent event) {
                int col = table.columnAtPoint(event.getPoint());
                int row = table.rowAtPoint(event.getPoint());
                int cursorType = Cursor.getDefaultCursor().getType();
                if ((col == 2) || (col == 4) || (col == 6)) {
                    if (((Boolean)refFronttableModel.getValueAt(row, col)).booleanValue()) {
                        cursorType = Cursor.HAND_CURSOR;
                    }
                }
                table.setCursor(Cursor.getPredefinedCursor(cursorType));
            }
        });
        // テーブルのモデル取得
        ListSelectionModel keihoSelectionModel = table.getSelectionModel();
        KeihoSelectionListener listener = new KeihoSelectionListener();
        //モデルの内容変更事件追加
        keihoSelectionModel.addListSelectionListener(listener);

    }

    /**
     * <p>[概 要] 警報テーブル表示更新(front/backの入れ替え)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoList 　警報リスト
     * @param newFlg  更新元呼びフラグ
     */

    public void updateKeihoListTable(List newKeihoList, int newFlg) {

        KeihoListTableModel tmpBillListData;
        // 最新データを設定
        refBacktabletModel.initList(newKeihoList);
        // テーブルのデータを更新
        table.setModel(refBacktabletModel);
        ((KeihoListTableModel) table.getModel()).fireTableDataChanged();
        // テーブルモデルの変換
        tmpBillListData = refBacktabletModel;
        refBacktabletModel = refFronttableModel;
        refFronttableModel = tmpBillListData;
        // フォーカスを再設定
        if (newFlg == 1 && noticeInfoCL.isVisible()) {
            // アラーム通知情報受信場合フォーカスが保存する
            table.getSelectionModel().setSelectionInterval(selectRow, selectRow);
        } else {
            // 確認する場合フォーカスが保存しない
            table.getSelectionModel().removeSelectionInterval(selectRow, selectRow);
            // 初期化設定
            selectRow = -1;
        }
        // テーブルの形式を設定
        setTableStyle();
    }


    /**
     * <p>[概 要] 内部クラス 画像のCellRenderer。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public class ImageCellRenderer extends JLabel implements TableCellRenderer {
        public Component getTableCellRendererComponent(JTable table,
                Object value, boolean isSelected, boolean hasFocus, int row,
                int column) {

            setOpaque(true);
            setBorder(JTableCellBorderFactory.CellDefault);

            if (((Boolean)value).booleanValue()) {
                setIcon(IMAGE_ICON_UPDATE);
                setHorizontalAlignment(JLabel.CENTER);
                setToolTipText(NoticeInfoFormatUtil.createToolTip(TOUKUI_INFO));
            } else {
                setIcon(null);
                setToolTipText("");
            }

            if (column == 6) {
                setKeihoColor(this, refFronttableModel.getKeihoOfAlarm(row).getKeihousbtCd(), isSelected);
            } else {
                if (isSelected) {
                    this.setForeground(table.getSelectionForeground());
                    this.setBackground(table.getSelectionBackground());
                    this.setFont(FontFactory.getDefaultPlainFont());
                } else {
                    this.setForeground(table.getForeground());
                    this.setBackground(table.getBackground());
                    this.setFont(FontFactory.getDefaultPlainFont());
                }
            }
            return this;
        }
    }

    /**
     * <p>[概 要] 内部クラス 画像左側のCellRenderer。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public class ImageLeftCellRenderer extends JLabel implements
            TableCellRenderer {
        public Component getTableCellRendererComponent(JTable table,
                Object value, boolean isSelected, boolean hasFocus, int row,
                int column) {

            setOpaque(true);
            setBorder(JTableCellBorderFactory.CellRightNoneBorder);
            setText(value.toString());
            setHorizontalAlignment(JLabel.LEFT);
            if (column == 1) {
                //ビルのツールチップを設定
                setToolTipText(NoticeInfoFormatUtil.createBillToolTip(
                        refFronttableModel.getKeihoOfAlarm(row).getBillNm(),
                        refFronttableModel.getKeihoOfAlarm(row).getBillKNm(),
                        refFronttableModel.getKeihoOfAlarm(row).getBillSisanNM()));
            } else if (column == 3) {
                //ビルのツールチップを設定
                setToolTipText(NoticeInfoFormatUtil.createEquipToolTip(
                        refFronttableModel.getKeihoOfAlarm(row).getSotiSisanNM()));
            } else {
                setToolTipText("");
            }

            if (column == 5) {
                setKeihoColor(this, refFronttableModel.getKeihoOfAlarm(row).getKeihousbtCd(), isSelected);
            } else {
                if (isSelected) {
                    this.setForeground(table.getSelectionForeground());
                    this.setBackground(table.getSelectionBackground());
                    this.setFont(FontFactory.getDefaultPlainFont());
                } else {
                    this.setForeground(table.getForeground());
                    this.setBackground(table.getBackground());
                    this.setFont(FontFactory.getDefaultPlainFont());
                }
            }
            return this;
        }
    }

    /**
     * <p>[概 要] 警報によって色が決まるセルの色を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comp  設定対象
     * @param keihousbtCd  警報種別
     * @param isSelected   選択フラグ
     */
    private void setKeihoColor(Component comp, int keihousbtCd, boolean isSelected) {

            switch (keihousbtCd) {
            case KeihouSbtCdConstants.SMJ:
                // SMJの場合
                if (isSelected) {
                    comp.setBackground(ScreenColorConstants.BACK_SMJ.darker());
                    comp.setForeground(ScreenColorConstants.CHAR_SMJ);
                    comp.setFont(FontFactory.getDefaultBoldFont());
                } else {
                    comp.setBackground(ScreenColorConstants.BACK_SMJ);
                    comp.setForeground(ScreenColorConstants.CHAR_SMJ);
                    comp.setFont(FontFactory.getDefaultBoldFont());
                }
                break;
            case KeihouSbtCdConstants.MJ:
                // MJの場合
                if (isSelected) {
                    comp.setBackground(ScreenColorConstants.BACK_MJ.darker());
                    comp.setForeground(ScreenColorConstants.CHAR_MJ);
                    comp.setFont(FontFactory.getDefaultPlainFont());
                } else {
                    comp.setBackground(ScreenColorConstants.BACK_MJ);
                    comp.setForeground(ScreenColorConstants.CHAR_MJ);
                    comp.setFont(FontFactory.getDefaultPlainFont());
                }
                break;
            case KeihouSbtCdConstants.MN:
                // MNの場合
                if (isSelected) {
                    comp.setBackground(ScreenColorConstants.BACK_MN.darker());
                    comp.setForeground(ScreenColorConstants.CHAR_MN);
                    comp.setFont(FontFactory.getDefaultPlainFont());
                } else {
                    comp.setBackground(ScreenColorConstants.BACK_MN);
                    comp.setForeground(ScreenColorConstants.CHAR_MN);
                    comp.setFont(FontFactory.getDefaultPlainFont());
                }
                break;
            case KeihouSbtCdConstants.ST:
                // STの場合
                if (isSelected) {
                    comp.setBackground(ScreenColorConstants.BACK_ST.darker());
                    comp.setForeground(ScreenColorConstants.CHAR_ST);
                    comp.setFont(FontFactory.getDefaultPlainFont());
                } else {
                    comp.setBackground(ScreenColorConstants.BACK_ST);
                    comp.setForeground(ScreenColorConstants.CHAR_ST);
                    comp.setFont(FontFactory.getDefaultPlainFont());
                }
                break;
            case KeihouSbtCdConstants.COMM_TROUBLE:
                // 通信異常の場合
                if (isSelected) {
                    comp.setBackground(ScreenColorConstants.BACK_COMM_TRBL.darker());
                    comp.setForeground(ScreenColorConstants.CHAR_COMM_TRBL);
                    comp.setFont(FontFactory.getDefaultPlainFont());
                } else {
                    comp.setBackground(ScreenColorConstants.BACK_COMM_TRBL);
                    comp.setForeground(ScreenColorConstants.CHAR_COMM_TRBL);
                    comp.setFont(FontFactory.getDefaultPlainFont());
                }
                break;
            case KeihouSbtCdConstants.POWER_FAILURE:
                // 停電の場合
                if (isSelected) {
                    comp.setBackground(ScreenColorConstants.BACK_POWERFAIL.darker());
                    comp.setForeground(ScreenColorConstants.CHAR_POWERFAIL);
                    comp.setFont(FontFactory.getDefaultPlainFont());
                } else {
                    comp.setBackground(ScreenColorConstants.BACK_POWERFAIL);
                    comp.setForeground(ScreenColorConstants.CHAR_POWERFAIL);
                    comp.setFont(FontFactory.getDefaultPlainFont());
                }
                break;
            default:
                break;
            }
    }

    /**
     * <p>[概 要] テーブルのセルを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setTableStyle() {

        ImageCellRenderer imageCellRenderer = new ImageCellRenderer();
        ImageLeftCellRenderer imageLeftCellRenderere = new ImageLeftCellRenderer();

        TableColumnModel col = table.getColumnModel();
        col.getColumn(2).setCellRenderer(imageCellRenderer);
        col.getColumn(4).setCellRenderer(imageCellRenderer);
        col.getColumn(6).setCellRenderer(imageCellRenderer);
        col.getColumn(1).setCellRenderer(imageLeftCellRenderere);
        col.getColumn(3).setCellRenderer(imageLeftCellRenderere);
        col.getColumn(5).setCellRenderer(imageLeftCellRenderere);

        col.getColumn(0).setMinWidth(126);
        col.getColumn(0).setMaxWidth(126);
        col.getColumn(1).setMinWidth(161);
        col.getColumn(1).setMaxWidth(161);
        col.getColumn(2).setMinWidth(25);
        col.getColumn(2).setMaxWidth(25);
        col.getColumn(3).setMinWidth(221);
        col.getColumn(3).setMaxWidth(221);
        col.getColumn(4).setMinWidth(25);
        col.getColumn(4).setMaxWidth(25);
        col.getColumn(5).setMinWidth(186);
        col.getColumn(5).setMaxWidth(186);
        col.getColumn(6).setMinWidth(25);
        col.getColumn(6).setMaxWidth(25);
        col.getColumn(7).setMinWidth(74);
        col.getColumn(7).setMaxWidth(74);
        table.setRowHeight(44);

        table.getTableHeader().setDefaultRenderer(
                new DefaultTableCellRenderer() {
                    public Component getTableCellRendererComponent(
                            JTable table, Object value, boolean isSelected,
                            boolean hasFocus, int row, int column) {

                        // ヘッダのボーダを指定(JCTableの表示と近似させるため)
                        if ((column == 2) || (column == 4) || (column == 6)) { // 特異情報表示列
                            setBorder(JTableCellBorderFactory.HeaderLeftNone);
                        } else if ((column == 1) || (column == 3)
                                || (column == 5)) {
                            setBorder(JTableCellBorderFactory.HeaderRightNone);
                        } else {
                            setBorder(JTableCellBorderFactory.HeaderDefault);
                        }
                        setValue(value);
                        
                        // ヘッダ文字列を左寄せに設定
                        setHorizontalAlignment(JLabel.LEFT);

                        return this;
                    }
                });

    }

    /**
     * <p>[概 要] テーブル選択した、メニュー活性処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected final class KeihoSelectionListener implements ListSelectionListener {

        /**
         * <p>[概 要] テーブル選択した、メニュー活性処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void valueChanged(ListSelectionEvent newE) {
            // 選択番号取得する
            int index = table.getSelectedRow();
            if (index >= 0) {
                selectRow = index;
                // クリックされたテーブル行の警報を取得
                KeihoOfAlarm alarmInfo = ((KeihoListTableModel)table.getModel()).getKeihoOfAlarm(index);
                if (alarmInfo != null) {
                    // 表示メニューの「定間隔計測」有効に設定
                    noticeInfoCL.getItemKeisoku().setEnabled(true);
                    // 表示メニューの「設備情報」有効に設定
                    noticeInfoCL.getItemEquip().setEnabled(true);
                    // 表示メニューの「ビル情報」有効に設定
                    noticeInfoCL.getItemBill().setEnabled(true);
                    // 選択した警報を設定
                    noticeInfoCL.setKeihoOfSelect(alarmInfo);
                }
            }
        }
    }


}
/*
 * $Log: KeihoPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */