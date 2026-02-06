package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

// III-V2-2 追加行
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// III-V2-2 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.client.monitoring.common.ErrorFrame;
//III-V2-2 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AlarmErasedEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AsyncEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.CommonAlarmEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.InitialLoadEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.KeihoMskChangeEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.StateChangeEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.AlarmTermKindInfoCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.AlarmTermKindCachWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.BillDeleteCasheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.BillDeleteCopyCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.BillLogicDeleteCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.BkupReCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.ConfirmAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.DelBilCopyInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.EngineCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.GenAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.LoadingBuildingEndCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.LoadingBuildingEndCompareCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.ManyAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.StrgbatCacheWriter;
//v2_2-27 追加開始
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//v2_2-27 追加終了
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;
//v2_2-18 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AsyncPowerfailEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.StateChangePowerfailEventParameters;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading.ConfirmPowerfailCacheWriter;
//v2_2-18 追加終了
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
// III-V2-2 追加開始
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeDetailBO;
// III-V2-2 追加終了
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.AlarmTermKindSetupInfoBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.BkupREInfoMessageBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.DeleteBuildingRequestBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngInfoMessageBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBuildingEndBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingEndBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingSmjBillDispBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingStartBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.StrgbatInfoMessageBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.severedestruction.DeleteAlarmRequestBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.updatepublishinginfo.ManyMaskCancelBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.updatepublishinginfo.ManyMaskCancelMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視情報管理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry1.4.1</p>
 * <p>[履 歴] 2006/08/24 CWK2-0087 FC2 対応。</p>
 * <p>[履 歴] 2006/12/25 v2_2-27 変更。</p>
 * <p>[履 歴] 2007/01/22 v2_2-18 変更。</p>
 * <p>[履 歴] 2007/03/20 CW22-0203SI バグ修正。
 *            2007/09/26 v3_1-23 変更。
 *            2020/12/25 III-V2-2 変更。</p>            
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大畑 康一
 * @author 2006/08/24 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/12/25 鄭 林琳 v2_2-27 変更
 * @author 2007/01/22 金 鍾煥 v2_2-18 変更
 * @author 2007/03/20 鄭林琳 CW22-0203SI バグ修正
 * @author 2007/09/26 方頴慧 v3_1-23 変更。
 * @author 2020/12/25 鈴木 蒼也 III-V2-2 変更
 */
public class MonitorInfoManage implements ICsMessageListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "監視情報管理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(MonitorInfoManage.class);

    /**
     * システムエラー時にダイアログに表示するエラーメッセージIDです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステム異常の場合のメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了
    
    // III-V2-2 追加開始
    /**
     * 警報消込通知受信時に電文内容を表示するメッセージIDです。
     */
    private static final String ERASE_ALARM_INFO_LOG = "LA00046";
    // III-V2-2 追加終了

    /**
     * 警報キャッシュマネージャの唯一のインスタンスです。
     */
    private final AlarmCacheManager cacheManager = AlarmCacheManager.getInstance();

    //v2_2-27 追加開始
    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;
    //v2_2-27 追加終了
    //v3_1-23 追加開始
    /**
     * 退避警報格納クラスです。
     */
    private DelBilCopyInfo delBilCopyInfo = new DelBilCopyInfo();
    //v3_1-23 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorInfoManage() {
    }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message サーバから受信したメッセージ
     */
    public void csMessageArrived(ICsMessage message) {
        try {
            // スループットを高める為、受信する頻度の高い電文、警報から処理を記述
            if (message instanceof AlarmBO) {
                // 電文種別で分岐
                switch (((AlarmBO) message).getMessageKind()) {
                    case MessageKindConstants.ALARM:
                        // 非同期警報の場合
                        if (MHH.isDebug()) {
                            MHH.debug("非同期警報受信");
                        }
                        cacheManager.writeCache(new AsyncAlarmCacheWriter(), message);

                        MonitoringScreenManager.getInstance().requestTask(
                                        new FireEventTask(createAsyncEvent(message)));

                        break;

                    case MessageKindConstants.STATUS_CHG:
                        // 非同期状態変化の場合
                        if (MHH.isDebug()) {
                            MHH.debug("非同期状態変化受信");
                        }
                        cacheManager.writeCache(new StateAlarmCacheWriter(), message);

                        // 状態変化イベントを構築し、監視画面管理にイベント処理依頼
                        MonitoringScreenManager.getInstance().requestTask(
                                        new FireEventTask(createStateEvent(message)));

                        break;

                    case MessageKindConstants.ALARM_MASK:
                        // 非同期警報マスク設定の場合
                        if (MHH.isDebug()) {
                            MHH.debug("非同期警報マスク設定警報受信");
                        }
                        cacheManager.writeCache(new AlarmMaskSetCacheWriter(), message);

                        // 警報マスク設定イベントを構築し、監視画面管理にイベント処理依頼
                        MonitoringScreenManager.getInstance().requestTask(
                                        new FireEventTask(createKeihoMskChgEvent(message)));
                        break;

                    case MessageKindConstants.COM_ALARM:
                        // 非同期共有警報の場合
                        if (MHH.isDebug()) {
                            MHH.debug("非同期共有警報受信");
                        }
                        cacheManager.writeCache(new CommonAlarmCacheWriter(), message);

                        // 共有警報イベントを構築し、監視画面管理にイベント処理依頼
                        MonitoringScreenManager.getInstance().requestTask(
                                        new FireEventTask(createCommonAlarmEvent(message)));
                        break;

                    case MessageKindConstants.LOAD_CONFIRM_ALARM:
                        // 初期ロード確認警報の場合
                        if (MHH.isDebug()) {
                            MHH.debug("初期ロード確認警報");
                        }
                        cacheManager.writeCache(new ConfirmAlarmCacheWriter(), message);
                        break;

                    case MessageKindConstants.LOAD_DURING_GEN_ALARM:
                        // 初期ロード発生中警報の場合
                        if (MHH.isDebug()) {
                            MHH.debug("初期ロード発生中警報受信");
                        }
                        cacheManager.writeCache(new GenAlarmCacheWriter(), message);
                        break;

                    case MessageKindConstants.LOAD_MANY_ALARM:
                        // 初期ロード多発警報の場合
                        if (MHH.isDebug()) {
                            MHH.debug("初期ロード多発警報受信");
                        }
                        cacheManager.writeCache(new ManyAlarmCacheWriter(), message);
                        break;

                    case MessageKindConstants.LOAD_STATUS_CHG:
                        // 初期ロード状態変化の場合
                        if (MHH.isDebug()) {
                            MHH.debug("初期ロード状態変化受信");
                        }
                        cacheManager.writeCache(new StateAlarmCacheWriter(), message);
                        break;

                    case MessageKindConstants.LOAD_ALARM_MASK:
                        // 初期ロード警報マスク設定の場合
                        if (MHH.isDebug()) {
                            MHH.debug("初期ロード警報マスク設定警報受信");
                        }
                        cacheManager.writeCache(new AlarmMaskSetCacheWriter(), message);
                        break;

                    case MessageKindConstants.LOAD_COM_ALARM:
                        // 初期ロード共有警報の場合
                        if (MHH.isDebug()) {
                            MHH.debug("初期ロード共有警報受信");
                        }
                        cacheManager.writeCache(new CommonAlarmCacheWriter(), message);
                        break;

                    default:
                        if (MHH.isDebug()) {
                            MHH.debug("不明警報" + message);
                        }
                        return;
                }
            } else if (message instanceof DeleteBuildingRequestBO) {
                // ビル削除要求電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("ビル削除要求電文受信");
                }
                //v3_1-23 追加開始
                //削除ビルをコピーする
                cacheManager.writeCache(new BillDeleteCopyCacheWriter(delBilCopyInfo), message);
                //v3_1-23 追加終了
                // ビル削除判定処理
                if (judgeDeleteBuildingRequest()) {
                    // ビル情報物理削除の場合
                    cacheManager.writeCache(new BillDeleteCasheWriter(), message);
                } else {
                    // ビル情報論理削除の場合
                    cacheManager.writeCache(new BillLogicDeleteCacheWriter(), message);
                }

            } else if (message instanceof InitialLoadingBuildingEndBO) {
                // 初期ロードビル終了電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("初期ロードビル終了電文受信");
                }
                //v3_1-23 変更開始
                //ビル削除判定処理
                //if (!judgeDeleteBuildingRequest()) {
                //    // ビル情報論理削除の場合
                //    cacheManager.writeCache(new LoadingBuildingEndCacheWriter(), message);
                //}
                // ビル情報物理削除の場合は何も処理を行なわない

                // ビル削除判定処理
                if (!judgeDeleteBuildingRequest()) {
                    // ビル情報論理削除の場合
                    cacheManager.writeCache(new LoadingBuildingEndCacheWriter(delBilCopyInfo), message);
                } else {
                    // ビル情報物理削除の場合
                    cacheManager.writeCache(new LoadingBuildingEndCompareCacheWriter(delBilCopyInfo), message);
                }
                //v3_1-23 変更終了

            } else if (message instanceof AlarmTermKindSetupInfoBO) {
                // 警報･端子種別設定情報電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("警報･端子種別設定情報電文受信");
                }
                cacheManager.writeCache(new AlarmTermKindCachWriter(), message);
                // 警報･端子種別設定情報オブジェクトにデータ保持
                cacheManager.readCache(new AlarmTermKindInfoCacheReader(), null);

            } else if (message instanceof EngInfoMessageBO) {
                // エンジン情報電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("エンジン情報電文受信");
                }
                cacheManager.writeCache(new EngineCacheWriter(), message);

            } else if (message instanceof StrgbatInfoMessageBO) {
                // 蓄電池情報電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("蓄電池情報電文受信");
                }
                cacheManager.writeCache(new StrgbatCacheWriter(), message);

            } else if (message instanceof BkupREInfoMessageBO) {
                // 簡易RE情報電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("簡易RE情報電文受信");
                }
                cacheManager.writeCache(new BkupReCacheWriter(), message);

            } else if (message instanceof ManyMaskCancelMessageBO) {
                // 多発警報設定解除電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("多発警報設定解除電文受信");
                }
                cacheManager.writeCache(new ManyAlarmMaskUnLockCacheWriter(), message);

                // 多発マスク解除イベントを構築し、監視画面管理にイベント処理依頼
                fireManyAlarmMaskUnLockEvent(message);

            } else if (message instanceof InitialLoadingStartBO) {
                //v2_2-27 追加開始
                //個別監視フラグを設定します
                this.kansiFlg = ((InitialLoadingStartBO)message).getKansiFlg();
                //v2_2-27 追加開始

                // 初期ロード開始通知電文の場合(現状ではデバッグの為だけのelse if)
                if (MHH.isDebug()) {
                    MHH.debug("初期ロード開始 :" + System.currentTimeMillis());
                }

                //v2_2-18 追加行
                cacheManager.writeCache(new InitialLoadingStartCacheWriter(), message);

            } else if (message instanceof InitialLoadingSmjBillDispBO) {
                // SMJ発生中ビル表示電文
                if (MHH.isDebug()) {
                    MHH.debug("SMJ発生中ビル表示電文受信" + System.currentTimeMillis());
                }

                // 初期ロード情報表示通知イベントを構築し、監視画面管理にイベント処理依頼
                MonitoringScreenManager.getInstance().requestTask(
                                new FireEventTask(
                                        new MonitoringEvent(
                                                this,
                                                MonitoringEvent.INITIAL_LOAD_DISP,
                                                new InitialLoadEventParameters())));
                // 監視画面管理に警報確認詳細画面自動起動処理依頼
                MonitoringScreenManager.getInstance().requestTask(new OpenConfrimAlarmDetailTask());

            } else if (message instanceof InitialLoadingEndBO) {
                // 初期ロード終了通知電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("初期ロード終了 :" + System.currentTimeMillis());
                }

                // 初期ロード情報表示通知イベントを構築し、監視画面管理にイベント処理依頼
                MonitoringScreenManager.getInstance().requestTask(
                                new FireEventTask(
                                        new MonitoringEvent(
                                                this,
                                                MonitoringEvent.INITIAL_LOAD_DISP,
                                                new InitialLoadEventParameters())));
                // 監視画面管理に警報確認詳細画面自動起動処理依頼
                MonitoringScreenManager.getInstance().requestTask(new OpenConfrimAlarmDetailTask());

                // v2_2-18 追加開始
                // 監視画面管理に停電監視画面自動起動処理依頼
                MonitoringScreenManager.getInstance().requestTask(new OpenConfrimPowerfailDetailTask());
                // v2_2-18 追加終了

            } else if (message instanceof DeleteAlarmRequestBO) {
                // 警報削除要求電文の場合 (激甚切り替え、切り戻し処理の際に配信)
                if (MHH.isDebug()) {
                    MHH.debug("警報削除要求電文受信");
                }

                // ビル削除判定処理
                if (judgeDeleteBuildingRequest()) {
                    // ビル情報物理削除の場合
                    cacheManager.writeCache(new AlarmDeleteCacheWriter(), message);
                } else {
                    // ビル情報論理削除の場合
                    cacheManager.writeCache(new AlarmLogicDeleteCacheWriter(), message);
                }

                // 初期ロード情報表示通知イベントを構築し、監視画面管理にイベント処理依頼
                MonitoringScreenManager.getInstance().requestTask(
                                new FireEventTask(
                                        new MonitoringEvent(
                                                this,
                                                MonitoringEvent.INITIAL_LOAD_DISP,
                                                new InitialLoadEventParameters())));
                // 監視画面管理に警報確認詳細画面自動起動処理依頼
                MonitoringScreenManager.getInstance().requestTask(new OpenConfrimAlarmDetailTask());
            //v2_2-18 追加開始
            } else if (message instanceof PowerfailBO) {
                // 電文種別で分岐
                switch (((PowerfailBO) message).getMessageKind()) {
                    case MessageKindConstants.POWERFAIL_ALARM:
                        // 非同期ビル停電管理電文の場合
                        if (MHH.isDebug()) {
                            MHH.debug("非同期ビル停電管理電文受信");
                        }

                        cacheManager.writeCache(new AsyncPowerfailCacheWriter(), message);

                        // 監視管理情報管理に停電監視画面自動起動処理依頼する
                        // 非同期警報イベントを構築し、監視画面管理にイベント処理依頼
                        MonitoringScreenManager.getInstance().requestTask(
                                        new FireEventTask(createPowerfailAsyncEvent(message)));

                        break;

                    case MessageKindConstants.POWERFAIL_STATUS_CHG:
                        // ビル停電管理状態変化電文の場合
                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電管理状態変化電文受信");
                        }
                        cacheManager.writeCache(new StatePowerfailCacheWriter(), message);

                        // 状態変化イベントを構築し、監視画面管理にイベント処理依頼
                        MonitoringScreenManager.getInstance().requestTask(
                                        new FireEventTask(createPowerfailStateEvent(message)));

                        break;

                    case MessageKindConstants.LOAD_POWERFAIL_ALARM:
                        // 停電初期ロード確認警報の場合
                        if (MHH.isDebug()) {
                            MHH.debug("停電初期ロード確認警報");
                        }
                        cacheManager.writeCache(new ConfirmPowerfailCacheWriter(), message);
                        break;

                    default:
                        if (MHH.isDebug()) {
                            MHH.debug("不明警報" + message);
                        }
                    return;
                }
            //v2_2-18 追加終了
            // III-V2-2 追加開始
            } else if (message instanceof ConfirmAlarmNoticeBO) {
                // 警報消込通知の場合
                if (MHH.isDebug()) {
                    MHH.debug("警報消込通知受信");
                }
                MonitoringScreenManager.getInstance().requestTask(
                        new FireEventTask(createEraseAlarmEvent(message)));
            // III-V2-2 追加終了
            } else {
                // 条件に該当しないものは、監視画面では不要な電文
                if (MHH.isDebug()) {
                    MHH.debug("不要電文受信");
                }
                return;
            }

        } catch (Exception ex) {
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            // CWK2-0087 FC2 修正行
            //logHelper.setMessageId(SYSTEM_ERROR_DIALOG);
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(ex);
            logHelper.writeLog();

            // ダイアログ表示
            ErrorFrame.showFrame(FUNCTION_NAME, SYSTEM_ERROR_DIALOG);
        }

    }

    /**
     * <p>[概 要] 非同期警報から非同期イベントを構築し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 電文
     * @return 非同期イベントオブジェクト
     */
    private MonitoringEvent createAsyncEvent(ICsMessage message) {
        // イベントパラメータ生成処理
        AsyncEventParameters params = new AsyncEventParameters();
        AlarmBO alarmBO = (AlarmBO) message;

        // ビルID設定
        params.setBillId(alarmBO.getBillId());
        // 警報情報リスト取得
        List alarmDetailBOList = alarmBO.getDetailList();
        int alarmCount = alarmDetailBOList.size();
        // 警報数で発生警報ID配列定義
        long[] genIds = new long[alarmCount];
        // 発生警報ID設定処理
        for (int i = 0; i < alarmCount; i++) {
            AlarmDetailBO alarmDetailBO = (AlarmDetailBO) alarmDetailBOList.get(i);
            genIds[i] = alarmDetailBO.getGenId();
        }
        params.setGenIdList(genIds);

        // イベントオブジェクト構築
        return new MonitoringEvent(this, MonitoringEvent.ASYNC_ALARM, params);

    }

    /**
     * <p>[概 要] 状態変化警報から状態変化イベントを構築し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 電文
     * @return 非同期状態変化イベントオブジェクト
     */
    private MonitoringEvent createStateEvent(ICsMessage message) {
        // イベントパラメータ生成処理
        StateChangeEventParameters params = new StateChangeEventParameters();
        AlarmBO alarmBO = (AlarmBO) message;

        // ビルID設定
        params.setBillId(alarmBO.getBillId());
        // 警報情報リスト取得
        List alarmDetailBOList = alarmBO.getDetailList();
        int alarmCount = alarmDetailBOList.size();
        // 警報数で発生警報ID配列定義
        long[] genIds = new long[alarmCount];
        // 発生警報ID設定処理
        for (int i = 0; i < alarmCount; i++) {
            StatChgBO statChgBO = (StatChgBO) alarmDetailBOList.get(i);
            genIds[i] = statChgBO.getGenId();
        }
        params.setGenIdList(genIds);

        // イベントオブジェクト構築
        return new MonitoringEvent(this, MonitoringEvent.STATE_CHANGE_ALARM, params);

    }

    /**
     * <p>[概 要] 警報マスク設定警報から警報マスク設定イベントを構築し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 電文
     * @return 非同期警報マスク設定イベントオブジェクト
     */
    private MonitoringEvent createKeihoMskChgEvent(ICsMessage message) {
        // イベントパラメータ生成処理
        KeihoMskChangeEventParameters params = new KeihoMskChangeEventParameters();
        AlarmBO alarmBO = (AlarmBO) message;

        // ビルID設定
        params.setBillId(alarmBO.getBillId());

        // イベントオブジェクト構築
        return new MonitoringEvent(this, MonitoringEvent.KEIHO_MSK_CHANGE, params);

    }

    /**
     * <p>[概 要] 共有警報から共有警報イベントを構築し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 電文
     * @return 共有警報イベントオブジェクト
     */
    private MonitoringEvent createCommonAlarmEvent(ICsMessage message) {
        // イベントパラメータ生成処理
        CommonAlarmEventParameters params = new CommonAlarmEventParameters();
        AlarmBO alarmBO = (AlarmBO) message;

        // ビルID設定
        params.setBillId(alarmBO.getBillId());
        // 警報情報リスト取得
        List alarmDetailBOList = alarmBO.getDetailList();
        int alarmCount = alarmDetailBOList.size();
        // 警報数で発生警報ID配列定義
        long[] genIds = new long[alarmCount];
        // 発生警報ID設定処理
        for (int i = 0; i < alarmCount; i++) {
            CommonAlarmDetailBO commonAlarmDetailBO
                = (CommonAlarmDetailBO) alarmDetailBOList.get(i);
            genIds[i] = commonAlarmDetailBO.getKeihoId();
        }
        params.setGenIdList(genIds);

        // イベントオブジェクト構築
        return new MonitoringEvent(this, MonitoringEvent.COMMON_ALARM, params);

    }

    /**
     * <p>[概 要] 多発警報設定解除情報から多発マスク解除イベントを構築し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 電文
     * @return 多発マスク解除イベントオブジェクト
     */
    private MonitoringEvent createManyAlarmMaskUnLockEvent(Object message) {
        // イベントパラメータ生成処理
        ManyAlrmMskUnLockEventParameters params = new ManyAlrmMskUnLockEventParameters();
        ManyMaskCancelBO manyMaskCancelBO = (ManyMaskCancelBO) message;

        // ビルID設定
        params.setBillId(manyMaskCancelBO.getBillId());
        // 発生警報ID設定
        params.setGenIdList(new long[] {manyMaskCancelBO.getGenId()});

        // イベントオブジェクト構築
        return new MonitoringEvent(this, MonitoringEvent.MASK_OFF, params);
    }

    /**
     * <p>[概 要] 多発警報設定解除通知警報から多発マスク解除イベントを構築し、監視画面管理にイベント処理依頼します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 電文
     */
    private void fireManyAlarmMaskUnLockEvent(IBusinessObject message) {

        // 多発警報設定解除リスト取得
        List manyMaskCancelMessageBoList = ((ManyMaskCancelMessageBO) message).getManyMaskCancelList();
        // 多発警報設定解除リスト件数分処理繰返し
        int boListCnt = manyMaskCancelMessageBoList.size();
        for (int i = 0; i < boListCnt; i++) {
            // 多発マスク解除イベントを構築し、監視画面管理にイベント処理依頼
            MonitoringScreenManager.getInstance().requestTask(
                            new FireEventTask(createManyAlarmMaskUnLockEvent(manyMaskCancelMessageBoList.get(i))));
        }
    }
    
    // III-V2-2 追加開始
    /**
     * <p>[概 要] 警報消込通知から警報消込通知イベントを構築し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 電文
     * @return 警報消込通知イベントオブジェクト
     */
    private MonitoringEvent createEraseAlarmEvent(ICsMessage message) {
        
        ConfirmAlarmNoticeBO bo = (ConfirmAlarmNoticeBO) message;
        
        // 電文内容をログに出力
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(ERASE_ALARM_INFO_LOG);
        String[] param = {bo.getBillId(), String.valueOf(bo.getKeihoCnt()), bo.getKakuninDate()};
        logHelper.setMessageValues(param);
        logHelper.writeLog();
        
        // イベントパラメータ生成
        AlarmErasedEventParameters params = new AlarmErasedEventParameters();
        
        // 詰め替え用リスト
        List detailList = new ArrayList();
        
        // ConfirmAlarmNoticeDetailBOのメンバをConfirmAlarmDetailBOのメンバに設定し
        // 詰め替え用リストに詰め替える
        for (int i = 0;i < bo.getDetailList().size(); i++) {
            ConfirmAlarmDetailBO confirmAlarmDetailBO = new ConfirmAlarmDetailBO();
            ConfirmAlarmNoticeDetailBO confirmAlarmNoticeDetailBO = (ConfirmAlarmNoticeDetailBO)bo.getDetailList().get(i);
            confirmAlarmDetailBO.setAlarmID(confirmAlarmNoticeDetailBO.getAlarmID());
            confirmAlarmDetailBO.setAlarmKindNM(confirmAlarmNoticeDetailBO.getAlarmKindNM());
            confirmAlarmDetailBO.setGenId(confirmAlarmNoticeDetailBO.getGenId());
            confirmAlarmDetailBO.setGenRestFlg(confirmAlarmNoticeDetailBO.getGenRestFlg());
            confirmAlarmDetailBO.setSitenCd(confirmAlarmNoticeDetailBO.getSitenCd());
            confirmAlarmDetailBO.setSotiId(confirmAlarmNoticeDetailBO.getSotiId());
            detailList.add(confirmAlarmDetailBO);
        }

        // イベントパラメータにビルID設定
        params.setBillId(bo.getBillId());
        
        // イベントパラメータに警報確認詳細リストを設定
        params.setDetailList(detailList);
        
        // イベントオブジェクト構築
        return new MonitoringEvent(this, MonitoringEvent.ALARM_ERASED, params);
    }
    // III-V2-2 追加終了

    /**
     * <p>[概 要] ビル削除の判定をします。</p>
     * <p>[詳 細] 初期ロードビル削除の処理がユーザ区分によって異なります。
     *            ビル情報物理削除を行なうか、ビル情報論理削除を行なうかの判定を行ないます。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:物理削除 false:論理削除
     */
    private boolean judgeDeleteBuildingRequest() {

        // 端末共通情報からユーザ区分コード取得
        int userKbnCd = ClientCommonInfo.getInstance().getUserKbnCd();
        switch (userKbnCd) {

            // 災害対策用端末ユーザの場合
            case UserDivCdConstants.RESCUE_TERMINAL_USER:
            // 情報表示端末ユーザの場合
            case UserDivCdConstants.INFO_TERMINAL_USER:
            // お客様監視端末ユーザの場合
            case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER:
            // お客様ユーザの場合
            case UserDivCdConstants.CUSTOMER_USER:
                // 論理削除
                if (MHH.isDebug()) {
                    MHH.debug("ビル情報論理削除【ユーザ区分コード：" + userKbnCd + "】");
                }
                return false;
            //CW22-0203SI 改修開始
            //統制措置端末ユーザ
            case UserDivCdConstants.REGULATION_TERMINAL_USER:
                //基本監視の場合は論理削除する
                if (kansiFlg == KansiFlagConstants.BASIC) {
                    if (MHH.isDebug()) {
                        MHH.debug("ビル情報論理削除【ユーザ区分コード：" + userKbnCd + "】");
                        MHH.debug("ビル情報論理削除【個別監視フラグ：" + kansiFlg + "】");
                    }
                    return false;
                } else {
                    //物理削除
                    if (MHH.isDebug()) {
                        MHH.debug("ビル情報物理削除【ユーザ区分コード：" + userKbnCd + "】");
                        MHH.debug("ビル情報物理削除【個別監視フラグ：" + kansiFlg + "】");
                    }
                    return true;
                }
            //CW22-0203SI 改修終了
            default:
                //v2_2-27 追加開始
                //if (kansiFlg == KansiFlagConstants.BASIC) {
                //        return false;
                //}
                //v2_2-27 追加終了
                //物理削除
                if (MHH.isDebug()) {
                    MHH.debug("ビル情報物理削除【ユーザ区分コード：" + userKbnCd + "】");
                }
                return true;
        }
    }

    /**
     * <p>[概 要] 非同期ビル停電管理電文から非同期イベントを構築し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @param message 非同期ビル停電管理電文
     * @return 非同期ビル停電管理電文受信通知イベントオブジェクト
     */
    private MonitoringEvent createPowerfailAsyncEvent(ICsMessage message) {
        // イベントパラメータ生成処理
        AsyncPowerfailEventParameters params = new AsyncPowerfailEventParameters();
        PowerfailBO powerfailBO = (PowerfailBO) message;

        // ビルID設定
        params.setBillId(powerfailBO.getBillId());

        return new MonitoringEvent(this, MonitoringEvent.ASYNC_POWERFAIL, params);

    }

    /**
     * <p>[概 要] ビル停電管理状態変化電文から状態変化イベントを構築し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @param message ビル停電管理状態変化電文
     * @return ビル停電管理状態変化電文受信通知イベントオブジェクト
     */
    private MonitoringEvent createPowerfailStateEvent(ICsMessage message) {
        // イベントパラメータ生成処理
        StateChangePowerfailEventParameters params = new StateChangePowerfailEventParameters();
        PowerfailBO powerfailBO = (PowerfailBO) message;

        // ビルID設定
        params.setBillId(powerfailBO.getBillId());

        return new MonitoringEvent(this, MonitoringEvent.STATE_CHANGE_POWERFAIL, params);

    }
}

/*
 * $Log$
 */