package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist;

// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
// IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractMonitoringRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.jtable.AbstractMonitoringRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;

// IV-V1-2-1 削除行
//import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 停電監視更新ビル一覧機能で使用する行グループです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/23 CW22-0234  SI 修正</p>
 * <p>[履 歴] 2026/03/13 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2007, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/23 浅野 智博 CW22-0234 SI バグ修正
 * @author 2026/03/13 石井 大樹 IV-V1-2-1 変更
 */
final class PowerfailMonitorUpdBilListRowGroup extends AbstractMonitoringRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorUpdBilListRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * テーブルの行の1行目を表します。
     */
    static final int FIRST_TABLE_ROW = 0;

    /**
     * ビル名の列番(0)です。
     */
    static final int BILL_COL = 0;

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[][] TABLE_COLUMN_HEADER = {
        {""}
    };

    /**
     * 該当データ無し時のメッセージです。
     */
    // CW22-0234SI 修正開始
    //private static final String MESSAGE_NODATA = "更新対象のビルは存在しません";
    private static final String MESSAGE_NODATA = "更新ビル情報はありません。";
    // CW22-0234SI 修正終了

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEADER[0].length;

    /**
     * 発生中のセルスタイルです。
     */
    static final BaseCellStyle GEN_CELLSTYLE;
    static {
        GEN_CELLSTYLE = new BaseCellStyle();
        GEN_CELLSTYLE.setBackground(ScreenColorConstants.BACK_POWERFAIL);
        // IV-V1-2-1 変更開始
        // GEN_CELLSTYLE.setHorizontalAlignment(JCTableEnum.LEFT);
        // GEN_CELLSTYLE.setVerticalAlignment(JCTableEnum.CENTER);
        MyBevelBorder border = new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED);
        GEN_CELLSTYLE.setBorder(border);
        GEN_CELLSTYLE.setVerticalAlignment(BILL_COL);
        // IV-V1-2-1 変更終了
    }

    /**
     * 復旧のセルスタイルです。
     */
    static final BaseCellStyle REST_CELLSTYLE;
    static {
        REST_CELLSTYLE = new BaseCellStyle();
        // IV-V1-2-1 変更開始
        // REST_CELLSTYLE.setHorizontalAlignment(JCTableEnum.LEFT);
        // REST_CELLSTYLE.setVerticalAlignment(JCTableEnum.CENTER);
        MyBevelBorder border = new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED);
        REST_CELLSTYLE.setBorder(border);
        REST_CELLSTYLE.setVerticalAlignment(BILL_COL);
        // IV-V1-2-1 変更終了
    }

    /**
     * 停電監視更新ビル一覧機能で使用する警報情報です。
     */
    private PowerfailMonitorUpdBilListBillInfo billInfo = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfo 停電監視更新ビル一覧機能で使用するビル情報
     */
    PowerfailMonitorUpdBilListRowGroup(PowerfailMonitorUpdBilListBillInfo newBillInfo) {

        super(TABLE_COLUMN_SIZE);
        this.billInfo = newBillInfo;

        // 行初期処理
        createRow();
    }

    /**
     * <p>[概 要] 行の初期処理を行います。</p>
     * <p>[詳 細] 行グループ内の行に初期設定、および値の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createRow() {

        String dispMsg = null;
        if (billInfo.getBillId() == null) {
            dispMsg = MESSAGE_NODATA;
        } else {
            dispMsg = billInfo.getTableBillRk() + billInfo.getTableBillNm();
        }

        //----------------------------
        // 1行目の項目設定処理
        //----------------------------
        // 1行目クラスのインスタンスを生成
        FirstTableRow firstRow = new FirstTableRow(getColumnSize());

        // IV-V1-2-1 追加行
        firstRow.setHeight(21);
        firstRow.setBill(dispMsg);

        // 行グループに1行目追加
        this.addTableRow(firstRow);
    }

    /**
     * <p>[概 要] データ無しの行グループを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたカラムヘッダー
     */
    static PowerfailMonitorUpdBilListRowGroup createNoDataRowGroup() {

        // 行グループの生成
        PowerfailMonitorUpdBilListRowGroup rowGroup = new PowerfailMonitorUpdBilListRowGroup(
                new PowerfailMonitorUpdBilListBillInfo());

        return rowGroup;
    }

    /**
     * <p>[概 要] この行グループに紐付くビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報
     */
    PowerfailMonitorUpdBilListBillInfo getBillInfo() {

        return billInfo;
    }

    /**
     * <p>[概 要] この行グループに紐付くビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfo この行グループに紐付くビル情報
     */
    void setBillInfo(PowerfailMonitorUpdBilListBillInfo newBillInfo) {
        billInfo = newBillInfo;
    }

    /**
     * <p>[概 要] 行グループ内の1行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/01/16 原口 雅則 初版
     */
    final class FirstTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailMonitorUpdBilListRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化処理を呼び出します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize カラムサイズ
         */
        FirstTableRow(int newColumnSize) {

            super(newColumnSize);

            // 各セル初期化処理
            createCell();
        }

        /**
         * <p>[概 要] 初期化処理を行います。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private void createCell() {

            BaseCellStyle cellStyle = null;
            if (billInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING) {
                // セルスタイルの設定
                cellStyle = GEN_CELLSTYLE;
            } else {
                cellStyle = REST_CELLSTYLE;
            }
            this.setCellStyleAt(cellStyle, BILL_COL);
        }

        /**
         * <p>[概 要] ビル名称を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newBill ビル名称
         */
        void setBill(String newBill) {

            this.setValueAt(newBill, BILL_COL);
        }
    }
}

/*
 * $Log: PowerfailMonitorUpdBilListRowGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
