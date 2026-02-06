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
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokyuPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInterval;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrChgReqBO;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrChgReqGroup;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrChgReqGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiScheId;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiYoukyuId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定時計測採取変更処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/24 CWK2-0305 PT 対応。
 *            2006/04/26 CWK2-0247 PT 対応。
 *            2006/08/16 CWK2-0031 MA 対応。
 *            2006/10/05 CWK2-0144 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/03/24 藤本 薫 CWK2-0305 PT バグ修正
 * @author 2006/04/26 藤本 薫 CWK2-0247 PT バグ修正
 * @author 2006/08/16 野崎 啓史 CWK2-0031 MA 故障対応
 * @author 2006/10/05 野崎 啓史 CWK2-0144 FC2 故障対応
 */
public final class FixtimeMeasExtrChgBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrChgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    static final String FUNCTION_NAME = "定時計測採取変更処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrChgBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
          = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrChgBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrChgBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrChgBC(BusinessComponentContext context) {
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

        FixtimeMeasExtrChgBO reqBO = (FixtimeMeasExtrChgBO)context.get(FixtimeMeasExtrChgBO.PARAM_KEY);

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

        FixtimeMeasExtrChgBO reqBO = (FixtimeMeasExtrChgBO)context.get(FixtimeMeasExtrChgBO.PARAM_KEY);

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqBO.getUserId());
        logHelper.setMessageId("LZ00107");
        logHelper.setMessageValues(new String[]{FUNCTION_NAME});
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 定時計測採取変更処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 定時計測採取変更依頼を取得
        FixtimeMeasExtrChgBO reqBO = (FixtimeMeasExtrChgBO)context.get(FixtimeMeasExtrChgBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("定時計測採取変更依頼：" + reqBO);
        }

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            if (reqBO.getReqDiv() == TimerStartReqBO.REQDIV_RECHG_REQ) {
                // リトライ変更要求の場合
                // 電文送信
                FixtimeMeasExtrChgReqBO[] sendBO = reqBO.getFixtimeMeasExtrChgReqBO();
                // 送信異常になった電文のリスト
                List errMsgList = new ArrayList();
                for (int i = 0; i < sendBO.length; i++) {
                    FixtimeMeasExtrChgReqBO errMsg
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

            // 監視装置(SNMP装置以外)情報取得
            // 検索条件設定
            ChgMonitorEquipGetBO condBO = new ChgMonitorEquipGetBO();
            condBO.setTeijiScheId(reqBO.getTeijiScheId());
            condBO.setYokyuPosFlg(YokyuPosFlgConstants.ADD);
            condBO.setSotiIfCd(SotiIfCdConstants.SNMP);
            condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            ChgMonitorEquipGetDAO getDAO = new ChgMonitorEquipGetDAO(reqBO.getUserId());
            // SQL発行
            List equipList = (List)getDAO.select(conn, condBO);

            // CWK2-0247PT 削除開始
            // // 定時計測スケジュール更新(状態フラグ→記録中)
            // updateFixtimeMeasScdulStatus(conn, StatusFlgConstants.MID, reqBO);
            // CWK2-0247PT 削除終了

            // 定時計測採取変更要求送信処理
            executeSend(conn, equipList, reqBO);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 定時計測スケジュールテーブルの状態フラグを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param status 状態フラグ
     * @param sendBO 定時計測採取変更要求電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    // CWK2-0247PT 修正開始
    // private void updateFixtimeMeasScdulStatus(DBConnection conn, int status, FixtimeMeasExtrChgBO reqBO)
    //                                                                                  throws SQLException {
    private void updateFixtimeMeasScdulStatus(DBConnection conn, int status, FixtimeMeasExtrChgReqBO sendBO)
                                                                                     throws SQLException {
    // CWK2-0247PT 修正終了

        UpdateClause updClause = new UpdateClause();

        updClause.intColumn("A_STATUS").setValue(status);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // CWK2-0247PT 修正開始
        // updClause.stringColumn("A_REC_UPDATE_ID").setValue
        //                                          (FixtimeMeasExtrUtil.getRecUpdateId(reqBO.getUserId()));
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(FixtimeMeasExtrUtil.getRecUpdateId(sendBO.getUserId()));
        // CWK2-0247PT 修正終了

        WhereClause where = new WhereClause();
        // CWK2-0247PT 修正行
        // where.longColumn("A_TEIJI_SCHE_ID").equal(reqBO.getTeijiScheId());
        where.longColumn("A_TEIJI_SCHE_ID").equal(sendBO.getTeijiScheId().getValue());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        SimpleSQLExecuter.update(conn, "E_TEIIJ_TIME_LINE", updClause, where, hint, true);

    }

    /**
     * <p>[概 要] 定時計測採取変更要求電文送信処理を実行します。</p>
     * <p>[詳 細] 監視装置情報を元に定時計測採取変更要求電文を作成し、通信サーバに要求電文を送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param equipList 監視装置情報のリスト
     * @param reqBO 定時計測採取変更依頼
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeSend(DBConnection conn, List equipList, FixtimeMeasExtrChgBO reqBO) throws SQLException {

        String prevXferId = null;        // 一つ前の情報転送装置ID
        String prevCenterDivId = null;   // 一つ前のセンタ装置接続ID
        // CWK2-0305PT 追加行
        long prevTeijiYoukyuId = NullValueConstants.LONG_NULL;   // 一つ前の定時計測要求ID
        // 繰り返し部のリスト
        FixtimeMeasExtrChgReqGroupList groupList = new FixtimeMeasExtrChgReqGroupList();

        // 送信異常になった電文のリスト
        List errMsgList = new ArrayList();
        // CWK2-0247PT 追加行
        boolean isSendable = false;

        // 監視装置(SNMP装置以外)ごとに処理
        for (int i = 0, max = equipList.size(); i < max; i++) {

            ChgMonitorEquipGetBO equipBO = (ChgMonitorEquipGetBO)equipList.get(i);

            if (MHH.isDebug()) {
                MHH.debug("監視装置情報(SNMP装置以外)：" + equipBO);
            }

            // センタ接続装置ごとに処理
            String centerDivId = equipBO.getCenterDivId();
            // CWK2-0247PT 追加開始
            if (i == 0) {
                // 一件目が送信可能かどうかを判定
                isSendable = isSendable(conn, reqBO, centerDivId);
            }
            // CWK2-0247PT 追加終了
            if (prevCenterDivId != null && !centerDivId.equals(prevCenterDivId)) {
                // 最初のレコードでなく、一つ前のセンタ装置接続IDと異なる場合

                // CWK2-0247PT 追加行
                if (isSendable) {
                    // 一つ前までの要求を送信
                    // CWK2-0305PT 修正行
                    // FixtimeMeasExtrChgReqBO errMsg = sendFixtimeMeasExtrChgReqBO
                    //                 (conn, prevCenterDivId, reqBO, equipBO.getTeijiYoukyuId(), groupList);
                    FixtimeMeasExtrChgReqBO errMsg = sendFixtimeMeasExtrChgReqBO
                                    (conn, prevCenterDivId, reqBO, prevTeijiYoukyuId, groupList);
                    if (errMsg != null) {
                        // 送信異常の場合
                        errMsgList.add(errMsg);
                    }
                // CWK2-0247PT 追加行
                }

                // 繰り返し部のリストを新たに生成
                groupList = new FixtimeMeasExtrChgReqGroupList();
                // CWK2-0247PT 追加開始
                // 現レコードが送信可能かどうかを判定
                isSendable = isSendable(conn, reqBO, centerDivId);
                // CWK2-0247PT 追加終了
            }

            // CWK2-0247PT 追加開始
            if (!isSendable) {
                // 送信不可の場合は次レコードを処理
                prevCenterDivId = centerDivId;
                continue;
            }
            // CWK2-0247PT 追加終了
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
            // CWK2-0305PT 追加開始
            // 一つ前の定時計測要求IDを保持
            prevTeijiYoukyuId = equipBO.getTeijiYoukyuId();
            // CWK2-0305PT 追加終了

            if (i == max - 1) {
                // 最後のレコードの場合
                // 電文送信
                FixtimeMeasExtrChgReqBO errMsg = sendFixtimeMeasExtrChgReqBO
                                (conn, centerDivId, reqBO, equipBO.getTeijiYoukyuId(), groupList);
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
     * <p>[概 要] 定時計測採取変更要求電文が送信可能かどうかを返します。</p>
     * <p>[詳 細] 状態種別フラグを取得し、その値によって送信可能かどうかを判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0247PT対応により追加。</p>
     * @param conn DBコネクション
     * @param reqBO 定時計測採取変更依頼
     * @param centerDivId センタ接続装置ID
     * @return 定時計測採取変更要求電文が送信可能な場合はtrue、不可能な場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isSendable(DBConnection conn, FixtimeMeasExtrChgBO reqBO, String centerDivId) throws SQLException {

        int jyotaisbtFlg = NullValueConstants.INT_NULL;
        // 定時計測要求管理取得
        FixtimeMeasReqManageGetBO paramBO = new FixtimeMeasReqManageGetBO();
        paramBO.setTeijiScheId(reqBO.getTeijiScheId());
        paramBO.setCenterDivId(centerDivId);
        List list = (List)new FixtimeMeasReqManageGetDAO(reqBO.getUserId()).select(conn, paramBO);
        if (!list.isEmpty()) {
            jyotaisbtFlg = ((FixtimeMeasReqManageGetBO)list.get(0)).getJyotaisbtFlg();
        }
        if (MHH.isDebug()) {
            MHH.debug("状態種別フラグ：" + jyotaisbtFlg);
        }

        // 状態種別フラグが「完了」、または取得できなかった場合はtrue
        return (jyotaisbtFlg == JyotaiSbtFlgConstants.FIN || jyotaisbtFlg == NullValueConstants.INT_NULL);
    }

    /**
     * <p>[概 要] 定時計測採取変更要求電文繰り返し部のリストに繰り返し部を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupList 定時計測採取変更要求電文繰り返し部のリスト
     * @param equipBO 監視装置情報
     */
    private void addGroupList(FixtimeMeasExtrChgReqGroupList groupList, ChgMonitorEquipGetBO equipBO) {

        // 定時計測採取変更要求電文繰り返し部
        FixtimeMeasExtrChgReqGroup group = new FixtimeMeasExtrChgReqGroup();

        // 情報転送装置ID
        group.setXferId(new XferId(equipBO.getXferId()));
        // 情報転送装置UA番号
        group.setXferuaNo(new XferuaNo((short)equipBO.getXferuaNo()));

        // 繰り返し部のリストに追加
        groupList.add(group);

    }

    /**
     * <p>[概 要] 定時計測採取変更要求電文を作成して通信サーバに送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param centerDivId センタ接続装置ID
     * @param reqBO 定時計測採取変更依頼
     * @param teijiYoukyuId 定時計測要求ID
     * @param groupList 定時計測採取変更要求電文繰り返し部リスト
     * @return 送信異常になった場合は定時計測採取変更要求電文、正常な場合はnull
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private FixtimeMeasExtrChgReqBO sendFixtimeMeasExtrChgReqBO(DBConnection conn, String centerDivId,
                                        FixtimeMeasExtrChgBO reqBO, long teijiYoukyuId,
                                        FixtimeMeasExtrChgReqGroupList groupList) throws SQLException {

        // 定時計測採取変更要求電文
        FixtimeMeasExtrChgReqBO sendBO = new FixtimeMeasExtrChgReqBO();

        // ヘッダ部(保持している情報のみ設定)
        // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
        sendBO.setOpcSbtCd(new OpcSbtCd(reqBO.getOpcSbtCd()));
        sendBO.setEisUserId(new EisUserId(reqBO.getUserId()));
        sendBO.setPersonalUserId(new EisUserId(reqBO.getUserId()));
        sendBO.setSenderFunctionId(new SenderFunctionId(FixtimeMeasExtrConstants.FUNCTION_ID));
        sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        // 定時計測要求ID
        sendBO.setTeijiYoukyuId(new TeijiYoukyuId(teijiYoukyuId));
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

        // 検索列
        SelectClause selClause = new SelectClause();
        selClause.column("A_SCHE_EXE");
        // 検索条件
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);  // 定時計測スケジュールID
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        // SQL発行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        // 検索結果は１件のみ
        return ((BigDecimal)((HashMap)it.next()).get("A_SCHE_EXE")).intValue();

    }

    /**
     * <p>[概 要] 定時計測採取変更要求電文を通信サーバに送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param centerDivId センタ接続装置ID
     * @param sendBO 定時計測採取変更要求電文
     * @return 送信異常になった場合は定時計測採取変更要求電文、正常な場合はnull
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private FixtimeMeasExtrChgReqBO sendMsg(DBConnection conn, String centerDivId,
                                            FixtimeMeasExtrChgReqBO sendBO) throws SQLException {

        // 通信サーバのIPアドレスを取得
        String ipAddress = MediationServerResolver.resolveByCenterDivId(conn, centerDivId);

        // CWK2-0144FC2 追加開始
        if (ipAddress == null) {
            FixtimeMeasExtrLogUtil.writeErrorLogNoServerIp(FUNCTION_NAME, sendBO.getUserId(), centerDivId);
            return sendBO;
        }
        // CWK2-0144FC2 追加終了

        try {

            // 電文送信
            sendMessage(ipAddress, sendBO);
            // CWK2-0247PT 追加開始
            // 送信正常
            // 定時計測スケジュール更新(状態フラグ→記録中)
            updateFixtimeMeasScdulStatus(conn, StatusFlgConstants.MID, sendBO);
            // CWK2-0247PT 追加終了

        } catch (ComwareEisConnectionException e) {
            // 送信異常の場合
            if (MHH.isDebug()) {
                MHH.debug("送信異常");
            }

            // 致命的エラーログ出力
            FixtimeMeasExtrLogUtil.writeFatalLogComm(FUNCTION_NAME, sendBO.getUserId(), e);

            return sendBO;
        }

        return null;
    }

    /**
     * <p>[概 要] 電文送信異常発生時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBO 定時計測採取変更依頼
     * @param errMsgList 送信異常になった電文のリスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void sendError(DBConnection conn, FixtimeMeasExtrChgBO reqBO, List errMsgList) throws SQLException {

        FixtimeMeasExtrChgReqBO sendBO = (FixtimeMeasExtrChgReqBO)errMsgList.get(0);


        // タスク実行時間を取得
        Date execTime = FixtimeMeasExtrUtil.calcReScdulTaskExecTime
                           (conn, reqBO.getStartTime().getTime(), sendBO.getMeasInterval().getValue());

        // 再定時計測開始要求作成
        TimerStartReqBO timerReqBO = new TimerStartReqBO();
        timerReqBO.setOpcSbtCd(reqBO.getOpcSbtCd());
        timerReqBO.setUserId(reqBO.getUserId());
        timerReqBO.setReqDiv(TimerStartReqBO.REQDIV_RECHG_REQ);   // 「リトライ変更要求」
        timerReqBO.setTeijiScheId(reqBO.getTeijiScheId());
        timerReqBO.setStartTime(reqBO.getStartTime());
        timerReqBO.setSendMessage((FixtimeMeasExtrChgReqBO[])
                                errMsgList.toArray(new FixtimeMeasExtrChgReqBO[errMsgList.size()]));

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
 * $Log: FixtimeMeasExtrChgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
