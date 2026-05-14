package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter;

//IV-V1-2-3 追加行
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
//IV-V1-2-1 追加行
import javax.swing.border.BevelBorder;

// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
//v3_1-43 追加開始
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.AbstractGenSttnListAlarmInfo;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.AbstractGenSttnListRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.AbstractGenSttnListRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComAlarmKindInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
//IV-V1-2-1 追加行
import java.awt.Color;

// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] B系警報発生状況一覧（フィルタ）機能で使用する行グループです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/10/31 v3_1-43 変更</p>
 *            2026/03/09 IV-V1-2-1 変更。</p>
 *            2026/03/09 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2007/10/31 宮澤 宇寛 v3_1-43 変更
 * @author 2026/03/09 申 晙燮 IV-V1-2-1 変更
 * @author 2026/03/09 申 晙燮 IV-V1-2-3 変更
 */
final class BkupAlarmGenSttnListFilterRowGroup extends AbstractGenSttnListRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupAlarmGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * エリア、県域、サービスセンタ項目の列番です。
     */
    static final int CELL_AREA = 0;

    /**
     * ビル、フロア、ＲＥ状態項目の列番です。
     */
    static final int CELL_BILL = 1;

    //IV-V1-2-1 追加行
    /**
     * ビル、フロア特異情報項目の列番です。
     */
    static final int CELL_BILL_TOKUI = 2;

    /**
     * 設備・号器、資産管理会社、設備状態項目の列番です。
     */
    //IV-V1-2-1 変更行
    //static final int CELL_EQUIP = 2;
    static final int CELL_EQUIP = 3;

    //IV-V1-2-1 追加行
    /**
     * 設備・号器、資産管理会社特異情報項目の列番です。
     */
    static final int CELL_EQUIP_TOKUI = 4;

    /**
     * 警報種別・発生日時、警報内容、対応分類項目の列番です。
     */
    //IV-V1-2-1 変更行
    //static final int CELL_ALARM = 3;
    static final int CELL_ALARM = 5;

    //IV-V1-2-1 追加行
    /**
     * 警報種別・発生日時、警報内容特異情報項目の列番です。
     */
    static final int CELL_ALARM_TOKUI = 6;

    /**
     * マスク情報(多発)項目の列番です。
     */
    //IV-V1-2-1 変更行
    //static final int CELL_MASK_MANY = 4;
    static final int CELL_MASK_MANY = 7;

    //v3_1-43 追加開始
    /**
     * 項目の最大数です。
     */
    //IV-V1-2-1 変更行
    //static final int CELL_MAX_COL = 5;
    static final int CELL_MAX_COL = 8;

    /**
     * ＲＥ状態(Ｂ系監視中)の画面表示文字列です。
     */
    private static final String STR_BKUP = "Ｂ系監視中";

    /**
     * 最新多発警報マスク中フラグの判定用文字列です。
     */
    private static final String STR_MASK_MANY = "●";
    //v3_1-43 追加終了

    /**
     * テーブルカラムヘッダーの値です。
     */
    // IV-V1-2-1 変更開始
    private static final String[][] TABLE_COLUMN_HEDAER = {
            //{"エリア\n県域\nサービスセンタ", "ビル\nフロア\n", "設備・号器\n資産管理会社\n",
                //"警報種別・発生日時\n警報内容\n", "マスク"},
               //{"", "", "", "", "情報"},
               //{"", "", "", "", "多発"}
            {"エリ","ビル", "","設備・号器","","警報種別・発生日時","","マスク"},
            {"県域","フロア","", "資産管理会社","","警報内容","","情報"},
            {"サービスセンタ","", "", "","","","","多発"}
    };
    // IV-V1-2-1 変更終了

    /**
     * テーブルカラムヘッダーの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * テーブルの行の表示、非表示の境界となる行数を表します。
     */
    public static final int DISP_ROW_BOUND = 3;

    /**
     * テーブルカラムヘッダーのカラムの幅です。
     */
    // IV-V1-2-1 変更行
    //public static final int[] TABLE_COLUMN_WIDTH = {135, 220, 251, 253, 45};
    public static final int[] TABLE_COLUMN_WIDTH = {135, 220, 25, 251, 25, 253, 25, 45};

    // IV-V1-2-1 追加行
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_HEADER_ROW_HEIGHT = 23;

    // IV-V1-2-1 追加行
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 23;

    /**
     * B系警報発生状況一覧（フィルタ）機能で使用する警報情報です。
     */
    private BkupAlarmGenSttnListFilterAlarmInfo alarmInfo = null;

    /**
     * B系警報発生状況一覧（フィルタ）機能の画面です。
     */
    private BkupAlarmGenSttnListFilterCL frame = null;

    /**
     * 発生状況一覧用の警報・端子種別設定情報です。
     */
    private GenSttnListComAlarmKindInfo genComAlarmKindInfo = GenSttnListComAlarmKindInfo.getInstance();

    // IV-V1-2-3 追加開始
    /**
     * 特異情報有りマークです。
     */
    private static final ImageIcon IMAGE_ICON_UPDATE =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "tokui_mark_s.gif");
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame B系警報発生状況一覧（フィルタ）機能の画面
     * @param alarmInfo B系警報発生状況一覧（フィルタ）機能で使用する警報情報
     */
    public BkupAlarmGenSttnListFilterRowGroup(BkupAlarmGenSttnListFilterCL frame,
                                          BkupAlarmGenSttnListFilterAlarmInfo alarmInfo) {

        super(TABLE_COLUMN_SIZE);
        this.frame = frame;
        this.alarmInfo = alarmInfo;
        // 行初期処理
        createRow();
    }

    /**
     * <p>[概 要] 行の初期処理を行います。</p>
     * <p>[詳 細] 行グループ内の行に初期設定、および値の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createRow() {

        //----------------------------
        // 1行目の項目設定処理
        //----------------------------
        // 1行目クラスのインスタンスを生成
        FirstTableRow firstRow = new FirstTableRow(this.getColumnSize(), this.alarmInfo.getKeihousbtCd());
        // エリア設定
        firstRow.setArea(this.alarmInfo.getTableSitenNm());
        // ビル設定
        firstRow.setBill(this.alarmInfo.getTableBillRk() + this.alarmInfo.getTableBillNm());
        // IV-V1-2-3 追加開始
        // ビル名称・資産管理会社名称特異情報を設定
        if (this.alarmInfo.getBillTokuiFlag() == TokuiFlgConstants.FLG_ON) {
            firstRow.setValueAt(IMAGE_ICON_UPDATE, CELL_BILL_TOKUI);
        } else {
            firstRow.setValueAt("", CELL_BILL_TOKUI);
        }
        // 設備・号器、資産管理会社特異情報を設定
        if (this.alarmInfo.getSotiTokuiFlag() == TokuiFlgConstants.FLG_ON) {
            firstRow.setValueAt(IMAGE_ICON_UPDATE, CELL_EQUIP_TOKUI);
        } else {
            firstRow.setValueAt("", CELL_EQUIP_TOKUI);
        }
        // 警報種別・発生日時、警報内容特異情報を設定
        if (this.alarmInfo.getGenTokuiFlag() == TokuiFlgConstants.FLG_ON) {
            firstRow.setValueAt(IMAGE_ICON_UPDATE, CELL_ALARM_TOKUI);
        } else {
            firstRow.setValueAt("", CELL_ALARM_TOKUI);
        }
        // IV-V1-2-3 追加終了
        // 設備名(共有)､号器設定
        firstRow.setEquipAndGoki(this.alarmInfo.getTableNewestSotNm1() + this.alarmInfo.getTableNewestGoki());
        // 警報種別、共有フラグ、発生日時設定
        firstRow.setKeihousbt(this.alarmInfo.getTableNewestKeihousbtNm()
                            + this.alarmInfo.getTableAlarmGenDt());

        // マスク情報(多発)設定
        firstRow.setMaskMany(this.alarmInfo.getTableNewestManyMaskFlg());

        //v3_1-43 追加開始
        // Ｍ系異常の色設定
        BkupAlarmGenSttnListFilterRowGroup.setCellColorbyM(firstRow, this.alarmInfo.getTableNewestMTroublecFlg(),
                                                           this.alarmInfo.getTableNewestManyMaskFlg());
        //v3_1-43 追加終了

        // 行グループに1行目追加
        this.addTableRow(firstRow);

        //----------------------------
        // 2行目の項目設定処理
        //----------------------------
        // 2行目クラスのインスタンスを生成
        SecondTableRow secondRow = new SecondTableRow(this.getColumnSize(), this.alarmInfo.getKeihousbtCd());
        // 県域設定
        secondRow.setKeniki(this.alarmInfo.getTableEigyoNm());
        // フロア設定
        secondRow.setFloor(this.alarmInfo.getTableNewestFloorNm());
        // 設備(個別)設定
        secondRow.setEquipNm(this.alarmInfo.getTableNewestSotNm2());
        // 警報内容設定
        secondRow.setKeihouContents(this.alarmInfo.getTableNewestKeihouNm());

        //v3_1-43 追加開始
        // Ｍ系異常の色設定
        BkupAlarmGenSttnListFilterRowGroup.setCellColorbyM(secondRow, this.alarmInfo.getTableNewestMTroublecFlg(),
                                                           this.alarmInfo.getTableNewestManyMaskFlg());
        //v3_1-43 追加終了

        // 行グループに2行目追加
        this.addTableRow(secondRow);

        //----------------------------
        // 3行目の項目設定処理
        //----------------------------
        // 3行目クラスのインスタンスを生成
        ThirdTableRow thirdRow = new ThirdTableRow(this.getColumnSize(), this.alarmInfo.getKeihousbtCd());
        // サービスセンタ設定
        thirdRow.setSc(this.alarmInfo.getTableScNm());
        // 資産管理会社設定
        thirdRow.setSisanCom(this.alarmInfo.getTableNewestSSisnkaiNm());

        //v3_1-43 追加開始
        // Ｍ系異常の色設定
        BkupAlarmGenSttnListFilterRowGroup.setCellColorbyM(thirdRow, this.alarmInfo.getTableNewestMTroublecFlg(),
                                                           this.alarmInfo.getTableNewestManyMaskFlg());
        //v3_1-43 追加終了

        // 行グループに3行目追加
        this.addTableRow(thirdRow);

        // 最終行処理
        int rowCount = this.getGroupRowCount();

        // ツールチップ文字列を設定
        // IV-V1-2-1 変更開始
        //this.addToolTipText(new JCCellRange(0, CELL_BILL, rowCount - 1, CELL_BILL),
                //TextHelper.createBilToolTip(alarmInfo.getBillKnm(), alarmInfo.getKSisnkaiNm()));
        this.addToolTipText(new BaseTableCellRange(0, CELL_BILL, rowCount - 1, CELL_BILL),
            TextHelper.createBilToolTip(alarmInfo.getBillKnm(), alarmInfo.getKSisnkaiNm()));

        //this.addToolTipText(new JCCellRange(0, CELL_EQUIP, rowCount - 1, CELL_EQUIP),
                //TextHelper.createEquipToolTipText(alarmInfo.getNewestSisnjgshNm()));
        this.addToolTipText(new BaseTableCellRange(0, CELL_EQUIP, rowCount - 1, CELL_EQUIP),
            TextHelper.createEquipToolTipText(alarmInfo.getNewestSisnjgshNm()));
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] M系異常のセルの色設定処理を行います。</p>
     * <p>[詳 細] M系異常によって、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-43 追加</p>
     * @param row テーブルの行です。
     * @param tableNewestMTroublecFlg M系異常表示フラグ
     * @param tableNewestManyMaskFlg  多発警報マスク中フラグ
     */
    public static void setCellColorbyM(BaseTableRow row, String tableNewestMTroublecFlg,
                                                                   String tableNewestManyMaskFlg) {
        //多発警報マスクが設定されている場合
        if (tableNewestMTroublecFlg != null
                && STR_MASK_MANY.equals(tableNewestManyMaskFlg)) {

            for (int i = 0; i < CELL_MAX_COL; i++) {

                //警報種別・発生日時、警報内容項目の列以外のセルに、
                //最新Ｍ系異常中フラグの状態に関わらず、背景色（薄黄色）を設定
                if (i != CELL_ALARM) {
                    // IV-V1-2-3 変更開始
                    //setCellColorStyleBkupMonitoring(row.getCellStyleAt(i));
                    if (i != CELL_ALARM_TOKUI) {
                        setCellColorStyleBkupMonitoring(row.getCellStyleAt(i));
                    }
                    // IV-V1-2-3 変更終了
                }
            }
        //多発警報マスクが設定されてない場合
        } else {

            //かつ、最新Ｍ系異常中フラグ：Ｂ系監視中の場合
            if (tableNewestMTroublecFlg != null
                    && STR_BKUP.equals(tableNewestMTroublecFlg)) {

                //警報種別・発生日時、警報内容項目の列以外のセルに背景色（薄黄色）を設定
                for (int i = 0; i < CELL_MAX_COL; i++) {

                    if (i != CELL_ALARM) {
                        // IV-V1-2-3 変更開始
                        //setCellColorStyleBkupMonitoring(row.getCellStyleAt(i));
                        if (i != CELL_ALARM_TOKUI) {
                            setCellColorStyleBkupMonitoring(row.getCellStyleAt(i));
                        }
                        // IV-V1-2-3 変更終了
                    }
                }
            } else {
                //警報種別・発生日時、警報内容項目の列以外のセルに背景色（淡灰色）を設定
                for (int i = 0; i < CELL_MAX_COL; i++) {

                    if (i != CELL_ALARM) {
                        // IV-V1-2-3 変更開始
                        //setCellColorbyCellStyleNotM(row.getCellStyleAt(i));
                        if (i != CELL_ALARM_TOKUI) {
                            setCellColorStyleBkupMonitoring(row.getCellStyleAt(i));
                        }
                        // IV-V1-2-3 変更終了
                    }
                }
            }
        }
    }
    /**
     * <p>[概 要] Ｂ系監視中のセルの背景色設定処理を行います。</p>
     * <p>[詳 細] 背景色の設定を行います。</p>
     * <p>[備 考] 多発マスク設定時もセルの背景色（薄黄色）を設定します。</p>
     * <p>[履 歴] v3_1-43 追加</p>
     * @param cellStyleAt セル
     */
    private static void setCellColorStyleBkupMonitoring(BaseCellStyle cellStyleAt) {
        cellStyleAt.setBackground(BaseColorConstants.BACK_TABLE_CELL);
    }

    /**
     * <p>[概 要] セルの背景色設定処理を行います。</p>
     * <p>[詳 細] 背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-43 追加</p>
     * @param cellStyleAt セル
     */
    // IV-V1-2-1 削除開始
//    private static void setCellColorbyCellStyleNotM(BaseCellStyle cellStyleAt) {
//        cellStyleAt.setBackground(ScreenColorConstants.BACK_MAIN_MONITORING_LINE);
//    }
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] 警報種別、警報内容、対応分類列のセルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、文字色、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     */
    private static void setCellColor(BaseCellStyle newCellStyle, int newKeihousbtCd) {

        // 警報種別CD判定
        switch (newKeihousbtCd) {

            case KeihouSbtCdConstants.SMJ:

                // SMJの場合
                // 文字色(白色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_SMJ);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_SMJ);

                break;

            case KeihouSbtCdConstants.MJ:

                // MJの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_MJ);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_MJ);

                break;

            case KeihouSbtCdConstants.MN:

                // MNの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_MN);
                // 背景色(橙色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_MN);

                break;

            case KeihouSbtCdConstants.COMM_TROUBLE:

                // 通信異常の場合
                // 文字色(黒)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                // 背景色(赤)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_COMM_TRBL);

                break;

            case KeihouSbtCdConstants.POWER_FAILURE:

                // 停電の場合
                // 文字色(黒)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                // 背景色(緑)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);

                break;
            default:

                // 上記以外は何も設定しない(デフォルト設定)
                break;
        }
    }

    /**
     * <p>[概 要] 診断表示、マスク情報(停電)、マスク情報(多発)、マスク情報(遠試)のセルの色設定処理を行います。</p>
     * <p>[詳 細] 画面表示無しの場合に背景色をグレーアウトに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param scrDispFlg 画面表示フラグ
     */
    private static void setCellColorGrayOut(BaseCellStyle newCellStyle, boolean scrDispFlg) {

        // 画面表示フラグが無しの場合
        if (scrDispFlg) {

            // セル背景色をグレーアウトに設定
            newCellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
        }
    }

    /**
     * <p>[概 要] カラムヘッダーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame B系警報発生状況一覧（フィルタ）機能の画面
     * @return 生成されたカラムヘッダー
     */
    // IV-V1-2-1 変更行
    //static IBaseTableRowGroup createColumnHeader(final BkupAlarmGenSttnListFilterCL newFrame) {
    static IBaseTableRowGroup createColumnHeader() {

        // カラムヘッダーを生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        // IV-V1-2-1 追加行
        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;

        // 行の数だけループ
        int rowMaxSize = TABLE_COLUMN_HEDAER.length;
        for (int rowloop = 0; rowloop < rowMaxSize; rowloop++) {

            // 行オブジェクトを生成
            BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);

            // IV-V1-2-1 追加行
            // 行の高さを設定
            colRow.setHeight(TABLE_HEADER_ROW_HEIGHT);

            // 列の数だけループ
            for (int colloop = 0; colloop < TABLE_COLUMN_SIZE; colloop++) {

                // 行オブジェクトに値を設定
                colRow.setValueAt(TABLE_COLUMN_HEDAER[rowloop][colloop], colloop);
                // セルスタイルを生成
                BaseCellStyle cellStyle = new BaseCellStyle();
                // IV-V1-2-1 削除開始
                // 編集不可を設定
                //cellStyle.setEditable(false);

                // ボーダーサイドを生成
                //int cellBorderSide = 0;

                // 左及び右側にボーダーを設定
                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                // IV-V1-2-1 削除終了

                // IV-V1-2-1 追加開始
                // 1列目：エリア、県域、サービスセンタ
                if(colloop == CELL_AREA) {
                  
                    if(rowloop == 0) {
                 
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);
                  
                    } else if(rowloop == 1){
                  
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
                    
                    } else if(rowloop == 2) {
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                    }
                // 2列目：ビル、フロア
                }else if(colloop == CELL_BILL) {
                  
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, false);

                    }else if(rowloop == 1){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);

                    }else if(rowloop == 2){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, false);
                    
                    }
                  
                // 3列目：ビル、フロア特異情報項目
                }else if(colloop == CELL_BILL_TOKUI) {
                  
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, true);

                    }else if(rowloop == 1){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);

                    }else if(rowloop == 2){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, true);
                    
                    }
                // 4列目：設備・号器、資産管理会社
                }else if(colloop == CELL_EQUIP) {
                  
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, false);

                    }else if(rowloop == 1){
                   
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);

                    }else if(rowloop == 2){
                   
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, false);
                   
                    }
                  
                // 5列目：設備・号器、資産管理会社特異情報項目
                }else if(colloop == CELL_EQUIP_TOKUI) {
                  
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, true);

                    }else if(rowloop == 1){
                   
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);

                    }else if(rowloop == 2){
                   
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, true);
                   
                    }
                // 6列目：警報種別・発生日時、警報内容
                }else if(colloop == CELL_ALARM) {
                  
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, false);

                    }else if(rowloop == 1){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);
                    }else if(rowloop == 2){
                  
                       cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, false);
                    }
                  
                // 7列目：警報種別・発生日時、警報内容特異情報項目
                }else if(colloop == CELL_ALARM_TOKUI) {
                  
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, true);

                    }else if(rowloop == 1){
                   
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);

                    }else if(rowloop == 2){
                   
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, true);
                   
                    }
                // 8例目：マスク情報 多発
                }else if(colloop == CELL_MASK_MANY){
                  
                    if(rowloop == 0){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 1){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);

                    }else if(rowloop == 2){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
                      
                    }
                }
                // IV-V1-2-1 追加終了
                // IV-V1-2-1 削除開始
                // 1行目の場合
                //if (rowloop == 0) {

                    // 5列目の場合("マスク\n情報", "", "多発")
                    //if (colloop == CELL_MASK_MANY) {

                        // 上側にボーダーを設定
                        //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                    // 上記以外の場合
                    //} else {

                        // 上及び下側にボーダーを設定
                        //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
                        //| JCTableEnum.BORDERSIDE_BOTTOM;

                    //}
                // 3行目又は2行6列目以降の場合
                //} else if (rowloop == 2 || colloop >= CELL_MASK_MANY && rowloop == 1) {

                    // 下側にボーダーを設定
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                //}

                // IV-V1-2-1 削除終了
                // セルスタイルにセルボーダーサイドを設定
                // IV-V1-2-1 変更行
                //cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);
                cellStyle.setBackground(new Color(205, 205, 205)); // 背景色を設定
                // IV-V1-2-1 変更行
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // IV-V1-2-1 変更行
                //cellStyle.setVerticalAlignment(JLabel.CENTER);
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                // IV-V1-2-1 削除行
                // セルスタイルにセルボーダーを設定
                //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_ETCHED_OUT));
                // 行オブジェクトにセルボーダーを設定
                colRow.setCellStyleAt(cellStyle, colloop);
                // IV-V1-2-1 追加行
                // セルスタイルに背景色を設定
                cellStyle.setBackground(new Color(205, 205, 205));
            }
            // カラムヘッダーに行オブジェクトを追加する
            columnHeader.addTableRow(colRow);
        }
        return columnHeader;
    }

    /**
     * <p>[概 要] この行グループに紐付く警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報
     */
    public AbstractGenSttnListAlarmInfo getAlarmInfo() {

        return this.alarmInfo;
    }

    /**
     * <p>[概 要] 行グループをフィルタ解除します。</p>
     * <p>[詳 細] 行グループを表示設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void changeFilterOff() {

        // 行グループフィルタ状態を「フィルタ解除状態:false」
        this.setRowGroupFilterFlg(false);

        // 表示されているテーブル取得
        BaseTable viewTable = frame.getVisibleTable();
        // 行数取得
        int rowCnt = this.getGroupRowCount();
        // IV-V1-2-1 削除開始
        // データヴュー取得
        //BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
        //int viewRowIndex = view.getViewRowIndex(this);
        //if (0 <= viewRowIndex) {

            // テーブルの行の表示、非表示の境界となる行数分処理繰返し
            //for (int i = 0; i < DISP_ROW_BOUND; i++) {

                //int index = viewRowIndex + i;
                // 行グループから行取得
                //IBaseTableRow tableRow = this.getTableRow(i);
                // 行に表示設定
                //tableRow.setHidden(false);
                //viewTable.setRowHidden(index, tableRow.isHidden());
            //}

            //if (this.getGenMeasValInfoFlg()) {
                // 発生計測値情報表示フラグが「ON」の場合明細行数分処理繰返し
                //for (int i = DISP_ROW_BOUND; i < rowCnt; i++) {
                    //int index = viewRowIndex + i;
                    // 行グループから行取得
                    //IBaseTableRow tableRow = this.getTableRow(i);
                    // 行に表示設定
                    //tableRow.setHidden(false);
                    //viewTable.setRowHidden(index, tableRow.isHidden());
                //}
            //}
        //}
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加開始
        for (int i = 0; i < DISP_ROW_BOUND; i++) {

            int index = viewTable.getRowIndex(this) + i ;
            IBaseTableRow tableRow = this.getTableRow(i);

            if (tableRow.isHidden()) {
                tableRow.setHidden(false);
                viewTable.setRowFilter(index, tableRow.isHidden(), this, tableRow);
            }
        }
        if (this.getGenMeasValInfoFlg()) {
            // 発生計測値情報表示フラグが「ON」の場合明細行数分処理繰返し
            for (int i = DISP_ROW_BOUND; i < rowCnt; i++) {
                int index = viewTable.getRowIndex(this) + i ;
                // 行グループから行取得
                IBaseTableRow tableRow = this.getTableRow(i);
                // 行に表示設定
                tableRow.setHidden(false);
                viewTable.setRowFilter(index, tableRow.isHidden(), this, tableRow);
            }
        }
        // IV-V1-2-1 追加終了
    }

    /**
     * <p>[概 要] 行グループをフィルタ設定します。</p>
     * <p>[詳 細] 行グループを非表示設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void changeFilterOn() {

        // 行グループフィルタ状態を「フィルタ状態:true」
        this.setRowGroupFilterFlg(true);

        // 表示されているテーブル取得
        BaseTable viewTable = frame.getVisibleTable();
        // IV-V1-2-1 追加開始
        for (int i = 0; i < DISP_ROW_BOUND; i++) {

            int index = viewTable.getRowIndexView(this);
            IBaseTableRow tableRow = this.getTableRow(i);

            if (!tableRow.isHidden()) {
                tableRow.setHidden(true);
                viewTable.setRowFilter(index, tableRow.isHidden(), this, tableRow);
            }
        }
        // IV-V1-2-1 追加終了
        // IV-V1-2-1 削除開始
        // 行数取得
        //int rowCnt = this.getGroupRowCount();
        // データヴュー取得
        //BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
        //int viewRowIndex = view.getViewRowIndex(this);
        //if (0 <= viewRowIndex) {

            //for (int i = 0; i < rowCnt; i++) {

                //int index = viewRowIndex + i;
                //IBaseTableRow tableRow = this.getTableRow(i);
                //tableRow.setHidden(true);
                //viewTable.setRowHidden(index, tableRow.isHidden());
            //}
        //}
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 行グループ内の1行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/03/09 IV-V1-2-1 変更。
     *            2026/03/09 IV-V1-2-3 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     * @author 2026/03/09 申ジュンソプ IV-V1-2-1 変更
     * @author 2026/03/09 申 晙燮 IV-V1-2-3 変更
     */
    final class FirstTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BkupAlarmGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化処理を呼び出します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize カラムサイズ
         * @param newKeihousbtCd 警報種別CD
         */
        public FirstTableRow(int newColumnSize, int newKeihousbtCd) {

            super(newColumnSize);

            // 各セル初期化処理
            createCell(newKeihousbtCd);

        }

        /**
         * <p>[概 要] 初期化処理を行います。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihousbtCd 警報種別CD
         */
        private void createCell(int newKeihousbtCd) {

            // セルスタイル設定処理
            BaseCellStyle cellStyle;    // セルスタイル変数定義

            // IV-V1-2-1 追加行
            // 行の高さを設定
            this.setHeight(TABLE_ROW_HEIGHT);
            
            // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         //| JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_AREA);

            // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         //| JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // 特定作業中の場合
            if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {

                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設
                cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
                // セル文字サイズ
                cellStyle.setFont(FontFactory.getDefaultBoldFont());
            }
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL);

            // IV-V1-2-3 追加開始
            // 3列目(ビル/フロア)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL_TOKUI);
            // IV-V1-2-3 追加終了

            // 4列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         //| JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP);

            // IV-V1-2-3 追加開始
            // 5列目(設備・号器/資産管理会社)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            // IV-V1-2-3 追加終了

            // 6列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         //| JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            BkupAlarmGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM);

            // IV-V1-2-3 追加開始
            // 7列目(警報種別・発生日時/警報内容)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            BkupAlarmGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // IV-V1-2-3 追加終了

            // 8列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         //| JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            BkupAlarmGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle, genComAlarmKindInfo.isManyMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_MANY);

        }

        /**
         * <p>[概 要] エリアを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newArea エリア
         */
        void setArea(String newArea) {

            this.setValueAt(newArea, CELL_AREA);
        }

        /**
         * <p>[概 要] ビルを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newBill ビル
         */
        void setBill(String newBill) {

            this.setValueAt(newBill, CELL_BILL);
        }

        /**
         * <p>[概 要] 設備(共有)、号器を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipAndGoki 設備(共有) + 号器
         */
        void setEquipAndGoki(String newEquipAndGoki) {

            this.setValueAt(newEquipAndGoki, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 警報種別、発生日時を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihousbtAndGendt 警報種別 + 発生日時
         */
        void setKeihousbt(String newKeihousbtAndGendt) {

            this.setValueAt(newKeihousbtAndGendt, CELL_ALARM);
        }

        /**
         * <p>[概 要] マスク設定(多発)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskMany マスク設定(多発)
         */
        void setMaskMany(String newMaskMany) {

            this.setValueAt(newMaskMany, CELL_MASK_MANY);
        }

        /**
         * <p>[概 要] エリアセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setAreaErase() {

            this.setValueAt("", CELL_AREA);
        }

        /**
         * <p>[概 要] ビルセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setBillErase() {

            this.setValueAt("", CELL_BILL);
        }

        // IV-V1-2-3 追加開始
        /**
         * <p>[概 要] ビル特異情報セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setBillTokuiErase() {

            this.setValueAt("", CELL_BILL_TOKUI);
        }
        // IV-V1-2-3 追加終了

        /**
         * <p>[概 要] 設備(共有)、号器セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setEquipAndGokiErase() {

            this.setValueAt("", CELL_EQUIP);
        }
    }

    /**
     * <p>[概 要] 行グループ内の2行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/03/09 IV-V1-2-1 変更。
     * <p>[履 歴] 2026/03/09 IV-V1-2-3 変更。</p>
     * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     * @author 2026/03/09 申 晙燮 IV-V1-2-1 変更
     * @author 2026/03/09 申 晙燮 IV-V1-2-3 変更
     */
    final class SecondTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BkupAlarmGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化処理を呼び出します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize  カラムサイズ
         * @param newKeihousbtCd 警報種別CD
         */
        public SecondTableRow(int newColumnSize, int newKeihousbtCd) {

            super(newColumnSize);

            // 各セル初期化処理
            createCell(newKeihousbtCd);

        }

        /**
         * <p>[概 要] 初期化処理を行います。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihousbtCd 警報種別CD
         */
        private void createCell(int newKeihousbtCd) {

            // IV-V1-2-1 追加行
            // 行の高さを設定
            this.setHeight(TABLE_ROW_HEIGHT);
          
            // セルスタイル設定処理
            BaseCellStyle cellStyle;    // セルスタイル変数定義

            // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_AREA);

            // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL);

            // IV-V1-2-3 追加開始
            // 3列目(ビル/フロア)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL_TOKUI);
            // IV-V1-2-3 追加終了

            // 4列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP);

            // IV-V1-2-3 追加開始
            // 5列目(設備・号器/資産管理会社)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            // IV-V1-2-3 追加終了

            // 6列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            BkupAlarmGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM);

            // IV-V1-2-3 追加開始
            // 7列目(警報種別・発生日時/警報内容)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セル色設定処理呼び出し
            BkupAlarmGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // IV-V1-2-3 追加終了

            // 8列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            BkupAlarmGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle, genComAlarmKindInfo.isManyMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_MANY);

        }


        /**
         * <p>[概 要] 県域を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeniki 県域
         */
        void setKeniki(String newKeniki) {

            this.setValueAt(newKeniki, CELL_AREA);
        }

        /**
         * <p>[概 要] フロアを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newFloor フロア
         */
        void setFloor(String newFloor) {

            this.setValueAt(newFloor, CELL_BILL);
        }

        /**
         * <p>[概 要] 設備(個別)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipNm 設備(個別)
         */
        void setEquipNm(String newEquipNm) {

            this.setValueAt(newEquipNm, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 警報内容を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihouContents 警報内容
         */
        void setKeihouContents(String newKeihouContents) {

            this.setValueAt(newKeihouContents, CELL_ALARM);
        }

        /**
         * <p>[概 要] 県域セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setKenikiErase() {

            this.setValueAt("", CELL_AREA);
        }

        /**
         * <p>[概 要] フロアセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setFloorErase() {

            this.setValueAt("", CELL_BILL);
        }

        /**
         * <p>[概 要] 設備(個別)を消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setEquipNmErase() {

            this.setValueAt("", CELL_EQUIP);
        }

    }

    /**
     * <p>[概 要] 行グループ内の3行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/03/09 IV-V1-2-1 変更。
     *                     2026/03/09 IV-V1-2-3 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     * @author 2026/03/09 申 晙燮 IV-V1-2-1 変更
     * @author 2026/03/09 申 晙燮 IV-V1-2-3 変更
     */
    final class ThirdTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BkupAlarmGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化処理を呼び出します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize カラムサイズ
         * @param newKeihousbtCd 警報種別CD
         */
        public ThirdTableRow(int newColumnSize, int newKeihousbtCd) {

            super(newColumnSize);

            // 各セル初期化処理
            createCell(newKeihousbtCd);

        }

        /**
         * <p>[概 要] 初期化処理を行います。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihousbtCd 警報種別CD
         */
        private void createCell(int newKeihousbtCd) {

            // IV-V1-2-1 追加行
            // 行の高さを設定
            this.setHeight(TABLE_ROW_HEIGHT);
          
            // セルスタイル設定処理
            BaseCellStyle cellStyle;    // セルスタイル変数定義

            // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_AREA);

            // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, false));
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL);

            // IV-V1-2-3 追加開始
            // 3列目(ビル/フロア)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, true, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL_TOKUI);
            // IV-V1-2-3 追加終了
 
            // 4列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, false));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP);

            // IV-V1-2-3 追加開始
            // 5列目(設備・号器/資産管理会社)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, true, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            // IV-V1-2-3 追加終了

            // 6列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, false));
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            BkupAlarmGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM);

            // IV-V1-2-3 追加開始
            // 7列目(警報種別・発生日時/警報内容)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, true, true));
            // セル色設定処理呼び出し
            BkupAlarmGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // IV-V1-2-3 追加終了

            // 8列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            BkupAlarmGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle, genComAlarmKindInfo.isManyMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_MANY);

        }


        /**
         * <p>[概 要] サービスセンタを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSc サービスセンタ
         */
        void setSc(String newSc) {

            this.setValueAt(newSc, CELL_AREA);
        }

        /**
         * <p>[概 要] 資産管理会社を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSisanCom 資産管理会社
         */
        void setSisanCom(String newSisanCom) {

            this.setValueAt(newSisanCom, CELL_EQUIP);
        }

        /**
         * <p>[概 要] サービスセンタセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setScErase() {

            this.setValueAt("", CELL_AREA);
        }

        /**
         * <p>[概 要] 資産管理会社を消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setSisanComErase() {

            this.setValueAt("", CELL_EQUIP);
        }
    }
}

/*
 * $Log: BkupAlarmGenSttnListFilterRowGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */