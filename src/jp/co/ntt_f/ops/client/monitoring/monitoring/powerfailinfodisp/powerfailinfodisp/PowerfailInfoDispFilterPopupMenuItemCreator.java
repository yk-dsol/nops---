package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「停電情報表示」クリエイターです。</p>
 * <p>[詳 細] 停電情報表示メニューアイテムを
 *            <code>IPowerfailInfoDispFilterMenuTarget</code> の <code>#canVisibleA040100()</code>
 *            より判定し作成します。
 *            対象が <code>IPowerfailInfoDispFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「停電情報表示」を作成しません。</p>
 * <p>[備 考] 機能名称が「停電」→「受電形態」に変更されています。(v2_2-05)。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/xx/xx 初版
 *            2007/01/23 v2_2-05 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 * @author 2007/01/23 鄭林琳 v2_2-05 変更
 * @see IPowerfailInfoDispFilterMenuTarget
 */
public final class PowerfailInfoDispFilterPopupMenuItemCreator
        implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailInfoDispFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニューアイテム「停電情報表示」表示対象です。
     */
    private IPowerfailInfoDispFilterMenuTarget target;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {
        if (newTarget != null
                && newTarget instanceof IPowerfailInfoDispFilterMenuTarget) {
            // 対象が停電情報表示のアイテム表示対象のとき
            this.target = (IPowerfailInfoDispFilterMenuTarget) newTarget;
            BaseMenuItem item = null;
            if (target.canVisibleA040100()) {
                // 停電情報表示画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「ＥＮＧ管理情報表示」クリエイターではチェックしない.
                // v2_2-05 変更行
                //item = new BaseMenuItem("停電情報");
                item = new BaseMenuItem("受電形態情報");
                item.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                PowerfailInfoDispCL frame = new PowerfailInfoDispCL();
                                frame.setVisible(true);
                                frame.receiveParentParameter(target.getPowerfailInfoDispReqCP());
                                frame.displayPowerfailInfoDisp();
                            }
                        });
                    }
                });
                return item;
            }
        }
        // 対象が停電情報表示のメニューアイテム表示対象外のとき
        return null;
    }
}


/*
 * $Log: PowerfailInfoDispFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */