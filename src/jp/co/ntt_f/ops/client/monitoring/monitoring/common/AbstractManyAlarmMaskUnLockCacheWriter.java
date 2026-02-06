package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmAlmUpdFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.ManyAlarmMaskInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.OpenConfirmAlarmDetailAtAsyncTask;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UdgenAlarmInfo;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.SelectChatteringCancelKtermTroubleDAO;
// 故障管理ID:0000375追加行
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 多発警報マスク解除の抽象ライタークラスです。</p>
 * <p>[詳 細] 多発マスク一覧画面の多発警報マスク解除処理とタイマーによる解除処理のライターで継承されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/17 CWK2-0331 PT  対応。
 *            2006/09/04 CWK2-0117 MA  対応。
 *            2007/03/15 CWK2-0061 S後 対応。
 *            2007/07/06 故障管理ID:0000375 対応。
 *            2007/11/01 v3_1-23  変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/09/04 梶村 健太 CWK2-0117 MA  対応
 * @author 2007/03/15 梶村 健太 CWK2-0061 S後 バグ修正
 * @author 2007/7/6 山田 直樹 故障管理ID:0000375 対応
 * @author 2007/11/01 方 頴慧 v3_1-23 変更。
 */
public abstract class AbstractManyAlarmMaskUnLockCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractManyAlarmMaskUnLockCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 多発警報マスク解除時に警報確認詳細画面を起動する処理クラスです。
     */
    private OpenConfirmAlarmDetailAtAsyncTask openConfirmTask;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractManyAlarmMaskUnLockCacheWriter() {
    }

    // 故障管理ID:0000375追加行
    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(AbstractManyAlarmMaskUnLockCacheWriter.class);

    /**
     * <p>[概 要] 多発警報マスク解除処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param manyAlarmMaskInfo 多発警報マスク情報
     */
    protected void writeManyAlarmMaskUnLock(ManyAlarmMaskInfo manyAlarmMaskInfo) {
        // 多発警報マスク情報．ビルIDに紐付くビル情報取得
        BillInfo billInfo = this.getBillInfo(manyAlarmMaskInfo.getBillId());

        // 故障管理ID:0000375変更開始
        //if (billInfo == null) {
        //    // ビル情報が既になくなっている場合は、直ちに処理終了
        //    return;
        //}
        if (MHH.isDebug()) {
            MHH.debug("多発警報マスク解除開始");
        }
        if (billInfo == null) {
            if (MHH.isDebug()) {
                MHH.debug("ビル情報なし");
            }
            // 多発警報マスク情報リストから削除
            removeManyAlarmMaskInfoList(manyAlarmMaskInfo.getBillId(),
                                        manyAlarmMaskInfo.getGenSaveAlarmId());
            return;
        }

        if (MHH.isDebug()) {
            MHH.debug("ビル情報あり");
        }
        // 故障管理ID:0000375変更終了

        // 解除対象の警報情報取得
        AlarmInfo alarmInfo = billInfo.findAlarmInfoAt(manyAlarmMaskInfo.getGenSaveAlarmId());

        if (alarmInfo != null) {
            // 抑止解除種別CD設定フラグ取得
            // 多発警報マスク設定を行った時に復旧警報がなく、
            // かつ現在の警報キャッシュ上には復旧警報が存在した場合、抑止解除種別CDを設定する
            boolean setYokukaiFlg = manyAlarmMaskInfo.getRestId() == NullValueConstants.LONG_NULL
                                        && alarmInfo.getRestId() != NullValueConstants.LONG_NULL;
            // 警報キャッシュのマスク解除処理実行
            updateHoldAlarmCacheMnyAlrmMsk(billInfo, alarmInfo, setYokukaiFlg);
        }

        // 多発警報マスク解除の条件に該当する警報情報リスト取得
        List maskAlarmList
            = billInfo.findAlarmInfoList(
                    new ManyAlarmMaskTargetFinder(manyAlarmMaskInfo.getSotiId(),
                                                  manyAlarmMaskInfo.getKeihousbtCd(),
                                                  manyAlarmMaskInfo.getKeihouCd(),
                                                  manyAlarmMaskInfo.getKeihoSibtCd(),
                                                  manyAlarmMaskInfo.getKeihoSistCd()));

        // 最新警報ID格納変数、最初の警報(発生保持警報)の警報IDで初期化
        long latestAlarmId = manyAlarmMaskInfo.getGenSaveAlarmId();
        // 解除対象リスト件数取得でループし、最新警報情報の取得を行う
        int maskAlarmCount = maskAlarmList.size();
        for (int i = 0; i < maskAlarmCount; i++) {
            AlarmInfo latestInfo = (AlarmInfo) maskAlarmList.get(i);
            if (latestAlarmId < latestInfo.getGenId()) {
                // 最初の警報IDより新しい警報の場合
                latestAlarmId = latestInfo.getGenId();
            }
        }

        for (int i = 0; i < maskAlarmCount; i++) {
            AlarmInfo latestInfo = (AlarmInfo) maskAlarmList.get(i);
            if (manyAlarmMaskInfo.getGenSaveAlarmId() < latestInfo.getGenId()) {
                if  (latestInfo.getGenId() < latestAlarmId) {
                    // 最初の警報IDより新しく、最新の警報IDより古い場合

                    // 警報リストより削除

                    // CWK2-0061 S後 修正開始
                    // 多発警報マスク設定処理と配信ＳＶの多発チェック処理がほぼ同時に行われた場合
                    // 警報確認詳細画面に表示するケースがある為、画面表示フラグの判断を行う。
                    if (latestInfo.getGenConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES
                        && latestInfo.getRestConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES) {
                            // 論理削除・物理削除の判断が必要なため下記メソッドを使用する
                            billInfo.removeJudgeAlarmInfoAt(latestInfo);
                    }
                    //// 論理削除・物理削除の判断が必要なため下記メソッドを使用する
                    //billInfo.removeJudgeAlarmInfoAt(latestInfo);
                    // CWK2-0061 S後 終了開始
                } else if (latestInfo.getGenId() == latestAlarmId) {
                    // 最初の警報IDより新しく、最新の警報IDと一致する場合

                    // 発生・復旧成立している場合
                    if (latestInfo.getGenId() != NullValueConstants.LONG_NULL
                            && latestInfo.getRestId() != NullValueConstants.LONG_NULL) {
                        // 警報リストより削除

                        // CWK2-0061 S後 修正開始
                        // 多発警報マスク設定処理と配信ＳＶの多発チェック処理がほぼ同時に行われた場合
                        // 警報確認詳細画面に表示するケースがある為、画面表示フラグの判断を行う。
                        if (latestInfo.getGenConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES
                                && latestInfo.getRestConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES) {
                                // 論理削除・物理削除の判断が必要なため下記メソッドを使用する
                                billInfo.removeJudgeAlarmInfoAt(latestInfo);
                        }
                        //billInfo.removeJudgeAlarmInfoAt(latestInfo);
                        // CWK2-0061 S後 終了開始
                        continue;
                    }

                    // 警報キャッシュのマスク解除処理更新処理実行
                    updateNewestAlarmCacheMnyAlrmMsk(billInfo, latestInfo);
                }
            }
        }

        // 多発警報マスク情報リストから削除
        removeManyAlarmMaskInfoList(manyAlarmMaskInfo.getBillId(),
                                    manyAlarmMaskInfo.getGenSaveAlarmId());

    }

    /**
     * <p>[概 要] 発生保持警報情報の多発警報マスク解除更新処理です。</p>
     * <p>[詳 細] 抑止解除種別CD設定フラグがtrueの場合、抑止解除種別CDに｢多発抑止｣を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo ビル情報オブジェクト
     * @param alarmInfo 警報情報オブジェクト
     * @param setYokukaiFlg 抑止解除種別CD設定フラグ
     */
    private void updateHoldAlarmCacheMnyAlrmMsk(BillInfo billInfo, AlarmInfo alarmInfo, boolean setYokukaiFlg) {
        // 抑止解除種別CD設定
        if (setYokukaiFlg) {
            // 抑止解除種別CD(復旧)設定
            alarmInfo.setRestYokukaiSbtCd(YokukaiSbtCdConstants.MANY_DETER);
        }
        // 共通多発警報マスク解除処理
        updateAlarmCacheMnyAlrmMsk(billInfo, alarmInfo);
    }

    /**
     * <p>[概 要] 最新警報情報の多発警報マスク解除更新処理です。</p>
     * <p>[詳 細] 最新警報では抑止解除種別(発生)、(復旧)両方に多発抑止を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo ビル情報オブジェクト
     * @param alarmInfo 警報情報オブジェクト
     */
    private void updateNewestAlarmCacheMnyAlrmMsk(BillInfo billInfo, AlarmInfo alarmInfo) {
        // 抑止解除種別CD(発生)設定
        alarmInfo.setGenYokukaiSbtCd(YokukaiSbtCdConstants.MANY_DETER);
        if (alarmInfo.getRestId() != NullValueConstants.LONG_NULL) {
            // 復旧警報IDが存在している場合
            // 抑止解除種別CD(復旧)設定
            alarmInfo.setRestYokukaiSbtCd(YokukaiSbtCdConstants.MANY_DETER);
        }
        // 共通多発警報マスク解除処理
        updateAlarmCacheMnyAlrmMsk(billInfo, alarmInfo);
    }

    /**
     * <p>[概 要] 多発警報マスク解除更新の共通処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo ビル情報オブジェクト
     * @param alarmInfo 警報情報オブジェクト
     */
    private void updateAlarmCacheMnyAlrmMsk(BillInfo billInfo, AlarmInfo alarmInfo) {

        // 多発警報マスク設定解除
        alarmInfo.setNewestManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);

        //------------------------------------
        // 確認画面表示フラグ(発生)の処理
        //------------------------------------
        if ((alarmInfo.isGenerating() || alarmInfo.isGenAndRest())
                && ConfirmAlarmDispJuge.isDispAlarm(alarmInfo, HeHuFlgConstants.GENERATING)) {
            // 警報が発生、または発生復旧で、かつ警報確認に表示する警報になった場合
            if (alarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.UNCONFIRMED) {
                // 確認済みフラグ(発生)が"未確認"の場合
                if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_NONE) {
                    // 警報確認に"表示しない"警報だった場合、
                    // 警報確認表示フラグ(発生)に"表示する"設定
                    alarmInfo.setGenConfirmDispFlg(ConfirmDispFlgConstants.DISP_YES);
                    // 未確認警報情報の発生項目加算処理
                    billInfo.getUnconfirmedArmInfo().incrementGen(alarmInfo.getKeihousbtCd());

                    // CWK2-0117 MA 追加開始
                    // 抑止解除種別CD(発生)設定
                    alarmInfo.setGenYokukaiSbtCd(YokukaiSbtCdConstants.MANY_DETER);
                    // CWK2-0117 MA 追加開始
                    //v3_1-23 追加開始
                    //該当ビルに確認警報更新フラグを「1:更新有」設定
                    billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                    //対応分類有場合
                    if (alarmInfo.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
                        //ビル情報オブジェクトに対応分類付与警報数を設定
                        billInfo.setTaiouKindCnt(billInfo.getTaiouKindCnt() + 1);
                    }
                    //v3_1-23 追加終了
                    // 警報確認詳細画面起動処理作成
                    if (this.openConfirmTask == null) {
                        // 警報確認画面起動処理が作成されていない場合、作成
                        this.openConfirmTask = new OpenConfirmAlarmDetailAtAsyncTask(billInfo);
                    }
                }
            }
        }

        //------------------------------------
        // 確認画面表示フラグ(復旧)の処理
        //------------------------------------
        // 多発警報マスクが解除された時に、画面へ表示する警報は現在発生中となっている警報のみのため、
        // 確認画面表示フラグ(復旧)の操作は行なわない

        //------------------------------------
        // 発生中画面表示フラグの処理
        //------------------------------------
        if (GeneratingAlarmDispJuge.isDispAlarm(alarmInfo)) {
            // 発生系画面に表示する警報になった場合
            if (alarmInfo.getRestId() != NullValueConstants.LONG_NULL) {
                // 復旧警報IDが存在している場合、発生復旧成立
                // 発生復旧識別に"発生復旧"設定
                alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
                if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
                    // 発生系画面に表示していた警報の場合
                    // 発生中画面表示フラグを"表示しない"に設定
                    alarmInfo.setUdgenScrDispFlg(UdgenScrDispFlgConstants.DISP_NONE);
                    // 発生中警報情報減算処理
                    billInfo.getUdgenAlarmInfo().decrementThis(alarmInfo.getMbFlg(),
                                                               alarmInfo.getKeihousbtCd());
                }
            } else {
                // 復旧警報が存在していない場合
                if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                        || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM) {
                    // 発生系画面に表示していなかった警報の場合
                    // (表示していて、かつ復旧警報がない場合はそのまま表示する警報なので何もしない)
                    // 発生中画面表示フラグを"表示する"に設定
                    alarmInfo.setUdgenScrDispFlg(UdgenScrDispFlgConstants.DISP_YES);
                    // 発生中警報情報件数加算処理
                    incUdgenArmInf(billInfo.getUdgenAlarmInfo(), alarmInfo);
                }
            }
        }

        // 警報確認画面自動起動処理
        if (this.openConfirmTask != null) {
            // 電文種別が非同期状態変化、且つ
            // 警報確認画面自動起動処理が作成されている場合
            // 監視画面管理に警報確認詳細画面自動起動処理依頼
            MonitoringScreenManager.getInstance().requestTask(this.openConfirmTask);
        }
    }

    /**
     * <p>[概 要] 発生中警報情報の各項目を加算します。</p>
     * <p>[詳 細] 警報情報の発生中画面表示フラグを"表示する"に設定した時に呼び出されます。
     *            この処理で警報種別を判断し、該当項目の件数を加算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param udgenAlarmInfo 警報キャッシュの発生中警報情報オブジェクト
     * @param alarmInfo 警報情報オブジェクト
     */
    private void incUdgenArmInf(UdgenAlarmInfo udgenAlarmInfo, AlarmInfo alarmInfo) {
        // 発生中警報情報加算処理呼び出し
        udgenAlarmInfo.incrementThis(alarmInfo.getMbFlg(), alarmInfo.getKeihousbtCd());

        // 停電(M系)警報発生日時設定処理
        if (alarmInfo.getMbFlg() == MbFlgConstants.M
                && KeihoSibtJudge.isPowerFailure(alarmInfo.getKeihousbtCd())) {
            // M系･簡易RE識別フラグがM系、かつ警報種別が停電の場合

            if (udgenAlarmInfo.getPowerFailMnGenDt() == null
                    || udgenAlarmInfo.getPowerFailMnGenDt().after(alarmInfo.getAlarmGenDt())) {
                // 警報発生日時が既存の日付より前の場合、設定
                // 停電（Ｍ系）発生日時
                udgenAlarmInfo.setPowerFailMnGenDt(alarmInfo.getAlarmGenDt());
                // 停電（Ｍ系）発生日時の警報日時識別設定
                udgenAlarmInfo.setGenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
            }
        }

        // 警報発生日時設定処理
        if (udgenAlarmInfo.getAlarmGenDt() == null
                || udgenAlarmInfo.getAlarmGenDt().after(alarmInfo.getAlarmGenDt())) {
            // 警報発生日時が既存の日付より前の場合
            // 警報発生日時
            udgenAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());
        }
    }
}

/*
 * $Log: AbstractManyAlarmMaskUnLockCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
