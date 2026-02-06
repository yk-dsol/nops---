package jp.co.ntt_f.ops.client.support.general.sort.framelesssort;

import javax.swing.JList;
import javax.swing.ImageIcon;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

import java.util.List;
import java.util.ArrayList;
import javax.swing.AbstractListModel;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
import jp.co.ntt_f.ops.client.base.util.FontFactory;

import java.awt.event.WindowEvent;
import java.awt.event.ActionEvent;
import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;

/**
 * <p>[概 要] ソート画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2006/12/26 v2_2-2 新規
 *            2012/03/30 II-V1-4 変更</p>
 * <p>Copyright(c) 2006,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/26　大久保彰  初版
 * @author 2012/03/30 水野 陽一 II-V1-4 変更
 */
public class FramelessSortCL extends AbstractDialog implements ListSelectionListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FramelessSortCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能 ID にソートの画面 ID を設定します。
     */
    private static final String FUNCTION_ID = "I030101";

    /**
     * 機能名にソート画面名を設定します。
     */
    private static final String FUNCTION_NAME = "並べ替え条件入力";

    /**
     * ソート画面の親(ダイアログ)を設定します。
     */
    private AbstractDialog parentDialog = null;

    /**
     * ソート画面の親(フレーム)を設定します。
     */
    private AbstractFrame parentFrame = null;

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
     * 遷移パラメータ情報です。
     */
    private FramelessSortCP framelessSortCP = null;

    /**
     * OKボタンです。
     */
    private BaseButton buttonOk = null;

    /**
     * キャンセルボタンです。
     */
    private BaseButton buttonCancel = null;

    /**
     * <p>[概 要] コンストラクタです(ダイアログから呼び出す場合)。</p>
     * <p>[詳 細] 呼び出し画面のダイアログ情報とソート優先度（String配列）を取得、設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentDialog 親ダイアログ
     * @param newSortOeder    初期ソート優先度
     */
    public FramelessSortCL (AbstractDialog newParentDialog, ArrayList newSortOeder) {

        super();
        parentDialog = newParentDialog;
        sortOrder = new ArrayList(newSortOeder);
        framelessSortCP = new FramelessSortCP(sortOrder);
        initialize();
    }

    /**
     * <p>[概 要] コンストラクタです(フレームから呼び出す場合)。</p>
     * <p>[詳 細] 呼び出し画面のフレーム情報とソート優先度（String配列）を取得、設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame   親フレーム
     * @param newSortOeder    初期ソート優先度
     */
    public FramelessSortCL (AbstractFrame newParentFrame, ArrayList newSortOeder) {

        super();
        parentFrame = newParentFrame;
        sortOrder = new ArrayList(newSortOeder);
        framelessSortCP = new FramelessSortCP(sortOrder);
        initialize();
    }

    /**
     * <p>[概 要] コンストラクタです(ダイアログから呼び出す場合)。</p>
     * <p>[詳 細] 呼び出し画面のダイアログ情報とソート優先度（String配列）を取得、設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentDialog 親ダイアログ
     * @param newSortOeder    初期ソート優先度
     * @param modalflg        モーダルフラグ
     */
    public FramelessSortCL (AbstractDialog newParentDialog, ArrayList newSortOeder, boolean modalflg) {

        super(newParentDialog);
        parentDialog = newParentDialog;
        sortOrder = new ArrayList(newSortOeder);
        framelessSortCP = new FramelessSortCP(sortOrder);
        initialize();
    }

    /**
     * <p>[概 要] コンストラクタです(フレームから呼び出す場合)。</p>
     * <p>[詳 細] 呼び出し画面のフレーム情報とソート優先度（String配列）を取得、設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame   親フレーム
     * @param newSortOeder    初期ソート優先度
     * @param modalflg        モーダルフラグ
     */
    public FramelessSortCL (AbstractFrame newParentFrame, ArrayList newSortOeder, boolean modalflg) {

        super(newParentFrame);
        parentFrame = newParentFrame;
        sortOrder = new ArrayList(newSortOeder);
        framelessSortCP = new FramelessSortCP(sortOrder);
        initialize();
    }

    /**
     * <p>[概 要] 画面生成初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        getContentPane().setLayout(null);
        setSize(240, 220);
        setUndecorated(true);

        // II-V1-4 変更行
        // setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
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
        // 「1番目に優先されるキャンセルボタン」をフォーカスオーダーの最初に設定
        order.addOrderComponent(buttonCancel);
        // 「2番目に優先されるリスト」をフォーカスオーダーの次に設定
        order.addOrderComponent(listSortOrder);
        // 「1番目に優先される上ボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(buttonUp);
        // 「2番目に優先される下ボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(buttonDown);
        // 「2番目に優先されるOKボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(buttonOk);
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
     * @param e アクションイベント
     */
    protected void buttonActionPerformed(ActionEvent e) {

        // OKボタンの場合
        if (e.getSource() == buttonOk) {
            // ソート画面遷移パラメータの変更前優先度を退避します(比較用)。
            FramelessSortCP.save(sortListModel.getList());
            // ソート呼び出し元画面へ結果を通知します。
            if (parentDialog != null) {
                ((ICallBackFramelessSort)parentDialog).
                callBackFramelessSort(framelessSortCP, true);
            }
            if (parentFrame != null) {
                ((ICallBackFramelessSort)parentFrame).
                callBackFramelessSort(framelessSortCP, true);
            }
            this.closeDialog();

        // キャンセルボタンの場合
        } else if (e.getSource() == buttonCancel) {
            // ソート呼び出し元画面へ結果を通知します。
            if (parentDialog != null) {
                ((ICallBackFramelessSort)parentDialog).
                callBackFramelessSort(framelessSortCP, false);
            }
            if (parentFrame != null) {
                ((ICallBackFramelessSort)parentFrame).
                callBackFramelessSort(framelessSortCP, false);
            }
            this.closeDialog();

        // 上の場合
        } else if (e.getSource() == buttonUp) {
            // 選択されている行と、そのひとつ上を入れ替え
            int i = listSortOrder.getSelectedIndex();
            sortListModel.add(i - 1, sortListModel.remove(i));
            // 選択位置の復元
            listSortOrder.setSelectedIndex(i - 1);

        // 下の場合
        } else if (e.getSource() == buttonDown) {
            // 選択されている行と、そのひとつ下を入れ替え
            int i = listSortOrder.getSelectedIndex();
            sortListModel.add(i + 1, sortListModel.remove(i));
            // 選択位置の復元
            listSortOrder.setSelectedIndex(i + 1);
        }
    }

    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    protected void closeActionPerformed(WindowEvent e) {

        // 並べ替え条件入力画面を終了
        this.closeDialog();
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

            sortListModel = new SortListModel(sortOrder);
            listSortOrder.setModel(sortListModel);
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
        listSortOrderScrollPane.setSize(160, 140);
        listSortOrderScrollPane.setLocation(30, 30);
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
            this.buttonOk.setLocation(10, 180);
            this.buttonOk.setSize(100, 25);
            this.buttonOk.addActionListener(new DialogButtonAdapter(this));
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
            buttonCancel.setLocation(120, 180);
            buttonCancel.setSize(100, 25);
            buttonCancel.addActionListener(new DialogButtonAdapter(this));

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
            buttonUp.setLocation(200, 30);
            buttonUp.setEnabled(false);
            buttonUp.addActionListener(new DialogButtonAdapter(this));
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
            buttonDown.setLocation(200, 140);
            buttonDown.setEnabled(false);
            buttonDown.addActionListener(new DialogButtonAdapter(this));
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
        labelDown.setLocation(12, 150);

        return labelDown;
    }

    /**
     * <p>[概 要] 『表示優先度』ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 『表示優先度』ラベル
     */
    private BaseLabel getLabelTitle() {

        BaseLabel labelTitle = new BaseLabel("表示優先度");
        labelTitle.setSize(200, 20);
        labelTitle.setLocation(20, 10);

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
        labelArrow.setSize(20, 100);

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
     * <p>[概 要] ソート画面の親ダイアログを返却</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親ダイアログ
     */
    public AbstractDialog getParentDialog() {
        return parentDialog;
    }

    /**
     * <p>[概 要] 優先度リストが選択された場合に呼び出される</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
         * @param e 選択された場所
     */
    public void valueChanged(ListSelectionEvent e) {
        if (e.getSource() == listSortOrder) {

            int index = listSortOrder.getSelectedIndex();

            // 最上位のリストアイテムが選択された場合
            if (index <= 0) {
                buttonUp.setEnabled(false);
            } else {
                buttonUp.setEnabled(true);
            }

            // 最下位のリストアイテムが選択された場合
            if (index >= sortListModel.getSize() - 1) {
                buttonDown.setEnabled(false);
            } else {
                buttonDown.setEnabled(true);
            }

        }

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
        public SortListModel(List getListItem) {
            listItem = new ArrayList(getListItem);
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
            return listItem.get(index);
        }

    }

}

/*
 * $Log: FramelessSortCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 * Revision 1.1  2007/01/29 04:37:30  y-nakajima
 * CD Complete （パッケージ名修正、共通部品Class名修正）
 *
 * Revision 1.1  2007/01/19 13:11:46  y-nakajima
 * CD Complete ソート画面修正
 *
 */
