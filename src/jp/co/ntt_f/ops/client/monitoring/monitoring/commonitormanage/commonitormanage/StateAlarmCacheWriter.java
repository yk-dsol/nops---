package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.ConfirmAlarmDispJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.GeneratingAlarmDispJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.KeihoSibtJudge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmAlmUpdFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
// CWK2-0118 MA 追加行
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 状態変化電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/04 CWK2-0056 SI4 対応。
 *            2006/04/11 CWK2-0047 SI4 対応。
 *            2006/08/15 CWK2-0086 MA  対応。
 *            2006/08/24 CWK2-0144 PT2 対応。
 *            2006/09/04 CWK2-0118 MA  対応。
 *            2006/12/20 v2_2-22 変更。
 *            2007/02/06 CW22-7002SI バグ修正。
 *            2007/02/16 CW22-7020SI バグ修正。
 *            2007/03/13 CW22-0135SI バグ修正。
 *            2007/11/02 v3_1-23 変更。</P>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/04/04 橋本 浩一 CWK2-0056 SI4 対応
 * @author 2006/04/11 梶村 健太 CWK2-0047 SI4 対応
 * @author 2006/08/15 梶村 健太 CWK2-0086 MA  対応
 * @author 2006/08/24 原口 雅則 CWK2-0144 PT2 対応
 * @author 2006/09/04 原口 雅則 CWK2-0118 MA  対応
 * @author 2006/12/20 鄭林琳 v2_2-22 変更
 * @author 2007/02/06 鄭林琳 CW22-7002SI バグ修正
 * @author 2007/02/16 李可 CW22-7020SI バグ修正
 * @author 2007/03/13 方頴慧 CW22-0135SI バグ修正
 * @author 2007/11/02 方頴慧 v3_1-23 変更
 */
final class StateAlarmCacheWriter extends AbstractBillCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StateAlarmCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(StateAlarmCacheWriter.class);

    /**
     * 状態変化警報受信時に警報確認詳細画面を起動する処理クラスです。
     */
    private OpenConfirmAlarmDetailAtAsyncTask openConfirmTask;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected StateAlarmCacheWriter() {
    }

    /**
     * <p>[概 要] 状態変化情報を書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {

        // 警報ヘッダ電文にキャスト
        AlarmBO alarmBO = (AlarmBO) writeHelper;
        // マップに格納されたビル情報取得
        BillInfo billInfo = getBillInfo(alarmBO.getBillId());
        if (billInfo == null) {
            // ビル情報が存在しない場合
            billInfo = new BillInfo();
        }
        // ビル情報書き込み処理呼び出し
        writeBillInfo(billInfo, alarmBO);

        // 状態変化リスト取得
        List statChgList = alarmBO.getDetailList();
        // 警報個別オブジェクトRE試験中合計数
        int reCount = 0;

        // 状態変化リストの件数取得し、ループ
        int statChgListCount = statChgList.size();
        for (int i = 0; i < statChgListCount; i++) {
            // 状態変化個別オブジェクト取得
            StatChgBO statChgBO = (StatChgBO) statChgList.get(i);

            // RE試験中カウント処理
            if (KeihoSibtJudge.isReTesting(statChgBO.getKeihousbtCd())) {
                // RE試験中の場合

                if (statChgBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    // 発生の場合
                    // RE試験中加算
                    reCount++;
                } else if (statChgBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                    // 復旧の場合
                    // RE試験中減算
                    reCount--;
                }
            } else {
                // RE試験中以外の場合

                // 警報キャッシュから発生警報IDに該当する警報情報取得
                AlarmInfo alarmInfo = billInfo.findAlarmInfoAt(statChgBO.getGenId());

                if (alarmInfo == null) {
                    // 状態変化電文に対する既存警報が存在しなかった場合
                    if (MHH.isDebug()) {
                        MHH.debug("状態変化電文受信 既存警報無し :" + statChgBO.toString());
                    }
                    continue;
                }

                //v2_2-22 変更開始
                //---------------------------------
                // 状態変化情報書き込み処理
                //---------------------------------
                //if (!doWriteProcess(billInfo, alarmInfo, statChgBO)) {
                //    // 警報を書き込まなかった場合
                //    continue;
                //}

                //①診断情報の受信時に診断情報採取状態フラグが"1" OR "2"、
                //②診断情報の受信時に診断情報採取状態フラグが"3"(他装置診断有)の時、
                //　端末メモリ上の診断情報採取状態フラグが"1"(採取中)、
                //上記①又は②の条件場合、自動配信対象フラグが更新するを行う。
                //以外の場合は更新しない。
                int shindanStateFlg = statChgBO.getShindanStateFlg();

                //CW22-7002SI修正開始
                //if (shindanStateFlg == ShindanStateFlgConstants.DURING || shindanStateFlg == ShindanStateFlgConstants.FINISHED ||
                //    (shindanStateFlg == ShindanStateFlgConstants.OTHER
                //    && alarmInfo.getShindanStateFlg() == ShindanStateFlgConstants.DURING)) {
                //    //---------------------------------
                //    // 状態変化情報書き込み処理
                //    //---------------------------------
                //    if (!doWriteProcess(billInfo, alarmInfo, statChgBO)) {
                //        // 警報を書き込まなかった場合
                //        continue;
                //    }
                //}

                if (shindanStateFlg != ShindanStateFlgConstants.OTHER) {

                    //---------------------------------
                    // 状態変化情報書き込み処理
                    //---------------------------------
                    //v3_1-23 修正行
                    //if (!doWriteProcess(billInfo, alarmInfo, statChgBO)) {
                    if (!doWriteProcess(billInfo, alarmInfo, statChgBO, alarmBO)) {
                        // 警報を書き込まなかった場合
                        continue;
                    }
                } else {

                    if (alarmInfo.getShindanStateFlg() == ShindanStateFlgConstants.DURING) {

                        //---------------------------------
                        // 状態変化情報書き込み処理
                        //---------------------------------
                        //v3_1-23 修正行
                        //if (!doWriteProcess(billInfo, alarmInfo, statChgBO)) {
                        if (!doWriteProcess(billInfo, alarmInfo, statChgBO, alarmBO)) {
                            // 警報を書き込まなかった場合
                            continue;
                        }
                    }
                }
                //CW22-7002SI修正終了

                //v2_2-22 変更終了
            }
        }

        // 入局状態設定、既存の件数と合計する
        billInfo.setEnterStat(billInfo.getEnterStat() + reCount);

        // 警報キャッシュにビル情報を格納
        AlarmCache.getInstance().putBillInfo(billInfo.getBillId(), billInfo);

        // 警報確認画面自動起動処理
        if (alarmBO.getMessageKind() == MessageKindConstants.STATUS_CHG && this.openConfirmTask != null) {
            // 電文種別が非同期状態変化、且つ
            // 警報確認画面自動起動処理が作成されている場合
            // 監視画面管理に警報確認詳細画面自動起動処理依頼
            MonitoringScreenManager.getInstance().requestTask(this.openConfirmTask);
        }
    }

    /**
     * <p>[概 要] 状態変化電文の警報情報への書き込みを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param statChgBO 状態変化個別オブジェクト
     * @param alarmBO  警報個別オブジェクト
     * @return 警報を書き込んだ場合true、書き込まなかった場合false
     */
    //v3_1-23 変更開始
    //protected boolean doWriteProcess(BillInfo billInfo,
    //                                 AlarmInfo alarmInfo,
    //                                 StatChgBO statChgBO) {
    protected boolean doWriteProcess(BillInfo billInfo,
            AlarmInfo alarmInfo,
            StatChgBO statChgBO, AlarmBO alarmBO) {

        // 状態変化情報書き込み処理呼び出し
        writeStatChgInfo(alarmInfo, statChgBO);

        // 発生･復旧フラグ判定
        if (statChgBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
            //----------------
            // 発生の場合
            //----------------

            // CWK2-0086 MA 追加開始
            // 既存警報に警報発生日時が設定されていない場合
            if (alarmInfo.getAlarmGenDt() == null) {
                return false;
            }
            // CWK2-0086 MA 追加終了

            // 確認画面表示フラグ(発生)設定処理(警報確認に表示する警報判定)
            if (ConfirmAlarmDispJuge.isDispAlarm(alarmInfo, statChgBO.getHeHuFlg())) {
                // 表示する警報の場合
                // (表示しない警報の場合は、既存の表示状態のままとするので何もしない)

                // 既存警報の確認画面表示フラグ(発生)判定
                if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_NONE) {
                    // 既存警報が表示しないの場合

                    // 表示するを設定
                    alarmInfo.setGenConfirmDispFlg(ConfirmDispFlgConstants.DISP_YES);
                    // 未確認警報情報件数加算処理(発生)呼び出し
                    billInfo.getUnconfirmedArmInfo().incrementGen(statChgBO.getKeihousbtCd());

                    // CW22-0135SI 追加開始
                    // 未確認警報発生日時設定処理
                    // 発生日時がnullの場合は無条件に設定
                    if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE && billInfo.getUnconfirmedArmInfo().getAlarmGenDt() == null) {
                        billInfo.getUnconfirmedArmInfo().setAlarmGenDt(alarmInfo.getAlarmGenDt());
                    }
                    // 今回の警報が停電以外の場合
                    if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE
                      && billInfo.getUnconfirmedArmInfo().getAlarmGenDt().after(alarmInfo.getAlarmGenDt())) {
                        // 警報発生日時が既存の日付より前の場合、更新
                        billInfo.getUnconfirmedArmInfo().setAlarmGenDt(alarmInfo.getAlarmGenDt());
                    }
                    // CW22-0135SI 追加終了
                    //v3_1-23 追加開始
                    //非同期状態変化電文受信場合
                    if (alarmBO.getMessageKind() == MessageKindConstants.STATUS_CHG) {
                        //該当ビルに確認警報更新フラグを「1:更新有」設定
                        billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                    }
                    //対応分類付与警報数計算
                    setIncTaiouKindCnt(billInfo, alarmInfo);
                    //v3_1-23 追加終了
                    // 警報確認詳細画面起動処理作成
                    if (this.openConfirmTask == null) {
                        // 警報確認画面起動処理が作成されていない場合、作成
                        this.openConfirmTask = new OpenConfirmAlarmDetailAtAsyncTask(billInfo);
                    }
                }
            }

            // CWK2-0118 MA 追加開始
            if (alarmInfo.getNewestManyMaskFlg() != ManyMaskFlgConstants.MANY_MASK
                    || alarmInfo.getUdgenScrDispFlg() != UdgenScrDispFlgConstants.DISP_YES) {
            // CWK2-0118 MA 追加終了

                // 発生中画面表示フラグ設定処理(発生画面に表示する警報判定)
                if (GeneratingAlarmDispJuge.isDispAlarm(alarmInfo)) {
                    // 表示する警報の場合

                    // 既存警報の発生中画面表示フラグ判定
                    if ((alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                            || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM)
                            && alarmInfo.getGenRestDisting() != GenRestDistingConstants.GEN_AND_REST) {
                        // 既存警報が表示しない警報、かつ発生復旧ではない場合

                        // 表示するを設定
                        alarmInfo.setUdgenScrDispFlg(UdgenScrDispFlgConstants.DISP_YES);
                        // 発生中警報情報件数加算処理(発生)呼び出し
                        billInfo.getUdgenAlarmInfo().incrementThis(MbFlgConstants.M,
                                                                   statChgBO.getKeihousbtCd());
                        // CWK2-0056 SI4 追加開始
                        // 警報発生日時設定処理
                        if (billInfo.getUdgenAlarmInfo().getAlarmGenDt() == null
                            || billInfo.getUdgenAlarmInfo().getAlarmGenDt().after(alarmInfo.getAlarmGenDt())) {
                            // 発生中警報情報の警報発生日時がnull、ないしは
                            // 警報情報の警報発生日時と比較し、発生中警報情報の警報発生日時があとの場合
                            // 警報情報の警報発生日時で設定
                            billInfo.getUdgenAlarmInfo().setAlarmGenDt(alarmInfo.getAlarmGenDt());
                        }
                        // CWK2-0056 SI4 追加終了

                        // 発生復旧識別に"発生"設定
                        alarmInfo.setGenRestDisting(GenRestDistingConstants.GENERATING);

                    }
                } else {
                    // 表示しない警報の場合

                    // 既存警報の発生中画面表示フラグ判定
                    // 通信異常マスク中フラグが通常の場合
                    if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES
                            && alarmInfo.getNewestTushincFlg() == TushinCFlgConstants.NORMAL) {
                        // 既存警報が表示するの場合

                        // 表示しないを設定
                        alarmInfo.setUdgenScrDispFlg(UdgenScrDispFlgConstants.DISP_NONE);
                        // 発生中警報情報件数減算処理(発生)呼び出し
                        billInfo.getUdgenAlarmInfo().decrementThis(MbFlgConstants.M,
                                                                   statChgBO.getKeihousbtCd());
                    }
                }
            // CWK2-0118 MA 追加開始
            }
            // CWK2-0118 MA 追加終了

        } else if (statChgBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            //-----------------
            // 復旧の場合
            //-----------------

            // 警報削除処理判定
            // CWK2-0047 SI4 修正開始
            //if ((alarmInfo.getRestKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF
            //        || alarmInfo.getRestMikakuFlg() == MikakuFlgConstants.CONFIRMED)
            //        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

            if ((alarmInfo.getGenKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF
                    || alarmInfo.getGenMikakuFlg() == MikakuFlgConstants.CONFIRMED)
                && (alarmInfo.getRestKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF
                    || alarmInfo.getRestMikakuFlg() == MikakuFlgConstants.CONFIRMED)
                && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
            // CWK2-0047 SI4 修正終了

                // 発生中警報情報件数減算処理呼び出し
                billInfo.getUdgenAlarmInfo().decrementThis(MbFlgConstants.M, statChgBO.getKeihousbtCd());

                // 発生・復旧警報が確認済みの場合
                // 復旧警報が確認無しで送られてくる場合、受信した発生警報も必ず非表示のはずである
                // そうなると確認されることのない警報となって残る事になるので
                // 直ちに警報情報から対象警報を物理削除する
                billInfo.removeAlarmInfoAt(alarmInfo);
                // その後の処理は行わない
                return true;
            }

            // 確認画面表示フラグ(復旧)設定処理(警報確認に表示する警報判定)
            if (ConfirmAlarmDispJuge.isDispAlarm(alarmInfo, statChgBO.getHeHuFlg())) {
                // 表示する警報の場合
                // (表示しない警報の場合は、既存の表示状態のままとするので何もしない)

                // 既存警報の確認画面表示フラグ(復旧)判定
                if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_NONE) {
                    // 既存警報が表示しないの場合

                    // 表示するを設定
                    alarmInfo.setRestConfirmDispFlg(ConfirmDispFlgConstants.DISP_YES);
                    // 未確認警報情報件数加算処理(復旧)呼び出し
                    billInfo.getUnconfirmedArmInfo().incrementRest(statChgBO.getKeihousbtCd());

                    // CW22-0135SI 追加開始
                    // 未確認警報発生日時設定処理
                    // 発生日時がnullの場合は無条件に設定
                    if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE && billInfo.getUnconfirmedArmInfo().getAlarmGenDt() == null) {
                        billInfo.getUnconfirmedArmInfo().setAlarmGenDt(alarmInfo.getAlarmRestDt());
                    }
                    // 今回の警報が停電以外の場合
                    if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE
                      && billInfo.getUnconfirmedArmInfo().getAlarmGenDt().after(alarmInfo.getAlarmRestDt())) {
                        // 警報発生日時が既存の日付より前の場合、更新
                        billInfo.getUnconfirmedArmInfo().setAlarmGenDt(alarmInfo.getAlarmRestDt());
                    }
                    // CW22-0135SI 追加終了
                    //v3_1-23 追加開始
                    //非同期状態変化電文受信場合
                    if (alarmBO.getMessageKind() == MessageKindConstants.STATUS_CHG) {
                        //該当ビルに確認警報更新フラグを「1:更新有」設定
                        billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                    }
                    //確認画面表示フラグ(発生)非表示に設定する場合
                    if (alarmInfo.getGenConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES) {
                        //対応分類付与警報数計算
                        setIncTaiouKindCnt(billInfo, alarmInfo);
                    }
                    //v3_1-23 追加終了
                    // 警報確認詳細画面起動処理作成
                    if (this.openConfirmTask == null) {
                        // 警報確認画面起動処理が作成されていない場合、作成
                        this.openConfirmTask = new OpenConfirmAlarmDetailAtAsyncTask(billInfo);
                    }
                }
            }

            // CWK2-0118 MA 追加開始
            if (alarmInfo.getNewestManyMaskFlg() != ManyMaskFlgConstants.MANY_MASK
                    || alarmInfo.getUdgenScrDispFlg() != UdgenScrDispFlgConstants.DISP_YES) {
            // CWK2-0118 MA 追加終了

                // 発生中画面表示フラグ設定処理(発生画面に表示する警報判定)
                if (GeneratingAlarmDispJuge.isDispAlarm(alarmInfo)) {
                    // 表示する警報の場合

                    // 既存警報の発生中画面表示フラグ判定
                    if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                        || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM) {
                        // 既存警報が表示しない警報の場合

                        // 既存警報の発生復旧識別判定
                        if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING) {
                            // 発生の場合(発生復旧成立)

                            // 発生復旧識別に"発生復旧"設定
                            alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
                        }
                    } else {
                        // 既存警報が表示するの場合

                        // 発生復旧識別に"発生復旧"設定
                        alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
                        // 表示しないを設定
                        alarmInfo.setUdgenScrDispFlg(UdgenScrDispFlgConstants.DISP_NONE);
                        // 発生中警報情報件数減算処理呼び出し
                        billInfo.getUdgenAlarmInfo().decrementThis(MbFlgConstants.M,
                                                                   statChgBO.getKeihousbtCd());
                    }
                }
            // CWK2-0118 MA 追加開始
            }
            // CWK2-0118 MA 追加終了
        } else {
            // 発生でも復旧でもない場合
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 状態変化情報を書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param statChgBO 状態変化個別オブジェクト
     */
    private void writeStatChgInfo(AlarmInfo alarmInfo, StatChgBO statChgBO) {

        // 最新RE試験中フラグ設定
        if (statChgBO.getResikenFlg() != NullValueConstants.INT_NULL) {
            alarmInfo.setNewestResikenFlg(statChgBO.getResikenFlg());
        }
        // 最新装置試験中フラグ設定
        if (statChgBO.getSikenFlg() != NullValueConstants.INT_NULL) {
            alarmInfo.setNewestSikenFlg(statChgBO.getSikenFlg());
        }
        // 最新新設中試験モードフラグ設定
        if (statChgBO.getSinsetuFlg() != NullValueConstants.INT_NULL) {
            alarmInfo.setNewestSinsetuFlg(statChgBO.getSinsetuFlg());
        }
        // 最新警報マスク中フラグ設定
        if (statChgBO.getKeihoMskcFlg() != NullValueConstants.INT_NULL) {
            alarmInfo.setNewestKeihoMskcFlg(statChgBO.getKeihoMskcFlg());
        }
        // 最新停電マスク中フラグ設定
        if (statChgBO.getTidenmskcFlg() != NullValueConstants.INT_NULL) {
            alarmInfo.setNewestTidenmskcFlg(statChgBO.getTidenmskcFlg());
        }
        // 最新放電マスク中フラグ設定
        if (statChgBO.getHoudenFlg() != NullValueConstants.INT_NULL) {
            alarmInfo.setNewestHoudenFlg(statChgBO.getHoudenFlg());
        }
        // 最新遠隔試験中フラグ設定
        if (statChgBO.getEnsikenFlg() != NullValueConstants.INT_NULL) {
            alarmInfo.setNewestEnsikenFlg(statChgBO.getEnsikenFlg());
        }
        // 最新M系異常中フラグ設定
        if (statChgBO.getMTroublecFlg() != NullValueConstants.INT_NULL) {
            alarmInfo.setNewestMTroublecFlg(statChgBO.getMTroublecFlg());
        }
        // 最新通信異常マスク中フラグ設定
        if (statChgBO.getTushincFlg() != NullValueConstants.INT_NULL) {
            alarmInfo.setNewestTushincFlg(statChgBO.getTushincFlg());
        }
        // 確認決定日時設定
        if (statChgBO.getYokukaiMDt() != null) {
            alarmInfo.setYokukaiMDt(statChgBO.getYokukaiMDt());
        }

        //CW22-7020SI 追加行
        //最新診断情報採取状態フラグの設定の前に、警報キャッシュの診断情報採取状態フラグを　取得する
        int shindaStateFlg = alarmInfo.getShindanStateFlg();

        // CWK2-0144 PT2 追加開始
        // 診断情報採取状態フラグ
        if (statChgBO.getShindanStateFlg() != NullValueConstants.INT_NULL) {
            alarmInfo.setShindanStateFlg(statChgBO.getShindanStateFlg());
        }
        // CWK2-0144 PT2 追加終了

        // 診断グループ設定
        if (statChgBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
            // 発生の場合
            //CW22-7020SI 修正開始
            if ((statChgBO.getShindanStateFlg() == ShindanStateFlgConstants.DURING
                    && statChgBO.getShindanG() == null) && ((shindaStateFlg
                            == ShindanStateFlgConstants.OTHER) && (alarmInfo.getGenShindanG() != null))) {
                alarmInfo.setGenShindanG(statChgBO.getShindanG());
            } else {
            //CW22-7020SI 修正終了
                // 診断グループ識別(発生)設定
                if (statChgBO.getShindanG() != null) {
                    alarmInfo.setGenShindanG(statChgBO.getShindanG());
                }
                // 抑止解除種別CD(発生)設定
                if (statChgBO.getYokukaiSbtCd() != NullValueConstants.INT_NULL) {
                    alarmInfo.setGenYokukaiSbtCd(statChgBO.getYokukaiSbtCd());
                }
            //CW22-7020SI 追加行
            }

        } else if (statChgBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            // 診断グループ識別(復旧)設定
            if (statChgBO.getShindanG() != null) {
                alarmInfo.setRestShindanG(statChgBO.getShindanG());
            }
            // 抑止解除種別CD(復旧)設定
            if (statChgBO.getYokukaiSbtCd() != NullValueConstants.INT_NULL) {
                alarmInfo.setRestYokukaiSbtCd(statChgBO.getYokukaiSbtCd());
            }
        }
    }
    /**
     * <p>[概 要] 警報キャッシュに対してビルの対応分類付与警報数設定処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類に値が設定されている場合「対応分類付与警報数」を加算する</p>
     * <p>[履 歴] v3_1-23 追加。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     */
    private void setIncTaiouKindCnt(BillInfo billInfo, AlarmInfo alarmInfo) {
        // 対応分類付与警報合計数
        int taiouCount = 0;
        //対応分類に値が設定されている
        if (alarmInfo.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
            //対応分類付与警報数加算
            taiouCount++;
        }
        //ビル情報オブジェクトに対応分類付与警報数を設定
        billInfo.setTaiouKindCnt(billInfo.getTaiouKindCnt() + taiouCount);

    }
}

/*
 * $Log: StateAlarmCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
