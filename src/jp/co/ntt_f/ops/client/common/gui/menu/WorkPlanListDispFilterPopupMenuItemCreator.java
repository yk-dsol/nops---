package jp.co.ntt_f.ops.client.common.gui.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;


/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「作業計画」クリエイターです。</p>
 * <p>[詳 細] 作業計画メニューアイテムを
 *            <code>IWorkPlanListDispFilterMenuTarget</code> の <code>#canVisibleWorkPlanListDisp()</code>
 *            より判定し作成します。
 *            対象が <code>IWorkPlanListDispFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「作業計画」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see IWorkPlanListDispFilterMenuTarget
 */
public final class WorkPlanListDispFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WorkPlanListDispFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニューアイテム「作業計画」表示対象です。
     */
    private IWorkPlanListDispFilterMenuTarget target;


    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget != null
                        && newTarget instanceof IWorkPlanListDispFilterMenuTarget) {
            // 対象が作業計画のアイテム表示対象のとき

            this.target = (IWorkPlanListDispFilterMenuTarget) newTarget;

            BaseMenuItem item = null;

            if (target.canVisibleWorkPlanListDisp()) {

                // 作業計画画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「作業計画」クリエイターではチェックしない.
                item = new BaseMenuItem("作業計画");

                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                IWorkPlanListDispCP workPlanListDispCP = target
                                                .getWorkPlanListDispCP();
                                IExternalSystemUrlCallBack callBack = workPlanListDispCP
                                                .getExternalSystemUrlCallBack();
                                try {
                                    int code = SsoBrowserLauncher
                                        .launchWorkPlanListDisp(
                                            workPlanListDispCP.getBillId(),
                                            workPlanListDispCP.getYmd());
                                    if (callBack != null) {
                                        // 返却されたコードを通知
                                        callBack
                                            .callBackExternalSystemUrlCode(code);
                                    }
                                } catch (Exception e) {
                                    if (callBack != null) {
                                        // 例外を通知
                                        callBack
                                            .callBackExternalSystemUrlException(e);
                                    }
                                }

                            }
                        });
                    }
                });

                return item;
            }
        }

        // 対象が作業計画のメニューアイテム表示対象外のとき
        return null;
    }
}

/*
 * $Log: WorkPlanListDispFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */