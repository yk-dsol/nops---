package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;


import java.util.List;

// CWK2-0061 S後 追加行
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.ConfirmAlarmDispJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.GeneratingAlarmDispJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmAlmUpdFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
// CWK2-0061 S後 追加行
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 非同期警報電文受信時のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/11 CWK2-0047 SI4 対応。
 *            2006/05/08 CWK2-0228 SI4 対応。
 *            2006/05/15 CWK2-0273 SI4 対応。
 *            2006/07/26 CWK2-0006 MA  対応。
 *            2007/03/15 CWK2-0061 S後 対応。
 *            2007/04/09 CW22-0270SI 対応。
 *            2007/05/23 CW22-0357  対応。
 *            2007/09/25 v3_1-23  変更。</p>
 *            2007/12/12 v3_2-365  変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/04/11 梶村 健太 CWK2-0047 SI4 バグ修正
 * @author 2006/05/08 梶村 健太 CWK2-0228 SI4 バグ修正
 * @author 2006/05/15 原口 雅則 CWK2-0273 SI4 バグ修正
 * @author 2006/07/26 梶村 健太 CWK2-0006 MA  バグ修正
 * @author 2007/03/15 梶村 健太 CWK2-0061 S後 バグ修正
 * @author 2007/04/09 田中 壮一 CW22-0270SI バグ修正
 * @author 2007/05/23 方 頴慧 CW22-0357 バグ修正
 * @author 2007/09/25 方 頴慧 v3_1-23 変更
 * @author 2007/12/12 方 頴慧 v3_2-365 変更
 */
final class AsyncAlarmCacheWriter extends AbstractAlarmDetailCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AsyncAlarmCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0061 S後 追加開始
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(AsyncAlarmCacheWriter.class);
    // CWK2-0061 S後 追加終了

    /**
     * 非同期警報受信時に警報確認詳細画面を起動する処理クラスです。
     */
    private OpenConfirmAlarmDetailAtAsyncTask openConfirmTask;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AsyncAlarmCacheWriter() {
    }

    /**
     * <p>[概 要] 警報情報を警報キャッシュに書き込む処理をオーバーライドします。</p>
     * <p>[詳 細] 通常の警報受信処理を行い、さらに警報確認詳細画面に表示する警報を受信した場合には
     *            警報確認詳細画面を自動起動する処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // 親インスタンスの通常の警報受信処理呼び出し
        super.writeCache(writeHelper);

        // 警報確認画面自動起動処理
        if (this.openConfirmTask != null) {
            // 警報確認画面自動起動処理が作成されている場合
            // 監視画面管理に警報確認詳細画面自動起動処理依頼
            MonitoringScreenManager.getInstance().requestTask(this.openConfirmTask);
        }
    }

    /**
     * <p>[概 要] 警報毎の書き込み処理を行います。</p>
     * <p>[詳 細] 非同期警報に特化した処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     * @param messageKind 電文種別
     */
    //CW22-0270SI 修正開始
    //protected void doWriteProcess(BillInfo billInfo,
    //                              AlarmDetailBO alarmDetailBO) {
    protected void doWriteProcess(BillInfo billInfo,
            AlarmDetailBO alarmDetailBO,
            int messageKind) {
    //CW22-0270SI 修正終了

        // 警報情報オブジェクト定義
        AlarmInfo alarmInfo = null;

        // CWK2-0061 S後 修正開始
        //// 多発警報マスク中フラグ設定処理
        //setManyAlarmMaskFlg(billInfo, alarmDetailBO);
        // 多発警報マスク中フラグ設定処理
        boolean manyAlarmLaskSettingFlg = setManyAlarmMaskFlg(billInfo, alarmDetailBO);
        // CWK2-0061 S後 修正終了

        // 警報キャッシュから発生警報IDに該当する警報情報取得
        alarmInfo = billInfo.findAlarmInfoAt(alarmDetailBO.getGenId());

        // 発生･復旧識別判定
        if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
            //-----------------------------
            // 発生の場合、発生警報処理
            //-----------------------------

            // 発生中警報情報の地気端子種別項目加算処理
            // CWK2-0228SI4 修正開始
            //billInfo.getUdgenAlarmInfo().incrementTikitansi(alarmDetailBO.getTikitansisbtCd(),
            //                                                alarmDetailBO.getSotiId());
            billInfo.getUdgenAlarmInfo().setTikitansi(alarmDetailBO);
            // CWK2-0228SI4 修正終了

            if (alarmInfo == null) {
                // 既存の警報情報が存在しなかった場合(新規警報)

                // 警報情報オブジェクト生成
                alarmInfo = new AlarmInfo();

                // 発生警報ID設定
                alarmInfo.setGenId(alarmDetailBO.getGenId());
                // 発生･復旧識別に"発生"設定
                alarmInfo.setGenRestDisting(GenRestDistingConstants.GENERATING);

                // CWK2-0061 S後 修正開始
                changeManyAlarmMaskFlg(alarmDetailBO, manyAlarmLaskSettingFlg);
                // CWK2-0061 S後 修正終了

                // 確認画面表示フラグ(発生)設定処理(警報確認に表示する警報判定)
                if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                    // 表示する警報の場合

                    // 確認画面表示フラグ（発生）に"表示する"を設定
                    setIncUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                    // v3_1-23 追加開始
                    //該当ビルに確認警報更新フラグを「1:更新有」設定
                    billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                    // v3_1-23 追加終了

                    // 警報確認詳細画面起動処理作成
                    if (this.openConfirmTask == null) {
                        // 警報確認画面起動処理が作成されていない場合、作成
                        this.openConfirmTask = new OpenConfirmAlarmDetailAtAsyncTask(billInfo);
                    }
                } else {
                    // 表示しない警報の場合

                    // 確認画面表示フラグ（発生）に"表示しない"を設定
                    setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                }

                // CWK2-0061 S後 修正開始
                changeManyAlarmMaskFlg(alarmDetailBO, manyAlarmLaskSettingFlg);
                // CWK2-0061 S後 修正終了

                // 発生中画面表示フラグ設定処理(発生系画面に表示する警報判定)
                if (GeneratingAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                    // 表示する警報の場合

                    // 発生中画面表示フラグに"表示する"を設定
                    setIncUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);
                } else {
                    // 表示しない警報の場合

                    // 発生中画面表示フラグに"表示しない"を設定
                    setDecUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);
                }

                // 共通警報情報書き込み処理呼び出し
                writeCommonAlarmInfo(alarmInfo, alarmDetailBO);
                // 初期情報の書き込み処理呼び出し
                writeOriginalAlarmInfo(alarmInfo, alarmDetailBO);
                // 最新情報の書き込み処理呼び出し
                writeNewestAlarmInfo(alarmInfo, alarmDetailBO);
                // CWK2-0273 SI4 追加開始
                // 最新警報のフラグ情報書き込み処理呼び出し
                writeNewestAlarmFlagInfo(alarmInfo, alarmDetailBO);
                // CWK2-0273 SI4 追加終了
                // v3_2-365 追加開始
                // 装置特異情報有無フラグと警報特異情報有無フラグの書き込み処理
                writeTokuInfoFlgAlarmInfo(alarmInfo, alarmDetailBO);
                // v3_2-365 追加終了
                // CWK2-0006 MA  追加開始
                // 計測値情報書き込み処理呼び出し
                writeMeasVal(alarmInfo.getGenMeasValInfoList(), alarmDetailBO.getMeasList());
                // CWK2-0006 MA  追加終了

                // ビル情報の警報情報リストに格納
                billInfo.getAlarmInfoList().add(alarmInfo);
            } else {
                // 既存の警報が存在した場合

                // CWK2-0061 S後 修正開始
                changeManyAlarmMaskFlg(alarmDetailBO, manyAlarmLaskSettingFlg);
                // CWK2-0061 S後 修正終了

                // 確認画面表示フラグ(発生)設定処理(警報確認に表示する警報判定)
                if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                    // 表示する警報の場合

                    // 確認画面表示フラグ（発生）に"表示する"を設定
                    setIncUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);

                    // 警報確認詳細画面起動処理作成
                    if (this.openConfirmTask == null) {
                        // 警報確認画面起動処理が作成されていない場合、作成
                        this.openConfirmTask = new OpenConfirmAlarmDetailAtAsyncTask(billInfo);
                    }
                } else {
                    // 表示しない警報の場合

                    // 確認画面表示フラグ（発生）に"表示しない"を設定
                    setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                }

                // CWK2-0061 S後 修正開始
                changeManyAlarmMaskFlg(alarmDetailBO, manyAlarmLaskSettingFlg);
                // CWK2-0061 S後 修正終了

                // 発生中画面表示フラグ設定処理(発生系画面に表示する警報判定)
                if (GeneratingAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                    // 表示する警報の場合

                    // 発生復旧識別設定処理
                    if (GeneratingAlarmDispJuge.isDispAlarm(alarmInfo)) {
                        // 既存警報が表示対象の警報の場合

                        // 既存警報が復旧警報の場合
                        if (judgeHeHu(alarmInfo) == AbstractAlarmDetailCacheWriter.RESTALARM) {
                            // "発生復旧"設定
                            alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
                        }
                    } else {
                        // 既存警報が表示対象外の場合
                        // 既存警報の発生中画面表示フラグ判定
                        if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                                || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM) {
                            // 既存警報を発生画面に表示していなかった場合
                            // "発生"設定
                            alarmInfo.setGenRestDisting(GenRestDistingConstants.GENERATING);

                            // 発生中画面表示フラグに"表示する"を設定
                            setIncUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);
                        }
                    }
                } else {
                    // 表示しない警報の場合

                    // 既存警報が復旧警報の場合
                    if (judgeHeHu(alarmInfo) == AbstractAlarmDetailCacheWriter.RESTALARM) {
                        // 発生が表示しないの場合、復旧も表示しない状態
                        // 復旧が表示する状態であったとしても、復旧だけでは成立しないので"発生復旧"とする
                        // "発生復旧"設定
                        alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
                    // 既存警報が発生警報の場合
                    } else if (judgeHeHu(alarmInfo) == AbstractAlarmDetailCacheWriter.GENALARM) {
                        // 発生中画面表示フラグに"表示しない"を設定
                        setDecUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);
                    }
                }

                // 警報削除処理判定
                // CWK2-0047 SI4 修正開始
                //if ((alarmInfo.getRestKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF
                //        || alarmInfo.getRestMikakuFlg() == MikakuFlgConstants.CONFIRMED)
                //        && (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                //        || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM)) {

                if ((alarmInfo.getGenKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF
                        || alarmInfo.getGenMikakuFlg() == MikakuFlgConstants.CONFIRMED)
                    && (alarmInfo.getRestKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF
                        || alarmInfo.getRestMikakuFlg() == MikakuFlgConstants.CONFIRMED)
                    && (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                        || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM)) {
                // CWK2-0047 SI4 修正終了

                    // 発生・復旧警報が確認済みの場合
                    // 復旧警報が確認無しで送られてくる場合、受信した発生警報も必ず非表示のはずである
                    // そうなると確認されることのない警報となって残る事になるので
                    // 直ちに警報情報から対象警報を物理削除する
                    billInfo.removeAlarmInfoAt(alarmInfo);
                    // その後の処理は行わない
                    return;
                }
            }

            // 発生情報の書き込み処理呼び出し
            writeGenAlarmInfo(alarmInfo, alarmDetailBO);
            // CWK2-0273 SI4 追加開始
            // 発生警報のフラグ情報書き込み処理呼び出し
            // CW22-0270SI 修正開始
            //writeGenAlarmFlagInfo(alarmInfo, alarmDetailBO);
            writeGenAlarmFlagInfo(alarmInfo, alarmDetailBO, messageKind);
            // CW22-0270SI 修正終了
            // CWK2-0273 SI4 追加終了
            // CWK2-0006 MA  修正開始
            //// 計測値情報書き込み処理呼び出し
            //writeMeasVal(alarmInfo.getGenMeasValInfoList(), alarmDetailBO.getMeasList());
            // 最新計測値情報書き込み処理呼び出し
            writeNewestMeasVal(alarmInfo.getGenMeasValInfoList(), alarmDetailBO.getMeasList());
            // CWK2-0006 MA  修正終了

        } else if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            //-----------------------------
            // 復旧の場合、復旧警報処理
            //-----------------------------

            // 発生中警報情報の地気端子種別項目減算処理
            // CWK2-0228SI4 修正開始
            //billInfo.getUdgenAlarmInfo().decrementTikitansi(alarmDetailBO.getTikitansisbtCd(),
            //                                                alarmDetailBO.getSotiId());
            billInfo.getUdgenAlarmInfo().setTikitansi(alarmDetailBO);
            // CWK2-0228SI4 修正終了

            if (alarmInfo == null) {
                // 既存の警報情報が存在しなかった場合(発生より先に来た復旧警報)

                // 警報情報オブジェクト生成
                alarmInfo = new AlarmInfo();

                // 発生警報ID設定
                alarmInfo.setGenId(alarmDetailBO.getGenId());
                // 復旧警報ID設定
                alarmInfo.setRestId(alarmDetailBO.getRecvId());

                // CWK2-0061 S後 修正開始
                changeManyAlarmMaskFlg(alarmDetailBO, manyAlarmLaskSettingFlg);
                // CWK2-0061 S後 修正終了

                // 確認画面表示フラグ(復旧)設定処理(警報確認に表示する警報判定)
                if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                    // 表示する警報の場合

                    // 確認画面表示フラグ（復旧）に"表示する"を設定
                    setIncUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                    // v3_1-23 追加開始
                    //該当ビルに確認警報更新フラグを「1:更新有」設定
                    billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                    // v3_1-23 追加終了

                    // 警報確認詳細画面起動処理作成
                    if (this.openConfirmTask == null) {
                        // 警報確認画面起動処理が作成されていない場合、作成
                        this.openConfirmTask = new OpenConfirmAlarmDetailAtAsyncTask(billInfo);
                    }
                } else {
                    // 表示しない警報の場合

                    // 確認画面表示フラグ（復旧）に"表示しない"を設定
                    setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                }

                // CWK2-0061 S後 修正開始
                changeManyAlarmMaskFlg(alarmDetailBO, manyAlarmLaskSettingFlg);
                // CWK2-0061 S後 修正終了

                // 復旧警報なので、発生中画面表示フラグに"表示しない"設定
                setDecUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);

                // 発生･復旧識別に"復旧"設定
                alarmInfo.setGenRestDisting(GenRestDistingConstants.RESTORATION);

                // 初期情報の書き込み処理呼び出し
                writeOriginalAlarmInfo(alarmInfo, alarmDetailBO);
                // 共通警報情報書き込み処理呼び出し
                writeCommonAlarmInfo(alarmInfo, alarmDetailBO);
                // CWK2-0006 MA  追加開始
                // 計測値情報書き込み処理呼び出し
                writeMeasVal(alarmInfo.getRestMeasValInfoList(), alarmDetailBO.getMeasList());
                // CWK2-0006 MA  追加終了

                // ビル情報の警報情報リストに格納
                billInfo.getAlarmInfoList().add(alarmInfo);
            } else {
                // 既存の警報情報が存在した場合

                // 復旧警報ID設定
                alarmInfo.setRestId(alarmDetailBO.getRecvId());

                // CWK2-0061 S後 修正開始
                changeManyAlarmMaskFlg(alarmDetailBO, manyAlarmLaskSettingFlg);
                // CWK2-0061 S後 修正終了
                // 確認画面表示フラグ(復旧)設定処理(警報確認に表示する警報判定)
                if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                    // 表示する警報の場合

                    // 確認画面表示フラグ（復旧）に"表示する"を設定
                    setIncUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                    // v3_1-23 追加開始
                    //該当ビルに確認警報更新フラグを「1:更新有」設定
                    billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                    // v3_1-23 追加終了
                    // 警報確認詳細画面起動処理作成
                    if (this.openConfirmTask == null) {
                        // 警報確認画面起動処理が作成されていない場合、作成
                        this.openConfirmTask = new OpenConfirmAlarmDetailAtAsyncTask(billInfo);
                    }
                } else {
                    // 表示しない警報の場合

                    // 確認画面表示フラグ（復旧）に"表示しない"を設定
                    setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                    //v3_1-23 追加開始
                    //対応分類付与警報数加算処理
                    setIncTaiouKindCnt(billInfo, alarmInfo, alarmDetailBO);
                    //v3_1-23 追加終了
                }

                // CWK2-0061 S後 修正開始
                changeManyAlarmMaskFlg(alarmDetailBO, manyAlarmLaskSettingFlg);
                // CWK2-0061 S後 修正終了

                // 発生中画面表示フラグ判定
                if (GeneratingAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                    // 発生画面に表示する警報の場合

                    // 既存警報の発生中画面表示フラグ判定
                    if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
                        // 既存警報が発生画面に表示する警報の場合

                        // 発生･復旧識別に"発生･復旧"設定
                        alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);

                        // 発生中画面表示フラグに"表示しない"を設定
                        setDecUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);
                    }

                    // 表示しない警報だった場合、何もしない。
                    // 状態変化で表示する警報になった場合発生復旧成立とする。

                } else {
                    // 発生画面に表示しない警報の場合

                    // 既存警報の発生中画面表示フラグ判定
                    if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                            || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM) {
                        // 既存警報が発生画面に表示しない警報の場合

                        // 発生･復旧識別に"発生･復旧"設定
                        alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
                    }
                }

                // 警報削除処理判定
                // CWK2-0047 SI4 修正開始
                //if ((alarmDetailBO.getKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF
                //        || alarmDetailBO.getMikakuFlg() == MikakuFlgConstants.CONFIRMED)
                //        && (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                //        || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM)) {

                if ((alarmInfo.getGenKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF
                        || alarmInfo.getGenMikakuFlg() == MikakuFlgConstants.CONFIRMED)
                    && (alarmDetailBO.getKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF
                        || alarmDetailBO.getMikakuFlg() == MikakuFlgConstants.CONFIRMED)
                    && (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                        || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM)) {
                // CWK2-0047 SI4 修正終了

                    // 発生・復旧警報が確認済みの場合
                    // 復旧警報が確認無しで送られてくる場合、既存の発生警報も必ず非表示のはずである
                    // そうなると確認されることのない警報となって残る事になるので
                    // 直ちに警報情報から対象警報を物理削除する
                    billInfo.removeAlarmInfoAt(alarmInfo);
                    // その後の処理は行わない
                    return;
                }
            }
            //v3_1-23 追加開始
            //対応分類ＣＤ更新
            updateTaioubunruiCd(alarmInfo, alarmDetailBO);
            //v3_1-23 追加終了
            // 最新情報の書き込み処理呼び出し
            writeNewestAlarmInfo(alarmInfo, alarmDetailBO);
            // CWK2-0273 SI4 追加開始
            // 最新警報のフラグ情報書き込み処理呼び出し
            writeNewestAlarmFlagInfo(alarmInfo, alarmDetailBO);
            // CWK2-0273 SI4 追加終了
            // 復旧情報の書き込み処理呼び出し
            writeRestAlarmInfo(alarmInfo, alarmDetailBO);
            // CWK2-0273 SI4 追加開始
            // 復旧警報のフラグ情報書き込み処理呼び出し
            // CW22-0270SI 修正開始
            //writeRestAlarmFlagInfo(alarmInfo, alarmDetailBO);
            writeRestAlarmFlagInfo(alarmInfo, alarmDetailBO, messageKind);
            // CW22-0270SI 修正開始
            // CWK2-0273 SI4 追加終了
            // CWK2-0006 MA  修正開始
            //// 計測値情報書き込み処理呼び出し
            //writeMeasVal(alarmInfo.getRestMeasValInfoList(), alarmDetailBO.getMeasList());
            // 最新計測値情報書き込み処理呼び出し
            writeNewestMeasVal(alarmInfo.getRestMeasValInfoList(), alarmDetailBO.getMeasList());
            // CWK2-0006 MA  修正終了
            // v3_2-365 追加開始
            // 装置特異情報有無フラグと警報特異情報有無フラグの書き込み処理
            writeTokuInfoFlgAlarmInfo(alarmInfo, alarmDetailBO);
            // v3_2-365 追加終了
        }
    }

    /**
     * <p>[概 要] 受信した警報個別オブジェクトに対して多発警報マスク設定処理を行います。</p>
     * <p>[詳 細] 非同期警報で使用されます。</p>
     * <p>[備 考] 端末側で多発マスク設定・解除を行ったタイミングと、配信ＳＶ側で多発状態が警報に反映される
     *            タイミング間にタイムラグが存在する為、端末側で多発警報マスクの対象警報であるか確認を行い、
     *            該当する場合は多発警報マスク中フラグをＯＮ、該当しない場合はＯＦＦにします。</p>
     * @param billInfo 警報キャッシュビル情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     * @return true:多発警報マスク中フラグをＯＮに変更 false:それ以外
     */
    // CWK2-0061 S後 修正開始
    //private void setManyAlarmMaskFlg(BillInfo billInfo, AlarmDetailBO alarmDetailBO) {
    private boolean setManyAlarmMaskFlg(BillInfo billInfo, AlarmDetailBO alarmDetailBO) {

        // 設定結果判定フラグ
        boolean settingFlg = false;
    // CWK2-0061 S後 修正終了
        //CW22-0357　追加開始
        //警報個別オブジェクトが多発警報設定に該当する警報か判定フラグ
        boolean isExistFlg = false;
        //CW22-0357  追加終了

        // 多発マスク設定情報リスト取得
        List manyAlarmInfoList = getManyAlarmMaskInfoList(billInfo.getBillId());

        int manyAlarmInfoCount = manyAlarmInfoList.size();
        //CW22-0357 削除開始
        // CWK2-0061 S後 追加開始
        //if (manyAlarmInfoCount == 0
        //        && alarmDetailBO.getManyMaskFlg() != ManyMaskFlgConstants.NOT_MANY_MASK) {

        //    if (MHH.isDebug()) {
        //        MHH.debug("多発警報マスク設定情報：無　多発警報マスク中フラグ設定変更：設定無");
        //    }
        //    // 警報個別オブジェクトの多発警報マスク中フラグに"マスク中でない"設定
        //    alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
        //}
        // CWK2-0061 S後 追加終了
        //CW22-0357 削除終了

        for (int i = 0; i < manyAlarmInfoCount; i++) {
            ManyAlarmMaskInfo manyAlarmMaskInfo = (ManyAlarmMaskInfo) manyAlarmInfoList.get(i);
            // 警報個別オブジェクトが多発警報設定に該当する警報か判定
            if (alarmDetailBO.getSotiId().equals(manyAlarmMaskInfo.getSotiId())
                    && alarmDetailBO.getKeihousbtCd() == manyAlarmMaskInfo.getKeihousbtCd()
                    && alarmDetailBO.getKeihouCd() == manyAlarmMaskInfo.getKeihouCd()
                    && alarmDetailBO.getKeihoSibtCd() == manyAlarmMaskInfo.getKeihoSibtCd()
                    && alarmDetailBO.getKeihoSistCd() == manyAlarmMaskInfo.getKeihoSistCd()) {
                // 監視装置IDが等価、かつ警報種別CDが等価、かつ警報内容CDが等価
                // かつ警報識別CDが等価、かつ警報識別詳細CDが等価の場合

        // CWK2-0061 S後 修正開始
        //        // 警報個別オブジェクトの多発警報マスク中フラグに"マスク中"設定
        //        alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);
        //        // 該当するのは1件なので、直ちにループ終了
        //       break;
        //   }
        //}
                //CW22-0357 追加開始
                //警報個別オブジェクトが多発警報設定に該当する警報判定フラグ:TRUE
                isExistFlg = true;
                //CW22-0357 追加終了
                if (alarmDetailBO.getManyMaskFlg() != ManyMaskFlgConstants.MANY_MASK) {

                    if (MHH.isDebug()) {
                        MHH.debug("多発警報マスク中フラグ設定変更：設定有");
                    }
                    // 警報個別オブジェクトの多発警報マスク中フラグに"マスク中"設定
                    alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);
                    settingFlg = true;
                    //CW22-0357 削除行
                    // 該当するのは1件なので、直ちにループ終了
                    //break;
                }
                //CW22-0357 追加行
                // 該当するのは1件なので、直ちにループ終了
                break;
              }

              //CW22-0357 削除開始
              //} else {

              //  if (alarmDetailBO.getManyMaskFlg() != ManyMaskFlgConstants.NOT_MANY_MASK) {

              //      if (MHH.isDebug()) {
              //          MHH.debug("多発警報マスク中フラグ設定変更：設定無");
              //      }
              //      // 警報個別オブジェクトの多発警報マスク中フラグに"マスク中でない"設定
              //      alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
              //      // 該当するのは1件なので、直ちにループ終了
              //      break;
              //  }
              //}
              //CW22-0357 削除終了
        }
        //CW22-0357 追加開始
        if (!isExistFlg) {
            //多発マスク設定情報リスト0件、また警報個別オブジェクトが多発警報設定に該当する警報ではない場合
            if (alarmDetailBO.getManyMaskFlg() != ManyMaskFlgConstants.NOT_MANY_MASK) {
                if (MHH.isDebug()) {
                                MHH.debug("多発警報マスク中フラグ設定変更：設定無");
                }
                //警報個別オブジェクトの多発警報マスク中フラグに"マスク中でない"設定
                alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
            }

        }
        //CW22-0357追加終了
        return settingFlg;
        // CWK2-0061 S後 修正終了
    }

    /**
     * <p>[概 要] 受信した警報個別オブジェクトに対して多発警報マスク設定処理を行います。</p>
     * <p>[詳 細] 非同期警報で使用されます。</p>
     * <p>[備 考] 設定変更フラグがtrueの時のみ多発警報マスク設定フラグの値を反転させます
     *            使用目的：警報キャッシュ・多発警報マスク情報の多発の設定有無によって、
     *            配信された非同期電文中の多発警報マスク中フラグを設定し直しますが、
     *            確認画面表示フラグ判定においては、配信されたままのフラグの状態が必要である為
     *            このメソッドで反転させます。</p>
     * <p>[履 歴] CWK2-0061 S後 対応により追加。</p>
     * @param alarmDetailBO 警報個別オブジェクト
     * @param settingFlg 設定変更フラグ
     */
    private void changeManyAlarmMaskFlg(AlarmDetailBO alarmDetailBO, boolean settingFlg) {

        if (settingFlg == true) {
            if (alarmDetailBO.getManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK) {
                alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
            } else if (alarmDetailBO.getManyMaskFlg() == ManyMaskFlgConstants.NOT_MANY_MASK) {
                alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);
            }
        }
    }
}

/*
 * $Log: AsyncAlarmCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
