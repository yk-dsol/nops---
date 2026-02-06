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
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「警報マスク一覧」クリエイターです。</p>
 * <p>[詳 細] 警報マスク一覧メニューアイテムを
 *            <code>IAlarmMaskFilterMenuTarget</code> の <code>#canVisibleAlarmMask()</code>
 *            より判定し作成します。
 *            対象が <code>IAlarmMaskFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「警報マスク一覧」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see IAlarmMaskFilterMenuTarget
 */
public final class AlarmMaskFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニューアイテム「警報マスク一覧」表示対象です。
     */
    private IAlarmMaskFilterMenuTarget target;


    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget != null
                        && newTarget instanceof IAlarmMaskFilterMenuTarget) {
            // 対象が警報マスク一覧のアイテム表示対象のとき

            this.target = (IAlarmMaskFilterMenuTarget) newTarget;

            BaseMenuItem item = null;

            if (target.canVisibleAlarmMask()) {

                // 警報マスク一覧画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「警報マスク一覧」クリエイターではチェックしない.
                item = new BaseMenuItem("警報マスク一覧");

                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                IAlarmMaskCP bilInfoCP = target.getAlarmMaskCP();
                                IExternalSystemUrlCallBack callBack = bilInfoCP
                                                .getExternalSystemUrlCallBack();
                                try {
                                    int code = SsoBrowserLauncher
                                        .launchAlarmMask(bilInfoCP.getBillId(),
                                                         bilInfoCP.getEigyoCd());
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

                return item;
            }
        }

        // 対象が警報マスク一覧のメニューアイテム表示対象外のとき
        return null;
    }
}

/*
 * $Log: AlarmMaskFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */