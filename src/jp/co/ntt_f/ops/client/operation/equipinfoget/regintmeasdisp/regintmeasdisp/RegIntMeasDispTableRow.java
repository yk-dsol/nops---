package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
//IV-V1-2-1 追加行
import javax.swing.border.BevelBorder;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
//CWK2-0176PT 行追加
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// v3_1-99 削除行
//import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AlarmInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.CommTrblAlarmMSeriesBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
//CWK2-0075SP 追加開始
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipDetailInfoBO;
//CWK2-0075SP 追加終了
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipStatInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEquipInfo;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.MeasInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReTestBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasRedispReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.StrgbatNmInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SupplyInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SystemNumInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測表示テーブル行です。</p>
 * <p>[詳 細] 収容設備情報 <code>ReceptEquipInfoBO</code> を１グループの行で表現されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/2/8 CWK2-0219PT 対応。</p>
 * <p>[履 歴] 2006/03/30 CWK2-0176PT 対応。</p>
 * <p>[履 歴] 2006/04/18 伊藤正顕 CWK2-0023SP 対応。</p>
 * <p>[履 歴] 2006/04/26 伊藤正顕 CWK2-0075SP 対応。</p>
 * <p>[履 歴] 2006/05/09 伊藤正顕 CWK2-0192SI4 対応。</p>
 * <p>[履 歴] 2006/05/10 伊藤正顕 CWK2-0002FC 対応。</p>
 * <p>[履 歴] 2006/06/07 伊藤正顕 CWK2-0105PT2 対応。</p>
 * <p>[履 歴] 2006/07/04 伊藤正顕 CWK2-0243PT2 対応。</p>
 * <p>[履 歴] 2006/08/04 CWK2-0089MA 対応。</p>
 * <p>[履 歴] 2007/01/22 v2_2-14 変更</p>
 * <p>[履 歴] 2007/11/01 v3_1-99 変更</p>
 * <p>[履 歴] 2009/04/10 故障管理ID:0000587 対応</p>
 * <p>[履 歴] 2026/02/24 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/03/30 伊藤正顕 CWK2-0176PT 故障改修
 * @author 2006/04/18 伊藤正顕 CWK2-0023SP 故障改修
 * @author 2006/04/26 伊藤正顕 CWK2-0075SP 故障改修
 * @author 2006/05/09 伊藤正顕 CWK2-0192SI4 故障改修
 * @author 2006/05/10 伊藤正顕 CWK2-0002FC 故障改修
 * @author 2006/06/07 伊藤正顕 CWK2-0105PT2 故障改修
 * @author 2006/07/04 伊藤正顕 CWK2-0243PT2 故障改修
 * @author 2006/08/04 伊藤正顕 CWK2-0089MA 故障改修
 * @author 2007/01/22 重井 真 v2_2-14 変更
 * @author 2007/11/01 原口 雅則 v3_1-99 変更
 * @author 2009/04/10 原口 雅則 故障管理ID:0000587 故障対応
 * @author 2026/02/24 竹村 昇丸 IV-V1-2-1 変更
 */
final class RegIntMeasDispTableRow extends BaseTableRowGroup implements
    IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDispTableRow.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(RegIntMeasDispTableRow.class);

    //CWK2-0023SP 追加開始
    /**
     * 要求数上限エラーのメッセージ ID です。
     */
    private static final String REQUEST_LIMIT_ERROR = "CC01014";
    //CWK2-0023SP 追加終了

    /**
     * カラムヘッダサイズです。
     */
    static final int COLUMN_HEADER_SIZE = 4;

    /**
     * データ行のヘッダ行数です。
     */
    private static final int ALARM_MEAS_COLUMN_INDEX = 3;

    /**
     * 定間隔計測表示テーブル行のフラグ（「監視収容」の「Ｍ系異常」表示）を表します。
     */
    static final int FILTER_TRANS_STAT_M = 1 << 1;

    /**
     * 定間隔計測表示テーブル行のフラグ（「監視収容」の「試験中」表示）を表します。
     */
    static final int FILTER_TRANS_STAT_TEST = 1 << 2;

    /**
     * 定間隔計測表示テーブル行のフラグ（「監視収容」の「業務規制」表示）を表します。
     */
    static final int FILTER_TRANS_STAT_RGLT = 1 << 3;

    /**
     * 定間隔計測表示テーブル行のフラグ（「設備状態」の「警報マスク中」表示）を表します。
     */
    static final int FILTER_EQUIP_STAT_MASK = 1 << 4;

    /**
     * 定間隔計測表示テーブル行のフラグ（「設備状態」の「試験中」表示）を表します。
     */
    static final int FILTER_EQUIP_STAT_TEST = 1 << 5;

    /**
     * 定間隔計測表示テーブル行のフラグ（「設備状態」の「新設中」表示）を表します。
     */
    static final int FILTER_EQUIP_STAT_NEW = 1 << 6;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「蓄電池供給設備」対象）を表します。
     */
    static final int FILTER_STRGBAT_SUPPLY_EQUIP = 1 << 7;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「エンジン設備」対象）を表します。
     */
    static final int FILTER_ENG_EQUIP = 1 << 8;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「警報種別」「ＳＭＪ」対象）を表します。
     */
    static final int FILTER_ALARM_SMJ = 1 << 9;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「警報種別」「ＭＪ」対象）を表します。
     */
    static final int FILTER_ALARM_MJ = 1 << 10;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「警報種別」「通信異常」対象）を表します。
     */
    static final int FILTER_ALARM_COMM_TRBL = 1 << 11;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「警報種別」「停電」対象）を表します。
     */
    static final int FILTER_ALARM_POWERFAIL = 1 << 12;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「警報種別」「ＭＮ」対象）を表します。
     */
    static final int FILTER_ALARM_MN = 1 << 13;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「警報種別」「ＳＴ」対象）を表します。
     */
    static final int FILTER_ALARM_ST = 1 << 14;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「警報種別」「ＵＳ」対象）を表します。
     */
    static final int FILTER_ALARM_US = 1 << 15;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「警報種別」「ＤＩ」）を表します。
     */
    static final int FILTER_ALARM_DI = 1 << 16;

    /**
     * 定間隔計測表示テーブル行のフラグ（フィルタ項目「警報種別」「ＳＭＪ、
     * ＭＪ、通信異常、停電、ＭＮ、ＳＴ、ＵＳ、ＤＩ以外」対象）を表します。
     */
    static final int FILTER_ALARM_OTHERS = 1 << 17;

    /**
     * 定間隔計測表示テーブルセルのフラグ（警報情報のテーブルのセル）を表します。
     */
    static final int FILTER_ALARM = 1 << 18;

    /**
     * 定間隔計測表示テーブルセルのフラグ（計測値情報のテーブルのセル）を表します。
     */
    static final int FILTER_MEAS = 1 << 19;

    /**
     * 定間隔計測表示テーブルセルのフラグ（蓄電池名称情報のテーブルのセル）を表します。
     */
    static final int FILTER_STRGBAT_NM = 1 << 20;

    /**
     * データ行のヘッダ行数です。
     */
    private static final int ROW_HEADER_SIZE = 3;

    /**
     * 表示ボタンのテキスト（行を隠す「現在は詳細を表示していることを示す」）です。
     */
    private static final String TEXT_HIDE = "▲";

    /**
     * 表示ボタンのテキスト（行を表示する「現在は詳細を隠していることを示す」）です。
     */
    private static final String TEXT_SHOW = "▼";

    /**
     * 警報情報・計測情報のセルアイテムのリストです。
     */
    private ArrayList alarmCellItems = new ArrayList(10);

    /**
     * 表示行数です。
     */
    private int row = 0;

    /**
     * ボタンです。
     */
    private BaseButton button;

    /**
     * フィルタ属性です。
     * 00000000000000000000 (10 進数の 0 ) のときは全てのフラグが無い状態です。
     * 11111111111111111111 (10 進数の 1 + 2 + 4 + 8 + 16 + .. = 2097151 )のときは全てのフラグがある状態です。
     */
    private int filterAttribute = 0;

    /**
     * <p>[概 要] フィルタ属性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタ属性
     */
    public int getFilterAttribute() {

        return filterAttribute;
    }

    /**
     * 収容設備情報です。
     */
    private ReceptEquipInfoBO receptEquipInfoBO;

    /**
     * 定間隔計測表示画面です。
     */
    private final RegIntMeasDispCL regIntMeasDispCL;

    /**
     * Ｂ系収容無です。
     */
    private boolean isNoBSeries;

    //CWK2-0192SI4 追加開始
    /**
     * 詳細行の非表示リストです。
     */
    private List buttonHiddenRowList = null;
    //CWK2-0192SI4 追加終了

    //v2_2-14 追加開始
    /**
     * セル背景色です。
     */
    private Color cellBgColor = null;
    //v2_2-14 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     */
    private RegIntMeasDispTableRow(RegIntMeasDispCL newRegIntMeasDispCL) {

        super(COLUMN_HEADER_SIZE);
        regIntMeasDispCL = newRegIntMeasDispCL;
        // ヘッダ行の領域を確保する。
        for (int i = 0; i < ROW_HEADER_SIZE; i++) {
            BaseTableRow tableRow = createTableRow();
            if (i == 0) {
                setBorderTop(tableRow);
            }
            this.addTableRow(tableRow);
        }
    }

    /**
     * <p>[概 要] 詳細行の非表示リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0192SI4対応により追加。</p>
     * @return 詳細行の非表示リスト
     */
    List getButtonHiddenRowList() {

        return buttonHiddenRowList;
    }

    /**
     * <p>[概 要] 詳細行の非表示リストをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void clearButtonHiddenRowList() {

        if (buttonHiddenRowList != null) {
            buttonHiddenRowList.clear();
        }

    }

    /**
     * <p>[概 要] 収容設備情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容設備情報
     */
    ReceptEquipInfoBO getReceptEquipInfoBO() {

        return receptEquipInfoBO;
    }

    /**
     * <p>[概 要] 行グループのヘッダ行以下の詳細行を表示変更フラグ沿った表示状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hide 表示変更フラグ
     */
    void setDetailHidden(boolean hide) {

        // BaseTable table = this.regIntMeasDispCL.getVisibleTable();
        // //IV-V1-2-1 修正開始
        // //BaseTableDataModel dataSource = (BaseTableDataModel) table
        // //    .getDataSource();
        // BaseTableDataModel dataSource = (BaseTableDataModel) 
        //     table.getBaseTableDataModel();
        // //IV-V1-2-1 修正終了

        // //CWK2-0192SI4 追加開始
        // buttonHiddenRowList = new ArrayList();
        // //CWK2-0192SI4 追加終了

        // //IV-V1-2-1 修正開始
        // //int dataIndex = dataSource.getDataRowIndex(this);
        // int dataIndex = dataSource.getRowIndex(this);
        // //IV-V1-2-1 修正終了
        // int groupRowCount = super.getGroupRowCount();
        // for (int i = 0; i < groupRowCount; i++) {
        //     IBaseTableRow rowTmp = this.getTableRow(i);
        //     //IV-V1-2-1 追加行
        //     IBaseTableRowGroup rowGroup = rowTmp.getTableRowGroup();
        //     if (i < ROW_HEADER_SIZE) {
        //         // 情報のヘッダ部は常に表示させる
        //         rowTmp.setHidden(false);
        //         if (-1 < dataIndex) {
        //         	//IV-V1-2-1 修正行
        //             //table.setRowHidden(dataIndex, false);
        //             table.setRowHidden(dataIndex, false, rowGroup, rowTmp);
        //             dataIndex++;
        //         }
        //     } else if (i < row) {
        //         //CWK2-0192SI4 追加開始
        //         buttonHiddenRowList.add(new Integer(i));
        //         //CWK2-0192SI4 追加終了

        //         rowTmp.setHidden(hide);
        //         if (-1 < dataIndex) {
        //         	//IV-V1-2-1 修正行
        //             //table.setRowHidden(dataIndex, hide);
        //             table.setRowHidden(dataIndex, hide, rowGroup, rowTmp);
        //             dataIndex++;
        //         }
        //     } else {
        //         rowTmp.setHidden(true);
        //         if (-1 < dataIndex) {
        //         	//IV-V1-2-1 修正行
        //             //table.setRowHidden(dataIndex, true);
        //             table.setRowHidden(dataIndex, true, rowGroup, rowTmp);
        //             dataIndex++;
        //         }
        //     }
        // }

        // if (button != null) {
        //     if (hide) {
        //         button.setText(TEXT_SHOW);
        //     } else {
        //         button.setText(TEXT_HIDE);
        //     }
        // }
        BaseTable viewTable = this.regIntMeasDispCL.getVisibleTable();

        regIntMeasDispCL.clearSelectionRow(viewTable);
        if(this.getGroupRowCount()>=4) {
        boolean hidden = this.getTableRow(3).isHidden();

            int rowCount = this.getGroupRowCount();

            // 詳細行があるとき。
            if (4 <= rowCount) {

                //if (!hidden) {
                if (hide) {
                    button.setText("▲");
                } else {
                    button.setText("▼");
                }

                //BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
                BaseTableDataModel model = (BaseTableDataModel) viewTable.getBaseTableDataModel();
                //int viewRowIndex = view.getViewRowIndex(group);
                int viewRowIndex = viewTable.getRowIndexView(this);

                if (0 <= viewRowIndex) {
                    if (hidden && hide) {
                        for (int i = 3; i < rowCount; i++) {
                            int index = viewRowIndex + i;
                            IBaseTableRow tablerow = this.getTableRow(i);
                            if (i == (3 - 1)) {
                                setVisibleBorder(viewTable, this, i);
                            }
                            IBaseTableRowGroup rowGroup = tablerow.getTableRowGroup();
                            tablerow.setHidden(!hidden);
                            viewTable.setRowHidden(index, !hidden, rowGroup, tablerow);
                        }
                    } else if (!hidden && !hide) {
                        for (int i = (rowCount - 1); i >= 3; i--) {
                            int index = viewRowIndex + i;
                            //IBaseTableRow tablerow = group.getTableRow(i);
                            IBaseTableRow tablerow = this.getTableRow(i);
                            if (i == (3 - 1)) {
                                setVisibleBorder(viewTable, this, i);
                            }
                            //IBaseTableRow tablerow = model.getTableRow(index);
                            IBaseTableRowGroup rowGroup = tablerow.getTableRowGroup();
                            tablerow.setHidden(!hidden);
                            viewTable.setRowHidden(index, !hidden, rowGroup, tablerow);
                        }
                    }

                    
                    //setVisibleBorder(viewTable, this, 3);
                }
            }
        }
    }

        /**
     * <p>[概 要] 行グループのヘッダ行以下の詳細行を表示変更フラグ沿った表示状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hide 表示変更フラグ
     */
    void setDetailGroupHidden() {
        BaseTable viewTable = this.regIntMeasDispCL.getVisibleTable();

        regIntMeasDispCL.clearSelectionRow(viewTable);
        if(this.getGroupRowCount()>=4) {
        boolean hidden = this.getTableRow(3).isHidden();

            int rowCount = this.getGroupRowCount();

            // 詳細行があるとき。
            if (4 <= rowCount) {

                //if (!hidden) {
                if (hidden) {
                    button.setText("▲");
                } else {
                    button.setText("▼");
                }

                int viewRowIndex = viewTable.getRowIndexView(this);

                if (0 <= viewRowIndex) {
                    if (hidden) {
                        for (int i = 3; i < rowCount; i++) {
                            int index = viewRowIndex + i;
                            IBaseTableRow tablerow = this.getTableRow(i);
                            if (i == (3 - 1)) {
                                setVisibleBorder(viewTable, this, i);
                            }
                            IBaseTableRowGroup rowGroup = tablerow.getTableRowGroup();
                            tablerow.setHidden(!hidden);
                            viewTable.setRowHidden(index, !hidden, rowGroup, tablerow);
                        }
                    } else {
                        for (int i = (rowCount - 1); i >= 3; i--) {
                            int index = viewRowIndex + i;
                            IBaseTableRow tablerow = this.getTableRow(i);
                            if (i == (3 - 1)) {
                                setVisibleBorder(viewTable, this, i);
                            }
                            IBaseTableRowGroup rowGroup = tablerow.getTableRowGroup();
                            tablerow.setHidden(!hidden);
                            viewTable.setRowHidden(index, !hidden, rowGroup, tablerow);
                        }
                    }

                    
                    //setVisibleBorder(viewTable, this, 3);
                }
            }
        }
    }

    /**
     * <p>[概 要] 行グループのヘッダ行以下の詳細行を表示変更フラグに沿った表示状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/04/08 故障管理ID:0000587 対応により追加。</p>
     * @param hide 表示変更フラグ
     * @param table 操作対象のテーブル
     */
    void setDetailHidden(boolean hide, BaseTable table) {

        //IV-V1-2-1 修正開始
        //BaseTableDataModel dataSource = (BaseTableDataModel) table
        //    .getDataSource();
        // BaseTableDataModel dataSource = (BaseTableDataModel) 
        //     table.getBaseTableDataModel();
        // //IV-V1-2-1 修正終了

        // buttonHiddenRowList = new ArrayList();

        // //IV-V1-2-1 修正行
        // //int dataIndex = dataSource.getDataRowIndex(this);
        // int dataIndex = dataSource.getRowIndex(this);
        // int groupRowCount = super.getGroupRowCount();
        // for (int i = 0; i < groupRowCount; i++) {
        //     IBaseTableRow rowTmp = this.getTableRow(i);
        //     //IV-V1-2-1 追加行
        //     IBaseTableRowGroup rowGroup = rowTmp.getTableRowGroup();
        //     if (i < ROW_HEADER_SIZE) {
        //         // 情報のヘッダ部は常に表示させる
        //         rowTmp.setHidden(false);
        //         if (-1 < dataIndex) {
        //         	//IV-V1-2-1 修正行
        //             //table.setRowHidden(dataIndex, false);
        //             table.setRowHidden(dataIndex, false, rowGroup, rowTmp);
        //             dataIndex++;
        //         }
        //     } else if (i < row) {
        //         buttonHiddenRowList.add(new Integer(i));
        //         rowTmp.setHidden(hide);
        //         if (-1 < dataIndex) {
        //         	//IV-V1-2-1 修正行
        //             //table.setRowHidden(dataIndex, hide);
        //             table.setRowHidden(dataIndex, hide, rowGroup, rowTmp);
        //             dataIndex++;
        //         }
        //     } else {
        //         rowTmp.setHidden(true);
        //         if (-1 < dataIndex) {
        //         	//IV-V1-2-1 修正行
        //             //table.setRowHidden(dataIndex, true);
        //             table.setRowHidden(dataIndex, true, rowGroup, rowTmp);
        //             dataIndex++;
        //         }
        //     }
        // }

        // if (button != null) {
        //     if (hide) {
        //         button.setText(TEXT_SHOW);
        //     } else {
        //         button.setText(TEXT_HIDE);
        //     }
        // }

        regIntMeasDispCL.clearSelectionRow(table);
        boolean hidden = this.getTableRow(3).isHidden();

            int rowCount = this.getGroupRowCount();

            // 詳細行があるとき。
            if (4 <= rowCount) {

                //if (!hidden) {
                if (hidden) {
                    button.setText("▲");
                } else {
                    button.setText("▼");
                }

                //BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
                BaseTableDataModel model = (BaseTableDataModel) table.getBaseTableDataModel();
                //int viewRowIndex = view.getViewRowIndex(group);
                int viewRowIndex = table.getRowIndexView(this);

                if (0 <= viewRowIndex) {
                    if (hidden) {
                        for (int i = 3; i < rowCount; i++) {
                            int index = viewRowIndex + i;
                            IBaseTableRow tablerow = this.getTableRow(i);
                            if (i == 2) {
                                setVisibleBorder(table, this, i);
                            }
                            IBaseTableRowGroup rowGroup = tablerow.getTableRowGroup();
                            tablerow.setHidden(!hidden);
                            table.setRowHidden(index, !hidden, rowGroup, tablerow);
                        }
                    } else {
                        for (int i = (rowCount - 1); i >= 3; i--) {
                            int index = viewRowIndex + i;
                            //IBaseTableRow tablerow = group.getTableRow(i);
                            IBaseTableRow tablerow = this.getTableRow(i);
                            if (i == 2) {
                                setVisibleBorder(table, this, i);
                            }
                            //IBaseTableRow tablerow = model.getTableRow(index);
                            IBaseTableRowGroup rowGroup = tablerow.getTableRowGroup();
                            tablerow.setHidden(!hidden);
                            table.setRowHidden(index, !hidden, rowGroup, tablerow);
                        }
                    }
                    //setVisibleBorder(viewTable, this, 3);
                }
            }
    }

    /**
     * <p>[概 要] 行グループの行すべてを表示変更フラグに沿った表示状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hide 表示変更フラグ
     */
    void setRowGroupHide(boolean hide) {

        // if (!hide) {
        //     // この行を表示状態で表示します
        //     this.setDetailHidden(this.isDetailHidden());
        // } else {
        //     // この行を全て隠します
        //     BaseTable table = this.regIntMeasDispCL.getVisibleTable();
        //     BaseTableDataModel dataSource = (BaseTableDataModel) table
        //         .getDataSource();
        //     int dataIndex = dataSource.getDataRowIndex(this);
        //     final int rowCount = this.getGroupRowCount();
        //     for (int i = 0; i < rowCount; i++) {
        //         IBaseTableRow rowTmp = this.getTableRow(i);
        //         rowTmp.setHidden(hide);
        //         if (-1 < dataIndex) {
        //             table.setRowHidden(dataIndex, hide);
        //             dataIndex++;
        //         }
        //     }
        // }

        BaseTable table = this.regIntMeasDispCL.getVisibleTable();

        int row = this.getGroupRowCount();
        if (hide) {
            for (int i = 0; i < row; i++) {

                int index = table.getRowIndexView(this);
                IBaseTableRow tableRow = this.getTableRow(i);

                if (!tableRow.isHidden()) {
                    tableRow.setHidden(true);
                    table.setRowFilter(index, tableRow.isHidden(), this, tableRow);
                }
            }
        } else {
            for(int i = 0; i < row; i ++) {
                int index = table.getRowIndex(this) + i;
                IBaseTableRow tableRow = this.getTableRow(i);
          
                if(tableRow.isHidden()) {
                    tableRow.setHidden(false);
                    table.setRowFilter(index, tableRow.isHidden(), this, tableRow);
                    this.setDetailHidden(this.isDetailHidden());
                }
            }
        }

    }

    /**
     * <p>[概 要] 定間隔計測表示画面の表示情報フィルタ条件でフィルタを掛けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarm 警報チェックボックスの選択状態
     * @param measValue 計測値チェックボックスの選択状態
     * @param strgbatNm 蓄電池名称チェックボックスの選択状態
     */
    void filter(boolean alarm, boolean measValue, boolean strgbatNm) {

        if (FilterObject.debug && MHH.isDebug()) {
            MHH.debug("この行の状態["
                + StringUtil.leftPadding(Integer.toString(this.filterAttribute,
                    2), "0", 20) + "]");
        }

        this.row = 0;

        boolean measInfoFlag = false;
        boolean engEquipFlag = false;
        boolean strgbatFlag = false;

        IBaseTableRow tableRow = null;
        AlarmMeasCellItem cell = null;
        for (Iterator i = alarmCellItems.iterator(); i.hasNext();) {

            AlarmMeasCellItem newCell = (AlarmMeasCellItem) i.next();
            if (cell != null) {
                if (cell.getFilterAttribute() != newCell.getFilterAttribute()) {
                    if (measInfoFlag) {
                        setAlarmMeasBorderBottom(tableRow);
                        measInfoFlag = false;
                    }
                    if (engEquipFlag) {
                        setAlarmMeasBorderBottom(tableRow);
                        engEquipFlag = false;
                    }
                }
            }
            cell = newCell;
            if (alarm && ((cell.getFilterAttribute() & FILTER_ALARM) != 0)) {

                tableRow = super.getTableRow(row);
                tableRow.setValueAt(cell.getValue(), ALARM_MEAS_COLUMN_INDEX);
                tableRow.setCellStyleAt(cell.getCellStyle(),
                    ALARM_MEAS_COLUMN_INDEX);
                row++;
                continue;
            }
            if (measValue && ((cell.getFilterAttribute() & FILTER_MEAS) != 0)) {

                tableRow = super.getTableRow(row);
                tableRow.setValueAt(cell.getValue(), ALARM_MEAS_COLUMN_INDEX);
                tableRow.setCellStyleAt(cell.getCellStyle(),
                    ALARM_MEAS_COLUMN_INDEX);
                if (measInfoFlag) {
                    clearAlarmMeasBorderTop(tableRow);
                } else {
                    setAlarmMeasBorderTop(tableRow);
                    measInfoFlag = true;
                }
                clearAlarmMeasBorderBottom(tableRow);
                row++;
                continue;
            }
            if (((cell.getFilterAttribute() & FILTER_ENG_EQUIP) != 0)) {

                tableRow = super.getTableRow(row);
                tableRow.setValueAt(cell.getValue(), ALARM_MEAS_COLUMN_INDEX);
                tableRow.setCellStyleAt(cell.getCellStyle(),
                    ALARM_MEAS_COLUMN_INDEX);
                if (engEquipFlag) {
                    clearAlarmMeasBorderTop(tableRow);
                } else {
                    setAlarmMeasBorderTop(tableRow);
                    engEquipFlag = true;
                }
                clearAlarmMeasBorderBottom(tableRow);
                row++;
                continue;
            }
            if (((cell.getFilterAttribute() & FILTER_STRGBAT_SUPPLY_EQUIP) != 0)) {

                tableRow = super.getTableRow(row);
                tableRow.setValueAt(cell.getValue(), ALARM_MEAS_COLUMN_INDEX);
                tableRow.setCellStyleAt(cell.getCellStyle(),
                    ALARM_MEAS_COLUMN_INDEX);
                if (strgbatFlag) {
                    clearAlarmMeasBorderTop(tableRow);
                } else {
                    setAlarmMeasBorderTop(tableRow);
                    strgbatFlag = true;
                }
                clearAlarmMeasBorderBottom(tableRow);
                row++;
                continue;
            }
            if (strgbatNm
                && ((cell.getFilterAttribute() & FILTER_STRGBAT_NM) != 0)) {

                tableRow = super.getTableRow(row);
                tableRow.setValueAt(cell.getValue(), ALARM_MEAS_COLUMN_INDEX);
                tableRow.setCellStyleAt(cell.getCellStyle(),
                    ALARM_MEAS_COLUMN_INDEX);
                if (strgbatFlag) {
                    clearAlarmMeasBorderTop(tableRow);
                } else {
                    setAlarmMeasBorderTop(tableRow);
                    strgbatFlag = true;
                }
                clearAlarmMeasBorderBottom(tableRow);
                row++;
            }
        }
        if (tableRow != null && ROW_HEADER_SIZE <= row) {
            setAlarmMeasBorderBottom(tableRow);
        }
        if (row < ROW_HEADER_SIZE) {
            for (int i = row; i < ROW_HEADER_SIZE; i++) {

                tableRow = super.getTableRow(i);
                tableRow.setValueAt(null, ALARM_MEAS_COLUMN_INDEX);
                BaseCellStyle cellStyle = createCellStyle(ALARM_MEAS_COLUMN_INDEX);
                //IV-V1-2-1 追加行
                MyBevelBorder cellBorder = null;
                if (i == 0) {
                	//IV-V1-2-1 修正開始
                    //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
                    //    | JCTableEnum.BORDERSIDE_TOP);
                    cellBorder = new MyBevelBorder(BevelBorder.LOWERED,true, cellStyle.getBorder().isLeftDrawFlag(),
                        cellStyle.getBorder().isBottomDrawFlag(), cellStyle.getBorder().isRightDrawFlag());
                    cellStyle.setBorder(cellBorder);
                    //IV-V1-2-1 修正終了
                } else if (i == (ROW_HEADER_SIZE - 1)) {
                	//IV-V1-2-1 修正開始
                    //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
                    //    | JCTableEnum.BORDERSIDE_BOTTOM);
                    cellBorder = new MyBevelBorder(BevelBorder.LOWERED, cellStyle.getBorder().isTopDrawFlag(),
                        cellStyle.getBorder().isLeftDrawFlag(), true, cellStyle.getBorder().isRightDrawFlag());
                    cellStyle.setBorder(cellBorder);
                    //IV-V1-2-1 修正終了
                }
                //v2_2-14 追加行
                cellStyle.setBackground(cellBgColor);
                tableRow.setCellStyleAt(cellStyle, ALARM_MEAS_COLUMN_INDEX);
            }
            row = ROW_HEADER_SIZE;
        }
        if (row <= ROW_HEADER_SIZE) {
            // ヘッダ行数以下のときはボタンを隠す
            if (button != null) {
                button.setVisible(false);
            }
        } else if (ROW_HEADER_SIZE < row) {
            // ヘッダ行数以上になるときはボタンを表示
            if (button != null) {
                button.setVisible(true);
            }
        }
    }

    /**
     * <p>[概 要] このグループが所属している汎用テーブルデータモデルを返します。</p>
     * <p>[詳 細] 必ず null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null
     */
    public BaseTableDataModel getBaseTableDataModel() {
        return null;
    }

    /**
     * <p>[概 要] 指定した装置ＩＤと一致する階層区分の装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param classType 階層区分
     * @param divId 装置ＩＤ
     * @return 装置情報
     */
    private EquipInfoBO getEquipInfoBO(int classType, String divId) {

        if (divId == null) {
            return null;
        }
        switch (classType) {
        case IEquipInfo.CLASS_TYPE_CENTER_DIV:
            // センタ接続装置
            EquipInfoBO centerConnectEquipInfo = receptEquipInfoBO
                .getCenterConnectEquipInfoBO();
            if (centerConnectEquipInfo != null
                && centerConnectEquipInfo.getDivId() != null) {
                if (centerConnectEquipInfo.getDivId().equals(divId)) {
                    return centerConnectEquipInfo;
                }
            }
            break;
        case IEquipInfo.CLASS_TYPE_INFO_DIV:
            // 情報転送装置情報
            EquipInfoBO infoTransEquipInfoBO = receptEquipInfoBO
                .getInfoTransEquipInfoBO();
            if (infoTransEquipInfoBO != null
                && infoTransEquipInfoBO.getDivId() != null) {
                if (infoTransEquipInfoBO.getDivId().equals(divId)) {
                    return infoTransEquipInfoBO;
                }
            }
            break;
        case IEquipInfo.CLASS_TYPE_UNIT_DIV:
            // 情報転送装置ユニット情報
            EquipInfoBO infoTransEquipUnitInfoBO = receptEquipInfoBO
                .getInfoTransEquipUnitInfoBO();
            if (infoTransEquipUnitInfoBO != null
                && infoTransEquipUnitInfoBO.getDivId() != null) {
                if (infoTransEquipUnitInfoBO.getDivId().equals(divId)) {
                    return infoTransEquipUnitInfoBO;
                }
            }
            break;
        case IEquipInfo.CLASS_TYPE_MONITOR_DIV:
            // 監視装置情報
            EquipInfoBO monitorEquipInfoBO = receptEquipInfoBO
                .getMonitorEquipInfoBO();
            if (monitorEquipInfoBO != null
                && monitorEquipInfoBO.getDivId() != null) {
                if (monitorEquipInfoBO.getDivId().equals(divId)) {
                    return monitorEquipInfoBO;
                }
            }
            break;
        case IEquipInfo.CLASS_TYPE_RE:
            // 簡易ＲＥ情報
            EquipInfoBO bkupREInfoBO = receptEquipInfoBO.getBkupREInfoBO();
            if (bkupREInfoBO != null && bkupREInfoBO.getDivId() != null) {
                if (bkupREInfoBO.getDivId().equals(divId)) {
                    return bkupREInfoBO;
                }
            }
            break;
        default:
            break;
        }
        return null;
    }

    /**
     * <p>[概 要] 現在の詳細行表示状態のフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 隠しているなら true 表示しているなら false
     */
    boolean isDetailHidden() {

        if (button != null) {
            return TEXT_SHOW.equals(button.getText());
        }
        return true;
    }

    /**
     * <p>[概 要] 定間隔計測表示テーブル行の「警報情報・計測情報」列の警報情報を
     * 「警報情報」から作成し設定します。</p>
     * <p>[詳 細] この情報は「画面フィルタ項目」パネルによる警報項目のフィルタ対象です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfoBO 警報情報
     */
    private void setAlarmInfo(AlarmInfoBO[] alarmInfoBO) {

        if (alarmInfoBO == null
            && receptEquipInfoBO.getDispEquipInfoBO() != null
            && receptEquipInfoBO.getDispEquipInfoBO().getDivId() != null) {
            return;
        }
        String divId = receptEquipInfoBO.getDispEquipInfoBO().getDivId();
        // 警報情報を作成し設定
        int length = alarmInfoBO.length;
        for (int i = 0; i < length; i++) {

            if (divId.equals(alarmInfoBO[i].getDivId())) {
                // 警報情報がヒット

                filterAttribute |= FILTER_ALARM;
                alarmInfoList.add(alarmInfoBO[i]);
                Color foregroundColor;
                Color backgroundColor;
                // 警報種別CDを判定し色を決定
                switch (alarmInfoBO[i].getKeihousbtCd()) {
                case KeihouSbtCdConstants.SMJ:
                    this.filterAttribute |= FILTER_ALARM_SMJ;
                    // SMJ
                    backgroundColor = ScreenColorConstants.BACK_SMJ;
                    foregroundColor = ScreenColorConstants.CHAR_SMJ;
                    break;
                case KeihouSbtCdConstants.MJ:
                    this.filterAttribute |= FILTER_ALARM_MJ;
                    // MJ
                    backgroundColor = ScreenColorConstants.BACK_MJ;
                    foregroundColor = ScreenColorConstants.CHAR_MJ;
                    break;
                case KeihouSbtCdConstants.COMM_TROUBLE:
                    this.filterAttribute |= FILTER_ALARM_COMM_TRBL;
                    // 通信異常警報
                    backgroundColor = ScreenColorConstants.BACK_COMM_TRBL;
                    foregroundColor = ScreenColorConstants.CHAR_COMM_TRBL;
                    break;
                case KeihouSbtCdConstants.POWER_FAILURE:
                    this.filterAttribute |= FILTER_ALARM_POWERFAIL;
                    // 停電警報
                    backgroundColor = ScreenColorConstants.BACK_POWERFAIL;
                    foregroundColor = ScreenColorConstants.CHAR_POWERFAIL;
                    break;
                case KeihouSbtCdConstants.MN:
                    this.filterAttribute |= FILTER_ALARM_MN;
                    // MN
                    backgroundColor = ScreenColorConstants.BACK_MN;
                    foregroundColor = ScreenColorConstants.CHAR_MN;
                    break;
                case KeihouSbtCdConstants.ST:
                    this.filterAttribute |= FILTER_ALARM_ST;
                    // ST
                    backgroundColor = ScreenColorConstants.BACK_ST;
                    foregroundColor = ScreenColorConstants.CHAR_ST;
                    break;
                case KeihouSbtCdConstants.DI:
                    this.filterAttribute |= FILTER_ALARM_DI;
                    // DI
                    backgroundColor = ScreenColorConstants.BACK_DI;
                    foregroundColor = ScreenColorConstants.CHAR_DI;
                    break;
                case KeihouSbtCdConstants.US:
                    this.filterAttribute |= FILTER_ALARM_US;
                    // US
                    backgroundColor = ScreenColorConstants.BACK_US;
                    foregroundColor = ScreenColorConstants.CHAR_US;
                    break;
                case KeihouSbtCdConstants.OTHERS:
                    // falls through
                default:
                    this.filterAttribute |= FILTER_ALARM_OTHERS;
                    // その他, default
                    backgroundColor = ScreenColorConstants.BACK_OTHER;
                    foregroundColor = ScreenColorConstants.CHAR_OTHER;
                    break;
                }
                // 警報情報１行目
                AlarmMeasCellItem cellitem1 = new AlarmMeasCellItem(
                    FILTER_ALARM);

                StringBuffer alarm1 = new StringBuffer();
                // 警報種別名称
                if (alarmInfoBO[i].getKeihousbtNm() == null) {
                    alarm1.append("？？？？");
                } else {
                    String keihousbtNm = StringUtil.rightPadding(alarmInfoBO[i]
                        .getKeihousbtNm(), " ", 8);
                    alarm1.append(keihousbtNm);
                }
                alarm1.append(" ");

                // 警報内容名称
                if (alarmInfoBO[i].getKeihouNm() == null) {
                    alarm1.append("？？？？？？？？？？？？？？？");
                } else {
                    String keihouNm = StringUtil.rightPadding(alarmInfoBO[i]
                        .getKeihouNm(), " ", 30);
                    alarm1.append(keihouNm);
                }

                alarm1.append(" ");

                // 警報発生日時
                if (alarmInfoBO[i].getKhatuDt() != null) {
                    String time = "";
                    if (alarmInfoBO[i].getKeihodtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {

                        // 警報日時識別が初期値の場合
                        time = "("
                            + TextHelper
                                .formatDate(alarmInfoBO[i].getKhatuDt()) + ")";

                    } else {

                        time = TextHelper.formatDate(alarmInfoBO[i]
                            .getKhatuDt());
                    }
                    alarm1.append(time);
                }

                BaseCellStyle cellStyle = createCellStyle(ALARM_MEAS_COLUMN_INDEX);
                //IV-V1-2-1 修正開始
                MyBevelBorder cellBorder = null;
                //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
                //    | JCTableEnum.BORDERSIDE_TOP);
                cellBorder = new MyBevelBorder(BevelBorder.LOWERED,true, cellStyle.getBorder().isLeftDrawFlag(),
                    cellStyle.getBorder().isBottomDrawFlag(), cellStyle.getBorder().isRightDrawFlag());
                cellStyle.setBorder(cellBorder);
                //IV-V1-2-1 修正終了
                cellStyle.setForeground(foregroundColor);
                cellStyle.setBackground(backgroundColor);

                cellitem1.setCellStyle(cellStyle);
                cellitem1.setValue(alarm1.toString());
                alarmCellItems.add(cellitem1);

                if (alarmInfoBO[i].getKyoyuFlg() == KyoyuFlgConstants.EXIST
                    || alarmInfoBO[i].getTaioubunruiCd() != NullValueConstants.INT_NULL) {
                    // 共有フラグが（共有あり）か, 対応分類ＣＤが（未設定）以外の場合

                    // 警報情報２行目
                    AlarmMeasCellItem cellitem2 = null;
                    StringBuffer alarm2 = new StringBuffer();

                    if (alarmInfoBO[i].getKyoyuFlg() == KyoyuFlgConstants.EXIST
                        || alarmInfoBO[i].getKyoyuFlg() == KyoyuFlgConstants.NONE) {
                        String kyoyuFlgNm = StringUtil.rightPadding(
                            alarmInfoBO[i].getKyoyuFlgNm(), " ", 8);
                        alarm2.append(kyoyuFlgNm);

                    } else {
                        alarm2.append("？？？？");
                    }
                    alarm2.append(" ");
                    // 対応分類名称
                    //CWK2-0089MA 削除開始
//                    if (alarmInfoBO[i].getTaioubunruiCd() == NullValueConstants.INT_NULL) {
//                        // 対応分類が null の場合
//
//                        if (0 < alarm2.length()) {
//                            alarm2.append("－");
//                            cellitem2 = new AlarmMeasCellItem(FILTER_ALARM);
//                        }
//                    } else {
                    //CWK2-0089MA 削除終了
                        alarm2.append(alarmInfoBO[i].getTaioubunruiNm());
                        cellitem2 = new AlarmMeasCellItem(FILTER_ALARM);
                    //CWK2-0089MA 削除開始
//                    }
                    //CWK2-0089MA 削除終了

                    cellStyle = createCellStyle(ALARM_MEAS_COLUMN_INDEX);
                    cellStyle.setForeground(foregroundColor);
                    cellStyle.setBackground(backgroundColor);

                    cellitem2.setCellStyle(cellStyle);
                    cellitem2.setValue(alarm2.toString());
                    alarmCellItems.add(cellitem2);
                }

                // 警報情報３行目
                switch (alarmInfoBO[i].getKeihoSibtCd()) {
                case KeihoSibtCdConstants.MEAS_THRESHOLD:
                    // falls through
                case KeihoSibtCdConstants.TIME_THRESHOLD:
                    // しきい値警報の場合
                    StringBuffer alarm3 = new StringBuffer();
                    alarm3.append("　　　　");

                    alarm3.append(" ");

                    // 検出値／設定値名称

                    String setteisbtNm = StringUtil.rightPadding(alarmInfoBO[i]
                        .getSetteisbtNm(), " ", 20);
                    alarm3.append(setteisbtNm);

                    alarm3.append(" ");

                    // 検出値／設定値
                    String s = TextHelper.createAlarmInfo(receptEquipInfoBO
                        .getDispEquipInfoBO(), alarmInfoBO[i]);

                    alarm3.append(s);

                    AlarmMeasCellItem cellitem3 = new AlarmMeasCellItem(
                        FILTER_ALARM);
                    cellStyle = createCellStyle(ALARM_MEAS_COLUMN_INDEX);
                    cellStyle.setForeground(foregroundColor);
                    cellStyle.setBackground(backgroundColor);
                    cellitem3.setCellStyle(cellStyle);
                    cellitem3.setValue(alarm3.toString());
                    alarmCellItems.add(cellitem3);
                    break;

                default:
                    break;
                }

                if (cellStyle != null) {
                	//IV-V1-2-1 修正開始
                    //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
                    //    | JCTableEnum.BORDERSIDE_BOTTOM);
                    cellBorder = new MyBevelBorder(BevelBorder.LOWERED,cellStyle.getBorder().isTopDrawFlag(), 
                        cellStyle.getBorder().isLeftDrawFlag(),true, cellStyle.getBorder().isRightDrawFlag());
                    cellStyle.setBorder(cellBorder);
                    //IV-V1-2-1 修正終了
                }
            }
        }
    }

    /**
     * <p>[概 要] 警報情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報リスト
     */
    public ArrayList getAlarmInfoList() {

        return alarmInfoList;
    }

    /**
     * <p>[概 要] 「警報情報。計測情報」列のセル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setAlarmMeasCellInfo() {

        int size = alarmCellItems.size();
        int rowcount = super.getGroupRowCount();
        for (int i = rowcount; i < size; i++) {
            super.addTableRow(createTableRow());
        }
        rowcount = super.getGroupRowCount();
        if (ROW_HEADER_SIZE < rowcount) {
            // ヘッダサイズより詳細行が多くなった場合

            ActionListener al = new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    //setDetailHidden(!isDetailHidden());
                    setDetailGroupHidden();
                }
            };

            button = createButton(al, TEXT_SHOW);
            this.getTableRow(0).setValueAt(button, 1);
        }

        setBorderBottom(super.getTableRow(rowcount - 1));
    }

    /**
     * <p>[概 要] 定間隔計測表示テーブル行の「フロア・監視収容」の
     * 情報転送装置の状態（2～3行目）を「共有警報・ビル状態情報」から作成し設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param textHelper 画面表示形式の文字列作成
     * @param commTrblAlarmMSeriesBO 通信異常警報（Ｍ系）情報
     * @param reTestBO ＲＥ試験中情報
     */
    private void setComAlarmBillInfo(TextHelper textHelper,
        CommTrblAlarmMSeriesBO[] commTrblAlarmMSeriesBO, ReTestBO[] reTestBO) {

        //v2_2-14 追加行
        Color fgColor = ScreenColorConstants.CHAR_TEST;

        // Ｍ系異常
        if (commTrblAlarmMSeriesBO != null) {
            int length = commTrblAlarmMSeriesBO.length;
            for (int i = 0; i < length; i++) {
                EquipInfoBO equipInfoBO = this.getEquipInfoBO(
                    commTrblAlarmMSeriesBO[i].getClassType(),
                    commTrblAlarmMSeriesBO[i].getDivId());
                if (equipInfoBO != null) {
                    if (commTrblAlarmMSeriesBO[i].getMSeriesTrblFlg() == 1) {
                        // M系異常フラグが 1 の場合
                        this.filterAttribute |= FILTER_TRANS_STAT_M;
                        //v2_2-14 追加行
                        fgColor = ScreenColorConstants.CHAR_MAIN_TRBL;
                    }
                    if (commTrblAlarmMSeriesBO[i].getRgltFlg() == 1) {
                        // 業務規制フラグが 1 の場合
                        this.filterAttribute |= FILTER_TRANS_STAT_RGLT;
                    }
                }
            }
        }

        if (reTestBO != null) {
            int length = reTestBO.length;
            for (int i = 0; i < length; i++) {
                EquipInfoBO equipInfoBO = this.getEquipInfoBO(
                    IEquipInfo.CLASS_TYPE_INFO_DIV, reTestBO[i].getDivId());
                if (equipInfoBO != null) {
                    // "ＲＥ試験中"の場合
                    this.filterAttribute |= FILTER_TRANS_STAT_TEST;
                }
            }
        }

        IBaseTableRow row2 = getTableRow(1);
        IBaseTableRow row3 = getTableRow(2);
        if ((filterAttribute & FILTER_TRANS_STAT_M) != 0
            && (filterAttribute & FILTER_TRANS_STAT_TEST) != 0
            && (filterAttribute & FILTER_TRANS_STAT_RGLT) != 0) {
            // Ｍ系異常、試験中、業務規制

            String text = textHelper
                .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_M)
                + "　"
                + textHelper
                    .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_TEST);
            String text2 = textHelper
                .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_RGLT);
            row2.setValueAt(text, 0);
            row3.setValueAt(text2, 0);
        } else {
            StringBuffer text = new StringBuffer();
            if ((filterAttribute & FILTER_TRANS_STAT_M) != 0) {
                text
                    .append(textHelper
                        .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_M));
            }
            if ((filterAttribute & FILTER_TRANS_STAT_TEST) != 0) {
                if (0 < text.length()) {
                    text.append("　");
                }
                text
                    .append(textHelper
                        .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_TEST));
            }
            if ((filterAttribute & FILTER_TRANS_STAT_RGLT) != 0) {
                if (0 < text.length()) {
                    text.append("　");
                }
                text
                    .append(textHelper
                        .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_RGLT));
            }
            if (0 < text.length()) {
                row2.setValueAt(text.toString(), 0);
            }
        }
        BaseCellStyle cellStyle2 = createCellStyle(0);
        BaseCellStyle cellStyle3 = createCellStyle(0);
        //v2_2-14 変更開始
        //cellStyle2.setForeground(ScreenColorConstants.CHAR_MAIN_TRBL);
        //cellStyle3.setForeground(ScreenColorConstants.CHAR_MAIN_TRBL);
        cellStyle2.setForeground(fgColor);
        cellStyle3.setForeground(fgColor);
        //v2_2-14 変更終了
        row2.setCellStyleAt(cellStyle2, 0);
        row3.setCellStyleAt(cellStyle3, 0);
    }

    /**
     * <p>[概 要] 監視収容ツールチップに設定する「監視収容」表現文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param receptStat 収容状態
     * @param equipInfo 設備情報
     * @param textHelper 画面表示形式の文字列作成クラス
     * @return 監視収容に設定する文字列
     */
    private static String toMonitorRecept(
        RegIntMeasDispCL.ReceptStat receptStat, EquipInfoBO equipInfo,
        TextHelper textHelper) {

        // 監視収容ツールチップ
        StringBuffer monitorReceptToolTip = new StringBuffer();
        // ビルランク＋ビル名
        monitorReceptToolTip.append(textHelper.createBillText(equipInfo
            .getBlrankCd(), equipInfo.getBillNm()));
        monitorReceptToolTip.append(" ");

        // 設置フロア
        monitorReceptToolTip.append(equipInfo.getFloorNm());
        monitorReceptToolTip.append(" ");

        // 名称（共通）
        monitorReceptToolTip.append(equipInfo.getDivNm1());
        monitorReceptToolTip.append(" ");

        // 名称（個別）
        if (equipInfo.getDivNm2() != null) {
            monitorReceptToolTip.append(" ");
            monitorReceptToolTip.append(equipInfo.getDivNm2());
        }

        // 号器
        if (equipInfo.getGoki() != NullValueConstants.INT_NULL) {
            monitorReceptToolTip.append(" ");
            monitorReceptToolTip.append(equipInfo.getGoki());
        }

        if (receptStat != null) {
            // 収容状態 通信異常
            if (receptStat.isCommTrbl()) {
                monitorReceptToolTip.append(" ");
                monitorReceptToolTip
                    .append(textHelper
                        .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_COMMTRBL));
            }
            // 収容状態 試験中
            if (receptStat.isTest()) {
                monitorReceptToolTip.append(" ");
                monitorReceptToolTip
                    .append(textHelper
                        .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_TEST));
            }
            // 収容状態 業務規制
            if (receptStat.isRglt()) {
                monitorReceptToolTip.append(" ");
                monitorReceptToolTip
                    .append(textHelper
                        .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_RGLT));
            }
        }

        return monitorReceptToolTip.toString();
    }

    /**
     * <p>[概 要] 監視収容ツールチップを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param receptStatHashMap 収容状態
     * @param billInfo ビル情報
     * @param textHelper 画面表示形式の文字列作成クラス
     */
    void setMonitorToolTip(HashMap receptStatHashMap, InstBilInfoBO billInfo,
        TextHelper textHelper) {

        // 監視収容ツールチップ
        StringBuffer equipToolTip = new StringBuffer();
        equipToolTip.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        // センタ接続装置
        // 簡易ＲＥ情報
        // 情報転送装置情報
        // 情報転送装置ユニット情報
        // 監視装置情報
        EquipInfoBO[] equipInfoBO = new EquipInfoBO[] {
            receptEquipInfoBO.getCenterConnectEquipInfoBO(),
            receptEquipInfoBO.getBkupREInfoBO(),
            receptEquipInfoBO.getInfoTransEquipInfoBO(),
            receptEquipInfoBO.getInfoTransEquipUnitInfoBO(),
            receptEquipInfoBO.getMonitorEquipInfoBO()};

        RegIntMeasDispCL.ReceptStat receptStat = null;
        boolean foundFlag = false;
        //CWK2-0002FC追加開始
        boolean mCommTrblDispFlag = false;
        //CWK2-0002FC追加終了
        int length = equipInfoBO.length;
        for (int i = 0; i < length; i++) {

            if (equipInfoBO[i] != null && equipInfoBO[i].getDivId() != null) {
                receptStat = (RegIntMeasDispCL.ReceptStat) receptStatHashMap
                .get(equipInfoBO[i].getDivId());

                //CWK2-0219PT 修正開始
                if (receptStat != null
                       && (equipInfoBO[i].getBillDiv() == NullValueConstants.INT_NULL)
                       && (receptStat.getClassType() == IEquipInfo.CLASS_TYPE_CENTER_DIV
                        || receptStat.getClassType() == IEquipInfo.CLASS_TYPE_INFO_DIV
                        || receptStat.getClassType() == IEquipInfo.CLASS_TYPE_UNIT_DIV)) {
                    continue;
                }
                //CWK2-0219PT 修正終了

                if (receptStat != null
                    && (receptStat.isCommTrbl())
                    && ((i == 0 && receptStat.getClassType() == IEquipInfo.CLASS_TYPE_CENTER_DIV)
                        || (i == 1 && receptStat.getClassType() == IEquipInfo.CLASS_TYPE_RE)
                        || (i == 2 && receptStat.getClassType() == IEquipInfo.CLASS_TYPE_INFO_DIV)
                        || (i == 3 && receptStat.getClassType() == IEquipInfo.CLASS_TYPE_UNIT_DIV)
                        || (i == 4 && receptStat.getClassType() == IEquipInfo.CLASS_TYPE_MONITOR_DIV))) {

                    if (!receptStat.getDivId().equals(equipInfoBO[i].getDivId())) {
                        continue;
                    }

                    //CWK2-0002FC追加開始
                    if (mCommTrblDispFlag
                            && !(i == 1 && receptStat.getClassType() == IEquipInfo.CLASS_TYPE_RE)) {
                        continue;
                    }
                    //CWK2-0002FC追加終了

                    if (!foundFlag) {
                        equipToolTip.append("通信異常箇所：");
                    } else {
                        equipToolTip.append("<br>　　　　　　　");
                    }
                    if (i == length - 1 && billInfo != null) {
                        // 監視装置の場合は画面のビル情報を表示
                        equipInfoBO[i].setBlrankCd(billInfo.getBlrankCd());
                        equipInfoBO[i].setBillId(billInfo.getBillId());
                        equipInfoBO[i].setBillNm(billInfo.getBillNm());
                        equipInfoBO[i].setBillKnm(billInfo.getBillKnm());
                    }
                    String commTrbl = toMonitorRecept(receptStat,
                        equipInfoBO[i], textHelper);
                    equipToolTip.append(commTrbl);
                    commTrblList.add(commTrbl);
                    foundFlag = true;

                    //CWK2-0002FC追加開始
                    if (!(i == 1 && receptStat.getClassType() == IEquipInfo.CLASS_TYPE_RE)) {
                        mCommTrblDispFlag = true;
                    }
                    //CWK2-0002FC追加終了
                }
            }
        }

        if (this.receptEquipInfoBO.getClassType() == ReceptEquipInfoBO.CLASS_TYPE_22) {
            EquipInfoBO monitorReceptEquipInfo = this.receptEquipInfoBO
                .getMonitorEquipInfoBO();
            if (foundFlag) {
                equipToolTip.append("<br>");
            }
            equipToolTip.append("監視収容　　：");

            String monitorRecept = "ＳＮＭＰ";
            equipToolTip.append(monitorRecept);

            receptStat = (RegIntMeasDispCL.ReceptStat) receptStatHashMap
                .get(monitorReceptEquipInfo.getDivId());
            if (receptStat != null) {
                // 収容状態 通信異常
                if (receptStat.isCommTrbl()) {
                    equipToolTip.append(" ");
                    equipToolTip
                        .append(textHelper
                            .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_COMMTRBL));
                }
                // 収容状態 試験中
                if (receptStat.isTest()) {
                    equipToolTip.append(" ");
                    equipToolTip
                        .append(textHelper
                            .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_TEST));
                }
                // 収容状態 業務規制
                if (receptStat.isRglt()) {
                    equipToolTip.append(" ");
                    equipToolTip
                        .append(textHelper
                            .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_RGLT));
                }
            }
            monitorReceptList.add(monitorRecept);
            foundFlag = true;
        } else {
            EquipInfoBO infoTransEquipInfo = this.receptEquipInfoBO
                .getInfoTransEquipInfoBO();
            if (infoTransEquipInfo != null
                //CWK2-0219PT 修正開始
                //&& infoTransEquipInfo.getDivId() != null) {
                && infoTransEquipInfo.getDivId() != null
                && infoTransEquipInfo.getBillDiv() != NullValueConstants.INT_NULL) {
                //CWK2-0219PT 修正終了

                receptStat = (RegIntMeasDispCL.ReceptStat) receptStatHashMap
                    .get(infoTransEquipInfo.getDivId());

                if (foundFlag) {
                    equipToolTip.append("<br>");
                }
                equipToolTip.append("監視収容　　：");

                String monitorRecept = toMonitorRecept(receptStat,
                    infoTransEquipInfo, textHelper);

                equipToolTip.append(monitorRecept);
                monitorReceptList.add(monitorRecept);
                foundFlag = true;
            } else {
                if (this.receptEquipInfoBO.getClassType() != 0) {
                    // この表示装置が簡易RE装置で無い場合は常に監視収容のタイトルが必要
                    // 簡易RE装置の場合は "Ｂ系収容　　： " が表示されるので不要
                    if (foundFlag) {
                        equipToolTip.append("<br>");
                    }
                    equipToolTip.append("監視収容　　：－");
                    foundFlag = true;
                }

            }
        }

        EquipInfoBO bkupREInfo = this.receptEquipInfoBO.getBkupREInfoBO();
        if (bkupREInfo != null && bkupREInfo.getDivId() != null) {
            receptStat = (RegIntMeasDispCL.ReceptStat) receptStatHashMap
                .get(bkupREInfo.getDivId());

            if (foundFlag) {
                equipToolTip.append("<br>");
            }
            equipToolTip.append("Ｂ系収容　　：");
            equipToolTip.append(toMonitorRecept(receptStat, bkupREInfo,
                textHelper));
            foundFlag = true;
        }
        equipToolTip.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
        if (foundFlag) {
        	//IV-V1-2-1 修正開始
            //super.addToolTipText(new JCCellRange(0, 0, Integer.MAX_VALUE, 1),
            //    equipToolTip.toString());
            super.addToolTipText(new BaseTableCellRange(0, 0, Integer.MAX_VALUE, 1),
                  equipToolTip.toString());
            //IV-V1-2-1 修正終了
        }
    }

    /**
     * <p>[概 要] 定間隔計測表示テーブル行の「警報情報・計測情報」の
     * エンジン運転状態情報、蓄電池放電算時間情報を
     * 「エンジン・蓄電池情報」から作成し設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngStrgbatTimeCacheList エンジン・蓄電池時間保持情報
     */
    private void setEngStrgbatInfo(List newEngStrgbatTimeCacheList) {

        if (newEngStrgbatTimeCacheList == null) {
            return;
        }
        BaseCellStyle cellstyle = null;
        // 計測情報を作成し設定
        int size = newEngStrgbatTimeCacheList.size();
        for (int i = 0; i < size; i++) {
            RegIntMeasDispCL.EngStrgbatTimeCache timeChache =
                (RegIntMeasDispCL.EngStrgbatTimeCache) newEngStrgbatTimeCacheList
                .get(i);

            if (timeChache.getSotiId().equals(
                this.receptEquipInfoBO.getDispEquipInfoBO().getDivId())) {
                // エンジン・蓄電池情報がヒット
                boolean engFlag = timeChache.getEngbatsbtCd().equals("E");

                AlarmMeasCellItem cellitemEngInfo = null;
                if (engFlag) {
                    cellitemEngInfo = new AlarmMeasCellItem(FILTER_ENG_EQUIP);
                } else {
                    cellitemEngInfo = new AlarmMeasCellItem(
                        FILTER_STRGBAT_SUPPLY_EQUIP);
                }
                StringBuffer sbEngStrgbatInfo = new StringBuffer();
                // "□□□□"固定
                sbEngStrgbatInfo.append("　　　　");

                sbEngStrgbatInfo.append(" ");

                // エンジン運転可能時間名称,蓄電池放電残時間情報
                String timeNm = StringUtil.rightPadding(timeChache
                    .getEngStrgbatInfoBO().getTimeNm(), " ", 20);
                sbEngStrgbatInfo.append(timeNm);

                sbEngStrgbatInfo.append(" ");

                // v3_1-99 変更開始
                //String time = timeChache.getFormatedRunningTime() + " ／ "
                //    + timeChache.getFormatedBaseTime();
                String time = timeChache.getFormatedBaseTime();
                // v3_1-99 変更終了
                sbEngStrgbatInfo.append(time);
                // 時間をリストに格納
                engStrgbatTimeCacheList.add(timeChache);
                filterAttribute |= cellitemEngInfo.getFilterAttribute();
                cellitemEngInfo.setValue(sbEngStrgbatInfo.toString());
                cellstyle = createCellStyle(3);
                //v2_2-14 追加行
                cellstyle.setBackground(cellBgColor);
                cellitemEngInfo.setCellStyle(cellstyle);
                alarmCellItems.add(cellitemEngInfo);
            }
        }
    }

    /**
     * <p>[概 要] 定間隔計測表示テーブル行の「設備・号器・システム番号・設備状態」の
     * 設備状態を「設備状態情報」、「設備状態情報」から作成し設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param textHelper 画面表示形式の文字列作成
     * @param newEquipDetailInfoBO 設備詳細情報
     * @param newEquipStatInfoBO 設備状態情報
     */
    //CWK2-0075SP 修正開始
    //private void setEquipStatInfo(TextHelper textHelper,
    //    EquipStatInfoBO[] newEquipStatInfoBO) {
    private void setEquipDetailStatInfo(TextHelper textHelper,
        EquipDetailInfoBO[] newEquipDetailInfoBO, EquipStatInfoBO[] newEquipStatInfoBO) {
    //CWK2-0075SP 修正終了

        //CWK2-0075SP 修正開始
        //if (newEquipStatInfoBO == null) {
        if (newEquipDetailInfoBO == null && newEquipStatInfoBO == null) {
        //CWK2-0075SP 修正終了
            return;
        }

        boolean foundFlag = false;
        //CWK2-0075SP 修正開始
        //int length = newEquipStatInfoBO.length;
        int length = 0;
        if (newEquipStatInfoBO != null) {
            length = newEquipStatInfoBO.length;
        }
        //CWK2-0075SP 修正終了

        for (int i = 0; i < length; i++) {
            if (newEquipStatInfoBO[i].getSotiId().equals(
                this.receptEquipInfoBO.getDispEquipInfoBO().getDivId())) {

                //CWK2-0075SP 修正開始
                //// 警報マスク中、試験中、新設中
                //if (newEquipStatInfoBO[i].getEquipStatAlarmMask() == 1) {
                //    // 警報マスク中フラグが１の場合
                //    this.filterAttribute |= FILTER_EQUIP_STAT_MASK;
                //    foundFlag = true;
                //}

                //if (newEquipStatInfoBO[i].getEquipStatTest() == 1) {
                //    // 試験中フラグが１の場合
                //    this.filterAttribute |= FILTER_EQUIP_STAT_TEST;
                //    foundFlag = true;
                //}

                //if (newEquipStatInfoBO[i].getEquipStatNew() == 1) {
                //    // 新設中フラグが１の場合
                //    this.filterAttribute |= FILTER_EQUIP_STAT_NEW;
                //    foundFlag = true;
                //}

                if (newEquipStatInfoBO[i].getAlarmMaskNum() == 1) {
                    // 警報マスク中フラグが１の場合
                    this.filterAttribute |= FILTER_EQUIP_STAT_MASK;
                    foundFlag = true;
                }

                if (newEquipStatInfoBO[i].getEquipTestNum() == 1) {
                    // 試験中フラグが１の場合
                    this.filterAttribute |= FILTER_EQUIP_STAT_TEST;
                    foundFlag = true;
                }
                //CWK2-0075SP 修正終了

                //CWK2-0105PT2 追加開始
                if (newEquipStatInfoBO[i].getEquipStatNew() == 1) {
                    // 新設中フラグが１の場合
                    this.filterAttribute |= FILTER_EQUIP_STAT_NEW;
                    foundFlag = true;
                }
                //CWK2-0105PT2 追加終了
                break;
            }
        }
        //CWK2-0105PT2 削除開始
        //CWK2-0075SP 追加開始
//        length = 0;
//        if (newEquipDetailInfoBO != null) {
//            length = newEquipDetailInfoBO.length;
//        }
//        for (int i = 0; i < length; i++) {
//            if (newEquipDetailInfoBO[i].getSotiId().equals(
//                this.receptEquipInfoBO.getDispEquipInfoBO().getDivId())) {
//
//                if (newEquipDetailInfoBO[i].getSinsetuFlg() == 1) {
//                    // 新設中フラグが１の場合
//                    this.filterAttribute |= FILTER_EQUIP_STAT_NEW;
//                    foundFlag = true;
//                }
//                break;
//            }
//        }
        //CWK2-0075SP 追加終了
        //CWK2-0105PT2 削除終了

        if (((filterAttribute & FILTER_EQUIP_STAT_TEST) == 0)) {
            // 試験中フラグがたっていない場合
            switch (receptEquipInfoBO.getClassType()) {
            case ReceptEquipInfoBO.CLASS_TYPE_1:
                // falls through
            case ReceptEquipInfoBO.CLASS_TYPE_5:
                // falls through
            case ReceptEquipInfoBO.CLASS_TYPE_12:
                if (((filterAttribute & FILTER_TRANS_STAT_TEST) != 0)) {
                    // この表示装置が情報転送装置でRE試験中の場合は設備情報に試験中フラグをたてる。
                    this.filterAttribute |= FILTER_EQUIP_STAT_TEST;
                    foundFlag = true;
                }
                break;
            default:
                break;
            }
        }
        if (foundFlag) {
            StringBuffer equipStatInfo = new StringBuffer();
            if ((filterAttribute & FILTER_EQUIP_STAT_MASK) != 0) {
                // 警報マスク中
                equipStatInfo.append("［");
                equipStatInfo.append(textHelper
                    .createEquipStatText(TextHelper.EQUIP_STAT_STAT_MASK));
                equipStatInfo.append("］");
            }
            if ((filterAttribute & FILTER_EQUIP_STAT_TEST) != 0) {
                // 試験中
                equipStatInfo.append("［");
                equipStatInfo.append(textHelper
                    .createEquipStatText(TextHelper.EQUIP_STAT_STAT_TEST));
                equipStatInfo.append("］");
            }
            if ((filterAttribute & FILTER_EQUIP_STAT_NEW) != 0) {
                // 新設中
                equipStatInfo.append("［");
                equipStatInfo.append(textHelper
                    .createEquipStatText(TextHelper.EQUIP_STAT_STAT_NEW));
                equipStatInfo.append("］");
            }
            BaseCellStyle cellStyle = createCellStyle(2);
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            cellStyle.setForeground(ScreenColorConstants.CHAR_SUPPORT);
            super.getTableRow(2).setValueAt(equipStatInfo.toString(), 2);
            super.getTableRow(2).setCellStyleAt(cellStyle, 2);
        }
    }

    /**
     * <p>[概 要] 定間隔計測表示テーブル行の「警報情報・計測情報」の計測情報を
     * 「計測情報」から作成し設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measInfoBO 計測情報
     */
    private void setMeasInfo(MeasInfoBO[] measInfoBO) {

        if (measInfoBO == null) {
            //CWK2-0023SP 追加開始
            if (!regIntMeasDispCL.isKeisokuValGetFlg()) {
                AlarmMeasCellItem cellitemMeasInfo = new AlarmMeasCellItem(FILTER_MEAS);
                cellitemMeasInfo.setValue("　　　　 " + MessageHandlerUtil.getMessage(REQUEST_LIMIT_ERROR));
                BaseCellStyle cellstyle = new BaseCellStyle();
                // IV-V1-2-1 削除行
                //int cellBorderSides = 0;
                //IV-V1-2-1 修正開始
                //cellBorderSides |= JCTableEnum.BORDERSIDE_LEFT
                //                | JCTableEnum.BORDERSIDE_RIGHT
                //                | JCTableEnum.BORDERSIDE_TOP
                //                | JCTableEnum.BORDERSIDE_BOTTOM;
                //cellstyle.setCellBorderSides(cellBorderSides);
                MyBevelBorder cellBorder = null;
                cellBorder = new MyBevelBorder(BevelBorder.LOWERED,true, true, true, true);
                cellstyle.setBorder(cellBorder);
                //IV-V1-2-1 修正終了
                //v2_2-14 追加行
                cellstyle.setBackground(cellBgColor);
                cellitemMeasInfo.setCellStyle(cellstyle);
                alarmCellItems.add(cellitemMeasInfo);

                MeasInfoBO dummyMeasInfo = new MeasInfoBO();
                dummyMeasInfo.setKeisokuNm(MessageHandlerUtil.getMessage(REQUEST_LIMIT_ERROR));
                dummyMeasInfo.setKeisokuErrCd(KeisokuErrCdConstants.NORMAL);
                measInfoList.add(dummyMeasInfo);

                measValueList.add(null);
            }
            //CWK2-0023SP 追加終了
            return;
        }
        //CWK2-0243PT2 追加開始
        // 計測値エラーコード（通信異常）判定フラグ
        boolean commTroubleFlg = false;
        // 計測値エラーコード（業務規制中）判定フラグ
        boolean rgltDuringFlg = false;
        //CWK2-0243PT2 追加終了

        int foundCounter = 0;
        BaseCellStyle cellstyle = null;
        //IV-V1-2-1 追加行
        MyBevelBorder cellBorder = null;
        // 計測情報を作成し設定
        int length = measInfoBO.length;
        for (int i = 0; i < length; i++) {
            if (measInfoBO[i].getDivId().equals(
                this.receptEquipInfoBO.getDispEquipInfoBO().getDivId())) {
                // 計測情報がヒット

                //CWK2-0243PT2 追加開始
                int keisokuErrCd = measInfoBO[i].getKeisokuErrCd();
                if (keisokuErrCd == KeisokuErrCdConstants.COMMUNICATION_TROUBLE) {
                    // 計測値エラーコードが「通信異常」の場合
                    commTroubleFlg = true;
                    if (measInfoBO[i].getKeisokuCd() == NullValueConstants.INT_NULL) {
                        continue;
                    }
                }
                if (keisokuErrCd == KeisokuErrCdConstants.REGULATION_DURING) {
                    // 計測値エラーコードが「業務規制中」の場合
                    rgltDuringFlg = true;
                }
                //CWK2-0243PT2 追加終了

                measInfoList.add(measInfoBO[i]);
                filterAttribute |= FILTER_MEAS;

                AlarmMeasCellItem cellitemMeasInfo = new AlarmMeasCellItem(
                    FILTER_MEAS);
                StringBuffer measInfo1 = new StringBuffer();
                measInfo1.append("　　　　");

                measInfo1.append(" ");
                // 計測内容名称
                String keisokuNm = "";
                switch (measInfoBO[i].getKeisokuErrCd()) {
                case KeisokuErrCdConstants.NORMAL:
                    // falls through
                case KeisokuErrCdConstants.COMMUNICATION_TROUBLE:
                    // falls through
                case KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE:
                    // falls through
                case KeisokuErrCdConstants.MEASUREMENT_BAD:
                    // falls through
                case KeisokuErrCdConstants.REGULATION_DURING:
                    // 正常、通信異常、計測値異常、計測不能、業務規制中

                    // 計測内容名称
                    keisokuNm = StringUtil.rightPadding(measInfoBO[i]
                        .getKeisokuNm(), " ", 20);
                    break;
                case KeisokuErrCdConstants.INITIAL_VALUE:
                    // 未取得

                    // 計測値エラー名称"採取中"
                    keisokuNm = StringUtil.rightPadding(measInfoBO[i]
                        .getKeisokuErrNm(), " ", 20);
                    break;
                default:
                    // 上記以外

                    // 計測値エラー名称"採取中"
                    keisokuNm = StringUtil.rightPadding(measInfoBO[i]
                        .getKeisokuErrNm(), " ", 20);
                    break;
                }
                measInfo1.append(keisokuNm);

                measInfo1.append(" ");

                // 計測値
                String measInfoValue = "";
                switch (measInfoBO[i].getKeisokuErrCd()) {
                case KeisokuErrCdConstants.MEASUREMENT_BAD:
                    // falls through
                case KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE:
                    // 計測不能、計測値異常
                    measInfoValue = measInfoBO[i].getKeisokuErrNm();
                    measInfo1.append(measInfoValue);
                    break;
                case KeisokuErrCdConstants.NORMAL:
                    // falls through
                case KeisokuErrCdConstants.COMMUNICATION_TROUBLE:
                    // falls through
                case KeisokuErrCdConstants.REGULATION_DURING:
                    // 正常、通信異常、業務規制中
                    //CWK2-0176PT 修正開始
//                    measInfoValue = TextHelper.createMeasValue(
//                        receptEquipInfoBO.getDispEquipInfoBO().getSotiIfCd(),
//                        measInfoBO[i].getKeisokutansisbtCd(), measInfoBO[i]
//                            .getKeisoku());
                    // 極性の編集
                    String kyokusei = measInfoBO[i].getKyokusei();
                    if (kyokusei != null && kyokusei.equals(KyokuseiConstants.MINUS)) {
                        kyokusei = "-";
                    } else {
                        kyokusei = " ";
                    }
                    measInfoValue = TextHelper.createMeasValue(
                        receptEquipInfoBO.getDispEquipInfoBO().getSotiIfCd(), kyokusei,
                        measInfoBO[i].getKeisokutansisbtCd(), measInfoBO[i].getKeisoku());
                    //CWK2-0176PT 修正終了

                    measInfo1.append(StringUtil.leftPadding(measInfoValue,
                        "     ", 9));
                    measInfo1.append("　");
                    measInfo1.append(measInfoBO[i].getKeisokutaniNm());
                    measInfoValue = measInfoValue + "　"
                        + measInfoBO[i].getKeisokutaniNm();
                case KeisokuErrCdConstants.INITIAL_VALUE:
                    // 未取得
                    break;
                default:
                    // 上記以外
                    break;
                }

                measValueList.add(measInfoValue);
                cellitemMeasInfo.setValue(measInfo1.toString());
                cellstyle = createCellStyle(3);
                if (foundCounter == 0) {
                	//IV-V1-2-1 修正開始
                    //cellstyle.setCellBorderSides(cellstyle.getCellBorderSides()
                    //    | JCTableEnum.BORDERSIDE_TOP);
                    cellBorder = new MyBevelBorder(BevelBorder.LOWERED,true, cellstyle.getBorder().isLeftDrawFlag(),
                        cellstyle.getBorder().isBottomDrawFlag(), cellstyle.getBorder().isRightDrawFlag());
                    cellstyle.setBorder(cellBorder);
                    //IV-V1-2-1 修正終了
                }
                //v2_2-14 追加行
                cellstyle.setBackground(cellBgColor);
                cellitemMeasInfo.setCellStyle(cellstyle);
                alarmCellItems.add(cellitemMeasInfo);
                foundCounter++;
            }
        }

        //CWK2-0243PT2 追加開始
        regIntMeasDispCL.setCommTroubleFlg(commTroubleFlg);
        regIntMeasDispCL.setRgltDuringFlg(rgltDuringFlg);
        //CWK2-0243PT2 追加終了

        if (0 < foundCounter) {
        	//IV-V1-2-1 修正開始
            //cellstyle.setCellBorderSides(cellstyle.getCellBorderSides()
            //    | JCTableEnum.BORDERSIDE_BOTTOM);
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, cellstyle.getBorder().isTopDrawFlag(), 
                cellstyle.getBorder().isLeftDrawFlag(), true, cellstyle.getBorder().isRightDrawFlag());
            cellstyle.setBorder(cellBorder);
            //IV-V1-2-1 修正終了
        }
    }

    /**
     * <p>[概 要] 収容設備情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipInfoBO 収容設備情報
     * @param supplyInfo 供給先情報
     * @param systemNumInfoBO システム番号情報
     */
    private void setReceptEquipInfoBO(ReceptEquipInfoBO newReceptEquipInfoBO,
        SupplyInfoGetRsltBO[] supplyInfo, SystemNumInfoBO[] systemNumInfoBO) {

        receptEquipInfoBO = newReceptEquipInfoBO;
        IBaseTableRow row1 = getTableRow(0);
        IBaseTableRow row2 = getTableRow(1);
        DispEquipInfoBO dispEquipInfoBO = receptEquipInfoBO
            .getDispEquipInfoBO();

        row1.setValueAt(dispEquipInfoBO.getFloorNm(), 0);
        String divNm1 = StringUtil.rightPadding(dispEquipInfoBO.getDivNm1(),
            " ", 31);
        String divNm2 = StringUtil.rightPadding(
            dispEquipInfoBO.getDivNm2() == null ? "－" : dispEquipInfoBO
                .getDivNm2(), " ", 31);
        int length = 0;
        if (systemNumInfoBO != null) {
            length = systemNumInfoBO.length;
        }

        if (dispEquipInfoBO.getGoki() != NullValueConstants.INT_NULL) {
            divNm1 += StringUtil.leftPadding(String.valueOf(dispEquipInfoBO
                .getGoki()), " ", 4);
        }
        for (int i = 0; i < length; i++) {
            if (systemNumInfoBO[i].getDivId()
                .equals(dispEquipInfoBO.getDivId())) {
                divNm2 += StringUtil.leftPadding(systemNumInfoBO[i]
                    .getSystemNo(), " ", 4);
                break;
            }
        }
        row1.setValueAt(divNm1, 2);
        row2.setValueAt(divNm2, 2);

        int classType = receptEquipInfoBO.getClassType();
        if (0 == classType || ReceptEquipInfoBO.CLASS_TYPE_1 == classType
            || ReceptEquipInfoBO.CLASS_TYPE_3 == classType
            || ReceptEquipInfoBO.CLASS_TYPE_5 == classType
            || ReceptEquipInfoBO.CLASS_TYPE_7 == classType
            || ReceptEquipInfoBO.CLASS_TYPE_10 == classType
            || ReceptEquipInfoBO.CLASS_TYPE_12 == classType
            || ReceptEquipInfoBO.CLASS_TYPE_14 == classType
            || ReceptEquipInfoBO.CLASS_TYPE_17 == classType
            || ReceptEquipInfoBO.CLASS_TYPE_19 == classType) {
            // センタ接続装置、情報転送装置、簡易ＲＥ、情報転送装置ユニットの場合

            // 背景色を水色[128,255,255]
            row1.getCellStyleAt(2).setBackground(
                ScreenColorConstants.BACK_ACCOM_INFO_SPRE);
            row2.getCellStyleAt(2).setBackground(
                ScreenColorConstants.BACK_ACCOM_INFO_SPRE);
        }
        // 設備ツールチップを設定
        setEquipToolTip(supplyInfo, systemNumInfoBO);
    }

    /**
     * <p>[概 要] 設備ツールチップを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param supplyInfo 供給先情報
     * @param systemNumInfo システム番号情報
     */
    private void setEquipToolTip(SupplyInfoGetRsltBO[] supplyInfo,
        SystemNumInfoBO[] systemNumInfo) {

        // 設備ツールチップ
        StringBuffer equipToolTip = new StringBuffer();

        equipToolTip.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
        DispEquipInfoBO dispEquipInfoBO = receptEquipInfoBO
            .getDispEquipInfoBO();
        equipToolTip.append("設備資産管理会社　：");
        if (dispEquipInfoBO.getSisnkaiNm() != null) {
            equipToolTip.append(dispEquipInfoBO.getSisnkaiNm());
        } else {
            equipToolTip.append("？？？？？？？？？？？？？？？？？？？？");
        }

        equipToolTip.append("<br>");
        equipToolTip.append("設備資産管理事業所：");
        if (dispEquipInfoBO.getSisnjgshNm() != null) {
            equipToolTip.append(dispEquipInfoBO.getSisnjgshNm());
        } else {
            equipToolTip.append("？？？？？？？？？？？？？？？？？？？？");
        }
        equipToolTip.append("<br>");

        int length = 0;
        if (supplyInfo != null) {
            length = supplyInfo.length;
        }
        equipToolTip.append("供給先　　　　　　：");
        boolean isFoundSupplyInfo = false;
        for (int i = 0; i < length; i++) {
            if (supplyInfo[i].getSotiId().equals(dispEquipInfoBO.getDivId())) {

                if (isFoundSupplyInfo) {
                    equipToolTip.append("<br>　　　　　　　　　　");
                }
                if (supplyInfo[i].getKyokyuCd() == NullValueConstants.INT_NULL) {
                    // ①供給先ＣＤが未設定の場合、“－”
                    equipToolTip.append("－");
                } else if (supplyInfo[i].getKyokyuNm() == null) {
                    // ③供給先ＣＤが設定されていて名称が未設定の場合、“？”（１０）
                    equipToolTip.append("？？？？？？？？？？");
                } else {
                    equipToolTip.append(supplyInfo[i].getKyokyuNm());
                }
                isFoundSupplyInfo = true;
            }
        }
        if (!isFoundSupplyInfo) {
            // ②監視装置ＩＤでヒットしない場合、“ー”
            equipToolTip.append("－");
        }
        equipToolTip.append("<br>");
        if (dispEquipInfoBO.getUnitSyuMdt() != null) {
            // ①ユニット数取得日時が未設定の場合、タイトルも含めて表示しない

            // ユニット数取得日時が有る場合
            equipToolTip.append("ユニット台数　　　：");
            if (dispEquipInfoBO.getUnitSu() != NullValueConstants.INT_NULL) {
                equipToolTip.append(dispEquipInfoBO.getUnitSu());
            } else {
                // ②ユニット数取得日時が設定されていてユニット数が未設定の場合“???”
                equipToolTip.append("???");
            }
            equipToolTip.append("<br>");
        }

        equipToolTip.append("システム番号　　　：");
        length = 0;
        boolean isFoundSystemNumInfo = false;
        if (systemNumInfo != null) {
            length = systemNumInfo.length;
        }
        for (int i = 0; i < length; i++) {
            if (systemNumInfo[i].getDivId().equals(dispEquipInfoBO.getDivId())) {
                if (isFoundSystemNumInfo) {
                    equipToolTip.append("<br>　　　　　　　　　　");
                }
                equipToolTip.append(systemNumInfo[i].getSystemNo());
                isFoundSystemNumInfo = true;
            }
        }
        if (!isFoundSystemNumInfo) {
            // ①監視装置ＩＤでヒットしない場合、“ー”
            equipToolTip.append("－");
        }
        equipToolTip.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        //IV-V1-2-1 修正開始
        //super.addToolTipText(new JCCellRange(0, 2, Integer.MAX_VALUE, 2),
        //    equipToolTip.toString());
        super.addToolTipText(new BaseTableCellRange(0, 2, Integer.MAX_VALUE, 2),
        //IV-V1-2-1 修正終了
            equipToolTip.toString());
    }

    /**
     * <p>[概 要] 定間隔計測表示テーブル行の「警報情報・計測情報」の
     * 蓄電池名称情報、蓄電池名称ツールチップを
     * 「蓄電池名称情報」から作成し設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strgbatNmInfo 蓄電池名称情報
     */
    private void setStrgbatNmInfo(StrgbatNmInfoBO[] strgbatNmInfo) {

        int length = 0;
        if (strgbatNmInfo != null) {
            length = strgbatNmInfo.length;
        }

        // 蓄電池名称情報フラグ
        BaseCellStyle cellstyle = null;
        for (int i = 0; i < length; i++) {
            if (strgbatNmInfo[i].getSotiId().equals(
                this.receptEquipInfoBO.getDispEquipInfoBO().getDivId())) {
                // 蓄電池名称がヒット

                strgbatNmInfoList.add(strgbatNmInfo[i]);
                filterAttribute |= FILTER_STRGBAT_NM;
                filterAttribute |= FILTER_STRGBAT_SUPPLY_EQUIP;
                AlarmMeasCellItem cellitemStrgbatNmInfo = new AlarmMeasCellItem(
                    FILTER_STRGBAT_NM);
                StringBuffer sbEngStrgbatInfo = new StringBuffer();
                // "□□□□"固定
                sbEngStrgbatInfo.append("　　　　");

                sbEngStrgbatInfo.append(" ");

                // 蓄電池名称 + 号器
                sbEngStrgbatInfo.append(TextHelper.formatStrgbatNm(
                    strgbatNmInfo[i].getBattNm(), strgbatNmInfo[i]
                        .getBattGoki()));

                cellitemStrgbatNmInfo.setValue(sbEngStrgbatInfo.toString());
                cellstyle = createCellStyle(3);
                //v2_2-14 追加行
                cellstyle.setBackground(cellBgColor);

                cellitemStrgbatNmInfo.setCellStyle(cellstyle);
                alarmCellItems.add(cellitemStrgbatNmInfo);
            }
        }
    }

    /**
     * <p>[概 要] 定間隔計測表示テーブル行の「警報情報・計測情報」の蓄電池名称情報と蓄電池名称ツールチップを
     * 「蓄電池名称情報」から作成し設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strgbatNmInfo 蓄電池名称情報
     */
    private void setStrgbatNmInfoToolTip(StrgbatNmInfoBO[] strgbatNmInfo) {

        // 蓄電池放電残時間情報

        // 蓄電池名称ツールチップ
        StringBuffer strgbatNmInfoToolTip = new StringBuffer();

        strgbatNmInfoToolTip.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        boolean foundFlag = false;
        int length = 0;
        if (strgbatNmInfo != null) {
            length = strgbatNmInfo.length;
        }

        for (int i = 0; i < length; i++) {
            if (strgbatNmInfo[i].getSotiId().equals(
                this.receptEquipInfoBO.getDispEquipInfoBO().getDivId())) {
                // 蓄電池名称情報がヒット

                if (foundFlag) {
                    strgbatNmInfoToolTip.append("<br>　　　　　　");
                } else {
                    strgbatNmInfoToolTip.append("蓄電池名称：");
                }
                foundFlag = true;

                // 蓄電池名称
                if (strgbatNmInfo[i].getBattNm() != null) {
                    strgbatNmInfoToolTip.append(strgbatNmInfo[i].getBattNm());
                } else {
                    strgbatNmInfoToolTip.append("－");
                }
                strgbatNmInfoToolTip.append(" ");

                // 号器
                if (strgbatNmInfo[i].getBattGoki() != NullValueConstants.INT_NULL) {
                    strgbatNmInfoToolTip.append(strgbatNmInfo[i].getBattGoki());
                } else {
                    strgbatNmInfoToolTip.append("-");
                }
            }
        }
        strgbatNmInfoToolTip.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        if (foundFlag) {
        	//IV-V1-2-1 修正開始
            //super.addToolTipText(new JCCellRange(0, 3, Integer.MAX_VALUE, 3),
            //    strgbatNmInfoToolTip.toString());
            super.addToolTipText(new BaseTableCellRange(0, 3, Integer.MAX_VALUE, 3),
            //IV-V1-2-1 修正終了
                strgbatNmInfoToolTip.toString());
        }
    }

    /**
     * <p>[概 要] 計測情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測情報リスト
     */
    public ArrayList getMeasValueList() {

        return measValueList;
    }

    /**
     * 警報情報リストです。
     */
    private ArrayList alarmInfoList = new ArrayList();

    /**
     * 計測情報リストです。
     */
    private ArrayList measInfoList = new ArrayList();

    /**
     * 計測値リストです。
     */
    private ArrayList measValueList = new ArrayList();

    /**
     * エンジン運転可能時間、蓄電池放電残時間のリストです。
     * このリストのエレメントには全て RegIntMeasDispCL.EngStrgbatTimeCache が、
     * 設定されています。
     * @see RegIntMeasDispCL.EngStrgbatTimeCache
     */
    private ArrayList engStrgbatTimeCacheList = new ArrayList();

    /**
     * <p>[概 要] エンジン運転可能時間、蓄電池放電残時間のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン運転可能時間、蓄電池放電残時間のリスト
     */
    public ArrayList getEngStrgbatTimeCacheList() {

        return engStrgbatTimeCacheList;
    }

    /**
     * <p>[概 要] 計測情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測情報リスト
     */
    public ArrayList getMeasInfoList() {

        return measInfoList;
    }

    /**
     * <p>[概 要] Ｂ系収容無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系収容無
     */
    public boolean isNoBSeries() {

        return isNoBSeries;
    }

    /**
     * <p>[概 要] Ｂ系収容無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIsNoBSeries Ｂ系収容無
     */
    public void setNoBSeries(boolean newIsNoBSeries) {

        isNoBSeries = newIsNoBSeries;
    }

    /**
     * 蓄電池名称情報リストです。
     * このリストのエレメントには全て StrgbatNmInfoBO が、
     * 設定されています。
     * @see StrgbatNmInfoBO
     */
    private ArrayList strgbatNmInfoList = new ArrayList();

    /**
     * 監視収容リストです。
     */
    private ArrayList monitorReceptList = new ArrayList();

    /**
     * 通信異常箇所リストです。
     */
    private ArrayList commTrblList = new ArrayList();

    /**
     * <p>[概 要] リストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト
     */
    private static ArrayList createArrayList() {

        ArrayList row = new ArrayList();
        for (int i = 0; i < 28; i++) {
            row.add("");
        }
        return row;
    }

    /**
     * <p>[概 要] 指定された二次元のリストへ value を指定された位置へ設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list 二次元のリスト
     * @param value value
     * @param row 行
     * @param column 列
     */
    private static void arrayListtoSetValueAt(ArrayList list, String value,
        int row, int column) {

        int tempSize = row + 1;
        int rowSize = list.size();
        if (rowSize < tempSize) {
            // 指定された行が現在の行リストの容量より多い場合は行の容量を増やす。
            for (int i = rowSize; i < tempSize; i++) {
                list.add(createArrayList());
            }
        }
        ArrayList rowList = (ArrayList) list.get(row);
        rowList.set(column, value == null ? "" : value);
    }

    /**
     * <p>[概 要] alarmCellItemsを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return alarmCellItems
     */
    public ArrayList getAlarmCellItems() {

        return alarmCellItems;
    }

    /**
     * <p>[概 要] この行グループをCSVファイル出力する際のを表現する二次元のリストを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param textHelper 画面表示形式の文字列作成
     * @param supplyInfo 供給先情報
     * @param systemNumInfoBO システム番号情報
     * @return テーブル１行グループを表現する二次元のリスト、又は null
     */
    ArrayList toCsvArrayList(TextHelper textHelper,
        SupplyInfoGetRsltBO[] supplyInfo, SystemNumInfoBO[] systemNumInfoBO) {

        if (this.getTableRow(0).isHidden()) {
            return null;
        }

        DispEquipInfoBO dispEquipInfoBO = this.receptEquipInfoBO
            .getDispEquipInfoBO();
        ArrayList csvArrayList = new ArrayList();
        //  0 フロア
        arrayListtoSetValueAt(csvArrayList, dispEquipInfoBO.getFloorNm(), 0, 0);
        //  1 ＲＥ状態（試験中）
        if ((filterAttribute & FILTER_TRANS_STAT_TEST) != 0) {
            arrayListtoSetValueAt(
                csvArrayList,
                textHelper
                    .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_TEST),
                0, 1);
        }
        //  2 ＲＥ状態（Ｍ系異常）
        if ((filterAttribute & FILTER_TRANS_STAT_M) != 0) {
            arrayListtoSetValueAt(
                csvArrayList,
                textHelper
                    .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_M),
                0, 2);
        }
        //  3 設備名（共有）
        arrayListtoSetValueAt(csvArrayList, dispEquipInfoBO.getDivNm1(), 0, 3);
        //  4 設備名（個別）
        arrayListtoSetValueAt(csvArrayList, dispEquipInfoBO.getDivNm2(), 0, 4);
        //  5 号器
        if (dispEquipInfoBO.getGoki() != NullValueConstants.INT_NULL) {
            arrayListtoSetValueAt(csvArrayList, String.valueOf(dispEquipInfoBO
                .getGoki()), 0, 5);
        }
        //  6 ユニット台数
        if (dispEquipInfoBO.getUnitSyuMdt() != null
            && dispEquipInfoBO.getUnitSu() != NullValueConstants.INT_NULL) {
            arrayListtoSetValueAt(csvArrayList, String.valueOf(dispEquipInfoBO
                .getUnitSu()), 0, 6);
        }
        //  7 設備資産管理会社
        arrayListtoSetValueAt(csvArrayList, dispEquipInfoBO.getSisnkaiNm(), 0,
            7);
        //  8 設備資産管理事業所
        arrayListtoSetValueAt(csvArrayList, dispEquipInfoBO.getSisnjgshNm(), 0,
            8);
        //  9 設備状態（試験中）
        if ((filterAttribute & FILTER_EQUIP_STAT_TEST) != 0) {
            arrayListtoSetValueAt(csvArrayList, textHelper
                .createEquipStatText(TextHelper.EQUIP_STAT_STAT_TEST), 0, 9);
        }
        // 10 設備状態（新設中）
        if ((filterAttribute & FILTER_EQUIP_STAT_NEW) != 0) {
            arrayListtoSetValueAt(csvArrayList, textHelper
                .createEquipStatText(TextHelper.EQUIP_STAT_STAT_NEW), 0, 10);
        }
        int alarmInfoSize = alarmInfoList.size();
        for (int i = 0; i < alarmInfoSize; i++) {
            AlarmInfoBO alarmInfo = (AlarmInfoBO) alarmInfoList.get(i);
            // 11 警報発生日時
            if (alarmInfo.getKhatuDt() != null) {
                String time;
                if (alarmInfo.getKeihodtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                    // 警報日時識別が初期値の場合
                    time = "("
                        + TextHelper
                            .formatDate(alarmInfo.getKhatuDt()) + ")";
                } else {
                    time = TextHelper.formatDate(alarmInfo
                        .getKhatuDt());
                }
                arrayListtoSetValueAt(csvArrayList, time, i,
                    11);
            }
            // 12 警報種別
            arrayListtoSetValueAt(csvArrayList, alarmInfo.getKeihousbtNm(), i,
                12);
            // 13 警報内容
            arrayListtoSetValueAt(csvArrayList, alarmInfo.getKeihouNm(), i, 13);
            if (alarmInfo.getKyoyuFlg() == KyoyuFlgConstants.EXIST
                || alarmInfo.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
                // 14 対応分類
                //CWK2-0089MA 修正開始
//                arrayListtoSetValueAt(csvArrayList, alarmInfo
//                        .getTaioubunruiCd() != NullValueConstants.INT_NULL
//                        ? alarmInfo.getTaioubunruiNm() : "－", i, 14);
                arrayListtoSetValueAt(csvArrayList, alarmInfo.getTaioubunruiNm(), i, 14);
                //CWK2-0089MA 修正終了
                // 15 共有フラグ
                String kyoyuFlgNm;
                if (alarmInfo.getKyoyuFlg() == KyoyuFlgConstants.EXIST
                    || alarmInfo.getKyoyuFlg() == KyoyuFlgConstants.NONE) {
                    kyoyuFlgNm = alarmInfo.getKyoyuFlgNm();
                } else {
                    kyoyuFlgNm = "？？？？";
                }
                arrayListtoSetValueAt(csvArrayList, kyoyuFlgNm, i, 15);
            }
            // 18 検出値／設定値
            switch (alarmInfo.getKeihoSibtCd()) {
            case KeihoSibtCdConstants.MEAS_THRESHOLD:
                // falls through
            case KeihoSibtCdConstants.TIME_THRESHOLD:
                String value = TextHelper.createAlarmInfo(dispEquipInfoBO,
                    alarmInfo);
                arrayListtoSetValueAt(csvArrayList, value, i, 18);
                break;

            default:
                break;
            }
        }

        int measInfoListSize = measInfoList.size();
        for (int i = 0; i < measInfoListSize; i++) {
            MeasInfoBO measInfo = (MeasInfoBO) measInfoList.get(i);
            String measValue = (String) measValueList.get(i);
            // 16 計測値名称
            arrayListtoSetValueAt(csvArrayList, measInfo.getKeisokuNm(), i, 16);
            // 17 計測値
            arrayListtoSetValueAt(csvArrayList, measValue, i, 17);
        }

        int engCount = 0;
        int strgbatCount = 0;
        int engStrgbatTimeCacheListSize = engStrgbatTimeCacheList.size();
        for (int i = 0; i < engStrgbatTimeCacheListSize; i++) {
            RegIntMeasDispCL.EngStrgbatTimeCache timeChache =
                (RegIntMeasDispCL.EngStrgbatTimeCache) engStrgbatTimeCacheList
                .get(i);
            String time = "";
            // v3_1-99 変更開始
            //switch (timeChache.getEngStrgbatInfoBO().getSouchiCond()) {
            //case SouchiCondConstants.RUNNING:
            //    // エンジン運転可能時間＋△＋“／”△＋減算前時間
            //    // 表示形式：ZZ9時間△99分△／△ZZ9時間99分
            //
            //    time += timeChache.getFormatedRunningTime();
            //    time += " ／ ";
            //    time += timeChache.getFormatedBaseTime();
            //    break;
            //case SouchiCondConstants.STOP:
            //    // ※装置状態が０（停止中）の場合、減算前時間△／△減算前時間を表示する。
            //    time += timeChache.getFormatedBaseTime();
            //    time += " ／ ";
            //    time += timeChache.getFormatedBaseTime();
            //    break;
            //case SouchiCondConstants.RUNNING_UNKNOWN:
            //    // ※装置状態が２（発生時刻不明）の場合、運転可能時間に“算出不能”を表示する。
            //    time = timeChache.getEngStrgbatInfoBO()
            //        .getNotComputableNm();
            //    time += " ／ ";
            //    time += timeChache.getFormatedBaseTime();
            //    break;
            //default:
            //    // ※減算前時間取得不可の場合、“－／－”を表示する。
            //    time = "－ ／ －";
            //    time = "－";
            //    break;
            //}
            if (timeChache.getEngStrgbatInfoBO().getBeforeSubtractTime() == NullValueConstants.INT_NULL) {
                // 運転前時間が初期値の場合

                time = "－";
            } else {
                // 上記以外

                time = timeChache.getFormatedBaseTime();
            }
            // v3_1-99 変更終了
            if (timeChache.getEngbatsbtCd().equals("E")) {
                // 20 ＥＮＧ運転可能時間
                arrayListtoSetValueAt(csvArrayList, time, engCount, 20);
                engCount++;
            } else {
                // 19 蓄電池放電残時間
                arrayListtoSetValueAt(csvArrayList, time, strgbatCount, 19);
                strgbatCount++;
            }
        }

        // 21 マスク情報（警報）
        if ((filterAttribute & FILTER_EQUIP_STAT_MASK) != 0) {
            arrayListtoSetValueAt(csvArrayList, "マスク中", 0, 21);
        }
        // 22 蓄電池名称
        int strgbatNmInfoListSize = strgbatNmInfoList.size();
        for (int i = 0; i < strgbatNmInfoListSize; i++) {
            StrgbatNmInfoBO strgbatNmInfo = (StrgbatNmInfoBO) strgbatNmInfoList
                .get(i);
            StringBuffer sb = new StringBuffer();
            sb.append(strgbatNmInfo.getBattNm());
            if (strgbatNmInfo.getBattGoki() != NullValueConstants.INT_NULL) {
                sb.append(" ");
                sb.append(strgbatNmInfo.getBattGoki());
            }
            arrayListtoSetValueAt(csvArrayList, sb.toString(), i, 22);
        }
        // 23 設備供給先
        int length = 0;
        if (supplyInfo != null) {
            length = supplyInfo.length;
        }
        int count = 0;
        for (int i = 0; i < length; i++) {
            if (supplyInfo[i].getSotiId().equals(dispEquipInfoBO.getDivId())) {

                arrayListtoSetValueAt(csvArrayList,
                    supplyInfo[i].getKyokyuNm(), count, 23);
                count++;
            }
        }
        // 24 システム番号
        length = 0;
        if (systemNumInfoBO != null) {
            length = systemNumInfoBO.length;
        }
        count = 0;
        for (int i = 0; i < length; i++) {
            if (systemNumInfoBO[i].getDivId()
                .equals(dispEquipInfoBO.getDivId())) {

                arrayListtoSetValueAt(csvArrayList, systemNumInfoBO[i]
                    .getSystemNo(), count, 24);
                count++;
            }
        }
        // 25 監視収容
        int monitorReceptListSize = monitorReceptList.size();
        for (int i = 0; i < monitorReceptListSize; i++) {
            arrayListtoSetValueAt(csvArrayList, (String) monitorReceptList
                .get(i), i, 25);
        }
        // 26 業務規制
        if ((filterAttribute & FILTER_TRANS_STAT_RGLT) != 0) {
            arrayListtoSetValueAt(
                csvArrayList,
                textHelper
                    .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_RGLT),
                0, 26);
        }
        // 27 通信異常箇所

        length = commTrblList.size();
        for (int i = 0; i < length; i++) {
            arrayListtoSetValueAt(csvArrayList, (String) commTrblList.get(i),
                i, 27);
        }

        ArrayList returnList = createArrayList();
        int csvDetailSize = csvArrayList.size();
        for (int i = 0; i < csvDetailSize; i++) {
            ArrayList detail = (ArrayList) csvArrayList.get(i);
            for (int j = 0; j < detail.size(); j++) {
                StringBuffer sb = new StringBuffer((String) returnList.get(j));
                if (0 < i) {
                    sb.append(ClientUtil.LINE_SEPARATOR);
                }
                sb.append((String) detail.get(j));
                returnList.set(j, sb.toString());
            }
        }
        return returnList;
    }

    /**
     * <p>[概 要] テーブルのセルに設置するボタンを作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param actionListener アクションリスナ
     * @param text テキスト
     * @return ボタン
     */
    static BaseButton createButton(ActionListener actionListener, String text) {

        // ボタンを作成
        BaseButton button = new BaseButton();
        button.setText(text);
        button.setSize(44, 20);
        button.setOpaque(false);
        button.addActionListener(actionListener);
        // 空のボーダを設定
        button.setBorder(BorderFactory.createEmptyBorder());
        // 透過プロパティを設定
        button.setContentAreaFilled(false);
        return button;
    }

    /**
     * <p>[概 要] セルスタイルを作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex 列インデックス
     * @return セルスタイル
     */
    static BaseCellStyle createCellStyle(int columnIndex) {

        BaseCellStyle cellStyle = new BaseCellStyle();
        //IV-V1-2-1 修正開始
        MyBevelBorder cellBorder = null;
        //cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
        // IV-V1-2-1 削除行
        //int cellBorderSides = 0;
        if (columnIndex == 0) {
            //cellBorderSides |= JCTableEnum.BORDERSIDE_LEFT;
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false);
        } else if (columnIndex == 1) {
            //cellBorderSides |= JCTableEnum.BORDERSIDE_RIGHT;
          cellBorder = new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true);
        } else {
            //cellBorderSides |= JCTableEnum.BORDERSIDE_LEFT
            //    | JCTableEnum.BORDERSIDE_RIGHT;
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true);
        }
        //cellStyle.setCellBorderSides(cellBorderSides);
        cellStyle.setBorder(cellBorder);
        //IV-V1-2-1 修正終了
        return cellStyle;
    }

    /**
     * <p>[概 要] 行を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行
     */
    static BaseTableRow createTableRow() {

        BaseTableRow tableRow = new BaseTableRow(COLUMN_HEADER_SIZE);
        for (int i = 0; i < COLUMN_HEADER_SIZE; i++) {
            tableRow.setCellStyleAt(createCellStyle(i), i);
        }

        return tableRow;
    }

    /**
     * <p>[概 要] 定間隔計測表示テーブルの行を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param regIntMeasDispCL 定間隔計測表示画面
     * @param receptEquipInfoBO 収容設備情報
     * @param regIntMeasRedispReplyMsgBO 定間隔計測再表示応答電文
     * @param newEngStrgbatTimeCacheList エンジン・蓄電池時間保持情報のリスト
     * @param receptStatHashMap 収容状態のマップ
     * @return 定間隔計測表示テーブルの行
     */
    static RegIntMeasDispTableRow createTableRow(
        RegIntMeasDispCL regIntMeasDispCL, ReceptEquipInfoBO receptEquipInfoBO,
        RegIntMeasRedispReplyMsgBO regIntMeasRedispReplyMsgBO,
        List newEngStrgbatTimeCacheList, HashMap receptStatHashMap) {

        RegIntMeasDispTableRow tableRow = new RegIntMeasDispTableRow(
            regIntMeasDispCL);
        tableRow.setReceptEquipInfoBO(receptEquipInfoBO,
            regIntMeasRedispReplyMsgBO.getSupplyInfoBO(), regIntMeasDispCL
                .getSystemNumInfoBO());
        tableRow.setComAlarmBillInfo(regIntMeasDispCL.getTextHelper(),
            regIntMeasRedispReplyMsgBO.getCommTrblAlarmMSeriesBO(),
            regIntMeasRedispReplyMsgBO.getReTestBO());

        //v2_2-14 追加開始
        boolean wasBgColorChanged = false;
        Color bgColor = null;

        // M系異常の場合、セル背景色を専用色に再定義する
        if ((tableRow.filterAttribute & FILTER_TRANS_STAT_M) != 0) {
            wasBgColorChanged = true;
            bgColor = ScreenColorConstants.BACK_MAIN_TRBL_LINE;
            tableRow.cellBgColor = bgColor;
        } else {
            tableRow.cellBgColor = BaseColorConstants.BACK_TABLE_CELL;
        }

        //v2_2-14 追加終了

        //CWK2-0075SP 修正開始
        //tableRow.setEquipStatInfo(regIntMeasDispCL.getTextHelper(),
        //    regIntMeasRedispReplyMsgBO.getEquipStatInfoBO());
        tableRow.setEquipDetailStatInfo(regIntMeasDispCL.getTextHelper(),
                regIntMeasRedispReplyMsgBO.getEquipDetailInfoBO(), regIntMeasRedispReplyMsgBO.getEquipStatInfoBO());
        //CWK2-0075SP 修正終了

        tableRow.setAlarmInfo(regIntMeasRedispReplyMsgBO.getAlarmInfoBO());
        tableRow.setMeasInfo(regIntMeasRedispReplyMsgBO.getMeasInfoBO());
        tableRow.setEngStrgbatInfo(newEngStrgbatTimeCacheList);
        tableRow.setStrgbatNmInfo(regIntMeasRedispReplyMsgBO
            .getStrgbatNmInfoBO());
        tableRow.setStrgbatNmInfoToolTip(regIntMeasRedispReplyMsgBO
            .getStrgbatNmInfoBO());
        tableRow.setAlarmMeasCellInfo();
        tableRow.setMonitorToolTip(receptStatHashMap,
            regIntMeasRedispReplyMsgBO.getInstBilInfoBO(), regIntMeasDispCL
                .getTextHelper());

        //v2_2-14 追加開始
        // M系異常の場合はセル背景色を専用色に変更する。
        // ただし、すでに背景色が設定されているセル、
        // および警報情報・計測情報のセルは対象外とする
        if (wasBgColorChanged) {
            int groupRowCount = tableRow.getGroupRowCount();

            for (int i = 0; i < groupRowCount; i++) {
                IBaseTableRow row = tableRow.getTableRow(i);

                for (int j = 0; j < COLUMN_HEADER_SIZE - 1; j++) {
                    BaseCellStyle cellStyle = row.getCellStyleAt(j);
                    if (cellStyle.getBackground() == null) {
                        cellStyle.setBackground(bgColor);
                    } else {
                        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                    }
                }
            }
        //}
        } else {
            int groupRowCount = tableRow.getGroupRowCount();
            for (int i = 0; i < groupRowCount; i++) {
                IBaseTableRow row = tableRow.getTableRow(i);

                for (int j = 0; j < COLUMN_HEADER_SIZE - 1; j++) {
                    BaseCellStyle cellStyle = row.getCellStyleAt(j);
                    if (cellStyle.getBackground() == null) {
                        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                    }
                }
            }

        }
        //v2_2-14 追加終了

        return tableRow;
    }

    /**
     * <p>[概 要] 行の全てのアイテムの表示位置を中央表示に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRow 行
     */
    static void setAlignmentCenter(BaseTableRow tableRow) {

        for (int i = 0; i < COLUMN_HEADER_SIZE; i++) {
            BaseCellStyle cellStyle = tableRow.getCellStyleAt(i);
            //IV-V1-2-1 修正開始
            //cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
            //cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            //IV-V1-2-1 修正終了
        }
    }

    /**
     * <p>[概 要] 行に上側のボーダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRow 行
     */
    static void setBorderBottom(IBaseTableRow tableRow) {

        for (int i = 0; i < COLUMN_HEADER_SIZE; i++) {
            BaseCellStyle cellStyle = tableRow.getCellStyleAt(i);
            //IV-V1-2-1 修正開始
            MyBevelBorder cellBorder = null;
            //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
            //    | JCTableEnum.BORDERSIDE_BOTTOM);
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, cellStyle.getBorder().isTopDrawFlag(), 
                cellStyle.getBorder().isLeftDrawFlag(), true, cellStyle.getBorder().isRightDrawFlag());
            cellStyle.setBorder(cellBorder);
            //IV-V1-2-1 修正終了
        }
    }

    /**
     * <p>[概 要] 行に下側のボーダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRow 行
     */
    static void setBorderTop(IBaseTableRow tableRow) {

        for (int i = 0; i < COLUMN_HEADER_SIZE; i++) {
            BaseCellStyle cellStyle = tableRow.getCellStyleAt(i);
            //IV-V1-2-1 修正開始
            MyBevelBorder cellBorder = null;
            //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
            //    | JCTableEnum.BORDERSIDE_TOP);
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, cellStyle.getBorder().isLeftDrawFlag(), 
                cellStyle.getBorder().isBottomDrawFlag(), cellStyle.getBorder().isRightDrawFlag());
            cellStyle.setBorder(cellBorder);
            //IV-V1-2-1 修正終了
        }
    }

    /**
     * <p>[概 要] 行に上側のボーダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRow 行
     */
    static void setAlarmMeasBorderBottom(IBaseTableRow tableRow) {

        BaseCellStyle cellStyle = tableRow
            .getCellStyleAt(ALARM_MEAS_COLUMN_INDEX);
        //IV-V1-2-1 修正開始
        MyBevelBorder cellBorder = null;
        //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
        //    | JCTableEnum.BORDERSIDE_BOTTOM);
        cellBorder = new MyBevelBorder(BevelBorder.LOWERED, cellStyle.getBorder().isTopDrawFlag(), 
            cellStyle.getBorder().isLeftDrawFlag(), true, cellStyle.getBorder().isRightDrawFlag());
        cellStyle.setBorder(cellBorder);
        //IV-V1-2-1 修正終了
    }

    /**
     * <p>[概 要] 行の上側のボーダーを取り除きます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRow 行
     */
    static void clearAlarmMeasBorderBottom(IBaseTableRow tableRow) {

        BaseCellStyle cellStyle = tableRow
            .getCellStyleAt(ALARM_MEAS_COLUMN_INDEX);
        //IV-V1-2-1 修正開始
        MyBevelBorder cellBorder = null;
        //if ((cellStyle.getCellBorderSides() & JCTableEnum.BORDERSIDE_BOTTOM) != 0) {
            //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
            //    - JCTableEnum.BORDERSIDE_BOTTOM);
        //}
        cellBorder = new MyBevelBorder(BevelBorder.LOWERED, cellStyle.getBorder().isTopDrawFlag(), 
            cellStyle.getBorder().isLeftDrawFlag(), false, cellStyle.getBorder().isRightDrawFlag());
        cellStyle.setBorder(cellBorder);
        //IV-V1-2-1 修正終了
    }

    /**
     * <p>[概 要] 行に下側のボーダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRow 行
     */
    static void setAlarmMeasBorderTop(IBaseTableRow tableRow) {

        BaseCellStyle cellStyle = tableRow
            .getCellStyleAt(ALARM_MEAS_COLUMN_INDEX);
        //IV-V1-2-1 修正開始
        MyBevelBorder cellBorder = null;
        //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
        //    | JCTableEnum.BORDERSIDE_TOP);
        cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, cellStyle.getBorder().isLeftDrawFlag(), 
            cellStyle.getBorder().isBottomDrawFlag(), cellStyle.getBorder().isRightDrawFlag());
        cellStyle.setBorder(cellBorder);
        //IV-V1-2-1 修正終了
    }

    /**
     * <p>[概 要] 行の上側のボーダーを取り除きます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRow 行
     */
    static void clearAlarmMeasBorderTop(IBaseTableRow tableRow) {

        BaseCellStyle cellStyle = tableRow
            .getCellStyleAt(ALARM_MEAS_COLUMN_INDEX);
        //IV-V1-2-1 修正開始
        MyBevelBorder cellBorder = null;
        //if ((cellStyle.getCellBorderSides() & JCTableEnum.BORDERSIDE_TOP) != 0) {
            //cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
            //    - JCTableEnum.BORDERSIDE_TOP);
        //}
        cellBorder = new MyBevelBorder(BevelBorder.LOWERED, false, cellStyle.getBorder().isLeftDrawFlag(), 
            cellStyle.getBorder().isBottomDrawFlag(), cellStyle.getBorder().isRightDrawFlag());
        cellStyle.setBorder(cellBorder);
        //IV-V1-2-1 修正終了
    }

    /**
     * <p>[概 要] 折り返し行のボーダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param table 表示テーブル
     * @return 
     * @return テーブルデータ行
     */
    public void setVisibleBorder(BaseTable table, IBaseTableRowGroup group, int rowNum) {
        int viewRowIndex = (table.getRowIndexView(group) + rowNum);
        //IBaseTableRowGroup tableGroup = table.getTableRowGroup(viewRowIndex);
        //IBaseTableRow tablerow = tableGroup.getTableRow(rowNum);
        IBaseTableRow tablerow = table.getTableRow(viewRowIndex);
        for (int j = 0; j < COLUMN_HEADER_SIZE; j++) {
            MyBevelBorder cellBorder;
            BaseCellStyle cellStyle;
            cellStyle = tablerow.getCellStyleAt(j);
            cellBorder = cellStyle.getBorder();
            cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
            cellStyle.setBorder(cellBorder);
            tablerow.setCellStyleAt(cellStyle, j);
        }
    }

    /**
     * <p>[概 要] 警報情報・計測情報のセルアイテムです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 福井 紀隆
     */
    static class AlarmMeasCellItem {

        /**
         * cellStyle です。
         */
        private BaseCellStyle cellStyle = null;

        /**
         * フィルタ属性です。
         * FILTER_ALARM
         * FILTER_MEAS
         * FILTER_STRGBAT_NM
         * FILTER_ELSE
         * のうちどれかが設定されます。
         */
        private int filterAttribute = 0;

        /**
         * value です。
         */
        private String value = null;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newFilterAttribute フィルタ属性
         */
        AlarmMeasCellItem(int newFilterAttribute) {

            filterAttribute = newFilterAttribute;
        }

        /**
         * <p>[概 要] cellStyle を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return cellStyle
         */
        public BaseCellStyle getCellStyle() {

            return cellStyle;
        }

        /**
         * <p>[概 要] フィルタ属性を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return フィルタ属性
         */
        public int getFilterAttribute() {

            return filterAttribute;
        }

        /**
         * <p>[概 要] value を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return value
         */
        public String getValue() {

            return value;
        }

        /**
         * <p>[概 要] cellStyleを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newCellStyle cellStyle
         */
        public void setCellStyle(BaseCellStyle newCellStyle) {

            cellStyle = newCellStyle;
        }

        /**
         * <p>[概 要] フィルタ属性を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newFilterAttribute フィルタ属性
         */
        public void setFilterAttribute(int newFilterAttribute) {

            filterAttribute = newFilterAttribute;
        }

        /**
         * <p>[概 要] value を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newValue value
         */
        public void setValue(String newValue) {

            value = newValue;
        }
    }
}

/*
 * $Log: RegIntMeasDispTableRow.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */