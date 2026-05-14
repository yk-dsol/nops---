package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
// CWK2-0225 PT 追加行
import java.util.Iterator;
import java.util.List;
// CWK2-0225 PT 追加行
import java.util.TreeMap;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
// CWK2-0225 PT 削除行
//import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0225 PT 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.common.OpcDefaultSort;
import jp.co.ntt_f.ops.client.monitoring.common.OpcSortParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractFrameInitThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist.BkupAlarmGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComparator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListSystemDefaultSorter;
// CWK2-0225 PT 追加開始
import jp.co.ntt_f.ops.common.constants.MonitoringProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.BilAsstManageCoListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.EquipAsstManageCoListBO;
// CWK2-0225 PT 追加終了
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.GenSttnListReqMsgBO;
// CWK2-0225 PT 追加開始
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.GenSttnListRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.SitenListBO;
// CWK2-0225 PT 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視画面管理へ監視イベントリスナ（監視イベントフック）を登録し
 *            登録に成功した場合に警報キャッシュへ初期読み込みを行うスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/6 CWK2-0225 PT 対応。
 *            2006/08/23 CWK2-0087 FC2 対応。</p>
 * <p>[履 歴] 2007/11/21 v3_1-43 変更
 *            2008/3/8  CW31-0350SI 修正 </p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2007/11/21 宮澤 宇寛 v3_1-43 変更
 * @author 2008/3/8  宮澤 宇寛 CW31-0350SI 修正
 */
final class BkupAlarmGenSttnListFilterFrameInitThread extends AbstractFrameInitThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupAlarmGenSttnListFilterFrameInitThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BkupAlarmGenSttnListFilterFrameInitThread.class);

    /**
     * B系警報発生状況一覧の機能名です。
     */
    private static final String FUNCTION_NAME = "B系警報発生状況一覧機能";

    /**
     * 接続に失敗した際に使用する異常ログのメッセージ ID です。
     */
    private static final String ID_CONNECT_ERROR = "LZ00102";

    /**
     * 接続に失敗した際に使用するダイアログのメッセージ ID です。
     */
    private static final String ID_CONNECT_ERROR_DIALOG = "CZ00103";

    /**
     * 接続タイムアウトの際に使用する異常ログのメッセージ ID です。
     */
    private static final String ID_TIMEOUT_ERROR = "LZ00103";

    /**
     * 接続タイムアウトの際に使用するダイアログのメッセージ ID です。
     */
    private static final String ID_TIMEOUT_ERROR_DIALOG = "CZ00104";

    // CWK2-0225 PT 追加開始
    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String ID_SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * エラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR_LOG = "LZ00108";
    // CWK2-0225 PT 追加終了

    /**
     * エラーダイアログです。
     */
    private MonitoringDialog errorDialog;

    // CWK2-0225 PT 修正開始
    // /**
    //  * 要求した応答電文です。
    //  */
    // private ICsMessage responseMessege;
    /**
     * フィルタリング処理要求に対する応答電文です。
     */
    private GenSttnListRsltMsgBO responseMessage = null;
    // CWK2-0225 PT 修正終了

    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode = new String[]{"00", "00", "00", "00"};

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder = new boolean[]{true, true, true, true};

    //v3_1-43 追加開始
    /**
     * 追加するキーのコード（14：Ｂ系監視中）です。
     */
    private String[] priorityCodeBkup = {"14"};

    /**
     * 追加するキーの昇順・降順条件（false：降順）です。
     */
    private boolean[] priorityOrderBkup = {false};
    //v3_1-43 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     */
    protected BkupAlarmGenSttnListFilterFrameInitThread(AbstractAsyncFrame parentFrame) {

        super(parentFrame);
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断していません。</p>
     */
    protected void initialize() {

        // 親クラスの初期処理を実行
        super.initialize();

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("B系警報発生状況一覧（フィルタ）機能：初期情報表示を非同期で行う為のスレッド開始");
        }

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // CWK2-0225 PT 修正開始
        // // 発生状況一覧要求電文を生成
        // GenSttnListReqMsgBO requestMessege = new GenSttnListReqMsgBO();
        //
        // // 送信元機能名をセット
        // requestMessege.setSenderFunctionName(FUNCTION_NAME);
        // // 電文 ID をセット
        // requestMessege.setMessageId(GenSttnListReqMsgBO.GEN_STTN_LIST_FILTER_MESSAGE_ID);
        // // 送信元機能 ID
        // requestMessege.setSenderFunctionId(this.getParentFrame().getFunctionId());
        // // 端末管理 ID
        // requestMessege.setTermId(clientInfo.getTermId());
        // // 東西 OPC 識別 CD をセット
        // requestMessege.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
        // // ユーザ区分をセット
        // requestMessege.setUserKbnCd(clientInfo.getUserKbnCd());
        // // 東 OPC 激甚フラグ
        // requestMessege.setEastSvreFlag(clientInfo.getEastOpcSvreFlag());
        // // 西 OPC 激甚フラグ
        // requestMessege.setWestSvreFlag(clientInfo.getWestOpcSvreFlag());
        // 発生状況一覧要求電文を生成
        GenSttnListReqMsgBO requestMessage = new GenSttnListReqMsgBO();

        // 送信元機能名をセット
        requestMessage.setSenderFunctionName(FUNCTION_NAME);
        // 電文 ID をセット
        requestMessage.setMessageId(GenSttnListReqMsgBO.GEN_STTN_LIST_FILTER_MESSAGE_ID);
        // 送信元機能 ID
        requestMessage.setSenderFunctionId(this.getParentFrame().getFunctionId());
        // 端末管理 ID
        requestMessage.setTermId(clientInfo.getTermId());
        // 東西２アクセスかどうかは全国監視端末かどうかで判定する
        // 全国監視端末の場合は東西２アクセス
        boolean twoAccessFlag = clientInfo.isAllAreasClient();
        // 東西 OPC 識別 CD
        int opcSbtCd = 0;
        if (twoAccessFlag) {
            // 東西２アクセスの場合には東西 OPC 識別 CD （東）をセット
            opcSbtCd = OpsSbtCdConstants.EAST;
        } else {
            // 東西２アクセスでない場合は接続先 OPC 区分をセット
            opcSbtCd = Integer.parseInt(clientInfo.getConnOpcKbn());
        }
        // 東西 OPC 識別 CD をセット
        requestMessage.setOpcSbtCd(opcSbtCd);
        // ユーザ区分をセット
        requestMessage.setUserKbnCd(clientInfo.getUserKbnCd());
        // 東西２アクセスかどうかをセット
        requestMessage.setTwoAccessFlag(twoAccessFlag);
        // CWK2-0225 PT 修正終了

        try {

            // 通信クライアントを取得
            CommunicationClient commClient = CommunicationClient.getInstance();
            // 要求した応答電文を取得
            // CWK2-0225 PT 修正開始
            // responseMessege = commClient.sendReceiveByTempraryPath(requestMessege);
            responseMessage = (GenSttnListRsltMsgBO)commClient.sendReceiveByTempraryPath(requestMessage);
            if (twoAccessFlag) {
                // 東西２アクセスの場合
                if (responseMessage.getProcessResult().equals(
                        MonitoringProcessResultConstants.ALL_TERM_NO_DATA_FOUND)) {
                    // 東アクセスの場合で該当データ無しの場合、警告ログを出力
                    warningFilterInfoNoData((ClientCommonInfo.getInstance()).getUserId(),
                            new String[] {"フィルタリング情報",
                            "東西OPC識別CD = 東"});
                }
                if (responseMessage.isProcessResultNormal()
                        || responseMessage.getProcessResult().equals(
                        MonitoringProcessResultConstants.ALL_TERM_NO_DATA_FOUND)) {
                    // 東アクセスで正常終了ないしは全国端末で該当データ無しの場合
                    // 東西２アクセスの場合、西データを取得する
                    getFilterInfoWest(requestMessage);
                }
            }
            // CWK2-0225 PT 修正終了
        } catch (ClientTimeoutException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(ID_TIMEOUT_ERROR);
            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();

            // エラーダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    this.getParentFrame(),
                    this.getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    ID_TIMEOUT_ERROR_DIALOG,
                    new String[] {"端末", "業務サーバ"});
        } catch (ConnectException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(ID_CONNECT_ERROR);
            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();

            // エラーダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    this.getParentFrame(),
                    this.getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    ID_CONNECT_ERROR_DIALOG,
                    new String[] {"端末", "業務サーバ"});
        }
    }

    /**
     * <p>[概 要] 東西２アクセスの場合のフィルタリング情報（西）取得を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0225 PT対応により追加。</p>
     * @param requestMessage フィルタリング処理要求電文
     * @throws ClientTimeoutException クライアントのタイムアウトの例外
     * @throws ConnectException クライアントの接続の例外
     */
    private void getFilterInfoWest(GenSttnListReqMsgBO requestMessage)
        throws ClientTimeoutException, ConnectException {
        // 東西 OPC 識別 CD （西）をセット
        requestMessage.setOpcSbtCd(OpsSbtCdConstants.WEST);
        GenSttnListRsltMsgBO resMessage = null;
        try {
            // 通信クライアントを取得
            CommunicationClient commClient = CommunicationClient.getInstance();
            // 要求した応答電文を取得
            resMessage =
                (GenSttnListRsltMsgBO)commClient.sendReceiveByTempraryPath(requestMessage);
        } catch (ConnectException e) {
            throw e;
        } catch (ClientTimeoutException e) {
            throw e;
        }

        // 西へのアクセス結果が正常電文の場合
        if (resMessage.isProcessResultNormal()) {
            // 東と西のフィルタリング情報のマージを行なう
            // ブロック支店リスト
            ArrayList lstWorkBlockList = responseMessage.getArrayBlockList();
            // 県域支店リスト
            ArrayList lstWorkKenikiList = responseMessage.getArrayKenikiList();
            // サービスセンタリスト
            ArrayList lstWorkScList = responseMessage.getArrayScList();
            // ビルリスト
            ArrayList lstWorkBilList = responseMessage.getArrayBilList();
            // ビル資産管理会社リスト
            ArrayList lstWorkBilAsstList = responseMessage.getArrayBilAsstList();
            // 設備資産管理会社リスト
            ArrayList lstWorkEquipAsstList = responseMessage.getArrayEquipAsstList();
            // アペンド処理用
            List lstWork;

            // ブロック支店リストワーク用ツリーマップ(重複排除)
            TreeMap sitenTm     = new TreeMap();
            // ブロック支店情報BO
            SitenListBO         wkSitenBO;
            // 東ブロック支店リスト
            for (int i = 0; i < lstWorkBlockList.size(); i++) {
                wkSitenBO = (SitenListBO)lstWorkBlockList.get(i);
                // ブロック支店CDをキーにしてツリーマップに格納
                sitenTm.put(new Integer(wkSitenBO.getSitenCd()), wkSitenBO);
            }
            // 西ブロック支店リスト
            lstWork = resMessage.getArrayBlockList();
            for (int i = 0; i < lstWork.size(); i++) {
                wkSitenBO = (SitenListBO)lstWork.get(i);
                // ブロック支店CDをキーにしてツリーマップに格納
                sitenTm.put(new Integer(wkSitenBO.getSitenCd()), wkSitenBO);
            }
            // ブロック支店リスト情報格納処理
            lstWorkBlockList = new ArrayList();
            for (Iterator itSitenTm = sitenTm.values().iterator(); itSitenTm.hasNext();) {
                lstWorkBlockList.add(itSitenTm.next());
            }

            // 県域支店リスト
            lstWork = resMessage.getArrayKenikiList();
            for (int i = 0; i < lstWork.size(); i++) {
                lstWorkKenikiList.add(lstWork.get(i));
            }
            // サービスセンタリスト
            lstWork = resMessage.getArrayScList();
            for (int i = 0; i < lstWork.size(); i++) {
                lstWorkScList.add(lstWork.get(i));
            }
            // ビルリスト
            lstWork = resMessage.getArrayBilList();
            for (int i = 0; i < lstWork.size(); i++) {
                lstWorkBilList.add(lstWork.get(i));
            }

            // ビル資産管理会社リストワーク用ツリーマップ(重複排除)
            TreeMap billManTm = new TreeMap();
            // ビル資産管理会社情報BO
            BilAsstManageCoListBO wkBillManBO;
            // 東ビル資産管理会社リスト
            for (int i = 0; i < lstWorkBilAsstList.size(); i++) {
                wkBillManBO = (BilAsstManageCoListBO)lstWorkBilAsstList.get(i);
                billManTm.put(new Integer(wkBillManBO.getSisnkaiCd()), wkBillManBO);
            }
            // 西ビル資産管理会社リスト
            lstWork = resMessage.getArrayBilAsstList();
            for (int i = 0; i < lstWork.size(); i++) {
                wkBillManBO = (BilAsstManageCoListBO)lstWork.get(i);
                billManTm.put(new Integer(wkBillManBO.getSisnkaiCd()), wkBillManBO);
            }
            // ビル資産管理会社リスト情報格納処理
            lstWorkBilAsstList = new ArrayList();
            for (Iterator itBilAsstTm = billManTm.values().iterator(); itBilAsstTm.hasNext();) {
                lstWorkBilAsstList.add(itBilAsstTm.next());
            }

            // 設備資産管理会社リストワーク用ツリーマップ(重複排除)
            TreeMap equipManTm = new TreeMap();
            // 設備資産管理会社情報BO
            EquipAsstManageCoListBO wkEquipManBO;
            // 東設備資産管理会社リスト
            lstWork = resMessage.getArrayEquipAsstList();
            for (int i = 0; i < lstWorkEquipAsstList.size(); i++) {
                wkEquipManBO = (EquipAsstManageCoListBO)lstWorkEquipAsstList.get(i);
                equipManTm.put(new Integer(wkEquipManBO.getSisnkaiCd()), wkEquipManBO);
            }
            // 西設備資産管理会社リスト
            for (int i = 0; i < lstWork.size(); i++) {
                wkEquipManBO = (EquipAsstManageCoListBO)lstWork.get(i);
                equipManTm.put(new Integer(wkEquipManBO.getSisnkaiCd()), wkEquipManBO);
            }
            // 設備資産管理会社リスト情報格納処理
            lstWorkEquipAsstList = new ArrayList();
            for (Iterator itEquipManTm = equipManTm.values().iterator(); itEquipManTm.hasNext();) {
                lstWorkEquipAsstList.add(itEquipManTm.next());
            }

            // 結果電文にブロック支店リスト情報設定
            responseMessage.setArrayBlockList(lstWorkBlockList);
            // 結果電文に県域支店リスト情報設定
            responseMessage.setArrayKenikiList(lstWorkKenikiList);
            // 結果電文にサービスセンタリスト情報設定
            responseMessage.setArrayScList(lstWorkScList);
            // 結果電文にビルリスト情報設定
            responseMessage.setArrayBilList(lstWorkBilList);
            // 結果電文にビル資産管理会社リスト情報設定
            responseMessage.setArrayBilAsstList(lstWorkBilAsstList);
            // 結果電文に設備資産管理会社リスト情報設定
            responseMessage.setArrayEquipAsstList(lstWorkEquipAsstList);
            // 処理ステータスを正常とし、結果電文へ格納
            responseMessage.setProcessResult(ProcessResultConstants.NORMAL);
        // エラー電文の場合
        } else {
            if (responseMessage.isProcessResultNormal()
                    && resMessage.getProcessResult().equals(MonitoringProcessResultConstants.ALL_TERM_NO_DATA_FOUND)) {
                // 東西OPC識別CDが東の場合の処理は、取得に成功しているので、正常処理として扱う
                // 西アクセスの場合で該当データ無しの場合の警告ログを出力を出力する
                warningFilterInfoNoData((ClientCommonInfo.getInstance()).getUserId(),
                        new String[] {"フィルタリング情報",
                        "東西OPC識別CD = 西"});
            } else {
                // ログ出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(ID_SYSTEM_ERROR_LOG);
                logHelper.writeLog();
                // ダイアログを生成
                errorDialog = MonitoringDialog.createDialog(
                        this.getParentFrame(),
                        this.getParentFrame().getTitle(),
                        ((AbstractCsMessage) resMessage).getOccurenceTimeStamp(),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        ((AbstractCsMessage) resMessage).getDialogMessageId(),
                        ((AbstractCsMessage) resMessage).getDialogMessage());
                // 処理ステータスをエラーとし、結果電文へ格納
                responseMessage.setProcessResult(ProcessResultConstants.ERROR);
            }
        }
    }

    /**
     * <p>[概 要] 取得結果が存在しなかった場合でかつ、お客様端末時ログ出力処理です。</p>
     * <p>[詳 細] DBの整合性がとれていない場合のログ出力、ワーニングエラー電文生成、例外構築を行います。</p>
     * <p>[備 考] 該当データ無しのエラーとしてログ出力します。</p>
     * <p>[履 歴] CWK2-0225 PT対応により追加。</p>
     * @param userId ユーザID
     * @param parms ログメッセージ出力引数
     */
    private void warningFilterInfoNoData(String userId, String[] parms) {
        // ログ出力
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NODATA_ERROR_LOG);
        logHelper.setMessageValues(parms);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 監視イベント通知リスナの管理へ監視イベントリスナ（監視イベントフック）を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws Exception 何らかの例外が発生した場合
     */
    protected void registerMonitoringEventListener() throws Exception {

        // 監視画面管理のインスタンスを取得
        MonitoringScreenManager manager = MonitoringScreenManager.getInstance();

        // B系警報発生状況一覧（フィルタ）画面を監視画面管理に登録
        Object[] listenerObj = {getParentFrame().getMonitoringEventHook(), null};
        manager.putAlarmListener(BkupAlarmGenSttnListFilterCL.FUNCTION_ID, listenerObj);

        // 監視画面管理にB系警報発生状況一覧画面が登録されている場合
        if (manager.isValid(BkupAlarmGenSttnListCL.FUNCTION_ID)) {
            // B系警報発生状況一覧画面のフィルタボタンを活性化または非活性化に設定
            manager.setEnabledFilterButton(BkupAlarmGenSttnListCL.FUNCTION_ID);
        }
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void action() {

        // エラーダイアログが存在しない場合(CS 間通信処理でエラーがない場合)
        if (errorDialog == null) {

            // 処理結果が正常の場合
            // CWK2-0225 PT 修正行
            // if (responseMessege.isProcessResultNormal()) {
            if (responseMessage.isProcessResultNormal()) {

                // B系警報発生状況一覧（フィルタ）機能で使用する警報キャッシュの参照処理のオブジェクトを生成
                BkupAlarmGenSttnListFilterCacheReader reader = new BkupAlarmGenSttnListFilterCacheReader();
                // 警報キャッシュマネージャを取得
                AlarmCacheManager manager = AlarmCacheManager.getInstance();

                try {

                    // 警報キャッシュの参照処理を実行
                    List alarmInfoList = (List) manager.readCache(reader, null);

                    // B系警報発生状況一覧（フィルタ）機能で使用する行グループリストを生成
                    List rowGroupList = new ArrayList();

                    // 警報情報リストより行グループリストを作成
                    int alarmInfoListCount = alarmInfoList.size();
                    for (int i = 0; i < alarmInfoListCount; i++) {

                        rowGroupList.add(new BkupAlarmGenSttnListFilterRowGroup(
                                (BkupAlarmGenSttnListFilterCL) this.getParentFrame(),
                                (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(i)));
                    }

                    // OPCデフォルトソート判定処理
                    if (OpcDefaultSort.getInstance().getAttribute(OpcDefaultSort.GYOUMU_ID_BKUPGEN)) {

                        // 条件取得
                        priorityCode  = OpcSortParameters.getInstance().getKey();
                        priorityOrder = OpcSortParameters.getInstance().getOrder();
                        //v3_1-43 追加開始
                        //最新Ｍ系異常中フラグの条件 ＋ OPCデフォルトソートの条件を格納する配列を生成
                        String[] newPriorityCode = new String[priorityCode.length + 1];
                        boolean[] newPriorityOrder = new boolean[priorityOrder.length + 1];

                        // priorityCodeを新規作成
                        System.arraycopy(priorityCodeBkup, 0, newPriorityCode, 0, 1);
                        System.arraycopy(priorityCode, 0, newPriorityCode, 1, priorityCode.length);

                        // priorityOrderを新規作成
                        System.arraycopy(priorityOrderBkup, 0, newPriorityOrder, 0, 1);
                        System.arraycopy(priorityOrder, 0, newPriorityOrder, 1, priorityOrder.length);
                        //v3_1-43 追加終了

                        //v3_1-43 変更開始
                        //  並べ替え処理を実行(OPCデフォルトソートの並べ替え条件)
                        //Collections.sort(rowGroupList, new GenSttnListComparator(priorityCode, priorityOrder));

                        //並び替えを実行(最新Ｍ系異常中フラグの条件 ＋ OPCデフォルトソートの並べ替え条件)
                        Collections.sort(rowGroupList, new GenSttnListComparator(newPriorityCode, newPriorityOrder));
                        //v3_1-43 変更終了

                        //CW31-0350SI 追加開始
                        // セルの表示、非表示設定
                        BkupAlarmGenSttnListFilterCellOnOff.setCellOnOff(rowGroupList);

                        // B系警報発生状況一覧（フィルタ）テーブルを更新
                        BkupAlarmGenSttnListFilterCL frame = (BkupAlarmGenSttnListFilterCL) this.getParentFrame();

                        frame.initDispTable(rowGroupList, responseMessage, newPriorityCode, newPriorityOrder);
                        //CW31-0350SI 追加終了

                    } else {

                        // 並べ替え処理を実行(システムデフォルトソートの並べ替え条件)
                        //v3_1-43 変更行
                        //rowGroupList = GenSttnListSystemDefaultSorter.sortSystemdefault(rowGroupList);
                        rowGroupList = GenSttnListSystemDefaultSorter.sortSystemBkupAlarm(rowGroupList);

                        //CW31-0350SI 追加開始
                        // セルの表示、非表示設定
                        BkupAlarmGenSttnListFilterCellOnOff.setCellOnOff(rowGroupList);

                        // B系警報発生状況一覧（フィルタ）テーブルを更新
                        BkupAlarmGenSttnListFilterCL frame = (BkupAlarmGenSttnListFilterCL) this.getParentFrame();

                        frame.initDispTable(rowGroupList, responseMessage, priorityCode, priorityOrder);
                        //CW31-0350SI 追加終了
                    }

                    //CW31-0350SI 削除開始
                    // セルの表示、非表示設定
                    //BkupAlarmGenSttnListFilterCellOnOff.setCellOnOff(rowGroupList);

                    // B系警報発生状況一覧（フィルタ）テーブルを更新
                    //BkupAlarmGenSttnListFilterCL frame = (BkupAlarmGenSttnListFilterCL) this.getParentFrame();
                    // CWK2-0225 PT 修正行
                    // frame.initDispTable(rowGroupList, responseMessege, priorityCode, priorityOrder);
                    //frame.initDispTable(rowGroupList, responseMessage, priorityCode, priorityOrder);
                    //CW31-0350SI 削除終了

                } catch (AlarmCacheException e) {

                    // システム異常ログを出力
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(this.getParentFrame().getTitle());
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    // CWK2-0087 FC2 修正行
                    //logHelper.setMessageId("CZ00102");
                    logHelper.setMessageId(ID_SYSTEM_ERROR_LOG);
                    logHelper.setException(e);
                    logHelper.writeLog();

                    // エラーダイアログを生成
                    errorDialog = MonitoringDialog.createDialog(
                            this.getParentFrame(),
                            this.getParentFrame().getTitle(),
                            null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            "CZ00102");
                }
            } else {

                // エラーダイアログを生成
                errorDialog = MonitoringDialog.createDialog(
                        this.getParentFrame(),
                        this.getParentFrame().getTitle(),
                        // CWK2-0225 PT 修正行
                        // ((AbstractCsMessage) responseMessege).getOccurenceTimeStamp(),
                        ((AbstractCsMessage) responseMessage).getOccurenceTimeStamp(),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        // CWK2-0225 PT 修正開始
                        // ((AbstractCsMessage) responseMessege).getDialogMessageId(),
                        // ((AbstractCsMessage) responseMessege).getDialogMessage());
                        ((AbstractCsMessage) responseMessage).getDialogMessageId(),
                        ((AbstractCsMessage) responseMessage).getDialogMessage());
                        // CWK2-0225 PT 修正終了
            }
        }

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("B系警報発生状況一覧（フィルタ）機能：初期情報表示を非同期で行う為のスレッド終了");
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] エラーダイアログが存在する場合は表示します。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void terminate() {

        // エラーダイアログが存在する場合
        if (errorDialog != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // エラーダイアログを表示
                        errorDialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    }

}

/*
 * $Log: BkupAlarmGenSttnListFilterFrameInitThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */