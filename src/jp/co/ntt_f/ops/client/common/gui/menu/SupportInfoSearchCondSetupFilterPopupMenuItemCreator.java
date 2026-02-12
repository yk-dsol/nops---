package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCL;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「対応情報検索」クリエイターです。</p>
 * <p>[詳 細] 対応情報検索メニューアイテムを
 *            <code>ISupportInfoSearchCondSetupFilterMenuTarget</code> の <code>#canVisibleSupportInfoSearchCondSetup()</code>
 *            より判定し作成します。
 *            対象が <code>ISupportInfoSearchCondSetupFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「対応情報検索」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE21</p>
 * <p>Copyright(c) 2026 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 金 スヒョン
 * @see ISupportInfoSearchCondSetupFilterMenuTarget
 */
public class SupportInfoSearchCondSetupFilterPopupMenuItemCreator implements
IFilterMenuItemCreation {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";
    
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(BilSttnDetailFilterPopupMenuItemCreator.class);

    /**
     * メニューアイテム「対応情報検索」表示対象です。
     */
    private ISupportInfoSearchCondSetupFilterMenuTarget target;
    
    /**
     * 「対応情報検索」メニューアイテム文字列です。
     */
    private static final String MENU_ITEM_NAME_REGINTMEAS = "対応情報検索";

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget != null
                && newTarget instanceof ISupportInfoSearchCondSetupFilterMenuTarget) {
            // 対象が運転状態アイテム表示対象のとき

            this.target = (ISupportInfoSearchCondSetupFilterMenuTarget) newTarget;

            BaseMenuItem item = null;
            if (MHH.isDebug()) {
                MHH.debug("対応情報検索creator:" + target.canVisibleSupportInfoSearchCondSetup());
            }
            if (target.canVisibleSupportInfoSearchCondSetup()) {
                item = new BaseMenuItem("対応情報検索");
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {
                                SupportInfoSearchCondSetupCL frame = SupportInfoSearchCondSetupCL.getInstance();
                                ISupportInfoSearchCondSetupCP setupCp = target.getSupportInfoSearchCondSetupCP();
                                frame.receiveParameter(frame, setupCp);
                                frame.setVisible(true);
                                frame.doDisplaySupportInfoSearchCondSetupCL();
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

/*
 * $Log$
 */