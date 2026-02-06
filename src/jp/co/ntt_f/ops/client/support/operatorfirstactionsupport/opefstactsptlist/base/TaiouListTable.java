package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base;

import java.util.ArrayList;
import java.util.List;

import javax.swing.ListSelectionModel;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumnModel;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiListBO;

/**
 * <p>[概 要] 対応分類テーブル</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 */
public class TaiouListTable extends OpeFstActSptListBaseTable {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouListTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 対応分類テーブルのtitleです。
     */
    private static String[] columnNames = {"優先順位", "対応分類名称"};
    /**
     * <p> [概 要] コンストラクタです。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     */
    public TaiouListTable() {
        super(columnNames);

        this.setModel(new TaiouListTableDataModel());

        this.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        TableColumnModel col = getColumnModel();
        col.getColumn(0).setMinWidth(55);
        col.getColumn(0).setMaxWidth(55);
        col.getColumn(1).setMinWidth(185);
        col.getColumn(1).setMaxWidth(185);

        col.getColumn(0).setCellRenderer(new RightColorCellRenderer());
        col.getColumn(1).setCellRenderer(new TableContentCellRenderer());
    }
    /**
     * <p>[概 要] テープルの内容設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newList テーブル内容です。
     */
    public void initList(List newList) {
        ((TaiouListTableDataModel)this.getModel()).initList(newList);
        if (newList.size() == 0) {
            setFocusable(false);
        } else {
            setFocusable(true);
        }
    }
    /**
     * <p>[概 要] 対応分類テーブルリストデータモデルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    class TaiouListTableDataModel extends AbstractTableModel {
        /**
         * 内容のリストです。
         */
        ArrayList tableData = new ArrayList();
        /**
         * <p>[概 要] テーブルの列数返し。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return  テーブル
         */
        public int getColumnCount() {
            return 2;
        }
        /**
         * <p>[概 要] カラム名称を返却。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return カラム返却
         */
        public int getRowCount() {
            return tableData.size();
        }
        /**
         * <p>[概 要] テーブル内容を返し。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param row 行
         * @param col 列
         * @return テーブル
         */
        public Object getValueAt(int row, int col) {
            OpeFstActSptListTaioubunruiListBO value =
                (OpeFstActSptListTaioubunruiListBO) tableData.get(row);
            switch (col) {
            case 0:
                //優先順位
                return StringUtil.toFullWidthChar(String.valueOf(row + 1));
            case 1:
                //対応分類名称
                return value.getTaioubunruiNm();
            default:
                return "";
            }
        }
        /**
         * <p>[概 要] テープルの内容設定する。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newList テーブル内容です。
         */
        public void initList(List newList) {

            tableData.clear();
            if (newList != null) {
                tableData.addAll(newList);
            }
            fireTableDataChanged();
        }

        /**
         * <p>[概 要] カラム名称を返却。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param i 列番号
         * @return カラム返却
         */
        public String getColumnName(int i) {
            return columnNames[i];
        }
    }
}

/*
 * $Log: TaiouListTable.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

