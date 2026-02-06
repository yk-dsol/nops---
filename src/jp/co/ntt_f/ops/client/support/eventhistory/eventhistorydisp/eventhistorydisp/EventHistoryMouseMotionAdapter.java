package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp;

import java.awt.Cursor;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import javax.swing.JButton;
import javax.swing.JScrollBar;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;

import com.klg.jclass.table.JCCellPosition;
import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] イベント履歴 マウスモーションアダプタです。</p>
 * <p>[詳 細] 診断情報の●にカーソルが移動した場合マウスカーソルを変更します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/16 CW22-0195SI 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/03/16 松島 寿 初版
 */
final class EventHistoryMouseMotionAdapter extends MouseMotionAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryMouseMotionAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            table.setCursor(Cursor.getDefaultCursor().getType());
            // マウスのポイントされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
            JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
            int cpRow = cp.row;
            int cpColumn = cp.column;
            if ((JCTableEnum.NOTFOUND == cpRow)
                || (JCTableEnum.NOTFOUND == cpColumn)) {
                return;
            }

            // テーブルからデータソースを取得
            BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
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
                        table.setCursor(Cursor.HAND_CURSOR);
                    }
                }
            }
        } else if (event.getComponent() instanceof JScrollBar) {
            Object obj = event.getComponent();
            BaseTable table = (BaseTable)((JScrollBar)obj).getParent();
            table.setCursor(Cursor.getDefaultCursor().getType());
        }
    }
}

/*
 * $Log: EventHistoryMouseMotionAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
