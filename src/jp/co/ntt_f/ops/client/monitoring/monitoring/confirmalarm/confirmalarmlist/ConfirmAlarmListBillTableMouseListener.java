package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;


import java.awt.event.*; 
import java.awt.*; 

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCpIF;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.IConfirmAlarmDetailFilterMenuTarget;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認状況一覧「テーブル」マウスアダプタです。</p>
 * <p>[詳 細] 警報確認一覧画面の「テーブル」にマウスで左クリックされたときに
 *            警報詳細画面を表示させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/26 v2_2-02 新規。
 *            2007/02/06 CW26-7007SI 変更 。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/26 方 頴慧 初版
 * @author 2007/02/06 方 頴慧 CW26-7007SI 変更
 */

class ConfirmAlarmListBillTableMouseListener extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListBillTableMouseListener.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    
    /**
     * 警報詳細表示画面です。
     */
	private static ConfirmAlarmDetailCL frame = null;
	
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ConfirmAlarmListBillTableMouseListener.class);
	
	/**
     * <p>[概 要] 未確認ビルリストを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
	 * @param event 
     */

    public void mouseReleased(MouseEvent event){
        
        if (event.getComponent() instanceof ConfirmAlarmListBillTable) {
            //CW26-7007SI 追加開始
            //左クッリク時、警報詳細呼び出し
            if (event.getButton() == MouseEvent.BUTTON1) {
            //CW26-7007SI 追加終了
                //警報確認詳細呼び出し処理
                Point pt = event.getPoint();
                ConfirmAlarmListBillTable table = (ConfirmAlarmListBillTable) event
                        .getComponent();
                int nrow = table.rowAtPoint(pt);
                int ncol = table.columnAtPoint(pt);
                ConfirmAlarmListBillTableModel model = (ConfirmAlarmListBillTableModel) table
                        .getModel();
                ConfirmAlarmListAlarmInfo currentCell = (ConfirmAlarmListAlarmInfo) model
                        .getValueAt(nrow, ncol);
                if (MHH.isDebug()) {
                    MHH.debug("警報確認詳細呼び出しを行います。 : "
                            + currentCell.getTableBillNm());
                }

                final ConfirmAlarmListMenuTarget target = new ConfirmAlarmListMenuTarget(
                        currentCell);

                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        frame = ConfirmAlarmDetailCL.getInstance();
                        frame.show(target.getConfirmAlarmDetailCp());
                    }
                });
            //CW26-7007SI 追加開始
            }
            //CW26-7007SI 追加終了
        }

    }
    

    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされた警報確認一覧表示画面「テーブル」の行が対象となります。
     *           「テーブル」の行をラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private final class ConfirmAlarmListMenuTarget implements IConfirmAlarmDetailFilterMenuTarget {


        /**
         * マウスクリックされた警報確認一覧表示画面テーブル行の警報情報です。
         */
        private ConfirmAlarmListAlarmInfo alarmInfo;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newAlarmInfo マウスクリックされた警報確認一覧表示画面テーブル行の警報情報
         */
        private ConfirmAlarmListMenuTarget(ConfirmAlarmListAlarmInfo newAlarmInfo) {

            alarmInfo = newAlarmInfo;
        }

        /**
         * <p>[概 要] メニューアイテム「警報確認詳細」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「警報確認詳細」の表示可能フラグ
         */
        public boolean canVisibleConfirmAlarmDetail() {

            return true;
        }

        /**
         * <p>[概 要] 警報確認詳細情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報確認詳細情報受取パラメータ
         */
        public ConfirmAlarmDetailCpIF getConfirmAlarmDetailCp() {

            ConfirmAlarmDetailCP cp = new ConfirmAlarmDetailCP();

            // 東西OPC識別CDを設定
            cp.setA010200eandwOpcDistingCd(CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店CDを設定
            cp.setA010200blockBranchCd(alarmInfo.getSitenCd());
            // 県域支店CDを設定
            cp.setA010200kenikiBranchCd(alarmInfo.getEigyoCd());
            // サービスセンタCDを設定
            cp.setA010200scCd(alarmInfo.getScCd());
            // ビルIDを設定
            cp.setA010200bilId(alarmInfo.getBillId());

            return cp;
        }
    }

}
