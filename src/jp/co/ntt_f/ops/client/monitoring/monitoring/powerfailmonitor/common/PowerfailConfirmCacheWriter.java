package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.common;

import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// CW22-0127SI 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.AutoRestConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedDeleteFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.PowerfailInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.TerminalCommonInfo;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電確認処理のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/07 CW22-0126 SI 修正</p>
 * <p>[履 歴] 2007/03/07 CW22-0127 SI 修正</p>
 * <p>[履 歴] 2007/04/03 CW22-0269 SI 修正</p>
 * <p>[履 歴] 2007/04/24 CW22-0333 SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/07 浅野 智博 CW22-0126 SI バグ修正
 * @author 2007/03/07 浅野 智博 CW22-0127 SI バグ修正
 * @author 2007/04/03 原口 雅則 CW22-0269 SI バグ修正
 * @author 2007/04/24 原口 雅則 CW22-0333 SI バグ修正
 */
public final class PowerfailConfirmCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailConfirmCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(PowerfailConfirmCacheWriter.class);

    /**
     * <p>[概 要] 停電確認処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗したことを示す例外
     */
    public void writeCache(Object writeHelper) throws AlarmCacheException {

        // 警報情報の null 判定用フラグ
        boolean isNullChecker = false;

        List bilList = (List) writeHelper;
        int bilListCount = bilList.size();
        for (int i = 0; i < bilListCount; i++) {

            PowerfailConfirmBO powerfailConfirmBo = (PowerfailConfirmBO) bilList.get(i);
            BillInfo billInfo = getBillInfo(powerfailConfirmBo.getBillId());
            if (billInfo == null) {
                // ビル情報が存在していなかった場合
                if (MHH.isDebug()) {
                    MHH.debug("ビル情報無し【ビルＩＤ：" + powerfailConfirmBo.getBillId() + "】");
                }
                continue;
            }

            // 確認対象の警報情報を警報キャッシュから取得
            AlarmInfo alarmInfo = null;
            List detailList = powerfailConfirmBo.getPowerfailConfirmDetailList();
            int detailListCount = detailList.size();
            for (int j = 0; j < detailListCount; j++) {
                // 警報確認情報を取得
                PowerfailConfirmDetailBO detailBo = (PowerfailConfirmDetailBO) detailList.get(j);
                // 確認された警報IDの警報情報取得
                alarmInfo = billInfo.findAlarmInfoAt(detailBo.getGenId());
                if (alarmInfo == null) {
                    // 警報情報が存在しなかった場合
                    if (MHH.isDebug()) {
                        MHH.debug("警報情報無し【発生警報ID：" + detailBo.getGenId() + "】");
                    }
                    isNullChecker = true;
                    continue;
                }
                if (detailBo.getGenRestFlg() == HeHuFlgConstants.GENERATING) {
                    // 確認された警報が発生の場合

                    // 確認済みフラグ(発生)に"確認済み"設定
                    alarmInfo.setGenConfirmedFlg(ConfirmedFlgConstants.CONFIRMED);

                } else if (detailBo.getGenRestFlg() == HeHuFlgConstants.RESTORATION) {
                    // 確認された警報が復旧の場合

                    // 確認済みフラグ(復旧)に"確認済み"設定
                    alarmInfo.setRestConfirmedFlg(ConfirmedFlgConstants.CONFIRMED);
                }

                // CW22-0269SI 追加開始
                // 擬似復旧の警報は確認済みにする
                if (alarmInfo.getRestId() == alarmInfo.getGenId() * (-1)) {

                    // 確認済みフラグ(復旧)に"確認済み"設定
                    alarmInfo.setRestConfirmedFlg(ConfirmedFlgConstants.CONFIRMED);
                }
                // CW22-0269SI 追加終了

                // 警報削除処理
                if (alarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED
                        && alarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED) {
                    // 発生、復旧共に確認済みの場合

                    // 警報情報から削除する
                    billInfo.removeAlarmInfoAt(alarmInfo);
                }
            }

            // ビル停電管理情報の取得
            PowerfailInfo powerfailInfo = billInfo.findPowerfailInfoAt(powerfailConfirmBo.getSotiId());
            if (powerfailInfo == null) {
                // ビル停電管理情報が存在していなかった場合
                if (MHH.isDebug()) {
                    MHH.debug("停電情報無し【監視装置ＩＤ：" + powerfailConfirmBo.getSotiId() + "】");
                }
                continue;
            }

            // ビル停電管理情報の更新
            if (powerfailConfirmBo.getSyoTkeihoHatId() != NullValueConstants.LONG_NULL
                    && powerfailConfirmBo.getSyoTkeihoHatId() == powerfailInfo.getFirstGenId()) {
                // 初回発生警報IDが一致した場合

                // 初回発生確認フラグに "確認済" 設定
                powerfailInfo.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);
            }

            if (powerfailConfirmBo.getSyoTkeihoFukId() != NullValueConstants.LONG_NULL
                    && powerfailConfirmBo.getSyoTkeihoFukId() == powerfailInfo.getFirstRestId()) {
                // 初回復旧警報IDが一致した場合

                // 初回復旧確認フラグに "確認済" 設定
                powerfailInfo.setFirstRestFlg(MikakuFlgConstants.CONFIRMED);
            }

            if (powerfailConfirmBo.getSaiTkeihoHatId() != NullValueConstants.LONG_NULL
                    && powerfailConfirmBo.getSaiTkeihoHatId() == powerfailInfo.getLatestGenId()) {
                // 最新発生警報IDが一致した場合

                // 最新発生確認フラグに "確認済" 設定
                powerfailInfo.setLatestGenFlg(MikakuFlgConstants.CONFIRMED);
            }

            if (powerfailConfirmBo.getSaiTkeihoFukId() != NullValueConstants.LONG_NULL
                    && powerfailConfirmBo.getSaiTkeihoFukId() == powerfailInfo.getLatestRestId()) {
                // 最新復旧警報IDが一致した場合

                // 最新復旧確認フラグに "確認済" 設定
                powerfailInfo.setLatestRestFlg(MikakuFlgConstants.CONFIRMED);
            }

            // ビル停電管理情報の更新
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
            // 個別監視フラグの取得
            TerminalCommonInfo terminalCommonInfo = getTerminalCommonInfo();
            int kansiFlg = terminalCommonInfo.getKansiFlg();

            // 統制措置端末ユーザでかつ基本監視の場合
            // 災害対策用端末ユーザの場合
            // 情報表示端末ユーザの場合
            // お客様監視端末ユーザでかつ業拡装置フラグが0(ＢＬ)の場合
            // お客様端末ユーザの場合
            if (((clientCommonInfo.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER)
                    && (kansiFlg == KansiFlagConstants.BASIC))
                || (clientCommonInfo.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER)
                || (clientCommonInfo.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER)
                || ((clientCommonInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && (powerfailInfo.getGyksotiFlg() == GykFlgConstants.FLAG_OFF))
                || (clientCommonInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER)) {

                if ((powerfailInfo.getFirstGenFlg() == MikakuFlgConstants.CONFIRMED)
                    && (powerfailInfo.getFirstRestFlg() == MikakuFlgConstants.CONFIRMED)
                    && (powerfailInfo.getLatestGenFlg() == MikakuFlgConstants.CONFIRMED)
                    && (powerfailInfo.getLatestRestFlg() == MikakuFlgConstants.CONFIRMED)
                    && (powerfailInfo.getHanteiHeHuFlg() == GenRestDistingConstants.GEN_AND_REST)) {
                    // 全て確認済の場合は削除する

                    billInfo.removePowerfailInfoAt(powerfailInfo);

                // CW22-0127SI 追加開始
                // ビル停電管理情報・自動復旧識別フラグが「自動復旧あり」の場合
                } else if (powerfailInfo.getAutoRestFlg() == AutoRestConstants.AUTOREST_EXIST) {

                    // 警報キャッシュ・ビル停電管理情報を削除する
                    billInfo.removePowerfailInfoAt(powerfailInfo);

                // CW22-0127SI 追加終了
                }
            // CW22-0269SI 追加開始
            } else if ((clientCommonInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && (powerfailInfo.getGyksotiFlg() == GykFlgConstants.FLAG_ON)) {
                // お客様監視端末ユーザでかつ業拡装置フラグが1(業拡)の場合

                if ((powerfailInfo.getAutoRestFlg() == AutoRestConstants.AUTOREST_EXIST)) {
                    // ビル停電管理情報・自動復旧識別フラグが「自動復旧あり」の場合

                    // 警報キャッシュ・ビル停電管理情報を削除する
                    billInfo.removePowerfailInfoAt(powerfailInfo);

                // CW22-0333SI 追加開始
                } else if ((powerfailInfo.getHanteiHeHuFlg() == GenRestDistingConstants.GEN_AND_REST)
                        && powerfailInfo.isConfirmed()
                        && (powerfailInfo.getConfirmedDeleteFlg() == ConfirmedDeleteFlgConstants.DELETE_YES)) {
                    // 発生・復旧識別が「発生復旧」でかつ、全て確認済でかつ、確認時削除フラグが「削除対象」の場合

                    // 警報キャッシュ・ビル停電管理情報を削除する
                    billInfo.removePowerfailInfoAt(powerfailInfo);
                // CW22-0333SI 追加終了
                }
            // CW22-0269SI 追加終了
            }

            // CW22-0126SI 削除開始
            // 未確認警報の件数カウント処理
            //billInfo.getUnconfirmedArmInfo().powerfailCount(billInfo);
            // CW22-0126SI 削除終了

            // CW22-0126SI 追加開始
            // 未確認警報が存在するか確認
            List powerfailList = billInfo.getPowerfailInfoList();
            // 警報件数
            int powerfailListCount = powerfailList.size();
            // 未確認警報の存否フラグ(true:存在する、false：全て確認済)
            boolean unconfirmedFlg = false;

            for (int j = 0; j < powerfailListCount; j++) {
                powerfailInfo = (PowerfailInfo) powerfailList.get(j);
                if ((powerfailInfo != null) && powerfailInfo.isUnconfirmed()) {
                    // 「未確認」ならフラグを設定
                    unconfirmedFlg = true;
                }
            }
            // ビル停電管理情報が０件、または全て確認済の場合は
            // 停電（発生）件数、停電（復旧）件数に０を設定する
            if (!unconfirmedFlg) {
                billInfo.getUnconfirmedArmInfo().setPowerfailGenCnt(0);
                billInfo.getUnconfirmedArmInfo().setPowerfailRestCnt(0);
            }
            // CW22-0126SI 追加終了
        }

        if (isNullChecker) {
            throw new AlarmNotExistsException();
        }
    }
}

/*
 * $Log: PowerfailConfirmCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
