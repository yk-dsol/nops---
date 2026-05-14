package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.macsairconremotectrl;

// CWK2-0219PT2 追加行
import java.awt.Component;
// CWK2-0219PT2 追加行
import java.awt.event.MouseEvent;
// CWK2-0219PT2 追加行
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.text.ParsePosition;
import java.util.List;
// CWK2-0219PT2 追加行
import javax.swing.JButton;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.operation.common.gui.widgets.OperationSpinner;
import jp.co.ntt_f.ops.client.operation.common.text.OperationFormat;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] ＭＡＣＳ空調遠隔制御スプレッドシート（テーブル）の１行です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/07/31 CWK2-0219PT2 対応。
 *             2026/03/06 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/07/31 伊藤 正顕 CWK2-0219PT2 対応
 * @author 2026/03/06 竹村 昇丸 IV-V1-2-1 変更
 */
final class MACSAirconRemoteCtrlTableRowGroup extends BaseTableRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlTableRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ゾーン番号です。
     */
    private String zoneNo = "";

    /**
     * ユニット番号です。
     */
    private String unitNo = "";

    /**
     * 運転モードCDです。
     */
    private int untnCd = NullValueConstants.INT_NULL;

    /**
     * 遠隔制御項目コンボボックスです。
     */
    private BaseComboBox remoteCtrlComboBox = null;

    /**
     * 吸込温度・設定スピナーです。
     */
    private OperationSpinner suikomiSpinner = null;

    /**
     * 吹出温度・設定スピナーです。
     */
    private OperationSpinner hukidashiSpinner = null;

    /**
     * テーブル行グループリストです。
     */
    private List tableRowGroupList = null;

    /**
     * 温度設定値表示用フォーマットです。
     */
    private OperationFormat temptDispFormat = new OperationFormat();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnSize カラムサイズ
     * @param newZoneNo ゾーン番号
     * @param newUnitNo ユニット番号
     * @param newUntnCd 運転モードCD
     */
    MACSAirconRemoteCtrlTableRowGroup(int newColumnSize, String newZoneNo,
                    String newUnitNo, int newUntnCd) {

        super(newColumnSize, 2, 0);
        if (newZoneNo != null) {
            this.zoneNo = newZoneNo;
        }
        if (unitNo != null) {
            this.unitNo = newUnitNo;
        }
        this.untnCd = newUntnCd;
    }


    /**
     * <p>[概 要] 遠隔制御項目コンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRemoteCtrlComboBox 遠隔制御項目コンボボックス
     */
    void setRemoteCtrlComboBox(BaseComboBox newRemoteCtrlComboBox) {

        this.remoteCtrlComboBox = newRemoteCtrlComboBox;
    }


    /**
     * <p>[概 要] 吸込温度・設定スピナーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSuikomiSpinner 吸込温度・設定スピナー
     */
    void setSuikomiSpinner(OperationSpinner newSuikomiSpinner) {

        this.suikomiSpinner = newSuikomiSpinner;
    }


    /**
     * <p>[概 要] 吹出温度・設定スピナーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHukidashiSpinner 吹出温度・設定スピナー
     */
    void setHukidashiSpinner(OperationSpinner newHukidashiSpinner) {

        this.hukidashiSpinner = newHukidashiSpinner;
    }


    /**
     * <p>[概 要] テーブル行グループリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTableRowGroupList テーブル行グループリスト
     */
    void setTableRowGroupList(List newTableRowGroupList) {

        this.tableRowGroupList = newTableRowGroupList;
    }


    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] null の場合は("")を返します。</p>
     * @return ゾーン番号
     */
    String getZoneNo() {

        return zoneNo;
    }


    /**
     * <p>[概 要] ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] null の場合は("")を返します。</p>
     * @return ユニット番号
     */
    String getUnitNo() {

        return unitNo;
    }

    /**
     * <p>[概 要] 運転モードCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転モードCD
     */
    int getUntnCd() {

        return untnCd;
    }


    /**
     * <p>[概 要] 遠隔制御項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目
     */
    public String getSeigyokomoku() {

        String seigyoKomoku = null;
        if (remoteCtrlComboBox != null) {
            BaseComboBoxItem item = (BaseComboBoxItem) remoteCtrlComboBox.getSelectedItem();
            seigyoKomoku = item.toString();
            if (seigyoKomoku.equals("－")) {
                seigyoKomoku = null;
            }
        }

        return seigyoKomoku;
    }


    /**
     * <p>[概 要] 制御項目CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御項目CD
     */
    public String getSeigyokomokuCd() {

        String seigyoKomokuCd = null;
        if (remoteCtrlComboBox != null) {
            BaseComboBoxItem item = (BaseComboBoxItem) remoteCtrlComboBox.getSelectedItem();
            seigyoKomokuCd = item.getCode();
        }

        return seigyoKomokuCd;
    }


    /**
     * <p>[概 要] 吸込温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吸込温度設定値
     */
    public String getOndoSetS() {

        String ondoSetS = null;
        if (suikomiSpinner != null) {
            ondoSetS = suikomiSpinner.getTextField().getText();
            BigDecimal ondoSetSDecimal = (BigDecimal) temptDispFormat.parseObject(
                            ondoSetS, new ParsePosition(0));
            ondoSetS = ondoSetSDecimal.toString();
            ondoSetS = StringUtil.replace(ondoSetS, ".", "");
        }

        return ondoSetS;
    }


    /**
     * <p>[概 要] 吹出温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吹出温度設定値
     */
    public String getOndoSetH() {

        String ondoSetH = null;
        if (hukidashiSpinner != null) {
            ondoSetH = hukidashiSpinner.getTextField().getText();
            BigDecimal ondoSetHDecimal = (BigDecimal) temptDispFormat.parseObject(
                            ondoSetH, new ParsePosition(0));
            ondoSetH = ondoSetHDecimal.toString();
            ondoSetH = StringUtil.replace(ondoSetH, ".", "");
        }

        return ondoSetH;
    }


    /**
     * <p>[概 要] 吸込温度・設定スピナーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0219PT2 対応により追加。</p>
     * @return 吸込温度・設定スピナー
     */
    OperationSpinner getSuikomiSpinner() {

        return suikomiSpinner;
    }


    /**
     * <p>[概 要] 吹出温度・設定スピナーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0219PT2 対応により追加。</p>
     * @return 吹出温度・設定スピナー
     */
    OperationSpinner getHukidashiSpinner() {

        return hukidashiSpinner;
    }


    /**
     * <p>[概 要] フォーマット済み吸込温度設定値を返します。</p>
     * <p>[詳 細] 画面表示用にフォーマットされた吸込温度設定値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吸込温度設定値
     */
    public String getFormatOndoSetS() {

        String ondoSetS = null;
        if (suikomiSpinner != null) {
            ondoSetS = suikomiSpinner.getTextField().getText();
        }

        return ondoSetS;
    }


    /**
     * <p>[概 要] フォーマット済み吹出温度設定値を返します。</p>
     * <p>[詳 細] 画面表示用にフォーマットされた吹出温度設定値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吹出温度設定値
     */
    public String getFormatOndoSetH() {

        String ondoSetH = null;
        if (hukidashiSpinner != null) {
            ondoSetH = hukidashiSpinner.getTextField().getText();
        }

        return ondoSetH;
    }


    /**
     * <p>[概 要] テーブル行グループリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル行グループリスト
     */
    List getTableRowGroupList() {

        IBaseTableRow tableRow = this.getTableRow(0);
        for (int column = 0; column < MACSAirconRemoteCtrlCL.TABLE_COLUMN_SIZE; column++) {
            if (tableRow.getValueAt(column) instanceof BasePanel) {
                BasePanel panel = (BasePanel) tableRow.getValueAt(column);
                if ((panel.getComponent(0)) instanceof BaseComboBox) {
                    // 選択中の遠隔制御項目をセット
                    BaseComboBox comboBoxRemoteCtrl = (BaseComboBox) panel.getComponent(0);
                    BaseComboBoxItem item = (BaseComboBoxItem) comboBoxRemoteCtrl.getSelectedItem();
                    tableRowGroupList.set(column, item.toString());

                } else if ((panel.getComponent(0)) instanceof OperationSpinner) {
                    // 選択中の温度設定値をセット
                    OperationSpinner spinner = (OperationSpinner) panel.getComponent(0);
                    tableRowGroupList.set(column, spinner.getTextField().getText());
                }
            }
        }
        return tableRowGroupList;
    }

    /**
     * <p>[概 要] 行グループ内にあるスピナーのマウスリリースイベントを発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの使用を禁止します。</p>
     * <p>[履 歴] CWK2-0219PT2 対応により追加。</p>
     */
    void spinnerMouseReleased() {

        if (suikomiSpinner != null) {
            for (int i = 0; i < suikomiSpinner.getComponentCount(); i++) {
                Component comp = suikomiSpinner.getComponent(i);
                if (comp instanceof JButton) {
                    buttonMouseReleased(comp);
                }
            }
        }

        if (hukidashiSpinner != null) {
            for (int i = 0; i < hukidashiSpinner.getComponentCount(); i++) {
                Component comp = hukidashiSpinner.getComponent(i);
                if (comp instanceof JButton) {
                    buttonMouseReleased(comp);
                }
            }
        }
    }

    /**
     * <p>[概 要] スピナー内にあるボタンのマウスリリースイベントを発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からの使用を禁止します。</p>
     * <p>[履 歴] CWK2-0219PT2 対応により追加。</p>
     * @param newComponent スピナー内にあるボタン
     */
    private void buttonMouseReleased(Component newComponent) {

        MouseListener[] listeners = newComponent.getMouseListeners();

        for (int i = 0; i < listeners.length; i++) {
            MouseListener listener = listeners[i];
            listener.mouseReleased(new MouseEvent(newComponent,
                                                  MouseEvent.MOUSE_RELEASED,
                                                  System.currentTimeMillis(),
                                                  0,
                                                  0,
                                                  0,
                                                  1,
                                                  false));
        }
    }
}

/*
 * $Log: MACSAirconRemoteCtrlTableRowGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */