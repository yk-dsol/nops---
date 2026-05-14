package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupothercoassteng;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//CWK2-0286SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0286SI4 追加終了
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupothercoasstinfo.SetupOtherCoAsstInfoCL;

import java.util.List;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoassteng.SetupOtherCoAsstEngBO;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 他社資産エンジン解除設定機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/23 CWK2-0038SP 対応。
 *            2006/04/27 CWK2-0033FC 対応。
 *            2006/05/18 CWK2-0286SI4 対応。
 *            2012/10/09 CWII-1679 SIバグ修正
 *            2026/03/23 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $  </p>
 * @author 平田 幸士
 * @author 2006/03/23 瀧宮 善正 CWK2-0038SP バグ修正
 * @author 2006/04/27 上間 祐芳 CWK2-0033FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/18 瀧宮 善正 CWK2-0286SI4 ダブルバッファ対応
 * @author 2012/10/09 林 範そく CWII-1679 SIバグ修正
 * @author 2026/03/23 彭 淮靖 IV-V1-2-1 削除
 */
public final class SetupOtherCoAsstEngCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupOtherCoAsstEngCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B021800";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "他社資産エンジン解除設定";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0018";

    /**
     * エンジン検索テーブルカラムヘッダです。
     */
    private static final String[] TABLE_COLUMN_HEDAER
    = {"選択", "エリア", "県域", "サービスセンタ", "ビル", "共有", "フロア", "設備・号器", "", "資産管理会社", "", "", "", "", "", "", ""};

    /**
     * エンジン検索テーブルカラムヘッダグループの列数です。
     */
    public static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER.length;

    /**
     * 選択チェックボックス情報の添字定数です。
     */
    private static final int SELECT_CHECK_ID_POSITION = 0;

    /**
     * 監視解除状態フラグ(通常状態)です。
     */
    private static final int MONITOR_CANCL_STS_OFF = 0;

    /**
     * テーブル種別(エンジン検索)の定数です。
     */
    private static final int ENG_SRCH_TABLE = 1;

    /**
     * テーブル種別(監視解除エンジン)の定数です。
     */
    private static final int MONITOR_REL_ENG_TABLE = 2;

    /**
     * 検索テーブルのチェックボックスのオンの状態をカウントする変数です。
     */
    private int searchChkCnt = 0;

    /**
     * 監視解除エンジンテーブルのチェックボックスのオンの状態をカウントする変数です。
     */
    private int relChkCnt = 0;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupOtherCoAsstEngCL.class);

    /**
     * 列データ格納配列です。
     */
    private List col = null;

    /**
     * 画面間パラメータ取得です。
     */
    private TermManageCP param = null;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupOtherCoAsstEngBO reqMessage = null;

    /**
     * 端末名ラベルです。
     */
    private BaseLabel termNameLabel = null;

    /**
     * 端末名テキストフィールドです。
     */
    private BaseTextField termNameTextField = null;

    /**
     * ダイアログのOK押下時の処理種別です。
     */
    private String dialogProcessKind = null;

    /**
     * メインパネル
     * 設定ボタンです。
     */
    private BaseButton entryButton = null;

    /**
     * メインパネル
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * エンジン検索パネルです。
     */
    private BasePanel engSrchPanel = null;

    /**
     * エンジン検索パネル
     * エンジン検索タイトルボーダーです。
     */
    private BaseTitledBorder engSrchTitleBorder = null;

    /**
     * エンジン検索パネル
     * エンジン検索テーブルです。
     */
    private BaseTable engSrchTable = null;

    /**
     * エンジン検索パネル
     * バッファテーブルです。
     */
    private BaseTable engSrchBufferTable = null;

    /**
     * エンジン検索パネル
     * エリアラベルです。
     */
    private BaseLabel areaLabel = null;

    /**
     * エンジン検索パネル
     * 県域ラベルです。
     */
    private BaseLabel prefectureLabel = null;

    /**
     * エンジン検索パネル
     * サービスセンターラベルです。
     */
    private BaseLabel scLabel = null;

    /**
     * エンジン検索パネル
     * ビルラベルです。
     */
    private BaseLabel bilLabel = null;

    /**
     * エンジン検索パネル
     * エリアコンボボックスです。
     */
    private BaseComboBox areaComboBox = null;

    /**
     * エンジン検索パネル
     * 県域コンボボックスです。
     */
    private BaseComboBox prefectureComboBox = null;

    /**
     * エンジン検索パネル
     * サービスセンターコンボボックスです。
     */
    private BaseComboBox scComboBox = null;

    /**
     * エンジン検索パネル
     * ビルコンボボックスです。
     */
    private BaseComboBox bilComboBox = null;

    /**
     * エンジン検索パネル
     * 検索ボタンです。
     */
    private BaseButton srchButton = null;

    /**
     * エンジン検索パネル
     * 全選択ボタンです。
     */
    private BaseButton allSelectButton = null;

    /**
     * エンジン検索パネル
     * 全解除ボタンです。
     */
    private BaseButton allReleaseButton = null;

    /**
     * エンジン検索パネル
     * 設備追加ボタンです。
     */
    private BaseButton addButton = null;

    /**
     * 監視解除エンジンパネルです。
     */
    private BasePanel monitorRelEngPanel = null;

    /**
     * 監視解除エンジンパネル
     * 監視解除エンジンタイトルボーダーです。
     */
    private BaseTitledBorder monitorRelEngTitleBorder = null;

    /**
     * 監視解除エンジンパネル
     * 監視解除エンジンテーブルです。
     */
    private BaseTable monitorRelEngTable = null;

    /**
     * 監視解除エンジンパネル
     * 監視解除エンジンバッファテーブルです。
     */
    private BaseTable monitorRelEngBufferTable = null;

    /**
     * 監視解除エンジンパネル
     * 削除ボタンです。
     */
    private BaseButton delButton = null;

    /**
     * 自画面の親フレームです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    //CWK2-0033FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0033FC 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupOtherCoAsstEngCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期化処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
        // //機能IDを設定する
        // this.setFunctionId(FUNCTION_ID);
        // this.setTitle("他社資産エンジン解除設定");
        // this.setContentPane(getMainPanel());
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 897, 537));
        // // フォーカスを設定する。
        // this.setFocusTraversalPolicy(addFocus());
        // this.setVisible(true);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フォーカスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // IV-V1-2-1 削除開始
        // // フォーカストラヴァーサルポリシーを生成
        // BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        //
        // // 「エリアコンボ」をフォーカスオーダー次に設定
        // order.addOrderComponent(areaComboBox);
        // // 「県域コンボ」をフォーカスオーダー次に設定
        // order.addOrderComponent(prefectureComboBox);
        // // 「サービスセンタコンボ」をフォーカスオーダー次に設定
        // order.addOrderComponent(scComboBox);
        // // 「ビルコンボ」をフォーカスオーダー次に設定
        // order.addOrderComponent(bilComboBox);
        // // 「検索ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(srchButton);
        // // 「全選択ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(allSelectButton);
        // // 「全解除ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(allReleaseButton);
        // // 「設備追加ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(addButton);
        // // 「削除ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(delButton);
        // // 「設定ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(entryButton);
        // // 「閉じるボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(closeButton);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return order;
        return null;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   メインパネル
     */
    private BasePanel getMainPanel() {
        // IV-V1-2-1 削除開始
        // if (mainPanel == null) {
        //     mainPanel = new BasePanel();
        //     mainPanel.setLayout(null);
        //     mainPanel.add(getTermNameLabel(), null);
        //     mainPanel.add(getTermNameTextField(), null);
        //     mainPanel.add(getEngSrchPanel(), null);          //エンジン検索パネルを設定します
        //     mainPanel.add(getMonitorRelEngPanel(), null);    //監視解除エンジンパネルを設定します
        //     mainPanel.add(getEntryButton(), null);           //設定ボタンを設定します
        //     mainPanel.add(getCloseButton(), null);           //閉じるボタンを設定します
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return mainPanel;
        return null;
    }

    /**
     * <p>[概 要] 監視解除エンジンパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視解除エンジンパネル
     */
    private BasePanel getMonitorRelEngPanel() {
        // IV-V1-2-1 削除開始
        // if (monitorRelEngPanel == null) {
        //     monitorRelEngPanel = new BasePanel();
        //     monitorRelEngPanel.setLayout(null);
        //     monitorRelEngPanel.setBorder(getMonitorRelEngTitleBorder());
        //     monitorRelEngPanel.setLocation(8, 270);
        //     monitorRelEngPanel.setSize(878, 202);
        //     //監視解除エンジンテーブルの設定
        //     monitorRelEngPanel.add(getMonitorRelEngBufferTable(), null);
        //     monitorRelEngPanel.add(getMonitorRelEngTermTable(), null);
        //     //ボタンの設定
        //     monitorRelEngPanel.add(getDelButton(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return monitorRelEngPanel;
        return null;
    }

    /**
     * <p>[概 要] エンジン検索パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エンジン検索パネル
     */
    private BasePanel getEngSrchPanel() {
        // IV-V1-2-1 削除開始
        // if (engSrchPanel == null) {
        //     engSrchPanel = new BasePanel();
        //     engSrchPanel.setLayout(null);
        //     engSrchPanel.setBorder(getEngSrchTitleBorder());
        //     engSrchPanel.setLocation(8, 35);
        //     engSrchPanel.setSize(878, 232);
        //     //エンジン検索テーブル設定
        //     engSrchPanel.add(getEngSrchBufferTable(), null);
        //     engSrchPanel.add(getEngSrchTermTable(), null);
        //     //ラベル設定
        //     engSrchPanel.add(getAreaLabel(), null);
        //     engSrchPanel.add(getPrefectureLabel(), null);
        //     engSrchPanel.add(getScLabel(), null);
        //     engSrchPanel.add(getBilLabel(), null);
        //     //コンボボックス設定
        //     engSrchPanel.add(getAreaComboBox(), null);
        //     engSrchPanel.add(getPrefectureComboBox(), null);
        //     engSrchPanel.add(getScComboBox(), null);
        //     engSrchPanel.add(getBilComboBox(), null);
        //     //ボタン設定
        //     engSrchPanel.add(getSrchButton(), null);
        //     engSrchPanel.add(getAllSelectButton(), null);
        //     engSrchPanel.add(getAllReleaseButton(), null);
        //     engSrchPanel.add(getAddButton(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return engSrchPanel;
        return null;
    }

    /**
     * <p>[概 要] エンジン検索タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エンジン検索タイトルボーダー
     */
    private BaseTitledBorder getMonitorRelEngTitleBorder() {
        // IV-V1-2-1 削除開始
        // if (monitorRelEngTitleBorder == null) {
        //     monitorRelEngTitleBorder = new BaseTitledBorder("監視解除エンジン");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return monitorRelEngTitleBorder;
        return null;
    }

    /**
     * <p>[概 要] エンジン検索タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エンジン検索タイトルボーダー
     */
    private BaseTitledBorder getEngSrchTitleBorder() {
        // IV-V1-2-1 削除開始
        // if (engSrchTitleBorder == null) {
        //     engSrchTitleBorder = new BaseTitledBorder("エンジン検索");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return engSrchTitleBorder;
        return null;
    }

    /**
     * <p>[概 要] 端末名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末名ラベル
     */
    private BaseLabel getTermNameLabel() {
        // IV-V1-2-1 削除開始
        // if (termNameLabel == null) {
        //     termNameLabel = new BaseLabel("端末名：");
        //     termNameLabel.setLocation(10, 5);
        //     termNameLabel.setSize(54, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return termNameLabel;
        return null;
    }

    /**
     * <p>[概 要] 端末名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末名テキストフィールド
     */
    private BaseTextField getTermNameTextField() {
        // IV-V1-2-1 削除開始
        // if (termNameTextField == null) {
        //     termNameTextField = new BaseTextField();
        //     termNameTextField.setLocation(66, 5);
        //     termNameTextField.setEditable(false);
        //     termNameTextField.setLimitLen(30, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return termNameTextField;
        return null;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリアラベル
     */
    private BaseLabel getAreaLabel() {
        // IV-V1-2-1 削除開始
        // if (areaLabel == null) {
        //     areaLabel = new BaseLabel("エリア:");
        //     areaLabel.setLocation(14, 20);
        //     areaLabel.setSize(95, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return areaLabel;
        return null;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域ラベル
     */
    private BaseLabel getPrefectureLabel() {
        // IV-V1-2-1 削除開始
        // if (prefectureLabel == null) {
        //     prefectureLabel = new BaseLabel("県域:");
        //     prefectureLabel.setLocation(158, 20);
        //     prefectureLabel.setSize(150, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return prefectureLabel;
        return null;
    }

    /**
     * <p>[概 要] サービスセンターラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   サービスセンターラベル
     */
    private BaseLabel getScLabel() {
        // IV-V1-2-1 削除開始
        // if (scLabel == null) {
        //     scLabel = new BaseLabel("サービスセンタ:");
        //     scLabel.setLocation(290, 20);
        //     scLabel.setSize(95, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return scLabel;
        return null;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルラベル
     */
    private BaseLabel getBilLabel() {
        // IV-V1-2-1 削除開始
        // if (bilLabel == null) {
        //     bilLabel = new BaseLabel("ビル:");
        //     bilLabel.setLocation(540, 20);
        //     bilLabel.setSize(95, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bilLabel;
        return null;
    }

    /**
     * <p>[概 要] エリアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリアコンボボックス
     */
    private BaseComboBox getAreaComboBox() {
        // IV-V1-2-1 削除開始
        // if (areaComboBox == null) {
        //     areaComboBox = new BaseComboBox();
        //     areaComboBox.setLocation(58, 20);
        //     areaComboBox.setSize(90, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return areaComboBox;
        return null;
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域コンボボックス
     */
    private BaseComboBox getPrefectureComboBox() {
        // IV-V1-2-1 削除開始
        // if (prefectureComboBox == null) {
        //     prefectureComboBox = new BaseComboBox();
        //     prefectureComboBox.setLocation(190, 20);
        //     prefectureComboBox.setSize(90, 25);
        //     //1行目に表示する空行を設定
        //     BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        //     prefectureComboBox.addBaseComboBoxItem(comboItem1);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return prefectureComboBox;
        return null;
    }

    /**
     * <p>[概 要] サービスセンターコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   サービスセンターコンボボックス
     */
    private BaseComboBox getScComboBox() {
        // IV-V1-2-1 削除開始
        // if (scComboBox == null) {
        //     scComboBox = new BaseComboBox();
        //     scComboBox.setLocation(382, 20);
        //     scComboBox.setSize(150, 25);
        //     //1行目に表示する空行を設定
        //     BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        //     scComboBox.addBaseComboBoxItem(comboItem1);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return scComboBox;
        return null;
    }

    /**
     * <p>[概 要] ビルコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルコンボボックス
     */
    private BaseComboBox getBilComboBox() {
        // IV-V1-2-1 削除開始
        // if (bilComboBox == null) {
        //     bilComboBox = new BaseComboBox();
        //     bilComboBox.setLocation(572, 20);
        //     // CWII-1679 SI 修正行
        //     //bilComboBox.setSize(172, 25);
        //     bilComboBox.setSize(180, 25);
        //     //1行目に表示する空行を設定
        //     BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        //     bilComboBox.addBaseComboBoxItem(comboItem1);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bilComboBox;
        return null;
    }

    /**
     * <p>[概 要] 検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   検索ボタン
     */
    private BaseButton getSrchButton() {
        // IV-V1-2-1 削除開始
        // if (srchButton == null) {
        //     srchButton = new BaseButton("検索");
        //     srchButton.setLocation(754, 20);
        //     //検索ボタンを非活性にする。
        //     srchButton.setEnabled(false);
        //     srchButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //
        //             //エンジン検索処理
        //             getEngSrch();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return srchButton;
        return null;
    }


    /**
     * <p>[概 要] バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   バッファテーブル
     */
    private BaseTable getEngSrchBufferTable() {
        // IV-V1-2-1 削除開始
        // if (engSrchBufferTable == null) {
        //     engSrchBufferTable = getEngSrchTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return engSrchBufferTable;
        return null;
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   テーブル
     */
    private BaseTable getEngSrchTermTable() {
        // IV-V1-2-1 削除開始
        // if (engSrchTable == null) {
        //     engSrchTable = getEngSrchTable();
        //     engSrchTable.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return engSrchTable;
        return null;
    }

    /**
     * <p>[概 要] エンジン検索テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エンジン検索テーブル
     */
    private BaseTable getEngSrchTable() {
        // IV-V1-2-1 削除開始
        // // テーブルの生成
        // BaseTable table = new BaseTable();
        // // カラムヘッダ行グループの生成
        // BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        // //垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        // //選択できない状態にする
        // table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        //
        // // カラムヘッダ行の生成
        // BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        // for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {
        //     // カラムヘッダセルの値を設定
        //     colRow.setValueAt(TABLE_COLUMN_HEDAER[rowloop], rowloop);
        //     colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop);    //セルスタイルの設定
        // }
        // // カラムヘッダ行グループに追加する
        // columnHeader.addTableRow(colRow);
        // // 列幅
        // int[] columnWidth = {30, 70, 70, 130, 170, 30, 70, 380, 35, 250, 0};
        // // テーブルへヘッダ行の設定
        // table.setColumnHeader(columnHeader, columnWidth);
        // //テーブルヘッダの高さを設定
        // table.setPixelHeight(JCTableEnum.ALL, 21);
        //
        // // テーブルの設定
        // table.setEnabled(true);
        // table.setLocation(14, 50);
        // table.setSize(850, 143);
        //
        // // コンパレータを設定
        // table.setComparator(new DataCompare());
        //
        // //カラムヘッダのスパン(マージ)を設定
        // table.addSpannedRange(new JCCellRange(0, 7, 0, 8));
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return table;
        return null;
    }

    /**
     * <p>[概 要] 行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo         エンジン情報ビジネスオブジェクト
     * @param    detailloop 行
     * @param    tableSbt テーブル種別(1:エンジン検索テーブル 2:監視解除エンジンテーブル)
     * @return   行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(SetupOtherCoAsstEngBO bo, int detailloop, int tableSbt) {
        // IV-V1-2-1 削除開始
        // BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        // //グループ行内ループ
        // BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //
        // //列ループ
        // for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {
        //
        //     //セルスタイルの生成
        //     BaseCellStyle cellStyle = new BaseCellStyle();
        //
        //     //セルに値を設定する
        //     switch(rowLoop) {
        //         case 0:        //選択チェックボックスを設定
        //             BaseCheckBox selectCheck = new BaseCheckBox();
        //             //背景を透明にする
        //             selectCheck.setOpaque(false);
        //             //チェックボックスをセンタリングする
        //             selectCheck.setHorizontalAlignment(JLabel.CENTER);
        //             //チェックボックスにリスナーを追加
        //             selectCheck.addChangeListener(new ChangeListener() {
        //                 public void stateChanged(ChangeEvent e) {
        //                     // 検索テーブルからデータソースを取得
        //                     // CWK2-0286SI4 修正開始
//      //                       BaseTableDataModel tableDataModel = (BaseTableDataModel)engSrchTable.getDataSource();
        //                     BaseTableDataModel tableDataModel =
        //                             (BaseTableDataModel)getVisibleSrchTable().getDataSource();
        //                     // CWK2-0286SI4 修正終了
        //                     // 検索テーブルに存在する行数分、以下の処理を繰り返す
        //                     int cnt = tableDataModel.getNumRows();
        //                     // 「ON」になっているチェックボックスをカウンターを初期化
        //                     searchChkCnt = 0;
        //                     relChkCnt = 0;
        //                     for (int i = 1; i < cnt; i++) {
        //                         IBaseTableRow detailRow = tableDataModel.getTableRow(i);
        //                         BaseCheckBox checkBox = (BaseCheckBox)detailRow.getValueAt(SELECT_CHECK_ID_POSITION);
        //                         if (checkBox.isSelected()) {
        //                             searchChkCnt++;
        //                         }
        //                     }
        //
        //                     //検索テーブルのチェックボックスが全てONの時は全選択ボタンを非活性化する
        //                     if ((cnt - 1) == searchChkCnt) {
        //                         allSelectButton.setEnabled(false);
        //                     } else if ((cnt - 1) > 0) {
        //                         allSelectButton.setEnabled(true);
        //                     }
        //
        //                     //CWK2-0286SI4 修正開始
//      //                       BaseTableDataModel equipDataModel =
//      //                           (BaseTableDataModel)monitorRelEngTable.getDataSource();
        //                     BaseTableDataModel equipDataModel =
        //                         (BaseTableDataModel)getVisibleRelTable().getDataSource();
        //                     //CWK2-0286SI4 修正終了
        //                     // 設備テーブルに存在する行数分、以下の処理を繰り返す
        //                     cnt = equipDataModel.getNumRows();
        //                     for (int i = 1; i < cnt; i++) {
        //                         IBaseTableRow equipdetailRow = equipDataModel.getTableRow(i);
        // 
        //                         BaseCheckBox equipCheckBox
        //                             = (BaseCheckBox)equipdetailRow.getValueAt(SELECT_CHECK_ID_POSITION);
        //
        //                         if (equipCheckBox.isSelected()) {
        //                             relChkCnt++;
        //                         }
        //                     }
        //                     //各テーブルのチェックボックスに応じてボタンの活性、非活性化を行う。
        //                     setBtnCtrl();
        //                 }
        //             });
        //
        //             //セルにチェックボックスを追加する
        //             detailRow.setValueAt(selectCheck, rowLoop);
        //             break;
        //         case 1:        //エリアを設定
        //             detailRow.setValueAt(bo.getSitenNm(), rowLoop);
        //             break;
        //         case 2:        //県域を設定
        //             detailRow.setValueAt(bo.getPrefName(), rowLoop);
        //             break;
        //         case 3:        //サービスセンタを設定
        //             detailRow.setValueAt(bo.getScNm(), rowLoop);
        //             break;
        //         case 4:        //ビルを設定
        //             String strBill = bo.getBillRank();
        //             if (strBill == null || strBill.length() == 0) {
        //                 strBill = "　";
        //             }
        //             detailRow.setValueAt(strBill + bo.getBillNm(), rowLoop);
        //             break;
        //         case 5:        //共有を設定
        //             //共有フラグが0以上ならば"○"を表示する
        //             if (bo.getKyoyuFlg() > KyoyuFlgConstants.NONE) {
        //                 detailRow.setValueAt("○", rowLoop);
        //             } else {
        //                 detailRow.setValueAt("", rowLoop);
        //             }
        //             break;
        //         case 6:        //フロアを設定
        //             detailRow.setValueAt(bo.getFloorNm(), rowLoop);
        //             break;
        //         case 7:        //設備を設定
        //             //監視装置名称(共有)がセットされている場合、共有+個別名をセット
        //             if (bo.getSotiNameOwnership().length() != 0) {
        //                 detailRow.setValueAt(bo.getSotiNameOwnership()
        //                   + " " + bo.getSotiNameIndividual(), rowLoop);
        //             } else {
        //                 detailRow.setValueAt(bo.getSotiNameIndividual(), rowLoop);
        //             }
        //             cellStyle.setCellBorderSides(7);
        //             break;
        //         case 8:        //号機を設定
        //             if (bo.getGoki() >= 0) {
        //                 detailRow.setValueAt(Integer.toString(bo.getGoki()), rowLoop);
        //             } else {
        //                 detailRow.setValueAt("", rowLoop);
        //             }
        //             cellStyle.setCellBorderSides(14);
        //             break;
        //         case 9:        //資産管理会社
        //             detailRow.setValueAt(bo.getSisnkaiNm(), rowLoop);
        //             break;
        //         case 10:       //ブロック支店CD
        //             detailRow.setValueAt(Integer.toString(bo.getSitenCd()), rowLoop);
        //             break;
        //         case 11:       //県域支店CD
        //             detailRow.setValueAt(Integer.toString(bo.getPrefCd()), rowLoop);
        //             break;
        //         case 12:       //サービスセンタCD
        //             detailRow.setValueAt(Integer.toString(bo.getScCd()), rowLoop);
        //             break;
        //         case 13:       //ビルID
        //             detailRow.setValueAt(bo.getBillId(), rowLoop);
        //             break;
        //         case 14:       //設置フロアCD
        //             detailRow.setValueAt(Integer.toString(bo.getFloorCd()), rowLoop);
        //             break;
        //         case 15:       //機器品名CDを設定(隠し項目)
        //             detailRow.setValueAt(new Long(bo.getKikiCd()), rowLoop);
        //             break;
        //         case 16:       //装置IDを設定(隠し項目)
        //             detailRow.setValueAt(bo.getSotiId(), rowLoop);
        //             break;
        //         default:
        //             break;
        //     }
        //     cellStyle.setEditable(false);           //セル編集可否設定()
        //     if (rowLoop == 0 || rowLoop == 5 || rowLoop == 6) {
        //         cellStyle.setHorizontalAlignment(JLabel.CENTER);
        //     } else if (rowLoop == 8) {
        //         cellStyle.setHorizontalAlignment(JLabel.RIGHT);
        //     } else {
        //         cellStyle.setHorizontalAlignment(JLabel.LEFT);
        //     }
        //     cellStyle.setVerticalAlignment(JLabel.CENTER);   //垂直位置設定(中央)
        //
        //     //監視解除エンジンテーブルに追加されたレコードは赤文字で表示
        //     if (bo.getMonitorCanclSts() == MONITOR_CANCL_STS_OFF
        //       && tableSbt == MONITOR_REL_ENG_TABLE) {
        //         cellStyle.setForeground(ScreenColorConstants.FORE_TEMPORARY_UPD);                           //セル文字色設定(赤)
        //     } else {
        //         cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);     //セル文字色設定(黒)
        //     }
        //     //行にスタイルを設定
        //     detailRow.setCellStyleAt(cellStyle, rowLoop);
        // }
        // //行グループに行を設定
        // detailRowGroup.addTableRow(detailRow);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return detailRowGroup;
        return null;
    }

    /**
     * <p>[概 要] チェックボックスに応じて全解除、追加、削除ボタンの活性、非活性を制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setBtnCtrl() {
        // IV-V1-2-1 削除開始
        // if (searchChkCnt == 0) {
        //     allReleaseButton.setEnabled(false); //全解除ボタンを非活性化
        //     addButton.setEnabled(false);        //設備追加ボタンを非活性化
        // } else {
        //     allReleaseButton.setEnabled(true);  //全解除ボタンを活性化
        //     addButton.setEnabled(true);         //設備追加ボタンを活性化
        // }
        // if (relChkCnt == 0) {
        //     delButton.setEnabled(false); //削除ボタンを非活性化
        // } else {
        //     delButton.setEnabled(true);  //削除ボタンを活性化
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 全選択ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   全選択ボタン
     */
    private BaseButton getAllSelectButton() {
        // IV-V1-2-1 削除開始
        // if (allSelectButton == null) {
        //     allSelectButton = new BaseButton("全選択");
        //     allSelectButton.setLocation(14, 198);
        //     //全選択ボタンを非活性にする。
        //     allSelectButton.setEnabled(false);
        //     allSelectButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             //全選択処理を実行
        //             allSelectCheckBox(true);
        //             //CWK2-0286SI4 修正開始
//      //               getEngSrchTermTable().repaint();
        //             getVisibleSrchTable().repaint();
        //             //CWK2-0286SI4 修正終了
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return allSelectButton;
        return null;
    }

    /**
     * <p>[概 要] 全解除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   全解除ボタン
     */
    private BaseButton getAllReleaseButton() {
        // IV-V1-2-1 削除開始
        // if (allReleaseButton == null) {
        //     allReleaseButton = new BaseButton("全解除");
        //     allReleaseButton.setLocation(134, 198);
        //     //全解除ボタンを非活性にする。
        //     allReleaseButton.setEnabled(false);
        //     allReleaseButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             //全解除処理を実行
        //             allSelectCheckBox(false);
        //             //CWK2-0286SI4 修正開始
//      //               getEngSrchTermTable().repaint();
        //             getVisibleSrchTable().repaint();
        //             //CWK2-0286SI4 修正終了
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return allReleaseButton;
        return null;
    }

    /**
     * <p>[概 要] 設備追加ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備追加ボタン
     */
    private BaseButton getAddButton() {
        // IV-V1-2-1 削除開始
        // if (addButton == null) {
        //     addButton = new BaseButton("設備追加");
        //     addButton.setLocation(254, 198);
        //     //設備追加ボタンを非活性にする。
        //     addButton.setEnabled(false);
        //     addButton.addActionListener(new ActionListener() {
        //           public void actionPerformed(ActionEvent e) {
        //               // テーブルに追加処理を実行
        //               addRelEngTable();
        //           }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return addButton;
        return null;
    }

    /**
     * <p>[概 要] 監視解除エンジンバッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視解除エンジンバッファテーブル
     */
    private BaseTable getMonitorRelEngBufferTable() {
        // IV-V1-2-1 削除開始
        // if (monitorRelEngBufferTable == null) {
        //     monitorRelEngBufferTable = getMonitorRelEngTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return monitorRelEngBufferTable;
        return null;
    }

    /**
     * <p>[概 要] 監視解除エンジンテーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視解除エンジンテーブル
     */
    private BaseTable getMonitorRelEngTermTable() {
        // IV-V1-2-1 削除開始
        // if (monitorRelEngTable == null) {
        //     monitorRelEngTable = getMonitorRelEngTable();
        //     monitorRelEngTable.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return monitorRelEngTable;
        return null;
    }

    /**
     * <p>[概 要] 監視解除エンジンテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視解除エンジンテーブル
     */
    private BaseTable getMonitorRelEngTable() {
        // IV-V1-2-1 削除開始
        // // テーブルの生成
        // BaseTable table = new BaseTable();
        // // カラムヘッダ行グループの生成
        // BaseTableRowGroup columnHeader2 = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        // // 選択できない状態にする
        // table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        //
        // // カラムヘッダ行の生成
        // BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        // for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {
        //     // カラムヘッダセルの値を設定
        //     colRow.setValueAt(TABLE_COLUMN_HEDAER[rowloop], rowloop);
        //     colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop);    //セルスタイルの設定
        // }
        // カラムヘッダ行グループに追加する
        // columnHeader2.addTableRow(colRow);
        // // 列幅
        // int[] columnWidth = {30, 70, 70, 130, 170, 30, 70, 380, 35, 250, 0};
        // // テーブルへヘッダ行の設定
        // table.setColumnHeader(columnHeader2, columnWidth);
        // //テーブルヘッダの高さを設定
        // table.setPixelHeight(JCTableEnum.ALL, 21);
        // //垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        //
        // // テーブルの設定
        // table.setEnabled(true);
        // table.setLocation(14, 20);
        // table.setSize(850, 143);
        //
        // // コンパレータを設定
        // table.setComparator(new DataCompare());
        //
        // //カラムヘッダのスパン(マージ)を設定
        // table.addSpannedRange(new JCCellRange(0, 7, 0, 8));
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return table;
        return null;
    }

    /**
     * <p>[概 要] 削除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   削除ボタン
     */
    private BaseButton getDelButton() {
        // IV-V1-2-1 削除開始
        // if (delButton == null) {
        //     delButton = new BaseButton("削除");
        //     delButton.setLocation(14, 168);
        //     //削除ボタンを非活性にする。
        //     delButton.setEnabled(false);
        //     delButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             //監視解除エンジンリストから該当データを削除
        //             delCnclEng();
        //             }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return delButton;
        return null;
    }

    /**
     * <p>[概 要] セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    horiznAlignment 水平位置設定
     * @param    groundSetFlg    セル文字設定フラグ
     * @param    colorStyle      文字色スタイル
     * @return   セルスタイル
     */
    private BaseCellStyle getCellStyle(int horiznAlignment, int groundSetFlg, int colorStyle) {
        // IV-V1-2-1 削除開始
        // //セルスタイルの設定
        // BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成
        // cellStyle.setEditable(false);                                        //セル編集可否設定
        // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
        // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
        // if (horiznAlignment == JLabel.LEFT) {
        //     cellStyle.setHorizontalAlignment(JLabel.LEFT);                    //水平位置設定(左詰)
        // } else if (horiznAlignment == JLabel.RIGHT) {
        //     cellStyle.setHorizontalAlignment(JLabel.RIGHT);                   //水平位置設定(右詰)
        // } else if (horiznAlignment == JLabel.CENTER) {
        //     cellStyle.setHorizontalAlignment(JLabel.CENTER);                  //水平位置設定(中央)
        // }
        // cellStyle.setVerticalAlignment(JLabel.CENTER);                        //垂直位置設定(中央)
        // if (groundSetFlg == 1) {
        //     //セル背景色設定(デフォルト)
        //     cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        //     if (colorStyle == 1) {
        //         cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);     //セル文字色設定
        //     } else {
        //         cellStyle.setForeground(ScreenColorConstants.FORE_TEMPORARY_UPD);                           //セル文字色設定
        //     }
        // }
        // IV-V1-2-1 削除終了 
        // IV-V1-2-1 変更行
        // return cellStyle;
        return null;
    }

    /**
     * <p>[概 要] 設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設定ボタン
     */
    private BaseButton getEntryButton() {
        // IV-V1-2-1 削除開始
        // if (entryButton == null) {
        //     entryButton = new BaseButton("設定");
        //     entryButton.setLocation(10, 475);
        //     //設定ボタンを非活性にする。
        //     entryButton.setEnabled(true);
        //     entryButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             //監視解除エンジンリストを処理を実行
        //             setupCnclList();
        //             }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return entryButton;
        return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   閉じるボタン
     */
    private BaseButton getCloseButton() {
        // IV-V1-2-1 削除開始
        // if (closeButton == null) {
        //     closeButton = new BaseButton("閉じる");
        //     closeButton.setLocation(774, 475);
        //     //閉じるボタンを活性にする。
        //     closeButton.setEnabled(true);
        //     closeButton.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 変更行
        // return closeButton;
        return null;
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始
        // SetupOtherCoAsstInfoCL cl = (SetupOtherCoAsstInfoCL)parentFrame;
        // TermManageCP parameter = new TermManageCP();
        // //親画面にエンジン解除リストを戻さなければ、再度、この画面へ
        // parameter.setInCnclList(param.getInCnclList());
        // parameter.setSisnkaiCd(param.getSisnkaiCd());
        // cl.setEngParameter(parameter);
        // cl.getEngInitInfomation();
        //
        // //親画面を活性化する。
        // cl.setEnabled(true);
        // //親画面を前面に表示
        // cl.toFront();
        // PublishingConnect.getInstance().removeDispMonitorSetupSttnCustTermChildCL();
        // this.dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 現在他社資産エンジン解除設定機能の画面に表示されているエンジン検索テーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたエンジン検索テーブルのうち、このメソッドが呼び出された
     *            時点で他社資産エンジン解除設定機能の画面に表示されているエンジン検索テーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0286SI4 対応により追加。</p>
     * @return 他社資産エンジン解除設定機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleSrchTable() {
        // IV-V1-2-1 削除開始
        // // エンジン検索テーブルが表示されている場合
        // if (getEngSrchTermTable().isVisible()) {
        //     // テーブルを返す。
        //     return getEngSrchTermTable();
        // } else {
        //     // バッファテーブルを返す。
        //     return getEngSrchBufferTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        return null;
    }

    /**
     * <p>[概 要] 現在他社資産エンジン解除設定機能の画面に表示されている監視解除エンジンテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされた監視解除エンジンテーブルのうち、このメソッドが呼び出された
     *            時点で他社資産エンジン解除設定機能の画面に表示されている監視解除エンジンテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0286SI4 対応により追加。</p>
     * @return 他社資産エンジン解除設定機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleRelTable() {
        // IV-V1-2-1 削除開始
        // // 監視解除エンジンテーブルが表示されている場合
        // if (getMonitorRelEngTermTable().isVisible()) {
        //     // テーブルを返す。
        //     return getMonitorRelEngTermTable();
        // } else {
        //     // バッファテーブルを返す。
        //     return getMonitorRelEngBufferTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        return null;
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {
        // IV-V1-2-1 削除開始
        // //メッセージを生成
        // reqMessage = new SetupOtherCoAsstEngBO();
        // //処理Idの設定
        // reqMessage.setProcessId("init");
        // //端末管理ID(画面間パラメータ)の設定
        // reqMessage.setSelectedTermId(param.getTermManageId());
        // //資産管理会社CD(画面間パラメータ)の設定
        // reqMessage.setSisnkaiCd(param.getSisnkaiCd());
        // //エンジン解除情報配列(画面間パラメータ)の設定
        // reqMessage.setInCnclList(param.getInCnclList());
        // //エリアコンボのフラグの設定
        // reqMessage.setCmbFlg(SetteiCdConstants.BLOC);
        //
        // if (MHH.isDebug()) {
        //     MHH.debug("初期処理要求電文" + reqMessage.toString());
        // }
        //
        // //テーブルのクリア
        // //CWK2-0286SI4 削除開始
//      //   engSrchTable.removeAllData();
//      //   monitorRelEngTable.removeAllData();
        // //CWK2-0286SI4 削除終了
        //
        // // 初期表示のイベント処理を非同期で行うスレッド
        // SetupOtherCoAsstEngEventThread thread = new SetupOtherCoAsstEngEventThread(this, reqMessage);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンボボックス情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    cmbFlg コンボボックス種別フラグ
     */
    private void getComboboxInfomation(int cmbFlg) {
        // IV-V1-2-1 削除開始
        // //処理Idの設定
        // reqMessage.setProcessId("tke");
        // //コンボボックスフラグの設定
        // reqMessage.setCmbFlg(cmbFlg);
        //
        // if (cmbFlg == SetteiCdConstants.REGION) {
        //     //エリアコンボボックスのブロック支店CDをセットする
        //     reqMessage.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode()));
        // } else if (cmbFlg == SetteiCdConstants.SC) {
        //     //県域コンボボックスの県域支店CDをセットする
        //     reqMessage.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode()));
        //     reqMessage.setPrefCd(Integer.parseInt(prefectureComboBox.getSelectedCode()));
        // } else if (cmbFlg == SetteiCdConstants.BUILDING) {
        //     //サービスセンタコンボボックスのサービスセンタCDをセットする
        //     reqMessage.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode()));
        //     reqMessage.setPrefCd(Integer.parseInt(prefectureComboBox.getSelectedCode()));
        //     reqMessage.setScCd(Integer.parseInt(scComboBox.getSelectedCode()));
        // }
        //
        // if (MHH.isDebug()) {
        //     MHH.debug("コンボ取得処理要求電文" + reqMessage.toString());
        // }
        //
        // // コンボボックス情報取得のイベント処理を非同期で行うスレッド
        // SetupOtherCoAsstEngEventThread thread = new SetupOtherCoAsstEngEventThread(this, reqMessage);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    resMessage 結果電文
     */
    public void executeInfoDisp(SetupOtherCoAsstEngBO resMessage) {
        // IV-V1-2-1 削除開始
        // //CWK2-0033FC 修正開始
        // //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        // if (nowFirstOpen) {
        //     nowFirstOpen = false;
        // }
        // //CWK2-0033FC 修正終了
        //
        // //取得したBOを画面保持する
        // reqMessage = resMessage;
        //
        // //初期情報反映
        // if (resMessage.getProcessId().equals("init")) {
        //
        //   col = resMessage.getOutCnclList();    //監視解除エンジン一覧をセット
        //   //CWK2-0286SI4 修正開始
//      //     if (col != null) {
//      //         //監視解除エンジンテーブルを設定する
//      //         SwingUtilities.invokeLater(new Runnable() {
//      //             public void run() {
//      //                 //詳細行を設定する
//      //                 getMonitorRelEngBufferTable().setVisible(true);
//      //                 getMonitorRelEngTermTable().setVisible(false);
//      //             }
//      //         });
//      //         BaseTableRowGroup[] colListTableRow = new BaseTableRowGroup[col.size()];
//      //         for (int i = 0; i < col.size(); i++) {
//      //             colListTableRow[i] = makeGroup((SetupOtherCoAsstEngBO)(col.get(i)), i, MONITOR_REL_ENG_TABLE);
//      //         }
//      //         // テーブルに追加。
//      //         getMonitorRelEngTermTable().addTableRowGroups(colListTableRow);
//      //         SwingUtilities.invokeLater(new Runnable() {
//      //             public void run() {
//      //                 getMonitorRelEngTermTable().setVisible(true);
//      //                 getMonitorRelEngTermTable().repaint();
//      //                 getMonitorRelEngBufferTable().setVisible(false);
//      //                 //端末名を表示
//      //                 termNameTextField.setText(param.getTermManageName());
//      //             }
//      //         });
//      //     }
        //   rewriteCnclTable(col, false);
        //   try {
        // 	  SwingUtilities.invokeAndWait(new Runnable() {
        // 		  public void run() {
        // 			  //端末名を表示
        // 			  termNameTextField.setText(param.getTermManageName());
        // 		  }
        // 	  });
        //   } catch (InterruptedException e) {
        // 	  // 対応する必要はありません
        //   } catch (InvocationTargetException e) {
        // 	  // 対応する必要はありません
        //   }
        //   //CWK2-0286SI4 修正終了
        //
        //   //ボタンを非活性化
        //   searchChkCnt = 0;
        //   relChkCnt = 0;
        //   setBtnCtrl();
        //
        //
        //   // エリアコンボボックスに表示する値を取得する。
        //   setAreaComboBoxItem(resMessage.getAreaList());
        //
        //   //エリアコンボボックスにアクションリスナを設定する
        //   areaComboBox.addActionListener(new ActionListener() {
        //       public void actionPerformed(ActionEvent e) {
        //           // 県域コンボボックスに表示する値を取得する。
        //           if (areaComboBox.getSelectedCode() != null) {
        //               getComboboxInfomation(SetteiCdConstants.REGION);
        //               //検索ボタンを活性にする。
        //               srchButton.setEnabled(true);
        //           } else {
        //               //検索ボタンを非活性にする。
        //               srchButton.setEnabled(false);
        //               //設備追加ボタンを非活性にする。
        //               addButton.setEnabled(false);
        //               //県域,サービスセンタ,ビルを非活性にする
        //               prefectureComboBox.setEnabled(false);
        //               scComboBox.setEnabled(false);
        //               bilComboBox.setEnabled(false);
        //               //サービスセンタ,ビルの選択を０番目に設定
        //               prefectureComboBox.setSelectedIndex(0);
        //               scComboBox.setSelectedIndex(0);
        //               bilComboBox.setSelectedIndex(0);
        //
        //           }
        //       }
        //   });
        //
        //   //県域コンボボックスにアクションリスナを設定する
        //   prefectureComboBox.addActionListener(new ActionListener() {
        //       public void actionPerformed(ActionEvent e) {
        //           // サービスセンターコンボボックスに表示する値を取得する。
        //           if (prefectureComboBox.getSelectedCode() != null) {
        //               getComboboxInfomation(SetteiCdConstants.SC);
        //           } else {
        //               //サービスセンタ,ビルを非活性にする
        //               scComboBox.setEnabled(false);
        //               bilComboBox.setEnabled(false);
        //               //サービスセンタ,ビルの選択を０番目に設定
        //               scComboBox.setSelectedIndex(0);
        //               bilComboBox.setSelectedIndex(0);
        //           }
        //       }
        //   });
        //
        //   //サービスセンタコンボボックスにアクションリスナを設定する
        //   scComboBox.addActionListener(new ActionListener() {
        //       public void actionPerformed(ActionEvent e) {
        //           //ビルコンボボックスに表示する値を取得する。
        //           if (scComboBox.getSelectedCode() != null) {
        //               getComboboxInfomation(SetteiCdConstants.BUILDING);
        //           } else {
        //               //ビルを非活性にする
        //               bilComboBox.setEnabled(false);
        //               bilComboBox.setSelectedIndex(0);
        //           }
        //       }
        //   });
        //
        // //コンボボックス取得処理
        // } else if (resMessage.getProcessId().equals("tke")) {
        //     //県域コンボボックスの取得処理の場合
        //     if (resMessage.getCmbFlg() == SetteiCdConstants.REGION) {
        //         // 県域コンボボックスに表示する値を取得する。
        //         setPrefectureComboBoxItem(resMessage.getPrefList());
        //
        //     //サービスセンタコンボボックスの取得処理の場合
        //     } else if (resMessage.getCmbFlg() == SetteiCdConstants.SC) {
        //         // コンボボックスに表示する値を取得する。
        //         setScComboboxItem(resMessage.getScList());
        //
        //     } else if (resMessage.getCmbFlg() == SetteiCdConstants.BUILDING) {
        //         // コンボボックスに表示する値を取得する。
        //         setBilComboboxItem(resMessage.getBilList());
        //
        //     }
        //
        // //エンジン検索処理
        // } else if (resMessage.getProcessId().equals("srch")) {
        //
        //     //初期表示用に取得したBOを画面保持する
        //     reqMessage = resMessage;
        //
        //     col = resMessage.getEngList();        //エンジン検索リストをセット
        //
        //     //エンジン検索リストのうち監視解除エンジンリストに存在するものを削除
        //     col = delCnclData(col, reqMessage.getOutCnclList());
        //
        //     //監視解除エンジンリストに存在するデータを削除したリストを画面保持BOにセット
        //     reqMessage.setEngList(col);
        //     // CWK2-0286SI4 修正開始
//      //       if (col != null) {
//      //
//      //           //テーブルのクリア
//      //           engSrchTable.removeAllData();
//      // 
//      //           //エンジン検索テーブルを設定する
//      //           SwingUtilities.invokeLater(new Runnable() {
//      //               public void run() {
//      //                   //詳細行を設定する
//      //                   getEngSrchBufferTable().setVisible(true);
//      //                   getEngSrchTermTable().setVisible(false);
//      //               }
//      //           });
//      //           BaseTableRowGroup[] engListTableRow = new BaseTableRowGroup[col.size()];
//      //           for (int i = 0; i < col.size(); i++) {
//      //               engListTableRow[i] = makeGroup((SetupOtherCoAsstEngBO)(col.get(i)), i, ENG_SRCH_TABLE);
//      //           }
//      //           // テーブルに追加。
//      //           getEngSrchTermTable().addTableRowGroups(engListTableRow);
//      //           SwingUtilities.invokeLater(new Runnable() {
//      //               public void run() {
//      //                   //詳細行を設定する
//      //                   getEngSrchTermTable().setVisible(true);
//      //                   getEngSrchTermTable().repaint();
//      //                   getEngSrchBufferTable().setVisible(false);
//      //               }
//      //           });
//      //
//      //       }
//      //
//      //       //エンジン検索テーブルが1行以上存在する場合は"全選択","全解除"ボタンを活性化
//      //       if (col != null && col.size() > 0) {
//      //           allSelectButton.setEnabled(true);
//      //           allReleaseButton.setEnabled(true);
//      //       } else {
//      //           allSelectButton.setEnabled(false);
//      //           allReleaseButton.setEnabled(false);
//      //       }
//      //
//      //       //ボタンを非活性化
//      //       searchChkCnt = 0;
//      //       relChkCnt = 0;
//      //       setBtnCtrl();
        //     rewriteEngSrchTable(col, false);
        //     // CWK2-0286SI4 修正終了
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        // IV-V1-2-1 削除開始
        // //CWK2-0033FC 修正開始
        // isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        // //CWK2-0033FC 修正終了
        //
        // //エリア,県域,サービスセンタ,ビルを非活性にする
        // areaComboBox.setEnabled(false);
        // prefectureComboBox.setEnabled(false);
        // scComboBox.setEnabled(false);
        // bilComboBox.setEnabled(false);
        //
        // srchButton.setEnabled(false);     //検索ボタンを非活性化
        // entryButton.setEnabled(false);    //登録ボタンを非活性化
        // closeButton.requestFocus();        //閉じるボタンにフォーカスを移す
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {
        // IV-V1-2-1 削除開始
        // termNameTextField.setText("");  //端末名テキストフィールドをクリア
        // //テーブル情報をクリア
        // //CWK2-0286SI4 修正開始
//      //   engSrchTable.removeAllData();
//      //   monitorRelEngTable.removeAllData();
        // getVisibleSrchTable().removeAllData();
        // getVisibleRelTable().removeAllData();
        // //CWK2-0286SI4 修正終了
        // areaComboBox.removeAllItems();
        // prefectureComboBox.removeAllItems();
        // scComboBox.removeAllItems();
        // bilComboBox.removeAllItems();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] エンジン検索テーブルで選択されたエンジンを監視解除テーブルへ移す処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void addRelEngTable() {
        // IV-V1-2-1 削除開始
        // List engList = reqMessage.getEngList();          //現在表示中のエンジン検索リスト
        // List newEngList = new ArrayList();               //追加処理後のエンジン検索リスト
        // List newCnclList = reqMessage.getOutCnclList();  //現在表示中の監視解除エンジンリスト
        //
        // IBaseTableRow tableRow;                          //エンジン検索テーブル行オブジェクト
        // IBaseTableRowGroup tableGroup;                   //エンジン検索テーブル行グループオブジェクト
        //
        // for (int i = 0; i < engList.size(); i++) {
        //
        //     //詳細行グループを取得
        //     //CWK2-0286SI4 修正開始
//      //       tableGroup = engSrchTable.getTableRowGroup(i);
        //     tableGroup = getVisibleSrchTable().getTableRowGroup(i);
        //     //CWK2-0286SI4 修正終了
        //     //詳細行グループが1行しかないので、0番目を指定して、詳細行を取得
        //     tableRow = tableGroup.getTableRow(0);
        //
        //     //選択チェックボックスオブジェクトを取得
        //     BaseCheckBox selectCheck = (BaseCheckBox)tableRow.getValueAt(SELECT_CHECK_ID_POSITION);
        //
        //     if (selectCheck.isSelected()) {
        //
        //         //チェック時は監視解除エンジン配列へ追加
        //         newCnclList.add(engList.get(i));
        //
        //     } else {
        //         //未チェック時はエンジン検索配列に残す
        //         newEngList.add(engList.get(i));
        //
        //     }
        // }
        //
        // //格納データをソートする
        // java.util.Collections.sort(newCnclList, new DataListCompare());
        //
        // //新リストを画面保持BOにセット
        // reqMessage.setEngList(newEngList);
        // reqMessage.setOutCnclList(newCnclList);
        //
        // //エンジン検索テーブル・監視解除テーブルを更新する
        // //CWK2-0286SI4 修正開始
//      //   rewriteEngSrchTable(newEngList);
//      //   rewriteCnclTable(newCnclList);
        // rewriteEngSrchTable(newEngList, true);
        // rewriteCnclTable(newCnclList, true);
        // //CWK2-0286SI4 修正終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] エンジン検索テーブル・監視解除テーブルの更新処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] Listパラメータでnullが渡されたテーブルについては更新処理を行いません。</p>
     * @param    engList エンジン検索リスト
     * @param    dispatch イベントディスパッチスレッドで起動する場合はtrue
     */
//CWK2-0286SI4 修正開始
//    private void rewriteEngSrchTable(List engList) {
    private void rewriteEngSrchTable(List engList, boolean dispatch) {

//        //現在表示しているテーブル情報をクリア
//        engSrchTable.removeAllData();
//CWK2-0286SI4 修正開始

        //エンジン検索テーブルを設定する
        // IV-V1-2-1 削除開始
        // if (engList != null) {
        //     //CWK2-0286SI4 修正開始
//      //       getEngSrchBufferTable().setVisible(true);
//      //       getEngSrchTermTable().setVisible(false);
        //     //表示されているテーブル
        //     final BaseTable visibleSrchTable;
        //     //表示されていないテーブル
        //     final BaseTable notVisibleSrchTable;
        //
        //     //テーブルが表示されている場合
        //     if (getEngSrchTermTable().isVisible()) {
        //         visibleSrchTable = getEngSrchTermTable();
        //         notVisibleSrchTable = getEngSrchBufferTable();
        //     } else {
        //         visibleSrchTable = getEngSrchBufferTable();
        //         notVisibleSrchTable = getEngSrchTermTable();
        //     }
        //     //CWK2-0286SI4 修正終了
        //
        //     BaseTableRowGroup[] engListTableRow = new BaseTableRowGroup[engList.size()];
        //     for (int i = 0; i < engList.size(); i++) {
        //         engListTableRow[i] = makeGroup((SetupOtherCoAsstEngBO)(engList.get(i)), i, ENG_SRCH_TABLE);
        //     }
        //     // テーブルに追加。
        //     //CWK2-0286SI4 修正開始
//      //       getEngSrchTermTable().addTableRowGroups(engListTableRow);
//      //       getEngSrchTermTable().setVisible(true);
//      //       getEngSrchTermTable().repaint();
//      //       getEngSrchBufferTable().setVisible(false);
        //     notVisibleSrchTable.addTableRowGroups(engListTableRow);
        //     if (dispatch) {
        //     	visibleSrchTable.setVisible(false);
        //     	notVisibleSrchTable.setVisible(true);
        //     } else {
        //     	try {
        //     		SwingUtilities.invokeAndWait(new Runnable () {
        //     			public void run() {
        //     				visibleSrchTable.setVisible(false);
        //     				notVisibleSrchTable.setVisible(true);
        //     			}
        //     		});
        //     	} catch (InterruptedException e) {
        //     		// 対応する必要はありません
        //     	} catch (InvocationTargetException e) {
        //     		// 対応する必要はありません
        //     	}
        //     }
        //     visibleSrchTable.removeAllData();
        //     //CWK2-0286SI4 修正終了
        // 
        //     //エンジン検索テーブルが1行以上存在する場合は"全選択","全解除"ボタンを活性化
        //     if (engList.size() > 0) {
        //         allSelectButton.setEnabled(true);
        //         allReleaseButton.setEnabled(true);
        //     } else {
        //         allSelectButton.setEnabled(false);
        //         allReleaseButton.setEnabled(false);
        //     }
        // 
        //     //ボタンを非活性化
        //     searchChkCnt = 0;
        //     relChkCnt = 0;
        //     setBtnCtrl();
        //
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 監視解除テーブルの更新処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    cnclList 監視解除エンジンリスト
     * @param    dispatch イベントディスパッチスレッドで起動する場合はtrue
     */
//CWK2-0286SI4 修正開始
//    private void rewriteCnclTable(List cnclList) {
    private void rewriteCnclTable(List cnclList, boolean dispatch) {
//        //現在表示しているテーブル情報をクリア
//        monitorRelEngTable.removeAllData();
//CWK2-0286SI4 修正終了
        // IV-V1-2-1 削除開始
        // //監視解除エンジンテーブルを設定する
        // if (cnclList != null) {
        //
        //     //CWK2-0286SI4 修正開始
//      //       getMonitorRelEngBufferTable().setVisible(true);
//      //       getMonitorRelEngTermTable().setVisible(false);
        //     //監視解除エンジンテーブルを設定する
        //     //表示されているテーブル
        //     final BaseTable visibleRelTable;
        //     //表示されていないテーブル
        //     final BaseTable notVisibleRelTable;
        //
        //     //テーブルが表示されている場合
        //     if (getMonitorRelEngTermTable().isVisible()) {
        //         visibleRelTable = getMonitorRelEngTermTable();
        //         notVisibleRelTable = getMonitorRelEngBufferTable();
        //     } else {
        //         visibleRelTable = getMonitorRelEngBufferTable();
        //         notVisibleRelTable = getMonitorRelEngTermTable();
        //     }
        //     //CWK2-0286SI4 修正終了
        //
        //     for (int i = 0; i < cnclList.size(); i++) {
        //         SetupOtherCoAsstEngBO bo = (SetupOtherCoAsstEngBO)(cnclList.get(i));
        // 
        //         //テーブルデータの取得(ソートを行いながら行グループを追加)
        //     //CWK2-0286SI4 修正開始
//      //           getMonitorRelEngTermTable().compareAdditionTableRowGroup(makeGroup(bo, i, MONITOR_REL_ENG_TABLE));
        //         notVisibleRelTable.compareAdditionTableRowGroup(makeGroup(bo, i, MONITOR_REL_ENG_TABLE));
        //     //CWK2-0286SI4 修正終了
        //     }
        //
        //     //CWK2-0286SI4 修正開始
//      //       getMonitorRelEngTermTable().setVisible(true);
//      //       getMonitorRelEngTermTable().repaint();
//      //       getMonitorRelEngBufferTable().setVisible(false);
//      //
//      //       //監視解除エンジンテーブルが1行以上存在する場合は"削除"ボタンを活性化
//      //       delButton.setEnabled(false);
        //     if (dispatch) {
        //     	visibleRelTable.setVisible(false);
        //     	notVisibleRelTable.setVisible(true);
        //     	//監視解除エンジンテーブルが1行以上存在する場合は"削除"ボタンを活性化
        //     	delButton.setEnabled(false);
        //     } else {
        //     	try {
        //     		SwingUtilities.invokeAndWait(new Runnable() {
        //     			public void run() {
        //     				visibleRelTable.setVisible(false);
        //     				notVisibleRelTable.setVisible(true);
        //     				//監視解除エンジンテーブルが1行以上存在する場合は"削除"ボタンを活性化
        //     				delButton.setEnabled(false);
        //     			}
        //     		});
        //     	} catch (InterruptedException e) {
        //     		// 対応する必要はありません
        //     	} catch (InvocationTargetException e) {
        //     		// 対応する必要はありません
        //     	}
        //     }
        //     visibleRelTable.removeAllData();
        //     //CWK2-0286SI4 修正終了
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] エンジン検索処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getEngSrch() {
        //IV-V1-2-1 削除開始
        // //処理Idの設定
        // reqMessage.setProcessId("srch");
        //
        // int cmbFlg = NullValueConstants.INT_NULL;
        //
        // //エリア支店コンボ選択時
        // if (areaComboBox.getSelectedCode() != null) {
        //     //コンボフラグをセット
        //     cmbFlg = SetteiCdConstants.BLOC;
        // }
        //
        // //県域支店コンボ選択時
        // if (prefectureComboBox.getSelectedCode() != null) {
        //     //コンボフラグをセット
        //     cmbFlg = SetteiCdConstants.REGION;
        // }
        //
        // //サービスセンタコンボ選択時
        // if (scComboBox.getSelectedCode() != null) {
        //     //コンボフラグをセット
        //     cmbFlg = SetteiCdConstants.SC;
        // }
        //
        // //ビルコンボ選択時
        // if (bilComboBox.getSelectedCode() != null) {
        //     //コンボフラグをセット
        //     cmbFlg = SetteiCdConstants.BUILDING;
        // }
        //
        // //コンボボックスフラグの設定
        // reqMessage.setCmbFlg(cmbFlg);
        //
        // if (cmbFlg == SetteiCdConstants.BLOC) {
        //     //エリアコンボボックスで選択した内容をセットする
        //     reqMessage.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode()));
        //
        // } else if (cmbFlg == SetteiCdConstants.REGION) {
        //     //県域コンボボックスの県域支店CDをセットする
        //     reqMessage.setPrefCd(Integer.parseInt(prefectureComboBox.getSelectedCode()));
        // 
        // } else if (cmbFlg == SetteiCdConstants.SC) {
        //     //サービスセンタコンボボックスのサービスセンタCDをセットする
        //     reqMessage.setScCd(Integer.parseInt(scComboBox.getSelectedCode()));
        //
        // } else if (cmbFlg == SetteiCdConstants.BUILDING) {
        //     //ビルコンボボックスのビルIDをセットする
        //     reqMessage.setBillId(bilComboBox.getSelectedCode());
        // }
        //
        // // エンジン検索配列をクリア
        // reqMessage.setEngList(null);
        //
        // if (MHH.isDebug()) {
        //     MHH.debug("エンジン検索処理要求電文" + reqMessage.toString());
        // }
        //
        // if (cmbFlg != NullValueConstants.INT_NULL) {
        //     // コンボボックス情報取得のイベント処理を非同期で行うスレッド
        //     SetupOtherCoAsstEngEventThread thread = new SetupOtherCoAsstEngEventThread(this, reqMessage);
        //     thread.start();
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 監視解除エンジンリストからのデータ削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void delCnclEng() {
        // IV-V1-2-1 削除開始
        // List cnclList = reqMessage.getOutCnclList(); //現在表示中の監視解除エンジンリスト
        // List newCnclList = new ArrayList();          //削除後の監視解除エンジンリスト
        // IBaseTableRow tableRow;                      //監視解除エンジンテーブル行オブジェクト
        // IBaseTableRowGroup tableGroup;               //監視解除エンジンテーブル行グループオブジェクト
        //
        // for (int i = 0; i < cnclList.size(); i++) {
        //
        //     //詳細行グループを取得
        //     //CWK2-0286SI4 修正開始
//      //       tableGroup = monitorRelEngTable.getTableRowGroup(i);
        //     tableGroup = getVisibleRelTable().getTableRowGroup(i);
        //     //CWK2-0286SI4 修正終了
        //     //詳細行グループが1行しかないので、0番目を指定して、詳細行を取得
        //     tableRow = tableGroup.getTableRow(0);
        //
        //     //選択チェックボックスオブジェクトを取得
        //     BaseCheckBox selectCheck = (BaseCheckBox)tableRow.getValueAt(SELECT_CHECK_ID_POSITION);
        //
        //     if (!selectCheck.isSelected()) {
        //         //チェックされていないデータを削除後の監視解除エンジン配列へ追加
        //         newCnclList.add(cnclList.get(i));
        //     }
        // }
        // //新リストを画面保持BOにセット
        // reqMessage.setOutCnclList(newCnclList);
        //
        // //エンジン検索テーブル・監視解除テーブルを更新する
        // //CWK2-0286SI4 修正開始
//      //   rewriteCnclTable(newCnclList);
        // rewriteCnclTable(newCnclList, true);
        // //CWK2-0286SI4 修正終了
        //
        // //エンジン検索処理
        // getEngSrch();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 選択した監視解除エンジンリストを親画面に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setupCnclList() {
        // IV-V1-2-1 削除開始
        // TermManageCP parameter = new TermManageCP();
        // this.setEnabled(false);
        //
        // //CWK2-0038SP 修正開始
//      //   parameter.setFrame(this);
        // //CWK2-0038SP 修正終了
        //
        // Iterator cnclIt = reqMessage.getOutCnclList().iterator();
        // List rtnCnclList = new ArrayList();
        //
        // while (cnclIt.hasNext()) {
        //
        //     List detailList = new ArrayList();
        //
        //     //監視解除エンジン配列データ
        //     SetupOtherCoAsstEngBO cnclData = (SetupOtherCoAsstEngBO)cnclIt.next();
        //
        //     detailList.add(cnclData.getBillId());    //ビルIDをセット
        //     detailList.add(cnclData.getSotiId());    //監視装置IDをセット
        //     rtnCnclList.add(detailList);
        //
        //     if (MHH.isDebug()) {
        //         MHH.debug("解除リストデータ");
        //         MHH.debug("ビルID :" + cnclData.getBillId());
        //         MHH.debug("監視装置ID :" + cnclData.getSotiId());
        //         MHH.debug("資産管理会社CD :" + param.getSisnkaiCd());
        //     }
        // }
        //
        // //監視解除エンジンリストを画面間パラメータにセット
        // parameter.setInCnclList(rtnCnclList);
        // //資産管理会社CDをセット
        // parameter.setSisnkaiCd(reqMessage.getSisnkaiCd());
        //
        // SetupOtherCoAsstInfoCL cl = (SetupOtherCoAsstInfoCL)parentFrame;
        // cl.setEngParameter(parameter);
        // cl.getEngInitInfomation();
        // //親画面を活性化する。
        // parentFrame.setEnabled(true);
        // //親画面を前面に表示
        // parentFrame.toFront();
        //
        // //CWK2-0038SP 修正開始
        // // 配信接続要求処理の子画面情報を削除する。
        // PublishingConnect.getInstance().removeDispMonitorSetupSttnCustTermChildCL();
        // //CWK2-0038SP 修正終了
        //
        // dispose();
        //
        // //CWK2-0038SP 修正開始
//      //   System.gc();
        // //CWK2-0038SP 修正終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 全選択・全解除ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    isSelected 選択状態(true:全選択  false:全解除)
     */
    private void allSelectCheckBox(boolean isSelected) {
        // IV-V1-2-1 削除開始
        // List engList = reqMessage.getEngList();  //現在表示中のエンジン検索リスト
        // IBaseTableRow tableRow;                  //エンジン検索テーブル行オブジェクト
        // IBaseTableRowGroup tableGroup;           //エンジン検索テーブル行グループオブジェクト
        //
        // for (int detailloop = 0; detailloop < engList.size(); detailloop++) {
        //
        //     //詳細行グループを取得
        //     //CWK2-0286SI4 修正開始
//      //       tableGroup = engSrchTable.getTableRowGroup(detailloop);
        //     tableGroup = getVisibleSrchTable().getTableRowGroup(detailloop);
        //     //CWK2-0286SI4 修正終了
        //     //詳細行グループが1行しかないので、0番目を指定して、詳細行を取得
        //     tableRow = tableGroup.getTableRow(0);
        //
        //     //選択チェックボックスオブジェクトを取得
        //     BaseCheckBox selectCheck = (BaseCheckBox)tableRow.getValueAt(SELECT_CHECK_ID_POSITION);
        //     //引数に合わせてチェックボックスを設定する
        //     selectCheck.setSelected(isSelected);
        //     //設定後のチェックボックスをセットしなおす
        //     tableRow.setValueAt(selectCheck, SELECT_CHECK_ID_POSITION);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] エンジン検索リストのうち監視解除エンジンリストに存在するデータを削除する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    engList  エンジン検索リスト
     * @param    cnclList 監視解除エンジンリスト
     * @return   処理後エンジン検索リスト
     */
    private List delCnclData(List engList, List cnclList) {
        // IV-V1-2-1 削除開始
        // List newEngList = new ArrayList();   //処理後エンジン検索リスト
        //
        // //エンジン検索テーブルを設定する
        // if (engList != null) {
        //     for (int engLoop = 0; engLoop < engList.size(); engLoop++) {
        //
        //         int delFlg = 0;
        //         SetupOtherCoAsstEngBO engBo = (SetupOtherCoAsstEngBO)(engList.get(engLoop));
        //
        //         if (cnclList != null) {
        //
        //             for (int cnclLoop = 0; cnclLoop < cnclList.size(); cnclLoop++) {
        //
        //                 SetupOtherCoAsstEngBO cnclBo = (SetupOtherCoAsstEngBO)(cnclList.get(cnclLoop));
        //                 if (engBo.getSotiId().equals(cnclBo.getSotiId())) {
        //                     delFlg = 1;
        //                     break;
        //                 }
        //             }
        //
        //             if (delFlg != 1) {
        //                 newEngList.add(engBo);
        //             }
        //
        //         } else {
        //             newEngList = engList;
        //         }
        //     }
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return newEngList;
        return null;
    }

    /**
     * <p>[概 要] エリア設定コンボボックスの値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  areaComboDetail  エリアコンボボックス詳細行
     */
    private void setAreaComboBoxItem(List areaComboDetail) {
        // IV-V1-2-1 削除開始
        // //エリアコンボボックスをクリアする
        // areaComboBox.removeAllItems();
        //
        // //エリアコンボボックスを活性化する
        // areaComboBox.setEnabled(true);
        // //県域,サービスセンタ,ビルを非活性にする
        // prefectureComboBox.setEnabled(false);
        // scComboBox.setEnabled(false);
        // bilComboBox.setEnabled(false);
        //
        // //1行目に表示する空行を設定
        // BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        // areaComboBox.addBaseComboBoxItem(comboItem1);
        // for (int i = 0; i < areaComboDetail.size(); i++) {
        //   //コンボボックスにセットするエリアを1件取得
        //   SetupOtherCoAsstEngBO detail = (SetupOtherCoAsstEngBO)areaComboDetail.get(i);
        //   //コンボボックスにエリアをセットする
        //   BaseComboBoxItem comboItem = new BaseComboBoxItem(detail.getSitenNm(), Integer.toString(detail.getSitenCd()));
        //
        //   areaComboBox.addBaseComboBoxItem(comboItem);
      // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 県域コンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    eigyoComboDetail  エリアコンボボックス詳細行
     */
    private void setPrefectureComboBoxItem(List eigyoComboDetail) {
        // IV-V1-2-1 削除開始
        // //県域コンボボックスをクリアする
        // prefectureComboBox.removeAllItems();
        // //県域コンボボックスを活性化する
        // prefectureComboBox.setEnabled(true);
        //
        // //1行目に表示する空行を設定
        // BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        // prefectureComboBox.addBaseComboBoxItem(comboItem1);
        // for (int i = 0; i < eigyoComboDetail.size(); i++) {
        //     //コンボボックスにセットするエリアを1件取得
        //     SetupOtherCoAsstEngBO detail = (SetupOtherCoAsstEngBO)eigyoComboDetail.get(i);
        //     //コンボボックスにエリアをセットする
        //     BaseComboBoxItem comboItem
        //         = new BaseComboBoxItem(detail.getPrefName(), Integer.toString(detail.getPrefCd()));
        //
        //     prefectureComboBox.addBaseComboBoxItem(comboItem);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サービスセンターコンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    scComboDetail サービスセンタコンボボックス詳細行
     */
    private void setScComboboxItem(List scComboDetail) {
        // IV-V1-2-1 削除開始
        // //サービスセンタコンボボックスをクリアする
        // scComboBox.removeAllItems();
        // //サービスセンタコンボボックスを活性化にする
        // scComboBox.setEnabled(true);
        //
        // //1行目に表示する空行を設定
        // BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        // scComboBox.addBaseComboBoxItem(comboItem1);
        // for (int i = 0; i < scComboDetail.size(); i++) {
        //     //コンボボックスにセットするエリアを1件取得
        //     SetupOtherCoAsstEngBO detail = (SetupOtherCoAsstEngBO)scComboDetail.get(i);
        //     //コンボボックスにエリアをセットする
        //     BaseComboBoxItem comboItem
        //         = new BaseComboBoxItem(detail.getScNm(), Integer.toString(detail.getScCd()));
        //
        //     scComboBox.addBaseComboBoxItem(comboItem);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビルコンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bilComboDetail ビルコンボボックス詳細行
     */
    private void setBilComboboxItem(List bilComboDetail) {
        // IV-V1-2-1 削除開始
        // //ビルコンボボックスをクリアする
        // bilComboBox.removeAllItems();
        // //ビルコンボボックスを活性化する
        // bilComboBox.setEnabled(true);
        //
        // //はじめに表示する空行を設定
        // BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        // bilComboBox.addBaseComboBoxItem(comboItem1);
        // for (int i = 0; i < bilComboDetail.size(); i++) {
        //     //コンボボックスにセットするエリアを1件取得
        //     SetupOtherCoAsstEngBO detail = (SetupOtherCoAsstEngBO)bilComboDetail.get(i);
        //     //コンボボックスにエリアをセットする
        //     BaseComboBoxItem comboItem
        //         = new BaseComboBoxItem(detail.getBillNm(), detail.getBillId());
        //     bilComboBox.addBaseComboBoxItem(comboItem);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newParam パラメータ
     */
    public void setParameter(TermManageCP newParam) {
        // IV-V1-2-1 削除開始
        // if (parentFrame == null) {
        //   parentFrame = newParam.getFrame();
        //
        //   // 配信接続要求機能に画面オブジェクトを登録
        //   PublishingConnect.getInstance().addDispMonitorSetupSttnCustTermChildCL(this);
        // }
        // param = newParam;
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
        // //CWK2-0033FC 修正開始
        // //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        // if (nowFirstOpen && isWindowClose) {
        //     closeActionPerformed();
        // }
        // //CWK2-0033FC 修正終了
        // if (answer == DialogConstants.OK_OPTION
        //         && dialogProcessKind != null
        //         && dialogProcessKind.equalsIgnoreCase("init")) {
        //     //解除エンジン未確認通知
        //     return;
        //
        // } else if (answer == DialogConstants.OK_OPTION) {
        //     //その他エラー画面
        //     return;
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンパレータインナクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $  </p>
     * @author 平田 幸士
     * @author 2026/03/23 彭 淮靖 IV-V1-2-1 削除
     */
    // IV-V1-2-1 削除行
    // protected final class DataCompare implements Comparator {

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param     o1  比較対象の行
         * @param     o2  追加行
         * @return    減算結果
         */
        // IV-V1-2-1 削除開始
        // public int compare(Object o1, Object o2) {
        //
        //     String compSt1 = null;
        //     String compSt2 = null;
        //
        //     long comp1L;
        //     long comp2L;
        //
        //     //ブロック支店CDを比較
        //     int comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(10).toString());
        //     int comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(10).toString());
        //     int result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //     //ブロック支店CDが同じときは県域支店CDで比較
        //     comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(11).toString());
        //     comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(11).toString());
        //     result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //県域支店CDが同じときはサービスセンタCDで比較
        //     comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(12).toString());
        //     comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(12).toString());
        //     result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //サービスセンタCDが同じときはビルIDで比較
        //     compSt1 = ((BaseTableRowGroup)o1).getTableRow(0).getValueAt(13).toString().trim();
        //     compSt2 = ((BaseTableRowGroup)o2).getTableRow(0).getValueAt(13).toString().trim();
        //     result = compSt1.compareTo(compSt2);
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //ビルIDが同じときはフロアCDで比較
        //     comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(14).toString());
        //     comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(14).toString());
        //     result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //フロアCDが同じときは機器品名CDで比較
        //     comp1L = Long.parseLong(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(15).toString());
        //     comp2L = Long.parseLong(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(15).toString());
        //
        //     result = comp1L >= comp2L ? (comp1L != comp2L ? 1 : 0) : -1;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //機器品名CDが同じときは号器で比較
        //     comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(8).toString());
        //     comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(8).toString());
        //     result = compSt1.compareTo(compSt2);
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     return result;
        // }
    // }
        // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] Listのデータのコンパレータインナクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $  </p>
     * @author 八木橋 学
     * @author 2026/03/23 彭 淮靖 IV-V1-2-1 削除
     */
    // IV-V1-2-1 削除行
    // protected class DataListCompare implements Comparator {

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param     o1  比較対象の行
         * @param     o2  追加行
         * @return    int 減算結果
         */
        // IV-V1-2-1 削除開始
        // public int compare(Object o1, Object o2) {
        //
        //     String compSt1 = null;
        //     String compSt2 = null;
        //
        //     long comp1L;
        //     long comp2L;
        //
        //     //ブロック支店CDを比較
        //     int comp1 = ((SetupOtherCoAsstEngBO)o1).getSitenCd();
        //     int comp2 = ((SetupOtherCoAsstEngBO)o2).getSitenCd();
        //     int result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //     //ブロック支店が同じときは県域支店のコードで比較
        //     comp1 = ((SetupOtherCoAsstEngBO)o1).getPrefCd();
        //     comp2 = ((SetupOtherCoAsstEngBO)o2).getPrefCd();
        //     result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //県域支店が同じときはサービスセンタのコードで比較
        //     comp1 = ((SetupOtherCoAsstEngBO)o1).getScCd();
        //     comp2 = ((SetupOtherCoAsstEngBO)o2).getScCd();
        //     result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //サービスセンタが同じときはビルIDで比較
        //     compSt1 = ((SetupOtherCoAsstEngBO)o1).getBillId();
        //     compSt2 = ((SetupOtherCoAsstEngBO)o2).getBillId();
        //     result = compSt1.compareTo(compSt2);
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //ビルIDが同じときはフロアCDで比較
        //     comp1 = ((SetupOtherCoAsstEngBO)o1).getFloorCd();
        //     comp2 = ((SetupOtherCoAsstEngBO)o2).getFloorCd();
        //     result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //フロアCDが同じときは機器品名CDで比較
        //     comp1L = ((SetupOtherCoAsstEngBO)o1).getKikiCd();
        //     comp2L = ((SetupOtherCoAsstEngBO)o2).getKikiCd();
        //     result = comp1L >= comp2L ? ((int) (comp1L != comp2L ? 1 : 0)) : -1;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //機器品名CDが同じときは号器で比較
        //     comp1 = ((SetupOtherCoAsstEngBO)o1).getGoki();
        //     comp2 = ((SetupOtherCoAsstEngBO)o2).getGoki();
        //     result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     return result;
        // }
    // }
        // IV-V1-2-1 削除終了
}

/*
 * $Log: SetupOtherCoAsstEngCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
