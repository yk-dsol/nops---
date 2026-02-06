package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0053FC2 削除開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0053FC2 削除終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//CWK2-0047FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
//CWK2-0047FC2 追加終了
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 初期ロード中ビル警報蓄積管理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/8/7 CWK2-0047FC2 対応。
 *            2006/8/7 CWK2-0053FC2 対応。
 *            2007/1/26 v2_2-18 変更
 *            2007/4/20 CW22-0319 SIバグ修正
 *            2020/12/22 III-V2-2 変更。</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大藪 有理
 * @author 2006/8/7 上間 祐芳 CWK2-0047FC2 メッセージ種別修正
 * @author 2006/8/7 上間 祐芳 CWK2-0053FC2 メッセージ種別修正
 * @author 2007/1/26 山田 直樹 v2_2-18変更
 * @author 2007/4/20 山田 直樹 CW22-0319 SIバグ修正
 * @author 2020/12/22 陳 ろ III-V2-2 変更。
 */
public final class InitLoadBilAlarmAccumulaterManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード中ビル警報蓄積管理クラス";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InitLoadBilAlarmAccumulaterManager.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final InitLoadBilAlarmAccumulaterManager instance = new InitLoadBilAlarmAccumulaterManager();

    /**
     * 端末ごとの初期ロード中ビルを格納するマップです。
     */
    private Map initLoadBilMap = Collections.synchronizedMap(new HashMap());

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private InitLoadBilAlarmAccumulaterManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static InitLoadBilAlarmAccumulaterManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 端末管理IDをキーとして警報蓄積オブジェクトをマップに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId 端末管理ID
     */
    public void put(String clientId) {
        InitLoadBilAlarmAccumulater accumulater = new InitLoadBilAlarmAccumulater();
        initLoadBilMap.put(clientId, accumulater);
    }

    /**
     * <p>[概 要] 端末管理IDをキーとして指定されたビルの警報蓄積を開始します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId 端末管理ID
     * @param bilId ビルID
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void startAccumulate(String clientId, String bilId) throws EscapeBusinessComponentException {

        InitLoadBilAlarmAccumulater accumulater = (InitLoadBilAlarmAccumulater)initLoadBilMap.get(clientId);
        // 初期ロード中に端末が切断された場合は、初期ロードを中止します
        if (accumulater == null) {
            //CWK2-0053FC2 修正開始
//            ErrorLogHelper logHelper = new ErrorLogHelper();
            InformationLogHelper logHelper = new InformationLogHelper();
            if (MHH.isDebug()) {
                MHH.debug("初期ロード対象ビルの警報蓄積開始時、ビル情報取得失敗");
            }
            //CWK2-0053FC2 修正終了

            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LB03003");
            logHelper.setMessageValues(new String[]{clientId});

            logHelper.writeLog();
            throw new EscapeBusinessComponentException();
        }
        accumulater.setBilId(bilId);
        if (MHH.isDebug()) {
            MHH.debug("端末" + clientId + "が監視しているビル" + bilId + "が初期ロード中になりました。");
        }

    }

    /**
     * <p>[概 要] 指定された端末のビルが初期ロード中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] trueを返す場合は、同時に警報の蓄積も行います。</p>
     * @param termBO 端末情報
     * @param alarm 警報電文
     * @return 対象ビルが初期ロード中の場合はtrue、そうでない場合はfalse
     */
    public boolean isInitLoadBil(TerminalBO termBO, AlarmBO alarm) {

        synchronized (initLoadBilMap) {

            String clientId = termBO.getTermId();
            String bilId = alarm.getBillId();
            InitLoadBilAlarmAccumulater accumulater = (InitLoadBilAlarmAccumulater)initLoadBilMap.get(clientId);

            if (bilId.equals(accumulater.getBilId())) {
                accumulater.setTermBO(termBO);
                //CW22-0319 SI変更行
                //accumulater.addAlarm(alarm);
                accumulater.addAlarm((AlarmBO)alarm.clone());
                if (MHH.isDebug()) {
                        MHH.debug("端末" + clientId + "が監視しているビル" + bilId + "は初期ロード中のため警報を蓄積します。");
                }
                return true;
            }
        }
        return false;

    }

    /**
     * <p>[概 要] 指定された端末のビルが初期ロード中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] trueを返す場合は、同時に警報の蓄積も行います。</p>
     * <p>[履 歴] v2_2-18追加</P>
     * @param termBO 端末情報
     * @param alarm 停電警報電文
     * @return 対象ビルが初期ロード中の場合はtrue、そうでない場合はfalse
     */
    public boolean isInitLoadBil(TerminalBO termBO, PowerfailBO alarm) {

        synchronized (initLoadBilMap) {

            String clientId = termBO.getTermId();
            String bilId = alarm.getBillId();
            InitLoadBilAlarmAccumulater accumulater = (InitLoadBilAlarmAccumulater)initLoadBilMap.get(clientId);

            if (bilId.equals(accumulater.getBilId())) {
                accumulater.setTermBO(termBO);
                //CW22-0319 SI変更行
                //accumulater.addAlarm(alarm);
                accumulater.addAlarm((PowerfailBO)alarm.clone());
                if (MHH.isDebug()) {
                        MHH.debug("端末" + clientId + "が監視しているビル" + bilId + "は初期ロード中のため警報を蓄積します。");
                }
                return true;
            }
        }
        return false;

    }

    /**
     * <p>[概 要] 指定された端末のビルが初期ロード中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] trueを返す場合は、同時に警報の蓄積も行います。</p>
     * <p>[履 歴] 2020/12/22 III-V2-2 追加。</p>
     * @param termBO 端末情報
     * @param confirmAlarm 警報消込通知電文
     * @return 対象ビルが初期ロード中の場合はtrue、そうでない場合はfalse
     */
    public boolean isInitLoadBil(TerminalBO termBO, ConfirmAlarmNoticeBO confirmAlarm) {

        synchronized (initLoadBilMap) {

            String clientId = termBO.getTermId();
            String bilId = confirmAlarm.getBillId();
            InitLoadBilAlarmAccumulater accumulater = (InitLoadBilAlarmAccumulater)initLoadBilMap.get(clientId);

            if (bilId.equals(accumulater.getBilId())) {
                accumulater.setTermBO(termBO);
                accumulater.addAlarm((ConfirmAlarmNoticeBO)confirmAlarm.clone());
                if (MHH.isDebug()) {
                        MHH.debug("端末" + clientId + "が監視しているビル" + bilId + "は初期ロード中のため警報消込通知を蓄積します。");
                }
                return true;
            }
        }
        return false;

    }

    /**
     * <p>[概 要] 指定された端末管理IDの警報蓄積を終了します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 蓄積終了と同時に蓄積した警報を端末配信機能のキューに追加します。</p>
     * @param clientId 端末管理ID
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void endAccumulate(String clientId) throws EscapeBusinessComponentException {
        AlarmPublisherManager manager = AlarmPublisherManager.getInstance();

        if (manager.containsKey(clientId)) {
            AlarmPublisherBC bc = manager.getAlarmPublisher(clientId);
            if (bc != null) {
                try {
                    bc.acquire();

                    synchronized (initLoadBilMap) {
                        InitLoadBilAlarmAccumulater accumulater
                            = (InitLoadBilAlarmAccumulater)initLoadBilMap.get(clientId);
                        if (accumulater == null) {
                            // 初期ロード中に端末が切断された場合は、初期ロードを中止します
                            //CWK2-0053FC2 修正開始
//                            ErrorLogHelper logHelper = new ErrorLogHelper();
                            if (MHH.isDebug()) {
                                MHH.debug("初期ロード対象ビルの警報蓄積終了時、ビル情報取得失敗");
                            }
                            InformationLogHelper logHelper = new InformationLogHelper();
                            //CWK2-0053FC2 修正終了

                            logHelper.setExecutorName(FUNCTION_NAME);
                            logHelper.setMessageId("LB03003");
                            logHelper.setMessageValues(new String[]{clientId});

                            logHelper.writeLog();
                            throw new EscapeBusinessComponentException();
                        }
                        List list = accumulater.getAlarmList();
                        TerminalBO termBO = accumulater.getTermBO();
                        BusinessComponentContext context;

                        for (int i = 0; i < list.size(); i++) {

                            context = new BusinessComponentContext();
                            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, list.get(i));
                            context.put(TerminalBO.TERM_INFO, termBO);
                            context.put(AlarmPublisherBC.REQUEST_FUNCTION_ID, AlarmPublisherBC.ALARM_DISPATCHER);
                            bc.setBusinessComponentContext(context);

                            try {
                                bc.action();
                            } catch (EscapeBusinessComponentException escEx) {

                            } catch (BusinessComponentException bizEx) {
                                String executorName = bc.getFunctionName();
                                FatalErrorLogHelper logHelper
                                    = LogUtil.createFatalErrorLogHelper(executorName, null, bizEx);
                                logHelper.writeLog();

                            } catch (Exception ex) {
                                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();

                                String executorName = bc.getFunctionName();
                                logHelper.setExecutorName(executorName);
                                logHelper.setMessageId("LZ00104");
                                logHelper.setException(ex);

                                logHelper.writeLog();
                            }

                        }
                        String bilId = new String(accumulater.getBilId());
                        accumulater.clear();
                        if (MHH.isDebug()) {
                            MHH.debug("端末" + clientId + "が監視しているビル" + bilId + "の初期ロードが終了しました。");
                        }
                    }
                } catch (InterruptedException e) {
                // 端末配信機能をロック解除
                } finally {
                    bc.release();
                }
            } else {
                //CWK2-0047FC2 修正開始
//                ErrorLogHelper logHelper = new ErrorLogHelper();
                InformationLogHelper logHelper = new InformationLogHelper();
                if (MHH.isDebug()) {
                    MHH.debug("初期ロード中ビル警報蓄積管理終了処理時端末配信機能取得失敗");
                }
                //CWK2-0047FC2 修正終了
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LB01002");
                logHelper.setMessageValues(new String[]{clientId});

                logHelper.writeLog();
            }

        }

    }

    /**
     * <p>[概 要] 端末管理IDをキーとする警報蓄積オブジェクトをマップから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId 端末管理ID
     */
    public void remove(String clientId) {
        InitLoadBilAlarmAccumulater accumulater = (InitLoadBilAlarmAccumulater)initLoadBilMap.get(clientId);
        accumulater = null;
        initLoadBilMap.remove(clientId);
    }

    /**
     * <p>[概 要] マップをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {
        initLoadBilMap.clear();
    }

}

/*
 * $Log$
 */
