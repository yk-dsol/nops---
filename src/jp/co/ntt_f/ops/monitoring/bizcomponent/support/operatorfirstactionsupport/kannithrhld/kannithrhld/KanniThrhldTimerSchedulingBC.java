package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.SQLException;
// CW32-0463 SI削除開始
//import java.text.MessageFormat;
//import java.util.Iterator;
//import java.util.Map;
// CW32-0463 SI削除終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
// CW32-0463 SI削除開始
//import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
//import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CW32-0463 SI削除終了
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ImmediateScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
// CW32-0463 SI削除開始
//import jp.co.ntt_f.ops.base.util.db.OrderByClause;
//import jp.co.ntt_f.ops.base.util.db.SelectClause;
// CW32-0463 SI削除終了
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CW32-0463 SI削除開始
//import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
//import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
// CW32-0463 SI削除終了
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// CW32-0463 SI削除行
//import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage.NoticeInfoTimerIdManageEntryBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.AbstractKannithrhldMonitoringBC;
// CW32-0463 SI追加行
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易しきい値逸脱チェックタイマ登録のビジネスコンポーネントです。</p>
 * <p>[詳 細] 簡易しきい値逸脱チェックタイマの起動をタイマ管理機能(基盤)に登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規
 *            2008/04/16 CW32-0463SI 修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 米谷 幸城 初版
 * @author 2008/04/16 山田 直樹 CW32-0463SI 修正
 */
final class KanniThrhldTimerSchedulingBC extends AbstractKannithrhldMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldTimerSchedulingBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値逸脱チェックタイマ登録処理";

    // CW32-0463 SI変更開始
    ///**
    // * SimpleSQLExecuterで実行するSQLのヒント句です。
    // */
    //private static final String HINT = DBUtil.createSelHintComment("KanniThrhldTimerSchedulingBC");

    /**
     * INSERTのSimpleSQLExecuterで実行するSQLのヒント句です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment("KanniThrhldTimerSchedulingBC");

    /**
     * UPDATEのSimpleSQLExecuterで実行するSQLのヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment("KanniThrhldTimerSchedulingBC");
    // CW32-0463 SI変更終了

    /**
     * SimpleSQLExecuterで実行するSQLのヒント句に設定するアクセスパスです。
     */
    // CW32-0463 SI変更行
    //private static final String ACCESSPATH_SERVER = "INDEX(E_SERVER E_SERVER_N2)";
    private static final String ACCESSPATH = "INDEX(E_TEIKI_TIMER E_TEIKI_TIMER_P)";

    // CW32-0463 SI削除開始
    ///**
    // * サーバ管理テーブルのテーブル名です。
    // */
    //private static final String SERVER_TABLE_NAME = "E_SERVER";
    // CW32-0463 SI削除終了

    /**
     * 汎用コードマスタのテーブル名です。
     */
    private static final String MULTIPURP_TABLE_NAME = "E_MULTIPURP_CODE";

    /**
     * 汎用コードマスタ検索用のコード値
     */
    private static final String MULT_CODE_PROP = "0";

    // CW32-0463 SI削除開始
    ///**
    // * ログに出力するサーバ管理テーブルの検索キーの書式です。
    // */
    //private static final String SERVER_SRCH_KEYS_FORMAT
    //     = "A_OPSSBT_CD = {0}"            // 東西OPC識別CD
    //        + ", A_SVR_JOTAI_FLG = {1}"   // サーバ状態フラグ
    //        + ", A_SERVER_SBT = {2}";     // サーバ種別
    // CW32-0463 SI削除終了

    /**
     * ログに出力する汎用コードマスタ検索キーの書式です。
     */
    private static final String TIMEOUT_SEC_SRCH_KEYS_FORMAT
        = "A_MULTCODE_ID = {0}"
        + ", A_CODE_PROP = {1}";

    /**
     * ログに出力するコード属性設定内容の書式です。
     */
    private static final String TIMEOUT_SEC_VALUE_FORMAT = "{0} = {1}";

    /**
     * タイマに登録するインターバル値のデフォルト値。
     */
    private static final int DEFAULT_TIMER_INTERVAL_SECOND = 60;

    // CW32-0463 SI削除開始
    ///**
    // * システムエラー時のメッセージID
    // */
    //private static final String SYSTEM_ERROR = "LZ00104";

    ///**
    // * 必須データ無し時のエラーメッセージID
    // */
    //private static final String DATA_NOT_FOUND_ERROR = "LZ00108";
    // CW32-0463 SI削除終了

    // CW32-0463 SI追加開始
    /**
     * 定期起動タイマ管理EnへのINSERT時に仮に登録するタスクＩＤです。
     */
    private static final String FAKE_TASK_ID = "0";

    /**
     * ORA-00001 「ORA-00001 一意制約：(XXXXXXX)に反しています。」のエラーコード値を示します。
     */
    public static final int ORA_00001 = 1;
    // CW32-0463 SI追加終了

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(KanniThrhldTimerSchedulingBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KanniThrhldTimerSchedulingBC(BusinessComponentContext context) {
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
        if (MHH.isDebug()) {
            MHH.debug("▼" + FUNCTION_NAME + " 開始▼");
        }
        // コネクション、東西OPC識別をコンテキストから取得します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        Integer opcSbtCd = (Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY);
        if (MHH.isDebug()) {
            MHH.debug("　<コンテキストからの引継ぎパラメータ>");
            MHH.debug("　東西OPC識別：" + opcSbtCd);
        }

        // 簡易しきい値逸脱チェックチェックタイマの登録を行う監視SVかを判定します。
        // CW32-0463SI 変更開始
        //if (!isTargetMonitoringSv(conn, opcSbtCd.intValue())) {
        //    return;
        //}
        try {
            // 定期起動タイマ管理Enに簡易しきい値タイマを登録します。
            insertKanniThrhldTimer(conn);
        } catch (SQLException ex) {
            //一意制約のエラーの場合、処理を終了する。
            if (ex.getErrorCode() == ORA_00001) {
                if (MHH.isDebug()) {
                    MHH.debug("定期起動タイマ登録済みの為、処理終了");
                }
                return;
            } else {
                throw new BusinessComponentException(ex.getMessage(), ex);
            }
        }
        // CW32-0463SI 変更終了

        // 簡易しきい値逸脱チェックタイマのタイムアウト値を取得します。
        int timeoutSec;
        try {
            timeoutSec = MultipurpCodeManager.getTimerProperty(
                                  conn, MultipurpCodeManager.KANNI_THRHLD_TIMEOUT_TIME, MULT_CODE_PROP,
                                  MultipurpCodeManager.CODE_PROP1, DEFAULT_TIMER_INTERVAL_SECOND);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // タイムアウト電文をつくります。
        TimeoutInfoBO timeoutMsg = new TimeoutInfoBO();
        timeoutMsg.setOpcSbtCd(opcSbtCd.intValue());        // 東西OPC識別CD

        // 簡易しきい値逸脱チェックタイマのタスクを生成し、永続化可能として設定する。
        AbstractSchedulerTask task = new BusinessComponentRunner(
                new KanniThrhldTimerManageBT(context), timeoutMsg);
        task.setPersistable(true);
        if (MHH.isDebug()) {
            MHH.debug("　<タイマ登録情報>");
            MHH.debug("　タイムアウト電文：" + timeoutMsg);
        }

        // スケジュール情報を設定する。
        SimpleTimeSpan timespan = new SimpleTimeSpan(0, 0, 0, timeoutSec);
        IScheduleIterator scheduleInfo = new ImmediateScheduleIterator(timespan);
        if (MHH.isDebug()) {
            MHH.debug("　スケジュール情報(timespan)：" + timespan);
            MHH.debug("　スケジュール情報(ScheduleIterator)：" + scheduleInfo);
        }

        // タイマ管理機能にタスクを登録する
        try {
            TimerService timer = TimerService.getInstance();
            String timerId = timer.schedule(opcSbtCd.intValue(), task, scheduleInfo, conn);
            if (MHH.isDebug()) {
                MHH.debug("　<タイマ登録結果>");
                MHH.debug("　タイマID：" + timerId);
            }
            // CW32-0463SI 追加行
            // 定期起動タイマEnの簡易しきい値チェックタイマのタスクＩＤを更新します。
            updateKanniThrhldTimer(conn, timerId);

        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }
    }

    /**
     * <p>[概 要] 定期起動タイマ管理Enに簡易しきい値タイマ情報の登録をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/04/16 CW32-0463SI 追加 </p>
     * @param conn ＤＢコネクション
     * @throws SQLException SQL例外の場合
     */
    private void insertKanniThrhldTimer(DBConnection conn)
    throws SQLException {

        HintClause hint = new HintClause();
        hint.clear();
        hint.setAccessPath(ACCESSPATH);
        hint.setComment(HINT_INS);

        // insert節
        InsertClause insert = new InsertClause();
        insert.clear();

        insert.stringColumn("A_KINOU_CD").setValue(FunctionConstants.KANNI_THRHLD_TIMER_MANAGE_ID);
        insert.stringColumn("A_MULTCODE_ID").setValue(MultipurpCodeManager.KANNI_THRHLD_TIMEOUT_TIME);
        insert.stringColumn("A_CODE_PROP").setValue(MULT_CODE_PROP);
        insert.stringColumn("A_TASK_ID").setValue(FAKE_TASK_ID);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(FunctionConstants.KANNI_THRHLD_TIMER_MANAGE_ID);

        int insCount = SimpleSQLExecuter.insert(conn, "E_TEIKI_TIMER", insert, hint);

    }

    /**
     * <p>[概 要] 定期起動タイマ管理Enの簡易しきい値チェックタイマのタスクＩＤ
     *            を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/04/16 CW32-0463SI 追加 </p>
     * @param conn ＤＢコネクション
     * @param taskId タイマ管理機能にて発行されたタスクＩＤ
     * @throws SQLException SQL例外の場合
     */
    private void updateKanniThrhldTimer(DBConnection conn, String taskId)
    throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("更新タスクＩＤ【" + taskId + "】");
        }

        // ヒント句の設定
        HintClause hint = new HintClause();
        hint.clear();
        hint.setAccessPath(ACCESSPATH);
        hint.setComment(HINT_UPD);

        // 更新値
        UpdateClause updClause = new UpdateClause();
        updClause.clear();

        // タスクＩＤ
        updClause.stringColumn("A_TASK_ID").setValue(taskId);
        // レコード更新日時
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(FunctionConstants.KANNI_THRHLD_TIMER_MANAGE_ID);

        // 検索条件
        WhereClause where = new WhereClause();
        where.clear();
        where.stringColumn("A_KINOU_CD").equal(FunctionConstants.KANNI_THRHLD_TIMER_MANAGE_ID);
        where.stringColumn("A_MULTCODE_ID").equal(MultipurpCodeManager.KANNI_THRHLD_TIMEOUT_TIME);
        where.stringColumn("A_CODE_PROP").equal(MULT_CODE_PROP);

        // タスクＩＤを更新する。
        SimpleSQLExecuter.update(conn, "E_TEIKI_TIMER", updClause, where, hint, false);
    }

    ///**
    // * <p>[概 要] タイマ登録を行う監視サーバかの判定処理です。</p>
    // * <p>[詳 細] 簡易しきい値逸脱チェックチェックタイマの登録を行う監視SVかを判定します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] 2008/04/15 CW32-0463SI 削除
    // * @param conn DBコネクション
    // * @param opcSbtCd 東西OPC識別CD
    // * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    // * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    // * @return 判定結果 true(タイマ登録対象のサーバ)、false(タイマ登録非対象のサーバ)
    // */
    //private boolean isTargetMonitoringSv(DBConnection conn, int opcSbtCd)
    //        throws BusinessComponentException, EscapeBusinessComponentException {

        //try {
            // ヒント句の設定
            //HintClause hint = new HintClause();
            //hint.clear();
            //hint.setAccessPath(ACCESSPATH_SERVER);
            //hint.setComment(HINT);

            //// SELECT項目の設定
            //SelectClause select = new SelectClause();
            //select.clear();
            //select.column("A_IP_ADDRESS");

            //// WHERE条件の設定
            //WhereClause where = new WhereClause();
            //where.clear();
            //// サーバ管理・東西ＯＰＣ識別ＣＤ = バインド変数(東西ＯＰＣ識別ＣＤ)
            //where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);
            //// サーバ管理・サーバ状態フラグ = 0(正常)
            //where.intColumn("A_SVR_JOTAI_FLG").equal(SvrJotaiFlgConstants.NORMAL);
            //// サーバ管理・サーバ種別 = 2(監視サーバ)
            //where.stringColumn("A_SERVER_SBT").equal(ServerSbtConstants.MONITORING);

            //// ORDER BY条件の設定
            //OrderByClause orderBy = new OrderByClause();
            //orderBy.clear();
            //// サーバ管理・サーバ管理ＩＤ（昇順）
            //orderBy.column("A_SERVERM_ID").asc();

            //Iterator serverIpResultIt =
            //    SimpleSQLExecuter.select(
            //            conn, SERVER_TABLE_NAME, select, where, orderBy, hint).iterator();
            //if (serverIpResultIt.hasNext()) {
                //// 1件目のIPアドレスを取得し、自ホストのIPアドレスと等しいかを比較する。
                //String resultIpAddress = (String)((Map)serverIpResultIt.next()).get("A_IP_ADDRESS");
                //String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
                //if (MHH.isDebug()) {
                    //MHH.debug("　<IPアドレスの比較>");
                    //MHH.debug("　サーバ管理から取得したIPアドレス：" + resultIpAddress);
                    //MHH.debug("　自ホストのIPアドレス：" + ipAddress);
                //}
                //if (ipAddress == null) {
                    //// IPアドレスの取得に失敗した場合はLZ00104(システム異常)のメッセージを
                    //// エラーレベルで出力
                    //writeErrorLog(SYSTEM_ERROR);

                    //throw new EscapeBusinessComponentException();

                //} else if (!resultIpAddress.equals(ipAddress)) {
                //    // サーバ管理から取得したIPアドレスと自ホストのIPアドレスが等しくない場合は
                //    // 処理を終了する。
                //    return false;
                //}

            //} else {
                //// 東西ＯＰＣ識別ＣＤに対応するIPアドレスが取得できない場合、
                //// LZ00108(データが存在しません)メッセージを出力する
                //String keys = MessageFormat.format(
                //        SERVER_SRCH_KEYS_FORMAT,
                //        new Object[] {new Integer(opcSbtCd), new Integer(SvrJotaiFlgConstants.NORMAL),
                //                      ServerSbtConstants.MONITORING});
                //writeErrorLog(DATA_NOT_FOUND_ERROR, new String[] {SERVER_TABLE_NAME, keys});

                //throw new EscapeBusinessComponentException();
            //}

            //// サーバ管理から取得したIPアドレスと自ホストのIPアドレスが等しい場合
            //return true;
        //} catch (SQLException ex) {
            //throw new BusinessComponentException(ex.getMessage(), ex);
        //}
    //}
}

/*
 * $Log: KanniThrhldTimerSchedulingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
