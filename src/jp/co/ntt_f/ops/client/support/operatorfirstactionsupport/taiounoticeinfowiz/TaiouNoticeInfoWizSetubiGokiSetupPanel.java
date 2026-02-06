package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseScrollPane;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.SingleKanaNoinputPlainDocument;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.OperatorfirstactionsupportTable;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.AbstractTaiouNoticeInfoWizCL;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.IGetSecondReqMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComFloorComboBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSetubiGokiListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSotignComboBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSotisbtComboBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
/**
 * <p>[概 要] 設備・号器の特定画面のパネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/03 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/27 CW32-0410 SI修正。</p>
 * <p>[履 歴] 2008/04/08 CW32-0456 SI修正。</p>
 * <p>[履 歴] 2008/04/14 CW32-0475 SI修正。</p>
 * <p>[履 歴] 2008/04/23 CW32-0482 SI修正。</p>
 * <p>[履 歴] 2008/05/14 CW32-0482 SI修正(2)</p>
 * <p>[履 歴] 2008/05/14 CW32-0507 SI修正</p>
 * <p>[履 歴] 2008/05/20 CW32-0511 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/03 尹 星晋 初版
 * @author 2008/03/27 尹 星晋 CW32-0410 SI修正
 * @author 2008/04/08 胡 佳平 CW32-0456 SI修正
 * @author 2008/04/14 胡 佳平 CW32-0475 SI修正
 * @author 2008/04/23 胡 佳平 CW32-0482 SI修正
 * @author 2008/05/14 富永 賢士 CW32-0482 SI修正(2)
 * @author 2008/05/14 富永 賢士 CW32-0507 SI修正
 * @author 2008/05/20 阿部 雄太 CW32-0511 SI修正
 */
public class TaiouNoticeInfoWizSetubiGokiSetupPanel extends AbstractWizPanel implements IGetSecondReqMessage {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizSetubiGokiSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020107";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "設備・号器の特定";
    /**
    * フロアのラベルです。
    */
    private BaseLabel floorLabel = null;
    /**
     * フロアのコンボボックスです。
     */
    private BaseComboBox floorComboBox = null;
    /**
     * 設備群のラベルです。
     */
    private BaseLabel sotignLabel = null;
    /**
     * 設備群のコンボボックスです。
     */
    private BaseComboBox sotignComboBox = null;
    /**
     * 設備種別群のラベルです。
     */
    private BaseLabel sothisbtLabel = null;
    /**
     * 設備種別群のコンボボックスです。
     */
    private BaseComboBox sothisbtComboBoxK = null;
    /**
     * 設備絞込みのテキストフィールドです。
     */
    private BaseTextField sotiTextField = null;
    /**
     * フィルタのボタンです。
     */
    private BaseButton filterButton = null;
    /**
     * 設備・号器のテキストフィールドです。
     */
    private BaseTextField setubiGokiTextFiled = null;
    /**
     * 設備号器のテーブルです。
     */
    private OperatorfirstactionsupportTable setsubigoukiTable = null;
    /**
     * 設備号器のscrollパネルです。
     */
    private BaseScrollPane setsubigoukiScrollPane = null;
    /**
     * 設備・号器一覧リストです。
     */
    private List setubiGokiList = null;
    /**
     * 絞り込み後ビル一覧リスト
     */
    private List shiborisetubiGokiList = null;
    /**
     *  選択設備・号器の情報です。
     */
    private OpeFstActSptComSetubiGokiListBO setubiGokiListBO = null;
    /**
     * 初期表示flagです。
     */
    protected boolean initFlg = true;
    /**
     * 現用チェックflagです。
     */
    protected boolean genyoFlg = true;
    // CW32-0475 SI修正開始
    // 変数名をbefore***からlistGet***に修正
    ///**
    // * 変更前ビルIDです。
    // */
    // private String beforeBillId = null;
    ///**
    // * 変更前資産管理会社ＣＤです。
    // */
    // private int beforeSisnkaiCd = NullValueConstants.INT_NULL;
    /**
     * コンボ・一覧取得したビルIDです。
     */
    private String listGetBillId = null;
    /**
     * コンボ・一覧取得した設備資産管理会社ＣＤです。
     */
    private int listGetSisnkaiSotCd = NullValueConstants.INT_NULL;
    // CW32-0475 SI修正終了
    /**
     * コンボ・一覧リスト取得要求BO作成
     */
    OpeFstActSptComComboListGetReqBO listGetReqBO = null;
    // CW32-0456 SI追加開始
    /**
     * 選択した監視装置ＩＤ
     */
    String selectedSotiId = null;
    // CW32-0456 SI追加終了

    // CW32-0482 SI(2)追加開始
    /**
     * コンボ変更イベント破棄フラグ
     */
    boolean comboChangeEventNotUseFlg = false;
    // CW32-0482 SI(2)追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL 対応分類・アラーム作成ウィザード画面
     */
    public TaiouNoticeInfoWizSetubiGokiSetupPanel(AbstractTaiouNoticeInfoWizCL newWizCL) {
        super(newWizCL);
        initPanel();
    }
    /**
     * <p>[概 要] 画面実装を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initPanel() {

        this.setBounds(200, 40, 817, 370);
        this.setLayout(null);
        this.add(getFloorLabel(), null);
        this.add(getFloorComboBox(), null);
        this.add(getSotignLabel(), null);
        this.add(getSotignComboBox(), null);
        BaseLabel temp = new BaseLabel("ここでのフロア・設備群・設備種別群は設備・号器を選択しやすくする為の絞込み情報です");
        temp.setBounds(10, 10, 700, 20);
        this.add(temp, null);
        this.add(getSothisbtLabel(), null);
        this.add(getSothisbtComboBox(), null);
        temp = new BaseLabel("設備絞込み文字：");
        temp.setBounds(10, 110, 98, 20);
        this.add(temp, null);
        this.add(getSotiTextField(), null);
        this.add(getFilterButton(), null);
        this.add(getSetsubigoukiScrollPane(), null);
        temp = new BaseLabel("設備・号器 (必須)：");
        temp.setBounds(10, 335, 123, 20);
        this.add(temp, null);
        this.add(getSetubiGokiTextFiled(), null);

    }
    /**
     * <p>[概 要] フロアのラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアのラベル
     */
    private BaseLabel getFloorLabel() {
        if (floorLabel == null) {
            floorLabel = new BaseLabel("フロア：");
            floorLabel.setBounds(10, 35, 60, 20);
        }
        return floorLabel;
    }
    /**
     * <p>[概 要] フロアのコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアのコンボボックス
     */
    private BaseComboBox getFloorComboBox() {
        if (floorComboBox == null) {
            floorComboBox = new BaseComboBox();
            floorComboBox.setBounds(126, 35, 90, 20);
            floorComboBox.setMaximumRowCount(20);
        }
        return floorComboBox;
    }
    /**
     * <p>[概 要] 設備群のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群のラベル
     */
    private BaseLabel getSotignLabel() {
        if (sotignLabel == null) {
            sotignLabel = new BaseLabel("設備群：");
            sotignLabel.setBounds(10, 60, 60, 20);
        }
        return sotignLabel;
    }
    /**
     * <p>[概 要] 設備群のコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群のコンボボックス
     */
    private BaseComboBox getSotignComboBox() {
        if (sotignComboBox == null) {
            sotignComboBox = new BaseComboBox();
            sotignComboBox.setBounds(126, 60, 175, 20);
            sotignComboBox.setMaximumRowCount(20);
            //画面持ち回りデータからコンボリストを取得
            setSotignList(getTaiouSysAlmWizCLBO().getSotignComboList());
        }
        return sotignComboBox;
    }
    /**
     * <p>[概 要] 設備種別群のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種別群のラベル
     */
    private BaseLabel getSothisbtLabel() {
        if (sothisbtLabel == null) {
            sothisbtLabel = new BaseLabel("設備種別群：");
            sothisbtLabel.setBounds(10, 85, 75, 20);

        }
        return sothisbtLabel;
    }
    /**
     * <p>[概 要] 設備種別群のコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種別群のコンボボックス
     */
    private BaseComboBox getSothisbtComboBox() {
        if (sothisbtComboBoxK == null) {
            sothisbtComboBoxK = new BaseComboBox();
            sothisbtComboBoxK.setBounds(126, 85, 320, 20);
            sothisbtComboBoxK.setEnabled(false);
            sothisbtComboBoxK.setMaximumRowCount(20);
            //画面持ち回りデータからコンボリストを取得
            setSotisbtList(getTaiouSysAlmWizCLBO().getSotisbtComboList());
        }
        return sothisbtComboBoxK;
    }
    /**
     * <p>[概 要] 設備絞込みのテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備絞込みのテキストフィールド
     */
    private BaseTextField getSotiTextField() {
        if (sotiTextField == null) {
            sotiTextField = new BaseTextField();
            sotiTextField.setBounds(126, 110, 369, 20);
            sotiTextField.setLimitLen(60, false);
            sotiTextField.setDocument(new SingleKanaNoinputPlainDocument(60, false));
        }
        return sotiTextField;
    }
    /**
     * <p>[概 要] フィルタのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタのボタンです。
     */
    private BaseButton getFilterButton() {
        if (filterButton == null) {
            filterButton = new BaseButton("フィルタ");
            filterButton.setBounds(500, 108, 110, 25);
            filterButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    executeFilterSoti();
                }
            });
        }
        return filterButton;
    }
    /**
     * <p>[概 要] フィルタのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Component フィルタのボタン
     */
    private BaseScrollPane getSetsubigoukiScrollPane() {
        if (setsubigoukiScrollPane == null) {
            setsubigoukiScrollPane = new BaseScrollPane();
            setsubigoukiScrollPane.setBounds(10, 140, 422, 183);
            setsubigoukiScrollPane.setViewportView(getSetubigoukiTable());
            setsubigoukiScrollPane.getViewport().setBackground(ScreenColorConstants.BACK_TABLE_AREA);
            setsubigoukiScrollPane.setBackground(BaseColorConstants.BACK_WIDGETS);
            setsubigoukiScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            setsubigoukiScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        }
        return setsubigoukiScrollPane;
    }
    /**
     * <p>[概 要] 設備号器のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備号器のテキストフィールド;
     */
    private BaseTextField getSetubiGokiTextFiled() {
        if (setubiGokiTextFiled == null) {
            setubiGokiTextFiled = new BaseTextField();
            // CW32-0410SI修正開始
            //setubiGokiTextFiled.setBounds(126, 335, 400, 20);
            setubiGokiTextFiled.setBounds(126, 335, 405, 20);
            // CW32-0410SI修正終了
            setubiGokiTextFiled.setLimitLen(66, false);
            setubiGokiTextFiled.setEditable(false);
        }
        return setubiGokiTextFiled;
    }
    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
        //chkFlgです。
        boolean chkFlg = true;
        // 設備号器
        String setsubigouki;

        // 設備号器
        setsubigouki = getSetubiGokiTextFiled().getText();
        if (setsubigouki.length() == 0 || !genyoFlg) {
            chkFlg = false;
        }

        //「次へ」設定
        if (chkFlg) {
            wizCL.enableNextButton();
        } else {
            wizCL.disableNextButton();
        }
        //「戻る」は選択可能を設定
        wizCL.enablePreviewButton();
        //「登録」は選択不可能設定
        wizCL.disableRegisterButton();
    }
    /**
     * <p>[概 要] 設備号器のテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable 設備号器のテーブル
     */
    private OperatorfirstactionsupportTable getSetubigoukiTable() {
        if (setsubigoukiTable == null) {
            String[] columnNames = {"設備・号器"};
            DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

            setsubigoukiTable = new OperatorfirstactionsupportTable(tableModel);
            TableColumnModel tcm = setsubigoukiTable.getColumnModel();
            tcm.getColumn(0).setMinWidth(405);
            tcm.getColumn(0).setMaxWidth(405);

            setsubigoukiTable.setFocusable(true);

            // テーブルのモデル取得
            ListSelectionModel setsubigoukiListSelectionModel = setsubigoukiTable.getSelectionModel();
            SetsubigoukiSelectionListener listener = new SetsubigoukiSelectionListener();
            //モデルの内容変更事件追加
            setsubigoukiListSelectionModel.addListSelectionListener(listener);

        }
        return setsubigoukiTable;
    }
    /**
     * <p>[概 要] フォーカス移動順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFocusControl() {

        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        order = new BaseFocusTraversalPolicy();
        // 「フロアコンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(floorComboBox);
        // 「設備群コンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sotignComboBox);
        // 「設備種別群コンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sothisbtComboBoxK);
        // 「設備名絞込み入力フィールド」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sotiTextField);
        // 「【フィルタ】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(filterButton);
        // 「設備・号器スプレッドシート」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(setsubigoukiTable);
        //「【キャンセル】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getCancelButton());
        // 「【戻る】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getPreviewButton());
        // 「【次へ】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getNextButton());
        // 「【登録】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getRegisterButton());

        wizCL.setFocusTraversalPolicy(order);

        //画面初期フォーカス設定
        floorComboBox.requestFocus();
    }
    /**
     * <p>[概 要]オペレータ初動サポート一覧（新規）以外の場合に画面内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     private void initGamenData() {
         //設備号器名称を設定
         if (!genyoFlg && getTaiouSysAlmWizCLBO().getSotNm() != null) {
             String dispSetubi = getTaiouSysAlmWizCLBO().getSotNm();
             dispSetubi = StringUtil.rightPadding(
                     dispSetubi, PaddingCharConstants.PADDING_CHAR, 62);
             int goki = getTaiouSysAlmWizCLBO().getGoKi();
             String dispGoki = null;
             if (goki < 10) {
                 dispGoki = "   " + String.valueOf(goki);
             } else if (goki < 100) {
                 dispGoki = PaddingCharConstants.DOUBLE_PADDING_CHAR + String.valueOf(goki);
             } else if (goki < 1000) {
                 dispGoki = PaddingCharConstants.PADDING_CHAR + String.valueOf(goki);
             } else {
                 dispGoki = String.valueOf(goki);
             }
             getSetubiGokiTextFiled().setText(dispSetubi + dispGoki);
             // CW32-0456 SI追加開始
             // 設備・号器の表示時に画面持ち回りデータの監視装置IDを選択した監視装置IDに保持
             selectedSotiId = getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw();
             // CW32-0456 SI追加終了
         }

         //検索用インデックス
         int index = 0;
         //フロアコンボボックスを設定
         if (getTaiouSysAlmWizCLBO().getFloorCd() != 0 && getTaiouSysAlmWizCLBO().getFloorNm() != null) {
             String flooroCd = String.valueOf(getTaiouSysAlmWizCLBO().getFloorCd());
             index = 0;
             for (int i = 0; i < getFloorComboBox().getItemCount(); i++) {
                 if (flooroCd.equals(getFloorComboBox().getBaseComboBoxItemAt(i).getCode())) {
                     index = i;
                     break;
                 }
             }
             getFloorComboBox().setSelectedIndex(index);
             //フィルタを実行
             executeFilterSoti();

             //テーブルに選択状態を設定
             if (genyoFlg) {
                 index = -1;
                 for (int i = 0; i < shiborisetubiGokiList.size(); i++) {
                     OpeFstActSptComSetubiGokiListBO setubiBO
                                 = (OpeFstActSptComSetubiGokiListBO) shiborisetubiGokiList.get(i);
                      if (getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw().equals(setubiBO.getSotiID())) {
                          index = i;
                          break;
                      }
                  }
                  getSetubigoukiTable().getSelectionModel().setSelectionInterval(index, index);
             }
         }
     }
    /**
     * <p>[概 要] 「設備・号器」画面に遷移することにより起動されます。現用チェックを要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void callRequest() {

        //対応分類作成ウィザード要求BOです.
        TaiouNoticeInfoWizReqBO taiouSysAlmWizReqBO = new TaiouNoticeInfoWizReqBO();

        //起動元種別
        taiouSysAlmWizReqBO.setStartUpSbt(getTaiouSysAlmWizCLBO().getStartUpSbt());

        //要求種別
        taiouSysAlmWizReqBO.setReqSbt(TaiouNoticeInfoWizReqBO.REQSBT_GENYOCHK); //4：現用チェック

        //チェック種別
        taiouSysAlmWizReqBO.setChkSbt(TaiouNoticeInfoWizReqBO.CHKSBT_SOTI); //3：装置を設定

        //選択ＯＰＣ
        taiouSysAlmWizReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        taiouSysAlmWizReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        //監視装置ＩＤ（ウィザード条件設定）
        taiouSysAlmWizReqBO.getKeyData().setSotiIdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw());

        taiouSysAlmWizReqBO.setMessageId("BM0201");

        sendMessage(this, taiouSysAlmWizReqBO);
    }
    /**
     * <p>[概 要] 現用チェックが終わってからサーバにコンボ・一覧リストを要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage　コピーの基になるメッセージ
     * @return listGetReqBO コンボ・一覧リスト取得要求BO
     */
    public OpeFstActSptComComboListGetReqBO getSecondReqMessage(AbstractCsMessage newResMessage) {

        TaiouNoticeInfoWizResBO resBO = (TaiouNoticeInfoWizResBO) newResMessage;

        //設置フロアＣＤ
        getTaiouSysAlmWizCLBO().setFloorCd(resBO.getFloorCd());
        //設置フロア名称
        getTaiouSysAlmWizCLBO().setFloorNm(resBO.getFloorNm());
        //監視装置名称（共有+固有）
        getTaiouSysAlmWizCLBO().setSotNm(resBO.getSotNm());
        //号器
        getTaiouSysAlmWizCLBO().setGoKi(resBO.getGoki());

        // コンボ・一覧リスト取得要求BO作成
        listGetReqBO = new OpeFstActSptComComboListGetReqBO();

        // 要求種別   ３：コンボ＋一覧リスト取得を設定
        listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET);

        // CW32-0507 SI修正開始
        //// コンボリスト種別 ３：フロアコンボリスト
        //int []comboSbtList = new int[1];
        //comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR;
        int []comboSbtList;
        // 画面持ち回りデータの設備群CDがALL9(未設定)の場合
        if (getTaiouSysAlmWizCLBO().getSelectSotignCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            // コンボリスト種別 ３：フロアコンボリストを設定
            comboSbtList = new int[1];
            comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR;
        //  画面持ち回りデータの設備群CDが設定済の場合
        } else {
            // コンボリスト種別 ３：フロアコンボリスト、５：設備種別群コンボリストを設定
            comboSbtList = new int[2];
            comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR;
            comboSbtList[1] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT;
            // 装置群CD
            listGetReqBO.setSotignCd(getTaiouSysAlmWizCLBO().getSelectSotignCd());
        }
        // CW32-0507 SI修正終了

        // コンボ種別を設定
        listGetReqBO.setComboSbt(comboSbtList);

        //一覧リスト種別    ２：設備・号器一覧リスト
        int []listSbt = new int[1];
        listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_SETUBIGOKI;
        listGetReqBO.setListSbt(listSbt);

        //選択OPC
        listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        //個別監視/基本監視区別
        listGetReqBO.setKansiFlg(getTaiouSysAlmWizCLBO().getKansiFlg());

        //装置資産管理会社ＣＤ(ウィザード条件設定）
        listGetReqBO.getKeyEnData().setSisnkaiSotCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiSotCdw());

        //ビルID
        String billid = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw());
        listGetReqBO.setBillId(billid);

        // DB処理
        listGetReqBO.setMessageId("BM0203");

        return listGetReqBO;

    }
    /**
     * <p>[概 要] フロアコンボリストコンボリストと設備・号器一覧リストを取得</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getFloorNSetubiList() {

        // コンボ・一覧リスト取得要求BO作成
        listGetReqBO = new OpeFstActSptComComboListGetReqBO();

        // 要求種別   ３：コンボ＋一覧リスト取得を設定
        listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET);

        // CW32-0507 SI修正開始
        //// コンボリスト種別 ３：フロアコンボリスト
        //int []comboSbtList = new int[1];
        //comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR;
        int []comboSbtList;
        // 画面持ち回りデータの設備群CDがALL9(未設定)の場合
        if (getTaiouSysAlmWizCLBO().getSelectSotignCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            // コンボリスト種別 ３：フロアコンボリストを設定
            comboSbtList = new int[1];
            comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR;
        //  画面持ち回りデータの設備群CDが設定済の場合
        } else {
            // コンボリスト種別 ３：フロアコンボリスト、５：設備種別群コンボリストを設定
            comboSbtList = new int[2];
            comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR;
            comboSbtList[1] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT;
            // 装置群CD
            listGetReqBO.setSotignCd(getTaiouSysAlmWizCLBO().getSelectSotignCd());
        }
        // CW32-0507 SI修正終了

        // コンボ種別を設定
        listGetReqBO.setComboSbt(comboSbtList);

        //一覧リスト種別    ２：設備・号器一覧リスト
        int []listSbt = new int[1];
        listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_SETUBIGOKI;
        listGetReqBO.setListSbt(listSbt);

        //選択OPC
        listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        //個別監視/基本監視区別
        listGetReqBO.setKansiFlg(getTaiouSysAlmWizCLBO().getKansiFlg());

        //装置資産管理会社ＣＤ(ウィザード条件設定）
        listGetReqBO.getKeyEnData().setSisnkaiSotCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiSotCdw());

        //ビルID
        String billid = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw());
        listGetReqBO.setBillId(billid);

        // DB処理
        listGetReqBO.setMessageId("BM0203");
        sendMessage(listGetReqBO);

    }
    /**
     * <p>[概 要] 装置群・装置群種別群を設定します。</p>
     * <p>[詳 細] 持ち回りデータに装置群・装置群種別群の情報がある場合行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setSotignSbtgn() {
        //装置群を設定
        String sotign = String.valueOf(getTaiouSysAlmWizCLBO().getSelectSotignCd());
        String sbtgn = String.valueOf(getTaiouSysAlmWizCLBO().getSelectSotisbtCd());

        int index = 0;

        //装置群のコンボボックスを設定
        for (int i = 0; i < getSotignComboBox().getItemCount(); i++) {
            if (sotign.equals(getSotignComboBox().getBaseComboBoxItemAt(i).getCode())) {
                index = i;
                break;
            }
        }
        getSotignComboBox().setSelectedIndex(index);
        if (index == 0) {
            getSothisbtComboBox().setEnabled(false);
        } else {
            getSothisbtComboBox().setEnabled(true);
        }

        index = 0;
        for (int i = 0; i < getSothisbtComboBox().getItemCount(); i++) {
            if (sbtgn.equals(getSothisbtComboBox().getBaseComboBoxItemAt(i).getCode())) {
                index = i;
                break;
            }
        }
        getSothisbtComboBox().setSelectedIndex(index);
    }
    /**
     * <p>[概 要] フロアのコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorList フロアのコンボボックス
     */
    private void setFloorList(List newFloorList) {
        //コンボの内容
        Vector comVector = new Vector();
        //コンボボックスアイテム
        BaseComboBoxItem item = null;
        // フロアＣＤです。
        String floorCd = null;
        // フロア名称です。
        String floorNm = null;
        //コンボボックスのモデルです。
        ComboBoxModel cbm = null;
        //先頭に空白行
        item = new BaseComboBoxItem("", "0");
        comVector.add(item);

        for (int i = 0; i < newFloorList.size(); i++) {
            OpeFstActSptComFloorComboBO comboBO = (OpeFstActSptComFloorComboBO) newFloorList
                    .get(i);
            floorCd = String.valueOf(comboBO.getFloorCd());
            floorNm = comboBO.getFloorNm();
            item = new BaseComboBoxItem(floorNm, floorCd);
            comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        getFloorComboBox().setModel(cbm);

        // CW32-0482 SI(2)削除開始
        //int index = 0;
        //String sbtgn = String.valueOf(getTaiouSysAlmWizCLBO().getSelectSotisbtCd());
        ////画面持ち回りデータからコンボリストを取得
        //setSotisbtList(getTaiouSysAlmWizCLBO().getSotisbtComboList());
        //
        //if (getSotignComboBox().getSelectedCode() != null) {
        //
        //    //装置種別群のコンボボックスを設定
        //    for (int i = 0; i < getSothisbtComboBox().getItemCount(); i++) {
        //        if (sbtgn.equals(getSothisbtComboBox().getBaseComboBoxItemAt(i).getCode())) {
        //           index = i;
        //           break;
        //        }
        //    }
        //    getSothisbtComboBox().setSelectedIndex(index);
        //} else {
        //    getSothisbtComboBox().setEnabled(false);
        //}
        // CW32-0482 SI(2)削除終了

        SetsubigoukiListDataListener listener = new SetsubigoukiListDataListener();
        cbm.addListDataListener(listener);
    }
    /**
     * <p>[概 要] 設備群のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorList 設備群のコンボボックス
     */
    private void setSotignList(List newFloorList) {
        //コンボの内容
        Vector comVector = new Vector();
        //コンボボックスアイテム
        BaseComboBoxItem item = null;
         // 装置群ＣＤです。
        String sotignCD = null;
         // 装置群名称です。
        String sotignNm = null;
        // コンボボックスのモデルです。
        ComboBoxModel cbm = null;
        //先頭に空白行
        item = new BaseComboBoxItem("", null);
        comVector.add(item);
        for (int i = 0; i < newFloorList.size(); i++) {
            OpeFstActSptComSotignComboBO comboBO = (OpeFstActSptComSotignComboBO) newFloorList
                    .get(i);
            sotignCD = String.valueOf(comboBO.getSotignCD());
            sotignNm = comboBO.getSotignNm();
            item = new BaseComboBoxItem(sotignNm, sotignCD);
            comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        getSotignComboBox().setModel(cbm);

        SetsubigoukiListDataListener listener = new SetsubigoukiListDataListener();
        cbm.addListDataListener(listener);
    }
    /**
     * <p>[概 要] 設備種別群のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtList 設備種別群のコンボボックス
     */
    private void setSotisbtList(List newSotisbtList) {
        //コンボの内容
        Vector comVector = new Vector();
        //コンボボックスアイテム
        BaseComboBoxItem item = null;
        // 装置種別群ＣＤです。
        String sotisbtCD;
         // 装置種別群名称です。
        String sotisbtNm;
        // コンボボックスのモデルです。
        ComboBoxModel cbm = null;
        // 先頭に空白行
        item = new BaseComboBoxItem("", null);
        comVector.add(item);

        // CW32-0482(2),CW32-0507 SI修正開始
        // for (int i = 0; i < newSotisbtList.size(); i++) {
        for (int i = 0; newSotisbtList != null && i < newSotisbtList.size(); i++) {
        // CW32-0482(2),CW32-0507 SI修正終了
            OpeFstActSptComSotisbtComboBO comboBO = (OpeFstActSptComSotisbtComboBO) newSotisbtList
                    .get(i);
            sotisbtCD = String.valueOf(comboBO.getSotisbtCd());
            sotisbtNm = comboBO.getSotisbtNm();
            item = new BaseComboBoxItem(sotisbtNm, sotisbtCD);
            comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        getSothisbtComboBox().setModel(cbm);

        int index = 0;
        String sbtgn = String.valueOf(getTaiouSysAlmWizCLBO().getSelectSotisbtCd());

        if (getSotignComboBox() != null) {

            //装置種別群のコンボボックスを設定
            for (int i = 0; i < getSothisbtComboBox().getItemCount(); i++) {
                if (sbtgn.equals(getSothisbtComboBox().getBaseComboBoxItemAt(i).getCode())) {
                   index = i;
                   break;
                }
            }
            getSothisbtComboBox().setSelectedIndex(index);
        } else {
            getSothisbtComboBox().setSelectedIndex(index);
            getSothisbtComboBox().setEnabled(false);
        }

        SetsubigoukiListDataListener listener = new SetsubigoukiListDataListener();
        cbm.addListDataListener(listener);
    }
    /**
     * <p>[概 要]  設備・号器一覧のテーブルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiGokiList  設備・号器一覧リスト
     */
    private void setSetubiGokiList(List newSetubiGokiList) {
        getSetubigoukiTable().delAllValue();
        DefaultTableModel tableModel = (DefaultTableModel) getSetubigoukiTable().getModel();
        for (int i = 0; i < newSetubiGokiList.size(); i++) {
            StringBuffer setubiGoki = new StringBuffer();
            OpeFstActSptComSetubiGokiListBO setubiGokiBO = (OpeFstActSptComSetubiGokiListBO) newSetubiGokiList
                    .get(i);
            setubiGoki.append(setubiGokiBO.getDispSetubiGoki());
            Vector row = new Vector();
            row.add(setubiGoki.toString());
            tableModel.addRow(row);
        }
        tableModel.fireTableDataChanged();
        setubiGokiList = newSetubiGokiList;
        shiborisetubiGokiList = newSetubiGokiList;

        //CW32-0511 SI削除開始
        //if (getTaiouSysAlmWizCLBO().getTaioualmBO().getSotignCdw()
        //        != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
        //CW32-0511 SI削除終了
            executeFilterSoti();
        //CW32-0511 SI削除開始
        //}
        //CW32-0511 SI変更終了
    }
    /**
     * <p>[概 要] テーブルの内容をフィルタします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void executeFilterSoti() {
        //砂時計表示start
        startProcessData();

        //設備絞り込みのテキストフィールドの内容取得
        String fiterString = getSotiTextField().getText();
        //フロアＣＤ
        int floor = 0;
        //フロアＣＤ選択フラグ
        boolean floorFlg = true;
        //設備群ＣＤ
        int setsubigun = 0;
        //設備群ＣＤ選択フラグ
        boolean setsubigunFlg = true;
        //設備種別群ＣＤ
        int subibetsugun = 0;
        //設備種別群ＣＤ選択フラグ
        boolean subibetsugunFlg = true;

        //半角スペースを削除し
        fiterString = fiterString.replaceAll(" ", "");
        //全角スペースを削除し
        fiterString = fiterString.replaceAll("　", "");
        //アルファベット小文字を大文字に、英数字半角を全角に変換
        fiterString = StringUtil.toFullWidthChar(fiterString);

        //フロアＣＤを取得
        if ("".equals(getFloorComboBox().getSelectedItem().toString())) {
            floorFlg = false;
        } else {
            floor = Integer.parseInt(getFloorComboBox().getSelectedCode());
        }
        //設備群ＣＤを取得
        if ("".equals(getSotignComboBox().getSelectedItem().toString())) {
            setsubigunFlg = false;
        } else {
            setsubigun = Integer.parseInt(getSotignComboBox().getSelectedCode());
        }
        //設備種別群ＣＤを取得
        if ("".equals(getSothisbtComboBox().getSelectedItem().toString())) {
            subibetsugunFlg = false;
        } else {
            subibetsugun = Integer.parseInt(getSothisbtComboBox().getSelectedCode());
        }
        ArrayList newSetubiGokiList = new ArrayList();

        getSetubigoukiTable().delAllValue();
        DefaultTableModel tableModel = (DefaultTableModel) getSetubigoukiTable().getModel();

        for (int i = 0; i < setubiGokiList.size(); i++) {
            OpeFstActSptComSetubiGokiListBO setubiGokiBO
                        = (OpeFstActSptComSetubiGokiListBO) setubiGokiList.get(i);

            StringBuffer setubiGoki = new StringBuffer();

            if (!floorFlg || floor == setubiGokiBO.getFloorCd()) {
                if (!setsubigunFlg || setsubigun == setubiGokiBO.getSotignCd()) {
                    if (!subibetsugunFlg || subibetsugun == setubiGokiBO.getSotisbtCd()) {
                        if (fiterString.length() == 0) {
                            newSetubiGokiList.add(setubiGokiBO);
                            setubiGoki.append(setubiGokiBO.getDispSetubiGoki());
                            Vector row = new Vector();
                            row.add(setubiGoki.toString());
                            tableModel.addRow(row);
                        } else {
                            if (setubiGokiBO.getFilterSetubiGoki().indexOf(fiterString) != -1) {
                                newSetubiGokiList.add(setubiGokiBO);
                                setubiGoki.append(setubiGokiBO.getDispSetubiGoki());
                                Vector row = new Vector();
                                row.add(setubiGoki.toString());
                                tableModel.addRow(row);
                            }
                        }
                    }
                }
            }
        }
        shiborisetubiGokiList  = newSetubiGokiList;

        tableModel.fireTableDataChanged();
        if (shiborisetubiGokiList.size() == 0) {
            getSetubigoukiTable().setEnabled(false);
        } else {
            getSetubigoukiTable().setEnabled(true);
        }

        //砂時計表示end
        endProcessData();
    }
    /**
     * <p>[概 要] コンボボックス内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class SetsubigoukiListDataListener implements ListDataListener {

        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void contentsChanged(ListDataEvent newE) {

            // CW32-0482 SI(2)追加開始
            // コンボ変更イベント破棄の場合
            if (comboChangeEventNotUseFlg) {
                // 何も処理しないで終了する
                return;
            }
            // CW32-0482 SI(2)追加終了

            //フロアコンボボックス変更の場合
            if (!initFlg && newE.getSource().equals(getFloorComboBox().getModel())) {
                //フィルタ処理を呼び出す
                executeFilterSoti();
            }
            //設備群のコンボボックスを更新の場合
            if (!initFlg && newE.getSource().equals(getSotignComboBox().getModel())) {

                //県域支店ＣＤが空白以外の場合（空白以外に変更の場合）
                if (!"".equals(getSotignComboBox().getSelectedItem().toString())) {

                    // コンボ・一覧リスト取得要求BO作成
                    OpeFstActSptComComboListGetReqBO reqBO = new OpeFstActSptComComboListGetReqBO();

                    // 要求種別   １：コンボリスト取得を設定
                    reqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBOGET);

                    // コンボリスト種別   ５：設備種別群コンボリストを設定
                    int []comboSbtList = new int[1];
                    comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT;
                    reqBO.setComboSbt(comboSbtList);

                    //一覧リスト種別   NULL：なし
                    reqBO.setListSbt(null);

                    //選択OPC
                    reqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
                    reqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

                    //装置群CD
                    int sotignCd = Integer.parseInt(getSotignComboBox().getSelectedCode());
                    reqBO.setSotignCd(sotignCd);

                    // CW32-0507 SI修正開始
                    if (sotignCd != getTaiouSysAlmWizCLBO().getSelectSotignCd()) {
                        // 設備種別群コンボボックス選択をALL9に設定し、選択解除させる
                        getTaiouSysAlmWizCLBO().setSelectSotisbtCd(
                            TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT);
                    }
                    // CW32-0507 SI修正終了
                    
                    //DB処理
                    reqBO.setMessageId("BM0203");
                    sendMessage(reqBO);
                } else {
                    getSothisbtComboBox().setEnabled(false);
                    getSothisbtComboBox().setSelectedIndex(0);
                    // CW32-0507 SI修正開始
                    // 設備種別群コンボボックス選択をALL9に設定し、選択解除させる
                    getTaiouSysAlmWizCLBO().setSelectSotisbtCd(
                            TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT);
                    // CW32-0507 SI修正終了
                    executeFilterSoti();
                }
            }
            //設備種別群のコンボボックスを更新するの場合
            if (!initFlg && newE.getSource().equals(getSothisbtComboBox().getModel())
                    && !getSotignComboBox().getSelectedItem().toString().equals("")) {
                executeFilterSoti();
            }
        }

        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void intervalAdded(ListDataEvent newE) {
        }

        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void intervalRemoved(ListDataEvent newE) {
        }
    }
    /**
     * <p>[概 要] ビルのテーブル内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class SetsubigoukiSelectionListener implements ListSelectionListener {

        /**
         * <p>[概 要] テキストフィール内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void valueChanged(ListSelectionEvent newE) {

            //テキストフィールドの文字を黒に設定
            getSetubiGokiTextFiled().setForeground(ScreenColorConstants.CHAR_BASE);
            // 選択番号取得する
            int index = setsubigoukiTable.getSelectedRow();

            if (index > -1) {
                //選択内容取得する。
                setubiGokiListBO = (OpeFstActSptComSetubiGokiListBO) shiborisetubiGokiList.get(index);
                String setsubigoukNm = setsubigoukiTable.getValueAt(index, 0).toString();
                // 内容設定する。
                getSetubiGokiTextFiled().setText(setsubigoukNm);
                // CW32-0456 SI追加開始
                // 選択した監視装置IDを保持
                selectedSotiId = setubiGokiListBO.getSotiID();
                // CW32-0456 SI追加終了
                setCarryData();
                genyoFlg = true;
                chkPanel();
            }
        }
    }
    /**
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setCarryData() {
       //設置フロアＣＤ
       getTaiouSysAlmWizCLBO().setFloorCd(setubiGokiListBO.getFloorCd());
       //設置フロア名称
       getTaiouSysAlmWizCLBO().setFloorNm(setubiGokiListBO.getFloorNm());
       //監視装置ＩＤ（ウィザード条件設定）
       getTaiouSysAlmWizCLBO().getTaioualmBO().setSotiIdw(setubiGokiListBO.getSotiID());
       //監視装置名称（共有＋個別）
       getTaiouSysAlmWizCLBO().setSotNm(setubiGokiListBO.getSotNm());
       //号器
       getTaiouSysAlmWizCLBO().setGoKi(setubiGokiListBO.getGoki());
    }
    /**
     * <p>[概 要] 画面持ち回データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return getTaiouSysAlmWizCLBO を戻します。
     */
    protected TaiouNoticeInfoWizCLBO getTaiouSysAlmWizCLBO() {
        return ((AbstractTaiouNoticeInfoWizCL)wizCL).getTaiouSysAlmWizCLBO();
    }
    /**
     * <p>[概 要] 「次へ」ボタン押下時、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void nextBtnActionPerfomced() {
        //装置群ＣＤ
        int sotignCd;
        if ((getSotignComboBox().getSelectedCode() != null)) {
            sotignCd = Integer.parseInt(getSotignComboBox().getSelectedCode());
        } else {
            sotignCd = TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT;
        }
        //装置種別群ＣＤ
        int sothisbtCd;
        if ((getSothisbtComboBox().getSelectedCode() != null)) {
            sothisbtCd = Integer.parseInt(getSothisbtComboBox().getSelectedCode());
        } else {
            sothisbtCd = TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT;
        }
        //持ち回りデータに設定
        getTaiouSysAlmWizCLBO().setSelectSotignCd(sotignCd);
        getTaiouSysAlmWizCLBO().setSelectSotisbtCd(sothisbtCd);
        // CW32-0456 SI追加開始
        // 保持している選択した監視装置IDを画面持ち回りデータに設定
        getTaiouSysAlmWizCLBO().getTaioualmBO().setSotiIdw(selectedSotiId);
        // CW32-0456 SI追加終了
    }
    /**
     * <p>[概 要] 他のパネルから、移動してきた、画面処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void dispPanel() {
        //title設定する
        if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_ADD
                || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
            wizCL.getHead1Label().setText("対応分類を設定する設備・号器を特定して下さい");
        } else {
            wizCL.getHead1Label().setText("アラームを設定する設備・号器を特定して下さい");
        }
        wizCL.getHead1Label().setForeground(BaseColorConstants.FORE_WIDGETS);

        //フォーカス移動順序を設定
        setFocusControl();

        // CW32-0507 SI削除開始
        ////装置群・装置群種別群を設定
        //setSotignSbtgn();
        // CW32-0507 SI削除終了

        if (initFlg) {

            //画面持ち回りデータの起動元種別が変更（２または４）の場合、かつ
            //ビルＩＤが変更前のビルＩＤと等しい場合、かつ
            //画面持ち回りデータの監視装置IDが未設定(ALL9)以外の場合
            //（条件区分が対応分類、共通に変更された場合、未設定(ALL9)になる）
            //画面持ち回りデータを元にリクエストパラメータの設定を行う。
            if ((getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE
                    || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_CHANGE)
                && getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(
            // CW32-0456 SI修正開始
            //            getTaiouSysAlmWizCLBO().getBeforeBillId())) {
                        getTaiouSysAlmWizCLBO().getBeforeBillId())
                && !getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw().equals(
                        TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            // CW32-0456 SI修正終了
                //現用チェックを行う。
                callRequest();
            } else {
                //サーバからフロアコンボリストと設備・号器一覧リストを取得
                getFloorNSetubiList();
            }
        // CW32-0475 修正開始
        //} else if ((getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiSotCdw()
        //                        != listGetReqBO.getKeyEnData().getSisnkaiSotCdw())
        //    || (!getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(listGetReqBO.getBillId()))) {
        //    //変更前の資産管理会社ＣＤとビルＩＤを取得
        //    beforeSisnkaiCd = listGetReqBO.getKeyEnData().getSisnkaiSotCdw();
        //    beforeBillId = listGetReqBO.getBillId();

        // 画面持ち回りデータの設備資産管理会社とコンボ・一覧取得した設備資産管理会社が異なる場合、または
        // 画面持ち回りデータのビルIDとコンボ・一覧取得したビルIDが異なる場合
        } else if ((getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiSotCdw() != listGetSisnkaiSotCd)
            || (!getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(listGetBillId))) {
        // CW32-0475 修正終了
            //サーバからフロアコンボリストと設備群コンボリスト取得
            getFloorNSetubiList();
        // CW32-0507 SI修正開始
        //}
        // サーバへ電文送信しない場合
        } else {
            //装置群・装置群種別群を設定
            setSotignSbtgn();
            // 画面持ち回りデータの設備群・設備種別群ステータスをコンボ設定済に設定
            getTaiouSysAlmWizCLBO().setSotignSbtgnSts(TaiouNoticeInfoWizCLBO.SOTIGN_SBTGN_STS_COMBOSET_COMP);
        }
        // CW32-0507 SI修正終了

        // ボタンの選択可能を設定
        chkPanel();
    }
    /**
     * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void previewActionPerfomced() {
        //装置群ＣＤ
        int sotignCd;
        if ((getSotignComboBox().getSelectedCode() != null)) {
            sotignCd = Integer.parseInt(getSotignComboBox().getSelectedCode());
        } else {
            sotignCd = TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT;
        }
        //装置種別群ＣＤ
        int sothisbtCd;
        if ((getSothisbtComboBox().getSelectedCode() != null)) {
            sothisbtCd = Integer.parseInt(getSothisbtComboBox().getSelectedCode());
        } else {
            sothisbtCd = TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT;
        }
        //持ち回りデータに設定
        getTaiouSysAlmWizCLBO().setSelectSotignCd(sotignCd);
        getTaiouSysAlmWizCLBO().setSelectSotisbtCd(sothisbtCd);
    }
    /**
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage CS間メッセージ
     */
    protected void sendMessage(AbstractCsMessage newResMessage) {
        wizCL.sendMessage(newResMessage);
    }
    /**
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage CS間メッセージ
     * @param newPanel パネル
     */
    protected void sendMessage(AbstractWizPanel newPanel, AbstractCsMessage newResMessage) {
        ((AbstractTaiouNoticeInfoWizCL)wizCL).sendMessage(newPanel, newResMessage);
    }
    /**
     * <p>[概 要] コンボ・一覧リスト取得後、画面実装。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage コンボ・一覧リスト取得結果BO
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {

        if (newResMessage instanceof OpeFstActSptComComboListGetResBO) {

            OpeFstActSptComComboListGetResBO listGetResBO = (OpeFstActSptComComboListGetResBO) newResMessage;

            // CW32-0482(2),CW32-0507 SI修正開始
            //コンボリスト種別
            //int []comboSbtList = listGetResBO.getComboSbt();
            //for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
            //    // フロア
            //    if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR) {
            //        List floorList = listGetResBO.getFloorComboList();
            //        setFloorList(floorList);
            //    }
            //    // 設備種別群
            //    if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT) {
            //        List sotisbtList = listGetResBO.getSothisbtComboList();
            //        setSotisbtList(sotisbtList);
            //        getSothisbtComboBox().setEnabled(true);
            //        executeFilterSoti();
            //    }
            //}
            //// 一覧リスト種別
            //int []listSbt = listGetResBO.getListSbt();
            //for (int i = 0; listSbt != null && i < listSbt.length; i++) {
            //    // 設備・号器一覧リスト
            //    if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_SETUBIGOKI) {
            //        List setubiGokiTableList = listGetResBO.getSetubiGokiList();
            //        setSetubiGokiList(setubiGokiTableList);
            //    }
            //}

            // 一覧リスト種別を取得
            int []listSbt = listGetResBO.getListSbt();
            // 設備・号器一覧リスト取得している場合
            // (フロアコンボ＋設備種別群コンボリスト＋設備・号器一覧リストの取得)
            if (listSbt != null && listSbt.length > 0
                    && listSbt[0] == OpeFstActSptComComboListGetReqBO.LISTSBT_SETUBIGOKI) {

                // 全データ取得処理
                allDataGetProc(listGetResBO);

            // 以外の場合
            // (設備種別群コンボのみ)
            } else {
                // コンボリスト種別を取得
                int []comboSbtList = listGetResBO.getComboSbt();
                for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
                    // 設備種別群
                    if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT) {
                        List sotisbtList = listGetResBO.getSothisbtComboList();
                        // 設備種別群コンボボックス設定
                        setSotisbtList(sotisbtList);
                        // 設備種別群コンボボックス活性
                        getSothisbtComboBox().setEnabled(true);
                        // フィルタ
                        executeFilterSoti();
                    }
                }
            }
            // CW32-0482(2),CW32-0507 SI追加終了

            //初期表示以外の場合、一回表示
            if (initFlg) {
                //持ち回りデータ元に画面設定
                initGamenData();

                // CW32-0482 SI(2)削除開始
                //chkPanel();
                // CW32-0482 SI(2)削除開始

                initFlg = false;

            // CW32-0482 SI(2)削除開始
            //// CW32-0475 修正開始
            //////画面持ち回りデータのビルＩＤと変更前ビルＩＤが異なる、かつ、遷移イベントが次への場合
            //// } else if ((getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiSotCdw() != beforeSisnkaiCd
            ////             && beforeSisnkaiCd != NullValueConstants.INT_NULL)
            ////         || (!getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(beforeBillId)
            ////             && beforeBillId != null)) {
            ////画面持ち回りデータの設備資産管理会社CD、ビルIDとコンボ・一覧取得した資産管理会社CD、ビルIDが異なる場合
            //} else if ((getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiSotCdw() != listGetSisnkaiSotCd
            //            && listGetSisnkaiSotCd != NullValueConstants.INT_NULL)
            //        || (!getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(listGetBillId)
            //            && listGetBillId != null)) {
            //// CW32-0475 修正終了
            //
            //    //設置フロアコンボボックス 選択を解除し、空白表示
            //    getFloorComboBox().setSelectedIndex(0);
            //
            //    // CW32-0482 SI追加開始
            //    // 設備群コンボボックス 選択を解除し、空白表示
            //    getSotignComboBox().setSelectedIndex(0);
            //    // 設備種別群コンボボックス 選択を解除し、空白表示（設備群コンボ選択時に再取得）
            //    getSothisbtComboBox().setSelectedIndex(0);
            //    // 設備種別群コンボボックス非活性
            //    getSothisbtComboBox().setEnabled(false);
            //    // CW32-0482 SI追加終了
            //
            //    //設備名絞込み文字
            //    getSotiTextField().setText("");
            //    //設備・号器
            //    getSetubiGokiTextFiled().setText("");
            //    // CW32-0456 SI追加開始
            //    selectedSotiId = null;
            //    // CW32-0456 SI追加終了
            //
            //    // CW32-0475 削除開始
            //    //beforeSisnkaiCd = listGetReqBO.getKeyEnData().getSisnkaiSotCdw();
            //    //beforeBillId = listGetReqBO.getBillId();
            //    // CW32-0475 削除終了
            //    chkPanel();
            // CW32-0482 SI(2)削除終了

            }

            // CW32-0482 SI(2)追加開始
            // ボタンの選択可能を設定
            chkPanel();
            // CW32-0482 SI(2)追加終了

            // CW32-0475 追加開始
            // コンボ・一覧取得が正常の場合、コンボ・一覧取得した資産管理会社CD、ビルIDを設定
            listGetSisnkaiSotCd = listGetReqBO.getKeyEnData().getSisnkaiSotCdw();
            listGetBillId = listGetReqBO.getBillId();
            // CW32-0475 追加終了
        }
        //結果現用チェックエラーの場合
        if (newResMessage instanceof TaiouNoticeInfoWizResBO) {
            TaiouNoticeInfoWizResBO resBO = (TaiouNoticeInfoWizResBO) newResMessage;

            if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR) {
                //設備・号器項目を赤文字に表示画面項目のビルを赤文字表示
                getSetubiGokiTextFiled().setForeground(ScreenColorConstants.CHAR_ERR_GENYOU);
                genyoFlg = false;
            }

        }
    }

    // CW32-0482 SI(2)追加開始
    /**
     * <p>[概 要] 全データ取得時の処理です。</p>
     * <p>[詳 細] フロアコンボリスト、設備種別群コンボリスト、
     *            設備・号器一覧リスト取得時に行なう処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listGetResBO コンボ・一覧リスト取得結果BO
     */
    private void allDataGetProc(OpeFstActSptComComboListGetResBO listGetResBO) {

        /**
         * 設備・号器一覧リスト取得時の画面項目のクリア
         */
        // 設備名絞込み文字
        getSotiTextField().setText("");
        // 設備・号器
        getSetubiGokiTextFiled().setText("");
        selectedSotiId = null;

        /**
         * サーバからのコンボ・一覧取得結果を設定
         */
        // フロアコンボリスト
        List floorList = null;
        // 設備種別群コンボリスト
        List sotisbtList = null;
        // 設備・号器一覧リスト
        List setubiGokiTableList = null;

        //コンボリスト種別
        int []comboSbtList = listGetResBO.getComboSbt();
        for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
            // フロア
            if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR) {
                floorList = listGetResBO.getFloorComboList();
            }
            // 設備種別群
            if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT) {
                sotisbtList = listGetResBO.getSothisbtComboList();
            }
        }

        // 一覧リスト種別
        int []listSbt = listGetResBO.getListSbt();
        for (int i = 0; listSbt != null && i < listSbt.length; i++) {
            // 設備・号器一覧リスト
            if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_SETUBIGOKI) {
                setubiGokiTableList = listGetResBO.getSetubiGokiList();
            }
        }

        /**
         * フロアコンボ設定
         */
        setFloorList(floorList);

        /**
         * 設備群・設備種別群コンボの設定
         */
        // 画面持ち回りデータの設備群・設備種別群ステータスが、コンボ設定要状態の場合
        if (getTaiouSysAlmWizCLBO().getSotignSbtgnSts() == TaiouNoticeInfoWizCLBO.SOTIGN_SBTGN_STS_COMBOSET_REQ) {
            /**
             * 設備群・設備種別群の特定画面で取得した設備群・設備種別群コンボの設定
             */
            // 画面持ち回りデータから設備群コンボボックスを設定する。
            getSotignComboBox().setModel(new DefaultComboBoxModel());
            setSotignList(getTaiouSysAlmWizCLBO().getSotignComboList());

            // 画面持ち回りデータから設備種別群コンボボックスを設定する。
            getSothisbtComboBox().setModel(new DefaultComboBoxModel());
            setSotisbtList(getTaiouSysAlmWizCLBO().getSotisbtComboList());

            // 画面持ち回りデータの設備群・設備種別群ステータスが、コンボ設定要状態でない場合
        } else {
            // 画面持ち回りデータのビルIDとコンボ・一覧取得したビルIDが異なる場合
            if (!getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(listGetBillId)
                        && listGetBillId != null) {
                /**
                 * 設備群コンボを空白選択にする
                 */
                // 設備群コンボボックス初期化
                getSotignComboBox().setModel(new DefaultComboBoxModel());
                // 設備群コンボボックス選択をALL9に設定し、選択解除させる
                getTaiouSysAlmWizCLBO().setSelectSotignCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT);
                // 設備群コンボボックスにデータ設定
                setSotignList(getTaiouSysAlmWizCLBO().getSotignComboList());

                // 設備種別群コンボボックス選択をALL9に設定し、選択解除させる
                getTaiouSysAlmWizCLBO().setSelectSotisbtCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT);

            }
            // 設備種別群コンボ設定
            setSotisbtList(sotisbtList);
        }
        // コンボ変更イベント破棄フラグ ture設定（コンボ変更イベント破棄開始）
        comboChangeEventNotUseFlg = true;
        // 設備群・設備種別群コンボの選択状態を設定
        setSotignSbtgn();
        // コンボ変更イベント破棄フラグ false設定（コンボ変更イベント破棄終了）
        comboChangeEventNotUseFlg = false;

        /**
         * 設備・号器一覧設定
         */
        setSetubiGokiList(setubiGokiTableList);

        // 画面持ち回りデータの設備群・設備種別群ステータスをコンボ設定済に設定
        getTaiouSysAlmWizCLBO().setSotignSbtgnSts(TaiouNoticeInfoWizCLBO.SOTIGN_SBTGN_STS_COMBOSET_COMP);

    }
    // CW32-0482 SI(2)追加終了
}

/*
 * $Log: TaiouNoticeInfoWizSetubiGokiSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */