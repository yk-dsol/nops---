package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.awt.Color;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.AbstractTaiouNoticeInfoWizCL;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSisnkaiComboBO;

/**
 * <p>[概 要] 資産管理会社の特定画面のパネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/03 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/18 CW32-0485 SI修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/03 尹 星晋 初版
 * @author 2008/04/18 胡 佳平 CW32-0485 SI修正
 */
public class TaiouNoticeInfoWizSisnkaiSetupPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizSisnkaiSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020104";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "資産管理会社の特定";
    /**
     * ビル資産管理会社のコンボボックスです。
     */
    private BaseComboBox sisnkaiBillComboBox = null;
    /**
     * ビル資産管理会社のチェックボックスです。
     */
    private BaseCheckBox sisnkaiBillCheckBox = null;
    /**
     * 設備資産管理会社のチェックボックスです。
     */
    private BaseCheckBox sisnkaiSotCheckBox = null;
    /**
     * 設備資産管理会社のコンボボックスです。
     */
    private BaseComboBox sisnkaiSotComboBox = null;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL 対応分類・アラーム作成ウィザード画面
     */
    public TaiouNoticeInfoWizSisnkaiSetupPanel(AbstractTaiouNoticeInfoWizCL newWizCL) {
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

        BasePanel[] temp = new BasePanel[4];
        temp[0] = new BasePanel();
        temp[0].setBounds(20, 30, 1, 20);
        temp[0].setBackground(new Color(0, 0, 0));
        this.add(temp[0], null);
        temp[1] = new BasePanel();
        temp[1].setBounds(20, 50, 10, 1);
        temp[1].setBackground(new Color(0, 0, 0));
        this.add(temp[1], null);
        temp[2] = new BasePanel();
        temp[2].setBounds(20, 100, 1, 20);
        temp[2].setBackground(new Color(0, 0, 0));
        this.add(temp[2], null);
        temp[3] = new BasePanel();
        temp[3].setBounds(20, 120, 10, 1);
        temp[3].setBackground(new Color(0, 0, 0));
        this.add(temp[3], null);

        this.add(getSisnkaiSotCheckBox());
        this.add(getSisnkaiSotComboBbox());

        this.add(getSisnkaiBillCheckBox());
        this.add(getSisnkaiBillCombobox());

    }
    /**
     * <p>[概 要] ビル資産管理会社のコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社のコンボボックス
     */
    private BaseComboBox getSisnkaiBillCombobox() {
         if (sisnkaiBillComboBox == null) {
            sisnkaiBillComboBox = new BaseComboBox();
            sisnkaiBillComboBox.setBounds(30, 110, 265, 20);
            sisnkaiBillComboBox.setEnabled(false);
            sisnkaiBillComboBox.setMaximumRowCount(20);
        }
        return sisnkaiBillComboBox;
    }
    /**
     * <p>[概 要] ビル資産管理会社のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社のチェックボックス
     */
    private BaseCheckBox getSisnkaiBillCheckBox() {
        if (sisnkaiBillCheckBox == null) {

            // CW32-0485SI修正開始
            // sisnkaiBillCheckBox = new BaseCheckBox("ビル資産管理会社を限定する");
            sisnkaiBillCheckBox = new BaseCheckBox("ビル資産管理会社を特定する");
            // CW32-0485SI修正終了
            sisnkaiBillCheckBox.setBounds(10, 80, 200, 20);

            sisnkaiBillCheckBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        sisnkaiBillComboBox.setEnabled(true);
                    } else {
                        sisnkaiBillComboBox.setEnabled(false);
                    }
                }
            });
        }
        return sisnkaiBillCheckBox;
    }
    /**
     * <p>[概 要] 設備資産管理会社のコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社のコンボボックス
     */
    private BaseComboBox getSisnkaiSotComboBbox() {
         if (sisnkaiSotComboBox == null) {
            sisnkaiSotComboBox = new BaseComboBox();
            sisnkaiSotComboBox.setBounds(30, 40, 265, 20);
            sisnkaiSotComboBox.setEnabled(false);
            sisnkaiSotComboBox.setMaximumRowCount(20);
        }
        return sisnkaiSotComboBox;
    }
    /**
     * <p>[概 要] 設備資産管理会社のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社のチェックボックス
     */
    private BaseCheckBox getSisnkaiSotCheckBox() {
          if (sisnkaiSotCheckBox == null) {
            // CW32-0485SI修正開始
            // sisnkaiSotCheckBox = new BaseCheckBox("設備資産管理会社を限定する");
            sisnkaiSotCheckBox = new BaseCheckBox("設備資産管理会社を特定する");
            // CW32-0485SI修正終了
            sisnkaiSotCheckBox.setBounds(10, 10, 200, 20);

            sisnkaiSotCheckBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        sisnkaiSotComboBox.setEnabled(true);
                    } else {
                        sisnkaiSotComboBox.setEnabled(false);
                    }
                }
            });
        }
        return sisnkaiSotCheckBox;
    }

    /**
     * <p>[概 要] フォーカス移動順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFocusControl() {

        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「設備資産管理会社のチェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sisnkaiSotCheckBox);
        // 「設備資産管理会社のコンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sisnkaiSotComboBox);
        // 「ビル資産管理会社のチェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sisnkaiBillCheckBox);
        // 「ビル資産管理会社のコンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sisnkaiBillComboBox);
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
        sisnkaiSotCheckBox.requestFocus();
    }
    /**
     * <p>[概 要] 「資産管理会社の特定」画面に遷移することにより起動されるを実行します。/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getComboList() {
        //コンボ・一覧リスト取得要求BO作成
        OpeFstActSptComComboListGetReqBO listGetReqBO = new OpeFstActSptComComboListGetReqBO();

        //画面持ち回りデータを元にコンボ・一覧リスト取得要求パラメータを設定
        //要求種別
        listGetReqBO.setReqSbt(1); //１：コンボリスト取得

        //コンボリスト種別　　６：資産管理会社コンボリストを設定
        int []comboSbtList = new int[1];
        comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SISNKAI;
        listGetReqBO.setComboSbt(comboSbtList);

        // 一覧リスト種別      NULL：なしを設定
        listGetReqBO.setListSbt(null);

        //選択ＯＰＣ
        listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        listGetReqBO.setMessageId("BM0203");
        sendMessage(listGetReqBO);
    }
    /**
     * <p>[概 要] 設備資産管理会社のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSotComboList 設備資産管理会社のコンボリスト情報
     */
    private void setSisnkaiSotComboList(List newSisnkaiSotComboList) {
        //コンボの内容
        Vector comVector = new Vector();
        //コンボボックスアイテム
        BaseComboBoxItem item = null;
        // 設備資産管理会社ＣＤです。
        String sisnkaiCd = null;
        // 設備資産管理会社名称です。
        String sisnkaiNm = null;
        //コンボボックスのモデルです。
        ComboBoxModel cbm = null;

        for (int i = 0; i < newSisnkaiSotComboList.size(); i++) {
            OpeFstActSptComSisnkaiComboBO sisankaiComboBo =
                (OpeFstActSptComSisnkaiComboBO) newSisnkaiSotComboList.get(i);
            sisnkaiCd = String.valueOf(sisankaiComboBo.getSisnkaiCd());
            sisnkaiNm = sisankaiComboBo.getSisnkaiNm();
            item = new BaseComboBoxItem(sisnkaiNm, sisnkaiCd);
            comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        getSisnkaiSotComboBbox().setModel(cbm);
    }
    /**
     * <p>[概 要] ビル資産管理会社のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBillComboList ビル資産管理会社のコンボボックス情報
     */
    private void setSisnkaiBillComboList(List newSisnkaiBillComboList) {
        //コンボの内容
        Vector comVector = new Vector();
        //コンボボックスアイテム
        BaseComboBoxItem item = null;
        //ビル資産管理会社ＣＤです。
        String sisnkaiCd = null;
        //ビル資産管理会社です。
        String sisnkaiNm = null;
        //コンボボックスのモデルです。
        ComboBoxModel cbm = null;

        for (int i = 0; i < newSisnkaiBillComboList.size(); i++) {
            OpeFstActSptComSisnkaiComboBO sisankaiComboBo =
                (OpeFstActSptComSisnkaiComboBO) newSisnkaiBillComboList.get(i);
            sisnkaiCd = String.valueOf(sisankaiComboBo.getSisnkaiCd());
            sisnkaiNm = sisankaiComboBo.getSisnkaiNm();
            item = new BaseComboBoxItem(sisnkaiNm, sisnkaiCd);
            comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        getSisnkaiBillCombobox().setModel(cbm);

    }
    /**
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    private void setCarryData() {

        //設備資産管理会社
        String sisnkaiSotView = getSisnkaiSotComboBbox().getSelectedItem().toString();
        //ビル資産管理会社
        String sisnkaiBillView = getSisnkaiBillCombobox().getSelectedItem().toString();
        //設備資産管理会社ＣＤ
        int sisnkaiSotCd = Integer.parseInt(getSisnkaiSotComboBbox().getSelectedCode());
        //ビル資産管理会社ＣＤ
        int sisnkaiBillCd = Integer.parseInt(getSisnkaiBillCombobox().getSelectedCode());

        if (getSisnkaiSotCheckBox().isSelected()) {
            //設備資産管理会社の設定
            getTaiouSysAlmWizCLBO().setSisnkaiSotNm(sisnkaiSotView);
            //設備資産管理会社ＣＤの設定
            getTaiouSysAlmWizCLBO().getTaioualmBO().setSisnkaiSotCdw(sisnkaiSotCd);
        } else {
            //ＮＵＬＬに設定
            getTaiouSysAlmWizCLBO().setSisnkaiSotNm(null);
            getTaiouSysAlmWizCLBO().getTaioualmBO().setSisnkaiSotCdw(
                    TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW);
        }
        if (getSisnkaiBillCheckBox().isSelected()) {
            //ビル資産管理会社の設定
            getTaiouSysAlmWizCLBO().setSisnkaiBillNm(sisnkaiBillView);
            //ビル資産管理会社ＣＤの設定
            getTaiouSysAlmWizCLBO().getTaioualmBO().setSisnkaiBillCdw(sisnkaiBillCd);
        } else {
            //ＮＵＬＬに設定
            getTaiouSysAlmWizCLBO().setSisnkaiBillNm(null);
            getTaiouSysAlmWizCLBO().getTaioualmBO().setSisnkaiBillCdw(
                    TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW);
        }
    }
    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
        //条件区分がビルの場合、ビル資産管理会社の設定が不可能
        if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            getSisnkaiBillCheckBox().setEnabled(true);
        } else {
            getSisnkaiBillCheckBox().setSelected(false);
            getSisnkaiBillCheckBox().setEnabled(false);
        }
        //「次へ」設定
        wizCL.enableNextButton();
        //「戻る」は選択可能を設定
        wizCL.enablePreviewButton();
        //「登録」は選択不可能設定
        wizCL.disableRegisterButton();
    }
    /**
     * <p>[概 要] 「次へ」ボタン押下時、画面の項目保存</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void nextBtnActionPerfomced() {
        setCarryData();
    }
    /**
     * <p>[概 要] 他のパネルから、移動してきた、画面処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void dispPanel() {
        //title設定する
        wizCL.getHead1Label().setText("資産管理会社を特定したい場合は設定して下さい");
        wizCL.getHead1Label().setForeground(BaseColorConstants.FORE_WIDGETS);

        //フォーカス移動順序を設定
        setFocusControl();

        if (getSisnkaiBillCombobox().getModel().getSize() == 0 || getSisnkaiSotComboBbox().getModel().getSize() == 0) {
            //コンボリスト取得
            getComboList();
        }
        chkPanel();

    }
    /**
     * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void previewActionPerfomced() {
        getTaiouSysAlmWizCLBO().setBeforejokenKbn(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn());
    }
    /**
     * <p>[概 要]オペレータ初動サポート一覧（新規）以外の場合に画面内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initGamenData() {
        //持ち回りデータから資産管理会社のＣＤを取得
        String sisnkaisitcd = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiSotCdw());
        String sisnkaibillcd = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiBillCdw());

        int index = 0;

        //設備資産管理会社のコンボボックスを設定
        if (!sisnkaisitcd.equals(String.valueOf(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW))) {
            getSisnkaiSotCheckBox().setSelected(true);
            for (int i = 0; i < getSisnkaiSotComboBbox().getItemCount(); i++) {
                if (sisnkaisitcd.equals(getSisnkaiSotComboBbox().getBaseComboBoxItemAt(i).getCode())) {
                    index = i;
                    break;
                }
            }
            getSisnkaiSotComboBbox().setSelectedIndex(index);
        }

        //ビル資産管理会社のコンボボックスを設定
        if (!sisnkaibillcd.equals(String.valueOf(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW))) {
            getSisnkaiBillCheckBox().setSelected(true);
            for (int i = 0; i < getSisnkaiBillCombobox().getItemCount(); i++) {
                if (sisnkaibillcd.equals(getSisnkaiBillCombobox().getBaseComboBoxItemAt(i).getCode())) {
                   index = i;
                   break;
                }
            }
            getSisnkaiBillCombobox().setSelectedIndex(index);
        }
    }
    /**
     * <p>[概 要] 画面持ち回データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return TaiouSysAlmWizCLBO を戻します。
     */
    protected TaiouNoticeInfoWizCLBO getTaiouSysAlmWizCLBO() {
        return ((AbstractTaiouNoticeInfoWizCL)wizCL).getTaiouSysAlmWizCLBO();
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
     * <p>[概 要] コンボ・一覧リスト取得後、画面実装。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage コンボ・一覧リスト取得結果BO
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {
        OpeFstActSptComComboListGetResBO listGetResBO = (OpeFstActSptComComboListGetResBO) newResMessage;
        //コンボリスト種別
        int []comboSbtList = listGetResBO.getComboSbt();
        for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
            // 資産管理会社
            if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SISNKAI) {
                List sisnKaiList = listGetResBO.getSisnkaiComboList();
                // ビル資産管理
                setSisnkaiBillComboList(sisnKaiList);

                // 設備資産管理会社の設定
                List sisnkaisotList = new ArrayList();
                OpeFstActSptComSisnkaiComboBO bo = null;
                for (int k = 0; k < sisnKaiList.size(); k++) {
                    bo = new OpeFstActSptComSisnkaiComboBO();
                    bo = (OpeFstActSptComSisnkaiComboBO) sisnKaiList.get(k);
                    // 業拡フラグが０の場合、設定
                    if (bo.getGykFlg() == 0) {
                        sisnkaisotList.add(bo);
                    }
                }
                setSisnkaiSotComboList(sisnkaisotList);
            }
        }

        //変更の場合コンボボックスのアイテム設定
        //画面持ち回りデータの起動元種別が変更（２または４）の場合、 画面を設定
        if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE
                     || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_CHANGE) {
            initGamenData();
        }
    }
}

/*
 * $Log: TaiouNoticeInfoWizSisnkaiSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */