package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.awt.Cursor;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;

import com.klg.jclass.table.JCCellPosition;
import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] システム警報試験「テーブル」マウスモーションアダプタです。</p>
 * <p>[詳 細] システム警報試験の「テーブル」にマウスが移動した場合、
 *            「特異情報」の各欄のマウスカーソルを変更します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_2-365 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
final class SystemAlarmTestMouseMotionAdapter extends MouseMotionAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestMouseMotionAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    SystemAlarmTestMouseMotionAdapter() {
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
            // マウスのポイントされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
            JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
            int cpRow = cp.row;
            int cpColumn = cp.column;
            if ((JCTableEnum.NOTFOUND == cpRow)
                || (JCTableEnum.NOTFOUND == cpColumn)) {
                table.setCursor(Cursor.getDefaultCursor().getType());
                return;
            }

            // テーブルからデータソースを取得
            BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
            // マウスでポイントされたテーブル行のインスタンスを取得
            IBaseTableRow tableRowGroup = tableDataModel.getTableRow(cpRow);
            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

            // デフォルトのカーソルタイプを設定
            int cursorType = Cursor.getDefaultCursor().getType();

            // テーブルのヘッダ行の場合は除外
            if (group instanceof SystemAlarmTestTableRow) {

                // 特異情報（ビル）
                if (cpColumn == SystemAlarmTestConstants.INDEX_TOKUI_BILL) {

                    Object o = group.getTableRow(0).getValueAt(SystemAlarmTestConstants.INDEX_TOKUI_BILL);
                    // 特異情報有りマークが表示されている場合
                    if (o instanceof Image) {

                        cursorType = Cursor.HAND_CURSOR;
                    }
                // 特異情報（Ｍ系）
                } else if (cpColumn == SystemAlarmTestConstants.INDEX_TOKUI_M_KEI) {

                    Object o = group.getTableRow(0).getValueAt(SystemAlarmTestConstants.INDEX_TOKUI_M_KEI);
                    // 特異情報有りマークが表示されている場合
                    if (o instanceof Image) {

                        cursorType = Cursor.HAND_CURSOR;
                    }
                // 特異情報（Ｂ系）
                } else if (cpColumn == SystemAlarmTestConstants.INDEX_TOKUI_B_KEI) {

                    Object o = group.getTableRow(0).getValueAt(SystemAlarmTestConstants.INDEX_TOKUI_B_KEI);
                    // 特異情報有りマークが表示されている場合
                    if (o instanceof Image) {

                        cursorType = Cursor.HAND_CURSOR;
                    }
                }
            }
            // マウスカーソルを設定
            table.setCursor(cursorType);
        }
    }
}

/*
 * $Log: SystemAlarmTestMouseMotionAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
