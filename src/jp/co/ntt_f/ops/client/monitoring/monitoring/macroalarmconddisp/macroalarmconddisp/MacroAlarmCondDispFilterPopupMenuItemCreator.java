package jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「マクロ警報情報」クリエイターです。</p>
 * <p>[詳 細] マクロ警報情報メニューアイテムを
 *            <code>IMacroAlarmCondDispFilterMenuTarget</code> の <code>#canVisibleA070100()</code>
 *            より判定し作成します。
 *            対象が <code>IMacroAlarmCondDispFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「マクロ警報条件表示」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @see IMacroAlarmCondDispFilterMenuTarget
 */
public final class MacroAlarmCondDispFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmCondDispFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニュー名にマクロ警報条件表示のメニュー名を設定します。
     */
    private static final String MENU_NAME = "マクロ警報情報";

    /**
     * メニューアイテム「マクロ警報条件表示」表示対象です。
     */
    private IMacroAlarmCondDispFilterMenuTarget target;

    /**
     * 「マクロ警報条件表示」の画面遷移パラメータの配列です。
     */
    private IMacroAlarmCondDispCP[] cpBox;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] 画面遷移パラメータを配列で受け取り、遷移パラメータの警報履歴ＩＤの数分だけ画面表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {
        if (newTarget != null
                        && newTarget instanceof IMacroAlarmCondDispFilterMenuTarget) {

            // 対象がマクロ警報条件表示のアイテム表示対象のとき
            this.target = (IMacroAlarmCondDispFilterMenuTarget) newTarget;
            BaseMenuItem item = null;
            if (target.canVisibleA070100()) {

                // 画面間パラメータの配列を取得
                cpBox = target.getMacroAlarmCondDispReqCP();

                // マクロ警報条件表示画面の制限はありません。
                // よって引渡しパラメータのチェックは
                // メニューアイテム「マクロ警報条件表示」クリエイターではチェックしません。
                item = new BaseMenuItem(MENU_NAME);
                item.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        for (int i = 0; i < cpBox.length; i++) {

                            // 配列の要素を取り出し
                            final IMacroAlarmCondDispCP cp = cpBox[i];

                            // 配列の要素数分だけ画面表示処理を実行します。
                            SwingUtilities.invokeLater(new Runnable() {
                                public void run() {
                                    MacroAlarmCondDispCL frame = new MacroAlarmCondDispCL();
                                    frame.setVisible(true);
                                    frame.receiveParentParameter(cp);
                                    frame.displayMacroAlarmCondDispInfo();
                                }
                            });
                        }
                    }
                });
                return item;
            }
        }

        // 対象がマクロ警報条件表示のメニューアイテム表示対象外の際、nullを返します。
        return null;
    }
}


/*
 * $Log: MacroAlarmCondDispFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */