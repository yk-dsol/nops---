package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlistfilter;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataView;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ChngShowBtnConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.AbstractGenSttnListAlarmInfo;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.AbstractGenSttnListRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.AbstractGenSttnListRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComAlarmKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListMeasValInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
/**
 * <p>[概 要] 停電発生状況一覧（フィルタ）機能で使用する行グループです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2026/03/31 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2026/03/31 彭 淮靖 IV-V1-2-1 削除
 */
final class PowerfailGenSttnListFilterRowGroup extends AbstractGenSttnListRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * エリア、県域、サービスセンタ項目の列番です。
     */
    static final int CELL_AREA = 0;

    /**
     * ビル、フロア、ＲＥ状態項目の列番です。
     */
    static final int CELL_BILL = 1;

    /**
     * 設備・号器、資産管理会社、設備状態項目の列番です。
     */
    static final int CELL_EQUIP = 2;

    /**
     * 警報種別・発生日時、警報内容、対応分類項目の列番です。
     */
    static final int CELL_ALARM = 3;

    /**
     * ▲▼ボタン項目の列番です。
     */
    static final int CELL_CHANGESHOW_BTN = 4;

    /**
     * 診断項目の列番です。
     */
    static final int CELL_CHECK = 5;

    /**
     * マスク情報(警報)項目の列番です。
     */
    static final int CELL_MASK_ALARM = 6;

    /**
     * マスク情報(停電)項目の列番です。
     */
    static final int CELL_MASK_POWERFAIL = 7;

    /**
     * マスク情報(多発)項目の列番です。
     */
    static final int CELL_MASK_MANY = 8;

    /**
     * マスク情報(遠試)項目の列番です。
     */
    static final int CELL_MASK_REMOTE = 9;

    /**
     * テーブルカラムヘッダーの値です。
     */
    private static final String[][] TABLE_COLUMN_HEDAER = {
            {"エリア\n県域\nサービスセンタ", "ビル\nフロア\nＲＥ状態", "設備・号器\n資産管理会社\n設備状態",
             "警報種別・発生日時\n警報内容\n対応分類", "", "診\n\n断", "マスク情報", "", "", ""},
            {"", "", "", "", "", "", "警\n報", "停\n電", "多\n発", "遠\n試"},
            {"", "", "", "", "", "", "", "", "", ""}
    };

    /**
     * テーブルカラムヘッダーの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * テーブルの行の表示、非表示の境界となる行数を表します。
     */
    public static final int DISP_ROW_BOUND = 4;

    /**
     * テーブルカラムヘッダーのカラムの幅です。
     */
    public static final int[] TABLE_COLUMN_WIDTH = {135, 220, 251, 253, 26, 20, 20, 20, 20, 20};

    /**
     * 停電発生状況一覧（フィルタ）機能で使用する警報情報です。
     */
    private PowerfailGenSttnListFilterAlarmInfo alarmInfo = null;

    /**
     * 停電発生状況一覧（フィルタ）機能の画面です。
     */
    private PowerfailGenSttnListFilterCL frame = null;

    /**
     * 発生状況一覧用の警報・端子種別設定情報です。
     */
    private GenSttnListComAlarmKindInfo genComAlarmKindInfo = GenSttnListComAlarmKindInfo.getInstance();

    /**
     * 表示変更ボタン(▲/▼ボタン)です。
     */
    BaseButton buttonChangeShow = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 停電発生状況一覧（フィルタ）機能の画面
     * @param alarmInfo 停電発生状況一覧（フィルタ）機能で使用する警報情報
     */
    public PowerfailGenSttnListFilterRowGroup(PowerfailGenSttnListFilterCL frame,
            PowerfailGenSttnListFilterAlarmInfo alarmInfo) {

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
        // IV-V1-2-1 削除開始
        // // 発生計測値情報リストを取得
        // List genMeasValInfoList = this.alarmInfo.getGenMeasValInfoList();
        // // 発生計測値情報保持クラス変数定義
        // GenSttnListMeasValInfo gMeasValInfo = null;
        //
        // // 発生計測値数変数定義
        // int genMeasCount = 0;
        //
        // // 発生計測値件数取得処理
        // if (genMeasValInfoList != null) {
        //
        //     // 発生計測値リストがnullでない場合
        //     // 発生計測値件数取得
        //     genMeasCount = genMeasValInfoList.size();
        // }
        //
        // //----------------------------
        // // 1行目の項目設定処理
        // //----------------------------
        // // 1行目クラスのインスタンスを生成
        // FirstTableRow firstRow = new FirstTableRow(this.getColumnSize(),
        //         this.alarmInfo.getKeihousbtCd());
        // // エリア設定
        // firstRow.setArea(this.alarmInfo.getTableSitenNm());
        // // ビル設定
        // firstRow.setBill(this.alarmInfo.getTableBillRk()
        //         + this.alarmInfo.getTableBillNm());
        // // 設備名(共有)､号器設定
        // firstRow.setEquipAndGoki(this.alarmInfo.getTableNewestSotNm1()
        //         + this.alarmInfo.getTableNewestGoki());
        // // 警報種別、共有フラグ、発生日時設定
        // firstRow.setKeihousbt(this.alarmInfo.getTableNewestKeihousbtNm()
        //         + this.alarmInfo.getTableAlarmGenDt());
        // // ▲/▼ボタン設定
        // firstRow.setChangeShowBtn();
        // // 診断設定
        // firstRow.setCheck(this.alarmInfo.getTableGenShindanG());
        // // マスク情報(警報)設定
        // firstRow.setMaskAlarm(this.alarmInfo.getTableNewestKeihoMskcFlg());
        // // マスク情報(停電)未設定
        // // マスク情報(多発)設定
        // firstRow.setMaskMany(this.alarmInfo.getTableNewestManyMaskFlg());
        // // マスク情報(遠試)設定
        // firstRow.setMaskRemote(this.alarmInfo.getTableNewestEnsikenFlg());
        //
        // // 行グループに1行目追加
        // this.addTableRow(firstRow);
        //
        // //----------------------------
        // // 2行目の項目設定処理
        // //----------------------------
        // // 2行目クラスのインスタンスを生成
        // SecondTableRow secondRow = new SecondTableRow(this.getColumnSize(),
        //         this.alarmInfo.getKeihousbtCd());
        // // 県域設定
        // secondRow.setKeniki(this.alarmInfo.getTableEigyoNm());
        // // フロア設定
        // secondRow.setFloor(this.alarmInfo.getTableNewestFloorNm());
        // // 設備(個別)設定
        // secondRow.setEquipNm(this.alarmInfo.getTableNewestSotNm2());
        // // 警報内容設定
        // secondRow.setKeihouContents(this.alarmInfo.getTableNewestKeihouNm());
        //
        // // 行グループに2行目追加
        // this.addTableRow(secondRow);
        //
        // //----------------------------
        // // 3行目の項目設定処理
        // //----------------------------
        // // 3行目クラスのインスタンスを生成
        // ThirdTableRow thirdRow = new ThirdTableRow(this.getColumnSize(),
        //         this.alarmInfo.getKeihousbtCd());
        // // サービスセンタ設定
        // thirdRow.setSc(this.alarmInfo.getTableScNm());
        // // RE試験中フラグ、M系異常設定
        // thirdRow.setReState(this.alarmInfo.getTableNewestResikenFlg()
        //         + this.alarmInfo.getTableNewestMTroublecFlg());
        // // 資産管理会社設定
        // thirdRow.setSisanCom(this.alarmInfo.getTableNewestSSisnkaiNm());
        // // 対応分類設定
        // thirdRow.setTaioubunruiNm(this.alarmInfo.getTableNewestTaioubunruiNm());
        //
        // // 行グループに3行目追加
        // this.addTableRow(thirdRow);
        //
        // //----------------------------
        // // 4行目の項目設定処理
        // //----------------------------
        // // 4行目クラスのインスタンスを生成
        // FourthTableRow fourthRow = new FourthTableRow(this.getColumnSize(),
        //         this.alarmInfo.getKeihousbtCd());
        //
        // // 設備状態設定
        // fourthRow.setEquipState(this.alarmInfo.getTableNewestSikenFlg()
        //         + this.alarmInfo.getTableNewestSinsetuFlg());
        //
        // // 行グループに4行目追加
        // this.addTableRow(fourthRow);
        //
        // //----------------------------
        // // 残り計測値設定処理
        // //-----------------------------
        // // 計測値の設定を行う
        // // 5行目以降を表す行クラス変数定義
        // FifthTableRow afterRow = null;
        // if (genMeasCount > 0) {
        //
        //     for (int i = 0; i < genMeasCount; i++) {
        //
        //         afterRow = new FifthTableRow(this.getColumnSize());
        //
        //         // 発生計測値取得
        //         gMeasValInfo = (GenSttnListMeasValInfo) genMeasValInfoList.get(i);
        //
        //         // 計測値取得
        //         String[] measValueDisp = gMeasValInfo.getTableMeasValue(alarmInfo.getKeihoSibtCd(),
        //                                                                 alarmInfo.getSotiIfCd(),
        //                                                                 alarmInfo.getNewestTm1Value(),
        //                                                                 alarmInfo.getNewestTm2Value());
        //
        //         // 1行目計測値設定
        //         afterRow.setMeasValueInfo(measValueDisp[0]);
        //
        //         // 2行目が計測値nullでない場合
        //         if (measValueDisp[1] != null) {
        //
        //             // 行グループに行追加
        //             this.addTableRow(afterRow);
        //
        //             afterRow = new FifthTableRow(this.getColumnSize());
        //
        //             // 2行目計測値設定
        //             afterRow.setMeasValueInfo(measValueDisp[1]);
        //         }
        //
        //         // 行グループに行追加
        //         this.addTableRow(afterRow);
        //     }
        //
        // } else {
        //
        //     String[] measValueDisp = TextHelper.createTimeThrhld(
        //             alarmInfo.getKeihoSibtCd(),
        //             alarmInfo.getSotiIfCd(),
        //             alarmInfo.getNewestSetteisbtCd1(),
        //             alarmInfo.getNewestTm1Value(),
        //             alarmInfo.getNewestSetteisbtCd2(),
        //             alarmInfo.getNewestTm2Value());
        //
        //     for (int i = 0; i < measValueDisp.length; i++) {
        //         // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
        //         if (measValueDisp[i] == null) {
        //             break;
        //         }
        //         afterRow = new FifthTableRow(this.getColumnSize());
        //         // 計測値設定
        //         afterRow.setMeasValueInfo(measValueDisp[i]);
        //         // 行グループに行追加
        //         this.addTableRow(afterRow);
        //     }
        // }
        //
        // // 最終行処理
        // int rowCount = this.getGroupRowCount();
        //
        // if (rowCount == DISP_ROW_BOUND) {
        //     // 最終追加行取得
        //     FourthTableRow fourthTableRow = (FourthTableRow) this.getTableRow(rowCount - 1);
        //     // 最終行に下線追加
        //     fourthTableRow.setLastLineUnder();
        // } else {
        //     // 最終追加行取得
        //     afterRow = (FifthTableRow) this.getTableRow(rowCount - 1);
        //     // 最終行に下線追加
        //     afterRow.setLastLineUnder();
        // }
        //
        // // ツールチップ文字列を設定
        // this.addToolTipText(new JCCellRange(0, CELL_BILL, rowCount - 1, CELL_BILL),
        //         TextHelper.createBilToolTip(alarmInfo.getBillKnm(), alarmInfo.getKSisnkaiNm()));
        //
        // this.addToolTipText(new JCCellRange(0, CELL_EQUIP, rowCount - 1, CELL_EQUIP),
        //         TextHelper.createEquipToolTipText(alarmInfo.getNewestUnitSu(), alarmInfo.getNewestSisnjgshNm()));
        //
        // // 行数が表示対象行数より大きい場合
        // if (rowCount > DISP_ROW_BOUND) {
        //
        //     // 表示変更ボタン表示
        //     this.buttonChangeShow.setVisible(true);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 行の表示行変更ボタン押下処理です。</p>
     * <p>[詳 細] 行の表示行変更ボタンが押下された場合に呼び出されます。
     *            その時々の状態において、表示、非表示処理が切り替わります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベントオブジェクト
     */
    private void changeShowActionPerformed(ActionEvent e) {
        // IV-V1-2-1 削除開始
        // // 表示状態フラグを反転して取得。
        // boolean hidden = !this.getTableRow(DISP_ROW_BOUND).isHidden();
        //
        // int rowCount = this.getGroupRowCount();
        //
        // // 保持行数が表示変更対象以上の場合
        // if (DISP_ROW_BOUND < rowCount) {
        //
        //     // 表示状態フラグが最大表示の場合
        //     if (!hidden) {
        //
        //         // 表示変更ボタンの最小表示設定
        //         buttonChangeShow.setText(ChngShowBtnConstants.TEXT_HIDDEN);
        //         // 発生計測値情報表示フラグに表示を設定
        //         setGenMeasValInfoFlg(true);
        //
        //     // 表示状態フラグが最小表示の場合
        //     } else {
        //
        //         // 表示変更ボタンの最大表示設定
        //         buttonChangeShow.setText(ChngShowBtnConstants.TEXT_SHOW);
        //         // 発生計測値情報表示フラグに非表示を設定
        //         setGenMeasValInfoFlg(false);
        //     }
        //
        //     // 表示されているテーブル
        //     BaseTable viewTable = frame.getVisibleTable();
        //
        //     BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
        //     int viewRowIndex = view.getViewRowIndex(this);
        //     if (0 <= viewRowIndex) {
        //
        //         for (int i = DISP_ROW_BOUND; i < rowCount; i++) {
        //
        //             int index = viewRowIndex + i;
        //             IBaseTableRow tablerow = this.getTableRow(i);
        //             tablerow.setHidden(hidden);
        //             viewTable.setRowHidden(index, tablerow.isHidden());
        //         }
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 警報種別、警報内容、対応分類列のセルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、文字色、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     */
    private static void setCellColor(BaseCellStyle newCellStyle, int newKeihousbtCd) {
        // IV-V1-2-1 削除開始
        // 警報種別CD判定
        // switch (newKeihousbtCd) {
        //
        //     case KeihouSbtCdConstants.POWER_FAILURE:
        //
        //         // 停電の場合
        //         // 文字色(黒色)設定
        //         newCellStyle.setForeground(ScreenColorConstants.CHAR_POWERFAIL);
        //         // 背景色(緑色)設定
        //         newCellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);
        //
        //         break;
        //
        //     default:
        //
        //         // 上記以外は何も設定しない(デフォルト設定)
        //         break;
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 診断表示、マスク情報(停電)、マスク情報(多発)、マスク情報(遠試)のセルの色設定処理を行います。</p>
     * <p>[詳 細] 画面表示無しの場合に背景色をグレーアウトに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param scrDispFlg 画面表示フラグ
     */
    private static void setCellColorGrayOut(BaseCellStyle newCellStyle, boolean scrDispFlg) {
        // IV-V1-2-1 削除開始
        // 画面表示フラグが無しの場合
        // if (scrDispFlg) {
        //
        //     // セル背景色をグレーアウトに設定
        //     newCellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] カラムヘッダーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 停電発生状況一覧（フィルタ）機能の画面
     * @return 生成されたカラムヘッダー
     */
    static IBaseTableRowGroup createColumnHeader(final PowerfailGenSttnListFilterCL newFrame) {
        // IV-V1-2-1 削除開始
        // // カラムヘッダーを生成
        // BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        //
        // // 行の数だけループ
        // int rowMaxSize = TABLE_COLUMN_HEDAER.length;
        // for (int rowloop = 0; rowloop < rowMaxSize; rowloop++) {
        //
        //     // 行オブジェクトを生成
        //     BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //
        //     // 列の数だけループ
        //     for (int colloop = 0; colloop < TABLE_COLUMN_SIZE; colloop++) {
        //
        //         // 行オブジェクトに値を設定
        //         colRow.setValueAt(TABLE_COLUMN_HEDAER[rowloop][colloop], colloop);
        //         // セルスタイルを生成
        //         BaseCellStyle cellStyle = new BaseCellStyle();
        //         // 編集不可を設定
        //         cellStyle.setEditable(false);
        //
        //         // 2行5列目の場合("▲")
        //         if (rowloop == 1 && colloop == CELL_CHANGESHOW_BTN) {
        //
        //             // 全詳細行非表示ボタンを生成
        //             BaseButton buttonAllHidden = new BaseButton(ChngShowBtnConstants.TEXT_HIDDEN);
        //             buttonAllHidden.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT,
        //                     ChngShowBtnConstants.HEAD_BTN_WIDTH);
        //             // 透過プロパティを設定
        //             buttonAllHidden.setContentAreaFilled(false);
        //             // 空のボーダを設定
        //             buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
        //             // 全詳細行非表示ボタンのアクションを登録
        //             buttonAllHidden.addActionListener(new ActionListener() {
        //                 public void actionPerformed(ActionEvent e) {
        //                     // 全詳細行非表示実行処理
        //                     newFrame.buttonAllHiddenChangedActionPerformed(e, true);
        //                 }
        //             });
        //             // 行オブジェクトに全詳細行非表示ボタンを設定
        //             colRow.setValueAt(buttonAllHidden, colloop);
        //         // 3行5列目の場合("▼")
        //         } else if (rowloop == 2 && colloop == CELL_CHANGESHOW_BTN) {
        //
        //             // 全詳細行表示ボタンを生成
        //             BaseButton buttonAllShow = new BaseButton(ChngShowBtnConstants.TEXT_SHOW);
        //             buttonAllShow.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT,
        //                     ChngShowBtnConstants.HEAD_BTN_WIDTH);
        //             // 透過プロパティを設定
        //             buttonAllShow.setContentAreaFilled(false);
        //             // 空のボーダを設定
        //             buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
        //             // 全詳細行表示ボタンのアクションを登録
        //             buttonAllShow.addActionListener(new ActionListener() {
        //                 public void actionPerformed(ActionEvent e) {
        //                     // 全詳細行表示実行処理
        //                     newFrame.buttonAllHiddenChangedActionPerformed(e, false);
        //                 }
        //             });
        //             // 行オブジェクトに全詳細行表示ボタンを設定
        //             colRow.setValueAt(buttonAllShow, colloop);
        //         }
        //
        //         // ボーダーサイドを生成
        //         int cellBorderSide = 0;
        //         // 4列目の場合("警報種別・発生日時", "警報内容", "対応分類")
        //         if (colloop == CELL_ALARM) {
        //
        //             // 4列目のセルの左側にボーダーを設定
        //             cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
        //         // 5列目の場合("", "▲", "▼")
        //         } else if (colloop == CELL_CHANGESHOW_BTN) {
        //
        //             // 5列目のセルの右側にボーダーを設定
        //             cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
        //         // 上記以外の場合
        //         } else {
        //
        //             // 左及び右側にボーダーを設定
        //             cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
        //         }
        //
        //         // 1行目の場合
        //         if (rowloop == 0) {
        //
        //             // 5列目の場合("", "▲", "▼")
        //             if (colloop == CELL_CHANGESHOW_BTN) {
        //
        //                 // 上側にボーダーを設定
        //                 cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
        //             // 上記以外の場合
        //             } else {
        //
        //                 // 上及び下側にボーダーを設定
        //                 cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
        //                 | JCTableEnum.BORDERSIDE_BOTTOM;
        //             }
        //         // 2行6列目以降の場合
        //         } else if (colloop >= CELL_CHECK && rowloop == 1) {
        //             cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM;
        //         // 3行目又は2行6列目以降の場合
        //         } else if (rowloop == 2 || colloop >= CELL_CHECK && rowloop == 1) {
        //
        //             // 下側にボーダーを設定
        //             cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
        //         }
        //
        //         // セルスタイルにセルボーダーサイドを設定
        //         cellStyle.setCellBorderSides(cellBorderSide);
        //         cellStyle.setHorizontalAlignment(JLabel.CENTER);
        //         cellStyle.setVerticalAlignment(JLabel.CENTER);
        //         // セルスタイルにセルボーダーを設定
        //         cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_ETCHED_OUT));
        //         // 行オブジェクトにセルボーダーを設定
        //         colRow.setCellStyleAt(cellStyle, colloop);
        //     }
        //     // カラムヘッダーに行オブジェクトを追加する
        //     columnHeader.addTableRow(colRow);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return columnHeader;
        return null;
    }

    /**
     * <p>[概 要] この行グループに紐付く警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報
     */
    public AbstractGenSttnListAlarmInfo getAlarmInfo() {
        // IV-V1-2-1 変更行
        // return this.alarmInfo;
        return null;
    }

    /**
     * <p>[概 要] 行グループをフィルタ解除します。</p>
     * <p>[詳 細] 行グループを表示設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void changeFilterOff() {
        // IV-V1-2-1 削除開始
        // // 行グループフィルタ状態を「フィルタ解除状態:false」
        // this.setRowGroupFilterFlg(false);
        //
        // // 表示されているテーブル取得
        // BaseTable viewTable = frame.getVisibleTable();
        // // 行数取得
        // int rowCnt = this.getGroupRowCount();
        // // データヴュー取得
        // BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
        // int viewRowIndex = view.getViewRowIndex(this);
        // if (0 <= viewRowIndex) {
        //
        //     // テーブルの行の表示、非表示の境界となる行数分処理繰返し
        //     for (int i = 0; i < DISP_ROW_BOUND; i++) {
        //
        //         int index = viewRowIndex + i;
        //         // 行グループから行取得
        //         IBaseTableRow tableRow = this.getTableRow(i);
        //         // 行に表示設定
        //         tableRow.setHidden(false);
        //         viewTable.setRowHidden(index, tableRow.isHidden());
        //     }
        //
        //     if (this.getGenMeasValInfoFlg()) {
        //         // 発生計測値情報表示フラグが「ON」の場合明細行数分処理繰返し
        //         for (int i = DISP_ROW_BOUND; i < rowCnt; i++) {
        //             int index = viewRowIndex + i;
        //             // 行グループから行取得
        //             IBaseTableRow tableRow = this.getTableRow(i);
        //             // 行に表示設定
        //             tableRow.setHidden(false);
        //             viewTable.setRowHidden(index, tableRow.isHidden());
        //         }
        //     }        
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 行グループをフィルタ設定します。</p>
     * <p>[詳 細] 行グループを非表示設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void changeFilterOn() {
        // IV-V1-2-1 削除開始
        // // 行グループフィルタ状態を「フィルタ状態:true」
        // this.setRowGroupFilterFlg(true);
        //
        // // 表示されているテーブル取得
        // BaseTable viewTable = frame.getVisibleTable();
        // // 行数取得
        // int rowCnt = this.getGroupRowCount();
        // // データヴュー取得
        // BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
        // int viewRowIndex = view.getViewRowIndex(this);
        // if (0 <= viewRowIndex) {
        //
        //     for (int i = 0; i < rowCnt; i++) {
        //
        //         int index = viewRowIndex + i;
        //         IBaseTableRow tableRow = this.getTableRow(i);
        //         tableRow.setHidden(true);
        //         viewTable.setRowHidden(index, tableRow.isHidden());
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 行グループ内の1行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 山中 泉
     * @author 2026/03/31 彭 淮靖 IV-V1-2-1 削除
     */
    final class FirstTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            // IV-V1-2-1 削除開始
            // // セルスタイル変数定義
            // BaseCellStyle cellStyle;
            //
            // // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // //上、左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //         | JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_AREA);
            //
            // // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 上、左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //         | JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 特定作業中の場合
            // if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {
            //
            //     // 垂直位置設定(中央)
            //     cellStyle.setVerticalAlignment(JLabel.CENTER);
            //     // セル文字色設定
            //     cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
            //     // セル文字サイズ
            //     cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // }
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_BILL);
            //
            // // 3列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 上、左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //         | JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_EQUIP);
            //
            // // 4列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 上、左にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //         | JCTableEnum.BORDERSIDE_LEFT);
            // // 垂直位置設定(中央)
            // cellStyle.setVerticalAlignment(JLabel.CENTER);
            // // 太字に設定
            // cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // // セル色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_ALARM);
            //
            // // 5列目(▲/▼ボタン)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 上、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セル色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);
            //
            // // 6列目(診断)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // //上、左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //         | JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isShindanFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_CHECK);
            //
            // // 7列目(マスク設定(警報))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 上、左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //         | JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_ALARM);
            //
            // // 8列目(マスク設定(停電))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 上、左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //         | JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle, true);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);
            //
            // // 9列目(マスク設定(多発))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 上、左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //         | JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isManyMskFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_MANY);
            //
            // // 10列目(マスク設定(遠試))セルスタイルの設定
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 上、左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //         | JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isEnsikenMskFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
            // IV-V1-2-1 削除終了
        }

        /**
         * <p>[概 要] エリアを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newArea エリア
         */
        void setArea(String newArea) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newArea, CELL_AREA);
        }

        /**
         * <p>[概 要] ビルを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newBill ビル
         */
        void setBill(String newBill) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newBill, CELL_BILL);
        }

        /**
         * <p>[概 要] 設備(共有)、号器を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipAndGoki 設備(共有) + 号器
         */
        void setEquipAndGoki(String newEquipAndGoki) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newEquipAndGoki, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 警報種別、発生日時を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihousbtAndGendt 警報種別 + 発生日時
         */
        void setKeihousbt(String newKeihousbtAndGendt) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newKeihousbtAndGendt, CELL_ALARM);
        }

        /**
         * <p>[概 要] 表示変更ボタン(▲/▼ボタン)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setChangeShowBtn() {
            // IV-V1-2-1 削除開始
            // buttonChangeShow = new BaseButton(ChngShowBtnConstants.TEXT_HIDDEN);
            // buttonChangeShow.setSize(ChngShowBtnConstants.ROW_BTN_HEIGHT,
            //         ChngShowBtnConstants.ROW_BTN_WIDTH);
            // // 透過プロパティを設定
            // buttonChangeShow.setContentAreaFilled(false);
            // // 空のボーダを設定
            // buttonChangeShow.setBorder(BorderFactory.createEmptyBorder());
            // // 初期状態は非表示に設定
            // buttonChangeShow.setVisible(false);
            // buttonChangeShow.addActionListener(
            //     new ActionListener() {
            //
            //         public void actionPerformed(ActionEvent e) {
            //
            //             // 表示変更ボタン押下処理呼び出し
            //             changeShowActionPerformed(e);
            //         }
            //     }
            // );
            //
            // this.setValueAt(buttonChangeShow, CELL_CHANGESHOW_BTN);
            // IV-V1-2-1 削除終了
        }

        /**
         * <p>[概 要] 診断を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newCheck 診断
         */
        void setCheck(String newCheck) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newCheck, CELL_CHECK);
        }

        /**
         * <p>[概 要] マスク設定(警報)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskAlarm マスク設定(警報)
         */
        void setMaskAlarm(String newMaskAlarm) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newMaskAlarm, CELL_MASK_ALARM);
        }

        /**
         * <p>[概 要] マスク設定(停電)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskPowerFail マスク設定(停電)
         */
        void setMaskPowerFail(String newMaskPowerFail) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newMaskPowerFail, CELL_MASK_POWERFAIL);
        }

        /**
         * <p>[概 要] マスク設定(多発)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskMany マスク設定(多発)
         */
        void setMaskMany(String newMaskMany) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newMaskMany, CELL_MASK_MANY);
        }

        /**
         * <p>[概 要] マスク設定(遠試)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskRemote マスク設定(遠試)
         */
        void setMaskRemote(String newMaskRemote) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newMaskRemote, CELL_MASK_REMOTE);
        }

        /**
         * <p>[概 要] エリアセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setAreaErase() {
            // IV-V1-2-1 削除行
            // this.setValueAt("", CELL_AREA);
        }

        /**
         * <p>[概 要] ビルセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setBillErase() {
            // IV-V1-2-1 削除行
            // this.setValueAt("", CELL_BILL);
        }

        /**
         * <p>[概 要] 設備(共有)、号器セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setEquipAndGokiErase() {
            // IV-V1-2-1 削除行
            // this.setValueAt("", CELL_EQUIP);
        }
    }

    /**
     * <p>[概 要] 行グループ内の2行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 山中 泉
     * @author 2026/03/31 彭 淮靖 IV-V1-2-1 削除
     */
    final class SecondTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            // IV-V1-2-1 削除開始
            // // セルスタイル変数定義
            // BaseCellStyle cellStyle;
            //
            // // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // //左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_AREA);
            //
            // // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_BILL);
            //
            // // 3列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_EQUIP);
            //
            // // 4列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            // // 垂直位置設定(中央)
            // cellStyle.setVerticalAlignment(JLabel.CENTER);
            // // 太字に設定
            // cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // // セル色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_ALARM);
            //
            // // 5列目(▲/▼ボタン)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            // // セル色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);
            //
            // // 6列目(診断)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // //左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isShindanFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_CHECK);
            //
            // // 7列目(マスク設定(警報))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_ALARM);
            //
            // // 8列目(マスク設定(停電))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle, true);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);
            //
            // // 9列目(マスク設定(多発))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isManyMskFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_MANY);
            //
            // // 10列目(マスク設定(遠試))セルスタイルの設定
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isEnsikenMskFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
            // IV-V1-2-1 削除終了
        }

        /**
         * <p>[概 要] 県域を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeniki 県域
         */
        void setKeniki(String newKeniki) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newKeniki, CELL_AREA);
        }

        /**
         * <p>[概 要] フロアを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newFloor フロア
         */
        void setFloor(String newFloor) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newFloor, CELL_BILL);
        }

        /**
         * <p>[概 要] 設備(個別)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipNm 設備(個別)
         */
        void setEquipNm(String newEquipNm) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newEquipNm, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 警報内容を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihouContents 警報内容
         */
        void setKeihouContents(String newKeihouContents) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newKeihouContents, CELL_ALARM);
        }

        /**
         * <p>[概 要] 県域セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setKenikiErase() {
            // IV-V1-2-1 削除行
            // this.setValueAt("", CELL_AREA);
        }

        /**
         * <p>[概 要] フロアセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setFloorErase() {
            // IV-V1-2-1 削除行
            // this.setValueAt("", CELL_BILL);
        }

        /**
         * <p>[概 要] 設備(個別)を消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setEquipNmErase() {
            // IV-V1-2-1 削除行
            // this.setValueAt("", CELL_EQUIP);
        }
    }

    /**
     * <p>[概 要] 行グループ内の3行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 山中 泉
     * @author 2026/03/31 彭 淮靖 IV-V1-2-1 削除
     */
    final class ThirdTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            // IV-V1-2-1 削除開始
            // // セルスタイル変数定義
            // BaseCellStyle cellStyle;
            //
            // // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // //左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_AREA);
            //
            // // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 垂直位置設定(中央)
            // cellStyle.setVerticalAlignment(JLabel.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_BILL);
            //
            // // 3列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_EQUIP);
            //
            // // 4列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            // // 垂直位置設定(中央)
            // cellStyle.setVerticalAlignment(JLabel.CENTER);
            // // 太字に設定
            // cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // // セル色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_ALARM);
            //
            // // 5列目(▲/▼ボタン)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            // // セル色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);
            //
            // // 6列目(診断)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // //左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isShindanFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_CHECK);
            //
            // // 7列目(マスク設定(警報))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_ALARM);
            //
            // // 8列目(マスク設定(停電))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle, true);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);
            //
            // // 9列目(マスク設定(多発))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isManyMskFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_MANY);
            //
            // // 10列目(マスク設定(遠試))セルスタイルの設定
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isEnsikenMskFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
            // IV-V1-2-1 削除終了
        }

        /**
         * <p>[概 要] サービスセンタを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSc サービスセンタ
         */
        void setSc(String newSc) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newSc, CELL_AREA);
        }

        /**
         * <p>[概 要] RE状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newReState RE状態
         */
        void setReState(String newReState) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newReState, CELL_BILL);
        }

        /**
         * <p>[概 要] 資産管理会社を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSisanCom 資産管理会社
         */
        void setSisanCom(String newSisanCom) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newSisanCom, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 対応分類を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTaioubunruiNm 対応分類
         */
        void setTaioubunruiNm(String newTaioubunruiNm) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newTaioubunruiNm, CELL_ALARM);
        }

        /**
         * <p>[概 要] サービスセンタセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setScErase() {
            // IV-V1-2-1 削除行
            // this.setValueAt("", CELL_AREA);
        }

        /**
         * <p>[概 要] RE状態セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setReStateErase() {
            // IV-V1-2-1 削除行
            // this.setValueAt("", CELL_BILL);
        }

        /**
         * <p>[概 要] 資産管理会社を消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setSisanComErase() {
            // IV-V1-2-1 削除行
            // this.setValueAt("", CELL_EQUIP);
        }
    }

    /**
     * <p>[概 要] 行グループ内の4行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 山中 泉
     * @author 2026/03/31 彭 淮靖 IV-V1-2-1 削除
     */
    final class FourthTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize カラムサイズ
         * @param newKeihousbtCd 警報種別CD
         */
        public FourthTableRow(int newColumnSize, int newKeihousbtCd) {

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
            // IV-V1-2-1 削除開始
            // // セルスタイル変数定義
            // BaseCellStyle cellStyle;
            //
            // // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // //左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_AREA);
            //
            // // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_BILL);
            //
            // // 3列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 垂直位置設定(中央)
            // cellStyle.setVerticalAlignment(JLabel.CENTER);
            // // 太字に設定
            // cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_SUPPORT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_EQUIP);
            //
            // // 4列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            // // 垂直位置設定(中央)
            // cellStyle.setVerticalAlignment(JLabel.CENTER);
            // // 太字に設定
            // cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // // セル色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_ALARM);
            //
            // // 5列目(▲/▼ボタン)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            // // セル色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);
            //
            // // 6列目(診断)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // //左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isShindanFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_CHECK);
            //
            // // 7列目(マスク設定(警報))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_ALARM);
            //
            // // 8列目(マスク設定(停電))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle, true);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);
            //
            // // 9列目(マスク設定(多発))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isManyMskFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_MANY);
            //
            // // 10列目(マスク設定(遠試))セルスタイルの設定
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isEnsikenMskFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
            // IV-V1-2-1 削除終了
        }

        /**
         * <p>[概 要] 設備状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipState 設備状態
         */
        void setEquipState(String newEquipState) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newEquipState, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 設備状態を消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setEquipStateErase() {
            // IV-V1-2-1 削除行
            // this.setValueAt("", CELL_EQUIP);
        }

        /**
         * <p>[概 要] 各セルに下線を引きます。</p>
         * <p>[詳 細] この行が最終行の場合に呼び出され、各セルのボーダサイドに下線を追加します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setLastLineUnder() {
            // IV-V1-2-1 削除開始
            // // 行が保持する列数取得
            // int maxColum = this.getColumnSize();
            // // 全てのセルに対し下線設定処理を行う
            // BaseCellStyle cellStyle = null;
            // for (int i = 0; i < maxColum; i++) {
            //     // セルスタイル取得
            //     cellStyle = this.getCellStyleAt(i);
            //     // 既存のボーダサイドにさらに下線ボーダサイドを設定する
            //     cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
            //             | JCTableEnum.BORDERSIDE_BOTTOM);
            // }
            // IV-V1-2-1 削除終了
        }
    }

    /**
     * <p>[概 要] 行グループ内の5行目以降の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 山中 泉
     * @author 2026/03/31 彭 淮靖 IV-V1-2-1 削除
     */
    private final class FifthTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize カラムサイズ
         */
        public FifthTableRow(int newColumnSize) {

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
            // // IV-V1-2-1 削除開始
            // // セルスタイル変数定義
            // BaseCellStyle cellStyle;
            //
            // // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // //左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_AREA);
            //
            // // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_BILL);
            //
            // // 3列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_EQUIP);
            //
            // // 4列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_ALARM);
            //
            // // 5列目(▲/▼ボタン)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);
            // 
            // // 6列目(診断)セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // //左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isShindanFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_CHECK);
            // 
            // // 7列目(マスク設定(警報))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_ALARM);
            // 
            // // 8列目(マスク設定(停電))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle, true);
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);
            // 
            // // 9列目(マスク設定(多発))セルスタイル設定処理
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isManyMskFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_MANY);
            //
            // // 10列目(マスク設定(遠試))セルスタイルの設定
            // // セルスタイル初期化
            // cellStyle = new BaseCellStyle();
            // // 左、右にボーダ設定
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //         | JCTableEnum.BORDERSIDE_RIGHT);
            // // 水平位置設定(中央)
            // cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // // セル文字色設定
            // cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // // セル灰色設定処理呼び出し
            // PowerfailGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //         genComAlarmKindInfo.isEnsikenMskFlg());
            // // セルスタイル設定
            // this.setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
            // IV-V1-2-1 削除終了
        }

        /**
         * <p>[概 要] 計測値情報を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMeasValueInfo 計測値情報
         */
        void setMeasValueInfo(String newMeasValueInfo) {
            // IV-V1-2-1 削除行
            // this.setValueAt(newMeasValueInfo, CELL_ALARM);
        }

        /**
         * <p>[概 要] 各セルに下線を引きます。</p>
         * <p>[詳 細] この行が最終行の場合に呼び出され、各セルのボーダサイドに下線を追加します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setLastLineUnder() {
            // IV-V1-2-1 削除開始
            // // 行が保持する列数取得
            // int maxColum = this.getColumnSize();
            // // 全てのセルに対し下線設定処理を行う
            // BaseCellStyle cellStyle = null;
            // for (int i = 0; i < maxColum; i++) {
            //     // セルスタイル取得
            //     cellStyle = this.getCellStyleAt(i);
            //     // 既存のボーダサイドにさらに下線ボーダサイドを設定する
            //     cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
            //             | JCTableEnum.BORDERSIDE_BOTTOM);
            // }
            // IV-V1-2-1 削除終了
        }
    }
}

/*
 * $Log: PowerfailGenSttnListFilterRowGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
