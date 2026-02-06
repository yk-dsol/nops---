package jp.co.ntt_f.ops.client.common.gui.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;


/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「周知連絡」クリエイターです。</p>
 * <p>[詳 細] 周知連絡メニューアイテムを
 *            <code>IComknowRgltInfoFilterMenuTarget</code> の <code>#canVisibleComknowRgltInfo()</code>
 *            より判定し作成します。
 *            対象が <code>IComknowRgltInfoFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「周知連絡」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see IComknowRgltInfoFilterMenuTarget
 */
public final class ComknowRgltInfoFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 「周知連絡」メニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_COMKNOW_RGLT_INFO = "周知連絡";

    /**
     * 「周知連絡」・「ビル」サブメニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_BIL = "ビル";

    /**
     * 「周知連絡」・「設備」サブメニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_EQUIP = "設備";

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComknowRgltInfoFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニューアイテム「周知連絡」表示対象です。
     */
    private IComknowRgltInfoFilterMenuTarget target;


    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget != null
                        && newTarget instanceof IComknowRgltInfoFilterMenuTarget) {
            // 対象が周知連絡のアイテム表示対象のとき

            this.target = (IComknowRgltInfoFilterMenuTarget) newTarget;
            ArrayList items = new ArrayList(2);
            BaseMenuItem item = null;

            if (target.canVisibleComknowRgltInfoBil()) {

                // 周知連絡画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「周知連絡」クリエイターではチェックしない.
                item = new BaseMenuItem(MENU_ITEM_NAME_BIL);

                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                IComknowRgltInfoCP comknowRgltInfoCP = target
                                                .getComknowRgltInfoCPBil();
                                IExternalSystemUrlCallBack callBack = comknowRgltInfoCP
                                                .getExternalSystemUrlCallBack();
                                try {
                                    int code = SsoBrowserLauncher
                                        .launchComknowRgltInfo(
                                            comknowRgltInfoCP.getType(),
                                            comknowRgltInfoCP.getBillId(),
                                            comknowRgltInfoCP.getEigyoCd(),
                                            comknowRgltInfoCP.getSotiId());
                                    if (callBack != null) {
                                        // 返却されたコードを通知
                                        callBack.callBackExternalSystemUrlCode(code);
                                    }
                                } catch (Exception e) {
                                    if (callBack != null) {
                                        // 例外を通知
                                        callBack.callBackExternalSystemUrlException(e);
                                    }
                                }
                            }
                        });
                    }
                });

                items.add(item);
            }

            if (target.canVisibleComknowRgltInfoEquip()) {

                // 周知連絡画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「周知連絡」クリエイターではチェックしない.
                item = new BaseMenuItem(MENU_ITEM_NAME_EQUIP);

                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                IComknowRgltInfoCP comknowRgltInfoCP = target
                                                .getComknowRgltInfoCPEquip();
                                IExternalSystemUrlCallBack callBack = comknowRgltInfoCP
                                                .getExternalSystemUrlCallBack();
                                try {
                                    int code = SsoBrowserLauncher
                                        .launchComknowRgltInfo(
                                            comknowRgltInfoCP.getType(),
                                            comknowRgltInfoCP.getBillId(),
                                            comknowRgltInfoCP.getEigyoCd(),
                                            comknowRgltInfoCP.getSotiId());
                                    if (callBack != null) {
                                        // 返却されたコードを通知
                                        callBack.callBackExternalSystemUrlCode(code);
                                    }
                                } catch (Exception e) {
                                    if (callBack != null) {
                                        // 例外を通知
                                        callBack.callBackExternalSystemUrlException(e);
                                    }
                                }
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
                // アイテムのテキストを"周知連絡"に置き換える
                item.setText(MENU_ITEM_NAME_COMKNOW_RGLT_INFO);

                return item;
            } else {

                BaseMenu menu = new BaseMenu(MENU_ITEM_NAME_COMKNOW_RGLT_INFO);
                for (int i = 0; i < size; i++) {
                    menu.add((BaseMenuItem) items.get(i));
                }
                return menu;
            }
        }

        // 対象が周知連絡のメニューアイテム表示対象外のとき
        return null;
    }
}

/*
 * $Log: ComknowRgltInfoFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */