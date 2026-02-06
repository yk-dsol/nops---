package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.TableColumnModel;


import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.BaseJTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.TextAreaCellRenderer;

/**
 * <p>[概 要] 通知内容パネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。 </p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規
 *            2012/08/27 CWII-1531 SIバグ修正</p>
 * <p>Copyright(c) 2008, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p> $Revision: 1.1.1.1 $ </p>
 *  @author 2008/01/16 方頴慧 初版
 *  @author 2012/08/31 林 範そく CWII-1531 SIバグ修正
 */
public class NoticeListPanel extends AbstractTablePanel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeListPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * テーブルです
     */
    private BaseJTable table = null;

    /**
     * 警報格納されているリスト。
     */
    private List noticeListData = null;

    /**
     * アラーム通知情報のテーブルカラムヘッダのデータです。
     */
    private String[] columnNames = {" アラーム名称", " 通知日時"};

    /**
     * データ切替テーブルのモデルです。
     */
    private NoticeListTableModel refFronttableModel;

    /**
     * データ切替テーブルのモデルです。
     */
    private NoticeListTableModel refBacktabletModel;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeListPanel() {
        super();

        refFronttableModel = new NoticeListTableModel(columnNames);
        refBacktabletModel = new NoticeListTableModel(columnNames);

        table = new BaseJTable(refFronttableModel);
        // 選択中セルのデフォルト背景色を設定。
        table.setSelectionBackground(table.getBackground());
        // 選択中選択セルのデフォルト前景色を設定。
        table.setSelectionForeground(table.getSelectionForeground());
        // 行を不可選択に設定
        table.setRowSelectionAllowed(false);
        // データモデルを設定
        table.setModel(refFronttableModel);
        // テーブルデータリスト
        noticeListData = new ArrayList();
        // テーブルを設定
        this.add(table);
        this.setViewportView(table);

        super.setTable(table);

    }

    /**
     * <p>[概 要] アラーム通知リストテーブル表示更新(front/backの入れ替え)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeList 　アラーム通知リスト
     */

    public void updateNoticeListTable(List newNoticeList) {

        NoticeListTableModel tmpBillListData;
        // 最新データを設定
        refBacktabletModel.initList(newNoticeList);
        // テーブルのデータを更新
        table.setModel(refBacktabletModel);
        ((NoticeListTableModel) table.getModel()).fireTableDataChanged();
        // テーブルモデルの変換
        tmpBillListData = refBacktabletModel;
        refBacktabletModel = refFronttableModel;
        refFronttableModel = tmpBillListData;
        // テーブルコラムを設定
        TableColumnModel col = table.getColumnModel();
        // CWII-1531 SI 修正開始
        //col.getColumn(0).setMinWidth(104);
        //col.getColumn(0).setMaxWidth(104);
        col.getColumn(0).setMinWidth(111);
        col.getColumn(0).setMaxWidth(111);
        // CWII-1531 SI 修正終了
        col.getColumn(1).setMinWidth(77);
        col.getColumn(1).setMaxWidth(77);
        // テーブルのセルを設定
        TextAreaCellRenderer renderer = new TextAreaCellRenderer();
        // 文字によって改行設定
        renderer.setWrapStyleWord(true);
        col.getColumn(0).setCellRenderer(renderer);
    }

}

/*
 * $Log: NoticeListPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */