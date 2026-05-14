package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.awt.Rectangle;
import java.awt.event.AdjustmentEvent;
import java.awt.event.AdjustmentListener;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
//CWK2-0227PT2 削除開始
//import java.awt.event.MouseEvent;
//CWK2-0227PT2 削除終了
//IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import javax.swing.JScrollBar;
//IV-V1-2-1 追加行
import javax.swing.JScrollPane;


/**
 * <p>[概 要] 遠隔制御装置実施マルチスクロールテーブルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/06/29 CWK2-0227PT2 対応。</p>
 * <p>[履 歴] 2026/03/06 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/06/29 伊藤正顕 CWK2-0227 PT2 故障改修
 * @author 2026/03/06 竹村昇丸 IV-V1-2-1 変更
 */
final class SeigyoEquipExecuteMultiScrollTable extends BaseTable implements
                AdjustmentListener, ComponentListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeigyoEquipExecuteMultiScrollTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * テーブル一行の高さです。
     */
    static final int TABLE_ROW_HEIGHT = 21;

    /**
     * 遠隔制御装置実施マルチスクロールテーブルです。
     */
    private SeigyoEquipExecuteMultiScrollTable table;

    /**
     * スクロールバーです。
     */
    private JScrollBar viewScrollBar;

    //IV-V1-2-1 追加開始
    /**
     * スクロールペインです。
     */
    private JScrollPane scrollPane;

    //IV-V1-2-1 追加終了
    // IV-V1-2-1 削除開始
    ///**
    // * ツールチップの文字列です。
    // */
    //private String toolTipText;
    // IV-V1-2-1 削除終了
    /**
     * ツールチップの文字列です。
     */
    private int tableRowCount;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    //IV-V1-2-1 修正開始
    //SeigyoEquipExecuteMultiScrollTable() {
    SeigyoEquipExecuteMultiScrollTable(BaseTableDataModel model, int[] columnWidth) {

        //super();
        super(model, columnWidth);
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] スクロールバーの可視、不可視を設定します。</p>
     * <p>[詳 細] 1.相手のテーブル行数と自分のテーブル行数を比較します。
     * <p>        2.テーブル行数サイズとテーブル全体サイズを比較します。
     * <p>        3.テーブル行数サイズの方が大きい場合、スクロールバーを可視に設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setVisibleScrollBar() {

        // 可視フラグ
        boolean visibleFlg = false;

        int rowCount1 = table.getTableRowCount();
        int rowCount2 = this.getTableRowCount();

        if (rowCount1 > rowCount2) {

            int tableRowSize = (rowCount1 + 1) * TABLE_ROW_HEIGHT;

            if (tableRowSize > table.getHeight()) {
                visibleFlg = true;
            }
        } else {

            int tableRowSize = (rowCount2 + 1) * TABLE_ROW_HEIGHT;

            if (tableRowSize > this.getHeight()) {
                visibleFlg = true;
            }
        }

        viewScrollBar.setVisible(visibleFlg);
    }
    
    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] スクロールバーの表示・非表示を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newViewScrollBar スクロールバー
     */
    public void setVertSBDisplay(int policy) {
      if (this.getParent() instanceof JScrollPane) {
          JScrollPane scrollPane = (JScrollPane) this.getParent();
          if (policy == JScrollPane.VERTICAL_SCROLLBAR_NEVER) {
              scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
          } else if (policy == JScrollPane.VERTICAL_SCROLLBAR_ALWAYS) {
              scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
          } else {
              scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
          }
      }
    }
    //IV-V1-2-1 追加終了


    /**
     * <p>[概 要] スクロールバーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newViewScrollBar スクロールバー
     */
    void setViewScrollBar(JScrollBar newViewScrollBar) {

        viewScrollBar = newViewScrollBar;
        viewScrollBar.addComponentListener(this);
        viewScrollBar.addAdjustmentListener(this);

    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] JScrollPaneを設定します。</p>
     * <p>[詳 細] JTable用のスクロールバー取得のため。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScrollPane JScrollPane
     */
    void setScrollPane(JScrollPane newScrollPane) {
        this.scrollPane = newScrollPane;
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] マルチスクロールテーブルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTable マルチスクロールテーブル
     */
    void setMultiScrollTable(SeigyoEquipExecuteMultiScrollTable newTable) {

        table = newTable;
        //IV-V1-2-1 修正開始
        //getVertSB().addAdjustmentListener(this);
        if (scrollPane != null) {
            scrollPane.getVerticalScrollBar().addAdjustmentListener(this);
        }
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] テーブル行数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル行数
     */
    int getTableRowCount() {

        return tableRowCount;
    }


    /**
     * <p>[概 要] テーブル行数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] テーブル行数が論理的 null の場合は、初期値 0 を設定します。</p>
     * @param newTableRowCount テーブル行数
     */
    void setTableRowCount(int newTableRowCount) {

        if (newTableRowCount != NullValueConstants.INT_NULL) {

            tableRowCount += newTableRowCount;
        } else {

            tableRowCount = 0;
        }
    }


    /**
     * <p>[概 要] スクロールバーの位置を調整します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベント
     */
    public void adjustmentValueChanged(AdjustmentEvent e) {
    	
        //IV-V1-2-1 追加行
        JScrollBar vsb = (scrollPane != null) ? scrollPane.getVerticalScrollBar() : null;
        if (e != null && e.getSource() == viewScrollBar) {

            // スクロールバーのスクロールバー比率
            int v1 = viewScrollBar.getValue();

            // 本テーブルのスクロールバー比率
            //IV-V1-2-1 修正開始
            //int v2 = vsb.getValue();
            int v2 = (vsb != null) ? vsb.getValue() : 0;
            if (v1 != v2) {
                if (vsb != null) {
                	// 対象テーブルのスクロールバー比率を設定
                    vsb.setValue(v1);
                }
            }
        } else if (e == null || (vsb != null && e.getSource() == vsb)) {
            JScrollBar tableVsb = (table != null && table.scrollPane != null) ? table.scrollPane.getVerticalScrollBar() : null;
            // 対象テーブルのスクロールバー最大値
            int m1 = (tableVsb != null) ? tableVsb.getMaximum() : 0;

            // 本テーブルのスクロールバー最大値
            int m2 = (vsb != null) ? vsb.getMaximum() : 0;

            if (m1 < m2) {
                if (viewScrollBar.getMaximum() != m2) {

                    // 本テーブルのスクロールバー最大値を設定
                    this.viewScrollBar.setMaximum(m2);
                }
            }
        }
        //IV-V1-2-1 修正終了
        // スクロールバーの可視設定
        setVisibleScrollBar();
    }


    /**
     * <p>[概 要] コンポーネントのサイズが変わると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベント
     */
    public void componentResized(ComponentEvent e) {

        Rectangle scrlRect = viewScrollBar.getBounds();

        // リサイズ後のスクロールバーの高さを取得
        double scrldHeight = scrlRect.getHeight();

        // リサイズ幅分の可視量を増量
        int scrliHeight = (int) Math.ceil(scrldHeight);
        viewScrollBar.setVisibleAmount(scrliHeight);

        // スクロールバーの可視設定
        setVisibleScrollBar();
    }


    /**
     * <p>[概 要] コンポーネントが不可視になると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベント
     */
    public void componentHidden(ComponentEvent e) {

        // nothing to do
    }


    /**
     * <p>[概 要] コンポーネントの位置が変わると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベント
     */
    public void componentMoved(ComponentEvent e) {

        // nothing to do
    }


    /**
     * <p>[概 要] コンポーネントが可視になると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベント
     */
    public void componentShown(ComponentEvent e) {

        // nothing to do
    }


    /**
     * <p>[概 要] ツールチップの文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0227PT2故障対応により削除。</p>
     * @param event マウスイベント
     * @return ツールチップの文字列
     */
//    public String getToolTipText(MouseEvent event) {
//
//        return toolTipText;
//    }


    /**
     * <p>[概 要] ツールチップの文字列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0227PT2故障対応により削除。</p>
     * @param newToolTipText ツールチップの文字列
     */
//    public void setToolTipText(String newToolTipText) {
//
//        toolTipText = newToolTipText;
//    }

}

/*
 * $Log: SeigyoEquipExecuteMultiScrollTable.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */