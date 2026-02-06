package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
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
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
// CWK2-0152MA 削除行
//import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
// CWK2-0152MA 削除行
//import jp.co.ntt_f.ops.common.constants.SotiKbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 電力量採取要求受付処理クラスです。</p>
 * <p>[詳 細] 電力量採取要求受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/06 CWK2-0152 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 * @author 2006/09/06 野崎 啓史 CWK2-0152 MA 故障対応
 */
public class WattmeterExtrReqAcceptBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterExtrReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(WattmeterExtrReqAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "WatterExtrReqAcceptBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PGNAME);

    /**
     * タイマ起動間隔(5分)です。
     */
    private static final ITimeSpan TIME_SPAN = new SimpleTimeSpan(0, 0, 5, 0);

    /**
     * 起動開始時刻です。
     */
    private String startTime;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WattmeterExtrReqAcceptBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public WattmeterExtrReqAcceptBC(BusinessComponentContext context) {

        super(context);
    }

    /**
     * <p>[概 要] 電力量採取要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 電力量採取開始要求電文受信
        WattmeterMeasStartReqBO wattmeterMeasStartReqBO = (WattmeterMeasStartReqBO) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        // DBコネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        try {
            if (MHH.isDebug()) {
                MHH.debug("WatterExtrReqAcceptBC START");
            }

            // 起動開始時刻を取得
            this.startTime = wattmeterMeasStartReqBO.getStartTime()
                                    + WattmeterExtrConstants.ZERO_SECOND;

            // 激甚状態を取得
            int gekijin = OpcStateManager.getGekijinFlg(conn, wattmeterMeasStartReqBO.getOpcSbtCd());
            if (MHH.isDebug()) {
                MHH.debug("激甚状態 [ " + gekijin + "]");
            }
            // 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合
            if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
               || (gekijin == GekijinFlgConstants.RETURN_RECEIPT)) {
                // 電力量計測起動再要求処理を行なう
                scheduleInsert(conn, wattmeterMeasStartReqBO);
                if (MHH.isDebug()) {
                    MHH.debug("WatterExtrReqAcceptBC END");
                }
                // 処理を終了
                return;
            }
            // 電力積算ユニット情報取得格納クラスの生成
            AdtionUnitInfoGetBO adtionUnitInfoGetBO = new AdtionUnitInfoGetBO();

            //ユーザーID、ファンクションIDの設定
            AdtionUnitInfoGetDAO adtionUnitInfoGetDAO = new AdtionUnitInfoGetDAO(wattmeterMeasStartReqBO.getUserId());

            // 電力積算ユニット情報取得
            List wattUnitList = (List)adtionUnitInfoGetDAO.select(conn, adtionUnitInfoGetBO);

            if (wattUnitList.isEmpty()) {
                // CWK2-0152MA 削除開始
                //// 電力積算ユニット情報が0件の場合
                //WattmeterExtrLog.writeDBErrorLog(WattmeterExtrConstants.FUNCTION_NAME_REQUEST,
                //                wattmeterMeasStartReqBO.getUserId(),
                //                "E_SOTI"
                //                + ", E_XFER"
                //                + ", E_SENSOR"
                //                + ", E_SITEN"
                //                + ", E_KIKIBILL"
                //                + ", E_EIGYO"
                //                + ", E_SC"
                //                + ", E_SISNKAI"
                //                + ", E_SISNJGSH"
                //                + ", E_STFOOR",
                //                "A_SOTIKBN_CD = "
                //                + SotiKbnCdConstants.ADDITION_UNIT
                //                + ", A_GENYOU_FLG = "
                //                + GenyouFlgConstants.FLAG_ON);
                // CWK2-0152MA 削除終了
                return;
            }

            int count = 0;
            //電力積算ユニット情報を順番に見に行く
            for (count = 0; count < wattUnitList.size(); count++) {
                if (MHH.isDebug()) {
                    MHH.debug("電力積算ユニット情報 [ " + count  + " ]" + "件目");
                }
                // 電力積算ユニット情報の編集
                AdtionUnitInfoGetBO row = (AdtionUnitInfoGetBO) wattUnitList.get(count);

                if (MHH.isDebug()) {
                    MHH.debug("電力積算ユニット情報 = " + row.toString());
                }

                long sakuinId = 0;

                // 電力量情報索引（旧）情報
                WattmeterInfoIndexGetBO oldWattBO = new WattmeterInfoIndexGetBO();

                // 電力量情報索引（旧）情報検索条件設定
                oldWattBO.setSotiId(row.getSotiId());
                oldWattBO.setSensorChNo(row.getSensorChNo());

                // 電力量情報索引情報取得処理の設定
                WattmeterInfoIndexGetDAO wattmeterInfoIndexGetDAO =
                                        new WattmeterInfoIndexGetDAO(wattmeterMeasStartReqBO.getUserId());

                // 電力量情報索引（旧）情報取得
                Iterator wattIt = wattmeterInfoIndexGetDAO.select(conn, oldWattBO)
                                .iterator();

                if (wattIt.hasNext()) {
                    oldWattBO = (WattmeterInfoIndexGetBO)wattIt.next();
                    if (MHH.isDebug()) {
                        MHH.debug("旧レコード取得");
                        MHH.debug("旧レコード情報 [ " + oldWattBO.toString() + "]");
                    }
                    // 電力量情報索引（旧）の電力量情報索引IDを設定
                    sakuinId = oldWattBO.getDenryokuSakuinId();
                }

                //電力情報索引レコードの(新)と(旧)が異なる内容であった場合
                if (!comareWatterInfoIndex(oldWattBO, row)) {
                    //電力索引テーブルに登録
                    sakuinId = insertWattTbl(conn, row);

                }

                //電力情報記録テーブルに登録
                insertWattInfoTbl(conn, sakuinId, wattmeterMeasStartReqBO.getUserId());
            }

            if (wattUnitList.size() == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("電力積算ユニット情報がないので終了します。");
                }
                return;
            }

            // 運転状態情報要求送信情報格納クラス編集
            WattmeterUnitInfoBO sendBo = new WattmeterUnitInfoBO();
            sendBo.setOpcSbtCd(wattmeterMeasStartReqBO.getOpcSbtCd());
            sendBo.setUserId(wattmeterMeasStartReqBO.getUserId());
            sendBo.setWattUnitList(wattUnitList);
            sendBo.setStartTime(startTime);
            if (MHH.isDebug()) {
                MHH.debug("運転状態情報要求送信情報" + sendBo.toString());
            }
            context.put(WattmeterUnitInfoBO.PARAM_KEY, sendBo);


        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] タイマ管理機能へ電力量採取スケジュールを登録します。</p>
     * <p>[詳 細] 電力量採取スケジュールを再度登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBO 電力量計測起動要求電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private final void scheduleInsert(DBConnection conn, WattmeterMeasStartReqBO reqBO)
                                                                throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("電力量採取スケジュール再登録処理 開始");
        }

        // タイマ登録処理へ電力量計測起動開始時刻を永続化可能として登録
        IScheduleIterator scheduler = new DelayScheduleIterator(TIME_SPAN);

        AbstractSchedulerTask schedulerTask = new BusinessComponentRunner(
                        new WattmeterExtrReqAcceptBT(), reqBO);

        if (MHH.isDebug()) {
            MHH.debug("スケジュール情報 [" + scheduler.toString() + "]");
            MHH.debug("電力量計測起動再要求 [ " + reqBO.toString() + "]");
        }

        // タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        String taskId = null;
        taskId = timer.schedule(reqBO.getOpcSbtCd(), schedulerTask, scheduler, conn);
        if (MHH.isDebug()) {
            MHH.debug("Scheduled Task ID ==> " + taskId);
        }
        if (MHH.isDebug()) {
            MHH.debug("電力量採取スケジュール再登録処理 終了");
        }

    }


    /**
     * <p>[概 要] 電力量情報索引レコードの比較結果を返します。</p>
     * <p>[詳 細] 電力量情報索引レコードの新旧情報を比較し、その結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param oldInfo  電力量情報索引レコード（旧）
     * @param newInfo  電力積算ユニット情報
     * @return 検索結果
     */
    private final boolean comareWatterInfoIndex(WattmeterInfoIndexGetBO oldInfo, AdtionUnitInfoGetBO newInfo) {
        // 電力量情報索引（旧）情報格納

        if (MHH.isDebug()) {
            MHH.debug("電力量情報索引レコード比較処理 開始");
        }
        // 各項目の内容を比較
        if ((oldInfo.getSitenCd() == newInfo.getSitenCd())
           && (oldInfo.getSitenRid() == newInfo.getSitenRid())
           && (oldInfo.getEigyoCd() == newInfo.getEigyoCd())
           && (oldInfo.getEigyoRid() == newInfo.getEigyoRid())
           && (oldInfo.getScCd() == newInfo.getScCd())
           && (oldInfo.getScRid() == newInfo.getScRid())
           && (oldInfo.getBillId().equals(newInfo.getBillId()))
           && (oldInfo.getBillRid() == newInfo.getBillRid())
           && (oldInfo.getFloorCd() == newInfo.getFloorCd())
           && (StringCompareUtil.isStringCompare(oldInfo.getFloorNm(), newInfo.getFloorNm()))
           && (oldInfo.getSotiId().equals(newInfo.getSotiId()))
           && (oldInfo.getKsouchiRid() == newInfo.getKsouchiRid())
           && (oldInfo.getSisnkaiCd() == newInfo.getSisnkaiCd())
           && (oldInfo.getSisnkaiRid() == newInfo.getSisnkaiRid())
           && (oldInfo.getSisnjgshCd() == newInfo.getSisnjgshCd())
           && (oldInfo.getSisnjgshRid() == newInfo.getSisnjgshRid())
           && (oldInfo.getSensorChNo() == newInfo.getSensorChNo())
           && (StringCompareUtil.isStringCompare(oldInfo.getPointNm(), newInfo.getPointNm()))
           && (StringCompareUtil.isStringCompare(oldInfo.getKeisokuBunrui(), newInfo.getKeisokuBunrui()))
           && (oldInfo.getKeisokutaniCd() == newInfo.getKeisokutaniCd())
           && (oldInfo.getBairitu().equals(newInfo.getBairitu()))) {
            if (MHH.isDebug()) {
                MHH.debug(" 一致データ");
            }
           return true;
        }
        // 不一致項目が存在する場合
        if (MHH.isDebug()) {
            MHH.debug(" 不一致データ");
        }
        return false;

    }

    /**
     * <p>[概 要] 電力量情報索引テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param row AdtionUnitInfoGetBOオブジェクト
     * @return 電力量情報索引ＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long insertWattTbl(DBConnection conn, AdtionUnitInfoGetBO row)
                    throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("電力量情報索引レコード登録処理 開始");
        }
        HintClause hintClauseIns = new HintClause();
        hintClauseIns.clear();
        hintClauseIns.setComment(HINT_INS);

        // 電力量情報索引IDをシーケンスから取得
        final long autoNo = OracleSequenceGenerator.nextLongValue(conn,
                        "A_DENRYOKU_SAKUIN_ID_SEQ");
        InsertClause insClause = new InsertClause();
        insClause.longColumn("A_DENRYOKU_SAKUIN_ID").setValue(autoNo);
        if (MHH.isDebug()) {
            MHH.debug(" autoNo" + autoNo);
        }
        insClause.intColumn("A_SITEN_CD").setValue(row.getSitenCd());
        insClause.longColumn("A_SITEN_RID").setValue(row.getSitenRid());
        insClause.intColumn("A_EIGYO_CD").setValue(row.getEigyoCd());
        insClause.longColumn("A_EIGYO_RID").setValue(row.getEigyoRid());
        insClause.intColumn("A_SC_CD").setValue(row.getScCd());
        insClause.longColumn("A_SC_RID").setValue(row.getScRid());
        insClause.stringColumn("A_BILL_ID").setValue(row.getBillId());
        insClause.longColumn("A_BILL_RID").setValue(row.getBillRid());
        insClause.intColumn("A_FLOOR_CD").setValue(row.getFloorCd());
        insClause.stringColumn("A_FLOOR_NM").setValue(row.getFloorNm());
        insClause.stringColumn("A_SOTI_ID").setValue(row.getSotiId());
        insClause.longColumn("A_KSOUCHI_RID").setValue(row.getKsouchiRid());
        insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());
        insClause.longColumn("A_SISNKAI_RID").setValue(row.getSisnkaiRid());
        insClause.longColumn("A_SISNJGSH_CD").setValue(row.getSisnjgshCd());
        insClause.longColumn("A_SISNJGSH_RID").setValue(row.getSisnjgshRid());
        insClause.intColumn("A_SENSOR_CH_NO").setValue(row.getSensorChNo());
        insClause.stringColumn("A_POINT_NM").setValue(row.getPointNm());
        insClause.stringColumn("A_KEISOKU_BUNRUI").setValue(row.getKeisokuBunrui());
        SimpleSQLExecuterUtil.setIntNull(insClause, "A_KEISOKUTANI_CD", row.getKeisokutaniCd());
        insClause.bigDecimalColumn("A_BAIRITU").setValue(row.getBairitu());
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(WattmeterExtrConstants.FUNCTION_ID);
        SimpleSQLExecuter.insert(conn, "E_DEN_IDX", insClause, hintClauseIns);
        if (MHH.isDebug()) {
            MHH.debug("電力情報索引テーブルに登録処理");
            MHH.debug("autoNo = " + autoNo);
            MHH.debug("sitenCd = " + row.getSitenCd());
        }
        if (MHH.isDebug()) {
            MHH.debug("電力量情報索引レコード登録処理 終了");
        }
        return autoNo;
    }


    /**
     *
     * <p>[概 要] 電力情報記録テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param sakuinId 電力情報索引ID
     * @param userId ユーザID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private final void insertWattInfoTbl(DBConnection conn, long sakuinId, String userId)
                                                            throws SQLException {


        if (MHH.isDebug()) {
            MHH.debug("電力量情報記録情報登録処理 開始");
        }

        // 電力情報記録IDをシーケンスから取得
        final long autoNo = OracleSequenceGenerator.nextLongValue(conn,
                                                        "A_DENRYOKUKI_ID_SEQ");

        WattmeterInfoRecEntryBO entryBO = new WattmeterInfoRecEntryBO();
        entryBO.setDenryokukiId(autoNo);        // 電力量情報記録ID
        entryBO.setDenryokuSakuinId(sakuinId);  // 電力量情報索引ID
        entryBO.setDenKeiMdt(this.startTime);   // 計測日時
        entryBO.setKeisokuErrCd(KeisokuErrCdConstants.INITIAL_VALUE);
                                                // 計測値エラーコード
        entryBO.setRecUpdateId(WattmeterExtrConstants.FUNCTION_ID);
                                                // レコード更新者

        WattmeterInfoRecEntryDAO entryDAO = new WattmeterInfoRecEntryDAO(userId);
        entryDAO.insert(conn, entryBO);
        if (MHH.isDebug()) {
            MHH.debug("電力量情報記録情報登録処理 終了");
        }
    }


    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {

        return WattmeterExtrConstants.FUNCTION_NAME_REQUEST;
    }
}
/*
 * $Log: WattmeterExtrReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */