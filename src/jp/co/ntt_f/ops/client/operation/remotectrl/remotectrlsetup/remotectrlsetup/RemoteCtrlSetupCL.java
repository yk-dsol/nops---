package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

//IV-V1-2-1 追加開始
import java.awt.Color;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
//IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ButtonGroup;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
//IV-V1-2-1 追加終了
import javax.swing.WindowConstants;
//IV-V1-2-1 追加開始
import javax.swing.border.LineBorder;
import javax.swing.table.TableColumn;
//IV-V1-2-1 追加終了
//IV-V1-2-1 削除行
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 削除行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroupFinder;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroupFinder;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
import jp.co.ntt_f.ops.client.operation.common.util.misc.InputHistoryFileManager;
import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlCL;
import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BillInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.ListInfoBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 遠隔制御設定画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/07/27 CWK2-0051MA 対応</p>
 * <p>[履 歴] 2007/01/11 v2_2-49 変更</p>
 * <p>[履 歴] 2026/03/10 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/07/27 伊藤正顕 CWK2-0051MA 故障修正
 * @author 2007/01/11 服部 俊平 v2_2-49 変更
 * @author 2026/03/10 竹村 昇丸 IV-V1-2-1 変更
 */
public final class RemoteCtrlSetupCL extends AbstractOperationFrame implements
    IBilSrchCallBack {

    /**
     * 画面ＩＤです。
     */
    static final String FUNCTION_ID = "D010200";

    /**
     * 実行機能名です。
     */
    static final String FUNCTION_NAME = "遠隔制御設定";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RemoteCtrlSetupCL.class);

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル情報です。
     */
    private BillInfoBO billInfo;

    /**
     * バーコード検索ボタンです。
     */
    private BaseButton buttonBarcodeNumberSearch = null;

    /**
     * ビル検索ボタンです。
     */
    private BaseButton buttonBuildingSearch = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 実行ボタンです。
     */
    private BaseButton buttonExecution = null;

    /**
     * 入力履歴ボタンです。
     */
    private BaseButton buttonInputHistory = null;

    /**
     * 資産管理会社コンボボックスです。
     */
    private BaseComboBox comboBoxAssetManagementCompany = null;

    /**
     * 設備群コンボボックスです。
     */
    private BaseComboBox comboBoxEquipmentGroup = null;

    /**
     * コンボボックスのアクションを行うかどうかのフラグです。
     */
    private boolean comboBoxFlag;

    /**
     * フロアコンボボックスです。
     */
    private BaseComboBox comboBoxFloor = null;

    /**
     * 遠隔制御設定画面画面引渡パラメータです。
     */
    private IRemoteCtrlSetupReceParamCP cp;
    // IV-V1-2-1 削除開始
    ///**
    // * 遠隔制御設定のフレームです。
    // */
    //private RemoteCtrlSetupCL frameCL = this;
    // IV-V1-2-1 削除終了
    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel labelArea = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel labelAssetManagementCompany = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel labelBuilding = null;

    /**
     * 設備群ラベルです。
     */
    private BaseLabel labelEquipmentGroup = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel labelFloor = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel labelPrefectureRegion = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel labelServiceCenter = null;

    /**
     * 次画面遷移パラメータです。
     */
    private RemoteCtrlSetupDelivParamCP nextFrameCP;

    /**
     * ビル選択パネルです。
     */
    private BasePanel panelBuildingSelection = null;

    /**
     * 設備選択パネルです。
     */
    private BasePanel panelEquipmentSelection = null;

    /**
     * バーコード番号検索ラジオボタンです。
     */
    private BaseRadioButton radioButtonBarcodeNumberSearch = null;

    /**
     * ビル検索ラジオボタンです。
     */
    private BaseRadioButton radioButtonBuildingSearch = null;

    /**
     * 遠隔制御設定テーブルです。
     */
    private BaseTable table1 = null;

    /**
     * 遠隔制御設定テーブル(バッファリング用)です。
     */
    private BaseTable table2 = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField textFieldArea = null;

    /**
     * バーコード番号検索テキストフィールドです。
     */
    private BaseTextField textFieldBarcodeNumberSearch = null;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField textFieldBuilding = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField textFieldPrefectureRegion = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField textFieldServiceCenter = null;

    /**
     * 遷移先画面フラグです。
     * 遠隔制御対象選択ダイアログでのエラー発生時に使用する。
     */
    private String nextFlameFlg = null;

    /**
     * 子画面のリストです。
     * エレメントには MACSAirconRemoteCtrlCL, GeneralEquipRemoteCtrlCL が
     * 設定されています。
     */
    private ArrayList childFrameList = new ArrayList(10);

    /**
     * 子画面の監視装置ＩＤリストです。
     */
    private ArrayList childFrmSotiId = new ArrayList(10);

    //CWK2-0051MA 追加開始
    /**
     * ビル検索画面です。
     */
    private BilSrchCL bilSrchCL = null;
    //CWK2-0051MA 追加終了

    //IV-V1-2-1 追加開始
    /**
     * 遠隔制御設定テーブル用スクロールペインです。
     */
    private JScrollPane sPane;
    
    /**
     * 遠隔制御設定テーブルヘッダです。
     */
    private BaseTable headerTable = null;

    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteCtrlSetupCL() {

        super(true);
        initialize();

    }

    /**
     * <p>[概 要] 遷移先画面フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNextFlameFlg 遷移先画面フラグ
     */
    public void setNextFlameFlg(String newNextFlameFlg) {

        nextFlameFlg = newNextFlameFlg;
    }

    /**
     * <p>[概 要] 次画面遷移パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNextFrameCP 画面パラメータ
     */
    public void setNextFrameCP(RemoteCtrlSetupDelivParamCP newNextFrameCP) {

        nextFrameCP = newNextFrameCP;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 実行ボタンの活性・非活性制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enableFlg 活性化フラグ
     */
    public void setButtonExecutionEnable(boolean enableFlg) {
        buttonExecution.setEnabled(enableFlg);
    }

    /**
     * <p>[概 要] ビル検索画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] java.lang.List のエレメントのインスタンスは BilDataCP です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameters ビル検索画面から受け取った遷移パラメータ
     */
    public void bilSrchCallBack(List parameters) {

        if (parameters != null && parameters.size() == 1) {

            BilDataCP paramBilCp = (BilDataCP) parameters.get(0);
            if (MHH.isDebug()) {
                MHH.debug("ビル検索から結果を受け取りました 結果[" + paramBilCp.toString() + "]");
            }

            BillInfoBO billinfo = new BillInfoBO(BillInfoBO.OPTION_DIV_BILL);
            billinfo.setSitenCd(paramBilCp.getSitenCd());
            billinfo.setSitenNm(paramBilCp.getSitenNm());
            billinfo.setOpssbtCd(paramBilCp.getOpssbtCd());
            billinfo.setEigyoCd(paramBilCp.getEigyoCd());
            billinfo.setEigyoNm(paramBilCp.getEigyoNm());
            billinfo.setScCd(paramBilCp.getScCd());
            billinfo.setScNm(paramBilCp.getScNm());
            billinfo.setSisnkaiCd(paramBilCp.getSisnkaiCd());
            billinfo.setSisnkaiNm(paramBilCp.getSisnkaiNm());
            billinfo.setBillId(paramBilCp.getBillId());
            billinfo.setBillNm(paramBilCp.getBillNm());
            billinfo.setBillKnm(paramBilCp.getBillKnm());
            billinfo.setBlrankCd(paramBilCp.getBillRank());

            this.setBillInfo(billinfo);

            // ダイアログ表示ボタンのイベント処理を非同期で行うスレッド
            BilldingSearchEventThread smplThrd = new BilldingSearchEventThread(
                this);
            smplThrd.start();
        } else {
            // 遷移先画面でキャンセルされた場合
            super.setEnabled(true);
            super.show();
        }

        this.show();
    }


    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        if (childFrameList.isEmpty()) {
            // 一般設備遠隔制御画面, ＭＡＣＳ空調遠隔制御画面が全て閉じられている場合
            this.getButtonClose().setEnabled(true);
            super.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            super.dispose();

            // メニューインジケータへ遠隔制御機能グループが全て閉じられたことを通知
            MenuIndicatorCL.getInstance().menuReturn("D0101");

        } else {
            // 一般設備遠隔制御画面, ＭＡＣＳ空調遠隔制御画面が１画面でも表示されている場合
            this.getButtonClose().setEnabled(false);
            super.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);

            // 閉じるボタン押下不可時のメッセージをダイアログで表示
            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_INFORMATION, "CD02010");
            dialog.showDialog();
        }
    }


    /**
     * <p>[概 要] バーコード番号テキストフィールドに入力されている
     *            バーコード番号文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バーコード番号文字列
     */
    public String getBarcodeNumber() {

        return textFieldBarcodeNumberSearch.getText();
    }


    /**
     * <p>[概 要] ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報
     */
    public BillInfoBO getBillInfo() {

        return billInfo;
    }


    /**
     * <p>[概 要] 画面引継ぎパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面引継ぎパラメータ
     */
    public IRemoteCtrlSetupReceParamCP getCp() {

        return cp;
    }


    /**
     * <p>[概 要] 選択状態のフロアコンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコンボボックスアイテム
     */
    public RemoteCtrlSetupComboBoxItem getSelectedFloor() {

        return (RemoteCtrlSetupComboBoxItem) comboBoxFloor.getSelectedItem();
    }


    /**
     * <p>[概 要] 選択状態の資産管理会社コンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社コンボボックスアイテム
     */
    public RemoteCtrlSetupComboBoxItem getSelectedSisnkai() {

        return (RemoteCtrlSetupComboBoxItem) comboBoxAssetManagementCompany.getSelectedItem();
    }


    /**
     * <p>[概 要] 選択状態の設備群コンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群コンボボックスアイテム
     */
    public RemoteCtrlSetupComboBoxItem getSelectedSotign() {

        return (RemoteCtrlSetupComboBoxItem) comboBoxEquipmentGroup.getSelectedItem();
    }


    /**
     * <p>[概 要] 遷移先画面でキャンセルされたことを通知されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param childFrame 遠隔制御設定画面から呼び出された子画面（MACSAirconRemoteCtrlCL or GeneralEquipRemoteCtrlCL ）
     * @param sotiId 監視装置ID
     */
    public void receiveCancel(AbstractFrame childFrame, String sotiId) {

        if (childFrame == null) {
            throw new IllegalStateException("childFrame is null.");
        }
        childFrameList.remove(childFrame);
        childFrmSotiId.remove(childFrmSotiId.indexOf(sotiId));

        // 実行ボタン活性化判定を行う
        this.setEnabledButtonExecution(true);

        if (childFrameList.isEmpty()) {
            this.getButtonClose().setEnabled(true);
            super.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            // 画面(自画面)を最前面へ設定
            this.show();
        } else {
            this.getButtonClose().setEnabled(false);
            super.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        }
    }


    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ダイアログの結果です
     */
    public void receiveDialogAnswer(int answer) {

        // 画面(自画面)を活性化
        this.setEnabled(true);

        if (MHH.isDebug()) {
            MHH.debug("answer" + answer);
        }
        if (nextFrameCP != null) {

            showNext(nextFrameCP);
            nextFrameCP = null;
        }

    }


    /**
     * <p>[概 要] 遠隔制御設定画面引渡パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param remoteCtrlSetupReceParamCP 遠隔制御設定画面引渡パラメータ
     */
    public void receiveParentParameter(
        IRemoteCtrlSetupReceParamCP remoteCtrlSetupReceParamCP) {

        this.cp = remoteCtrlSetupReceParamCP;

        if (MHH.isDebug()) {
            MHH.debug("遠隔制御設定画面引渡パラメータ[" + cp.toString() + "]");
        }
    }


    /**
     * <p>[概 要] 画面の情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void clearFrameData() {

        // エリアテキストフィールドの文字列を削除
        this.getTextFieldArea().setText(null);
        // 県域テキストフィールドの文字列を削除
        this.getTextFieldPrefectureRegion().setText(null);
        // サービスセンタテキストフィールドの文字列を削除
        this.getTextFieldServiceCenter().setText(null);
        // ビルテキストフィールドの文字列を削除
        this.getTextFieldBuilding().setText(null);
        // ビルテキストフィールドのツールチップの文字列を削除
        this.getTextFieldBuilding().setToolTipText(null);
        // コンボボックスのアイテムを削除
        this.clearComboBoxData();
    }


    /**
     * <p>[概 要] テーブル情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clearTableData() {

        // コンボボックスのアイテムを削除
        this.clearComboBoxData();
        // テーブルの選択状態を削除
        this.getVisibleTable().clearSelection();
        // テーブルのデータをすべて削除
        this.getVisibleTable().removeAllData();
        // バッファリングテーブルの選択状態を削除
        this.getHiddenTable().clearSelection();
        // バッファリングテーブルのデータをすべて削除
        this.getHiddenTable().removeAllData();
    }


    /**
     * <p>[概 要] 画面のバーコード番号テキストフィールドへ文字列を設定します。</p>
     * <p>[詳 細] 文字列は半角数値のみの 10 桁制限が掛けられています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param barcodeNumber 文字列
     */
    void setBarcodeNumber(String barcodeNumber) {

        this.getTextFieldBarcodeNumberSearch().setText(barcodeNumber);
        this.getRadioButtonBarcodeNumberSearch().setSelected(true);
    }


    /**
     * <p>[概 要] ビル検索画面受け取りパラメータを画面のビル情報パネルに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfo ビル情報
     */
    void setBillInfo(BillInfoBO newBillInfo) {

        MHH.debug("ビル情報を画面のビル情報パネルに反映します");

        this.billInfo = newBillInfo;

        // ブロック支店名称
        if (billInfo.getSitenNm() == null) {
            // 「エリア」テキストフィールドにブロック支店名称を設定
            this.textFieldArea.setText("？？？？？");
        } else {
            // 「エリア」テキストフィールドにブロック支店名称を設定
            this.textFieldArea.setText(billInfo.getSitenNm());
        }

        // 県域名称
        if (billInfo.getEigyoNm() == null) {
            // 「県域」テキストフィールドに県域名称を設定
            this.textFieldPrefectureRegion.setText("？？？？？");
        } else {
            // 「県域」テキストフィールドに県域名称を設定
            this.textFieldPrefectureRegion.setText(billInfo.getEigyoNm());
        }

        // サービスセンタ名称
        if (billInfo.getScNm() == null) {
            // 「サービスセンタ」テキストフィールドにサービスセンタ名称を設定
            this.textFieldServiceCenter.setText("？？？？？？？？？？");
        } else {
            // 「サービスセンタ」テキストフィールドにサービスセンタ名称を設定
            this.textFieldServiceCenter.setText(billInfo.getScNm());
        }

        // 「ビル」テキストフィールドにビルランク + ビル名称を設定
        StringBuffer sb = new StringBuffer();
        if (billInfo.getBlrankNm() != null) {
            sb.append(billInfo.getBlrankNm());
        }

        if (billInfo.getBillNm() == null) {
            sb.append("？？？？？？？？？？？？");
        } else {
            sb.append(billInfo.getBillNm());
        }

        this.textFieldBuilding.setText(sb.toString());

        // ツールチップテキストを作成
        StringBuffer tooltipText = new StringBuffer();

        tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        tooltipText.append("ビル読み仮名　　：");

        if (billInfo.getBillKnm() == null) {
            tooltipText.append("‐");
        } else {
            tooltipText.append(billInfo.getBillKnm());
        }

        tooltipText.append("<br>ビル資産管理会社：");

        if (billInfo.getSisnkaiNm() == null) {
            tooltipText.append("？？？？？？？？？？？？？？？？？？？？");
        } else {
            tooltipText.append(billInfo.getSisnkaiNm());
        }

        tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        String tooltiptext = tooltipText.toString();

        // ビルテキストフィールドにツールチップを設定
        this.textFieldBuilding.setToolTipText(tooltiptext);

    }


    /**
     * <p>[概 要] 画面のビル検索選択オプションボタンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void setBillSearch() {

        this.getRadioButtonBuildingSearch().setSelected(true);
    }


    /**
     * <p>[概 要] ドロップダウンリスト項目取得応答電文をドロップダウンリストに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotignList 装置群リスト情報
     * @param floorList フロアリスト情報
     * @param sisnkaiList 資産管理会社リスト情報
     */
    void setDropDownList(ListInfoBO[] sotignList, ListInfoBO[] floorList,
        ListInfoBO[] sisnkaiList) {

        if (MHH.isDebug()) {
            MHH.debug("ドロップダウンリスト項目取得応答電文をドロップダウンリストに反映します");
        }

        comboBoxFlag = true;

        // 装置群
        this.comboBoxEquipmentGroup.removeAllItems();
        this.comboBoxEquipmentGroup.addItem(new RemoteCtrlSetupComboBoxItem("",
            NullValueConstants.INT_NULL));

        this.comboBoxEquipmentGroup.setEnabled(true);
        // 件数
        int size = sotignList.length;
        if (MHH.isDebug()) {
            MHH.debug("装置群件数[" + size + "]");
        }
        for (int i = 0; i < size; i++) {

            String sotignNm = sotignList[i].getNm();
            if (sotignNm == null) {
                sotignNm = "？？？？？？？？？？？？";
            }
            RemoteCtrlSetupComboBoxItem comboBoxItem = new RemoteCtrlSetupComboBoxItem(
                sotignNm, sotignList[i].getCd());
            this.comboBoxEquipmentGroup.addItem(comboBoxItem);
        }

        // 設置フロア
        this.comboBoxFloor.removeAllItems();

        this.comboBoxFloor.addItem(new RemoteCtrlSetupComboBoxItem("",
            NullValueConstants.INT_NULL));

        this.comboBoxFloor.setEnabled(true);
        // 件数
        size = floorList.length;
        if (MHH.isDebug()) {
            MHH.debug("設置フロア件数[" + size + "]");
        }
        for (int i = 0; i < size; i++) {
            String floorNm = floorList[i].getNm();
            if (floorNm == null) {
                floorNm = "？？？？？";
            }
            RemoteCtrlSetupComboBoxItem comboBoxItem = new RemoteCtrlSetupComboBoxItem(
                floorNm, floorList[i].getCd());
            this.comboBoxFloor.addItem(comboBoxItem);
        }

        // 設備資産管理会社
        this.comboBoxAssetManagementCompany.removeAllItems();

        this.comboBoxAssetManagementCompany.addItem(new RemoteCtrlSetupComboBoxItem(
            "　", NullValueConstants.INT_NULL));

        this.comboBoxAssetManagementCompany.setEnabled(true);
        // 件数
        size = sisnkaiList.length;
        if (MHH.isDebug()) {
            MHH.debug("設備資産管理会社件数[" + size + "]");
        }
        for (int i = 0; i < size; i++) {
            String sisnkaiNm = sisnkaiList[i].getNm();
            if (sisnkaiNm == null) {
                sisnkaiNm = "？？？？？？？？？？？？？？？？？？？？";
            }
            RemoteCtrlSetupComboBoxItem comboBoxItem = new RemoteCtrlSetupComboBoxItem(
                sisnkaiNm, sisnkaiList[i].getCd());

            this.comboBoxAssetManagementCompany.addItem(comboBoxItem);
        }
        comboBoxFlag = false;
    }


    /**
     * <p>[概 要] 実行ボタンの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性化フラグ
     */
    void setEnabledButtonExecution(boolean enabled) {

        if (enabled) {
            // 選択状態のセル範囲のコレクションを取得
            //IV-V1-2-1 変更開始
            //List selection = getVisibleTable().getSelectedTableRowGroup();
            //MHH.debug(String.valueOf(selection));
            BaseTable table = getVisibleTable();
            int[] selectedRows = table.getSelectedRows();
            BaseTableRow tableRow = (BaseTableRow) table.getSelectedTableRowGroup(selectedRows[0]);

            //if (selection != null && 1 == selection.size() && billInfo != null) {
            if (selectedRows != null && 1 == selectedRows.length && billInfo != null) {
            //IV-V1-2-1 変更終了


                // 選択行が1行ある場合
                // 選択中の監視装置IDを取得
                //IV-V1-2-1 変更行
                //RemoteCtrlSetupTableRow selectedTableRow = (RemoteCtrlSetupTableRow) selection.get(0);
                RemoteCtrlSetupTableRow selectedTableRow = (RemoteCtrlSetupTableRow) tableRow.getTableRowGroup();
                String selectSotiId = selectedTableRow.getNextFrameCP().getSotiId();
                if (!childFrmSotiId.contains(selectSotiId)) {
                    // 選択した監視装置IDの
                    // 一般・MACS遠隔制御画面を開いていない場合に実行ボタンを活性化
                    buttonExecution.setEnabled(enabled);
                } else {
                    // 既に一般・MACS遠隔制御画面を開いている場合は実行ボタンを非活性化
                    buttonExecution.setEnabled(false);
                }
            } else {
                // 選択範囲が無いとき
                // 未選択状態
                buttonExecution.setEnabled(false);
            }
        } else {
            // 非活性
            buttonExecution.setEnabled(false);
        }
    }


    /**
     * <p>[概 要] 設備情報取得応答電文をバッファリングテーブルに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfo ビル情報
     * @param newEquipInfo 設備情報取得応答電文
     */
    void setEquipInfo(BillInfoBO newBillInfo, EquipInfoBO[] newEquipInfo) {

        if (MHH.isDebug()) {
            MHH.debug("設備情報取得応答電文をスプレッドシートに反映します");
        }
        getHiddenTable().removeAllData();

        if (newEquipInfo != null) {
            buttonExecution.setEnabled(false);
            int length = newEquipInfo.length;
            if (MHH.isDebug()) {
                MHH.debug("設備情報取得応答電文件数[" + length + "]");
            }

            ArrayList list = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                RemoteCtrlSetupTableRow tableRow = RemoteCtrlSetupTableRow.createTableRow(
                    this, newBillInfo, newEquipInfo[i]);
                list.add(tableRow);
            }
            getHiddenTable().addTableRowGroups(list);
        }
    }


    /**
     * <p>[概 要] 各コンボボックスを選択状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectedItemSotign 選択されていた設備群コンボボックスアイテムのコード
     * @param selectedItemFloor 選択されていたフロアコンボボックスアイテムのコード
     * @param selectedItemSisnkai 選択されていた資産管理会社コンボボックスアイテムのコード
     */
    void setSelectedItem(int selectedItemSotign, int selectedItemFloor,
        int selectedItemSisnkai) {

        if (selectedItemSotign != NullValueConstants.INT_NULL
            || selectedItemFloor != NullValueConstants.INT_NULL
            || selectedItemSisnkai != NullValueConstants.INT_NULL) {
            comboBoxFlag = true;
            int size = comboBoxEquipmentGroup.getItemCount();
            for (int i = 0; i < size; i++) {
                RemoteCtrlSetupComboBoxItem comboBoxItem =
                    (RemoteCtrlSetupComboBoxItem) comboBoxEquipmentGroup.getItemAt(i);
                if (selectedItemSotign == comboBoxItem.getICode()) {
                    comboBoxEquipmentGroup.setSelectedIndex(i);
                    break;
                }
            }

            size = comboBoxFloor.getItemCount();
            for (int i = 0; i < size; i++) {
                RemoteCtrlSetupComboBoxItem comboBoxItem = (RemoteCtrlSetupComboBoxItem) comboBoxFloor.getItemAt(i);
                if (selectedItemFloor == comboBoxItem.getICode()) {
                    comboBoxFloor.setSelectedIndex(i);
                    break;
                }
            }
            size = comboBoxAssetManagementCompany.getItemCount();
            for (int i = 0; i < size; i++) {
                RemoteCtrlSetupComboBoxItem comboBoxItem =
                    (RemoteCtrlSetupComboBoxItem) comboBoxAssetManagementCompany.getItemAt(i);
                if (selectedItemSisnkai == comboBoxItem.getICode()) {
                    comboBoxAssetManagementCompany.setSelectedIndex(i);
                    break;
                }
            }
            comboBoxFlag = false;
        }
    }


    /**
     * <p>[概 要] 指定したテーブルの、指定した監視装置ＩＤ行を選択状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ＩＤ
     */
    void setSelectedRow(final String sotiId) {

        if (sotiId != null) {
            List rows = getVisibleTable().findTableRowGroup(new IBaseTableRowGroupFinder() {

                public boolean isTargetRowGroup(IBaseTableRowGroup rowGroup) {

                    if (rowGroup != null && rowGroup instanceof RemoteCtrlSetupTableRow) {
                        RemoteCtrlSetupTableRow row = (RemoteCtrlSetupTableRow) rowGroup;
                        return sotiId.equals(row.getNextFrameCP().getSotiId());
                    }
                    return false;
                }
            });

            if (0 < rows.size()) {
                getVisibleTable().setSelection((IBaseTableRowGroup) rows.get(0));

                // 実行ボタンにフォーカスを要求。
                getButtonExecution().requestFocus();
            }

        }
    }

    /**
     * <p>[概 要] 一般設備遠隔制御画面を表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNextFrameCP 一般設備遠隔制御画面引継ぎパラメータ
     */
    void showGeneralEquipRemoteCtrlScrCL(RemoteCtrlSetupDelivParamCP newNextFrameCP) {

        MHH.debug("一般設備遠隔制御画面を表示します");

        GeneralEquipRemoteCtrlCL frame = new GeneralEquipRemoteCtrlCL();

        childFrameList.add(frame);
        childFrmSotiId.add(newNextFrameCP.getSotiId());
        this.getButtonClose().setEnabled(false);
        super.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        frame.receiveParentParameter(this, newNextFrameCP);
        frame.show();
        frame.displayGeneralEquipRemoteCtrl();
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調遠隔制御画面を表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNextFrameCP ＭＡＣＳ空調遠隔制御画面引継ぎパラメータ
     */
    void showMACSAirconRemoteCtrlScrCL(RemoteCtrlSetupDelivParamCP newNextFrameCP) {

        MHH.debug("ＭＡＣＳ空調遠隔制御画面を表示します");
        MACSAirconRemoteCtrlCL frame = new MACSAirconRemoteCtrlCL();

        childFrameList.add(frame);
        childFrmSotiId.add(newNextFrameCP.getSotiId());
        this.getButtonClose().setEnabled(false);
        super.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        frame.receiveParentParameter(this, newNextFrameCP);
        frame.show();
        frame.displayMACSAirconRemoteCtrl();
    }


    /**
     * <p>[概 要] バーコード検索ボタン押下のアクションイベントの処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonBarcodeNumberSearchactionPerformed(ActionEvent event) {

        MHH.debug("バーコード検索ボタン押下のアクションイベント");
        if (radioButtonBarcodeNumberSearch.isSelected()) {
            // バーコード番号検索のラジオボタンが選択されているとき

            // バーコード番号テキストフィールドより入力された文字列を取得
            String barcodeNumber = this.textFieldBarcodeNumberSearch.getText();
            if (barcodeNumber == null || barcodeNumber.equals("")) {

                // 入力されていないのでダイアログ表示
                BaseDialog dialog = BaseDialog.createDialog(this,
                    FUNCTION_NAME, (String) null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING, "CZ00001",
                    new String[] {"バーコード番号"});
                // ダイアログを表示
                dialog.showDialog();

                // バーコード検索テキストフィールドへフォーカスを移す
                textFieldBarcodeNumberSearch.requestFocus();

            } else if (barcodeNumber.length() != 10) {

                // 入力されたバーコード番号が10桁ではないのでダイアログを表示し処理終了
                BaseDialog dialog = BaseDialog.createDialog(this,
                    FUNCTION_NAME, (String) null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING, "CZ00004",
                    new String[] {"バーコード番号", "10"});
                // ダイアログを表示
                dialog.showDialog();
                // バーコード検索テキストフィールドへフォーカスを移す
                textFieldBarcodeNumberSearch.requestFocus();
            } else {

                // バーコード検索
                // そのあと設備検索
                // ダイアログ表示ボタンのイベント処理を非同期で行うスレッド
                BarcodeNumberSearchEventThread smplThrd = new BarcodeNumberSearchEventThread(
                    this);
                smplThrd.start();
            }
        }
    }


    /**
     * <p>[概 要] ビル検索ボタン押下のアクションイベントの処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonBuildingSearchActionPerformed(ActionEvent event) {

        //CWK2-0051MA 追加開始
        // ビル検索画面が表示可能かを判定します。
        if (bilSrchCL != null && bilSrchCL.isDisplayable()) {
            return;
        }
        //CWK2-0051MA 追加終了

        // ビル検索画面へのパラメータインスタンスを生成
        BilSrchCP bilSrchCP = new BilSrchCP();

        // お客様端末以外の場合…４：基本監視エリア
        bilSrchCP.setWeOpcFlg(4);

        // 選択数判別フラグ を設定「０：単一行」
        bilSrchCP.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_SINGLE);

        // 業拡判断フラグを設定「０」
        bilSrchCP.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);

        if (this.billInfo != null) {
            // 現在のビル情報があった場合
            bilSrchCP.setSitenCd(this.billInfo.getSitenCd());
            bilSrchCP.setSitenNm(this.billInfo.getSitenNm());
            bilSrchCP.setEigyoCd(this.billInfo.getEigyoCd());
            bilSrchCP.setEigyoNm(this.billInfo.getEigyoNm());
            //v2_2-49 削除開始
            //bilSrchCP.setSisnkaiCd(this.billInfo.getSisnkaiCd());
            //bilSrchCP.setSisnkaiNm(this.billInfo.getSisnkaiNm());
            //v2_2-49 削除終了
            bilSrchCP.setScCd(this.billInfo.getScCd());
            bilSrchCP.setScNm(this.billInfo.getScNm());
            //v2_2-49 削除開始
            //bilSrchCP.setBillId(this.billInfo.getBillId());
            //bilSrchCP.setBillNm(this.billInfo.getBillNm());
            //v2_2-49 削除終了
        }
        if (MHH.isDebug()) {
            MHH.debug("ビル検索画面へのパラメータ [" + bilSrchCP + "]");
        }
        // ビル検索画面を生成
        //CWK2-0051MA 修正開始
        //BilSrchCL bilSrchCL = new BilSrchCL(this);
        bilSrchCL = new BilSrchCL(this);
        //CWK2-0051MA 修正終了
        // ビル検索画面を表示
        bilSrchCL.setVisible(true);
        // ビル検索画面に遷移パラメータ情報を譲渡
        bilSrchCL.receiveParentParameter(bilSrchCP);
        // ビル検索画面の初期情報表示処理を実行
        bilSrchCL.displayBilSrch();

        // 自画面を非活性化
        this.setEnabled(false);
    }


    /**
     * <p>[概 要] 実行ボタン押下のアクションイベントの処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonExecutionActionPerformed(ActionEvent event) {

        MHH.debug("実行ボタン押下");
        // 選択行を取得
        //IV-V1-2-1 変更開始
        //List l = getVisibleTable().getSelectedTableRowGroup();
        BaseTable table = this.getVisibleTable();
        int[] selectedRows = table.getSelectedRows();
        BaseTableRow tableRow = (BaseTableRow) table.getSelectedTableRowGroup(selectedRows[0]);
        //RemoteCtrlSetupTableRow selectedTableRow = (RemoteCtrlSetupTableRow) l.get(0);
        RemoteCtrlSetupTableRow selectedTableRow = (RemoteCtrlSetupTableRow) tableRow.getTableRowGroup();
        selectedTableRow.addTableRow(tableRow);
        //IV-V1-2-1 変更終了

        RemoteCtrlSetupDelivParamCP newNextFrameCP = selectedTableRow.getNextFrameCP();

        try {
            // ＭＡＣＳ装置判定区分のコードが“ＭＡＣＳⅢ”以外の場合
            if (newNextFrameCP.getMacsEquipKbn() == null
                    || !RemoteCtrlSetupDelivParamCP.MACS_EQUIP_KBN_MACS_3.equals(newNextFrameCP.getMacsEquipKbn())) {

                // 入力履歴ファイルに書き込む
                outFile(newNextFrameCP);
                // 実行ボタン非活性化
                buttonExecution.setEnabled(false);
            }

            // 画面出力
            showNext(newNextFrameCP);
        } catch (ComwareConfigAccessException e) {
            // エラーログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId("CZ00112");
            logHelper.setException(e);
            logHelper.writeLog();

            this.nextFrameCP = newNextFrameCP;
        }
    }

    /**
     * <p>[概 要] 入力履歴ファイル書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNextFrameCP 画面引継ぎパラメータ
     * @throws ComwareConfigAccessException ファイル保存に失敗した場合
     */
    public void outFile(RemoteCtrlSetupDelivParamCP newNextFrameCP)
            throws ComwareConfigAccessException {
        // ファイル出力
        RemoteCtrlSetupHistoryIOHelper.outputFile(this, newNextFrameCP);
        // 入力履歴ボタンを活性化
        buttonInputHistory.setEnabled(true);
    }

    /**
     * <p>[概 要] 履歴ボタン押下のアクションイベントの処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonInputHistoryActionPerformed(ActionEvent event) {

        RemoteCtrlSetupHistoryIOHelper.inputFile(this);
    }

    /**
     * <p>[概 要] コンボボックスの情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    private void clearComboBoxData() {

        comboBoxFlag = true;
        // 装置群
        this.comboBoxEquipmentGroup.removeAllItems();
        // 設備群コンボボックスのアイテムを削除
        this.comboBoxEquipmentGroup.removeAllItems();
        // 設備群コンボボックスを非活性に設定
        this.comboBoxEquipmentGroup.setEnabled(false);

        // フロアコンボボックスのアイテムを削除
        this.comboBoxFloor.removeAllItems();
        // フロアコンボボックスを非活性に設定
        this.comboBoxFloor.setEnabled(false);

        // 資産管理会社コンボボックスのアイテムを削除
        this.comboBoxAssetManagementCompany.removeAllItems();
        // 資産管理会社コンボボックスを非活性に設定
        this.comboBoxAssetManagementCompany.setEnabled(false);
        comboBoxFlag = false;

    }


    /**
     * <p>[概 要] コンボボックスの選択を変更されたときのアイテムイベント処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void comboBoxActionPerformed(ActionEvent event) {

        if (!comboBoxFlag) {
            MHH.debug("コンボボックスの選択変更します");
            getVisibleTable().removeAllData();

            buttonExecution.setEnabled(false);

            RemoteCtrlSetupComboBoxItem item1 =
                (RemoteCtrlSetupComboBoxItem) comboBoxEquipmentGroup.getSelectedItem();
            RemoteCtrlSetupComboBoxItem item2 =
                (RemoteCtrlSetupComboBoxItem) comboBoxFloor.getSelectedItem();

            RemoteCtrlSetupComboBoxItem item3 =
                (RemoteCtrlSetupComboBoxItem) comboBoxAssetManagementCompany.getSelectedItem();

            DropDownListActionEventThread eventThread = new DropDownListActionEventThread(
                this);
            eventThread.setSelectedItemSotign(item1.getICode());
            eventThread.setSelectedItemSisnkai(item3.getICode());
            eventThread.setSelectedItemFloor(item2.getICode());
            eventThread.start();
        }
    }


    /**
     * <p>[概 要] バーコード検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バーコード検索ボタン
     */
    private BaseButton getButtonBarcodeNumberSearch() {

        if (buttonBarcodeNumberSearch == null) {
            buttonBarcodeNumberSearch = new BaseButton();
            buttonBarcodeNumberSearch.setLocation(590, 10);
            buttonBarcodeNumberSearch.setText("検索");

            // 非活性に設定。
            buttonBarcodeNumberSearch.setEnabled(false);

            // バーコード検索ボタンのアクションを設定
            buttonBarcodeNumberSearch.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    // バーコード検索ボタン押下処理を行う。
                    buttonBarcodeNumberSearchactionPerformed(event);

                }
            });
        }
        return buttonBarcodeNumberSearch;
    }


    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索ボタン
     */
    private BaseButton getButtonBuildingSearch() {

        if (buttonBuildingSearch == null) {
            buttonBuildingSearch = new BaseButton();
            buttonBuildingSearch.setLocation(90, 10);
            buttonBuildingSearch.setText("検索");

            // ビル検索ボタンのアクションを設定
            buttonBuildingSearch.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    // ビル検索ボタンアクション実行処理を行う
                    buttonBuildingSearchActionPerformed(event);

                }
            });
        }
        return buttonBuildingSearch;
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
            buttonClose.setLocation(810, 573);
            buttonClose.setText("閉じる");
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }


    /**
     * <p>[概 要] 実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行ボタン
     */
    private BaseButton getButtonExecution() {

        if (buttonExecution == null) {

            buttonExecution = new BaseButton();
            buttonExecution.setLocation(810, 155);

            buttonExecution.setText("実行");

            buttonExecution.setEnabled(false);
            // 実行ボタン押下時のアクションを設定
            buttonExecution.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    // 実行ボタン押下時のアクション処理
                    buttonExecutionActionPerformed(event);
                }
            });
        }
        return buttonExecution;
    }


    /**
     * <p>[概 要] 入力履歴ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入力履歴ボタン
     */
    private BaseButton getButtonInputHistory() {

        if (buttonInputHistory == null) {
            buttonInputHistory = new BaseButton();
            buttonInputHistory.setLocation(210, 10);
            buttonInputHistory.setText("入力履歴");
            buttonInputHistory.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    buttonInputHistoryActionPerformed(event);

                }
            });
        }
        return buttonInputHistory;
    }


    /**
     * <p>[概 要] 資産管理会社コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社コンボボックス
     */
    private BaseComboBox getComboBoxAssetManagementCompany() {

        if (comboBoxAssetManagementCompany == null) {
            comboBoxAssetManagementCompany = new BaseComboBox();
            comboBoxAssetManagementCompany.setSize(288, 25);
            comboBoxAssetManagementCompany.setLocation(579, 15);

            // 非活性に設定
            comboBoxAssetManagementCompany.setEnabled(false);

            // アイテム選択のアクションを設定
            comboBoxAssetManagementCompany.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    comboBoxActionPerformed(event);

                }
            });
        }
        return comboBoxAssetManagementCompany;
    }


    /**
     * <p>[概 要] 設備群コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群コンボボックス
     */
    private BaseComboBox getComboBoxEquipmentGroup() {

        if (comboBoxEquipmentGroup == null) {
            comboBoxEquipmentGroup = new BaseComboBox();
            comboBoxEquipmentGroup.setDropTarget(null);
            comboBoxEquipmentGroup.setLocation(65, 15);
            comboBoxEquipmentGroup.setSize(200, 25);

            // 非活性に設定
            comboBoxEquipmentGroup.setEnabled(false);

            // アイテム選択のアクションを設定
            comboBoxEquipmentGroup.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    comboBoxActionPerformed(event);
                }
            });
        }
        return comboBoxEquipmentGroup;
    }


    /**
     * <p>[概 要] フロアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコンボボックス
     */
    private BaseComboBox getComboBoxFloor() {

        if (comboBoxFloor == null) {
            comboBoxFloor = new BaseComboBox();
            comboBoxFloor.setLocation(330, 15);

            // 非活性に設定
            comboBoxFloor.setEnabled(false);

            // アイテム選択のアクションを設定
            comboBoxFloor.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    comboBoxActionPerformed(event);
                }
            });
        }
        return comboBoxFloor;
    }


    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {

        if (jContentPane == null) {
            jContentPane = new BasePanel();
            jContentPane.setLayout(null);

            jContentPane.add(getRadioButtonBuildingSearch(), null);
            jContentPane.add(getButtonBuildingSearch(), null);
            jContentPane.add(getButtonInputHistory(), null);
            jContentPane.add(getRadioButtonBarcodeNumberSearch(), null);
            jContentPane.add(getTextFieldBarcodeNumberSearch(), null);
            jContentPane.add(getButtonBarcodeNumberSearch(), null);
            jContentPane.add(getPanelBuildingSelection(), null);
            jContentPane.add(getPanelEquipmentSelection(), null);
            jContentPane.add(getButtonExecution(), null);
            //IV-V1-2-1 削除開始
            //jContentPane.add(getTable1(), null);
            //jContentPane.add(getTable2(), null);
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 追加開始
            //テーブル用のスクロールペインを生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPane.setLocation(10, 227);
            sPane.setSize(922,337);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK,0));
            sPane.setVisible(true);

            //ヘッダーテーブル作成
            headerTable = createHeaderTable();
            headerTable.setLocation(10, 190);
            
            //ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(10, 190);
            sPaneHeader.setSize(922, 36);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            jContentPane.add(sPaneHeader,null);

            //テーブルを作成
            getTable1();
            getTable2();
            jContentPane.add(sPane,null);
            //IV-V1-2-1 追加終了
            jContentPane.add(getButtonClose(), null);
            jContentPane.setOpaque(true);

            ButtonGroup bg = new ButtonGroup();
            bg.add(getRadioButtonBuildingSearch());
            bg.add(getRadioButtonBarcodeNumberSearch());

        }
        return jContentPane;
    }


    /**
     * <p>[概 要] ビル選択パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル選択パネル
     */
    private BasePanel getPanelBuildingSelection() {

        if (panelBuildingSelection == null) {

            panelBuildingSelection = new BasePanel();
            panelBuildingSelection.setBounds(10, 35, 790, 50);
            panelBuildingSelection.setBorder(new BaseTitledBorder("ビル選択"));
            panelBuildingSelection.setLayout(null);
            panelBuildingSelection.setOpaque(true);

            labelArea = new BaseLabel();
            labelArea.setLocation(10, 15);

            panelBuildingSelection.add(labelArea, null);
            labelArea.setText("エリア：");

            panelBuildingSelection.add(getTextFieldArea(), null);

            labelPrefectureRegion = new BaseLabel();
            labelPrefectureRegion.setLocation(170, 15);
            panelBuildingSelection.add(labelPrefectureRegion, null);
            labelPrefectureRegion.setText("県域：");

            panelBuildingSelection.add(getTextFieldPrefectureRegion(), null);

            labelServiceCenter = new BaseLabel();
            labelServiceCenter.setLocation(315, 15);
            panelBuildingSelection.add(labelServiceCenter, null);
            labelServiceCenter.setText("サービスセンタ：");

            panelBuildingSelection.add(getTextFieldServiceCenter(), null);

            labelBuilding = new BaseLabel();
            labelBuilding.setLocation(575, 15);
            panelBuildingSelection.add(labelBuilding, null);
            labelBuilding.setText("ビル：");

            labelBuilding.setSize(41, 25);
            labelArea.setSize(55, 25);
            labelPrefectureRegion.setSize(40, 25);
            labelServiceCenter.setSize(105, 25);
            panelBuildingSelection.add(getTextFieldBuilding(), null);

        }
        return panelBuildingSelection;
    }


    /**
     * <p>[概 要] 設備選択パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備選択パネル
     */
    private BasePanel getPanelEquipmentSelection() {

        if (panelEquipmentSelection == null) {

            panelEquipmentSelection = new BasePanel();
            panelEquipmentSelection.setBounds(10, 95, 880, 50);
            panelEquipmentSelection.setLayout(null);
            panelEquipmentSelection.setBorder(new BaseTitledBorder("設備選択"));
            panelEquipmentSelection.setOpaque(true);
            labelEquipmentGroup = new BaseLabel();
            labelEquipmentGroup.setLocation(10, 15);
            labelEquipmentGroup.setText("設備群：");
            panelEquipmentSelection.add(labelEquipmentGroup, null);

            panelEquipmentSelection.add(getComboBoxEquipmentGroup(), null);

            labelFloor = new BaseLabel();
            labelFloor.setLocation(275, 15);
            labelFloor.setText("フロア：");
            panelEquipmentSelection.add(labelFloor, null);

            panelEquipmentSelection.add(getComboBoxFloor(), null);

            labelAssetManagementCompany = new BaseLabel();
            labelAssetManagementCompany.setLocation(488, 14);
            labelAssetManagementCompany.setText("資産管理会社：");
            labelAssetManagementCompany.setSize(92, 25);
            labelEquipmentGroup.setSize(56, 25);
            labelFloor.setSize(56, 25);
            panelEquipmentSelection.add(labelAssetManagementCompany, null);

            panelEquipmentSelection.add(getComboBoxAssetManagementCompany(),
                null);
        }
        return panelEquipmentSelection;
    }


    /**
     * <p>[概 要] バーコード番号検索ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バーコード番号検索ラジオボタン
     */
    private BaseRadioButton getRadioButtonBarcodeNumberSearch() {

        if (radioButtonBarcodeNumberSearch == null) {
            radioButtonBarcodeNumberSearch = new BaseRadioButton();
            radioButtonBarcodeNumberSearch.setLocation(330, 10);
            radioButtonBarcodeNumberSearch.setText("バーコード番号検索");

            // バーコード番号検索ラジオボタンの背景を透明化に設定
            radioButtonBarcodeNumberSearch.setOpaque(false);

            radioButtonBarcodeNumberSearch.setSize(145, 25);
            // バーコード番号検索ラジオボタンのアクションを設定。
            radioButtonBarcodeNumberSearch.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    // バーコード番号検索ラジオボタンの選択状態を取得
                    boolean selected = radioButtonBarcodeNumberSearch.isSelected();

                    buttonBarcodeNumberSearch.setEnabled(selected);
                    textFieldBarcodeNumberSearch.setEnabled(selected);
                    buttonBuildingSearch.setEnabled(!selected);
                    buttonInputHistory.setEnabled(!selected);
                }
            });
        }
        return radioButtonBarcodeNumberSearch;
    }


    /**
     * <p>[概 要] ビル検索ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索ラジオボタン
     */
    private BaseRadioButton getRadioButtonBuildingSearch() {

        if (radioButtonBuildingSearch == null) {
            radioButtonBuildingSearch = new BaseRadioButton();
            radioButtonBuildingSearch.setLocation(10, 10);
            radioButtonBuildingSearch.setText("ビル検索");

            // ビル検索ラジオボタンの背景を透明化に設定
            radioButtonBuildingSearch.setOpaque(false);

            // ビル検索ラジオボタンを選択状態に設定
            radioButtonBuildingSearch.setSelected(true);

            radioButtonBuildingSearch.setSize(80, 25);
            // ビル検索ラジオボタンのアクションを設定
            radioButtonBuildingSearch.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    // ビル検索ラジオボタンの選択状態を取得
                    boolean selected = radioButtonBuildingSearch.isSelected();
                    buttonBuildingSearch.setEnabled(selected);
                    buttonBarcodeNumberSearch.setEnabled(!selected);
                    textFieldBarcodeNumberSearch.setEnabled(!selected);
                    boolean checkFlg = InputHistoryFileManager
                        .checkExistFile(InputHistoryFileManager.REMOTECTRLSETUP_FILE);
                    if (selected && checkFlg) {
                        getButtonInputHistory().setEnabled(true);
                    } else {
                        getButtonInputHistory().setEnabled(false);
                    }
                }
            });
        }
        return radioButtonBuildingSearch;
    }


    /**
     * <p>[概 要] 遠隔制御設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定テーブル
     */
    private BaseTable getTable1() {

        if (table1 == null) {
            table1 = createTable(this);
            table1.setVisible(true);
        }
        return table1;
    }

    /**
     * <p>[概 要] 遠隔制御設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定テーブル
     */
    private BaseTable getTable2() {

        if (table2 == null) {
            table2 = createTable(this);
            table2.setVisible(false);
        }
        return table2;
    }

    /**
     * <p>[概 要] 遠隔制御設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定テーブル
     */
    private BaseTable getVisibleTable() {

        if (table1.isVisible()) {
            return table1;
        } else {
            return table2;
        }
    }

    /**
     * <p>[概 要] 遠隔制御設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定テーブル
     */
    private BaseTable getHiddenTable() {

        if (!table1.isVisible()) {
            return table1;
        } else {
            return table2;
        }
    }

    /**
     * <p>[概 要] テーブルのスイッチ処理します。</p>
     * <p>[詳 細] EventThread内invokeLaterメソッドで呼び出す。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void switchTable() {

        if (MHH.isDebug()) {
            MHH.debug("テーブルスイッチ処理");
        }

        if (table1.isVisible()) {
            table1.setVisible(false);
            table2.setVisible(true);
            //IV-V1-2-1 追加行
            sPane.setViewportView(table2);
        } else {
            table1.setVisible(true);
            table2.setVisible(false);
            //IV-V1-2-1 追加行
            sPane.setViewportView(table1);
        }
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 遠隔制御設定テーブルヘッダを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 自画面オブジェクト
     * @return 遠隔制御設定テーブル
     */
    private static BaseTable createHeaderTable() {

            //BaseTable table = new BaseTable();
            //テーブルの生成
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー列幅
            //int[] columnWidth = {72, 320, 30, 260, 230};
            int[] columnWidth = {72, 350, 0, 250, 230};
            BaseTable table = new BaseTable(model, columnWidth);

            table.setRowHeight(36);
            table.reshape(0, 0, 0, 0);
            //table.setBounds(10, 190, 940, 36);
            table.setBounds(10, 190, 902, 36);
            table.setColumnHeader(RemoteCtrlSetupTableRow.createColumnHeader());
            //IV-V1-2-1 追加開始
            TableColumn column = table.getColumnModel().getColumn(2);
            column.setMinWidth(0);
            column.setMaxWidth(0);
            column.setPreferredWidth(0);
            //IV-V1-2-1 追加終了

            //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            table.setVisible(true);

        return table;
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 遠隔制御設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 自画面オブジェクト
     * @return 遠隔制御設定テーブル
     */
    private static BaseTable createTable(RemoteCtrlSetupCL frame) {

            //IV-V1-2-1 修正開始
            //BaseTable table = new BaseTable();
            //テーブルの生成
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー列幅
            int[] columnWidth = {72, 320, 30, 250, 230};
            BaseTable table = new BaseTable(model, columnWidth);
            //table.setPixelHeight(JCTableEnum.ALL, 21);
            table.setRowHeight(21);
            table.reshape(0, 0, 0, 0);
            //table.setBounds(10, 190, 940, 373);
            table.setBounds(10, 227, 902, 337);
            //IV-V1-2-1 修正終了
            //IV-V1-2-1 削除開始
            //table.setColumnHeader(RemoteCtrlSetupTableRow.createColumnHeader(),
            //    new int[] {72, 320, 30, 260, 230});

            //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            //table.addSpannedRange(new JCCellRange(0, 1, 0, 2));
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 修正開始
            //table.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            table.setOpaque(false);
            table.setBackground(new Color(0, 0, 0, 0));
            //IV-V1-2-1 修正終了
            //IV-V1-2-1 削除行
            //table.addSelectListener(new RemoteCtrlSetupSelectAdapter(frame));
            //IV-V1-2-1 追加開始
            table.addMouseMotionListener(new MouseMotionListener() {
              public void mouseDragged(MouseEvent event) {
                }
              public void mouseMoved(MouseEvent event) {
                    BaseTable table = (BaseTable) event.getComponent();
                    
                 // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                    Point pt = event.getPoint();
                    int cpRow = table.rowAtPoint(pt);
                    int cpColumn = table.columnAtPoint(pt);
                    // テーブル外を選択していた場合は処理を終了
                    if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                        return;
                    }
                }
            });
            // マウスリスナーを登録
            table.addMouseListener(new MouseAdapter() {

                public void mouseClicked(MouseEvent event) {

                    if(event.getButton() == MouseEvent.BUTTON1) {
                      frame.mouseLeftClickActnPerformed(event, frame);
                    }
                }
            });
            //IV-V1-2-1 追加終了
            table.setVisible(false);

        return table;
    }

    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getTextFieldArea() {

        if (textFieldArea == null) {
            textFieldArea = new BaseTextField();
            textFieldArea.setSize(70, 25);
            textFieldArea.setLocation(65, 15);
            textFieldArea.setLimitLen(20, false);
            textFieldArea.setEditable(false);
        }
        return textFieldArea;
    }


    /**
     * <p>[概 要] バーコード番号検索テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バーコード番号検索テキストフィールド
     */
    private BaseTextField getTextFieldBarcodeNumberSearch() {

        if (textFieldBarcodeNumberSearch == null) {
            textFieldBarcodeNumberSearch = new BaseTextField();
            textFieldBarcodeNumberSearch.setLocation(474, 10);
            textFieldBarcodeNumberSearch.setAlphaNumericLimitLen(10);
            textFieldBarcodeNumberSearch.setEnabled(false);
            textFieldBarcodeNumberSearch.setSize(100, 25);
        }
        return textFieldBarcodeNumberSearch;
    }


    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getTextFieldBuilding() {

        if (textFieldBuilding == null) {
            textFieldBuilding = new BaseTextField();
            textFieldBuilding.setSize(165, 25);
            textFieldBuilding.setLocation(610, 15);
            textFieldBuilding.setLimitLen(100, false);
            textFieldBuilding.setEditable(false);
        }
        return textFieldBuilding;
    }


    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getTextFieldPrefectureRegion() {

        if (textFieldPrefectureRegion == null) {
            textFieldPrefectureRegion = new BaseTextField();
            textFieldPrefectureRegion.setSize(70, 25);
            textFieldPrefectureRegion.setLocation(210, 15);
            textFieldPrefectureRegion.setLimitLen(20, false);
            textFieldPrefectureRegion.setEditable(false);
        }
        return textFieldPrefectureRegion;
    }


    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getTextFieldServiceCenter() {

        if (textFieldServiceCenter == null) {
            textFieldServiceCenter = new BaseTextField();
            textFieldServiceCenter.setLocation(420, 15);
            textFieldServiceCenter.setSize(130, 25);
            textFieldServiceCenter.setLimitLen(40, false);
            textFieldServiceCenter.setEditable(false);
        }
        return textFieldServiceCenter;
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 画面に配置する各コンポネントの作成、配置構成、フォーカス順序の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 画面のサイズを設定
        //IV-V1-2-1 修正行
        //super.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 956, 640));
        super.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 956 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 640 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        super.setFunctionId(FUNCTION_ID);

        super.setContentPane(getJContentPane());

        super.setTitle(FUNCTION_NAME);

        BaseFocusTraversalPolicy policy = new BaseFocusTraversalPolicy();

        policy.addOrderComponent(getButtonBuildingSearch());
        policy.addOrderComponent(getButtonInputHistory());
        policy.addOrderComponent(getRadioButtonBarcodeNumberSearch());
        policy.addOrderComponent(getTextFieldBarcodeNumberSearch());
        policy.addOrderComponent(getButtonBarcodeNumberSearch());
        policy.addOrderComponent(getComboBoxEquipmentGroup());
        policy.addOrderComponent(getComboBoxFloor());
        policy.addOrderComponent(getComboBoxAssetManagementCompany());
        policy.addOrderComponent(getButtonExecution());
        policy.addOrderComponent(getButtonClose());
        policy.addOrderComponent(getRadioButtonBuildingSearch());

        super.setFocusTraversalPolicy(policy);
        boolean checkFlg = InputHistoryFileManager
            .checkExistFile(InputHistoryFileManager.REMOTECTRLSETUP_FILE);
        getButtonInputHistory().setEnabled(checkFlg);
    }


    /**
     * <p>[概 要] 画面を表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNextFrameCP 画面引継ぎパラメータ
     */
    void showNext(RemoteCtrlSetupDelivParamCP newNextFrameCP) {

        String macsEquipKbn = newNextFrameCP.getMacsEquipKbn();

        if ((nextFlameFlg != null && nextFlameFlg.equals("3"))
            || (nextFlameFlg == null && macsEquipKbn != null
                && RemoteCtrlSetupDelivParamCP.MACS_EQUIP_KBN_MACS_3.equals(macsEquipKbn))) {
            // ＭＡＣＳ装置判定区分のコードが“ＭＡＣＳⅢ”の場合

            // 遷移先画面フラグのクリア
            nextFlameFlg = null;
            // 遠隔制御対象選択ダイアログを表示
            showRemoteCtrlTargetSelCL(this, newNextFrameCP);
        } else if ((nextFlameFlg != null && nextFlameFlg.equals("4"))
            || (nextFlameFlg == null && macsEquipKbn != null
                && RemoteCtrlSetupDelivParamCP.MACS_EQUIP_KBN_MACS_4.equals(macsEquipKbn))) {
            // ＭＡＣＳ装置判定区分のコードが“ＭＡＣＳⅣ”の場合

            // 遷移先画面フラグのクリア
            nextFlameFlg = null;
            // ＭＡＣＳ空調遠隔制御を起動
            showMACSAirconRemoteCtrlScrCL(newNextFrameCP);
        } else {
            // 上記以外の場合

            // 遷移先画面フラグのクリア
            nextFlameFlg = null;
            // 一般設備遠隔制御を起動
            showGeneralEquipRemoteCtrlScrCL(newNextFrameCP);

        }
    }

    /**
     * <p>[概 要] 遠隔制御対象選択ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param remoteCtrlSetupCL 遠隔制御設定画面
     * @param newNextFrameCP 次画面引継ぎパラメータ
     */
    private static void showRemoteCtrlTargetSelCL(RemoteCtrlSetupCL remoteCtrlSetupCL,
        RemoteCtrlSetupDelivParamCP newNextFrameCP) {

        MHH.debug("遠隔制御対象選択ダイアログ");
        RemoteCtrlTargetSelCL dialog = new RemoteCtrlTargetSelCL(remoteCtrlSetupCL,
            "CD02007", null, newNextFrameCP);

        dialog.showDialog();
    }


    /**
     * <p>[概 要] 次画面引継パラメータを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frameCL 画面
     * @param billinfo ビル情報
     * @param equipInfo 設備情報
     * @return 次画面引継パラメータ
     */
    static RemoteCtrlSetupDelivParamCP createRemoteCtrlSetupDelivParamCP(
        RemoteCtrlSetupCL frameCL, BillInfoBO billinfo, EquipInfoBO equipInfo) {

        RemoteCtrlSetupDelivParamCP nextFrameCP = new RemoteCtrlSetupDelivParamCP(
            frameCL.getCp());

        // エリアＣＤ（ブロック支店ＣＤ）
        nextFrameCP.setSitenCd(billinfo.getSitenCd());
        // エリア名称（ブロック支店名称）
        nextFrameCP.setSitenNm(billinfo.getSitenNm());
        // 東西ＯＰＣ識別ＩＤ
        nextFrameCP.setOpssbtCd(billinfo.getOpssbtCd());
        // 県域名称（県域支店名称）
        nextFrameCP.setEigyoNm(billinfo.getEigyoNm());
        // 県域ＣＤ（県域支店ＣＤ）
        nextFrameCP.setEigyoCd(billinfo.getEigyoCd());
        // サービスセンタ名称
        nextFrameCP.setScNm(billinfo.getScNm());
        // サービスセンタＣＤ
        nextFrameCP.setScCd(billinfo.getScCd());
        // ビル名称
        nextFrameCP.setBillNm(billinfo.getBillNm());
        // ビルＩＤ
        nextFrameCP.setBillId(billinfo.getBillId());
        // ビル読み仮名称
        nextFrameCP.setBillKnm(billinfo.getBillKnm());
        // ビルランクＣＤ
        nextFrameCP.setBlrankCd(billinfo.getBlrankCd());
        // ビルランク名称
        nextFrameCP.setBlrankNm(billinfo.getBlrankNm());
        // 資産管理会社名称（ビル）
        nextFrameCP.setSisnkaiNm1(billinfo.getSisnkaiNm());
        // 資産管理会社ＣＤ（ビル）
        nextFrameCP.setSisnkaiCd1(billinfo.getSisnkaiCd());

        // 監視装置ＩＤ
        nextFrameCP.setSotiId(equipInfo.getSotiId());
        // 機器品名ＣＤ
        nextFrameCP.setKikiCd(equipInfo.getKikiCd());
        // 号器
        nextFrameCP.setGoki(equipInfo.getGoki());
        // 装置区分
        nextFrameCP.setSotikbnCd(equipInfo.getSotikbnCd());

        // 設備群ＣＤ（装置群ＣＤ）
        nextFrameCP.setSotignCd(equipInfo.getSotignCd());
        // 設備群名称（装置群名称）
        nextFrameCP.setSotignNm(equipInfo.getSotignNm());

        // 設置フロアＣＤ
        nextFrameCP.setFloorCd(equipInfo.getFloorCd());
        // 設置フロア名称
        nextFrameCP.setFloorNm(equipInfo.getFloorNm());

        // 資産管理会社ＣＤ（設備）
        nextFrameCP.setSisnkaiCd2(equipInfo.getSisnkaiCd());
        // 資産管理会社名称（設備）
        nextFrameCP.setSisnkaiNm2(equipInfo.getSisnkaiNm());

        // 監視装置名称（共有）
        nextFrameCP.setSotNm1(equipInfo.getSotNm1());

        // 監視装置名称（個別）

        nextFrameCP.setSotNm2(equipInfo.getSotNm2());

        // 装置区分ＣＤ
        nextFrameCP.setSotikbnCd(equipInfo.getSotikbnCd());

        nextFrameCP.setBarcodeNum(frameCL.getBarcodeNumber());
        // ＭＡＣＳ装置判定区分のコード
        nextFrameCP.setMacsEquipKbn(equipInfo.getMacsEquipKbn());
        return nextFrameCP;
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 左クリックのマウスイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e マウスイベント
     */
    private void mouseLeftClickActnPerformed(MouseEvent e, RemoteCtrlSetupCL remoteCtrlSetupCL) {
        if (e.getComponent() instanceof BaseTable) {
          BaseTable table = (BaseTable) e.getComponent();
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
            Point pt = e.getPoint();
            int cpRow = table.rowAtPoint(pt);
            int cpColumn = table.columnAtPoint(pt);
            // テーブル外を選択していた場合は処理を終了
            if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                return;
            }
            if(cpRow < table.getRowCount() && cpRow >= 0 &&
                   cpColumn < table.getColumnCount() && cpColumn >= 0) {
                // IV-V1-2-1 削除開始
                //Object value = table.getValueAt(cpRow, cpColumn);
                // IV-V1-2-1 削除終了
                //テーブルからデータソースを取得
                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();
                //マウスでクリックされたテーブル行のインスタンスを取得
                IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
                //行が所属する行グループを取得
                //IBaseTableRowGroup group = tableRow.getTableRowGroup();
                RemoteCtrlSetupTableRow group = (RemoteCtrlSetupTableRow) tableRow.getTableRowGroup();
                String sotiId = group.getNextFrameCP().getSotiId();
                table.setSelection(group);
                remoteCtrlSetupCL.setSelectedRow(sotiId);
                table.setRowSelectionInterval(cpRow, cpRow);
                remoteCtrlSetupCL.setEnabledButtonExecution(true);
                table.repaint();

                
            }
        }
    }
    //IV-V1-2-1 追加終了
}

/*
 * $Log: RemoteCtrlSetupCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */