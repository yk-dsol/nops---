package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

import java.util.Date;
import java.util.List;

//CW22-0127SI 追加開始
import java.util.ArrayList;
//CW22-0306SI 追加行
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.PowerfailInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.AutoRestConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.PowerfailJudge;
// CW22-0127SI 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.BillDeleteFlgConstants;
//CW22-0154SI 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.BillMonitoringTargetFlgConstants;
//CW22-0154SI 追加終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmAlmUpdFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
//CW22-0143SI 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenAlarmFlgConstants;
//CW22-0143SI 追加終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MeasValInfo;
//CW22-0306SI 追加行
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
//CW22-0143SI 追加行
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
//CW22-0296SI 追加行
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//CW22-0272SI 追加行
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.SetteiJyotaisbtCdConstants;
//CW22-0306SI 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
//CW22-0306SI 追加終了
import jp.co.ntt_f.ops.message.cs.common.AlarmMeasBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBuildingEndBO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 初期ロードビル終了電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 災害対策用端末ユーザ、情報表示端末ユーザ、お客様監視端末ユーザ、お客様ユーザの場合に使用します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/xx/xx 初版。
 *            2006/12/21 v2_2-27 変更。
 *            2007/02/22 CW22-7028SI バグ修正。
 *            2007/03/12 CW22-0143SI バグ修正。
 *            2007/03/21 CW22-0203SI バグ修正。
 *            2007/03/23 CW22-0154SI バグ修正。
 *            2007/04/10 CW22-0272SI 修正。
 *            2007/04/12 CW22-0306SI バグ修正。
 *            2007/04/13 CW22-0296SI 修正。
 *            2007/04/16 CW22-0260SI バグ修正。
 *            2007/06/08 故障ID：0000335 対応
 *            2007/11/01 v3_1-23 変更
 *            2008/03/03 CW31-0311SI 修正</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/12/21 鄭林琳 v2_2-27 変更
 * @author 2007/02/22 鄭林琳 CW22-7028SI バグ修正
 * @author 2007/03/09 金 鍾煥 CW22-0127SI 対応
 * @author 2007/03/12 鄭林琳 CW22-0143SI バグ修正
 * @author 2007/03/21 鄭林琳 CW22-0203SI バグ修正
 * @author 2007/03/23 鄭林琳 CW22-0154SI バグ修正
 * @author 2007/04/10 中嶋 善夫 CW22-0272SI 修正
 * @author 2007/04/12 山田 直樹 CW22-0306SI バグ修正
 * @author 2007/04/13 原口 雅則 CW22-0296SI 修正
 * @author 2007/04/16 山田 直樹 CW22-0260SI バグ修正
 * @author 2007/06/08 方 頴慧 故障ID：0000335 対応
 * @author 2007/11/01 方 頴慧 v3_1-23 変更
 * @author 2008/03/03 方 頴慧 CW31-0311SI 修正
 */
public final class LoadingBuildingEndCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LoadingBuildingEndCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(LoadingBuildingEndCacheWriter.class);
    // v3_1-23 追加開始
    /**
     * 退避警報情報です。
     */
    private DelBilCopyInfo newDelBilCopyInfo = null;
    // v3_1-23 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param delBilCopyInfo 退避警報
     */
    // v3_1-23 変更開始
    //public LoadingBuildingEndCacheWriter() {
    //}
    public LoadingBuildingEndCacheWriter(DelBilCopyInfo delBilCopyInfo) {
        this.newDelBilCopyInfo = delBilCopyInfo;
    }
    // v3_1-23 変更終了
    /**
     * <p>[概 要] 警報キャッシュのビル情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // 初期ロードビル終了電文にキャスト
        InitialLoadingBuildingEndBO billBO = (InitialLoadingBuildingEndBO) writeHelper;

        // 初期ロード終了対象ビルID格納リスト取得
        List endBuildingList = billBO.getEndBuildingList();

        // 対象ビル数取得
        int billCount = endBuildingList.size();

        //CW22-0143SI 追加開始
        //v2_2-27 追加開始
        //電文ヘッダの送信元機能IDが「データ反映初期ロード要求機能ID」の場合
        //CW22-7028SI修正開始
        //if (billBO.getSenderFunctionId()
        //        == PublishingFunctionIdConstants.DATA_REFLECT_INIT_LOAD_REQUEST) {
        if (PublishingFunctionIdConstants.DATA_REFLECT_INIT_LOAD_REQUEST
                .equals(billBO.getSenderFunctionId())) {
        //CW22-7028SI修正終了
            for (int i = 0; i < billCount; i++) {

                // マップに格納されたビル情報取得
                BillInfo billInfo = getBillInfo((String) endBuildingList.get(i));
                if (billInfo == null) {

                    // ビル情報が存在しない場合
                    if (MHH.isDebug()) {
                       MHH.debug("初期ロードビル終了電文ビルＩＤ：" + (String) endBuildingList.get(i) + "は存在しません。");
                    }
                    continue;
                }

                // 警報情報リスト取得
                List alarmInfoList = billInfo.getAlarmInfoList();
                // 警報情報リスト件数分処理繰返し
                for (int j = 0; j < alarmInfoList.size(); j++) {
                    // 警報情報取得
                    AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);
                    // データ反映初期ロード更新処理
                    doUpdateAlarm(alarmInfo, billInfo);
                }
            }
        }
        //v2_2-27 追加終了
        //CW22-0143SI 追加終了

        for (int i = 0; i < billCount; i++) {

            // マップに格納されたビル情報取得
            BillInfo billInfo = getBillInfo((String) endBuildingList.get(i));
            if (billInfo == null) {
                // ビル情報が存在しない場合
                if (MHH.isDebug()) {
                   MHH.debug("初期ロードビル終了電文ビルＩＤ：" + (String) endBuildingList.get(i) + "は存在しません。");
                }
                continue;
            }
            //v3_1-23 追加開始
            //新規配信、再配信フラグを設定
            int compareFlag = judgeDeleteBill(billInfo);
            //v3_1-23 追加終了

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
                //v3_1-23 追加開始
                if (compareFlag == 2 && billInfo.getConfirmUpdFlg() != ConfirmAlmUpdFlgConstants.UPDATE_FLG) {
                    //再配信ビルの警報を比較する場合
                    doCompareAlarm(alarmInfo, billInfo);
                } else if (compareFlag == 1 && billInfo.getConfirmUpdFlg() != ConfirmAlmUpdFlgConstants.UPDATE_FLG) {
                    //新規配信ビル場合
                    doCompare2Alarm(alarmInfo, billInfo);
                }
                //v3_1-23 追加終了
            }
            //v3_1-23 追加開始
            if (compareFlag == 2) {
                //初期ロード前後ビル差分を比較処理
                doCompareBillComUpFlg(billInfo);
            }
            //v3_1-23 追加終了

            // CW22-0127 追加開始
            // ビル停電管理情報リスト取得
            List powerfailInfoList = billInfo.getPowerfailInfoList();
            // 削除候補リスト
            List deletePowerfailInfoList = new ArrayList();
            // ビル停電管理情報リスト件数分処理繰り返し
            for (int k = 0; k < powerfailInfoList.size(); k++) {
                PowerfailInfo powerfailInfo = (PowerfailInfo) powerfailInfoList.get(k);
                if (powerfailInfo.getAutoRestFlg() == AutoRestConstants.AUTOREST_BEFORE) {
                    powerfailInfo.setAutoRestFlg(AutoRestConstants.AUTOREST_EXIST);
                }
                // ビル停電管理情報削除判定
                if (PowerfailJudge.isRemovablePowerfailInfo(powerfailInfo,
                        getAlarmTermKindInfo().isPowerFailureFlg(), getTerminalCommonInfo().getKansiFlg())) {
                    deletePowerfailInfoList.add(powerfailInfo);
                }
            }
            // 削除候補リストのビル停電管理情報の削除処理
            for (int k = 0; k < deletePowerfailInfoList.size(); k++) {
                PowerfailInfo powerfailInfo = (PowerfailInfo) deletePowerfailInfoList.get(k);
                billInfo.removePowerfailInfoAt(powerfailInfo);
            }
            // CW22-0127 追加終了

            // CW22-0154SI 改修開始
            switch (billBO.getMessageKind()) {
               case MessageKindConstants.MONITORING_EXCEPT_TARGET_DELETE_BIL:
                  // 監視対象外ビルの場合、
                  // 監視対象ビルフラグに対象外を設定する。
                  billInfo.setBillMonitoringTargetFlg(BillMonitoringTargetFlgConstants.OFF);
                  if (MHH.isDebug()) {
                      MHH.debug("監視対象外ビル【ビルＩＤ：" + billInfo.getBillId() + "】");
                  }
                  break;
               case MessageKindConstants.MONITORING_TARGET_DELETE_BIL:
                  // 監視対象ビルの場合、
                  // 監視対象ビルフラグに対象を設定する。
                  billInfo.setBillMonitoringTargetFlg(BillMonitoringTargetFlgConstants.ON);
                  if (MHH.isDebug()) {
                      MHH.debug("監視対象ビル【ビルＩＤ：" + billInfo.getBillId() + "】");
                  }
                  break;
               default:
                  //何も処理を行なわない。
                  break;
            }
            // CW22-0154SI 改修終了

            // ビル削除中フラグに"削除中でない"を設定
            billInfo.setBillDeleteFlg(BillDeleteFlgConstants.DELETE_NONE);
            if (MHH.isDebug()) {
                MHH.debug("論理削除中解除【ビルＩＤ：" + billInfo.getBillId() + "】");
            }
        }
        //v3_1-23 追加開始
        //退避情報破棄
        newDelBilCopyInfo.setCopyInfoClear();
        //v3_1-23 追加終了

        //CW22-0143SI 削除開始
        //v2_2-27 追加開始
        //電文ヘッダの送信元機能IDが「データ反映初期ロード要求機能ID」の場合
        //CW22-7028SI修正開始
        //if (billBO.getSenderFunctionId()
        //        == PublishingFunctionIdConstants.DATA_REFLECT_INIT_LOAD_REQUEST) {
        //if (PublishingFunctionIdConstants.DATA_REFLECT_INIT_LOAD_REQUEST
        //        .equals(billBO.getSenderFunctionId())) {
        //CW22-7028SI修正終了
        //    for (int i = 0; i < billCount; i++) {
        //
        //        // マップに格納されたビル情報取得
        //        BillInfo billInfo = getBillInfo((String) endBuildingList.get(i));
        //        if (billInfo == null) {
        //
        //            // ビル情報が存在しない場合
        //            if (MHH.isDebug()) {
        //               MHH.debug("初期ロードビル終了電文ビルＩＤ：" + (String) endBuildingList.get(i) + "は存在しません。");
        //            }
        //            continue;
        //        }
        //
        //        // 警報情報リスト取得
        //        List alarmInfoList = billInfo.getAlarmInfoList();
        //        // 警報情報リスト件数分処理繰返し
        //        for (int j = 0; j < alarmInfoList.size(); j++) {
        //            // 警報情報取得
        //            AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);
        //            // データ反映初期ロード更新処理
        //            doUpdateAlarm(alarmInfo, billInfo);
        //        }
        //    }
        //}
        //v2_2-27 追加終了
        //CW22-0143SI 削除終了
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

    /**
     * <p>[概 要] データ反映初期ロード更新処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-27 追加</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     */
    private void doUpdateAlarm(AlarmInfo alarmInfo, BillInfo billInfo) {

        // 発生中警報フラグに"0:初期状態"が設定されている、
        // 且つ発生･復旧識別に"1:発生"の場合
        //CW22-0143SI 修正開始
        //if (alarmInfo.getUdgenAlarmFlg() == 0
                //&& alarmInfo.getGenRestDisting() == 1) {
            //未確認警報情報件数（復旧）加算処理
            //billInfo.getUnconfirmedArmInfo().incrementRest(alarmInfo.getKeihousbtCd());
        if (alarmInfo.getUdgenAlarmFlg() == UdgenAlarmFlgConstants.INIT_INFO
                && alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING) {

            if (MHH.isDebug()) {
                MHH.debug("データ反映初期ロード更新処理開始");
            }

            //地気端子種別減算処理
            billInfo.getUdgenAlarmInfo().setTikitansi(alarmInfo);
            //CW22-0143SI 修正終了
            //警報情報に設定
            //発生警報IDを取得する
            long genId = alarmInfo.getGenId();
            //警報キャッシュの復旧警報IDは発生警報IDをマイナスにして設定する。
            alarmInfo.setRestId((-1) * genId);
            //CW22-0143SI 修正開始
            //発生･復旧識別に"0:復旧"を設定する
            //alarmInfo.setGenRestDisting(0);
            //発生･復旧識別に"3:発生・復旧"を設定する
            alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
            //CW22-0143SI 修正終了
            // 警報復旧日時:システム時刻を設定する
            alarmInfo.setAlarmRestDt(new Date());
            // 警報日時識別(復旧):(0:初期情報)を設定する
            //CW22-0143SI 修正行
            //alarmInfo.setRestKeihoDtSbt(0);
            alarmInfo.setRestKeihoDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);
            // 警報確認フラグ(復旧):警報情報・警報確認フラグ(発生)をそのまま設定する
            alarmInfo.setRestKeihoKakuninFlg(alarmInfo.getGenKeihoKakuninFlg());
            //配信対象区分(復旧):警報情報・配信対象区分(発生)をそのまま設定する
            alarmInfo.setRestMikakuFlg(alarmInfo.getGenMikakuFlg());
            //確認済みフラグ(復旧):警報情報・確認済みフラグ(発生)をそのまま設定する
            alarmInfo.setRestConfirmedFlg(alarmInfo.getGenConfirmedFlg());
            // 確認画面表示フラグ(復旧):確認画面表示フラグ(発生)の値を設定する
            alarmInfo.setRestConfirmDispFlg(alarmInfo.getGenConfirmDispFlg());

            //CW22-0272SI 追加開始
            // 生成した自動復旧警報対象が、多発マスク対象の場合、表示しない。
            if (alarmInfo.getNewestManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK) {
                alarmInfo.setRestConfirmDispFlg(ConfirmDispFlgConstants.DISP_NONE);
            }
            //CW22-0272SI 追加終了

            // CW22-0203SI 追加開始
            // 生成した自動復旧警報が、未確認 && 画面表示の場合、復旧未確認件数を加算
            if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES
                    && alarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.UNCONFIRMED) {
                billInfo.getUnconfirmedArmInfo().incrementRest(alarmInfo.getKeihousbtCd());
            }
            // CW22-0203SI 追加終了

            //CW22-0143SI 追加開始
            if (MHH.isDebug()) {
                MHH.debug("発生警報ＩＤ（更新後）：[" + String.valueOf(alarmInfo.getGenId()) + "]です。");
                MHH.debug("警報確認済みフラグ（発生）：[" + String.valueOf(alarmInfo.getGenConfirmedFlg()) + "]です。");
                MHH.debug("警報確認済みフラグ（復旧）：[" + String.valueOf(alarmInfo.getRestConfirmedFlg()) + "]です。");
                MHH.debug("確認画面表示フラグ（発生：[" + String.valueOf(alarmInfo.getGenConfirmDispFlg()) + "]です。");
                MHH.debug("確認画面表示フラグ（復旧）：[" + String.valueOf(alarmInfo.getRestConfirmDispFlg()) + "]です。");
                MHH.debug("発生中画面表示フラグ：[" + String.valueOf(alarmInfo.getUdgenScrDispFlg()) + "]です。");
                MHH.debug("最新多発マスク対象フラグ  ：[" + String.valueOf(alarmInfo.getNewestManyMaskFlg()) + "]です。");
                MHH.debug("データ反映初期ロード更新処理終了");
            }
            //CW22-0143SI 追加終了

            // CW22-0296SI 追加開始
            // 停電警報は上の処理で未確認件数が加算されないので
            // 警報情報・確認済フラグ（復旧）が未確認の場合はインクリメントする
            // 初期ロードが配信されるケースでも全て確認済なので
            // 実際には反映しないが件数はここで加算する
            if ((alarmInfo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE)
                    && (alarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.UNCONFIRMED)) {
                billInfo.getUnconfirmedArmInfo().incPowerfailRestCnt();
            }
            // CW22-0296SI 追加終了

            // CW22-0127 追加開始
            // 自動復旧情報を警報キャッシュ・ビル停電管理情報に展開
            PowerfailInfo powerfailInfo = billInfo.findPowerfailInfoAt(alarmInfo.getSotiId());
            // CW22-0306SI 修正開始
            //if (powerfailInfo != null) {
            if (judgeAutoRest(powerfailInfo, alarmInfo)) {
            	if (MHH.isDebug()) {
                    MHH.debug("自動復旧処理実行");
                }
            //CW22-0306SI 修正終了
                powerfailInfo.setAutoRestInfo(alarmInfo);
            }
            // CW22-0127 追加終了
        }

        //CW22-0260 SI追加開始
        //復旧、または発生復旧の場合
        if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.RESTORATION
        		|| alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

        	MeasValInfo measValInfo;
        	ArrayList measList = new ArrayList();

            //復旧計測値情報を取得
        	measList = (ArrayList)alarmInfo.getRestMeasValInfoList();
        	
        	if (measList != null) {
                int measCount = measList.size();

                if (measCount > 0) {
                    for (int i = 0; i < measCount; i++) {
                        //計測値BO取得
                        measValInfo = (MeasValInfo)measList.get(i);
                    	//設定状態識別CDが「作成中」の場合
                    	if (measValInfo.getSetteiStatSbtCd() == SetteiJyotaisbtCdConstants.DATA_MAKING) {
                    		//設定状態識別CDに「表示不能」を設定
                    		measValInfo.setSetteiStatSbtCd(SetteiJyotaisbtCdConstants.DISP_BAD);
                    		if (MHH.isDebug()) {
                    			MHH.debug("設定状態識別CD：作成中→表示不能");
                                MHH.debug("設定状態識別CD【"+ measValInfo.getSetteiStatSbtCd() +"】");
                            }
                    	}
                    }
                }
        	}
        	//故障ID：0000335 追加開始
        	ArrayList measGenList = new ArrayList();
        	//発生計測値情報を取得
        	measGenList = (ArrayList)alarmInfo.getGenMeasValInfoList();
        	
        	if (measGenList != null) {
        	    int measGenCount = measGenList.size();
        	    
        	    if (measGenCount > 0) {
        	        for (int i = 0; i < measGenCount; i++) {
        	            //計測値BO取得
                        measValInfo = (MeasValInfo)measGenList.get(i);
                    	//設定状態識別CDが「作成中」の場合
                        if (measValInfo.getSetteiStatSbtCd() == SetteiJyotaisbtCdConstants.DATA_MAKING) {
                    	    //設定状態識別CDに「表示不能」を設定
                    	    measValInfo.setSetteiStatSbtCd(SetteiJyotaisbtCdConstants.DISP_BAD);
                    	    if (MHH.isDebug()) {
                    	        MHH.debug("発生計測値情報設定状態識別CD：作成中→表示不能");
                    	        MHH.debug("発生計測値情報設定状態識別CD【"+ measValInfo.getSetteiStatSbtCd() +"】");
                    	    }
                    	}
        	            
        	        }
        	    }
        	}        	
        	//故障ID：0000335 追加終了
        }
        //CW22-0260 SI追加終了

    }
    /**
     * <p>[概 要] 初期ロードビル終了電文警報比較処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     *
     */
    private void doCompareAlarm(AlarmInfo alarmInfo, BillInfo billInfo) {
        // 警報種別が停電以外場合
        if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE) {
            // 警報情報リスト取得
            AlarmInfo delAlarmInfo = (newDelBilCopyInfo.getBillDeleteCopyInfo()).findAlarmInfoAt(alarmInfo.getGenId());
            if (delAlarmInfo != null) {
                // 該当発生警報非表示→表示
                if (delAlarmInfo.getGenConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES) {
                    if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                        // ビル確認警報更新フラグ1に設定する
                        billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                    }
                }
                // 該当復旧警報非表示→表示
                if (delAlarmInfo.getRestConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES) {
                    if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                        // ビル確認警報更新フラグ1に設定する
                        billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                    }
                }
            } else {
                // CW31-0311SI 修正開始
                // 新規警報を発生ビル確認警報更新フラグ1に設定する
                //billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                if (MHH.isDebug()) {
                    MHH.debug("退避ビルの警報がない場合,警報確認表示フラグによって判定する");
                }
                if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES
                        || alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                    // 警報確認表示フラグが「１：表示」場合、ビル確認警報更新フラグ「１：更新有り」に設定する
                    billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                }
                // CW31-0311SI 修正終了
            }
        }
    }

    /**
     * <p>[概 要] 初期ロードビル終了電文警報比較判定処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     *
     */
    private void doCompare2Alarm(AlarmInfo alarmInfo, BillInfo billInfo) {
        // 警報種別が停電以外場合
        if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE) {
            //最新警報キャッシュの発生、復旧確認画面表示フラグ１場合
            if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES
                    || alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                //ビルの確認警報更新フラグ１：更新有を設定
                billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
            }
        }
    }

    /**
     * <p>[概 要] 初期ロード終了電文更新比較処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     */
    private void doCompareBillComUpFlg(BillInfo billInfo) {
        //ビル情報の確認更新フラグ：0場合
        if (billInfo.getConfirmUpdFlg() == ConfirmAlmUpdFlgConstants.INIT_FLG) {
            //削除前ビル情報を取得
            BillInfo delBillInfo = newDelBilCopyInfo.getBillDeleteCopyInfo();
            if (delBillInfo != null) {
                //新た警報に書き戻す
                billInfo.setConfirmUpdFlg(delBillInfo.getConfirmUpdFlg());
            }
        }
    }
    /**
     * <p>[概 要] 警報キャッシュから初期ロード終了ビルが新規配信ビルかを判定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @return 0:非削除対象 1:新規警報 2:削除対象と警報比較
     */
    private int judgeDeleteBill(BillInfo billInfo) {

        //削除対象ビルID取得
        String delBillId = newDelBilCopyInfo.getBillDeleteId();

        if (delBillId != null) {
            //削除対象ビル場合
            if (billInfo.getBillId().equals(delBillId)) {
                if (newDelBilCopyInfo.getBillDeleteCopyInfo() == null) {
                    //新規配信ビル場合
                    return 1;
                } else {
                    //再配信ビル場合
                    return 2;
                }
            }
        }
        // 引数が不正の場合
        return 0;
    }

    /**
     * <p>[概 要] 自動復旧処理を呼ぶかどうかの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0306 SI により追加。</p>
     * @param powerfailInfo 警報キャッシュのビル停電情報オブジェクト
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @return true:自動復旧対象 false:自動復旧対象外
     */
    private boolean judgeAutoRest(PowerfailInfo powerfailInfo, AlarmInfo alarmInfo) {

        // 停電情報がnullの場合は自動復旧処理は不要
        if (powerfailInfo == null) {
            return false;
        }

        // 端末共通情報を取得
        ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

        // 端末種別が「お客様監視端末」以外は無条件に自動復旧対象
        // ※ 監視端末では呼ばれないはずなので考慮しない
        if (clientCommonInfo.getUserKbnCd() != UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
            return true;
        }

        // ＢＬ装置の場合は自動復旧対象
        if (powerfailInfo.getGyksotiFlg() == GykFlgConstants.FLAG_OFF) {
            return true;
        }

        // 業拡装置の場合は、以下の条件を満たす場合のみ自動復旧対象
        // ① 復旧していない（最新復旧警報ＩＤがnull）
        // ② 最新発生警報ＩＤが警報情報・発生警報ＩＤと一致
        // ※ 業拡で確認無し端末の場合は初期ロードで配信されないため自動復旧させる必要がある
        if (powerfailInfo.getGyksotiFlg() == GykFlgConstants.FLAG_ON) {

            if ((powerfailInfo.getLatestRestId() == NullValueConstants.LONG_NULL)
                    && (powerfailInfo.getLatestGenId() == alarmInfo.getGenId())) {
                return true;
            }
        }

        // 上記以外は全て自動復旧対象外
        return false;
    }

}

/*
 * $Log: LoadingBuildingEndCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
