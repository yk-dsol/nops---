package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ListSelectionModel;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumnModel;

import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiNoticeInfoJokenListBO;

/**
 * <p>[概 要] 条件一覧テーブル</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0417 SI修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 * @author 2008/04/01 胡 佳平 CW32-0417 SI修正
 */
public class CondListTable extends OpeFstActSptListBaseTable {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CondListTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * テーブルのtitleです。
     */
    private String[] columnNames = {};

    /**
     * <p> [概 要] コンストラクタです。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     * @param columnNames テーブルのtitle
     */
    public CondListTable(String[] columnNames) {
        super();
        this.columnNames = columnNames;
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        this.setFocusable(true);
        this.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        this.setModel(new CondListTableDataModel());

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
        ((CondListTableDataModel)this.getModel()).initList(newList);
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
        return ((CondListTableDataModel)this.getModel()).getColor(row);
    }
    /**
     * <p>[概 要] 条件一覧テーブルリストデータモデルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected class CondListTableDataModel extends AbstractTableModel {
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
            OpeFstActSptListTaioubunruiNoticeInfoJokenListBO value =
                (OpeFstActSptListTaioubunruiNoticeInfoJokenListBO) tableData.get(row);
            switch (col) {
            case 0:
                // 条件名
                if (value instanceof OpeFstActSptListNoticeInfoJokenListBO) {
                    return ((OpeFstActSptListNoticeInfoJokenListBO)value).getAlmSetJoNm();
                } else {
                    return ((OpeFstActSptListTaioubunruiJokenListBO)value).getTaioubunruiJokenNm();
                }
            case 1:
                /**
                 * 条件 設定
                 */
                StringBuffer jouken = new StringBuffer();
                // アラーム条件の場合
                if (value instanceof OpeFstActSptListNoticeInfoJokenListBO) {
                    String taioubunruiNmDisp = ((OpeFstActSptListNoticeInfoJokenListBO)value).getTaioubunruiNmDisp();
                    // 対応分類名称設定されている場合
                    if (taioubunruiNmDisp != null && taioubunruiNmDisp.length() > 0) {
                        jouken.append(taioubunruiNmDisp);
                    }
                }
                // 装置資産管理会社名称設定されている場合
                if (value.getSisnkaiSotNmDisp() != null
                        && value.getSisnkaiSotNmDisp().length() > 0) {
                    if (jouken.length() > 0) {
                        jouken.append("\n");
                    }
                    // ”設備資産管理会社：”＋返却パラメータの同項目を設定
                    jouken.append(value.getSisnkaiSotNmDisp());
                }
                // ビル資産管理会社名称設定されている場合
                if (value.getSisnkaiBillNmDisp() != null
                        && value.getSisnkaiBillNmDisp().length() > 0) {
                    //”ビル資産管理会社：”＋返却パラメータの同項目を設定
                    if (jouken.length() > 0) {
                        jouken.append("\n");
                    }
                    jouken.append(value.getSisnkaiBillNmDisp());
                    //県域支店名称＋”／”＋”サービスセンタ名称”＋”／”＋
                    //ビルランク名称＋”／”＋ビル名称
                }
                // 装置群名称設定されている場合
                if (value.getSotignNmDisp() != null
                        && value.getSotignNmDisp().length() > 0) {
                    //”設備群：”＋返却パラメータの同項目を設定
                    if (jouken.length() > 0) {
                        jouken.append("\n");
                    }
                    jouken.append(value.getSotignNmDisp());
                }
                // 装置種別群名称設定されている場合
                if (value.getSotisbtNmDisp() != null
                        && value.getSotisbtNmDisp().length() > 0) {
                    //”装置種別群：”＋返却パラメータの同項目を設定
                    if (jouken.length() > 0) {
                        jouken.append("\n");
                    }
                    jouken.append(value.getSotisbtNmDisp());
                }
                // ビル名称設定されている場合
                if (value.getBillNmDisp() != null
                        && value.getBillNmDisp().length() > 0) {
                    if (jouken.length() > 0) {
                        jouken.append("\n");
                    }
                    jouken.append(value.getBillNmDisp());
                }
                // 監視装置名称設定されている場合
                if (value.getSotNmDisp() != null
                        && value.getSotNmDisp().length() > 0) {
                    if (jouken.length() > 0) {
                        jouken.append("\n");
                    }
                    jouken.append(value.getSotNmDisp());
                }
                // 警報内容を設定する。
                List keihouList = value.getKeihouList();
                for (int j = 0; keihouList != null && j < keihouList.size(); j++) {
                    // CW32-0417 SI修正開始
                    ////1行目
                    //if (j == 0) {
                    //    if (jouken.length() > 0) {
                    //        jouken.append("\n");
                    //    }
                    //    OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) keihouList.get(j);
                    //    jouken.append(listBO.getKeihouNm());
                    ////2行目以降
                    //} else {
                    //    OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) keihouList.get(j);
                    //    jouken.append("\n");
                    //    jouken.append(listBO.getKeihouNm());
                    //}
                    // 警報リストの警報名称設定されている場合
                    String keihouNm = ((OpeFstActSptComKeihouNaiyoListBO) keihouList.get(j)).getKeihouNm();
                    if (keihouNm != null && keihouNm.length() > 0) {
                        //1行目
                        if (j == 0) {
                            if (jouken.length() > 0) {
                                jouken.append("\n");
                            }
                        //2行目以降
                        } else {
                            jouken.append("\n");
                        }
                        // 警報名称を設定
                        jouken.append(keihouNm);
                    }
                    // CW32-0417 SI修正終了
                }
                return jouken.toString();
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
            OpeFstActSptListTaioubunruiNoticeInfoJokenListBO value =
                (OpeFstActSptListTaioubunruiNoticeInfoJokenListBO) tableData.get(row);
            if (!value.getSetJoYukoFlg()) {
            return ScreenColorConstants.CHAR_ERR_GENYOU;
            }
            return null;
        }

    }

}

/*
 * $Log: CondListTable.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

