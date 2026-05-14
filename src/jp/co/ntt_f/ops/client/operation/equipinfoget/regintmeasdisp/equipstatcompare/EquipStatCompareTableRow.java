package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

//IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
//IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellItem;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
// v3_1-99 削除行
//import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.ntt_f.ops.common.constants.SetteiJyotaisbtCdConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.AlarmSnapInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.MeasSnapInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.OpeTimeSnapInfoGetRsltBO;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] 設備状態比較画面スプレッドシート（テーブル）の１行です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, JClass 6.4</p>
 * <p>[履 歴] 2006/04/03 CWK2-0025SI4 対応</p>
 * <p>[履 歴] 2006/05/15 伊藤正顕 CWK2-0121 FC 対応</p>
 * <p>[履 歴] 2006/07/05 伊藤正顕 CWK2-0070 PT2 対応</p>
 * <p>[履 歴] 2007/01/16 v2_2-6,15,28 変更</p>
 * <p>[履 歴] 2007/10/30 v3_1-99 変更</p>
 * <p>[履 歴] 2026/02/10 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/04/03 伊藤正顕 CWK2-0025 SI4 故障改修
 * @author 2006/05/15 伊藤正顕 CWK2-0121 FC 故障改修
 * @author 2006/07/05 伊藤正顕 CWK2-0070 PT2 故障改修
 * @author 2007/01/16 服部 俊平 v2_2-6,15,28 変更
 * @author 2007/10/30 原口 雅則 v3_1-99 変更
 * @author 2026/02/10 竹村 昇丸 IV-V1-2-1 変更
 */
final class EquipStatCompareTableRow extends BaseTableRowGroup {

    /**
     * テーブルの列長です。
     */
    private static final int COLUMN_LENGTH = 5;

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatCompareTableRow.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * カウンタです。
     */
    private int rowCount = 0;

    /**
     * 設備・号器情報です。
     */
    // v3_1-99 変更行
    //private EquipInfoGetRsltBO equipInfoGetRsltBO;
    private EquipInfoGetRsltBO equipInfoGetRsltBO = null;

    /**
     * 設備状態比較画面です。
     */
    private EquipStatCompareCL equipStatCompareCL;

    /**
     * データ行のヘッダ行数です。
     */
    private static final int ROW_HEADER_SIZE = 2;

    /**
     * カラムヘッダサイズです。
     */
    static final int COLUMN_HEADER_SIZE = 5;

    /**
     * －（ハイフン）です。
     */
    private static final String HYPHEN_ZEN = "－";

    /**
     * 半角スペースです。
     */
    private static final String SPACE_HAN = " ";

    /**
     * 全角スペースです。
     */
    private static final String SPACE_ZEN = "　";

    /**
     * 全角スラッシュです。
     */
    private static final String SLASH_ZEN = "／";

    /**
     * セパレータです。
     */
    private static final String SEPARATOR = SPACE_HAN + SLASH_ZEN + SPACE_HAN;

    /**
     * 全角スペース４桁です。
     */
    private static final String SPACE_ZEN4 = "　　　　";

    /**
     * 設備有無（なし）です。
     */
    private static final int NO_EQUIP = 0;

    /**
     * ファイル出力用データクラスです。
     */
    private FileOutData outData = null;

    /**
     * 行が非表示かどうかを判定するフラグです。
     */
    private boolean isHidden = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipStatCompareCL 設備状態比較画面
     */
    private EquipStatCompareTableRow(EquipStatCompareCL newEquipStatCompareCL) {

        super(COLUMN_HEADER_SIZE);
        equipStatCompareCL = newEquipStatCompareCL;
        // ヘッダ行の領域を確保する。
        for (int i = 0; i < ROW_HEADER_SIZE; i++) {

            this.addTableRow(createTableRow());
        }
        // ファイル出力用のデータクラスを作成します。
        outData = new FileOutData();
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
     * <p>[概 要] セルスタイルを作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex 列インデックス
     * @return セルスタイル
     */
    static BaseCellStyle createCellStyle(int columnIndex) {

        BaseCellStyle cellStyle = new BaseCellStyle();
        cellStyle.setEditable(false);
        //IV-V1-2-1 修正開始
        //int cellBorderSides = JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
        MyBevelBorder cellBorder = null;
        cellBorder = new MyBevelBorder(BevelBorder.RAISED,false,true,false,true);
        //IV-V1-2-1 修正終了
        if (columnIndex == 3 || columnIndex == 4) {
            cellStyle.setHorizontalAlignment(BaseLabel.RIGHT);
        }
        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        //IV-V1-2-1 修正行
        //cellStyle.setCellBorderSides(cellBorderSides);
        cellStyle.setBorder(cellBorder);
        return cellStyle;
    }


    /**
     * <p>[概 要] 列ヘッダを生成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp 設備状態比較画面受取パラメータ
     * @return 列ヘッダ
     */
    //IV-V1-2-1 修正行
    //static BaseTableRow createColumnHeader(EquipStatCompareCP cp) {
    static BaseTableRowGroup createColumnHeader(EquipStatCompareCP cp) {

        BaseTableRow columnHeader = new BaseTableRow(COLUMN_LENGTH);

        columnHeader.setValueAt("フロア", 0);
        columnHeader.setValueAt("設備・号器", 1);
        columnHeader.setValueAt("設備状態", 2);
        //IV-V1-2-1 修正開始
        //columnHeader.setValueAt(TextHelper.createKirokuMdtText(cp.getKirokuMdt1()) + "\nの設備状態", 3);
        //columnHeader.setValueAt(TextHelper.createKirokuMdtText(cp.getKirokuMdt2()) + "\nの設備状態", 4);
        columnHeader.setValueAt(TextHelper.createKirokuMdtText(cp.getKirokuMdt1()), 3);
        columnHeader.setValueAt(TextHelper.createKirokuMdtText(cp.getKirokuMdt2()), 4);
        columnHeader.setHeight(20);
        //columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 0);
        //columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 1);
        //columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 2);
        //columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 3);
        //columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 4);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(0), 0);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(0), 1);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(0), 2);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(0), 3);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(0), 4);
        //IV-V1-2-1 修正終了
        //IV-V1-2-1 追加開始
        BaseTableRowGroup columnHeaderGroup = new BaseTableRowGroup(COLUMN_LENGTH,2,0);
        columnHeaderGroup.addTableRow(columnHeader);

        // テーブルヘッダー初期化
        BaseTableRow columnHeaderBottom = null;
        // テーブルヘッダー生成
        columnHeaderBottom = new BaseTableRow(COLUMN_LENGTH);
        columnHeaderBottom.setValueAt("の設備状態", 3);
        columnHeaderBottom.setValueAt("の設備状態", 4);
        columnHeaderBottom.setCellStyleAt(createColumnHeaderCellStyle(1), 0);
        columnHeaderBottom.setCellStyleAt(createColumnHeaderCellStyle(1), 1);
        columnHeaderBottom.setCellStyleAt(createColumnHeaderCellStyle(1), 2);
        columnHeaderBottom.setCellStyleAt(createColumnHeaderCellStyle(1), 3);
        columnHeaderBottom.setCellStyleAt(createColumnHeaderCellStyle(1), 4);
        columnHeaderGroup.addTableRow(columnHeaderBottom);

        return columnHeaderGroup;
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
     * <p>[概 要] テーブル行を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipStatCompareCL 設備状態比較画面
     * @param equipInfo 設備・号器情報
     * @param alarmInfo 警報スナップ情報
     * @param measInfo 計測スナップ情報
     * @param opeTimeInfo 運転時間スナップ情報
     * @return テーブル行
     */
    static EquipStatCompareTableRow createTableRow(
                    EquipStatCompareCL equipStatCompareCL,
                    EquipInfoGetRsltBO equipInfo,
                    AlarmSnapInfoGetRsltBO[] alarmInfo,
                    MeasSnapInfoGetRsltBO[] measInfo,
                    OpeTimeSnapInfoGetRsltBO[] opeTimeInfo) {

        EquipStatCompareTableRow tableRow = new EquipStatCompareTableRow(equipStatCompareCL);
        tableRow.setAlarmInfo(equipInfo, alarmInfo);
        tableRow.setMeasInfo(equipInfo, measInfo);
        tableRow.setOpeTimeInfo(equipInfo, opeTimeInfo);
        tableRow.setEquipInfo(equipInfo);

        return tableRow;
    }


    /**
     * <p>[概 要] 列ヘッダのセルのセルスタイルを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セルスタイル
     */
    //private static BaseCellStyle createColumnHeaderCellStyle() {
    private static BaseCellStyle createColumnHeaderCellStyle(int rowNum) {

        BaseCellStyle cellStyle = new BaseCellStyle();
        // 水平方向はセンタリング
        cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
        // 垂直方向はセンタリング
        cellStyle.setVerticalAlignment(BaseLabel.CENTER);
        //IV-V1-2-1 追加行
        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_COLUMN);
        // 編集不可
        cellStyle.setEditable(false);
        // セルボーダーは内部のセル及びラベルが浮き出して表示されるボーダー
        //IV-V1-2-1 変更開始
        //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
        
        MyBevelBorder cellBorder = null;
        if (rowNum == 0) {
            cellBorder = new MyBevelBorder(BevelBorder.RAISED,true,true,false,true);
            cellStyle.setBorder(cellBorder);
        } else if (rowNum == 1){
            cellBorder = new MyBevelBorder(BevelBorder.RAISED,false,true,true,true);
            cellStyle.setBorder(cellBorder);
        }
        //IV-V1-2-1 変更終了
        
        return cellStyle;
    }


    /**
     * <p>[概 要] 設備・号器情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipInfoBO 設備・号器情報
     */
    private void setEquipInfo(EquipInfoGetRsltBO equipInfoBO) {

        this.setEquipInfoGetRsltBO(equipInfoBO);

        String sotiCnm = StringUtil.rightPadding(equipInfoBO.getSotiCnm(), SPACE_HAN, 31)
            + StringUtil.leftPadding(String.valueOf(equipInfoBO.getGoki()), SPACE_HAN, 4);

        IBaseTableRow row1 = getTableRow(0);
        IBaseTableRow row2 = getTableRow(1);
        row1.setValueAt(equipInfoBO.getFloorNm(), 0);
        row1.setValueAt(sotiCnm, 1);
        row2.setValueAt(equipInfoBO.getSotiKnm(), 1);

        // ツールチップの作成
        //IV-V1-2-1 修正開始
        //addToolTipText(new JCCellRange(0, 1, getGroupRowCount() - 1, 1),
        //        TextHelper.createEquipToolTipText(equipInfoBO.getSisnkaiNm(),
        //                equipInfoBO.getSisnjgshNm()));
        addToolTipText(new BaseTableCellRange(0, 1, getGroupRowCount() - 1, 1),
            TextHelper.createEquipToolTipText(equipInfoBO.getSisnkaiNm(),
                    equipInfoBO.getSisnjgshNm()));
        //IV-V1-2-1 修正終了

        int maxRowCount = getGroupRowCount();

        BaseCellStyle cellStyle = null;
        // IV-V1-2-1 削除行
        //int cellBorderSide = 0;

        Color backgroundColor = null;

        // 線を引き直す & 色を塗り直す
        for (int row = 0; row < maxRowCount; row++) {

            IBaseTableRow tableRow = getTableRow(row);
            for (int col = 0; col < COLUMN_LENGTH; col++) {

                cellStyle = tableRow.getCellStyleAt(col);
                //IV-V1-2-1 修正開始
                //backgroundColor = cellStyle.getBackground();
                //cellBorderSide = cellStyle.getCellBorderSides();
                MyBevelBorder cellBorder = null;
                //cellBorder = cellStyle.getBorder();
                //IV-V1-2-1 修正終了

                //IV-V1-2-1 修正開始
                //boolean[] borderFlag = new boolean[4];
                if (col == 3) {
                    // 比較元の設備がない場合
                    if (equipInfoBO.getMotoStbUm() == NO_EQUIP) {
                        //borderFlag[0] = true;
                        //borderFlag[4] = true;
                        //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_LEFT;
                        backgroundColor = ScreenColorConstants.BACK_NO_EQUIP;
                    }
                } //else if (col == 4) {
                    // 比較先の設備がない場合
                    //if (equipInfoBO.getSakiStbUm() == NO_EQUIP) {
                        //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_LEFT;
                        //backgroundColor = ScreenColorConstants.BACK_NO_EQUIP;
                    //}
                //}
                // 最下行の場合は下線を引く
                //if (row == 0) {
                //    cellBorderSide |= JCTableEnum.BORDERSIDE_TOP;
                //} else if (row == maxRowCount - 1) {
                //    cellBorderSide |= JCTableEnum.BORDERSIDE_BOTTOM;
                //}
                //cellStyle.setCellBorderSides(cellBorderSide);
                //cellStyle.setBackground(backgroundColor);
                
                if (row == 0) {
                    cellBorder = new MyBevelBorder(BevelBorder.LOWERED,true,true,false,true);
                } else if (row == maxRowCount - 1) {
                  cellBorder = new MyBevelBorder(BevelBorder.LOWERED,false,true,true,true);
                } else {
                  cellBorder = new MyBevelBorder(BevelBorder.LOWERED,false,true,false,true);
                }
                cellStyle.setBorder(cellBorder);
                //IV-V1-2-1 修正終了
                tableRow.setCellStyleAt(cellStyle, col);
            }
        }
    }


    /**
     * <p>[概 要] 警報情報をスプレッドシートの表示形式に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipInfo 設備・号器情報
     * @param alarmInfo 警報スナップ情報
     */
    private void setAlarmInfo(EquipInfoGetRsltBO equipInfo, AlarmSnapInfoGetRsltBO[] alarmInfo) {

        // 警報情報を作成し設定
        int length = alarmInfo.length;

        for (int i = 0; i < length; i++) {

            Color backgroundColor = null;
            boolean iOccrRecvr = false;

            // 発生・復旧した警報であるかどうか
            if (alarmInfo[i].getMotKhatuDt() == null
             || alarmInfo[i].getSakKhatuDt() == null) {
                iOccrRecvr = true;
                // 背景色の設定
                backgroundColor = ScreenColorConstants.BACK_OCCR_RECVR;
            }

            // １行目～３行目のセル情報
            BaseTableCellItem[][] cellItem = new BaseTableCellItem[3][3];
            StringBuffer[][] alarm = new StringBuffer[3][3];
            BaseCellStyle[] cellStyle = new BaseCellStyle[3];
            //IV-V1-2-1 追加行
            MyBevelBorder[] cellBorder = new MyBevelBorder[3];

            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    cellItem[j][k] = new BaseTableCellItem();
                    alarm[j][k] = new StringBuffer();
                }
            }

            // 警報情報１行目
            String keihousbtNm = null;      // 警報種別名称
            String keihouNm = null;         // 警報内容名称
            String motKhatuDt = "";         // 比較元・警報発生日時
            String sakKhatuDt = "";         // 比較先・警報発生日時
            // 警報情報２行目
            String kyoyuFlgNm = null;       // 共有フラグ
            String taiouNm = null;          // 対応分類名称
            // 警報情報３行目
            String keisokuNm = null;        // 検出値／設定値名称
            String motSettei = null;        // 比較元・検出値／設定値
            String sakSettei = null;        // 比較先・検出値／設定値

            int    taiouCd = NullValueConstants.INT_NULL;   // 対応分類ＣＤ

            // 設備状態（３列目）は警報発生日時が設定されている方から情報を取得する
            if (alarmInfo[i].getMotKhatuDt() != null) {

                // 警報情報１行目
                keihousbtNm = alarmInfo[i].getMotKeihousbtNm();
                keihouNm = alarmInfo[i].getMotKeihouNm();
                // 警報情報２行目
                kyoyuFlgNm = alarmInfo[i].getMotKyoyuFlgNm();
                taiouNm = alarmInfo[i].getMotTaioubunruiNm();
                taiouCd = alarmInfo[i].getMotTaioubunruiCd();
                // 警報情報３行目
                if (alarmInfo[i].getMotSetteisbt1Nm() != null
                        || alarmInfo[i].getMotSetteisbt2Nm() != null) {

                    keisokuNm = alarmInfo[i].getMotSetteisbt1Nm()
                    + SLASH_ZEN
                    + alarmInfo[i].getMotSetteisbt2Nm();
                }
            } else {

                // 警報情報１行目
                keihousbtNm = alarmInfo[i].getSakKeihousbtNm();
                keihouNm = alarmInfo[i].getSakKeihouNm();
                // 警報情報２行目
                kyoyuFlgNm = alarmInfo[i].getSakKyoyuFlgNm();
                taiouNm = alarmInfo[i].getSakTaioubunruiNm();
                taiouCd = alarmInfo[i].getSakTaioubunruiCd();
                // 警報情報３行目
                if (alarmInfo[i].getSakSetteisbt1Nm() != null
                        || alarmInfo[i].getSakSetteisbt2Nm() != null) {

                    keisokuNm = alarmInfo[i].getSakSetteisbt1Nm()
                    + SLASH_ZEN
                    + alarmInfo[i].getSakSetteisbt2Nm();
                }
            }

            // 比較元・警報発生日時
            if (alarmInfo[i].getMotKeihousbtCd() != NullValueConstants.INT_NULL) {
                //v2_2-15 変更行
                //motKhatuDt = TextHelper.createKirokuMdtText(alarmInfo[i].getMotKhatuDt());
                motKhatuDt = TextHelper.createKeihouMdtText(alarmInfo[i].getMotKhatuDt());
                // 警報日時識別が"0"（初期情報）の場合は半角「()」をつける
                if (alarmInfo[i].getMotKeihodtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                    motKhatuDt = "(" + motKhatuDt + ")";
                }
            }

            // 比較先・警報発生日時
            if (alarmInfo[i].getSakKeihousbtCd() != NullValueConstants.INT_NULL) {
                //v2_2-15 変更行
                //sakKhatuDt = TextHelper.createKirokuMdtText(alarmInfo[i].getSakKhatuDt());
                sakKhatuDt = TextHelper.createKeihouMdtText(alarmInfo[i].getSakKhatuDt());
                // 警報日時識別が"0"（初期情報）の場合は半角「()」をつける
                if (alarmInfo[i].getSakKeihodtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                    sakKhatuDt = "(" + sakKhatuDt + ")";
                }
            }

            // 比較元・検出値/設定値
            motSettei = createAlarmSetteiVal(equipInfo, alarmInfo[i], 1);
            // 比較先・検出値/設定値
            sakSettei = createAlarmSetteiVal(equipInfo, alarmInfo[i], 2);

            // ファイル出力用データのセット
            //v2_2-6 変更開始
            //outData.addKeihoSbtNm(keihousbtNm);
            //outData.addKeihouNm(keihouNm);
            //outData.addTaioubunruiNm(taiouNm);
            //outData.addKyoyuFlgNm(kyoyuFlgNm);
            //outData.addMotKhatuDt(motKhatuDt);
            //outData.addMotSetteiVal(motSettei);
            //outData.addSakKhatuDt(sakKhatuDt);
            //outData.addSakSetteiVal(sakSettei);

            String compareResult = null; // 比較結果

            if (iOccrRecvr) {
                compareResult = "●";
            }

            outData.addKeihoSbtNm(keihousbtNm);
            outData.addKeihoKeisokuNm(keihouNm);
            outData.addTaioubunruiNm(taiouNm);
            outData.addKyoyuFlgNm(kyoyuFlgNm);
            outData.addMotKDtKVal(motKhatuDt);
            outData.addMotSetteiVal(motSettei);
            outData.addSakKDtKVal(sakKhatuDt);
            outData.addSakSetteiVal(sakSettei);
            outData.addResultCompare(compareResult);
            //v2_2-6 変更終了

            // 警報情報１行目
            BaseTableRow row;
            row = (BaseTableRow) getTableRow(rowCount);
            if (row == null) {
                row = createTableRow();
                this.addTableRow(row);
            }
            rowCount++;

            // 設備状態
            alarm[0][0].append(StringUtil.rightPadding(keihousbtNm, SPACE_ZEN, 8));
            alarm[0][0].append(SPACE_HAN);
            alarm[0][0].append(keihouNm);

            // 比較元・設備状態
            alarm[0][1].append(motKhatuDt);
            // 比較先・設備状態
            alarm[0][2].append(sakKhatuDt);

            cellStyle[0] = row.getCellStyleAt(2);
            cellStyle[1] = row.getCellStyleAt(3);
            cellStyle[2] = row.getCellStyleAt(4);

            // 最初に追加した行に対して上線を引く
            //IV-V1-2-1 修正開始
            //cellStyle[0].setCellBorderSides(cellStyle[0].getCellBorderSides()
            //        | JCTableEnum.BORDERSIDE_TOP);
            //cellStyle[1].setCellBorderSides(cellStyle[1].getCellBorderSides()
            //        | JCTableEnum.BORDERSIDE_TOP);
            //cellStyle[2].setCellBorderSides(cellStyle[2].getCellBorderSides()
            //        | JCTableEnum.BORDERSIDE_TOP);
            for (int j = 0; j < 3; j++) {
              cellBorder[j] = cellStyle[j].getBorder();
              cellBorder[j] = new MyBevelBorder(BevelBorder.RAISED,true,cellBorder[j].isLeftDrawFlag(),
                  cellBorder[j].isBottomDrawFlag(),cellBorder[j].isRightDrawFlag());
              cellStyle[j].setBorder(cellBorder[j]);
            }
            //IV-V1-2-1 修正終了

            // 背景色の設定
            if (iOccrRecvr) {
                cellStyle[0].setBackground(backgroundColor);
                cellStyle[1].setBackground(backgroundColor);
                cellStyle[2].setBackground(backgroundColor);
            }

            cellItem[0][0].setCellStyle(cellStyle[0]);
            cellItem[0][0].setValue(alarm[0][0].toString());
            cellItem[0][1].setCellStyle(cellStyle[1]);
            cellItem[0][1].setValue(alarm[0][1].toString());
            cellItem[0][2].setCellStyle(cellStyle[2]);
            cellItem[0][2].setValue(alarm[0][2].toString());

            row.setTableCellItemAt(cellItem[0][0], 2);
            row.setTableCellItemAt(cellItem[0][1], 3);
            row.setTableCellItemAt(cellItem[0][2], 4);

            // 警報情報２行目
            // 共有フラグと対応分類がない場合は処理しない。
            if (!kyoyuFlgNm.equals(SPACE_ZEN4) || taiouCd != NullValueConstants.INT_NULL) {
                row = (BaseTableRow) getTableRow(rowCount);
                if (row == null) {
                    row = createTableRow();
                    this.addTableRow(row);
                }
                rowCount++;

                // 設備状態
                alarm[1][0].append(kyoyuFlgNm);
                alarm[1][0].append(SPACE_HAN);
                alarm[1][0].append(StringUtil.rightPadding(taiouNm, SPACE_ZEN, 30));

                // 比較元・設備状態はない
                // 比較先・設備状態はない

                cellStyle[0] = row.getCellStyleAt(2);
                cellStyle[1] = row.getCellStyleAt(3);
                cellStyle[2] = row.getCellStyleAt(4);

                // 背景色の設定
                if (iOccrRecvr) {
                    cellStyle[0].setBackground(backgroundColor);
                    cellStyle[1].setBackground(backgroundColor);
                    cellStyle[2].setBackground(backgroundColor);
                }

                cellItem[1][0].setCellStyle(cellStyle[0]);
                cellItem[1][0].setValue(alarm[1][0].toString());
                cellItem[1][1].setCellStyle(cellStyle[1]);
                cellItem[1][2].setCellStyle(cellStyle[2]);

                row.setTableCellItemAt(cellItem[1][0], 2);
                row.setTableCellItemAt(cellItem[1][1], 3);
                row.setTableCellItemAt(cellItem[1][2], 4);
            }

            // 警報情報３行目
            if (keisokuNm != null) {

                row = (BaseTableRow) getTableRow(rowCount);
                if (row == null) {
                    row = createTableRow();
                    this.addTableRow(row);
                }
                rowCount++;

                // 設備状態
                alarm[2][0].append(SPACE_ZEN4);
                alarm[2][0].append(SPACE_HAN);
                alarm[2][0].append(keisokuNm);

                // 比較元・設備状態
                alarm[2][1].append(motSettei);
                // 比較先・設備状態
                alarm[2][2].append(sakSettei);

                cellStyle[0] = row.getCellStyleAt(2);
                cellStyle[1] = row.getCellStyleAt(3);
                cellStyle[2] = row.getCellStyleAt(4);

                // 背景色の設定
                if (iOccrRecvr) {
                    cellStyle[0].setBackground(backgroundColor);
                    cellStyle[1].setBackground(backgroundColor);
                    cellStyle[2].setBackground(backgroundColor);
                }

                cellItem[2][0].setCellStyle(cellStyle[0]);
                cellItem[2][0].setValue(alarm[2][0].toString());
                cellItem[2][1].setCellStyle(cellStyle[1]);
                cellItem[2][1].setValue(alarm[2][1].toString());
                cellItem[2][2].setCellStyle(cellStyle[2]);
                cellItem[2][2].setValue(alarm[2][2].toString());

                row.setTableCellItemAt(cellItem[2][0], 2);
                row.setTableCellItemAt(cellItem[2][1], 3);
                row.setTableCellItemAt(cellItem[2][2], 4);
            }

            // 最後に追加した行に対して下線を引く
            cellStyle[0] = row.getCellStyleAt(2);
            cellStyle[1] = row.getCellStyleAt(3);
            cellStyle[2] = row.getCellStyleAt(4);

            //IV-V1-2-1 修正開始
            //cellStyle[0].setCellBorderSides(cellStyle[0].getCellBorderSides()
            //        | JCTableEnum.BORDERSIDE_BOTTOM);
            //cellStyle[1].setCellBorderSides(cellStyle[1].getCellBorderSides()
            //        | JCTableEnum.BORDERSIDE_BOTTOM);
            //cellStyle[2].setCellBorderSides(cellStyle[2].getCellBorderSides()
            //        | JCTableEnum.BORDERSIDE_BOTTOM);
            for (int j = 0; j < 3; j++) {
              cellBorder[j] = cellStyle[j].getBorder();
              cellBorder[j] = new MyBevelBorder(BevelBorder.RAISED,cellBorder[j].isTopDrawFlag(),
                  cellBorder[j].isLeftDrawFlag(),true,cellBorder[j].isRightDrawFlag());
              cellStyle[j].setBorder(cellBorder[j]);
            }
            //IV-V1-2-1 修正終了

            row.setCellStyleAt(cellStyle[0], 2);
            row.setCellStyleAt(cellStyle[1], 3);
            row.setCellStyleAt(cellStyle[2], 4);

            // 最後に追加した行の次行に対して上線を引く
            setTopBorderLine();
        }
    }


    /**
     * <p>[概 要] 計測情報をスプレッドシートの表示形式に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipInfo 設備・号器情報
     * @param measInfo 計測スナップ情報
     */
    private void setMeasInfo(EquipInfoGetRsltBO equipInfo, MeasSnapInfoGetRsltBO[] measInfo) {

        int length = measInfo.length;

        // 計測情報
        for (int i = 0; i < length; i++) {

            // セル情報
            BaseTableCellItem[] cellItem = new BaseTableCellItem[3];
            StringBuffer[] alarm = new StringBuffer[3];
            BaseCellStyle[] cellStyle = new BaseCellStyle[3];
            //IV-V1-2-1 追加行
            MyBevelBorder[] cellBorder = new MyBevelBorder[3];

            for (int j = 0; j < 3; j++) {
                cellItem[j] = new BaseTableCellItem();
                alarm[j] = new StringBuffer();
            }

            String keisokuNm = null;        // 検出値／設定値名称
            String motKeisoku = null;       // 比較元・計測値
            String sakKeisoku = null;       // 比較先・計測値

            // 計測内容はエラーコードが設定されている側から設定
            if (measInfo[i].getMotKeisokuErrCd() != NullValueConstants.INT_NULL) {
                // 計測値エラーコードが「未取得」の場合は
                // 計測内容に"－"を表示する。
                if (measInfo[i].getMotKeisokuErrCd() == KeisokuErrCdConstants.INITIAL_VALUE) {
                    keisokuNm = HYPHEN_ZEN;
                } else {
                    keisokuNm = measInfo[i].getMotKeisokuNm();
                }
            } else if (measInfo[i].getSakKeisokuErrCd() != NullValueConstants.INT_NULL) {
                // 計測値エラーコードが「未取得」の場合は
                // 計測内容に"－"を表示する。
                if (measInfo[i].getSakKeisokuErrCd() == KeisokuErrCdConstants.INITIAL_VALUE) {
                    keisokuNm = HYPHEN_ZEN;
                } else {
                    keisokuNm = measInfo[i].getSakKeisokuNm();
                }
            }

            // 比較元・計測値
            motKeisoku = createMeasSetteiVal(equipInfo, measInfo[i], 1);
            // 比較先・計測値
            sakKeisoku = createMeasSetteiVal(equipInfo, measInfo[i], 2);

            // ファイル出力用データのセット
            //v2_2-6 変更開始
            //outData.addKeisokuNm(keisokuNm);
            //outData.addMotKeisokuVal(motKeisoku);
            //outData.addSakKeisokuVal(sakKeisoku);

            outData.addKeihoSbtNm(null);
            outData.addKeihoKeisokuNm(keisokuNm);
            outData.addTaioubunruiNm(null);
            outData.addKyoyuFlgNm(null);
            outData.addMotKDtKVal(motKeisoku);
            outData.addMotSetteiVal(null);
            outData.addSakKDtKVal(sakKeisoku);
            outData.addSakSetteiVal(null);
            outData.addResultCompare(null);
            //v2_2-6 変更終了

            // 計測情報
            BaseTableRow row;
            row = (BaseTableRow) getTableRow(rowCount);
            if (row == null) {
                row = createTableRow();
                this.addTableRow(row);
            }
            rowCount++;

            // 設備状態
            alarm[0].append(SPACE_ZEN4);
            alarm[0].append(SPACE_HAN);
            alarm[0].append(TextHelper.nullToEmpty(keisokuNm));

            // 比較元・設備状態
            alarm[1].append(motKeisoku);
            // 比較先・設備状態
            alarm[2].append(sakKeisoku);

            cellStyle[0] = row.getCellStyleAt(2);
            cellStyle[1] = row.getCellStyleAt(3);
            cellStyle[2] = row.getCellStyleAt(4);

            // 枠線の設定
            if (i == 0) {
            //IV-V1-2-1 修正開始
                //cellStyle[0].setCellBorderSides(cellStyle[0].getCellBorderSides()
                //        | JCTableEnum.BORDERSIDE_TOP);
                //cellStyle[1].setCellBorderSides(cellStyle[1].getCellBorderSides()
                //        | JCTableEnum.BORDERSIDE_TOP);
                //cellStyle[2].setCellBorderSides(cellStyle[2].getCellBorderSides()
                //        | JCTableEnum.BORDERSIDE_TOP);
              for (int j = 0; j < 3; j++) {
                cellBorder[j] = cellStyle[j].getBorder();
                cellBorder[j] = new MyBevelBorder(BevelBorder.RAISED,true,cellBorder[j].isLeftDrawFlag(),
                    cellBorder[j].isBottomDrawFlag(),cellBorder[j].isRightDrawFlag());
                cellStyle[j].setBorder(cellBorder[j]);
              }
              }
              if (i == length - 1) {
                //cellStyle[0].setCellBorderSides(cellStyle[0].getCellBorderSides()
                //        | JCTableEnum.BORDERSIDE_BOTTOM);
                //cellStyle[1].setCellBorderSides(cellStyle[1].getCellBorderSides()
                //        | JCTableEnum.BORDERSIDE_BOTTOM);
                //cellStyle[2].setCellBorderSides(cellStyle[2].getCellBorderSides()
                //        | JCTableEnum.BORDERSIDE_BOTTOM);
              for (int j = 0; j < 3; j++) {
                cellBorder[j] = cellStyle[j].getBorder();
                cellBorder[j] = new MyBevelBorder(BevelBorder.RAISED,cellBorder[j].isTopDrawFlag(),
                    cellBorder[j].isLeftDrawFlag(),true,cellBorder[j].isRightDrawFlag());
                cellStyle[j].setBorder(cellBorder[j]);
              }
              }

              cellItem[0].setCellStyle(cellStyle[0]);
              cellItem[0].setValue(alarm[0].toString());
              cellItem[1].setCellStyle(cellStyle[1]);
              cellItem[1].setValue(alarm[1].toString());
              cellItem[2].setCellStyle(cellStyle[2]);
              cellItem[2].setValue(alarm[2].toString());

              row.setTableCellItemAt(cellItem[0], 2);
              row.setTableCellItemAt(cellItem[1], 3);
              row.setTableCellItemAt(cellItem[2], 4);
              //IV-V1-2-1 修正終了
        }
        // 最後に追加した行の次行に対して上線を引く
        setTopBorderLine();
    }


    /**
     * <p>[概 要] エンジン運転時間情報をスプレッドシートの表示形式に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipInfo 設備・号器情報
     * @param opeTimeInfo 運転時間スナップ情報
     */
    private void setOpeTimeInfo(EquipInfoGetRsltBO equipInfo, OpeTimeSnapInfoGetRsltBO[] opeTimeInfo) {

        int length = opeTimeInfo.length;

        // エンジン運転時間情報
        for (int i = 0; i < length; i++) {

            // １行目～３行目のセル情報
            BaseTableCellItem[] cellItem = new BaseTableCellItem[3];
            StringBuffer[] alarm = new StringBuffer[3];

            BaseCellStyle[] cellStyle = new BaseCellStyle[3];
            //IV-V1-2-1 追加行
            MyBevelBorder[] cellBorder = new MyBevelBorder[3];

            for (int j = 0; j < 3; j++) {
                cellItem[j] = new BaseTableCellItem();
                alarm[j] = new StringBuffer();
            }

            String untenTmNm = null;        // 運転時間名称

            String motUntenTm = null;       // 比較元・エンジン運転可能時間／蓄電池放電残時間
            String sakUntenTm = null;       // 比較先・エンジン運転可能時間／蓄電池放電残時間

            // 設備状態
            if (opeTimeInfo[i].getMotEngbatsbtCd() != null) {
                untenTmNm = opeTimeInfo[i].getMotUntenTmNm();
            } else {
                untenTmNm = opeTimeInfo[i].getSakUntenTmNm();
            }

            // v2_2-28 追加開始
            if (untenTmNm == null) {
                untenTmNm = "";
            }
            // v2_2-28 追加終了

            // 比較元・運転時間
            motUntenTm = createOpeTimeUntenTm(equipInfo, opeTimeInfo[i], 1);
            // 比較先・運転時間
            sakUntenTm = createOpeTimeUntenTm(equipInfo, opeTimeInfo[i], 2);

            // ファイル出力用データのセット
            //v2_2-6 変更開始
            //if (EngBatSbtCdConstants.ENGINE.equals(opeTimeInfo[i].getMotEngbatsbtCd())) {
            //    outData.addMotEngUntenTm(motUntenTm);
            //} else if (EngBatSbtCdConstants.BAT_48V.equals(opeTimeInfo[i].getMotEngbatsbtCd())
            //        || EngBatSbtCdConstants.BAT_OTHER.equals(opeTimeInfo[i].getMotEngbatsbtCd())) {
            //    outData.addMotBatUntenTm(motUntenTm);
            //}
            //if (EngBatSbtCdConstants.ENGINE.equals(opeTimeInfo[i].getSakEngbatsbtCd())) {
            //    outData.addSakEngUntenTm(sakUntenTm);
            //} else if (EngBatSbtCdConstants.BAT_48V.equals(opeTimeInfo[i].getSakEngbatsbtCd())
            //        || EngBatSbtCdConstants.BAT_OTHER.equals(opeTimeInfo[i].getSakEngbatsbtCd())) {
            //    outData.addSakBatUntenTm(sakUntenTm);
            //}

            String keihoNm = null; // 警報内容／計測内容

            if (EngBatSbtCdConstants.ENGINE.equals(opeTimeInfo[i].getMotEngbatsbtCd())
                    || EngBatSbtCdConstants.ENGINE.equals(opeTimeInfo[i].getSakEngbatsbtCd())) {
                keihoNm = "ENG運転可能時間";
            } else if ((EngBatSbtCdConstants.BAT_48V.equals(opeTimeInfo[i].getMotEngbatsbtCd())
                        || EngBatSbtCdConstants.BAT_OTHER.equals(opeTimeInfo[i].getMotEngbatsbtCd()))
                    || (EngBatSbtCdConstants.BAT_48V.equals(opeTimeInfo[i].getSakEngbatsbtCd())
                        || EngBatSbtCdConstants.BAT_OTHER.equals(opeTimeInfo[i].getSakEngbatsbtCd()))) {
                // v3_1-99 変更行
                //keihoNm = "蓄電池放電残時間";
                keihoNm = "蓄電池耐用保持時間";
            }

            outData.addKeihoSbtNm(null);
            outData.addKeihoKeisokuNm(keihoNm);
            outData.addTaioubunruiNm(null);
            outData.addKyoyuFlgNm(null);
            outData.addMotKDtKVal(motUntenTm);
            outData.addMotSetteiVal(null);
            outData.addSakKDtKVal(sakUntenTm);
            outData.addSakSetteiVal(null);
            outData.addResultCompare(null);
            //v2_2-6 変更終了

            BaseTableRow row;
            row = (BaseTableRow) getTableRow(rowCount);
            if (row == null) {
                row = createTableRow();
                this.addTableRow(row);
            }
            rowCount++;

            // 設備状態
            alarm[0].append(SPACE_ZEN4);
            alarm[0].append(SPACE_HAN);
            alarm[0].append(untenTmNm);

            // 比較元・設備状態
            alarm[1].append(motUntenTm);
            // 比較先・設備状態
            alarm[2].append(sakUntenTm);

            cellStyle[0] = row.getCellStyleAt(2);
            cellStyle[1] = row.getCellStyleAt(3);
            cellStyle[2] = row.getCellStyleAt(4);

            // 枠線の設定
            // エンジン運転時間情報は１行で１明細なので全て囲う
            //IV-V1-2-1 修正開始
            //cellStyle[0].setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
            //cellStyle[1].setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
            //cellStyle[2].setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
            for (int j = 0; j < 3; j++) {
              cellBorder[j] = cellStyle[j].getBorder();
              cellBorder[j] = new MyBevelBorder(BevelBorder.RAISED,true,true,true,true);
              cellStyle[j].setBorder(cellBorder[j]);
            }
            //IV-V1-2-1 修正終了

            cellItem[0].setCellStyle(cellStyle[0]);
            cellItem[0].setValue(alarm[0].toString());
            cellItem[1].setCellStyle(cellStyle[1]);
            cellItem[1].setValue(alarm[1].toString());
            cellItem[2].setCellStyle(cellStyle[2]);
            cellItem[2].setValue(alarm[2].toString());

            row.setTableCellItemAt(cellItem[0], 2);
            row.setTableCellItemAt(cellItem[1], 3);
            row.setTableCellItemAt(cellItem[2], 4);

            // 最後に追加した行の次行に対して上線を引く
            setTopBorderLine();
        }
    }


    /**
     * <p>[概 要] 検出値/設定値を表示形式に編集し、それを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equip 設備・号器情報
     * @param alarm 警報スナップ情報
     * @param kbn 比較元か比較先かを判定する区分
     * @return 検出値/設定値
     */
    private String createAlarmSetteiVal(EquipInfoGetRsltBO equip,
            AlarmSnapInfoGetRsltBO alarm, int kbn) {

        int keihoSibtCd;            // 警報識別ＣＤ
        int keisokutansisbtCd;      // 計測端子種別ＣＤ
        BigDecimal settei1;         // 検出値/設定値１
        BigDecimal settei2;         // 検出値/設定値２
        String keisokutaniNm;       // 計測単位名称
        String kyokusei;            // 極性
        int keisokuErrCd;           // 計測値エラーコード
        String keisokuErrNm;        // 計測値エラー名称
        //v2_2-28 追加開始
        int jyotaiSbtCd;            // 設定値状態識別ＣＤ
        String jyotaiSbtNm;         // 設定値状態識別名称
        //v2_2-28 追加終了

        StringBuffer retVal = new StringBuffer();

        if (kbn == 1) {
            keihoSibtCd = alarm.getMotKeihoSibtCd();
            keisokutansisbtCd = alarm.getMotKeisokutansisbtCd();
            settei1 = alarm.getMotSettei1();
            settei2 = alarm.getMotSettei2();
            keisokutaniNm = alarm.getMotKeisokutaniNm();
            kyokusei = alarm.getMotKyokusei();
            keisokuErrCd = alarm.getMotKeisokuErrCd();
            keisokuErrNm = alarm.getMotKeisokuErrNm();
            //v2_2-28 追加開始
            jyotaiSbtCd = alarm.getMotSetteiJyotaiSbtCd();
            jyotaiSbtNm = alarm.getMotSetteiJyotaiSbtNm();
            //v2_2-28 追加終了
        } else {
            keihoSibtCd = alarm.getSakKeihoSibtCd();
            keisokutansisbtCd = alarm.getSakKeisokutansisbtCd();
            settei1 = alarm.getSakSettei1();
            settei2 = alarm.getSakSettei2();
            keisokutaniNm = alarm.getSakKeisokutaniNm();
            kyokusei = alarm.getSakKyokusei();
            keisokuErrCd = alarm.getSakKeisokuErrCd();
            keisokuErrNm = alarm.getSakKeisokuErrNm();
            //v2_2-28 追加開始
            jyotaiSbtCd = alarm.getSakSetteiJyotaiSbtCd();
            jyotaiSbtNm = alarm.getSakSetteiJyotaiSbtNm();
            //v2_2-28 追加終了
        }

        // 計測しきい値警報と時間しきい値警報以外は無視する。
        if (keihoSibtCd != KeihoSibtCdConstants.MEAS_THRESHOLD
                && keihoSibtCd != KeihoSibtCdConstants.TIME_THRESHOLD) {

            return "";
        }

        // 計測値エラーコード（計測値異常と計測不能以外はありえないものとする）
        if (keisokuErrCd == KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE
                || keisokuErrCd == KeisokuErrCdConstants.MEASUREMENT_BAD) {
            return keisokuErrNm;
        }

        // 計測しきい値警報の場合
        if (keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD) {

            String setteiVal = null;    // 設定値
            String keisokuVal = null;   // 計測値

            // 設備Ｉ／Ｆ種別ＣＤ
            // SNMP以外
            if (equip.getSotiIfCd() != SotiIfCdConstants.SNMP) {

                // 計測端子種別ＣＤ
                // 一般
                if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.GENERAL) {

                    // 設定値
                    //v2_2-28 変更開始
                    //setteiVal = TextHelper.formatNum43(kyokusei, settei2);
                    if (jyotaiSbtCd == SetteiJyotaisbtCdConstants.DATA_MAKING) {
                        setteiVal = jyotaiSbtNm;
                    } else {
                        setteiVal = TextHelper.formatNum43(kyokusei, settei2);
                    }
                    //v2_2-28 変更終了

                    // 計測値
                    keisokuVal = TextHelper.formatNum43(kyokusei, settei1);

                    retVal.append(keisokuVal);
                    retVal.append(SEPARATOR);
                    retVal.append(setteiVal);
                    retVal.append(SPACE_ZEN);
                    retVal.append(keisokutaniNm);

                // 時間
                } else if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.TIME) {

                    // 設定値
                    //CWK2-0070PT2 修正開始
                    //setteiVal = TextHelper.formatTimeAlarm(settei2);
                    //v2_2-28 変更開始
                    //setteiVal = TextHelper.formatTimeAlarm(kyokusei, settei2);
                    if (jyotaiSbtCd == SetteiJyotaisbtCdConstants.DATA_MAKING) {
                        setteiVal = jyotaiSbtNm;
                    } else {
                        setteiVal = TextHelper.formatTimeAlarm(kyokusei, settei2);
                    }
                    //v2_2-28 変更終了
                    //CWK2-0070PT2 修正終了

                    // 計測値
                    //CWK2-0070PT2 修正開始
                    //keisokuVal = TextHelper.formatTimeAlarm(settei1);
                    keisokuVal = TextHelper.formatTimeAlarm(kyokusei, settei1);
                    //CWK2-0070PT2 修正終了

                    retVal.append(keisokuVal);
                    retVal.append(SEPARATOR);
                    retVal.append(setteiVal);
                    retVal.append(SPACE_ZEN);
                    retVal.append(keisokutaniNm);
                }

            // SNMP
            } else {

                // 計測端子種別ＣＤ
                // 一般
                if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.GENERAL) {

                    // 設定値
                    //v2_2-28 変更開始
                    //setteiVal = TextHelper.formatNum8(kyokusei, settei2);
                    if (jyotaiSbtCd == SetteiJyotaisbtCdConstants.DATA_MAKING) {
                        setteiVal = jyotaiSbtNm;
                    } else {
                        setteiVal = TextHelper.formatNum8(kyokusei, settei2);
                    }
                    //v2_2-28 変更終了

                    // 計測値
                    keisokuVal = TextHelper.formatNum8(kyokusei, settei1);

                    retVal.append(keisokuVal);
                    retVal.append(SEPARATOR);
                    retVal.append(setteiVal);
                    retVal.append(SPACE_ZEN);
                    retVal.append(keisokutaniNm);

                // 時間
                } else if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.TIME) {

                    // 設定値
                    //CWK2-0070PT2 修正開始
                    //setteiVal = TextHelper.formatTimeAlarm(settei2);
                    //v2_2-28 変更開始
                    //setteiVal = TextHelper.formatTimeAlarm(kyokusei, settei2);
                    if (jyotaiSbtCd == SetteiJyotaisbtCdConstants.DATA_MAKING) {
                        setteiVal = jyotaiSbtNm;
                    } else {
                        setteiVal = TextHelper.formatTimeAlarm(kyokusei, settei2);
                    }
                    //v2_2-28 変更終了
                    //CWK2-0070PT2 修正終了

                    // 計測値
                    //CWK2-0070PT2 修正開始
                    //keisokuVal = TextHelper.formatTimeAlarm(settei1);
                    keisokuVal = TextHelper.formatTimeAlarm(kyokusei, settei1);
                    //CWK2-0070PT2 修正終了

                    retVal.append(keisokuVal);
                    retVal.append(SEPARATOR);
                    retVal.append(setteiVal);
                    retVal.append(SPACE_ZEN);
                    retVal.append(keisokutaniNm);
                }
            }

        // 時間しきい値警報の場合
        } else if (keihoSibtCd == KeihoSibtCdConstants.TIME_THRESHOLD) {

            // 時間しきい値警報はエラーがないので編集のみ
            if (settei1 == null) {
                retVal.append("－");
            } else {
                //CWK2-0070PT2 修正開始
                //retVal.append(TextHelper.formatTimeAlarm(settei1));
                retVal.append(TextHelper.formatTimeAlarm(kyokusei, settei1));
                //CWK2-0070PT2 修正終了
            }

            retVal.append(SEPARATOR);

            if (settei2 == null) {
                retVal.append("－");
            } else {
                //CWK2-0070PT2 修正開始
                //retVal.append(TextHelper.formatTimeAlarm(settei2));
                retVal.append(TextHelper.formatTimeAlarm(kyokusei, settei2));
                //CWK2-0070PT2 修正終了
            }

            retVal.append(SPACE_ZEN);
            retVal.append(keisokutaniNm);
        }

        return retVal.toString();
    }


    /**
     * <p>[概 要] 検出値/設定値を表示形式に編集し、それを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equip 設備・号器情報
     * @param meas 計測スナップ情報
     * @param kbn 比較元か比較先かを判定する区分
     * @return 検出値/設定値
     */
    private String createMeasSetteiVal(EquipInfoGetRsltBO equip,
            MeasSnapInfoGetRsltBO meas, int kbn) {

        int keisokutansisbtCd;      // 計測端子種別ＣＤ
        BigDecimal keisoku;         // 計測値
        String keisokutaniNm;       // 計測単位名称
        int keisokuErrCd;           // 計測値エラーコード
        String keisokuErrNm;        // 計測値エラー名称
        //CWK2-0025SI4 行追加
        String kyokusei = null;     // 極性

        StringBuffer retVal = new StringBuffer();

        if (kbn == 1) {
            keisokutansisbtCd = meas.getMotKeisokutansisbtCd();
            keisoku = meas.getMotKeisoku();
            keisokutaniNm = meas.getMotKeisokutaniNm();
            keisokuErrCd = meas.getMotKeisokuErrCd();
            keisokuErrNm = meas.getMotKeisokuErrNm();
            //CWK2-0025SI4 行追加
            kyokusei = meas.getMotKyokusei();
        } else {
            keisokutansisbtCd = meas.getSakKeisokutansisbtCd();
            keisoku = meas.getSakKeisoku();
            keisokutaniNm = meas.getSakKeisokutaniNm();
            keisokuErrCd = meas.getSakKeisokuErrCd();
            keisokuErrNm = meas.getSakKeisokuErrNm();
            //CWK2-0025SI4 行追加
            kyokusei = meas.getSakKyokusei();
        }

        String keisokuVal = null;   // 計測値

        // 計測値
        switch (keisokuErrCd) {

            // 「正常」「通信異常」「業務規制中」なら処理続行
            case KeisokuErrCdConstants.NORMAL:
                // falls through
            case KeisokuErrCdConstants.COMMUNICATION_TROUBLE:
                // falls through
            case KeisokuErrCdConstants.REGULATION_DURING:
                break;

            // 「未取得」「計測不能」「計測値異常」ならエラー名称を返す
            case KeisokuErrCdConstants.MEASUREMENT_BAD:
                // falls through
            case KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE:
                // falls through
            case KeisokuErrCdConstants.INITIAL_VALUE:
                return keisokuErrNm;

            // 上記以外なら空文字を返す
            default:
                return "";
        }

        if (keisoku == null) {

            keisokuVal = "－";

        } else {
            // 設備Ｉ／Ｆ種別ＣＤ
            // SNMP以外
            if (equip.getSotiIfCd() != SotiIfCdConstants.SNMP) {

                // 計測端子種別ＣＤ
                // 一般
                if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.GENERAL) {

                    //CWK2-0025SI4 修正開始
                    //keisokuVal = TextHelper.formatNum43(null, keisoku);
                    keisokuVal = TextHelper.formatNum43(kyokusei, keisoku);
                    //CWK2-0025SI4 修正終了

                // 時間
                } else if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.TIME) {

                    //CWK2-0121FC 修正開始
                    //keisokuVal = TextHelper.formatTimeMeas(keisoku);
                    //CWK2-0070PT2 修正開始
                    //keisokuVal = TextHelper.formatTimeAlarm(keisoku);
                    keisokuVal = TextHelper.formatTimeAlarm(kyokusei, keisoku);
                    //CWK2-0070PT2 修正終了
                    //CWK2-0121FC 修正終了
                }

            // SNMP
            } else {

                // 計測端子種別ＣＤ
                // 一般
                if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.GENERAL) {

                    //CWK2-0025SI4 修正開始
                    //keisokuVal = TextHelper.formatNum8(null, keisoku);
                    keisokuVal = TextHelper.formatNum8(kyokusei, keisoku);
                    //CWK2-0025SI4 修正終了

                // 時間
                } else if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.TIME) {

                    //CWK2-0121FC 修正開始
                    //keisokuVal = TextHelper.formatTimeMeas(keisoku);
                    //CWK2-0070PT2 修正開始
                    //keisokuVal = TextHelper.formatTimeAlarm(keisoku);
                    keisokuVal = TextHelper.formatTimeAlarm(kyokusei, keisoku);
                    //CWK2-0070PT2 修正終了
                    //CWK2-0121FC 修正終了
                }
            }
        }

        retVal.append(keisokuVal);
        retVal.append(SPACE_ZEN);
        retVal.append(TextHelper.nullToEmpty(keisokutaniNm));

        return retVal.toString();
    }


    /**
     * <p>[概 要] 運転時間を表示形式に編集し、それを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equip 設備・号器情報
     * @param ope 運転時間スナップ情報
     * @param kbn 比較元か比較先かを判定する区分
     * @return 運転時間
     */
    private String createOpeTimeUntenTm(EquipInfoGetRsltBO equip,
            OpeTimeSnapInfoGetRsltBO ope, int kbn) {

        String engBatsbtCd;     // エンジン・蓄電池ＣＤ
        // v3_1-99 削除開始
        //int souchiCond;         // 装置状態
        //String calcFunoNm;      // 算出不能名称
        // v3_1-99 削除終了
        int untenImTm;          // 運転可能初期時間
        // v3_1-99 削除行
        //int untenTm;            // 運転可能時間

        StringBuffer retVal = new StringBuffer();

        if (kbn == 1) {
            engBatsbtCd = ope.getMotEngbatsbtCd();
            // v3_1-99 削除開始
            //souchiCond = ope.getMotSouchiCond();
            //calcFunoNm = ope.getMotCalcFunoNm();
            // v3_1-99 削除終了
            untenImTm = ope.getMotUntenImTm();
            // v3_1-99 削除行
            //untenTm = ope.getMotUntenTm();
        } else {
            engBatsbtCd = ope.getSakEngbatsbtCd();
            // v3_1-99 削除開始
            //souchiCond = ope.getSakSouchiCond();
            //calcFunoNm = ope.getSakCalcFunoNm();
            // v3_1-99 削除終了
            untenImTm = ope.getSakUntenImTm();
            // v3_1-99 削除行
            //untenTm = ope.getSakUntenTm();
        }

        if (engBatsbtCd == null) {
            return "";
        }

        // v3_1-99 変更開始
        //// 発生時刻不明の場合
        //if (souchiCond == SouchiCondConstants.RUNNING_UNKNOWN) {
        //    retVal.append(calcFunoNm);
        //    retVal.append(SEPARATOR);
        //    //CWK2-0070PT2 修正開始
        //    //retVal.append(TextHelper.formatTime(untenImTm));
        //    if (untenImTm == NullValueConstants.INT_NULL) {
        //        retVal.append(HYPHEN_ZEN);
        //    } else {
        //        retVal.append(TextHelper.formatTime(untenImTm));
        //    }
        //    //CWK2-0070PT2 修正終了
        //// 運転可能時間未設定の場合
        //} else if (untenImTm == NullValueConstants.INT_NULL) {
        //    retVal.append(HYPHEN_ZEN);
        //    retVal.append(SEPARATOR);
        //    retVal.append(HYPHEN_ZEN);
        //} else {
        //    retVal.append(TextHelper.formatTime(untenTm));
        //    retVal.append(SEPARATOR);
        //    retVal.append(TextHelper.formatTime(untenImTm));
        //}
        if (untenImTm == NullValueConstants.INT_NULL) {
            // 運転可能時間未設定の場合

            retVal.append(HYPHEN_ZEN);
        } else {
            // 上記以外

            retVal.append(TextHelper.formatTime(untenImTm));
        }
        // v3_1-99 変更終了

        return retVal.toString();
    }

    /**
     * <p>[概 要] 設備状態比較表示画面の表示情報フィルタ条件でフィルタを掛けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param filter フィルタオブジェクト
     */
    void filter(EquipStatCompareCLFilterObject filter) {

        // フィルタ対象フラグ（対象：true）
        boolean targetHidden = false;

        do {

            EquipInfoGetRsltBO equipInfo = this.getEquipInfoGetRsltBO();

            // 設備群ＣＤ
            if (filter.getSelectedEquipGunCd() != NullValueConstants.INT_NULL) {

                if (filter.getSelectedEquipGunCd() != equipInfo.getSotignCd()) {
                    targetHidden = true;
                    break;
                }
            }

            // 設置フロアＣＤ
            if (filter.getSelectedFloorCd() != NullValueConstants.INT_NULL) {

                if (filter.getSelectedFloorCd() != equipInfo.getFloorCd()) {
                    targetHidden = true;
                    break;
                }
            }

            // 資産管理会社ＣＤ
            if (filter.getSelectedSisnkaiCd() != NullValueConstants.INT_NULL) {

                if (filter.getSelectedSisnkaiCd() != equipInfo.getSisnkaiCd()) {
                    targetHidden = true;
                    break;
                }
            }

            // 装置ＩＤ
            if (filter.getSelectedSotiId() != null) {

                if (!filter.getSelectedSotiId().equals(equipInfo.getSotiId())) {
                    targetHidden = true;
                    break;
                }
            }
        } while(false);

        // 対象外のデータは非表示にする。
        setHidden(targetHidden);
        this.isHidden = targetHidden;
    }


    /**
     * <p>[概 要] 行に上線を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setTopBorderLine() {

        // 最後に追加した行の次行に対して上線を引く
        // ※ 行が２行以上の場合は getTableRow の結果が null のはず
        BaseTableRow row = (BaseTableRow) getTableRow(rowCount);
        if (row != null) {
            BaseCellStyle[] cellStyle = new BaseCellStyle[3];
            //IV-V1-2-1 修正行
            MyBevelBorder[] cellBorder = new MyBevelBorder[3];
            //MyBevelBorder cellBorder = null;
            cellStyle[0] = row.getCellStyleAt(2);
            cellStyle[1] = row.getCellStyleAt(3);
            cellStyle[2] = row.getCellStyleAt(4);
            //IV-V1-2-1 修正開始
//            //cellStyle[0].setCellBorderSides(cellStyle[0].getCellBorderSides()
//            //        | JCTableEnum.BORDERSIDE_TOP);
//            //cellStyle[1].setCellBorderSides(cellStyle[1].getCellBorderSides()
//            //        | JCTableEnum.BORDERSIDE_TOP);
//            //cellStyle[2].setCellBorderSides(cellStyle[2].getCellBorderSides()
//            //        | JCTableEnum.BORDERSIDE_TOP);
            for (int j = 0; j < 3; j++) {
              cellBorder[j] = cellStyle[j].getBorder();
              cellBorder[j] = new MyBevelBorder(BevelBorder.RAISED,true,cellBorder[j].isLeftDrawFlag(),
                  cellBorder[j].isBottomDrawFlag(),cellBorder[j].isRightDrawFlag());
              cellStyle[j].setBorder(cellBorder[j]);
            }
            //IV-V1-2-1 修正終了

            row.setCellStyleAt(cellStyle[0], 2);
            row.setCellStyleAt(cellStyle[1], 3);
            row.setCellStyleAt(cellStyle[2], 4);
        }
    }

    /**
     * <p>[概 要] 設備・号器情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器情報
     */
    EquipInfoGetRsltBO getEquipInfoGetRsltBO() {
        return equipInfoGetRsltBO;
    }

    /**
     * <p>[概 要] 設備・号器情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipInfoGetRsltBO 設備・号器情報
     */
    void setEquipInfoGetRsltBO(EquipInfoGetRsltBO newEquipInfoGetRsltBO) {
        equipInfoGetRsltBO = newEquipInfoGetRsltBO;
    }

    /**
     * <p>[概 要] 表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示されている行かどうかを判定するフラグ
     */
    boolean isHidden() {

        return isHidden;
    }

    /**
     * <p>[概 要] 行グループを表示変更フラグに沿った表示状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hide 表示変更フラグ
     */
    void setHidden(boolean hide) {
        BaseTable equipStatCompareTable = equipStatCompareCL.getVisibleTable();
        // BaseTableDataModel dataModel = (BaseTableDataModel)equipStatCompareTable.getDataSource();
        // int dataIndex = dataModel.getDataRowIndex(this);

        // int row = this.getGroupRowCount();

        // for (int i = 0; i < row; i++) {
        //     IBaseTableRow rowTmp = this.getTableRow(i);
        //     rowTmp.setHidden(hide);
        //     if (-1 < dataIndex) {
        //         equipStatCompareTable.setRowHidden(dataIndex, hide);
        //         dataIndex++;
        //     }
        // }
        int row = this.getGroupRowCount();
        if (hide) {
            for (int i = 0; i < row; i++) {

                int index = equipStatCompareTable.getRowIndexView(this);
                IBaseTableRow tableRow = this.getTableRow(i);

                if (!tableRow.isHidden()) {
                    tableRow.setHidden(true);
                    equipStatCompareTable.setRowFilter(index, tableRow.isHidden(), this, tableRow);
                }
            }
        } else {
            for(int i = 0; i < row; i ++) {
                int index = equipStatCompareTable.getRowIndex(this) + i;
                IBaseTableRow tableRow = this.getTableRow(i);
          
                if(tableRow.isHidden()) {
                    tableRow.setHidden(false);
                    equipStatCompareTable.setRowFilter(index, tableRow.isHidden(), this, tableRow);
                }
            }
        }
    }

    /**
     * <p>[概 要] ＣＶＳ出力形式の行を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＣＳＶ出力形式の行
     */
    List createTableRowCVS() {

        return outData.getOutputData();
    }


    /**
     * <p>[概 要] ファイル出力用のデータクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2007/01/16 v2_2-6 変更</p>
     * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 原口 雅則
     * @author 2007/01/16 服部 俊平 v2_2-6 変更
     */
    private final class FileOutData {

        /**
         * 設備状態・警報種別です。
         */
        private List keihoSbtNm = new ArrayList();

        /**
         * 設備状態・警報内容／計測内容です。
         */
        private List keihoKeisokuNm = new ArrayList();

        /**
         * 設備状態・対応分類です。
         */
        private List taioubunruiNm = new ArrayList();

        /**
         * 設備状態・共有フラグです。
         */
        private List kyoyuFlgNm = new ArrayList();

        /**
         * 比較元・警報発生日時／計測値です。
         */
        private List motKDtKVal = new ArrayList();

        /**
         * 比較元・検出値／設定値です。
         */
        private List motSetteiVal = new ArrayList();

        /**
         * 比較先・警報発生日時／計測値です。
         */
        private List sakKDtKVal = new ArrayList();

        /**
         * 比較先・検出値／設定値です。
         */
        private List sakSetteiVal = new ArrayList();

        /**
         * 比較結果です。
         */
        private List resultCompare = new ArrayList();

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        FileOutData() {

        }

        /**
         * <p>[概 要] 設備状態・警報種別を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihoSbtNm 警報種別
         */
        public void addKeihoSbtNm(String newKeihoSbtNm) {

            keihoSbtNm.add(newKeihoSbtNm);
        }

        /**
         * <p>[概 要] 設備状態・警報内容／計測内容を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihoKeisokuNm 警報内容／計測内容
         */
        public void addKeihoKeisokuNm(String newKeihoKeisokuNm) {

            keihoKeisokuNm.add(newKeihoKeisokuNm);
        }

        /**
         * <p>[概 要] 設備状態・対応分類を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTaioubunruiNm 対応分類
         */
        public void addTaioubunruiNm(String newTaioubunruiNm) {

            taioubunruiNm.add(newTaioubunruiNm);
        }

        /**
         * <p>[概 要] 設備状態・共有フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKyoyuFlgNm 共有フラグ
         */
        public void addKyoyuFlgNm(String newKyoyuFlgNm) {

            kyoyuFlgNm.add(newKyoyuFlgNm);
        }

        /**
         * <p>[概 要] 比較元・警報発生日時／計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMotKDtKVal 警報発生日時／計測値
         */
        public void addMotKDtKVal(String newMotKDtKVal) {

            motKDtKVal.add(newMotKDtKVal);
        }

        /**
         * <p>[概 要] 比較元・検出値／設定値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMotSetteiVal 検出値／設定値
         */
        public void addMotSetteiVal(String newMotSetteiVal) {

            motSetteiVal.add(newMotSetteiVal);
        }

        /**
         * <p>[概 要] 比較先・警報発生日時／計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSakKDtKVal 警報発生日時／計測値
         */
        public void addSakKDtKVal(String newSakKDtKVal) {

            sakKDtKVal.add(newSakKDtKVal);
        }

        /**
         * <p>[概 要] 比較先・検出値／設定値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSakSetteiVal 検出値／設定値
         */
        public void addSakSetteiVal(String newSakSetteiVal) {

            sakSetteiVal.add(newSakSetteiVal);
        }

        /**
         * <p>[概 要] 比較結果を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newResultCompare 比較結果
         */
        public void addResultCompare(String newResultCompare) {

            resultCompare.add(newResultCompare);
        }

        /**
         * <p>[概 要] ＣＳＶファイル出力形式のデータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ＣＳＶファイル出力形式のデータ
         */
        public List getOutputData() {

            List output = new ArrayList();
            List resultList = null;

            int listLength = keihoSbtNm.size();

            if (listLength == 0) {

                resultList = new ArrayList();

                // フロア
                resultList.add(equipInfoGetRsltBO.getFloorNm());
                // 設備名（共有）
                resultList.add(equipInfoGetRsltBO.getSotiCnm());
                // 設備名（個別）
                resultList.add(equipInfoGetRsltBO.getSotiKnm());
                // 号器
                resultList.add(String.valueOf(equipInfoGetRsltBO.getGoki()));
                // 設備資産管理会社
                resultList.add(equipInfoGetRsltBO.getSisnkaiNm());
                // 設備資産管理事業所
                resultList.add(equipInfoGetRsltBO.getSisnjgshNm());

                // 設備状態
                // 警報種別
                resultList.add(null);
                // 警報内容／計測内容
                resultList.add(null);
                // 対応分類
                resultList.add(null);
                // 共有フラグ
                resultList.add(null);

                // 比較元
                // 警報発生日時／計測値
                resultList.add(null);
                // 検出値／設定値
                resultList.add(null);

                // 比較先
                // 警報発生日時／計測値
                resultList.add(null);
                // 検出値／設定値
                resultList.add(null);

                // 比較結果
                resultList.add(null);

                output.add(resultList);

            } else {

                for (int index = 0; index < listLength; index++) {

                    resultList = new ArrayList();

                    // フロア
                    resultList.add(equipInfoGetRsltBO.getFloorNm());
                    // 設備名（共有）
                    resultList.add(equipInfoGetRsltBO.getSotiCnm());
                    // 設備名（個別）
                    resultList.add(equipInfoGetRsltBO.getSotiKnm());
                    // 号器
                    resultList.add(String.valueOf(equipInfoGetRsltBO.getGoki()));
                    // 設備資産管理会社
                    resultList.add(equipInfoGetRsltBO.getSisnkaiNm());
                    // 設備資産管理事業所
                    resultList.add(equipInfoGetRsltBO.getSisnjgshNm());

                    // 設備状態
                    // 警報種別
                    resultList.add(keihoSbtNm.get(index));
                    // 警報内容／計測内容
                    resultList.add(keihoKeisokuNm.get(index));
                    // 対応分類
                    resultList.add(taioubunruiNm.get(index));
                    // 共有フラグ
                    resultList.add(kyoyuFlgNm.get(index));

                    // 比較元
                    // 警報発生日時／計測値
                    resultList.add(motKDtKVal.get(index));
                    // 検出値／設定値
                    resultList.add(motSetteiVal.get(index));

                    // 比較先
                    // 警報発生日時／計測値
                    resultList.add(sakKDtKVal.get(index));
                    // 検出値／設定値
                    resultList.add(sakSetteiVal.get(index));

                    // 比較結果
                    resultList.add(resultCompare.get(index));

                    output.add(resultList);
                }
            }
            return output;
        }
    }
}

/*
 * $Log: EquipStatCompareTableRow.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
