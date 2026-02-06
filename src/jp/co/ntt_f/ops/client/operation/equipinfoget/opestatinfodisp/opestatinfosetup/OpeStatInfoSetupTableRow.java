package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfosetup;

import java.util.List;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;

/**
 * <p>[概 要] 運転状態情報設定スプレッドシート（テーブル）の１行です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 井澤 基紹
 */
public class OpeStatInfoSetupTableRow extends BaseTableRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoSetupTableRow.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 設備情報です。
     */
    private final List equipInfo;

    /**
     * 運転状態情報設定画面です。
     */
    private final OpeStatInfoSetupCL opeStatInfoSetupCL;

    /**
     * <p>[概 要] 設備情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoSetupCL 運転状態情報設定画面
     * @param newColumnSize カラムサイズ
     * @param newEquipInfo 装置情報
     */
    public OpeStatInfoSetupTableRow(OpeStatInfoSetupCL newOpeStatInfoSetupCL,
        int newColumnSize, List newEquipInfo) {
        super(newColumnSize, 2, 0);
        opeStatInfoSetupCL = newOpeStatInfoSetupCL;
        equipInfo = newEquipInfo;
    }

    /**
     * <p>[概 要] 設備情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次画面引継ぎパラメータ
     */
    public List getEquipInfo() {
        return equipInfo;
    }

    /**
     * <p>[概 要] 行をコンボボックスの選択に沿ったフィルタリングを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setubignSelectingCd 設備群ＣＤ
     * @param floorSelectingCd 設置フロアＣＤ
     * @param sisnkaiSelectingCd 資産管理会社ＣＤ
     */
    void filter(String setubignSelectingCd, String floorSelectingCd,
        String sisnkaiSelectingCd) {
        // 設備群ＣＤ
        if (setubignSelectingCd != null && !"".equals(setubignSelectingCd)) {
            // 設備群コンボボックスが選択されている場合
            Integer sotignCd = (Integer) equipInfo.get(6);
            if (!setubignSelectingCd.equals(String.valueOf(sotignCd))) {
                // 選択されている設備群コンボボックスと異なる場合
                setRowGroupHide(true);
                return;
            }
        }

        // 設置フロアＣＤ
        if (floorSelectingCd != null && !"".equals(floorSelectingCd)) {
            // 設置フロアコンボボックスが選択されている場合
            Integer floorCd = (Integer) equipInfo.get(8);
            if (!floorSelectingCd.equals(String.valueOf(floorCd))) {
                // 選択されている設置フロアコンボボックスと異なる場合
                setRowGroupHide(true);
                return;
            }
        }
        // 資産管理会社ＣＤ
        if (sisnkaiSelectingCd != null && !"".equals(sisnkaiSelectingCd)) {
            // 資産管理会社コンボボックスが選択されている場合
            Integer sisnkaiCd = (Integer) equipInfo.get(10);
            if (!sisnkaiSelectingCd.equals(String.valueOf(sisnkaiCd))) {
                // 選択されている資産管理会社コンボボックスと異なる場合
                setRowGroupHide(true);
                return;
            }
        }
        setRowGroupHide(false);
    }

    /**
     * <p>[概 要] 行グループの行すべてを表示変更フラグに沿った表示状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hide 表示変更フラグ
     */
    private void setRowGroupHide(boolean hide) {

        BaseTable table = this.opeStatInfoSetupCL.getVisibleTable();
        BaseTableDataModel dataSource = (BaseTableDataModel) table
            .getDataSource();
        int dataIndex = dataSource.getDataRowIndex(this);
        final int rowCount = this.getGroupRowCount();
        for (int i = 0; i < rowCount; i++) {
            IBaseTableRow rowTmp = this.getTableRow(i);
            rowTmp.setHidden(hide);
            if (-1 < dataIndex) {
                table.setRowHidden(dataIndex, hide);
                dataIndex++;
            }
        }
    }
}


/*
 * $Log: OpeStatInfoSetupTableRow.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */