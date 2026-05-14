package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp;

import java.awt.Cursor;
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import javax.swing.JButton;
import javax.swing.JScrollBar;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 追加終了
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] イベント履歴 マウスモーションアダプタです。</p>
 * <p>[詳 細] 診断情報の●にカーソルが移動した場合マウスカーソルを変更します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2007/03/16 CW22-0195SI 新規。
 *            2026/03/17 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/03/16 松島 寿 初版
 * @author 2026/03/17 竹村 昇丸 IV-V1-2-1 変更
 */
final class EventHistoryMouseMotionAdapter extends MouseMotionAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryMouseMotionAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    //IV-V1-2-1 追加開始
    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    EventHistoryMouseMotionAdapter() {
    }

    /**
     * <p>[概 要] コンポーネント上でマウスが移動すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event マウスイベント
     */
    public void mouseMoved(MouseEvent event) {
        if (event.getComponent() instanceof BaseTable) {
            BaseTable table = (BaseTable) event.getComponent();
            //IV-V1-2-1 修正開始
            //table.setCursor(Cursor.getDefaultCursor().getType());
            table.setCursor(Cursor.getDefaultCursor());
            // マウスのポイントされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
            //JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
            //int cpRow = cp.row;
            //int cpColumn = cp.column;
            Point pt = event.getPoint();
            int cpRow = table.rowAtPoint(pt);
            int cpColumn = table.columnAtPoint(pt);
            //if ((JCTableEnum.NOTFOUND == cpRow)
            //    || (JCTableEnum.NOTFOUND == cpColumn)) {
            if ((ROW_COLUMN_ERROR == cpRow)
                || (ROW_COLUMN_ERROR == cpColumn)) {
            //IV-V1-2-1 修正終了
                return;
            }

            // テーブルからデータソースを取得
            //IV-V1-2-1 修正行
            //BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
            BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();
            // マウスでポイントされたテーブル行のインスタンスを取得
            IBaseTableRow tableRowGroup = tableDataModel.getTableRow(cpRow);
            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

            // テーブルのヘッダ行の場合は除外
            if (group instanceof BaseTableRowGroup) {

                // 診断情報
                if (cpColumn == EventHistoryDispPairCL.COL_SINDAN_JOHO) {
                    Object obj = table.getTableRow(cpRow).
                            getValueAt(EventHistoryDispPairCL.COL_SINDAN_JOHO);
                    // 診断情報がない場合
                    if (!(obj instanceof BaseButton)) {
                        return;
                    }
                    String value = ((JButton)obj).getText();
                    // 診断情報「●」が表示されている場合
                    if ((value != null) && value.equals("●")) {
                        //IV-V1-2-1 修正行
                        //table.setCursor(Cursor.HAND_CURSOR);
                        table.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                    }
                }
            }
        } else if (event.getComponent() instanceof JScrollBar) {
            Object obj = event.getComponent();
            BaseTable table = (BaseTable)((JScrollBar)obj).getParent();
            //IV-V1-2-1 修正行
            //table.setCursor(Cursor.getDefaultCursor().getType());
            table.setCursor(Cursor.getDefaultCursor());
        }
    }
}

/*
 * $Log: EventHistoryMouseMotionAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
