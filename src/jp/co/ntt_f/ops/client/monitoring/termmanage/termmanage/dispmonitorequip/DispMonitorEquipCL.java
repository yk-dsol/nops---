package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorequip;

//CWK2-0289SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0289SI4 追加終了
import java.util.List;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import com.klg.jclass.table.JCCellBorder;
import com.klg.jclass.table.JCTableEnum;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorarea.DispMonitorAreaCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorareaspareterm.DispMonitorAreaSpareTermCL;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorequip.DispMonitorEquipBO;

/**
 * <p>[概 要] 監視設備表示機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/23 CWK2-0031SP 対応。
 *            2006/05/17 CWK2-0127FC 対応。
 *            2006/05/22 CWK2-0289SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/03/23 瀧宮 善正 CWK2-0031SP バグ修正
 * @author 2006/05/17 上間 祐芳 CWK2-0127FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/22 上間 祐芳 CWK2-0289SI4 ダブルバッファ修正
 */
public final class DispMonitorEquipCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorEquipCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    public static final String FUNCTION_ID = "B020500";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "監視設備表示";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0005";

    /**
     * テーブルカラムヘッダです。
     */
    private static final String[][] TABLE_COLUMN_HEDAER = {{"フロア", "設備・号器", "", "資産管理会社"}};

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorEquipCL.class);

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 監視設備情報表示テーブルです。
     */
    private BaseTable dispMonitorTable = null;

    //CWK2-0289SI4 削除開始
//    /**
//     * バッファテーブルです。
//     */
//    private BaseTable bufferTable = null;
    //CWK2-0289SI4 削除終了

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 列データ格納配列です。
     */
    private List col = null;

    //CWK2-0289SI4 削除開始
//    /**
//     * 行データ格納配列です。
//     */
//    private List row = null;
    //CWK2-0289SI4 削除終了

    /**
     * 画面間パラメータ取得です。
     */
    private TermManageCP param = null;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private DispMonitorEquipBO requestDispMonitorEquipBO = null;

    //CWK2-0289SI4 削除開始
//    /**
//     * 子画面受け渡し用自画面フレームです。
//     */
//    private AbstractMonitoringFrame frame = null;
    //CWK2-0289SI4 削除終了

    /**
     * 自画面の親フレームです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    //CWK2-0127FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0127FC 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorEquipCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期化処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能ＩＤを設定する
        this.setFunctionId(FUNCTION_ID);
        // 画面タイトルを設定
        this.setTitle(FUNCTION_NAME);
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 771, 408));
        this.setContentPane(getMainPanel());
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
        //CWK2-0289SI4 削除開始
//        // 子画面受け渡し用フレームをセットする。
//        frame = this;
        //CWK2-0289SI4 削除終了
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
             mainPanel = new BasePanel();
             mainPanel.setLayout(null);
             mainPanel.add(getDispMonitorTable(), null);
             mainPanel.add(getCloseButton(), null);
             //CWK2-0289SI4 削除開始
//             mainPanel.add(getBufferTable(), null);
             //CWK2-0289SI4 削除終了
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 監視設備一覧テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備一覧テーブル
     */
    private BaseTable getDispMonitorTable() {

        if (dispMonitorTable == null) {
            dispMonitorTable = createTable();
            dispMonitorTable.setVisible(false);
        }
        return dispMonitorTable;
    }

    //CWK2-0289SI4 削除開始
//    /**
//     * <p>[概 要] バッファテーブルを返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return バッファテーブル
//     */
//    private BaseTable getBufferTable() {
//
//        if (bufferTable == null) {
//            bufferTable = createTable();
//        }
//        return bufferTable;
//    }
    //CWK2-0289SI4 削除終了

    /**
     * <p>[概 要] 設備監視テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備監視一覧テーブル
     */
    private BaseTable createTable() {
        // テーブルの生成
        BaseTable table = new BaseTable();
        // セルの選択状態を暗くする。
        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        //選択できない状態にする
        table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // サイズ変更不可カラム数
        table.setFrozenColumns(4);
        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
            // カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
            for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {
                // カラムヘッダセルの値を設定
                colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowLoop], rowLoop);
                // カラムヘッダ行のセルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                cellStyle.setEditable(false);
                cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                cellStyle.setHorizontalAlignment(JLabel.CENTER);
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                if (rowLoop == 1) {
                    // 右ボーダー除去
                    int cellBorderSide =  JCTableEnum.BORDERSIDE_LEFT
                    | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM;
                    cellStyle.setCellBorderSides(cellBorderSide);
                } else if (rowLoop == 2) {
                    // 左ボーダー除去
                    int cellBorderSide =  JCTableEnum.BORDERSIDE_RIGHT
                            | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM;
                    cellStyle.setCellBorderSides(cellBorderSide);
                }
                colRow.setCellStyleAt(cellStyle, rowLoop);
            }
            // カラムヘッダ行グループに追加する
            columnHeader.addTableRow(colRow);
        }
        // 列幅
        int[] columnWidth = {68, 380, 30, 250};
        // テーブルへヘッダ行の設定
        table.setColumnHeader(columnHeader, columnWidth);
        // テーブルヘッダ行の高さ設定
        table.setPixelHeight(JCTableEnum.ALL, 21);
        // テーブルの設定
        table.setEnabled(true);
        // テーブルの設定
        table.setLocation(10, 5);
        table.setSize(745, 336);
        //垂直スクロールバーを必要なときに設定
        table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);

        table.repaint();
        return table;
    }

    /**
     * <p>[概 要] 行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowValueBO 行データ
     * @param detailloop 行数
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(DispMonitorEquipBO rowValueBO, int detailloop) {

        BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);

        // 列ループ(この画面では行)
        for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {
            // セルに値を設定する
            switch (rowloop) {
                case 0:
                    // フロアを設定
                    detailRow.setValueAt(rowValueBO.getFloorName(), rowloop);
                    break;
                case 1:
                    // 設備を設定
                    detailRow.setValueAt(
                            (rowValueBO.getSotiNameOwnership() == null ? "" : rowValueBO.getSotiNameOwnership())
                            + " "
                            + rowValueBO.getSotiNameIndividual(), rowloop);
                    break;
                case 2:
                    // 号器を設定
                    detailRow.setValueAt(rowValueBO.getGokiNum().toString(), rowloop);
                    break;
                case 3:
                    // 資産管理会社を設定
                    detailRow.setValueAt(rowValueBO.getSisnkaiName(), rowloop);
                    break;
                default:
            }
            // セルスタイルの設定
            BaseCellStyle cellStyle = new BaseCellStyle();
            // セル編集可否設定
            cellStyle.setEditable(false);
            // セルボーダー設定
            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
            if (rowloop == 1) {
                // 水平位置設定(左詰)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 右ボーダー除去
                int cellBorderSide =  JCTableEnum.BORDERSIDE_LEFT
                | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM;
                cellStyle.setCellBorderSides(cellBorderSide);
            } else if (rowloop == 2) {
                // 水平位置設定(右詰)
                cellStyle.setHorizontalAlignment(JLabel.RIGHT);
                // 左ボーダー除去
                int cellBorderSide =  JCTableEnum.BORDERSIDE_RIGHT
                        | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM;
                cellStyle.setCellBorderSides(cellBorderSide);
            } else {
                // 水平位置設定(左詰)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
            }
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // セル文字色設定
            cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);
            // 行にスタイルを設定
            detailRow.setCellStyleAt(cellStyle, rowloop);
        }
        //行グループに行を設定
        detailRowGroup.addTableRow(detailRow);

        return detailRowGroup;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton("閉じる");
            closeButton.setLocation(645, 346);
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        //親画面を活性化する。
        parentFrame.setEnabled(true);
        //親画面を前面に表示
        parentFrame.toFront();
        if (param.getFrame() instanceof DispMonitorAreaCL
                || param.getFrame() instanceof DispMonitorAreaSpareTermCL) {
            if (param.getTermManageId() == null) {
                PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();
            } else {
                PublishingConnect.getInstance().removeDispMonitorSetupSttnCustTermChildCL();
            }
        }

        //CWK2-0031SP 修正開始
        param.setFrame(null);
        //CWK2-0031SP 修正終了

        dispose();

    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {

        // メッセージを生成
        requestDispMonitorEquipBO = new DispMonitorEquipBO();
        // 処理Idの設定
        requestDispMonitorEquipBO.setProcessId("init");
        // 画面間パラメータからのビルIDを設定
        requestDispMonitorEquipBO.setBillId(param.getBuildId());
        // 画面間パラメータからのブロック支店CDを設定
        requestDispMonitorEquipBO.setSitenCd(param.getBlockCd());
        // 親画面判別用ユーザ区分CDを設定
        requestDispMonitorEquipBO.setSelectedUserKbnCd(param.getUserKbnCd());

        //前画面が監視区域表示（お客様端末、災対・情報表示・お客様監視）の場合は、端末管理ＩＤがセットされる
        if (param.getTermManageId() != null) {
            requestDispMonitorEquipBO.setSelectedTermId(param.getTermManageId());
        }

        // 初期情報取得のイベント処理を非同期で行うスレッド
        DispMonitorEquipEventThread thread = new DispMonitorEquipEventThread(this, requestDispMonitorEquipBO);
        thread.start();

    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    public void executeInfoDisp(DispMonitorEquipBO resMessage) {
        //CWK2-0127FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0127FC 修正終了
        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {
            // テーブル展開用配列に詳細データを格納
            col = resMessage.getDetail();

            //CWK2-0289SI4 削除開始
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    //詳細行を設定する
//                    getBufferTable().setVisible(true);
//                    getDispMonitorTable().setVisible(false);
//                }
//            });
            //CWK2-0289SI4 削除終了

            BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];

            if (col != null) {
                for (int i = 0; i < col.size(); i++) {
                    tableRow[i] = makeGroup((DispMonitorEquipBO)(col.get(i)), i);
                }
            }
            // テーブルに追加。
            getDispMonitorTable().addTableRowGroups(tableRow);
            //CWK2-0289SI4 修正開始
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    //詳細行を設定する
//                    getDispMonitorTable().setVisible(true);
//                    getBufferTable().setVisible(false);
//                }
//            });
            try {
                //AWTイベントディスパッチで非同期に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        getDispMonitorTable().setVisible(true);
                    }
                });
            } catch (InterruptedException e) {
                // 対応する必要はありません
            } catch (InvocationTargetException e) {
                // 対応する必要はありません
            }
            //CWK2-0289SI4 修正終了
        }
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0127FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0127FC 修正終了

        // 閉じるボタンにフォーカスを移す。
        closeButton.requestFocus();
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {
        // 画面情報をクリア
        dispMonitorTable.removeAllData();
    }

    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParam パラメータ
     */
    public void setParameter(TermManageCP newParam) {
        if (parentFrame == null) {
            parentFrame = newParam.getFrame();

            // 配信接続要求機能に画面オブジェクトを登録
            if (newParam.getFrame() instanceof DispMonitorAreaCL
                 || newParam.getFrame() instanceof DispMonitorAreaSpareTermCL) {
                if (newParam.getTermManageId() == null) {
                    PublishingConnect.getInstance().addDispMonitorSttnMonitorTermChildCL(this);
                } else {
                    PublishingConnect.getInstance().addDispMonitorSetupSttnCustTermChildCL(this);
                }
            }
        }
        param = newParam;
        if (MHH.isDebug()) {
            MHH.debug("お客様端末の場合は、端末管理ＩＤがセットされています。");
            MHH.debug("選択された端末管理ID：" + param.getTermManageId());
        }
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0127FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0127FC 修正終了
        return;
    }
}

/*
 * $Log: DispMonitorEquipCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
