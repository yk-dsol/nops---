package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.AbstractTaiouNoticeInfoWizCL;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComTaioubunruiComboBO;

/**
 * <p>[概 要] 対応分類特定のパネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/03 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/03 尹 星晋 初版
 */
public class TaiouNoticeInfoWizTaioubunruiSetupPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizTaioubunruiSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020103";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "アラーム条件名設定";
    /**
     * 対応分類ラベルです。
     */
    private BaseLabel taioubunruiLabel = null;
    /**
     * 対応分類コンボボックスです。
     */
    private BaseComboBox taioubunruiComboBox = null;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL 対応分類・アラーム作成ウィザード画面
     */
    public TaiouNoticeInfoWizTaioubunruiSetupPanel(AbstractTaiouNoticeInfoWizCL newWizCL) {
        super(newWizCL);
        initPanel();
    }
    /**
     * <p>[概 要] 画面実装を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initPanel() {

      this.setBounds(200, 43, 817, 370);
      this.setLayout(null);

      // 対応分類のラベル
      taioubunruiLabel = new BaseLabel();
      taioubunruiLabel.setBounds(10, 10, 90, 20);
      taioubunruiLabel.setText("対応分類：");

      // 対応分類のパネルを作成する。
      this.add(taioubunruiLabel, null);
      this.add(getTaiouBunruiComboBox(), null);
    }
    /**
     * <p>[概 要] 対応分類コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類コンボボックス
     */
    private BaseComboBox getTaiouBunruiComboBox() {
       if (taioubunruiComboBox == null) {
          taioubunruiComboBox = new BaseComboBox();
          taioubunruiComboBox.setBounds(70, 10, 210, 20);
          taioubunruiComboBox.setMaximumRowCount(20);
       }
       return taioubunruiComboBox;
    }
    /**
    * <p>[概 要] 対応分類のコンボボックスを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newTaioubunruiList 対応分類のコンボボックス情報
    */
    private void setTaiouBunruiComboList(List newTaioubunruiList) {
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
       //先頭に空白行
       item = new BaseComboBoxItem("", "0");
       comVector.add(item);
       for (int i = 0; i < newTaioubunruiList.size(); i++) {
          OpeFstActSptComTaioubunruiComboBO taiouComboBo =
             (OpeFstActSptComTaioubunruiComboBO) newTaioubunruiList.get(i);
          sisnkaiCd = String.valueOf(taiouComboBo.getTaioubunruiCd());
          sisnkaiNm = taiouComboBo.getTaioubunruiNm();
          item = new BaseComboBoxItem(sisnkaiNm, sisnkaiCd);
          comVector.add(item);
       }
       cbm = new DefaultComboBoxModel(comVector);
       getTaiouBunruiComboBox().setModel(cbm);
       //県域のコンボボックス変更の処理追加
       TaiouBunruiListDataListener listener = new TaiouBunruiListDataListener();
       cbm.addListDataListener(listener);
    }
    /**
    * <p>[概 要] フォーカス移動順序を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
     protected void setFocusControl() {

        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        order = new BaseFocusTraversalPolicy();
        // 「対応分類コンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(taioubunruiComboBox);
        // 「【キャンセル】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getCancelButton());
        // 「【戻る】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getPreviewButton());
        // 「【次へ】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getNextButton());
        // 「【登録】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getRegisterButton());

        wizCL.setFocusTraversalPolicy(order);

        //画面初期フォーカス設定
        taioubunruiComboBox.requestFocus();
     }
     /**
      * <p>[概 要] コンボボックス内容変更処理です。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
      */
     protected final class TaiouBunruiListDataListener implements ListDataListener {
        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void contentsChanged(ListDataEvent newE) {
            chkPanel();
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
     * <p>[概 要] 「対応分類の特定」画面に遷移することにより起動されるを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getTaiouBunruiComboList() {
        //コンボ・一覧リスト取得要求BO作成
        OpeFstActSptComComboListGetReqBO listGetReqBO = new OpeFstActSptComComboListGetReqBO();

        //画面持ち回りデータを元にコンボ・一覧リスト取得要求パラメータを設定
        //要求種別
        listGetReqBO.setReqSbt(1); //１：コンボリスト取得

        //コンボリスト種別　　７：資産管理会社コンボリストを設定
        int []comboSbtList = new int[1];
        comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_TAIOUBUNRUI;
        listGetReqBO.setComboSbt(comboSbtList);

        // 一覧リスト種別      NULL：なしを設定
        listGetReqBO.setListSbt(null);

        //選択ＯＰＣ
        listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        //ＤＢ処理
        listGetReqBO.setMessageId("BM0203");
        sendMessage(listGetReqBO);
    }
    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
        //「次へ」設定
        //対応分類ＣＤが空白の場合（空白に変更の場合）
        if (getTaiouBunruiComboBox().getModel().getSize() == 0
                || getTaiouBunruiComboBox().getSelectedItem().toString().equals("")) {
            wizCL.disableNextButton();
        } else {
            wizCL.enableNextButton();
        }
        //「戻る」は選択可能を設定
        wizCL.enablePreviewButton();
        //「登録」は選択不可能設定
        wizCL.disableRegisterButton();
    }
    /**
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    private void setCarryData() {

        //対応分類コンボリスト
        String taiouView = getTaiouBunruiComboBox().getSelectedItem().toString();
        int taiouCd = Integer.parseInt(getTaiouBunruiComboBox().getSelectedCode());

        //対応分類コンボリスト設定
        getTaiouSysAlmWizCLBO().setTaioubunruiNmw(taiouView);
        getTaiouSysAlmWizCLBO().getTaioualmBO().setTaioubunruiCdw(taiouCd);

        //ビルＩＤ
        getTaiouSysAlmWizCLBO().getTaioualmBO().setBillIdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW);
        //監視装置ＩＤ
        getTaiouSysAlmWizCLBO().getTaioualmBO().setSotiIdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW);
        //ビル資産管理会社ＣＤ
        getTaiouSysAlmWizCLBO().getTaioualmBO().setSisnkaiBillCdw(
                TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW);
        //装置資産管理会社ＣＤ
        getTaiouSysAlmWizCLBO().getTaioualmBO().setSisnkaiSotCdw(
                TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW);
        //装置群ＣＤ
        getTaiouSysAlmWizCLBO().getTaioualmBO().setSotignCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT);
        //装置種別群ＣＤ
        getTaiouSysAlmWizCLBO().getTaioualmBO().setSotisbtCdw(
                TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT);

        //設定警報内容リスト
        getTaiouSysAlmWizCLBO().setSetupKeihouList(getKeihouNaiyoNoData());
    }
    /**
     * <p>[概 要] 設定警報内容一覧リストを初期値に設定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouNaiyoList 警報内容リスト
     */
    private List getKeihouNaiyoNoData() {
        List keihouNaiyoList = new ArrayList();
        OpeFstActSptComKeihouNaiyoListBO keihouNaiyo = new OpeFstActSptComKeihouNaiyoListBO();

        //警報種別ＣＤ
        keihouNaiyo.setKeihousbtCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW);
        //警報内容ＣＤ
        keihouNaiyo.setKeihouCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW);
        //警報識別ＣＤ
        keihouNaiyo.setKeihouSibtCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW);
        //警報識別詳細ＣＤ
        keihouNaiyo.setKeihouSistCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW);

        keihouNaiyoList.add(keihouNaiyo);
        return keihouNaiyoList;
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
        wizCL.getHead1Label().setText("アラームの条件となる対応分類を設定して下さい");
        wizCL.getHead1Label().setForeground(BaseColorConstants.FORE_WIDGETS);
        wizCL.getHead2Label().setText("");

        //フォーカス移動順序を設定
        setFocusControl();

        if (getTaiouBunruiComboBox().getModel().getSize() == 0) {
            //対応分類コンボリスト取得
            getTaiouBunruiComboList();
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
     * <p>[概 要] オペレータ初動サポート一覧（新規）以外の場合に画面内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initGamenData() {
        //持ち回りデータから対応分類ＣＤを取得
        String taioubunruiCd = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getTaioubunruiCdw());

        if (!taioubunruiCd.equals(String.valueOf(TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW))) {
            int index = 0;
            //取得したＣＤとコンボボックスリストのＣＤと一致するＣＤを検索
            for (int i = 0; i < getTaiouBunruiComboBox().getItemCount(); i++) {
                if (taioubunruiCd.equals(getTaiouBunruiComboBox().getBaseComboBoxItemAt(i).getCode())) {
                   index = i;
                   break;
                }
            }
            getTaiouBunruiComboBox().setSelectedIndex(index);
        }
        chkPanel();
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

            //対応分類
            if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_TAIOUBUNRUI) {
                List taioubunruiList = listGetResBO.getTaioubunruiComboList();
                setTaiouBunruiComboList(taioubunruiList);
            }
        }
        //変更の場合コンボボックスのアイテム設定
        //画面持ち回りデータの起動元種別が変更（４）の場合、 画面を設定
        if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_CHANGE) {
            initGamenData();
        }
    }
}

/*
 * $Log: TaiouNoticeInfoWizTaioubunruiSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */