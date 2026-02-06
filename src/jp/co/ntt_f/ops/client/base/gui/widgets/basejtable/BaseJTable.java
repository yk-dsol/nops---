package jp.co.ntt_f.ops.client.base.gui.widgets.basejtable;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableModel;

import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;

/**
 * <p>[概 要] 汎用JTableです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21　方 頴慧 初版
 */
public class BaseJTable extends JTable {

     /**
      * 履歴情報格納変数です。
      */
    private static final String rcsid  = "$Id: BaseJTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

     /**
      * <p>[概 要] コンストラクタです。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newDm テーブルモデル
      */
      public BaseJTable(TableModel newDm) {

        super(newDm);
        // リサイズ不可設定
        this.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // セルのデフォルト背景色を設定。
        this.setBackground(BaseColorConstants.BACK_TABLE_CELL);

        // セルのデフォルト前景色を設定。
        this.setForeground(BaseColorConstants.FORE_WIDGETS);

        // 選択中セルのデフォルト背景色を設定。
        this.setSelectionBackground(this.getBackground().darker());

        // 選択中選択セルのデフォルト前景色を設定。
        this.setSelectionForeground(BaseColorConstants.FORE_WIDGETS);

        // 単一行選択モードに設定
        this.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // カラムのドラッグによる移動を禁止
        this.setColumnSelectionAllowed(false);

        // カラムのドラッグによる移動を禁止
        this.getTableHeader().setReorderingAllowed(false);

        // カラム幅の変更を禁止
        this.getTableHeader().setResizingAllowed(false);
        // セルスペースを設定
        this.setIntercellSpacing(new Dimension(0, 1));
        // フォーカスを不可設定
        this.setFocusable(false);
        // 縦線なし設定
        this.setShowVerticalLines(false);
        // セルrenderer 設定
        this.setDefaultRenderer(Object.class,
                new DefaultTableCellRenderer() {
                    public Component getTableCellRendererComponent(
                            JTable table, Object value, boolean isSelected,
                            boolean hasFocus, int row, int column) {
                        // セルボーダを指定(JCTableの表示と近似させるため)
                        setBorder(JTableCellBorderFactory.CellDefault);
                        setValue(value);
                        if (isSelected) {
                            this.setForeground(table.getSelectionForeground());
                            this.setBackground(table.getSelectionBackground());
                        } else {
                            this.setForeground(table.getForeground());
                            this.setBackground(table.getBackground());
                        }
                        // セル文字列を左寄せに設定
                        setHorizontalAlignment(JLabel.LEFT);

                        return this;
                    }
                });
        // テーブルのフォーカス移動を設定
        this.addKeyListener(new KeyListener() {
            public void keyPressed(KeyEvent e) {
                //SHIFT+TABキー フォーカス上移動
                if (e.isShiftDown()) {
                    if (e.getKeyCode() == KeyEvent.VK_TAB) {
                        transferFocusBackward();
                        e.consume();
                    }
                } else {
                    //TABキー フォーカス下移動
                    if (e.getKeyCode() == KeyEvent.VK_TAB) {
                        transferFocus();
                        e.consume();
                    }
                }

            }

            public void keyReleased(KeyEvent e) {

            }

            public void keyTyped(KeyEvent e) {

            }
        });
        // テーブルのヘッダー背景色を設定
        this.getTableHeader().setBackground(
                BaseColorConstants.BACK_TABLE_COLUMN);
        // テーブルのヘッダーを設定
        this.getTableHeader().setDefaultRenderer(
                new DefaultTableCellRenderer() {
                    public Component getTableCellRendererComponent(
                            JTable table, Object value, boolean isSelected,
                            boolean hasFocus, int row, int column) {

                        // ヘッダのボーダを指定(JCTableの表示と近似させるため)
                        setBorder(JTableCellBorderFactory.HeaderDefault);
                        setValue(value);

                        // ヘッダ文字列を左寄せに設定
                        setHorizontalAlignment(JLabel.LEFT);

                        return this;
                    }
                });
        
        // マウスリスナーの設定(右クリックでの選択対応)
        this.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent event) {
                if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                    int row = ((JTable)event.getSource()).rowAtPoint(event.getPoint());
                    
                    // 右クリックされた場所がテーブルの存在している行でない場合は、処理なし
                    if (row==-1) return; 
                    
                    
                    int[] selectedRows = ((JTable)event.getSource()).getSelectedRows();

                    // 右クリックされた行が選択済みの行と一致している場合、処理なし
                    if ((selectedRows!=null) && (selectedRows.length!=0)) 
                        for (int i=0;i<selectedRows.length;i++)
                            if (selectedRows[i]==row)
                                return;
                    
                    // 右クリックされた行を選択済みとする。
                    ((JTable)event.getSource()).setRowSelectionInterval(row,row);

                }
            
            }
        });
    }

   /**
    * <p>[概 要] セル編集不可を返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param row セル行
    * @param col セル列
    * @return セル編集不可
    */
    public boolean isCellEditable(int row, int col) {
        // テーブルのセル編集を無効とする。
        return false;
    }

}
