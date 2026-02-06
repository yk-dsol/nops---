package jp.co.ntt_f.ops.client.common.gui.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「災対情報」クリエイターです。</p>
 * <p>[詳 細] 災対情報メニューアイテムを
 *            <code>IEmergencyMachineListFilterMenuTarget</code> の <code>#canVisibleEmergencyMachineList()</code>
 *            より判定し作成します。
 *            対象が <code>IEmergencyMachineListFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「災対情報」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @see IEmergencyMachineListFilterMenuTarget
 */
public final class EmergencyMachineListFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EmergencyMachineListFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニューアイテム「災対情報」表示対象です。
     */
    private IEmergencyMachineListFilterMenuTarget target;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget != null
                        && newTarget instanceof IEmergencyMachineListFilterMenuTarget) {
            // 対象が災対情報のアイテム表示対象のとき

            this.target = (IEmergencyMachineListFilterMenuTarget) newTarget;

            BaseMenuItem item = null;

            if (target.canVisibleEmergencyMachineList()) {

                // 災対情報画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「災対情報」クリエイターではチェックしない.
                item = new BaseMenuItem("災対情報");

                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                IEmergencyMachineListCP emergencyMachineListCP = target
                                                .getEmergencyMachineListCP();
                                IExternalSystemUrlCallBack callBack = emergencyMachineListCP
                                                .getExternalSystemUrlCallBack();
                                try {
                                    int code = SsoBrowserLauncher
                                                    .launchEmergencyMachineList(
                                                            emergencyMachineListCP.getSitenCd(),
                                                            NullValueConstants.INT_NULL,
                                                            NullValueConstants.INT_NULL,
                                                            NullValueConstants.INT_NULL,
                                                            NullValueConstants.INT_NULL,
                                                            NullValueConstants.INT_NULL);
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

        // 対象が災対情報のメニューアイテム表示対象外のとき
        return null;
    }
}

/*
 * $Log: EmergencyMachineListFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */