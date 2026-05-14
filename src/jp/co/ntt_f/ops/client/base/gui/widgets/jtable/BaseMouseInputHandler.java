package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.awt.event.MouseEvent;

//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCSelectEvent;
//import com.klg.jclass.table.JCTable;
//import com.klg.jclass.table.JCTableEnum;
//import com.klg.jclass.table.MouseInputHandler;
//IV-V1-2-1 削除終了
/**
 * <p>[概 要] 汎用マウスインプットハンドラです。</p>
 * <p>[詳 細] 汎用マウスインプットハンドラは汎用テーブルのためにすべてのマウス出来事を処理します。
 *            それは縦断(traversal)、選択(selection)、リサイズ(resize)、
 *            エディタ始め、停止(editor start and stop)、
 *            およびドラッギング(dragging)を扱います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/03/04 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2026/03/04 松山勝彦 IV-V1-2-1 変更
 */
//IV-V1-2-1 変更行
//public class BaseMouseInputHandler extends MouseInputHandler {
public class BaseMouseInputHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseMouseInputHandler.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * テーブルです。
     */
    //IV-V1-2-1 削除行
    //private BaseTable table;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTable 制御対象テーブル
     */
    //IV-V1-2-1 削除開始
    //protected BaseMouseInputHandler(JCTable newTable) {

        //super(newTable);
        //table = (BaseTable) newTable;
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] コンポーネント（汎用テーブル）上でマウスボタンを押すと呼び出されます。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mouseevent マウスイベント
     */
    public void mousePressed(MouseEvent mouseevent) {
        //IV-V1-2-1 削除開始
        // マウス入力の X 座標
        //int mouseInputX = mouseevent.getX();
        // マウス入力の Y 座標
        //int mouseInputY = mouseevent.getY();
        // マウス入力の修飾キー(マウスの右、左、マウスホイールボタン, SHIFT , CTRL キーなど)
        //int mouseInputModifiers = mouseevent.getModifiers();

        //if (!table.isRepaintEnabled()) {
            //return;
        //}

        // フォーカスマネージャにフォーカスを当てる
        //table.getFocusManager().requestFocus();

        // マウス入力の X 座標, Y 座標からテーブルに対応する JCCellPosition を設定します。
        // データ部でないときは JCTableEnum.NOVALUE となる。
        //super.getCellPosition(mouseInputX, mouseInputY, super.initial_cell);

        // ドラッギング
        //super.multi_cell_drag = false;

        //if (super.resizeRow != JCTableEnum.NOVALUE
            //|| super.resizeColumn != JCTableEnum.NOVALUE) {

            //resizeRowCellSize = table.getRowCellSize(initial_cell.row);

            //resizeColumnCellSize = table.getColumnCellSize(initial_cell.column);

            //resizeBegin(mouseInputX, mouseInputY);

            //RESIZING = true;

            //return;
        //}

        // 行または列選択フラグ
        //boolean rowColumnSelectedFlag = false;

        //if (super.isValidCellPosition(initial_cell)) {

            // テーブルアクションを取得
            //int tableAction = table.getAction(mouseevent, initial_cell.row,
                //initial_cell.column);

            //if (tableAction == JCTableEnum.COLUMN_DRAG_ACTION
                //|| tableAction == JCTableEnum.ROW_DRAG_ACTION) {
                // 列か行のドラッグアクションの場合

                //if (isValidDragPosition(initial_cell)) {

                    // ドラッグ状態にする
                    //DRAGGING = true;
                    //table.cancelEdit(true);
                    //table.clearSelection();
                    //performDrag(initial_cell);
                    //return;
                //}
            //} else {
                //if (tableAction == JCTableEnum.COLUMN_SORT_ACTION
                    //&& initial_cell.row == JCTableEnum.LABEL) {
                    // 列ヘッダがクリックされた場合

                    // ソート
                    //SORTING = true;
                    //table.cancelEdit(true);
                    //table.clearSelection();
                    //return;
                //}

                //if ((tableAction == JCTableEnum.COLUMN_SELECT_ACTION && initial_cell.row == JCTableEnum.LABEL)
                    //|| (tableAction == JCTableEnum.ROW_SELECT_ACTION && initial_cell.column == JCTableEnum.LABEL)) {
                    // 列ヘッダ、行ヘッダが選択された場合

                    //rowColumnSelectedFlag = true;
                //}
            //}
        //}

        //traverse(mouseevent, initial_cell, true);

        //if (super.isLeftButton(mouseInputModifiers)
            //|| super.isRightButton(mouseInputModifiers)
            //|| rowColumnSelectedFlag) {
            //byte state;
            //if (super.isRightButton(mouseInputModifiers)) {
                // 右ボタンの場合

                // 選択
                //state = JCSelectEvent.SELECT;
            //} else if (super.isShift(mouseInputModifiers)) {
                // shift ボタンの場合

                // 追加
                //state = JCSelectEvent.EXTEND;
                //super.multi_cell_drag = true;
            //} else if (super.isControl(mouseInputModifiers)) {
                // control ボタンの場合

                // 拡張
                //state = JCSelectEvent.ADD;
            //} else {
                // 以外の場合

                // 選択
                //state = JCSelectEvent.SELECT;
            //}
            //if (table.getSelectionModel() != null) {
                //super.SELECTING = table.getSelectionModel().select(state,
                    //initial_cell.row, initial_cell.column);
                //if (super.isRightButton(mouseInputModifiers)) {
                    //SELECTING = false;
                //}
            //} else {
                //super.SELECTING = false;
            //}
        //}
        //IV-V1-2-1 削除終了
    }
}

/*
 * $Log: BaseMouseInputHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */