package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.systemalarmtest;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0126FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0126FC2 追加終了
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenKMCdConstants;
// CWK2-0131SI4 追加開始
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// CWK2-0131SI4 追加終了
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.common.items.SikenKMCd;
import jp.co.ntt_f.ops.message.eis.mure.SystemAlarmTestReplyBO;
import jp.co.ntt_f.ops.message.eis.node.SystemAlarmTestReplyInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] システム警報試験応答処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] システム警報試験応答処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/24 CWK2-0131 SI4 対応。
 *            2006/09/12 CWK2-0107FC2,CWK2-0126FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美 初版
 * @author 2006/5/24 野崎 啓史 CWK2-0131 SI4 バグ修正
 * @author 2006/09/12 内海 淳 CWK2-0107FC2,CWK2-0126FC2 対応
 */
final class SystemAlarmTestReplyBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestReplyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "A1859";

    /**
     * 実行機能名（処理名）：システム警報試験応答処理
     */
    private static final String FUNCTION_NAME = "システム警報試験応答処理";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージ ID です。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * DB 検索結果なしのメッセージ ID です。
     */
    private static final String ERR_DB = "LZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestReplyBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SystemAlarmTestReplyBC";

    // CWK2-0131SI4 追加開始
    /**
     * コード値（旧Ｂ系結果確認待ち）です。
     */
    private static final String CODE_PROP = "53";

    /**
     * 旧Ｂ系結果確認待ち時間のデフォルト値です。
     */
    private static final int DEFAULT_WAIT_TIME = 15;
    // CWK2-0131SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmTestReplyBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SystemAlarmTestReplyBC(BusinessComponentContext componentContext) {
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

        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 日報計測情報電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage = (IValidatable) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (!receivedMessage.isValid()) {
            // 不正電文の場合は処理異常ログを出力し処理終了
            writeErrorLogMsg(FUNCTION_NAME, ((SystemAlarmTestReplyBO) receivedMessage)
                            .getUserId());
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] システム警報試験応答処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException システム警報試験応答処理に失敗した場合
     * @throws EscapeBusinessComponentException システム警報試験応答処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // システム警報試験応答電文
        SystemAlarmTestReplyBO recvBO = (SystemAlarmTestReplyBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("システム警報試験応答電文：" + recvBO.toString());
        }

        try {

            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            String centerDivId = recvBO.getCenterDivId().getValue(); // センタ接続装置 ID を取得
            int reUaNo = recvBO.getReUaNo().getValue(); // RE・UA 番号を取得

            // 情報転送装置 ID の取得
            // 検索列
            SelectClause selClause = new SelectClause();
            selClause.column("A_XFER_ID");                   // 情報転送装置 ID
            selClause.column("A_BILL_ID");                   // ビル ID
            selClause.setDistinct(true);                    // 重複を省く
            // 検索条件
            WhereClause where = new WhereClause();
            where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);   // センタ接続装置 ID
            where.intColumn("A_XFERUA_NO").equal(reUaNo);               // 情報転送装置 UA
            where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON); // 現用フラグ「現用」
            // ヒント句
            HintClause hint = new HintClause();
            hint.setComment(DBUtil.createSelHintComment(PG_NAME));
            // SQL 発行
            Iterator it = SimpleSQLExecuter.select(conn, "E_XFER", selClause,
                                            where, new OrderByClause(), hint).iterator();
            if (!it.hasNext()) {
                // 該当データ無しの場合エラーログを出力して当処理を終了
                writeDBErrorLog(FUNCTION_NAME,
                                recvBO.getUserId(),
                                "E_XFER",
                                "A_CENTER_DIV_ID = " + centerDivId
                              + ", A_XFERUA_NO = " + reUaNo
                              + ", A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
                throw new EscapeBusinessComponentException();
            }
            HashMap data = (HashMap)it.next();

            String xferId = (String)data.get("A_XFER_ID");
            String billId = (String)data.get("A_BILL_ID");
            if (MHH.isDebug()) {
                MHH.debug("xferId = " + xferId);
                MHH.debug("billId = " + billId);
            }

            int sikenKMCd = recvBO.getSikenKMCd().getValue();

            // 処理結果が"正常"かつ試験結果が範囲外(X'00'～X'04'以外)の場合
            if (recvBO.getProcResult().isNormal()
                && !(sikenKMCd == SikenKMCdConstants.NOMAL
                || sikenKMCd == SikenKMCdConstants.MJ
                || sikenKMCd == SikenKMCdConstants.MN
                || sikenKMCd == SikenKMCdConstants.MJ_MN)) {

                // エラーログ出力
                writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());

                // システム警報試験管理更新
                SystemAlarmTestManageErrorCdUpdBO updBO = new SystemAlarmTestManageErrorCdUpdBO();
                updBO.setCenterDivId(centerDivId);
                updBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                updBO.setTime(recvBO.getClockInfo().toDBValue());
                updBO.setJyotaisbtFlg(JyotaiSbtFlgConstants.MID);
                updBO.setErrorCd(ErrorCdConstants.SERVER_RES_ERROR);

                // レコード更新者には機能IDを設定する
                updBO.setRecUpdateId(FUNCTION_ID);

                // CWK2-0131SI4 追加開始
                updBO.setWaitTime(MultipurpCodeManager.getTimerProperty(conn,
                        MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL, CODE_PROP,
                        MultipurpCodeManager.CODE_PROP1, DEFAULT_WAIT_TIME));
                // CWK2-0131SI4 追加終了

                SystemAlarmTestManageErrorCdUpdDAO updDAO
                            = new SystemAlarmTestManageErrorCdUpdDAO(recvBO.getUserId());
                if (MHH.isDebug()) {
                    MHH.debug("システム警報試験管理更新条件：" + updBO.toString());
                }

                updDAO.update(conn, updBO, true);

                // 更新結果をコミットさせるため、EscapeBusinessComponentException
                // は、スローしません。処理を終了します。
            } else {

                // システム警報試験応答情報電文
                SystemAlarmTestReplyInfoBO sendBO = new SystemAlarmTestReplyInfoBO();

                // ビル ID
                sendBO.setBillId(new BillId(billId));
                // 情報転送装置 ID
                sendBO.setXferId(new XferId(xferId));
                // 時計情報
                sendBO.setClockInfo(recvBO.getClockInfo());
                // エラーコード
                sendBO.setErrCd(recvBO.getErrCd());
                // 試験結果
                if (recvBO.getProcResult().isNormal()) {
                    sendBO.setSikenKMCd(recvBO.getSikenKMCd());
                } else {
                    sendBO.setSikenKMCd(new SikenKMCd(SikenKMCdConstants.MJ_MN));
                }

                // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
                // 取得します。
                sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                if (MHH.isDebug()) {
                    MHH.debug("システム警報試験応答情報電文：" + sendBO.toString());
                }
                try {
                    // 配信・業務サーバへ電文を送信
                    sendToOperationServer(sendBO);
                } catch (ComwareEisConnectionException connEx) {
                    // EIS 通信異常
                    //CWK2-0107FC2 修正開始
                    //// 致命的エラーログ出力
                    //writeFatalErrorLog(recvBO.getUserId(),
                    //                ERR_COMMUNICATION,
                    //                new String[] {"通信サーバ～配信・業務サーバ"},
                    //                connEx);
                    //CWK2-0107FC2 修正終了
                    writeErrorLog(recvBO.getUserId(),
                                    ERR_COMMUNICATION,
                                    new String[] {"通信サーバ～配信・業務サーバ"},
                                    connEx);
                    throw new EscapeBusinessComponentException();
                }
            }
        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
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

        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザ ID
     */
    private static void writeErrorLogMsg(String functionName, String userId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] DB 検索結果がない場合の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザ ID
     * @param table テーブル名
     * @param key 検索キー
     */
    private static void writeDBErrorLog(String functionName, String userId, String table,
                    String key) {
        //CWK2-0126FC2 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        //CWK2-0126FC2 修正終了
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_DB);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
    }
}

/*
 * $Log: SystemAlarmTestReplyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
