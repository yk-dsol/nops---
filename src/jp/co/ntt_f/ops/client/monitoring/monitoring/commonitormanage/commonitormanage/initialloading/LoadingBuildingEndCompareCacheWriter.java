package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;


import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmAlmUpdFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBuildingEndBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 初期ロードビル終了電文比較のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 監視端末ユーザの場合に使用します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 初版。
 *            2008/03/03 CW31-0311SI 修正</p>
 * <p>Copyright(c)2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 方 頴慧 v3_1-23 初版
 * @author 2008/03/03 方 頴慧 CW31-0311SI 修正
 */
public final class LoadingBuildingEndCompareCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LoadingBuildingEndCompareCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(LoadingBuildingEndCompareCacheWriter.class);

    /**
     * 退避警報情報です。
     */
    private DelBilCopyInfo newDelBilCopyInfo = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param delBilCopyInfo  退避警報
     */
    public LoadingBuildingEndCompareCacheWriter(DelBilCopyInfo delBilCopyInfo) {
        newDelBilCopyInfo = delBilCopyInfo;
    }

    /**
     * <p>[概 要] 警報キャッシュのビル情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // 初期ロードビル終了電文にキャスト
        InitialLoadingBuildingEndBO billBO = (InitialLoadingBuildingEndBO) writeHelper;

        // 初期ロード終了対象ビルID格納リスト取得
        List endBuildingList = billBO.getEndBuildingList();

        // 対象ビル数取得
        int billCount = endBuildingList.size();

        for (int i = 0; i < billCount; i++) {

            // マップに格納されたビル情報取得
            BillInfo billInfo = getBillInfo((String) endBuildingList.get(i));
            if (billInfo == null) {
                // ビル情報が存在しない場合
                if (MHH.isDebug()) {
                   MHH.debug("初期ロードビル終了電文ビルＩＤ：" + (String) endBuildingList.get(i) + "は存在しません。");
                }
                continue;
            }
            //新規配信、再配信フラグを設定
            int compareFlag = judgeDeleteBill(billInfo);

            // 警報情報リスト取得
            List alarmInfoList = billInfo.getAlarmInfoList();
            // 警報情報リスト件数分処理繰返し
            for (int j = alarmInfoList.size() - 1; j >= 0; j--) {
                // 警報情報取得
                AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);
                //警報比較処理
                if (compareFlag == 2) {
                    //再配信ビルの警報比較する場合
                    doCompareAlarm(alarmInfo, billInfo);
                } else if (compareFlag == 1) {
                    //新規配信ビル場合
                    doCompare2Alarm(alarmInfo, billInfo);
                }
                // ビル更新フラグ「１」設定済み場合、比較処理終了
                if (billInfo.getConfirmUpdFlg() == ConfirmAlmUpdFlgConstants.UPDATE_FLG) {
                    break;
                }
            }
            if (compareFlag == 2) {
                //初期ロード前後ビル差分を比較処理
                doCompareBillComUpFlg(billInfo);
            }
        }
        //退避情報破棄
        newDelBilCopyInfo.setCopyInfoClear();

    }
    /**
     * <p>[概 要] 警報キャッシュから初期ロード終了ビルが新規配信ビルかを判定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @return 0:非削除対象 1:新規警報 2:削除対象と警報比較
     */
    private int judgeDeleteBill(BillInfo billInfo) {

        //削除対象ビルID取得
        String delBillId = newDelBilCopyInfo.getBillDeleteId();

        if (delBillId != null) {
            //削除対象ビル場合
            if (billInfo.getBillId().equals(delBillId)) {
                if (newDelBilCopyInfo.getBillDeleteCopyInfo() == null) {
                    //新規配信ビル
                    return 1;
                } else {
                    //再配信ビル
                    return 2;
                }
            }
        }
        //引数が不正の場合
        return 0;
    }

    /**
     * <p>[概 要] 初期ロードビル終了電文警報比較処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     *
     */
    private void doCompareAlarm(AlarmInfo alarmInfo, BillInfo billInfo) {
        // 警報種別が停電以外場合
        if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE) {
            // 警報情報リスト取得
            AlarmInfo delAlarmInfo = (newDelBilCopyInfo.getBillDeleteCopyInfo()).findAlarmInfoAt(alarmInfo.getGenId());
            if (delAlarmInfo != null) {
                // 該当発生警報非表示→表示
                if (delAlarmInfo.getGenConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES) {
                    if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                        // ビル確認警報更新フラグ1に設定する
                        billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                    }
                }
                // 該当復旧警報非表示→表示
                if (delAlarmInfo.getRestConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES) {
                    if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                        // ビル確認警報更新フラグ1に設定する
                        billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                    }
                }
            } else {
                // CW31-0311SI 修正開始
                // 新警報を発生ビル確認警報更新フラグ1に設定する
                //billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                if (MHH.isDebug()) {
                    MHH.debug("退避ビルの警報がない場合,警報確認表示フラグによって判定する");
                }
                if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES
                        || alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                    // 警報確認表示フラグが「１：表示」場合、ビル確認警報更新フラグ「１：更新有り」に設定する
                    billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
                }
                // CW31-0311SI 修正終了
            }
        }
    }

    /**
     * <p>[概 要] 初期ロードビル終了電文警報比較判定処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     *
     */
    private void doCompare2Alarm(AlarmInfo alarmInfo, BillInfo billInfo) {
        // 警報種別が停電以外場合
        if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE) {
            //最新警報キャッシュの発生、復旧確認画面表示フラグ１場合
            if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES
                    || alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                //ビルの確認警報更新フラグ１：更新有を設定
                billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.UPDATE_FLG);
            }
        }
    }

    /**
     * <p>[概 要] 初期ロード終了電文更新比較処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     */
    private void doCompareBillComUpFlg(BillInfo billInfo) {
        //ビル情報の確認更新フラグ：0場合
        if (billInfo.getConfirmUpdFlg() == ConfirmAlmUpdFlgConstants.INIT_FLG) {
            //削除前ビル情報を取得
            BillInfo delBillInfo = newDelBilCopyInfo.getBillDeleteCopyInfo();
            if (delBillInfo != null) {
                //新た警報に書き戻す
                billInfo.setConfirmUpdFlg(delBillInfo.getConfirmUpdFlg());
            }
        }
    }
}

/*
 * $Log: LoadingBuildingEndCompareCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
