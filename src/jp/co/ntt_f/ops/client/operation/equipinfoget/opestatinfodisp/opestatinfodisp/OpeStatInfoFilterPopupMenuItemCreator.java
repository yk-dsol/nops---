package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfosetup.OpeStatInfoSetupCL;

/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「運転状態」クリエイターです。</p>
 * <p>[詳 細] 運転状態メニューアイテムを
 *            <code>IOpeStatInfoFilterMenuTarget</code> の <code>#canVisibleOpeStatInfo()</code>
 *            より判定し作成します。
 *            対象が <code>IOpeStatInfoFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「運転状態」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @see IOpeStatInfoFilterMenuTarget
 */
public final class OpeStatInfoFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニューアイテム「運転状態」表示対象です。
     */
    private IOpeStatInfoFilterMenuTarget target;


    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget != null
                        && newTarget instanceof IOpeStatInfoFilterMenuTarget) {
            // 対象が運転状態のアイテム表示対象のとき

            this.target = (IOpeStatInfoFilterMenuTarget) newTarget;

            BaseMenuItem item = null;

            if (target.canVisibleOpeStatInfo()) {

                item = new BaseMenuItem("運転状態");

                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                OpeStatInfoCP cp = target.getOpeStatInfoCP();

                                if (cp.getShoriNo() == null
                                        || cp.getShoriNo().length() <= 0) {
                                    // 引渡しパラメータの処理番号が未設定の場合、
                                    // 運転状態情報設定画面を表示
                                    OpeStatInfoSetupCL frame = new OpeStatInfoSetupCL();
                                    frame.receiveParentParameter(cp);
                                    frame.displayOpeStatInfoSetup();
                                    frame.setVisible(true);

                                } else {
                                    // 引渡しパラメータの処理番号が設定されている場合、
                                    // 運転状態情報表示画面を表示
                                    OpeStatInfoDispCL frame = new OpeStatInfoDispCL();
                                    frame.receiveParentParameter(cp);
                                    frame.displayOpeStatInfoDisp();
                                    frame.setVisible(true);
                                }
                            }
                        });
                    }
                });

                return item;
            }
        }

        // 対象が運転状態のメニューアイテム表示対象外のとき
        return null;
    }
}

/*
 * $Log: OpeStatInfoFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */