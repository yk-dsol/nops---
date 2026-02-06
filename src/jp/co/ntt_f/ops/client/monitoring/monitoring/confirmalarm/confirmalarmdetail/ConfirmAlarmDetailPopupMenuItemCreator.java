package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認詳細画面ポップアップメニュー作成クラスです。</p>
 * <p>[詳 細] 多発警報一覧、監視情報管理から利用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class ConfirmAlarmDetailPopupMenuItemCreator implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(ConfirmAlarmDetailPopupMenuItemCreator.class);

    /**
     * 対象オブジェクトです。
     */
    private IConfirmAlarmDetailFilterMenuTarget target;

    /**
     * 警報確認詳細画面です。
     */
    private static ConfirmAlarmDetailCL frame = null;


    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {
        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailPopupMenuItemCreator.createMenuItem: Start");
        }
        // 対象が警報確認のとき
        if (newTarget instanceof IConfirmAlarmDetailFilterMenuTarget) {

            this.target = (IConfirmAlarmDetailFilterMenuTarget) newTarget;

            BaseMenuItem item = null;
            if (target.canVisibleConfirmAlarmDetail()) {
                item = new BaseMenuItem("警報確認詳細");
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {
                                // 確認詳細画面の唯一のインスタンス取得
                                frame = ConfirmAlarmDetailCL.getInstance();
                                // 警報確認画面初期表示処理実行
                                frame.show(target.getConfirmAlarmDetailCp());
                            }
                        });
                    }
                });

                if (MHH.isDebug()) {
                    MHH.debug("ConfirmAlarmDetailPopupMenuItemCreator.createMenuItem: End");
                }

                return item;
            }
        }

        return null;
    }
}


/*
 * $Log: ConfirmAlarmDetailPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
