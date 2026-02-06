package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;


import jp.co.ntt_f.ops.client.monitoring.monitoring.common.GeneratingAlarmDispJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
//CW22-0143SI 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenAlarmFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmDetailCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;

/**
 * <p>[概 要] 初期ロード発生中警報電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/08 CWK2-0228 SI4 対応。
 *            2006/05/15 CWK2-0273 SI4 対応。
 *            2006/12/21 v2_2-27 変更。
 *            2007/03/13 CW22-0143SI バグ修正。
 *            2007/04/09 CW22-0270SI バグ修正。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/05/08 梶村 健太 CWK2-0228 SI4 バグ修正
 * @author 2006/05/15 原口 雅則 CWK2-0273 SI4 バグ修正
 * @author 2006/12/21 鄭林琳 v2_2-27 変更
 * @author 2007/03/13 鄭林琳 CW22-0143SI バグ修正
 * @author 2007/04/09 田中 壮一 CW22-0270SI バグ修正
 */
public final class GenAlarmCacheWriter extends AbstractAlarmDetailCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenAlarmCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GenAlarmCacheWriter() {
    }

    /**
     * <p>[概 要] 警報毎の書き込み処理を行います。</p>
     * <p>[詳 細] 初期ロードの発生警報に特化した処理です。
     *            発生･復旧フラグが"発生"であるとの前提で処理を行いますが、
     *            通信異常マスク中の場合は復旧警報が配信されるため、その処理を実装しています。</p>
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

        // 通信異常マスク中フラグ設定処理
        setTushincFlg(alarmDetailBO);

        // 警報キャッシュから発生警報IDに該当する警報情報取得
        alarmInfo = billInfo.findAlarmInfoAt(alarmDetailBO.getGenId());

        // 発生･復旧識別判定
        if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
            //------------
            // 発生の場合
            //------------

            // 発生中警報情報の地気端子種別項目加算処理
            // CWK2-0228SI4 修正開始
            //billInfo.getUdgenAlarmInfo().incrementTikitansi(alarmDetailBO.getTikitansisbtCd(),
            //                                                alarmDetailBO.getSotiId());
            billInfo.getUdgenAlarmInfo().setTikitansi(alarmDetailBO);
            // CWK2-0228SI4 修正終了

            if (alarmInfo == null) {
                //--------------------------------------------------
                // 抽出した既存警報リストがnullの場合、新規発生警報
                //--------------------------------------------------

                // 警報情報オブジェクト生成
                alarmInfo = new AlarmInfo();

                // 発生警報ID設定
                alarmInfo.setGenId(alarmDetailBO.getGenId());
                // 発生･復旧識別に"発生"設定
                alarmInfo.setGenRestDisting(GenRestDistingConstants.GENERATING);

                // 確認画面表示フラグ(発生)に"表示しない"を設定
                setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);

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
                // 計測値情報書き込み処理呼び出し
                writeMeasVal(alarmInfo.getGenMeasValInfoList(), alarmDetailBO.getMeasList());

                // ビル情報の警報情報リストに格納
                billInfo.getAlarmInfoList().add(alarmInfo);
            } else {
                //-------------------------------------------------
                // 空ではない場合、既存警報に対する更新情報
                //-------------------------------------------------

                // 既存警報が発生警報の場合
                if (judgeHeHu(alarmInfo) == AbstractAlarmDetailCacheWriter.GENALARM) {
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
                // 既存警報が復旧警報の場合
                } else if (judgeHeHu(alarmInfo) == AbstractAlarmDetailCacheWriter.RESTALARM) {
                    // 発生中画面表示フラグ設定処理(発生系画面に表示する警報判定)
                    if (GeneratingAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                        // 表示する警報の場合

                        // 発生復旧識別設定処理
                        if (GeneratingAlarmDispJuge.isDispAlarm(alarmInfo)) {
                            // 既存警報が表示対象の警報の場合

                            // "発生復旧"設定
                            alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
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

                        // 発生が表示しないの場合、復旧も表示しない状態
                        // 復旧が表示する状態であったとしても、復旧だけでは成立しないので"発生復旧"とする
                        // "発生復旧"設定
                        alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
                    }
                }

                // 最新計測値情報書き込み処理呼び出し
                writeNewestMeasVal(alarmInfo.getGenMeasValInfoList(), alarmDetailBO.getMeasList());
            }
            
            //v2_2-27 追加開始
            //初期ロード発生中警報電文の場合、
            //警報キャッシュの「発生中警報フラグ」に"1"(発生中)を設定する
            //CW22-0143SI 修正開始
            //alarmInfo.setUdgenAlarmFlg(0);
            alarmInfo.setUdgenAlarmFlg(UdgenAlarmFlgConstants.UD_GENERATING);
            //CW22-0143SI 修正終了
            //v2_2-27 追加終了
            
            // 最新情報の書き込み処理呼び出し
            writeNewestAlarmInfo(alarmInfo, alarmDetailBO);
            // CWK2-0273 SI4 追加開始
            // 最新警報のフラグ情報書き込み処理呼び出し
            writeNewestAlarmFlagInfo(alarmInfo, alarmDetailBO);
            // CWK2-0273 SI4 追加終了
            // 発生情報の書き込み処理呼び出し
            writeGenAlarmInfo(alarmInfo, alarmDetailBO);
        } else if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            //------------
            // 復旧の場合
            //------------

            // 通信異常マスクが設定中の警報のみ、マスク対象の警報として復旧警報がペアリングされて配信される。
            // その場合、何も処理を行なわない。
            return;
        }
    }
}

/*
 * $Log: GenAlarmCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
