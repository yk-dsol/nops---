package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumnModel;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoListBO;

/**
 * <p>[概 要] アラーム一覧テーブル</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 */
public class NoticeInfoListTable extends OpeFstActSptListBaseTable {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoListTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * アラーム一覧テーブルのtitleです。
     */
    private static String[] columnNames = {"優先順位", "アラーム名称", "連絡先／通知内容", "開始／解除条件",
            "通知端末"};
    /**
     * <p> [概 要] コンストラクタです。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     */
    public NoticeInfoListTable() {
        super(columnNames);

        this.setModel(new NoticeInfoListTableDataModel());
        TableColumnModel tcm = this.getColumnModel();
        tcm.getColumn(0).setMinWidth(55);
        tcm.getColumn(0).setMaxWidth(55);
        tcm.getColumn(1).setMinWidth(100);
        tcm.getColumn(1).setMaxWidth(100);
        tcm.getColumn(2).setMinWidth(305);
        tcm.getColumn(2).setMaxWidth(305);
        tcm.getColumn(3).setMinWidth(160);
        tcm.getColumn(3).setMaxWidth(160);
        tcm.getColumn(4).setMinWidth(90);
        tcm.getColumn(4).setMaxWidth(90);

        tcm.getColumn(0).setCellRenderer(new RightColorCellRenderer());
        tcm.getColumn(1).setCellRenderer(new TableContentCellRenderer());
        tcm.getColumn(2).setCellRenderer(new TableContentCellRenderer());
        tcm.getColumn(3).setCellRenderer(new TableContentCellRenderer());
        tcm.getColumn(4).setCellRenderer(new TableContentCellRenderer());
    }
    /**
     * <p>[概 要] テープルの内容設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newList テーブル内容です。
     */
    public void initList(List newList) {
        ((NoticeInfoListTableDataModel)this.getModel()).initList(newList);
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
    protected class NoticeInfoListTableDataModel extends AbstractTableModel {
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
            return 5;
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
            OpeFstActSptListNoticeInfoListBO value =
                (OpeFstActSptListNoticeInfoListBO) tableData.get(row);
            switch (col) {
            case 0:
                // 優先順位
                return StringUtil.toFullWidthChar(String.valueOf(row + 1));
            case 1:
                // アラーム名称
                return value.getAlmNm();
            case 2:
                // 連絡先／通知内容
                //1行目：アラームの連絡先
                //2行目以降：通知内容
                StringBuffer renrakutuuchi = new StringBuffer();
                renrakutuuchi.append(value.getRenrakuNm());
                renrakutuuchi.append("\n");
                renrakutuuchi.append(value.getAlmNaiyo());
                return renrakutuuchi.toString();
            case 3:
                // 開始／削除条件
                //1行目：アラーム開始条件
                //2行目：繰り返し条件
                //3行目：アラーム解除条件
                StringBuffer joken = new StringBuffer();
                joken.append(value.getAlmTuchiTimeDisp());
                if (value.getTuchiIntvDisp() != null) {
                    joken.append("\n");
                    joken.append(value.getTuchiIntvDisp());
                }
                if (value.getTuchiKaijoDisp() != null) {
                    joken.append("\n");
                    joken.append(value.getTuchiKaijoDisp());
                }
                return joken.toString();
            case 4:
                // 通知端末
                // 1行目：監視端末
                // 2行目：統制措置者端末
                return value.getTermTuchiDisp();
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
 * $Log: NoticeInfoListTable.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

