package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryReqBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryTimeoutNoticeBO;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.SindanUmFlg;
import jp.co.ntt_f.ops.message.eis.mure.AutoRemoteTestCheckInfoBO;
import jp.co.ntt_f.ops.message.eis.mure.AutoRemoteTestCheckInfoExtrReqBO;
import jp.co.ntt_f.ops.message.eis.node.AutoRemoteTestCollectEndBO;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.ShindanG;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
// CWK2-0122FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] 自動遠隔試験診断情報採取処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動遠隔試験診断情報採取処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/04 CWK2-0004 SI4 対応。
 *            2006/05/08 CWK2-0253 SI4 対応。
 *            2006/05/29 CWK2-0307 SI4 対応。
 *            2006/08/04 CWK2-0095 MA 対応。
 *            2006/09/04 CWK2-0113 MA 対応。
 *            2006/09/15 CWK2-0099 FC2, CWK2-0122 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/04/04 藤本 薫 CWK2-0004 SI4 バグ修正
 * @author 2006/05/08 野崎 啓史 CWK2-0253 SI4 バグ修正
 * @author 2006/05/29 野崎 啓史 CWK2-0307 SI4 バグ修正
 * @author 2006/08/04 野崎 啓史 CWK2-0095 MA バグ修正
 * @author 2006/09/04 野崎 啓史 CWK2-0113 MA 故障対応
 * @author 2006/09/15 野崎 啓史 CWK2-0099 FC2, CWK2-0122 FC2 故障対応
 */
final class AutoRemoteTestCheckInfoExtrBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestCheckInfoExtrBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1858";

    /**
     * 実行機能名（処理名）：自動遠隔試験診断情報採取処理
     */
    private static final String FUNCTION_NAME = "自動遠隔試験診断情報採取処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 該当データなしのメッセージIDです。
     */
    private static final String ERR_NOTFOUND = "LZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AutoRemoteTestCheckInfoExtrBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestCheckInfoExtrBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * 時計データの秒です。
     */
    private static final String TIME_SS = "00";

    /**
     * 形式１です。
     */
    private static final String FORM_1 = "1";

    /**
     * テキスト管理番号です。
     */
    private static final String INIT_COLLECT = "0";

    /**
     * 装置番号の親装置です。
     */
    private static final String SOUCHI_NO_PARENT = "00";

    /**
     * 診断グループ識別です。
     */
    private String shindanG = null;

    /**
     * ６０秒を示します。
     */
    private static final long SECOND = 60L;

    /**
     * ミリ秒を示します。
     */
    private static final long MILISECOND = 1000L;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestCheckInfoExtrBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestCheckInfoExtrBC(BusinessComponentContext componentContext) {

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
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 自動遠隔試験診断情報電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage = (IValidatable) context
        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        AutoRemoteTestCheckInfoBO recvBO = (AutoRemoteTestCheckInfoBO) receivedMessage;
        ProcResult result = recvBO.getProcResult();

        if (result.isNormal()) {
            if (!receivedMessage.isValid()) {
                // 不正電文の場合は処理異常ログを出力し処理終了
                writeErrorLogMsg(FUNCTION_NAME,
                        ((AutoRemoteTestCheckInfoBO) receivedMessage).getUserId(),
                        ERR_ABNORMAL_MSG_RECEIPT, null);
                throw new EscapeBusinessComponentException();
            }

            // CWK2-0095MA 追加開始
            if (!("0".equals(recvBO.getTextNo().getValue()) && recvBO.getKizokuFlg().isFinish())
                    && recvBO.getSindanInfo().isNull()) {
                // エラーログ出力
                writeErrorLogMsg(FUNCTION_NAME,
                        ((AutoRemoteTestCheckInfoBO) receivedMessage).getUserId(),
                        ERR_ABNORMAL_MSG_RECEIPT, null);
                throw new EscapeBusinessComponentException();
            }
            // CWK2-0095MA 追加終了

        } else {
            if (!recvBO.getCommonHeader().isValid()
                    || !recvBO.getReUaNo().isValid()
                    || !recvBO.getClockInfo().isValid()
                    || !recvBO.getProcResult().isValid()
                    || !recvBO.getChNo().isValid()
                    || !recvBO.getShoriNo().isValid()) {
                // 不正電文の場合は処理異常ログを出力し処理終了
                writeErrorLogMsg(FUNCTION_NAME,
                        ((AutoRemoteTestCheckInfoBO) receivedMessage).getUserId(),
                        ERR_ABNORMAL_MSG_RECEIPT, null);
                throw new EscapeBusinessComponentException();
            }
        }
    }

    /**
     * <p>[概 要] 自動遠隔試験診断情報採取処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験診断情報採取処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験診断情報採取処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 受信日時を取得
        Timestamp recvDate = new Timestamp(System.currentTimeMillis());
        if (MHH.isDebug()) {
            MHH.debug("受信日時：" + recvDate);
        }

        // 自動遠隔試験診断情報電文取得
        AutoRemoteTestCheckInfoBO recvBO = (AutoRemoteTestCheckInfoBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験診断情報電文：" + recvBO.toString());
        }

        try {

            // 継続フラグが「終了」かつ
            // テキスト管理番号が「０」の場合
            if (recvBO.getKizokuFlg().isFinish()
                    && recvBO.getTextNo().getValue().equals(INIT_COLLECT)) {

                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + "終了");
                }
                return;
            }

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 監視装置IDを取得する
            List sotiRecord = selectSotiId(conn, recvBO);
            AutoRemoteTestMonitorEquipIdGetBO equipBO = (AutoRemoteTestMonitorEquipIdGetBO)sotiRecord.get(0);

            if (MHH.isDebug()) {
                MHH.debug("監視装置情報：" + equipBO);
            }

            // 診断レコードの最新を取得する
            List checkRecordNewst = selectCheckNewst(conn, recvBO, equipBO.getSotiId());
            CheckTableNewstGetBO checkNewst = null;
            if (!checkRecordNewst.isEmpty()) {
                checkNewst = (CheckTableNewstGetBO)checkRecordNewst.get(0);
                if (checkNewst.getKizokuFlg() == KizokuFlgConstants.FLAG_OFF) {
                    // 継続フラグが「継続なし」の場合は、前診断情報なしとする
                    checkNewst = null;
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("前診断情報：" + checkNewst);
            }

            ErrCd errCd = recvBO.getErrCd();
            // CWK2-0004 SI4 修正開始
            // if (checkNewst == null || checkNewst.getErrorCd().equals(ErrorCdConstants.NORMAL)) {
            //     // 前診断情報なし、または前診断情報・エラーCDが正常の場合
             if (checkNewst == null || checkNewst.getErrorCd().equals(ErrorCdConstants.NORMAL)
              || !checkNewst.getErrorCd().equals(errCd.toDBValue())) {
                 // 前診断情報なし、前診断情報・エラーCDが「正常」、
                 // または前診断・エラーCD≠自動遠隔試験診断情報・エラーコードの場合
            // CWK2-0004 SI4 修正終了

                // 子監視装置ID
                List childSoti = null;
                if (recvBO.getProcResult().isNormal()) {
                    if (recvBO.getSouchiNo().isChild()) {
                        // 子装置の監視装置IDを取得
                        childSoti = selectChildMonitorEquip(conn, recvBO, equipBO);
                        // 取得件数が０件の場合は以降の処理のためにnullにしておく
                        if (childSoti.isEmpty()) {
                            // 子装置の監視装置IDが取得できなかった場合はログ出力(LZ00108)
                            String table = "E_SOUCI_TREE, E_SOTI, E_SISNKAI, E_SISNJGSH, E_STFOOR, E_KIKIBILL";
                            StringBuffer key = new StringBuffer();
                            key.append("A_SOTI_ID = ");
                            key.append(equipBO.getSotiId());
                            key.append(", A_SOUCHI_NO = ");
                            key.append(recvBO.getSouchiNo().getValue());
                            // CWK2-0122FC2 修正行
                            //writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(), ERR_NOTFOUND,
                            writeWarningLogMsg(FUNCTION_NAME, recvBO.getUserId(), ERR_NOTFOUND,
                                                            new Object[] {table, key.toString()});

                            // 自動遠隔試験診断情報採取要求送信
                            sendAutoRemoteTestCheckInfo(conn, recvBO);
                            // 自動遠隔収集終了送信
                            sendAutoRemoteTestCollectEnd(conn, recvBO, equipBO.getSotiId(), checkNewst);

                            // 処理終了
                            return;
                        }
                    }
                }

                // 診断レコードを登録する
                insertCheckRec(conn, recvBO, equipBO, checkNewst, recvDate, childSoti);

                // CWK2-0113MA 追加行
                updateRequest(conn, equipBO.getSotiId());

                if (errCd.isTooManyRequests()
                 || errCd.isOperationWasRegulated()
                 || errCd.isCerealReRegulated()) {
                    // 自動遠隔試験診断情報・エラーコードが「要求数オーバー」「業務規制中」「シリアルRE規制中」の場合

                    // リトライタイムアウト依頼電文作成
                    RetryTimeoutNoticeBO timeoutBO = new RetryTimeoutNoticeBO();
                    timeoutBO.setUserId(recvBO.getUserId());
                    timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
                    timeoutBO.setOprtCd(RetryConstants.OPRT_CD_AUTO_REMOTE_CHECK);
                    timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
                    timeoutBO.setXferId(equipBO.getXferId());
                    timeoutBO.setReUaNo(recvBO.getReUaNo().getValue());
                    timeoutBO.setChNo(recvBO.getChNo().toDBValue());
                    timeoutBO.setShoriNo(recvBO.getShoriNo().toDBValue());
                    timeoutBO.setTextNo(0);
                    timeoutBO.setTimeoutBC(new AutoRemoteTestReplyRetryTimeoutBC());
                    context.put(RetryTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                    // リトライ要求処理
                    IBusinessComponent bc = new RetryReqBC(context);
                    bc.action();

                    // 処理終了
                    return;
                }

            } else {

                String beforeErrCd = checkNewst.getErrorCd();
                if ((beforeErrCd.equals(ErrorCdConstants.REQ_OVER)
                 || beforeErrCd.equals(ErrorCdConstants.BIZ_RGLT)
                 || beforeErrCd.equals(ErrorCdConstants.SERIAL_RE_RGLT))
                 && (errCd.isTooManyRequests()
                 || errCd.isOperationWasRegulated()
                 || errCd.isCerealReRegulated())) {
                    // 前診断・エラーCDが「要求数オーバー」「業務規制中」「シリアルRE規制中」かつ、
                    // 自動遠隔試験診断情報・エラーコードが「要求数オーバー」「業務規制中」「シリアルRE規制中」の場合

                    // 要求管理取得
                    int jyotaisbtFlg = getJyotaisbtFlg(conn, equipBO.getSotiId());

                    // 診断テーブル更新
                    updateCheck(conn, recvBO, recvDate, checkNewst.getSindanId(), jyotaisbtFlg);

                    // 要求管理取得
                    if (jyotaisbtFlg == JyotaiSbtFlgConstants.FIN) {
                        // 状態種別フラグが「完了」の場合
                        // 自動遠隔収集終了送信
                        sendAutoRemoteTestCollectEnd(conn, recvBO, equipBO.getSotiId(), checkNewst);
                        // 処理終了
                        return;
                    }
                }
            }

            if (errCd.isReCommunicationError()
             || errCd.isEquipmentCommunicationError()
             || errCd.isNoSuchRe()
             // CWK2-0113MA 追加開始
             || errCd.isNoSuchEquipment()
             // CWK2-0113MA 追加終了
             || errCd.isUnavailableEquipment()) {
                // 自動遠隔試験診断情報・エラーコードが
                // 「RE通信異常」「装置通信異常」「該当REなし」「装置無応答」の場合

                // 自動遠隔収集終了送信
                sendAutoRemoteTestCollectEnd(conn, recvBO, equipBO.getSotiId(), checkNewst);
                // 処理終了
                return;
            }

            if (recvBO.getKizokuFlg().isContinue()) {
                // 継続フラグが「継続あり」の場合
                // 自動遠隔試験診断情報採取要求送信
                if (sendAutoRemoteTestCheckInfo(conn, recvBO)) {
                    // 送信正常の場合
                    // 処理終了
                    return;
                } else {
                    // 送信異常の場合
                    // 自動遠隔収集終了送信
                    sendAutoRemoteTestCollectEnd(conn, recvBO, equipBO.getSotiId(), checkNewst);
                }

            } else if (recvBO.getKizokuFlg().isFinish() && !recvBO.getTextNo().getValue().equals(INIT_COLLECT)) {
                // 継続フラグが「終了」、かつテキスト管理番号が"0"以外の場合
                // 自動遠隔試験診断情報採取要求送信
                sendAutoRemoteTestCheckInfo(conn, recvBO);
                // 自動遠隔収集終了送信
                sendAutoRemoteTestCollectEnd(conn, recvBO, equipBO.getSotiId(), checkNewst);
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ParseException e) {
            // 電文異常
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(), ERR_ABNORMAL_MSG_RECEIPT, null);
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 状態種別フラグを取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 状態種別フラグ。レコードが取得できない場合、またはnullの場合はint型の論理的NULL値
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getJyotaisbtFlg(DBConnection conn, String sotiId) throws SQLException {

        SelectClause select = new SelectClause();
        select.column("A_JYOTAISBT_FLG");
        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", select, where, hint).iterator();
        int jyotaisbtFlg = NullValueConstants.INT_NULL;
        if (it.hasNext()) {
            jyotaisbtFlg = SimpleSQLExecuterUtil.getIntNull(((Map)it.next()).get("A_JYOTAISBT_FLG"));
        }

        if (MHH.isDebug()) {
            MHH.debug("状態種別フラグ：" + jyotaisbtFlg);
        }

        return jyotaisbtFlg;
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
     * <p>[概 要] 自動遠隔試験診断情報採取電文の送信を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験終了応答電文
     * @return 送信正常の場合はtrue、送信異常の場合はfalse
     * @throws SQLException 自動遠隔試験スケジュールの更新に失敗した場合
     */
    private boolean sendAutoRemoteTestCheckInfo(
            DBConnection conn,
            AutoRemoteTestCheckInfoBO recvBO)
    throws SQLException {

        try {

            // 自動遠隔試験診断情報採取要求電文作成
            AutoRemoteTestCheckInfoExtrReqBO sendBO = new AutoRemoteTestCheckInfoExtrReqBO();

            // RE・UA 番号
            sendBO.setReUaNo(recvBO.getReUaNo());
            // チャネル番号
            sendBO.setChNo(recvBO.getChNo());
            // 処理番号
            sendBO.setShoriNo(recvBO.getShoriNo());
            // テキスト管理番号
            sendBO.setTextNo(recvBO.getTextNo());

            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験診断情報採取要求電文：" + sendBO.toString());
            }

            // MURE/IMREへ電文送信
            sendToMureIndirectly(recvBO.getCenterDivId().getValue(), sendBO);

            return true;

        } catch (ComwareEisConnectionException e) {

            // CWK2-0099FC2 修正行
            //writeFatalErrorLog(recvBO.getUserId(),
            writeWarningLog(recvBO.getUserId(),
                    ERR_COMMUNICATION,
                    new String[] {"通信サーバ～ＭＵＲＥ"},
                    e);

            // 自動遠隔試験スケジュールを更新する
            updateAutoRemoteTestScdul(conn, recvBO);

            return false;
        }
    }


    /**
     * <p>[概 要] 自動遠隔試験収集終了電文の送信を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験診断情報電文
     * @param sotiId 監視装置ID
     * @param checkBO 前診断情報
     * @throws BusinessComponentException 自動遠隔試験収集終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験収集終了処理の実行に失敗した場合
     */
    private void sendAutoRemoteTestCollectEnd(
            DBConnection conn,
            AutoRemoteTestCheckInfoBO recvBO,
            String sotiId, CheckTableNewstGetBO checkBO)
    throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // 情報転送装置を取得
            List infoTransEquip = selectInfoTransEquipTableGet(conn, recvBO);

            // 該当データなしの場合
            if (infoTransEquip.isEmpty()) {

                String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置ID
                int reUANo = recvBO.getReUaNo().getValue();                 // RE・UA 番号

                // エラーログ出力
                String table = "E_XFER";
                StringBuffer key = new StringBuffer();
                key.append("A_CENTER_DIV_ID = ");
                key.append(centerDivId);
                key.append(", A_XFERUA_NO = ");
                key.append(reUANo);
                key.append(", A_GENYOU_FLG = 1");
                // CWK2-0122FC2 修正行
                //writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(), ERR_NOTFOUND,
                writeWarningLogMsg(FUNCTION_NAME, recvBO.getUserId(), ERR_NOTFOUND,
                                                    new Object[] {table, key.toString()});

                throw new EscapeBusinessComponentException();
            }

            // 自動遠隔試験収集終了電文作成
            AutoRemoteTestCollectEndBO sendBO = new AutoRemoteTestCollectEndBO();

            // 返却電文の編集
            String billId = ((InfoTransEquipTableGetBO)infoTransEquip.get(0)).getBillId();
            String xferId = ((InfoTransEquipTableGetBO)infoTransEquip.get(0)).getXferId();

            boolean isNormal = recvBO.getErrCd().isNormal();
            sendBO.setBillId(new BillId(billId));
            sendBO.setXferId(new XferId(xferId));
            sendBO.setSotiId(new SotiId(sotiId));
            if (isNormal) {
                if (shindanG == null) {
                    // CWK2-0004 SI4 修正開始
                    // if (checkBO != null) {
                    //     // 前診断がある場合
                    if (checkBO != null && checkBO.getErrorCd().equals(ErrorCdConstants.NORMAL)) {
                        // 前診断・エラーCDが「正常」の場合
                    // CWK2-0004 SI4 修正終了
                        sendBO.setShindanG(new ShindanG(checkBO.getShindanG()));
                    }
                } else {
                    sendBO.setShindanG(new ShindanG(shindanG));
                }
            }
            sendBO.setClockInfo(recvBO.getClockInfo());
            sendBO.setErrCd(recvBO.getErrCd());
            sendBO.setSerialChNo(new SerialChNo(recvBO.getChNo().toSerialChNo()));
            sendBO.setSindanUmFlg((isNormal && !sendBO.getShindanG().isNull())
                            ? SindanUmFlg.SINDANUM_ARI : SindanUmFlg.SINDANUM_NASI);

            // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
            // 取得します。
            sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());

            // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
            sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
            sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験収集終了電文：" + sendBO.toString());
            }
            // 業務サーバへ電文を送信
            sendToOperationServer(sendBO);

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ComwareEisConnectionException e) {

            // CWK2-0099FC2 修正行
            //writeFatalErrorLog(recvBO.getUserId(),
            writeErrorLog(recvBO.getUserId(),
                    ERR_COMMUNICATION,
                    new String[] {"通信サーバ～業務サーバ"},
                    e);

            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 自動遠隔試験スケジュールの更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験終了応答電文
     * @return 更新件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int updateAutoRemoteTestScdul(
            DBConnection conn,
            AutoRemoteTestCheckInfoBO recvBO)
    throws SQLException {

        AutoRemoteTestScdulTrblUpdBO scdulUpdBO = new AutoRemoteTestScdulTrblUpdBO();

        String centerDivId = recvBO.getCenterDivId().getValue();
        int reUANo = recvBO.getReUaNo().getValue();
        int serialChNo = recvBO.getChNo().toDBValue();

        scdulUpdBO.setCenterDivId(centerDivId);
        scdulUpdBO.setXferuaNo(reUANo);
        scdulUpdBO.setSerialChNo(serialChNo);
        scdulUpdBO.setRecUpdateId(FUNCTION_ID);

        AutoRemoteTestScdulTrblUpdDAO scdulUpdDAO =
                new AutoRemoteTestScdulTrblUpdDAO(recvBO.getUserId());

        return scdulUpdDAO.update(conn, scdulUpdBO, true);

    }


    /**
     * <p>[概 要] 情報転送装置の検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験応答電文
     * @return 情報転送装置
     * @throws SQLException 情報転送装置の検索に失敗した場合
     */
    private List selectInfoTransEquipTableGet(
            DBConnection conn,
            AutoRemoteTestCheckInfoBO recvBO)
    throws SQLException {

        // センタ接続装置 ID と RE・UA 番号から情報転送装置を検索し情報転送装置IDを取得する。
        InfoTransEquipTableGetBO infoTransEquipBO = new InfoTransEquipTableGetBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置ID
        int reUANo = recvBO.getReUaNo().getValue();                 // RE・UA 番号

        infoTransEquipBO.setCenterDivId(centerDivId);
        infoTransEquipBO.setXferuaNo(reUANo);
        infoTransEquipBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        infoTransEquipBO.setSerialChNo(recvBO.getChNo().toDBValue());
        infoTransEquipBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);

        InfoTransEquipTableGetDAO intoTransEquipDAO =
                    new InfoTransEquipTableGetDAO(recvBO.getUserId());

        return (List) intoTransEquipDAO.select(conn, infoTransEquipBO);
    }


    /**
     * <p>[概 要] 監視装置IDの検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験応答電文
     * @return 監視装置ID
     * @throws SQLException 監視装置の検索に失敗した場合
     * @throws BusinessComponentException 監視装置の検索に失敗した場合
     * @throws EscapeBusinessComponentException 監視装置の検索に失敗した場合
     */
    private List selectSotiId(
            DBConnection conn,
            AutoRemoteTestCheckInfoBO recvBO)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        List ret = null;

        // センタ接続装置ID, 情報転送装置UA, チャネル番号から監視装置IDを取得する。
        AutoRemoteTestMonitorEquipIdGetBO equipIdGetBO =
                new AutoRemoteTestMonitorEquipIdGetBO();

        // センタ接続装置ID
        String centerDivId = recvBO.getCenterDivId().getValue();
        // RE・UA番号
        int xferuaNo = recvBO.getReUaNo().getValue();
        // チャネル番号
        int serialChNo = recvBO.getChNo().toDBValue();

        equipIdGetBO.setCenterDivId(centerDivId);
        equipIdGetBO.setXferuaNo(xferuaNo);
        equipIdGetBO.setSerialChNo(serialChNo);

        AutoRemoteTestMonitorEquipIdGetDAO equipIdGetDAO =
                new AutoRemoteTestMonitorEquipIdGetDAO(recvBO.getUserId());

        ret = (List) equipIdGetDAO.select(conn, equipIdGetBO);

        // 該当データなしの場合
        if (ret.isEmpty()) {

            // エラーログ出力
            String table = "E_XFER, E_SOTI, E_KIKIBILL, E_SITEN, E_EIGYO, E_SC, E_STFOOR";
            StringBuffer key = new StringBuffer();
            key.append("A_CENTER_DIV_ID = ");
            key.append(centerDivId);
            key.append(", A_XFERUA_NO = ");
            key.append(xferuaNo);
            key.append(", A_GENYOU_FLG = 1");
            key.append(", A_SERIAL_CH_NO =");
            key.append(serialChNo);
            // CWK2-0122FC2 修正行
            //writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(), ERR_NOTFOUND,
            writeWarningLogMsg(FUNCTION_NAME, recvBO.getUserId(), ERR_NOTFOUND,
                                            new Object[] {table, key.toString()});

            throw new EscapeBusinessComponentException();
        }
        return ret;
    }


    /**
     * <p>[概 要] 診断レコードの検索を行います。</p>
     * <p>[詳 細] 最新の診断レコードを取得し、返却します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験応答電文
     * @param sotiId 監視装置ID
     * @return 最新の診断レコード
     * @throws SQLException 診断の検索に失敗した場合
     * @throws ParseException 時計情報の変換に失敗した場合
     */
    private List selectCheckNewst(
            DBConnection conn,
            AutoRemoteTestCheckInfoBO recvBO,
            String sotiId)
    throws SQLException, ParseException {

        // 監視装置ID, 時計情報から最新の診断レコードを取得する。
        CheckTableNewstGetBO checkNewstGetBO = new CheckTableNewstGetBO();

        Timestamp clock = recvBO.getClockInfo().toDBValue();

        checkNewstGetBO.setSotiId(sotiId);
        // CWK2-0004 SI4 追加行
        checkNewstGetBO.setSikibetuFlg(SikibetuFlgConstants.AUTO_REMOTE_TEST_CHECK);
        checkNewstGetBO.setMaxTime(clock);
        checkNewstGetBO.setMinTime(new Timestamp(clock.getTime()
                                    - (getBeforeTime(conn) * SECOND * MILISECOND)));

        CheckTableNewstGetDAO checkNewstGetDAO =
                new CheckTableNewstGetDAO(recvBO.getUserId());

        return (List) checkNewstGetDAO.select(conn, checkNewstGetBO);
    }

    /**
     * <p>[概 要] 前診断情報対象時間(分)を取得して返します。</p>
     * <p>[詳 細] 汎用コードマスタを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @return 前診断情報対象時間(分)
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long getBeforeTime(DBConnection conn) throws SQLException {

        return MultipurpCodeManager.getTimerProperty(conn, MultipurpCodeManager.CHECK_BOUND_TIME,
                    AutoRemoteTestConstants.CODE_VALUE_BEFORE, MultipurpCodeManager.CODE_PROP1,
                    AutoRemoteTestConstants.DEFAULT_BEFORE_TIME);

    }

    /**
     * <p>[概 要] 診断レコードの登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験応答電文
     * @param equipBO 監視装置情報
     * @param checkNewst 最新の診断レコード
     * @param recvDate 受信日時
     * @param childSoti 子監視装置ID
     * @return 登録件数
     * @throws SQLException 診断の登録に失敗した場合
     * @throws ParseException 時計情報の変換に失敗した場合
     * @throws EscapeBusinessComponentException 子装置の監視装置ID取得に失敗した場合
     */
    private int insertCheckRec(
            DBConnection conn,
            AutoRemoteTestCheckInfoBO recvBO,
            AutoRemoteTestMonitorEquipIdGetBO equipBO,
            CheckTableNewstGetBO checkNewst, Timestamp recvDate, List childSoti)
    throws SQLException, ParseException, EscapeBusinessComponentException {

        // 一般設備遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // 診断ID
        long sindanId = OracleSequenceGenerator.nextLongValue(conn, "A_SINDAN_ID_SEQ");

        // 診断グループ識別
        // CWK2-0004 SI4 修正開始
        // if (checkNewst == null) {
        if (checkNewst == null || !checkNewst.getErrorCd().equals((ErrorCdConstants.NORMAL))) {
            // 前診断情報なし、または前診断・エラーCDが「正常」でない場合
        // CWK2-0004 SI4 修正終了
            shindanG = OracleSequenceGenerator.nextStringValue(conn, "A_SHINDAN_G_SEQ", 12);
        } else {
            shindanG = checkNewst.getShindanG();
        }
        // 継続フラグ
        int kizokuFlg = NullValueConstants.INT_NULL;
        if (recvBO.getErrCd().isTooManyRequests()
         || recvBO.getErrCd().isOperationWasRegulated()
         || recvBO.getErrCd().isCerealReRegulated()) {
            // エラーコードが「要求数オーバー」「業務規制中」「シリアルRE規制中」の場合
            kizokuFlg = KizokuFlgConstants.FLAG_ON;
        } else {
            // 上記以外の場合
            if (recvBO.getKizokuFlg().isContinue()) {
                kizokuFlg = KizokuFlgConstants.FLAG_ON;
            } else {
                kizokuFlg = KizokuFlgConstants.FLAG_OFF;
            }
        }

        // 装置番号
        String souchiNo = null;
        if (recvBO.getProcResult().isNormal()) {
            souchiNo = recvBO.getSouchiNo().getValue();
        // 処理結果がＮＧの場合は装置番号が取得できないので"00"固定
        } else {
            souchiNo = SOUCHI_NO_PARENT;
        }

        // 診断ID
        insert.longColumn("A_SINDAN_ID").setValue(sindanId);
        // 時計情報
        insert.timestampColumn("A_TIME").setValue(recvBO.getClockInfo().toDBValue());

        if (childSoti != null) {
            // 設置フロアCD
            insert.intColumn("A_FLOOR_CD").setValue(
                ((AutoRemoteTestChildMonitorEquipIdGetBO) childSoti.get(0)).getFloorCd());
            // 設置フロア名称
            insert.stringColumn("A_FLOOR_NM").setValue(
                ((AutoRemoteTestChildMonitorEquipIdGetBO) childSoti.get(0)).getFloorNm());
        } else {
            // 設置フロアCD
            insert.intColumn("A_FLOOR_CD").setValue(equipBO.getFloorCd());
            // 設置フロア名称
            insert.stringColumn("A_FLOOR_NM").setValue(equipBO.getFloorNm());
        }

        // 診断情報取得日時
        insert.timestampColumn("A_SINDAN_SYU_MDT").setValue(recvDate);
        // ブロック支店CD
        insert.intColumn("A_SITEN_CD").setValue(equipBO.getSitenCd());
        // 県域支店CD
        insert.intColumn("A_EIGYO_CD").setValue(equipBO.getEigyoCd());
        // サービスセンタCD
        insert.intColumn("A_SC_CD").setValue(equipBO.getScCd());
        // CWK2-0253SI4 修正開始
        // // ビルID
        // insert.stringColumn("A_BILL_ID").setValue(equipBO.getBillId());
        if (childSoti != null) {
            // ビルID
            insert.stringColumn("A_BILL_ID").setValue(
                ((AutoRemoteTestChildMonitorEquipIdGetBO) childSoti.get(0)).getBillId());
        } else {
            // ビルID
            insert.stringColumn("A_BILL_ID").setValue(equipBO.getBillId());
        }
        // CWK2-0253SI4 修正終了
        // 監視装置ID
        insert.stringColumn("A_SOTI_ID").setValue(equipBO.getSotiId());
        // RE・UA番号
        insert.intColumn("A_RE_UA_NO").setValue(recvBO.getReUaNo().getValue());
        // 予備は未設定
        // 結果
        insert.stringColumn("A_KEKKA").setValue(String.valueOf(recvBO.getProcResult()));
        // エラーCD
        insert.stringColumn("A_ERROR_CD").setValue(recvBO.getErrCd().toDBValue());
        // チャネル番号
        insert.intColumn("A_SERIAL_CH_NO").setValue(recvBO.getChNo().toDBValue());
        // 処理番号（HEXをそのままの形でStringに変換して設定）
        insert.stringColumn("A_SHORI_NO").setValue(recvBO.getShoriNo().toDBValue());
        // テキスト管理番号（Stringなのでそのままintに変換して設定）
        insert.intColumn("A_TEXT_NO").setValue(Integer.parseInt(recvBO.getTextNo().getValue()));
        // 継続フラグ
        insert.intColumn("A_KIZOKU_FLG").setValue(kizokuFlg);
        // 識別フラグ（固定）
        insert.intColumn("A_SIKIBETU_FLG").setValue(SikibetuFlgConstants.AUTO_REMOTE_TEST_CHECK);
        // 診断情報１
        insert.stringColumn("A_SINDAN1").setValue(recvBO.getSindanInfo().getValue());
        // 診断情報２は未設定
        // 子監視装置ID/子監視装置履歴ID
        if (childSoti != null) {
            String koSotiId = ((AutoRemoteTestChildMonitorEquipIdGetBO)childSoti.get(0)).getKoSotiId();
            long koSotiRid = ((AutoRemoteTestChildMonitorEquipIdGetBO)childSoti.get(0)).getKsouchiRid();
            insert.stringColumn("A_KO_SOTI_ID").setValue(koSotiId);
            insert.longColumn("A_KO_SOTI_RID").setValue(koSotiRid);
        // CWK2-0307SI4 追加開始
        } else {
            // 親の監視装置IDを設定する
            insert.stringColumn("A_KO_SOTI_ID").setValue(equipBO.getSotiId());
            insert.longColumn("A_KO_SOTI_RID").setValue(equipBO.getKsouchiRid());
        // CWK2-0307SI4 追加終了
        }
        // 警報IDは未設定
        // 診断グループ識別
        insert.stringColumn("A_SHINDAN_G").setValue(shindanG);
        // 装置番号
        insert.stringColumn("A_SOUCHI_NO").setValue(souchiNo);
        // ブロック支店履歴ID
        insert.longColumn("A_SITEN_RID").setValue(equipBO.getSitenRid());
        // 県域支店履歴ID
        insert.longColumn("A_EIGYO_RID").setValue(equipBO.getEigyoRid());
        // サービスセンタ履歴ID
        insert.longColumn("A_SC_RID").setValue(equipBO.getScRid());
        // CWK2-0253SI4 修正開始
        // // ビル履歴ID
        // insert.longColumn("A_BILL_RID").setValue(equipBO.getBillRid());
        if (childSoti != null) {
            // ビル履歴ID
            insert.longColumn("A_BILL_RID").setValue(
                ((AutoRemoteTestChildMonitorEquipIdGetBO) childSoti.get(0)).getBillRid());
        } else {
            // ビル履歴ID
            insert.longColumn("A_BILL_RID").setValue(equipBO.getBillRid());
        }
        // CWK2-0253SI4 修正終了
        // 監視装置履歴ID
        insert.longColumn("A_KSOUCHI_RID").setValue(equipBO.getKsouchiRid());

        if (childSoti != null) {
            // 資産管理会社履歴ID（ビル）
            insert.longColumn("A_SISNKAI_BK_RID").setValue(
                ((AutoRemoteTestChildMonitorEquipIdGetBO) childSoti.get(0)).getBillSisnkaiRid());
            // 資産管理会社履歴ID（装置）
            insert.longColumn("A_SISNKAI_SO_RID").setValue(
                ((AutoRemoteTestChildMonitorEquipIdGetBO) childSoti.get(0)).getSotiSisnkaiRid());
            // 資産管理事業所履歴ID
            insert.longColumn("A_SISNJGSH_RID").setValue(
                ((AutoRemoteTestChildMonitorEquipIdGetBO) childSoti.get(0)).getSisnjgshRid());
        } else {
            // 資産管理会社履歴ID（ビル）
            insert.longColumn("A_SISNKAI_BK_RID").setValue(equipBO.getSisnkaiBkRid());
            // 資産管理会社履歴ID（装置）
            insert.longColumn("A_SISNKAI_SO_RID").setValue(equipBO.getSisnkaiSoRid());
            // 資産管理事業所履歴ID
            insert.longColumn("A_SISNJGSH_RID").setValue(equipBO.getSisnjgshRid());
        }

        // レコード更新日時
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者
        insert.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_SINDAN", insert, hint);
    }


    /**
     * <p>[概 要] 子装置の監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO 自動遠隔試験診断情報電文
     * @param equip 監視装置
     * @return 子監視装置
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectChildMonitorEquip(
        DBConnection conn,
        AutoRemoteTestCheckInfoBO recvBO,
        AutoRemoteTestMonitorEquipIdGetBO equip)
    throws SQLException {

        // 監視装置ID, 装置番号から子監視装置ID、監視装置履歴IDを取得する。
        AutoRemoteTestChildMonitorEquipIdGetBO childEquipBO =
                new AutoRemoteTestChildMonitorEquipIdGetBO();

        String sotiId = equip.getSotiId();
        String souchiNo = recvBO.getSouchiNo().getValue();

        childEquipBO.setSotiId(sotiId);
        childEquipBO.setSouchiNo(souchiNo);

        AutoRemoteTestChildMonitorEquipIdGetDAO childEquipGetBO =
            new AutoRemoteTestChildMonitorEquipIdGetDAO(recvBO.getUserId());

        return (List) childEquipGetBO.select(conn, childEquipBO);
    }

    /**
     * <p>[概 要] 診断テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO 自動遠隔試験診断情報電文
     * @param recvDate 受信日時
     * @param sindanId 診断ID
     * @param jyotaisbtFlg 状態種別フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateCheck(DBConnection conn, AutoRemoteTestCheckInfoBO recvBO, Timestamp recvDate,
                               long sindanId, int jyotaisbtFlg) throws SQLException {

        UpdateClause update = new UpdateClause();
        update.timestampColumn("A_TIME").setValue(recvBO.getClockInfo().toDBValue());
        update.timestampColumn("A_SINDAN_SYU_MDT").setValue(recvDate);
        update.stringColumn("A_ERROR_CD").setValue(recvBO.getErrCd().toDBValue());
        if (jyotaisbtFlg == JyotaiSbtFlgConstants.FIN) {
            // 状態種別フラグが「完了」の場合
            update.intColumn("A_KIZOKU_FLG").setValue(KizokuFlgConstants.FLAG_OFF);
        }
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        WhereClause where = new WhereClause();
        where.longColumn("A_SINDAN_ID").equal(sindanId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        SimpleSQLExecuter.update(conn, "E_SINDAN", update, where, hint, true);

    }

    /**
     * <p>[概 要] 診断情報をTimestamp型に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sindanInfo 診断情報
     * @return 採取時刻
     * @throws ParseException 診断情報の解析に失敗した場合
     */
    private Timestamp convertSindanInfo(String sindanInfo) throws ParseException {

        // 現在の西暦年号の上２桁を取得
        String yearUpper = Integer.toString(Calendar.getInstance().get(Calendar.YEAR)).substring(0, 2);

        // 時計データの組み立て
        StringBuffer time = new StringBuffer();
        time.append(yearUpper);
        time.append(sindanInfo);
        time.append(TIME_SS);

        SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
        return new Timestamp(df.parse(time.toString()).getTime());

    }

    /**
     * <p>[概 要] 要求管理を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0113 MA 対応により追加。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int updateRequest(DBConnection conn, String sotiId) throws SQLException {

        int updCnt = 0;

        UpdateClause update = new UpdateClause();
        update.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        where.stringColumn("A_SOTI_ID").equal(sotiId);

        updCnt = SimpleSQLExecuter.update(conn, "E_REQUEST", update, where, hint, false);
        if (MHH.isDebug()) {
            MHH.debug("要求管理更新件数 : " + updCnt);
        }

        return updCnt;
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
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0122 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    private static void writeWarningLogMsg(String functionName, String userId, String msgCode, Object[] msgValue) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    private static void writeErrorLogMsg(String functionName, String userId, String msgCode, Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: AutoRemoteTestCheckInfoExtrBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
