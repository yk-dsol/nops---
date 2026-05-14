package jp.co.ntt_f.ops.client.base.gui.widgets.jtable.tablecell;
//IV-V1-2-1 削除行
//import java.awt.AWTEvent;
import java.awt.Component;
//IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 変更開始
//import com.klg.jclass.cell.JCCellEditor;
//import com.klg.jclass.cell.JCCellEditorListener;
//import com.klg.jclass.cell.JCCellEditorSupport;
//import com.klg.jclass.cell.JCCellInfo;
//import com.klg.jclass.cell.JCKeyModifier;
//IV-V1-2-1 変更終了
/**
 * <p>[概 要] 汎用コンポネントエディタです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/03/11 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2026/03/11 松山勝彦 IV-V1-2-1 変更
 */
//IV-V1-2-1 変更行
//public class BaseComponentCellEditor extends BasePanel implements JCCellEditor {
public class BaseComponentCellEditor {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseComponentCellEditor.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * コンポネントです。
     */
    protected Component component;

    /**
     * リスナです。
     */
    //IV-V1-2-1 削除行
    //protected JCCellEditorSupport support = new JCCellEditorSupport();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseComponentCellEditor() {
        //IV-V1-2-1 削除開始
        //super.setOpaque(false);
        //super.setLayout(new BaseCellLayout());
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] エディタが編集を開始したり、中止したり、取り消すときに通知されるリスナをリストに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param l リスナ
     */
    //IV-V1-2-1 削除開始
    //public void addCellEditorListener(JCCellEditorListener l) {

        //support.addCellEditorListener(l);
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] テーブルによって呼び出され、編集を中止してセルを元の内容に戻します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void cancelCellEditing() {
        //IV-V1-2-1 削除行
        //this.setVisible(false);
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
        //IV-V1-2-1 変更行
        //return component;
        return null;
    }

    /**
     * <p>[概 要] 編集を行う AWT コンポーネントを返します。</p>
     * <p>[詳 細] このコンポーネントは軽量でなくてはなりません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 編集を行う AWT コンポーネント
     */
    public Component getComponent() {
        //IV-V1-2-1 変更行
        //return this;
        return null;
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
    //IV-V1-2-1 削除開始
    //public JCKeyModifier[] getReservedKeys() {

        //return null;
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] テーブルは、編集を開始する前にこのメソッドを呼び出します。</p>
     * <p>[詳 細] java.awt.AWTEventObject を使用して、編集を開始したイベントのタイプをエディタに知らせます。
     * セルのサイズは、JCCellInfo インタフェースから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ev java.awt.AWTEventObject
     * @param info JCCellInfo
     * @param o データオブジェクト
     */
    //IV-V1-2-1 削除開始
    //public void initialize(AWTEvent ev, JCCellInfo info, Object o) {

        //if (o == null) {
            //return;
        //}

        //if (o instanceof Component) {
            //component = (Component) o;
            //if (component.getParent() != this && component.getParent() != null) {
                //component.getParent().remove(component);
            //}
            //if (super.getComponents().length != 1
                //|| super.getComponents()[0] != component) {
                //super.add(component);
            //}
        //}
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] このメソッドは、テーブルコンテナがデータの変更をチェックするために使用します。</p>
     * <p>[詳 細] これにより、データが実際に変更されていないときにデータソースに不必要にアクセスしなくてもすむようになります。
     * テーブルからこのクラスの getCellEditorValue() を呼び出し、その値をセルアイテムへ設定する必要が無いので常に false を返します。</p>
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
    //IV-V1-2-1 削除開始
    //public void removeCellEditorListener(JCCellEditorListener l) {

        //support.removeCellEditorListener(l);
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 現在のこのエディタの編集が有効でないことを伝えます。</p>
     * <p>[詳 細] テーブルがこのメソッドを呼び出すと、エディタは「False」を返して
     * 無効な値を取り入れないようにすることができます。
     * テーブルからこのクラスの getCellEditorValue() を呼び出し、その値をセルアイテムへ設定する必要が無いので常に true を返します。
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @return 既に編集が終わっている場合は true (常に true )
     */
    public boolean stopCellEditing() {
        //IV-V1-2-1 変更開始
        //this.setVisible(false);
        //return true;
        return false;
        //IV-V1-2-1 変更終了
    }

}

/*
 * $Log: BaseComponentCellEditor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */