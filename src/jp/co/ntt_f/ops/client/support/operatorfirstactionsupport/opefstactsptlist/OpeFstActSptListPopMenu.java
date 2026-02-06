package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.EventObject;

import javax.swing.ListSelectionModel;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] オペレータ初動サポート一覧画面用popupメニュー</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/02/15 v3_2-35 新規</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/02/15 胡 佳平 初版
 */
public class OpeFstActSptListPopMenu extends BasePopupMenu {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListPopMenu.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 新規追加のpopupメニューです。
     */
    protected BaseMenuItem popmenuItemAdd = null;
    /**
     * 条件追加のpopupメニューです。
     */
    protected BaseMenuItem popmenuItemCond = null;
    /**
     * 変更のpopupメニューです。
     */
    protected BaseMenuItem popmenuItemChange = null;
    /**
     * 削除のpopupメニューです。
     */
    protected BaseMenuItem popmenuItemDelete = null;
    /**
     * 優先順位変更のpopupメニューです。
     */
    protected BaseMenuItem popmenuItemSort = null;
    /**
     * 移動のpopupメニューです。
     */
    protected BaseMenuItem popmenuItemMove = null;
    /**
     * オペレータ初動サポート一覧画面です。
     */
    private OpeFstActSptListCL parent = null;
    /**
     * ポップアップメニューが表示されるコンポーネントです。
     */
    private Component invoker = null;
    /**
     * ポップアップメニューを表示する呼び出しコンポーネントの x 座標です。
     */
    private int x = NullValueConstants.INT_NULL;
    /**
     * ポップアップメニューを表示する呼び出しコンポーネントの y 座標です。
     */
    private int y = NullValueConstants.INT_NULL;
    /**
     * popupMenu出しFlagです。
     */
    protected boolean popupMenuFlg = false;
    /**
     * <p> [概 要] コンストラクタです。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     * @param newParent オペレータ初動サポート一覧画面
     */
    public OpeFstActSptListPopMenu(OpeFstActSptListCL newParent) {
        super();
        this.add(getPopmenuItemAdd());
        this.add(getPopmenuItemCond());
        this.add(getPopmenuItemChange());
        this.add(getPopmenuItemDelete());
        this.add(getPopmenuItemSort());
        this.add(getPopmenuItemMove());
        parent = newParent;
    }
    /**
     * <p>[概 要] 新規追加のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新規追加のpopupメニュー
     */
    public Component getPopmenuItemAdd() {
        if (popmenuItemAdd == null) {
            popmenuItemAdd = new BaseMenuItem("新規追加");
            popmenuItemAdd.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.newProc();
                }
             });
        }
        return popmenuItemAdd;
    }
    /**
     * <p>[概 要] 移動のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 移動のpopupメニュー
     */
    public BaseMenuItem getPopmenuItemMove() {
        if (popmenuItemMove == null) {
            popmenuItemMove = new BaseMenuItem("移動");
            popmenuItemMove.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.moveJouken();
                }
             });
        }
        return popmenuItemMove;
    }
    /**
     * <p>[概 要] 優先順位変更のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 優先順位変更のpopupメニュー
     */
    public Component getPopmenuItemSort() {
        if (popmenuItemSort == null) {
            popmenuItemSort = new BaseMenuItem("優先順位変更");
            popmenuItemSort.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.sortProc();
                }
             });
        }
        return popmenuItemSort;
    }
    /**
     * <p>[概 要] 削除のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除のpopupメニュー
     */
    public Component getPopmenuItemDelete() {
        if (popmenuItemDelete == null) {
            popmenuItemDelete = new BaseMenuItem("削除");
            popmenuItemDelete.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.delProc();
                }
             });
        }
        return popmenuItemDelete;
    }
    /**
     * <p>[概 要] 変更のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更のpopupメニュー
     */
    public Component getPopmenuItemChange() {
        if (popmenuItemChange == null) {
            popmenuItemChange = new BaseMenuItem("変更");
            popmenuItemChange.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.changeProc();
                }
             });
        }
        return popmenuItemChange;
    }
    /**
     * <p>[概 要] 条件追加のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 条件追加のpopupメニュー
     */
    public Component getPopmenuItemCond() {
        if (popmenuItemCond == null) {
            popmenuItemCond = new BaseMenuItem("条件追加");
            popmenuItemCond.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.condProc();
                }
             });
        }
        return popmenuItemCond;
    }
    /**
     * <p>[概 要] メニュー内容変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE イベント
     */
    public void changeMenuStat(EventObject newE) {
        // tree選択の場合
        if (newE.getSource().equals(parent.getTree())) {
            // root node選択の場合
            if (parent.isRoot()) {
                getPopmenuItemAdd().setVisible(false);
                getPopmenuItemAdd().setEnabled(false);
                getPopmenuItemCond().setVisible(false);
                getPopmenuItemCond().setEnabled(false);
                getPopmenuItemChange().setVisible(false);
                getPopmenuItemChange().setEnabled(false);
                getPopmenuItemDelete().setVisible(false);
                getPopmenuItemDelete().setEnabled(false);
                getPopmenuItemSort().setVisible(false);
                getPopmenuItemSort().setEnabled(false);
                getPopmenuItemMove().setVisible(false);
                getPopmenuItemMove().setEnabled(false);
            }
            // 「対応分類」選択
            if (parent.isTaiou()) {
                getPopmenuItemAdd().setVisible(true);
                getPopmenuItemAdd().setEnabled(true);
                getPopmenuItemCond().setVisible(false);
                getPopmenuItemCond().setEnabled(false);
                getPopmenuItemChange().setVisible(false);
                getPopmenuItemChange().setEnabled(false);
                getPopmenuItemDelete().setVisible(false);
                getPopmenuItemDelete().setEnabled(false);
                if (parent.getTaiouTreeNode().getChildCount() > 1) {
                    getPopmenuItemSort().setVisible(true);
                    getPopmenuItemSort().setEnabled(true);
                } else {
                    getPopmenuItemSort().setVisible(false);
                    getPopmenuItemSort().setEnabled(false);
                }
                getPopmenuItemMove().setVisible(false);
                getPopmenuItemMove().setEnabled(false);
            }
            // 「アラーム」選択
            if (parent.isAlarm()) {
                getPopmenuItemAdd().setVisible(true);
                getPopmenuItemAdd().setEnabled(true);
                getPopmenuItemCond().setVisible(false);
                getPopmenuItemCond().setEnabled(false);
                getPopmenuItemChange().setVisible(false);
                getPopmenuItemChange().setEnabled(false);
                getPopmenuItemDelete().setVisible(false);
                getPopmenuItemDelete().setEnabled(false);
                if (parent.getNoticeTreeNode().getChildCount() > 1) {
                    getPopmenuItemSort().setVisible(true);
                    getPopmenuItemSort().setEnabled(true);
                } else {
                    getPopmenuItemSort().setVisible(false);
                    getPopmenuItemSort().setEnabled(false);
                }
                getPopmenuItemMove().setVisible(false);
                getPopmenuItemMove().setEnabled(false);
            }
            // 「簡易しきい値」選択
            if (parent.isKani()) {
                getPopmenuItemAdd().setVisible(true);
                getPopmenuItemAdd().setEnabled(true);
                getPopmenuItemCond().setVisible(false);
                getPopmenuItemCond().setEnabled(false);
                getPopmenuItemChange().setVisible(false);
                getPopmenuItemChange().setEnabled(false);
                getPopmenuItemDelete().setVisible(false);
                getPopmenuItemDelete().setEnabled(false);
                getPopmenuItemSort().setVisible(false);
                getPopmenuItemSort().setEnabled(false);
                getPopmenuItemMove().setVisible(false);
                getPopmenuItemMove().setEnabled(false);
            }
            // 「対応分類名」選択
            if (parent.belongTaiou()) {
                getPopmenuItemAdd().setVisible(false);
                getPopmenuItemAdd().setEnabled(false);
                getPopmenuItemCond().setVisible(true);
                getPopmenuItemCond().setEnabled(true);
                getPopmenuItemChange().setVisible(true);
                getPopmenuItemChange().setEnabled(true);
                getPopmenuItemDelete().setVisible(true);
                getPopmenuItemDelete().setEnabled(true);
                getPopmenuItemSort().setVisible(false);
                getPopmenuItemSort().setEnabled(false);
                getPopmenuItemMove().setVisible(false);
                getPopmenuItemMove().setEnabled(false);
            }
            // 「アラーム名」選択
            if (parent.belongAlarm()) {
                getPopmenuItemAdd().setVisible(false);
                getPopmenuItemAdd().setEnabled(false);
                getPopmenuItemCond().setVisible(true);
                getPopmenuItemCond().setEnabled(true);
                getPopmenuItemChange().setVisible(true);
                getPopmenuItemChange().setEnabled(true);
                getPopmenuItemDelete().setVisible(true);
                getPopmenuItemDelete().setEnabled(true);
                getPopmenuItemSort().setVisible(false);
                getPopmenuItemSort().setEnabled(false);
                getPopmenuItemMove().setVisible(false);
                getPopmenuItemMove().setEnabled(false);
            }
            // 「簡易しきい値名」選択
            if (parent.belongKani()) {
                getPopmenuItemAdd().setVisible(false);
                getPopmenuItemAdd().setEnabled(false);
                getPopmenuItemCond().setVisible(false);
                getPopmenuItemCond().setEnabled(false);
                getPopmenuItemChange().setVisible(true);
                getPopmenuItemChange().setEnabled(true);
                getPopmenuItemDelete().setVisible(true);
                getPopmenuItemDelete().setEnabled(true);
                getPopmenuItemSort().setVisible(false);
                getPopmenuItemSort().setEnabled(false);
                getPopmenuItemMove().setVisible(false);
                getPopmenuItemMove().setEnabled(false);
            }
        } else {
            // テーブル選択の場合
            ListSelectionModel table =
                (ListSelectionModel) newE.getSource();
            if (!table.isSelectionEmpty()) {
                // 一覧「対応分類名」選択
                if (parent.isTaiou()) {
                    getPopmenuItemAdd().setVisible(false);
                    getPopmenuItemAdd().setEnabled(false);
                    getPopmenuItemCond().setVisible(true);
                    getPopmenuItemCond().setEnabled(true);
                    getPopmenuItemChange().setVisible(true);
                    getPopmenuItemChange().setEnabled(true);
                    getPopmenuItemDelete().setVisible(true);
                    getPopmenuItemDelete().setEnabled(true);
                    getPopmenuItemSort().setVisible(false);
                    getPopmenuItemSort().setEnabled(false);
                    getPopmenuItemMove().setVisible(false);
                    getPopmenuItemMove().setEnabled(false);
                }
                // 一覧「アラーム名」選択
                if (parent.isAlarm()) {
                    getPopmenuItemAdd().setVisible(false);
                    getPopmenuItemAdd().setEnabled(false);
                    getPopmenuItemCond().setVisible(true);
                    getPopmenuItemCond().setEnabled(true);
                    getPopmenuItemChange().setVisible(true);
                    getPopmenuItemChange().setEnabled(true);
                    getPopmenuItemDelete().setVisible(true);
                    getPopmenuItemDelete().setEnabled(true);
                    getPopmenuItemSort().setVisible(false);
                    getPopmenuItemSort().setEnabled(false);
                    getPopmenuItemMove().setVisible(false);
                    getPopmenuItemMove().setEnabled(false);

                }
                // 一覧「簡易しきい値名」選択
                if (parent.isKani()) {
                    getPopmenuItemAdd().setVisible(false);
                    getPopmenuItemAdd().setEnabled(false);
                    getPopmenuItemCond().setVisible(false);
                    getPopmenuItemCond().setEnabled(false);
                    getPopmenuItemChange().setVisible(true);
                    getPopmenuItemChange().setEnabled(true);
                    getPopmenuItemDelete().setVisible(true);
                    getPopmenuItemDelete().setEnabled(true);
                    getPopmenuItemSort().setVisible(false);
                    getPopmenuItemSort().setEnabled(false);
                    getPopmenuItemMove().setVisible(false);
                    getPopmenuItemMove().setEnabled(false);
                }
                // 条件一覧「対応分類条件名」選択
                if (parent.belongTaiou()) {
                    getPopmenuItemAdd().setVisible(false);
                    getPopmenuItemAdd().setEnabled(false);
                    getPopmenuItemCond().setVisible(false);
                    getPopmenuItemCond().setEnabled(false);

                    if (table.getMinSelectionIndex() != table.getMaxSelectionIndex()) {
                        // 複数行の場合
                        getPopmenuItemChange().setVisible(false);
                        getPopmenuItemChange().setEnabled(false);
                    } else {
                        getPopmenuItemChange().setVisible(true);
                        getPopmenuItemChange().setEnabled(true);
                    }
                    getPopmenuItemDelete().setVisible(true);
                    getPopmenuItemDelete().setEnabled(true);
                    getPopmenuItemSort().setVisible(false);
                    getPopmenuItemSort().setEnabled(false);
                    if (parent.getTaiouTreeNode().getChildCount() > 1) {
                        getPopmenuItemMove().setVisible(true);
                        getPopmenuItemMove().setEnabled(true);
                    } else {
                        // 移動元ないな場合
                        getPopmenuItemMove().setVisible(false);
                        getPopmenuItemMove().setEnabled(false);
                    }

                }
                // 「アラーム名」選択
                if (parent.belongAlarm()) {
                    getPopmenuItemAdd().setVisible(false);
                    getPopmenuItemAdd().setEnabled(false);
                    getPopmenuItemCond().setVisible(false);
                    getPopmenuItemCond().setEnabled(false);
                    if (table.getMinSelectionIndex() != table.getMaxSelectionIndex()) {
                        // 複数行の場合
                        getPopmenuItemChange().setVisible(false);
                        getPopmenuItemChange().setEnabled(false);
                    } else {
                        getPopmenuItemChange().setVisible(true);
                        getPopmenuItemChange().setEnabled(true);
                    }
                    getPopmenuItemDelete().setVisible(true);
                    getPopmenuItemDelete().setEnabled(true);
                    getPopmenuItemSort().setVisible(false);
                    getPopmenuItemSort().setEnabled(false);
                    if (parent.getNoticeTreeNode().getChildCount() > 1) {
                        getPopmenuItemMove().setVisible(true);
                        getPopmenuItemMove().setEnabled(true);
                    } else {
                        // 移動元ないな場合
                        getPopmenuItemMove().setVisible(false);
                        getPopmenuItemMove().setEnabled(false);
                    }
                }
                // 「簡易しきい値名」選択
                if (parent.belongKani()) {
                    getPopmenuItemAdd().setVisible(false);
                    getPopmenuItemAdd().setEnabled(false);
                    getPopmenuItemCond().setVisible(false);
                    getPopmenuItemCond().setEnabled(false);
                    getPopmenuItemChange().setVisible(true);
                    getPopmenuItemChange().setEnabled(true);
                    getPopmenuItemDelete().setVisible(true);
                    getPopmenuItemDelete().setEnabled(true);
                    getPopmenuItemSort().setVisible(false);
                    getPopmenuItemSort().setEnabled(false);
                    getPopmenuItemMove().setVisible(false);
                    getPopmenuItemMove().setEnabled(false);
                }
            }
        }
    }
    /**
     * <p>[概 要] メニュー出しの所設定する</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInvoker invoker ポップアップメニューが表示されるコンポーネント
     * @param newX ポップアップメニューを表示する呼び出しコンポーネントの x 座標
     * @param newY ポップアップメニューを表示する呼び出しコンポーネントの y 座標
     */
    public void setPopupLoction(Component newInvoker, int newX, int newY) {
        invoker = newInvoker;
        x = newX;
        y = newY;
        popupMenuFlg = true;
    }
    /**
     * <p>[概 要] メニュー出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public synchronized void popUp() {
        if (popupMenuFlg) {
            super.show(invoker, x, y);
            popupMenuFlg = false;
        } else {
            setVisible(false);
        }
    }
}
