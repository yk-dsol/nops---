package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter;

import javax.swing.JLabel;
//IV-V1-2-3 追加行
import javax.swing.ImageIcon;
// IV-V1-2-1 追加開始
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
// IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
//TODO IV-V1-2-1 変更開始（後でパッケージ名変更予定）
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
//import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
//TODO IV-V1-2-1 変更終了（後でパッケージ名変更予定）
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
//IV-V1-2-3 追加行
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
//TODO IV-V1-2-1 変更開始（後でパッケージ名変更予定）
//import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractMonitoringRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.AbstractMonitoringRowGroup;
//TODO IV-V1-2-1 変更終了（後でパッケージ名変更予定）
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
//IV-V1-2-3 追加開始
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import java.awt.Color;
//IV-V1-2-3 追加終了

//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] ビル状況一覧フィルタ機能で使用する行グループです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/04 CWK2-0233 SI4 対応。
 *            2006/05/22 CWK2-0021 PT2 対応。
 *            2006/12/20 v2_2-15 変更。</p>
 *            2007/09/20 v3_1-99 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 服部 真一
 * @author 2006/05/04 原口 雅則 CWK2-0233 SI4 バグ修正
 * @author 2006/05/22 原口 雅則 CWK2-0021 PT2 バグ修正
 * @author 2006/12/20 鄭林琳 v2_2-15 変更
 * @author 2007/09/20 方頴慧 v3_1-99 変更
 */
final class BilSttnListFilterRowGroup extends AbstractMonitoringRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * この行グループのフィルタ状態フラグ。
     * 初期値はfalse(表示状態)です。
     * true : フィルタ状態、false : フィルタ解除状態
     */
    private boolean rowGroupFilterFlg = false;

    /**
     * テーブルの行の表示、非表示の境界となる行数を表します。
     */
    public static final int DISP_ROW_BOUND = 2;

    /**
     * テーブルの行の1行目を表します。
     */
    public static final int FIRST_TABLE_ROW = 0;

    /**
     * テーブルの行の2行目を表します。
     */
    public static final int SECOND_TABLE_ROW = 1;

    /**
     * エリアCD項目の列番(0)です。
     */
    public static final int AREACD_COL = 0;

    /**
     * エリア名項目の列番(1)です。
     */
    public static final int AREAMN_COL = 1;

    /**
     * 県域CD・サービスセンタCD項目の列番(2)です。
     */
    public static final int PREBRANCHCD_COL = 2;


    // IV-V1-2-1 変更開始
    ///**
    // * 県域名項目の列番(3)です。
    // */
    //public static final int PREBRANCHNM_COL = 3;
    /**
     * 県域名項目の列番(0)です。
     */
    public static final int PREBRANCHNM_COL = 0;

    // IV-V1-2-1 削除開始
    ///**
    // * ビルID・資産管理会社CD項目の列番(4)です。
    // */
    //public static final int BLIID_COL = 4;
    // IV-V1-2-1 削除終了

    ///**
    // * ビル名称・資産管理会社名称項目の列番(5)です。
    // */
    //public static final int BLINM_COL = 5;
    /**
     * ビル名称・資産管理会社名称項目の列番(1)です。
     */
    public static final int BLINM_COL = 1;
    
    // IV-V1-2-1 追加開始
    /**
     * ビル名称・資産管理会社名称特異情報項目の列番(2)です。
     */
    public static final int BLINM_COL_TOKUI = 2;
    // IV-V1-2-1 追加終了

    /**
     * ビル読み仮名項目の列番(6)です。
     */
    public static final int BLINMKANA_COL = 6;

    ///**
    // * 入局項目の列番(7)です。
    // */
    //public static final int ENTER_COL = 7;
    /**
     * 入局項目の列番(3)です。
     */
    public static final int ENTER_COL = 3;

    ///**
    // * 警報マスク項目の列番(8)です。
    // */
    //public static final int ALARMMSK_COL = 8;
    /**
     * 警報マスク項目の列番(4)です。
     */
    public static final int ALARMMSK_COL = 4;

    ///**
    // * 故障 M,B項目の列番(9)です。
    // */
    //public static final int TRBLMB_COL = 9;
    /**
     * 故障 M,B項目の列番(5)です。
     */
    public static final int TRBLMB_COL = 5;

    ///**
    // * SMJ項目の列番(10)です。
    // */
    //public static final int SMJ_COL = 10;
    /**
     * SMJ項目の列番(6)です。
     */
    public static final int SMJ_COL = 6;

    ///**
    // * MJ項目の列番(11)です。
    // */
    //public static final int MJ_COL = 11;
    /**
     * MJ項目の列番(7)です。
     */
    public static final int MJ_COL = 7;

    ///**
    // * MN項目の列番(12)です。
    // */
    //public static final int MN_COL = 12;
    /**
     * MN項目の列番(8)です。
     */
    public static final int MN_COL = 8;

    ///**
    // * 通信異常項目の列番(13)です。
    // */
    //public static final int COMMTBMN_COL = 13;
    /**
     * 通信異常項目の列番(9)です。
     */
    public static final int COMMTBMN_COL = 9;

    ///**
    // * 停電項目の列番(14)です。
    // */
    //public static final int POWER_COL = 14;
    /**
     * 停電項目の列番(10)です。
     */
    public static final int POWER_COL = 10;

    ///**
    // * M系発生日時・経過時間項目の列番(15)です。
    // */
    //public static final int MAINGENTIM_COL = 15;
    /**
     * M系発生日時・経過時間項目の列番(11)です。
     */
    public static final int MAINGENTIM_COL = 11;

    ///**
    // * ENG状態・台数項目の列番(16)です。
    // */
    //public static final int ENGNUM_COL = 16;
    /**
     * ENG状態・台数項目の列番(12)です。
     */
    public static final int ENGNUM_COL = 12;

    ///**
    // * ENG状態・運転項目の列番(17)です。
    // */
    //public static final int ENGOPT_COL = 17;
    /**
     * ENG状態・運転項目の列番(13)です。
     */
    public static final int ENGOPT_COL = 13;

    ///**
    // * ENG状態・故障項目の列番(18)です。
    // */
    //public static final int ENGTBL_COL = 18;
    /**
     * ENG状態・故障項目の列番(14)です。
     */
    public static final int ENGTBL_COL = 14;

    ///**
    // * ENG状態・運転可能時間項目の列番(19)です。
    // */
    //public static final int ENGOPTTIM_COL = 19;
    /**
     * ENG状態・運転可能時間項目の列番(15)です。
     */
    public static final int ENGOPTTIM_COL = 15;

    ///**
    // * 充電項目の列番(20)です。
    // */
    //public static final int DISCHARGE_COL = 20;
    /**
     * 充電項目の列番(16)です。
     */
    public static final int DISCHARGE_COL = 16;

    ///**
    // * 放電残時間項目の列番(21)です。
    // */
    //public static final int DISCHARTIM_COL = 21;
    /**
     * 放電残時間項目の列番(17)です。
     */
    public static final int DISCHARTIM_COL = 17;
    
    // IV-V1-2-1 変更終了

    /**
     * 特定作業中項目の列番(22)です。
     */
    public static final int SPECIFYWORK_COL = 22;

    /**
     * B系有無フラグ項目の列番(23)です。
     */
    public static final int BKUPFLAG_COL = 23;

    /**
     * 通信異常（共有）項目の列番(24)です。
     */
    public static final int COMMTRBLCOM_COL = 24;

    /**
     * 停電（共有）・蓄電池放電中項目の列番(25)です。
     */
    public static final int POWERFAILCOM_COL = 25;

    /**
     * 監視装置ＩＤ項目の列番(26)です。
     */
    public static final int MONITOREQID_COL = 26;

    /**
     * ビルランク項目の列番(27)です。
     */
    public static final int BILRANK_COL = 27;

    /**
     * 警報発生日時項目の列番(28)です。
     */
    public static final int ALGENTIME_COL = 28;

    /**
     * 警報日時識別項目の列番(29)です。
     */
    public static final int ALTIMEDSG_COL = 29;    

    /**
     * 故障警報件数が0件です。
     */
    public static final int NUM_ZERO_AFFAIR = 0;

    /**
     * ＥＮＧ状態が0台です。
     */
    public static final int NUM_ZERO_ENG = 0;

    /**
     * 故障/M系テキストです。
     */
    public static final String TEXT_TRBL_M = "M";

    /**
     * 故障/B系テキストです。
     */
    public static final String TEXT_TRBL_B = "B";

    /**
     * テーブルカラムヘッダのデータです。
     */
//    private static final String[][] TABLE_COLUMN_HEDAER = {
//            //v2_2-15変更行
//            //{"", "", "", "県域\nサービスセンタ", "", "ビル\n資産管理会社", "", "入\n局", "警マ\n報ス\n　ク", "", "故障",
//            {"", "", "", "県域\nサービスセンタ", "", "ビル\n資産管理会社", "", "入\n局", "マ\nス\nク", "", "故障",
//                    "", "", "通信\n異常", "", "停電", "ＥＮＧ状態", "", "", "", "蓄電池状態", "", "", "", "", "", "", "", "", ""},
//            {"", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "Ｍ系発生日時", "台\n数", "運\n転", "故\n障", "運転可能\n時間",
//                    //v3_1-99 変更行
//                    //"充\n電", "放電\n残時間", "", "", "", "", "", "", "", ""},
//                    "充\n電", "最短保持\n時間", "", "", "", "", "", "", "", ""},
//            {"", "", "", "", "", "", "", "", "", "", "ＳＭＪ", "ＭＪ", "ＭＮ", "", "",
//                    "Ｍ系経過時間", "", "", "", "", "", "", "", "", "", "", "", "", "", ""}};
    
    // IV-V1-2-1 変更行
    private static final String[][] TABLE_COLUMN_HEDAER = {
            {"県域", "ビル", "", "入", "マ", "", "", "故障", "", "通信", "", "停電", "E", "N", "G", "状態", "", "蓄電池状態"},
            {"サービスセンタ",  "資産管理会社" , "", "", "ス", "", "", "", "", "異常", "", "Ｍ系発生日時", "台", "運", "故", "運転可能", "充", "最短保持"},
            {"", "",  "","局", "ク", "", "SMJ", "MJ", "MN", "", "", "Ｍ系経過時間", "数", "転", "障", "時間", "電", "時間"}};

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * ビル状況一覧フィルタ機能で使用する警報情報です。
     */
    private BilSttnListFilterAlarmInfo alarmInfo = null;

    /**
     * ビル状況一覧フィルタ機能の画面です。
     */
    private BilSttnListFilterCL frame = null;

    /**
     * 共通の警報・端子種別設定情報です。
     */
    private CommonAlarmTermKindInfo comAlarmTermInfo = CommonAlarmTermKindInfo.getInstance();

    /**
     * 端末共通情報です。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
    
    // IV-V1-2-1 追加開始
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 23;
    // IV-V1-2-1 追加終了
    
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
     * @param frame ビル状況一覧フィルタ機能の画面
     * @param alarmInfo ビル状況一覧フィルタ機能で使用する警報情報
     */
    public BilSttnListFilterRowGroup(BilSttnListFilterCL frame,
                                     BilSttnListFilterAlarmInfo alarmInfo) {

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
        FirstTableRow firstRow = new FirstTableRow(this.getColumnSize());

        // 県域支店名称を設定
        firstRow.setEigyoNm(this.alarmInfo.getTableEigyoNm());
        // ビルランク記号＋ビル名称を設定
        firstRow.setBill(this.alarmInfo.getTableBillRk() + this.alarmInfo.getTableBillNm());
        // IV-V1-2-1 削除行
        //// ビル読み仮名を設定
        //firstRow.setBillKnm(this.alarmInfo.getTableBillKnm());
        // 入局状態を設定
        firstRow.setEnterStat(this.alarmInfo.getTableEnterStat());
        // 警報マスクを設定
        firstRow.setKeihoMsk(this.alarmInfo.getTableKeihoMskSetupFlg());
        // 故障/Mを設定
        firstRow.setTrblM(TEXT_TRBL_M);
        // SMJ(M系)を設定
        firstRow.setSmjMnCnt(this.alarmInfo.getTableSmjMnCnt());
        // MJ(M系)を設定
        firstRow.setMjMnCnt(this.alarmInfo.getTableMjMnCnt());
        // MN(M系)を設定
        firstRow.setMnMnCnt(this.alarmInfo.getTableMnMnCnt());
        // 通信異常(M系)を設定
        firstRow.setCommtrblMnCnt(this.alarmInfo.getTableCommTrblMnCnt());
        // 停電(M系)を設定
        firstRow.setPowerfailMnCnt(this.alarmInfo.getTablePowerFailMnCnt());
        // 停電(M系)発生日時を設定
        firstRow.setPowerFailMnGenDt(this.alarmInfo.getTablePowerFailMnGenDt());
        // ENG状態/台数を設定
        firstRow.setEngCnt(this.alarmInfo.getTableEngCnt());
        // ENG状態/運転を設定
        firstRow.setEngOpeCnt(this.alarmInfo.getTableEngOpeCnt());
        // ENG状態/故障を設定
        firstRow.setEngTrblCnt(this.alarmInfo.getTableEngTrblCnt());
        // ENG状態/運転可能時間を設定
        firstRow.setUntenTm(this.alarmInfo.getTableEngOpeEnableTm());
        // 蓄電池状態/充電を設定
        firstRow.setAccumuChgCnt(this.alarmInfo.getTableAccumuChgCnt());
        // 蓄電池状態/放電残時間(-48V)を設定
        firstRow.setDischgRemainder48VTm(this.alarmInfo.getTableDischargeRemainderTmV48());
        
        // IV-V1-2-1 追加開始
        // 背景色の設定
        for (int i = 0; i <= DISCHARTIM_COL; i++) {
            firstRow.getCellStyleAt(i)
                    .setBackground(BaseColorConstants.BACK_TABLE_CELL);

            // 通信異常(M系)セルの色設定処理
            if (i == COMMTBMN_COL) {
                if (alarmInfo.getCommTrblMnCnt() > NUM_ZERO_AFFAIR
                        || alarmInfo.getCommTrblComCnt() > NUM_ZERO_AFFAIR) {
                    // セル背景色設定
                    firstRow.getCellStyleAt(i)
                            .setBackground(ScreenColorConstants.BACK_COMM_TRBL);
                }
            }
        }
        // IV-V1-2-1 追加終了
        
        // 行グループに1行目追加
        this.addTableRow(firstRow);

        //----------------------------
        // 2行目の項目設定処理
        //----------------------------
        // 2行目クラスのインスタンスを生成
        SecondTableRow secondRow = new SecondTableRow(this.getColumnSize());
        
        // IV-V1-2-3 追加開始
        // ビル名称・資産管理会社名称特異情報を設定
        if (this.alarmInfo.getBillTokuiFlg() == TokuiFlgConstants.FLG_ON) {
            firstRow.setValueAt(IMAGE_ICON_UPDATE, BLINM_COL_TOKUI);
        } else {
            firstRow.setValueAt("", BLINM_COL_TOKUI);
        }
        // IV-V1-2-3 追加終了

        // サービスセンタ名称を設定
        secondRow.setScNm(this.alarmInfo.getTableScNm());
        // 監視資産管理会社名称
        secondRow.setKSisnkaiNm(PaddingCharConstants.DOUBLE_PADDING_CHAR + this.alarmInfo.getTableKSisnkaiNm());
        // CWK2-0021 PT2 修正開始
        //// 簡易RE有無が有の場合
        //if (alarmInfo.isBkupREFlag()) {
        // 簡易RE有無が有の場合 または お客様端末の場合
        if (alarmInfo.isBkupREFlag() || clientInfo.isCustomerUser()) {
        // CWK2-0021 PT2 修正終了

            // 故障/Bを設定
            secondRow.setTrblB(TEXT_TRBL_B);

            // お客様端末の場合
            if (!clientInfo.isCustomerUser()) {
                // SMJ(B系)を設定
                secondRow.setSmjBCnt(this.alarmInfo.getTableSmjBCnt());
                // MJ(B系)を設定
                secondRow.setMjBCnt(this.alarmInfo.getTableMjBCnt());
                // MN(B系)を設定
                secondRow.setMnBCnt(this.alarmInfo.getTableMnBCnt());
                // 通信異常(B系)を設定
                secondRow.setCommtrblBCnt(this.alarmInfo.getTableCommTrblBCnt());
                // 停電(B系)を設定
                secondRow.setPowerfailBCnt(this.alarmInfo.getTablePowerFailBCnt());
            }
        }
        // 停電(M系)経過時間を設定
        secondRow.setPowerFailMnTm(this.alarmInfo.getTablePowerFailMnTm());
        // 蓄電池放電残時間(その他)を設定
        secondRow.setDischgRemainderOtherTm(this.alarmInfo.getTableDischargeRemainderTmOther());
        
        // IV-V1-2-1 追加開始
        // 背景色の設定
        for (int i = 0; i <= DISCHARTIM_COL; i++) {
            secondRow.getCellStyleAt(i)
                    .setBackground(BaseColorConstants.BACK_TABLE_CELL);
        }
        // IV-V1-2-1 追加終了

        // 行グループに2行目追加
        this.addTableRow(secondRow);

        // 最終行処理
        int rowCount = this.getGroupRowCount();

        // IV-V1-2-1 変更開始
        // ツールチップ文字列を設定
        // エリア名を設定
        //this.addToolTipText(new JCCellRange(0, PREBRANCHNM_COL, rowCount - 1, PREBRANCHNM_COL),
        //        TextHelper.createAreaToolTip(alarmInfo.getSitenNm()));
        this.addToolTipText(new BaseTableCellRange(0, PREBRANCHNM_COL, rowCount - 1, PREBRANCHNM_COL),
                TextHelper.createAreaToolTip(alarmInfo.getSitenNm()));

        // ビル読み仮名を設定
        //this.addToolTipText(new JCCellRange(0, BLINM_COL, rowCount - 1, BLINM_COL),
        //        TextHelper.createBilToolTip(alarmInfo.getBillKnm()));
        this.addToolTipText(new BaseTableCellRange(0, BLINM_COL, rowCount - 1, BLINM_COL),
                TextHelper.createBilToolTip(alarmInfo.getBillKnm()));
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] カラムヘッダーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたカラムヘッダー
     */
    static IBaseTableRowGroup createColumnHeader() {

        //カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加行
        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;

        // テーブルヘッダー作成
        for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {

            //カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
            
            // IV-V1-2-1 追加行
            // 行の高さを設定
            colRow.setHeight(TABLE_ROW_HEIGHT);
            
            int cellBorderSide;

            for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {

                //カラムヘッダセルの値を設定(grouploop:列)
                colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowloop], rowloop);
                //カラムヘッダ行のセルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                
                // セルスタイルに水平表示位置を設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルスタイルに垂直表示位置を設定
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                // セルスタイルに背景色を設定
                cellStyle.setBackground(new Color(205, 205, 205));
                
                // IV-V1-2-1 削除開始
                // 編集不可を設定
                //cellStyle.setEditable(false);

                // ボーダーサイドを生成
                //cellBorderSide = 0;
                // 故障MB列、停電列の場合
                //if (rowloop == TRBLMB_COL || rowloop == POWER_COL) {

                //    // 0行目の場合
                //    if (grouploop == 0) {

                //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT;
                        
                //    } else {

                //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM
                //                                        | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                //    }
                // SMJ列の場合
                //} else if (rowloop == SMJ_COL) {

                //    // 2行目の場合
                //    if (grouploop == 2) {

                //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_ALL;
                //    } else {

                //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM
                //                                        | JCTableEnum.BORDERSIDE_RIGHT;
                //    }
                // M系発生日時、M系経過時間列の場合
                //} else if (rowloop == MAINGENTIM_COL) {

                    // 0行目の場合
                //    if (grouploop == 0) {

                //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM
                //                                        | JCTableEnum.BORDERSIDE_RIGHT;
                //    } else if (grouploop == 1) {

                //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
                //                                        | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                //    } else {

                //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM
                //                                        | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                //    }

                //} else {

                //    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_ALL;
                //}
                // IV-V1-2-1 削除開始
                
                // IV-V1-2-1 追加開始
                // 行数を判定
                if (grouploop == 0) {
                    // 0行目の場合
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                            false, true));

                    if (rowloop == BLINM_COL) {
                        // ビル名称・資産管理会社名称項目の列番(1)の場合
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                true, false, false));
                    } else if (rowloop == BLINM_COL_TOKUI) {
                        // ビル名称・資産管理会社名称特異情報項目の列番(2)の場合
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                false, false, true));
                    }

                    if (rowloop == TRBLMB_COL) {
                        // 故障 M,Bの列番(5)の場合

                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                true, false, false));
                    } else if (rowloop == SMJ_COL || rowloop == MJ_COL) {
                        // SMJ項目の列番(6),MJ項目の列番(7)いずれかの場合

                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                false, false, false));
                    } else if (rowloop == MN_COL) {
                        // MN項目の列番(8)の場合

                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                false, false, true));
                    }

                    if (rowloop == POWER_COL) {
                        // 停電項目の列番(10)の場合
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                true, false, false));

                    } else if (rowloop == MAINGENTIM_COL) {
                        // M系発生日時・経過時間項目の列番(11)の場合
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                false, true, true));
                    }

                    if (rowloop == ENGNUM_COL) {
                        // ENG状態・台数の列番(12)の場合

                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                true, true, false));
                    } else if (rowloop == ENGOPT_COL || rowloop == ENGTBL_COL) {
                        // ENG状態・運転の列番(13),ENG状態・故障の列番(14)いずれかの場合

                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                false, true, false));
                    } else if (rowloop == ENGOPTTIM_COL) {
                        // ENG状態・運転可能時間の列番(15)の場合

                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                false, true, true));
                        cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
                    }

                    if (rowloop == DISCHARGE_COL) {
                        // 充電項目の列番(16)の場合
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                true, true, false));
                    } else if (rowloop == DISCHARTIM_COL) {
                        // 放電残時間項目の列番(17)の場合
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true,
                                false, true, true));
                    }
                } else if (grouploop == 1) {
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                            false, true));

                    if (rowloop == BLINM_COL) {
                        // ビル名称・資産管理会社名称項目の列番(1)の場合
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false,
                                true, false, false));
                    } else if (rowloop == BLINM_COL_TOKUI) {
                        // ビル名称・資産管理会社名称特異情報項目の列番(2)の場合
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false,
                                false, false, true));
                    }

                    if (rowloop == TRBLMB_COL) {
                        // 故障 M,Bの列番(5)の場合

                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false,
                                true, false, false));
                    } else if (rowloop == SMJ_COL || rowloop == MJ_COL) {
                        // SMJ項目の列番(6),MJ項目の列番(7)いずれかの場合

                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false,
                                false, true, false));
                    } else if (rowloop == MN_COL) {
                        // MN項目の列番(8)の場合

                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false,
                                false, true, true));
                    }
                } else if (grouploop == 2) {
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                            true, true));

                    if (rowloop == BLINM_COL) {
                        // ビル名称・資産管理会社名称項目の列番(1)の場合
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false,
                                true, true, false));
                    } else if (rowloop == BLINM_COL_TOKUI) {
                        // ビル名称・資産管理会社名称特異情報項目の列番(2)の場合
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false,
                                false, true, true));
                    }
                }
                // IV-V1-2-1 追加終了

                // IV-V1-2-1 削除開始
                // セルスタイルにセルボーダーを設定
                // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                // セルスタイルにセルボーダーサイドを設定
                // cellStyle.setCellBorderSides(cellBorderSide);
                // cellStyle.setHorizontalAlignment(JLabel.CENTER);
                // cellStyle.setVerticalAlignment(JLabel.CENTER);
                // colRow.setCellStyleAt(cellStyle, rowloop);
                // IV-V1-2-1 削除終了
                colRow.setCellStyleAt(cellStyle, rowloop);
            }
            // カラムヘッダ行グループに追加する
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
    public BilSttnListFilterAlarmInfo getAlarmInfo() {

        return this.alarmInfo;
    }

    /**
     * <p>[概 要] この行グループに紐付く警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmInfo この行グループに紐付く警報情報
     */
    public void setAlarmInfo(BilSttnListFilterAlarmInfo newAlarmInfo) {

        this.alarmInfo = newAlarmInfo;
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
        for(int i = 0; i < DISP_ROW_BOUND; i ++) {
          int index = viewTable.getRowIndex(this) + i;
          IBaseTableRow tableRow = this.getTableRow(i);
          
          if(tableRow.isHidden()) {
              tableRow.setHidden(false);
              viewTable.setRowHidden(index, tableRow.isHidden(), this, tableRow);
          }
        }
        // IV-V1-2-1 追加終了
        
        // IV-V1-2-1 削除開始
        // // データヴュー取得
        // BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
        // // ビューモデルのインデックスを取得
        // int viewRowIndex = view.getViewRowIndex(this);
        //
        // if (0 <= viewRowIndex) {
        //
        // // テーブルの行の表示、非表示の境界となる行数分処理繰返し
        // for (int i = 0; i < DISP_ROW_BOUND; i++) {
        //
        // int index = viewRowIndex + i;
        // IBaseTableRow tablerow = this.getTableRow(i);
        // // 行グループから行取得
        // IBaseTableRow tableRow = this.getTableRow(i);
        // // 行の表示設定
        // tableRow.setHidden(false);
        // viewTable.setRowHidden(index, tablerow.isHidden());
        // }
        // }
        // IV-V1-2-1 削除終了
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
                viewTable.setRowHidden(index, tableRow.isHidden(), this, tableRow);
            }
        }
        // IV-V1-2-1 追加終了
        
        // IV-V1-2-1 削除開始
        // // データヴュー取得
        // BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
        // // ビューモデルのインデックスを取得
        // int viewRowIndex = view.getViewRowIndex(this);
        //
        // if (0 <= viewRowIndex) {
        //
        // for (int i = 0; i < DISP_ROW_BOUND; i++) {
        //
        // int index = viewRowIndex + i;
        // // 行グループから行取得
        // IBaseTableRow tableRow = this.getTableRow(i);
        // // 行の表示設定
        // tableRow.setHidden(true);
        // viewTable.setRowHidden(index, tableRow.isHidden());
        // }
        // }
        // IV-V1-2-1 削除終了
    }
    
    /**
     * <p>[概 要] 行グループフィルタ状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行グループフィルタ状態
     */
    public boolean getRowGroupFilterFlg() {
        return this.rowGroupFilterFlg;
    }

    /**
     * <p>[概 要] 行グループフィルタ状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupFilterFlg 行グループフィルタ状態
     */
    public void setRowGroupFilterFlg(boolean newRowGroupFilterFlg) {
        this.rowGroupFilterFlg = newRowGroupFilterFlg;
    }

    /**
     * <p>[概 要] 行グループ内の1行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 服部 真一
     */
    public final class FirstTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id$";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化処理を呼び出します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize カラムサイズ
         */
        public FirstTableRow(int newColumnSize) {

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
            // セルスタイル変数定義
            BaseCellStyle cellStyle;

            // 1列目(県域/サービスエリア)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            
            // 水平位置設定(左)
            cellStyle.setHorizontalAlignment(JLabel.LEFT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, PREBRANCHNM_COL);

            // 2列目(ビル/資産管理会社)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(JLabel.LEFT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // 特定作業中かつお客様端末でない場合
            if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON
                    && !clientInfo.isCustomerUser()) {

                // セル文字色設
                cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
                // セル文字サイズ
                cellStyle.setFont(FontFactory.getDefaultBoldFont());
            }
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, BLINM_COL);
            
            // IV-V1-2-1 追加開始
            // 2列目(ビル/資産管理会社の称特異情報項目)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 水平位置設定(中央)
             cellStyle.setHorizontalAlignment(JLabel.LEFT);
            // 垂直位置設定(下寄せ)
             cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル下線消し
            cellStyle.setBorder(
                    new MyBevelBorder(BevelBorder.LOWERED, true, false, false, false));
            // 特定作業中かつお客様端末でない場合
            if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON
                    && !clientInfo.isCustomerUser()) {

                // セル文字色設
                cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
                // セル文字サイズ
                cellStyle.setFont(FontFactory.getDefaultBoldFont());
            }
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, BLINM_COL_TOKUI);
            // IV-V1-2-1 追加終了

            // 3列目(入局)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(JLabel.CENTER);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_INTO_WORK_SPRE);
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ENTER_COL);

            // 4列目(警報マスク)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // お客様端末の場合
            if (clientInfo.isCustomerUser()) {
                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(JLabel.CENTER);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_INTO_WORK_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ALARMMSK_COL);

            // 5列目(故障/M)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // IV-V1-2-1 追加行 
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 水平位置設定(左寄せ)
            cellStyle.setHorizontalAlignment(JLabel.LEFT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, TRBLMB_COL);

            // 6列目(SMJ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // CWK2-0021 PT2 修正開始
            //// SMJ設定が無し且つお客様端末の場合
            //if (!comAlarmTermInfo.isSmjFlg() && clientInfo.isCustomerUser()) {
            //
            //    // セル背景色設定(グレーアウト)
            //    cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //// SMJ(Ｍ系)件数が0件以上の場合
            //} else if (alarmInfo.getSmjMnCnt() > NUM_ZERO_AFFAIR) {
            //
            //    // セル背景色設定
            //    cellStyle.setBackground(ScreenColorConstants.BACK_SMJ);
            //}
            // SMJ(Ｍ系)件数が0件以上の場合
            if (alarmInfo.getSmjMnCnt() > NUM_ZERO_AFFAIR) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_SMJ);
            }
            // CWK2-0021 PT2 修正終了
            // IV-V1-2-1 追加行 
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_SMJ);
            // セル文字サイズ
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // IV-V1-2-1 追加開始
            // 特定作業中フラグが特定作業有りだった場合
            if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {

                // 垂直位置設定(下)
                cellStyle.setVerticalAlignment(JLabel.BOTTOM);
                // 特定作業用赤色に設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
                // セル文字サイズ
                cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 特定作業中フラグが特定作業無しだった場合
            } else if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_OFF) {

                // 垂直位置設定(下)
                cellStyle.setVerticalAlignment(JLabel.BOTTOM);
                // 特定作業用黒色に設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                // セル文字サイズ
                cellStyle.setFont(FontFactory.getDefaultPlainFont());
            }
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, SMJ_COL);

            // 7列目(MJ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // CWK2-0021 PT2 修正開始
            //// MJ設定が無し且つお客様端末の場合
            //if (!comAlarmTermInfo.isMjFlg() && clientInfo.isCustomerUser()) {
            //
            //    // セル背景色設定(グレーアウト)
            //    cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //// MJ(Ｍ系)件数が0件以上の場合
            //} else if (alarmInfo.getMjMnCnt() > NUM_ZERO_AFFAIR) {
            //
            //    // セル背景色設定
            //    cellStyle.setBackground(ScreenColorConstants.BACK_MJ);
            //}
            // MJ(Ｍ系)件数が0件以上の場合
            if (alarmInfo.getMjMnCnt() > NUM_ZERO_AFFAIR) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_MJ);
            }
            // CWK2-0021 PT2 修正終了
            // IV-V1-2-1 追加行 
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字サイズ
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // IV-V1-2-1 追加開始
            setCellColor(cellStyle, ScreenColorConstants.BACK_SMJ,
                    alarmInfo.getSmjMnCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, MJ_COL);

            // 8列目(MN)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // CWK2-0021 PT2 修正開始
            //// MN設定が無し且つお客様端末の場合
            //if (!comAlarmTermInfo.isMnFlg() && clientInfo.isCustomerUser()) {
            //
            //    // セル背景色設定(グレーアウト)
            //    cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            //// MN(Ｍ系)件数が0件以上の場合
            //} else if (alarmInfo.getMnMnCnt() > NUM_ZERO_AFFAIR) {
            //
            //    // セル背景色設定
            //    cellStyle.setBackground(ScreenColorConstants.BACK_MN);
            //}
            // MN(Ｍ系)件数が0件以上の場合
            if (alarmInfo.getMnMnCnt() > NUM_ZERO_AFFAIR) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_MN);
            }
            // CWK2-0021 PT2 修正終了
            // IV-V1-2-1 追加行 
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字サイズ
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // IV-V1-2-1 追加開始
            // セルカラー設定
            setCellColor(cellStyle, ScreenColorConstants.BACK_MJ, alarmInfo.getMjMnCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, MN_COL);

            // 9列目(通信異常)セルスタイル設定処理
            // セルスタイル初期化
            //cellStyle = new BaseCellStyle();
            cellStyle = new BaseCellStyle();
            // IV-V1-2-1 追加行 
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 通信異常設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isCommTroubleFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            // 通信異常(Ｍ系)件数が0件異常の場合
            // または通信異常(共有)件数が0件異常の場合
            } else if (alarmInfo.getCommTrblMnCnt() > NUM_ZERO_AFFAIR
                    || alarmInfo.getCommTrblComCnt() > NUM_ZERO_AFFAIR) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_COMM_TRBL);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字サイズ
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // IV-V1-2-1 追加開始
            // セルカラー設定
            setCellColor(cellStyle, ScreenColorConstants.BACK_MN, alarmInfo.getMnMnCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, COMMTBMN_COL);

            // 10列目(停電)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // IV-V1-2-1 追加行 
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 停電が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isPowerFailureFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            // 停電(Ｍ系)件数が0件異常の場合
            // または停電(共有)件数が0件異常の場合
            } else if (alarmInfo.getPowerFailMnCnt() > NUM_ZERO_AFFAIR
                    || alarmInfo.getPowerFailComCnt() > NUM_ZERO_AFFAIR) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字サイズ
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // IV-V1-2-1 追加開始
            // セルカラー設定
            setCellColor(cellStyle, ScreenColorConstants.BACK_COMM_TRBL,
                    alarmInfo.getCommTrblMnCnt() + alarmInfo.getCommTrblComCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, POWER_COL);

            // 11列目(M系発生日時/発生経過時間)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 停電が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isPowerFailureFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, MAINGENTIM_COL);

            // 12列目(台数)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // CWK2-0233 SI4 修正開始
            //// ENG台数が0台以上の場合
            //// またはENG(運転)(共有)台数が0台以上の場合
            //// またはENG(故障)(共有)台数が0台以上の場合
            //// またはエンジン無(共有)の場合
            //if (alarmInfo.getEngCnt() > NUM_ZERO_ENG
            //        || alarmInfo.getEngOpeComCnt() > NUM_ZERO_ENG
            //        || alarmInfo.getEngTrblComCnt() > NUM_ZERO_ENG
            //        || alarmInfo.getEngFlag() == EngineFlgConstants.NONE_COMMON) {
            // ＥＮＧ有 または ＥＮＧ有（共有） または ＥＮＧ無（共有）の場合
            if (alarmInfo.getEngFlag() == EngineFlgConstants.EXIST
                    || alarmInfo.getEngFlag() == EngineFlgConstants.EXIST_COMMON
                    || alarmInfo.getEngFlag() == EngineFlgConstants.NONE_COMMON) {
            // CWK2-0233 SI4 修正終了

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_ENG_PIECE);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字サイズ
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // IV-V1-2-1 追加開始
            // セルカラー設定
            setCellColor(cellStyle, ScreenColorConstants.BACK_POWERFAIL,
                    alarmInfo.getPowerFailMnCnt() + alarmInfo.getPowerFailComCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ENGNUM_COL);

            // 13列目(運転)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // エンジン運転設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isEngineOperationFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            // ENG(運転)台数が0台以上
            // またはENG(運転)(共有)台数が0台以上の場合
            } else if (alarmInfo.getEngOpeCnt() > NUM_ZERO_ENG
                    || alarmInfo.getEngOpeComCnt() > NUM_ZERO_ENG) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_ENG_OPE);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字サイズ
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // IV-V1-2-1 追加開始
            // セルカラー設定
            setEngCellColor(cellStyle, alarmInfo.getEngFlag(),
                    ScreenColorConstants.BACK_ENG_PIECE, alarmInfo.getEngCnt()
                            + alarmInfo.getEngOpeComCnt() + alarmInfo.getEngTrblComCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ENGOPT_COL);

            // 14列目(故障)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // エンジン故障設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isEngineTroubleFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            // ENG(故障)台数が0台以上
            // またはENG(故障)(共有)台数が0台以上の場合
            } else if (alarmInfo.getEngTrblCnt() > NUM_ZERO_ENG
                    || alarmInfo.getEngTrblComCnt() > NUM_ZERO_ENG) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_ENG_TRBL);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字サイズ
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // IV-V1-2-1 追加開始
            // セルカラー設定
            setCellColor(cellStyle, ScreenColorConstants.BACK_ENG_OPE,
                    alarmInfo.getEngOpeCnt() + alarmInfo.getEngOpeComCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ENGTBL_COL);

            // 15列目(運転可能時間)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // エンジン運転設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isEngineOperationFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ENGOPTTIM_COL);

            // 16列目(充電)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 蓄電池充電設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isBatteryChargeFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_BAT_CHARGE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, DISCHARGE_COL);

            // 17列目(放電残時間)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル下線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_LEFT
            //                                                        | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 蓄電池放電設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isBatteryDischargeFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, DISCHARTIM_COL);
            // IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] 県域支店名称を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEigyoNm 県域支店名称
         */
        void setEigyoNm(String newEigyoNm) {

            this.setValueAt(newEigyoNm, PREBRANCHNM_COL);
        }

        /**
         * <p>[概 要] ビルランク記号＋ビル名称を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newBill ビルランク記号＋ビル名称
         */
        void setBill(String newBill) {

            this.setValueAt(newBill, BLINM_COL);
        }

        /**
         * <p>[概 要] ビル読み仮名を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newBillKnm ビル読み仮名
         */
        void setBillKnm(String newBillKnm) {

            this.setValueAt(newBillKnm, BLINMKANA_COL);
        }

        /**
         * <p>[概 要] 入局状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEnterStat 入局状態
         */
        void setEnterStat(String newEnterStat) {

            this.setValueAt(newEnterStat, ENTER_COL);
        }

        /**
         * <p>[概 要] 警報マスクを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihoMsk 警報マスク
         */
        void setKeihoMsk(String newKeihoMsk) {

            this.setValueAt(newKeihoMsk, ALARMMSK_COL);
        }

        /**
         * <p>[概 要] 故障/Mを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTrblM 故障/M
         */
        void setTrblM(String newTrblM) {

            this.setValueAt(newTrblM, TRBLMB_COL);
        }

        /**
         * <p>[概 要] SMJ(M系)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSmjMnCnt SMJ(M系)
         */
        void setSmjMnCnt(String newSmjMnCnt) {

            this.setValueAt(newSmjMnCnt, SMJ_COL);
        }

        /**
         * <p>[概 要] MJ(M系)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMjMnCnt MJ(M系)
         */
        void setMjMnCnt(String newMjMnCnt) {

            this.setValueAt(newMjMnCnt, MJ_COL);
        }

        /**
         * <p>[概 要] MN(M系)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMnMnCnt MN(M系)
         */
        void setMnMnCnt(String newMnMnCnt) {

            this.setValueAt(newMnMnCnt, MN_COL);
        }

        /**
         * <p>[概 要] 通信異常(M系)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newCommtrblMnCnt 通信異常(M系)
         */
        void setCommtrblMnCnt(String newCommtrblMnCnt) {

            this.setValueAt(newCommtrblMnCnt, COMMTBMN_COL);
        }

        /**
         * <p>[概 要] 停電(M系)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newPowerfailMnCnt 停電(M系)
         */
        void setPowerfailMnCnt(String newPowerfailMnCnt) {

            this.setValueAt(newPowerfailMnCnt, POWER_COL);
        }

        /**
         * <p>[概 要] 停電(M系)発生日時を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newPowerFailMnGenDt 停電(M系)発生日時
         */
        void setPowerFailMnGenDt(String newPowerFailMnGenDt) {

            this.setValueAt(newPowerFailMnGenDt, MAINGENTIM_COL);
        }

        /**
         * <p>[概 要] ENG状態/台数を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEngCnt ENG状態/台数
         */
        void setEngCnt(String newEngCnt) {

            this.setValueAt(newEngCnt, ENGNUM_COL);
        }

        /**
         * <p>[概 要] ENG状態/運転を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEngOpeCnt ENG状態/運転
         */
        void setEngOpeCnt(String newEngOpeCnt) {

            this.setValueAt(newEngOpeCnt, ENGOPT_COL);
        }

        /**
         * <p>[概 要] ENG状態/故障を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEngTrblCnt ENG状態/故障
         */
        void setEngTrblCnt(String newEngTrblCnt) {

            this.setValueAt(newEngTrblCnt, ENGTBL_COL);
        }

        /**
         * <p>[概 要] ENG状態/運転可能時間を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newUntenTm ENG状態/運転可能時間
         */
        void setUntenTm(String newUntenTm) {

            this.setValueAt(newUntenTm, ENGOPTTIM_COL);
        }

        /**
         * <p>[概 要] 蓄電池状態/充電を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newAccumuChgCnt 蓄電池状態/充電
         */
        void setAccumuChgCnt(String newAccumuChgCnt) {

            this.setValueAt(newAccumuChgCnt, DISCHARGE_COL);
        }

        /**
         * <p>[概 要] 蓄電池状態/放電残時間(-48V)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDischgRemainder48VTm 蓄電池状態/放電残時間(-48V)
         */
        void setDischgRemainder48VTm(String newDischgRemainder48VTm) {

            this.setValueAt(newDischgRemainder48VTm, DISCHARTIM_COL);
        }
    }

    /**
     * <p>[概 要] 行グループ内の2行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 服部 真一
     */
    public final class SecondTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id$";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化処理を呼び出します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize  カラムサイズ
         */
        public SecondTableRow(int newColumnSize) {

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

            // IV-V1-2-1 変更開始
            // セルスタイル変数定義
            BaseCellStyle cellStyle;

            // 1列目(県域/サービスエリア)セルスタイル設定処理
            // セルスタイル初期化
            //cellStyle = new BaseCellStyle();
            cellStyle = new BaseCellStyle();
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(JLabel.LEFT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, PREBRANCHNM_COL);

            // 2列目(ビル/資産管理会社)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(JLabel.LEFT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, false));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, BLINM_COL);
            
            // IV-V1-2-1 追加開始
            // 2列目(ビル/資産管理会社の称特異情報項目)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(JLabel.LEFT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, true, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, BLINM_COL_TOKUI);
            // IV-V1-2-1 追加終了

            // 3列目(入局)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ENTER_COL);

            // 4列目(警報マスク)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // お客様端末の場合
            if (clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ALARMMSK_COL);

            // 5列目(故障/B)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // CWK2-0021 PT2 追加開始
            // お客様端末の場合
            if (clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // CWK2-0021 PT2 追加終了
            // IV-V1-2-1 追加行
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 水平位置設定(左寄せ)
            cellStyle.setHorizontalAlignment(JLabel.LEFT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, TRBLMB_COL);

            // 6列目(SMJ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // お客様端末の場合
            if (clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // IV-V1-2-1 追加行
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, SMJ_COL);

            // 7列目(MJ)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // お客様端末の場合
            if (clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            // MJ(B系)件数が0件以下かつ
            // MJ(B系)(共有)件数が1件以上の場合
            } else if (alarmInfo.getMjBCnt() <= NUM_ZERO_AFFAIR
                    && alarmInfo.getMjBComCnt() > NUM_ZERO_AFFAIR) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_MJ);
            }
            // IV-V1-2-1 追加行
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(JLabel.CENTER);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_MJ_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, MJ_COL);

            // 8列目(MN)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // お客様端末の場合
            if (clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            // MN(B系)件数が0件以下かつ
            // MN(B系)(共有)件数が1件以上の場合
            } else if (alarmInfo.getMnBCnt() <= NUM_ZERO_AFFAIR
                    && alarmInfo.getMnBComCnt() > NUM_ZERO_AFFAIR) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_MN);
            }
            // IV-V1-2-1 追加行
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(JLabel.CENTER);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_MN_SPRE);
            // IV-V1-2-1 追加開始
            // セルカラー設定
            // MJ(B系)件数が0件以下且つMJ(B系)(共有)警報が1件以上の場合は背景色設定
            setCellColor(cellStyle, ScreenColorConstants.BACK_MJ,
                    alarmInfo.getMjBCnt() > 0 ? 0 : alarmInfo.getMjBComCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, MN_COL);

            // 9列目(通信異常)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // お客様端末の場合
            if (clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
                // 通信異常(B系)件数が0件以下かつ
                // 通信異常(B系)(共有)件数が1件以上の場合
            } else if (alarmInfo.getCommTrblBCnt() <= NUM_ZERO_AFFAIR
                    && alarmInfo.getCommTrblBComCnt() > NUM_ZERO_AFFAIR) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_COMM_TRBL);
            }
            // IV-V1-2-1 追加行
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(JLabel.CENTER);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_COMM_TRBL_SPRE);
            // IV-V1-2-1 追加開始
            // セルカラー設定
            // MN(B系)件数が0件以下且つMN(B系)(共有)警報が1件以上の場合は背景色設定
            setCellColor(cellStyle,
                         ScreenColorConstants.BACK_MN,
                         alarmInfo.getMnBCnt() > 0 ? 0 : alarmInfo.getMnBComCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, COMMTBMN_COL);

            // 10列目(停電)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // お客様端末の場合
            if (clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // IV-V1-2-1 追加行
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_BKUP_POWERFAIL_SPRE);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, POWER_COL);

            // 11列目(M系発生日時/発生経過時間)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // 停電設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isPowerFailureFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, MAINGENTIM_COL);

            // 12列目(台数)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // CWK2-0233 SI4 修正開始
            //// ENG台数が0台以上の場合
            //// またはENG(運転)(共有)台数が0台以上の場合
            //// またはENG(故障)(共有)台数が0台以上の場合
            //// またはエンジン無(共有)の場合
            //if (alarmInfo.getEngCnt() > NUM_ZERO_ENG
            //        || alarmInfo.getEngOpeComCnt() > NUM_ZERO_ENG
            //        || alarmInfo.getEngTrblComCnt() > NUM_ZERO_ENG
            //        || alarmInfo.getEngFlag() == EngineFlgConstants.NONE_COMMON) {
            // ＥＮＧ有 または ＥＮＧ有（共有） または ＥＮＧ無（共有）の場合
            if (alarmInfo.getEngFlag() == EngineFlgConstants.EXIST
                    || alarmInfo.getEngFlag() == EngineFlgConstants.EXIST_COMMON
                    || alarmInfo.getEngFlag() == EngineFlgConstants.NONE_COMMON) {
            // CWK2-0233 SI4 修正終了

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_ENG_PIECE);
            }
            // IV-V1-2-1 追加開始
            // セルカラー設定
            // 通信異常(B系)件数が0件以下且つ通信異常(B系)(共有)警報が1件以上の場合は背景色設定
            setCellColor(cellStyle,
                         ScreenColorConstants.BACK_COMM_TRBL,
                         alarmInfo.getCommTrblBCnt() > 0 ? 0 : alarmInfo.getCommTrblBComCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ENGNUM_COL);

            // 13列目(運転)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // ENG運転設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isEngineOperationFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            // ENG(運転)台数が0台以上
            // またはENG(運転)(共有)台数が0台以上の場合
            } else if (alarmInfo.getEngOpeCnt() > NUM_ZERO_ENG
                    || alarmInfo.getEngOpeComCnt() > NUM_ZERO_ENG) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_ENG_OPE);
            }
            // IV-V1-2-1 追加開始
            // セルカラー設定
            setEngCellColor(cellStyle, alarmInfo.getEngFlag(),
                    ScreenColorConstants.BACK_ENG_PIECE, alarmInfo.getEngCnt()
                            + alarmInfo.getEngOpeComCnt() + alarmInfo.getEngTrblComCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ENGOPT_COL);

            // 14列目(故障)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // ENG故障設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isEngineTroubleFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            // ENG(故障)台数が0台以上
            // またはENG(故障)(共有)台数が0台以上の場合
            } else if (alarmInfo.getEngTrblCnt() > NUM_ZERO_ENG
                    || alarmInfo.getEngTrblComCnt() > NUM_ZERO_ENG) {

                // セル背景色設定
                cellStyle.setBackground(ScreenColorConstants.BACK_ENG_TRBL);
            }
            // IV-V1-2-1 追加開始
            // セルカラー設定
            setCellColor(cellStyle, ScreenColorConstants.BACK_ENG_OPE,
                    alarmInfo.getEngOpeCnt() + alarmInfo.getEngOpeComCnt());
            // IV-V1-2-1 追加終了
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ENGTBL_COL);

            // 15列目(運転可能時間)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // エンジン運転設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isEngineOperationFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, ENGOPTTIM_COL);

            // 16列目(充電)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // 蓄電池充電設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isBatteryChargeFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, DISCHARGE_COL);

            // 17列目(放電残時間)セルスタイル設定処理
            // セルスタイル初期化
            cellStyle = new BaseCellStyle();
            // セル上線消し
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_LEFT
            //                                                           | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
            // 蓄電池放電設定が無し且つお客様端末の場合
            if (!comAlarmTermInfo.isBatteryDischargeFlg() && clientInfo.isCustomerUser()) {

                // セル背景色設定(グレーアウト)
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // 水平位置設定(右寄せ)
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            // 垂直位置設定(下寄せ)
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            this.setCellStyleAt(cellStyle, DISCHARTIM_COL);
            // IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] サービスセンタ名称を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newScNm サービスセンタ名称
         */
        void setScNm(String newScNm) {

            this.setValueAt(newScNm, PREBRANCHNM_COL);
        }

        /**
         * <p>[概 要] 監視資産管理会社名称を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKSisnkaiNm 監視資産管理会社名称
         */
        void setKSisnkaiNm(String newKSisnkaiNm) {

            this.setValueAt(newKSisnkaiNm, BLINM_COL);
        }

        /**
         * <p>[概 要] 故障/Bを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTrblB 故障/M
         */
        void setTrblB(String newTrblB) {

            this.setValueAt(newTrblB, TRBLMB_COL);
        }

        /**
         * <p>[概 要] SMJ(B系)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSmjBCnt SMJ(B系)
         */
        void setSmjBCnt(String newSmjBCnt) {

            this.setValueAt(newSmjBCnt, SMJ_COL);
        }

        /**
         * <p>[概 要] MJ(B系)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMjBCnt MJ(B系)
         */
        void setMjBCnt(String newMjBCnt) {

            this.setValueAt(newMjBCnt, MJ_COL);
        }

        /**
         * <p>[概 要] MN(B系)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMnBCnt MN(B系)
         */
        void setMnBCnt(String newMnBCnt) {

            this.setValueAt(newMnBCnt, MN_COL);
        }

        /**
         * <p>[概 要] 通信異常(B系)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newCommtrblBCnt 通信異常(B系)
         */
        void setCommtrblBCnt(String newCommtrblBCnt) {

            this.setValueAt(newCommtrblBCnt, COMMTBMN_COL);
        }

        /**
         * <p>[概 要] 停電(B系)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newPowerfailBCnt 停電(B系)
         */
        void setPowerfailBCnt(String newPowerfailBCnt) {

            this.setValueAt(newPowerfailBCnt, POWER_COL);
        }

        /**
         * <p>[概 要] 停電(M系)経過時間を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newPowerFailMnTm 停電(M系)経過時間
         */
        void setPowerFailMnTm(String newPowerFailMnTm) {

            this.setValueAt(newPowerFailMnTm, MAINGENTIM_COL);
        }

        /**
         * <p>[概 要] 蓄電池状態/放電残時間(その他)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDischgRemainderOtherTm 蓄電池状態/放電残時間(その他)
         */
        void setDischgRemainderOtherTm(String newDischgRemainderOtherTm) {

            this.setValueAt(newDischgRemainderOtherTm, DISCHARTIM_COL);
        }
    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] テーブル更新時にセルの背景色を設定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyle  セルスタイル
     * @param newColor   背景色
     * @param keihoCount 警報件数
     */
    private void setCellColor(BaseCellStyle cellStyle,
                                Color newColor,
                                int keihoCount) {

        // グレーアウトでない場合
        if (cellStyle.getBackground() == null
                || !cellStyle.getBackground().equals(ScreenColorConstants.BACK_GRAY_OUT)) {

            // 警報件数が0件より上の場合
            if (keihoCount > 0) {

                //セル背景色設定
                cellStyle.setBackground(newColor);
            } else {

                // セルのデフォルト背景色を設定
                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            }
        }
    }
    
    /**
     * <p>[概 要] テーブル更新時にＥＮＧ台数のセルの背景色を設定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyle  セルスタイル
     * @param engFlag    エンジン有無フラグ
     * @param newColor   背景色
     * @param keihoCount 警報件数
     */
    private void setEngCellColor(BaseCellStyle cellStyle,
                                int engFlag,
                                Color newColor,
                                int keihoCount) {

        // グレーアウトでない場合
        if (cellStyle.getBackground() == null
                || !cellStyle.getBackground().equals(ScreenColorConstants.BACK_GRAY_OUT)) {

            // ＥＮＧ有 または ＥＮＧ有（共有） または ＥＮＧ無（共有）の場合
            if (engFlag == EngineFlgConstants.EXIST
                    || engFlag == EngineFlgConstants.EXIST_COMMON
                    || engFlag == EngineFlgConstants.NONE_COMMON) {
            // CWK2-0233 SI4 修正終了

                //セル背景色設定
                cellStyle.setBackground(newColor);
            } else {

                // セルのデフォルト背景色を設定
                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            }
        }
    }
    // IV-V1-2-1 追加終了
}

/*
 * $Log$
 */