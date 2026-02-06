package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「簡易しきい値設定」クリエイターです。</p>
 * <p>[詳 細] 簡易しきい値設定メニューアイテムを
 *            <code>IKanniThrhldMenuTarget</code> の <code>#canVisibleKanniThrhld()</code>
 *            より判定し作成します。
 *            対象が <code>IKanniThrhldMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「簡易しきい値設定」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2007/12/04 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/04 ユン 初版
 * @see IKanniThrhldMenuTarget
 */
public final class KanniThrhldPopupMenuItemCreator implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 「簡易しきい値設定」メニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_KANNITHRHLD_SET = "簡易しきい値設定";

    /**
     * メニューアイテム「簡易しきい値設定」表示対象です。
     */
    private IKanniThrhldMenuTarget target = null;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {
        if (newTarget != null
                && newTarget instanceof IKanniThrhldMenuTarget) {
            // 対象が簡易しきい値設定のアイテム表示対象のとき
            this.target = (IKanniThrhldMenuTarget) newTarget;

            BaseMenuItem item = null;

            if (target.canVisibleKanniThrhld()) {

                item = new BaseMenuItem();

                item.setText(MENU_ITEM_NAME_KANNITHRHLD_SET);
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {
                            // 定間隔計測からの起動のみ対応
                            // オペレータ初動サポート、アラーム通知未対応
                            public void run() {

                                KanniThrhldWizCP kanniThrhldWizCP = (KanniThrhldWizCP) target
                                                .getKanniThrhldWizReqCP();

                                KanniThrhldWizCL frame = new KanniThrhldWizCL(null, kanniThrhldWizCP);
                                frame.show();
                            }
                        });
                    }
                });

                return item;
            }
        }
        return null;

    }

}
