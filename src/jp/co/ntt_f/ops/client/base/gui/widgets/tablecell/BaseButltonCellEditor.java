package jp.co.ntt_f.ops.client.base.gui.widgets.tablecell;

import java.awt.AWTEvent;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import javax.swing.AbstractButton;
import javax.swing.SwingUtilities;
import com.klg.jclass.cell.JCCellEditor;
import com.klg.jclass.cell.JCCellEditorListener;
import com.klg.jclass.cell.JCCellEditorSupport;
import com.klg.jclass.cell.JCCellInfo;
import com.klg.jclass.cell.JCKeyModifier;
import com.klg.jclass.table.JCTable;

/**
 * <p>[概 要] 汎用ボタンエディタです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class BaseButltonCellEditor implements JCCellEditor {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseButltonCellEditor.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ボタンです。
     */
    private AbstractButton button;

    /**
     * レンダラです。
     */
    private BaseComponentCellRenderer renderer;

    /**
     * リスナです。
     */
    protected JCCellEditorSupport support = new JCCellEditorSupport();

    /**
     * テーブルです。
     */
    protected JCTable table;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTable テーブル
     */
    public BaseButltonCellEditor(JCTable newTable) {

        table = newTable;
    }

    /**
     * <p>[概 要] エディタが編集を開始したり、中止したり、取り消すときに通知されるリスナをリストに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param l リスナ
     */
    public void addCellEditorListener(JCCellEditorListener l) {

        support.addCellEditorListener(l);
    }

    /**
     * <p>[概 要] テーブルによって呼び出され、編集を中止してセルを元の内容に戻します。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void cancelCellEditing() {

    }

    /**
     * <p>[概 要] エディタに含まれる値を返します。</p>
     * <p>[詳 細] このメソッドは、編集の完了時にテーブルによって呼び出されます。
     * 値はデータソースに送られます。
     * ただし、 isModified() で常に false を返すので
     * テーブルからこのメソッドを呼ばれることはありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エディタに含まれる値
     */
    public Object getCellEditorValue() {

        return renderer;
    }

    /**
     * <p>[概 要] 編集を行う AWT コンポーネントを返します。</p>
     * <p>[詳 細] このコンポーネントは軽量でなくてはなりません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 編集を行う AWT コンポーネント
     */
    public Component getComponent() {

        return renderer;
    }

    /**
     * <p>[概 要] エディタが自分のために予約するキーを取得します。</p>
     * <p>[詳 細] エディタ内のキー処理をコンテナが行わないようにするために、
     * エディタは、予約するキーのリストをコンテナに戻すことができます。
     * コンテナは、キーを予約するエディタの要求を拒否できます。ほとんどのエディタは、
     * このメソッドに単に null を返すことができます。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null
     */
    public JCKeyModifier[] getReservedKeys() {

        return null;
    }

    /**
     * <p>[概 要] テーブルは、編集を開始する前にこのメソッドを呼び出します。</p>
     * <p>[詳 細] java.awt.AWTEventObject を使用して、編集を開始したイベントのタイプをエディタに知らせます。
     * セルのサイズは、JCCellInfo インタフェースから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ev java.awt.AWTEventObject
     * @param info JCCellInfo
     * @param o データオブジェクト
     */
    public void initialize(AWTEvent ev, JCCellInfo info, Object o) {

        if (o == null) {
            return;
        }
        if (o instanceof Component
            && ((Component) o).getParent() instanceof BaseComponentCellRenderer) {
            renderer = (BaseComponentCellRenderer) ((Component) o).getParent();
        }
        if (o != null && o instanceof AbstractButton
            && ev instanceof MouseEvent) {

            button = (AbstractButton) o;
            if (button.isEnabled()) {

                button.requestFocus();
                button.getModel().setArmed(true);
                button.getModel().setPressed(true);

                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {

                        button.getModel().setPressed(false);
                        table.repaint();
                    }
                });
            }
        }
    }

    /**
     * <p>[概 要] ボタンのアクションリスナへアクションイベントを通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    protected void fireActionEvent(ActionEvent event) {

        ActionListener[] actionListener = button.getActionListeners();
        for (int i = 0; i < actionListener.length; i++) {
            actionListener[i].actionPerformed(event);
        }
    }

    /**
     * <p>[概 要] このメソッドは、テーブルコンテナがデータの変更をチェックするために使用します。</p>
     * <p>[詳 細] これにより、データが実際に変更されていないときにデータソースに不必要にアクセスしなくてもすむようになります。
     * このクラスはボタンのアクションを行うだけで値の変更を行わないので常に false を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return false
     */
    public boolean isModified() {

        return false;
    }

    /**
     * <p>[概 要] エディタが編集を開始したり、中止したり、取り消すときに通知されるリスナを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param l リスナ
     */
    public void removeCellEditorListener(JCCellEditorListener l) {

        support.removeCellEditorListener(l);
    }

    /**
     * <p>[概 要] 現在のこのエディタの編集が有効でないことを伝えます。</p>
     * <p>[詳 細] テーブルがこのメソッドを呼び出すと、エディタは「False」を返して
     * 無効な値を取り入れないようにすることができます。
     * このクラスはボタンのアクションを行うだけで値の変更を行わないので常に true を返します。
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @return 既に編集が終わっている場合は true (常に true )
     */
    public boolean stopCellEditing() {

        return true;
    }

}

/*
 * $Log: BaseButltonCellEditor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */