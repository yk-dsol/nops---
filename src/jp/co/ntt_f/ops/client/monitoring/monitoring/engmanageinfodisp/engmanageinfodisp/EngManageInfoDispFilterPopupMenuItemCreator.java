package jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「ＥＮＧ管理情報表示」クリエイターです。</p>
 * <p>[詳 細] ＥＮＧ管理情報表示メニューアイテムを
 *            <code>IEngManageInfoDispFilterMenuTarget</code> の <code>#canVisibleEngManageInfoDisp()</code>
 *            より判定し作成します。
 *            対象が <code>IEngManageInfoDispFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「ＥＮＧ管理情報表示」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @see IEngManageInfoDispFilterMenuTarget
 */
public final class EngManageInfoDispFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngManageInfoDispFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニュー名にＥＮＧ管理情報表示のメニュー名を設定します。
     */
    private static final String MENU_NAME = "ＥＮＧ情報";

    /**
     * メニューアイテム「ＥＮＧ管理情報表示」表示対象です。
     */
    private IEngManageInfoDispFilterMenuTarget target;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {
        if (newTarget != null
                        && newTarget instanceof IEngManageInfoDispFilterMenuTarget) {
            // 対象がＥＮＧ管理情報表示のアイテム表示対象のとき
            this.target = (IEngManageInfoDispFilterMenuTarget) newTarget;
            BaseMenuItem item = null;
            if (target.canVisibleA030100()) {
                // ＥＮＧ管理情報表示画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「ＥＮＧ管理情報表示」クリエイターではチェックしない.
                item = new BaseMenuItem(MENU_NAME);
                item.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                EngManageInfoDispCL frame = new EngManageInfoDispCL();
                                frame.setVisible(true);
                                frame.receiveParentParameter(target
                                                .getEngManageInfoDispReqCP());
                                frame.displayEngManageInfoDisp();
                            }
                        });
                    }
                });
                return item;
            }
        }
        // 対象がＥＮＧ管理情報表示のメニューアイテム表示対象外のとき
        return null;
    }
}


/*
 * $Log: EngManageInfoDispFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */