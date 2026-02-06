package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
// CWK2-0031MA 追加開始
import jp.co.ntt_f.ops.base.services.timer.TimerService;
// CWK2-0031MA 追加終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrChgReqBO;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrStartReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時計測採取タイムアウト処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/08 CWK2-0031 MA 対応。
 *            2006/08/16 CWK2-0018 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/08 野崎 啓史 CWK2-0031 MA 故障対応
 * @author 2006/08/16 野崎 啓史 CWK2-0018 FC2 故障対応
 */
public final class FixtimeMeasExtrTimeoutBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FixtimeMeasExtrConstants.FUNCTION_NAME_TIMEOUT;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrTimeoutBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrTimeoutBC.class);

    /**
     * 再スケジュール時のメッセージIDです。
     */
    private static final String MSG_RESCHEDULE = "LC04009";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrTimeoutBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定時計測採取タイムアウト処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // タイムアウト電文(タイマ開始要求)取得
            TimerStartReqBO timeoutBO = (TimerStartReqBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

            // CWK2-0031MA 追加開始
            // タスクをキャンセルする
            TimerService timer = TimerService.getInstance();
            timer.cancel(timeoutBO.getCurrentTaskId(), conn);
            if (MHH.isDebug()) {
                MHH.debug("タスクID:" + timeoutBO.getCurrentTaskId() + "のタスクをキャンセルしました。");
            }
            // CWK2-0031MA 追加終了

            // 定時計測スケジュール情報取得
            FixtimeMeasScdulBO scdulBO = getFixtimeMeasScdulInfo(conn, timeoutBO.getCurrentTaskId());
            if (scdulBO == null) {
                // 同一タスクIDが存在しない場合
                // 処理終了
                return;
            }

            // スケジュール終了日時チェック
            Date now = new Date();
            if (scdulBO.getScheEndMdt().equals(now) || scdulBO.getScheEndMdt().before(now)) {
                // スケジュール終了日時が現在日時以前の場合
                // 定時計測採取終了処理へ依頼
                FixtimeMeasExtrEndBO endBO = new FixtimeMeasExtrEndBO();
                endBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
                endBO.setUserId(timeoutBO.getUserId());
                endBO.setTeijiScheId(timeoutBO.getTeijiScheId());
                context.put(FixtimeMeasExtrEndBO.PARAM_KEY, endBO);
                FixtimeMeasExtrEndBC bc = new FixtimeMeasExtrEndBC(context);
                bc.action();
                // 処理終了
                return;
            }

            // 激甚状態チェック
            if (FixtimeMeasExtrUtil.isChangeGekijin(conn, timeoutBO.getOpcSbtCd())) {
                // 激甚切替／切戻中の場合
                // CWK2-0018FC2 修正開始
                //// エラーログ出力
                //FixtimeMeasExtrLogUtil.writeErrorLog(FUNCTION_NAME, timeoutBO.getUserId(), MSG_RESCHEDULE);
                // 情報ログ出力
                FixtimeMeasExtrLogUtil.writeInfoLog(FUNCTION_NAME, timeoutBO.getUserId(), MSG_RESCHEDULE);
                // CWK2-0018FC2 修正終了
                // 再スケジュールタイマ設定
                TimerStartReqBO retryBO = new TimerStartReqBO();
                retryBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
                retryBO.setUserId(timeoutBO.getUserId());
                retryBO.setReqDiv(timeoutBO.getReqDiv());
                retryBO.setTeijiScheId(timeoutBO.getTeijiScheId());
                // タイムアウト電文の起動開始時間に所定秒数を加算
                GregorianCalendar startTime = new GregorianCalendar();
                startTime.setTimeInMillis(timeoutBO.getStartTime().getTime());
                startTime.add(Calendar.SECOND, FixtimeMeasExtrConstants.RETRY_INTERVAL);
                retryBO.setStartTime(startTime.getTime());
                // CWK2-0031MA 修正開始
                // String scheTaskId = FixtimeMeasExtrUtil.schedule
                //                     (conn, new FixtimeMeasExtrTimeoutBT(), retryBO);
                String scheTaskId = FixtimeMeasExtrUtil.schedule
                                    (conn, new FixtimeMeasExtrTimeoutBT(), retryBO, scdulBO.getScheExe());
                // CWK2-0031MA 修正終了

                // タスクIDを定時計測スケジュールに設定
                FixtimeMeasScdulBO updBO = new FixtimeMeasScdulBO();
                updBO.setScheTaskId(scheTaskId);
                updBO.setUserId(FixtimeMeasExtrUtil.getRecUpdateId(timeoutBO.getUserId()));
                updBO.setTeijiScheId(timeoutBO.getTeijiScheId());
                FixtimeMeasScdulUpdDAO updDAO = new FixtimeMeasScdulUpdDAO(timeoutBO.getUserId());
                updDAO.update(conn, updBO, true);

                // 処理終了
                return;
            }

            // 要求区分取得
            int reqDiv = timeoutBO.getReqDiv();
            if (reqDiv == TimerStartReqBO.REQDIV_START || reqDiv == TimerStartReqBO.REQDIV_CHG
              || reqDiv == TimerStartReqBO.REQDIV_RESTART_REQ || reqDiv == TimerStartReqBO.REQDIV_RECHG_REQ) {
                // 要求区分「開始」「変更」「リトライ開始要求」「リトライ変更要求」の場合

                TimerStartReqBO reqBO = new TimerStartReqBO();
                reqBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
                reqBO.setUserId(timeoutBO.getUserId());
                reqBO.setReqDiv(TimerStartReqBO.REQDIV_END);     // 要求区分「終了」
                reqBO.setTeijiScheId(timeoutBO.getTeijiScheId());
                reqBO.setStartTime(scdulBO.getScheEndMdt());     // スケジュール終了日時
                // タイマ管理機能へタイマ終了要求を登録
                String scheTaskId = FixtimeMeasExtrUtil.schedule
                                    (conn, new FixtimeMeasExtrTimeoutBT(), reqBO);

                // タスクIDを定時計測スケジュールに設定
                FixtimeMeasScdulBO updBO = new FixtimeMeasScdulBO();
                updBO.setScheTaskId(scheTaskId);
                updBO.setUserId(FixtimeMeasExtrUtil.getRecUpdateId(timeoutBO.getUserId()));
                updBO.setTeijiScheId(timeoutBO.getTeijiScheId());
                FixtimeMeasScdulUpdDAO updDAO = new FixtimeMeasScdulUpdDAO(reqBO.getUserId());
                updDAO.update(conn, updBO, true);

                if (reqDiv == TimerStartReqBO.REQDIV_START || reqDiv == TimerStartReqBO.REQDIV_RESTART_REQ) {
                    // 定時計測採取開始処理へ依頼
                    FixtimeMeasExtrStartBO startBO = new FixtimeMeasExtrStartBO();
                    startBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
                    startBO.setUserId(timeoutBO.getUserId());
                    startBO.setTeijiScheId(timeoutBO.getTeijiScheId());
                    startBO.setReqDiv(reqDiv);
                    startBO.setStartTime(timeoutBO.getStartTime());
                    if (reqDiv == TimerStartReqBO.REQDIV_RESTART_REQ) {
                        // 要求区分「リトライ開始要求」の場合
                        startBO.setFixtimeMeasExtrStartReqBO((FixtimeMeasExtrStartReqBO[])timeoutBO.getSendMessage());
                    }
                    context.put(FixtimeMeasExtrStartBO.PARAM_KEY, startBO);
                    FixtimeMeasExtrStartBC bc = new FixtimeMeasExtrStartBC(context);
                    bc.action();

                } else {
                    // 定時計測採取変更処理へ依頼
                    FixtimeMeasExtrChgBO chgBO = new FixtimeMeasExtrChgBO();
                    chgBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
                    chgBO.setUserId(timeoutBO.getUserId());
                    chgBO.setTeijiScheId(timeoutBO.getTeijiScheId());
                    chgBO.setReqDiv(reqDiv);
                    chgBO.setStartTime(timeoutBO.getStartTime());
                    if (reqDiv == TimerStartReqBO.REQDIV_RECHG_REQ) {
                        // 要求区分「リトライ変更要求」の場合
                        chgBO.setFixtimeMeasExtrChgReqBO((FixtimeMeasExtrChgReqBO[])timeoutBO.getSendMessage());
                    }
                    context.put(FixtimeMeasExtrChgBO.PARAM_KEY, chgBO);
                    FixtimeMeasExtrChgBC bc = new FixtimeMeasExtrChgBC(context);
                    bc.action();
                }

            } else if (reqDiv == TimerStartReqBO.REQDIV_END) {
                // 要求区分「終了」の場合

                // 定時計測採取終了処理へ依頼
                FixtimeMeasExtrEndBO endBO = new FixtimeMeasExtrEndBO();
                endBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
                endBO.setUserId(timeoutBO.getUserId());
                endBO.setTeijiScheId(timeoutBO.getTeijiScheId());
                context.put(FixtimeMeasExtrEndBO.PARAM_KEY, endBO);
                FixtimeMeasExtrEndBC bc = new FixtimeMeasExtrEndBC(context);
                bc.action();
            }

        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 定時計測スケジュール情報を取得して返します。</p>
     * <p>[詳 細] 定時計測スケジュールテーブルを検索します。</p>
     * <p>[備 考] 検索結果がなかった場合はnullを返します。</p>
     * @param conn DBコネクション
     * @param scheTaskId タスクID
     * @return 定時計測スケジュール情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private FixtimeMeasScdulBO getFixtimeMeasScdulInfo(DBConnection conn, String scheTaskId) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_SCHE_STRT_MDT");      // スケジュール開始日時
        selClause.column("A_SCHE_END_MDT");       // スケジュール終了日時
        selClause.column("A_SCHE_EXE");           // スケジュール実行間隔

        WhereClause where = new WhereClause();
        where.stringColumn("A_SCHE_TASK_ID").equal(scheTaskId);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        FixtimeMeasScdulBO scdulBO = null;

        if (it.hasNext()) {
            // 結果がある場合は一件のみ
            Map record = (HashMap)it.next();
            scdulBO = new FixtimeMeasScdulBO();
            scdulBO.setScheStrtMdt((Timestamp)record.get("A_SCHE_STRT_MDT"));
            scdulBO.setScheEndMdt((Timestamp)record.get("A_SCHE_END_MDT"));
            scdulBO.setScheExe(((BigDecimal)record.get("A_SCHE_EXE")).intValue());
        }

        return scdulBO;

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
 * $Log: FixtimeMeasExtrTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
