package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
//CWK2-0088 FC 削除行
//import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
//CWK2-0088 FC 削除開始
//import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
//import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
//CWK2-0088 FC 削除終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCP;
//v2_2-2 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist.ConfirmAlarmListAlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist.ConfirmAlarmListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist.ConfirmAlarmListComparator;
//v2_2-2 追加終了
//CWK2-0088 FC 削除行
//import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;

/**
 * <p>[概 要] 警報確認詳細画面に自動表示しなければいけない警報を持つビル情報を検索し取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/15 CWK2-0045 PT 対応。
 *            2006/06/01 CWK2-0088 FC 対応。
 *            2007/01/24 v2_2-02 変更。
 *            2007/02/24 v2_2-18 変更。
 *            2007/11/02 v3_1-23 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/06/01 原口 雅則 CWK2-0088 FC 対応
 * @author 2007/01/24 李 可 v2_2-02 変更
 * @author 2007/02/24 中嶋 善夫 v2_2-18 変更
 * @author 2007/11/02 方　頴慧　v3_1-23 変更
 */

final class ConfirmAlarmDispCacheReader extends AbstractAlarmCacheReader {
   
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDispCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */

    ConfirmAlarmDispCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 全警報の中から警報確認詳細画面に表示しなければいけない警報を持つ
     *            ビル情報を優先順位に従って検索し返します。
     *            ビル情報は警報確認詳細画面のクラス間パラメータに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報確認詳細画面のクラス間パラメータを1件のみ格納したリスト 表示するビルが無い場合はサイズ0のリスト
     */
    public Collection readCache(Object readHelper) {

        // 警報確認詳細画面クラス間パラメータ
        ConfirmAlarmDetailCP cp = null;

        // 全ビル情報のリストを取得
        List billInfoList = getBillInfoList();
        List bufferAlarmInfoList = new ArrayList();

        // ビル情報の件数分ループ
        int billListCount = billInfoList.size();
        for (int i = 0; i < billListCount; i++) {

            // ビル情報取得
            BillInfo billInfo = (BillInfo) billInfoList.get(i);
            // 未確認警報情報取得
            UnconfirmedArmInfo unconfirmedArmInfo = billInfo.getUnconfirmedArmInfo();
            // 未確認警報がないビルは対象外
            if (!unconfirmedArmInfo.isExistsThis()) {
                continue;
            }
            //v2_2-2 変更開始
            // 起動順位を決定するために警報情報を生成
            //ConfirmAlarmDispAlarmInfo alarmInfo = new ConfirmAlarmDispAlarmInfo();
            // ビル情報を設定
            //alarmInfo.setBillInfo(billInfo);
            // 未確認警報情報の警報発生日時を取得し設定
            // CWK2-0088 FC 修正開始
            //alarmInfo.setAlarmGenDt(getUnconfirmAlarmGenDt(billInfo, unconfirmedArmInfo));
            //alarmInfo.setAlarmGenDt(unconfirmedArmInfo.getAlarmGenDt());
            // CWK2-0088 FC 修正終了
            //bufferAlarmInfoList.add(alarmInfo);
            ConfirmAlarmListAlarmInfo confirmAlarmListAlarmInfo = new ConfirmAlarmListAlarmInfo();

            // ビル情報のビルＩＤ
            confirmAlarmListAlarmInfo.setBillId(billInfo.getBillId());
            // ビル情報のビルランクＣＤ
            confirmAlarmListAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
            // ビル情報のビルランク記号
            confirmAlarmListAlarmInfo.setBillRk(billInfo.getBillRk());
            // ビル情報のビル名称
            confirmAlarmListAlarmInfo.setBillNm(billInfo.getBillNm());
            // ビル情報のビル読み仮名
            confirmAlarmListAlarmInfo.setBillKnm(billInfo.getBillKnm());
            //v3_1-23 追加開始
            //ビル情報の確認警報更新フラグ
            confirmAlarmListAlarmInfo.setConfirmUpdFlg(billInfo.getConfirmUpdFlg());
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
            //v2_2-18 削除開始
            //// 未確認警報情報の停電（発生）
            //confirmAlarmListAlarmInfo.setPowerfailGenCnt(unconfirmedArmInfo.getPowerfailGenCnt());
            //// 未確認警報情報の停電（復旧）
            //confirmAlarmListAlarmInfo.setPowerfailRestCnt(unconfirmedArmInfo.getPowerfailRestCnt());
            //v2_2-18 削除終了
            // 未確認警報情報の警報発生日時
            confirmAlarmListAlarmInfo.setUnconfirmAlarmGenDt(unconfirmedArmInfo.getAlarmGenDt());
            //v3_1-23 追加開始
            //未確認警報情報の色種別
            confirmAlarmListAlarmInfo.setColorCd();
            //ＳＭＪ未確認警報情報の警報種別
            confirmAlarmListAlarmInfo.setSmjAlarmStateCd();
            //v3_1-23 追加終了
            //未確認警報情報の警報種別
            confirmAlarmListAlarmInfo.setAlarmKindCd();
            // 警報確認一覧機能で使用する警報情報を追加
            bufferAlarmInfoList.add(confirmAlarmListAlarmInfo);
            //v2_2-2 変更終了
        }
        if (bufferAlarmInfoList.size() != 0) {
            //v2_2-2 変更開始
            //Collections.sort(bufferAlarmInfoList, new ConfirmAlarmDispComparator());
            //cp = new ConfirmAlarmDetailCP();
            //cp = setConfirmAlarmDetailCP(
            //        ((ConfirmAlarmDispAlarmInfo) bufferAlarmInfoList.get(0)).getBillInfo(), cp);
            //v3_1-23 変更開始
            //final boolean[] priorityOrder = new boolean[]{true, true, true, true};
            final boolean[] priorityOrder = new boolean[]{true, true, true, true, true};
            //v3_1-23 変更終了
            Collections.sort(bufferAlarmInfoList,
                    new ConfirmAlarmListComparator(ConfirmAlarmListCL.getInstance().getPriorityCode(), priorityOrder));
            cp = new ConfirmAlarmDetailCP();
            String firstBillId = ((ConfirmAlarmListAlarmInfo)bufferAlarmInfoList.get(0)).getBillId();
            for (int loopCounter = 0; loopCounter < billInfoList.size(); loopCounter++) {
                if ((((BillInfo) billInfoList.get(loopCounter)).getBillId()).equals(firstBillId)) {
                    cp = setConfirmAlarmDetailCP((BillInfo)billInfoList.get(loopCounter), cp);
                    break;
                }
            }
            //v2_2-2 変更終了
        }
        List rtnList = new ArrayList(1);
        if (cp != null) {
            rtnList.add(cp);
        }
        return rtnList;
    }

    /**
     * <p>[概 要] 未確認警報情報の警報発生日時を取得します。</p>
     * <p>[詳 細] ＳＭＪ警報が存在する場合は、ＳＭＪ警報のうち最も古い警報発生日時を返します。
     *            ＳＭＪ警報が存在しない場合は、他の警報のうち最も古い警報発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0088 FC 対応により削除。</p>
     * @param billInfo ビル情報
     * @param unconfirmedArmInfo 未確認警報情報
     * @return 警報発生日時
     */
    //private Date getUnconfirmAlarmGenDt(BillInfo billInfo,
    //        UnconfirmedArmInfo unconfirmedArmInfo) {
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
    //        // ＳＭＪ警報が存在する場合は、ＳＭＪ以外の警報を読み捨てる
    //        if (isSmj(unconfirmedArmInfo) && alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.SMJ) {
    //            continue;
    //        }
    //
    //        // 確認済の場合、読み捨てる
    //        if (alarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED
    //                && alarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED) {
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
    //    if (unconfirmedArmInfo.getSmjGenCnt() > 0
    //            || unconfirmedArmInfo.getSmjRestCnt() > 0) {
    //        return true;
    //    }
    //    // ＳＭＪ警報が存在しない場合
    //    return false;
    //}

    /**
     * <p>[概 要] 警報確認詳細画面間パラメータの各項目に値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo ビル情報
     * @param cp 警報確認詳細画面間パラメータ
     * @return 警報確認詳細画面間パラメータ
     */
    private ConfirmAlarmDetailCP setConfirmAlarmDetailCP(
            BillInfo billInfo, ConfirmAlarmDetailCP cp) {
        // ビル情報のブロック支店CD設定
        cp.setA010200blockBranchCd(billInfo.getSitenCd());
        // ビル情報の県域支店CDを設定
        cp.setA010200kenikiBranchCd(billInfo.getEigyoCd());
        // ビル情報のサービスセンタCDを設定
        cp.setA010200scCd(billInfo.getScCd());
        // ビル情報のビルIDを設定
        cp.setA010200bilId(billInfo.getBillId());
        // 東西OPC識別CD設定
        cp.setA010200eandwOpcDistingCd(
                CommonOpcInfoMap.getInstance().getOpssbtCd(billInfo.getSitenCd()));

        return cp;
    }
}

/*
 * $Log: ConfirmAlarmDispCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
