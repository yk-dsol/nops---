package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「定間隔計測」クリエイターです。</p>
 * <p>[詳 細] 定間隔計測メニューアイテム及びサブメニューを
 *            <code>IRegIntMeasDispFilterMenuTarget</code> の <code>#canVisibleRegIntMeasDisp**()</code>
 *            より判定し作成します。
 *            対象が <code>IRegIntMeasDispFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「定間隔計測」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see IRegIntMeasDispFilterMenuTarget
 */
public class RegIntMeasDispFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDispFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 「定間隔計測」メニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_REGINTMEAS = "定間隔計測";

    /**
     * 「定間隔計測」・「ビル」サブメニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_BIL = "ビル";

    /**
     * 「定間隔計測」・「設備」サブメニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_EQUIP = "設備";

    /**
     * 「定間隔計測」・「蓄電池（ビル）」サブメニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_STRGBAT = "蓄電池（ビル）";

    /**
     * 「定間隔計測」・「ＥＮＧ（ビル）」サブメニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_ENG = "ＥＮＧ（ビル）";

    /**
     * メニューアイテム「定間隔計測表示」表示対象です。
     */
    private IRegIntMeasDispFilterMenuTarget target;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public RegIntMeasDispFilterPopupMenuItemCreator() {

    }


    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget instanceof IRegIntMeasDispFilterMenuTarget) {
            // 対象が定間隔計測アイテム表示対象のとき

            this.target = (IRegIntMeasDispFilterMenuTarget) newTarget;

            ArrayList items = new ArrayList(4);
            BaseMenuItem item = null;
            if (target.canVisibleRegIntMeasDispBil()) {
                // 「定間隔計測」・「ビル」対象の場合
                item = new BaseMenuItem(MENU_ITEM_NAME_BIL);
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                RegIntMeasDispCL frame = new RegIntMeasDispCL();
                                frame.receiveParentParameter(target
                                                .getCheckInfoDispCPBil());

                                frame.show();
                                frame.displayRegIntMeasDisp();
                            }
                        });
                    }
                });
                items.add(item);

            }

            if (target.canVisibleRegIntMeasDispEquip()) {
                // 「定間隔計測」・「設備」対象の場合
                item = new BaseMenuItem(MENU_ITEM_NAME_EQUIP);
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                RegIntMeasDispCL frame = new RegIntMeasDispCL();
                                frame.receiveParentParameter(target
                                                .getCheckInfoDispCPEquip());

                                frame.show();
                                frame.displayRegIntMeasDisp();
                            }
                        });
                    }
                });
                items.add(item);
            }

            if (target.canVisibleRegIntMeasDispStrgbat()) {
                // 「定間隔計測」・「蓄電池（ビル）」対象の場合
                item = new BaseMenuItem(MENU_ITEM_NAME_STRGBAT);
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                RegIntMeasDispCL frame = new RegIntMeasDispCL();
                                frame.receiveParentParameter(target
                                                .getCheckInfoDispCPStrgbat());

                                frame.show();
                                frame.displayRegIntMeasDisp();
                            }
                        });
                    }
                });
                items.add(item);
            }

            if (target.canVisibleRegIntMeasDispEng()) {
                // 「定間隔計測」・「ＥＮＧ（ビル）」対象の場合
                item = new BaseMenuItem(MENU_ITEM_NAME_ENG);
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                RegIntMeasDispCL frame = new RegIntMeasDispCL();
                                frame.receiveParentParameter(target
                                                .getCheckInfoDispCPEng());

                                frame.show();
                                frame.displayRegIntMeasDisp();
                            }
                        });
                    }
                });
                items.add(item);
            }
            int size = items.size();
            if (size == 0) {
                return null;
            } else if (size == 1) {
                // メニューアイテムがひとつのときはサブメニューは作成しない。
                item = (BaseMenuItem) items.get(0);
                // アイテムのテキストを"定間隔計測"に置き換える
                item.setText(MENU_ITEM_NAME_REGINTMEAS);

                return item;
            } else {

                BaseMenu menu = new BaseMenu(MENU_ITEM_NAME_REGINTMEAS);
                for (int i = 0; i < size; i++) {
                    menu.add((BaseMenuItem) items.get(i));
                }
                return menu;
            }

        }
        return null;
    }
}

/*
 * $Log: RegIntMeasDispFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */