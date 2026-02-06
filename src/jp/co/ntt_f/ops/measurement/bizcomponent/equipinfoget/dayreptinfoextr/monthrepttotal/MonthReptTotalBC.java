package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.monthrepttotal;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.MaxHukaFlgConstants;
import jp.co.ntt_f.ops.common.constants.MaxYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.MinHukaFlgConstants;
import jp.co.ntt_f.ops.common.constants.MinYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SumYukoFlgConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 月報集計処理クラスです。</p>
 * <p>[詳 細] 月報集計処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/11 CWK2-0191 PT2 対応。
 *            2006/09/21 CWK2-0117 FC2 対応。
 *            2007/02/05 CWK2-0050 S後 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/07/11 伊藤 正顕 CWK2-0191 PT2 故障修正
 * @author 2006/09/21 野崎 啓史 CWK2-0117 FC2 故障対応
 * @author 2007/02/05 野崎 啓史 CWK2-0050 S後 故障対応
 */
public class MonthReptTotalBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonthReptTotalBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行処理名です。
     */
    private static final String FUNCTION_NAME = "月報集計処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonthReptTotalBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * DB検索結果なしのメッセージIDです。
     */
    public static final String DB_ERR = "LZ00108";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MonthReptTotalBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * ２４時間を示します。
     */
    private static final long HOUR = 24L;

    /**
     * ６０分を示します。
     */
    private static final long MINUTE = 60L;

    /**
     * ６０秒を示します。
     */
    private static final long SECOND = 60L;

    /**
     * ミリ秒を示します。
     */
    private static final long MILISECOND = 1000L;

    /**
     * 負荷率計算時のスケールを示します。
     */
    private static final int SCALE = 6;

    /**
     *  定格容量値（０）を示します。
     */
    private static final BigDecimal TEIKAKU = new BigDecimal("0");

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonthReptTotalBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonthReptTotalBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {
        AbstractTimeoutMessage req = (AbstractTimeoutMessage) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 月報集計処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 月報集計処理に失敗した場合
     * @throws EscapeBusinessComponentException 月報集計処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {
        // 月報集計開始要求電文受信
        MonthReptTotalStartReqBO reqBo = (MonthReptTotalStartReqBO) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        try {

            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 激甚状態を取得
            int gekijin = OpcStateManager.getGekijinFlg(conn, reqBo.getOpcSbtCd());
            if (MHH.isDebug()) {
                MHH.debug("激甚状態 [" + gekijin + "]");
            }
            // 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合
            if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
                            || (gekijin == GekijinFlgConstants.CHANGE_RECEIPT)) {
                // 処理を終了する（再スケジュールしない）
                return;
            }

            // コンテキストから日報情報検索用ＢＯを取得
            DayReptInfoRecGetBO nippoBO = (DayReptInfoRecGetBO)context.get(DayReptInfoRecGetBO.PARAM_KEY);
            DayReptInfoRecGetDAO nippoDAO = new DayReptInfoRecGetDAO(reqBo.getUserId());
            nippoBO.setBillId(billId);  // BTで設定されたビルＩＤをセット
            // 日報情報検索結果（ビル単位）の取得
            ArrayList nippoList = (ArrayList)nippoDAO.select(conn, nippoBO);

            if (nippoList.size() <= 0) {
                // 日報情報記録無しの場合は終了する
                return;
            }

            /*
             * 月報情報集計処理
             */
            if (MHH.isDebug()) {
                MHH.debug("月報情報集計処理（ビルID = " + billId + ", 日報情報件数 = " + nippoList.size() + "）");
            }

            // 使用する変数の初期化
            ArrayList nippoSakuinIdList = new ArrayList();
            DayReptInfoRecCalcBO nippoCalcBO = null;
            BigDecimal teikaku = null;
            long nippoSakuinId = NullValueConstants.LONG_NULL;
            // 取得した日報情報データ件数分、以下の処理を行う。
            for (int i = 0; i < nippoList.size(); i++) {

                DayReptInfoRecGetBO nippoData = (DayReptInfoRecGetBO)nippoList.get(i);
                if (MHH.isDebug()) {
                    MHH.debug("日報情報記録 = " + nippoData.toString());
                }
                if (i != 0 && nippoData.getNippoSakuinId() == nippoSakuinId) {
                    // ２回目以降ループ時 かつ 前回の日報索引ＩＤと同一の日報・月報記録索引ＩＤは読み飛ばす
                    continue;
                }

                /*
                 * 日報情報記録より各項目を取得
                 */
                nippoSakuinId = nippoData.getNippoSakuinId();       // 日報索引ＩＤ
                Timestamp kensokuDt = nippoData.getKeisokuDt();         // 計測年月
                Timestamp keisokuDtTo = nippoBO.getKeisokuDtTo();       // 計測日(TO)

                /*
                 * 日報月報情報索引の検索
                 */
                Iterator itnipgepidx = selectNipGepIdx(conn, nippoSakuinId);
                if (itnipgepidx.hasNext()) {
                    // 該当データ有りの場合、定格容量値を取得
                    HashMap dataNipGepIdx = (HashMap) itnipgepidx.next();
                    teikaku = ((BigDecimal) dataNipGepIdx.get("A_TEIKAKU"));
                } else {
                    // 該当データ無しの場合、エラーログを出力して終了処理
                    String table = "E_NIP_GEP_IDX";
                    String key = "A_NIPPO_SAKUIN_ID = " + nippoSakuinId;
                    // CWK2-0117FC2 修正行
                    //MonthReptTotalUtil.writeErrorLogMsg(FUNCTION_NAME, reqBo.getUserId(), table, key);
                    MonthReptTotalUtil.writeWarningLogMsg(FUNCTION_NAME, reqBo.getUserId(), table, key);
                    return;
                }

                /*
                 * 月報情報記録の検索
                 */
                ArrayList listgeppo = selectGeppo(conn, nippoSakuinId);
                HashMap dataGeppo = new HashMap();
                Timestamp geppoSumMdt = null;
                String geppoKeisokuYm = null;
                if (listgeppo != null && listgeppo.size() > 0) {

                    /*
                     * 月報情報記録レコードが取得できた場合
                     */
                    dataGeppo = (HashMap)listgeppo.get(0);
                    geppoSumMdt = ((Timestamp)dataGeppo.get("A_GEPPO_SUM_MDT"));  // 月報集計年月日
                    geppoKeisokuYm = ((String)dataGeppo.get("A_KENSOKU_YM"));     // 月報計測年月

                    if (MHH.isDebug()) {
                        MHH.debug("月報情報記録(更新前) = " + dataGeppo.toString());
                    }

                    if ((geppoSumMdt.before(kensokuDt))
                                    && (!geppoSumMdt.equals(MonthReptTotalUtil.getInitKeisokuDt()))) {

                        /*
                         * 前回以前の月報集計が反映されていない場合
                         * ・月報集計日時が、取得した日報情報記録の計測日より過去の場合
                         *   条件を修正して、日報情報記録の再取得を行う
                         */
                        geppoSumMdt = MonthReptTotalUtil.convertKeisokuDtForSel(geppoSumMdt);
                        if (MHH.isDebug()) {
                            MHH.debug("計測日（FROM）再設定" + geppoSumMdt.toString());
                        }
                        // 日報情報記録を取得
                        DayReptInfoRecGetBO nippoAgainBO = new DayReptInfoRecGetBO();
                        DayReptInfoRecAgainGetDAO nippoAgainDAO = new DayReptInfoRecAgainGetDAO(
                                        reqBo.getUserId());
                        // 計測日（FROM）の設定（月報集計日時の時分秒は０を設定）
                        nippoAgainBO.setKeisokuDtFrom(geppoSumMdt);
                        // 計測日（TO）の設定（システム日付の時分秒は０を設定）
                        nippoAgainBO.setKeisokuDtTo(keisokuDtTo);
                        // 日報・月報記録索引ID
                        nippoAgainBO.setNippoSakuinId(nippoSakuinId);
                        Collection resultAgain = null;
                        resultAgain = nippoAgainDAO.select(conn, nippoAgainBO);
                        // 日報・月報記録索引ID毎の日報情報記録を格納
                        nippoSakuinIdList = (ArrayList)resultAgain;
                    } else {

                        /*
                         * 前回の月報集計が反映されている場合
                         * ・日報・月報記録索引ID毎の日報情報記録を格納
                         */
                        nippoSakuinIdList = getNippoSakuinIdList(nippoList, nippoSakuinId);
                    }
                } else {

                    /*
                     * 月報情報記録レコードが存在しない場合
                     */
                    if (!MonthReptTotalUtil.judgeKeisokuDt(kensokuDt)) {

                        /*
                         * 日報情報記録の計測日が月初でない場合
                         * ・条件を修正して日報情報記録の再取得を行う
                         */
                        geppoSumMdt = MonthReptTotalUtil.convertKeisokuDtForSelFirstDay(kensokuDt);
                        if (MHH.isDebug()) {
                            MHH.debug("計測日（FROM）(月初日）再設定 [ " + geppoSumMdt.toString() + " ]");
                        }
                        // 日報情報記録を取得
                        DayReptInfoRecGetBO nippoAgainBO = new DayReptInfoRecGetBO();
                        DayReptInfoRecAgainGetDAO nippoAgainDAO = new DayReptInfoRecAgainGetDAO(
                                        reqBo.getUserId());
                        // 計測日（FROM）の設定（月報集計日時の時分秒は０を設定）
                        nippoAgainBO.setKeisokuDtFrom(geppoSumMdt);
                        // 計測日（TO）の設定（システム日付の時分秒は０を設定）
                        nippoAgainBO.setKeisokuDtTo(keisokuDtTo);
                        // 日報・月報記録索引ID
                        nippoAgainBO.setNippoSakuinId(nippoSakuinId);
                        Collection resultAgain = null;
                        resultAgain = nippoAgainDAO.select(conn, nippoAgainBO);
                        // 日報・月報記録索引ID毎の日報情報記録を格納
                        nippoSakuinIdList = (ArrayList) resultAgain;
                    } else {
                        // 日報・月報記録索引ID毎の日報情報記録を格納
                        nippoSakuinIdList = getNippoSakuinIdList(nippoList, nippoSakuinId);
                    }
                }

                /*
                 * 日報情報記録レコードの集計
                 * ・集計用クラス作成（日報情報記録情報１件から１時間単位に２４件のデータを作成する）
                 */
                nippoCalcBO = new DayReptInfoRecCalcBO(nippoSakuinIdList);
                ArrayList keisokuYmList = nippoCalcBO.getKensokuYmList();
                String keisokuYm = new String();
                for (int j = 0; j < keisokuYmList.size(); j++) {
                    // 日報情報記録の検索月分、繰り返し
                    keisokuYm = (String) keisokuYmList.get(j);
                    if (listgeppo != null && listgeppo.size() > 0) {
                        // 月報情報記録が存在する場合
                        // CWK2-0050S後 修正開始
                        //if ((keisokuYm.compareTo(geppoKeisokuYm) < 0)
                        //                || (keisokuYm.compareTo(geppoKeisokuYm) == 0)) {
                        if (keisokuYm.compareTo(geppoKeisokuYm) < 0) {
                            // 日報の計測年月が月報情報記録の計測年月より前の場合は何も処理しない
                            if (MHH.isDebug()) {
                                MHH.debug("計測年月 " + keisokuYm + " は更新対象ではありません");
                            }
                        } else if (keisokuYm.compareTo(geppoKeisokuYm) == 0) {
                        // CWK2-0050S後 修正終了
                            // 日報の計測年月が、月報情報記録の計測年月以前の場合
                            if (keisokuYm.equals(geppoKeisokuYm)
                                    && nippoCalcBO.getGeppoSumMdt(keisokuYm, geppoSumMdt) != null) {
                                // 計測年月に該当する日報情報記録に、
                                // 月報集計日時より未来の日時のレコードが存在する場合
                                // 月報情報記録の更新を行う
                                updateGeppo(conn, dataGeppo, nippoCalcBO, keisokuYm, teikaku);
                            }
                        } else {
                            // 日報の計測年月が月報情報記録の計測年月より未来の年月の場合
                            // 月報情報記録の登録を行う
                            insertGeppo(conn, nippoCalcBO, keisokuYm, teikaku);
                        }
                    } else {
                        // 月報情報が存在しない場合、月報情報の登録を行う
                        insertGeppo(conn, nippoCalcBO, keisokuYm, teikaku);
                    }
                }
            }
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ParseException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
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
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {
        AbstractTimeoutMessage req = (AbstractTimeoutMessage) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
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
     * <p>[概 要] 月報情報記録を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param newNippoSakuinId 日報・月報記録索引ＩＤ
     * @return 検索結果
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    private ArrayList selectGeppo(DBConnection conn, long newNippoSakuinId) throws SQLException {

        String hintIndex = "INDEX(E_GEPPO E_GEPPO_N1) ";

        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        where.clear();
        selClause.clear();
        ordClause.clear();
        hintClauseSel.clear();
        hintClauseSel.setComment(hintIndex + HINT_SEL);

        // 取得項目
        selClause.column("A_NIPPO_SAKUIN_ID"); // 日報・月報記録索引ＩＤ
        selClause.column("A_KENSOKU_YM"); // 計測年月
        selClause.column("A_GEPPO_SUM_MDT"); // 月報集計日時
        selClause.column("A_SUM_YUKO_FLG"); // 集計有効無効フラグ
        selClause.column("A_MIN_YUKO_FLG"); // 最小値状態ＣＤ
        selClause.column("A_MIN_KEISOKU_MM"); // 最小値／計測月
        selClause.column("A_MIN_MM_MDT"); // 最小値日時分／計測月
        selClause.column("A_MIN_HUKA_FLG"); // 最小負荷率有効無効フラグ
        selClause.column("A_MIN_HUKA_RT"); // 負荷率（最小値）／計測月
        selClause.column("A_MAX_YUKO_FLG"); // 最大値状態ＣＤ
        selClause.column("A_MAX_KEISOKU_MM"); // 最大値／計測月
        selClause.column("A_MAX_MM_MDT"); // 最大値日時分／計測月
        selClause.column("A_MAX_HUKA_FLG"); // 最大負荷率有効無効フラグ
        selClause.column("A_MAX_HUKA_RT"); // 負荷率（最大値）／計測月
        selClause.column("A_KEISOKU_SUM_TU"); // 計測合計値（通常）
        selClause.column("A_KEISOKU_KEI_TU"); // 計測値取得回数合計（通常）
        // 検索条件
        where.longColumn("A_NIPPO_SAKUIN_ID").equal(newNippoSakuinId);
        // ソート順
        ordClause.column("A_KENSOKU_YM").desc();
        // 処理実行
        ArrayList list = (ArrayList)SimpleSQLExecuter.select(conn, "E_GEPPO", selClause, where, ordClause,
                        hintClauseSel);
        return list;
    }

    /**
     * <p>[概 要] 日報月報情報索引を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param newNippoSakuinId 日報・月報記録索引ＩＤ
     * @return 検索結果
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    private Iterator selectNipGepIdx(DBConnection conn, long newNippoSakuinId) throws SQLException {

        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        where.clear();
        selClause.clear();
        ordClause.clear();
        hintClauseSel.clear();
        hintClauseSel.setComment(HINT_SEL);
        // 取得項目
        selClause.column("A_TEIKAKU"); // 定格容量値
        // 検索条件
        where.longColumn("A_NIPPO_SAKUIN_ID").equal(newNippoSakuinId);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_NIP_GEP_IDX", selClause, where, ordClause,
                        hintClauseSel).iterator();
        return it;
    }

    /**
     * <p>[概 要] 指定した日報情報記録IDの日報情報記録レコードのリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNippoArrayList 日報情報記録レコード
     * @param newNippoSakuinId 日報情報記録ID
     * @return 日報情報記録レコードのリスト
     */
    public ArrayList getNippoSakuinIdList(ArrayList newNippoArrayList, long newNippoSakuinId) {
        ArrayList dayReptInfoRecList = new ArrayList();
        DayReptInfoRecGetBO nippoBO = new DayReptInfoRecGetBO();
        int i = 0;
        while (i < newNippoArrayList.size()) {
            // 全件繰り返し
            nippoBO = (DayReptInfoRecGetBO) newNippoArrayList.get(i);
            if (nippoBO.getNippoSakuinId() == newNippoSakuinId) {
                // 指定の日報情報記録IDの日報情報記録レコードのリストを作成
                dayReptInfoRecList.add(nippoBO);
            }
            nippoBO = new DayReptInfoRecGetBO();
            i++;
        }
        return dayReptInfoRecList;
    }

    /**
     * <p>[概 要] 月報情報記録の更新です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param newData 月報情報記録
     * @param newNippoCalcBO 日報情報記録
     * @param newKeisokuYm 計測年月
     * @param newTeikaku 定格容量値
     * @throws SQLException SQL例外
     * @throws ParseException ParseException
     */
    private void updateGeppo(DBConnection conn, HashMap newData,
                    DayReptInfoRecCalcBO newNippoCalcBO, String newKeisokuYm, BigDecimal newTeikaku)
                    throws SQLException, ParseException {
        // 月報情報記録のチェック
        long nippoSakuinId = ((BigDecimal) newData.get("A_NIPPO_SAKUIN_ID")).longValue(); // 日報・月報記録索引ＩＤ
        String kensokuYm = ((String) newData.get("A_KENSOKU_YM")); // 計測年月
        Timestamp geppoSumMdt = ((Timestamp) newData.get("A_GEPPO_SUM_MDT")); // 月報集計日時
        int sumYukoFlg = ((BigDecimal) newData.get("A_SUM_YUKO_FLG")).intValue(); // 集計有効無効フラグ
        BigDecimal minKeisokuMm = ((BigDecimal) newData.get("A_MIN_KEISOKU_MM")); // 最小値／計測月
        BigDecimal maxKeisokuMm = ((BigDecimal) newData.get("A_MAX_KEISOKU_MM")); // 最大値／計測月
        BigDecimal keisokuSumTu = ((BigDecimal) newData.get("A_KEISOKU_SUM_TU")); // 計測合計値（通常）
        int keisokuKeiTu = ((BigDecimal) newData.get("A_KEISOKU_KEI_TU")).intValue(); // 計測値取得回数合計（通常）

        // CWK2-0050S後 追加開始
        int minYukoFlg = ((BigDecimal) newData.get("A_MIN_YUKO_FLG")).intValue(); // 最小値状態CD
        int maxYukoFlg = ((BigDecimal) newData.get("A_MAX_YUKO_FLG")).intValue(); // 最大値状態CD
        // CWK2-0050S後 追加終了

        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        // 更新項目の設定
        if (sumYukoFlg != SumYukoFlgConstants.FLAG_ON) {
            // 集計有効無効フラグ（既に有効の場合は更新しない）
            update.intColumn("A_SUM_YUKO_FLG").setValue(
                            newNippoCalcBO.getSumYukoFlg(newKeisokuYm, geppoSumMdt));
        }

        // 計測合計値（通常）
        keisokuSumTu = keisokuSumTu.add(newNippoCalcBO.getKeisokuSumTu(newKeisokuYm, geppoSumMdt));
        update.bigDecimalColumn("A_KEISOKU_SUM_TU").setValue(keisokuSumTu);

        // 計測値取得回数合計（通常）
        keisokuKeiTu = keisokuKeiTu + newNippoCalcBO.getKeisokuKeiTu(newKeisokuYm, geppoSumMdt);
        update.intColumn("A_KEISOKU_KEI_TU").setValue(keisokuKeiTu);

        // CWK2-0050S後 修正開始
        //// 最小値状態ＣＤ
        //update.intColumn("A_MIN_YUKO_FLG").setValue(
        //                newNippoCalcBO.getMinYukoFlg(newKeisokuYm, geppoSumMdt));

        //// 最小値状態ＣＤが使用不可でない場合に更新する
        //if (!newNippoCalcBO.getMinYukoImpossibleFlg(newKeisokuYm, geppoSumMdt)) {
        //    BigDecimal minHukaRt = null;
        //    BigDecimal nippoMinKeisokuMm = newNippoCalcBO
        //                    .getMinKeisokuMm(newKeisokuYm, geppoSumMdt);
        //    if (minKeisokuMm.compareTo(nippoMinKeisokuMm) > 0) {
        //        // 最小値／計測月
        //        update.bigDecimalColumn("A_MIN_KEISOKU_MM").setValue(nippoMinKeisokuMm);
        //        // 最小値日時分／計測月
        //        update.timestampColumn("A_MIN_MM_MDT").setValue(
        //                        newNippoCalcBO.getMinMmMdt(newKeisokuYm, geppoSumMdt));
        //        if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //            // 負荷率（最小値）／計測月の計算
        //            minHukaRt = nippoMinKeisokuMm.divide(newTeikaku, SCALE, BigDecimal.ROUND_DOWN);
        //        }
        //    } else {
        //        if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //            // 負荷率（最小値）／計測月の計算
        //            minHukaRt = minKeisokuMm.divide(newTeikaku, SCALE, BigDecimal.ROUND_DOWN);
        //        }
        //    }
        //    if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //        // 負荷率（最小値）／計測月の更新
        //        update.bigDecimalColumn("A_MIN_HUKA_RT").setValue(minHukaRt);
        //    }
        //}

        //if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //    // 最小負荷率有効無効フラグ
        //    update.intColumn("A_MIN_HUKA_FLG").setValue(
        //                newNippoCalcBO.getMinHukaFlg(newKeisokuYm, geppoSumMdt));
        //}

        //// 最大値状態ＣＤ
        //update.intColumn("A_MAX_YUKO_FLG").setValue(
        //                newNippoCalcBO.getMaxYukoFlg(newKeisokuYm, geppoSumMdt));

        //// 最大値状態ＣＤが使用不可でない場合に更新する
        //if (!newNippoCalcBO.getMaxYukoImpossibleFlg(newKeisokuYm, geppoSumMdt)) {
        //    BigDecimal maxHukaRt = null;
        //    BigDecimal nippoMaxKeisokuMm = newNippoCalcBO
        //                    .getMaxKeisokuMm(newKeisokuYm, geppoSumMdt);
        //    if (maxKeisokuMm.compareTo(nippoMaxKeisokuMm) < 0) {
        //        // 最大値／計測月
        //        update.bigDecimalColumn("A_MAX_KEISOKU_MM").setValue(nippoMaxKeisokuMm);
        //        // 最大値日時分／計測月
        //        update.timestampColumn("A_MAX_MM_MDT").setValue(
        //                        newNippoCalcBO.getMaxMmMdt(newKeisokuYm, geppoSumMdt));
        //        if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //            // 負荷率（最大値）／計測月の計算
        //            maxHukaRt = nippoMaxKeisokuMm.divide(newTeikaku, SCALE, BigDecimal.ROUND_DOWN);
        //        }
        //    } else {
        //        if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //            // 負荷率（最大値）／計測月の計算
        //            maxHukaRt = maxKeisokuMm.divide(newTeikaku, SCALE, BigDecimal.ROUND_DOWN);
        //        }
        //    }
        //    if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //        // 負荷率（最大値）／計測月の更新
        //        update.bigDecimalColumn("A_MAX_HUKA_RT").setValue(maxHukaRt);
        //    }
        //}

        //if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //    // 最大負荷率有効無効フラグ
        //    update.intColumn("A_MAX_HUKA_FLG").setValue(
        //                    newNippoCalcBO.getMaxHukaFlg(newKeisokuYm, geppoSumMdt));
        //}
        DayReptInfoMaxMinBO maxMinInfo = newNippoCalcBO.getMaxMinInfo(newKeisokuYm);


        // 日報.最小値状態CDが通常 かつ (月報.最小値が無効 または 月報.最小値＞日報.最小値)
        // または 日報.最小値状態CDが新設 かつ (月報.最小値が無効 かつ 月報.最小値＞日報.最小値)
        if ((maxMinInfo.getMinYukoFlg() == MinYukoFlgConstants.NORMAL
                && (minYukoFlg == MinYukoFlgConstants.FLAG_OFF || minKeisokuMm.compareTo(maxMinInfo.getMin()) > 0))
         || (maxMinInfo.getMinYukoFlg() == MinYukoFlgConstants.SETUP
                && (minYukoFlg == MinYukoFlgConstants.FLAG_OFF && minKeisokuMm.compareTo(maxMinInfo.getMin()) > 0))) {

            // 日報の最小値で更新する
            if (minYukoFlg == MinYukoFlgConstants.FLAG_OFF
                    && maxMinInfo.getMinYukoFlg() == MinYukoFlgConstants.NORMAL) {
                // 最小値状態ＣＤ
                update.intColumn("A_MIN_YUKO_FLG").setValue(MinYukoFlgConstants.NORMAL);
            }
            // 最小値／計測月
            update.bigDecimalColumn("A_MIN_KEISOKU_MM").setValue(maxMinInfo.getMin());
            // 最小値日時分／計測月
            update.timestampColumn("A_MIN_MM_MDT").setValue(maxMinInfo.getMinMmMdt());

            if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
                // 負荷率（最小値）／計測月
                update.bigDecimalColumn("A_MIN_HUKA_RT").setValue(
                        maxMinInfo.getMin().divide(newTeikaku, SCALE, BigDecimal.ROUND_DOWN));
                if (maxMinInfo.getMinYukoFlg() == MinYukoFlgConstants.NORMAL) {
                    // 最小負荷率有効無効フラグ
                    update.intColumn("A_MIN_HUKA_FLG").setValue(MinHukaFlgConstants.FLAG_ON);
                }
            }
        }

        // 日報.最大値状態CDが通常 かつ (月報.最大値が無効 または 月報.最大値＜日報.最大値)
        // または 日報.最大値状態CDが新設 かつ (月報.最大値が無効 かつ 月報.最大値＜日報.最大値)
        if ((maxMinInfo.getMaxYukoFlg() == MaxYukoFlgConstants.NORMAL
                && (maxYukoFlg == MaxYukoFlgConstants.FLAG_OFF || maxKeisokuMm.compareTo(maxMinInfo.getMax()) < 0))
         || (maxMinInfo.getMaxYukoFlg() == MaxYukoFlgConstants.SETUP
                && (maxYukoFlg == MaxYukoFlgConstants.FLAG_OFF && maxKeisokuMm.compareTo(maxMinInfo.getMax()) < 0))) {

            // 日報の最大値で更新する
            if (maxYukoFlg == MaxYukoFlgConstants.FLAG_OFF
                    && maxMinInfo.getMaxYukoFlg() == MaxYukoFlgConstants.NORMAL) {
                // 最大値状態ＣＤ
                update.intColumn("A_MAX_YUKO_FLG").setValue(MaxYukoFlgConstants.NORMAL);
            }
            // 最大値／計測月
            update.bigDecimalColumn("A_MAX_KEISOKU_MM").setValue(maxMinInfo.getMax());
            // 最大値日時分／計測月
            update.timestampColumn("A_MAX_MM_MDT").setValue(maxMinInfo.getMaxMmMdt());

            if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
                // 負荷率（最大値）／計測月
                update.bigDecimalColumn("A_MAX_HUKA_RT").setValue(
                        maxMinInfo.getMax().divide(newTeikaku, SCALE, BigDecimal.ROUND_DOWN));
                if (maxMinInfo.getMaxYukoFlg() == MaxYukoFlgConstants.NORMAL) {
                    // 最大負荷率有効無効フラグ
                    update.intColumn("A_MAX_HUKA_FLG").setValue(MaxHukaFlgConstants.FLAG_ON);
                }
            }
        }
        // CWK2-0050S後 修正終了


        // 月報集計日時
        Timestamp newGeppoSumMdt = newNippoCalcBO.getGeppoSumMdt(newKeisokuYm, geppoSumMdt);
        if (newGeppoSumMdt.after(geppoSumMdt)) {
            // 日報より計測値最新取得時間を取得する場合に更新する。
            update.timestampColumn("A_GEPPO_SUM_MDT").setValue(
                            newNippoCalcBO.getGeppoSumMdt(newKeisokuYm, geppoSumMdt));
        }

        // レコード更新日時
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();

        // レコード更新者
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        // 条件
        where.longColumn("A_NIPPO_SAKUIN_ID").equal(nippoSakuinId);
        where.stringColumn("A_KENSOKU_YM").equal(kensokuYm);
        //CWK2-0191PT2 修正開始
        //SimpleSQLExecuter.update(conn, "E_GEPPO", update, where, hint, true);
        SimpleSQLExecuter.update(conn, "E_GEPPO", update, where, hint, false);
        //CWK2-0191PT2 修正終了

    }

    /**
     * <p>[概 要] 月報情報記録の登録です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param newNippoCalcBO 日報情報記録
     * @param newKeisokuYm 計測年月
     * @param newTeikaku 定格容量値
     * @throws SQLException SQL例外
     * @throws ParseException ParseException
     */
    private void insertGeppo(DBConnection conn, DayReptInfoRecCalcBO newNippoCalcBO,
                    String newKeisokuYm, BigDecimal newTeikaku) throws SQLException, ParseException {

        // 指定の計測年月を算出するため、ダミーの月報集計日時の作成
        Timestamp geppoSumMdtFrist = MonthReptTotalUtil.convertKeisokuDateFirst(newKeisokuYm);

        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // 登録項目の設定

        // 月報情報記録ＩＤ
        insert.longColumn("A_GEPPO_KIROKU_ID").setValue(
                        OracleSequenceGenerator.nextLongValue(conn, "A_GEPPO_KIROKU_ID_SEQ"));

        // 日報月報記録索引ＩＤ
        insert.longColumn("A_NIPPO_SAKUIN_ID").setValue(newNippoCalcBO.getNippoSakuinId());

        // 計測年月
        insert.stringColumn("A_KENSOKU_YM").setValue(newKeisokuYm);

        // 月報集計日時
        insert.timestampColumn("A_GEPPO_SUM_MDT").setValue(
                        newNippoCalcBO.getGeppoSumMdt(newKeisokuYm, geppoSumMdtFrist));

        // 集計有効無効フラグ
        insert.intColumn("A_SUM_YUKO_FLG").setValue(
                        newNippoCalcBO.getSumYukoFlg(newKeisokuYm, geppoSumMdtFrist));

        // CWK2-0050S後 修正開始
        //// 最小値状態ＣＤ
        //insert.intColumn("A_MIN_YUKO_FLG").setValue(
        //                newNippoCalcBO.getMinYukoFlg(newKeisokuYm, geppoSumMdtFrist));

        //// 最小値状態ＣＤが使用不可でない場合に登録する
        //if (!newNippoCalcBO.getMinYukoImpossibleFlg(newKeisokuYm, geppoSumMdtFrist)) {
        //    BigDecimal nippoMinKeisokuMm = newNippoCalcBO.getMinKeisokuMm(newKeisokuYm,
        //                    geppoSumMdtFrist);

        //    // 最小値／計測月
        //    insert.bigDecimalColumn("A_MIN_KEISOKU_MM").setValue(nippoMinKeisokuMm);

        //    // 最小値日時分／計測月
        //    insert.timestampColumn("A_MIN_MM_MDT").setValue(
        //                    newNippoCalcBO.getMinMmMdt(newKeisokuYm, geppoSumMdtFrist));

        //    if (newTeikaku != null  && newTeikaku.compareTo(TEIKAKU) > 0) {
        //        // 負荷率（最小値）／計測月の更新
        //        insert.bigDecimalColumn("A_MIN_HUKA_RT").setValue(
        //                        nippoMinKeisokuMm.divide(newTeikaku, SCALE, BigDecimal.ROUND_DOWN));
        //    } else {
        //        insert.bigDecimalColumn("A_MIN_HUKA_RT").setValue(new BigDecimal(0.0));
        //    }
        //} else {
        //    // 最小値状態ＣＤが使用不可の場合、デフォルト値を登録する

        //    // 最小値／計測月
        //    insert.bigDecimalColumn("A_MIN_KEISOKU_MM").setValue(new BigDecimal(0.0));

        //    // 最小値日時分／計測月
        //    insert.timestampColumn("A_MIN_MM_MDT").setSysdate();

        //    // 負荷率（最小値）／計測月の更新
        //    insert.bigDecimalColumn("A_MIN_HUKA_RT").setValue(new BigDecimal(0.0));
        //}

        //if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //    // 最小負荷率有効無効フラグ
        //    insert.intColumn("A_MIN_HUKA_FLG").setValue(
        //                newNippoCalcBO.getMinHukaFlg(newKeisokuYm, geppoSumMdtFrist));
        //} else {
        //    insert.intColumn("A_MIN_HUKA_FLG").setValue(0);
        //}

        //// 最大値状態ＣＤ
        //insert.intColumn("A_MAX_YUKO_FLG").setValue(
        //                newNippoCalcBO.getMaxYukoFlg(newKeisokuYm, geppoSumMdtFrist));

        //// 最大値状態ＣＤが使用不可でない場合に更新する
        //if (!newNippoCalcBO.getMaxYukoImpossibleFlg(newKeisokuYm, geppoSumMdtFrist)) {
        //    BigDecimal nippoMaxKeisokuMm = newNippoCalcBO.getMaxKeisokuMm(newKeisokuYm,
        //                    geppoSumMdtFrist);

        //    // 最大値／計測月
        //    insert.bigDecimalColumn("A_MAX_KEISOKU_MM").setValue(nippoMaxKeisokuMm);

        //    // 最大値日時分／計測月
        //    insert.timestampColumn("A_MAX_MM_MDT").setValue(
        //                    newNippoCalcBO.getMaxMmMdt(newKeisokuYm, geppoSumMdtFrist));

        //    if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //        // 負荷率（最大値）／計測月の更新
        //        insert.bigDecimalColumn("A_MAX_HUKA_RT").setValue(
        //                        nippoMaxKeisokuMm.divide(newTeikaku, SCALE, BigDecimal.ROUND_DOWN));
        //    } else {
        //        insert.bigDecimalColumn("A_MAX_HUKA_RT").setValue(new BigDecimal(0.0));
        //    }
        //} else {
        //    // 最大値状態ＣＤが使用不可の場合、デフォルト値を登録する

        //    // 最大値／計測月
        //    insert.bigDecimalColumn("A_MAX_KEISOKU_MM").setValue(new BigDecimal(0.0));

        //    // 最大値日時分／計測月
        //    insert.timestampColumn("A_MAX_MM_MDT").setSysdate();

        //    // 負荷率（最大値）／計測月の更新
        //    insert.bigDecimalColumn("A_MAX_HUKA_RT").setValue(new BigDecimal(0.0));

        //}

        //if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
        //    // 最大負荷率有効無効フラグ
        //    insert.intColumn("A_MAX_HUKA_FLG").setValue(
        //                newNippoCalcBO.getMaxHukaFlg(newKeisokuYm, geppoSumMdtFrist));
        //} else {
        //    insert.intColumn("A_MAX_HUKA_FLG").setValue(0);
        //}

        DayReptInfoMaxMinBO maxMinInfo = newNippoCalcBO.getMaxMinInfo(newKeisokuYm);

        // 最小値状態ＣＤ
        if (maxMinInfo.getMinYukoFlg() == MinYukoFlgConstants.NORMAL) {
            insert.intColumn("A_MIN_YUKO_FLG").setValue(MinYukoFlgConstants.NORMAL);
        } else {
            insert.intColumn("A_MIN_YUKO_FLG").setValue(MinYukoFlgConstants.FLAG_OFF);
        }

        // 日報.最小値状態CDが通常または新設
        if (maxMinInfo.getMinYukoFlg() == MinYukoFlgConstants.NORMAL
                || maxMinInfo.getMinYukoFlg() == MinYukoFlgConstants.SETUP) {

            // 日報の最小値を登録する
            // 最小値／計測月
            insert.bigDecimalColumn("A_MIN_KEISOKU_MM").setValue(maxMinInfo.getMin());
            // 最小値日時分／計測月
            insert.timestampColumn("A_MIN_MM_MDT").setValue(maxMinInfo.getMinMmMdt());

            if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
                // 負荷率（最小値）／計測月
                insert.bigDecimalColumn("A_MIN_HUKA_RT").setValue(
                        maxMinInfo.getMin().divide(newTeikaku, SCALE, BigDecimal.ROUND_DOWN));

                // 最小負荷率有効無効フラグ
                if (maxMinInfo.getMinYukoFlg() == MinYukoFlgConstants.NORMAL) {
                    insert.intColumn("A_MIN_HUKA_FLG").setValue(MinHukaFlgConstants.FLAG_ON);
                } else {
                    insert.intColumn("A_MIN_HUKA_FLG").setValue(MinHukaFlgConstants.FLAG_OFF);
                }
            } else {
                // 負荷率（最小値）／計測月
                insert.bigDecimalColumn("A_MIN_HUKA_RT").setValue(new BigDecimal(0.0));
                // 最小負荷率有効無効フラグ
                insert.intColumn("A_MIN_HUKA_FLG").setValue(MinHukaFlgConstants.FLAG_OFF);
            }
        } else {
            // 最小値状態ＣＤが使用不可の場合、デフォルト値を登録する
            // 最小値／計測月
            insert.bigDecimalColumn("A_MIN_KEISOKU_MM").setValue(new BigDecimal(0.0));
            // 最小値日時分／計測月
            insert.timestampColumn("A_MIN_MM_MDT").setSysdate();
            // 負荷率（最小値）／計測月
            insert.bigDecimalColumn("A_MIN_HUKA_RT").setValue(new BigDecimal(0.0));
            // 最小負荷率有効無効フラグ
            insert.intColumn("A_MIN_HUKA_FLG").setValue(MinHukaFlgConstants.FLAG_OFF);
        }

        // 最大値状態ＣＤ
        if (maxMinInfo.getMaxYukoFlg() == MaxYukoFlgConstants.NORMAL) {
            insert.intColumn("A_MAX_YUKO_FLG").setValue(MaxYukoFlgConstants.NORMAL);
        } else {
            insert.intColumn("A_MAX_YUKO_FLG").setValue(MaxYukoFlgConstants.FLAG_OFF);
        }

        // 日報.最大値状態CDが通常または新設
        if (maxMinInfo.getMaxYukoFlg() == MaxYukoFlgConstants.NORMAL
                || maxMinInfo.getMaxYukoFlg() == MaxYukoFlgConstants.SETUP) {

            // 日報の最大値を登録する
            // 最大値／計測月
            insert.bigDecimalColumn("A_MAX_KEISOKU_MM").setValue(maxMinInfo.getMax());
            // 最大値日時分／計測月
            insert.timestampColumn("A_MAX_MM_MDT").setValue(maxMinInfo.getMaxMmMdt());

            if (newTeikaku != null && newTeikaku.compareTo(TEIKAKU) > 0) {
                // 負荷率（最大値）／計測月
                insert.bigDecimalColumn("A_MAX_HUKA_RT").setValue(
                        maxMinInfo.getMax().divide(newTeikaku, SCALE, BigDecimal.ROUND_DOWN));

                // 最大負荷率有効無効フラグ
                if (maxMinInfo.getMaxYukoFlg() == MaxYukoFlgConstants.NORMAL) {
                    insert.intColumn("A_MAX_HUKA_FLG").setValue(MaxHukaFlgConstants.FLAG_ON);
                } else {
                    insert.intColumn("A_MAX_HUKA_FLG").setValue(MaxHukaFlgConstants.FLAG_OFF);
                }
            } else {
                // 負荷率（最大値）／計測月の更新
                insert.bigDecimalColumn("A_MAX_HUKA_RT").setValue(new BigDecimal(0.0));
                // 最大負荷率有効無効フラグ
                insert.intColumn("A_MAX_HUKA_FLG").setValue(MaxHukaFlgConstants.FLAG_OFF);
            }
        } else {
            // 最大値状態ＣＤが使用不可の場合、デフォルト値を登録する
            // 最大値／計測月
            insert.bigDecimalColumn("A_MAX_KEISOKU_MM").setValue(new BigDecimal(0.0));
            // 最大値日時分／計測月
            insert.timestampColumn("A_MAX_MM_MDT").setSysdate();
            // 負荷率（最大値）／計測月の更新
            insert.bigDecimalColumn("A_MAX_HUKA_RT").setValue(new BigDecimal(0.0));
            // 最大負荷率有効無効フラグ
            insert.intColumn("A_MAX_HUKA_FLG").setValue(MaxHukaFlgConstants.FLAG_OFF);
        }
        // CWK2-0050S後 修正終了

        // 計測合計値（通常）
        insert.bigDecimalColumn("A_KEISOKU_SUM_TU").setValue(
                        newNippoCalcBO.getKeisokuSumTu(newKeisokuYm, geppoSumMdtFrist));

        // 計測値取得回数合計（通常）
        insert.intColumn("A_KEISOKU_KEI_TU").setValue(
                        newNippoCalcBO.getKeisokuKeiTu(newKeisokuYm, geppoSumMdtFrist));

        // レコード更新日時
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();

        // レコード更新者
        insert.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        // 登録
        SimpleSQLExecuter.insert(conn, "E_GEPPO", insert, hint);
    }
}
/*
 * $Log: MonthReptTotalBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */