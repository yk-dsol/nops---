package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.SQLException;
import java.util.Date;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
// CWK2-0031MA 削除開始
//import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
//import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
// CWK2-0031MA 削除開始
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrEndReqBO;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiYoukyuId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定時計測採取タイマ依頼処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/17 CWK2-0388 PT 対応。
 *            2006/03/09 CWK2-0305 PT 対応。
 *            2006/06/09 CWK2-0031 PT2 対応。
 *            2006/08/08 CWK2-0031 MA 対応。
 *            2006/10/05 CWK2-0144 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/03/09 藤本 薫 CWK2-0305 PT バグ修正
 * @author 2006/06/09 野崎 啓史 CWK2-0031 PT2 バグ修正
 * @author 2006/08/08 野崎 啓史 CWK2-0031 MA 故障対応
 * @author 2006/10/05 野崎 啓史 CWK2-0144 FC2 故障対応
 */
public final class FixtimeMeasExtrTimerReqBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrTimerReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定時計測採取タイマ依頼処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrTimerReqBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrTimerReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrTimerReqBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrTimerReqBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] パラメータとして使用する独自の電文のユーザIDは、基盤では取得できないため、
     *            業務でオーバーライドして出力します。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理の実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractFixtimeMeasExtrTimerReqBO reqBO = (AbstractFixtimeMeasExtrTimerReqBO)
                                                   context.get(AbstractFixtimeMeasExtrTimerReqBO.PARAM_KEY);

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqBO.getUserId());
        logHelper.setMessageId("LZ00106");
        logHelper.setMessageValues(new String[]{FUNCTION_NAME});
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] パラメータとして使用する独自の電文のユーザIDは、基盤では取得できないため、
     *            業務でオーバーライドして出力します。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractFixtimeMeasExtrTimerReqBO reqBO = (AbstractFixtimeMeasExtrTimerReqBO)
                                                   context.get(AbstractFixtimeMeasExtrTimerReqBO.PARAM_KEY);

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqBO.getUserId());
        logHelper.setMessageId("LZ00107");
        logHelper.setMessageValues(new String[]{FUNCTION_NAME});
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 定時計測採取タイマ依頼処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 定時計測採取タイマ依頼取得
        AbstractFixtimeMeasExtrTimerReqBO reqBO = (AbstractFixtimeMeasExtrTimerReqBO)
                                         context.get(AbstractFixtimeMeasExtrTimerReqBO.PARAM_KEY);

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 処理判定
            if (reqBO instanceof FixtimeMeasScdulEntryReqBO) {
                // 定時計測スケジュール登録依頼
                if (MHH.isDebug()) {
                    MHH.debug("定時計測スケジュール登録依頼：" + reqBO);
                }
                scheduleEntry(conn, (FixtimeMeasScdulEntryReqBO)reqBO);

            } else if (reqBO instanceof FixtimeMeasScdulChgReqBO) {
                // 定時計測スケジュール変更依頼
                if (MHH.isDebug()) {
                    MHH.debug("定時計測スケジュール変更依頼：" + reqBO);
                }
                scheduleChg(conn, (FixtimeMeasScdulChgReqBO)reqBO);

            } else if (reqBO instanceof FixtimeMeasScdulStopReqBO) {
                // 定時計測スケジュール停止依頼
                if (MHH.isDebug()) {
                    MHH.debug("定時計測スケジュール停止依頼：" + reqBO);
                }
                scheduleStop(conn, (FixtimeMeasScdulStopReqBO)reqBO);

            }

        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ComwareEisConnectionException e) {
            // EIS通信異常
            // 致命的エラーログ出力
            FixtimeMeasExtrLogUtil.writeFatalLogComm(FUNCTION_NAME, reqBO.getUserId(), e);
            // CWK2-0144FC2 修正行
            //throw new EscapeBusinessComponentException();
            return;
        }

    }

    /**
     * <p>[概 要] 定時計測スケジュール登録依頼処理を行います。</p>
     * <p>[詳 細] タイマ開始要求をタイマに登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBO 定時計測スケジュール登録依頼
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void scheduleEntry(DBConnection conn, FixtimeMeasScdulEntryReqBO reqBO) throws SQLException {

        // 起動開始時間を取得
        Date startTime = FixtimeMeasExtrUtil.calcStartTime(conn, reqBO.getScheStrtMdt().getTime());

        // タイマ開始要求作成
        TimerStartReqBO timerReqBO = new TimerStartReqBO();
        timerReqBO.setOpcSbtCd(reqBO.getOpcSbtCd());
        timerReqBO.setUserId(reqBO.getUserId());
        timerReqBO.setReqDiv(TimerStartReqBO.REQDIV_START);
        timerReqBO.setTeijiScheId(reqBO.getTeijiScheId());
        timerReqBO.setStartTime(startTime);

        // タイマ管理機能へタイマ開始要求を登録
        String scheTaskId;
        // CWK2-0031MA 修正開始
        //if (startTime.after(new Date())) {
        //    // 起動開始時間が未来日の場合
        //    scheTaskId = FixtimeMeasExtrUtil.schedule(conn, new FixtimeMeasExtrTimeoutBT(), timerReqBO);
        //} else {
        //    // 起動開始時間が過去日の場合
        //    ITimeSpan timeSpan = new SimpleTimeSpan(0, 0, 0, reqBO.getScheExe());
        //    scheTaskId = FixtimeMeasExtrUtil.schedule(conn, new FixtimeMeasExtrTimeoutBT(), timerReqBO, timeSpan);
        //}
        scheTaskId = FixtimeMeasExtrUtil.schedule(conn, new FixtimeMeasExtrTimeoutBT(),
                timerReqBO, reqBO.getScheExe());
        // CWK2-0031MA 修正終了

        // タスクIDを定時計測スケジュールに設定
        FixtimeMeasScdulBO scdulBO = new FixtimeMeasScdulBO();
        scdulBO.setScheTaskId(scheTaskId);
        scdulBO.setUserId(FixtimeMeasExtrUtil.getRecUpdateId(reqBO.getUserId()));
        scdulBO.setTeijiScheId(reqBO.getTeijiScheId());
        FixtimeMeasScdulUpdDAO updDAO = new FixtimeMeasScdulUpdDAO(reqBO.getUserId());
        updDAO.update(conn, scdulBO, true);

    }

    /**
     * <p>[概 要] 定時計測スケジュール変更依頼処理を行います。</p>
     * <p>[詳 細] タイマ変更要求をタイマに登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBO 定時計測スケジュール変更依頼
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    private void scheduleChg(DBConnection conn, FixtimeMeasScdulChgReqBO reqBO)
                                throws SQLException, ComwareEisConnectionException {

        // 変更区分
        int chgDiv = reqBO.getChgDiv();
        // 状態フラグ
        int status = reqBO.getStatus();
        // タスクID
        String scheTaskId = null;

        // タイマ要求作成
        TimerStartReqBO timerReqBO = new TimerStartReqBO();
        timerReqBO.setOpcSbtCd(reqBO.getOpcSbtCd());
        timerReqBO.setUserId(reqBO.getUserId());
        timerReqBO.setTeijiScheId(reqBO.getTeijiScheId());

        // タイムアウト時に起動するBT
        IBusinessComponent timeoutBT = new FixtimeMeasExtrTimeoutBT();

        // 変更内容判定
        if ((chgDiv == FixtimeMeasScdulChgReqBO.CHGDIV_START && status == StatusFlgConstants.YET)) {
            // スケジュール開始日時の変更があり、状態フラグが「未記録」の場合

            // 起動開始時間を取得
            Date startTime = FixtimeMeasExtrUtil.calcStartTime(conn, reqBO.getScheStrtMdt().getTime());

            timerReqBO.setReqDiv(TimerStartReqBO.REQDIV_START);    // 「開始」
            timerReqBO.setStartTime(startTime);

            // タイマ管理機能へタイマ開始要求を登録
            // CWK2-0031MA 修正開始
            // scheTaskId = FixtimeMeasExtrUtil.schedule(conn, timeoutBT, timerReqBO);
            scheTaskId = FixtimeMeasExtrUtil.schedule(conn, timeoutBT, timerReqBO, reqBO.getScheExe());
            // CWK2-0031MA 修正終了

        } else if ((chgDiv == FixtimeMeasScdulChgReqBO.CHGDIV_INTERVAL && status == StatusFlgConstants.MID)) {
            // スケジュール実行間隔の変更があり、状態フラグが「記録中」の場合

            // 定時計測要求ID情報取得
            FixtimeMeasReqIdGetBO condBO = new FixtimeMeasReqIdGetBO();
            condBO.setTeijiScheId(reqBO.getTeijiScheId());
            condBO.setJyotaisbtFlg(JyotaiSbtFlgConstants.MID);
            // CWK2-0305PT 削除開始
            // condBO.setYokyuPosFlg(YokyuPosFlgConstants.ADD);
            // condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            // condBO.setSotiIfCd(SotiIfCdConstants.SNMP);
            // CWK2-0305PT 削除終了
            Iterator it = new FixtimeMeasReqIdGetDAO(reqBO.getUserId()).select(conn, condBO).iterator();

            if (it.hasNext()) {
                // 要求IDが取得できた場合
                while (it.hasNext()) {
                    // 定時計測採取終了要求送信
                    FixtimeMeasReqIdGetBO reqIdBO = (FixtimeMeasReqIdGetBO)it.next();
                    // CWK2-0144FC2 修正開始
                    //sendFixtimeMeasExtrEndReqBO(conn, reqIdBO, reqBO);
                    if (!sendFixtimeMeasExtrEndReqBO(conn, reqIdBO, reqBO)) {
                        if (MHH.isDebug()) {
                            MHH.debug("通信SVのIPが取得出来なかったため処理終了。");
                        }
                        return;
                    }
                    // CWK2-0144FC2 修正終了
                }
            }

            // 起動開始時間を取得
            Date startTime = FixtimeMeasExtrUtil.calcStartTime(conn, reqBO.getScheStrtMdt().getTime());

            timerReqBO.setReqDiv(TimerStartReqBO.REQDIV_CHG);    // 「変更」
            timerReqBO.setStartTime(startTime);

            // タイマ管理機能へタイマ変更要求を登録
            // CWK2-0031MA 修正開始
            // ITimeSpan timeSpan = new SimpleTimeSpan(0, 0, 0, reqBO.getScheExe());
            // scheTaskId = FixtimeMeasExtrUtil.schedule(conn, timeoutBT, timerReqBO, timeSpan);
            scheTaskId = FixtimeMeasExtrUtil.schedule(conn, timeoutBT, timerReqBO, reqBO.getScheExe());
            // CWK2-0031MA 修正終了


        } else if (chgDiv == FixtimeMeasScdulChgReqBO.CHGDIV_END && status == StatusFlgConstants.MID) {
            // スケジュール終了日時の変更があり、状態フラグが「記録中」の場合

            timerReqBO.setReqDiv(TimerStartReqBO.REQDIV_END);    // 「終了」
            timerReqBO.setStartTime(reqBO.getScheEndMdt());

            // タイマ管理機能へタイマ終了要求を登録
            scheTaskId = FixtimeMeasExtrUtil.schedule(conn, timeoutBT, timerReqBO);

        // CWK2-0031PT2 追加開始
        } else if (chgDiv == FixtimeMeasScdulChgReqBO.CHGDIV_INTERVAL
                && status == StatusFlgConstants.YET
                && reqBO.getScheStrtMdt().before(new Date())) {
            // スケジュール実行間隔の変更があり、状態フラグが「未記録」かつ開始日時が現在日時より過去の場合

            // 起動開始時間を取得
            Date startTime = FixtimeMeasExtrUtil.calcStartTime(conn, reqBO.getScheStrtMdt().getTime());

            timerReqBO.setReqDiv(TimerStartReqBO.REQDIV_START);    // 「開始」
            timerReqBO.setStartTime(startTime);

            // タイマ管理機能へタイマ開始要求を登録
            // CWK2-0031MA 修正開始
            // ITimeSpan timeSpan = new SimpleTimeSpan(0, 0, 0, reqBO.getScheExe());
            // scheTaskId = FixtimeMeasExtrUtil.schedule(conn, timeoutBT, timerReqBO, timeSpan);
            scheTaskId = FixtimeMeasExtrUtil.schedule(conn, timeoutBT, timerReqBO, reqBO.getScheExe());
            // CWK2-0031MA 修正終了

        // CWK2-0031PT2 追加終了
        }

        if (scheTaskId != null) {
            // タスクIDを定時計測スケジュールに設定
            FixtimeMeasScdulBO scdulBO = new FixtimeMeasScdulBO();
            scdulBO.setScheTaskId(scheTaskId);
            scdulBO.setUserId(FixtimeMeasExtrUtil.getRecUpdateId(reqBO.getUserId()));
            scdulBO.setTeijiScheId(reqBO.getTeijiScheId());
            FixtimeMeasScdulUpdDAO updDAO = new FixtimeMeasScdulUpdDAO(reqBO.getUserId());
            updDAO.update(conn, scdulBO, true);
        }

    }

    /**
     * <p>[概 要] 定時計測スケジュール停止依頼処理を行います。</p>
     * <p>[詳 細] タイマをキャンセルします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBO 定時計測スケジュール停止依頼
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void scheduleStop(DBConnection conn, FixtimeMeasScdulStopReqBO reqBO) throws SQLException {

        // 定時計測スケジュールのタスクIDをクリア
        FixtimeMeasScdulBO scdulBO = new FixtimeMeasScdulBO();
        scdulBO.setScheTaskId(null);
        scdulBO.setUserId(FixtimeMeasExtrUtil.getRecUpdateId(reqBO.getUserId()));
        scdulBO.setTeijiScheId(reqBO.getTeijiScheId());
        FixtimeMeasScdulUpdDAO updDAO = new FixtimeMeasScdulUpdDAO(reqBO.getUserId());
        updDAO.update(conn, scdulBO, true);

    }

    /**
     * <p>[概 要] 定時計測要求管理テーブルを更新します。</p>
     * <p>[詳 細] 状態種別フラグを「完了」に更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBO 定時計測スケジュール変更依頼
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasReqManage(DBConnection conn, FixtimeMeasScdulChgReqBO reqBO)
                                                                        throws SQLException {

        UpdateClause updClause = new UpdateClause();

        updClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(FixtimeMeasExtrUtil.getRecUpdateId(reqBO.getUserId()));

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(reqBO.getTeijiScheId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        SimpleSQLExecuter.update(conn, "E_TEIIJ_REQ", updClause, where, hint, true);

    }

    /**
     * <p>[概 要] 定時計測採取終了要求電文を通信サーバに送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqIdBO 定時計測要求ID情報
     * @param reqBO 定時計測スケジュール変更依頼
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws ComwareEisConnectionException サーバ・EIS間通信でエラーが発生した場合
     * @return 送信成否
     */
    // CWK2-0144FC2 修正行
    //private void sendFixtimeMeasExtrEndReqBO(DBConnection conn, FixtimeMeasReqIdGetBO reqIdBO,
    private boolean sendFixtimeMeasExtrEndReqBO(DBConnection conn, FixtimeMeasReqIdGetBO reqIdBO,
                         FixtimeMeasScdulChgReqBO reqBO) throws SQLException, ComwareEisConnectionException {

        // 定時計測採取終了要求電文
        FixtimeMeasExtrEndReqBO sendBO = new FixtimeMeasExtrEndReqBO();

        // ヘッダ部(保持している情報のみ設定)
        // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
        sendBO.setOpcSbtCd(new OpcSbtCd(reqBO.getOpcSbtCd()));
        sendBO.setEisUserId(new EisUserId(reqBO.getUserId()));
        sendBO.setSenderFunctionId(new SenderFunctionId(FixtimeMeasExtrConstants.FUNCTION_ID));
        sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        // センタ接続装置ID
        sendBO.setCenterDivId(new CenterDivId(reqIdBO.getCenterDivId()));
        // 定時計測要求ID
        sendBO.setTeijiYoukyuId(new TeijiYoukyuId(reqIdBO.getTeijiYoukyuId()));

        // 通信サーバのIPアドレスを取得
        String ipAddress = MediationServerResolver.resolveByCenterDivId(conn, reqIdBO.getCenterDivId());

        // CWK2-0144FC2 追加開始
        if (ipAddress == null) {
            FixtimeMeasExtrLogUtil.writeErrorLogNoServerIp(
                    FUNCTION_NAME, sendBO.getUserId(), reqIdBO.getCenterDivId());
            return false;
        }
        // CWK2-0144FC2 追加終了

        // 電文送信
        sendMessage(ipAddress, sendBO);

        // CWK2-0144FC2 追加行
        return true;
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
 * $Log: FixtimeMeasExtrTimerReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
