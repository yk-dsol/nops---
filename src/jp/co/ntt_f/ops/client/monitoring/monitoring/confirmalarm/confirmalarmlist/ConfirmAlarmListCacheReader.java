package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;

import java.util.ArrayList;
import java.util.Collection;
// CWK2-0088 FC 削除行
//import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AlarmConfirmedEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AsyncEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.StateChangeEventParameters;
// CWK2-0088 FC 削除開始
//import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
//import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
// CWK2-0088 FC 削除終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
// CWK2-0088 FC 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UnconfirmedArmInfo;
//CWK2-0088 FC 削除行
//import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認一覧機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示または非同期警報または状態変化警報または
 *            警報確認または多発マスク解除通知受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/15 CWK2-0045 PT 対応。
 *            2006/06/01 CWK2-0088 FC 対応。
 *            2007/01/09 v2_2-02 変更。
 *            2007/11/03 v3_1-23 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/06/01 原口 雅則 CWK2-0088 FC 対応
 * @author 2007/01/09 方頴慧 v2_2-02 変更
 * @author 2007/11/03 方　頴慧　v3_1-23 変更
 */
final class ConfirmAlarmListCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ConfirmAlarmListCacheReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    ConfirmAlarmListCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから警報確認一覧機能で必要となるデータを取得し、取得した
     *            データを警報確認一覧機能で使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {

        // ビルＩＤを初期化
        String billId = null;

        // パラメータ情報が非同期警報受信通知イベントの場合
        if (readHelper instanceof AsyncEventParameters) {

            billId = ((AsyncEventParameters)readHelper).getBillId();
        // パラメータ情報が状態変化警報受信通知イベントの場合
        } else if (readHelper instanceof StateChangeEventParameters) {

            billId = ((StateChangeEventParameters)readHelper).getBillId();
        // パラメータ情報が警報確認通知イベントの場合
        } else if (readHelper instanceof AlarmConfirmedEventParameters) {

            billId = ((AlarmConfirmedEventParameters)readHelper).getBillId();
        // パラメータ情報が多発マスク解除イベントの場合
        } else if (readHelper instanceof ManyAlrmMskUnLockEventParameters) {

            billId = ((ManyAlrmMskUnLockEventParameters)readHelper).getBillId();
        }

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();

        // ビル情報を格納するリスト
        List billInfoList;

        // 受信通知イベントのパラメータがない場合
        if (readHelper == null) {

            // 全てのビル情報を格納するリストを取得
            billInfoList = this.getBillInfoList();
        } else {

            // ビル情報を格納するリストを初期化
            billInfoList = new ArrayList();
            // 指定されたビルIDに関連するビル情報を取得
            billInfoList.add(this.getBillInfo(billId));
        }

        int billInfoListCount = billInfoList.size();
        for (int i = 0; i < billInfoListCount; i++) {

            BillInfo billInfo = (BillInfo) billInfoList.get(i);
            // ビル情報がnullでない場合
            if (billInfo != null) {

                // ビル情報の未確認警報情報を取得
                UnconfirmedArmInfo unconfirmedArmInfo = billInfo.getUnconfirmedArmInfo();

                // 未確認警報情報に警報が存在しない場合
                if (!unconfirmedArmInfo.isExistsThis()) {

                    // 警報情報は取得しない
                    continue;
                }

                // 警報確認一覧機能で使用する警報情報を生成
                ConfirmAlarmListAlarmInfo confirmAlarmListAlarmInfo = new ConfirmAlarmListAlarmInfo();

                // ビル情報のビルＩＤ
                confirmAlarmListAlarmInfo.setBillId(billInfo.getBillId());
                // ビル情報のブロック支店ＣＤ
                confirmAlarmListAlarmInfo.setSitenCd(billInfo.getSitenCd());
                // ビル情報のブロック支店名称
                confirmAlarmListAlarmInfo.setSitenNm(billInfo.getSitenNm());
                // ビル情報の県域支店ＣＤ
                confirmAlarmListAlarmInfo.setEigyoCd(billInfo.getEigyoCd());
                // ビル情報の県域支店名称
                confirmAlarmListAlarmInfo.setEigyoNm(billInfo.getEigyoNm());
                // ビル情報のサービスセンタＣＤ
                confirmAlarmListAlarmInfo.setScCd(billInfo.getScCd());
                // ビル情報のサービスセンタ名称
                confirmAlarmListAlarmInfo.setScNm(billInfo.getScNm());
                // ビル情報のビルランクＣＤ
                confirmAlarmListAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
                // ビル情報のビルランク記号
                confirmAlarmListAlarmInfo.setBillRk(billInfo.getBillRk());
                // ビル情報のビル名称
                confirmAlarmListAlarmInfo.setBillNm(billInfo.getBillNm());
                // ビル情報のビル読み仮名
                confirmAlarmListAlarmInfo.setBillKnm(billInfo.getBillKnm());
                // ビル情報の監視資産管理会社ＣＤ
                confirmAlarmListAlarmInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
                // ビル情報の監視資産管理会社名称
                confirmAlarmListAlarmInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
                //v2_2-02 削除開始
                // ビル情報の入局状態
                //confirmAlarmListAlarmInfo.setEnterStat(billInfo.getEnterStat());
                // ビル情報の特定作業中フラグ
                //confirmAlarmListAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
                //v2_2-02 削除終了
                //v3_1-23 追加開始
                //ビル情報の確認警報更新フラグ
                confirmAlarmListAlarmInfo.setConfirmUpdFlg(billInfo.getConfirmUpdFlg());
                //対応分類付与警報数
                confirmAlarmListAlarmInfo.setTaiouKindCnt(billInfo.getTaiouKindCnt());
                //v3_1-23 追加終了

                // 未確認警報情報のＳＭＪ（発生）
                confirmAlarmListAlarmInfo.setSmjGenCnt(unconfirmedArmInfo.getSmjGenCnt());
                // 未確認警報情報のＳＭＪ（復旧）
                confirmAlarmListAlarmInfo.setSmjRestCnt(unconfirmedArmInfo.getSmjRestCnt());
                // 未確認警報情報のＭＪ（発生）
                confirmAlarmListAlarmInfo.setMjGenCnt(unconfirmedArmInfo.getMjGenCnt());
                // 未確認警報情報のＭＪ（復旧）
                confirmAlarmListAlarmInfo.setMjRestCnt(unconfirmedArmInfo.getMjRestCnt());
                // 未確認警報情報のＭＮ（発生）
                confirmAlarmListAlarmInfo.setMnGenCnt(unconfirmedArmInfo.getMnGenCnt());
                // 未確認警報情報のＭＮ（復旧）
                confirmAlarmListAlarmInfo.setMnRestCnt(unconfirmedArmInfo.getMnRestCnt());
                // 未確認警報情報のＳＴ（発生）
                confirmAlarmListAlarmInfo.setStGenCnt(unconfirmedArmInfo.getStGenCnt());
                // 未確認警報情報のＳＴ（復旧）
                confirmAlarmListAlarmInfo.setStRestCnt(unconfirmedArmInfo.getStRestCnt());
                // 未確認警報情報の通信異常（発生）
                confirmAlarmListAlarmInfo.setCommtrblGenCnt(unconfirmedArmInfo.getCommtrblGenCnt());
                // 未確認警報情報の通信異常（復旧）
                confirmAlarmListAlarmInfo.setCommtrblRestCnt(unconfirmedArmInfo.getCommtrblRestCnt());
                //v2_2-02 削除開始
                // 未確認警報情報の停電（発生）
                //confirmAlarmListAlarmInfo.setPowerfailGenCnt(unconfirmedArmInfo.getPowerfailGenCnt());
                // 未確認警報情報の停電（復旧）
                //confirmAlarmListAlarmInfo.setPowerfailRestCnt(unconfirmedArmInfo.getPowerfailRestCnt());
                //v2_2-02 削除開始
                // 未確認警報情報の警報発生日時
                // CWK2-0088 FC 修正開始
                //confirmAlarmListAlarmInfo.setUnconfirmAlarmGenDt(
                //        this.getUnconfirmAlarmGenDt(billInfo, unconfirmedArmInfo));
                confirmAlarmListAlarmInfo.setUnconfirmAlarmGenDt(unconfirmedArmInfo.getAlarmGenDt());
                // CWK2-0088 FC 修正終了
                //v2_2-02 追加開始
                //未確認警報情報の色種別
                confirmAlarmListAlarmInfo.setColorCd();
                //未確認警報情報の警報種別
                confirmAlarmListAlarmInfo.setAlarmKindCd();
                //v2_2-02 追加終了
                //v3_1-23 追加開始
                //ＳＭＪ未確認警報情報の警報種別
                confirmAlarmListAlarmInfo.setSmjAlarmStateCd();
                //v3_1-23 追加終了
                // 警報確認一覧機能で使用する警報情報を追加
                bufferAlarmInfoList.add(confirmAlarmListAlarmInfo);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("bufferAlarmInfoList：" + bufferAlarmInfoList);
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 未確認警報情報の警報発生日時を取得します。</p>
     * <p>[詳 細] ＳＭＪ警報が存在する場合は、ＳＭＪ警報のうち最も古い警報発生日時を返します。
     *            ＳＭＪ警報が存在しない場合は、他の警報のうち最も古い警報発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0088 FC 対応により削除。</p>
     * @param billInfo 警報キャッシュビル情報オブジェクト
     * @param unconfirmedArmInfo 警報キャッシュの未確認警報情報オブジェクト
     * @return 警報発生日時
     */
    //private Date getUnconfirmAlarmGenDt(BillInfo billInfo, UnconfirmedArmInfo unconfirmedArmInfo) {
    //
    //    // 警報情報オブジェクトリスト取得
    //    List alarmInfoList = billInfo.getAlarmInfoList();
    //    // 返却用警報発生日時
    //    Date resultDate = null;
    //
    //    // 警報情報オブジェクトリスト件数分処理繰返し
    //    int alarmInfoListSize = alarmInfoList.size();
    //    for (int i = 0; i < alarmInfoListSize; i++) {
    //
    //        // 警報情報オブジェクト取得
    //        AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(i);
    //
    //        // 確認済の場合、読み捨てる
    //        if (alarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED
    //                && alarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED) {
    //            continue;
    //        }
    //
    //        // ＳＭＪ警報が存在する場合は、ＳＭＪ以外の警報を読み捨てる
    //        if (this.isSmj(unconfirmedArmInfo) && alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.SMJ) {
    //            continue;
    //        }
    //
    //        // 確認画面表示フラグ（発生）が"表示する"場合
    //        if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
    //
    //            // 最初に見つかった未確認警報、または保持している警報より古い警報の場合
    //            if (resultDate == null || resultDate.after(alarmInfo.getAlarmGenDt())) {
    //                resultDate = alarmInfo.getAlarmGenDt();
    //            }
    //            continue;
    //        }
    //
    //        // 確認画面表示フラグ（復旧）が"表示する"の場合
    //        if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
    //
    //            // 最初に見つかった未確認警報、または保持している警報より古い警報の場合
    //            if (resultDate == null || resultDate.after(alarmInfo.getAlarmRestDt())) {
    //                resultDate = alarmInfo.getAlarmRestDt();
    //            }
    //            continue;
    //        }
    //    }
    //    // 結果を返却
    //    return resultDate;
    //}

    /**
     * <p>[概 要] ＳＭＪ警報の有／無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0088 FC 対応により削除。</p>
     * @param unconfirmedArmInfo 警報キャッシュの未確認警報情報オブジェクト
     * @return true:ＳＭＪ(発生)ＳＭＪ(復旧)いずれかが存在する false:ＳＭＪ警報が存在しない
     */
    //private boolean isSmj(UnconfirmedArmInfo unconfirmedArmInfo) {
    //
    //    // ＳＭＪ(発生)ＳＭＪ(復旧)いずれかが存在する場合
    //    if (unconfirmedArmInfo.getSmjGenCnt() != 0
    //            || unconfirmedArmInfo.getSmjRestCnt() != 0) {
    //        return true;
    //    }
    //    // ＳＭＪ警報が存在しない場合
    //    return false;
    //}
}

/*
 * $Log: ConfirmAlarmListCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
