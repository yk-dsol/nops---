package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.awt.Cursor;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;

import com.klg.jclass.table.JCCellPosition;
import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 停電監視「テーブル」マウスモーションアダプタです。</p>
 * <p>[詳 細] 停電監視画面の「テーブル」にマウスが移動した場合、
 *            「更新」「ビル」「受電形態」「入局」の各欄のマウスカーソルを変更します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規
 *            2007/12/03 v3_2-365 変更
 *            2008/03/17 CW32-0361SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/12/03 方 頴慧 v3_2-365 変更
 * @author 2008/03/17 方 頴慧 CW32-0361SI 修正
 */
final class PowerfailMonitorMouseMotionAdapter extends MouseMotionAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorMouseMotionAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    PowerfailMonitorMouseMotionAdapter() {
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
            if (group instanceof PowerfailMonitorRowGroup) {

                // 端末共通情報を取得
                ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

                // 更新
                if (cpColumn == PowerfailMonitorRowGroup.UPDATE_COL) {

                    Object o = table.getTableRow(cpRow).getValueAt(PowerfailMonitorRowGroup.UPDATE_COL);
                    // 「new」アイコンが表示されている場合
                    // CW32-0361SI 修正開始
                    //  if (o instanceof Image) {
                    if (o != null && o == PowerfailMonitorRowGroup.IMAGE_ICON_UPDATE.getImage()) {
                    // CW32-0361SI 修正終了

                        cursorType = Cursor.HAND_CURSOR;
                    }
                // ビル
                } else if ((cpColumn == PowerfailMonitorRowGroup.BILL_COL)
                        && !clientCommonInfo.isCustomerUser()) {

                    cursorType = Cursor.HAND_CURSOR;
                //v3_2-365 追加開始
                } else if ((cpColumn == PowerfailMonitorRowGroup.TOKUI_COL)
                        && !clientCommonInfo.isCustomerUser()) {
                    Object o = table.getTableRow(cpRow).getValueAt(PowerfailMonitorRowGroup.TOKUI_COL);
                    // 「特異有マーク」アイコンが表示されている場合
                  // CW32-0361SI 修正開始
                  //if (o instanceof Image) {
                  if (o != null && o == PowerfailMonitorRowGroup.IMAGE_ICON_TOKUI.getImage()) {
                  // CW32-0361SI 修正終了
                        
                        cursorType = Cursor.HAND_CURSOR;
                    }
                //v3_2-365 追加終了
                // 受電形態
                } else if ((cpColumn == PowerfailMonitorRowGroup.JUD_COL)
                        && !clientCommonInfo.isCustomerUser()) {

                    cursorType = Cursor.HAND_CURSOR;
                // 入局
                // III-V1-5-10 変更開始
                //} else if ((cpColumn == PowerfailMonitorRowGroup.RE_COL)
                        //&& !clientCommonInfo.isCustomerUser()) {

                    //String value = (String) table.getTableRow(cpRow).getValueAt(PowerfailMonitorRowGroup.RE_COL);
                    // 入局「●」が表示されている場合
                    //if ((value != null) && value.equals(PowerfailMonitorAlarmInfo.TEXT_ENTER_STAT)) {

                        //cursorType = Cursor.HAND_CURSOR;
                    //}
                //}
                }
                // III-V1-5-10 変更終了
            }
            // マウスカーソルを設定
            table.setCursor(cursorType);
        }
    }
}

/*
 * $Log: PowerfailMonitorMouseMotionAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
