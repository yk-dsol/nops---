package jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「多発警報マスク一覧表示」クリエイターです。</p>
 * <p>[詳 細] 多発警報マスク一覧表示メニューアイテムを
 *            <code>IManyAlarmMaskListFilterMenuTarget</code> の <code>#canVisibleA060100()</code>
 *            より判定し作成します。
 *            対象が <code>IManyAlarmMaskListFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「多発警報マスク一覧表示」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @see IManyAlarmMaskListFilterMenuTarget
 */
public final class ManyAlarmMaskListFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニュー名に多発警報マスク一覧のメニュー名を設定します。
     */
    private static final String MENU_NAME = "多発警報一覧";

    /**
     * メニューアイテム「多発警報マスク一覧表示」表示対象です。
     */
    private IManyAlarmMaskListFilterMenuTarget target;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {
        if (newTarget != null
                        && newTarget instanceof IManyAlarmMaskListFilterMenuTarget) {
            // 対象が多発警報マスク一覧表示のアイテム表示対象のとき
            this.target = (IManyAlarmMaskListFilterMenuTarget) newTarget;
            BaseMenuItem item = null;
            if (target.canVisibleA060100()) {
                // 多発警報マスク一覧表示画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「多発警報マスク一覧表示」クリエイターではチェックしない.
                item = new BaseMenuItem(MENU_NAME);
                item.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                ManyAlarmMaskListCL frame = new ManyAlarmMaskListCL();
                                frame.setVisible(true);
                                frame.receiveParentParameter(target
                                                .getManyAlarmMaskListReqCP());
                                frame.displayManyAlarmMaskList();
                            }
                        });
                    }
                });
                return item;
            }
        }
        // 対象が多発警報マスク一覧表示のメニューアイテム表示対象外のとき
        return null;
    }
}


/*
 * $Log: ManyAlarmMaskListFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */