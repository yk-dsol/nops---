package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.DelayScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryTimeoutBT;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryTimeoutNoticeBO;
import jp.co.ntt_f.ops.message.eis.mure.CheckInfoBO;
import jp.co.ntt_f.ops.message.eis.mure.group.SindanInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報収集再要求判定処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2005/11/24 CWK2-0104 PT 対応。
 *            2006/04/28 CWK2-0167 SI4 対応。
 *            2006/08/04 CWK2-0036 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/04/28 梅崎 聡 CWK2-0167 SI4 故障対応
 * @author 2006/08/04 野崎 啓史 CWK2-0036 MA 故障対応
 */
public final class CheckInfoCollectAgainReqJudgeBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectAgainReqJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1856";

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "診断情報収集再要求判定処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoCollectAgainReqJudgeBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CheckInfoCollectAgainReqJudgeBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectAgainReqJudgeBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckInfoCollectAgainReqJudgeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractMureMessage req = (AbstractMureMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());

    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        // 診断情報電文取得
        CheckInfoBO recvBO = (CheckInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // RE・UA 番号
        if (recvBO.getReUaNo().isNull()) {
            // エラーログ出力
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // 時計情報
        if (recvBO.getClockInfo().isNull()) {
            // エラーログ出力
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // 処理結果
        if (recvBO.getProcResult().isNull()) {
            // エラーログ出力
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // エラーコード
        if (recvBO.getErrCd().isNull()) {
            // エラーログ出力
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // チャネル番号
        if (recvBO.getChNo().isNull()) {
            // エラーログ出力
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // 処理番号
        if (recvBO.getShoriNo().isNull()) {
            // エラーログ出力
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // テキスト管理番号
        if (recvBO.getTextNo().isNull()) {
            // エラーログ出力
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // NG電文なら以下のチェックを飛ばす
        if (recvBO.getProcResult().isAbnormal()) {
            return;
        }

        // 診断グループの取得
        SindanInfoGroup group = recvBO.getSindanInfoGroup();

        // 継続フラグ
        if (group.getKizokuFlg().isNull()) {
            // エラーログ出力
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }
        // フォーマット２の場合
        if (group.getKizokuFlg().isFormat2()) {

            // 識別フラグ
            if (group.getSikibetuFlg().isNull()) {
                // エラーログ出力
                CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
                throw new EscapeBusinessComponentException();
            }
            // 装置番号
            if (group.getSouchiNo().isNull()) {
                // エラーログ出力
                CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
                throw new EscapeBusinessComponentException();
            }
        }

        // 診断情報
        // CWK2-0036MA 修正開始
        // if (group.getSindanInfo().isNull()) {
        // テキスト管理番号(x30)／継続フラグ(x30)又は
        // テキスト管理番号(x30)／継続フラグ(x41)の場合はnullチェックをしない。
        if (!("0".equals(recvBO.getTextNo().getValue()) && group.getKizokuFlg().isFinish())
                && group.getSindanInfo().isNull()) {
        // CWK2-0036MA 修正終了
            // エラーログ出力
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }

        // 値の有効チェック
        if (!recvBO.isValid()) {
            // エラーログ出力
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 診断情報収集再要求判定処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        // 診断情報電文取得
        CheckInfoBO recvBO = (CheckInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // DBコネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        try {

            // 監視装置情報取得
            CheckInfoCollectMonitorEquipInfoGetBO condBO = new CheckInfoCollectMonitorEquipInfoGetBO();
            condBO.setCenterDivId(recvBO.getCenterDivId().getValue());
            condBO.setXferuaNo(recvBO.getReUaNo().getValue());
            condBO.setSerialChNo(recvBO.getChNo().toDBValue());
            Iterator it = new MonitorEquipInfoGetDAO(recvBO.getUserId()).select(conn, condBO).iterator();

            if (!it.hasNext()) {
                // 監視装置情報が取得できなかった場合
                CheckInfoCollectLogUtil.writeDBErrorLog(recvBO.getUserId(),
                                "E_SOTI, E_XFER, E_KIKIBILL, E_SITEN, E_EIGYO, E_SC"
                                + ", E_STFOOR, E_SISNKAI, E_SISNKAI, E_SISNJGSH",
                                "A_CENTER_DIV_ID = " + condBO.getCenterDivId()
                                + ", A_XFERUA_NO = " + condBO.getXferuaNo()
                                + ", A_SERIAL_CH_NO = " + condBO.getSerialChNo());

                // 処理終了
                return;
            }

            CheckInfoCollectMonitorEquipInfoGetBO equipBO
                            = (CheckInfoCollectMonitorEquipInfoGetBO)it.next();

            if (MHH.isDebug()) {
                MHH.debug("監視装置情報：" + equipBO);
            }

            // 診断情報収集診断情報受付処理を実行するかどうか
            boolean isAction = false;

            // リトライ回数取得
            SelectClause select = new SelectClause();
            select.column("A_RETRY_NUM");
            WhereClause where = new WhereClause();
            where.stringColumn("A_SOTI_ID").equal(equipBO.getSotiId());
            HintClause hint = new HintClause();
            hint.setComment(HINT_SEL);
            Iterator it2 = SimpleSQLExecuter.select(conn, "E_SINDAN_REQ", select, where, hint).iterator();
            if (!it2.hasNext()) {
                // エラーログ出力
                CheckInfoCollectLogUtil.writeDBErrorLog
                    (recvBO.getUserId(), "E_SINDAN_REQ", "A_SOTI_ID = " + equipBO.getSotiId());
                // 処理終了
                return;
            }

            int retryCnt = NullValueConstants.INT_NULL;
            BigDecimal count = (BigDecimal)((HashMap)it2.next()).get("A_RETRY_NUM");
            if (count != null) {
                retryCnt = count.intValue();
            }
            if (MHH.isDebug()) {
                MHH.debug("リトライ回数：" + retryCnt);
            }

            // CWK2-0167 SI4 修正開始
//          if (recvBO.getTextNo().getValue().equals("0")
//           && (recvBO.getErrCd().isTooManyRequests()
//            || recvBO.getErrCd().isOperationWasRegulated()
//            || recvBO.getErrCd().isCerealReRegulated())) {
//              // テキスト管理番号が「0」かつ、
//              // エラーコードが「要求数オーバー」「業務規制中」「シリアルRE規制中」の場合
            if (recvBO.getErrCd().isTooManyRequests()
             || recvBO.getErrCd().isOperationWasRegulated()
             || recvBO.getErrCd().isCerealReRegulated()) {
                // エラーコードが「要求数オーバー」「業務規制中」「シリアルRE規制中」の場合
            // CWK2-0167 SI4 修正終了

                if (retryCnt == NullValueConstants.INT_NULL || retryCnt == 0) {
                    // リトライ回数が未設定、または0の場合
                    // リトライ要求処理実行
                    executeRetryReq(context, conn, recvBO, equipBO, NullValueConstants.INT_NULL);

                } else if (retryCnt > 1) {
                    // リトライ要求処理実行
                    executeRetryReq(context, conn, recvBO, equipBO, retryCnt - 1);

                } else if (retryCnt == 1) {
                    // 診断情報収集診断情報受付処理を実行
                    isAction = true;
                }

            } else {
                // 上記以外の場合
                // 診断情報収集診断情報受付処理を実行
                isAction = true;
            }

            if (isAction) {
                CheckInfoCollectCheckInfoAcceptBO acceptBO = new CheckInfoCollectCheckInfoAcceptBO();
                acceptBO.setMonitorEquipBO(equipBO);
                context.put(CheckInfoCollectCheckInfoAcceptBO.PARAM_KEY, acceptBO);
                // 診断情報収集診断情報受付処理実行
                new CheckInfoCollectCheckInfoAcceptBC(context).action();
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 診断情報収集再要求判定処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param conn DBコネクション
     * @param recvBO 診断情報電文
     * @param equipBO 監視装置情報
     * @param updCnt 更新するリトライ回数
     * @throws BusinessComponentException リトライ要求処理に失敗した場合
     * @throws EscapeBusinessComponentException リトライ要求処理に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeRetryReq(BusinessComponentContext context, DBConnection conn, CheckInfoBO recvBO,
                                   CheckInfoCollectMonitorEquipInfoGetBO equipBO, int updCnt)
                throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 汎用コードマスタから診断情報収集リトライタイマ値を取得
        Iterator it = MultipurpCodeManager.getMultipurpCodeIt
             (conn, MultipurpCodeManager.REPLY_RECV_TIMER_VALUE, RetryConstants.OPRT_CD_CHECK);

        int timeoutSec = 300;       // タイムアウト時間
        int retryCnt = 3;           // リトライ回数
        if (it != null) {
            // 汎用コードマスタからデータを取得できた場合
            Map result = (HashMap)it.next();
            timeoutSec = Integer.parseInt((String)result.get(MultipurpCodeManager.CODE_PROP1));
            retryCnt = Integer.parseInt((String)result.get(MultipurpCodeManager.CODE_PROP2));
        }

        // リトライタイムアウト依頼電文作成
        RetryTimeoutNoticeBO timeoutBO = new RetryTimeoutNoticeBO();
        timeoutBO.setUserId(recvBO.getUserId());
        timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
        timeoutBO.setOprtCd(RetryConstants.OPRT_CD_CHECK);
        timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
        timeoutBO.setXferId(equipBO.getXferId());
        timeoutBO.setReUaNo(equipBO.getXferuaNo());
        timeoutBO.setChNo(equipBO.getSerialChNo());
        timeoutBO.setShoriNo("30");
        timeoutBO.setTextNo(0);
        timeoutBO.setTimeoutBC(new CheckInfoCollectRetryTimeoutBC());
        context.put(RetryTimeoutNoticeBO.PARAM_KEY, timeoutBO);

        ITimeSpan timeSpan = new SimpleTimeSpan(0, 0, 0, timeoutSec);
        IScheduleIterator iterator;
        // 現在の時間から一定の間隔をおいて1回のみ実行
        iterator = new DelayScheduleIterator(timeSpan, timeSpan, 1);
        if (MHH.isDebug()) {
            MHH.debug("タスク実行時間の反復子：" + iterator);
        }

        // タスク生成
        AbstractSchedulerTask task = new BusinessComponentRunner(new RetryTimeoutBT(), timeoutBO);

        // 永続化しない
        task.setPersistable(false);

        TimerService timer = TimerService.getInstance();
        String taskId = timer.schedule(timeoutBO.getOpcSbtCd(), task, iterator, conn);
        timeoutBO.setTaskId(taskId);

        // 診断情報取得依頼更新
        updateCheckInfoGetReq(conn, equipBO.getSotiId(), taskId,
                         (updCnt == NullValueConstants.INT_NULL) ? retryCnt : updCnt);
    }

    /**
     * <p>[概 要] 診断情報取得依頼テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param taskId タスクID
     * @param retryCnt リトライ回数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateCheckInfoGetReq(DBConnection conn, String sotiId, String taskId,
                                         int retryCnt) throws SQLException {

        UpdateClause update = new UpdateClause();
        update.intColumn("A_RETRY_NUM").setValue(retryCnt);
        if (taskId != null) {
            update.stringColumn("A_TASK_ID").setValue(taskId);
        }
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        SimpleSQLExecuter.update(conn, "E_SINDAN_REQ", update, where, hint, true);

    }

    /**
     * <p>[概 要] 診断情報取得依頼テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param retryCnt リトライ回数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateCheckInfoGetReq(DBConnection conn, String sotiId, int retryCnt) throws SQLException {
        updateCheckInfoGetReq(conn, sotiId, null, retryCnt);
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractMureMessage req = (AbstractMureMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeEndLog(FUNCTION_NAME, req.getUserId());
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

}

/*
 * $Log: CheckInfoCollectAgainReqJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
