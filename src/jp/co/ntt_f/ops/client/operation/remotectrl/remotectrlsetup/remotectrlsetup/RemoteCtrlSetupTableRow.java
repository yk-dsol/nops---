package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

import com.klg.jclass.table.JCCellBorder;
import com.klg.jclass.table.JCTableEnum;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BillInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoBO;


/**
 * <p>[概 要] 遠隔制御設定画面スプレッドシート（テーブル）の１行です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class RemoteCtrlSetupTableRow extends BaseTableRowGroup {

    /**
     * テーブルの列長です。
     */
    private static final int COLUMN_LENGTH = 5;

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupTableRow.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * テーブルの行数です。
     */
    private static final int ROW_COUNT = 2;

    /**
     * 次画面引継ぎパラメータです。
     * （ＭＡＣＳ空調遠隔制御、一般設備遠隔制御）
     */
    private RemoteCtrlSetupDelivParamCP nextFrameCP;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteCtrlSetupTableRow() {

        super(COLUMN_LENGTH, ROW_COUNT);

    }


    /**
     * <p>[概 要] 次画面引継ぎパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次画面引継ぎパラメータ
     */
    public RemoteCtrlSetupDelivParamCP getNextFrameCP() {

        return nextFrameCP;
    }


    /**
     * <p>[概 要] 次画面引継ぎパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNextFrameCP 次画面引継ぎパラメータ
     */
    public void setNextFrameCP(RemoteCtrlSetupDelivParamCP newNextFrameCP) {

        nextFrameCP = newNextFrameCP;
    }


    /**
     * <p>[概 要] 列ヘッダを生成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 列ヘッダ
     */
    public static BaseTableRow createColumnHeader() {

        BaseTableRow columnHeader = new BaseTableRow(COLUMN_LENGTH);

        columnHeader.setValueAt("フロア", 0);
        columnHeader.setValueAt("設備・号器", 1);
        columnHeader.setValueAt("資産管理会社", 3);
        columnHeader.setValueAt("設備群", 4);
        columnHeader.setHeight(36);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 0);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 1);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 3);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 4);
        return columnHeader;
    }


    /**
     * <p>[概 要] テーブル行を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frameCL 画面
     * @param billinfo ビル情報
     * @param data 設備情報
     * @return テーブル行
     */
    public static RemoteCtrlSetupTableRow createTableRow(
                    RemoteCtrlSetupCL frameCL, BillInfoBO billinfo,
                    EquipInfoBO data) {

        RemoteCtrlSetupTableRow group = new RemoteCtrlSetupTableRow();
        RemoteCtrlSetupDelivParamCP nextFrameCP = RemoteCtrlSetupCL
                        .createRemoteCtrlSetupDelivParamCP(frameCL, billinfo,
                                        data);
        group.setNextFrameCP(nextFrameCP);
        for (int row = 0; row < ROW_COUNT; row++) {
            BaseTableRow tableRow = new BaseTableRow(COLUMN_LENGTH);
            for (int column = 0; column < COLUMN_LENGTH; column++) {

                tableRow.setCellStyleAt(createCellStyle(row, column), column);
                if (row == 0 && column == 0) {
                    if (nextFrameCP.getFloorNm() == null) {
                        tableRow.setValueAt("？？？？？", column);
                    } else {
                        tableRow.setValueAt(nextFrameCP.getFloorNm(), column);
                    }
                } else if (row == 0 && column == 1) {
                    tableRow.setValueAt(nextFrameCP.getSotNm1(), column);
                } else if (row == 0 && column == 2) {
                    String goki;
                    if (nextFrameCP.getGoki() == NullValueConstants.INT_NULL) {
                        goki = "";
                    } else {
                        goki = String.valueOf(nextFrameCP.getGoki());
                    }
                    tableRow.setValueAt(goki, column);
                } else if (row == 0 && column == 3) {
                    if (nextFrameCP.getSisnkaiNm2() == null) {
                        tableRow.setValueAt("？？？？？？？？？？？？？？？？？？？？", column);
                    } else {
                        tableRow.setValueAt(nextFrameCP.getSisnkaiNm2(), column);
                    }
                } else if (row == 0 && column == 4) {
                    if (nextFrameCP.getSotignNm() == null) {
                        tableRow.setValueAt("？？？？？？？？？？？？", column);
                    } else {
                        tableRow.setValueAt(nextFrameCP.getSotignNm(), column);
                    }
                } else if (row == 1 && column == 1) {
                    if (nextFrameCP.getSotNm2() == null) {
                        tableRow.setValueAt("－", column);
                    } else {
                        tableRow.setValueAt(nextFrameCP.getSotNm2(), column);
                    }
                }
            }
            group.addTableRow(tableRow);
        }

        return group;
    }


    /**
     * <p>[概 要] 指定されたセルのセルスタイルを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行
     * @param column 列
     * @return セルスタイル
     */
    private static BaseCellStyle createCellStyle(int row, int column) {

        BaseCellStyle style = new BaseCellStyle();
        // セルボーダーサイド
        int cellBorderSide;
        if (row == 0) {
            // 1行目は上側にセルボーダー有り。下側はなし。
            cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
        } else {
            // 2行目は下側にセルボーダーを設定。
            cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
        }
        if (column == 1) {
            // 2列目はセルの左側のセルボーダー有り。
            cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
            style.setHorizontalAlignment(BaseLabel.LEFT);
        } else if (column == 2) {
            style.setHorizontalAlignment(BaseLabel.RIGHT);
            // 3列目はセルの右側のセルボーダー有り。
            cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
        } else {

            style.setHorizontalAlignment(BaseLabel.LEFT);
            // それ以外は左右のセルボーダー有り。
            cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                            | JCTableEnum.BORDERSIDE_RIGHT;
        }
        style.setVerticalAlignment(BaseLabel.CENTER);
        style.setCellBorderSides(cellBorderSide);
        style.setEditable(false);
        return style;
    }


    /**
     * <p>[概 要] 列ヘッダのセルのセルスタイルを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セルスタイル
     */
    private static BaseCellStyle createColumnHeaderCellStyle() {

        BaseCellStyle cellStyle = new BaseCellStyle();
        cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
        cellStyle.setVerticalAlignment(BaseLabel.CENTER);
        cellStyle.setEditable(false);
        cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_COLUMN);
        return cellStyle;
    }

}

/*
 * $Log: RemoteCtrlSetupTableRow.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */