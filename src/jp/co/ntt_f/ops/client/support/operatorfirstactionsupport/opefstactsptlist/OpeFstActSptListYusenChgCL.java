package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractListModel;
import javax.swing.ImageIcon;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListYusenChgReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListYusenChgResBO;

/**
 * <p>[概 要] 優先順位変更画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 */
public class OpeFstActSptListYusenChgCL extends AbstractFrame implements ListSelectionListener, ActionListener {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListYusenChgCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    public static final String FUNCTION_ID = "M010104";

    /**
     * 機能名に画面名を設定します。
     */
    public static final String FUNCTION_NAME = "優先順位変更";
    /**
     * 削除済みエラーの場合
     */
    public static final int DIALOG_RES_EXISTERR = 1;
    /**
     * 何もしない
     */
    public static final int DIALOG_DO_NOTHING = 0;
    /**
     * 画面閉じる
     */
    public static final int DIALOG_GAME_CLOSE = 99;
    /**
     * ソート画面の親(フレーム)を設定します。
     */
    private OpeFstActSptListCL parentFrame = null;

    /**
     * 並び替え優先度リストボックスです。
     */
    private JList listSortOrder = null;

    /**
     * 並び替え優先度リストボックスデータモデルです。
     */
    private SortListModel sortListModel = null;

    /**
     * 並び替え優先度リストです。
     */
    private ArrayList sortOrder = new ArrayList();

    /**
     * 上ボタンです。
     */
    private BaseButton buttonUp = null;

    /**
     * 下ボタンです。
     */
    private BaseButton buttonDown = null;

    /**
     * OKボタンです。
     */
    private BaseButton buttonOk = null;

    /**
     * キャンセルボタンです。
     */
    private BaseButton buttonCancel = null;
    /**
     * 対応分類・アラーム作成画面間パラメータ
     */
    private OpeFstActSptListTaiouNoticeInfoCP taiouSysalmCP = null;
    /**
     * dialogの種別です。
     */
    protected int dialogStat = NullValueConstants.INT_NULL;
    /**
     *  優先順位変更要求のCS間メッセージです。
     */
    protected OpeFstActSptListYusenChgReqBO reqBO = null;
    /**
     * 優先順位
     */
    protected List sortlist = null;
    /**
     * 結果のCS間メッセージ
     */
    private OpeFstActSptListYusenChgResBO resBO = null;

    /**
     * <p>[概 要] コンストラクタです(フレームから呼び出す場合)。</p>
     * <p>[詳 細] 呼び出し画面のフレーム情報とソート優先度（String配列）を取得、設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame   親フレーム
     */
    public OpeFstActSptListYusenChgCL (AbstractFrame newParentFrame) {

        super();
        parentFrame = (OpeFstActSptListCL) newParentFrame;
        initialize();
        // 親フレームを判定
        if (parentFrame != null) {
            // 親フレームを使用不可能に設定
            parentFrame.setEnabled(false);
        }
    }



    /**
     * <p>[概 要] 画面生成初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 機能IDを設定します。
        setFunctionId(FUNCTION_ID);
        getContentPane().setLayout(null);
        setSize(240 + 25 + 21, 220 + 60);
        setUndecorated(true);
        // スクリーンサイズを取得
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // 画面の中央
        int centerY = new Double(dim.height / 2 - getSize().getHeight() / 2).intValue();
        setLocation(new Double(dim.width / 2 - getSize().getWidth() / 2).intValue(), centerY);
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);

        getContentPane().add(getButtonUp());
        getContentPane().add(getButtonDown());
        getContentPane().add(getButtonOk());
        getContentPane().add(getButtonCancel());
        getContentPane().add(getLabelArrow());
        getContentPane().add(getLabelTitle());
        getContentPane().add(getLabelDown());
        getContentPane().add(getLabelUp());

        getContentPane().add(getListSortOrderScrollPane());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order =
            new BaseFocusTraversalPolicy();
        // 「1番目に優先されるリスト」をフォーカスオーダーの次に設定
        order.addOrderComponent(listSortOrder);
        // 「2番目に優先される上ボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(buttonUp);
        // 「3番目に優先される下ボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(buttonDown);
        // 「4番目に優先されるOKボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(buttonOk);
        // 「5番目に優先されるキャンセルボタン」をフォーカスオーダーの最初に設定
        order.addOrderComponent(buttonCancel);
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    protected void closeActionPerformed(WindowEvent e) {
    }

    /**
     * <p>[概 要]優先度リストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期並び替え優先度
     */
    private JList getListSortOrder() {

        if (listSortOrder == null) {
            listSortOrder = new JList();

            listSortOrder.setFont(FontFactory.getDefaultPlainFont());

            listSortOrder.addListSelectionListener(this);
            listSortOrder.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        }
        return listSortOrder;
    }

    /**
     * <p>[概 要]優先度リストボックススクロールパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リストボックススクロールパネル
     */
    private JScrollPane getListSortOrderScrollPane() {

        JScrollPane listSortOrderScrollPane =
            new JScrollPane(getListSortOrder());
        listSortOrderScrollPane.setSize(160 + 25 + 21, 138 + 60);
        listSortOrderScrollPane.setLocation(30, 30);
        listSortOrderScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        listSortOrderScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        return listSortOrderScrollPane;
    }

    /**
     * <p>[概 要] ＯＫボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＯＫボタン
     */
    private BaseButton getButtonOk() {

        if (this.buttonOk == null) {
            this.buttonOk = new BaseButton("ＯＫ");
            this.buttonOk.setLocation(30, 180 + 60);
            this.buttonOk.setSize(100, 25);
            this.buttonOk.addActionListener(this);
            this.buttonOk.setEnabled(false);
        }
        return this.buttonOk;
    }

    /**
     * <p>[概 要] キャンセルボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キャンセルボタン
     */
    private BaseButton getButtonCancel() {

        if (buttonCancel == null) {
            buttonCancel = new BaseButton("キャンセル");
            buttonCancel.setLocation(120 + 25, 180 + 60);
            buttonCancel.setSize(100, 25);
            buttonCancel.addActionListener(this);

        }
        return buttonCancel;
    }

    /**
     * <p>[概 要] 上ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上ボタン
     */
    private BaseButton getButtonUp() {

        if (buttonUp == null) {
            buttonUp = new BaseButton();
            buttonUp.setIcon(new ImageIcon(ClientCommonPathConstants.
                IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "sort_up.gif"));
            buttonUp.setSize(30, 30);
            buttonUp.setLocation(200 + 25 + 21, 30);
            buttonUp.setEnabled(false);
            buttonUp.addActionListener(this);
        }
        return buttonUp;
    }

    /**
     * <p>[概 要] 下ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下ボタン
     */
    private BaseButton getButtonDown() {

        if (buttonDown == null) {
            buttonDown = new BaseButton();
            buttonDown.setIcon(new ImageIcon(ClientCommonPathConstants.
                IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "sort_down.gif"));
            buttonDown.setSize(30, 30);
            buttonDown.setLocation(200 + 25 + 21, 140 + 60);
            buttonDown.setEnabled(false);
            buttonDown.addActionListener(this);
        }
        return buttonDown;
    }

    /**
     * <p>[概 要] 『高』ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 『高』ラベル
     */
    private BaseLabel getLabelUp() {

        BaseLabel labelUp = new BaseLabel("高");
        labelUp.setSize(20, 20);
        labelUp.setLocation(12, 28);

        return labelUp;
    }

    /**
     * <p>[概 要] 『低』ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 『低』ラベル
     */
    private BaseLabel getLabelDown() {

        BaseLabel labelDown = new BaseLabel("低");
        labelDown.setSize(20, 20);
        labelDown.setLocation(12, 150 + 60);

        return labelDown;
    }

    /**
     * <p>[概 要] 『表示優先度』ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 『表示優先度』ラベル
     */
    private BaseLabel getLabelTitle() {

        BaseLabel labelTitle = new BaseLabel("優先順位");
        labelTitle.setSize(200, 20);
        labelTitle.setLocation(30, 10);

        return labelTitle;
    }

    /**
     * <p>[概 要] 高低用のgifラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 高低用のgifラベル
     */
    private BaseLabel getLabelArrow() {

        BaseLabel labelArrow = new BaseLabel();
        labelArrow.setIcon(new ImageIcon(ClientCommonPathConstants.
            IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "sort_priority.gif"));
        labelArrow.setLocation(10, 50);
        labelArrow.setSize(20, 100 + 60);

        return labelArrow;
    }

    /**
     * <p>[概 要] ソート画面の親フレームを返却</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親フレーム
     */
    public AbstractFrame getParentFrame() {
        return parentFrame;
    }


    /**
     * <p>[概 要] 優先度リストが選択された場合に呼び出される</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
         * @param e 選択された場所
     */
    public void valueChanged(ListSelectionEvent e) {
        if (e.getSource().equals(listSortOrder)) {

            int index = listSortOrder.getSelectedIndex();

            // 最上位のリストアイテムが選択された場合
            if (index == 0) {
                buttonUp.setEnabled(false);
            } else if (index > 0) {
                buttonUp.setEnabled(true);
            }

            // 最下位のリストアイテムが選択された場合
            if (index >= sortListModel.getSize() - 1) {
                buttonDown.setEnabled(false);
            } else {
                buttonDown.setEnabled(true);
            }
            if (index == -1) {
                buttonUp.setEnabled(false);
                buttonDown.setEnabled(false);
            }
            getButtonOk().setEnabled(true);
        }

    }
    /**
     * <p>[概 要] パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSysalmCP 対応分類・アラーム作成画面間パラメータ
     */
    public void recieveParament(OpeFstActSptListTaiouNoticeInfoCP newTaiouSysalmCP) {
        taiouSysalmCP = newTaiouSysalmCP;
        sortlist = new ArrayList();
        if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_TAIOUBUNRUI == taiouSysalmCP
                .getReqSbt()) {
            sortOrder = new ArrayList(taiouSysalmCP.getTaioubunruiList());
            for (int i = 0; i < sortOrder.size(); i++) {
                OpeFstActSptListTaioubunruiListBO taioubunruiListBO = (OpeFstActSptListTaioubunruiListBO) sortOrder
                        .get(i);
                sortlist.add(new Integer(taioubunruiListBO
                        .getTaioubunruiYusen()));
            }
        } else if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_ARAMU == taiouSysalmCP
                .getReqSbt()) {
            sortOrder = new ArrayList(taiouSysalmCP.getSysalmList());
            for (int i = 0; i < sortOrder.size(); i++) {
                OpeFstActSptListNoticeInfoListBO sysalmListBO = (OpeFstActSptListNoticeInfoListBO) sortOrder
                        .get(i);
                sortlist.add(new Integer(sysalmListBO.getAlmYusen()));
            }
        }
        sortListModel = new SortListModel(sortOrder);
        listSortOrder.setModel(sortListModel);
        repaint();
    }

    /**
     * <p>[概 要] 優先度リストデータモデルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private class SortListModel extends AbstractListModel {

        /**
         * リストデータ情報格納変数です。
         */
        ArrayList listItem = null;

        /**
        * <p>[概 要] リストデータを作成する。</p>
        * <p>[詳 細] 特にありません。</p>
        * <p>[備 考] 特にありません。</p>
         * @param getListItem 現在の順序リスト
        */
        public SortListModel(ArrayList getListItem) {
            listItem = getListItem;
        }

        /**
         * <p>[概 要] リスト順位の何番目に変動があったかを返す。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param index 選択された場所
         * @return 移動場所
         */
        public Object remove(int index) {
            return listItem.remove(index);
        }

        /**
         * <p>[概 要] リスト内の文字を移動させる。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param index 選択された場所
         * @param o 選択された文字
         */
        public void add(int index, Object o) {
            listItem.add(index, o);
        }

        /**
         * <p>[概 要] リストのコピーを作成する。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return コピーリスト
         */
        public ArrayList getList() {
            return listItem;
        }

        /**
         * <p>[概 要] リスト内の項目数を返す。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 項目数
         */
        public int getSize() {
            return listItem.size();
        }

        /**
         * <p>[概 要] リストのString文字を返す。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param index 0
         * @return 文字数
         */
        public Object getElementAt(int index) {
            if (listItem.get(index) instanceof OpeFstActSptListTaioubunruiListBO) {
                OpeFstActSptListTaioubunruiListBO listBO = (OpeFstActSptListTaioubunruiListBO) listItem.get(index);
                return listBO.getTaioubunruiNm();
            }
            if (listItem.get(index) instanceof OpeFstActSptListNoticeInfoListBO) {
                OpeFstActSptListNoticeInfoListBO listBO = (OpeFstActSptListNoticeInfoListBO) listItem.get(index);
                return listBO.getAlmNm();
            }
            return listItem.get(index);
        }

    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ボタン押下結果
     */
    public void receiveDialogAnswer(int newAnswer) {
       if (dialogStat == DIALOG_GAME_CLOSE) {
           reqBO.setProcResult(DIALOG_GAME_CLOSE);
           parentFrame.setJokenYusenChgRes(reqBO);
           closeFrame();
       }
       if (dialogStat == DIALOG_RES_EXISTERR) {
           reqBO.setProcResult(DIALOG_RES_EXISTERR);
           parentFrame.setJokenYusenChgRes(reqBO);
           closeFrame();
       }
    }



    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] サブクラスでは、画面生成時に登録した CS 間メッセージのリスナーを
     *            削除して下さい。その後に画面終了を実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        closeFrame();
    }

    /**
     * <p>[概 要] 画面終わる時処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void closeFrame() {
        if (parentFrame != null) {
            // 親フレームを使用可能に設定
            parentFrame.setEnabled(true);
            // 親フレームを最前面に移動
            parentFrame.toFront();
        }
        this.dispose();
    }
    /**
     * <p>[概 要] 結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage オペレータ初動サポート一覧の表示情報検索結果
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {
        resBO = (OpeFstActSptListYusenChgResBO) newResMessage;
        //処理結果正常の場合
        if (OpeFstActSptListYusenChgResBO.PROCRESULT_OK == resBO.getProcResult()) {
            // 画面入力情報をアラーム一覧リストに反映する。（新規の場合、末尾に優先順位をMAX＋１して追加）
            reqBO.setProcResult(OpeFstActSptListYusenChgResBO.PROCRESULT_OK);
            parentFrame.setJokenYusenChgRes(reqBO);
            closeFrame();
        // 処理結果異常（正常以外）の場合
        } else {
            if (resBO.getDialogMessageId().equals("CM01006")) {
                dialogStat = DIALOG_GAME_CLOSE;
            } else if (resBO.getProcResult() == OpeFstActSptListYusenChgResBO.PROC_RESULT_EXISTERR) {
                dialogStat = DIALOG_RES_EXISTERR;
            } else {
                dialogStat = DIALOG_DO_NOTHING;
            }
            BaseDialog dialog = null;
            parentFrame.setJokenYusenChgRes(reqBO);
            //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
            dialog = parentFrame.createDialog(this, DialogConstants.BUTTON_KIND_OK, resBO);
            dialog.showDialog();
        }
    }
    /**
     * <p>[概 要] アクションイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE アクションイベント
     */
    public void actionPerformed(ActionEvent newE) {
        // 上の場合
        if (newE.getSource().equals(getButtonUp())) {
            // 選択されている行と、そのひとつ上を入れ替え
            int i = listSortOrder.getSelectedIndex();
            sortListModel.add(i - 1, sortListModel.remove(i));
            // 選択位置の復元
            listSortOrder.setSelectedIndex(i - 1);
        }
        // 下の場合
        if (newE.getSource().equals(getButtonDown())) {
            // 選択されている行と、そのひとつ下を入れ替え
            int i = listSortOrder.getSelectedIndex();
            sortListModel.add(i + 1, sortListModel.remove(i));
            // 選択位置の復元
            listSortOrder.setSelectedIndex(i + 1);
        }
        // ＯＫの場合
        if (newE.getSource().equals(getButtonOk())) {
            if (changeChk()) {
                reqBO = new OpeFstActSptListYusenChgReqBO();
                //要求種別 パラメータの同項目を設定
                reqBO.setReqSbt(taiouSysalmCP.getReqSbt());
                //選択OPC
                reqBO.setSelectOpcSbtCd(taiouSysalmCP.getSelectOpcSbtCd());
                reqBO.setOpcSbtCd(taiouSysalmCP.getSelectOpcSbtCd());
                // 対応分類
                if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_TAIOUBUNRUI == taiouSysalmCP.getReqSbt()) {
                    for (int i = 0; i < sortOrder.size(); i++) {
                        OpeFstActSptListTaioubunruiListBO taioubunruiListBO =
                            (OpeFstActSptListTaioubunruiListBO) sortOrder.get(i);
                        taioubunruiListBO.setTaioubunruiYusen(i + 1);
                    }
                    reqBO.setTaioubunruiList(sortOrder);
                    // アラーム
                } else if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_ARAMU == taiouSysalmCP
                        .getReqSbt()) {
                    for (int i = 0; i < sortOrder.size(); i++) {
                        OpeFstActSptListNoticeInfoListBO sysalmListBO = (OpeFstActSptListNoticeInfoListBO) sortOrder
                                .get(i);
                        sysalmListBO.setAlmYusen(i + 1);
                    }
                    reqBO.setSysalmList(sortOrder);
                }
                // messageID
                reqBO.setMessageId("BM0104");
                sendMessage(reqBO);
            } else {
                closeActionPerformed();
            }

        }
        // 「キャンセル」ボタン押下の時
        if (newE.getSource().equals(getButtonCancel())) {
            closeActionPerformed();
        }
    }
    /**
     * <p>[概 要] レスト内容変更のことあるを返し。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更
     */
    private boolean changeChk() {
        boolean chkFlg = false;
        // 対応分類
        if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_TAIOUBUNRUI == taiouSysalmCP.getReqSbt()) {
            for (int i = 0; i < sortOrder.size(); i++) {
                OpeFstActSptListTaioubunruiListBO taioubunruiListBO =
                    (OpeFstActSptListTaioubunruiListBO) sortOrder.get(i);
                Integer yusen = (Integer) sortlist.get(i);
                if (taioubunruiListBO.getTaioubunruiYusen() != yusen.intValue()) {
                    chkFlg = true;
                }
            }
            // アラーム
        } else if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_ARAMU == taiouSysalmCP
                .getReqSbt()) {
            for (int i = 0; i < sortOrder.size(); i++) {
                OpeFstActSptListNoticeInfoListBO sysalmListBO = (OpeFstActSptListNoticeInfoListBO) sortOrder
                        .get(i);
                Integer yusen = (Integer) sortlist.get(i);
                if (sysalmListBO.getAlmYusen() != yusen.intValue()) {
                    chkFlg = true;
                }
            }
        }
        return chkFlg;
    }



    /**
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqMessage CS間メッセージ
     */
    public void sendMessage(AbstractCsMessage newReqMessage) {
        OpeFstActSptListExecThread thread = new OpeFstActSptListExecThread(this, newReqMessage);
        thread.start();
    }

}
