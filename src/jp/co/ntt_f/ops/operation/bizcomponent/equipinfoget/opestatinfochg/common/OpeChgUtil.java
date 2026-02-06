package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GamenIdConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.SyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 運転状態情報変換機能グループ共通クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/11/01 v3_1-52, v3_1-437 新規。<br>
 *            2017/06/21 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 * @author 2017/06/21 陳 ろ III-V1-5-1 変更
 */
public final class OpeChgUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeChgUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "OpeChgUtil";

    /**
     * 1ゾーン（処理番号 x'BA'）を表します。
     */
    public static final String ZONE1 = "BA";

    /**
     * 24ゾーン（処理番号 x'D1'）を表します。
     */
    public static final String ZONE24 = "D1";

    // III-V1-5-1 変更開始
    ///**
    // * 蓄電池計測情報取得スケジュール登録処理の登録されたタスクIDをコンテキストに格納するキー名称です。
    // */
    //public static final String BATTSCDUL_TASKID = "BATTMEASINFOGETSCDULENTRYBT_TASKID";

    /**
     * 蓄電池計測情報取得スケジュール登録処理の登録された東のタスクIDをコンテキストに格納するキー名称です。
     */
    public static final String BATTSCDUL_EAST_TASKID = "BATTMEASINFOGETSCDULENTRYBT_EAST_TASKID";

    /**
     * 蓄電池計測情報取得スケジュール登録処理の登録された西のタスクIDをコンテキストに格納するキー名称です。
     */
    public static final String BATTSCDUL_WEST_TASKID = "BATTMEASINFOGETSCDULENTRYBT_WEST_TASKID";
    // III-V1-5-1 変更終了

    /**
     * 蓄電池計測情報取得要求受付処理の登録されたタスクIDをコンテキストに格納するキー名称です。
     */
    public static final String BATTREQ_TASKID = "BATTMEASINFOGETREQACCEPTBT_TASKID";

    /**
     * 蓄電池計測情報取得要求受付処理の次設備要求タスクをコンテキストに格納するキー名称です。
     */
    public static final String BATTREQ_NEXTTASK = "BATTMEASINFOGETREQACCEPTBT_NEXTTASK";

    /**
     * 蓄電池運転状態情報要求送信処理の送信電文リストをコンテキストに格納するキー名です。
     */
    public static final String BATT_SENDLIST_KEY = "BATTMEASINFOGETREQSENDBC_SENDLIST_KEY";

    /**
     * 処理開始時のメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージIDです。
     */
    private static final String RELEASE_FAIL = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力するシステム異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_FAIL = "LZ00112";

    /**
     * JMSException時のメッセージIDです。
     */
    private static final String JMSEXC = "LZ00123";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンスの生成を禁止します。</p>
     */
    private OpeChgUtil() {
    }

    /**
     * <p>[概 要] 現在日付+指定時分を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] YYYYMMDDHH24MIの形式で返します。</p>
     * @param time 指定時分(HH24MI)
     * @return システム日付+指定時分
     */
    public static String getSysdateTime(String time) {
        StringBuffer date = new StringBuffer();
        GregorianCalendar cal = new GregorianCalendar();
        int yyyymmdd = cal.get(GregorianCalendar.YEAR) * 10000
                     + (cal.get(GregorianCalendar.MONTH) + 1) * 100
                     + cal.get(GregorianCalendar.DATE);
        date.append(yyyymmdd).append(time);
        return date.toString();
    }

    /**
     * <p>[概 要] 基準日時以降に劣化試験警報が行われているか判定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param time 復旧基準日時
     * @param funcName 実行機能名
     * @param userId ユーザID
     * @return 基準日以降に発生中の警報が存在した場合true
     * @throws SQLException DBエラー
     */
    public static boolean isRekkaTesting(DBConnection conn, String sotiId, Timestamp time,
            String funcName, String userId) throws SQLException {
        return isKeihoGenerating(conn, sotiId, TikiTansiSbtCdConstants.REKKA_TEST, time, funcName, userId);
    }

    /**
     * <p>[概 要] 基準日時以降の発生中警報有無判定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param tikiSbtCd 地気端子種別CD
     * @param time 復旧基準日時
     * @param funcName 実行機能名
     * @param userId ユーザID
     * @return 基準日以降に発生中の警報が存在した場合true
     * @throws SQLException DBエラー
     */
    public static boolean isKeihoGenerating(DBConnection conn, String sotiId, int tikiSbtCd, Timestamp time,
            String funcName, String userId) throws SQLException {

        if (isKeihoGenerating(conn, sotiId, tikiSbtCd)) {
            return true;
        }

        RestKeihorSelectBO reqBO = new RestKeihorSelectBO();
        reqBO.setSotiId(sotiId);
        reqBO.setTikiTansiSbtCd(tikiSbtCd);
        if (time != null) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            reqBO.setTime(dateFormat.format(time));
        }
        Integer keihorCnt = (Integer)new RestKeihorSelectDAO(funcName, userId).select(conn, reqBO).iterator().next();
        if (keihorCnt.intValue() > 0) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 発生中警報有無判定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param tikiSbtCd 地気端子種別CD
     * @return 発生中の警報が存在した場合true
     * @throws SQLException DBエラー
     */
    public static boolean isKeihoGenerating(DBConnection conn, String sotiId, int tikiSbtCd) throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_TIKITANSISBT_CD").equal(tikiSbtCd);
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PGNAME));
        if (SimpleSQLExecuter.selectCount(conn, "E_KEIHO", where, hint) > 0) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 激甚状態を判定します。 </p>
     * <p>[詳 細] 激甚状態が「切り替え・引渡し中」もしくは「切り戻し・引き取り中」の場合、真を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別
     * @return 判定結果
     * @throws SQLException DBアクセスエラー
     */
    public static boolean isChangedeliveryReturnreceipt(DBConnection conn, int opcSbtCd) throws SQLException {
        int gekijin = OpcStateManager.getGekijinFlg(conn, opcSbtCd);
        // 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合
        if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
                || (gekijin == GekijinFlgConstants.RETURN_RECEIPT)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 収集中蓄電池計測情報記録・蓄電池計測情報索引削除処理です。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param funcName 実行機能名
     * @param userId ユーザID
     * @param mhh ログ出力用MessageHandlingHelper
     * @throws SQLException DBアクセスエラー
     */
    public static void delCollecting(DBConnection conn, String sotiId, String funcName, String userId,
            MessageHandlingHelper mhh) throws SQLException {
        int delCnt;
        // 蓄電池計測情報記録削除
        BatteryInfoDeleteDAO infoDelDAO = new BatteryInfoDeleteDAO(funcName, userId);
        BatteryInfoDeleteBO infoDelBO = new BatteryInfoDeleteBO();
        infoDelBO.setSotiId(sotiId);
        delCnt = infoDelDAO.delete(conn, infoDelBO);
        writeDebugLog(mhh, "蓄電池計測情報記録削除件数: " + delCnt);

        // 蓄電池計測情報索引削除
        HintClause hint = new HintClause();
        hint.setAccessPath("INDEX(E_BATT_INFO_IDX E_BATT_INFO_IDX_U1)");
        hint.setComment(DBUtil.createDelHintComment(PGNAME));
        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_SYU_FLG").equal(SyuFlgConstants.MID);
        delCnt = SimpleSQLExecuter.delete(conn, "E_BATT_INFO_IDX", where, hint);
        writeDebugLog(mhh, "蓄電池計測情報索引削除件数: " + delCnt);
    }

    /**
     * <p>[概 要] 要求元画面IDを取得します。</p>
     * <p>[詳 細] 要求管理を検索し、レコードが存在する場合該当する画面IDを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param untngId 運転状態グループID
     * @return 画面ID
     * @throws SQLException データベースアクセスエラー
     */
    public static String getReqGamenId(DBConnection conn, long untngId) throws SQLException {

        // ユニット集計のチェック
        if (getYoukyukId(conn, untngId, GamenIdConstants.UNIT_GAMEN).hasNext()) {
            return GamenIdConstants.UNIT_GAMEN;
        }

        // 劣化試験情報取得のチェック
        if (getYoukyukId(conn, untngId, GamenIdConstants.LOST_GAMEN).hasNext()) {
            return GamenIdConstants.LOST_GAMEN;
        }

        // 蓄電池計測情報取得のチェック
        if (getYoukyukId(conn, untngId, GamenIdConstants.BATT_GAMEN).hasNext()) {
            return GamenIdConstants.BATT_GAMEN;
        }

        return null;
    }

    /**
     * <p>[概 要] 運転状態取得要求管理処理（削除）を実行します。 </p>
     * <p>[詳 細] 運転状態グループID、画面IDより運転状態、運転状態グループ、要求管理の削除を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @param gamenId 画面ID
     * @param mhh ログ出力用MessageHandlingHelper
     * @return 運転状態取得要求管理処理の実行有無
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 設備状態管理振分処理に失敗した場合
     * @throws EscapeBusinessComponentException 設備状態管理振分処理に失敗した場合
     */
    public static boolean delReqManage(BusinessComponentContext context, DBConnection conn, long untngId,
            String gamenId, MessageHandlingHelper mhh)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 運転状態グループIDと画面IDから要求管理IDのIterator取得
        Iterator it = getYoukyukId(conn, untngId, gamenId);

        if (!it.hasNext()) {
            return false;
        }

        while (it.hasNext()) {
            // 運転状態グループID削除要求
            OpeStatGroupIdDeleteReqBO opeReqBO = new OpeStatGroupIdDeleteReqBO();
            opeReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
            opeReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_DELETE);
            opeReqBO.setGamenId(gamenId);
            opeReqBO.setUntngId(untngId);
            opeReqBO.setYoukyukId(((BigDecimal)((Map)it.next()).get("A_YOUKYUK_ID")).longValue());
            writeDebugLog(mhh, "運転状態グループID削除要求: " + opeReqBO.toString());
            // コンポーネントコンテキストに依頼電文セット
            context.put(OpeStatGroupIdDeleteReqBO.PARAM_KEY, opeReqBO);
            new EquipStatManageDistrbBC(context).action();
            OpeStatGroupIdDeleteReplyBO opeReplyBO =
                (OpeStatGroupIdDeleteReplyBO) context.get(OpeStatGroupIdDeleteReplyBO.PARAM_KEY);
            writeDebugLog(mhh, "運転状態グループID削除応答: " + opeReplyBO.toString());
        }
        return true;
    }

    /**
     * <p>[概 要] 要求管理ID取得処理です。 </p>
     * <p>[詳 細] 運転状態グループIDと画面IDから要求管理IDを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection
     * @param untngId 運転状態グループID
     * @param gamenId 画面ID
     * @return 要求管理ID
     * @throws SQLException DBアクセスエラー
     */
    private static Iterator getYoukyukId(DBConnection conn, long untngId, String gamenId) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_YOUKYUK_ID");
        WhereClause where = new WhereClause();
        where.longColumn("A_UNTNG_ID").equal(untngId);
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        where.stringColumn("A_GAMEN_ID").equal(gamenId);
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PGNAME));

        return SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where, hint).iterator();
    }

    /**
     * <p>[概 要] 開始ログを出力します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param funcName 実行機能名
     * @param userId ユーザID
     */
    public static void writeStartLog(String funcName, String userId) {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(funcName);
        infoLogHelper.setUserId(userId);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {funcName});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了ログを出力します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param funcName 実行機能名
     * @param userId ユーザID
     */
    public static void writeEndLog(String funcName, String userId) {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(funcName);
        infoLogHelper.setUserId(userId);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {funcName});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] リソースの解放警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param funcName 実行機能名
     * @param userId ユーザID
     * @param e 警告ログの出力原因となった例外
     */
    public static void writeReleaseFailLog(String funcName, String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(funcName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_FAIL);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 接続の取得に失敗した場合のログを出力します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param funcName 実行機能名
     * @param userId ユーザID
     */
    public static void writeConnErrLog(String funcName, String userId) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(funcName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(CONNECTION_FAIL);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] JMSException時のログを出力します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param funcName 実行機能名
     * @param userId ユーザID
     */
    public static void writeJMSExceptionLog(String funcName, String userId) {
        WarningLogHelper warnLogHelper = new WarningLogHelper();
        warnLogHelper.setExecutorName(funcName);
        warnLogHelper.setUserId(userId);
        warnLogHelper.setMessageId(JMSEXC);
        warnLogHelper.setMessageValues(new Object[]{funcName});
        warnLogHelper.writeLog();
    }

    /**
     * <p>[概 要] デバッグログを出力します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mhh ログ出力用MessageHandlingHelper
     * @param message 出力するメッセージ
     */
    public static void writeDebugLog(MessageHandlingHelper mhh, String message) {
        if (mhh.isDebug()) {
            mhh.debug(message);
        }
    }
}

/*
 * $Log: OpeChgUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
