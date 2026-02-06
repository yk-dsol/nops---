package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.awt.Color;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.List;
import java.util.Vector;

import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;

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
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSotignComboBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSotisbtComboBO;

/**
 * <p>[概 要] 設備群・設備種別群の特定画面のパネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/03 v3_2-35 新規</p>
 * <p>[履 歴] 2008/05/14 CW32-0482 SI修正(2)</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/03 尹 星晋 初版
 * @author 2008/05/14 富永 賢士 CW32-0482 SI修正(2)
 */
public class TaiouNoticeInfoWizSotignSbtgnSetupPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizSotignSbtgnSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020105";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "設備群・設備種別群の特定";
    /**
     * 設備群のチェックボックスです。
     */
    private BaseCheckBox sotignCheckBox = null;
    /**
     * 設備群のコンボボックスです。
     */
    private BaseComboBox sotignComboBbox = null;
    /**
     * 設備種別群のチェックボックスです。
     */
    private BaseCheckBox sothisbtCheckBox = null;
    /**
     * 設備種別群のコンボボックスです。
     */
    private BaseComboBox sothisbtComboBox = null;
    /**
     * 初期表示flagです。
     */
    protected boolean initFlg = true;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL 対応分類・アラーム作成ウィザード画面
     */
    public TaiouNoticeInfoWizSotignSbtgnSetupPanel(AbstractTaiouNoticeInfoWizCL newWizCL) {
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
       this.add(getSotignCheckBox());
       this.add(getSotignComboBox());
       this.add(getSothisbtCheckBox());

       this.add(getSothisbtComboBox());
    }
    /**
    * <p>[概 要] 設備種別群のコンボボックスを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 設備種別群のコンボボックス
    */
    private BaseComboBox getSothisbtComboBox() {
         if (sothisbtComboBox == null) {
           sothisbtComboBox = new BaseComboBox();
           sothisbtComboBox.setBounds(30, 110, 320, 20);
           sothisbtComboBox.setEnabled(false);
           sothisbtComboBox.setMaximumRowCount(20);
        }
        return sothisbtComboBox;
    }
    /**
    * <p>[概 要] 設備種別群のチェックボックスを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 設備種別群のチェックボックス
    */
    private BaseCheckBox getSothisbtCheckBox() {
        if (sothisbtCheckBox == null) {

           sothisbtCheckBox = new BaseCheckBox("設備種別群で特定する");
           sothisbtCheckBox.setBounds(10, 80, 200, 20);
           sothisbtCheckBox.setEnabled(false);

           sothisbtCheckBox.addItemListener(new ItemListener() {
              public void itemStateChanged(ItemEvent e) {
                 if (e.getStateChange() == ItemEvent.SELECTED) {
                  sothisbtComboBox.setEnabled(true);
                 } else {
                  sothisbtComboBox.setEnabled(false);
                 }
              }
         });

        }
        return sothisbtCheckBox;
    }
    /**
    * <p>[概 要] 設備群のコンボボックスを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 設備群のコンボボックス
    */
    private BaseComboBox getSotignComboBox() {
         if (sotignComboBbox == null) {
           sotignComboBbox = new BaseComboBox();
           sotignComboBbox.setBounds(30, 40, 175, 20);
           sotignComboBbox.setEnabled(false);
           sotignComboBbox.setMaximumRowCount(20);
        }
        return sotignComboBbox;
    }
    /**
    * <p>[概 要] 設備群のチェックボックスを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 設備群のチェックボックス
    */
    private BaseCheckBox getSotignCheckBox() {
         if (sotignCheckBox == null) {
           sotignCheckBox = new BaseCheckBox("設備群で特定する");
           sotignCheckBox.setBounds(10, 10, 200, 20);
           sotignCheckBox.addItemListener(new ItemListener() {
               public void itemStateChanged(ItemEvent e) {
                  if (e.getStateChange() == ItemEvent.SELECTED) {
                       sotignComboBbox.setEnabled(true);
                       sothisbtCheckBox.setEnabled(true);
                       
                  } else {
                       sotignComboBbox.setEnabled(false);
                       sothisbtCheckBox.setEnabled(false);
                       sothisbtCheckBox.setSelected(false);
                  }
               }
           });
        }
        return sotignCheckBox;
    }
    /**
    * <p>[概 要] フォーカス移動順序を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    private void setFocusControl() {

        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        order = new BaseFocusTraversalPolicy();
        // 「設備群チェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sotignCheckBox);
        // 「設備群コンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sotignComboBbox);
        // 「設備種別群チェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sothisbtCheckBox);
        // 「設備種別群コンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sothisbtComboBox);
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
        sotignCheckBox.requestFocus();
    }
    /**
     * <p>[概 要] 「設備群・設備種別群の特定」画面に遷移することにより起動されるを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getComboList() {
        //コンボ・一覧リスト取得要求BO作成
        OpeFstActSptComComboListGetReqBO listGetReqBO = new OpeFstActSptComComboListGetReqBO();

        //要求種別
        listGetReqBO.setReqSbt(1); //１：コンボリスト取得

        //コンボリスト種別　　１０：設備群+設備種別郡コンボリストを設定
        int []comboSbtList = new int[1];
        comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTIGN_SOTISBT;
        listGetReqBO.setComboSbt(comboSbtList);

        // 一覧リスト種別      NULL：なしを設定
        listGetReqBO.setListSbt(null);

        //選択ＯＰＣ
        listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        //装置群ＣＤ（ウィザード条件設定）
        //画面持ち回りデータに設定値がある（変更）場合、同項目を設定 ない場合は９９９を設定
        if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_ADD
                || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_ADD) {
            listGetReqBO.setSotignCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT);
        } else {
             listGetReqBO.setSotignCd(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotignCdw());
        }

        listGetReqBO.setMessageId("BM0203");
        sendMessage(listGetReqBO);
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
        for (int i = 0; i < newFloorList.size(); i++) {
           OpeFstActSptComSotignComboBO comboBO = (OpeFstActSptComSotignComboBO) newFloorList
                  .get(i);
           sotignCD = String.valueOf(comboBO.getSotignCD());
           sotignNm = comboBO.getSotignNm();
           item = new BaseComboBoxItem(sotignNm, sotignCD);
           comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        SotigniListDataListener listener = new SotigniListDataListener();
        cbm.addListDataListener(listener);
        getSotignComboBox().setModel(cbm);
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
        // 装置種別群ＣＤ
        String sotisbtCd;
        // 装置種別群名称
        String sotisbtNm;
        // コンボボックスのモデルです。
        ComboBoxModel cbm = null;
        for (int i = 0; i < newSotisbtList.size(); i++) {
           OpeFstActSptComSotisbtComboBO comboBO = (OpeFstActSptComSotisbtComboBO) newSotisbtList
                  .get(i);
           sotisbtCd = String.valueOf(comboBO.getSotisbtCd());
           sotisbtNm = comboBO.getSotisbtNm();
           item = new BaseComboBoxItem(sotisbtNm, sotisbtCd);
           comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        getSothisbtComboBox().setModel(cbm);
    }
    /**
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    private void setCarryData() {

         //装置群
         String sotignView = getSotignComboBox().getSelectedItem().toString();
         //装置種別群
         String sothisbtView = getSothisbtComboBox().getSelectedItem().toString();
         //装置群ＣＤ
         int sotignCd = Integer.parseInt(getSotignComboBox().getSelectedCode());
         //装置種別群ＣＤ
         int sothisbtCd = Integer.parseInt(getSothisbtComboBox().getSelectedCode());

         if (getSotignCheckBox().isSelected()) {
            //装置群名称を設定
            getTaiouSysAlmWizCLBO().setSotignNm(sotignView);
            //装置群ＣＤを設定
            getTaiouSysAlmWizCLBO().getTaioualmBO().setSotignCdw(sotignCd);
            //選択装置群ＣＤを設定
            getTaiouSysAlmWizCLBO().setSelectSotignCd(sotignCd);
         } else {
            //999に設定
            getTaiouSysAlmWizCLBO().setSotignNm(null);
            getTaiouSysAlmWizCLBO().getTaioualmBO().setSotignCdw(
                    TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT);

            getTaiouSysAlmWizCLBO().setSelectSotignCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT);
         }
         if (getSothisbtCheckBox().isSelected()) {
            //装置種別群名称を設定
            getTaiouSysAlmWizCLBO().setSotisbtNm(sothisbtView);
            //装置種別群ＣＤを設定
            getTaiouSysAlmWizCLBO().getTaioualmBO().setSotisbtCdw(sothisbtCd);
            //選択装置種別群ＣＤを設定
            getTaiouSysAlmWizCLBO().setSelectSotisbtCd(sothisbtCd);
         } else {
            //9999に設定
            getTaiouSysAlmWizCLBO().setSotisbtNm(null);
            getTaiouSysAlmWizCLBO().getTaioualmBO().setSotisbtCdw(
                    TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT);

            getTaiouSysAlmWizCLBO().setSelectSotisbtCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT);
         }

         // CW32-0482 SI(2)追加開始
         // 画面持ち回りデータの設備群・設備種別群ステータスにコンボ設定要を設定
         getTaiouSysAlmWizCLBO().setSotignSbtgnSts(TaiouNoticeInfoWizCLBO.SOTIGN_SBTGN_STS_COMBOSET_REQ);
         // CW32-0482 SI(2)追加終了

         //共通の場合、ビル、監視装置を999に設定
         if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == 0) {
            getTaiouSysAlmWizCLBO().getTaioualmBO().setBillIdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW);
            getTaiouSysAlmWizCLBO().getTaioualmBO().setSotiIdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW);
         }
    }
    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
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
        wizCL.getHead1Label().setText("警報を特定する設備群・設備種別群があれば設定して下さい");
        wizCL.getHead1Label().setForeground(BaseColorConstants.FORE_WIDGETS);

        //フォーカス移動順序を設定
        setFocusControl();

        if (getSotignComboBox().getModel().getSize() == 0) {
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
    }
    /**
    * <p>[概 要]オペレータ初動サポート一覧（新規）以外の場合に画面内容を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    public void initGamenData() {
        //持ち回りデータから装置群・装置種別群のＣＤを取得
        String sotign = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotignCdw());
        String sbtgn = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotisbtCdw());

        int index = 0;

        //装置群のコンボボックスを設定
        if (!sotign.equals(String.valueOf(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT))) {
            getSotignCheckBox().setSelected(true);
            for (int i = 0; i < getSotignComboBox().getItemCount(); i++) {
                if (sotign.equals(getSotignComboBox().getBaseComboBoxItemAt(i).getCode())) {
                    index = i;
                    break;
                }
            }
            getSotignComboBox().setSelectedIndex(index);
        }

        index = 0;
        //装置種別群のコンボボックスを設定
        if (!sbtgn.equals(String.valueOf(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT))) {
            getSothisbtCheckBox().setSelected(true);
            for (int i = 0; i < getSothisbtComboBox().getItemCount(); i++) {
                if (sbtgn.equals(getSothisbtComboBox().getBaseComboBoxItemAt(i).getCode())) {
                   index = i;
                   break;
                }
            }
            getSothisbtComboBox().setSelectedIndex(index);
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

           //設備群＋設備種別群
           if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTIGN_SOTISBT) {
               List sotignList = listGetResBO.getSotignComboList();
               setSotignList(sotignList);
               getTaiouSysAlmWizCLBO().setSotignComboList(sotignList);

               List sotisbtList = listGetResBO.getSothisbtComboList();
               setSotisbtList(sotisbtList);
               getTaiouSysAlmWizCLBO().setSotisbtComboList(sotisbtList);

           }

           // 設備種別群
           if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT) {
               List sotisbtList = listGetResBO.getSothisbtComboList();
               setSotisbtList(sotisbtList);
               getTaiouSysAlmWizCLBO().setSotisbtComboList(sotisbtList);
           }
        }

        ////初期表示の場合、一回表示
        if (initFlg) {
            //画面持ち回りデータの起動元種別が変更（２または４）の場合、 画面を設定
            if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE
                     || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_CHANGE) {
                initGamenData();
            }
            initFlg = false;
        }
    }
    /**
     * <p>[概 要] コンボボックス内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class SotigniListDataListener implements ListDataListener {

        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void contentsChanged(ListDataEvent newE) {
            if (!initFlg && newE.getSource().equals(getSotignComboBox().getModel())) {

                //コンボ・一覧リスト取得要求BO作成
                OpeFstActSptComComboListGetReqBO listGetReqBO = new OpeFstActSptComComboListGetReqBO();

                //画面持ち回りデータを元にコンボ・一覧リスト取得要求パラメータを設定
                //要求種別
                listGetReqBO.setReqSbt(1); //１：コンボリスト取得

                //コンボリスト種別　　５：設備種別群コンボリストを設定
                int []comboSbtList = new int[1];
                comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT;
                listGetReqBO.setComboSbt(comboSbtList);

                // 一覧リスト種別      NULL：なしを設定
                listGetReqBO.setListSbt(null);

                //選択ＯＰＣ
                listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
                listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

                //装置群ＣＤ
                int sisnkaiSotCd = Integer.parseInt(getSotignComboBox().getSelectedCode());
                listGetReqBO.setSotignCd(sisnkaiSotCd);

                listGetReqBO.setMessageId("BM0203");
                sendMessage(listGetReqBO);

                //警報種別群チェックボックスをチェックなしに設定
                getSothisbtCheckBox().setSelected(false);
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
}

/*
 * $Log: TaiouNoticeInfoWizSotignSbtgnSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */