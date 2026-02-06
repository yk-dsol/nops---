package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.AbstractListModel;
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
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListJokenMoveReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListJokenMoveResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiListBO;

/**
 * <p>[概 要] 移動先選択画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/27 CW32-0437 SI修正。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 * @author 2008/03/27 胡 佳平 CW32-0437 SI修正
 */
public class OpeFstActSptListJokenMoveCL extends AbstractFrame implements ActionListener, ListSelectionListener {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListJokenMoveCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    public static final String FUNCTION_ID = "M010105";

    /**
     * 機能名に画面名を設定します。
     */
    public static final String FUNCTION_NAME = "移動先選択";
    /**
     * 異常です。
     */
    public static final int PROCRESULT_ERR = 9;

    /**
     * ソート画面の親(フレーム)を設定します。
     */
    private OpeFstActSptListCL parentFrame = null;

    /**
     * リストボックスです。
     */
    private JList listMoveOrder = null;

    /**
     * リストボックスデータモデルです。
     */
    private MoveListModel moveListModel = null;

    /**
     * リストです。
     */
    private ArrayList moveOrder = new ArrayList();
    /**
     * dialogの種別です。
     */
    protected int dialogStat = NullValueConstants.INT_NULL;

    // CW32-0437 SI追加開始
    /**
     * 重複エラーの場合
     */
    public static final int DIALOG_RES_REPEATERR = 2;
    // CW32-0437 SI開始終了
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
     * 移動元対応分類ＣＤ/アラームＩＤです。
     */
    private long moveFromTaioubunruiCdAlmId = NullValueConstants.LONG_NULL;
    /**
     * 移動元対応分類名称/アラーム名称です。
     */
    private String moveFromTaioubunruiNmAlmNm = null;
    /**
     * 移動先対応分類ＣＤ/アラームＩＤです。
     */
    private long moveToTaioubunruiCdAlmId = NullValueConstants.LONG_NULL;
    /**
     * 移動先対応分類名称/アラーム名称です。
     */
    private String moveToTaioubunruiNmAlmNm = null;
    /**
     * 条件移動先設定要求のCS間メッセージです。
     */
    private OpeFstActSptListJokenMoveReqBO reqBO = null;
    /**
     * <p>[概 要] コンストラクタです(フレームから呼び出す場合)。</p>
     * <p>[詳 細] 呼び出し画面のフレーム情報とソート優先度（String配列）を取得、設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame   親フレーム
     */
    public OpeFstActSptListJokenMoveCL (AbstractFrame newParentFrame) {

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
        getContentPane().add(getButtonOk());
        getContentPane().add(getButtonCancel());
        getContentPane().add(getLabelTitle());
        getContentPane().add(getListMoveOrderScrollPane());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order =
            new BaseFocusTraversalPolicy();
        order.addOrderComponent(listMoveOrder);
        order.addOrderComponent(buttonOk);
        order.addOrderComponent(buttonCancel);
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] 移動リストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期並び替え優先度
     */
    private JList getListMoveOrder() {

        if (listMoveOrder == null) {
            listMoveOrder = new JList();

            moveListModel = new MoveListModel(moveOrder);
            listMoveOrder.setModel(moveListModel);
            listMoveOrder.setFont(FontFactory.getDefaultPlainFont());

            listMoveOrder.getSelectionModel().addListSelectionListener(this);
            listMoveOrder.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        }
        return listMoveOrder;
    }

    /**
     * <p>[概 要] 移動リストボックススクロールパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リストボックススクロールパネル
     */
    private JScrollPane getListMoveOrderScrollPane() {

        JScrollPane listMoveOrderScrollPane =
            new JScrollPane(getListMoveOrder());
        listMoveOrderScrollPane.setSize(160 + 25 + 21, 138 + 60);
        listMoveOrderScrollPane.setLocation(30, 30);
        listMoveOrderScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        listMoveOrderScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        return listMoveOrderScrollPane;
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
            buttonOk.setEnabled(false);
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
     * <p>[概 要] 『表示優先度』ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 『表示優先度』ラベル
     */
    private BaseLabel getLabelTitle() {

        BaseLabel labelTitle = new BaseLabel("移動先");
        labelTitle.setSize(200, 20);
        labelTitle.setLocation(30, 10);

        return labelTitle;
    }


    /**
     * <p>[概 要] 画面の親フレームを返却</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親フレーム
     */
    public AbstractFrame getParentFrame() {
        return parentFrame;
    }



    /**
     * <p>[概 要] 選択された場合に呼び出される</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
         * @param e 選択された場所
     */
    public void valueChanged(ListSelectionEvent e) {
        if (e.getSource().equals(listMoveOrder.getSelectionModel())) {
            getButtonOk().setEnabled(true);
        }

    }

    /**
     * <p>[概 要] リストデータモデルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private class MoveListModel extends AbstractListModel {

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
        public MoveListModel(ArrayList getListItem) {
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
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ボタン押下結果
     */
    public void receiveDialogAnswer(int newAnswer) {
        if (dialogStat == DIALOG_GAME_CLOSE) {
            reqBO.setProcResult(DIALOG_GAME_CLOSE);
            parentFrame.setJokenMoveRes(reqBO);
            closeFrame();
        }
        // CW32-0437 SI修正開始
        //if (dialogStat == DIALOG_RES_EXISTERR) {
        //    reqBO.setProcResult(DIALOG_RES_EXISTERR);
        // 削除済みエラー、または重複エラーの場合
        if (dialogStat == DIALOG_RES_EXISTERR || dialogStat == DIALOG_RES_REPEATERR) {
            reqBO.setProcResult(dialogStat);
        // CW32-0437 SI修正開始
            parentFrame.setJokenMoveRes(reqBO);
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
     * <p>[概 要] アクションイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE アクションイベント
     */
    public void actionPerformed(ActionEvent newE) {
        // 「ＯＫ」ボタン押下の時
        if (newE.getSource().equals(getButtonOk())) {
            reqBO = new OpeFstActSptListJokenMoveReqBO();
            // 要求種別 パラメータの同項目を設定
            reqBO.setReqSbt(taiouSysalmCP.getReqSbt());
            // 選択OPC
            reqBO.setSelectOpcSbtCd(taiouSysalmCP.getSelectOpcSbtCd());
            reqBO.setOpcSbtCd(taiouSysalmCP.getSelectOpcSbtCd());

            // messageID
            reqBO.setMessageId("BM0105");

            // 移動元対応分類ＣＤ/アラームＩＤ
            reqBO.setMoveFromTaioubunruiCdAlmId(moveFromTaioubunruiCdAlmId);
            reqBO.setMoveFromTaioubunruiNmAlmNm(moveFromTaioubunruiNmAlmNm);
            // 移動先対応分類ＣＤ/アラームＩＤ
            int index = getListMoveOrder().getSelectedIndex();
            if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_TAIOUBUNRUI == taiouSysalmCP.getReqSbt()) {
                OpeFstActSptListTaioubunruiListBO taioubunruiListBO = (OpeFstActSptListTaioubunruiListBO) moveOrder
                        .get(index);
                // 移動先対応分類ＣＤを設定
                moveToTaioubunruiCdAlmId = taioubunruiListBO.getTaioubunruiCd();
                // 移動先対応分類名称を設定
                moveToTaioubunruiNmAlmNm = taioubunruiListBO.getTaioubunruiNm();
            } else if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_ARAMU == taiouSysalmCP.getReqSbt()) {
                OpeFstActSptListNoticeInfoListBO sysalmListBO = (OpeFstActSptListNoticeInfoListBO) moveOrder
                        .get(index);
                // アラームＩＤを設定
                moveToTaioubunruiCdAlmId = sysalmListBO.getAlmID();
                // アラーム名称を設定
                moveToTaioubunruiNmAlmNm = sysalmListBO.getAlmNm();
            }
            reqBO.setMoveToTaioubunruiCdAlmId(moveToTaioubunruiCdAlmId);
            reqBO.setMoveToTaioubunruiNmAlmNm(moveToTaioubunruiNmAlmNm);
            // 条件ID
            if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_TAIOUBUNRUI == taiouSysalmCP.getReqSbt()) {
                // 対応分類一覧リスト
                reqBO.setTaioubunruiJokenList(taiouSysalmCP.getTaioubunruiJokenList());
            } else if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_ARAMU == taiouSysalmCP.getReqSbt()) {
                // アラーム一覧リスト
                reqBO.setSysalmJokenList(taiouSysalmCP.getSysalmJokenList());
            }
            sendMessage(reqBO);
        }
        // 「キャンセル」ボタン押下の時
        if (newE.getSource().equals(getButtonCancel())) {
            closeActionPerformed();
        }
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
    /**
     * <p>[概 要] パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSysalmCP 対応分類・アラーム作成画面間パラメータ
     */
    public void recieveParament(OpeFstActSptListTaiouNoticeInfoCP newTaiouSysalmCP) {
        taiouSysalmCP = newTaiouSysalmCP;
        // 対応分類一覧リスト 移動元は非表示
        if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_TAIOUBUNRUI == taiouSysalmCP.getReqSbt()) {
            OpeFstActSptListTaioubunruiListBO listBO = taiouSysalmCP.getTaioubunruiListBO();
            moveFromTaioubunruiCdAlmId = listBO.getTaioubunruiCd();
            moveOrder = new ArrayList();
            for (int i = 0; i < taiouSysalmCP.getTaioubunruiList().size(); i++) {
                OpeFstActSptListTaioubunruiListBO taioubunruiListBO = (OpeFstActSptListTaioubunruiListBO) taiouSysalmCP
                        .getTaioubunruiList().get(i);
                if (taioubunruiListBO.getTaioubunruiCd() != listBO.getTaioubunruiCd()) {
                    moveOrder.add(taioubunruiListBO);
                } else {
                    // 移動元対応分類名称を設定する
                    moveFromTaioubunruiNmAlmNm = taioubunruiListBO.getTaioubunruiNm();
                }
            }
        // アラーム一覧リスト 移動元は非表示
        } else if (OpeFstActSptListTaiouNoticeInfoCP.REQSBT_ARAMU == taiouSysalmCP.getReqSbt()) {
            OpeFstActSptListNoticeInfoListBO listBO = taiouSysalmCP.getNoticeInfoListBO();
            moveOrder = new ArrayList();
            moveFromTaioubunruiCdAlmId = listBO.getAlmID();
            for (int i = 0; i < taiouSysalmCP.getSysalmList().size(); i++) {
                OpeFstActSptListNoticeInfoListBO sysalmListBO = (OpeFstActSptListNoticeInfoListBO) taiouSysalmCP
                        .getSysalmList().get(i);
                if (sysalmListBO.getAlmID() != listBO.getAlmID()) {
                    moveOrder.add(sysalmListBO);
                } else {
                    // アラーム名称を設定する
                    moveFromTaioubunruiNmAlmNm = sysalmListBO.getAlmNm();
                }
            }
        }
        moveListModel = new MoveListModel(moveOrder);
        listMoveOrder.setModel(moveListModel);
        repaint();
    }
    /**
     * <p>[概 要] 結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage オペレータ初動サポート一覧の表示情報検索結果
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {
        OpeFstActSptListJokenMoveResBO resBO = (OpeFstActSptListJokenMoveResBO) newResMessage;
        //処理結果正常の場合
        if (OpeFstActSptListJokenMoveResBO.PROCRESULT_OK == resBO.getProcResult()) {
            reqBO.setProcResult(OpeFstActSptListJokenMoveResBO.PROCRESULT_OK);
            parentFrame.setJokenMoveRes(reqBO);
            closeFrame();
        // 処理結果異常（正常以外）の場合
        } else {
            if (resBO.getDialogMessageId().equals("CM01006")) {
                dialogStat = DIALOG_GAME_CLOSE;
            } else if (resBO.getProcResult() == OpeFstActSptListJokenMoveResBO.PROC_RESULT_EXISTERR) {
                dialogStat = DIALOG_RES_EXISTERR;
            // CW32-0437 SI追加開始
            } else if (resBO.getProcResult() == OpeFstActSptListJokenMoveResBO.PROCRESULT_REPEATCHKERR) {
                dialogStat = DIALOG_RES_REPEATERR;
            // CW32-0437 SI開始終了
            } else {
                dialogStat = DIALOG_DO_NOTHING;
            }
            BaseDialog dialog = null;
            //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
            dialog = parentFrame.createDialog(this, DialogConstants.BUTTON_KIND_OK, resBO);
            dialog.showDialog();
        }
    }
}

/*
 * $Log: OpeFstActSptListJokenMoveCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
