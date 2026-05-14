package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlistfilter;

// IV-V1-2-1 追加行
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
// IV-V1-2-3 追加行
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
// IV-V1-2-1 追加行
import javax.swing.border.BevelBorder;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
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
// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
// IV-V1-2-3 追加行
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
//v2_2-22 追加行
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
// IV-V1-2-3 追加行
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ChngShowBtnConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.AbstractGenSttnListAlarmInfo;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.AbstractGenSttnListRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.AbstractGenSttnListRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComAlarmKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListMeasValInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//v2_2-22 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
// IV-V1-2-3 追加行
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
//v2_2-22 追加終了
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] 故障発生状況一覧（フィルタ）機能で使用する行グループです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/12/27 v2_2-14,22 変更
 *            2007/02/06 CW22-7004SI バグ修正
 *            2007/09/19 v3_1-20 変更
 *            2008/03/12 CW31-0355SI 修正
 *            2009/04/21 故障管理ID:0000520 対応。
 *            2026/04/20 IV-V1-2-1 変更。
 *            2026/04/20 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2009 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2006/12/27 李 可 v2_2-14,22 変更
 * @author 2007/02/06 李 可 CW22-7004SI バグ修正
 * @author 2007/09/19 方 頴慧 v3_1-20 変更
 * @author 2008/03/12 方 頴慧 CW31-0355SI 修正
 * @author 2009/04/21 阿部 雄太 故障管理ID:0000520 対応
 * @author 2026/04/20 曹 卓卿 IV-V1-2-1 変更
 * @author 2026/04/20 曹 卓卿 IV-V1-2-3 変更
 */
final class TrblGenSttnListFilterRowGroup extends AbstractGenSttnListRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * エリア、県域、サービスセンタ項目の列番です。
     */
    static final int CELL_AREA = 0;

    /**
     * ビル、フロア、ＲＥ状態項目の列番です。
     */
    static final int CELL_BILL = 1;

    //IV-V1-2-3 追加行
    /**
     * ビル、フロア特異情報項目の列番です。
     */
    static final int CELL_BILL_TOKUI = 2;

    /**
     * 設備・号器、資産管理会社、設備状態項目の列番です。
     */
    //IV-V1-2-3 変更行
    //static final int CELL_EQUIP = 2;
    static final int CELL_EQUIP = 3;

    //IV-V1-2-3 追加行
    /**
     * 設備・号器、資産管理会社特異情報項目の列番です。
     */
    static final int CELL_EQUIP_TOKUI = 4;

    /**
     * 警報種別・発生日時、警報内容、対応分類項目の列番です。
     */
    //IV-V1-2-3 変更行
    //static final int CELL_ALARM = 3;
    static final int CELL_ALARM = 5;

    //IV-V1-2-3 追加行
    /**
     * 警報種別・発生日時、警報内容特異情報項目の列番です。
     */
    static final int CELL_ALARM_TOKUI = 6;

    //IV-V1-2-3 変更開始
    /**
     * ▲▼ボタン項目の列番です。
     */
    //static final int CELL_CHANGESHOW_BTN = 4;
    static final int CELL_CHANGESHOW_BTN = 7;

    /**
     * 診断項目の列番です。
     */
    //static final int CELL_CHECK = 5;
    static final int CELL_CHECK = 8;

    //v3_1-20 追加開始
    /**
     * 入局項目の列番です。
     */
    //static final int CELL_ONSTAT = 6;
    static final int CELL_ONSTAT = 9;

    /**
     * 試験情報（ＲＥ）項目の列番です。
     */
    //static final int CELL_RE_TEST = 7;
    static final int CELL_RE_TEST = 10;

    /**
     * 試験情報（装置）項目の列番です。
     */
    //static final int CELL_SOTI_TEST = 8;
    static final int CELL_SOTI_TEST = 11;
    //v3_1-20 追加終了
    //v3_1-20 変更開始
    /**
     * マスク情報(警報)項目の列番です。
     */
    //static final int CELL_MASK_ALARM = 6;
    //static final int CELL_MASK_ALARM = 9;
    static final int CELL_MASK_ALARM = 12;

    /**
     * マスク情報(停電)項目の列番です。
     */
    //static final int CELL_MASK_POWERFAIL = 7;
    //static final int CELL_MASK_POWERFAIL = 10;
    static final int CELL_MASK_POWERFAIL = 13;

    /**
     * マスク情報(多発)項目の列番です。
     */
    //static final int CELL_MASK_MANY = 8;
    //static final int CELL_MASK_MANY = 11;
    static final int CELL_MASK_MANY = 14;

    /**
     * マスク情報(遠試)項目の列番です。
     */
    //static final int CELL_MASK_REMOTE = 9;
    //static final int CELL_MASK_REMOTE = 12;
    static final int CELL_MASK_REMOTE = 15;

    //v2_2-14 追加開始
    /**
     * マスク情報(遠試)項目の列番です。
     */
    //static final int CELL_MAX_ROW = 10;
    static final int CELL_MAX_ROW = 16;
    //v2_2-14 追加終了
    //v3_1-20  変更終了
    //IV-V1-2-3 変更終了
    /**
     * テーブルカラムヘッダーの値です。
     */
    private static final String[][] TABLE_COLUMN_HEDAER = {
            //v3_1-20 変更
            //{"エリア\n県域\nサービスセンタ", "ビル\nフロア\nＲＥ状態", "設備・号器\n資産管理会社\n設備状態",
            //"警報種別・発生日時\n警報内容\n対応分類", "", "診\n\n断", "マスク情報", "", "", ""},
            //{"", "", "", "", "", "", "警\n報", "停\n電", "多\n発", "遠\n試"},
            //{"", "", "", "", "", "", "", "", "", ""}

            // IV-V1-2-1 変更開始
            //{"県域\nサービスセンタ", "ビル\nフロア\nＲＥ状態", "設備・号器\n資産管理会社\n設備状態",
            //    "警報種別・発生日時\n警報内容\n対応分類", "", "診\n\n断", "入\n\n局", "試験", "", "マスク情報", "", "", ""},
            //   {"", "", "", "", "", "", "", "Ｒ\nＥ", "装\n置", "警\n報", "停\n電", "多\n発", "遠\n試"},
            //   {"", "", "", "", "", "", "", "", "", "", "", "", ""}
            {"県域","ビル", "","設備・号器","","警報種別・発生日時","","","診","入","試","験","マ","ス","ク",""},
            {"サービスセンタ","フロア","", "資産管理会社","","警報内容","","▲","","","R","装", "警", "停","多","遠"},
            {"","ＲＥ状態", "", "設備状態","","対応分類","","▼","断", "局","E","置","報", "電","発","試"}
            // IV-V1-2-1 変更終了
    };

    /**
     * テーブルカラムヘッダーの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * テーブルの行の表示、非表示の境界となる行数を表します。
     */
    //v3_1-20 変更行
    //public static final int DISP_ROW_BOUND = 4;
    public static final int DISP_ROW_BOUND = 2;

    /**
     * テーブルカラムヘッダーのカラムの幅です。
     */
    //v3_1-20 変更行
    //public static final int[] TABLE_COLUMN_WIDTH = {135, 220, 251, 253, 26, 20, 20, 20, 20, 20};
    // IV-V1-2-3 変更行
    //public static final int[] TABLE_COLUMN_WIDTH = {135, 220, 251, 253, 26, 20, 20, 20, 20, 20, 20, 20, 20};
    public static final int[] TABLE_COLUMN_WIDTH = {135, 220, 25, 251, 25, 253, 25, 26, 20, 20, 20, 20, 20, 20, 20, 20};

    /**
     * 故障発生状況一覧（フィルタ）機能で使用する警報情報です。
     */
    private TrblGenSttnListFilterAlarmInfo alarmInfo = null;

    /**
     * 故障発生状況一覧（フィルタ）機能の画面です。
     */
    private TrblGenSttnListFilterCL frame = null;

    /**
     * 発生状況一覧用の警報・端子種別設定情報です。
     */
    private GenSttnListComAlarmKindInfo genComAlarmKindInfo = GenSttnListComAlarmKindInfo.getInstance();

    /**
     * 表示変更ボタン(▲/▼ボタン)です。
     */
    BaseButton buttonChangeShow = null;

    // IV-V1-2-1追加開始
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_HEADER_ROW_HEIGHT = 23;

    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 23;
    // IV-V1-2-1 追加終了

    // IV-V1-2-3追加開始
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
     * @param frame 故障発生状況一覧（フィルタ）機能の画面
     * @param alarmInfo 故障発生状況一覧（フィルタ）機能で使用する警報情報
     */
    public TrblGenSttnListFilterRowGroup(TrblGenSttnListFilterCL frame,
            TrblGenSttnListFilterAlarmInfo alarmInfo) {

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

        // 発生計測値情報リストを取得
        List genMeasValInfoList = this.alarmInfo.getGenMeasValInfoList();
        // 発生計測値情報保持クラス変数定義
        GenSttnListMeasValInfo gMeasValInfo = null;

        // 発生計測値数変数定義
        int genMeasCount = 0;

        // 発生計測値件数取得処理
        if (genMeasValInfoList != null) {

            // 発生計測値リストがnullでない場合
            // 発生計測値件数取得
            genMeasCount = genMeasValInfoList.size();
        }

        //----------------------------
        // 1行目の項目設定処理
        //----------------------------
        // 1行目クラスのインスタンスを生成
        FirstTableRow firstRow = new FirstTableRow(this.getColumnSize(),
                this.alarmInfo.getKeihousbtCd());
        //v3_1-20 変更開始
        // エリア設定
        //firstRow.setArea(this.alarmInfo.getTableSitenNm());
        //県域設定
        firstRow.setKeniki(this.alarmInfo.getTableEigyoNm());
        //v3_1-20 変更終了
        // ビル設定
        firstRow.setBill(this.alarmInfo.getTableBillRk()
                + this.alarmInfo.getTableBillNm());
        // 設備名(共有)､号器設定
        firstRow.setEquipAndGoki(this.alarmInfo.getTableNewestSotNm1()
                + this.alarmInfo.getTableNewestGoki());
        // 警報種別、共有フラグ、発生日時設定
        firstRow.setKeihousbt(this.alarmInfo.getTableNewestKeihousbtNm()
                + this.alarmInfo.getTableAlarmGenDt());
        // ▲/▼ボタン設定
        firstRow.setChangeShowBtn();
        // 診断設定
        firstRow.setCheck(this.alarmInfo.getTableGenShindanG());
        //v3_1-20 追加開始
        // 入局設定
        firstRow.setOnStat(this.alarmInfo.getTableEnterStat());
        // 試験（ＲＥ）設定
        firstRow.setRe(this.alarmInfo.getTableDispNewestResikenFlg());
        // 試験（装置）設定
        firstRow.setSoti(this.alarmInfo.getTableDispNewestSikenFlg());
        //v3_1-20 追加終了
        // マスク情報(警報)設定
        firstRow.setMaskAlarm(this.alarmInfo.getTableNewestKeihoMskcFlg());
        // マスク情報(停電)設定
        firstRow.setMaskPowerFail(this.alarmInfo.getTableNewestTidenmskcFlg());
        // マスク情報(多発)設定
        firstRow.setMaskMany(this.alarmInfo.getTableNewestManyMaskFlg());
        // マスク情報(遠試)設定
        firstRow.setMaskRemote(this.alarmInfo.getTableNewestEnsikenFlg());
        // v2_2-14 追加開始
        // Ｍ系異常の色設定
        TrblGenSttnListFilterRowGroup.setCellColorbyM(firstRow, this.alarmInfo.getTableNewestMTroublecFlg());
        //v3_1-20 変更開始
        // セル灰色設定処理呼び出し
        //TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(firstRow, genComAlarmKindInfo.isShindanFlg());
        setBackColorGrayOut(firstRow);
        //v3_1-20 変更終了
        // v2_2-14 追加終了
        // v2_2-22 追加開始
        setShindanCharColor(firstRow.getCellStyleAt(CELL_CHECK),
                this.alarmInfo.getShindanStateFlag(),
                this.alarmInfo.getGenShindanG());
        // v2_2-22 追加終了

        // IV-V1-2-3 追加開始
        // ビル名称・資産管理会社名称特異情報を設定
        if (this.alarmInfo.getBillTokuiFlag() == TokuiFlgConstants.FLG_ON) {
            firstRow.setValueAt(IMAGE_ICON_UPDATE, CELL_BILL_TOKUI);
        } else {
            firstRow.setValueAt("", CELL_BILL_TOKUI);
        }
        // 設備・号器、資産管理会社特異情報を設定
        if (this.alarmInfo.getSotiTokuiFlag()== TokuiFlgConstants.FLG_ON) {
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

        // 行グループに1行目追加
        this.addTableRow(firstRow);

        //----------------------------
        // 2行目の項目設定処理
        //----------------------------
        // 2行目クラスのインスタンスを生成
        SecondTableRow secondRow = new SecondTableRow(this.getColumnSize(),
                this.alarmInfo.getKeihousbtCd());
        //v3_1-20 変更開始
        // 県域設定
        //secondRow.setKeniki(this.alarmInfo.getTableEigyoNm());
        // サービスセンタ設定
        secondRow.setSc(this.alarmInfo.getTableScNm());
        //v3_1-20 変更終了
        // フロア設定
        secondRow.setFloor(this.alarmInfo.getTableNewestFloorNm());
        // 設備(個別)設定
        secondRow.setEquipNm(this.alarmInfo.getTableNewestSotNm2());
        // 警報内容設定
        secondRow.setKeihouContents(this.alarmInfo.getTableNewestKeihouNm());
        // v2_2-14 追加開始
        // Ｍ系異常の色設定
        TrblGenSttnListFilterRowGroup.setCellColorbyM(secondRow, this.alarmInfo.getTableNewestMTroublecFlg());
        //v3_1-20 変更開始
        // セル灰色設定処理呼び出し
        //TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(secondRow, genComAlarmKindInfo.isShindanFlg());
        setBackColorGrayOut(secondRow);
        //v3_1-20 変更終了
        // v2_2-14 追加終了

        // 行グループに2行目追加
        this.addTableRow(secondRow);

        //----------------------------
        // 3行目の項目設定処理
        //----------------------------
        // 3行目クラスのインスタンスを生成
        ThirdTableRow thirdRow = new ThirdTableRow(this.getColumnSize(),
                this.alarmInfo.getKeihousbtCd());
        //v3_1-20 削除開始
        // サービスセンタ設定
        //thirdRow.setSc(this.alarmInfo.getTableScNm());
        //v3_1-20 削除終了
        // RE試験中フラグ、M系異常設定
        thirdRow.setReState(this.alarmInfo.getTableNewestResikenFlg()
                + this.alarmInfo.getTableNewestMTroublecFlg());
        // 資産管理会社設定
        thirdRow.setSisanCom(this.alarmInfo.getTableNewestSSisnkaiNm());
        // 対応分類設定
        thirdRow.setTaioubunruiNm(this.alarmInfo.getTableNewestTaioubunruiNm());
        //v3_1-20 追加行
        thirdRow.setHidden(true);
        // v2_2-14 追加開始
        // Ｍ系異常の色設定
        TrblGenSttnListFilterRowGroup.setCellColorbyM(thirdRow, this.alarmInfo.getTableNewestMTroublecFlg());
        //v3_1-20 変更開始
        // セル灰色設定処理呼び出し
        //TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(thirdRow, genComAlarmKindInfo.isShindanFlg());
        setBackColorGrayOut(thirdRow);
        //v3_1-20 変更終了
        // v2_2-14 追加終了

        // 行グループに3行目追加
        this.addTableRow(thirdRow);

        //----------------------------
        // 4行目の項目設定処理
        //----------------------------
        // 4行目クラスのインスタンスを生成
        FourthTableRow fourthRow = new FourthTableRow(this.getColumnSize(),
                this.alarmInfo.getKeihousbtCd());

        // 設備状態設定
        fourthRow.setEquipState(this.alarmInfo.getTableNewestSikenFlg()
                + this.alarmInfo.getTableNewestSinsetuFlg());
        //v3_1-20 追加行
        fourthRow.setHidden(true);
        // v2_2-14 追加開始
        // Ｍ系異常の色設定
        TrblGenSttnListFilterRowGroup.setCellColorbyM(fourthRow, this.alarmInfo.getTableNewestMTroublecFlg());
        //v3_1-20 変更開始
        // セル灰色設定処理呼び出し
        //TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(fourthRow, genComAlarmKindInfo.isShindanFlg());
        setBackColorGrayOut(fourthRow);
        //v3_1-20 変更終了
        // v2_2-14 追加終了

        // 行グループに4行目追加
        this.addTableRow(fourthRow);

        //----------------------------
        // 残り計測値設定処理
        //-----------------------------
        // 計測値の設定を行う
        // 5行目以降を表す行クラス変数定義
        FifthTableRow afterRow = null;
        if (genMeasCount > 0) {

            for (int i = 0; i < genMeasCount; i++) {

                afterRow = new FifthTableRow(this.getColumnSize());

                // 発生計測値取得
                gMeasValInfo = (GenSttnListMeasValInfo) genMeasValInfoList.get(i);

                // 計測値取得
                String[] measValueDisp = gMeasValInfo.getTableMeasValue(alarmInfo.getKeihoSibtCd(),
                                                                        alarmInfo.getSotiIfCd(),
                                                                        alarmInfo.getNewestTm1Value(),
                                                                        alarmInfo.getNewestTm2Value());

                // 1行目計測値設定
                afterRow.setMeasValueInfo(measValueDisp[0]);
                // CW31-0355SI 追加行
                afterRow.setHidden(true);
                // 2行目が計測値nullでない場合
                if (measValueDisp[1] != null) {
                    // v2_2-14 追加開始
                    // Ｍ系異常の色設定
                    TrblGenSttnListFilterRowGroup.setCellColorbyMFifth(afterRow, this.alarmInfo.getTableNewestMTroublecFlg());
                    //v3_1-20 変更開始
                    // セル灰色設定処理呼び出し
                    //TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(afterRow, genComAlarmKindInfo.isShindanFlg());
                    setBackColorGrayOut(afterRow);
                    //v3_1-20 変更終了
                    // v2_2-14 追加終了
                    // 行グループに行追加
                    this.addTableRow(afterRow);

                    afterRow = new FifthTableRow(this.getColumnSize());

                    // 2行目計測値設定
                    afterRow.setMeasValueInfo(measValueDisp[1]);
                    // CW31-0355SI 追加行
                    afterRow.setHidden(true);
                }
                // v2_2-14 追加開始
                // Ｍ系異常の色設定
                TrblGenSttnListFilterRowGroup.setCellColorbyMFifth(afterRow, this.alarmInfo.getTableNewestMTroublecFlg());
                //v3_1-20 変更開始
                // セル灰色設定処理呼び出し
                //TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(afterRow, genComAlarmKindInfo.isShindanFlg());
                setBackColorGrayOut(afterRow);
                //v3_1-20 変更終了
                // v2_2-14 追加終了
                // CW31-0355SI 削除開始
                //v3_1-20 追加行
                //afterRow.setHidden(true);
                // CW31-0355SI 削除終了
                // 行グループに行追加
                this.addTableRow(afterRow);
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
                // v2_2-14 追加開始
                // Ｍ系異常の色設定
                TrblGenSttnListFilterRowGroup.setCellColorbyMFifth(afterRow, this.alarmInfo.getTableNewestMTroublecFlg());
                //v3_1-20 変更開始
                // セル灰色設定処理呼び出し
                //TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(afterRow, genComAlarmKindInfo.isShindanFlg());
                setBackColorGrayOut(afterRow);
                //v3_1-20 変更終了
                // v2_2-14 追加終了
                //v3_1-20 追加行
                afterRow.setHidden(true);
                // 行グループに行追加
                this.addTableRow(afterRow);
            }
        }

        // 最終行処理
        int rowCount = this.getGroupRowCount();
        //v3_1-20 変更開始
        //if (rowCount == DISP_ROW_BOUND) {
        //    // 最終追加行取得
        //    FourthTableRow fourthTableRow = (FourthTableRow) this.getTableRow(rowCount - 1);
        //    // 最終行に下線追加
        //    fourthTableRow.setLastLineUnder();
        //} else {
        //    // 最終追加行取得
        //    afterRow = (FifthTableRow) this.getTableRow(rowCount - 1);
        //    // 最終行に下線追加
        //    afterRow.setLastLineUnder();
        //}
        if (rowCount == DISP_ROW_BOUND) {
            // 最終追加行取得
            SecondTableRow secondTableRow = (SecondTableRow) this.getTableRow(rowCount - 1);
            // 最終行に下線追加
            secondTableRow.setLastLineUnder();
        } else {

            if (rowCount == 4) {
                //最終追加行取得
                FourthTableRow fourthTableRow = (FourthTableRow) this.getTableRow(rowCount - 1);
                //最終行に下線追加
                fourthTableRow.setLastLineUnder();
            } else {
                // 最終追加行取得
                afterRow = (FifthTableRow) this.getTableRow(rowCount - 1);
                // 最終行に下線追加
                afterRow.setLastLineUnder();
            }

        }
        //v3_1-20 変更終了
        // ツールチップ文字列を設定
        // IV-V1-2-1 変更行
        //this.addToolTipText(new JCCellRange(0, CELL_BILL, rowCount - 1, CELL_BILL),
        this.addToolTipText(new BaseTableCellRange(0, CELL_BILL, rowCount - 1, CELL_BILL),
                TextHelper.createBilToolTip(alarmInfo.getBillKnm(), alarmInfo.getKSisnkaiNm()));

        // IV-V1-2-1 変更行
        //this.addToolTipText(new JCCellRange(0, CELL_EQUIP, rowCount - 1, CELL_EQUIP),
        this.addToolTipText(new BaseTableCellRange(0, CELL_EQUIP, rowCount - 1, CELL_EQUIP),
                TextHelper.createEquipToolTipText(alarmInfo.getNewestUnitSu(), alarmInfo.getNewestSisnjgshNm()));

        // 行数が表示対象行数より大きい場合
        if (rowCount > DISP_ROW_BOUND) {

            // 表示変更ボタン表示
            this.buttonChangeShow.setVisible(true);
        }
    }

    /**
     * <p>[概 要] 診断グループ識別の文字色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 追加</p>
     * @param cellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param shindanStateFlg 診断情報採取状態フラグ
     * @param shindanG 診断グループ識別
     */
    private void setShindanCharColor(BaseCellStyle cellStyle,
            int shindanStateFlg,
            String shindanG) {
        if (null != shindanG ){
            switch (shindanStateFlg) {
                // 診断情報採取状態フラグ：3
                case ShindanStateFlgConstants.OTHER :
                    cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_OTHER_SPRE);
                    break;
                // 診断情報採取状態フラグ：null
                case NullValueConstants.INT_NULL :
                // 診断情報採取状態フラグ：1
                case ShindanStateFlgConstants.DURING :
                // 診断情報採取状態フラグ：2
                case ShindanStateFlgConstants.FINISHED :
                    cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
                    break;
                default :
                    break;
                    
            }
        } else if(shindanStateFlg == ShindanStateFlgConstants.DURING){
            // 診断情報採取状態フラグが「採取中」の場合
            
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_COLLECT_SPRE);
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
        boolean hidden = !this.getTableRow(DISP_ROW_BOUND).isHidden();

        int rowCount = this.getGroupRowCount();

        // 保持行数が表示変更対象以上の場合
        if (DISP_ROW_BOUND < rowCount) {

            // IV-V1-2-1 追加行
            // 可視テーブル
            BaseTable viewTable = frame.getVisibleTable();

            // IV-V1-2-1 追加開始
            boolean wasSelected = this.isSelected();
            if (wasSelected) {
                this.setSelected(false);
                // 全行の背景色をorgBackgroundに復元する
                for (int j = 0; j < this.getGroupRowCount(); j++) {
                    IBaseTableRow row = this.getTableRow(j);
                    for (int k = 0; k < viewTable.getColumnCount(); k++) {
                        BaseCellStyle cellStyle = row.getCellStyleAt(k);
                        if (cellStyle.getBackground() != null
                                && cellStyle.getOrgBackground() != null) {
                            cellStyle.setBackground(cellStyle.getOrgBackground());
                            row.getTableCellItemAt(k).setCellStyle(cellStyle);
                        }
                    }
                }
            }
            // IV-V1-2-1 追加終了

            // 表示状態フラグが最大表示の場合
            // IV-V1-2-1 変更行
            //if (!hidden) {
            if (hidden) {

                // 表示変更ボタンの最小表示設定
                buttonChangeShow.setText(ChngShowBtnConstants.TEXT_HIDDEN);
                // IV-V1-2-1 削除行
                // 発生計測値情報表示フラグに表示を設定
                //setGenMeasValInfoFlg(true);
                // IV-V1-2-3 追加行
                // 行格納処理呼び出し
                rowCloseAction(rowCount, hidden, viewTable);

            // 表示状態フラグが最小表示の場合
            } else {

                // 表示変更ボタンの最大表示設定
                buttonChangeShow.setText(ChngShowBtnConstants.TEXT_SHOW);
                // IV-V1-2-1 削除行
                // 発生計測値情報表示フラグに非表示を設定
                //setGenMeasValInfoFlg(false);
                // IV-V1-2-3 追加行
                // 行展開処理呼び出し
                rowOpenAction(rowCount, hidden, viewTable);
            }

            // IV-V1-2-1 追加開始
            if (wasSelected) {
                viewTable.setSelectionFilter(this);
            }
            // IV-V1-2-1 追加終了

            // IV-V1-2-1 削除開始
            // 表示されているテーブル
            //BaseTable viewTable = frame.getVisibleTable();

            //BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
            //int viewRowIndex = view.getViewRowIndex(this);
            //if (0 <= viewRowIndex) {

            //    for (int i = DISP_ROW_BOUND; i < rowCount; i++) {

            //        int index = viewRowIndex + i;
            //        IBaseTableRow tablerow = this.getTableRow(i);
            //        tablerow.setHidden(hidden);
            //        viewTable.setRowHidden(index, tablerow.isHidden());
            //    }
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
        BaseButton button = (BaseButton)tableRow.getValueAt(TrblGenSttnListFilterRowGroup.CELL_CHANGESHOW_BTN);
        button.setText("▼");
        tableRow.setValueAt(button, TrblGenSttnListFilterRowGroup.CELL_CHANGESHOW_BTN);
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
        BaseButton button = (BaseButton)tableRow.getValueAt(TrblGenSttnListFilterRowGroup.CELL_CHANGESHOW_BTN);
        button.setText("▲");
        tableRow.setValueAt(button, TrblGenSttnListFilterRowGroup.CELL_CHANGESHOW_BTN);
    }
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] M系異常のセルの色設定処理を行います。</p>
     * <p>[詳 細] M系異常によって、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 追加</p>
     * @param row テーブルの行です。
     * @param tableNewestMTroublecFlg M系異常表示フラグ
     */
    static void setCellColorbyM(BaseTableRow row, String tableNewestMTroublecFlg) {
        if(!"".equals(tableNewestMTroublecFlg)){
            for(int i = 0 ; i<CELL_MAX_ROW ; i++){
                switch (i) {
                    case CELL_ALARM:
                    case CELL_CHANGESHOW_BTN:
                    // IV-V1-2-3 追加行
                    case CELL_ALARM_TOKUI:
                        break;
                    default:
                        setCellColorbyCellStyle(row.getCellStyleAt(i));
                    break;
                }
            }
        } else {
            for(int i = 0 ; i<CELL_MAX_ROW ; i++){
                switch (i) {
                    case CELL_ALARM:
                    case CELL_CHANGESHOW_BTN:
                    // IV-V1-2-3 追加行
                    case CELL_ALARM_TOKUI:
                        break;
                    default:
                        setCellColorbyCellStyleNotM(row.getCellStyleAt(i));
                    break;
                }
            }
        }
        
    }                  

    /**                     
     * <p>[概 要] M系異常のセルの色設定処理を行います。</p>
     * <p>[詳 細] M系異常によって、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 追加</p>
     * @param row テーブルの行です。
     * @param tableNewestMTroublecFlg M系異常表示フラグ
     */                     
    static void setCellColorbyMFifth(FifthTableRow row, String tableNewestMTroublecFlg) {
        if(!"".equals(tableNewestMTroublecFlg)){
            for(int i = 0 ; i<CELL_MAX_ROW ; i++){
                setCellColorbyCellStyle(row.getCellStyleAt(i));
            }
        } else {
            for(int i = 0 ; i<CELL_MAX_ROW ; i++){
                setCellColorbyCellStyleNotM(row.getCellStyleAt(i));
            }
        }
    }           

    /**             
     * <p>[概 要] セルの背景色設定処理を行います。</p>
     * <p>[詳 細] 背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 追加</p>
     * @param cellStyleAt セル
     */             
    private static void setCellColorbyCellStyle(BaseCellStyle cellStyleAt) {            
        cellStyleAt.setBackground(ScreenColorConstants.BACK_MAIN_TRBL_LINE);      
    }

    /**             
     * <p>[概 要] セルの背景色設定処理を行います。</p>
     * <p>[詳 細] 背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 追加</p>
     * @param cellStyleAt セル
     */             
    private static void setCellColorbyCellStyleNotM(BaseCellStyle cellStyleAt) {            
        cellStyleAt.setBackground(BaseColorConstants.BACK_TABLE_CELL);      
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
    //v3_1-20 変更開始
    ///**
    // * <p>[概 要] 診断表示、マスク情報(停電)、マスク情報(多発)、マスク情報(遠試)のセルの色設定処理を行います。</p>
    // * <p>[詳 細] 画面表示無しの場合に背景色をグレーアウトに設定します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] v2_2-14 追加</p>
    // * @param row 画面の行
    // * @param scrDispFlg 画面表示フラグ
    // */
    //static void setCellColorGrayOutbyRow(BaseTableRow row, boolean scrDispFlg) {

    //    // 画面表示フラグが無しの場合
    //    if (scrDispFlg) {

    //        for(int i = CELL_CHECK; i <= CELL_MASK_REMOTE ; i++){
    //            if (i != CELL_MASK_ALARM) {
    //                // セル背景色をグレーアウトに設定
    //                row.getCellStyleAt(i).setBackground(ScreenColorConstants.BACK_GRAY_OUT);
    //            }
    //        }
    //    }
    //}
    /**
     * <p>[概 要] 診断表示、入局表示、試験（ＲＥ）、試験（装置）、マスク情報(停電)、マスク情報(多発)、
     *            マスク情報(遠試)のセルの色設定処理を行います。</p>
     * <p>[詳 細] 画面表示無しの場合に背景色をグレーアウトに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行
     * @param scrDispFlg 画面表示フラグ
     * @param colFlg 設定欄フラグ
     */
    public static void setCellColorGrayOutbyRow(BaseTableRow row, boolean scrDispFlg,int colFlg) {
         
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
     * <p>[履 歴] v3_1-20 追加</p>
     * @param row テーブルの行です
     */
    private void setBackColorGrayOut(BaseTableRow row) {

        //診断欄セル灰色設定処理呼び出し
        TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(row,
                genComAlarmKindInfo.isShindanFlg(), CELL_CHECK);
        //入局欄セル灰色設定処理呼び出し
        TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(row,
                genComAlarmKindInfo.isReTestingFlg(), CELL_ONSTAT);
        //RE欄セル灰色設定処理呼び出し
        TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(row,
                genComAlarmKindInfo.isReTestingFlg(), CELL_RE_TEST);
        //装置欄セル灰色設定処理呼び出し
        TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(row,
                genComAlarmKindInfo.isSikenFlg(), CELL_SOTI_TEST);
        //停電欄セル灰色設定処理呼び出し
        TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(row,
                genComAlarmKindInfo.isPowerFailureMskFlg(), CELL_MASK_POWERFAIL);
        //多発欄セル灰色設定処理呼び出し
        TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(row,
                genComAlarmKindInfo.isManyMskFlg(), CELL_MASK_MANY);
        //遠試欄セル灰色設定処理呼び出し
        TrblGenSttnListFilterRowGroup.setCellColorGrayOutbyRow(row,
                genComAlarmKindInfo.isEnsikenMskFlg(), CELL_MASK_REMOTE);
        //v3_1-20 変更終了
    }
    //v3_1-20 変更終了
    /**
     * <p>[概 要] カラムヘッダーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 故障発生状況一覧（フィルタ）機能の画面
     * @return 生成されたカラムヘッダー
     */
    static IBaseTableRowGroup createColumnHeader(final TrblGenSttnListFilterCL newFrame) {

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

                // 2行5列目の場合("▲")
                //if (rowloop == 1 && colloop == CELL_CHANGESHOW_BTN) {
                    // IV-V1-2-1 変更終了
                    // IV-V1-2-1 削除開始
                    // 全詳細行非表示ボタンを生成
                    //BaseButton buttonAllHidden = new BaseButton(ChngShowBtnConstants.TEXT_HIDDEN);
                    //buttonAllHidden.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT,
                    //        ChngShowBtnConstants.HEAD_BTN_WIDTH);
                    // 透過プロパティを設定
                    //buttonAllHidden.setContentAreaFilled(false);
                    // 空のボーダを設定
                    //buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
                    // 全詳細行非表示ボタンのアクションを登録
                    //buttonAllHidden.addActionListener(new ActionListener() {
                    //    public void actionPerformed(ActionEvent e) {
                            // 全詳細行非表示実行処理
                    //        newFrame.buttonAllHiddenChangedActionPerformed(e, true);
                    //    }
                    //});
                    // 行オブジェクトに全詳細行非表示ボタンを設定
                    //colRow.setValueAt(buttonAllHidden, colloop);
                    // IV-V1-2-1 削除終了
                    // IV-V1-2-1 変更終了
                    // IV-V1-2-1 削除開始
                    // 全詳細行表示ボタンを生成
                    //BaseButton buttonAllShow = new BaseButton(ChngShowBtnConstants.TEXT_SHOW);
                    //buttonAllShow.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT,
                    //        ChngShowBtnConstants.HEAD_BTN_WIDTH);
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
                //}

                // ボーダーサイドを生成
                //int cellBorderSide = 0;
                // 4列目の場合("警報種別・発生日時", "警報内容", "対応分類")
                //if (colloop == CELL_ALARM) {

                    // 4列目のセルの左側にボーダーを設定
                //    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
                // 5列目の場合("", "▲", "▼")
                //} else if (colloop == CELL_CHANGESHOW_BTN) {

                    // 5列目のセルの右側にボーダーを設定
                //    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
                // 上記以外の場合
                //} else {

                    // 左及び右側にボーダーを設定
                //    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                //}

                // 1行目の場合
                //if (rowloop == 0) {

                    // 5列目の場合("", "▲", "▼")
                //    if (colloop == CELL_CHANGESHOW_BTN) {

                        // 上側にボーダーを設定
                //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                    // 上記以外の場合
                //    } else {

                        // 上及び下側にボーダーを設定
                //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
                //        | JCTableEnum.BORDERSIDE_BOTTOM;
                //    }
                // 2行6列目以降の場合
                //} else if (colloop >= CELL_CHECK && rowloop == 1) {
                //    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM;
                // 3行目又は2行6列目以降の場合
                //} else if (rowloop == 2 || colloop >= CELL_CHECK && rowloop == 1) {

                    // 下側にボーダーを設定
                //    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                //}

                // セルスタイルにセルボーダーサイドを設定
                //cellStyle.setCellBorderSides(cellBorderSide);
                // IV-V1-2-1 削除終了
                
                // IV-V1-2-1 追加開始
                // 1列目：エリア、県域、サービスセンタ
                if(colloop == CELL_AREA){
                  
                    if(rowloop == 0) {
              
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);
                  
                    } else if(rowloop == 1 ){

                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
                        
                    } else if (rowloop == 2) {

                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                    }

                // 2列目：ビル、フロア、RE状態
                }else if(colloop == CELL_BILL){
                      
                    if(rowloop == 0){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, false);

                    }else if(rowloop == 1){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);

                    }else if(rowloop == 2){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, false);
                      
                    }

                // 3列目：ビル、フロア、RE状態特異情報項目
                } else if (colloop == CELL_BILL_TOKUI) {

                    if(rowloop == 0){
                       
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, true);

                    }else if(rowloop == 1){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);

                    }else if(rowloop == 2){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, true);
                      
                    }

                // 4列目：設備・号器、資産管理会社、設備状態
                }else if(colloop == CELL_EQUIP) {
                        
                    if(rowloop == 0){
                          
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, false);

                    }else if(rowloop == 1){
                         
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);

                    }else if(rowloop == 2){
                         
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, false);
                         
                    }

                // 5列目：設備・号器、資産管理会社、設備状態特異情報項目
                }else if(colloop == CELL_EQUIP_TOKUI) {
                        
                    if(rowloop == 0){
                          
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, true);

                    }else if(rowloop == 1){
                         
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);

                    }else if(rowloop == 2){
                         
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, true);
                         
                    }

                // 6列目：警報種別・発生日時、警報内容、対応分類
                }else if(colloop == CELL_ALARM) {
                      
                    if(rowloop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, false);

                    }else if(rowloop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);
                        
                    }else if(rowloop == 2){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, false);
                        
                    }

                // 7列目：警報種別・発生日時、警報内容、対応分類特異情報項目
                }else if(colloop == CELL_ALARM_TOKUI) {
                          
                    if(rowloop == 0){
                            
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, false);

                    }else if(rowloop == 1){
                           
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, false);

                    }else if(rowloop == 2){
                           
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, false);
                           
                    }

                // 8列目：▲▼ボタン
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

                 // 9列目：診断
                }else if(colloop == CELL_CHECK){
                  
                    if(rowloop == 0){
                  
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 1){
                  
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);

                    }else if(rowloop == 2){
                  
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                  
                    }

                    // 10列目：入局
                }else if(colloop == CELL_ONSTAT){
                     
                    if(rowloop == 0){
                     
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 1){
                     
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);

                    }else if(rowloop == 2){
                     
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                     
                    }

                // 11列目：試験情報 RE
                }else if(colloop == CELL_RE_TEST){
                      
                    if(rowloop == 0){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, false);

                    }else if(rowloop == 1){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 2){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                      
                    }

                // 12列目：試験情報 装置
                }else if(colloop == CELL_SOTI_TEST){
                          
                    if(rowloop == 0){
                          
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, true, true);

                    }else if(rowloop == 1){
                          
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 2){
                          
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                          
                    }

                // 13列目：マスク情報 警報
                }else if(colloop == CELL_MASK_ALARM){
                              
                    if(rowloop == 0){
                              
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, false);

                    }else if(rowloop == 1){
                              
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 2){
                              
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                              
                    }

                // 14列目：マスク情報 停電
                }else if(colloop == CELL_MASK_POWERFAIL){
                  
                    if(rowloop == 0){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, true, false);

                   }else if(rowloop == 1){
                      
                       cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                   }else if(rowloop == 2){
                      
                       cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                      
                  }

                // 15例目：マスク情報 多発
                }else if(colloop == CELL_MASK_MANY){
                  
                    if(rowloop == 0){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, true, false);

                    }else if(rowloop == 1){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 2){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                      
                    }

                // 16例目：マスク情報 遠試
                }else if(colloop == CELL_MASK_REMOTE){
                  
                    if(rowloop == 0){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, true, true);

                    }else if(rowloop == 1){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);

                    }else if(rowloop == 2){
                      
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                      
                    }
                }
                // IV-V1-2-1 追加終了
                // IV-V1-2-1 変更開始
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                //cellStyle.setVerticalAlignment(JLabel.CENTER);
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                // IV-V1-2-1 変更終了
                // IV-V1-2-1 削除行
                // セルスタイルにセルボーダーを設定
                //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_ETCHED_OUT));
                // 行オブジェクトにセルボーダーを設定
                colRow.setCellStyleAt(cellStyle, colloop);
                // IV-V1-2-1 追加開始
                cellStyle.setBorder(cellBorder);  // 枠線を設定
                cellStyle.setBackground(new Color(205, 205, 205)); // 背景色を設定
                // IV-V1-2-1 追加終了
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

        // IV-V1-2-1 追加開始
        // ビュー上の正しい挿入位置を計算する
        int viewInsertPos = 0;
        List snapshot = viewTable.getSnapShotGroupRowList();
        int snapSize = snapshot.size();
        for (int j = 0; j < snapSize; j++) {
            IBaseTableRowGroup g = (IBaseTableRowGroup) snapshot.get(j);
            if (g == this) {
                break;
            }
            if (!((AbstractGenSttnListRowGroup) g).getRowGroupFilterFlg()) {
                int gRowCount = g.getGroupRowCount();
                for (int k = 0; k < gRowCount; k++) {
                    if (!g.getTableRow(k).isHidden()) {
                        viewInsertPos++;
                    }
                }
            }
        }

        // 親行（DISP_ROW_BOUND行分）を表示に戻す
        for (int i = 0; i < DISP_ROW_BOUND; i++) {
            IBaseTableRow tableRow = this.getTableRow(i);

            if (tableRow.isHidden()) {
                tableRow.setHidden(false);
                viewTable.setRowFilter(viewInsertPos + i, tableRow.isHidden(), this, tableRow);
            }
        }

        // 詳細行がボタン「▲」状態（展開状態だった）なら詳細行も復元する
        IBaseTableRow firstRow = this.getTableRow(0);
        Object val = firstRow.getValueAt(TrblGenSttnListFilterRowGroup.CELL_CHANGESHOW_BTN);
        if (val instanceof BaseButton && "▲".equals(((BaseButton) val).getText())) {
            int rowCount = this.getGroupRowCount();
            ((BaseButton) val).setText("▼");
            rowOpenAction(rowCount, false, viewTable);
        }
        // IV-V1-2-1 追加終了
        // IV-V1-2-1 削除開始
        // 故障管理ID:0000520 削除開始
        //// 行数取得
        //int rowCnt = this.getGroupRowCount();
        // 故障管理ID:0000520 削除終了
        // データヴュー取得
        //BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
        //int viewRowIndex = view.getViewRowIndex(this);
        //if (0 <= viewRowIndex) {

            // テーブルの行の表示、非表示の境界となる行数分処理繰返し
            //for (int i = 0; i < DISP_ROW_BOUND; i++) {

            //    int index = viewRowIndex + i;
                // 行グループから行取得
            //    IBaseTableRow tableRow = this.getTableRow(i);
                // 行に表示設定
            //    tableRow.setHidden(false);
            //    viewTable.setRowHidden(index, tableRow.isHidden());
            //}

            // 故障管理ID:0000520 削除開始
            //if (this.getGenMeasValInfoFlg()) {
            //    // 発生計測値情報表示フラグが「ON」の場合明細行数分処理繰返し
            //    for (int i = DISP_ROW_BOUND; i < rowCnt; i++) {
            //        int index = viewRowIndex + i;
            //        // 行グループから行取得
            //        IBaseTableRow tableRow = this.getTableRow(i);
            //        // 行に表示設定
            //        //v3_1-20 変更行
            //        //tableRow.setHidden(false);
            //        viewTable.setRowHidden(index, tableRow.isHidden());
            //    }
            //}
            // 故障管理ID:0000520 削除終了
        //}
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 行グループをフィルタ解除します。（ダブルバッファリング用）</p>
     * <p>[詳 細] 行グループを表示設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/04/21 故障管理ID:0000520 追加</p>
     */
    public void bufferTablechangeFilterOff() {

        // 行グループフィルタ状態を「フィルタ解除状態:false」
        this.setRowGroupFilterFlg(false);

            // テーブルの行の表示、非表示の境界となる行数分処理繰返し
            for (int i = 0; i < DISP_ROW_BOUND; i++) {

                // 行グループから行取得
                IBaseTableRow tableRow = this.getTableRow(i);
                // 行に表示設定
                tableRow.setHidden(false);
            }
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
        // 展開中の詳細行がある場合、rowCloseActionで正しく閉じる
        int rowCount = this.getGroupRowCount();
        boolean wasExpanded = false;
        if (TrblGenSttnListFilterRowGroup.DISP_ROW_BOUND < rowCount
            && !this.getTableRow(TrblGenSttnListFilterRowGroup.DISP_ROW_BOUND).isHidden()) {
            wasExpanded = true;
            rowCloseAction(rowCount, true, viewTable);
        }

        // 親行を非表示にする（逆順で削除してインデックスずれを防ぐ）
        for (int i = DISP_ROW_BOUND - 1; i >= 0; i--) {

            IBaseTableRow tableRow = this.getTableRow(i);

            if (!tableRow.isHidden()) {
                int index = viewTable.getRowIndexView(this) + i;
                tableRow.setHidden(true);
                viewTable.setRowFilter(index, tableRow.isHidden(), this, tableRow);
            }
        }

        // 展開状態だった場合、ボタンテキストを「▲」に戻して展開状態を記憶する
        if (wasExpanded) {
            IBaseTableRow firstRow = this.getTableRow(0);
            Object val = firstRow.getValueAt(TrblGenSttnListFilterRowGroup.CELL_CHANGESHOW_BTN);
            if (val instanceof BaseButton) {
                ((BaseButton) val).setText("▲");
            }
        }
        // IV-V1-2-1 追加終了
        // IV-V1-2-1 削除開始
        // 行数取得
        //int rowCnt = this.getGroupRowCount();
        //// データヴュー取得
        //BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
        //int viewRowIndex = view.getViewRowIndex(this);
        //if (0 <= viewRowIndex) {

        //    for (int i = 0; i < rowCnt; i++) {

        //        int index = viewRowIndex + i;
        //        IBaseTableRow tableRow = this.getTableRow(i);
        //        tableRow.setHidden(true);
        //        viewTable.setRowHidden(index, tableRow.isHidden());
        //    }
        //}
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 行グループをフィルタ設定します。（ダブルバッファリング用）</p>
     * <p>[詳 細] 行グループを非表示設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/04/21 故障管理ID:0000520 追加</p>
     */
    public void bufferTablechangeFilterOn() {

        // 行グループフィルタ状態を「フィルタ状態:true」
        this.setRowGroupFilterFlg(true);

        // 行グループの行数取得
        int rowCnt = this.getGroupRowCount();

            for (int i = 0; i < rowCnt; i++) {

                IBaseTableRow tableRow = this.getTableRow(i);
                tableRow.setHidden(true);
            }
    }

    /**
     * <p>[概 要] 行グループ内の1行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 武藤 達彦
     */
    final class FirstTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: TrblGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            // セルスタイル変数定義
            BaseCellStyle cellStyle;

            // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_AREA);

            // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // 特定作業中の場合
            if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {

                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
                // セル文字サイズ
                cellStyle.setFont(FontFactory.getDefaultBoldFont());
            }
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL);

            // IV-V1-2-3 追加開始
            // 3列目(ビル/フロア)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL_TOKUI);
            // IV-V1-2-3 追加終了

            // 4列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP);

            // IV-V1-2-3 追加開始
            // 5列目(設備・号器/資産管理会社)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            // IV-V1-2-3 追加終了

            // 6列目(警報種別・発生日時/警報内容/対応分類)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM);

            // IV-V1-2-3 追加開始
            // 7列目(警報種別・発生日時/警報内容)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, false));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // IV-V1-2-3 追加終了

            // 8列目(▲/▼ボタン)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            // IV-V1-2-1 変更終了
            // セル色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // IV-V1-2-1 追加行
            cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            // 9列目(診断)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // v2_2-14 削除開始
            // セル灰色設定処理呼び出し
            //TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //        genComAlarmKindInfo.isPowerFailureMskFlg());
            // v2_2-14 削除終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_CHECK);

            //v3_1-20 追加開始
            // 10列目(入局)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ONSTAT);

            //11列目(試験(RE))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_RE_TEST);

            //12列目(試験(装置))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_SOTI_TEST);
            //v3_1-20 追加終了

            // 13列目(マスク設定(警報))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_ALARM);

            // 14列目(マスク設定(停電))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // v2_2-14 削除開始
            // セル灰色設定処理呼び出し
            //TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //        genComAlarmKindInfo.isPowerFailureMskFlg());
            // v2_2-14 削除終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);

            //15列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // v2_2-14 削除開始
            // セル灰色設定処理呼び出し
            //TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //        genComAlarmKindInfo.isPowerFailureMskFlg());
            // v2_2-14 削除終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_MANY);

            // 16列目(マスク設定(遠試))セルスタイルの設定
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // v2_2-14 削除開始
            // セル灰色設定処理呼び出し
            //TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
            //        genComAlarmKindInfo.isPowerFailureMskFlg());
            // v2_2-14 削除終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_REMOTE);

        }
        //v3_1-20 削除開始
        /**
         * <p>[概 要] エリアを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newArea エリア
         */
        //void setArea(String newArea) {

        //    this.setValueAt(newArea, CELL_AREA);
        //}
        //v3_1-20 削除終了
        //v3_1-20 追加開始
        /**
         * <p>[概 要] 県域を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeniki 県域
         */
        void setKeniki(String newKeniki) {

            this.setValueAt(newKeniki, CELL_AREA);
        }
        //v3_1-20 追加終了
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
         * <p>[概 要] 表示変更ボタン(▲/▼ボタン)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setChangeShowBtn() {

            //buttonChangeShow = new BaseButton(ChngShowBtnConstants.TEXT_HIDDEN);
            buttonChangeShow = new BaseButton(ChngShowBtnConstants.TEXT_SHOW);
            buttonChangeShow.setSize(ChngShowBtnConstants.ROW_BTN_HEIGHT,
                    ChngShowBtnConstants.ROW_BTN_WIDTH);
            // 透過プロパティを設定
            buttonChangeShow.setContentAreaFilled(false);
            // 空のボーダを設定
            buttonChangeShow.setBorder(BorderFactory.createEmptyBorder());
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

            this.setValueAt(buttonChangeShow, CELL_CHANGESHOW_BTN);
        }

        /**
         * <p>[概 要] 診断を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newCheck 診断
         */
        void setCheck(String newCheck) {

            this.setValueAt(newCheck, CELL_CHECK);
        }
        //v3_1-20 追加開始
        /**
         * <p>[概 要] 入局を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newOnStat 入局
         */
        void setOnStat(String newOnStat) {

            this.setValueAt(newOnStat, CELL_ONSTAT);
        }

        /**
         * <p>[概 要] 試験（ＲＥ）を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newRe 試験（ＲＥ
         */
        void setRe(String newRe) {

            this.setValueAt(newRe, CELL_RE_TEST);
        }
        /**
         * <p>[概 要] 試験（装置）を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSoti 試験（装置）
         */
        void setSoti(String newSoti) {

            this.setValueAt(newSoti, CELL_SOTI_TEST);
        }
        //v3_1-20 追加終了

        /**
         * <p>[概 要] マスク設定(警報)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskAlarm マスク設定(警報)
         */
        void setMaskAlarm(String newMaskAlarm) {

            this.setValueAt(newMaskAlarm, CELL_MASK_ALARM);
        }

        /**
         * <p>[概 要] マスク設定(停電)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskPowerFail マスク設定(停電)
         */
        void setMaskPowerFail(String newMaskPowerFail) {

            this.setValueAt(newMaskPowerFail, CELL_MASK_POWERFAIL);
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
         * <p>[概 要] マスク設定(遠試)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMaskRemote マスク設定(遠試)
         */
        void setMaskRemote(String newMaskRemote) {

            this.setValueAt(newMaskRemote, CELL_MASK_REMOTE);
        }
        //v3_1-20 削除開始
        /**
         * <p>[概 要] エリアセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        //void setAreaErase() {

        //    this.setValueAt("", CELL_AREA);
        //}
        //v3_1-20 削除終了
        //v3_1-20 追加開始
        /**
         * <p>[概 要] 県域セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setKenikiErase() {

            this.setValueAt("", CELL_AREA);
        }
        //v3_1-20 追加終了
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
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 武藤 達彦
     */
    final class SecondTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: TrblGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            // セルスタイル変数定義
            BaseCellStyle cellStyle;

            // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_AREA);

            // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL);

            // IV-V1-2-3 追加開始
            // 3列目(ビル/フロア)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL_TOKUI);
            // IV-V1-2-3 追加終了

            // 4列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP);

            // IV-V1-2-3 追加開始
            // 5列目(設備・号器/資産管理会社)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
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
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM);

            // IV-V1-2-3 追加開始
            // 7列目(警報種別・発生日時/警報内容)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, false));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // IV-V1-2-3 追加終了

            // 8列目(▲/▼ボタン)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セル色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            // 9列目(診断)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isShindanFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_CHECK);

            //v3_1-20 追加開始
            //10列目(入局)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ONSTAT);

            //11列目(試験（ＲＥ）)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_RE_TEST);

            //12列目(試験（装置）)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_SOTI_TEST);
            //v3_1-20 追加終了

            // 13列目(マスク設定(警報))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_ALARM);

            // 14列目(マスク設定(停電))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isPowerFailureMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);

            // 15列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isManyMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_MANY);

            // 16列目(マスク設定(遠試))セルスタイルの設定
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isEnsikenMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
        }
        //v3_1-20 削除開始
        /**
         * <p>[概 要] 県域を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeniki 県域
         */
        //void setKeniki(String newKeniki) {

        //    this.setValueAt(newKeniki, CELL_AREA);
        //}
        //v3_1-20 削除終了
        //v3_1-20 追加開始
        /**
         * <p>[概 要] サービスセンタを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSc サービスセンタ
         */
        void setSc(String newSc) {

            this.setValueAt(newSc, CELL_AREA);
        }
        //v3_1-20 追加終了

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
        //v3_1-20 削除開始
        /**
         * <p>[概 要] 県域セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        //void setKenikiErase() {

        //    this.setValueAt("", CELL_AREA);
        //}
        //v3_1-20 削除終了
        //v3_1-20 追加開始
        /**
         * <p>[概 要] サービスセンタセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setScErase() {

            this.setValueAt("", CELL_AREA);
        }
        //v3_1-20 追加終了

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

        //v3_1-20 追加開始
        /**
         * <p>[概 要] 各セルに下線を引きます。</p>
         * <p>[詳 細] この行が最終行の場合に呼び出され、各セルのボーダサイドに下線を追加します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setLastLineUnder() {
            // 行が保持する列数取得
            int maxColum = this.getColumnSize();
            // IV-V1-2-1 削除行
            // 全てのセルに対し下線設定処理を行う
            //BaseCellStyle cellStyle = null;
            for (int i = 0; i < maxColum; i++) {
                // IV-V1-2-1 削除開始
                // セルスタイル取得
                //cellStyle = this.getCellStyleAt(i);
                // 既存のボーダサイドにさらに下線ボーダサイドを設定する
                //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
                //        | JCTableEnum.BORDERSIDE_BOTTOM);
                // IV-V1-2-1 削除終了
                // IV-V1-2-1 追加行
                this.getTableCellItemAt(i).getCellStyle().getBorder().setBottomDrawFlag(true);
            }
        }
        //v3_1-20 追加終了

    }

    /**
     * <p>[概 要] 行グループ内の3行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 武藤 達彦
     */
    final class ThirdTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: TrblGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            // セルスタイル変数定義
            BaseCellStyle cellStyle;

            // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_AREA);

            // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            //v2_2-14 変更開始
            // セル文字色設定
            // Ｍ系異常と試験中複数表示されでいるの場合は、
            // 全部赤色を表示する、試験中一つを表示するの場合は、
            // 青緑色を表示します。
            //cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            //CW22-7004SI 変更開始
            if (!"".equals(alarmInfo.getTableNewestResikenFlg())){
                cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            }
            if (!"".equals(alarmInfo.getTableNewestMTroublecFlg())) {
                cellStyle.setForeground(ScreenColorConstants.CHAR_MAIN_TRBL);
            }
            // CW22-7004SI 変更終了
            // v2_2-14 変更終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL);

            // IV-V1-2-3 追加開始
            // 3列目(ビル/フロア)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL_TOKUI);
            // IV-V1-2-3 追加終了

            // 4列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP);

            // IV-V1-2-3 追加開始
            // 5列目(設備・号器/資産管理会社)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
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
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM);

            // IV-V1-2-3 追加開始
            // 7列目(警報種別・発生日時/警報内容)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, false));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // IV-V1-2-3 追加終了

            // 8列目(▲/▼ボタン)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セル色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            // 9列目(診断)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 変更終了
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isShindanFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_CHECK);

            //v3_1-20 追加開始
            //10列目(入局)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ONSTAT);

            //11列目(試験（ＲＥ）)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_RE_TEST);

            //12列目(試験（装置）)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_SOTI_TEST);
            //v3_1-20 追加終了

            // 13列目(マスク設定(警報))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_ALARM);

            // 14列目(マスク設定(停電))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isPowerFailureMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);

            // 15列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isManyMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_MANY);

            // 16列目(マスク設定(遠試))セルスタイルの設定
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isEnsikenMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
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
         * <p>[概 要] RE状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newReState RE状態
         */
        void setReState(String newReState) {

            this.setValueAt(newReState, CELL_BILL);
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
         * <p>[概 要] 対応分類を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTaioubunruiNm 対応分類
         */
        void setTaioubunruiNm(String newTaioubunruiNm) {

            this.setValueAt(newTaioubunruiNm, CELL_ALARM);
        }
        //v3_1-20 削除開始
        /**
         * <p>[概 要] サービスセンタセルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        //void setScErase() {

        //    this.setValueAt("", CELL_AREA);
        //}
        //v3_1-20 削除終了
        /**
         * <p>[概 要] RE状態セルを消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setReStateErase() {

            this.setValueAt("", CELL_BILL);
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

    /**
     * <p>[概 要] 行グループ内の4行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 武藤 達彦
     */
    final class FourthTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: TrblGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            // セルスタイル変数定義
            BaseCellStyle cellStyle;

            // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_AREA);

            // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL);

            // IV-V1-2-3 追加開始
            // 3列目(ビル/フロア)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL_TOKUI);
            // IV-V1-2-3 追加終了

            // 4列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_SUPPORT);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP);

            // IV-V1-2-3 追加開始
            // 5列目(設備・号器/資産管理会社)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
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
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM);

            // IV-V1-2-3 追加開始
            // 7列目(警報種別・発生日時/警報内容)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, false));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // セル色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // IV-V1-2-3 追加終了

            // 8列目(▲/▼ボタン)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セル色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColor(cellStyle, newKeihousbtCd);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            // 9列目(診断)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isShindanFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_CHECK);

            //v3_1-20 追加開始
            //10列目(入局)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ONSTAT);

            //11列目(試験（ＲＥ）)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_RE_TEST);

            //12列目(試験（装置）)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_SOTI_TEST);
            //v3_1-20 追加終了

            // 13列目(マスク設定(警報))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_ALARM);

            // 14列目(マスク設定(停電))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isPowerFailureMskFlg());
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);

            // 15列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isManyMskFlg());
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_MANY);

            // 16列目(マスク設定(遠試))セルスタイルの設定
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isEnsikenMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
        }

        /**
         * <p>[概 要] 設備状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipState 設備状態
         */
        void setEquipState(String newEquipState) {

            this.setValueAt(newEquipState, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 設備状態を消去します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setEquipStateErase() {

            this.setValueAt("", CELL_EQUIP);
        }

        /**
         * <p>[概 要] 各セルに下線を引きます。</p>
         * <p>[詳 細] この行が最終行の場合に呼び出され、各セルのボーダサイドに下線を追加します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setLastLineUnder() {
            // 行が保持する列数取得
            int maxColum = this.getColumnSize();
            // IV-V1-2-1 削除行
            // 全てのセルに対し下線設定処理を行う
            //BaseCellStyle cellStyle = null;
            for (int i = 0; i < maxColum; i++) {
                // IV-V1-2-1 削除開始
                // セルスタイル取得
                //cellStyle = this.getCellStyleAt(i);
                // 既存のボーダサイドにさらに下線ボーダサイドを設定する
                //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
                //        | JCTableEnum.BORDERSIDE_BOTTOM);
                // IV-V1-2-1 削除終了
                // IV-V1-2-1 追加行
                this.getTableCellItemAt(i).getCellStyle().getBorder().setBottomDrawFlag(true);
            }
        }
    }

    /**
     * <p>[概 要] 行グループ内の5行目以降の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 武藤 達彦
     */
    final class FifthTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: TrblGenSttnListFilterRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            // セルスタイル変数定義
            BaseCellStyle cellStyle;

            // 1列目(エリア/県域/サービスセンタ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // IV-V1-2-1 変更終了

            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_AREA);

            // 2列目(ビル/フロア/RE状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL);

            // IV-V1-2-3 追加開始
            // 3列目(ビル/フロア)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_BILL_TOKUI);
            // IV-V1-2-3 追加終了

            // 4列目(設備・号器/資産管理会社/設備状態)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_EQUIP);

            // IV-V1-2-3 追加開始
            // 5列目(設備・号器/資産管理会社)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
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
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM);

            // IV-V1-2-3 追加開始
            // 7列目(警報種別・発生日時/警報内容)特異情報セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 上、左、右にボーダ設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, false));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // IV-V1-2-3 追加終了

            // 8列目(▲/▼ボタン)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            // 9列目(診断)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isShindanFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_CHECK);
            
            //v3_1-20 追加開始
            //10列目(入局)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_ONSTAT);

            //11列目(試験（ＲＥ）)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_RE_TEST);

            //12列目(試験（装置）)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            //左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_SOTI_TEST);
            //v3_1-20 追加終了

            // 13列目(マスク設定(警報))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_ALARM);

            //14列目(マスク設定(停電))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isPowerFailureMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_POWERFAIL);

            // 15列目(マスク設定(多発))セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isManyMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_MANY);

            // 16列目(マスク設定(遠試))セルスタイルの設定
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 左、右にボーダ設定
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // セル灰色設定処理呼び出し
            TrblGenSttnListFilterRowGroup.setCellColorGrayOut(cellStyle,
                    genComAlarmKindInfo.isEnsikenMskFlg());
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, CELL_MASK_REMOTE);
        }

        /**
         * <p>[概 要] 計測値情報を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMeasValueInfo 計測値情報
         */
        void setMeasValueInfo(String newMeasValueInfo) {

            this.setValueAt(newMeasValueInfo, CELL_ALARM);
        }

        /**
         * <p>[概 要] 各セルに下線を引きます。</p>
         * <p>[詳 細] この行が最終行の場合に呼び出され、各セルのボーダサイドに下線を追加します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setLastLineUnder() {
            // 行が保持する列数取得
            int maxColum = this.getColumnSize();
            // IV-V1-2-1 削除行
            // 全てのセルに対し下線設定処理を行う
            //BaseCellStyle cellStyle = null;
            for (int i = 0; i < maxColum; i++) {
            	// IV-V1-2-1 変更開始
                // セルスタイル取得
                //cellStyle = this.getCellStyleAt(i);
                // 既存のボーダサイドにさらに下線ボーダサイドを設定する
                //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
                //        | JCTableEnum.BORDERSIDE_BOTTOM);
                this.getTableCellItemAt(i).getCellStyle().getBorder().setBottomDrawFlag(true);
            	// IV-V1-2-1 変更終了
            }
        }
    }
}

/*
 * $Log: TrblGenSttnListFilterRowGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
