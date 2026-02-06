package jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「診断情報」クリエイターです。</p>
 * <p>[詳 細] 診断情報メニューアイテムを
 *            <code>ICheckInfoFilterMenuTarget</code> の <code>#canVisibleCheckInfo()</code>
 *            より判定し作成します。
 *            対象が <code>ICheckInfoFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「診断情報」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see ICheckInfoFilterMenuTarget
 */
public final class CheckInfoDispFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoDispFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 「診断情報」メニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_CHECK_INFO_DISP = "診断情報";

    /**
     * メニューアイテム「診断情報」表示対象です。
     */
    private ICheckInfoFilterMenuTarget target;


    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget != null
                        && newTarget instanceof ICheckInfoFilterMenuTarget) {
            // 対象が診断情報のアイテム表示対象のとき

            this.target = (ICheckInfoFilterMenuTarget) newTarget;

            BaseMenuItem item = null;

            if (target.canVisibleCheckInfo()) {

                item = new BaseMenuItem();

                item.setText(MENU_ITEM_NAME_CHECK_INFO_DISP);
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                ICheckInfoDispCP checkInfoDispCP = target
                                                .getCheckInfoDispReqCP();
                                CheckInfoDispCL frame = new CheckInfoDispCL();
                                frame.receiveParentParameter(checkInfoDispCP);
                                frame.show();

                                frame.displayCheckInfoDisp();
                            }
                        });
                    }
                });

                return item;
            }
        }

        // 対象が診断情報のメニューアイテム表示対象外のとき
        return null;
    }
}

/*
 * $Log: CheckInfoDispFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */