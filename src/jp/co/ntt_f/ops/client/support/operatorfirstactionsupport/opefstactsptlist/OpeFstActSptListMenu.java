package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.EventObject;

import javax.swing.JCheckBoxMenuItem;
import javax.swing.JMenuBar;
import javax.swing.ListSelectionModel;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;

/**
 * <p>[概 要] オペレータ初動サポート一覧画面用メニューバー</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2008/02/15 v3_2-35 新規
 *           2017/07/07 III-V1-4 対応。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2008/02/15 胡 佳平 初版
 * @author 2017/07/06 田頭 翼 III-V1-4 変更
 */
public class OpeFstActSptListMenu extends JMenuBar {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListMenu.java,v 1.3 2017/07/06 09:45:48 t.tagashira Exp $";
    /**
     * ファイルのメニューです。
     */
    protected BaseMenu fileMenu = null;
    /**
     * 終了のメニュー項目です。
     */
    protected BaseMenuItem closeMenuItem = null;
    /**
     * 編集のメニューです。
     */
    protected BaseMenu menuEdit = null;
    /**
     * 新規追加のメニュー項目です。
     */
    protected BaseMenuItem menuItemAdd = null;
    /**
     * 条件追加のメニュー項目です。
     */
    protected BaseMenuItem menuItemCond = null;
    /**
     * 変更のメニュー項目です。
     */
    protected BaseMenuItem menuItemChange = null;
    /**
     * 削除のメニュー項目です。
     */
    protected BaseMenuItem menuItemDelete = null;
    /**
     * 優先順位変更のメニュー項目です。
     */
    protected BaseMenuItem menuItemSort = null;
    /**
     * 移動のメニュー項目です。
     */
    protected BaseMenuItem menuItemMove = null;
    /**
     * 表示のメニューです。
     */
    protected BaseMenu menuShow = null;
    /**
     * 東日本のメニュー項目です。
     */
    protected JCheckBoxMenuItem menuItemEastOPC = null;
    /**
     * 西日本のメニュー項目です。
     */
    protected JCheckBoxMenuItem menuItemWestOPC = null;
    /**
     * 最新に更新のメニュー項目です。
     */
    protected BaseMenuItem menuItemReload = null;
    /**
     * オペレータ初動サポート一覧画面です。
     */
    private OpeFstActSptListCL parent = null;
    /**
     * <p> [概 要] コンストラクタです。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     * @param newParent オペレータ初動サポート一覧画面
     */
    public OpeFstActSptListMenu(OpeFstActSptListCL newParent) {
        super();
        this.add(getFileMenu());
        this.add(getMenuEdit());
        this.add(getMenuShow());
        this.setBackground(BaseColorConstants.BACK_WIDGETS);
        parent = newParent;
    }
    /**
     * <p>[概 要] 新規追加のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新規追加のpopupメニュー
     */
    public Component getMenuItemAdd() {
        if (menuItemAdd == null) {
            menuItemAdd = new BaseMenuItem("新規追加");
            menuItemAdd.setEnabled(false);
            menuItemAdd.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.newProc();
                }
            });
        }
        return menuItemAdd;
    }
    /**
     * <p>[概 要] 移動のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 移動のpopupメニュー
     */
    public Component getMenuItemMove() {
        if (menuItemMove == null) {
            menuItemMove = new BaseMenuItem("移動");
            menuItemMove.setEnabled(false);
            menuItemMove.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.moveJouken();
                }
            });
        }
        return menuItemMove;
    }
    /**
     * <p>[概 要] 優先順位変更のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 優先順位変更のpopupメニュー
     */
    public Component getMenuItemSort() {
        if (menuItemSort == null) {
            menuItemSort = new BaseMenuItem("優先順位変更");
            menuItemSort.setEnabled(false);
            menuItemSort.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.sortProc();
                }
            });
        }
        return menuItemSort;
    }
    /**
     * <p>[概 要] 削除のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除のpopupメニュー
     */
    public Component getMenuItemDelete() {
        if (menuItemDelete == null) {
            menuItemDelete = new BaseMenuItem("削除");
            menuItemDelete.setEnabled(false);
            menuItemDelete.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.delProc();
                }
            });
        }
        return menuItemDelete;
    }
    /**
     * <p>[概 要] 変更のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更のpopupメニュー
     */
    public Component getMenuItemChange() {
        if (menuItemChange == null) {
            menuItemChange = new BaseMenuItem("変更");
            menuItemChange.setEnabled(false);
            menuItemChange.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.changeProc();
                }
            });
        }
        return menuItemChange;
    }
    /**
     * <p>[概 要] 条件追加のpopupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 条件追加のpopupメニュー
     */
    public Component getMenuItemCond() {
        if (menuItemCond == null) {
            menuItemCond = new BaseMenuItem("条件追加");
            menuItemCond.setEnabled(false);
            menuItemCond.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.condProc();
                }
            });
        }
        return menuItemCond;
    }
    /**
     * <p>[概 要] 編集のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 編集のメニュー
     */
    protected BaseMenu getMenuEdit() {
        if (menuEdit == null) {
            menuEdit = new BaseMenu("編集");
            menuEdit.add(getMenuItemAdd());
            menuEdit.add(getMenuItemCond());
            menuEdit.add(getMenuItemChange());
            menuEdit.add(getMenuItemDelete());
            menuEdit.add(getMenuItemSort());
            menuEdit.add(getMenuItemMove());
        }
        return menuEdit;
    }


    /**
     * <p>[概 要] ファイルのメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイルのメニュー
     */
    protected BaseMenu getFileMenu() {
        if (fileMenu == null) {
            fileMenu = new BaseMenu("ファイル");
            fileMenu.add(getCloseMenuItem());
        }
        return fileMenu;
    }
    /**
     * <p>[概 要] 終了のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了のメニュー
     */
    public Component getCloseMenuItem() {
        if (closeMenuItem == null) {
            closeMenuItem = new BaseMenuItem("終了");
            closeMenuItem.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.closeActionPerformed();
                }
            });
        }
        return closeMenuItem;
    }
    /**
     * <p>[概 要] 表示のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示のメニュー
     */
    private BaseMenu getMenuShow() {
        if (menuShow == null) {
            menuShow = new BaseMenu("表示");
            menuShow.add(getMenuItemEastOPC());
            menuShow.add(getMenuItemWestOPC());
            menuShow.addSeparator();
            menuShow.add(getMenuItemReload());
        }
        return menuShow;
    }
    /**
     * <p>[概 要] 最新に更新のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新に更新のメニュー
     */
    public BaseMenuItem getMenuItemReload() {
        if (menuItemReload == null) {
            menuItemReload = new BaseMenuItem("最新に更新");
            menuItemReload.setEnabled(false);
            menuItemReload.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.renewProc();
                }
            });
        }
        return menuItemReload;
    }
    /**
     * <p>[概 要] 西日本のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 西日本のメニュー
     */
    public JCheckBoxMenuItem getMenuItemWestOPC() {
        if (menuItemWestOPC == null) {
            menuItemWestOPC = new JCheckBoxMenuItem("西日本エリア");
            menuItemWestOPC.setBackground(BaseColorConstants.BACK_WIDGETS);
            menuItemWestOPC.setForeground(BaseColorConstants.FORE_WIDGETS);
            // III-V1-4 追加行
            menuItemWestOPC.setFont(FontFactory.getDefaultPlainFont());
            menuItemWestOPC.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    if (menuItemWestOPC.isSelected()) {
                        parent.selectOPC(OpsSbtCdConstants.WEST);
                        menuItemWestOPC.setSelected(false);
                    } else {
                        menuItemWestOPC.setSelected(true);
                    }

                }
            });
        }
        return menuItemWestOPC;
    }
    /**
     * <p>[概 要] 東日本のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東日本のメニュー
     */
    public JCheckBoxMenuItem getMenuItemEastOPC() {
        if (menuItemEastOPC == null) {
            menuItemEastOPC = new JCheckBoxMenuItem("東日本エリア");
            menuItemEastOPC.setBackground(BaseColorConstants.BACK_WIDGETS);
            menuItemEastOPC.setForeground(BaseColorConstants.FORE_WIDGETS);
            // III-V1-4 追加行
            menuItemEastOPC.setFont(FontFactory.getDefaultPlainFont());
            menuItemEastOPC.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    if (menuItemEastOPC.isSelected()) {
                        parent.selectOPC(OpsSbtCdConstants.EAST);
                        menuItemEastOPC.setSelected(false);
                    } else {
                        menuItemEastOPC.setSelected(true);
                    }
                }
            });
        }
        return menuItemEastOPC;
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
                getMenuItemAdd().setEnabled(false);
                getMenuItemCond().setEnabled(false);
                getMenuItemChange().setEnabled(false);
                getMenuItemDelete().setEnabled(false);
                getMenuItemSort().setEnabled(false);
                getMenuItemMove().setEnabled(false);
                getMenuItemReload().setEnabled(false);
            }
            // 「対応分類」選択
            if (parent.isTaiou()) {
                getMenuItemAdd().setEnabled(true);
                getMenuItemCond().setEnabled(false);
                getMenuItemChange().setEnabled(false);
                getMenuItemDelete().setEnabled(false);
                if (parent.getTaiouTreeNode().getChildCount() > 1) {
                    getMenuItemSort().setEnabled(true);
                } else {
                    getMenuItemSort().setEnabled(false);
                }
                getMenuItemMove().setEnabled(false);
                getMenuItemReload().setEnabled(true);
            }
            // 「アラーム」選択
            if (parent.isAlarm()) {
                getMenuItemAdd().setEnabled(true);
                getMenuItemCond().setEnabled(false);
                getMenuItemChange().setEnabled(false);
                getMenuItemDelete().setEnabled(false);
                if (parent.getNoticeTreeNode().getChildCount() > 1) {
                    getMenuItemSort().setEnabled(true);
                } else {
                    getMenuItemSort().setEnabled(false);
                }
                getMenuItemMove().setEnabled(false);
                getMenuItemReload().setEnabled(true);
            }
            // 「簡易しきい値」選択
            if (parent.isKani()) {
                getMenuItemAdd().setEnabled(true);
                getMenuItemCond().setEnabled(false);
                getMenuItemChange().setEnabled(false);
                getMenuItemDelete().setEnabled(false);
                getMenuItemSort().setEnabled(false);
                getMenuItemMove().setEnabled(false);
                getMenuItemReload().setEnabled(true);
            }
            // 「対応分類名」選択
            if (parent.belongTaiou()) {
                getMenuItemAdd().setEnabled(false);
                getMenuItemCond().setEnabled(true);
                getMenuItemChange().setEnabled(true);
                getMenuItemDelete().setEnabled(true);
                getMenuItemSort().setEnabled(false);
                getMenuItemMove().setEnabled(false);
                getMenuItemReload().setEnabled(true);
            }
            // 「アラーム名」選択
            if (parent.belongAlarm()) {
                getMenuItemAdd().setEnabled(false);
                getMenuItemCond().setEnabled(true);
                getMenuItemChange().setEnabled(true);
                getMenuItemDelete().setEnabled(true);
                getMenuItemSort().setEnabled(false);
                getMenuItemMove().setEnabled(false);
                getMenuItemReload().setEnabled(true);
            }
            // 「簡易しきい値名」選択
            if (parent.belongKani()) {
                getMenuItemAdd().setEnabled(false);
                getMenuItemCond().setEnabled(false);
                getMenuItemChange().setEnabled(true);
                getMenuItemDelete().setEnabled(true);
                getMenuItemSort().setEnabled(false);
                getMenuItemMove().setEnabled(false);
                getMenuItemReload().setEnabled(true);
            }
        } else {
            // テーブル選択の場合
            ListSelectionModel table =
                (ListSelectionModel) newE.getSource();
            if (!table.isSelectionEmpty()) {
                // 一覧「対応分類名」選択
                if (parent.isTaiou()) {
                    getMenuItemAdd().setEnabled(false);
                    getMenuItemCond().setEnabled(true);
                    getMenuItemChange().setEnabled(true);
                    getMenuItemDelete().setEnabled(true);
                    getMenuItemSort().setEnabled(false);
                    getMenuItemMove().setEnabled(false);
                    getMenuItemReload().setEnabled(true);
                }
                // 一覧「アラーム名」選択
                if (parent.isAlarm()) {
                    getMenuItemAdd().setEnabled(false);
                    getMenuItemCond().setEnabled(true);
                    getMenuItemChange().setEnabled(true);
                    getMenuItemDelete().setEnabled(true);
                    getMenuItemSort().setEnabled(false);
                    getMenuItemMove().setEnabled(false);
                    getMenuItemReload().setEnabled(true);
                }
                // 一覧「簡易しきい値名」選択
                if (parent.isKani()) {
                    getMenuItemAdd().setEnabled(false);
                    getMenuItemCond().setEnabled(false);
                    getMenuItemChange().setEnabled(true);
                    getMenuItemDelete().setEnabled(true);
                    getMenuItemSort().setEnabled(false);
                    getMenuItemMove().setEnabled(false);
                    getMenuItemReload().setEnabled(true);
                }
                // 条件一覧「対応分類条件名」選択
                if (parent.belongTaiou()) {
                    getMenuItemAdd().setEnabled(false);
                    getMenuItemCond().setEnabled(false);
                    if (table.getMinSelectionIndex() != table.getMaxSelectionIndex()) {
                        // 複数行の場合
                        getMenuItemChange().setEnabled(false);
                    } else {
                        getMenuItemChange().setEnabled(true);
                    }
                    getMenuItemDelete().setEnabled(true);
                    getMenuItemSort().setEnabled(false);
                    if (parent.getTaiouTreeNode().getChildCount() > 1) {
                        getMenuItemMove().setEnabled(true);
                    } else {
                        // 移動元ないな場合
                        getMenuItemMove().setEnabled(false);
                    }
                    getMenuItemReload().setEnabled(true);

                }
                // 「アラーム名」選択
                if (parent.belongAlarm()) {
                    getMenuItemAdd().setEnabled(false);
                    getMenuItemCond().setEnabled(false);
                    if (table.getMinSelectionIndex() != table.getMaxSelectionIndex()) {
                        // 複数行の場合
                        getMenuItemChange().setEnabled(false);
                    } else {
                        getMenuItemChange().setEnabled(true);
                    }
                    getMenuItemDelete().setEnabled(true);
                    getMenuItemSort().setEnabled(false);
                    if (parent.getNoticeTreeNode().getChildCount() > 1) {
                        getMenuItemMove().setEnabled(true);
                    } else {
                        // 移動元ないな場合
                        getMenuItemMove().setEnabled(false);
                    }
                    getMenuItemReload().setEnabled(true);
                }
                // 「簡易しきい値名」選択
                if (parent.belongKani()) {
                    getMenuItemAdd().setEnabled(false);
                    getMenuItemCond().setEnabled(false);
                    getMenuItemChange().setEnabled(true);
                    getMenuItemDelete().setEnabled(true);
                    getMenuItemSort().setEnabled(false);
                    getMenuItemMove().setEnabled(false);
                    getMenuItemReload().setEnabled(true);
                }
            }
        }
    }
}
