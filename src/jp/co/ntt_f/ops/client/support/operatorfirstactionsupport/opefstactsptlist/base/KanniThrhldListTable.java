package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumnModel;

import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.common.constants.KanninStsCdConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListKanniThrhldListBO;

/**
 * <p>[概 要] 簡易しきい値一覧テーブル</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/27 CW32-0411 SI修正</p>
 * <p>[履 歴] 2008/04/23 CW32-0489 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 * @author 2008/03/27 胡 佳平 CW32-0411 SI修正
 * @author 2008/04/23 胡 佳平 CW32-0489 SI修正
 */
public class KanniThrhldListTable extends OpeFstActSptListBaseTable {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldListTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 簡易しきい値一覧テーブルのtitleです。
     */
    private static String[] columnNames = {"簡易しきい値名称", "簡易しきい値条件", "アラーム状態"};
    /**
     * <p> [概 要] コンストラクタです。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     */
    public KanniThrhldListTable() {
        super(columnNames);
        this.setModel(new KannithrldListTableDataModel());

        TableColumnModel col = getColumnModel();
        col.getColumn(0).setMinWidth(185);
        col.getColumn(0).setMaxWidth(185);
        col.getColumn(1).setMinWidth(365);
        col.getColumn(1).setMaxWidth(365);
        col.getColumn(2).setMinWidth(185);
        col.getColumn(2).setMaxWidth(185);


        col.getColumn(0).setCellRenderer(new TableContentCellRenderer());
        col.getColumn(1).setCellRenderer(new TableContentCellRenderer());
        col.getColumn(2).setCellRenderer(new TableContentCellRenderer());

    }
    /**
     * <p>[概 要] テープルの内容設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newList テーブル内容です。
     */
    public void initList(List newList) {
        ((KannithrldListTableDataModel)this.getModel()).initList(newList);
        if (newList.size() == 0) {
            setFocusable(false);
        } else {
            setFocusable(true);
        }
    }
    /**
     * <p>[概 要] 各行の色示す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行
     * @return 各行の色
     */
    public Color getColor(int row) {
        return ((KannithrldListTableDataModel)this.getModel()).getColor(row);
    }
    /**
     * <p>[概 要] 条件一覧テーブルリストデータモデルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected class KannithrldListTableDataModel extends AbstractTableModel {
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
            return columnNames.length;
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
        /**
         * <p>[概 要] ビルカラム数を返回。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ビルカラム数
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
            OpeFstActSptListKanniThrhldListBO value =
                (OpeFstActSptListKanniThrhldListBO) tableData.get(row);
            switch (col) {
            case 0:
                // 簡易しきい値名称
                return value.getKanniShikiiNm();
            case 1:
                // 簡易しきい値条件
                StringBuffer kanniShikiJouken = new StringBuffer();
                kanniShikiJouken.append(value.getBillNmDisp());
                kanniShikiJouken.append("\n");
                kanniShikiJouken.append(value.getSotNmDisp());
                if (value.getKeisokuUpDisp() != null && value.getKeisokuUpDisp().length() > 0) {
                    kanniShikiJouken.append("\n");
                    kanniShikiJouken.append(value.getKeisokuUpDisp());
                }
                if (value.getKeisokuDownDisp() != null && value.getKeisokuDownDisp().length() > 0) {
                    kanniShikiJouken.append("\n");
                    kanniShikiJouken.append(value.getKeisokuDownDisp());
                }
                return kanniShikiJouken.toString();
            case 2:
                return value.getKanniStsCdDisp();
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
         * <p>[概 要] 各行の色示す。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param row 行
         * @return 各行の色
         */
        public Color getColor(int row) {
            OpeFstActSptListKanniThrhldListBO value =
                (OpeFstActSptListKanniThrhldListBO) tableData.get(row);
            // CW32-0489 SI修正開始
            // タイムアウト時対象装置なし
            // if (value.getKanniStsCd() == KanninStsCdConstants.TIMEOUT_NO_TARGET_EQUIP) {

            // 5:タイムアウト時対象装置なし、または、
            // 6:終了済(対象装置なし)、または
            // 7:終了通知済み（対象装置なし）
            if (value.getKanniStsCd() == KanninStsCdConstants.TIMEOUT_NO_TARGET_EQUIP
                    || value.getKanniStsCd() == KanninStsCdConstants.END_NO_TARGET_EQUIP
                    || value.getKanniStsCd() == KanninStsCdConstants.END_CONFIRM_NO_TARGET_EQUIP) {
            // CW32-0489 SI修正終了
                // CW32-0411 SI修正開始
                // return ScreenColorConstants.CHAR_INVAL_JOKEN;
                return ScreenColorConstants.CHAR_ERR_TIMEOUT_INVAL;
                // CW32-0411 SI修正終了
            // 8:定間隔計測開始時エラー（システム異常）
            } else if (value.getKanniStsCd() == KanninStsCdConstants.REGINT_MEAS_ERR_SYSTEM_TRBL) {
                return ScreenColorConstants.CHAR_ERR_TEIKAN_START;
            // 9:定間隔計測開始時エラー（対象装置なし）
            } else if (value.getKanniStsCd() == KanninStsCdConstants.REGINT_MEAS_ERR_NO_TARGET_EQUIP) {
                // CW32-0411 SI修正開始
                // return ScreenColorConstants.CHAR_ERR_TIMEOUT_INVAL;
                return ScreenColorConstants.CHAR_ERR_TEIKAN_START;
                // CW32-0411 SI修正終了
            // 11:定間隔計測開始時エラー（要求数制限エラー）
            } else if (value.getKanniStsCd() == KanninStsCdConstants.REGINT_MEAS_ERR_REQ_NUM_ERR) {
                // CW32-0411 SI修正開始
                // return ScreenColorConstants.CHAR_WAIT_KAKUNIN;
                return ScreenColorConstants.CHAR_ERR_TEIKAN_START;
                // CW32-0411 SI修正終了
            }
            return null;
        }

    }

}

/*
 * $Log: KanniThrhldListTable.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

