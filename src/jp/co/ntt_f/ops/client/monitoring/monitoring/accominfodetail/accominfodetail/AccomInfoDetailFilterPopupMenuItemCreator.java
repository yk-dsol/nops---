package jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「収容情報詳細」クリエイターです。</p>
 * <p>[詳 細] 収容情報詳細メニューアイテムを
 *            <code>IAccomInfoDetailFilterMenuTarget</code> の <code>#canVisibleA050100()</code>
 *            より判定し作成します。
 *            対象が <code>IAccomInfoDetailFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「収容情報詳細」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public final class AccomInfoDetailFilterPopupMenuItemCreator
        implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニューアイテム「収容情報詳細」表示対象です。
     */
    private IAccomInfoDetailFilterMenuTarget target;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {
        if (newTarget != null
                && newTarget instanceof IAccomInfoDetailFilterMenuTarget) {
            // 対象が収容情報詳細のアイテム表示対象のとき
            this.target = (IAccomInfoDetailFilterMenuTarget) newTarget;
            BaseMenuItem item = null;
            if (target.canVisibleA050100()) {
                // 収容情報詳細画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「収容情報詳細」クリエイターではチェックしない.
                item = new BaseMenuItem("収容情報詳細");
                item.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                AccomInfoDetailCL frame = new AccomInfoDetailCL();
                                frame.setVisible(true);
                                frame.receiveParentParameter(target.getAccomInfoDetailReqCP());
                                frame.displayAccomInfoDetail();
                            }
                        });
                    }
                });
                return item;
            }
        }
        // 対象が収容情報詳細のメニューアイテム表示対象外のとき
        return null;
    }
}


/*
 * $Log: AccomInfoDetailFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */