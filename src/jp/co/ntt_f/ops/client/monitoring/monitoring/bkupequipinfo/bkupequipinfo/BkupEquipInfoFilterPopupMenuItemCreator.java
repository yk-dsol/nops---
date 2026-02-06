package jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「Ｂ系装置情報表示」クリエイターです。</p>
 * <p>[詳 細] Ｂ系装置情報表示メニューアイテムを
 *            <code>IBkupEquipInfoFilterMenuTarget</code> の <code>#canVisibleBkupEquipInfo()</code>
 *            より判定し作成します。
 *            対象が <code>IBkupEquipInfoFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「Ｂ系装置情報表示」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @see IBkupEquipInfoFilterMenuTarget
 */
public final class BkupEquipInfoFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupEquipInfoFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニュー名にＢ系装置情報表示のメニュー名を設定します。
     */
    private static final String MENU_NAME = "Ｂ系装置情報";

    /**
     * メニューアイテム「Ｂ系装置情報表示」表示対象です。
     */
    private IBkupEquipInfoFilterMenuTarget target;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {
        if (newTarget != null
                        && newTarget instanceof IBkupEquipInfoFilterMenuTarget) {
            // 対象がＢ系装置情報表示のアイテム表示対象のとき
            this.target = (IBkupEquipInfoFilterMenuTarget) newTarget;
            BaseMenuItem item = null;
            if (target.canVisibleA020900()) {
                // Ｂ系装置情報表示画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「Ｂ系装置情報表示」クリエイターではチェックしない.
                item = new BaseMenuItem(MENU_NAME);
                item.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                BkupEquipInfoCL frame = new BkupEquipInfoCL();
                                frame.setVisible(true);
                                frame.receiveParentParameter(target
                                                .getBkupEquipInfoReqCP());
                                frame.displayBkupEquipInfo();
                            }
                        });
                    }
                });
                return item;
            }
        }
        // 対象がＢ系装置情報表示のメニューアイテム表示対象外のとき
        return null;
    }
}


/*
 * $Log: BkupEquipInfoFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */