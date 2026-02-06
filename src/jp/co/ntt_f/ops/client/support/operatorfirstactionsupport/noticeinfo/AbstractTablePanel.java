package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;


import jp.co.ntt_f.ops.client.base.gui.widgets.BaseScrollPane;
import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.BaseJTable;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;

/**
 * <p>[概 要] 抽象のテーブルパネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/9 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/9 方頴慧 初版
 */
public abstract class AbstractTablePanel extends BaseScrollPane {

    /**
     * テーブルです
     */
    private BaseJTable table = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractTablePanel() {
        super();
        this.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        this.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        this.setBackground(BaseColorConstants.BACK_WIDGETS);
        this.getViewport().setBackground(ScreenColorConstants.BACK_TABLE_AREA);
    }
    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void refreshView() {
        this.setViewportView(table);
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newtable 設定のテーブル
     */
    public void setTable(BaseJTable newtable) {
        this.table = newtable;
    }

    /**
     * <p>[概 要] テーブル取得を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    public BaseJTable getKeihoTable() {
        return this.table;
    }

}

/*
 * $Log: AbstractTablePanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */