package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

// CW22-0126SI 追加開始
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CW22-0126SI 追加終了
// CW22-0333SI 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedDeleteFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractPowerfailCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.PowerfailInfo;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;

/**
 * <p>[概 要] 初期ロードビル停電管理電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/06 CW22-0126SIバグ対応</p>
 * <p>[履 歴] 2007/03/30 CW22-0225SIバグ対応</p>
 * <p>[履 歴] 2007/04/12 CW22-0308SIバグ対応</p>
 * <p>[履 歴] 2007/04/24 CW22-0333SIバグ対応</p>
 *            2007/12/13 v3_2-365 変更</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/22 金 鍾煥 初版
 * @author 2007/03/06 金 鍾煥 CW22-0126SIバグ対応
 * @author 2007/03/30 金 鍾煥 CW22-0225SIバグ対応
 * @author 2007/04/12 原口 雅則 CW22-0308SIバグ対応
 * @author 2007/04/24 原口 雅則 CW22-0333SIバグ対応
 * @author 2007/12/13 方 頴慧 v3_2-365 変更
 */
public final class ConfirmPowerfailCacheWriter extends AbstractPowerfailCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmPowerfailCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ConfirmPowerfailCacheWriter.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmPowerfailCacheWriter() {
    }

    /**
     * <p>[概 要] ビル停電管理詳細情報毎の書き込み処理を行います。</p>
     * <p>[詳 細] 初期ロードビル停電管理電文に特化した処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void doWriteProcess(BillInfo billInfo,
            PowerfailDetailBO powerfailDetailBO) {
        // ビル停電管理情報定義
        PowerfailInfo powerfailInfo = null;

        // 警報キャッシュから監視装置IDに該当するビル停電管理情報取得
        powerfailInfo = billInfo.findPowerfailInfoAt(powerfailDetailBO.getKansiId());

        // 発生･復旧識別判定が発生の場合
        if (powerfailDetailBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {

            if (powerfailInfo == null) {
                // 既存のビル停電管理情報が存在しなかった場合(新規警報)

                // ビル停電管理情報オブジェクト生成
                powerfailInfo = new PowerfailInfo();

                // 共通初回ビル停電管理情報警報キャッシュ更新
                writeCommonBillInfo(powerfailInfo, powerfailDetailBO);
                // 共通最新ビル停電管理情報警報キャッシュ更新
                writeCommonPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 発生初回ビル停電管理情報警報キャッシュ更新
                writeGenFirstPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 発生最新ビル停電管理情報警報キャッシュ更新
                writeGenLatestPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 復旧初回ビル停電管理情報警報キャッシュ更新
                writeRestFirstPowerfailInfo(powerfailInfo, powerfailDetailBO);

                // ビル情報のビル停電管理情報リストに格納
                billInfo.getPowerfailInfoList().add(powerfailInfo);
            } else {
                // 既存のビル停電管理情報が存在した場合

                // ビル停電管理情報電文妥当性チェック
                if (powerfailInfo.getFirstGenId() != powerfailDetailBO.getFirstGenId()) {

                    if (MHH.isDebug()) {
                        MHH.debug("ビル停電管理情報電文妥当性チェック。警報キャッシュ：初回発生警報ＩＤと配信：初回発生警報ＩＤが異なります。");
                    }

                    // チェックにひっかかった場合は
                    // 発生初回、発生最新、復旧初回、復旧最新全て更新

                    // 復旧最新ビル停電管理情報警報キャッシュ更新
                    writeRestLatestPowerfailInfo(powerfailInfo, powerfailDetailBO);
                }

                // 警報電文の内容の書き込み
                // 共通最新ビル停電管理情報警報キャッシュ更新
                writeCommonPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 発生初回ビル停電管理情報警報キャッシュ更新
                writeGenFirstPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 発生最新ビル停電管理情報警報キャッシュ更新
                writeGenLatestPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 復旧初回ビル停電管理情報警報キャッシュ更新
                writeRestFirstPowerfailInfo(powerfailInfo, powerfailDetailBO);
            }
        // 発生･復旧識別判定が復旧の場合
        } else if (powerfailDetailBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {

            if (powerfailInfo == null) {
                // 既存のビル停電管理情報が存在しなかった場合(新規警報)

                // ビル停電管理情報オブジェクト生成
                powerfailInfo = new PowerfailInfo();

                // 共通初回ビル停電管理情報警報キャッシュ更新
                writeCommonBillInfo(powerfailInfo, powerfailDetailBO);
                // 共通最新ビル停電管理情報警報キャッシュ更新
                writeCommonPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 発生初回ビル停電管理情報警報キャッシュ更新
                writeGenFirstPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 発生最新ビル停電管理情報警報キャッシュ更新
                writeGenLatestPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 復旧初回ビル停電管理情報警報キャッシュ更新
                writeRestFirstPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 復旧最新ビル停電管理情報警報キャッシュ更新
                writeRestLatestPowerfailInfo(powerfailInfo, powerfailDetailBO);

                // ビル情報の警報情報リストに格納
                billInfo.getPowerfailInfoList().add(powerfailInfo);
            } else {
                // 既存のビル停電管理情報が存在した場合

                // ビル停電管理情報電文妥当性チェック
                if (powerfailInfo.getFirstGenId() != powerfailDetailBO.getFirstGenId()) {

                    if (MHH.isDebug()) {
                        MHH.debug("ビル停電管理情報電文妥当性チェック。警報キャッシュ：初回発生警報ＩＤと配信：初回発生警報ＩＤが異なります。");
                    }

                    // チェックにひっかかった場合は
                    // 発生初回、発生最新、復旧初回、復旧最新全て更新するが、
                    // このケースはチェックに限らず更新している。
                }

                // 警報電文の内容の書き込み
                // 共通最新ビル停電管理情報警報キャッシュ更新
                writeCommonPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 発生初回ビル停電管理情報警報キャッシュ更新
                writeGenFirstPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 発生最新ビル停電管理情報警報キャッシュ更新
                writeGenLatestPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 復旧初回ビル停電管理情報警報キャッシュ更新
                writeRestFirstPowerfailInfo(powerfailInfo, powerfailDetailBO);
                // 復旧最新ビル停電管理情報警報キャッシュ更新
                writeRestLatestPowerfailInfo(powerfailInfo, powerfailDetailBO);
            }
        }
        // 警報確認フラグ同期化処理
        AlarmInfo alarmInfo = billInfo.findAlarmInfoAt(powerfailInfo.getFirstGenId());
        if (alarmInfo != null) {
            // CW22-0225SI 対応開始
            // powerfailInfo.setFirstGenFlg(alarmInfo.getGenConfirmedFlg());
            // powerfailInfo.setFirstRestFlg(alarmInfo.getRestConfirmedFlg());
            if (NullValueConstants.INT_NULL != alarmInfo.getGenConfirmedFlg()) {
                powerfailInfo.setFirstGenFlg(alarmInfo.getGenConfirmedFlg());
            }
            if (NullValueConstants.INT_NULL != alarmInfo.getRestConfirmedFlg()) {
                powerfailInfo.setFirstRestFlg(alarmInfo.getRestConfirmedFlg());
            }
            // CW22-0225SI 対応終了
        }
        alarmInfo = billInfo.findAlarmInfoAt(powerfailInfo.getLatestGenId());
        if (alarmInfo != null) {
            // CW22-0225SI 対応開始
            // powerfailInfo.setLatestGenFlg(alarmInfo.getGenConfirmedFlg());
            // powerfailInfo.setLatestRestFlg(alarmInfo.getRestConfirmedFlg());
            if (NullValueConstants.INT_NULL != alarmInfo.getGenConfirmedFlg()) {
                powerfailInfo.setLatestGenFlg(alarmInfo.getGenConfirmedFlg());
            }
            if (NullValueConstants.INT_NULL != alarmInfo.getRestConfirmedFlg()) {
                powerfailInfo.setLatestRestFlg(alarmInfo.getRestConfirmedFlg());
            }
            // CW22-0225SI 対応終了
        }

        //v3_2-365 追加開始
        // 停電ビル特異情報有無フラグを警報キャッシュのビル停電管理情報に書き込む
        powerfailInfo.setTokuInfoFlg(powerfailDetailBO.getTokuInfoFlg());
        //v3_2-365 追加終了

        // CW22-0126SI 追加開始
        // 未確認警報情報（停電）件数カウント処理
        // CW22-0308SI 修正開始
        //writeUnconfirmedArmInfo(billInfo, powerfailDetailBO);
        writeUnconfirmedArmInfoInitialLoad(billInfo, powerfailDetailBO);
        // CW22-0308SI 修正終了
        // CW22-0126SI 追加終了

        // 発生・復旧フラグ更新処理
        writeGenRestFlg(powerfailInfo);
        // ビル停電管理情報削除処理
        removePowerfailInfo(billInfo, powerfailInfo);
    }

    /**
     * <p>[概 要] 共通最新ビル停電管理情報警報キャッシュ更新</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/04/24 CW22-0333 SI 対応により追加</p>
     * @param powerfailInfo 警報キャッシュのビル情報・ビル停電管理情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void writeCommonPowerfailInfo(PowerfailInfo powerfailInfo, PowerfailDetailBO powerfailDetailBO) {

        // 共通最新ビル停電管理情報警報キャッシュ更新
        super.writeCommonPowerfailInfo(powerfailInfo, powerfailDetailBO);

        // 確認時削除フラグに「削除対象外」を設定
        powerfailInfo.setConfirmedDeleteFlg(ConfirmedDeleteFlgConstants.DELETE_NONE);
    }
}

/*
 * $Log: ConfirmPowerfailCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
