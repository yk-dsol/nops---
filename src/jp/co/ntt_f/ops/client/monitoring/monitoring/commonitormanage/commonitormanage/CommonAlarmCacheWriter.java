package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.KeihoSibtJudge;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;

/**
 * <p>[概 要] 共有警報ライタークラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/29 CWK2-0141 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/04/29 梶村 健太 CWK2-0141 SI4 バグ修正
 */
final class CommonAlarmCacheWriter extends AbstractBillCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonAlarmCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected CommonAlarmCacheWriter() {

    }

    /**
     * <p>[概 要] 共有警報情報を警報キャッシュに書き込みます。</p>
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

        // 発生中警報情報取得
        UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();
        // 共有警報個別オブジェクトリスト取得
        List alarmList = alarmBO.getDetailList();

        // 共有警報数分ループ
        for (Iterator ite = alarmList.iterator(); ite.hasNext();) {
            // 共有警報個別オブジェクト取得
            CommonAlarmDetailBO alarmDetailBO = (CommonAlarmDetailBO) ite.next();
            // 警報種別CD取得
            int kCd = alarmDetailBO.getKeihousbtCd();

            // 発生復旧フラグ判定
            switch (alarmDetailBO.getHeHuFlg()) {

                case HeHuFlgConstants.GENERATING:
                    // 発生の場合

                    // M系・簡易RE種別フラグ判定
                    switch (alarmDetailBO.getMbFlg()) {
                        case MbFlgConstants.M:
                            // M系の場合

                            if (KeihoSibtJudge.isCommTrouble(kCd)) {
                                // 警報種別が通信の場合
                                // 発生中警報情報・通信異常(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.incCommTrblComCnt();
                                udgenAlarmInfo.setCommTrblComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了

                            } else if (KeihoSibtJudge.isPowerFailure(kCd)) {
                                // 警報種別が停電の場合
                                // 発生中警報情報・停電(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.incPowerFailComCnt();
                                udgenAlarmInfo.setPowerFailComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了

                            }

                            if (alarmDetailBO.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION) {
                                // 地気端子種別CDがENG(運転)の場合
                                // 発生中警報情報・ENG(運転)(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.incEngOpeComCnt();
                                udgenAlarmInfo.setEngOpeComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了

                            } else if (alarmDetailBO.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
                                // 地気端子種別CDがENG(故障)の場合
                                // 発生中警報情報・ENG(故障)(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.incEngTrblComCnt();
                                udgenAlarmInfo.setEngTrblComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了
                            }

                            break;

                        case MbFlgConstants.BKUPRE:
                            // B系の場合
                            // 発生中警報情報・B系(共有)は必ず設定
                            // CWK2-0141SI4 修正開始
                            //udgenAlarmInfo.incBcComCnt();
                            udgenAlarmInfo.setBcComMap(
                                    alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                            // CWK2-0141SI4 修正終了

                            if (KeihoSibtJudge.isCommTrouble(kCd)) {
                                // 警報種別が通信の場合
                                // 発生中警報情報・通信異常(B系)(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.incCommTrblBComCnt();
                                udgenAlarmInfo.setCommTrblBComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了

                            } else if (KeihoSibtJudge.isMJ(kCd)) {
                                // 警報種別がMJの場合
                                // 発生中警報情報・MJ(B系)(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.incMjBComCnt();
                                udgenAlarmInfo.setMjBComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了

                            } else if (KeihoSibtJudge.isMN(kCd)) {
                                // 警報種別がMNの場合
                                // 発生中警報情報・MN(B系)(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.incMnBComCnt();
                                udgenAlarmInfo.setMnBComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了
                            }

                            break;

                        default:
                            break;
                    }

                    break;

                case HeHuFlgConstants.RESTORATION:
                    // 復旧の場合

                    // M系・簡易RE種別フラグ判定
                    switch (alarmDetailBO.getMbFlg()) {
                        case MbFlgConstants.M:
                            // M系の場合

                            if (KeihoSibtJudge.isCommTrouble(kCd)) {
                                // 警報種別が通信の場合
                                // 発生中警報情報・通信異常(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.decCommTrblComCnt();
                                udgenAlarmInfo.setCommTrblComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了

                            } else if (KeihoSibtJudge.isPowerFailure(kCd)) {
                                // 警報種別が停電の場合
                                // 発生中警報情報・停電(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.decPowerFailComCnt();
                                udgenAlarmInfo.setPowerFailComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了
                            }

                            if (alarmDetailBO.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION) {
                                // 地気端子種別CDがENG(運転)の場合
                                // 発生中警報情報・ENG(運転)(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.decEngOpeComCnt();
                                udgenAlarmInfo.setEngOpeComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了

                            } else if (alarmDetailBO.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
                                // 地気端子種別CDがENG(故障)の場合
                                // 発生中警報情報・ENG(故障)(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.decEngTrblComCnt();
                                udgenAlarmInfo.setEngTrblComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了
                            }

                            break;

                        case MbFlgConstants.BKUPRE:
                            // B系の場合
                            // 発生中警報情報・B系(共有)は必ず設定
                            // CWK2-0141SI4 修正開始
                            //udgenAlarmInfo.decBcComCnt();
                            udgenAlarmInfo.setBcComMap(
                                    alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                            // CWK2-0141SI4 修正終了

                            if (KeihoSibtJudge.isCommTrouble(kCd)) {
                                // 警報種別が通信の場合
                                // 発生中警報情報・通信異常(B系)(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.decCommTrblBComCnt();
                                udgenAlarmInfo.setCommTrblBComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了

                            } else if (KeihoSibtJudge.isMJ(kCd)) {
                                // 警報種別がMJの場合
                                // 発生中警報情報・MJ(B系)(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.decMjBComCnt();
                                udgenAlarmInfo.setMjBComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了

                            } else if (KeihoSibtJudge.isMN(kCd)) {
                                // 警報種別がMNの場合
                                // 発生中警報情報・MN(B系)(共有)設定
                                // CWK2-0141SI4 修正開始
                                //udgenAlarmInfo.decMnBComCnt();
                                udgenAlarmInfo.setMnBComMap(
                                        alarmDetailBO.getKeihoId(), alarmDetailBO.getHeHuFlg());
                                // CWK2-0141SI4 修正終了
                            }

                            break;

                        default:
                            break;
                    }

                    break;

                default:
                    break;

            }

        }

        // 警報キャッシュにビル情報を格納
        AlarmCache.getInstance().putBillInfo(billInfo.getBillId(), billInfo);

    }

}

/*
 * $Log: CommonAlarmCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
