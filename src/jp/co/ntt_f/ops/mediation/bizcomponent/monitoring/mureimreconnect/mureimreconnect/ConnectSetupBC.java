package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.SQLException;
// 故障管理ID:0002006 追加開始
import java.util.HashMap;
import java.util.Iterator;
// 故障管理ID:0002006 追加終了
// CWK2-0187 PT2 追加行
import java.util.List;
// 故障管理ID:0002006 追加行
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// 故障管理ID:0002006 追加開始
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// 故障管理ID:0002006 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// 故障管理ID:0002006 追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// 故障管理ID:0002006 追加終了
// CWK2-0187 PT2 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// 故障管理ID:0002006 追加行
import jp.co.ntt_f.ops.common.constants.TushinCdConstants;
import jp.co.ntt_f.ops.common.constants.TusinFlgConstants;
// CWK2-0187 PT2 追加終了
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
// 故障管理ID:0002006 追加行
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt.MessageReceiptManagerCache;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd.SNMPConnectInfoUpdBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 接続設定処理クラスです。</p>
 * <p>[詳 細] ＭＵＲＥまたはＩＭＲＥからの発呼に対して、以下の接続設定処理を行います。<br>
 *            １．センタ接続装置・通信サーバ管理テーブルに接続情報を登録します。<br>
 *            ２．ＭＵＲＥ通信異常復旧を通信異常機能へ通知します。<br>
 *            ３．ＭＵＲＥ接続の通知をＳＮＭＰ接続情報設定機能へ通知します。<br>
 * </p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/22 CWK2-0187 PT2 対応。
 * <P>[履 歴] 2006/07/20 CWK2-0187 PT2 対応。
 * <P>[履 歴] 2012/02/10 林 範そく II-V1-5-2 変更</p>
 * <P>[履 歴] 2017/03/27 故障管理ID:0002006 対応。</p>
 * <p>Copyright(c) 2005, 2016 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/06/22 鈴木 加奈 CWK2-0187 PT2 故障対応
 * @author 2006/07/20 津崎 真一 CWK2-0187 PT2 故障対応
 * @author 2012/02/10 林 範そく II-V1-5-2 変更
 * @author 2017/03/27 小柳 光平 故障管理ID:0002006 対応
 */
final class ConnectSetupBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConnectSetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "接続設定処理";

    // CWK2-0187 PT2 追加開始
    /**
     * 代替通信サーバのIPアドレスが取得できない時に出力するログのメッセージIDです。
     */
    private static final String WARNING_NOT_SUBIP = "LA00035";

    /**
     * "."文字列です。
     */
    private static final String STR_POINT = ".";

    /**
     * 末尾のＩＰアドレスです。
     */
    private static final String STR_LAST_IP = "0";
    // CWK2-0187 PT2 追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ConnectSetupBC.class);

    // 故障管理ID:0002006 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHintComment("ConnectSetupBC");

    /**
     * 切戻し時切断待機リトライ間隔のデフォルト値（ミリ秒）です。
     */
    private static final int INTERVAL = 200;

    /**
     * 切戻し時切断待機最大リトライ回数のデフォルト値（回）です。
     */
    private static final int MAXRETRY = 50;

    /**
     * 切戻し時切断待機リトライ間隔（ミリ秒）の配列格納場所です。
     */
    private static final int ARRY_INTERVAL = 0;

    /**
     * 切戻し時切断待機最大リトライ回数（回）の配列格納場所です。
     */
    private static final int ARRY_MAXRETRY = 1;

    /**
     * 切戻し時切断待機最大リトライ回数に達した場合のメッセージIDです。
     */
    private static final String RETRYOVER_MESSAGE_ID = "LA00045";

    /**
     * 切戻し時切断待機実施処理の情報解析用のログメッセージIDです。
     */
    private static final String SWICHBACK_ANALYS_MESSAGE_ID = "LA00037";
    // 故障管理ID:0002006 追加終了
    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ConnectSetupBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/02/10 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // II-V1-5-2 追加開始
        // 自サーバが閉塞状態の場合、当処理を終了します。
        MessageReceiptManagerCache msgRcptManager =
                                                MessageReceiptManagerCache.getInstance();
        if (msgRcptManager.isShutdownRequested()) {
            MURESendBO sendBo = new MURESendBO();
            sendBo = (MURESendBO)context.get(MURESendBO.MESSAGE_KEY);
            sendBo.setSendFlg(MURESendFlg.NOT_SEND);
            return;
        }
        // II-V1-5-2 追加終了

        try {
            // BOの作成
            AbstractMureMessage receivedMessage =
                    (AbstractMureMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 故障管理ID:0002006 追加開始
            // 切戻し判断処理を行います。
            // 接続対象ＭＵＲＥの通信サーバ状態フラグ（プライマリ通信サーバ）が接続待機であれば
            // 切戻しによる接続処理であると判断します。
            if (isConnectWait(conn, receivedMessage.getCenterDivId().getValue())) {

                // 切戻し時切断待機実施判断処理を実施します。
                judgeMURECommTrblAlarmRegist(conn,
                        receivedMessage.getCenterDivId().getValue(),
                        receivedMessage.getIpAddress());
            }
            // 故障管理ID:0002006 追加終了

            // CWK2-0187 PT2 修正開始
//            MURECommManageEntryBO mureCommManageEntryBO = new MURECommManageEntryBO();
//            mureCommManageEntryBO.setCenterDivId(receivedMessage.getCenterDivId().getValue());      // センタ接続装置ＩＤ
//            mureCommManageEntryBO.setIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)); // 通信サーバＩＰアドレス
//            mureCommManageEntryBO.setTushinHostNm(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_NAME)); // 通信サーバホスト名称
//
//            if (MHH.isDebug()) {
//                MHH.debug("センタ接続装置・通信サーバ管理登録情報 mureCommManageEntryBO {" + mureCommManageEntryBO.toString() + "}");
//            }
//
//          // 更新
//          MURECommManageUpdDAO mureCommManageUpdDAO = new MURECommManageUpdDAO(null);
//          int count = mureCommManageUpdDAO.update(conn, mureCommManageEntryBO);
//          // 登録（レコードが存在しない場合）
//          if (count <= 0) {
//              MURECommManageEntryDAO mureCommManageEntryDAO = new MURECommManageEntryDAO(null);
//              count = mureCommManageEntryDAO.insert(conn, mureCommManageEntryBO);
//          }
            // 代替通信サーバＩＰアドレスの取得
            String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
            String subIpAddress = getSubIpAddress(conn, ipAddress, receivedMessage.getCenterDivId().getValue());
            if (MHH.isDebug()) {
                MHH.debug("代替通信サーバＩＰアドレス=[" + subIpAddress + "]");
            }

            // ＭＵＲＥ／ＩＭＲＥ・通信サーバ間接続パス特定
            MUREConnectPathLockDAO lockDao = new MUREConnectPathLockDAO();
            List lockList = (List)lockDao.select(conn, receivedMessage.getCenterDivId());

// CWK2-0187 PT2 追加開始
            // ＭＵＲＥ接続設定電文送信可否フラグをcontextにputする。
            MURESendBO sendBo = new MURESendBO();
            context.put(MURESendBO.MESSAGE_KEY,sendBo);
// CWK2-0187 PT2 追加終了

            // 登録（レコードが存在しない場合）
            if (lockList.isEmpty()) {
                MURECommManageEntryBO entryBo = new MURECommManageEntryBO();

                entryBo.setCenterDivId(receivedMessage.getCenterDivId().getValue());
                entryBo.setIpAddress(ipAddress);
                entryBo.setTushinHostNm(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_NAME));
                entryBo.setPrimIpAdress(ipAddress);
                entryBo.setScndIpAdress(subIpAddress);

                MURECommManageEntryDAO mureCommManageEntryDAO = new MURECommManageEntryDAO(null);
                int insCnt = mureCommManageEntryDAO.insert(conn, entryBo);

// CWK2-0187 PT2 追加開始
                // ＭＵＲＥ接続設定電文送信可否フラグに「送信する」をセットする。
                sendBo = (MURESendBO)context.get(MURESendBO.MESSAGE_KEY);
                sendBo.setSendFlg(MURESendFlg.SEND);
// CWK2-0187 PT2 追加終了

                if (MHH.isDebug()) {
                    MHH.debug("センタ接続装置・通信サーバ管理En：" + insCnt + "件追加しました。");
                }
            } else {
                // 更新
                MURECommManageEntryBO updateBo = (MURECommManageEntryBO)lockList.get(0);

                // 通信サーバ状態フラグが監視待機、接続待機以外の場合、当処理を終了します。
                if (!isMonitorWaitOrConnectWait(ipAddress, updateBo)) {
// CWK2-0187 PT2 追加開始
                    // ＭＵＲＥ接続設定電文送信可否フラグに「送信しない」をセットする。
                    sendBo = (MURESendBO)context.get(MURESendBO.MESSAGE_KEY);
                    sendBo.setSendFlg(MURESendFlg.NOT_SEND);
// CWK2-0187 PT2 追加終了
                    if (MHH.isDebug()) {
                        MHH.debug("通信サーバ状態フラグが監視待機、接続待機以外の場合、当処理を終了します。");
                    }
                    return;
                }

                updateBo.setCenterDivId(receivedMessage.getCenterDivId().getValue());
                updateBo.setIpAddress(ipAddress);
                updateBo.setTushinHostNm(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_NAME));

                // ＩＰアドレス（接続中通信サーバ）≠ＩＰアドレス（プライマリ通信サーバ）
                // かつＩＰアドレス（セカンダリ通信サーバ）の末尾が０の場合
                if (!ipAddress.equals(updateBo.getPrimIpAdress())
                        && isLastIpZero(updateBo.getScndIpAdress())) {
                    updateBo.setScndIpAdress(ipAddress);

                } else if (updateBo.getPrimTusinFlg() == TusinFlgConstants.MONITOR_WAIT
                        && updateBo.getScndTusinFlg() == TusinFlgConstants.MONITOR_WAIT) {
                    // 通信サーバ状態フラグが監視待機の場合
                    updateBo.setPrimIpAdress(ipAddress);
                    updateBo.setScndIpAdress(subIpAddress);

                }

                MURECommManageUpdDAO mureCommManageUpdDAO = new MURECommManageUpdDAO(null);
                int updCnt = mureCommManageUpdDAO.update(conn, updateBo);

                if (MHH.isDebug()) {
                    MHH.debug("センタ接続装置・通信サーバ管理En：" + updCnt + "件更新しました。");
                }
            }
            // CWK2-0187 PT2 修正終了

            // 情報転送装置状態管理Eを"MURE接続"に更新します。
            AbstractUpdateDAO xferPosDAO = new MUREConnectReflectDAO();
            int xferUpdCnt = xferPosDAO.update(conn, receivedMessage.getCenterDivId());

            MHH.debug("情報転送装置状態管理E(MURE接続): " + xferUpdCnt + "件更新しました。");


            // ＳＮＭＰ接続情報設定機能・ＭＵＲＥ接続異常編集処理を行う
            IBusinessComponent bc = new SNMPConnectInfoUpdBC(context);
            bc.action();

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 通信サーバ状態フラグが監視待機、接続待機か判定します。</p>
     * <p>[詳 細] ＩＰアドレス（プライマリ通信サーバ）処理中通信サーバと同じ場合、
     *            通信サーバ状態フラグ（プライマリ通信サーバ）が監視待機、接続待機の場合true、
     *            それ以外の場合はfalseを返します。
     *            ＩＰアドレス（プライマリ通信サーバ）処理中通信サーバと異なる場合、
     *            通信サーバ状態フラグ（セカンダリ通信サーバ）が監視待機、接続待機の場合true、
     *            それ以外の場合はfalseを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] 2006/06/30 CWK2-0187 PT2 対応により追加。
     * @param ipAddress 処理中通信サーバIPアドレス
     * @param entryBo MURE通信管理BO
     * @return 判定結果
     */
    private boolean isMonitorWaitOrConnectWait(String ipAddress, MURECommManageEntryBO entryBo) {
        int tusinFlg = NullValueConstants.INT_NULL;
        // ＩＰアドレス（プライマリ通信サーバ）処理中通信サーバと同じ場合
        if (ipAddress.equals(entryBo.getPrimIpAdress())) {
            tusinFlg = entryBo.getPrimTusinFlg();
        } else {
            tusinFlg = entryBo.getScndTusinFlg();
        }

        // 通信サーバ状態フラグが監視待機、接続待機の場合
        if (tusinFlg == TusinFlgConstants.MONITOR_WAIT
                || tusinFlg == TusinFlgConstants.CONNECT_WAIT) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] ＩＰアドレスの末尾が０か判定します。</p>
     * <p>[詳 細] 末尾が０の場合true、それ以外の場合はfalseを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] 2006/06/22 CWK2-0187 PT2 対応により追加。
     * @param ipAdress ＩＰアドレス
     * @return 判定結果
     */
    private boolean isLastIpZero(String ipAdress) {
        int len = ipAdress.lastIndexOf(STR_POINT);
        return ipAdress.substring(len + 1).equals(STR_LAST_IP);
    }

    /**
     * <p>[概 要] 代替通信サーバＩＰアドレスを取得します。</p>
     * <p>[詳 細] 取得できない場合は、処理実行中の通信サーバのＩＰアドレスの
     *            末尾を０に編集して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] 2006/06/22 CWK2-0187 PT2 対応により追加。
     * @param conn コネクション
     * @param ipAddress 処理実行中の通信サーバＩＰアドレス
     * @param centerDivId センタ接続装置ＩＤ
     * @return 代替通信サーバＩＰアドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String getSubIpAddress(DBConnection conn, String ipAddress, String centerDivId) throws SQLException {
        SubMediationServerIpGetBO subSvIpGetBo = new SubMediationServerIpGetBO();
        subSvIpGetBo.setIpAddress(ipAddress);

        SubMediationServerIpGetDAO subSbIpGetDao = new SubMediationServerIpGetDAO();
        List subServerIpList = (List)subSbIpGetDao.select(conn, subSvIpGetBo);

        String subIpAddress = "";
        // サーバ管理ＩＤ
        long servermId = NullValueConstants.LONG_NULL;
        // 代替サーバ管理ＩＤ
        long subServermId = NullValueConstants.LONG_NULL;
        if (!subServerIpList.isEmpty()) {
            SubMediationServerIpGetBO bo = (SubMediationServerIpGetBO)subServerIpList.get(0);
            subIpAddress = bo.getSubIpAdress();
            servermId = bo.getServermId();
            subServermId = bo.getSubServermId();
        }

        if (subIpAddress == null || subIpAddress.trim().length() == 0) {
            // 代替通信サーバのＩＰアドレスが取得できない場合
            int len = ipAddress.lastIndexOf(STR_POINT);
            subIpAddress = ipAddress.substring(0, len + 1) + STR_LAST_IP;

            // ログ出力
            String[] messageValue = {centerDivId, String.valueOf(servermId), String.valueOf(subServermId)};
            writeWarningLog(WARNING_NOT_SUBIP, messageValue);
        }
        return subIpAddress;
    }

    // 故障管理ID:0002006 追加開始
    /**
     * <p>[概 要] 切戻し時切断待機実施判断処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/02/27 故障管理ID:0002006 修正により追加。</p>
     * @param conn コネクション
     * @param centerDivId センタ接続装置ID
     * @param ipAddress MUREのIPアドレス
     * @throws SQLException DB操作失敗時
     */
    private void judgeMURECommTrblAlarmRegist(DBConnection conn,String centerDivId,
            String ipAddress) throws SQLException {

        // 開始ログを出力します。
        String[] startLogMessageValue = new String[] {
                "[mantis2006_情報解析]切戻し時切断待機処理を開始します。 "
                + "MUREのIPアドレス = " + ipAddress
                + ", センタ接続装置ＩＤ = " + centerDivId};
        writeInfoLog(SWICHBACK_ANALYS_MESSAGE_ID, startLogMessageValue);

        // センタ接続装置通信異常の警報が発生していなければ、
        // ＭＵＲＥの切断処理が完了していないと判断します。
        if (!isMURECommTrblAlarm(conn, centerDivId)) {

            // 切断待機リトライ処理を実施します。
            waitMURECommTrblAlarmRegist(conn, centerDivId, ipAddress);
        } else {
            // 切断待機リトライ処理を実行しない場合ログを出力します。
            String[] endLogMessageValue = new String[] {
                    "[mantis2006_情報解析]既にＭＵＲＥ通信異常の発生警報が登録済みのため"
                    + "切断待機処理は実施しません。 "
                    + "MUREのIPアドレス = " + ipAddress
                    + ", センタ接続装置ＩＤ = " + centerDivId};
            writeInfoLog(SWICHBACK_ANALYS_MESSAGE_ID, endLogMessageValue);
        }
    }

    /**
     * <p>[概 要] 切断待機リトライ処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 切戻し時以外このメソッドが呼ばれることはありません。</p>
     * <p>[履 歴] 2017/03/27 故障管理ID:0002006 修正により追加。</p>
     * @param conn コネクション
     * @param centerDivId センタ接続装置ID
     * @param ipAddress MUREのIPアドレス
     * @throws SQLException DB操作失敗時
     */
    private void waitMURECommTrblAlarmRegist(DBConnection conn, String centerDivId,
            String ipAddress) throws SQLException {

        // 汎用コードマスタから切戻し時切断待機リトライ間隔、切戻し時切断待機最大リトライ回数を取得します。
        int[] arryRetryConf = selIntervalAndMaxRetry(conn);

        // センタ接続装置通信異常の警報が発生するまで、
        // または切戻し時切断待機最大リトライ回数に達するまで待機を繰り返します。
        for (int i = 1; i <= arryRetryConf[ARRY_MAXRETRY]; i++) {
            try {
                // 切戻し時切断待機リトライ間隔だけ処理を待機させます。
                Thread.sleep(arryRetryConf[ARRY_INTERVAL]);
            } catch (InterruptedException ie) {
                // スレッド割り込みが発生することはありません。
                // 万が一スレッド割り込みが発生しても無視して処理を継続します。
            }

            // センタ接続装置通信異常の警報が発生すれば、
            // ＭＵＲＥの切断処理が完了したと判断します。
            if (isMURECommTrblAlarm(conn, centerDivId)) {

                // ログ出力し、リトライ処理を抜けます。
                String[] logMessageValue = new String[] {
                        "[mantis2006_情報解析]切断待機処理を終了します。"
                        + "(リトライ回数 ： " + i + "回) | "
                        + "MUREのIPアドレス = " + ipAddress
                        + ", センタ接続装置ＩＤ = " + centerDivId};
                writeInfoLog(SWICHBACK_ANALYS_MESSAGE_ID, logMessageValue);

                break;
            }

            // 切戻し時切断待機最大リトライ回数に達した場合
            if (i >= arryRetryConf[ARRY_MAXRETRY]) {
                // ログを出力します。
                String[] messageValue = new String[] {ipAddress, centerDivId};
                writeInfoLog(RETRYOVER_MESSAGE_ID, messageValue);
            }
        }
    }

    /**
     * <p>[概 要] 通信サーバ状態フラグ（プライマリ通信サーバ）が接続待機のレコードの有無を取得します。</p>
     * <p>[詳 細] 通信サーバ状態フラグ（プライマリ通信サーバ）が接続待機の状態の件数を
     *            取得し、レコードの有無を返します。</p>
     * <p>[備 考] センタ接続装置ＩＤをキーにします。</p>
     * <p>[履 歴] 2017/03/27 故障管理ID:0002006 修正により追加。</p>
     * @param conn コネクション
     * @param centerDivId センタ接続装置ＩＤ
     * @return 存在する場合：true
     *         存在しない場合:false
     * @throws SQLException DB操作失敗時
     */
    private boolean isConnectWait(DBConnection conn, String centerDivId) throws SQLException {

        // シンプルSQLwhere節を設定します。
        WhereClause where = new WhereClause();
        where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
        where.intColumn("A_PRIM_TUSIN_FLG").equal(TusinFlgConstants.CONNECT_WAIT);

        // シンプルSQLHINT節を設定します。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT);

        int count = 0;
        count = SimpleSQLExecuter.selectCount(conn, "E_CENT_TUSIN",
                where, hintClauseSel);

        return count >= 1;
    }

    /**
     * <p>[概 要] センタ接続装置通信異常の発生有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] センタ接続装置ＩＤをキーにします。</p>
     * <p>[履 歴] 2017/03/27 故障管理ID:0002006 修正により追加。</p>
     * @param conn コネクション
     * @param centerDivId センタ接続装置ＩＤ
     * @return 発生している場合：true
     *         発生していない場合:false
     * @throws SQLException DB操作失敗時
     */
    private boolean isMURECommTrblAlarm(DBConnection conn,
            String centerDivId) throws SQLException {

        // シンプルSQLwhere節を設定します。
        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(centerDivId);
        where.intColumn("A_KEIHOU_CD").equal(TushinCdConstants.MURE_COMM_TRBL);
        where.intColumn("A_KEIHOUSBT_CD").equal(KeihouSbtCdConstants.COMM_TROUBLE);
        where.intColumn("A_KEIHO_SIBT_CD").equal(KeihoSibtCdConstants.COMM_TROUBLE);
        where.intColumn("A_KEIHO_SIST_CD").equal(KeihoSistCdConstants.MURE_COMM_ERROR);

        // シンプルSQLHINT節を設定します。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT);

        int count = 0;
        count = SimpleSQLExecuter.selectCount(conn, "E_KEIHO",
                where, hintClauseSel);

        return count >= 1;
    }

    /**
     * <p>[概 要] 切戻し時切断待機リトライ間隔・切戻し時切断待機最大リトライ回数を取得します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/03/27 故障管理ID:0002006 修正により追加。</p>
     * @param conn コネクション
     * @return intervalAndMaxRetry 切戻し時切断待機リトライ間隔・切戻し時切断待機最大リトライ回数
     * @throws SQLException DB操作失敗時
     */
    private int[] selIntervalAndMaxRetry(DBConnection conn) throws SQLException {

        // デフォルト値を設定します。
        int[] intervalAndMaxRetry = new int[]{INTERVAL, MAXRETRY};

        // 汎用コードマスタから切戻し時切断待機リトライ間隔、切戻し時切断待機最大リトライ回数を取得します。
        Iterator retryItr = MultipurpCodeManager.getMultipurpCodeIt(conn,
                MultipurpCodeManager.SWITCHBACK_WAIT_INTERVAL);

        Map map = null;
        try {
            if (retryItr != null && retryItr.hasNext()) {
                map = (HashMap)retryItr.next();
                // 切戻し時切断待機リトライ間隔（ミリ秒）
                intervalAndMaxRetry[ARRY_INTERVAL] =
                        Integer.parseInt((String)map.get(MultipurpCodeManager.CODE_PROP1));
                // 切戻し時切断待機最大リトライ回数(回)
                intervalAndMaxRetry[ARRY_MAXRETRY] =
                        Integer.parseInt((String)map.get(MultipurpCodeManager.CODE_PROP2));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("汎用コードマスタのレコードが取得できない、または有効期限が過ぎています。"
                            + "汎用コードＩＤ＝"
                            + MultipurpCodeManager.SWITCHBACK_WAIT_INTERVAL);
                }
            }
        } catch (NumberFormatException e) {
            // 汎用コードマスタに数値以外が定義されていた場合、デフォルト値で処理を進めます。
            if (MHH.isDebug()) {
                MHH.debug("汎用コードマスタの設定に誤りがあります。CODE_PROP1 = "
                        + map.get(MultipurpCodeManager.CODE_PROP1)
                        + (", CODE_PROP2 = ")
                        + map.get(MultipurpCodeManager.CODE_PROP2));
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("切戻し時切断待機リトライ間隔 = " + intervalAndMaxRetry[ARRY_INTERVAL]
                    + ", 切戻し時切断待機最大リトライ回数 = " + intervalAndMaxRetry[ARRY_MAXRETRY]);
        }

        return intervalAndMaxRetry;
    }
    // 故障管理ID:0002006 追加終了
}

/*
 * $Log: ConnectSetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
