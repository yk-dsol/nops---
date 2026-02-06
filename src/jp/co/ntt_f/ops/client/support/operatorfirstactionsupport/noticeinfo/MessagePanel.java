
package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.BaseJTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.TextAreaCellRenderer;
// CW32-0419SI 追加開始
import jp.co.ntt_f.ops.client.common.constants.NoticeInfoKanniKindConstants;
// CW32-0419SI 追加終了

/**
 * <p>[概 要] 通知内容パネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/18 v3_2-35 新規
 *            2008/03/29 CW32-0413SI 修正
 *            2008/04/02 CW32-0419SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/18 方 頴慧  初版
 * @author 2008/03/29 方 頴慧  CW32-0413SI 修正
 * @author 2008/04/02 方 頴慧  CW32-0419SI 修正
 */
public class MessagePanel extends AbstractTablePanel {

    /**
     * テーブルです
     */
    private BaseJTable table;

    /**
     * カラム名称です。
     */
    // CW32-0413SI 修正開始
    //private String[] columnNames = {" 連絡先 ／ 通知内容"};
    private String[] columnNames = {" 連絡先／通知内容"};
    // CW32-0413SI 修正終了

    /**
     * データ切替テーブルのモデルです。
     */
    private MessageTableModel refFronttableModel;

    /**
     * データ切替テーブルのモデルです。
     */
    private MessageTableModel refBacktabletModel;

    // CW32-0419SI 追加開始
    /**
     * 簡易しきい値終了通知内容です。
     */
    private static final String TEXT_KANNIEND = "終了予定日時となりました。簡易しきい値監視を継続するか問い合わせて下さい。\n"
                                              + "【確認】ボタンで簡易しきい値監視を終了します。\n"
                                              +	"継続する場合は、【再設定】で終了予定を延長して下さい。";
    // CW32-0419SI 追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MessagePanel() {
        super();
        refFronttableModel = new MessageTableModel(columnNames);
        refBacktabletModel = new MessageTableModel(columnNames);

        table = new BaseJTable(refFronttableModel);
        // 選択中セルのデフォルト背景色を設定。
        table.setSelectionBackground(table.getBackground());
        // 選択中選択セルのデフォルト前景色を設定。
        table.setSelectionForeground(table.getSelectionForeground());

        this.add(table);

        this.setViewportView(table);

        super.setTable(table);

    }

    /**
     * <p>[概 要] 通知内容テーブル表示更新(front/backの入れ替え)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageList 　アラーム通知リスト
     */

    public void updateMessagetTable(List newMessageList) {

        MessageTableModel tmpBillListData;
        // 最新データを設定
        refBacktabletModel.initList(newMessageList);
        // テーブルのデータを更新
        table.setModel(refBacktabletModel);
        ((MessageTableModel) table.getModel()).fireTableDataChanged();
        // テーブルモデルの変換
        tmpBillListData = refBacktabletModel;
        refBacktabletModel = refFronttableModel;
        refFronttableModel = tmpBillListData;

        // テーブル形式設定
        TableColumnModel col = table.getColumnModel();
        col.getColumn(0).setMinWidth(604);
        col.getColumn(0).setMaxWidth(604);
        table.setRowHeight(105);
        table.setRowSelectionAllowed(false);

        TextAreaCellRenderer renderer = new TextAreaCellRenderer();
        // 文字によって改行設定
        renderer.setWrapStyleWord(true);
        col.getColumn(0).setCellRenderer(renderer);
    }

    /**
     * <p>[概 要] アラームペイン表示テーブルデータへ変換するクラス。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2008/01/16 v3_2-35 新規</p>
     * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 方頴慧 初版
     */
     class MessageTableModel extends DefaultTableModel {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MessagePanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * アラーム通知情報リストです。
         */
        private List infoList;
        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param columnNames テーブルヘッダ
         */
        public MessageTableModel(String[] columnNames) {
            super(columnNames, 0);
            infoList = new ArrayList();
        }

        /**
         * <p>[概 要] アラームリストペインのテーブル件数を返すです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報件数
         */
        public int getRowCount() {
            return 1;
        }

        /**
         * <p>[概 要] アラームペインのテーブル表示内容を返すです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param row テーブル行
         * @param col テーブル列
         * @return 警報表示内容
         */
        public Object getValueAt(int row, int col) {
            NoticeKnniCommonInfo alarm = new NoticeKnniCommonInfo();
            if (infoList != null && infoList.size() > 0) {
                alarm = (NoticeKnniCommonInfo)infoList.get(0);
            }
            StringBuffer temp = new StringBuffer();

            if (col == 0) {
                // 通知先／通知内容データを更新
                temp.append(alarm.getContactTo());
                temp.append("\n");
                // CW32-0419SI 修正開始
                //temp.append(alarm.getInfoContent());
                if (alarm.getNoticeInfoFlg() == NoticeInfoKanniKindConstants.KANNIEND_FLG) {
                    temp.append(TEXT_KANNIEND);
                } else {
                    temp.append(alarm.getInfoContent());
                }
                // CW32-0419SI 修正終了
                return temp.toString();
            } else {
                return temp.toString();
            }
        }

        /**
         * <p>[概 要] 警報リスト初期化。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newList 初期化リスト
         */
        public void initList(List newList) {

            infoList.clear();
            if (newList != null) {
                infoList.addAll(newList);
            }
        }
     }

}
/*
 * $Log: MessagePanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */