package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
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
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.MaxYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.MinYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokyuPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInterval;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrStartReqBO;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrStartReqGroup;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrStartReqGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiScheId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定時計測採取開始処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0105 PT 対応。
 *            2006/08/16 CWK2-0031 MA 対応。
 *            2006/10/05 CWK2-0144 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/16 野崎 啓史 CWK2-0031 MA 故障対応
 * @author 2006/10/05 野崎 啓史 CWK2-0144 FC2 故障対応
 */
public final class FixtimeMeasExtrStartBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrStartBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    static final String FUNCTION_NAME = "定時計測採取開始処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrStartBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
          = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrStartBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrStartBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrStartBC(BusinessComponentContext context) {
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

        FixtimeMeasExtrStartBO reqBO = (FixtimeMeasExtrStartBO)context.get(FixtimeMeasExtrStartBO.PARAM_KEY);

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

        FixtimeMeasExtrStartBO reqBO = (FixtimeMeasExtrStartBO)context.get(FixtimeMeasExtrStartBO.PARAM_KEY);

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqBO.getUserId());
        logHelper.setMessageId("LZ00107");
        logHelper.setMessageValues(new String[]{FUNCTION_NAME});
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 定時計測採取開始処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 定時計測採取開始依頼を取得
        FixtimeMeasExtrStartBO reqBO = (FixtimeMeasExtrStartBO)context.get(FixtimeMeasExtrStartBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("定時計測採取開始依頼：" + reqBO);
        }

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            if (reqBO.getReqDiv() == TimerStartReqBO.REQDIV_RESTART_REQ) {
                // リトライ開始要求の場合
                // 電文送信
                FixtimeMeasExtrStartReqBO[] sendBO = reqBO.getFixtimeMeasExtrStartReqBO();
                // 送信異常になった電文のリスト
                List errMsgList = new ArrayList();
                for (int i = 0; i < sendBO.length; i++) {
                    FixtimeMeasExtrStartReqBO errMsg
                                    = sendMsg(conn, sendBO[i].getCenterDivId().getValue(), sendBO[i]);
                    if (errMsg != null) {
                        // 送信異常の場合
                        errMsgList.add(errMsg);
                    }
                }
                if (!errMsgList.isEmpty()) {
                    // 送信異常の電文が存在する場合
                    sendError(conn, reqBO, errMsgList);
                }
                // 処理終了
                return;
            }

            // 監視装置情報取得
            // 検索条件設定
            StartMonitorEquipGetBO condBO = new StartMonitorEquipGetBO();
            condBO.setTeijiScheId(reqBO.getTeijiScheId());
            condBO.setYokyuPosFlg(YokyuPosFlgConstants.ADD);
            condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            StartMonitorEquipGetDAO getDAO = new StartMonitorEquipGetDAO(reqBO.getUserId());
            // SQL発行
            List equipList = (List)getDAO.select(conn, condBO);

            // 定時計測採取開始処理
            executeStart(conn, reqBO, equipList);

            // 定時計測採取開始要求送信処理
            executeSend(conn, equipList, reqBO);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 定時計測採取開始処理を実行します。</p>
     * <p>[詳 細] 定時計測端子登録、定時計測値登録、定時計測スケジュール更新を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBO 定時計測採取開始依頼
     * @param equipList 監視装置情報のリスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeStart(DBConnection conn, FixtimeMeasExtrStartBO reqBO,
                                                  List equipList) throws SQLException {

        // 監視装置ごとに処理
        for (int i = 0, max = equipList.size(); i < max; i++) {

            StartMonitorEquipGetBO equipBO = (StartMonitorEquipGetBO)equipList.get(i);

            if (MHH.isDebug()) {
                MHH.debug("監視装置情報：" + equipBO);
            }

            // 計測端子数取得
            int measTermCnt = 0;
            if (!isSnmp(equipBO.getSotiIfCd())) {
                // SNMP装置以外の場合
                measTermCnt = getMeasTermCnt(conn, equipBO.getXferId(), equipBO.getSotiId());
            } else {
                // SNMP装置の場合
                measTermCnt = getMeasTermCnt(conn, equipBO.getSotiId());
            }

            if (MHH.isDebug()) {
                MHH.debug("計測端子数：" + measTermCnt);
            }

            // 定時計測端子登録
            long teijiKeisokuTermId = insertFixtimeMeasTerm(conn, equipBO, reqBO);

            // 定時計測値登録
            insertFixtimeMeasValue(conn, teijiKeisokuTermId, measTermCnt,
                                   FixtimeMeasExtrUtil.getRecUpdateId(reqBO.getUserId()));

        }

        // 定時計測スケジュール更新(状態フラグ→記録中)
        updateFixtimeMeasScdulStatus(conn, StatusFlgConstants.MID, reqBO);

    }

    /**
     * <p>[概 要] SNMP装置かどうかを返します。</p>
     * <p>[詳 細] 設備I/F種別の値から判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiIfCd 設備I/F種別
     * @return SNMP装置の場合はtrue、それ以外はfalse
     */
    private boolean isSnmp(int sotiIfCd) {
        return (sotiIfCd == SotiIfCdConstants.SNMP);
    }

    /**
     * <p>[概 要] 監視装置の計測端子数を取得して返します。</p>
     * <p>[詳 細] 情報転送装置IDと監視装置IDを条件に計測テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param xferId 情報転送装置ID
     * @param sotiId 監視装置ID
     * @return 計測端子数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getMeasTermCnt(DBConnection conn, String xferId, String sotiId) throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_XFER_ID").equal(xferId);    // 情報転送装置ID
        where.stringColumn("A_SOTI_ID").equal(sotiId);    // 監視装置ID

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        return SimpleSQLExecuter.selectCount(conn, "E_KEISOKU", where, hint);
    }

    /**
     * <p>[概 要] 監視装置の計測端子数を取得して返します。</p>
     * <p>[詳 細] 監視装置IDを条件に計測テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 計測端子数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getMeasTermCnt(DBConnection conn, String sotiId) throws SQLException {

        WhereClause where = new WhereClause();

        where.stringColumn("A_SOTI_ID").equal(sotiId);    // 監視装置ID

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        return SimpleSQLExecuter.selectCount(conn, "E_KEISOKU", where, hint);
    }

    /**
     * <p>[概 要] 定時計測端子テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param equipBO 監視装置情報
     * @param reqBO 定時計測採取開始依頼
     * @return 定時計測端子ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long insertFixtimeMeasTerm(DBConnection conn, StartMonitorEquipGetBO equipBO,
                                         FixtimeMeasExtrStartBO reqBO) throws SQLException {

        // 定時計測端子情報
        FixtimeMeasTermBO insBO = new FixtimeMeasTermBO();

        // 定時計測端子IDをシーケンスから取得
        long teijiKeisokuTermId = FixtimeMeasExtrUtil.getTeijiKeisokuTermId(conn);

        insBO.setTeijiKeisokuTermId(teijiKeisokuTermId);
        insBO.setTeijiScheId(reqBO.getTeijiScheId());
        insBO.setBillId(equipBO.getBillId());
        insBO.setBillRid(equipBO.getBillRid());
        insBO.setFloorCd(equipBO.getFloorCd());
        insBO.setFloorNm(equipBO.getFloorNm());
        insBO.setSotiId(equipBO.getSotiId());
        insBO.setKsouchiRid(equipBO.getKsouchiRid());
        insBO.setSisnkaiBkRid(equipBO.getSisnkaiRidBill());
        insBO.setSisnkaiSoCd(equipBO.getSisnkaiCd());
        insBO.setSisnkaiSoRid(equipBO.getSisnkaiRidSoti());
        insBO.setSisnjghbCd(equipBO.getSisnjghbCd());
        insBO.setSisnjgbuCd(equipBO.getSisnjgbuCd());
        insBO.setSisnjgshCd(equipBO.getSisnjgshCd());
        insBO.setKeisokuNo(NullValueConstants.INT_NULL);
        insBO.setKeisokuCd(NullValueConstants.INT_NULL);
        insBO.setKeisokuNm(null);
        insBO.setKeisokutansisbtCd(NullValueConstants.INT_NULL);
        insBO.setKeisokutaniCd(NullValueConstants.INT_NULL);
        insBO.setKeisokutaniNm(null);
        insBO.setKyokusei(null);
        insBO.setBairitu(null);
        insBO.setHosei(null);
        insBO.setTeikaku(null);
        insBO.setMin(null);
        insBO.setMinDt(null);
        insBO.setMinYukoFlg(MinYukoFlgConstants.FLAG_OFF);
        insBO.setMax(null);
        insBO.setMaxDt(null);
        insBO.setMaxYukoFlg(MaxYukoFlgConstants.FLAG_OFF);
        insBO.setKeisokuSum(null);
        insBO.setKeisokuKei(NullValueConstants.INT_NULL);
        insBO.setRecUpdateId(FixtimeMeasExtrUtil.getRecUpdateId(reqBO.getUserId()));

        FixtimeMeasTermInsDAO insDAO = new FixtimeMeasTermInsDAO(reqBO.getUserId());
        insDAO.insert(conn, insBO);

        return teijiKeisokuTermId;

    }

    /**
     * <p>[概 要] 定時計測値テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param teijiKeisokuTermIdSeq 定時計測端子ID
     * @param measTermCnt 計測端子数
     * @param recUpdateId レコード更新者
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertFixtimeMeasValue(DBConnection conn, long teijiKeisokuTermIdSeq,
                                          int measTermCnt, String recUpdateId) throws SQLException {

        InsertClause insClause = new InsertClause();

        // 定時計測値IDをシーケンスから取得
        long teijiKeisokuValIdSeq = OracleSequenceGenerator.nextLongValue
                                                            (conn, "A_TEIJI_KEISOKU_VAL_ID_SEQ");
        insClause.longColumn("A_TEIJI_KEISOKU_VAL_ID").setValue(teijiKeisokuValIdSeq);
        insClause.longColumn("A_TEIJI_KEISOKU_TERM_ID").setValue(teijiKeisokuTermIdSeq);
        insClause.timestampColumn("A_TIME").setSysdate();
        insClause.bigDecimalColumn("A_KEISOKU").setValue(new BigDecimal(0));
        if (measTermCnt == 0) {
            // 計測端子なしの場合
            insClause.intColumn("A_KEISOKU_ERR_CD").setValue
                                        (KeisokuErrCdConstants.NO_MEASUREMENT_TERMINAL);
        } else {
            // 計測端子ありの場合
            insClause.intColumn("A_KEISOKU_ERR_CD").setValue
                                        (KeisokuErrCdConstants.INITIAL_VALUE);
        }
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PG_NAME));

        SimpleSQLExecuter.insert(conn, "E_TEIJI_VAL", insClause, hint);

    }

    /**
     * <p>[概 要] 定時計測スケジュールテーブルの状態フラグを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param status 状態フラグ
     * @param reqBO 定時計測採取開始依頼
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasScdulStatus(DBConnection conn, int status, FixtimeMeasExtrStartBO reqBO)
                                                throws SQLException {

        UpdateClause updClause = new UpdateClause();

        updClause.intColumn("A_STATUS").setValue(status);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue
                               (FixtimeMeasExtrUtil.getRecUpdateId(reqBO.getUserId()));

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(reqBO.getTeijiScheId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        SimpleSQLExecuter.update(conn, "E_TEIIJ_TIME_LINE", updClause, where, hint, true);

    }

    /**
     * <p>[概 要] 定時計測採取開始要求電文送信処理を実行します。</p>
     * <p>[詳 細] 監視装置情報を元に定時計測採取開始要求電文を作成し、通信サーバに要求電文を送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param equipList 監視装置情報のリスト
     * @param reqBO 定時計測採取開始依頼
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeSend(DBConnection conn, List equipList, FixtimeMeasExtrStartBO reqBO) throws SQLException {

        String centerDivId = null;                          // センタ装置接続ID
        String prevXferId = null;                           // 一つ前の情報転送装置ID
        String prevCenterDivId = null;                      // 一つ前のセンタ装置接続ID
        // 繰り返し部のリスト
        FixtimeMeasExtrStartReqGroupList groupList = new FixtimeMeasExtrStartReqGroupList();

        // 送信異常になった電文のリスト
        List errMsgList = new ArrayList();

        // 監視装置ごとに処理
        for (int i = 0, max = equipList.size(); i < max; i++) {

            StartMonitorEquipGetBO equipBO = (StartMonitorEquipGetBO)equipList.get(i);
            if (MHH.isDebug()) {
                MHH.debug("監視装置情報：" + equipBO);
            }

            if (!isSnmp(equipBO.getSotiIfCd())) {
                // SNMP装置は処理しない

                // センタ接続装置ごとに処理
                centerDivId = equipBO.getCenterDivId();

                if (prevCenterDivId != null && !centerDivId.equals(prevCenterDivId)) {
                    // 最初のレコードでなく、一つ前のセンタ装置接続IDと異なる場合

                    // 一つ前までの要求を送信
                    FixtimeMeasExtrStartReqBO errMsg
                                = sendFixtimeMeasExtrStartReqBO(conn, prevCenterDivId, reqBO, groupList);
                    if (errMsg != null) {
                        // 送信異常の場合
                        errMsgList.add(errMsg);
                    }

                    // 繰り返し部のリストを新たに生成
                    groupList = new FixtimeMeasExtrStartReqGroupList();

                }

                // 情報転送装置IDを取得
                String xferId = equipBO.getXferId();
                if (!xferId.equals(prevXferId)) {
                    // 一つ前の情報転送装置IDと異なる場合
                    // 繰り返し部をリストに追加
                    addGroupList(groupList, equipBO);
                }
                // 一つ前の情報転送装置IDとして保持
                prevXferId = xferId;
                // 一つ前のセンタ接続装置IDとして保持
                prevCenterDivId = centerDivId;
            }

            if (i == max - 1 && centerDivId != null) {
                // 最後のレコードの場合
                // 電文送信
                FixtimeMeasExtrStartReqBO errMsg
                                = sendFixtimeMeasExtrStartReqBO(conn, centerDivId, reqBO, groupList);
                if (errMsg != null) {
                    // 送信異常の場合
                    errMsgList.add(errMsg);
                }
            }

        }

        if (!errMsgList.isEmpty()) {
            // 送信異常の電文が存在する場合
            sendError(conn, reqBO, errMsgList);
        }
    }

    /**
     * <p>[概 要] 定時計測採取開始要求電文を作成して通信サーバに送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param centerDivId センタ接続装置ID
     * @param reqBO 定時計測採取開始依頼
     * @param groupList 定時計測採取開始要求電文繰り返し部リスト
     * @return 送信異常になった場合は定時計測採取開始要求電文、正常な場合はnull
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private FixtimeMeasExtrStartReqBO sendFixtimeMeasExtrStartReqBO(DBConnection conn, String centerDivId,
                    FixtimeMeasExtrStartBO reqBO, FixtimeMeasExtrStartReqGroupList groupList) throws SQLException {

        // 定時計測採取開始要求電文
        FixtimeMeasExtrStartReqBO sendBO = new FixtimeMeasExtrStartReqBO();

        // ヘッダ部(保持している情報のみ設定)
        // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
        sendBO.setOpcSbtCd(new OpcSbtCd(reqBO.getOpcSbtCd()));
        sendBO.setEisUserId(new EisUserId(reqBO.getUserId()));
        sendBO.setPersonalUserId(new EisUserId(reqBO.getUserId()));
        sendBO.setSenderFunctionId(new SenderFunctionId(FixtimeMeasExtrConstants.FUNCTION_ID));
        sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        // 計測間隔
        int measInterval = getMeasInterval(conn, reqBO.getTeijiScheId());
        sendBO.setMeasInterval(new MeasInterval((short)measInterval));
        // 定時計測スケジュールID
        sendBO.setTeijiScheId(new TeijiScheId(reqBO.getTeijiScheId()));
        // センタ接続装置ID
        sendBO.setCenterDivId(new CenterDivId(centerDivId));
        // 繰り返し部
        sendBO.setGroupList(groupList);

        // 電文送信
        return sendMsg(conn, centerDivId, sendBO);

    }

    /**
     * <p>[概 要] 定時計測採取開始要求電文繰り返し部のリストに繰り返し部を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupList 定時計測採取開始要求電文繰り返し部のリスト
     * @param equipBO 監視装置情報
     */
    private void addGroupList(FixtimeMeasExtrStartReqGroupList groupList, StartMonitorEquipGetBO equipBO) {

        // 定時計測採取開始要求電文繰り返し部
        FixtimeMeasExtrStartReqGroup group = new FixtimeMeasExtrStartReqGroup();

        // 情報転送装置ID
        group.setXferId(new XferId(equipBO.getXferId()));
        // 情報転送装置UA番号
        group.setXferuaNo(new XferuaNo((short)equipBO.getXferuaNo()));

        // 繰り返し部のリストに追加
        groupList.add(group);

    }

    /**
     * <p>[概 要] 計測間隔を取得して返します。</p>
     * <p>[詳 細] 定時計測スケジュールテーブルから定時計測スケジュールIDを条件に
     *            スケジュール実行間隔を検索します。定時計測スケジュールIDが存在して
     *            いることはチェック済みとします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param teijiScheId 定時計測スケジュールID
     * @return 計測間隔
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getMeasInterval(DBConnection conn, long teijiScheId) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_SCHE_EXE");

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);  // 定時計測スケジュールID

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        // 検索結果は１件のみ
        return ((BigDecimal)((HashMap)it.next()).get("A_SCHE_EXE")).intValue();

    }

    /**
     * <p>[概 要] 定時計測採取開始要求電文を通信サーバに送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param centerDivId センタ接続装置ID
     * @param sendBO 定時計測採取開始要求電文
     * @return 送信異常になった場合は定時計測採取開始要求電文、正常な場合はnull
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private FixtimeMeasExtrStartReqBO sendMsg(DBConnection conn, String centerDivId,
                                               FixtimeMeasExtrStartReqBO sendBO) throws SQLException {

        // 通信サーバのIPアドレスを取得
        String ipAddress = MediationServerResolver.resolveByCenterDivId(conn, centerDivId);

        // CWK2-0144FC2 追加開始
        if (ipAddress == null) {
            FixtimeMeasExtrLogUtil.writeWarnLogNoServerIp(FUNCTION_NAME, sendBO.getUserId(), centerDivId);
            return sendBO;
        }
        // CWK2-0144FC2 追加終了

        try {

            // 電文送信
            sendMessage(ipAddress, sendBO);

        } catch (ComwareEisConnectionException e) {
            // 送信異常の場合
            if (MHH.isDebug()) {
                MHH.debug("送信異常");
            }

            // 致命的エラーログ出力
            // CWK2-0144FC2 修正行
            //FixtimeMeasExtrLogUtil.writeFatalLogComm(FUNCTION_NAME, sendBO.getUserId(), e);
            FixtimeMeasExtrLogUtil.writeWarnLogComm(FUNCTION_NAME, sendBO.getUserId(), e);

            return sendBO;
        }

        return null;
    }

    /**
     * <p>[概 要] 電文送信異常発生時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBO 定時計測採取開始依頼
     * @param errMsgList 送信異常になった電文のリスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void sendError(DBConnection conn, FixtimeMeasExtrStartBO reqBO, List errMsgList) throws SQLException {

        FixtimeMeasExtrStartReqBO sendBO = (FixtimeMeasExtrStartReqBO)errMsgList.get(0);

        // 定時計測値通信異常更新
        FixtimeMeasValUpdBO updBO = new FixtimeMeasValUpdBO();
        updBO.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
        updBO.setRecUpdateId(FixtimeMeasExtrUtil.getRecUpdateId(reqBO.getUserId()));
        updBO.setTeijiScheId(reqBO.getTeijiScheId());
        updBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        updBO.setWhereKeisokuErrCd(KeisokuErrCdConstants.INITIAL_VALUE);
        updBO.setSotiIfCd(SotiIfCdConstants.SNMP);
        new FixtimeMeasValCommTrblUpdDAO(sendBO.getUserId()).update(conn, updBO, true);

        // タスク実行時間を取得
        Date execTime = FixtimeMeasExtrUtil.calcReScdulTaskExecTime
                           (conn, reqBO.getStartTime().getTime(), sendBO.getMeasInterval().getValue());

        // 再定時計測開始要求作成
        TimerStartReqBO timerReqBO = new TimerStartReqBO();
        timerReqBO.setOpcSbtCd(reqBO.getOpcSbtCd());
        timerReqBO.setUserId(reqBO.getUserId());
        timerReqBO.setReqDiv(TimerStartReqBO.REQDIV_RESTART_REQ);   // 「リトライ開始要求」
        timerReqBO.setTeijiScheId(reqBO.getTeijiScheId());
        timerReqBO.setStartTime(reqBO.getStartTime());
        timerReqBO.setSendMessage((FixtimeMeasExtrStartReqBO[])
                                errMsgList.toArray(new FixtimeMeasExtrStartReqBO[errMsgList.size()]));

        // タイマ管理機能へ再定時計測開始要求を登録
        // CWK2-0031MA 修正開始
        //String scheTaskId = FixtimeMeasExtrUtil.reSchedule
        //                     (conn, new FixtimeMeasExtrTimeoutBT(), timerReqBO, execTime);
        String scheTaskId = FixtimeMeasExtrUtil.reSchedule
                (conn, new FixtimeMeasExtrTimeoutBT(), timerReqBO, execTime, sendBO.getMeasInterval().getValue());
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
 * $Log: FixtimeMeasExtrStartBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
