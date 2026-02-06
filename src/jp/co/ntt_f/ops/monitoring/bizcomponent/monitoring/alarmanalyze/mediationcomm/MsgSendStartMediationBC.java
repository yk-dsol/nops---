package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
// 故障管理ID:0001851 追加開始
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
// 故障管理ID:0001851 追加終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.message.eis.node.DiAlarmNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.DtDiAlarmNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.InitInfoGetReqRequestBO;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
// 故障管理ID:0001851 追加行
import jp.co.ntt_f.ops.message.eis.node.RemoteTestRestrictBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DtDiAlarmNoticeGroup;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferunitId;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
// 故障管理ID:0001851 追加行
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageRequestConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//CWK2-0040S後 追加開始
import java.util.HashMap;
import java.util.Map;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import java.util.Iterator;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
//CWK2-0040S後 追加終了

/**
 * <p>[概 要] 対通信サーバ電文送信開始処理クラスです。</p>
 * <p>[詳 細] 電文送信依頼処理により蓄積された電文を通信サーバに送信します。
 *            電文の送信は蓄積された順に実行されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2006/08/07 CWK2-0036 FC2 対応。
 *            2006/08/08 CWK2-0039 FC2 対応。
 *            2006/08/08 CWK2-0044 FC2 対応。
 *            2006/08/08 CWK2-0045 FC2 対応。
 *            2007/05/21 CWK2-0040S後 追加。
 *            2013/05/17 故障管理ID:0001851 対応。</p>
 * <p>Copyright(c) 2005, 2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/08/07 鈴木 加奈 CWK2-0036 FC2 故障対応
 * @author 2006/08/08 鈴木 加奈 CWK2-0039 FC2 故障対応
 * @author 2006/08/08 鈴木 加奈 CWK2-0044 FC2 故障対応
 * @author 2006/08/08 鈴木 加奈 CWK2-0045 FC2 故障対応
 * @author 2007/05/21 大久保 彰 CWK2-0040S後 追加
 * @author 2013/05/17 林 範そく 故障管理ID:0001851 故障対応
 */
public final class MsgSendStartMediationBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgSendStartMediationBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MsgSendStartMediationBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文送信開始処理";

    /**
     * 蓄積されている送信電文のキーです。
     */
    static final String MSG_REQ_KEY = SendMessageRequestConstants.MEDIATION_MSG_REQ_KEY;

//  CWK2-0040S後 追加開始
    /**
     * 初期情報取得要求電文受信時に通信サーバへと電文を送信する際、
     * 送信が出来なかった場合に出力する異常ログのメッセージIDです。
     */
    private static final String SEND_TO_INITINFO_MEDIATION_ERROR = "LH00001";
//  CWK2-0040S後 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MsgSendStartMediationBC(BusinessComponentContext context) {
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
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 送信する各電文を格納します。
        AbstractNodeMessage sendMessage = null;
        // 送信先となる通信SVのIPアドレスです。
        String mediationIpAddress = null;

        // 蓄積されている電文リストを取得します。
        ArrayList msgSendReqList = (ArrayList)context.get(MSG_REQ_KEY);
        // 電文リストがセットされていない、もしくは空だった場合は処理をしません。
        if (msgSendReqList == null || msgSendReqList.isEmpty()) {
            MHH.debug("電文送信依頼がセットされていません。");
            return;
        }
        // コンテキストからDB接続を取得します。取得できないことはないはずです。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 電文リスト中の電文を順番に送信します。
        for (int i = 0; i < msgSendReqList.size(); i++) {
            // 電文リストから電文を取り出します。
            sendMessage = (AbstractNodeMessage)msgSendReqList.get(i);
            if (sendMessage == null) {
                MHH.debug("電文がNULLのため、送信はされません。");
                continue;
            }

            try {
                // 送信依頼されている電文の種類によって、通信SVのIPアドレスを取得する方法が変わります。
                if (sendMessage instanceof MureCommTrblNoticeBO) {
                    // MURE通信異常通知電文の場合
                    mediationIpAddress = getMediationIpAddress(conn, (MureCommTrblNoticeBO)sendMessage);
                } else if (sendMessage instanceof SnmpCommTrblNoticeBO) {
                    // SNMP通信異常通知電文の場合
                    mediationIpAddress = getMediationIpAddress(conn, (SnmpCommTrblNoticeBO)sendMessage);
                } else if (sendMessage instanceof DtDiAlarmNoticeBO) {
                    // DT/DI警報通知電文の場合
                    mediationIpAddress = getMediationIpAddress(conn, (DtDiAlarmNoticeBO)sendMessage);
                } else if (sendMessage instanceof DiAlarmNoticeBO) {
                    // DI発生警報通知電文の場合
                    mediationIpAddress = getMediationIpAddress(conn, (DiAlarmNoticeBO)sendMessage);

                    // 故障管理ID:0001851 追加開始
                    if (i + 1 < msgSendReqList.size()) {
                        // 電文リストに送信電文が残っている場合です。
                        AbstractNodeMessage dtdiMessage =
                                        (AbstractNodeMessage) msgSendReqList.get(i + 1);
                        if (dtdiMessage instanceof DtDiAlarmNoticeBO) {
                            // DT/DI警報通知情報が連続で電文リストに格納されている場合です。
                            if (MHH.isDebug()) {
                                MHH.debug("遠隔試験更新／診断情報採取要求通知電文生成");
                            }

                            // 遠隔試験更新／診断情報採取要求通知電文の電文共通ヘッダを設定します。
                            RemoteTestRestrictBO restrictBO = new RemoteTestRestrictBO();
                            restrictBO.setSenderFunctionId(
                                    new SenderFunctionId(
                                            FunctionConstants.ALARM_ANALYZE_ENTRY_ID));
                            restrictBO.setSenderFunctionName(
                                    new SenderFunctionName(
                                            FunctionConstants.ALARM_ANALYZE_ENTRY_NM));

                            // DI発生警報情報を遠隔試験DT復旧/DI発生警報通知電文に設定します。
                            DiAlarmNoticeBO diNoticeBO = (DiAlarmNoticeBO) sendMessage;
                            restrictBO.setOpcSbtCd(
                                    new OpcSbtCd(diNoticeBO.getOpcSbtCd().getValue()));
                            restrictBO.setDiGroupList(diNoticeBO.getGroupList());

                            // DT/DI警報通知情報を遠隔試験DT復旧/DI発生警報通知電文に設定します。
                            DtDiAlarmNoticeBO dtdiNoticeBO = (DtDiAlarmNoticeBO) dtdiMessage;
                            restrictBO.setDtDiGroupList(dtdiNoticeBO.getGroupList());

                            // 遠隔試験更新／診断情報採取要求通知電文を送信電文として設定します。
                            sendMessage = restrictBO;

                            // 電文リストの次の電文(DT/DI警報通知情報)は処理済みの為、
                            // ループで処理されないようにインデックスを変更します。
                            i++;
                        }
                    }
                    // 故障管理ID:0001851 追加終了

                } else if (sendMessage instanceof InitInfoGetReqRequestBO) {
                    if (MHH.isDebug()) {
                        MHH.debug(sendMessage.toString());
                    }
                    // 初期情報取得要求電文の場合
                    mediationIpAddress = getMediationIpAddress(conn, (InitInfoGetReqRequestBO)sendMessage);

                    // CWK2-0040S後 追加開始
                    //通信サーバへと電文送信を行います
                    sendInitInfoToMediation(conn, mediationIpAddress, (InitInfoGetReqRequestBO)sendMessage);
                    //上記処理にて送信処理を行っている為、次電文へ処理を移動します
                    continue;
                    // CWK2-0040S後 追加終了

                } else {
                    // 処理できない型の電文の場合：ありえないはず。
                    MHH.debug("この型の電文は処理できません。：" + sendMessage.getClass().getName());
                    continue;
                }

           } catch (EscapeBusinessComponentException escEx) {
                // 電文を送信せずに破棄する場合：次の電文を処理します
                if (MHH.isDebug()) {
                    MHH.debug("EscapeBusinessComponentExceptionでキャッチされました。");
                }
                continue;
            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            // スーパークラスのメソッドを使用して送信します。例外は返ってきません。
            sendToMediationServer(mediationIpAddress, sendMessage);
        }

        // 送信したので電文リストを空にします。
        msgSendReqList.clear();
        if (MHH.isDebug()) {
            MHH.debug("msgSendReqListのサイズ[" + msgSendReqList.size() + "]");
        }
        context.put(MSG_REQ_KEY, msgSendReqList);
    }

    /**
     * <p>[概 要] MURE通信異常通知電文の送信先となる通信SVのIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB接続
     * @param msg 送信するMURE通信異常通知電文
     * @return 通信SVのIPアドレス
     * @throws SQLException DBエラーが発生した場合
     * @throws EscapeBusinessComponentException IPアドレスが取得できなかった場合
     */
    private String getMediationIpAddress(DBConnection conn, MureCommTrblNoticeBO msg)
            throws SQLException, EscapeBusinessComponentException {

        // 取得した通信SVのIPアドレスを格納します。
        String mediationIpAddress = null;

        ArrayList resultList = null;

        // センタ接続装置の場合
        if (!msg.getCenterDivId().isNull()) {

            // 電文からセンタ接続装置IDを取得します。
            String centerDivId = msg.getCenterDivId().getValue();
            // センタ接続装置IDを元に、通信SVのIPアドレスを取得します。
            mediationIpAddress = MediationServerResolver.resolveByCenterDivId(conn, centerDivId);

            if (mediationIpAddress == null) {
                // IPアドレスが取得できなかった場合：エラーログ出力の上、この電文は破棄
                String[] messageValue = new String[]{centerDivId};
                // CWK2-0036 FC2 修正行
                //writeErrorLog("LA00009", messageValue);
                writeWarningLog("LA00009", messageValue);
                throw new EscapeBusinessComponentException();
            }

        // 情報転送装置の場合
        } else if (!msg.getXferId().isNull()) {

            XferId xferId = msg.getXferId();

            AbstractSelectDAO ipSelectDAO = new XferMediationIpSelectDAO();
            resultList = (ArrayList)ipSelectDAO.select(conn, xferId);

            // IPアドレスが取得できなかった場合：エラーログ出力の上、この電文は破棄
            if (resultList == null) {
                String[] messageValue = new String[]{xferId.getValue()};
                // CWK2-0044 FC2 修正行
                //writeErrorLog("LA00025", messageValue);
                writeWarningLog("LA00025", messageValue);
                throw new EscapeBusinessComponentException();
            }
            mediationIpAddress = (String)resultList.get(0);

        // 情報転送装置ユニットの場合
        } else if (!msg.getXferunitId().isNull()) {

            XferunitId xferunitId = msg.getXferunitId();

            AbstractSelectDAO ipSelectDAO = new XferunitMediationIpSelectDAO();
            resultList = (ArrayList)ipSelectDAO.select(conn, xferunitId);

            // IPアドレスが取得できなかった場合：エラーログ出力の上、この電文は破棄
            if (resultList == null) {
                String[] messageValue = new String[]{xferunitId.getValue()};
                // CWK2-0045 FC2 修正行
                //writeErrorLog("LA00026", messageValue);
                writeWarningLog("LA00026", messageValue);
                throw new EscapeBusinessComponentException();
            }
            mediationIpAddress = (String)resultList.get(0);

        // 監視装置の場合
        } else if (!msg.getSotiId().isNull()) {

            SotiId sotiId = msg.getSotiId();

            AbstractSelectDAO ipSelectDAO = new MediationIpSelectDAO();
            resultList = (ArrayList)ipSelectDAO.select(conn, sotiId);

            // IPアドレスが取得できなかった場合：エラーログ出力の上、この電文は破棄
            if (resultList == null) {
                String[] messageValue = new String[]{sotiId.getValue()};
                // CWK2-0039 FC2 修正行
                //writeErrorLog("LA00015", messageValue);
                writeWarningLog("LA00015", messageValue);
                throw new EscapeBusinessComponentException();
            }
            mediationIpAddress = (String)resultList.get(0);
        }


        MHH.debug("[MURE通信異常通知電文] IP = " + mediationIpAddress);

        return mediationIpAddress;
    }

    /**
     * <p>[概 要] SNMP通信異常通知電文の送信先となる通信SVのIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB接続
     * @param msg 送信するSNMP通信異常通知電文
     * @return 通信SVのIPアドレス
     * @throws SQLException DBエラーが発生した場合
     * @throws EscapeBusinessComponentException IPアドレスが取得できなかった場合
     */
    private String getMediationIpAddress(DBConnection conn, SnmpCommTrblNoticeBO msg)
            throws SQLException, EscapeBusinessComponentException {

        // 電文から監視装置IDを取り出します。
        // リストで持っているため、最初のひとつを採用します。
        SotiId sotiId = msg.getSotiId();

        AbstractSelectDAO ipSelectDAO = new SNMPMediationIpSelectDAO();
        ArrayList resultList = (ArrayList)ipSelectDAO.select(conn, sotiId);

        // IPアドレスが取得できなかった場合：エラーログ出力の上、この電文は破棄
        if (resultList == null) {
            String[] messageValue = new String[]{msg.getSotiId().getValue()};
            // CWK2-0039 FC2 修正行
            //writeErrorLog("LA00015", messageValue);
            writeWarningLog("LA00015", messageValue);
            throw new EscapeBusinessComponentException();
        }

        MHH.debug("[SNMP通信異常通知電文] IP = " + (String)resultList.get(0));

        // 検索結果はひとつしか返ってきません。
        return (String)resultList.get(0);
    }

    /**
     * <p>[概 要] DT/DI警報通知電文の送信先となる通信SVのIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB接続
     * @param msg 送信するDT/DI警報通知電文
     * @return 通信SVのIPアドレス
     * @throws SQLException DBエラーが発生した場合
     * @throws EscapeBusinessComponentException IPアドレスが取得できなかった場合
     */
    private String getMediationIpAddress(DBConnection conn, DtDiAlarmNoticeBO msg)
            throws SQLException, EscapeBusinessComponentException {

        // 電文から監視装置IDを取り出します。
        // リストで持っているため、最初のひとつを採用します。
        SotiId sotiId = ((DtDiAlarmNoticeGroup)msg.getGroupList().get(0)).getSotiId();

        BusinessComponentContext context = getBusinessComponentContext();
        MsgAlarmInfoBO getMsg = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        ArrayList resultList = null;
        if (getMsg.getMsgKind().isSnmpGroundChg()) {
            AbstractSelectDAO ipSelectDAO = new SNMPMediationIpSelectDAO();
            resultList = (ArrayList)ipSelectDAO.select(conn, sotiId);
        } else {
            AbstractSelectDAO ipSelectDAO = new MediationIpSelectDAO();
            resultList = (ArrayList)ipSelectDAO.select(conn, sotiId);
        }

        // IPアドレスが取得できなかった場合：エラーログ出力の上、この電文は破棄
        if (resultList == null) {
            String[] messageValue = new String[]{sotiId.getValue()};
            // CWK2-0039 FC2 修正行
            //writeErrorLog("LA00015", messageValue);
            writeWarningLog("LA00015", messageValue);
            throw new EscapeBusinessComponentException();
        }

        MHH.debug("[DT/DI警報通知電文] IP = " + (String)resultList.get(0));

        // 検索結果はひとつしか返ってきません。
        return (String)resultList.get(0);
    }

    /**
     * <p>[概 要] DI発生警報通知電文の送信先となる通信SVのIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB接続
     * @param msg 送信するDT/DI警報通知電文
     * @return 通信SVのIPアドレス
     * @throws SQLException DBエラーが発生した場合
     * @throws EscapeBusinessComponentException IPアドレスが取得できなかった場合
     */
    private String getMediationIpAddress(DBConnection conn, DiAlarmNoticeBO msg)
            throws SQLException, EscapeBusinessComponentException {

        // 電文から監視装置IDを取り出します。
        // リストで持っているため、最初のひとつを採用します。
        SotiId sotiId = ((DiAlarmNoticeGroup)msg.getGroupList().get(0)).getSotiId();

        AbstractSelectDAO ipSelectDAO = new MediationIpSelectDAO();
        ArrayList resultList = (ArrayList)ipSelectDAO.select(conn, sotiId);

        // IPアドレスが取得できなかった場合：エラーログ出力の上、この電文は破棄
        if (resultList == null) {
            String[] messageValue = new String[]{sotiId.getValue()};
            // CWK2-0039 FC2 修正行
            //writeErrorLog("LA00015", messageValue);
            writeWarningLog("LA00015", messageValue);
            throw new EscapeBusinessComponentException();
        }

        MHH.debug("[DI発生警報通知電文] IP = " + (String)resultList.get(0));

        // 検索結果はひとつしか返ってきません。
        return (String)resultList.get(0);
    }

    /**
     * <p>[概 要] 初期情報取得要求電文の送信先となる通信SVのIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB接続
     * @param msg 送信する初期情報取得要求電文
     * @return 通信SVのIPアドレス
     * @throws SQLException DBエラーが発生した場合
     * @throws EscapeBusinessComponentException IPアドレスが取得できなかった場合
     */
    private String getMediationIpAddress(DBConnection conn, InitInfoGetReqRequestBO msg)
            throws SQLException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("START: 初期情報要求電文時のIPアドレス取得メソッド");
        }
        XferId xferId = msg.getXferId();

        AbstractSelectDAO ipSelectDAO = new XferMediationIpSelectDAO();
        ArrayList resultList = (ArrayList)ipSelectDAO.select(conn, xferId);

        // IPアドレスが取得できなかった場合：エラーログ出力の上、この電文は破棄
        if (resultList == null) {
            String[] messageValue = new String[]{xferId.getValue()};
            // CWK2-0044 FC2 修正行
            //writeErrorLog("LA00025", messageValue);
            writeWarningLog("LA00025", messageValue);
            throw new EscapeBusinessComponentException();
        }

        MHH.debug("[初期情報取得要求電文] IP = " + (String)resultList.get(0));

        // 検索結果はひとつしか返ってきません。
        return (String)resultList.get(0);
    }

    /**
     * <p>[概 要] 初期情報取得要求電文受信時に通信SVへの電文送信を行います。</p>
     * <p>[詳 細] 取得した通信サーバIPを使用し、接続確認を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040S後 追加</p>
     * @param conn DB接続
     * @param mediationIpAddress 通信サーバIP
     * @param sendMessage 送信依頼電文
     * @throws SQLException DBエラーが発生した場合
     */
    private void sendInitInfoToMediation(DBConnection conn, String mediationIpAddress,
                                        InitInfoGetReqRequestBO sendMessage)
            throws SQLException {

        //通信サーバへの電文送信処理を実行します
        //戻り値は、通信サーバへ送信出来ていればTRUE・出来ていなければFALSE
        boolean sendtoServer = sendMessageToMediation(mediationIpAddress, sendMessage);

        //通信サーバへ電文を送信できなかった場合の処理です
        if (!sendtoServer) {

            //ホスト名を取得します
            HintClause hintClause = new HintClause();
            hintClause.setComment("INDEX(E_SERVER E_SERVER_U1)<MsgSendStartMediationBC>");
            SelectClause selClause = new SelectClause();
            selClause.column("A_HOST_NM");
            WhereClause where = new WhereClause();
            where.stringColumn("A_IP_ADDRESS").equal(mediationIpAddress);
            where.stringColumn("A_SERVER_SBT").equal(ServerSbtConstants.MEDIATION);

            Iterator it = null;
            //ホスト名
            String hostNm = "";
            //SQLExceptionの場合は空白を入力する
            try {
                it = SimpleSQLExecuter.select(
                        conn, "E_SERVER", selClause, where, hintClause).iterator();
            } catch (SQLException sqlEx) {
                //何も処理を行わない
            }

            //ＳＱＬ結果が取得できた場合、ホスト名を取得します
            if (it != null) {
                if (it.hasNext()) {
                    Map map = (HashMap)it.next();
                    hostNm = (map.get("A_HOST_NM")).toString();
                }
            }

            //WarningLog出力処理
            WarningLogHelper logHelper = new WarningLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(sendMessage.getUserId());
            logHelper.setMessageId(SEND_TO_INITINFO_MEDIATION_ERROR);
            logHelper.setMessageValues (new Object[] {mediationIpAddress, hostNm,
                           sendMessage.getIpAddress().getValue()});
            logHelper.writeLog();

        }else{
        	//通信サーバへ電文を送信できた場合の処理です
        	if(MHH.isDebug()){
        		MHH.debug("通信SVへ初期情報電文を送信しました");
        	}
        }

    }

}

/*
 * $Log: MsgSendStartMediationBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */