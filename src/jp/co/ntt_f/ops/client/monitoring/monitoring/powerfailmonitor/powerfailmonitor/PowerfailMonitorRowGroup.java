package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.awt.Color;

import javax.swing.ImageIcon;
// IV-V1-2-3 追加開始
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
// IV-V1-2-3 追加終了

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
// IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractMonitoringRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.jtable.AbstractMonitoringRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
// v3_2-365 追加行
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 停電監視機能で使用する行グループです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/01/18 v2_2-18 新規
 *            2007/09/18 v3_1-99 変更
 *            2007/11/30 v3_2-365 変更
 *            2008/03/17 CW32-0361SI 修正
 *            2026/02/25 IV-V1-2-1 変更
 *            2026/02/25 IV-V1-2-3 変更</p>
 * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/18 浅野 智博 初版
 * @author 2007/09/18 方 頴慧 v3_1-99 変更
 * @author 2007/11/30 方 頴慧 v3_2-365 変更
 * @author  2008/03/17方 頴慧 CW32-0361SI 修正
 * @author 2026/02/25 石井 大樹 IV-V1-2-1 変更
 * @author 2026/02/25 石井 大樹 IV-V1-2-3 変更
 */
final class PowerfailMonitorRowGroup extends AbstractMonitoringRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 更新アイコンを表します。
     */
    // CW32-0361SI 修正開始
    //private static final ImageIcon IMAGE_ICON_UPDATE =
    protected static final ImageIcon IMAGE_ICON_UPDATE =
    // CW32-0361SI 修正終了
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "new.gif");
    //v3_2-365 追加開始
    /**
     * 特異情報アイコンを表しますです。
     */
    // CW32-0361SI 修正開始
    //private static final ImageIcon IMAGE_ICON_TOKUI =
    protected static final ImageIcon IMAGE_ICON_TOKUI =
    // CW32-0361SI 修正終了
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "tokui_mark_l.gif");
    //v3_2-365 追加終了
    // CW32-0361SI 追加開始
    /**
     * 空アイコンを表しますです。
     */
    protected static final ImageIcon IMAGE_ICON_SP =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "sp.gif");
    // CW32-0361SI 追加終了
    /**
     * テーブルの行の1行目を表します。
     */
    static final int FIRST_TABLE_ROW = 0;

    /**
     * 更新の列番(0)です。
     */
    static final int UPDATE_COL = 0;

    /**
     * 県域/サービスセンタの列番(1)です。
     */
    static final int KENIKI_COL = 1;

    /**
     * ビルの列番(2)です。
     */
    static final int BILL_COL = 2;
    //v3_2-365 変更開始
    ///**
    // * 受電形態の列番(3)です。
    // */
    //static final int JUD_COL = 3;

    ///**
    // * 入局の列番(4)です。
    // */
    //static final int RE_COL = 4;

    ///**
    // * 業拡の列番(5)です。
    // */
    //static final int GYOKAKU_COL = 5;

    ///**
    // * 初回発生日時の列番(6)です。
    // */
    //static final int POWER_FIRST_COL = 6;

    ///**
    // * 回数の列番(7)です。
    // */
    //static final int KAISU_COL = 7;

    ///**
    // * 発生日時の列番(8)です。
    // */
    //static final int GENDATE_COL = 8;

    ///**
    // * 復旧日時の列番(9)です。
    // */
    //static final int RESTDATE_COL = 9;

    ///**
    // * 経過時間の列番(10)です。
    // */
    //static final int ELAPSED_COL = 10;

    ///**
    // * 累積経過時間の列番(11)です。
    // */
    //static final int TOTAL_COL = 11;

    ///**
    // * ENG状態・台数の列番(12)です。
    // */
    //static final int ENGNUM_COL = 12;

    ///**
    // * ENG状態・運転の列番(13)です。
    // */
    //static final int ENGOPT_COL = 13;

    ///**
    // * ENG状態・故障の列番(14)です。
    // */
    //static final int ENGTBL_COL = 14;

    ///**
    // * ENG状態・運転可能時間の列番(15)です。
    // */
    //static final int ENGOPTTIM_COL = 15;

    ///**
    // * 蓄電池放電残時間の列番(16)です。
    // */
    //static final int DISCHARTIM_COL = 16;

    /**
     * 特異情報の列番(3)です。
     */
    static final int TOKUI_COL = 3;

    /**
     * 受電形態の列番(4)です。
     */
    static final int JUD_COL = 4;

    /**
     * 入局の列番(5)です。
     */
    static final int RE_COL = 5;

    /**
     * 業拡の列番(6)です。
     */
    static final int GYOKAKU_COL = 6;

    /**
     * 初回発生日時の列番(7)です。
     */
    static final int POWER_FIRST_COL = 7;

    /**
     * 回数の列番(8)です。
     */
    static final int KAISU_COL = 8;

    /**
     * 発生日時の列番(9)です。
     */
    static final int GENDATE_COL = 9;

    /**
     * 復旧日時の列番(10)です。
     */
    static final int RESTDATE_COL = 10;

    /**
     * 経過時間の列番(11)です。
     */
    static final int ELAPSED_COL = 11;

    /**
     * 累積経過時間の列番(12)です。
     */
    static final int TOTAL_COL = 12;

    /**
     * ENG状態・台数の列番(13)です。
     */
    static final int ENGNUM_COL = 13;

    /**
     * ENG状態・運転の列番(14)です。
     */
    static final int ENGOPT_COL = 14;

    /**
     * ENG状態・故障の列番(15)です。
     */
    static final int ENGTBL_COL = 15;

    /**
     * ENG状態・運転可能時間の列番(16)です。
     */
    static final int ENGOPTTIM_COL = 16;

    /**
     * 蓄電池放電残時間の列番(17)です。
     */
    static final int DISCHARTIM_COL = 17;
    //v3_2-365 変更終了
    /**
     * ＥＮＧ状態が0台です。
     */
    static final int NUM_ZERO_ENG = 0;

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[][] TABLE_COLUMN_HEADER = {
        {
		// IV-V1-2-1 削除開始
		//	// "更新",
        //    "県域" + ClientUtil.LINE_SEPARATOR + "サービスセンタ",
        //    "ビル",
        //    //v3_2-365 追加開始
        //    "特異" + ClientUtil.LINE_SEPARATOR + "情報",
        //    //v3_2-365 追加終了
        //    "受電" + ClientUtil.LINE_SEPARATOR + "形態",
        //    "入" + ClientUtil.LINE_SEPARATOR + "局",
        //    "業" + ClientUtil.LINE_SEPARATOR + "拡",
        //    "初回" + ClientUtil.LINE_SEPARATOR + "発生日時",
        //    "回数",
        //    "発生日時",
        //    "復旧日時",
        //    "経過時間",
        //    "累積" + ClientUtil.LINE_SEPARATOR + "経過時間",
        //    "ＥＮＧ状態", "", "", "",
        //    //v3_1-99 修正行
        //    //"蓄電池" + ClientUtil.LINE_SEPARATOR + "放電" + ClientUtil.LINE_SEPARATOR + "残時間"
        //    "蓄電池" + ClientUtil.LINE_SEPARATOR + "最短保持" + ClientUtil.LINE_SEPARATOR + "時間"
        //},  "蓄
        //{
        //    "",     // 更新
        //    "",     // 県域/SC
        //    "",     // ビル
        //    //v3_2-365 追加開始
        //    "",     // 特異情報
        //    //v3_2-365 追加終了
        //
        //    "",     // 受電形態
        //    "",     // 入局
        //    "",     // 業拡
        //    "",     // 初回発生日時
        //    "",     // 回数
        //    "",     // 発生日時
        //    "",     // 復旧日時
        //    "",     // 経過時間
        //    "",     // 累積経過時間
        //    "台" + ClientUtil.LINE_SEPARATOR + "数",
        //    "運" + ClientUtil.LINE_SEPARATOR + "転",
        //    "故" + ClientUtil.LINE_SEPARATOR + "障",
        //    "運転可能" + ClientUtil.LINE_SEPARATOR + "時間", // ＥＮＧ状態
        //    ""      // 蓄電池放電残時間
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加開始
            "",            // 更新
            "県域",
            "",            // ビル
            "特異",        // 特異情報
            "受電",        // 受電形態
            "入",          // 入局
            "業",          // 業拡
            "初回",         // 初回発生日時
            "",            // 回数
            "",            // 発生日時
            "",            // 復旧日時
            "",            // 経過時間
            "累積",         // 累積経過時間
            "Ｅ", "Ｎ", "Ｇ", "状態",
            "蓄電池"        // 蓄電池最短保持時間
        },
        {
            "更新",     
            "サービスセンタ",// 県域/SC
            "ビル",     
            "情報",         // 特異情報
            "形態",         // 受電形態
            "局",           // 入局
            "拡",           // 業拡
            "発生日時",      // 初回発生日時
            "回数",
            "発生日時",
            "復旧日時",
            "経過時間",
            "経過時間",      // 累積経過時間
            "<html>台<br>数</html>",
            "<html>運<br>転</html>",
            "<html>故<br>障</html>",
            "<html>運転可能<br><center>時間</center></html>", // 運転可能時間
            "<html>最短保持<br><center>時間</center></html>"  // 蓄電池最短保持時間
        // IV-V1-2-1 追加終了
        },
    };

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEADER[0].length;

    /**
     * テーブルカラムヘッダの高さ(1段目)です。
     */
    private static final int TABLE_COLUMN_HEIGHT_FIRST = 21;

    /**
     * テーブルカラムヘッダの高さ(2段目)です。
     */
    private static final int TABLE_COLUMN_HEIGHT_SECOND = 38;

    /**
     * 停電監視機能で使用する警報情報です。
     */
    private PowerfailMonitorAlarmInfo alarmInfo = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmInfo 停電監視機能で使用する警報情報
     */
    PowerfailMonitorRowGroup(PowerfailMonitorAlarmInfo newAlarmInfo) {

        super(TABLE_COLUMN_SIZE);
        this.alarmInfo = newAlarmInfo;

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
        // 1行分の項目設定処理
        //----------------------------
        //-------------------------------------------------------------------------------
        // 【実装メモ】
        // ①停電監視画面では、１レコードを2段で表示するが、
        //   ・BaseTableRow を2つ組み合わせて、1段目と2段目を表現する方法も
        //     あるが、入局欄など、１セル内で1段のみの列は、セル結合が必要となること
        //   ・画面の再表示処理が頻発することが予想され、セル結合などの処理があると重く
        //     なると予想されること
        //   などから、FirstTableRowのみを使用し、改行コードを使用して見掛け上2段表示する
        //   方法を採る。
        // ②各種条件による各列の表示/非表示の切り替えは、画面側のクラス(～CL.java)で行う
        //-------------------------------------------------------------------------------
        // 1行目クラスのインスタンスを生成
        FirstTableRow firstRow = new FirstTableRow(this.getColumnSize());

        // 更新を設定
        firstRow.setUpdate(alarmInfo.getUpdateFlg());
        // 県域支店名称＋改行＋サービスセンタ名称を設定
        // IV-V1-2-1 変更開始
        // firstRow.setEigyoNm(this.alarmInfo.getTableEigyoNm() + ClientUtil.LINE_SEPARATOR
        //        + alarmInfo.getTableScNm());
        firstRow.setEigyoNm("<html>" + this.alarmInfo.getTableEigyoNm() + "<br>"
                + alarmInfo.getTableScNm() + "</html>");
        // IV-V1-2-1 変更終了
        // ビルランク記号＋ビル名称を設定
        firstRow.setBill(this.alarmInfo.getTableBillRk() + this.alarmInfo.getTableBillNm());
        //v3_2-365 追加開始
        //特異情報を設定
        firstRow.setTokui(alarmInfo.getTokuInfoFlg());
        //v3_2-365 追加終了
        // 受電形態名称を設定
        firstRow.setReceivedTypeNm(alarmInfo.getTableReceivedTypeNm());
        // 入局状態を設定
        firstRow.setEnterStat(this.alarmInfo.getTableEnterStat());
        // 業拡を設定
        firstRow.setGyokakuFlg(alarmInfo.getTableGyokakuFlg());
        // 初回発生日時(日付)＋改行＋初回発生日時(時刻)を設定
        // IV-V1-2-1 変更開始
        //firstRow.setFirstGenDate(alarmInfo.getTableFirstGenDays() + ClientUtil.LINE_SEPARATOR
        //        + alarmInfo.getTableFirstGenHours());
        firstRow.setFirstGenDate("<html>" + alarmInfo.getTableFirstGenDays() + "<br>"
                + alarmInfo.getTableFirstGenHours() + "</html>");
        // IV-V1-2-1 変更終了
        // 回数を設定
        firstRow.setTeidenNum(alarmInfo.getTableTeidenNum());
        // 発生日時(日付)＋改行＋発生日時(時刻)を設定
        // IV-V1-2-1 変更開始
        //firstRow.setLatestGetDate(alarmInfo.getTableLatestGenDateDays() + ClientUtil.LINE_SEPARATOR
        //        + alarmInfo.getTableLatestGenDateHours());
        firstRow.setLatestGetDate("<html>" + alarmInfo.getTableLatestGenDateDays() + "<br>"
                + alarmInfo.getTableLatestGenDateHours() + "</html>");
        // 復旧日時(日付)＋改行＋復旧日時(時刻)を設定
        //firstRow.setLatestRestDate(alarmInfo.getTableLatestRestDateDays() + ClientUtil.LINE_SEPARATOR
        //    + alarmInfo.getTableLatestRestDateHours());
        firstRow.setLatestRestDate("<html>" + alarmInfo.getTableLatestRestDateDays() + "<br>"
            + alarmInfo.getTableLatestRestDateHours() + "</html>");
        // IV-V1-2-1 変更終了
        // 経過時間を設定
        firstRow.setElapsed(alarmInfo.getTableKeikaTime());
        // 累計経過時間を設定
        firstRow.setTotalTime(alarmInfo.getTableTotalSec());
        // ENG状態/台数を設定
        firstRow.setEngCnt(this.alarmInfo.getTableEngCnt());
        // ENG状態/台数(運転)を設定
        firstRow.setEngOpeCnt(this.alarmInfo.getTableEngOpeCnt());
        // ENG状態/台数(故障)を設定
        firstRow.setEngTrblCnt(this.alarmInfo.getTableEngTrblCnt());
        // ENG状態/運転可能時間を設定
        firstRow.setUntenImTm(this.alarmInfo.getTableEngOpeEnableTm());
        // 蓄電池状態/放電残時間(-48V)＋改行＋蓄電池状態/放電残時間(その他)を設定
        // IV-V1-2-1 変更開始
        //firstRow.setDischgRemainder(this.alarmInfo.getTableDischargeRemainderTmV48() + ClientUtil.LINE_SEPARATOR
        //        + alarmInfo.getTableDischargeRemainderTmOther());
        firstRow.setDischgRemainder("<html>" + this.alarmInfo.getTableDischargeRemainderTmV48() + "<br>"
                + alarmInfo.getTableDischargeRemainderTmOther() + "</html>");
        // IV-V1-2-1 変更終了
        // IV-V1-2-3 追加行
        alarmInfo.putBatMinHoldTimeDetail(alarmInfo.getKSisnkaiCd(),alarmInfo.getKSisnkaiNm(),alarmInfo.getBat48VUntenImTm(),alarmInfo.getBatOtherUntenImTm());
        // IV-V1-2-1 追加行
        // 行の高さを設定
        firstRow.setHeight(42);

        // 行グループに1行目追加
        this.addTableRow(firstRow);

        // ツールチップ文字列(ビル読み仮名)を設定
        int rowCount = this.getGroupRowCount();
        this.addToolTipText(
        	// IV-V1-2-1 変更行
        	// new JCCellRange(0, BILL_COL, rowCount - 1, BILL_COL),
        	new BaseTableCellRange(0, BILL_COL, rowCount - 1, BILL_COL),
       		PowerfailMonitorFormatUtil.createBillToolTip(
                alarmInfo.getTableBillNm(),
                alarmInfo.getTableBillKnm(),
                alarmInfo.getTableKSisnkaiNm(),
                alarmInfo.getTableTaioubunruiNm(),
                alarmInfo.getMTroublecFlg()
        	)
    	);
        //v3_2-365 追加開始
        //ツールチップ文字列（特異情報）を設定
        if (this.alarmInfo.getTokuInfoFlg() == TokuiFlgConstants.FLG_ON) {
            this.addToolTipText(
            		// IV-V1-2-1 変更行
            		// new JCCellRange(0, TOKUI_COL, rowCount - 1, TOKUI_COL),
                    new BaseTableCellRange(0, TOKUI_COL, rowCount - 1, TOKUI_COL),
                    PowerfailMonitorFormatUtil.createTokuiToolTip(
                    	alarmInfo.getTokuInfoFlg())
            );
        }
        //v3_2-365 追加終了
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

        // IV-V1-2-1 削除開始
        // //カラムヘッダ行のセルスタイルの設定
        // BaseCellStyle cellStyle = new BaseCellStyle();
        // // 編集不可を設定
        // cellStyle.setEditable(false);

        // // ボーダーサイドを生成
        // int cellBorderSide = 0;
        // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_ALL;

        // // セルスタイルにセルボーダーを設定
        // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
        // // セルスタイルにセルボーダーサイドを設定
        // cellStyle.setCellBorderSides(cellBorderSide);
        // cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
        // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
        // IV-V1-2-1 削除終了

        // テーブルヘッダー作成
        for (int grouploop = 0; grouploop < TABLE_COLUMN_HEADER.length; grouploop++) {

            //カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);

            for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {
                //カラムヘッダセルの値を設定
                colRow.setValueAt(TABLE_COLUMN_HEADER[grouploop][rowloop], rowloop);
                // IV-V1-2-1 追加開始
                // カラムのセルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                // セルスタイルに水平表示位置を設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルスタイルに垂直表示位置を設定
                cellStyle.setVerticalAlignment(SwingConstants.TOP);
                // セルスタイルに背景色を設定
                cellStyle.setBackground(new Color(205, 205, 205));
                // IV-V1-2-1 削除開始
//                final boolean isTop = (grouploop == 0);
//                final boolean isBottom = (grouploop == 1);
//
//                // デフォルト（通常の1セル枠）
//                boolean top = true;
//                boolean left = true;
//                boolean bottom = true;
//                boolean right = true;
                // IV-V1-2-1 削除終了

                // 行数を判定
                if (grouploop == 0) {
                    // 0行目の場合
                    
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, false, true));
                    
                    // 列数を判定
                    if (rowloop == ENGNUM_COL) {
                        // ENG状態・台数の列番(13)の場合
                        
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, false));
                    } else if(rowloop == ENGOPT_COL || rowloop == ENGTBL_COL) {
                        // ENG状態・運転の列番(14),ENG状態・故障の列番(15)いずれかの場合
                        
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, false, true, false));
                    } else if (rowloop == ENGOPTTIM_COL) {
                        // ENG状態・運転可能時間の列番(16)の場合
                        
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, false, true, true));
                        
                        cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
                    }
                    
                } else if (grouploop == 1) {
                    // 1行目の場合
                    
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true, true, true));
                }
                // IV-V1-2-1 追加終了
                colRow.setCellStyleAt(cellStyle, rowloop);
            }
            //カラムヘッダの高さを設定
            if (grouploop == 0) {
                // 1段目
                colRow.setHeight(TABLE_COLUMN_HEIGHT_FIRST);
            } else if (grouploop == 1) {
                // 2段目
                colRow.setHeight(TABLE_COLUMN_HEIGHT_SECOND);
            // IV-V1-2-1 追加開始
            } else if (grouploop == 2) {
                // 3段目
            // colRow.setHeight(TABLE_COLUMN_HEIGHT_SECOND);
            // IV-V1-2-1 追加終了
            }
            //カラムヘッダ行グループに追加する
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
    PowerfailMonitorAlarmInfo getAlarmInfo() {

        return this.alarmInfo;
    }

    /**
     * <p>[概 要] この行グループに紐付く警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmInfo この行グループに紐付く警報情報
     */
    void setAlarmInfo(PowerfailMonitorAlarmInfo newAlarmInfo) {

        this.alarmInfo = newAlarmInfo;
    }

    /**
     * <p>[概 要] 行グループ内の1行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2007/01/18 v2_2-18 新規</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/01/18 浅野 智博 初版
     */
    final class FirstTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailMonitorRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

            // セルスタイル変数定義
            BaseCellStyle cellStyle;

            // IV-V1-2-1 削除開始
            // int cellBorderSides = JCTableEnum.BORDERSIDE_TOP
            // | JCTableEnum.BORDERSIDE_RIGHT
            // | JCTableEnum.BORDERSIDE_LEFT;
            // IV-V1-2-1 削除終了

            // 背景色を決める
            // IV-V1-2-1 変更行
            // Color bgColor = null;
            Color bgColor = BaseColorConstants.BACK_TABLE_CELL;
            if (alarmInfo.getMTroublecFlg() == MainDuringTrblFlagConstants.TROUBLE) {
                // 通信異常中の場合は背景色を変更する
                bgColor = ScreenColorConstants.BACK_MAIN_TRBL_LINE;
            }

            // IV-V1-2-1 削除開始
            // // 更新
            // cellStyle = new BaseCellStyle();
            // // 横位置
            // cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
            // // 縦位置
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // // 罫線
            // cellStyle.setCellBorderSides(cellBorderSides);
            // // 背景色
            // cellStyle.setBackground(bgColor);
            // // 生成したセルスタイルをセルに設定する
            // this.setCellStyleAt(cellStyle, UPDATE_COL);

            // // 県域/サービスセンタ
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.LEFT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, KENIKI_COL);

            // // ビル
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.LEFT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // // 停電警報の発生状況で背景色を変える
            // if (alarmInfo.getHeHuFlg() == GenRestDistingConstants.GENERATING) {
            //     // 発生の場合
            //     cellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);
            // } else {
            //     // 復旧の場合
            //     cellStyle.setBackground(bgColor);
            // }
            // // お客様端末ではない場合
            // if (!(ClientCommonInfo.getInstance()).isCustomerUser()) {
            //     // 当該ビルにおいて特定作業が計画されている日の場合は文字スタイルを変更
            //     if (alarmInfo.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_ON) {
            //         cellStyle.setFont(FontFactory.getDefaultBoldFont());
            //         cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
            //     }
            // }
            // this.setCellStyleAt(cellStyle, BILL_COL);
            // //v3_2-365 追加開始
            // // 特異情報
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, TOKUI_COL);
            // //v3_2-365 追加終了

            // // 受電形態
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, JUD_COL);

            // // 入局
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // // 入局中の場合のみ文字色を変える必要があるが、未入局の場合は何も表示
            // // しないため文字色の違いは見えないので、状態に関わらず入局中の色に設定しておく
            // cellStyle.setForeground(ScreenColorConstants.CHAR_INTO_WORK_SPRE);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, RE_COL);

            // // 業拡
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // // 業拡ありの場合のみ文字色を変える必要があるが、業拡なしの場合は何も表示
            // // しないため文字色の違いは見えないので、有無に関わらず業拡ありの色に設定しておく
            // cellStyle.setForeground(ScreenColorConstants.CHAR_GYOKAKU_ON);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, GYOKAKU_COL);

            // // 初回発生日時
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.LEFT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, POWER_FIRST_COL);

            // // 回数
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.RIGHT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, KAISU_COL);

            // // 発生日時
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.LEFT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, GENDATE_COL);

            // // 復旧日時
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.LEFT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, RESTDATE_COL);

            // // 経過時間
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.LEFT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, ELAPSED_COL);

            // // 累積経過時間
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.LEFT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, TOTAL_COL);

            // // ENG状態・台数
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.RIGHT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // // 太字
            // cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // // 背景色
            // if ((alarmInfo.getEngFlag() == EngineFlgConstants.EXIST)
            //         || (alarmInfo.getEngFlag() == EngineFlgConstants.EXIST_COMMON)
            //         || (alarmInfo.getEngFlag() == EngineFlgConstants.NONE_COMMON)) {
            //     // ENG設置状態が有、有(共有)、無(共有)の場合
            //     cellStyle.setBackground(ScreenColorConstants.BACK_ENG_PIECE);
            // } else {
            //     // 上記以外
            //     cellStyle.setBackground(bgColor);
            // }
            // this.setCellStyleAt(cellStyle, ENGNUM_COL);

            // // ENG状態・運転台数
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.RIGHT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // // 太字
            // cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // // 背景色
            // if ((0 < alarmInfo.getEngOpeCnt())
            //         || (0 < alarmInfo.getEngOpeComCnt())) {
            //     // 運転中台数あり、または運転（共有）台数ありの場合
            //     cellStyle.setBackground(ScreenColorConstants.BACK_ENG_OPE);
            // } else {
            //     // 運転中台数なしの場合
            //     cellStyle.setBackground(bgColor);
            // }
            // this.setCellStyleAt(cellStyle, ENGOPT_COL);

            // // ENG状態・故障台数
            // cellStyle = new BaseCellStyle();
            // cellStyle.setHorizontalAlignment(JCTableEnum.RIGHT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setCellBorderSides(cellBorderSides);
            // // 太字
            //     cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // // 背景色
            // if ((0 < alarmInfo.getEngTrblCnt())
            //         || (0 < alarmInfo.getEngTrblComCnt())) {
            //     // 故障台数あり、または故障（共有）台数ありの場合
            //     cellStyle.setBackground(ScreenColorConstants.BACK_ENG_TRBL);
            // } else {
            //     // 故障台数なしの場合
            //     cellStyle.setBackground(bgColor);
            // }
            // this.setCellStyleAt(cellStyle, ENGTBL_COL);

            // // ENG状態・運転可能時間
            // cellStyle = new BaseCellStyle();
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setHorizontalAlignment(JCTableEnum.RIGHT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, ENGOPTTIM_COL);

            // // 蓄電池放電残時間
            // cellStyle = new BaseCellStyle();
            // cellStyle.setCellBorderSides(cellBorderSides);
            // cellStyle.setHorizontalAlignment(JCTableEnum.RIGHT);
            // cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            // cellStyle.setBackground(bgColor);
            // this.setCellStyleAt(cellStyle, DISCHARTIM_COL);
            // IV-V1-2-1 削除終了

            // IV-V1-2-1 追加開始
            // 更新
            cellStyle = new BaseCellStyle();
            // 横位置
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // 縦位置
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            // 罫線
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            // 背景色
            cellStyle.setBackground(bgColor);
            // 生成したセルスタイルをセルに設定する
            this.setCellStyleAt(cellStyle, UPDATE_COL);

            // 県域/サービスセンタ
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, KENIKI_COL);

            // ビル
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            // 停電警報の発生状況で背景色を変える
            if (alarmInfo.getHeHuFlg() == GenRestDistingConstants.GENERATING) {
                // 発生の場合
                cellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);
            } else {
                // 復旧の場合
                cellStyle.setBackground(bgColor);
            }
            // お客様端末ではない場合
            if (!(ClientCommonInfo.getInstance()).isCustomerUser()) {
            	// 当該ビルにおいて特定作業が計画されている日の場合は文字スタイルを変更
                if (alarmInfo.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_ON) {
                    cellStyle.setFont(FontFactory.getDefaultBoldFont());
                    cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
                }
            }
            this.setCellStyleAt(cellStyle, BILL_COL);
            // 特異情報
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, TOKUI_COL);

            // 受電形態
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, JUD_COL);

            // 入局
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setForeground(ScreenColorConstants.CHAR_INTO_WORK_SPRE);
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, RE_COL);

            // 業拡
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setForeground(ScreenColorConstants.CHAR_GYOKAKU_ON);
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, GYOKAKU_COL);

            // 初回発生日時
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, POWER_FIRST_COL);

            // 回数
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.RIGHT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, KAISU_COL);

            // 発生日時
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, GENDATE_COL);

            // 復旧日時
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, RESTDATE_COL);

            // 経過時間
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, ELAPSED_COL);

            // 累積経過時間
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, TOTAL_COL);

            // ENG状態・台数
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.RIGHT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            // 太字
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 背景色
            if ((alarmInfo.getEngFlag() == EngineFlgConstants.EXIST)
                    || (alarmInfo.getEngFlag() == EngineFlgConstants.EXIST_COMMON)
                    || (alarmInfo.getEngFlag() == EngineFlgConstants.NONE_COMMON)) {
                // ENG設置状態が有、有(共有)、無(共有)の場合
                cellStyle.setBackground(ScreenColorConstants.BACK_ENG_PIECE);
            } else {
                // 上記以外
                cellStyle.setBackground(bgColor);
            }
            this.setCellStyleAt(cellStyle, ENGNUM_COL);

            // ENG状態・運転台数
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.RIGHT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            // 太字
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 背景色
            if ((0 < alarmInfo.getEngOpeCnt())
                    || (0 < alarmInfo.getEngOpeComCnt())) {
                // 運転中台数あり、または運転（共有）台数ありの場合
                cellStyle.setBackground(ScreenColorConstants.BACK_ENG_OPE);
            } else {
                // 運転中台数なしの場合
                cellStyle.setBackground(bgColor);
            }
            this.setCellStyleAt(cellStyle, ENGOPT_COL);

            // ENG状態・故障台数
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.RIGHT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            // 太字
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 背景色
            if ((0 < alarmInfo.getEngTrblCnt())
                    || (0 < alarmInfo.getEngTrblComCnt())) {
                // 故障台数あり、または故障（共有）台数ありの場合
                cellStyle.setBackground(ScreenColorConstants.BACK_ENG_TRBL);
            } else {
                // 故障台数なしの場合
                cellStyle.setBackground(bgColor);
            }
            this.setCellStyleAt(cellStyle, ENGTBL_COL);

            // ENG状態・運転可能時間
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.RIGHT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, ENGOPTTIM_COL);

            // 蓄電池放電残時間
            cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(SwingConstants.RIGHT);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            cellStyle.setBorder(new MyBevelBorder(javax.swing.border.BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(bgColor);
            this.setCellStyleAt(cellStyle, DISCHARTIM_COL);
            // IV-V1-2-1 追加終了
        }

        /**
         * <p>[概 要] 更新を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newUpdateFlg 更新フラグ
         */
        void setUpdate(boolean newUpdateFlg) {

            // 更新フラグが「有り」の場合は更新アイコンを表示
            if (newUpdateFlg) {
            	// IV-V1-2-1 変更開始
            	// this.setValueAt(IMAGE_ICON_UPDATE.getImage(), UPDATE_COL);
                this.setValueAt(IMAGE_ICON_UPDATE, UPDATE_COL);
            } else {
                // //CW32-0361SI 修正開始
                // //this.setValueAt("", UPDATE_COL);
                // this.setValueAt(IMAGE_ICON_SP.getImage(), UPDATE_COL);
                // //CW32-0361SI 修正終了
                this.setValueAt(IMAGE_ICON_SP, UPDATE_COL);
            	// IV-V1-2-1 変更終了
            }
        }

        /**
         * <p>[概 要] 県域支店名称・サービスセンタ名称を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEigyoNm 県域支店名称＋改行＋サービスセンタ名称
         */
        void setEigyoNm(String newEigyoNm) {
            this.setValueAt(newEigyoNm, KENIKI_COL);
        }

        /**
         * <p>[概 要] ビル名称を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newBill ビルランク記号＋ビル名称
         */
        void setBill(String newBill) {
            this.setValueAt(newBill, BILL_COL);
        }

        /**
         * <p>[概 要] 受電形態名称を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newReceivedTypeNm 受電形態名称
         */
        void setReceivedTypeNm(String newReceivedTypeNm) {
            this.setValueAt(newReceivedTypeNm, JUD_COL);
        }

        /**
         * <p>[概 要] 入局状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEnterStat 入局状態
         */
        void setEnterStat(String newEnterStat) {
            this.setValueAt(newEnterStat, RE_COL);
        }

        /**
         * <p>[概 要] 業拡を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newGyokakuFlg 業拡
         */
        void setGyokakuFlg(String newGyokakuFlg) {
            this.setValueAt(newGyokakuFlg, GYOKAKU_COL);
        }

        /**
         * <p>[概 要] 初回発生日時を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newFirstGenDate 初回発生日時
         */
        void setFirstGenDate(String newFirstGenDate) {
            this.setValueAt(newFirstGenDate, POWER_FIRST_COL);
        }

        /**
         * <p>[概 要] 回数を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTeidenNum 回数
         */
        void setTeidenNum(String newTeidenNum) {
            this.setValueAt(newTeidenNum, KAISU_COL);
        }

        /**
         * <p>[概 要] 発生日時を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newLatestGetDate 発生日時
         */
        void setLatestGetDate(String newLatestGetDate) {
            this.setValueAt(newLatestGetDate, GENDATE_COL);
        }

        /**
         * <p>[概 要] 復旧日時を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newLatestRestDate 復旧日時
         */
        void setLatestRestDate(String newLatestRestDate) {
            this.setValueAt(newLatestRestDate, RESTDATE_COL);
        }

        /**
         * <p>[概 要] 経過時間を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newElapsed 経過時間
         */
        void setElapsed(String newElapsed) {
            this.setValueAt(newElapsed, ELAPSED_COL);
        }

        /**
         * <p>[概 要] 累積経過時間を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTotalTime 累積経過時間
         */
        void setTotalTime(String newTotalTime) {
            this.setValueAt(newTotalTime, TOTAL_COL);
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
         * @param newUntenImTm ENG状態/運転可能時間
         */
        void setUntenImTm(String newUntenImTm) {
            this.setValueAt(newUntenImTm, ENGOPTTIM_COL);
        }

        /**
         * <p>[概 要] 蓄電池放電残時間(-48V)・蓄電池放電残時間(その他)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDischgRemainder
         *      蓄電池放電残時間(-48V)＋改行＋蓄電池放電残時間(その他)
         */
        void setDischgRemainder(String newDischgRemainder) {
            this.setValueAt(newDischgRemainder, DISCHARTIM_COL);
        }

        /**
         * <p>[概 要] 特異情報を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v3_2-365 新規。</p>
         * @param newTokuiInfoFlg  特異情報有無フラグ
         */
        void setTokui(int newTokuiInfoFlg) {
            //特異情報が「有り」の場合は特異情報有アイコンを表示
            if (newTokuiInfoFlg == TokuiFlgConstants.FLG_ON) {
            	// IV-V1-2-1 変更開始
            	// this.setValueAt(IMAGE_ICON_TOKUI.getImage(), TOKUI_COL);
                this.setValueAt(IMAGE_ICON_TOKUI, TOKUI_COL);
            } else {
                // // CW32-0361SI 修正開始
                // //this.setValueAt("", TOKUI_COL);
                // this.setValueAt(IMAGE_ICON_SP.getImage(), TOKUI_COL);
                this.setValueAt(IMAGE_ICON_SP, TOKUI_COL);
                // // CW32-0361SI 修正終了
            	// IV-V1-2-1 変更終了
            }
        }
    }
}

/*
 * $Log: PowerfailMonitorRowGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
