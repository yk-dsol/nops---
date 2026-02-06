package jp.co.ntt_f.ops.publishing.bizcomponent.remotectrl.remotectrlsetup.aircontemptsetupvaltrblpublish;

import java.sql.SQLException;
import java.util.ArrayList;
// CWK2-0234 SI4 削除開始
//import java.util.HashMap;
//import java.util.Iterator;
// CWK2-0234 SI4 削除終了
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0234 SI4 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
//CWK2-0234 SI4 追加開始
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0234 SI4 削除開始
//import jp.co.ntt_f.ops.base.util.db.HintClause;
//import jp.co.ntt_f.ops.base.util.db.SelectClause;
//import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
//import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0234 SI4 削除終了
// CWK2-0135FC2 修正開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0135FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
//CWK2-0234 SI4 追加開始
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
//CWK2-0234 SI4 追加終了
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.aircontemptsetupvaltrblnotice.AirconTemptSetupValTrblNoticeBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.aircontemptsetupvaltrblnotice.MACSAirconSetupValTrblPublishMsgBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 空調温度設定値異常配信処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 空調温度設定値異常配信処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/15 CWK2-0234 SI4 対応。
 *            2006/09/20 CWK2-0135 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/05/15 梅崎 聡 CWK2-0234 SI4 故障対応
 * @author 2006/09/20 野崎 啓史 CWK2-0135 FC2 故障対応
 */
final class AirconTemptSetupValTrblPublishBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValTrblPublishBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "D0109";

    /**
     * 実行機能名（処理名）：空調温度設定値異常配信処理
     */
    private static final String FUNCTION_NAME = "空調温度設定値異常配信処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 該当データなしのメッセージIDです。
     */
    private static final String ERR_NOTFOUND = "LZ00108";

    /**
     * メッセージIDです。
     */
    private static final String MSG_ID = "CD04016";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AirconTemptSetupValTrblPublishBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AirconTemptSetupValTrblPublishBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValTrblPublishBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupValTrblPublishBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context
        .get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

    }


    /**
     * <p>[概 要] 空調温度設定値異常配信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 空調温度設定値異常配信処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調温度設定値異常配信処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 空調温度設定値異常通知電文
        AirconTemptSetupValTrblNoticeBO recvBO = (AirconTemptSetupValTrblNoticeBO) context
                        .get(ICsMessage.RESPONSE_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("空調温度設定値異常通知電文：" + recvBO.toString());
        }

        DBConnection conn = null;

        try {

            // ＤＢコネクションの取得
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 配信先端末の特定
            List termList = specifyDelivTerm(conn, recvBO);

            String termId = null;
            MACSAirconSetupValTrblPublishMsgBO sendBO = new MACSAirconSetupValTrblPublishMsgBO();

            // メッセージの組み立て
            String msg = MessageHandlerUtil.getMessage(MSG_ID, new Object[] {
                    recvBO.getSitenNm(), recvBO.getEigyoNm(),
                    recvBO.getScNm(), recvBO.getBillNm(),
                    recvBO.getSotNm1(), recvBO.getSotNm2(),
                    String.valueOf(recvBO.getGoki()), recvBO.getZoneNo()});

            // ＣＳ非同期通信電文の共通情報を設定する。
            // クライアントＩＤは再設定するのでここではnullにする。
            sendBO = (MACSAirconSetupValTrblPublishMsgBO)createAsynchroMessage(null, sendBO);
            // 東西OPC識別ID
            sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());
            // 送信元機能ID
            sendBO.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            sendBO.setSenderFunctionName(FUNCTION_NAME);
            // 処理結果（異常）
            sendBO.setProcessResult(ProcessResultConstants.ERROR);
            // メッセージＩＤ（CD04016)
            sendBO.setDialogMessageId(MSG_ID);
            // メッセージ
            sendBO.setDialogMessage(msg);

            for (int i = 0; i < termList.size(); i++) {

                termId = ((MonitorTermInfoGetBO)termList.get(i)).getTermId();
                // クライアントID
                sendBO.setClientId(termId);
                // 端末管理ID
                sendBO.setTermId(termId);

                if (MHH.isDebug()) {
                    MHH.debug("ＭＡＣＳ空調設定値異常配信電文：" + sendBO.toString());
                }
                // 監視端末へ電文送信
                sendSpecificTerminal(termId, sendBO);
            }

        } catch (SQLException e) {

            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 配信先端末の特定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値異常通知電文
     * @return 配信先端末
     * @throws SQLException 配信先端末の取得に失敗した場合
     * @throws EscapeBusinessComponentException 配信先端末の取得に失敗した場合
     */
    private List specifyDelivTerm(
            DBConnection conn,
            AirconTemptSetupValTrblNoticeBO recvBO)
    throws SQLException, EscapeBusinessComponentException {

        List termList = null;

        do  {

            // 監視端末情報を取得する
            termList = getMonitorTermInfo(conn, recvBO);
            if (!termList.isEmpty()) {
                // CWK2-0234 SI4 追加開始
                if (!chkIpAddress(termList)) {
                    // ＩＰアドレスが自サーバと違う場合
                    termList = new ArrayList();
                }
                // CWK2-0234 SI4 追加終了
                break;
            }

            // ピンポイント設定を取得する
            termList = getPinpoint(conn, recvBO);
            if (!termList.isEmpty()) {
                // CWK2-0234 SI4 追加開始
                if (!chkIpAddress(termList)) {
                    // ＩＰアドレスが自サーバと違う場合
                    termList = new ArrayList();
                }
                // CWK2-0234 SI4 追加終了
                break;
            }

            // 端末管理情報を取得する
            termList = getTermManageInfo(conn, recvBO);
            // CWK2-0234 SI4 修正開始
//          if (termList.isEmpty()) {
            if (!termList.isEmpty()) {
                if (!chkIpAddress(termList)) {
                    // ＩＰアドレスが自サーバと違う場合
                    termList = new ArrayList();
                }
            } else {
            // CWK2-0234 SI4 修正終了

                // エラーログ出力
                // CWK2-0234 SI4 修正開始
//              String table = "E_TERM";
                String table = "E_TERM, E_DELY_TERM, E_SERVER C";
                // CWK2-0234 SI4 修正数量
                StringBuffer key = new StringBuffer();
                // CWK2-0234 SI4 修正開始
//              key.append("A_KTERM_SBT = ");
//              key.append(KTermSbtConstants.SPARE);
//              key.append(", A_TERM_POS_CD = ");
//              key.append(TermPosCdConstants.INDIVIDUAL);
                key.append("E_TERM.A_KTERM_SBT = ");
                key.append(KTermSbtConstants.SPARE);
                key.append(", E_TERM.A_TERM_POS_CD = ");
                key.append(TermPosCdConstants.INDIVIDUAL);
                key.append(", E_DELY_TERM.A_TERM_ID = ");
                key.append("E_TERM.A_TERM_ID");
                key.append(", E_SERVER.A_SERVERM_ID = ");
                key.append("E_DELY_TERM.A_SERVERM_ID");
                key.append(", E_SERVER.A_SERVER_SBT = ");
                key.append(ServerSbtConstants.PUBLISHING);
                // CWK2-0234 SI4 修正終了
                // CWK2-0135FC2 修正行
                //writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                writeWarningLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                            ERR_NOTFOUND, new Object[] {table, key.toString()});
                throw new EscapeBusinessComponentException();
            }
        } while(false);

        return termList;
    }


    /**
     * <p>[概 要] 監視端末情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値異常通知電文
     * @return 配信先端末
     * @throws SQLException 監視端末情報の取得に失敗した場合
     */
    private List getMonitorTermInfo(
            DBConnection conn,
            AirconTemptSetupValTrblNoticeBO recvBO)
    throws SQLException {

        MonitorTermInfoGetBO getBO = new MonitorTermInfoGetBO();

        getBO.setSitenCd(recvBO.getSitenCd());              // ブロック支店ＣＤ
        getBO.setEigyoCd(recvBO.getEigyoCd());              // 県域支店ＣＤ
        getBO.setScCd(recvBO.getScCd());                    // サービスセンタＣＤ
        getBO.setBillId(recvBO.getBillId());                // ビルＩＤ

        MonitorTermInfoGetDAO getDAO =
                    new MonitorTermInfoGetDAO(recvBO.getUserId());

        return (List) getDAO.select(conn, getBO);
    }


    /**
     * <p>[概 要] ピンポイント情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値異常通知電文
     * @return 配信先端末
     * @throws SQLException ピンポイント情報の取得に失敗した場合
     */
    private List getPinpoint(
            DBConnection conn,
            AirconTemptSetupValTrblNoticeBO recvBO)
    throws SQLException {

        MonitorTermInfoGetBO getBO = new MonitorTermInfoGetBO();

        getBO.setSitenCd(recvBO.getSitenCd());              // ブロック支店ＣＤ
        getBO.setEigyoCd(recvBO.getEigyoCd());              // 県域支店ＣＤ
        getBO.setScCd(recvBO.getScCd());                    // サービスセンタＣＤ
        getBO.setBillId(recvBO.getBillId());                // ビルＩＤ

        PpntSetupGetDAO getDAO =
                    new PpntSetupGetDAO(recvBO.getUserId());

        return (List) getDAO.select(conn, getBO);
    }


    /**
     * <p>[概 要] 端末管理情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値異常通知電文
     * @return 配信先端末
     * @throws SQLException 端末管理情報の取得に失敗した場合
     */
    private List getTermManageInfo(
            DBConnection conn,
            AirconTemptSetupValTrblNoticeBO recvBO)
    throws SQLException {

        // CWK2-0234 SI4 修正開始
//      String termId = null;
//      List termList = new ArrayList();
//
//      // 端末管理情報を取得する
//      SelectClause select = new SelectClause();
//      WhereClause where = new WhereClause();
//      HintClause hint = new HintClause();
//      hint.setComment(HINT_SEL);
//
//      select.column("A_TERM_ID");     // 端末管理ＩＤ
//
//      where.intColumn("A_KTERM_SBT").equal(KTermSbtConstants.SPARE);          // 監視端末種別ＣＤ
//      where.intColumn("A_TERM_POS_CD").equal(TermPosCdConstants.INDIVIDUAL);  // 端末状態ＣＤ
//
//      Iterator it = SimpleSQLExecuter.select(conn, "E_TERM", select, where, hint).iterator();
//
//      while (it.hasNext()) {
//          termId = ((String)((HashMap)it.next()).get("A_TERM_ID"));
//          MonitorTermInfoGetBO getBO = new MonitorTermInfoGetBO();
//          getBO.setTermId(termId);
//          termList.add(getBO);
//      }
//
//      return termList;

        MonitorTermInfoGetBO getBO = new MonitorTermInfoGetBO();

        TermManageInfoGetDAO getDAO =
                    new TermManageInfoGetDAO(recvBO.getUserId());

        return (List) getDAO.select(conn, getBO);
        // CWK2-0234 SI4 修正終了
    }


    /**
     * <p>[概 要] ＩＰアドレスのチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0234SI4対応により追加。</p>
     * @param termList 検索結果（ＩＰアドレス）
     * @return 自サーバーとのＩＰアドレス比較結果
     */
    private boolean chkIpAddress(List termList) {

        boolean chkFlg = false;

        // 自サーバーＩＰアドレス
        String mSrvIpAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        // 検索ＩＰアドレス
        String ipAddress = null;

        for (int i = 0; i < termList.size(); i++) {

            ipAddress = ((MonitorTermInfoGetBO)termList.get(i)).getIpAddress();

            if (mSrvIpAddress.equals(ipAddress)) {
                chkFlg = true;
                break;
            }
        }

        return chkFlg;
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

// CWK2-0135FC2 削除開始
//    /**
//     * <p>[概 要] エラーログを出力します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param functionName 実行機能名
//     * @param userId ユーザID
//     * @param msgId メッセージID
//     * @param msgValue メッセージの埋め込み値
//     */
//    public static void writeErrorLogMsg(
//            String functionName,
//            String userId,
//            String msgId,
//            Object[] msgValue) {
//
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(functionName);
//        logHelper.setUserId(userId);
//        logHelper.setMessageId(msgId);
//        if (msgValue != null) {
//            logHelper.setMessageValues(msgValue);
//        }
//        logHelper.writeLog();
//    }
// CWK2-0135FC2 削除終了

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0135 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージID
     * @param msgValue メッセージの埋め込み値
     */
    private void writeWarningLogMsg(
            String functionName,
            String userId,
            String msgId,
            Object[] msgValue) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgId);
        if (msgValue != null) {
            logHelper.setMessageValues(msgValue);
        }
        logHelper.writeLog();
    }
}

/*
 * $Log: AirconTemptSetupValTrblPublishBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
