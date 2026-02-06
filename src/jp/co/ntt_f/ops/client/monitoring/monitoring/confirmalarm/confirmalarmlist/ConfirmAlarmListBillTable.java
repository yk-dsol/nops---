package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;


import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.SwingUtilities;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.table.TableCellRenderer;
import java.awt.Component;
import javax.swing.BorderFactory;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmAlmUpdFlgConstants;
import jp.co.ntt_f.ops.client.base.util.FontFactory;

/**
 * <p>[概 要] 警報確認一覧機能で使用する行クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/25 v2_2-02 新規。
 *            2007/11/03 v3_1-23 更新。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/25 方 頴慧 初版
 * @author 2007/11/03 方 頴慧 v3_1-23 更新
 */

public class ConfirmAlarmListBillTable extends JTable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListBillTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[] columnNames = {"ビル名"};

    /**
     * 未確認ビル情報(実体)です。
     */
    private ConfirmAlarmListBillTableModel aBillListData;

    /**
     * 未確認ビル情報(実体)です。
     */
    private ConfirmAlarmListBillTableModel bBillListData;

    /**
     * 未確認ビル情報(参照)です。
     */
    private ConfirmAlarmListBillTableModel refFrontBillListData;

    /**
     * 未確認ビル情報(参照)です。
     */
    private ConfirmAlarmListBillTableModel refBackBillListData;

    /**
     * 警報確認一覧画面 MouseListenerです。
     */
    private ConfirmAlarmListBillTableMouseListener billListTableMouseListener;

    /**
     * 未確認ビルリスト、詳細表示中ビルの両方が格納されているリスト。
     */
    private List billListData;
    //v3_1-23 追加開始
    /**
     * 確認警報更新アイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_EXCL_SP =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "excl-sp.gif");
    /**
     * お客様端末確認警報更新アイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_EXCL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "excl.gif");
    /**
     * 確認警報更新,対応分類付与警報アイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_EXCL_TEL_ =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "excl-tel.gif");
    /**
     * 対応分類付与警報アイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_SP_TEL = 
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "sp-tel.gif");
    /**
     * お客様端末確認警報更新マーク設定無アイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_SP =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "sp.gif");
    /**
     * お客様端末以外端末確認警報更新マーク,対応分類付与警報
     * マーク設定無しアイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_SP_SP =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "sp-sp.gif");
    /**
     * 端末共通情報です。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
    //v3_1-23 追加終了
    /**
     * ツールチップテキストのリストです。
     */
//    protected List toolTipText;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */

    public ConfirmAlarmListBillTable() {

        aBillListData = new ConfirmAlarmListBillTableModel(columnNames, 0);
        bBillListData = new ConfirmAlarmListBillTableModel(columnNames, 0);
        refFrontBillListData = aBillListData;
        refBackBillListData  = bBillListData;

        this.setRowHeight(24);
        this.getTableHeader().setReorderingAllowed(false);
        this.getTableHeader().setResizingAllowed(false);
        this.setDefaultRenderer(Object.class, new BillListCellRenderer());
        setModel(refFrontBillListData);
        billListData = new ArrayList();
        billListTableMouseListener = new ConfirmAlarmListBillTableMouseListener();
        // MouseListenerの登録
        addMouseListener(billListTableMouseListener);

    }

    /**
     * <p>[概 要] 警報一覧画面表示更新(front/backの入れ替え)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unconfirmAlarmList 　未確認ビルリスト
     */

    public void updateBillListTable(List unconfirmAlarmList) {

        ConfirmAlarmListBillTableModel tmpBillListData;

        refBackBillListData.initList(unconfirmAlarmList);

        if (SwingUtilities.isEventDispatchThread()) {
            setModel(refBackBillListData);
            ((ConfirmAlarmListBillTableModel) getModel()).fireTableDataChanged();
        } else {
            // AWTイベントディスパッチスレッドで非同期的に実行
            try {
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        setModel(refBackBillListData);
                        ((ConfirmAlarmListBillTableModel) getModel())
                                .fireTableDataChanged();
                    }
                });
            } catch (InterruptedException e) {
                // 対応する必要はありません
            } catch (InvocationTargetException e) {
                // 対応する必要はありません
            }
        }
        tmpBillListData = refBackBillListData;
        refBackBillListData = refFrontBillListData;
        refFrontBillListData = tmpBillListData;

    }

    /**
     * <p>[概 要] 警報一覧画面表示更新(remove)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 削除行目
     */
    public void removeBillListTable(int row) {

        ConfirmAlarmListBillTableModel tmpBillListData;
        billListData.remove(row);
        refBackBillListData.initList(billListData);

        if (SwingUtilities.isEventDispatchThread()) {
            setModel(refBackBillListData);
            ((ConfirmAlarmListBillTableModel) getModel()).fireTableDataChanged();
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

                        setModel(refBackBillListData);
                        ((ConfirmAlarmListBillTableModel) getModel()).fireTableDataChanged();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
        tmpBillListData = refBackBillListData;
        refBackBillListData = refFrontBillListData;
        refFrontBillListData = tmpBillListData;

    }
    /**
     * <p>[概 要] ビルセルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billToolTip ビル名称 (ビル読み仮名) ビル資産管理会社
     * @return ビルセルに表示させるツールチップテキスト
     */
    public  String createBilToolTip(String billToolTip) {

        StringBuffer toolTipText = new StringBuffer();

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        if (billToolTip != null) {
            toolTipText.append(billToolTip);
        }

        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] 内部クラス 未確認ビルリストCellRenderer。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */

    class BillListCellRenderer extends BaseLabel implements TableCellRenderer {


        /**
         * <p>[概 要] 未確認ビルリストCellRenderer。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public BillListCellRenderer() {
            super();
            setOpaque(true);
            setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        }
        /**
         * <p>[概 要] 未確認ビルリストCellRenderer設定。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public Component getTableCellRendererComponent(JTable table,
                Object value, boolean isSelected, boolean hasFocus, int row,
                int column) {

            if (isSelected) {

                switch (((ConfirmAlarmListAlarmInfo) value).getColorCd()) {
                case ConfirmAlarmListConstants.SMJ_BUIL :
                    super.setForeground(ScreenColorConstants.CHAR_SMJ_BUIL.darker());
                    super.setBackground(ScreenColorConstants.BACK_SMJ_BUIL.darker());
                    super.setFont(FontFactory.getDefaultBoldFont());
                    break;
                case ConfirmAlarmListConstants.MJ_BUIL :
                    super.setForeground(ScreenColorConstants.CHAR_MJ_BUIL.darker());
                    super.setBackground(ScreenColorConstants.BACK_MJ_BUIL.darker());
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.COMM_TRBL_BUIL :
                    super.setForeground(ScreenColorConstants.CHAR_COMM_TRBL_BUIL.darker());
                    super.setBackground(ScreenColorConstants.BACK_COMM_TRBL_BUIL.darker());
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.MN_BUIL :
                    super.setForeground(ScreenColorConstants.CHAR_MN_BUIL.darker());
                    super.setBackground(ScreenColorConstants.BACK_MN_BUIL.darker());
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.ST_BUIL :
                    super.setForeground(ScreenColorConstants.CHAR_ST_BUIL.darker());
                    super.setBackground(ScreenColorConstants.BACK_ST_BUIL.darker());
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.SMJ_BUIL_REST :
                    super.setForeground(ScreenColorConstants.CHAR_SMJ_BUIL_REST.darker());
                    super.setBackground(ScreenColorConstants.BACK_SMJ_BUIL_REST.darker());
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.MJ_BUIL_REST :
                    super.setForeground(ScreenColorConstants.CHAR_MJ_BUIL_REST.darker());
                    super.setBackground(ScreenColorConstants.BACK_MJ_BUIL_REST.darker());
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.COMM_TRBL_BUIL_REST :
                    super.setForeground(ScreenColorConstants.CHAR_COMM_TRBL_BUIL_REST.darker());
                    super.setBackground(ScreenColorConstants.BACK_COMM_TRBL_BUIL_REST.darker());
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.MN_BUIL_REST :
                    super.setForeground(ScreenColorConstants.CHAR_MN_BUIL_REST.darker());
                    super.setBackground(ScreenColorConstants.BACK_MN_BUIL_REST.darker());
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.ST_BUIL_REST :
                    super.setForeground(ScreenColorConstants.CHAR_ST_BUIL_REST.darker());
                    super.setBackground(ScreenColorConstants.BACK_ST_BUIL_REST.darker());
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                default:
                    break;
                }

                //super.setBackground(table.getSelectionBackground());
            } else {

                switch (((ConfirmAlarmListAlarmInfo) value).getColorCd()) {
                case ConfirmAlarmListConstants.SMJ_BUIL :
                    super.setForeground(ScreenColorConstants.CHAR_SMJ_BUIL);
                    super.setBackground(ScreenColorConstants.BACK_SMJ_BUIL);
                    super.setFont(FontFactory.getDefaultBoldFont());
                    break;
                case ConfirmAlarmListConstants.MJ_BUIL :
                    super.setForeground(ScreenColorConstants.CHAR_MJ_BUIL);
                    super.setBackground(ScreenColorConstants.BACK_MJ_BUIL);
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.COMM_TRBL_BUIL :
                    super.setForeground(ScreenColorConstants.CHAR_COMM_TRBL_BUIL);
                    super.setBackground(ScreenColorConstants.BACK_COMM_TRBL_BUIL);
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.MN_BUIL :
                    super.setForeground(ScreenColorConstants.CHAR_MN_BUIL);
                    super.setBackground(ScreenColorConstants.BACK_MN_BUIL);
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.ST_BUIL :
                    super.setForeground(ScreenColorConstants.CHAR_ST_BUIL);
                    super.setBackground(ScreenColorConstants.BACK_ST_BUIL);
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.SMJ_BUIL_REST :
                    super.setForeground(ScreenColorConstants.CHAR_SMJ_BUIL_REST);
                    super.setBackground(ScreenColorConstants.BACK_SMJ_BUIL_REST);
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.MJ_BUIL_REST :
                    super.setForeground(ScreenColorConstants.CHAR_MJ_BUIL_REST);
                    super.setBackground(ScreenColorConstants.BACK_MJ_BUIL_REST);
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.COMM_TRBL_BUIL_REST :
                    super.setForeground(ScreenColorConstants.CHAR_COMM_TRBL_BUIL_REST);
                    super.setBackground(ScreenColorConstants.BACK_COMM_TRBL_BUIL_REST);
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.MN_BUIL_REST :
                    super.setForeground(ScreenColorConstants.CHAR_MN_BUIL_REST);
                    super.setBackground(ScreenColorConstants.BACK_MN_BUIL_REST);
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                case ConfirmAlarmListConstants.ST_BUIL_REST :
                    super.setForeground(ScreenColorConstants.CHAR_ST_BUIL_REST);
                    super.setBackground(ScreenColorConstants.BACK_ST_BUIL_REST);
                    super.setFont(FontFactory.getDefaultPlainFont());
                    break;
                default:
                    break;
                }

            }
            setBorder(BorderFactory.createRaisedBevelBorder());

            if (value != null) {
                //v3_1-23 更新開始
                //setText(((ConfirmAlarmListAlarmInfo) value).getBillRk()
                //        + ((ConfirmAlarmListAlarmInfo) value).getTableBillNm());
                if (((ConfirmAlarmListAlarmInfo) value).getConfirmUpdFlg() == ConfirmAlmUpdFlgConstants.UPDATE_FLG) {
                    if (((ConfirmAlarmListAlarmInfo) value).getTaiouKindCnt() > 0) {
                        //更新マック、対応分類マック設定有
                        setIcon(IMAGE_ICON_EXCL_TEL_);
                    } else {
                        if (clientInfo.isCustomerUser()) {
                            //お客様端末更新マック設定有
                            setIcon(IMAGE_ICON_EXCL);
                        } else {
                            //お客様端末以外端末更新マック設定有
                            setIcon(IMAGE_ICON_EXCL_SP);
                        }
                    }

                } else {
                    if (((ConfirmAlarmListAlarmInfo) value).getTaiouKindCnt() > 0) {
                        //対応分類マック設定有
                        setIcon(IMAGE_ICON_SP_TEL);
                    } else {
                        // お客様端末
                        if (clientInfo.isCustomerUser()) {
                            // 更新マーク、対応分類マーク設定無
                            setIcon(IMAGE_ICON_SP);
                        } else {
                            // お客様端末以外更新マーク、対応分類マーク設定無
                            setIcon(IMAGE_ICON_SP_SP);
                        }
                    }
                }
                setText(((ConfirmAlarmListAlarmInfo) value).getBillRk()
                        + ((ConfirmAlarmListAlarmInfo) value).getTableBillNm());
                //v3_1-23 更新終了
                //ツールチップ文字列を設定
                this.setToolTipText(createBilToolTip(((ConfirmAlarmListAlarmInfo) value).getBillNm()
                        + "（" + ((ConfirmAlarmListAlarmInfo) value).getBillKnm() + "）"
                        + ((ConfirmAlarmListAlarmInfo) value).getKSisnkaiNm()));
            }
            return this;
        }

    }

}



