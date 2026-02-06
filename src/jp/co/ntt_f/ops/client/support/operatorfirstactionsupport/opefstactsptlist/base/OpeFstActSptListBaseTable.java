package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base;

import java.awt.Color;
import java.util.List;
import java.util.Vector;

import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.BaseJTable;

/**
 * <p>[概 要] オペレータ初動サポート一覧表示画面汎用テーブル</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 */
public abstract class OpeFstActSptListBaseTable extends BaseJTable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListBaseTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * テーブルのmodelです。
     */
    protected DefaultTableModel tableModel = null;

    /**
     * <p> [概 要] コンストラクタです。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] 特にありません。</p>
     */
    public OpeFstActSptListBaseTable() {
        super(new DefaultTableModel());
    }
    /**
     * <p> [概 要] コンストラクタです。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] 特にありません。</p>
     * @param columnNames テーブルのtitle
     */
    public OpeFstActSptListBaseTable(String[] columnNames) {
        super(new DefaultTableModel());
        tableModel = new DefaultTableModel(columnNames, 0);
        initialize();
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDm 設定のテーブルモデル
     */
    public OpeFstActSptListBaseTable(DefaultTableModel newDm) {
        super(newDm);
        tableModel = newDm;
        initialize();
    }
    /**
     * <p> [概 要] コンストラクタです。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     * @param columnNames テーブルのtitle
     */
    public OpeFstActSptListBaseTable(Vector columnNames) {
        super(new DefaultTableModel());

        tableModel = new DefaultTableModel(columnNames, 0);

        initialize();

    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        this.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.setModel(tableModel);

        this.setFocusable(true);

    }
    /**
     * <p>[概 要] tableの内容全部削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void delAllValue() {
        this.getSelectionModel().clearSelection();
        int count = tableModel.getRowCount();
        for (int i = 0; i < count; i++) {
            tableModel.removeRow(0);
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
        return this.getForeground();
    }
    /**
     * <p>[概 要] テープルの内容設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newList テーブル内容です。
     */
    public abstract void initList(List newList);
}

/*
 * $Log: OpeFstActSptListBaseTable.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
