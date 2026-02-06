package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.Timestamp;
import java.util.TimerTask;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
//CWK2-0075SP 追加開始
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipDetailInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipGokiListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.StrgbatNmInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SupplyInfoGetRsltBO;
//CWK2-0075SP 追加終了
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AbstractRegIntMeasDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasManageEndReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasRedispReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasRedispReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] Timer によって繰り返し実行するようスケジュールされるタスクです。 </p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2006/02/23 CWK2-0089 SI3 対応。</p>
 * <p>[履 歴] 2006/03/23 CWK2-0126 PT 対応。</p>
 * <p>[履 歴] 2006/04/18 CWK2-0023 SP 対応。</p>
 * <p>[履 歴] 2006/04/25 CWK2-0075 SP 対応。</p>
 * <p>[履 歴] 2006/08/02 CWK2-0044 PT3 対応。</p>
 * <p>[履 歴] 2006/11/17 CWK2-0016 S後 対応。</p>
 * <p>[履 歴] 2007/10/03 故障管理ID:0000414 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/02/23 伊藤 正顕 CWK2-0089 SI3 JTEST改善
 * @author 2006/03/23 伊藤 正顕 CWK2-0126 PT 故障改修
 * @author 2006/04/18 伊藤 正顕 CWK2-0023 SP 故障改修
 * @author 2006/04/25 伊藤 正顕 CWK2-0075 SP 故障改修
 * @author 2006/08/02 伊藤 正顕 CWK2-0044 PT3 故障改修
 * @author 2006/11/17 野崎 啓史 CWK2-0016 S後 故障対応
 * @author 2007/10/03 野崎 啓史 故障管理ID:0000414 故障対応
 */
public class RegIntMeasDispTimerTask extends TimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDispTimerTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasDispTimerTask.class);

    /**
     * 通信異常（接続異常）の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 通信異常（タイムアウト）の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    protected static final String[] MESSAGE_PARAM = {"端末", "業務サーバ"};

    /**
     * 定間隔計測表示画面です。
     */
    private RegIntMeasDispCL regIntMeasDispCL;

    /**
     * タイマータスクを取り消しフラグです。
     */
    private boolean canceled = false;

    //CWK2-0075SP 追加開始
    /**
     * 資産管理会社リスト情報です。
     */
    ListInfoBO[] asstManageCOListInfoBO = null;

    /**
     * 設置ビル情報です。
     */
    InstBilInfoBO instBilInfoBO = null;

    /**
     * 設備群リスト情報です。
     */
    ListInfoBO[] equipGroupListInfoBO = null;

    /**
     * フロアリスト情報です。
     */
    ListInfoBO[] floorListInfoBO = null;

    //CWK2-0044PT3 削除開始
//    /**
//     * 資産管理会社条件要否です。
//     */
//    boolean neededSisnkai = false;
    //CWK2-0044PT3 削除終了

    /**
     * 収容装置・号器リスト情報（Ｂ系）です。
     */
    ReceptEquipGokiListInfoBO[] receptEquipGokiListInfoBSeriesBO = null;

    /**
     * 収容装置・号器リスト情報（Ｍ系）です。
     */
    ReceptEquipGokiListInfoBO[] receptEquipGokiListInfoMSeriesBO = null;

    /**
     * 収容設備情報（Ｂ系）です。
     */
    ReceptEquipInfoBO[] receptEquipInfoBSeriesGetRsltBO = null;

    /**
     * 収容設備情報（Ｍ系）です。
     */
    ReceptEquipInfoBO[] receptEquipInfoMSeriesGetRsltBO = null;

    /**
     * 収容設備情報（Ｂ系収容なし）です。
     */
    ReceptEquipInfoBO[] receptEquipInfoNoBSeriesGetRsltBO = null;

    /**
     * 供給先情報です。
     */
    SupplyInfoGetRsltBO[] supplyInfoBO = null;

    /**
     * 供給先リスト情報です。
     */
    ListInfoBO[] supplyListInfoBO = null;

    /**
     * 蓄電池名称情報です。
     */
    StrgbatNmInfoBO[] strgbatNmInfoBO = null;

    /**
     * 設備詳細情報です。
     */
    EquipDetailInfoBO[] equipDetailInfoBO = null;

    /**
     * 初回要求フラグです。
     */
    boolean firstReqFlg = true;

    /**
     * データ作成日時です。
     */
    Timestamp dataCreateDate = null;

    /**
     * レコード更新日時です。
     */
    Timestamp recordUpdateDate = null;

    /**
     * ユニット取得日時です。
     */
    Timestamp unitGetDate = null;
    //CWK2-0075SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     */
    RegIntMeasDispTimerTask(RegIntMeasDispCL newRegIntMeasDispCL) {

        regIntMeasDispCL = newRegIntMeasDispCL;
    }

    /**
     * <p>[概 要] このタイマータスクによって実行されるアクションです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public synchronized void run() {

        if (MHH.isDebug()) {
            MHH.debug("タイマータスク開始");
        }
        try {
            this.sendReceive();
        } catch (ClientTimeoutException e) {
            // 通信タイムアウトの場合

            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();

            try {
                // 結果が正常のとき
                regIntMeasDispCL.getLock().acquire();
                regIntMeasDispCL.updateRegIntMeas();
            } catch (InterruptedException e11) {
            } finally {
                regIntMeasDispCL.getLock().release();
            }

            // メッセージを取得
            String message = MessageHandlerUtil.getMessage(
                MESSAGE_ID_CONNECT_TIMEOUT, MESSAGE_PARAM);
            regIntMeasDispCL.setMessageText(message);

        } catch (ConnectException e) {
            // 接続異常の場合

            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();

            try {
                // 結果が正常のとき
                regIntMeasDispCL.getLock().acquire();
                regIntMeasDispCL.updateRegIntMeas();
            } catch (InterruptedException e11) {
            } finally {
                regIntMeasDispCL.getLock().release();
            }

            // メッセージを取得
            String message = MessageHandlerUtil.getMessage(
                MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);
            regIntMeasDispCL.setMessageText(message);

        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            try {
                // 結果が正常のとき
                regIntMeasDispCL.getLock().acquire();
                regIntMeasDispCL.updateRegIntMeas();
            } catch (InterruptedException e11) {
            } finally {
                regIntMeasDispCL.getLock().release();
            }

            // メッセージを取得
            String message = MessageHandlerUtil
                .getMessage(MESSAGE_ID_EXCEPTION);
            regIntMeasDispCL.setMessageText(message);

        }
        if (MHH.isDebug()) {
            MHH.debug("タイマータスク終了");
        }
    }

    /**
     * <p>[概 要] 通信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常終了時は true
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
        ConnectException {

        if (canceled) {
            return true;
        }
        UserInputMemory userInputMemory = regIntMeasDispCL.getUserInputMemory();

        RegIntMeasRedispReqMsgBO regIntMeasRedispReqMsgBO = new RegIntMeasRedispReqMsgBO();

        // 送信元機能ＩＤを設定
        regIntMeasRedispReqMsgBO.setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        regIntMeasRedispReqMsgBO.setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);
        // 電文ＩＤ
        regIntMeasRedispReqMsgBO.setMessageId(RegIntMeasRedispReqMsgBO.MESSAGE_ID);

        // デシジョンポイント７の分岐タイプ
        regIntMeasRedispReqMsgBO.setDesisionType(RegIntMeasRedispReqMsgBO.DESISION_TYPE_P_7);
        // オプション区分
        regIntMeasRedispReqMsgBO.setOptionDiv(userInputMemory.getOptionDiv());

        // 東西識別を設定
        regIntMeasRedispReqMsgBO.setOpcSbtCd(userInputMemory.getOpssbtCd());

        regIntMeasRedispReqMsgBO.setBillId(userInputMemory.getBillId());

        regIntMeasRedispReqMsgBO.setSitenCd(userInputMemory.getSitenCd());

        regIntMeasRedispReqMsgBO.setEigyoCd(userInputMemory.getEigyoCd());

        regIntMeasRedispReqMsgBO.setScCd(userInputMemory.getScCd());

        regIntMeasRedispReqMsgBO.setDivId(userInputMemory.getDivId());

        //CWK2-0023SP 追加開始
        regIntMeasRedispReqMsgBO.setKeisokuValGetFlg(regIntMeasDispCL.isKeisokuValGetFlg());
        //CWK2-0023SP 追加終了

        //CWK2-0075SP 追加開始
        regIntMeasRedispReqMsgBO.setFirstReqFlg(firstReqFlg);

        regIntMeasRedispReqMsgBO.setDataCreateDate(dataCreateDate);

        regIntMeasRedispReqMsgBO.setRecordUpdateDate(recordUpdateDate);

        regIntMeasRedispReqMsgBO.setUnitGetDate(unitGetDate);
        //CWK2-0075SP 追加終了

        if (MHH.isDebug()) {
            MHH
                .debug("定間隔計測再表示要求電文"
                    + String.valueOf(regIntMeasRedispReqMsgBO));
        }
        // 一時パスで送受信
        ICsMessage csMessage = CommunicationClient.getInstance()
            .sendReceiveByTempraryPath(regIntMeasRedispReqMsgBO);
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測再表示応答電文" + String.valueOf(csMessage));
        }
        // 通信中 Object#wait() に入るのでここで #cancel() されている可能性があるので、
        if (canceled) {
            return true;
        }
        //CWK2-0126PT 追加開始
        if (regIntMeasDispCL.getTimerCancelFlg()) {
            return true;
        }
        //CWK2-0126PT 追加終了

        // メッセージIDを判定
        if (csMessage != null
            && RegIntMeasRedispReqMsgBO.MESSAGE_ID.equals(csMessage
                .getMessageId())) {
            // 定間隔計測再表示応答電文を取得
            final RegIntMeasRedispReplyMsgBO regIntMeasRedispReplyMsgBO = (RegIntMeasRedispReplyMsgBO) csMessage;

            //CWK2-0075SP 追加開始
            // 初回要求フラグのクリア
            firstReqFlg = false;

            // 設備変更有無フラグを取得
            boolean equipChangeFlg = regIntMeasRedispReplyMsgBO.isEquipChangeFlg();
            if (equipChangeFlg) {
                // 設備変更有の場合

                // 設備変更情報を保持
                asstManageCOListInfoBO = regIntMeasRedispReplyMsgBO.getAsstManageCOListInfoBO();
                instBilInfoBO = regIntMeasRedispReplyMsgBO.getInstBilInfoBO();
                equipGroupListInfoBO = regIntMeasRedispReplyMsgBO.getEquipGroupListInfoBO();
                floorListInfoBO = regIntMeasRedispReplyMsgBO.getFloorListInfoBO();
                //CWK2-0044PT3 削除開始
                //neededSisnkai = regIntMeasRedispReplyMsgBO.isNeededSisnkai();
                //CWK2-0044PT3 削除終了
                receptEquipGokiListInfoBSeriesBO = regIntMeasRedispReplyMsgBO.getReceptEquipGokiListInfoBSeriesBO();
                receptEquipGokiListInfoMSeriesBO = regIntMeasRedispReplyMsgBO.getReceptEquipGokiListInfoMSeriesBO();
                receptEquipInfoBSeriesGetRsltBO = regIntMeasRedispReplyMsgBO.getReceptEquipInfoBSeriesGetRsltBO();
                receptEquipInfoMSeriesGetRsltBO = regIntMeasRedispReplyMsgBO.getReceptEquipInfoMSeriesGetRsltBO();
                receptEquipInfoNoBSeriesGetRsltBO = regIntMeasRedispReplyMsgBO.getReceptEquipInfoNoBSeriesGetRsltBO();
                supplyInfoBO = regIntMeasRedispReplyMsgBO.getSupplyInfoBO();
                supplyListInfoBO = regIntMeasRedispReplyMsgBO.getSupplyListInfoBO();
                strgbatNmInfoBO = regIntMeasRedispReplyMsgBO.getStrgbatNmInfoBO();
                equipDetailInfoBO = regIntMeasRedispReplyMsgBO.getEquipDetailInfoBO();
                dataCreateDate = regIntMeasRedispReplyMsgBO.getDataCreateDate();
                recordUpdateDate = regIntMeasRedispReplyMsgBO.getRecordUpdateDate();
                unitGetDate = regIntMeasRedispReplyMsgBO.getUnitGetDate();

            } else {
                // 設備変更無の場合

                // CWK2-0016S後 追加開始
                if (regIntMeasRedispReplyMsgBO.getInstBilInfoBO() != null) {
                    instBilInfoBO.setEquipComp(regIntMeasRedispReplyMsgBO.getInstBilInfoBO().isEquipComp());
                }
                // CWK2-0016S後 追加終了

                // 応答電文を設備変更情報にて編集
                regIntMeasRedispReplyMsgBO.setAsstManageCOListInfoBO(asstManageCOListInfoBO);
                regIntMeasRedispReplyMsgBO.setInstBilInfoBO(instBilInfoBO);
                regIntMeasRedispReplyMsgBO.setEquipGroupListInfoBO(equipGroupListInfoBO);
                regIntMeasRedispReplyMsgBO.setFloorListInfoBO(floorListInfoBO);
                //CWK2-0044PT3 削除開始
                //regIntMeasRedispReplyMsgBO.setNeededSisnkai(neededSisnkai);
                //CWK2-0044PT3 削除終了
                regIntMeasRedispReplyMsgBO.setReceptEquipGokiListInfoBSeriesBO(receptEquipGokiListInfoBSeriesBO);
                regIntMeasRedispReplyMsgBO.setReceptEquipGokiListInfoMSeriesBO(receptEquipGokiListInfoMSeriesBO);
                regIntMeasRedispReplyMsgBO.setReceptEquipInfoBSeriesGetRsltBO(receptEquipInfoBSeriesGetRsltBO);
                regIntMeasRedispReplyMsgBO.setReceptEquipInfoMSeriesGetRsltBO(receptEquipInfoMSeriesGetRsltBO);
                regIntMeasRedispReplyMsgBO.setReceptEquipInfoNoBSeriesGetRsltBO(receptEquipInfoNoBSeriesGetRsltBO);
                regIntMeasRedispReplyMsgBO.setSupplyInfoBO(supplyInfoBO);
                regIntMeasRedispReplyMsgBO.setSupplyListInfoBO(supplyListInfoBO);
                regIntMeasRedispReplyMsgBO.setStrgbatNmInfoBO(strgbatNmInfoBO);
                regIntMeasRedispReplyMsgBO.setEquipDetailInfoBO(equipDetailInfoBO);
                regIntMeasRedispReplyMsgBO.setDataCreateDate(dataCreateDate);
                regIntMeasRedispReplyMsgBO.setRecordUpdateDate(recordUpdateDate);
                regIntMeasRedispReplyMsgBO.setUnitGetDate(unitGetDate);
            }

            if (MHH.isDebug()) {
                MHH.debug("データ作成日時：" + dataCreateDate);
                MHH.debug("レコード更新日時：" + recordUpdateDate);
                MHH.debug("ユニット取得日時：" + unitGetDate);
            }
            //CWK2-0075SP 追加終了

            if (regIntMeasRedispReplyMsgBO.isProcessResultNormal()) {
                try {
                    // 結果が正常のとき
                    regIntMeasDispCL.getLock().acquire();
                    regIntMeasDispCL
                        .updateByDoubleBuffering(regIntMeasRedispReplyMsgBO);
                } catch (InterruptedException e) {
                } finally {
                    regIntMeasDispCL.getLock().release();
                }
                return true;
            } else if (IReceptEquipInfoGetRsltBO.PROCESS_RESULT_NO_BILL
                .equals(regIntMeasRedispReplyMsgBO.getProcessResult())) {
                // 処理結果が“ビルなし”の場合

                if (!canceled) {
                    SwingUtilities.invokeLater(new Runnable() {

                        public void run() {

                            // ヘッダボタンの活性化制御
                            regIntMeasDispCL.setEnabledHeaderButtons(false);
                            // 設備状態比較ボタンの活性化制御
                            regIntMeasDispCL
                                .setEnabledEquipmentStateComparison(false);
                            // 設置ビル情報
                            InstBilInfoBO instBilInfo = regIntMeasRedispReplyMsgBO
                                .getInstBilInfoBO();
                            // 画面タイトルを ["定間隔計測表示" + "　" + ビル名称] に設定
                            regIntMeasDispCL
                                .setTitle(RegIntMeasDispCL.FUNCTION_NAME + "　"
                                    + instBilInfo.getBillNm());
                            // 画面ビルパネルを更新
                            regIntMeasDispCL.updateBillInfo(instBilInfo);
                            regIntMeasDispCL.updateRegIntMeas(
                                regIntMeasRedispReplyMsgBO, true);
                            regIntMeasDispCL
                                .setMessageText(regIntMeasRedispReplyMsgBO
                                    .getDialogMessage());
                        }
                    });

                    // タイマーをキャンセル
                    //CWK2-0126PT 追加開始
                    regIntMeasDispCL.setTimerCancelFlg(true);
                    //CWK2-0126PT 追加終了
                    regIntMeasDispCL.cancelTimer();
                    // ユーザ入力情報をクリア
                    regIntMeasDispCL.setUserInputMemory(null);
                }
                return false;
            } else if (IReceptEquipInfoGetRsltBO.PROCESS_RESULT_NO_EQUIP
                .equals(regIntMeasRedispReplyMsgBO.getProcessResult())) {
                // 処理結果が“設備なし”の場合

                try {
                    // 結果が正常のとき
                    regIntMeasDispCL.getLock().acquire();
                    regIntMeasDispCL
                        .updateByDoubleBuffering(regIntMeasRedispReplyMsgBO);
                } catch (InterruptedException e) {
                } finally {
                    regIntMeasDispCL.getLock().release();
                }
                return false;
            } else {
                // 結果が上記以外のとき
                try {
                    // 結果が正常のとき
                    regIntMeasDispCL.getLock().acquire();
                    regIntMeasDispCL.updateRegIntMeas();
                } catch (InterruptedException e) {
                } finally {
                    regIntMeasDispCL.getLock().release();
                }

                // メッセージを取得
                regIntMeasDispCL.setMessageText(regIntMeasRedispReplyMsgBO
                    .getDialogMessage());

                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                + csMessage.getMessageId() + "]");
        }
    }

    /**
     * <p>[概 要] このタイマータスクを取り消します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュールされている 1 回以上実行されない場合に true そうでない場合は false
     */
    public synchronized boolean cancel() {

        boolean result = false;
        if (!canceled) {
            result = super.cancel();
            canceled = true;

            try {
                // 定間隔計測終了要求はこのメソッドでのみ行う。
                // RegIntMeasDispTimerTask を synchronized し
                // ビル検索、バーコード検索、入力履歴、閉じるボタン、タイマタスクのビルなしの場合の
                // それぞれの定間隔計測終了要求の Thread 同期を確保する。

                RegIntMeasManageEndReqMsgBO regIntMeasManageEndReqMsgBO = new RegIntMeasManageEndReqMsgBO();

                // 電文ＩＤの設定
                regIntMeasManageEndReqMsgBO
                    .setMessageId(AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID);

                // 送信元機能ＩＤの設定
                regIntMeasManageEndReqMsgBO
                    .setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);

                // 送信元機能名の設定
                regIntMeasManageEndReqMsgBO
                    .setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);

                // 分岐タイプ（閉じるボタン押下処理）の設定
                regIntMeasManageEndReqMsgBO
                    .setDesisionType(AbstractRegIntMeasDispReqMsgBO.DESISION_TYPE_P_9);
                //  画面ＩＤ＋枝番（６桁）の設定
                regIntMeasManageEndReqMsgBO.setGamenId(regIntMeasDispCL
                    .getGamenId());

                // 保守ＷＥＢ識別フラグの設定（OFF）
                regIntMeasManageEndReqMsgBO
                    .setHwebFlg(HWebFlgConstants.FLAG_OFF);

                ClientCommonInfo clientCommonInfo = ClientCommonInfo
                .getInstance();
                // 故障管理ID:0000414 削除開始
                //try {
                //    int connOpcKbn = Integer.parseInt(clientCommonInfo
                //        .getConnOpcKbn());
                //    // 東西識別の設定
                //    regIntMeasManageEndReqMsgBO.setOpcSbtCd(connOpcKbn);
                //} catch (NumberFormatException e) {
                //    throw new ConnectException("connOpcKbn is not number ["
                //        + clientCommonInfo.getConnOpcKbn() + "]");
                //} catch (NullPointerException e) {
                //    throw new ConnectException("nconnOpcKbn is null");
                //}
                // 故障管理ID:0000414 削除終了

                InstBilInfoBO instBilInfo = regIntMeasDispCL.getInstBilInfoBO();

                // 故障管理ID:0000414 追加行
                regIntMeasManageEndReqMsgBO.setOpcSbtCd(instBilInfo.getOpssbtCd());

                // ユーザ区分名称に端末共通情報・端末種別名称を設定
                regIntMeasManageEndReqMsgBO.setUserkbnNm(clientCommonInfo
                    .getTermKindName());
                // ブロック支店ＣＤに画面に表示しているビルのブロック支店ＣＤを設定
                regIntMeasManageEndReqMsgBO
                    .setSitenCd(instBilInfo.getSitenCd());
                // 県域支店ＣＤに画面に表示しているビルの県域支店ＣＤを設定
                regIntMeasManageEndReqMsgBO
                    .setEigyoCd(instBilInfo.getEigyoCd());
                // サービスセンタＣＤに画面に表示しているビルのサービスセンタＣＤを設定
                regIntMeasManageEndReqMsgBO.setScCd(instBilInfo.getScCd());
                // ビルＩＤに画面に表示しているビルの・ビルＩＤを設定
                regIntMeasManageEndReqMsgBO.setBillId(instBilInfo.getBillId());
                // ビル名称に画面に表示しているビルのビル名称を設定
                regIntMeasManageEndReqMsgBO.setBillNm(instBilInfo.getBillNm());
                // 資産管理会社ＣＤ（ビル）に画面に表示しているビルの資産管理会社ＣＤを設定
                regIntMeasManageEndReqMsgBO.setSisnkaiBiCd(instBilInfo
                    .getSisnkaiCd());
                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測終了要求電文"
                        + String.valueOf(regIntMeasManageEndReqMsgBO));
                }

                // 非常中パスの同期処理
                ICsMessage csMessage = CommunicationClient.getInstance()
                    .sendReceiveByTempraryPath(regIntMeasManageEndReqMsgBO);

                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測終了応答電文" + String.valueOf(csMessage));
                }

            //CWK2-0089 SI3 修正開始
            //} catch (Exception e) {
            //}
            } catch (ClientTimeoutException e) {
                // 通信タイムアウトの場合

                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(MESSAGE_ID_CONNECT_TIMEOUT);
                logHelper.setMessageValues(MESSAGE_PARAM);
                logHelper.setException(e);
                logHelper.writeLog();

            } catch (ConnectException e) {
                // 接続異常の場合

                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(MESSAGE_ID_CONNECT_EXCEPTION);
                logHelper.setMessageValues(MESSAGE_PARAM);
                logHelper.setException(e);
                logHelper.writeLog();
            }
            //CWK2-0089 SI3 修正終了
        }
        return result;
    }
}

/*
 * $Log: RegIntMeasDispTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */