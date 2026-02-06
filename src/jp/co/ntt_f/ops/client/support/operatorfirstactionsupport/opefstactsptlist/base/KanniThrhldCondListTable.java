package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.text.BadLocationException;

import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListKanniThrhldJokenListBO;

/**
 * <p>[概 要] 簡易しきい値条件一覧テーブル</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p></p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 */
public class KanniThrhldCondListTable extends OpeFstActSptListBaseTable {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldCondListTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 簡易しきい値条件一覧テーブルのtitleです。
     */
    private static String[] columnNames = {"簡易しきい値名称", "簡易しきい値条件"};
    /**
     * <p> [概 要] コンストラクタです。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     */
    public KanniThrhldCondListTable() {
        super(columnNames);
        initialize();
    }
    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        this.setFocusable(true);

        this.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);

        this.setModel(new KannithrhldCondListTableDataModel());
        TableColumnModel col = getColumnModel();
        col.getColumn(0).setMinWidth(185);
        col.getColumn(0).setMaxWidth(185);
        col.getColumn(1).setMinWidth(425);
        col.getColumn(1).setMaxWidth(425);


        col.getColumn(0).setCellRenderer(new TableContentCellRenderer());
        col.getColumn(1).setCellRenderer(new TableContentCellRenderer());
    }
    /**
     * <p>[概 要] テープルの内容設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newList テーブル内容です。
     */
    public void initList(List newList) {
        ((KannithrhldCondListTableDataModel)this.getModel()).initList(newList);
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
        return ((KannithrhldCondListTableDataModel)this.getModel()).getColor(row);
    }
    /**
     * <p>[概 要] 条件一覧テーブルリストデータモデルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected class KannithrhldCondListTableDataModel extends AbstractTableModel {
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
            OpeFstActSptListKanniThrhldJokenListBO value =
                (OpeFstActSptListKanniThrhldJokenListBO) tableData.get(row);
            switch (col) {
            case 0:
                // 条件名
                return value.getKanniShikiiNm();
            case 1:
                KaigyouTextArea kaigyouTextArea = new KaigyouTextArea();
                // 簡易しきい値条件
                StringBuffer kanniShikiJouken = new StringBuffer();
                // 簡易しきい値条件
                // 県域
                kanniShikiJouken.append(value.getBillNmDisp());
                kanniShikiJouken.append("\n");
                // 号器
                kanniShikiJouken.append(value.getSotNmDisp());
                if (value.getKeisokuUpDisp() != null && value.getKeisokuUpDisp().length() > 0) {
                    kanniShikiJouken.append("\n");
                    // 計測内容（上限）
                    kanniShikiJouken.append(value.getKeisokuUpDisp());
                }
                if (value.getKeisokuDownDisp() != null && value.getKeisokuDownDisp().length() > 0) {
                    kanniShikiJouken.append("\n");
                    // 計測内容（下限）
                    kanniShikiJouken.append(value.getKeisokuDownDisp());
                }
                kanniShikiJouken.append("\n");
                // 連絡先
                String renrakuNm = value.getRenrakuNm().substring(4);
                kaigyouTextArea.setPreferredwide(425 - 4 * 12);
                kaigyouTextArea.setText("");
                for (int i = 0; i < renrakuNm.length(); i++) {
                    kaigyouTextArea.append(renrakuNm.charAt(i));
                }
                renrakuNm = kaigyouTextArea.getText();
                // 連絡先を設定です。
                String tmp = renrakuNm;
                String renraku;
                if (tmp.charAt(tmp.length() - 1) == '\n') {
                    renraku = tmp.substring(0, tmp.length() - 1);
                } else {
                    renraku = tmp;
                }
                renraku = renraku.replaceAll("\n", "\n　　　　");
                renraku = renraku + "\n";
                kanniShikiJouken.append("連絡先：" + renraku);
                // 通知内容
                String tuchiNm = value.getTuchiNm().substring(5);
                kaigyouTextArea.setPreferredwide(425 - 5 * 12);
                kaigyouTextArea.setText("");
                for (int i = 0; i < tuchiNm.length(); i++) {
                    kaigyouTextArea.append(tuchiNm.charAt(i));
                }
                tuchiNm = kaigyouTextArea.getText();
                // 通知内容を設定です。
                tmp = tuchiNm;
                String tasuuchi;
                if (tmp.charAt(tmp.length() - 1) == '\n') {
                    tasuuchi = tmp.substring(0, tmp.length() - 1);
                } else {
                    tasuuchi = tmp;
                }
                tasuuchi = tasuuchi.replaceAll("\n", "\n　　　　　");
                tasuuchi = tasuuchi + "\n";
                kanniShikiJouken.append("通知内容：" + tasuuchi);
                // 終了予定日
                kanniShikiJouken.append(value.getEndYtiTimeDisp());
                return kanniShikiJouken.toString();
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
            OpeFstActSptListKanniThrhldJokenListBO value =
                (OpeFstActSptListKanniThrhldJokenListBO) tableData.get(row);
            if (!value.getSetJoYukoFlg()) {
            return ScreenColorConstants.CHAR_ERR_GENYOU;
            }
            return null;
        }

    }
    /**
     * <p>[概 要] 簡易しきい値WIZ通知内容の改行用テキストアリア内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected class KaigyouTextArea extends JTextArea {
        /**
         * 限定の横値
         */
        private int preferredwide = 0;
        /**
         * <p>[概 要] 内容追加。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param c 追加字符
         */
        public void append(char c) {
            char []tmp = {c};
            this.append(new String(tmp));
            // 改行判定
            if (this.getPreferredSize().width > preferredwide) {
                try {
                    this.getDocument().remove(this.getDocument().getLength() - 1, 1);
                } catch (BadLocationException e) {
                    // 自動生成された catch ブロック
                }
                this.append("\n");
                this.append(new String(tmp));
            }
        }
        
        /**
         * @param newPreferredwide preferredwide を設定。
         */
        public void setPreferredwide(int newPreferredwide) {
            preferredwide = newPreferredwide;
        }
    }
}

/*
 * $Log: KanniThrhldCondListTable.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

