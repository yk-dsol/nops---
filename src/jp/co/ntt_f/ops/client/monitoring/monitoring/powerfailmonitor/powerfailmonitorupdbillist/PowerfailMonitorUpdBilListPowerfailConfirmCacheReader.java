package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jp.co.ntt_f.ops.client.monitoring.monitoring.base.PowerfailConfirmedEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.PowerfailConfirmedItem;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
// CW22-0126SI 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.PowerfailInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UnconfirmedArmInfo;
// CW22-0126SI 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.common.PowerfailUnconfirmAlarmInfo;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 停電監視更新ビル一覧機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/07 CW22-0126 SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/07 浅野 智博 CW22-0126 SI バグ修正
 */
final class PowerfailMonitorUpdBilListPowerfailConfirmCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorUpdBilListPowerfailConfirmCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    PowerfailMonitorUpdBilListPowerfailConfirmCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから停電監視更新ビル一覧機能で必要となるデータを取得し、取得した
     *            データを停電監視更新ビル一覧機能で使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {

        // 監視業務で使用するイベントのパラメータ情報を取得
        PowerfailConfirmedEventParameters eventParameter = (PowerfailConfirmedEventParameters) readHelper;

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();
        Set billSet = new HashSet();

        PowerfailConfirmedItem[] itemList = eventParameter.getItemList();

        // ビルＩＤの重複を省く
        int itemCount = itemList.length;
        for (int i = 0; i < itemCount; i++) {
            billSet.add(itemList[i].getBillId());
        }
        // ビルＩＤのリスト組み立て
        List billIdList = new ArrayList(billSet);
        int billCount = billIdList.size();

        for (int i = 0; i < billCount; i++) {

            BillInfo billInfo = this.getBillInfo((String) billIdList.get(i));

            // ビル情報がない場合は読み飛ばす
            if (billInfo == null) {
                continue;
            }

            UnconfirmedArmInfo unconfirmedArmInfo = billInfo.getUnconfirmedArmInfo();
            // 未確認停電警報がなければ読み飛ばす
            if (!unconfirmedArmInfo.isPowerfailExists()) {
                continue;
            }

            // ビル情報の停電情報を取得
            List powerfailInfoList = billInfo.getPowerfailInfoList();

            // 停電情報がない場合は読み飛ばす
            if (powerfailInfoList.isEmpty()) {
                continue;
            }

            // 停電監視更新ビル一覧機能で使用する警報情報を生成
            PowerfailMonitorUpdBilListBillInfo powerfailBillInfo =
                new PowerfailMonitorUpdBilListBillInfo();

            // ビル情報のブロック支店ＣＤ
            powerfailBillInfo.setSitenCd(billInfo.getSitenCd());
            // ビル情報の県域支店ＣＤ
            powerfailBillInfo.setEigyoCd(billInfo.getEigyoCd());
            // ビル情報のサービスセンタＣＤ
            powerfailBillInfo.setScCd(billInfo.getScCd());
            // ビル情報のビルＩＤ
            powerfailBillInfo.setBillId(billInfo.getBillId());
            // ビル情報のビルランクＣＤ
            powerfailBillInfo.setBlrankCd(billInfo.getBlrankCd());
            // ビル情報のビルランク記号
            powerfailBillInfo.setBillRk(billInfo.getBillRk());
            // ビル情報のビル名称
            powerfailBillInfo.setBillNm(billInfo.getBillNm());
            // ビル情報のビル読み仮名
            powerfailBillInfo.setBillKnm(billInfo.getBillKnm());
            // ビル情報の資産管理会社ＣＤ
            powerfailBillInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());

            int powerfailInfoListCount = powerfailInfoList.size();
            for (int j = 0; j < powerfailInfoListCount; j++) {

                PowerfailInfo powerfailInfo = (PowerfailInfo) powerfailInfoList.get(j);

                // 停電情報が確認済の場合、読み飛ばす
                if (!powerfailInfo.isUnconfirmed()) {
                    continue;
                }

                // 警報情報を生成
                PowerfailMonitorUpdBilListAlarmInfo powerfailAlarmInfo =
                    new PowerfailMonitorUpdBilListAlarmInfo();

                // 監視装置ＩＤ
                powerfailAlarmInfo.setSotiId(powerfailInfo.getKansiId());
                // 初回発生警報ＩＤ
                powerfailAlarmInfo.setFirstGenId(powerfailInfo.getFirstGenId());
                // 初回発生確認フラグ
                powerfailAlarmInfo.setFirstGenFlg(powerfailInfo.getFirstGenFlg());
                // 初回復旧警報ＩＤ
                powerfailAlarmInfo.setFirstRestId(powerfailInfo.getFirstRestId());
                // 初回復旧確認フラグ
                powerfailAlarmInfo.setFirstRestFlg(powerfailInfo.getFirstRestFlg());
                // 最新発生警報ＩＤ
                powerfailAlarmInfo.setLatestGenId(powerfailInfo.getLatestGenId());
                // 最新発生確認フラグ
                powerfailAlarmInfo.setLatestGenFlg(powerfailInfo.getLatestGenFlg());
                // 最新復旧警報ＩＤ
                powerfailAlarmInfo.setLatestRestId(powerfailInfo.getLatestRestId());
                // 最新復旧確認フラグ
                powerfailAlarmInfo.setLatestRestFlg(powerfailInfo.getLatestRestFlg());

                // CW22-0126SI 追加開始
                // 未確認の停電警報情報のリストを取得する
                List alarmInfoList = billInfo.findUnConfirmedAlarmInfoListAt(powerfailInfo.getKansiId());
                int alarmInfoCount = alarmInfoList.size();
                for (int k = 0; k < alarmInfoCount; k++) {

                    AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(k);

                    // 未確認停電警報情報を生成
                    PowerfailUnconfirmAlarmInfo powerfailUnconfirmAlarmInfo = new PowerfailUnconfirmAlarmInfo();

                    // 発生警報ＩＤ
                    powerfailUnconfirmAlarmInfo.setGenId(alarmInfo.getGenId());
                    // 確認済みフラグ（発生）
                    powerfailUnconfirmAlarmInfo.setGenConfirmedFlg(alarmInfo.getGenConfirmedFlg());
                    // 復旧警報ＩＤ
                    powerfailUnconfirmAlarmInfo.setRestId(alarmInfo.getRestId());
                    // 確認済みフラグ（復旧）
                    powerfailUnconfirmAlarmInfo.setRestConfirmedFlg(alarmInfo.getRestConfirmedFlg());
                    // 発生・復旧識別フラグ
                    powerfailUnconfirmAlarmInfo.setGenRestDisting(alarmInfo.getGenRestDisting());

                    powerfailAlarmInfo.getUnconfirmAlarmInfoList().add(powerfailUnconfirmAlarmInfo);
                }
                // CW22-0126SI 追加終了

                powerfailBillInfo.getPowerfailInfoList().add(powerfailAlarmInfo);

                // ソート用日時
                Date tempSortDate = null;
                if (powerfailInfo.getHanteiHeHuFlg() == GenRestDistingConstants.GENERATING) {
                    tempSortDate = powerfailInfo.getLatestGenDate();
                } else {
                    tempSortDate = powerfailInfo.getLatestRestDate();
                }

                if ((powerfailBillInfo.getSortDate() == null)
                        || powerfailBillInfo.getSortDate().before(tempSortDate)) {
                    powerfailBillInfo.setSortDate(tempSortDate);
                }

                // 発生・復旧識別フラグ
                if ((powerfailBillInfo.getGenRestDisting() == NullValueConstants.INT_NULL)
                        || (powerfailBillInfo.getGenRestDisting() != GenRestDistingConstants.GENERATING)) {
                    powerfailBillInfo.setGenRestDisting(powerfailInfo.getHanteiHeHuFlg());
                }
            }

            bufferAlarmInfoList.add(powerfailBillInfo);
        }

        return bufferAlarmInfoList;
    }
}

/*
 * $Log: PowerfailMonitorUpdBilListPowerfailConfirmCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
