package jp.co.ntt_f.ops.client.support.common;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// IV-V1-2-1 追加終了

/**
 * <p>[概 要] セルに埋め込むボタンのアクションリスナのクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 明細行の一番左側に選択チェックボックスがあるテーブルのみ使用して下さい。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2026/02/24 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 * @author 2026/02/24 久保田 萌実 IV-V1-2-1 変更
 */
public class SComTableRowGroupActionListener implements ActionListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComTableRowGroupActionListener.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * セルに埋め込むボタンです。
     */
    private BaseButton button;

    /**
     * ボタンを設定した行グループです。
     */
    protected IBaseTableRowGroup group;

    /**
     * ポイント格納用です。
     */
    protected int pointInt = 0;

    /**
     * テーブルです。
     */
    private BaseTable table = null;

    /**
     * ボタン位置です。
     */
    int[] intJ = new int[10];

    /**
     * パネルの有り無しフラグです。
     */
    private boolean panelFlg = true;

    /**
     * 行を拡張した状態でボタンに表示されているテキストです。
     */
    public static final String NARROW_DOWN_TEXT = "▲";

    /**
     * 行を縮小した状態でボタンに表示されているテキストです。
     */
    public static final String OPEN_UP_TEXT = "▼";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 変更したいボタンのインデックスを指定します。</p>
     * <p>[備 考] 行にボタンが1つの場合です。</p>
     * @param button ボタンを設定した行グループ
     * @param pointInt group行のポイント位置
     * @param table テーブル
     * @param intJ ボタン位置
     * @param group 明細行グループ
     */
    public SComTableRowGroupActionListener(IBaseTableRowGroup group, BaseButton button, int pointInt,
                                            BaseTable table, int intJ) {
        this(group, button, pointInt, table, intJ, 0, 0, 0);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 変更したいボタンのインデックスを指定します。</p>
     * <p>[備 考] 行にボタンが1つの場合です。</p>
     * @param button ボタンを設定した行グループ
     * @param pointInt group行のポイント位置
     * @param table テーブル
     * @param intJ ボタン位置
     * @param group 明細行グループ
     * @param panelFlg パネルがあるかどうか。
     */
    public SComTableRowGroupActionListener(IBaseTableRowGroup group, BaseButton button, int pointInt,
                                            BaseTable table, int intJ, boolean panelFlg) {
        this(group, button, pointInt, table, intJ, 0, 0, 0);
        this.panelFlg = panelFlg;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 変更したいボタンのインデックスを指定します。</p>
     * <p>[備 考] 行にボタンが2つの場合です。</p>
     * @param group 明細行グループ
     * @param button ボタンを設定した行グループ
     * @param pointInt group行のポイント位置
     * @param table テーブル
     * @param intJ ボタン位置
     * @param intJ2 ボタン位置2
     */
    public SComTableRowGroupActionListener(IBaseTableRowGroup group, BaseButton button, int pointInt,
                                            BaseTable table, int intJ, int intJ2) {
        this(group, button, pointInt, table, intJ, intJ2, 0, 0);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 変更したいボタンのインデックスを指定します。</p>
     * <p>[備 考] 行にボタンが2つの場合です。</p>
     * @param group 明細行グループ
     * @param button ボタンを設定した行グループ
     * @param pointInt group行のポイント位置
     * @param table テーブル
     * @param intJ ボタン位置
     * @param intJ2 ボタン位置2
     * @param panelFlg パネルがあるかどうか。
     */
    public SComTableRowGroupActionListener(IBaseTableRowGroup group, BaseButton button, int pointInt,
                                            BaseTable table, int intJ, int intJ2, boolean panelFlg) {
        this(group, button, pointInt, table, intJ, intJ2, 0, 0);
        this.panelFlg = panelFlg;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 変更したいボタンのインデックスを指定します。</p>
     * <p>[備 考] 行にボタンが4つの場合です。</p>
     * @param group 明細行グループ
     * @param button ボタンを設定した行グループ
     * @param pointInt group行のポイント位置
     * @param table テーブル
     * @param intJ ボタン位置
     * @param intJ2 ボタン位置2
     * @param intJ3 ボタン位置3
     */
    public SComTableRowGroupActionListener(IBaseTableRowGroup group, BaseButton button, int pointInt,
                                            BaseTable table, int intJ, int intJ2, int intJ3) {
        this(group, button, pointInt, table, intJ, intJ2, intJ3, 0);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 変更したいボタンのインデックスを指定します。</p>
     * <p>[備 考] 行にボタンが4つの場合です。</p>
     * @param group 明細行グループ
     * @param button ボタンを設定した行グループ
     * @param pointInt group行のポイント位置
     * @param table テーブル
     * @param intJ ボタン位置
     * @param intJ2 ボタン位置2
     * @param intJ3 ボタン位置3
     * @param panelFlg パネルがあるかどうか。
     */
    public SComTableRowGroupActionListener(IBaseTableRowGroup group, BaseButton button, int pointInt,
                                            BaseTable table, int intJ, int intJ2, int intJ3, boolean panelFlg) {
        this(group, button, pointInt, table, intJ, intJ2, intJ3, 0);
        this.panelFlg = panelFlg;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 変更したいボタンのインデックスを指定します。</p>
     * <p>[備 考] 行にボタンが4つの場合です。</p>
     * @param group 明細行グループ
     * @param button ボタンを設定した行グループ
     * @param pointInt group行のポイント位置
     * @param table テーブル
     * @param intJ ボタン位置
     * @param intJ2 ボタン位置2
     * @param intJ3 ボタン位置3
     * @param intJ4 ボタン位置4
     */
    public SComTableRowGroupActionListener(IBaseTableRowGroup group, BaseButton button, int pointInt,
                                            BaseTable table, int intJ, int intJ2, int intJ3, int intJ4) {
        this.button = button;
        this.group = group;
        this.pointInt = pointInt;
        this.table = table;
        this.intJ[0] = intJ;
        this.intJ[1] = intJ2;
        this.intJ[2] = intJ3;
        this.intJ[3] = intJ4;
    }

    /**
     * <p>[概 要] セルに埋め込むボタンのアクションを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    public void actionPerformed(ActionEvent event) {

        //表示状態フラグを反転して取得
        boolean hidden = !group.getTableRow(pointInt).isHidden();

        int rowCount = group.getGroupRowCount();

        BaseButton buttonRow = null;

        int j = 0;
        while (intJ[j] != 0) {
            //行からボタンを取得する
            IBaseTableRow row = group.getTableRow(0);
            if (panelFlg) {
                TableCellPanel panel = (TableCellPanel)row.getValueAt(intJ[j]);
                if (panel != null && 1 == panel.getComponentCount()) {
                    buttonRow = (BaseButton)panel.getComponent(0);
                }
            } else {
                // パネルがない場合、直接取り出します。
                buttonRow = (BaseButton)row.getValueAt(intJ[j]);
            }

            //明細行があるとき
            if (pointInt <= rowCount) {

                if (!hidden) {
                    //明細行が表示状態である場合
                    button.setText(NARROW_DOWN_TEXT);
                    if (buttonRow != null) {
                        buttonRow.setText(NARROW_DOWN_TEXT);
                    }
                } else {
                    button.setText(OPEN_UP_TEXT);
                    if (buttonRow != null) {
                        buttonRow.setText(OPEN_UP_TEXT);
                    }
                }

                // IV-V1-2-1 修正開始
                //BaseTableDataView view = (BaseTableDataView) table.getDataView();
                //int viewRowIndex = view.getViewRowIndex(group);
                int viewRowIndex = table.getRowIndexView(group);
                // IV-V1-2-1 修正終了

                if (0 <= viewRowIndex) {

                    for (int i = pointInt; i < rowCount; i++) {
                        int index = viewRowIndex + i;
                        IBaseTableRow tablerow = group.getTableRow(i);
                        tablerow.setHidden(hidden);
                        // IV-V1-2-1 修正行
                        //table.setRowHidden(index, tablerow.isHidden());
                        table.setRowHidden(index, tablerow.isHidden(), group, tablerow);
                    }
                }
            }
            j++;
        }
    }
}

/*
 * $Log: SComTableRowGroupActionListener.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
