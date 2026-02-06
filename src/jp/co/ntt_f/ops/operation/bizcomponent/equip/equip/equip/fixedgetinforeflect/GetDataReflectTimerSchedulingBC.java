package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.common.util.misc.DailyTaskScheduler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定期取得情報反映処理のタイマ登録処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/02/21 CWK2-0089 SI3 対応。
 *            2006/08/09 CWK2-0080 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 * @author 2006/02/21 前田 淳子 CWK2-0089 SI3 JTEST改善対応
 * @author 2006/08/09 広瀬 直之 CWK2-0080 FC2 故障対応
 */
public final class GetDataReflectTimerSchedulingBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataReflectTimerSchedulingBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定期取得情報反映処理タイマ登録処理機能";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(GetDataReflectTimerSchedulingBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "GetDataReflectTimerSchedulingBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * 汎用コードIDです。
     */
    private static final String A_MULTCODE_ID = "001018";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetDataReflectTimerSchedulingBC(BusinessComponentContext context) {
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
     * <p>[概 要] タイマ登録処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {


        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            Integer opcSbtCd = (Integer) context.get(IBusinessComponent.OPC_SBT_CD_KEY);
            String ipAddress = (String) context.get(IBusinessComponent.HOST_ADDRESS_KEY);

            int gekijin = Integer.parseInt(context.get(IBusinessComponent.GEKIJIN_FLG_KEY).toString());

            if (gekijin == GekijinFlgConstants.CHANGE_DELIVERY
                            || gekijin == GekijinFlgConstants.RETURN_RECEIPT) {
                // CWK2-0080FC2 修正開始
                //EquipLogUtil.writeGekijinErrorLog(FUNCTION_NAME, null);
                EquipLogUtil.writeGekijinInfoLog(FUNCTION_NAME, null);
                // CWK2-0080FC2 修正終了
                return;
            }

            Iterator it = getMultipurpCodeIt(conn, ipAddress);
            while (it.hasNext()) {
                HashMap map = (HashMap) it.next();
                String codeProp = (String) map.get("A_CODE_PROP");  // コード値
                String kinouCd = (String) map.get("A_CODE_PROP3");  // 機能CD
                String time = (String) map.get("A_CODE_PROP1");     // 時間
                int hour = Integer.parseInt(time.substring(0, 2));
                int minutes = Integer.parseInt(time.substring(2, 4));
                // コード値の1桁目 = 東西OPC識別CD
                if (!codeProp.substring(0, 1).equals(String.valueOf(opcSbtCd))) {
                    continue;
                }

                // スケジュール判定
                if (containsTeikiTimer(conn, kinouCd, hour, minutes)) {
                    continue;
                }

                // タイムアウト電文の作成
                GetDataReflectTimeoutMessageBO message = new GetDataReflectTimeoutMessageBO();
                message.setOpcSbtCd(opcSbtCd.intValue());
                message.setUserId("");
                message.setNoticeText("定期取得情報反映処理のタイマ機能");
                message.setKinouCd(kinouCd);

                // 永続化設定
                AbstractSchedulerTask schedulerTask = new BusinessComponentRunner(new GetDataReflectBC(), message);
                schedulerTask.setPersistable(true);

                // タスク登録
                TimerService timer = TimerService.getInstance();
                String taskId = null;

                IScheduleIterator iterator = DailyTaskScheduler.createScheduleIterator(hour, minutes);
// CWK2-0089 SI3 削除行
//                try {
                taskId = timer.schedule(opcSbtCd.intValue(), schedulerTask, iterator, conn);
// CWK2-0089 SI3 削除開始
//                } catch (SQLException e) {
//                    throw new BusinessComponentException(e.getMessage(), e);
//                }
// CWK2-0089 SI3 削除終了

                // 定期起動タイマ管理登録
                insertTeikiTimer(conn, kinouCd, codeProp, taskId);

                if (MHH.isDebug()) {
                    StringBuffer bf = new StringBuffer();
                    bf.append("(").append(taskId).append(", ");
                    bf.append(opcSbtCd).append(", ");
                    bf.append(kinouCd).append(", ");
                    bf.append(time).append(")");
                    MHH.debug("◇定期取得タイマ◇(タスクID, 東西OPC識別CD, 機能CD, 時間) = " + bf.toString());
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 定期起動タイマ管理より既にスケジュールされているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param kinouCd 機能CD
     * @param hour 時間
     * @param minutes 分
     * @return 既にスケジュールされている場合、true されていない場合 false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean containsTeikiTimer(DBConnection conn, String kinouCd, int hour, int minutes)
        throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.column("A_TASK_ID");
        where.stringColumn("A_KINOU_CD").equal(kinouCd);
        where.stringColumn("A_MULTCODE_ID").equal(A_MULTCODE_ID);
        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIKI_TIMER", select, where, hint).iterator();
        if (it.hasNext()) {
            String taskId = (String)((Map)it.next()).get("A_TASK_ID");
            if (TimerService.getInstance().contains(taskId)) {
                // 再スケジュール
                reschedule(conn, taskId, hour, minutes);
                return true;
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("◇スケジューラ：無  定期起動タイマ管理：有◇");
                }
                // 定期起動タイマ管理の削除
                deleteTeikiTimer(conn, where);
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 定期起動タイマ管理を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param where WhereClauseオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteTeikiTimer(DBConnection conn, WhereClause where) throws SQLException {
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        SimpleSQLExecuter.delete(conn, "E_TEIKI_TIMER", where, hint);
    }

    /**
     * <p>[概 要] タスクを再スケジュールします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param taskId タスクID
     * @param hour 時
     * @param minutes 分
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void reschedule(DBConnection conn, String taskId, int hour, int minutes) throws SQLException {

        IScheduleIterator scheduler = DailyTaskScheduler.createScheduleIterator(hour, minutes);
        TimerService timer = TimerService.getInstance();
        timer.reschedule(taskId, scheduler, conn);
    }

    /**
     * <p>[概 要] 定期起動タイマ管理に登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param kinouCd 機能CD
     * @param codeProp コード値
     * @param taskId タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertTeikiTimer(DBConnection conn, String kinouCd, String codeProp, String taskId)
        throws SQLException {

        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        insert.stringColumn("A_KINOU_CD").setValue(kinouCd);
        insert.stringColumn("A_MULTCODE_ID").setValue(A_MULTCODE_ID);
        insert.stringColumn("A_CODE_PROP").setValue(codeProp);
        insert.stringColumn("A_TASK_ID").setValue(taskId);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(EquipConstants.REC_UPDATE_ID);
        SimpleSQLExecuter.insert(conn, "E_TEIKI_TIMER", insert, hint);

    }

    /**
     * <p>[概 要] 汎用コードコレクションを取得します。</p>
     * <p>[詳 細] 指定されたコードID・コード値をキーに、汎用コードマスタテーブルを検索し、
     *            汎用コードコレクションを取得します。
     *            システム日付を元に有効なデータのみを取得します。</p>
     * <p>[備 考] 特にありません</p>
     * @param conn データベースコネクション
     * @param ipAddress IPアドレス
     * @return 汎用コードコレクション
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getMultipurpCodeIt(DBConnection conn, String ipAddress)
                    throws SQLException {

        HintClause hint = new HintClause();
        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        hint.setComment(HINT_SEL);

        select.column("A_CODE_PROP");   // コード値
        select.column("A_CODE_PROP1");  // 時間
        select.column("A_CODE_PROP3");  // 機能CD

        where.stringColumn("A_MULTCODE_ID").equal(A_MULTCODE_ID);
        where.stringColumn("A_CODE_PROP2").equal(ipAddress);
        where.timestampColumn("A_YUKO_FROM_DT").lessThanEqualSysdate();
        where.timestampColumn("A_YUKO_END_DT").greaterThanSysdate();

        return SimpleSQLExecuter.select(conn, "E_MULTIPURP_CODE", select, where, hint).iterator();
    }
}

/*
 * $Log: GetDataReflectTimerSchedulingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
