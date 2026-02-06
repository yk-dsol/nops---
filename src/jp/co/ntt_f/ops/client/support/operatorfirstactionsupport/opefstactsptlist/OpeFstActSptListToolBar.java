package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.EventObject;

import javax.swing.ListSelectionModel;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseIconButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;

/**
 * <p>[概 要] オペレータ初動サポート一覧画面用ツール</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/02/15 v3_2-35 新規</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/02/21 胡 佳平 初版
 */
public class OpeFstActSptListToolBar extends BasePanel {
    /**
     * 新規追加ボタン
     */
    protected BaseIconButton addiButton = null;
    /**
     * 条件追加ボタン
     */
    protected BaseIconButton condButton = null;
    /**
     * 最新表示ボタン
     */
    protected BaseIconButton reloadButton = null;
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
    public OpeFstActSptListToolBar(OpeFstActSptListCL newParent) {
        super();
        parent = newParent;
        this.setLayout(null);
        this.add(getAddiButton());
        this.add(getCondButton());
        this.add(getReloadButton());
        this.setSize(1067, 50);
        this.setBounds(0, 0, 1067, 50);
        this.setBackground(BaseColorConstants.BACK_WIDGETS);
    }
    /**
     * <p>[概 要] 最新に更新のバターを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新に更新のバター
     */
    public BaseIconButton getReloadButton() {
        if (reloadButton == null) {
            reloadButton = new BaseIconButton();
            reloadButton.setBorderPainted(true);
            reloadButton.setLocation(122, 0);
            // アイコンのURLを設定
            final String enableIconPath  = ClientCommonPathConstants.IMAGE_PATH
                                        + ClientUtil.FILE_SEPARATOR
                                        + "refresh_enable.gif";
            // アイコンのURLを設定
            final String disableIconPath  = ClientCommonPathConstants.IMAGE_PATH
                                        + ClientUtil.FILE_SEPARATOR
                                        + "refresh_disable.gif";
            reloadButton.setEnableIcon(enableIconPath);
            reloadButton.setDisableIcon(disableIconPath);
            reloadButton.setText("最新に更新");
            reloadButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    parent.renewProc();
                }
            });
            reloadButton.setEnabled(false);

        }
        return reloadButton;
    }
    /**
     * <p>[概 要] 条件追加のバターを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 条件追加のバター
     */
    public BaseIconButton getCondButton() {
        if (condButton == null) {
            condButton = new BaseIconButton();
            condButton.setBorderPainted(true);
            condButton.setLocation(61, 0);
            //アイコンのURLを設定
            final String enableIconPath  = ClientCommonPathConstants.IMAGE_PATH
                                        + ClientUtil.FILE_SEPARATOR
                                        + "add_enable.gif";
            //アイコンのURLを設定
            final String disableIconPath  = ClientCommonPathConstants.IMAGE_PATH
                                        + ClientUtil.FILE_SEPARATOR
                                        + "add_disable.gif";
            condButton.setEnableIcon(enableIconPath);
            condButton.setDisableIcon(disableIconPath);
            condButton.setText("条件追加");
            condButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    parent.condProc();
                }
            });
            condButton.setEnabled(false);
        }
        return condButton;
    }
    /**
     * <p>[概 要] 新規追加のバターを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新規追加のバター
     */
    public BaseIconButton getAddiButton() {
        if (addiButton == null) {
            addiButton = new BaseIconButton();
            addiButton.setBorderPainted(true);
            addiButton.setLocation(0, 0);
            //アイコンのURLを設定
            final String enableIconPath  = ClientCommonPathConstants.IMAGE_PATH
                                        + ClientUtil.FILE_SEPARATOR
                                        + "new_enable.gif";
            //アイコンのURLを設定
            final String disableIconPath  = ClientCommonPathConstants.IMAGE_PATH
                                        + ClientUtil.FILE_SEPARATOR
                                        + "new_disable.gif";
            addiButton.setEnableIcon(enableIconPath);
            addiButton.setDisableIcon(disableIconPath);
            addiButton.setText("新規追加");
            addiButton.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    parent.newProc();
                }
            });
            addiButton.setEnabled(false);
        }
        return addiButton;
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
                getAddiButton().setEnabled(false);
                getCondButton().setEnabled(false);
                getReloadButton().setEnabled(false);
            }
            // 「対応分類」選択
            if (parent.isTaiou()) {
                getAddiButton().setEnabled(true);
                getCondButton().setEnabled(false);
                getReloadButton().setEnabled(true);
            }
            // 「アラーム」選択
            if (parent.isAlarm()) {
                getAddiButton().setEnabled(true);
                getCondButton().setEnabled(false);
                getReloadButton().setEnabled(true);
            }
            // 「簡易しきい値」選択
            if (parent.isKani()) {
                getAddiButton().setEnabled(true);
                getCondButton().setEnabled(false);
                getReloadButton().setEnabled(true);
            }
            // 「対応分類名」選択
            if (parent.belongTaiou()) {
                getAddiButton().setEnabled(false);
                getCondButton().setEnabled(true);
                getReloadButton().setEnabled(true);
            }
            // 「アラーム名」選択
            if (parent.belongAlarm()) {
                getAddiButton().setEnabled(false);
                getCondButton().setEnabled(true);
                getReloadButton().setEnabled(true);
            }
            // 「簡易しきい値名」選択
            if (parent.belongKani()) {
                getAddiButton().setEnabled(false);
                getCondButton().setEnabled(false);
                getReloadButton().setEnabled(true);
            }
        } else {
            // テーブル選択の場合
            ListSelectionModel table =
                (ListSelectionModel) newE.getSource();
            if (!table.isSelectionEmpty()) {
                // 一覧「対応分類名」選択
                if (parent.isTaiou()) {
                    getAddiButton().setEnabled(false);
                    getCondButton().setEnabled(true);
                    getReloadButton().setEnabled(true);
                }
                // 一覧「アラーム名」選択
                if (parent.isAlarm()) {
                    getAddiButton().setEnabled(false);
                    getCondButton().setEnabled(true);
                    getReloadButton().setEnabled(true);
                }
                // 一覧「簡易しきい値名」選択
                if (parent.isKani()) {
                    getAddiButton().setEnabled(false);
                    getCondButton().setEnabled(false);
                    getReloadButton().setEnabled(true);
                }
                // 条件一覧「対応分類条件名」選択
                if (parent.belongTaiou()) {
                    getAddiButton().setEnabled(false);
                    getCondButton().setEnabled(false);
                    getReloadButton().setEnabled(true);
                }
                // 「アラーム名」選択
                if (parent.belongAlarm()) {
                    getAddiButton().setEnabled(false);
                    getCondButton().setEnabled(false);
                    getReloadButton().setEnabled(true);
                }
                // 「簡易しきい値名」選択
                if (parent.belongKani()) {
                    getAddiButton().setEnabled(false);
                    getCondButton().setEnabled(false);
                    getReloadButton().setEnabled(true);
                }
            }
        }
    }
}
