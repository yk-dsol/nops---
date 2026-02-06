package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.common.constants.RecvElecTypeConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import com.klg.jclass.table.JCCellBorder;
import com.klg.jclass.table.JCCellRange;
import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 設備監視システム 停電情報表示画面クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 機能名称が「停電」→「受電形態」に変更されています。(v2_2-05)。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/xx/xx 初版。
 *            2007/01/30 v2_2-15,05 変更。
 *            2007/03/12 CW22-0160SI バグ修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 * @author 2007/01/30 鄭林琳 v2_2-15,05 変更
 * @author 2007/03/12 李可 CW22-0160SI バグ修正
 */
public class PowerfailInfoDispCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailInfoDispCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに停電情報表示の画面IDを設定します。
     */
    public static final String FUNCTION_ID = "A040100";

    /**
     * 機能名に停電情報表示の画面名を設定します。
     */
    //v2_2-05 変更行
    //private static final String FUNCTION_NAME = "停電情報表示";
    private static final String FUNCTION_NAME = "受電形態情報表示";
    /**
     * システムエラーの場合に出力する異常ダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel labelBil = null;

    /**
     * ビルかなテキストボックスです。
     */
    private BaseTextField textFieldBilKana = null;

    /**
     * ビルテキストボックスです。
     */
    private BaseTextField textFieldBil = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel labelAsstManageCmpy = null;

    /**
     * 資産管理会社テキストボックスです。
     */
    private BaseTextField textFieldAsstManageCmpy = null;

    /**
     * 停電情報ラベルです。
     */
    //v2_2-05 削除行
    //private BaseLabel labelPowerFailInfo = null;

    /**
     * 停電情報テーブルです。
     */
    //v2_2-05 削除行
    //private BaseTable tablePowerfailInfo = null;

    /**
     * 共有ビル情報ラベルです。
     */
    private BaseLabel labelComBilInfo = null;

    /**
     * 共有ビル情報テーブルです。
     */
    private BaseTable tableComBilInfo = null;

    /**
     * 結果電文取得情報結果です。
     */
    private PowerfailInfoDispRsltMsgBO powInfoRslt;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;
    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * 停電情報テーブルカラムヘッダのデータです。
     */
    //v2_2-05 削除開始
    //private static final String[][] TABLE_COLUMN_HEDAER_POWERFAILINFO = {
    //        {"フロア",
    //            "設備・号器" + ClientUtil.LINE_SEPARATOR + "資産管理会社",
    //            "停電" + ClientUtil.LINE_SEPARATOR + "発生日時",
    //            "停電" + ClientUtil.LINE_SEPARATOR + "経過時間"},
    //            {"", "", "", ""}};
    //v2_2-05 削除終了

    /**
     * 停電情報のテーブルカラムヘッダグループの列数です。
     */
    //v2_2-05 削除行
    //private static final int TABLE_COLUMN_SIZE_POWERFAILINFO = TABLE_COLUMN_HEDAER_POWERFAILINFO[0].length;

    /**
     * 共有ビル情報のテーブルカラムヘッダのデータです。
     */
    //v2_2-05 変更行
    //private static final String[][] TABLE_COLUMN_HEDAER_COMBILINFO = {{"ビル" + ClientUtil.LINE_SEPARATOR + "資産管理会社"},
    //        {""}};
    private static final String[][] TABLE_COLUMN_HEDAER_COMBILINFO = {{"受電形態" , "ビル"}};

    /**
     * 共有ビル情報のテーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE_COMBILINFO = TABLE_COLUMN_HEDAER_COMBILINFO[0].length;

    /**
     * 結果電文取得情報です。
     */
    private ICsMessage pdRslt;

    /**
     * 停電情報表示要求電文項目です。
     */
    private List pdReqList = null;

    /**
     * 停電情報表示画面受取パラメータです。
     */
    private IPowerfailInfoDispCP powerfailInfoDispCP = null;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(PowerfailInfoDispCL.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailInfoDispCL() {
        super(true, false, 520);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 処理IDを設定する
        this.setFunctionId(FUNCTION_ID);
        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // 位置、サイズ設定
        //v2_2-05 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 536, 490));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 536, 385));
        this.setContentPane(getPanelMain());
        //フォーカスオーダーの設定
        this.setFocusOrder();
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーダイアログを出します。</p>
     * <p>[備 考] タイトルにエラーが起きた時間を出します。</p>
     * @param e Exception（エラー）
     */
    private void setErrorMsgDlg(Exception e) {
        if (MHH.isDebug()) {
            MHH.error(e);
        }
        // ファイル出力失敗
        // ダイアログを生成
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                SYSTEM_ERROR_DIALOG);
        // ダイアログを表示
        dialog.showDialog();
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 親画面から遷移パラメータ受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerCP 遷移パラメータ情報
     */
    public void receiveParentParameter(IPowerfailInfoDispCP newPowerCP) {
        // 停電情報表示要求電文項目
        pdReqList = new ArrayList();
        try {
            // 画面間パラメータ受け取り
            this.powerfailInfoDispCP = newPowerCP;
            if (powerfailInfoDispCP == null) {
                setErrorMsgDlg(new Exception());
                return;
            }
            // 東西ＯＰＣ識別ＣＤ
            pdReqList.add(new Integer(powerfailInfoDispCP.getA040100eandwOpcDistingCd()));
            // ブロック支店ＣＤです。
            pdReqList.add(new Integer(powerfailInfoDispCP.getA040100blockBranchCd()));
            //県域支店ＣＤです。
            pdReqList.add(new Integer(powerfailInfoDispCP.getA040100kenikiBranchCd()));
            //サービスセンタＣＤです。
            pdReqList.add(new Integer(powerfailInfoDispCP.getA040100scCd()));
            //ビルＩＤです。
            pdReqList.add((powerfailInfoDispCP.getA040100bilId()));

            if (MHH.isDebug()) {
                MHH.debug("initialize 初期処理 コンストラクタで受け取った変数の確認：" + powerfailInfoDispCP.toString());
            }
        } catch (Exception e) {
            setErrorMsgDlg(e);
        }
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayPowerfailInfoDisp() {
        //停電情報表示取得処理を非同期で行うスレッド呼出
        PowerfailInfoDispEventThread thrd = new PowerfailInfoDispEventThread(this,
                PowerfailInfoDispReqMsgBO.POWERFAIL_INFO_DISP_MESSAGE_ID,
                pdReqList);
        thrd.start();
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // 閉じる実行処理
        closeActionPerformed();
    }

    /**
     * <p>[概 要] 画面を閉じるための処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // フレームを破棄
        this.dispose();
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getPanelMain() {
        if (panelMain == null) {
            labelComBilInfo = new BaseLabel();
            //v2_2-05 削除行
            //labelPowerFailInfo = new BaseLabel();
            labelAsstManageCmpy = new BaseLabel();
            labelBil = new BaseLabel();
            panelMain = new BasePanel();
            panelMain.setLayout(null);
            labelBil.setLocation(10, 30);
            labelBil.setSize(50, 20);
            labelBil.setText("ビル名：");
            labelAsstManageCmpy.setLocation(240, 30);
            labelAsstManageCmpy.setSize(90, 20);
            labelAsstManageCmpy.setText("資産管理会社：");
            //v2_2-05 削除開始
            //labelPowerFailInfo.setLocation(10, 55);
            //labelPowerFailInfo.setSize(70, 20);
            //labelPowerFailInfo.setText("停電情報");
            //v2_2-05 削除終了

            //v2_2-05 変更行
            //labelComBilInfo.setLocation(10, 181);
            labelComBilInfo.setLocation(10, 55);
            labelComBilInfo.setSize(100, 20);

            //v2_2-05 変更行
            //labelComBilInfo.setText("共有ビル情報");
            labelComBilInfo.setText("ビル受電形態情報");

            //v2_2-05 削除行
            //panelMain.add(getTablePowerfailInfo(), null);
            panelMain.add(labelComBilInfo, null);
            panelMain.add(getTableComBilInfo(), null);

            panelMain.add(labelBil, null);
            panelMain.add(getTextFieldBilKana(), null);
            panelMain.add(getTextFieldBil(), null);
            panelMain.add(labelAsstManageCmpy, null);
            panelMain.add(getTextFieldAsstManageCmpy(), null);
            //v2_2-05 削除行
            //panelMain.add(labelPowerFailInfo, null);

            panelMain.add(getButtonClose(), null);
        }
        return panelMain;
    }

    /**
     * <p>[概 要] ビルかなテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルかなテキストボックス
     */
    private BaseTextField getTextFieldBilKana() {

         if (textFieldBilKana == null) {
            //メッセージデータオブジェクトから値を取り出す
            textFieldBilKana = new BaseTextField();
            textFieldBilKana.setLocation(60, 5);
            textFieldBilKana.setSize(460, 20);
            textFieldBilKana.setLimitLen(60, false);
            textFieldBilKana.setText("");
            textFieldBilKana.setEditable(false);
        }
        return textFieldBilKana;
    }

    /**
     * <p>[概 要] ビルかなテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setData ビル読み仮名称
     * @return ビルかなテキストボックス
     */
    private BaseTextField getTextFieldBilKana(String setData) {

         if (textFieldBilKana == null) {
            //メッセージデータオブジェクトから値を取り出す
            textFieldBilKana = new BaseTextField();
            textFieldBilKana.setLocation(60, 5);
            textFieldBilKana.setSize(460, 20);
            textFieldBilKana.setLimitLen(60, false);
            textFieldBilKana.setEditable(false);
        }
        textFieldBilKana.setText(setData);
        return textFieldBilKana;
    }

    /**
     * <p>[概 要] ビルテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストボックス
     */
    private BaseTextField getTextFieldBil() {
        if (textFieldBil == null) {
            textFieldBil = new BaseTextField();
            textFieldBil.setLocation(60, 30);
            textFieldBil.setSize(170, 20);
            textFieldBil.setLimitLen(26, false);
            textFieldBil.setText("");
            textFieldBil.setEditable(false);
        }
        return textFieldBil;
    }

    /**
     * <p>[概 要] ビルテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setData ビル名称
     * @return ビルテキストボックス
     */
    private BaseTextField getTextFieldBil(String setData) {
        if (textFieldBil == null) {
            textFieldBil = new BaseTextField();
            textFieldBil.setLocation(60, 30);
            textFieldBil.setSize(170, 20);
            textFieldBil.setLimitLen(26, false);
            textFieldBil.setEditable(false);
        }
        textFieldBil.setText(setData);
        return textFieldBil;
    }

    /**
     * <p>[概 要] 資産管理会社テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社テキストボックス
     */
    private BaseTextField getTextFieldAsstManageCmpy() {
        if (textFieldAsstManageCmpy == null) {
            textFieldAsstManageCmpy = new BaseTextField();
            textFieldAsstManageCmpy.setLocation(325, 30);
            textFieldAsstManageCmpy.setSize(195, 20);
            textFieldAsstManageCmpy.setLimitLen(40, false);
            textFieldAsstManageCmpy.setText("");
            textFieldAsstManageCmpy.setEditable(false);
        }
        return textFieldAsstManageCmpy;
    }

    /**
     * <p>[概 要] 資産管理会社テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setData 資産管理会社名称
     * @return 資産管理会社テキストボックス
     */
    private BaseTextField getTextFieldAsstManageCmpy(String setData) {
        if (textFieldAsstManageCmpy == null) {
            textFieldAsstManageCmpy = new BaseTextField();
            textFieldAsstManageCmpy.setLocation(325, 30);
            textFieldAsstManageCmpy.setSize(195, 20);
            textFieldAsstManageCmpy.setLimitLen(40, false);
            textFieldAsstManageCmpy.setEditable(false);
        }
        textFieldAsstManageCmpy.setText(setData);
        return textFieldAsstManageCmpy;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {
        if (buttonClose == null) {
            buttonClose = new BaseButton();
            //v2_2-05 変更行
            //buttonClose.setLocation(412, 425);
            buttonClose.setLocation(412, 325);
            buttonClose.setSize(110, 25);
            buttonClose.setText("閉じる");
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] 停電情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 削除</p>
     * @return 停電情報テーブル
     */
    //private BaseTable getTablePowerfailInfo() {
    //    if (tablePowerfailInfo == null) {
    //        tablePowerfailInfo = new BaseTable();
    //        tablePowerfailInfo.setLocation(10, 75);
    //        tablePowerfailInfo.setSize(556, 120);
    //        // テーブルセルエリアに
    //        tablePowerfailInfo.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
    //        // 垂直方向のスクロールバーを常に表示しないよう設定
    //        tablePowerfailInfo.setVertSBDisplay(JCTableEnum.SCROLLBAR_NEVER);
    //        // テーブル選択不可
    //        tablePowerfailInfo.setSelectionPolicy(JCTableEnum.SELECT_NONE);
    //        //カラムヘッダ行グループの生成
    //        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE_POWERFAILINFO);
    //        // テーブルの行の高さを21ピクセルで設定
    //        tablePowerfailInfo.setPixelHeight(JCTableEnum.ALL, 21);
    //        // テーブルヘッダー作成
    //        for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER_POWERFAILINFO.length; grouploop++) {
    //            //カラムヘッダ行の生成
    //            BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE_POWERFAILINFO);
    //
    //            for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE_POWERFAILINFO; rowloop++) {
    //                //カラムヘッダセルの値を設定
    //                colRow.setValueAt(TABLE_COLUMN_HEDAER_POWERFAILINFO[grouploop][rowloop],
    //                        rowloop);
    //                //カラムヘッダ行のセルスタイルの設定
    //                BaseCellStyle cellStyle = new BaseCellStyle();
    //                cellStyle.setEditable(false);
    //                cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
    //                cellStyle.setHorizontalAlignment(JLabel.CENTER);
    //                cellStyle.setVerticalAlignment(JLabel.CENTER);
    //                colRow.setCellStyleAt(cellStyle, rowloop);
    //            }
    //            //カラムヘッダ行グループに追加する
    //            columnHeader.addTableRow(colRow);
    //        }
    //        //列幅
    //        int[] columnWidth = {66, 247, 85, 65};
    //        //テーブルへヘッダ行の設定
    //        tablePowerfailInfo.setColumnHeader(columnHeader, columnWidth);
    //
    //        //カラムヘッダのスパン(マージ)を設定。
    //        tablePowerfailInfo.addSpannedRange(new JCCellRange(0, 0, 1, 0));
    //        tablePowerfailInfo.addSpannedRange(new JCCellRange(0, 1, 1, 1));
    //        tablePowerfailInfo.addSpannedRange(new JCCellRange(0, 2, 1, 2));
    //        tablePowerfailInfo.addSpannedRange(new JCCellRange(0, 3, 1, 3));
    //    }
    //
    //    //データがない場合
    //    ArrayList powerfailData = setPowerfailData();
    //    if (powerfailData == null) {
    //        return tablePowerfailInfo;
    //    }
    //
    //    //詳細行を設定する
    //    for (int detailloop = 0; detailloop < powerfailData.size(); detailloop = +3) {
    //        tablePowerfailInfo.addTableRowGroup(makeGroupPowerfail(detailloop, powerfailData));
    //    }
    //
    //    //テーブルリペイント
    //    tablePowerfailInfo.repaint();
    //
    //    return tablePowerfailInfo;
    //}

    /**
     * <p>[概 要] 停電情報の行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 削除</p>
     * @param powerfailData 停電情報データ
     * @param grouploop カラム行
     * @return テーブル行グループ
     */
    //private BaseTableRowGroup makeGroupPowerfail(int grouploop, ArrayList powerfailData) {
    //
    //    // 行グループの単位を設定
    //    BaseTableRowGroup detailRowGroup = null;
    //
    //    // メイン行
    //    ArrayList newRowList = (ArrayList) powerfailData.get(grouploop);
    //    ArrayList newRowList1 = (ArrayList) powerfailData.get(grouploop + 1);
    //    ArrayList newRowList2 = (ArrayList) powerfailData.get(grouploop + 2);
    //
    //    int rowLength = powerfailData.size();
    //
    //    // グループ詳細行生成
    //    detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE_POWERFAILINFO, rowLength, 0);
    //    Object baseVal = null;
    //    BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE_POWERFAILINFO);
    //    BaseTableRow detailRow1 = new BaseTableRow(TABLE_COLUMN_SIZE_POWERFAILINFO);
    //    BaseTableRow detailRow2 = new BaseTableRow(TABLE_COLUMN_SIZE_POWERFAILINFO);
    //
    //    // 行ループ
    //    for (int rowloop = 0; rowloop < newRowList.size(); rowloop++) {
    //
    //        // 1段目データ格納
    //        detailRow.setValueAt(newRowList.get(rowloop), rowloop);
    //        // セルスタイル格納
    //        detailRow.setCellStyleAt(setCellStylePowerfail(0, rowloop, newRowList.get(rowloop),
    //                baseVal), rowloop);
    //
    //        // 2段目データ格納
    //        detailRow1.setValueAt(newRowList1.get(rowloop), rowloop);
    //        // セルスタイル格納
    //        detailRow1.setCellStyleAt(setCellStylePowerfail(1, rowloop, newRowList1.get(rowloop),
    //                newRowList.get(0)), rowloop);
    //
    //        // 3段目データ格納
    //        detailRow2.setValueAt(newRowList2.get(rowloop), rowloop);
    //        // セルスタイル格納
    //        detailRow2.setCellStyleAt(setCellStylePowerfail(2, rowloop, newRowList2.get(rowloop),
    //                newRowList.get(0)), rowloop);
    //    }
    //    detailRowGroup.addTableRow(detailRow);
    //    detailRowGroup.addTableRow(detailRow1);
    //    detailRowGroup.addTableRow(detailRow2);
    //
    //    //テーブルに行グループを設定
    //    return detailRowGroup;
    //}

    /**
     * <p>[概 要] 停電情報テーブルのセルスタイルを返します。</p>
     * <p>[詳 細] 一セル内の制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 削除</p>
     * @param row 行番号
     * @param col 列番号
     * @param val セル値
     * @param val2 セル基準値
     * @return セルスタイル
     */
    //private BaseCellStyle setCellStylePowerfail(int row, int col, Object val, Object val2) {
    //    BaseCellStyle cellStyle = new BaseCellStyle(); //セルスタイルの生成
    //    // セルボーダーサイド
    //    int cellBorderSide = 0;
    //    if (row == 0) {
    //
    //        // 1行目は上側にセルボーダー有り。下側はなし。
    //        cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
    //
    //    } else if (row == 2) {
    //
    //        // 最終行のときは下側にセルボーダーを設定。
    //        cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
    //    } else {
    //
    //        // 以外は上下のセルボーダー無し
    //        cellBorderSide = 0;
    //    }
    //
    //    // 左右のセルボーダー有り。
    //    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
    //            | JCTableEnum.BORDERSIDE_RIGHT;
    //    // セルボーダーサイドを設定
    //    cellStyle.setCellBorderSides(cellBorderSide);
    //
    //    // セルの編集不可に設定
    //    cellStyle.setEditable(false);
    //    switch (col) {
    //        case 0: //フロア
    //            // 水平位置設定(中央)
    //            cellStyle.setHorizontalAlignment(JLabel.LEFT);
    //            // 垂直位置設定(中央)
    //            cellStyle.setVerticalAlignment(JLabel.CENTER);
    //            // セル文字色設定
    //            cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
    //
    //            break;
    //        case 1: //設備 資産管理会社
    //            // 水平位置設定(中央)
    //            cellStyle.setHorizontalAlignment(JLabel.LEFT);
    //            // 垂直位置設定(中央)
    //            cellStyle.setVerticalAlignment(JLabel.CENTER);
    //            // セル文字色設定
    //            cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
    //
    //            break;
    //        case 2: //停電 発生日時
    //            // 水平位置設定(中央)
    //            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
    //            // 垂直位置設定(中央)
    //            cellStyle.setVerticalAlignment(JLabel.CENTER);
    //            // セル文字色設定
    //            cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
    //
    //            break;
    //        case 3: //停電 経過時間
    //            // 水平位置設定(中央)
    //            cellStyle.setHorizontalAlignment(JLabel.RIGHT);
    //            // 垂直位置設定(中央)
    //            cellStyle.setVerticalAlignment(JLabel.CENTER);
    //            // セル文字色設定
    //            cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
    //
    //            break;
    //        default:
    //    }
    //    return cellStyle;
    //}

    /**
     * <p>[概 要] 共有ビル情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有ビル情報テーブル
     */
    private BaseTable getTableComBilInfo() {
        if (tableComBilInfo == null) {
            tableComBilInfo = new BaseTable();
            //v2_2-05 変更開始
            //tableComBilInfo.setLocation(10, 200);
            tableComBilInfo.setLocation(10, 74);
            //tableComBilInfo.setSize(417, 220);
            tableComBilInfo.setSize(510, 231);
            //スクロールバー(垂直)は「表示」に設定
            tableComBilInfo.setVertSBDisplay(JCTableEnum.SCROLLBAR_ALWAYS);
            //v2_2-05 変更終了

            // テーブルセルエリア
            tableComBilInfo.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            //カラムヘッダ行グループの生成
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE_COMBILINFO);
            // テーブルの行の高さを21ピクセルで設定
            tableComBilInfo.setPixelHeight(JCTableEnum.ALL, 21);
            //スクロールバー(横)は「非表示」に設定
            tableComBilInfo.setHorizSBDisplay(2);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER_COMBILINFO.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE_COMBILINFO);

                for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE_COMBILINFO; rowloop++) {
                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(TABLE_COLUMN_HEDAER_COMBILINFO[grouploop][rowloop],
                            rowloop);
                    //カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    cellStyle.setEditable(false);
                    cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                //カラムヘッダ行グループに追加する
                columnHeader.addTableRow(colRow);
            }
            // 列幅
            // v2_2-05 変更行
			//int[] columnWidth = {400};
            int[] columnWidth = {90, 403};
            // テーブルへヘッダ行の設定
            tableComBilInfo.setColumnHeader(columnHeader, columnWidth);

            // カラムヘッダのスパン(マージ)を設定。
            // v2_2-05 変更行
            // tableComBilInfo.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            tableComBilInfo.addSpannedRange(new JCCellRange(1, 0, 1, 0));

        }
        //データがない場合
        ArrayList comBilInfoData = setComBilInfoData();
        if (comBilInfoData == null) {
            return tableComBilInfo;
        }

        //詳細行を設定する
        //v2_2-05 変更行
        //for (int detailloop = 0; detailloop < comBilInfoData.size(); detailloop += 3) {
        for (int detailloop = 0; detailloop < comBilInfoData.size(); detailloop += 5) {
            tableComBilInfo.addTableRowGroup(makeGroupComBil(detailloop, comBilInfoData));
        }
        //テーブルリペイント
        tableComBilInfo.repaint();
        return tableComBilInfo;
    }

    /**
     * <p>[概 要] 共有ビル情報の行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param grouploop カラム行
     * @param comBilInfoData 共有ビル情報データ
     * @return テーブル行グループ
     */
    private BaseTableRowGroup makeGroupComBil(int grouploop, ArrayList comBilInfoData) {

        // 行グループの単位を設定
        BaseTableRowGroup detailRowGroupComBil = null;
        // メイン行
        String newRowList = String.valueOf(comBilInfoData.get(grouploop));
        String newRowList1 = String.valueOf(comBilInfoData.get(grouploop + 1));
        String newRowList2 = String.valueOf(comBilInfoData.get(grouploop + 2));
        //v2_2-05 追加開始
        String newRowList3 = String.valueOf(comBilInfoData.get(grouploop + 3));
        String newRowList4 = String.valueOf(comBilInfoData.get(grouploop + 4));
        //v2_2-05 追加終了

        // グループ詳細行生成
        detailRowGroupComBil = new BaseTableRowGroup(TABLE_COLUMN_SIZE_COMBILINFO);
        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE_COMBILINFO);
        BaseTableRow detailRow1 = new BaseTableRow(TABLE_COLUMN_SIZE_COMBILINFO);
        //v2_2-05 削除行
        //BaseTableRow detailRow2 = new BaseTableRow(TABLE_COLUMN_SIZE_COMBILINFO);

        // 1段目データ格納
        detailRow.setValueAt(newRowList, 0);
        //v2_2-05 変更開始
        // セルスタイル格納
        //detailRow.setCellStyleAt(setCellStyleComBil(0), 0);
        BaseCellStyle jyudennKeitaiCellStyle = setCellStyleComBil(0, newRowList4);
        // 水平位置設定(中央)
        jyudennKeitaiCellStyle.setHorizontalAlignment(JLabel.CENTER);
        detailRow.setCellStyleAt(jyudennKeitaiCellStyle, 0);
        // 1段目の1データ格納
        detailRow.setValueAt(newRowList1, 1);
        // セルスタイル格納
        detailRow.setCellStyleAt(setCellStyleComBil(0, newRowList4), 1);
        //v2_2-05 変更終了

        //v2_2-05 変更開始
        // 2段目データ格納
        //detailRow1.setValueAt(newRowList1, 0);
        // セルスタイル格納
        //detailRow1.setCellStyleAt(setCellStyleComBil(1), 0);
        // 2段目データ格納
        detailRow1.setValueAt(newRowList2, 0);
        // セルスタイル格納
        detailRow1.setCellStyleAt(setCellStyleComBil(1, newRowList4), 0);
        // 2段目の1データ格納
        detailRow1.setValueAt(newRowList3, 1);
        // セルスタイル格納
        detailRow1.setCellStyleAt(setCellStyleComBil(1, newRowList4), 1);
        //v2_2-05 変更終了

        //v2_2-05 削除開始
        // 3段目データ格納
        //detailRow2.setValueAt(newRowList2, 0);
        // セルスタイル格納
        //detailRow2.setCellStyleAt(setCellStyleComBil(2), 0);
        //v2_2-05 削除終了

        detailRowGroupComBil.addTableRow(detailRow);
        detailRowGroupComBil.addTableRow(detailRow1);

        //v2_2-05 削除行
        //detailRowGroupComBil.addTableRow(detailRow2);

        //テーブルに行グループを設定
        return detailRowGroupComBil;
    }

    /**
     * <p>[概 要] 共有ビル情報テーブルのセルスタイルを返します。</p>
     * <p>[詳 細] 一セル内の制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 削除</p>
     * @param row 行番号
     * @return セルスタイル
     */
    //private BaseCellStyle setCellStyleComBil(int row) {
    //    BaseCellStyle cellStyle = new BaseCellStyle(); //セルスタイルの生成
    //    // セルボーダーサイド
    //    int cellBorderSide = 0;
    //    if (row == 0) {
    //        // 1行目は上側にセルボーダー有り。下側はなし。
    //        cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
    //    } else if (row == 2) {
    //        // 最終行のときは下側にセルボーダーを設定。
    //        cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
    //    } else {
    //        // 以外は上下のセルボーダー無し
    //        cellBorderSide = 0;
    //    }
    //    // 左右のセルボーダー有り。
    //    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
    //            | JCTableEnum.BORDERSIDE_RIGHT;
    //    // セルボーダーサイドを設定
    //    cellStyle.setCellBorderSides(cellBorderSide);
    //    // セルの編集不可に設定
    //    cellStyle.setEditable(false);
    //    //設備 資産管理会社
    //    // 水平位置設定(中央)
    //    cellStyle.setHorizontalAlignment(JLabel.LEFT);
    //    // 垂直位置設定(中央)
    //    cellStyle.setVerticalAlignment(JLabel.CENTER);
    //    // 上下のセルボーダーサイドの設定。
    //    return cellStyle;
    //}

    /**
     * <p>[概 要] 共有ビル情報テーブルのセルスタイルを返します。</p>
     * <p>[詳 細] 一セル内の制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 追加</p>
     * @param row 行番号
     * @param cellBackColorFlg 背景色フラグ(0:水色 1:薄黄)
     * @return セルスタイル
     */
    private BaseCellStyle setCellStyleComBil(int row, String cellBackColorFlg) {
        BaseCellStyle cellStyle = new BaseCellStyle(); //セルスタイルの生成
        // セルボーダーサイド
        int cellBorderSide = 0;
        if (row == 0) {
            // 1行目は上側にセルボーダー有り。下側はなし。
            cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
        } else if (row == 2) {
            // 最終行のときは下側にセルボーダーを設定。
            cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
        } else {
            // 以外は上下のセルボーダー無し
            cellBorderSide = 0;
        }
        // 左右のセルボーダー有り。
        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                | JCTableEnum.BORDERSIDE_RIGHT;
        // セルボーダーサイドを設定
        cellStyle.setCellBorderSides(cellBorderSide);
        // セルの編集不可に設定
        cellStyle.setEditable(false);
        //設備 資産管理会社
        // 水平位置設定(左)
        cellStyle.setHorizontalAlignment(JLabel.LEFT);
        // 垂直位置設定(中央)
        cellStyle.setVerticalAlignment(JLabel.CENTER);
        // セル背景色
        if (String.valueOf(RecvElecTypeConstants.BUSINES_RECVELEC).equals(cellBackColorFlg)) {
            //水色を設定する
            cellStyle.setBackground(ScreenColorConstants.BACK_SYOYO_BUIL);
        } else if (String.valueOf(RecvElecTypeConstants.SECOND_RECVELEC).equals(cellBackColorFlg)) {
            //薄黄を設定する
            cellStyle.setBackground(ScreenColorConstants.BACK_NIJI_BUIL);
        }

        // 上下のセルボーダーサイドの設定。
        return cellStyle;
    }

    /**
     * <p>[概 要] 停電情報データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 削除</p>
     * @return 停電情報データ
     */
    //private ArrayList setPowerfailData() {
    //    ArrayList cellRowData = new ArrayList();
    //    //メッセージデータオブジェクトから値を取り出す
    //    PowerfailInfoDispRsltMsgBO powerfailInfoRslt = (PowerfailInfoDispRsltMsgBO)pdRslt;
    //    if (powerfailInfoRslt == null) {
    //        return null;
    //    }
    //    //停電情報取得
    //    List lstPowerSetBo = powerfailInfoRslt.getPowerfailInfoBOList();
    //    if (lstPowerSetBo.size() < 0 || lstPowerSetBo.isEmpty()) {
    //        return null;
    //    }
    //
    //    PowerfailInfoDispBO powerSetBo = (PowerfailInfoDispBO)lstPowerSetBo.get(0);
    //
    //    //1行目はじめ***********************************************
    //    ArrayList detailRowData1 = new ArrayList();
    //    // 設置フロア
    //    detailRowData1.add(powerSetBo.getFloorNm()); //設置フロア名称
    //
    //    //停電発生日時の編集
    //    //v2_2-15変更行
    //    //String strGenDt = TextHelper.formatDate(powerSetBo.getAlarmGenDt());
    //    String strGenDt = TextHelper.formatDate2(powerSetBo.getAlarmGenDt());
    //    String strGenDtDisp;
    //    // 監視装置名称(共通)＋号器
    //    // 設備(監視装置名称(共有))
    //    StringBuffer sbKanniReCnmGoki = new StringBuffer(
    //            StringUtil.rightPadding(powerSetBo.getMonitorEquipNm1(),
    //                    PaddingCharConstants.PADDING_CHAR,
    //                    36));
    //    // 号器
    //    sbKanniReCnmGoki.append(StringUtil.leftPadding(
    //            powerSetBo.getGoki(),
    //                    PaddingCharConstants.PADDING_CHAR, 4));
    //    detailRowData1.add(sbKanniReCnmGoki.toString());
    //    // 警報日時識別が0でない判定用変数
    //    boolean bAlarmDtFlgNotZero = false;
    //    //警報日時識別が0ならば()をつけて表示
    //    if (Integer.toString(powerSetBo.getAlarmDtFlg()).equals("0")) {
    //        strGenDtDisp = "(" + strGenDt + ")";
    //        detailRowData1.add(strGenDtDisp); //停電発生日時(初期警報時)
    //        bAlarmDtFlgNotZero = false;
    //    } else {
    //        detailRowData1.add(strGenDt); //停電発生日時(変化情報時)
    //        bAlarmDtFlgNotZero = true;
    //    }
    //    try {
    //        //停電経過時間の編集
    //         //現在時刻
    //        Date nowDate = new Date();
    //         //停電時刻
    //        Date alarmDate = powerSetBo.getAlarmGenDt();
    //        //経過時間格納変数
    //        String powerfailTimeDiff = "";
    //        if (alarmDate.getTime() < nowDate.getTime() && bAlarmDtFlgNotZero) {
    //            // 警報日時識別が0でなく、経過時間の算出が出来る場合
    //            // 経過時間の算出
    //            long timeDiff = nowDate.getTime() - alarmDate.getTime();
    //            //「時」の時間差
    //            long timeHour = Math.round(timeDiff / (60 * 60 * 1000));
    //            //「分」の時間差
    //            timeDiff = timeDiff - (timeHour * 60 * 60 * 1000);
    //            long timeMinute = Math.round(timeDiff / (60 * 1000));
    //            String strMin = "";
    //            // 一桁なら０つけをする
    //            if (String.valueOf(timeMinute).length() == 1) {
    //                strMin = "0" + timeMinute;
    //            } else {
    //                strMin = String.valueOf(timeMinute);
    //            }
    //            if (1000 <= timeHour) {
    //                // 停電経過時間が１０００時間以上のとき
    //                powerfailTimeDiff = "算出不能";
    //                detailRowData1.add(powerfailTimeDiff);
    //            } else {
    //                powerfailTimeDiff = timeHour + ":" + strMin + " H";
    //                detailRowData1.add(powerfailTimeDiff); //停電経過時間
    //            }
    //        } else {
    //            detailRowData1.add("算出不能");
    //        }
    //    } catch (Exception e) {
    //        if (MHH.isDebug()) {
    //            MHH.error(e);
    //        }
    //        detailRowData1.add("算出不能");
    //    }
    //    cellRowData.add(detailRowData1);
    //
    //    //2行目はじめ***********************************************
    //    ArrayList detailRowData2 = new ArrayList();
    //
    //    detailRowData2.add(""); //フロア欄 空白
    //    detailRowData2.add(powerSetBo.getMonitorEquipNm2()); //設備(監視装置名称(個別))
    //    detailRowData2.add(""); //停電発生日時欄 空白
    //    detailRowData2.add(""); //停電経過時間欄 空白
    //
    //    cellRowData.add(detailRowData2);
    //    //3行目はじめ***********************************************
    //    ArrayList detailRowData3 = new ArrayList();
    //
    //    detailRowData3.add(""); //フロア欄 空白
    //    detailRowData3.add(powerSetBo.getAsstManageNmEquip()); //資産管理会社
    //    detailRowData3.add(""); //停電発生日時欄 空白
    //    detailRowData3.add(""); //停電経過時間欄 空白
    //
    //    cellRowData.add(detailRowData3);
    //
    //    return cellRowData;
    //}

    /**
     * <p>[概 要] 共有ビル情報データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有ビル情報データ
     */
    private ArrayList setComBilInfoData() {
        ArrayList cellRowData = new ArrayList();
        try {
            //メッセージデータオブジェクトから値を取り出す
            PowerfailInfoDispRsltMsgBO commonInfoRslt = (PowerfailInfoDispRsltMsgBO)pdRslt;
            if (commonInfoRslt == null) {
                return null;
            }
            //共通ビル情報取得
            List pdSetList = commonInfoRslt.getCommonBilInfoList();
            //　v2_2-05 変更開始
            //for (int i = 0; i < pdSetList.size(); i++) {
            //    PowerfailInfoDispBO comBilInfo = (PowerfailInfoDispBO)pdSetList.get(i);
            //    ArrayList editList = setEdit(comBilInfo);
            //    for (int j = 0; j < 3; j++) {
            //        cellRowData.add(editList.get(j));
            //    }
            //}
            for (int i = 0; i < pdSetList.size(); i++) {
                PowerfailInfoDispBO comBilInfo = (PowerfailInfoDispBO)pdSetList.get(i);
                ArrayList editList = setEdit(comBilInfo);
                for (int j = 0; j < 5; j++) {
                    cellRowData.add(editList.get(j));
                }
            }

            int blankLineCount = 5 - pdSetList.size();
            if (blankLineCount > 0) {

                PowerfailInfoDispBO blankBilInfo;
                for (int i = 0; i < blankLineCount; i++) {
                    blankBilInfo = new PowerfailInfoDispBO();
                    // ビル名称
                    blankBilInfo.setBilNm("");
                    // ビル読み仮
                    blankBilInfo.setBilKana("");
                    // ビルランク
                    blankBilInfo.setBilRankNm("");
                    // 受電形態名
                    blankBilInfo.setJyudennKeitai("");
                    // 受電形態CD
                    blankBilInfo.setJyudennKeitaiNmCd(RecvElecTypeConstants.SECOND_RECVELEC);
                    ArrayList editList = setEdit(blankBilInfo);
                    for (int j = 0; j < 5; j++) {
                        cellRowData.add(editList.get(j));
                    }
                }
            }
            //　v2_2-05 変更終了
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.error(e);
            }
        }
        return cellRowData;
    }

    /**
     * <p>[概 要] 共有ビル情報のデータを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有ビル情報
     * @param pdList 共有ビル情報
     */
    private ArrayList setEdit(PowerfailInfoDispBO pdList) {
        ArrayList cellRowData = new ArrayList();
        try {

            //v2_2-05 追加開始
            //受電形態名を設定する
            cellRowData.add(pdList.getJyudennKeitai());
            //v2_2-05 追加終了

            //ビル読み仮名称
            StringBuffer sbBillKana = new StringBuffer();
            sbBillKana.append(
                    StringUtil.rightPadding(
                        PaddingCharConstants.PADDING_CHAR,
                        PaddingCharConstants.PADDING_CHAR, 2));

            sbBillKana.append(pdList.getBilKana());
            cellRowData.add(sbBillKana.toString());

            //v2_2-05 追加開始
            cellRowData.add(PaddingCharConstants.PADDING_CHAR);
            //v2_2-05 追加終了

            //ビルランクＣＤ+ビル名称
            StringBuffer sbBill = new StringBuffer();
            //CW22-0160SI 削除開始
            ////v2_2-05 追加開始
            //sbBill.append(
            //        StringUtil.rightPadding(
            //            PaddingCharConstants.PADDING_CHAR,
            //            PaddingCharConstants.PADDING_CHAR, 2));
            ////v2_2-05 追加終了
            //CW22-0160SI 削除終了
            sbBill.append(pdList.getBilRankNm());
            sbBill.append(pdList.getBilNm());
            cellRowData.add(sbBill.toString());

            //資産管理会社名称
            //v2_2-05 削除開始
            //StringBuffer sbAsstComName = new StringBuffer();
            //sbAsstComName.append(
            //        StringUtil.rightPadding(
            //            PaddingCharConstants.PADDING_CHAR,
            //            PaddingCharConstants.PADDING_CHAR, 2));
            //sbAsstComName.append(pdList.getAsstManageNmBill());
            //cellRowData.add(sbAsstComName.toString());
            //v2_2-05 削除終了

            //v2_2-05 追加開始
            //受電形態名称CDを設定する
            cellRowData.add(String.valueOf(pdList.getJyudennKeitaiNmCd()));
            //v2_2-05 追加終了
            return cellRowData;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.error(e);
            }
            return cellRowData;
        }
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] フォーカストラヴァーサルポリシーにてタブ移動を制御します。</p>
     * <p>[備 考] タブ移動順を決定します。</p>
     */
    private void setFocusOrder() {
        // フォーカストラヴァーサルポリシー生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(buttonClose);  // 閉じるボタン
        super.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] 結果電文取得情報の表示処理です。</p>
     * <p>[詳 細] eventIdが1のときのみ正常結果の出力が行われます。</p>
     * <p>[備 考] スレッドから呼ばれます。</p>
     */
    private void createDataInSrc() {
        //ビル情報
        PowerfailInfoDispBO billInfoBO = powInfoRslt.getBilInfoBO();
        if (billInfoBO != null) {
            //ビル読み仮名称を設定
            textFieldBilKana = getTextFieldBilKana(billInfoBO.getBilKana());
            //ビル名称を設定
            String bliiRankCd = StringUtil.ltrim(billInfoBO.getBilRankNm());
            StringBuffer sbBill = new StringBuffer(bliiRankCd);
            sbBill.append(billInfoBO.getBilNm());
            textFieldBil = getTextFieldBil(sbBill.toString());
            //資産管理会社名称を設定
            textFieldAsstManageCmpy = getTextFieldAsstManageCmpy(billInfoBO.getAsstManageNmBill());

            // タイトルの再設定
            StringBuffer sbTitle = new StringBuffer();
            sbTitle.append(FUNCTION_NAME)
                   .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
                   .append(billInfoBO.getBilNm());
            this.setTitle(sbTitle.toString());

        }
    }

    /**
     * <p>[概 要] 結果電文取得情報の表示処理です。</p>
     * <p>[詳 細] 正常結果の出力が行われます。</p>
     * <p>[備 考] スレッドから呼ばれます。</p>
     * @param rslt 結果電文
     * @exception Exception 例外
     */
    public void executeInfoDisp(ICsMessage rslt) throws Exception {
        try {
            if (MHH.isDebug()) {
                MHH.debug("executeInfoDisp 結果電文取得情報の確認：start");
            }
            // メッセージデータオブジェクトから値を取り出す。powInfoRslt
            powInfoRslt = (PowerfailInfoDispRsltMsgBO)rslt;
            if (powInfoRslt != null) {
                //ビル情報の取得
                createDataInSrc();
                if (MHH.isDebug()) {
                    MHH.debug("executeInfoDisp 結果電文取得情報の確認：powerInfoRslt NOT NULL.です");
                }
            }
            pdRslt = rslt;
            // 停電情報テーブルです。
            //v2_2-05 削除開始
            //BaseTable newtableSrcListPowfail = getTablePowerfailInfo();
            //tablePowerfailInfo = newtableSrcListPowfail;
            //v2_2-05 削除終了

            // 共有ビル情報テーブルです。
            BaseTable newtableSrcListCommon = getTableComBilInfo();
            tableComBilInfo = newtableSrcListCommon;
            //テーブル描画
            //v2_2-05 削除行
            //tablePowerfailInfo.repaint();
            tableComBilInfo.repaint();
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug(e);
            }
            throw e;
        }
    }
}

/*
* $Log: PowerfailInfoDispCL.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:12  cvs
*
*
*/
