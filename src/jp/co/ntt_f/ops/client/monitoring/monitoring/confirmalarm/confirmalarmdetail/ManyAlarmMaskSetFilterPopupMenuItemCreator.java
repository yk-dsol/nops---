package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JMenuItem;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 多発警報設定画面ポップアップメニュー作成クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class ManyAlarmMaskSetFilterPopupMenuItemCreator implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskSetFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(ManyAlarmMaskSetFilterPopupMenuItemCreator.class);

    /**
     * 対象オブジェクトです。
     */
    private IManyAlarmMaskSetFilterMenuTarget target;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {
        if (MHH.isDebug()) {
            MHH.debug("ManyAlarmMaskSetFilterPopupMenuItemCreator.createMenuItem: Start");
        }
        // 対象が多発警報設定のとき
        if (newTarget instanceof IManyAlarmMaskSetFilterMenuTarget) {

            this.target = (IManyAlarmMaskSetFilterMenuTarget) newTarget;

            if (this.target.canVisibleManyAlarmMaskSet()) {
                BaseMenuItem menuItem = new BaseMenuItem();
                menuItem.setText("多発警報設定");
                menuItem.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {

                        // パラメータクラス取得
                        ManyAlarmMaskSetCP cp = target.getManyAlarmMaskSetCP();
                        // 画面クラスにキャストし、多発警報設定確認ダイアログ表示処理呼び出し
                        ((ConfirmAlarmDetailCL) cp.getParentFrame()).showMnyAlrmMskSetDialog(cp.getAlarmInfo());
                    }
                });

                if (MHH.isDebug()) {
                    MHH.debug("ManyAlarmMaskSetFilterPopupMenuItemCreator.createMenuItem: End");
                }

                return menuItem;

            }
        }

        return null;
    }
}


/*
 * $Log: ManyAlarmMaskSetFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
