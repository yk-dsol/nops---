package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;
import java.awt.Rectangle;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.CellArea;
//import com.klg.jclass.table.CellAreaHandler;
//import com.klg.jclass.table.EditTraverseHandlerNew;
//import com.klg.jclass.table.JCTable;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
/**
 * <p>[概 要] BaseTable のセルフォーカスの縦断とエディタの表示、遂行、または取り消しを制御するハンドラです。</p>
 * <p>[詳 細] JDK 1.4 以降の環境での JCTable のセルフォーカスの縦断とエディタの表示、遂行、または取り消しを制御します。
 *            また、必要に応じてTraverseCellEvent と EditCellEvent テーブルにを通知します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/03/06 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2026/03/06 松山勝彦 IV-V1-2-1 変更
 */
//IV-V1-2-1 変更行
//public class BaseEditTraverseHandler extends EditTraverseHandlerNew {
public class BaseEditTraverseHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseEditTraverseHandler.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTable テーブル
     */
    //IV-V1-2-1 削除開始
    //protected BaseEditTraverseHandler(JCTable newTable) {

        //super(newTable);
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 与えられたセルにエディタの領域( <code>size</code> )を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param area The CellArea of the cell to be resized
     * @param row The row of the cell
     * @param column The column of the cell
     * @param size The size to which the component is set
     * @return Whether setValues succeeded
     */
    protected boolean setValues(CellArea area, int row, int column,
        Rectangle size) {
        //IV-V1-2-1 変更開始
        //if (area == null || editor == null) {
            //return false;
        //}
        //if (component == null) {
            //return true;
        //}

        //int editHeightPolicy = table.getEditHeightPolicy();
        //int editWidthPolicy = table.getEditWidthPolicy();
        //int width = Math.max(size.width, 10);
        //int height = Math.max(size.height, 10);
        //int cellBorderWidth = table.getCellBorderWidth() <= 0 ? 0 : 1;
        //CellAreaHandler cellAreaHandler = table.getCellAreaHandler();

        //switch (editWidthPolicy) {
        //case JCTableEnum.EDIT_ENSURE_MINIMUM_SIZE:
            //if (component.getMinimumSize().width > width) {
                //width = component.getMinimumSize().width
                    //+ (2 * cellBorderWidth);
            //}
            //break;

        //case JCTableEnum.EDIT_ENSURE_PREFERRED_SIZE:
            //if (component.getPreferredSize().width > width) {
                //width = component.getPreferredSize().width
                    //+ (2 * cellBorderWidth);
            //}
            //break;
        //default:
            //break;
        //}

        //switch (editHeightPolicy) {
        //case JCTableEnum.EDIT_ENSURE_MINIMUM_SIZE:
            //if (component.getMinimumSize().height > height) {
                //height = component.getMinimumSize().height
                    //+ (2 * cellBorderWidth);
            //}
            //break;

        //case JCTableEnum.EDIT_ENSURE_PREFERRED_SIZE:
            //if (component.getPreferredSize().height > height) {
                //height = component.getPreferredSize().height
                    //+ (2 * cellBorderWidth);
            //}
            //break;
        //default:
            //break;
        //}
        //if (area.isHorizontalScrollable()) {
            //size.x += cellAreaHandler.getCellOrigin().x;
        //}
        //if (area.isVerticalScrollable()) {
            //size.y += cellAreaHandler.getCellOrigin().y;
        //}
        //int i2 = size.x - area.getX();
        //if (width + i2 > area.getWidth()) {
            //width = area.getWidth() - i2;
        //}
        //component.setBounds(i2 + cellBorderWidth, (size.y + cellBorderWidth)
            //- area.getY(), width - (2 * cellBorderWidth), height
            //- (2 * cellBorderWidth));
        //return true;
        return false;
        //IV-V1-2-1 変更終了
    }

}

/*
 * $Log: BaseEditTraverseHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */