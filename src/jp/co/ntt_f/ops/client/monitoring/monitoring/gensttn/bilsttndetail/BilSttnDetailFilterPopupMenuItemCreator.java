package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import javax.swing.JFrame;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビル状況詳細画面ポップアップメニュー作成クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/21 v2_2-04変更</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2006/12/21 田中 久夫 v2_2-04変更
 */
public final class BilSttnDetailFilterPopupMenuItemCreator implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    //V2_2-04追加開始
    /**
     * 最大化かつ最小化された状態のビットマスク値です。
     */
    private static final int MAX_MIN_STATE = 7;

    /**
     * 最大化された状態のビットマスク値です。
     */
    private static final int MAX_STATE = 6;

    //V2_2-04追加終了

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(BilSttnDetailFilterPopupMenuItemCreator.class);

    /**
     * 対象オブジェクトです。
     */
    private IBilSttnDetailFilterMenuTarget target;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履歴]　v2_2-04変更 </p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget != null
                && newTarget instanceof IBilSttnDetailFilterMenuTarget) {
            // 対象が運転状態アイテム表示対象のとき

            this.target = (IBilSttnDetailFilterMenuTarget) newTarget;

            BaseMenuItem item = null;
            if (MHH.isDebug()) {
                MHH.debug("ビル状況詳細creator:" + target.canVisibleBilID());
            }
            if (target.canVisibleBilID()) {
                item = new BaseMenuItem("ビル状況詳細");
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {
                                //V2_2-04変更開始
                                //BilSttnDetailCL frame = new BilSttnDetailCL();
                                //frame.setVisible(true);
                                //frame.receiveParentParameter(target.getBilSttnDetailCp());
                                //frame.displayBilSttnDetail();
                                BilSttnDetailCL frame = BilSttnDetailCL.getInstance();
                                //現在ビル状況詳細画面に表示されているビルのビルID
                                String nowBillId = frame.getBillId();

                                IBilSttnDetailCP bilcp = target.getBilSttnDetailCp();

                                //新たに表示しようとしているビルのビルID
                                String nextBillId = bilcp.getbilId();

                                if (MHH.isDebug()) {
                                    MHH.debug("ビル状況詳細creator[nowBillId]:" + nowBillId);
                                    MHH.debug("ビル状況詳細creator[nextBillId]:" + nextBillId);
                                    MHH.debug("ビル状況詳細creator:[isErrorDialogFlg()]:" + frame.isErrorDialogFlg());
                                }
                                if (nextBillId != null
                                        && !nextBillId.equals(nowBillId)
                                        && !frame.isErrorDialogFlg()) {
                                    frame.receiveParentParameter(bilcp);
                                    frame.displayBilSttnDetail();
                                }

                                //画面の状態を判定
                                if (frame.getExtendedState() == MAX_STATE
                                        || frame.getExtendedState() == MAX_MIN_STATE) {
                                    // 画面の状態を最大化に設定
                                    frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
                                } else {
                                    // 画面の状態を通常に設定
                                    frame.setExtendedState(JFrame.NORMAL);
                                }
                                if (MHH.isDebug()) {
                                    MHH.debug("ビル状況詳細creator[isRunningDialogFlg()]:" + frame.isRunningDialogFlg());
                                }
                                //処理中ダイアログ表示中はなにもしない、それ以外は画面表示を行う
                                if (!frame.isRunningDialogFlg()) {
                                    frame.setVisible(true);
                                }
                                //V2_2-04変更終了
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
 * $Log: BilSttnDetailFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
