package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.severedestruction.DeleteAlarmRequestBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報削除要求電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 災害対策用端末ユーザ、情報表示端末ユーザ、お客様監視端末ユーザ、お客様ユーザ以外の場合に使用します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 */
public final class AlarmLogicDeleteCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmLogicDeleteCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(AlarmLogicDeleteCacheWriter.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmLogicDeleteCacheWriter() {
    }

    /**
     * <p>[概 要] 警報キャッシュのビル情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // 警報削除要求電文にキャスト
        DeleteAlarmRequestBO billBO = (DeleteAlarmRequestBO) writeHelper;

        // 削除ビル情報リスト取得
        List deleteBillList = billBO.getDelBuildingList();

        // 削除ビル数取得
        int billCount = deleteBillList.size();
        for (int i = 0; i < billCount; i++) {

            // マップに格納されたビル情報取得
            BillInfo billInfo = getBillInfo((String) deleteBillList.get(i));
            if (billInfo == null) {
                // ビル情報が存在しない場合
                if (MHH.isDebug()) {
                    MHH.debug("警報削除要求電文ビルＩＤ：" + (String) deleteBillList.get(i) + "は存在しません。");
                }
                continue;
            }

            if (MHH.isDebug()) {
                MHH.debug("論理削除対象ビル【ビルＩＤ：" + billInfo.getBillId() + "】");
            }

            // ビル情報に紐付く設備運転状態情報リスト削除は行なわない

            // ビルに紐付く全警報を論理削除
            billInfo.removeLogicAlarmInfoList();
            // ビル情報に紐付く発生中警報情報の共有警報カウントクリア
            billInfo.getUdgenAlarmInfo().clearComCnt();
            // ビル情報に紐付く発生中警報情報の地気端子種別の各項目をクリア
            billInfo.getUdgenAlarmInfo().clearTikitansi();

            // 警報情報リスト取得
            List alarmInfoList = billInfo.getAlarmInfoList();
            // 警報情報リスト件数分処理繰返し
            for (int j = alarmInfoList.size() - 1; j >= 0; j--) {
                // 警報情報取得
                AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);
                // 削除対象警報物理削除処理
                if (judgeDeleteAlarm(alarmInfo)) {
                    billInfo.removeAlarmInfoAt(alarmInfo);
                }
            }
        }
    }

    /**
     * <p>[概 要] 警報キャッシュから物理削除する対象の警報か判定を行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @return true:削除対象 false:削除非対象
     */
    private boolean judgeDeleteAlarm(AlarmInfo alarmInfo) {

        // 警報確認済みフラグ（発生）が"確認済み"、
        // 且つ警報確認済みフラグ（復旧）が"確認済み"、
        // 且つ確認画面表示フラグ（発生）が"表示しない"、
        // 且つ確認画面表示フラグ（復旧）が"表示しない"、
        // 且つ発生中画面表示フラグが"削除対象警報"の場合
        if (alarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED
                && alarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED
                && alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_NONE
                && alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_NONE
                && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM) {

            // 削除対象
            return true;
        }
        // 削除非対象
        return false;
    }
}

/*
 * $Log: AlarmLogicDeleteCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
