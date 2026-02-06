package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

// CWK2-0088 FC 追加行
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
// CW22-0184SI 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0088 FC 追加行
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認処理のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/01 CWK2-0088 FC 対応。
 *            2006/09/08 CWK2-0129 MA 対応。
 *            2007/03/20 CW22-0184SI バグ修正。
 *            2007/11/04 v3_1-23 変更。
 *            2008/08/11 故障管理ID:0000533 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/06/01 原口 雅則 CWK2-0088 FC 対応
 * @author 2006/09/08 原口 雅則 CWK2-0129 MA 対応
 * @author 2007/03/20 李 可 CW22-0184SI バグ修正
 * @author 2007/11/04 方 頴慧 v3_1-23 変更
 * @author 2008/08/11 山田 直樹 故障管理ID:0000533 対応
 */
final class ConfirmAlarmCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ConfirmAlarmCacheWriter.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected ConfirmAlarmCacheWriter() {
    }

    /**
     * <p>[概 要] 警報確認処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <P>[履 歴] CW22-0184SI バグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {

        // CWK2-0088 FC 追加開始
        boolean smjConfirmedFlg = false;
        // CWK2-0088 FC 追加終了

        ConfirmAlarmBO confirmAlarmBO = (ConfirmAlarmBO) writeHelper;
        List confirmList = confirmAlarmBO.getDetailList();
        BillInfo billInfo = getBillInfo(confirmAlarmBO.getBuildID());
        if (billInfo == null) {
            // ビル情報が存在していなかった場合
            if (MHH.isDebug()) {
                MHH.debug("ビル情報無し【ビルＩＤ：" + confirmAlarmBO.getBuildID() + "】");
            }
            // 直ちに処理終了し、以降の処理は行わない
            return;
        }

        // CWK2-0129 MA 追加開始
        boolean isNullChecker = false;
        // CWK2-0129 MA 追加終了

        AlarmInfo alarmInfo = null;
        int confirmCount = confirmList.size();
        for (int i = 0; i < confirmCount; i++) {
            // 警報確認情報オブジェクト取得
            ConfirmAlarmDetailBO alarmDetailBO = (ConfirmAlarmDetailBO) confirmList.get(i);
            // 確認された警報IDの警報情報取得
            alarmInfo = billInfo.findAlarmInfoAt(alarmDetailBO.getGenId());
            // CWK2-0129 MA 追加開始
            if (alarmInfo == null) {
                // 警報情報が存在しなかった場合
                if (MHH.isDebug()) {
                    MHH.debug("警報情報無し【発生警報ID：" + alarmDetailBO.getGenId() + "】");
                }
                isNullChecker = true;
                continue;
            }
            // CWK2-0129 MA 追加終了
            // CWK2-0088 FC 追加開始
            if (alarmInfo.getKeihousbtCd() == KeihouSbtCdConstants.SMJ) {
                smjConfirmedFlg = true;
            }
            // 故障管理ID:0000533追加行
            // 確認実施時の確認画面表示フラグ（復旧）の値の退避
            int beforeRestConfirmFlg = alarmInfo.getRestConfirmDispFlg();

            // CWK2-0088 FC 追加終了
            // 確認処理対象の警報情報を警報キャッシュから取得
            if (alarmDetailBO.getGenRestFlg() == HeHuFlgConstants.GENERATING) {
                // 確認された警報が発生の場合

                // 確認済みフラグ(発生)に"確認済み"設定
                alarmInfo.setGenConfirmedFlg(ConfirmedFlgConstants.CONFIRMED);
                // 確認画面表示フラグ(発生)に"表示しない"設定
                alarmInfo.setGenConfirmDispFlg(ConfirmDispFlgConstants.DISP_NONE);
                // 未確認警報情報を減算
                billInfo.getUnconfirmedArmInfo().decrementGen(alarmInfo.getKeihousbtCd());
                // CW22-0184SI 追加開始
                if (alarmInfo.getRestId() < 0 && alarmInfo.getRestId() != NullValueConstants.LONG_NULL) {
                    // 確認された警報が自動復旧の場合

                    // 確認済みフラグ(復旧)に"確認済み"設定
                    alarmInfo.setRestConfirmedFlg(ConfirmedFlgConstants.CONFIRMED);
                    // 確認画面表示フラグ(復旧)に"表示しない"設定
                    alarmInfo.setRestConfirmDispFlg(ConfirmDispFlgConstants.DISP_NONE);
                    // 未確認警報情報を減算
                    billInfo.getUnconfirmedArmInfo().decrementRest(alarmInfo.getKeihousbtCd());
                    //v3_1-23 追加開始
                    //対応分類付与警報数減算処理
                    setBillTaiouKindCnt(billInfo, alarmInfo);
                    //v3_1-23 追加終了
                }
                // CW22-0184SI 追加終了
            } else if (alarmDetailBO.getGenRestFlg() == HeHuFlgConstants.RESTORATION) {
                // 確認された警報が復旧の場合

                // 確認済みフラグ(復旧)に"確認済み"設定
                alarmInfo.setRestConfirmedFlg(ConfirmedFlgConstants.CONFIRMED);
                // 確認画面表示フラグ(復旧)に"表示しない"設定
                alarmInfo.setRestConfirmDispFlg(ConfirmDispFlgConstants.DISP_NONE);
                // 未確認警報情報を減算
                billInfo.getUnconfirmedArmInfo().decrementRest(alarmInfo.getKeihousbtCd());
                //v3_1-23 追加開始
                //対応分類付与警報数減算処理
                setBillTaiouKindCnt(billInfo, alarmInfo);
                //v3_1-23 追加終了
            }

            // 警報削除処理
            if (alarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED
                    && alarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED) {
                // 発生、復旧共に確認済みの場合
                if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                        || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM) {
                    // 発生中画面表示フラグが"表示しない"の場合(発生復旧した警報、または発生保持警報ではない)

                    // 警報情報から削除する
                    // 論理削除・物理削除の判断が必要なため下記メソッドを使用する
                    billInfo.removeJudgeAlarmInfoAt(alarmInfo);
                }
            }
            //v3_1-23 追加開始
            //対応分類付与警報数減算処理
            if (alarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED
                    && alarmInfo.getRestId() == NullValueConstants.LONG_NULL) {
                //発生警報確認済みの場合
                setBillTaiouKindCnt(billInfo, alarmInfo);
            }
            //v3_1-23 追加終了

            // 故障管理ID:0000533追加開始
            //対応分類付与警報数減算処理
            if (alarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED
                    && alarmInfo.getRestId() != NullValueConstants.LONG_NULL
                    && beforeRestConfirmFlg == ConfirmDispFlgConstants.DISP_NONE) {
                //マスク状態での復旧の場合
                setBillTaiouKindCnt(billInfo, alarmInfo);
                if (MHH.isDebug()) {
                    MHH.debug("マスク中の復旧警報確認実施による対応分類付与警報数減算");
                }
            }
            // 故障管理ID:0000533追加終了
        }
        // CWK2-0088 FC 追加開始
        boolean isSmjExists = billInfo.getUnconfirmedArmInfo().isSmj();
        Date oldestDate = null;

        // 確認した警報がＳＭＪで、他にＳＭＪ警報がない場合
        if (smjConfirmedFlg && !isSmjExists) {

            // 最古の日付を取得して日時を更新する
            List alarmList = billInfo.getAlarmInfoList();
            int alarmCount = alarmList.size();
            for (int i = 0; i < alarmCount; i++) {

                // 警報情報オブジェクト取得
                alarmInfo = (AlarmInfo) alarmList.get(i);

                // 確認済の場合、読み捨てる
                if (alarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED
                    && alarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED) {
                    continue;
                }

                // 確認画面表示フラグ（発生）が"表示する"場合
                if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {

                    // 最初に見つかった未確認警報、または保持している警報より古い警報の場合
                    if (oldestDate == null || oldestDate.after(alarmInfo.getAlarmGenDt())) {
                        oldestDate = alarmInfo.getAlarmGenDt();
                    }
                    continue;
                }

                // 確認画面表示フラグ（復旧）が"表示する"の場合
                if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {

                    // 最初に見つかった未確認警報、または保持している警報より古い警報の場合
                    if (oldestDate == null || oldestDate.after(alarmInfo.getAlarmRestDt())) {
                        oldestDate = alarmInfo.getAlarmRestDt();
                    }
                    continue;
                }
            }
            // 警報発生日時を設定する
            billInfo.getUnconfirmedArmInfo().setAlarmGenDt(oldestDate);
        }
        // CWK2-0088 FC 追加終了

        // CWK2-0129 MA 追加開始
        if (isNullChecker) {
            throw new AlarmNotExistsException();
        }
        // CWK2-0129 MA 追加終了
    }
    /**
     * <p>[概 要] 確認した警報に対してビルの対応分類付与警報数設定処理を行います。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 対応分類に値が設定されている場合「対応分類付与警報数」を減算する</p>
     * <p>[履 歴] v3_1-23 追加。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     */
    private void setBillTaiouKindCnt(BillInfo billInfo, AlarmInfo alarmInfo) {
        // 対応分類付与警報合計数
        int taiouCount = 0;
        //対応分類に値が設定されている
        if (alarmInfo.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
            //対応分類付与警報数減算
            taiouCount--;
        }
        //ビル情報オブジェクトに対応分類付与警報数を設定
        billInfo.setTaiouKindCnt(billInfo.getTaiouKindCnt() + taiouCount);

    }
}

/*
 * $Log: ConfirmAlarmCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
