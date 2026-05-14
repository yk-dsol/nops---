package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
// IV-V1-2-1 追加行
import javax.swing.border.BevelBorder;
// IV-V1-2-1 追加行
import java.awt.Color;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractMonitoringRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.jtable.AbstractMonitoringRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ChngShowBtnConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//v2_2-22追加開始
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//v2_2-22追加終了
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] ビル状況詳細機能で使用する行グループです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/2/15  CWK2-0089 SI3 対応。</p>
 * <p>[履 歴] 2007/1/09  v2_2-22,14変更</p>
 * <p>[履 歴] 2007/3/7 CW22-0150SIバグ修正</p>
 * <p>[履 歴] 2008/5/19 故障管理ID:0000427 対応</p>
 * <p>[履 歴] 2026/02/09 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2006/2/15 橋本 浩一 CWK2-0089 SI3 バグ修正
 * @author 2007/1/09 田中 久夫 v2_2-22,14変更
 * @author 2007/3/7  田中 久夫 CW22-0150SIバグ修正
 * @author 2008/5/19 山田 直樹 故障管理ID:0000427 対応
 * @author 2026/02/09 申 晙燮 IV-V1-2-1 変更
 */
final class BilSttnDetailRowGroup extends AbstractMonitoringRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル状況詳細用の警報・端子種別設定情報です。
     */
    private static final BilSttnDetailComAlarmKindInfo AKI
            = BilSttnDetailComAlarmKindInfo.getInstance();

    /**
     * フロア、ＲＥ状態項目の列番です。
     */
    static final int CELL_FLOOR = 0;

    /**
     * 設備・号器、資産管理会社、設備状態項目の列番です。
     */
    static final int CELL_EQUIP = 1;

    /**
     * 警報種別・発生日時、警報内容、対応分類項目の列番です。
     */
    static final int CELL_ALARM = 2;

    /**
     * ▲▼ボタン項目の列番です。
     */
    static final int CELL_CHANGESHOW_BTN = 3;

    /**
     * 診断項目の列番です。
     */
    static final int CELL_CHECK = 4;

    /**
     * マスク情報(警報)項目の列番です。
     */
    static final int CELL_MASK_ALARM = 5;

    /**
     * マスク情報(停電)項目の列番です。
     */
    static final int CELL_MASK_POWERFAIL = 6;

    /**
     * マスク情報(多発)項目の列番です。
     */
    static final int CELL_MASK_MANY = 7;

    /**
     * マスク情報(遠視)項目の列番です。
     */
    static final int CELL_MASK_REMOTE = 8;

    //v2_2-14 追加開始
    /**
     * マスク情報(遠試)項目の列番です。
     */
    static final int CELL_MAX_ROW = 9;
    //v2_2-14 追加終了

    // CWK2-0089 SI3 修正開始
    // /**
    //  * ビルセルの表示・非表示フラグです。
    //  */
    // private static boolean cellBillFlag;
    //
    // /**
    //  * 設備セルの表示・非表示フラグです。
    //  */
    // private static boolean cellEquipFlag;
    /**
     * ビルセルの表示・非表示フラグです。
     */
    private static boolean cellBillFlag = true;

    /**
     * 設備セルの表示・非表示フラグです。
     */
    private static boolean cellEquipFlag = true;
    // CWK2-0089 SI3 修正終了

    /**
     * テーブルカラムヘッダーの値です。
     */
    private static final String[][] TABLE_COLUMN_HEDAER = {
            // IV-V1-2-1 変更開始
            //{"フロア\nＲＥ状態", "設備・号器\n資産管理会社\n設備状態",
             //"警報種別・発生日時\n警報内容\n対応分類", "", "診\n\n断", "マスク情報", "", "", ""},
            //{"", "", "", "", "", "警\n報", "停\n電", "多\n発", "遠\n試"},
            //{"", "", "", "", "", "", "", "", ""}
            {"フロア","設備・号器", "警報種別・発生日時","","診","マ","ス","ク",""},
            {"ＲＥ状態", "資産管理会社", "警報内容","▲", "", "警", "停","多","遠"},
            {"", "設備状態","対応分類","▼", "断", "報", "電","発","試"}
    };
            // IV-V1-2-1 変更終了
    /**
     * テーブルカラムヘッダーの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * テーブルの行の表示、非表示の境界となる行数を表します。
     */
    public static final int DISP_ROW_BOUND = 4;

    /**
     * テーブルの行の1行目を表します。
     */
    public static final int FIRST_TABLE_ROW = 0;

    /**
     * テーブルの行の2行目を表します。
     */
    public static final int SECOND_TABLE_ROW = 1;

    /**
     * テーブルの行の3行目を表します。
     */
    public static final int THIRD_TABLE_ROW = 2;

    /**
     * テーブルの行の4行目を表します。
     */
    public static final int FORTH_TABLE_ROW = 3;

    /**
     * テーブルカラムヘッダーのカラムの幅です。
     */
    public static final int[] TABLE_COLUMN_WIDTH = {120, 246, 240, 26, 20, 20, 20, 20, 20};

    // IV-V1-2-1 追加行
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_HEADER_ROW_HEIGHT = 23;
    
    /**
     * ビル状況詳細機能で使用する警報情報です。
     */
    private BilSttnDetailAlarmInfo alarmInfo = null;

    /**
     * ビル状況詳細機能の画面です。
     */
    private BilSttnDetailCL frame = null;

    /**
     * 表示変更ボタン(▲/▼ボタン)です。
     */
    BaseButton buttonChangeShow = null;

    // IV-V1-2-1 追加行
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 23;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame ビル状況詳細機能の画面
     * @param alarmInfo ビル状況詳細機能で使用する警報情報
     */
    public BilSttnDetailRowGroup(BilSttnDetailCL frame,
                                    BilSttnDetailAlarmInfo alarmInfo) {

        super(TABLE_COLUMN_SIZE);
        this.frame = frame;
        this.alarmInfo = alarmInfo;
        // 行初期処理
        createRow();
    }

    /**
     * <p>[概 要] ビルセルの表示・非表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルセルの表示・非表示フラグ
     */
    boolean getCellBillFlag() {
        return cellBillFlag;
    }

    /**
     * <p>[概 要] ビルセルの表示・非表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellBillFlag cellBillFlag ビルセルの表示・非表示フラグ
     */
    void setCellBillFlag(boolean newCellBillFlag) {
        cellBillFlag = newCellBillFlag;
    }

    /**
     * <p>[概 要] 設備セルの表示・非表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備セルの表示・非表示フラグ
     */
    boolean getCellEquipFlag() {
        return cellEquipFlag;
    }

    /**
     * <p>[概 要] 設備セルの表示・非表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellEquipFlag 設備セルの表示・非表示フラグ
     */
    void setCellEquipFlag(boolean newCellEquipFlag) {
        cellEquipFlag = newCellEquipFlag;
    }

    /**
     * <p>[概 要] 行の初期処理を行います。</p>
     * <p>[詳 細] 行グループ内の行に初期設定、および値の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createRow() {

        // 発生計測値情報リストを取得
        List genMeasValInfoList = alarmInfo.getGenMeasValInfoList();

        //----------------------------
        // 1行目の項目設定処理
        //----------------------------
        // 1行目クラスのインスタンスを生成
        FirstTableRow firstRow = new FirstTableRow(getColumnSize(), alarmInfo.getKeihousbtCd());
        // フロア設定
        firstRow.setFloor(alarmInfo.getTableNewestFloorNm());
        // 設備名(共有)､号器設定
        firstRow.setEquipAndGoki(alarmInfo.getTableNewestSotNm1() + alarmInfo.getTableNewestGoki());
        // 警報種別、発生日時設定
        firstRow.setKeihousbt(alarmInfo.getTableNewestKeihousbtNm() + alarmInfo.getTableAlarmGenDt());
        // ▲/▼ボタン設定
        firstRow.setChangeShowBtn();
        // 診断設定
        firstRow.setCheck(alarmInfo.getTableGenShindanG());
        // マスク情報(警報)設定
        firstRow.setMaskAlarm(alarmInfo.getTableNewestKeihoMskcFlg());
        // マスク情報(停電)設定
        firstRow.setMaskPowerFail(alarmInfo.getTableNewestTidenmskcFlg());
        // マスク情報(多発)設定
        firstRow.setMaskMany(alarmInfo.getTableNewestManyMaskFlg());
        // マスク情報(遠試)設定
        firstRow.setMaskRemote(alarmInfo.getTableNewestEnsikenFlg());
        //v2_2-14 追加開始
        // Ｍ系異常の色設定
        BilSttnDetailRowGroup.setCellColorbyM(firstRow, this.alarmInfo.getTableNewestMTroublecFlg());
        // 故障管理ID:0000427 変更開始
        // セル灰色設定処理呼び出し
        //BilSttnDetailRowGroup.setCellColorGrayOutbyRow(firstRow, AKI.isShindanFlg());
        setBackColorGrayOut(firstRow);
        // 故障管理ID:0000427 変更終了
        //v2_2-14 追加終了
        //v2_2-22 追加開始
        setShindanCharColor(firstRow.getCellStyleAt(CELL_CHECK),
                this.alarmInfo.getShindanStateFlag(),
                this.alarmInfo.getGenShindanG());
        //v2_2-22 追加終了
        // 行グループに1行目追加
        addTableRow(firstRow);

        //----------------------------
        // 2行目の項目設定処理
        //----------------------------
        // 2行目クラスのインスタンスを生成
        SecondTableRow secondRow = new SecondTableRow(getColumnSize(), alarmInfo.getKeihousbtCd());
        // RE試験中フラグ、M系異常設定
        secondRow.setReState(alarmInfo.getTableNewestResikenFlg() + alarmInfo.getTableNewestMTroublecFlg());
        // 設備(個別)設定
        secondRow.setEquipNm(alarmInfo.getTableNewestSotNm2());
        // 警報内容設定
        secondRow.setKeihouContents(alarmInfo.getTableNewestKeihouNm());
        //v2_2-14 追加開始
        // Ｍ系異常の色設定
        BilSttnDetailRowGroup.setCellColorbyM(secondRow, this.alarmInfo.getTableNewestMTroublecFlg());
        // セル灰色設定処理呼び出し
        // 故障管理ID:0000427 変更開始
        //BilSttnDetailRowGroup.setCellColorGrayOutbyRow(secondRow, AKI.isShindanFlg());
        setBackColorGrayOut(secondRow);
        // 故障管理ID:0000427 変更終了
        //v2_2-14 追加終了
        // 行グループに2行目追加
        addTableRow(secondRow);

        //----------------------------
        // 3行目の項目設定処理
        //----------------------------
        // 3行目クラスのインスタンスを生成
        ThirdTableRow thirdRow = new ThirdTableRow(getColumnSize(), alarmInfo.getKeihousbtCd());

        // 資産管理会社設定
        thirdRow.setSisanCom(alarmInfo.getTableNewestSSisnkaiNm());
        // 対応分類設定
        thirdRow.setTaioubunruiNm(alarmInfo.getTableNewestTaioubunruiNm());
        //v2_2-14 追加開始
        // Ｍ系異常の色設定
        BilSttnDetailRowGroup.setCellColorbyM(thirdRow, this.alarmInfo.getTableNewestMTroublecFlg());
        // セル灰色設定処理呼び出し
        // 故障管理ID:0000427 変更開始
        //BilSttnDetailRowGroup.setCellColorGrayOutbyRow(thirdRow, AKI.isShindanFlg());
        setBackColorGrayOut(thirdRow);
        // 故障管理ID:0000427 変更終了
        //v2_2-14 追加終了
        // 行グループに3行目追加
        addTableRow(thirdRow);

        //----------------------------
        // 4行目の項目設定処理
        //----------------------------
        // 4行目クラスのインスタンスを生成
        FourthTableRow fourthRow = new FourthTableRow(getColumnSize(), alarmInfo.getKeihousbtCd());

        // 設備状態設定
        fourthRow.setEquipState(alarmInfo.getTableNewestSikenFlg()
                              + alarmInfo.getTableNewestSinsetuFlg());
        //v2_2-14 追加開始
        // Ｍ系異常の色設定
        BilSttnDetailRowGroup.setCellColorbyM(fourthRow, this.alarmInfo.getTableNewestMTroublecFlg());
        // セル灰色設定処理呼び出し
        // 故障管理ID:0000427 変更開始
        //BilSttnDetailRowGroup.setCellColorGrayOutbyRow(fourthRow, AKI.isShindanFlg());
        setBackColorGrayOut(fourthRow);
        // 故障管理ID:0000427 変更終了
        //v2_2-14 追加終了
        // 行グループに4行目追加
        addTableRow(fourthRow);

        //----------------------------
        // 残り計測値設定処理
        //-----------------------------
        // 発生計測値情報保持クラス変数定義
        BilSttnDetailMeasValInfo gMeasValInfo = null;

        // 発生計測値数変数定義
        int genMeasCount = 0;

        // 発生計測値件数取得処理
        if (genMeasValInfoList != null) {

            // 発生計測値リストがnullでない場合
            // 発生計測値件数取得
            genMeasCount = genMeasValInfoList.size();
        }

        // 計測値の設定を行う
        // 5行目以降を表す行クラス変数定義
        FifthTableRow afterRow = null;
        if (genMeasCount > 0) {

            for (int i = 0; i < genMeasCount; i++) {

                afterRow = new FifthTableRow(getColumnSize());

                // カウンターが発生計測値数以下の間実行
                gMeasValInfo = (BilSttnDetailMeasValInfo) genMeasValInfoList.get(i);  // 発生計測値取得

                // 計測内容名称設定
                // 計測値取得
                String[] measValueDisp = gMeasValInfo.getTableMeasValue(
                        alarmInfo.getKeihoSibtCd(),
                        alarmInfo.getSotiIfCd(),
                        alarmInfo.getNewestTm1Value(),
                        alarmInfo.getNewestTm2Value());

                // 1行目計測値設定
                afterRow.setMeasValueInfo(measValueDisp[0]);

                // 2行目が計測値nullでない場合
                if (measValueDisp[1] != null) {
                    //v2_2-14 追加開始
                    // Ｍ系異常の色設定
                    BilSttnDetailRowGroup.setCellColorbyMFifth(afterRow, this.alarmInfo.getTableNewestMTroublecFlg());
                    // セル灰色設定処理呼び出し
                    // 故障管理ID:0000427 変更開始
                    //BilSttnDetailRowGroup.setCellColorGrayOutbyRow(afterRow, AKI.isShindanFlg());
                    setBackColorGrayOut(afterRow);
                    // 故障管理ID:0000427 変更終了
                    //v2_2-14 追加終了
                    // 行グループに行追加
                    this.addTableRow(afterRow);

                    afterRow = new FifthTableRow(this.getColumnSize());

                    // 2行目計測値設定
                    afterRow.setMeasValueInfo(measValueDisp[1]);
                }
                //v2_2-14 追加開始
                //Ｍ系異常の色設定
                BilSttnDetailRowGroup.setCellColorbyMFifth(afterRow, this.alarmInfo.getTableNewestMTroublecFlg());
                // セル灰色設定処理呼び出し
                // 故障管理ID:0000427 変更開始
                //BilSttnDetailRowGroup.setCellColorGrayOutbyRow(afterRow, AKI.isShindanFlg());
                setBackColorGrayOut(afterRow);
                // 故障管理ID:0000427 変更終了
                //v2_2-14 追加終了
                // 行グループに行追加
                addTableRow(afterRow);
            }

        } else {

            String[] measValueDisp = TextHelper.createTimeThrhld(
                    alarmInfo.getKeihoSibtCd(),
                    alarmInfo.getSotiIfCd(),
                    alarmInfo.getNewestSetteisbtCd1(),
                    alarmInfo.getNewestTm1Value(),
                    alarmInfo.getNewestSetteisbtCd2(),
                    alarmInfo.getNewestTm2Value());

            for (int i = 0; i < measValueDisp.length; i++) {
                // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
                if (measValueDisp[i] == null) {
                    break;
                }
                afterRow = new FifthTableRow(this.getColumnSize());
                // 計測値設定
                afterRow.setMeasValueInfo(measValueDisp[i]);
                //v2_2-14 追加開始
                //Ｍ系異常の色設定
                BilSttnDetailRowGroup.setCellColorbyMFifth(afterRow, this.alarmInfo.getTableNewestMTroublecFlg());
                // セル灰色設定処理呼び出し
                // 故障管理ID:0000427 変更開始
                //BilSttnDetailRowGroup.setCellColorGrayOutbyRow(afterRow, AKI.isShindanFlg());
                // IV-V1-2-1 削除行
                //addTableRow(afterRow);
                // 故障管理ID:0000427 変更終了
                //v2_2-14 追加終了
                // 行グループに行追加
                this.addTableRow(afterRow);
            }
        }

        // 最終行処理
        int rowCount = getGroupRowCount();

        if (rowCount == DISP_ROW_BOUND) {
            // 最終追加行取得
            FourthTableRow fourthTableRow = (FourthTableRow) getTableRow(rowCount - 1);
            // 最終行に下線追加
            fourthTableRow.setLastLineUnder();
        } else {
            // 最終追加行取得
            afterRow = (FifthTableRow) getTableRow(rowCount - 1);
            // 最終行に下線追加
            afterRow.setLastLineUnder();
        }

        // ツールチップ文字列を設定
        // IV-V1-2-1 変更開始
        // addToolTipText(new JCCellRange(0, CELL_EQUIP, rowCount - 1, CELL_EQUIP),
        // TextHelper.createEquipToolTipText(alarmInfo.getNewestUnitSu(), alarmInfo.getNewestSisnjgshNm()));
        this.addToolTipText(new BaseTableCellRange(0, CELL_EQUIP, rowCount - 1, CELL_EQUIP),
            TextHelper.createEquipToolTipText(alarmInfo.getNewestUnitSu(), alarmInfo.getNewestSisnjgshNm()));
        // IV-V1-2-1 変更終了
        // 行数が表示対象行数より大きい場合
        if (rowCount > DISP_ROW_BOUND) {

            // 表示変更ボタン表示
            buttonChangeShow.setVisible(true);
        }

    }

    /**
     * <p>[概 要] 行の表示行変更ボタン押下処理です。</p>
     * <p>[詳 細] 行の表示行変更ボタンが押下された場合に呼び出されます。
     *            その時々の状態において、表示、非表示処理が切り替わります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベントオブジェクト
     */
    private void changeShowActionPerformed(ActionEvent e) {

        // 表示状態フラグを反転して取得。
        boolean hidden = !getTableRow(DISP_ROW_BOUND).isHidden();

        int rowCount = getGroupRowCount();
        // 保持行数が非表示行数以上存在するか
        if (DISP_ROW_BOUND < rowCount) {
          // 保持行数が表示変更対象以上の場合

            // IV-V1-2-1 追加行
            // 可視テーブル
            BaseTable viewTable = frame.getVisibleTable();
            
            // 表示テキスト変更処理
            // IV-V1-2-1 変更行
            //if (!hidden) {
            if (hidden) {
                //格納
                buttonChangeShow.setText(ChngShowBtnConstants.TEXT_HIDDEN);
                
                // IV-V1-2-1 追加行
                // 行格納処理呼び出し
                rowCloseAction(rowCount, hidden, viewTable);
                
            } else {

                buttonChangeShow.setText(ChngShowBtnConstants.TEXT_SHOW);
                
                // IV-V1-2-1 追加行
                // 行展開処理呼び出し
                rowOpenAction(rowCount, hidden, viewTable);
            }

            // IV-V1-2-1 削除開始
            // 表示されているテーブル
            // BaseTable viewTable = frame.getVisibleTable();
            // BaseJTable viewTable = frame.getVisibleTable();

            // BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
            // int viewRowIndex = view.getViewRowIndex(this);
            // if (0 <= viewRowIndex) {

            //  for (int i = DISP_ROW_BOUND; i < rowCount; i++) {

           //       int index = viewRowIndex + i;
           //       IBaseTableRow tablerow = getTableRow(i);
           //       tablerow.setHidden(hidden);
           //       viewTable.setRowHidden(index, tablerow.isHidden());
           //   }
           //}
           // IV-V1-2-1 削除終了
        }
    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 行の表示行変更ボタン押下時の行格納処理です。</p>
     * <p>[詳 細] 行の表示行変更ボタンが押下された場合に呼び出されます。
     *            その時々の状態において、表示、非表示処理が切り替わります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowCount 行数
     * @param hidden 表示フラグ
     * @param viewTable 画面に表示されているテーブル
     */
    public void rowCloseAction(int rowCount, boolean hidden, BaseTable viewTable) {

        // グループの4行目が展開中か否かを確認
        if (!this.getTableRow(DISP_ROW_BOUND).isHidden()) {
            // 展開中なら以下の処理を実行

            // 4行目の下の枠線を追加
            FourthTableRow forthTableRow = (FourthTableRow) this.getTableRow(3);
            forthTableRow.setLastLineUnder();

            for (int i = rowCount; i > DISP_ROW_BOUND; i--) {

                int index = viewTable.getRowIndexView(this) + i - 1;
                IBaseTableRow tableRow = this.getTableRow(i - 1);
                tableRow.setHidden(hidden);
                viewTable.setRowHidden(index, tableRow.isHidden(), this, tableRow);
            }
        }
        IBaseTableRow tableRow = this.getTableRow(0);
        BaseButton button = (BaseButton)tableRow.getValueAt(BilSttnDetailRowGroup.CELL_CHANGESHOW_BTN);
        button.setText("▼");
        tableRow.setValueAt(button, BilSttnDetailRowGroup.CELL_CHANGESHOW_BTN);
    }
    
    /**
     * <p>[概 要] 行の表示行変更ボタン押下時の行展開処理です。</p>
     * <p>[詳 細] 行の表示行変更ボタンが押下された場合に呼び出されます。
     *            その時々の状態において、表示、非表示処理が切り替わります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベントオブジェクト
     */
    public void rowOpenAction(int rowCount, boolean hidden, BaseTable viewTable) {

        // グループの4行目が展開中か否かを確認
        if (this.getTableRow(DISP_ROW_BOUND).isHidden()) {
            // 格納中なら以下の処理を実行

            // 4行目の下の枠線を削除
            FourthTableRow forthTableRow = (FourthTableRow) this.getTableRow(3);

            // 行が保持する列数取得
            int maxColum = this.getColumnSize();

            // 全てのセルに対し下線設定処理を行う
            for (int i = 0; i < maxColum; i++) {

                forthTableRow.getTableCellItemAt(i).getCellStyle().getBorder()
                .setBottomDrawFlag(false);

            }

            for (int i = DISP_ROW_BOUND; i < rowCount; i++) {

                int index = viewTable.getRowIndexView(this) + i;
                IBaseTableRow tableRow = this.getTableRow(i);
                tableRow.setHidden(hidden);
                viewTable.setRowHidden(index, tableRow.isHidden(), this, tableRow);
            }
        }
        IBaseTableRow tableRow = this.getTableRow(0);
        BaseButton button = (BaseButton)tableRow.getValueAt(BilSttnDetailRowGroup.CELL_CHANGESHOW_BTN);
        button.setText("▲");
        tableRow.setValueAt(button, BilSttnDetailRowGroup.CELL_CHANGESHOW_BTN);
    }
    // IV-V1-2-1 追加終了
    /**
     * <p>[概 要] 診断グループ識別の文字色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 追加</p>
     * @param cellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param shindanStateFlg 診断情報採取状態フラグ
     * @param shindanG 診断グループ識別
     */
    protected void setShindanCharColor(BaseCellStyle cellStyle,
            int shindanStateFlg,
            String shindanG) {
        if (shindanStateFlg == ShindanStateFlgConstants.DURING
                && shindanG == null) {
            // 診断情報採取状態フラグが「採取中」の場合
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_COLLECT_SPRE);
        }
        if (shindanG != null) {
            if (shindanStateFlg == ShindanStateFlgConstants.OTHER) {
                // 診断情報採取状態フラグが「他装置診断有」の場合

                cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_OTHER_SPRE);
            } else if (shindanStateFlg == NullValueConstants.INT_NULL
                    || shindanStateFlg == ShindanStateFlgConstants.FINISHED
                    || shindanStateFlg == ShindanStateFlgConstants.DURING) {
                // 診断情報採取状態フラグが「採取済」の場合

                cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            }
        }
    }

    /**
     * <p>[概 要] M系異常のセルの色設定処理を行います。</p>
     * <p>[詳 細] M系異常によって、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14追加</p>
     * <p>[履 歴] 2007/3/7 CW22-0150SIバグ修正</p>
     * @param row テーブルの行です。
     * @param tableNewestMTroublecFlg M系異常表示フラグ
     */
    public static void setCellColorbyM(BaseTableRow row, String tableNewestMTroublecFlg) {
        if (!"".equals(tableNewestMTroublecFlg)) {
            for (int i = 0; i < CELL_MAX_ROW; i++) {
                switch (i) {
                    case CELL_ALARM:
                    case CELL_CHANGESHOW_BTN:
                        break;
                    default:
                        setCellColorbyCellStyle(row.getCellStyleAt(i));
                    break;
                }
            } //CW22-0150SI追加開始
        } else {
            for (int i = 0; i < CELL_MAX_ROW; i++) {
                switch (i) {
                    case CELL_ALARM:
                    case CELL_CHANGESHOW_BTN:
                        break;
                    default:
                        setCellColorbyCellStyleNotM(row.getCellStyleAt(i));
                    break;
                }
            }
        } //CW22-0150SI追加終了
    }

    /**
     * <p>[概 要] M系異常のセルの色設定処理を行います。</p>
     * <p>[詳 細] M系異常によって、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14追加</p>
     * <p>[履 歴] 2007/3/7 CW22-0150SIバグ修正</p>
     * @param row テーブルの行です。
     * @param tableNewestMTroublecFlg M系異常表示フラグ
     */
    public static void setCellColorbyMFifth(FifthTableRow row, String tableNewestMTroublecFlg) {
        if (!"".equals(tableNewestMTroublecFlg)) {
            for (int i = 0; i < CELL_MAX_ROW; i++) {
                setCellColorbyCellStyle(row.getCellStyleAt(i));
            } //CW22-0150SI追加開始
        } else {
            for (int i = 0; i < CELL_MAX_ROW; i++) {
                setCellColorbyCellStyleNotM(row.getCellStyleAt(i));
            }
        } //CW22-0150SI追加終了

    }

    /**
     * <p>[概 要] セルの背景色設定処理を行います。</p>
     * <p>[詳 細] 背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14追加</p>
     * @param cellStyleAt セル
     */
    private static void setCellColorbyCellStyle(BaseCellStyle cellStyleAt) {
        cellStyleAt.setBackground(ScreenColorConstants.BACK_MAIN_TRBL_LINE);
    }
    /**
     * <p>[概 要] セルの背景色設定処理を行います。</p>
     * <p>[詳 細] 背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/3/7 CW22-0150SI対応におり追加</p>
     * @param cellStyleAt セル
     */
    private static void setCellColorbyCellStyleNotM(BaseCellStyle cellStyleAt) {
        cellStyleAt.setBackground(BaseColorConstants.BACK_TABLE_CELL);
    }

    ///**
    // * <p>[概 要] 診断表示、マスク情報(停電)、マスク情報(多発)、マスク情報(遠試)のセルの色設定処理を行います。</p>
    // * <p>[詳 細] 画面表示無しの場合に背景色をグレーアウトに設定します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] v2_2-14 追加</p>
    // * <p>[履 歴] 故障管理ID:0000427 削除</p>
    // * @param row テーブル列
    // * @param scrDispFlg 画面表示フラグ
    // */
    //public static void setCellColorGrayOutbyRow(BaseTableRow row, boolean scrDispFlg) {

    //    // 画面表示フラグが無しの場合
    //    if (scrDispFlg) {

    //        for (int i = CELL_CHECK; i <= CELL_MASK_REMOTE; i++) {
    //            if (i != CELL_MASK_ALARM) {
    //                // セル背景色をグレーアウトに設定
    //                row.getCellStyleAt(i).setBackground(ScreenColorConstants.BACK_GRAY_OUT);
    //            }
    //        }
    //    }
    //}

    /**
     * <p>[概 要] 診断表示、マスク情報(停電)、マスク情報(多発)、マスク情報(遠試)の
     *            セルの色設定処理を行います。</p>
     * <p>[詳 細] 画面表示無しの場合に背景色をグレーアウトに設定します。</p>
     * <p>[履 歴] 故障管理ID:0000427 追加</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行
     * @param scrDispFlg 画面表示フラグ
     * @param colFlg 設定欄フラグ
     */
    public static void setCellColorGrayOutbyRow(BaseTableRow row, boolean scrDispFlg, int colFlg) {

        // 画面表示フラグが無しの場合
        if (scrDispFlg) {
          //セル背景色をグレーアウトに設定
          row.getCellStyleAt(colFlg).setBackground(ScreenColorConstants.BACK_GRAY_OUT);
        }
    }

    /**
     * <p>[概 要] 背景色をグレーアウトに設定処理を行います。</p>
     * <p>[詳 細] 背景色をグレーアウトに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0000427 追加</p>
     * @param row テーブルの行です
     */
    public void setBackColorGrayOut(BaseTableRow row) {

        //診断欄セル灰色設定処理呼び出し
        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(row,
                AKI.isShindanFlg(), CELL_CHECK);
        //停電欄セル灰色設定処理呼び出し
        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(row,
                AKI.isPowerFailureMskFlg(), CELL_MASK_POWERFAIL);
        //多発欄セル灰色設定処理呼び出し
        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(row,
                AKI.isManyMskFlg(), CELL_MASK_MANY);
        //遠試欄セル灰色設定処理呼び出し
        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(row,
                AKI.isEnsikenMskFlg(), CELL_MASK_REMOTE);
    }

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
            case KeihouSbtCdConstants.POWER_FAILURE:
                // 停電の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_POWERFAIL);
                // 背景色(緑色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);
                break;
            case KeihouSbtCdConstants.COMM_TROUBLE:
                // 通信異常の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_COMM_TRBL);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_COMM_TRBL);
                break;
            default:
                // 上記以外は何も設定しない(デフォルト設定)
                break;
        }
    }

    /**
     * <p>[概 要] カラムヘッダーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame ビル状況詳細機能の画面
     * @return 生成されたカラムヘッダー
     */
    static IBaseTableRowGroup createColumnHeader(final BilSttnDetailCL newFrame) {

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
                // IV-V1-2-1 削除行
                // 編集不可を設定
                // cellStyle.setEditable(false);

                // IV-V1-2-1 変更開始
                // 1列目：フロア・ＲＥ状態
                // 2行5列目の場合("▲")
                // if (rowloop == 1 && colloop == CELL_CHANGESHOW_BTN) {
                if(colloop == CELL_FLOOR){
                    
                    if(rowloop == 0) {
                
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);
                    
                    } else if(rowloop == 1 ){

                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
                    // IV-V1-2-1 変更終了
                    // IV-V1-2-1 削除開始
                    // 全詳細行非表示ボタンを生成
                    //BaseButton buttonAllHidden = new BaseButton(ChngShowBtnConstants.TEXT_HIDDEN);
                    //buttonAllHidden.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT, ChngShowBtnConstants.HEAD_BTN_WIDTH);
                    // 透過プロパティを設定
                    //buttonAllHidden.setContentAreaFilled(false);
                    // 空のボーダを設定
                    //buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
                    // 全詳細行非表示ボタンのアクションを登録
                    //buttonAllHidden.addActionListener(new ActionListener() {
                        //public void actionPerformed(ActionEvent e) {
                           // 全詳細行非表示実行処理
                            //newFrame.buttonAllHiddenChangedActionPerformed(e, true);
                        //}
                    //});
                    // 行オブジェクトに全詳細行非表示ボタンを設定
                    // IV-V1-2-1 削除終了
                    //colRow.setValueAt(buttonAllHidden, colloop);
                  // 3行5列目の場合("▼")
                  // IV-V1-2-1 変更開始
                // } else if (rowloop == 2 && colloop == CELL_CHANGESHOW_BTN) {
                    } else if (rowloop == 2) {

                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                    // IV-V1-2-1 変更終了
                    // IV-V1-2-1 削除開始
                    // 全詳細行表示ボタンを生成
                    //BaseButton buttonAllShow = new BaseButton(ChngShowBtnConstants.TEXT_SHOW);
                    //buttonAllShow.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT, ChngShowBtnConstants.HEAD_BTN_WIDTH);
                    // 透過プロパティを設定
                    //buttonAllShow.setContentAreaFilled(false);
                    // 空のボーダを設定
                    //buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
                    // 全詳細行表示ボタンのアクションを登録
                    //buttonAllShow.addActionListener(new ActionListener() {
                    //    public void actionPerformed(ActionEvent e) {
                            // 全詳細行表示実行処理
                    //        newFrame.buttonAllHiddenChangedActionPerformed(e, false);
                    //    }
                    //});
                    // 行オブジェクトに全詳細行表示ボタンを設定
                    //colRow.setValueAt(buttonAllShow, colloop);
                    // IV-V1-2-1 削除終了
                    }

                // IV-V1-2-1 変更開始
                // 2列目：設備・号器
                }else if(colloop == CELL_EQUIP){
                  
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 1){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);

                    }else if(rowloop == 2){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                    
                    }
                // IV-V1-2-1 変更終了
                // ボーダーサイドを生成
                // IV-V1-2-1 削除開始
                //int cellBorderSide = 0;
                // 4列目の場合("警報種別・発生日時", "警報内容", "対応分類")
                // if (colloop == CELL_ALARM) {

                    // 4列目のセルの左側にボーダーを設定
                    // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
                // IV-V1-2-1 削除終了
                // IV-V1-2-1 変更開始
                // 5列目の場合("", "▲", "▼")
                // 3列目：警報種別内容
                } else if (colloop == CELL_ALARM) {

                    if(rowloop == 0){
                     
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, false);

                    }else if(rowloop == 1){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);

                    }else if(rowloop == 2){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, false);
                    
                    }
                // IV-V1-2-1 変更終了
                    // 5列目のセルの右側にボーダーを設定
                    // IV-V1-2-1 削除開始
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
                // 上記以外の場合
                // } else {
                // IV-V1-2-1 削除終了
                // IV-V1-2-1 変更開始
                 // 4列目：▲▼ボタン
                }else if(colloop == CELL_CHANGESHOW_BTN){
                  
                    if(rowloop == 0){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, true);

                    }else if(rowloop == 1){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);
                      
                        // 全詳細行非表示ボタンを生成
                        BaseButton buttonAllHidden = new BaseButton(ChngShowBtnConstants.TEXT_HIDDEN);
                        buttonAllHidden.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT, 
                                                ChngShowBtnConstants.HEAD_BTN_WIDTH);
                        // 透過プロパティを設定
                        buttonAllHidden.setContentAreaFilled(false);
                        // 空のボーダを設定
                        buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
                        // 全詳細行非表示ボタンのアクションを登録
                        buttonAllHidden.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                // 全詳細行非表示実行処理
                                newFrame.buttonAllHiddenChangedActionPerformed(e, true);
                            }
                        });
                   
                        // 行オブジェクトに全詳細行非表示ボタンを設定
                        colRow.setValueAt(buttonAllHidden, colloop);
                    }else if(rowloop == 2){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, true);
                      
                        // 全詳細行表示ボタンを生成
                        BaseButton buttonAllShow = new BaseButton(ChngShowBtnConstants.TEXT_SHOW);
                        buttonAllShow.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT, 
                                        ChngShowBtnConstants.HEAD_BTN_WIDTH);
                        // 透過プロパティを設定
                        buttonAllShow.setContentAreaFilled(false);
                        // 空のボーダを設定
                        buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
                        // 全詳細行表示ボタンのアクションを登録
                        buttonAllShow.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                // 全詳細行表示実行処理
                                newFrame.buttonAllHiddenChangedActionPerformed(e, false);
                            }
                        });
                        // 行オブジェクトに全詳細行表示ボタンを設定
                        colRow.setValueAt(buttonAllShow, colloop);
                    }
                // IV-V1-2-1 変更終了
                    // IV-V1-2-1 削除開始
                    // 左及び右側にボーダーを設定
                    // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                // }
                    // IV-V1-2-1 削除終了
                // IV-V1-2-1 変更開始
                // 5列目：診断
                }else if(colloop == CELL_CHECK){
                
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 1){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);

                    }else if(rowloop == 2){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                    
                    }
                // 6列目：マスク情報 警報
                }else if(colloop == CELL_MASK_ALARM){
                
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, false);

                    }else if(rowloop == 1){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 2){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                    
                    }
                 // 7列目：マスク情報 停電
                 }else if(colloop == CELL_MASK_POWERFAIL){
                
                     if(rowloop == 0){
                    
                         cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, true, false);

                    }else if(rowloop == 1){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 2){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                    
                    }
                // 8例目：マスク情報 多発
                }else if(colloop == CELL_MASK_MANY){
                
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, true, false);

                    }else if(rowloop == 1){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 2){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                    
                    }
                // 9例目：マスク情報 遠試
                }else if(colloop == CELL_MASK_REMOTE){
                
                    if(rowloop == 0){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, true, true);

                    }else if(rowloop == 1){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 2){
                    
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                    
                    }
                // IV-V1-2-1 変更終了    
                }
                // 1行目の場合
                // if (rowloop == 0) {

                    // 5列目の場合("", "▲", "▼")
                    // if (colloop == CELL_CHANGESHOW_BTN) {

                        // 上側にボーダーを設定
                       // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                    // 上記以外の場合
                    //} else {

                        // 上及び下側にボーダーを設定
                        //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
                        //| JCTableEnum.BORDERSIDE_BOTTOM;
                    //}
                // 3行目又は2行6列目以降の場合
                //} else if (rowloop == 2 || colloop >= CELL_CHECK && rowloop == 1) {

                    // 下側にボーダーを設定
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                //}
                // IV-V1-2-1 変更終了
                // セルスタイルにセルボーダーサイドを設定
                // IV-V1-2-1 変更開始
                // cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);  // 枠線を設定
                cellStyle.setBackground(new Color(205, 205, 205)); // 背景色を設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                // IV-V1-2-1 変更終了
                // IV-V1-2-1 削除行
                // セルスタイルにセルボーダーを設定
                // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_ETCHED_OUT));
                // 行オブジェクトにセルボーダーを設定
                colRow.setCellStyleAt(cellStyle, colloop);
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
    public BilSttnDetailAlarmInfo getAlarmInfo() {
        return alarmInfo;
    }

    /**
     * <p>[概 要] 行グループ内の1行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2007/1/09 v2_2-14変更</p>
     *            2026/02/09 IV-V1-2-1 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 辻本 雅章
     * @author　2007/1/09　田中 久夫 v2_2-14変更
     * @author  2026/02/09 申 晙燮 IV-V1-2-1 変更
     */
    final class FirstTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnDetailRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

            // IV-V1-2-1 追加行
            // 行の高さを設定
            this.setHeight(TABLE_ROW_HEIGHT);
            // セルスタイル設定処理
            BaseCellStyle cellStyle;    // セルスタイル変数定義

            //------------------------------------------------------------------
            // 1列目(フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // IV-V1-2-1 変更開始
            // 上、左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                        // | JCTableEnum.BORDERSIDE_LEFT
                                        // | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_FLOOR);

            //------------------------------------------------------------------
            // 2列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         // | JCTableEnum.BORDERSIDE_LEFT
                                         // | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_EQUIP);

            //------------------------------------------------------------------
            //3列目(警報種別/警報内容/対応分類)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左にボーダ設定
            // IV-V1-2-1 変更開始
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         // | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // IV-V1-2-1 変更終了
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            BilSttnDetailRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // IV-V1-2-1 追加行
            //cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_ALARM);

            //------------------------------------------------------------------
            // 4列目(▲/▼ボタン)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、右にボーダ設定
            // IV-V1-2-1 変更開始
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         // | JCTableEnum.BORDERSIDE_LEFT
                                         // | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // IV-V1-2-1 変更終了
            // セル色設定処理呼び出し
            BilSttnDetailRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // IV-V1-2-1 追加行(test)
            cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
            // IV-V1-2-1 追加行
            //cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            //------------------------------------------------------------------
            // 5列目(診断)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //上、左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         // | JCTableEnum.BORDERSIDE_LEFT
                                         // | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            //v2_2-14削除開始
            // 診断セルが非表示設定ならばグレーアウト
            //if (AKI.isShindanFlg()) {
            // cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            // }
            //v2_2-14削除終了

            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_CHECK);

            //------------------------------------------------------------------
            // 6列目(マスク設定(警報))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更開始
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         // | JCTableEnum.BORDERSIDE_LEFT
                                         // | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_ALARM);

            //------------------------------------------------------------------
            // 7列目(マスク設定(停電))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更開始
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         // | JCTableEnum.BORDERSIDE_LEFT
                                         // | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            if (AKI.isPowerFailureMskFlg()) {
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);

            //------------------------------------------------------------------
            // 8列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         //| JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            //v2_2-14削除開始
            //if (AKI.isManyMskFlg()) {
            // cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_MANY);

            //------------------------------------------------------------------
            // 9列目(マスク設定(遠試))セルスタイルの設定
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
                                         //| JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            //v2_2-14削除開始
            //if (AKI.isEnsikenMskFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_REMOTE);

        }

        /**
         * <p>[概 要] フロアを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newFloor フロア
         */
        void setFloor(String newFloor) {

            setValueAt(newFloor, CELL_FLOOR);
        }

        /**
         * <p>[概 要] フロアを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return フロア
         */
        String getFloor() {

            return (String) getValueAt(CELL_FLOOR);
        }

        /**
         * <p>[概 要] 設備(共有)、号器を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipAndGoki 設備(共有) + 号器
         */
        void setEquipAndGoki(String newEquipAndGoki) {

            setValueAt(newEquipAndGoki, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 設備(共有)、号器を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 設備(共有) + 号器
         */
        String getEquipAndGoki() {

            return (String) getValueAt(CELL_EQUIP);
        }

        /**
         * <p>[概 要] 警報種別、発生日時を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihousbtAndGendt 警報種別 + 発生日時
         */
        void setKeihousbt(String newKeihousbtAndGendt) {

            setValueAt(newKeihousbtAndGendt, CELL_ALARM);
        }

        /**
         * <p>[概 要] 警報種別、発生日時を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報種別 + 発生日時
         */
        String getKeihousbt() {

            return (String) getValueAt(CELL_ALARM);
        }

        /**
         * <p>[概 要] 表示変更ボタン(▲/▼ボタン)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setChangeShowBtn() {

            buttonChangeShow = new BaseButton(ChngShowBtnConstants.TEXT_HIDDEN);
            // IV-V1-2-1 削除行
            //buttonChangeShow.setSize(ChngShowBtnConstants.ROW_BTN_HEIGHT, ChngShowBtnConstants.ROW_BTN_WIDTH);
            // IV-V1-2-1 削除行
            // 透過プロパティを設定
            //buttonChangeShow.setContentAreaFilled(false);
            
            // IV-V1-2-1 変更行
            // 空のボーダを設定
            //buttonChangeShow.setBorder(BorderFactory.createEmptyBorder());
            buttonChangeShow.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            // 初期状態は非表示に設定
            buttonChangeShow.setVisible(false);
            buttonChangeShow.addActionListener(
                new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        // 表示変更ボタン押下処理呼び出し
                        changeShowActionPerformed(e);
                    }
                }
            );

            setValueAt(buttonChangeShow, CELL_CHANGESHOW_BTN);
        }

        /**
         * <p>[概 要] 診断を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newCheck 診断
         */
        void setCheck(String newCheck) {

            setValueAt(newCheck, CELL_CHECK);
        }

        /**
         * <p>[概 要] 診断を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 診断
         */
        String getCheck() {

            return (String) getValueAt(CELL_CHECK);
        }

        /**
         * <p>[概 要] マスク設定(警報)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskAlarm マスク設定(警報)
         */
        void setMaskAlarm(String newMaskAlarm) {

            setValueAt(newMaskAlarm, CELL_MASK_ALARM);
        }

        /**
         * <p>[概 要] マスク設定(警報)を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return マスク設定(警報)
         */
        String getMaskAlarm() {

            return (String) getValueAt(CELL_MASK_ALARM);
        }

        /**
         * <p>[概 要] マスク設定(停電)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskPowerFail マスク設定(停電)
         */
        void setMaskPowerFail(String newMaskPowerFail) {

            setValueAt(newMaskPowerFail, CELL_MASK_POWERFAIL);
        }

        /**
         * <p>[概 要] マスク設定(停電)を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return マスク設定(停電)
         */
        String getMaskPowerFail() {

            return (String) getValueAt(CELL_MASK_POWERFAIL);
        }

        /**
         * <p>[概 要] マスク設定(多発)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskMany マスク設定(多発)
         */
        void setMaskMany(String newMaskMany) {

            setValueAt(newMaskMany, CELL_MASK_MANY);
        }

        /**
         * <p>[概 要] マスク設定(多発)を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return マスク設定(多発)
         */
        String getMaskMany() {

            return (String) getValueAt(CELL_MASK_MANY);
        }

        /**
         * <p>[概 要] マスク設定(遠試)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskRemote マスク設定(遠試)
         */
        void setMaskRemote(String newMaskRemote) {

            setValueAt(newMaskRemote, CELL_MASK_REMOTE);
        }

        /**
         * <p>[概 要] マスク設定(遠試)を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return マスク設定(遠試)
         */
        String getMaskRemote() {

            return (String) getValueAt(CELL_MASK_REMOTE);
        }

        /**
         * <p>[概 要] ビルセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setBillErase() {

            setValueAt("", CELL_FLOOR);
        }

        /**
         * <p>[概 要] 設備(共有)、号器セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setEquipAndGokiErase() {

            setValueAt("", CELL_EQUIP);
        }
    }

    /**
     * <p>[概 要] 行グループ内の2行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2007/1/09　v2_2-14変更</p>
 　　*            2026/02/09 IV-V1-2-1 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 辻本 雅章
     * @author　2007/1/09　田中 久夫 v2_2-14変更
     * @author 2026/02/09 申 晙燮 IV-V1-2-1 変更
     */
    final class SecondTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnDetailRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

            // 1列目(フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // IV-V1-2-1 変更開始
            // 左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            //v2_2-14 変更開始
            // セル文字色設定
            // Ｍ系異常と試験中複数表示されでいるの場合は、
            // 全部赤色を表示する、試験中一つを表示するの場合は、
            // 青緑色を表示します。
            //cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            if (!"".equals(alarmInfo.getTableNewestResikenFlg())) {
                cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            }
            if (!"".equals(alarmInfo.getTableNewestMTroublecFlg())) {
                cellStyle.setForeground(ScreenColorConstants.CHAR_MAIN_TRBL);
            }
            //v2_2-14 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_FLOOR);

            // 2列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // IV-V1-2-1 変更開始
            // 左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_EQUIP);

            // 3列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 変更終了
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            BilSttnDetailRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_ALARM);

            // 4列目(▲/▼ボタン)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // IV-V1-2-1 変更終了
            // セル色設定処理呼び出し
            BilSttnDetailRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            //------------------------------------------------------------------
            // 5列目(診断)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //v2_2-14削除開始
            // 診断セルが非表示設定ならばグレーアウト
            //if (AKI.isShindanFlg()) {
            //   cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_CHECK);

            //------------------------------------------------------------------
            // 6列目(マスク設定(警報))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                        // | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_ALARM);

            // 7列目(マスク設定(停電))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //v2_2-14削除開始
            //if (AKI.isPowerFailureMskFlg()) {
            // cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);

            //------------------------------------------------------------------
            // 8列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //v2_2-14削除開始
            //if (AKI.isManyMskFlg()) {
            //cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_MANY);

            //------------------------------------------------------------------
            // 9列目(マスク設定(遠試))セルスタイルの設定
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            //v2_2-14削除開始
            //if (AKI.isEnsikenMskFlg()) {
            // cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
        }

//        /**
//         * <p>[概 要] フロアを設定します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param newFloor フロア
//         */
//        void setFloor(String newFloor) {
//
//            setValueAt(newFloor, CELL_FLOOR);
//        }
//
//        /**
//         * <p>[概 要] フロアを取得します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @return フロア
//         */
//        String getFloor() {
//
//            return (String) getValueAt(CELL_FLOOR);
//        }

        /**
         * <p>[概 要] RE状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newReState RE状態
         */
        void setReState(String newReState) {

            setValueAt(newReState, CELL_FLOOR);
        }

        /**
         * <p>[概 要] RE状態を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return RE状態
         */
        String getReState() {

            return (String) getValueAt(CELL_FLOOR);
        }
        /**
         * <p>[概 要] 設備(個別)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipNm 設備(個別)
         */
        void setEquipNm(String newEquipNm) {

            setValueAt(newEquipNm, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 設備(個別)を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 設備(個別)
         */
        String getEquipNm() {

            return (String) getValueAt(CELL_EQUIP);
        }

        /**
         * <p>[概 要] 警報内容を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihouContents 警報内容
         */
        void setKeihouContents(String newKeihouContents) {

            setValueAt(newKeihouContents, CELL_ALARM);
        }

        /**
         * <p>[概 要] 警報内容を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報内容
         */
        String getKeihouContents() {

            return (String) getValueAt(CELL_ALARM);
        }

        /**
         * <p>[概 要] フロアセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setFloorErase() {

            setValueAt("", CELL_FLOOR);
        }

        /**
         * <p>[概 要] 設備(個別)を消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setEquipNmErase() {

            setValueAt("", CELL_EQUIP);
        }

    }

    /**
     * <p>[概 要] 行グループ内の3行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2007/1/09　v2_2-14変更</p>
     *            2026/02/09 IV-V1-2-1 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 辻本 雅章
     * @author 2007/1/09 田中 久夫 v2_2-14変更
     * @author 2026/02/09 申 晙燮 IV-V1-2-1 変更
     */
    final class ThirdTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnDetailRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

            // 1列目(フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // IV-V1-2-1 変更開始
            // 左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_FLOOR);

            // 2列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_EQUIP);

            // 3列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 変更終了
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());

            // セル色設定処理呼び出し
            BilSttnDetailRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_ALARM);

            // 4列目(▲/▼ボタン)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // IV-V1-2-1 変更終了
            // セル色設定処理呼び出し
            BilSttnDetailRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            //-----------------------------------------------------------------
            // 5列目(診断)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //v2_2-14削除開始
            // 診断セルが非表示設定ならばグレーアウト
            //if (AKI.isShindanFlg()) {
            // cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_CHECK);

            //------------------------------------------------------------------
            // 6列目(マスク設定(警報))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_ALARM);

            // 7列目(マスク設定(停電))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //v2_2-14削除開始
            //if (AKI.isPowerFailureMskFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);

            //------------------------------------------------------------------
            // 8列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         // | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //v2_2-14削除開始
            //if (AKI.isManyMskFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_MANY);

            //------------------------------------------------------------------
            // 9列目(マスク設定(遠試))セルスタイルの設定
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            //v2_2-14削除開始
            //if (AKI.isEnsikenMskFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
        }

//        /**
//         * <p>[概 要] RE状態を設定します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param newReState RE状態
//         */
//        void setReState(String newReState) {
//
//            setValueAt(newReState, CELL_FLOOR);
//        }
//
//        /**
//         * <p>[概 要] RE状態を取得します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @return RE状態
//         */
//        String getReState() {
//
//            return (String) getValueAt(CELL_FLOOR);
//        }

        /**
         * <p>[概 要] 資産管理会社を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSisanCom 資産管理会社
         */
        void setSisanCom(String newSisanCom) {

            setValueAt(newSisanCom, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 資産管理会社を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 資産管理会社
         */
        String getSisanCom() {

            return (String) getValueAt(CELL_EQUIP);
        }


        /**
         * <p>[概 要] 対応分類を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTaioubunruiNm 対応分類
         */
        void setTaioubunruiNm(String newTaioubunruiNm) {

            setValueAt(newTaioubunruiNm, CELL_ALARM);
        }

        /**
         * <p>[概 要] 対応分類を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 対応分類
         */
        String gtTaioubunruiNm() {

            return (String) getValueAt(CELL_ALARM);
        }

        /**
         * <p>[概 要] RE状態セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setReStateErase() {

            setValueAt("", CELL_FLOOR);
        }

        /**
         * <p>[概 要] 資産管理会社を消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setSisanComErase() {

            setValueAt("", CELL_EQUIP);
        }

    }

    /**
     * <p>[概 要] 行グループ内の4行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2007/1/09　v2_2-14変更</p>
     *            2026/02/09 IV-V1-2-1 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 辻本 雅章
     * @author 2007/1/09　田中 久夫 v2_2-14変更
     * @author 2026/02/09 申 晙燮 IV-V1-2-1 変更
     */
    final class FourthTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnDetailRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

            // IV-V1-2-1 追加行
            // 行の高さを設定
            this.setHeight(TABLE_ROW_HEIGHT);
          
            // セルスタイル設定処理
            BaseCellStyle cellStyle;    // セルスタイル変数定義

            // 1列目(フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // IV-V1-2-1 変更開始
            // 左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_FLOOR);

            // 2列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 変更終了
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_SUPPORT);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_EQUIP);

            // 3列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 変更終了
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            BilSttnDetailRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_ALARM);

            // 4列目(▲/▼ボタン)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // IV-V1-2-1 変更終了
            // セル色設定処理呼び出し
            BilSttnDetailRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            //------------------------------------------------------------------
            // 5列目(診断)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // 診断セルが非表示設定ならばグレーアウト
            //v2_2-14削除開始
            //if (AKI.isShindanFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_CHECK);

            //------------------------------------------------------------------
            // 6列目(マスク設定(警報))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_ALARM);

            // 7列目(マスク設定(停電))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //v2_2-14削除開始
            //if (AKI.isPowerFailureMskFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);

            //------------------------------------------------------------------
            // 8列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //v2_2-14削除開始
            //if (AKI.isManyMskFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_MANY);

            //------------------------------------------------------------------
            // 9列目(マスク設定(遠試))セルスタイルの設定
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            //v2_2-14削除開始
            //if (AKI.isEnsikenMskFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
        }

        /**
         * <p>[概 要] 設備状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipState 設備状態
         */
        void setEquipState(String newEquipState) {

            setValueAt(newEquipState, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 設備状態を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 設備状態
         */
        String getEquipState() {

            return (String) getValueAt(CELL_EQUIP);
        }

        /**
         * <p>[概 要] 設備状態を消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setEquipStateErase() {

            setValueAt("", CELL_EQUIP);
        }

        /**
         * <p>[概 要] 各セルに下線を引きます。</p>
         * <p>[詳 細] この行が最終行の場合に呼び出され、各セルのボーダサイドに下線を追加します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setLastLineUnder() {
            // 行が保持する列数取得
            int maxColum = getColumnSize();
            // IV-V1-2-1 削除行
            // 全てのセルに対し下線設定処理を行う
            // BaseCellStyle cellStyle = null;

            for (int i = 0; i < maxColum; i++) {
            	// IV-V1-2-1 削除行
                // セルスタイル取得
                // cellStyle = getCellStyleAt(i);
                // IV-V1-2-1 削除行
                // 既存のボーダサイドにさらに下線ボーダサイドを設定する
                //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
                                                //| JCTableEnum.BORDERSIDE_BOTTOM);
              // IV-V1-2-1 追加行
              this.getTableCellItemAt(i).getCellStyle().getBorder().setBottomDrawFlag(true);
            }
        }

    }

    /**
     * <p>[概 要] 行グループ内の5行目以降の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2007/1/09　v2_2-14変更</p>
     *            2026/02/09 IV-V1-2-1 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 辻本 雅章
     * @author 2007/1/09　田中 久夫 v2_2-14変更
     * @author 2026/02/09 申 晙燮 IV-V1-2-1 変更
     */
    final class FifthTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnDetailRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

            // IV-V1-2-1 追加行
            // 行の高さを設定
            this.setHeight(TABLE_ROW_HEIGHT);
            
            // セルスタイル設定処理
            BaseCellStyle cellStyle;    // セルスタイル変数定義

            // 1列目(フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // IV-V1-2-1 変更開始
            // 左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_FLOOR);

            // 2列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_EQUIP);

            // 3列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_ALARM);

            // 4列目(▲/▼ボタン)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            // 5列目(診断)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // 診断セルが非表示設定ならばグレーアウト
            //v2_2-14削除開始
            //if (AKI.isShindanFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_CHECK);

            // 6列目(マスク設定(警報))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_ALARM);

            // 7列目(マスク設定(停電))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //v2_2-14削除開始
            //if (AKI.isPowerFailureMskFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);

            // 8列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //v2_2-14削除開始
            //if (AKI.isManyMskFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_MANY);

            // 9列目(マスク設定(遠試))セルスタイルの設定
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更開始
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
                                         //| JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            //v2_2-14削除開始
            //if (AKI.isEnsikenMskFlg()) {
            //  cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //}
            //v2_2-14削除終了
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
        }

        /**
         * <p>[概 要] 計測値情報を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMeasValueInfo 計測値情報
         */
        void setMeasValueInfo(String newMeasValueInfo) {

            setValueAt(newMeasValueInfo, CELL_ALARM);
        }

        /**
         * <p>[概 要] 計測値情報を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 計測値情報
         */
        String getMeasValueInfo() {

            return (String) getValueAt(CELL_ALARM);
        }

        /**
         * <p>[概 要] 各セルに下線を引きます。</p>
         * <p>[詳 細] この行が最終行の場合に呼び出され、各セルのボーダサイドに下線を追加します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setLastLineUnder() {
            // 行が保持する列数取得
            int maxColum = getColumnSize();
            // IV-V1-2-1 削除行
            // 全てのセルに対し下線設定処理を行う
            // BaseCellStyle cellStyle = null;
            for (int i = 0; i < maxColum; i++) {
                // セルスタイル取得
                // IV-V1-2-1 削除行
                //cellStyle = getCellStyleAt(i);
                // 既存のボーダサイドにさらに下線ボーダサイドを設定する
                // IV-V1-2-1 削除行
                //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
                                                //| JCTableEnum.BORDERSIDE_BOTTOM);

              // IV-V1-2-1 追加行
              this.getTableCellItemAt(i).getCellStyle().getBorder().setBottomDrawFlag(false);
            }
        }
    }
}

/*
 * $Log: BilSttnDetailRowGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
