package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;


import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmDetailCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 初期ロード多発警報電文受信時のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/08 CWK2-0228 SI4 対応。
 *            2006/05/15 CWK2-0273 SI4 対応。
 *            2007/04/09 CW22-0270SI 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/05/08 梶村 健太 CWK2-0228 SI4 バグ修正
 * @author 2006/05/15 原口 雅則 CWK2-0273 SI4 バグ修正
 * @author 2007/04/09 田中 壮一 CW22-0270SI バグ修正
 */
public final class ManyAlarmCacheWriter extends AbstractAlarmDetailCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ManyAlarmCacheWriter.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyAlarmCacheWriter() {
    }

    /**
     * <p>[概 要] 警報毎の書き込み処理を行います。</p>
     * <p>[詳 細] 初期ロードの多発警報に特化した処理です。
     *            発生画面に表示する発生保持警報であるとの前提で処理を行います。</p>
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

        // 警報キャッシュから発生警報IDに該当する警報情報取得
        alarmInfo = billInfo.findAlarmInfoAt(alarmDetailBO.getGenId());

        // 発生・復旧識別判定
        if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
            //-----------------------------
            // 発生の場合、発生警報処理
            //-----------------------------

            // CWK2-0228SI4 削除開始
            //// 発生中警報情報の地気端子種別項目加算処理
            //billInfo.getUdgenAlarmInfo().incrementTikitansi(alarmDetailBO.getTikitansisbtCd(),
            //                                                alarmDetailBO.getSotiId());
            // CWK2-0228SI4 削除終了

            if (alarmInfo == null) {
                //-------------------------------------------------------------------
                // 取得した既存警報が存在しない場合、新規発生保持警報（必ず発生の警報）
                //-------------------------------------------------------------------

                // 警報情報オブジェクト生成
                alarmInfo = new AlarmInfo();

                // 発生警報ID設定
                alarmInfo.setGenId(alarmDetailBO.getGenId());
                // 発生･復旧識別に"発生"設定
                alarmInfo.setGenRestDisting(GenRestDistingConstants.GENERATING);

                // 確認画面表示フラグ(発生)に"表示しない"を設定
                setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);

                // 発生中画面表示フラグに"表示する"を設定
                setIncUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);

                // 共通警報情報書き込み処理呼び出し
                writeCommonAlarmInfo(alarmInfo, alarmDetailBO);
                // 初期情報の書き込み処理呼び出し
                writeOriginalAlarmInfo(alarmInfo, alarmDetailBO);
                // CWK2-0273 SI4 追加開始
                // 最新警報のフラグ情報書き込み処理呼び出し
                writeNewestAlarmFlagInfo(alarmInfo, alarmDetailBO);
                // CWK2-0273 SI4 追加終了

                // ビル情報の警報情報リストに格納
                billInfo.getAlarmInfoList().add(alarmInfo);
            } else {
                //-------------------------------------------------
                // 存在する場合、発生保持警報
                //-------------------------------------------------

                // 発生中画面表示フラグに"表示する"を設定
                setIncUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);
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
            // 最新情報の書き込み処理呼び出し
            writeNewestAlarmInfo(alarmInfo, alarmDetailBO);
            // 最新計測値情報書き込み処理呼び出し
            writeNewestMeasVal(alarmInfo.getGenMeasValInfoList(), alarmDetailBO.getMeasList());
        } else if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            //-----------------------------
            // 復旧の場合、復旧警報処理
            //-----------------------------

            if (alarmInfo == null) {
                //-------------------------------------------------------------------
                // 復旧警報の際、取得した既存警報が存在しない場合はない。
                //-------------------------------------------------------------------
                if (MHH.isDebug()) {
                    MHH.debug("復旧の初期ロード多発警報電文受信時には既存警報は必ず存在します。");
                }
            } else {
                //-------------------------------------------------
                // 存在する場合、発生保持警報
                //-------------------------------------------------

                // 復旧警報ID設定
                alarmInfo.setRestId(alarmDetailBO.getRecvId());
                if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING) {
                    // 発生･復旧識別に"発生復旧"設定
                    alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
                } else {
                    // 発生・復旧識別に"復旧"設定
                    alarmInfo.setGenRestDisting(GenRestDistingConstants.RESTORATION);
                }

                // 発生中画面表示フラグに"表示する"を設定
                setIncUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);

                // 復旧情報の書き込み処理呼び出し
                writeRestAlarmInfo(alarmInfo, alarmDetailBO);
                // CWK2-0273 SI4 追加開始
                // 復旧警報のフラグ情報書き込み処理呼び出し
                // CW22-0270SI 修正開始
                //writeRestAlarmFlagInfo(alarmInfo, alarmDetailBO);
                writeRestAlarmFlagInfo(alarmInfo, alarmDetailBO, messageKind);
                // CW22-0270SI 修正終了
                // CWK2-0273 SI4 追加終了
                // 最新情報の書き込み処理呼び出し
                writeNewestAlarmInfo(alarmInfo, alarmDetailBO);
                // 最新計測値情報書き込み処理呼び出し
                writeNewestMeasVal(alarmInfo.getRestMeasValInfoList(), alarmDetailBO.getMeasList());
            }
        }
    }
}

/*
 * $Log: ManyAlarmCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
