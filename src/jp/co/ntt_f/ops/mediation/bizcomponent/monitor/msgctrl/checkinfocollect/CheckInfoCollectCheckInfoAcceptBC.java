package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
// 故障管理ID:0000371 削除行
//import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// 故障管理ID:0000371 削除開始
//import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
//import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// 故障管理ID:0000371 削除終了
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.CheckInfoBO;
import jp.co.ntt_f.ops.message.eis.mure.CheckInfoCollectReqBO;
import jp.co.ntt_f.ops.message.eis.mure.group.SindanInfoGroup;
import jp.co.ntt_f.ops.message.eis.mure.items.KizokuFlg;
import jp.co.ntt_f.ops.message.eis.mure.items.SikibetuFlg;
import jp.co.ntt_f.ops.message.eis.node.CheckInfoExtrEndBO;
import jp.co.ntt_f.ops.message.eis.node.CheckInfoExtrEndNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.TestCheckInfoGetCompBO;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.EnsknId;
import jp.co.ntt_f.ops.message.eis.node.items.ShindanG;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 診断情報収集診断情報受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 診断情報収集診断情報受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/09 CWK2-0117 PT 対応</p>
 * <p>[履 歴] 2005/11/15 CWK2-0104 PT 対応</p>
 * <p>[履 歴] 2006/05/08 CWK2-0253 SI4 対応</p>
 * <p>[履 歴] 2006/05/26 CWK2-0306 SI4 対応</p>
 * <p>[履 歴] 2006/05/26 CWK2-0037 PT2 対応</p>
 * <p>[履 歴] 2006/05/29 CWK2-0060 PT2 対応</p>
 * <p>[履 歴] 2006/06/20 CWK2-0223 PT2 対応</p>
 * <p>[履 歴] 2006/08/23 CWK2-0013 MA 対応</p>
 * <p>[履 歴] 2006/09/20 CWK2-0100 FC2 対応</p>
 * <p>[履 歴] 2006/10/13 CWK2-0011 S後 対応</p>
 * <p>[履 歴] 2007/01/17 v2_2-22 変更</p>
 * <p>[履 歴] 2007/03/27 故障管理ID:0000209 対応</p>
 * <p>[履 歴] 2007/06/14 故障管理ID:0000371 対応</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/05/08 野崎 啓史 CWK2-0253 SI4 バグ修正
 * @author 2006/05/26 野崎 啓史 CWK2-0306 SI4 バグ修正
 * @author 2006/05/26 野崎 啓史 CWK2-0037 PT2 性能改善
 * @author 2006/05/29 野崎 啓史 CWK2-0060 PT2 性能改善
 * @author 2006/06/21 野崎 啓史 CWK2-0223 PT2 性能改善
 * @author 2006/08/23 野崎 啓史 CWK2-0013 MA 故障対応
 * @author 2006/09/20 野崎 啓史 CWK2-0100 FC2 故障対応
 * @author 2006/10/13 野崎 啓史 CWK2-0011 S後 故障対応
 * @author 2007/01/17 野崎 啓史 v2_2-22 変更
 * @author 2007/03/27 野崎 啓史 故障管理ID:0000209 対応
 * @author 2007/06/14 原口 雅則 故障管理ID:0000371 対応
 */
public final class CheckInfoCollectCheckInfoAcceptBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectCheckInfoAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1856";

    /**
     * 実行機能名（処理名）：診断情報収集診断情報受付処理
     */
    private static final String FUNCTION_NAME = "診断情報収集診断情報受付処理";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckInfoCollectCheckInfoAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CheckInfoCollectCheckInfoAcceptBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * 形式１です。
     */
    private static final String FORM_1 = "1";

    /**
     * 時計データの秒です。
     */
    private static final String TIME_SS = "00";

    /**
     * ６０秒を示します。
     */
    private static final long SECOND = 60L;

    /**
     * ミリ秒を示します。
     */
    private static final long MILISECOND = 1000L;

    /**
     * 汎用コードマスタ：警報括り付け時間(分)のコード値です。
     */
    private static final String CODE_VALUE_ALARM = "0";

    /**
     * 汎用コードマスタ：前診断情報対象時間(分)のコード値です。
     */
    private static final String CODE_VALUE_BEFORE = "1";

    /**
     * デフォルトの警報括り付け時間(分)です。
     */
    private static final int DEFAULT_ALARM_TIME = 10;

    /**
     * デフォルトの前診断情報対象時間(分)です。
     */
    private static final int DEFAULT_BEFORE_TIME = 10;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectCheckInfoAcceptBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public CheckInfoCollectCheckInfoAcceptBC(BusinessComponentContext componentContext) {

        super(componentContext);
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

        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 診断情報収集診断情報受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 診断情報収集診断情報受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 診断情報収集診断情報受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // 受信日時を取得
        Timestamp recvDate = new Timestamp(System.currentTimeMillis());
        if (MHH.isDebug()) {
            MHH.debug("受信日時：" + recvDate);
        }

        // 診断情報電文取得
        CheckInfoBO recvBO = (CheckInfoBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 監視装置情報取得
        CheckInfoCollectMonitorEquipInfoGetBO equipBO = ((CheckInfoCollectCheckInfoAcceptBO)
                   context.get(CheckInfoCollectCheckInfoAcceptBO.PARAM_KEY)).getMonitorEquipBO();

        if (MHH.isDebug()) {
            MHH.debug("監視装置情報：" + equipBO.toString());
        }

        // DBコネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        try {

            // 診断レコード最新取得
            Iterator itsindan = sindanNewGet(conn, equipBO.getSotiId(), recvBO.getClockInfo());

            long sindanid = NullValueConstants.LONG_NULL;
            String sindanGroupId = null;
            long sindanensknid = NullValueConstants.LONG_NULL;
            int sindansikibetuflg = NullValueConstants.INT_NULL;
            boolean sindanRecflg = false;
            if (itsindan.hasNext()) {
                HashMap data = (HashMap) itsindan.next();
                int kizokuFlg = ((BigDecimal) data.get("A_KIZOKU_FLG")).intValue();
                if (MHH.isDebug()) {
                    MHH.debug("最新診断情報の継続フラグ：" + kizokuFlg);
                }
                if (kizokuFlg == KizokuFlgConstants.FLAG_ON) {
                    // 継続フラグが「継続有」の場合
                    sindanid = SimpleSQLExecuterUtil.getLongNull(data.get("A_SINDAN_ID"));
                    sindanRecflg = true;
                    sindanGroupId = ((String) data.get("A_SHINDAN_G"));
                    sindanensknid = SimpleSQLExecuterUtil.getLongNull(data.get("A_ENSKN_ID"));
                    sindansikibetuflg = ((BigDecimal) data.get("A_SIKIBETU_FLG")).intValue();
                    if (MHH.isDebug()) {
                        MHH.debug("診断レコード最新の取得 診断グループ識別=" + sindanGroupId
                                  + " 遠隔試験管理ID=" + sindanensknid + " 識別フラグ=" + sindansikibetuflg);
                    }
                }
            }

            if (recvBO.getProcResult().isAbnormal()) {
                // NG電文の場合
                if (MHH.isDebug()) {
                    MHH.debug("NG応答");
                }

                // 遠隔試験管理ID取得
                long ensknId = getEnsknId(conn, equipBO.getSotiId(),
                                recvBO.getClockInfo().toDBValue(), recvBO.getUserId());

                // 診断テーブル登録
                CheckEntryBO entryBO = insertSindan(recvBO, conn, ensknId, equipBO, sindanGroupId, sindanensknid,
                                       sindansikibetuflg, sindanRecflg, false, null, recvDate, true, false);

                if (sindanRecflg) {
                    // 前診断情報がある場合
                    // 各サーバへ送信する電文を作成
                    //故障管理ID:0000209 修正行
                    //createMessages(context, conn, recvBO, equipBO, sindanensknid,
                    createMessages(context, conn, recvBO, equipBO, ensknId,
                                    entryBO.getShindanG(), sindansikibetuflg);

                } else if (!sindanRecflg && ensknId != NullValueConstants.LONG_NULL) {
                    // 前診断情報がない、かつ、遠隔試験診断の場合
                    // 試験診断情報取得完了電文作成
                    TestCheckInfoGetCompBO[] testCheckBO
                        = createTestCheckInfoGetCompBO(recvBO.getOpcSbtCd(), ensknId, null);

                    // 診断情報送信処理で電文を送信
                    context.put(TestCheckInfoGetCompBO.MESSAGE_ID.toString(), testCheckBO);
                }
                // 診断情報取得依頼削除
                deleteCheckInfoGetReq(conn, equipBO.getSotiId());
                //処理終了
                return;
            }

            KizokuFlg kizokuFlg = recvBO.getSindanInfoGroup().getKizokuFlg();
            if (MHH.isDebug()) {
                MHH.debug("継続フラグ：" + kizokuFlg.getValue() + " テキスト管理番号：" + recvBO.getTextNo().getValue());
            }

            if (kizokuFlg.isFinish() && recvBO.getTextNo().getValue().equals("0")) {
                // 継続フラグが”終了”かつ、テキスト管理番号が０の場合
                // 診断情報取得依頼削除
                deleteCheckInfoGetReq(conn, equipBO.getSotiId());
                // 処理終了
                return;
            }

            // 診断グループの取得
            SindanInfoGroup group = recvBO.getSindanInfoGroup();

            // 別診断かどうか
            boolean checkDiffFlg = false;
            if (kizokuFlg.isFormat2() && sindansikibetuflg != NullValueConstants.INT_NULL
              && convertSikibetuFlg(group.getSikibetuFlg()) != sindansikibetuflg) {
                // フォーマット2で、前診断情報の識別フラグと診断情報の識別フラグが異なっている場合
                checkDiffFlg = true;
            }

            // フォーマット２で子装置の場合
            ChildMonitorEquipIDGetBO rstchild = null;
            if (kizokuFlg.isFormat2() && group.getSouchiNo().isChild()) {

                // 子装置の監視装置IDを取得
                ChildMonitorEquipIDGetBO childBO = new ChildMonitorEquipIDGetBO();
                ChildMonitorEquipIDGetDAO childDAO = new ChildMonitorEquipIDGetDAO(FUNCTION_NAME, recvBO.getUserId());
                childBO.setSotiId(equipBO.getSotiId());
                childBO.setSouchiNo(group.getSouchiNo().getValue());
                Collection retchild = childDAO.select(conn, childBO);
                Iterator itchild = retchild.iterator();

                if (!itchild.hasNext()) {
                    // 子装置の監視装置IDが取得できなかった場合はログ出力(LZ00108)
                    CheckInfoCollectLogUtil.writeDBErrorLog(recvBO.getUserId(),
                                    "E_SOUCI_TREE, E_SOTI, E_SISNKAI, E_SISNJGSH, E_STFOOR, E_KIKIBILL",
                                    "A_SOTI_ID = " + equipBO.getSotiId()
                                    + ", A_SOUCHI_NO = " + group.getSouchiNo().getValue());

                    if (kizokuFlg.isFinish()) {
                        // 継続フラグが「終了」の場合
                        // 診断情報採取要求電文送信
                        sendCheckInfoCollectReqBO(recvBO, equipBO);

                        if (sindanRecflg) {

                            //故障管理ID:0000209 修正開始
                            //createMessages(context, conn, recvBO, equipBO, sindanensknid,
                            //        sindanGroupId, sindansikibetuflg);
                            // 遠隔試験管理ID取得
                            long ensknId = getEnsknId(conn, equipBO.getSotiId(),
                                            recvBO.getClockInfo().toDBValue(), recvBO.getUserId());
                            createMessages(context, conn, recvBO, equipBO, ensknId,
                                    sindanGroupId, sindansikibetuflg);
                            //故障管理ID:0000209 修正終了

                            updateSindanOld(conn, sindanid);
                        } else {
                            // 遠隔試験管理ID取得
                            long ensknId = getEnsknId(conn, equipBO.getSotiId(),
                                            recvBO.getClockInfo().toDBValue(), recvBO.getUserId());

                            if (ensknId != NullValueConstants.LONG_NULL) {
                                // 前診断情報がない、かつ、遠隔試験診断の場合
                                // 試験診断情報取得完了電文作成
                                TestCheckInfoGetCompBO[] testCheckBO
                                    = createTestCheckInfoGetCompBO(recvBO.getOpcSbtCd(), ensknId, null);

                                // 診断情報送信処理で電文を送信
                                context.put(TestCheckInfoGetCompBO.MESSAGE_ID.toString(), testCheckBO);
                            }
                        }
                    }

                    // 処理を終了する。
                    return;
                }

                rstchild = (ChildMonitorEquipIDGetBO) itchild.next();

                if (MHH.isDebug()) {
                    MHH.debug("子装置の監視装置IDの取得 " + rstchild.toString());
                }
            }

            // 遠隔試験管理ID取得
            long ensknId = getEnsknId(conn, equipBO.getSotiId(), recvBO.getClockInfo().toDBValue(), recvBO.getUserId());


            // 診断テーブル登録
            // 診断En登録内容を取得する
            CheckEntryBO entBo = insertSindan(recvBO, conn, ensknId, equipBO, sindanGroupId, sindanensknid,
                    sindansikibetuflg, sindanRecflg, checkDiffFlg, rstchild, recvDate, false, kizokuFlg.isContinue());

            if (kizokuFlg.isContinue()) {
                // 継続フラグが"継続有り"の場合
                if (checkDiffFlg) {
                    // 別診断の場合
                    // 前診断の継続フラグを"終了"に更新する。
                    updateSindanOld(conn, sindanid);
                    // 警報括り付けはしない。
                    // 電文送信する。
                    createMessages(context, conn, recvBO, equipBO, sindanensknid, sindanGroupId, sindansikibetuflg);
                } else {
                    // 同診断の場合
                    return;
                }
            } else if (kizokuFlg.isFinish()) {
                // 継続フラグが"終了"の場合
                // 診断情報採取要求電文を編集し、MURE/IMREに送信する。
                sendCheckInfoCollectReqBO(recvBO, equipBO);
                // 各サーバへ送信する電文を作成

                // 診断En登録に用いた情報（診断G識別・識別フラグ・遠隔試験管理ID）を使用し、電文送信・警報括り付けを行う
                createMessages(context, conn, recvBO, equipBO,
                        //故障管理ID:0000209修正行
                        //entBo.getEnsknId(), entBo.getShindanG(), entBo.getSikibetuFlg());
                        ensknId, entBo.getShindanG(), entBo.getSikibetuFlg());
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ParseException e) {
            // 電文異常
            CheckInfoCollectLogUtil.writeMsgErrorLog(FUNCTION_NAME, recvBO.getUserId());
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 最新の診断情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param clockInfo 時計情報
     * @return 取得結果
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    private Iterator sindanNewGet(DBConnection conn, String sotiId, ClockInfo clockInfo)
                    throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_SINDAN_ID");
        selClause.column("A_SHINDAN_G");
        selClause.column("A_ENSKN_ID");
        selClause.column("A_SIKIBETU_FLG");
        selClause.column("A_KIZOKU_FLG");

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        Timestamp clock = clockInfo.toDBValue();
        where.timestampColumn("A_TIME").lessThanEqual(clock);
        where.timestampColumn("A_TIME").greaterThanEqual
                (new Timestamp(clock.getTime() - (getBeforeTime(conn) * SECOND * MILISECOND)));

        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        hintClauseSel.setAccessPath("INDEX(E_SINDAN)");

        OrderByClause ordClause = new OrderByClause();
        ordClause.column("A_REC_TIMESTAMP").desc();
        ordClause.column("A_SINDAN_ID").desc();

        Iterator it = SimpleSQLExecuter.select(conn, "E_SINDAN", selClause, where, ordClause,
                        hintClauseSel).iterator();
        return it;
    }

    /**
     * <p>[概 要] 前診断情報対象時間(分)を取得して返します。</p>
     * <p>[詳 細] 汎用コードマスタを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @return 前診断情報対象時間(分)
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long getBeforeTime(DBConnection conn) throws SQLException {

        return MultipurpCodeManager.getTimerProperty(conn, MultipurpCodeManager.CHECK_BOUND_TIME,
                     CODE_VALUE_BEFORE, MultipurpCodeManager.CODE_PROP1, DEFAULT_BEFORE_TIME);

    }

    /**
     * <p>[概 要] 遠隔試験管理IDを取得して返します。</p>
     * <p>[詳 細] 遠隔試験管理テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param dtHasseiMdt DT発生日時
     * @param userId ユーザID
     * @return 遠隔試験管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long getEnsknId(DBConnection conn, String sotiId, Timestamp dtHasseiMdt, String userId)
                                                                    throws SQLException {

        long ensknId = NullValueConstants.LONG_NULL;
        CheckRemoteTestManageIdGetBO remotetestBO = new CheckRemoteTestManageIdGetBO();
        remotetestBO.setSotiId(sotiId);
        remotetestBO.setDtHasseiMdt(dtHasseiMdt);
        Iterator it = new CheckRemoteTestManageIdGetDAO(userId).select(conn, remotetestBO).iterator();
        if (it.hasNext()) {
            ensknId = ((CheckRemoteTestManageIdGetBO)it.next()).getEnsknId();
        }
        if (MHH.isDebug()) {
            MHH.debug("遠隔試験管理ID：" + ensknId);
        }

        return ensknId;
    }

    /**
     * <p>[概 要] 診断テーブルに登録します。</p>
     * <p>[詳 細] 診断情報が正常応答の場合の登録を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param recvBO 診断情報電文
     * @param conn DBコネクション
     * @param ensknId 遠隔試験管理ID
     * @param equipBO 監視装置情報
     * @param preSindanG 前診断情報の診断グループ識別
     * @param preEnsknid 前診断情報の遠隔試験管理ID
     * @param preSikibetuFlg 前診断情報の識別フラグ
     * @param beforeFlg 前診断情報が存在するかどうかのフラグ
     * @param checkDiffFlg 別診断かどうかのフラグ
     * @param childInfo 子装置情報
     * @param recvDate 受信日時
     * @param isAbnormal NG応答かどうか
     * @param isKizoku 継続有りかどうか
     * @return 診断テーブル登録情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws ParseException 日時の変換に失敗した場合
     */
    private CheckEntryBO insertSindan(CheckInfoBO recvBO, DBConnection conn, long ensknId,
                    CheckInfoCollectMonitorEquipInfoGetBO equipBO, String preSindanG,
                    long preEnsknid, int preSikibetuFlg, boolean beforeFlg, boolean checkDiffFlg,
                    ChildMonitorEquipIDGetBO childInfo, Timestamp recvDate, boolean isAbnormal, boolean isKizoku)
                    throws SQLException, ParseException {

        CheckEntryBO istBO = new CheckEntryBO();

        boolean koFlg = (childInfo != null);

        SindanInfoGroup group = null;
        if (!isAbnormal) {
             group = recvBO.getSindanInfoGroup();
        }

        // 処理区分
        istBO.setShoriKbn(!isAbnormal ? CheckEntryBO.SQL_OKUPD : CheckEntryBO.SQL_NG);

        // 診断ＩＤ
        istBO.setSindanId(OracleSequenceGenerator.nextLongValue(conn, "A_SINDAN_ID_SEQ"));
        // ブロック支店ＣＤ
        istBO.setSitenCd(equipBO.getSitenCd());
        // ブロック支店履歴ＩＤ
        istBO.setSitenRid(equipBO.getSitenRid());
        // 県域支店ＣＤ
        istBO.setEigyoCd(equipBO.getEigyoCd());
        // 県域支店履歴ＩＤ
        istBO.setEigyoRid(equipBO.getEigyoRid());
        // サービスセンタＣＤ
        istBO.setScCd(equipBO.getScCd());
        // サービスセンタ履歴ＩＤ
        istBO.setScRid(equipBO.getScRid());
        if (koFlg) {
            // ビルＩＤ
            istBO.setBillId(childInfo.getBillId());
            // ビル履歴ＩＤ
            istBO.setBillRid(childInfo.getBillRid());
        } else {
            // ビルＩＤ
            istBO.setBillId(equipBO.getBillId());
            // ビル履歴ＩＤ
            istBO.setBillRid(equipBO.getBillRid());
        }
        if (koFlg) {
            // 設置フロアＣＤ
            istBO.setFloorCd(childInfo.getFloorCd());
            // 設置フロア名称
            istBO.setFloorNm(childInfo.getFloorNm());
        } else {
            // 設置フロアＣＤ
            istBO.setFloorCd(equipBO.getFloorCd());
            // 設置フロア名称
            istBO.setFloorNm(equipBO.getFloorNm());
        }
        // 監視装置ＩＤ
        istBO.setSotiId(equipBO.getSotiId());
        // 監視装置履歴ＩＤ
        istBO.setKsouchiRid(equipBO.getKsouchiRid());
        if (koFlg) {
            // 資産管理会社履歴ＩＤ（ビル）
            istBO.setSisnkaiBkRid(childInfo.getBillSisnkaiRid());
            // 資産管理会社履歴ＩＤ（装置）
            istBO.setSisnkaiSoRid(childInfo.getSotiSisnkaiRid());
            // 資産管理事業所履歴ＩＤ
            istBO.setSisnjgshRid(childInfo.getSisnjgshRid());
        } else {
            // 資産管理会社履歴ＩＤ（ビル）
            istBO.setSisnkaiBkRid(equipBO.getSisnkaiBkRid());
            // 資産管理会社履歴ＩＤ（装置）
            istBO.setSisnkaiSoRid(equipBO.getSisnkaiSoRid());
            // 資産管理事業所履歴ＩＤ
            istBO.setSisnjgshRid(equipBO.getSisnjgshRid());
        }

        // 診断情報取得日時
        istBO.setSindanSyuMdt(recvDate);

        // 遠隔試験管理ＩＤ
        if ((beforeFlg && !checkDiffFlg) || isAbnormal) {
            // 診断レコード最新取得、またはNG応答の場合
            istBO.setEnsknId(preEnsknid);
        } else {
            //診断レコード最新無し、または別診断の場合
            if (group.getKizokuFlg().isFormat2()) {
                //フォーマット２の場合
                if (group.getSikibetuFlg().isEnkaku()) {
                    // 識別フラグが遠隔試験診断の場合
                    if (ensknId != NullValueConstants.LONG_NULL) {
                        // 取得した遠隔試験管理IDを設定
                        istBO.setEnsknId(ensknId);
                    }
                } else {
                    // 識別フラグが故障の場合NULL
                    istBO.setEnsknId(NullValueConstants.LONG_NULL);
                }
            } else {
                // フォーマット１の場合
                if (ensknId != NullValueConstants.LONG_NULL) {
                    // 遠隔試験管理が取得可の場合
                    istBO.setEnsknId(ensknId);
                } else {
                    // 遠隔試験管理が取得不可の場合NULL
                    istBO.setEnsknId(NullValueConstants.LONG_NULL);
                }
            }
        }
        // ＲＥ・ＵＡ番号
        istBO.setReUaNo(recvBO.getReUaNo().getValue());

        // シリアルチャネル番号
        istBO.setSerialChNo(recvBO.getChNo().toSerialChNo());

        // 予備
        //（未設定）
        // 時計情報
        istBO.setTime(recvBO.getClockInfo().toDBValue());

        // 処理番号
        istBO.setShoriNo(recvBO.getShoriNo().toDBValue());
        // テキスト管理番号
        istBO.setTextNo(Integer.decode(recvBO.getTextNo().getValue()).intValue());

        // 継続フラグ
        istBO.setKizokuFlg(!isAbnormal && isKizoku ? KizokuFlgConstants.FLAG_ON : KizokuFlgConstants.FLAG_OFF);

        // 識別フラグ
        if (beforeFlg && !checkDiffFlg) {
            // 診断レコード最新取得の場合
            istBO.setSikibetuFlg(preSikibetuFlg == NullValueConstants.INT_NULL ? 0 : preSikibetuFlg);

        } else {
            // 診断レコード最新無し、または別診断の場合
            if (!isAbnormal && group.getKizokuFlg().isFormat2()) {
                // NG応答でなく、フォーマット２(A,B)の場合
                // 診断情報の識別フラグを変換して設定
                istBO.setSikibetuFlg(convertSikibetuFlg(recvBO.getSindanInfoGroup().getSikibetuFlg()));
            } else {
                // フォーマット１(0,1)の場合
                if (getDtDiFlg(conn, equipBO.getSotiId()) == CheckGetReqGroup.DTDI_FLG_ON) {
                    // DT復旧/DI発生の場合
                    // 「遠隔試験診断」を設定
                    istBO.setSikibetuFlg(SikibetuFlgConstants.REMOTE_TEST_CHECK);
                } else {
                    // DI発生のみの場合
                    // 故障診断を設定
                    istBO.setSikibetuFlg(SikibetuFlgConstants.TROUBLE_CHECK);
                }
            }
        }

        // 診断情報１
        if (!isAbnormal) {
            // 正常応答の場合
            istBO.setSindan1(recvBO.getSindanInfoGroup().getSindanInfo().getValue());
        }

        // 診断情報２
        //（未設定）
        // 診断グループ識別
        if (beforeFlg && !checkDiffFlg) {
            // 診断識別グループ最新取得の場合
            istBO.setShindanG(preSindanG);

        } else {
            // 診断識別グループ最新なし、または別診断の場合
            istBO.setShindanG(OracleSequenceGenerator.nextStringValue(conn, "A_SHINDAN_G_SEQ", 12));
        }

        // 装置番号
        if (!isAbnormal && group.getKizokuFlg().isFormat2()) {
            // フォーマット２の場合、診断情報の装置番号
            istBO.setSouchiNo(recvBO.getSindanInfoGroup().getSouchiNo().getValue());
        } else {
            // フォーマット１、またはNG応答の場合
            istBO.setSouchiNo("00");
        }

        // 結果
        istBO.setKekka(recvBO.getProcResult().toString());

        // エラーＣＤ（HEX→CHAR変換）
        istBO.setErrorCd(recvBO.getErrCd().toDBValue());

        if (!isAbnormal) {
            // 正常応答の場合
            if (group.getKizokuFlg().isFormat2()) {
                // フォーマット２の場合、子装置の判定
                if (group.getSouchiNo().isChild()) {
                    // 子装置の場合
                    // 子監視装置ＩＤ
                    istBO.setKoSotiId(childInfo.getKoSotiId());
                    // 子監視装置履歴ＩＤ
                    istBO.setKoSotiRid(childInfo.getKsouchiRid());
                } else {
                    istBO.setKoSotiId(equipBO.getSotiId());
                    istBO.setKoSotiRid(equipBO.getKsouchiRid());
                }
            } else {
                istBO.setKoSotiId(equipBO.getSotiId());
                istBO.setKoSotiRid(equipBO.getKsouchiRid());
            }
        } else {
            // NG応答の場合
            istBO.setKoSotiId(equipBO.getSotiId());
            istBO.setKoSotiRid(equipBO.getKsouchiRid());
        }

        // レコード更新日時
        //（システム日付）

        // レコード更新者
        istBO.setRecUpdateId(FUNCTION_ID);

        // 診断テーブル登録
        CheckEntryDAO istDAO = new CheckEntryDAO(recvBO.getUserId());
        istDAO.insert(conn, istBO);

        return istBO;
    }

    /**
     * <p>[概 要] DT/DIフラグを取得して返します。</p>
     * <p>[詳 細] 診断情報取得依頼テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return DT/DIフラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getDtDiFlg(DBConnection conn, String sotiId) throws SQLException {

        SelectClause select = new SelectClause();
        select.column("A_DT_DI_FLG");
        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        int dtdiFlg = NullValueConstants.INT_NULL;
        Iterator it = SimpleSQLExecuter.select(conn, "E_SINDAN_REQ", select, where, hint).iterator();
        if (it.hasNext()) {
            dtdiFlg = ((BigDecimal)((Map)it.next()).get("A_DT_DI_FLG")).intValue();
        }

        return dtdiFlg;
    }

    /**
     * <p>[概 要] 業務サーバ、監視サーバへ送信する電文を作成します。</p>
     * <p>[詳 細] 作成した電文はコンテキストに格納します。故障診断の場合は発生中警報、警報履歴を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param conn DBコネクション
     * @param recvBO 診断情報電文
     * @param equipBO 監視装置情報
     * @param ensknId 遠隔試験管理ID
     * @param sindanG 診断グループ識別
     * @param sikibetuFlg 識別フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void createMessages(BusinessComponentContext context, DBConnection conn,
                                  CheckInfoBO recvBO, CheckInfoCollectMonitorEquipInfoGetBO equipBO,
                                  long ensknId, String sindanG, int sikibetuFlg) throws SQLException {

        // 診断情報採取終了情報の作成
        CheckInfoExtrEndBO[] extrEndBO = new CheckInfoExtrEndBO[1];
        extrEndBO[0] = new CheckInfoExtrEndBO();
        // 監視装置ID
        extrEndBO[0].setSotiId(new SotiId(equipBO.getSotiId()));
        // 診断グループ識別
        extrEndBO[0].setShindanG(new ShindanG(sindanG));
        // 東西OPC識別コード
        extrEndBO[0].setOpcSbtCd(recvBO.getOpcSbtCd());
        // 送信元機能ID
        extrEndBO[0].setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
        // 送信元機能名
        extrEndBO[0].setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        if (MHH.isDebug()) {
            MHH.debug("診断情報採取終了情報電文：" + extrEndBO[0]);
        }

        // 診断情報送信処理で電文を送信
        context.put(CheckInfoExtrEndBO.MESSAGE_ID.toString(), extrEndBO);

        // 識別フラグが遠隔試験診断の場合
        if (sikibetuFlg == SikibetuFlgConstants.REMOTE_TEST_CHECK) {

            // 試験診断情報取得完了電文作成
            TestCheckInfoGetCompBO[] testCheckBO
                = createTestCheckInfoGetCompBO(recvBO.getOpcSbtCd(), ensknId, sindanG);

            // 診断情報送信処理で電文を送信
            context.put(TestCheckInfoGetCompBO.MESSAGE_ID.toString(), testCheckBO);

        //故障管理ID:0000209 追加開始
        // 故障診断で遠隔試験管理IDが設定されている場合（試験状態＝診断中または試験・診断中）
        } else if (sikibetuFlg == SikibetuFlgConstants.TROUBLE_CHECK
                && ensknId != NullValueConstants.LONG_NULL) {

            // 試験診断情報取得完了電文作成
            TestCheckInfoGetCompBO[] testCheckBO
                = createTestCheckInfoGetCompBO(recvBO.getOpcSbtCd(), ensknId, null);

            // 診断情報送信処理で電文を送信
            context.put(TestCheckInfoGetCompBO.MESSAGE_ID.toString(), testCheckBO);
        //故障管理ID:0000209 追加終了
        }

        if (sikibetuFlg == SikibetuFlgConstants.TROUBLE_CHECK && recvBO.getProcResult().isNormal()) {

            // 診断レコード取得
            SelectClause select = new SelectClause();
            select.column("A_BILL_ID");
            select.column("A_SOTI_ID");
            select.column("A_KO_SOTI_ID");
            select.setDistinct(true);
            WhereClause where = new WhereClause();
            where.stringColumn("A_SHINDAN_G").equal(sindanG);

            HintClause hint = new HintClause();
            hint.setComment(HINT_SEL);
            hint.setAccessPath("INDEX(E_SINDAN)");

            List sindanList = (List)SimpleSQLExecuter.select(conn, "E_SINDAN", select, where, hint);

            //v2_2-22 追加開始
            if (sindanList.isEmpty()) {
                if (MHH.isDebug()) {
                    MHH.debug("診断情報取得無し");
                }
                return;
            }
            //v2_2-22 追加終了

            int max = sindanList.size();

            // DI発生日時取得
            Timestamp diHasseiMdt = getDiHasseiMdt(conn, equipBO.getSotiId());
            Timestamp keihotime = null;
            if (diHasseiMdt != null) {
                // 診断情報取得依頼が存在する場合
                // 汎用コードマスタより、警報括り付け対象時間を取得
                long alarmTime = MultipurpCodeManager.getTimerProperty(conn, MultipurpCodeManager.CHECK_BOUND_TIME,
                                 CODE_VALUE_ALARM, MultipurpCodeManager.CODE_PROP1, DEFAULT_ALARM_TIME);

                //警報発生日時の取得
                keihotime = new Timestamp(diHasseiMdt.getTime() - (alarmTime * SECOND * MILISECOND));
            }

            //v2_2-22 削除開始
            //// 診断情報採取終了通知電文
            //CheckInfoExtrEndNoticeBO[] noticeBO = new CheckInfoExtrEndNoticeBO[max];
            //// DI完了通知(診断グループID)通知電文
            //CheckInfoHitorySetBO[] hitorySetBO = new CheckInfoHitorySetBO[max];
            //v2_2-22 削除終了

            for (int i = 0; i < max; i++) {

                Map data = (Map)sindanList.get(i);
                //v2_2-22 削除行
                //String billId = (String)data.get("A_BILL_ID");
                String sotiId = (String)data.get("A_SOTI_ID");
                String koSotiId = (String)data.get("A_KO_SOTI_ID");

                String targetSotiId = (koSotiId == null) ? sotiId : koSotiId;

                int updCnt = 0;

                if (diHasseiMdt != null) {
                    // 診断情報取得依頼が存在する場合

                    // 発生中警報更新
                    // 故障管理ID:0000371 修正開始
                    //updCnt = updateKeiho(conn, sindanG, targetSotiId, keihotime);
                    updCnt = updateKeiho(conn, sindanG, targetSotiId, diHasseiMdt, keihotime,
                            ((CheckInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY)).getUserId());
                    // 故障管理ID:0000371 修正終了
                    // 警報履歴更新
                    // 故障管理ID:0000371 修正開始
                    //updCnt += updateKeihor(conn, sindanG, targetSotiId, keihotime
                    //        , ((CheckInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY)).getUserId());
                    updCnt += updateKeihor(conn, sindanG, targetSotiId, diHasseiMdt, keihotime,
                            ((CheckInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY)).getUserId());
                    // 故障管理ID:0000371 修正終了
                }

                //v2_2-22 削除開始
                //if (updCnt == 0) {
                //    if (MHH.isDebug()) {
                //        MHH.debug("発生中警報・警報履歴更新無し。");
                //    }
                //    continue;
                //}

                //// 診断情報採取終了通知の作成
                //noticeBO[i] = new CheckInfoExtrEndNoticeBO();
                //noticeBO[i].setBillId(new BillId(billId));
                //noticeBO[i].setSotiId(new SotiId(targetSotiId));
                //noticeBO[i].setShindanG(new ShindanG(sindanG));

                //noticeBO[i].setOpcSbtCd(recvBO.getOpcSbtCd());
                //noticeBO[i].setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                //noticeBO[i].setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                //// 送信元IPアドレスにMUREのIPアドレスをセット
                //noticeBO[i].setSenderIpAddress(new SenderIpAddress(recvBO.getIpAddress()));
                //if (MHH.isDebug()) {
                //    MHH.debug("診断情報採取終了通知：" + noticeBO[i]);
                //}

                //// DI完了通知(診断グループID)通知電文の作成
                //hitorySetBO[i] = new CheckInfoHitorySetBO();
                //hitorySetBO[i].setDiHatuDt(new DIHatuDt(getDiHasseiMdt(conn, sotiId).getTime()));
                //hitorySetBO[i].setBillId(new BillId(billId));
                //hitorySetBO[i].setSotiId(new SotiId(targetSotiId));
                //hitorySetBO[i].setShindanG(new ShindanG(sindanG));

                //hitorySetBO[i].setOpcSbtCd(recvBO.getOpcSbtCd());
                //hitorySetBO[i].setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                //hitorySetBO[i].setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                //// 送信元IPアドレスにMUREのIPアドレスをセット
                //hitorySetBO[i].setSenderIpAddress(new SenderIpAddress(recvBO.getIpAddress()));
                //if (MHH.isDebug()) {
                //    MHH.debug("DI完了通知(診断グループID)通知電文：" + hitorySetBO[i]);
                //}
                //v2_2-22 削除終了
            }

            //v2_2-22 追加開始
            // 診断情報採取終了通知電文
            CheckInfoExtrEndNoticeBO noticeBO = new CheckInfoExtrEndNoticeBO();

            //// 診断情報採取終了通知の作成
            noticeBO = new CheckInfoExtrEndNoticeBO();
            noticeBO.setBillId(new BillId(equipBO.getBillId()));
            noticeBO.setSotiId(new SotiId(equipBO.getSotiId()));
            noticeBO.setShindanG(new ShindanG(sindanG));

            noticeBO.setOpcSbtCd(recvBO.getOpcSbtCd());
            noticeBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
            noticeBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
            // 送信元IPアドレスにMUREのIPアドレスをセット
            noticeBO.setSenderIpAddress(new SenderIpAddress(recvBO.getIpAddress()));
            if (MHH.isDebug()) {
                MHH.debug("診断情報採取終了通知：" + noticeBO);
            }
            //v2_2-22 追加終了

            // 診断情報送信処理に電文を送信
            context.put(CheckInfoExtrEndNoticeBO.MESSAGE_ID.toString(), noticeBO);
            //v2_2-22 削除行
            //context.put(CheckInfoHitorySetBO.MESSAGE_ID.toString(), hitorySetBO);
        }
    }

    /**
     * <p>[概 要] 試験診断情報取得完了電文を作成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @param ensknId 遠隔試験管理ID
     * @param sindanG 診断グループ識別
     * @return 試験診断情報取得完了電文
     */
    private TestCheckInfoGetCompBO[] createTestCheckInfoGetCompBO(OpcSbtCd opcSbtCd, long ensknId, String sindanG) {

        TestCheckInfoGetCompBO[] testCheckBO = new TestCheckInfoGetCompBO[1];

        testCheckBO[0] = new TestCheckInfoGetCompBO();
        // 遠隔試験管理ID
        testCheckBO[0].setEnsknId(new EnsknId(ensknId));
        // 診断グループ識別
        testCheckBO[0].setShindanG(new ShindanG(sindanG));

        // 東西OPC識別コード
        testCheckBO[0].setOpcSbtCd(opcSbtCd);
        // 送信元機能ID
        testCheckBO[0].setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
        // 送信元機能名
        testCheckBO[0].setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        if (MHH.isDebug()) {
            MHH.debug("試験診断情報取得完了電文：" + testCheckBO[0]);
        }

        return testCheckBO;
    }

    /**
     * <p>[概 要] 診断情報取得依頼テーブルから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteCheckInfoGetReq(DBConnection conn, String sotiId) throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        SimpleSQLExecuter.delete(conn, "E_SINDAN_REQ", where, hint);

    }

    /**
     * <p>[概 要] DI発生日時を取得して返します。</p>
     * <p>[詳 細] 診断情報取得依頼テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return DI発生日時
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Timestamp getDiHasseiMdt(DBConnection conn, String sotiId) throws SQLException {

        SelectClause select = new SelectClause();
        select.column("A_DI_HASSEI_MDT");
        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        Timestamp diHasseiMdt = null;
        Iterator it = SimpleSQLExecuter.select(conn, "E_SINDAN_REQ", select, where, hint).iterator();
        if (it.hasNext()) {
            diHasseiMdt = (Timestamp)((Map)it.next()).get("A_DI_HASSEI_MDT");
        }

        return diHasseiMdt;
    }

    /**
     * <p>[概 要] 診断情報採取要求電文をMURE/IMREへします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param recvBO 診断情報電文
     * @param equipInfo 監視装置情報
     */
    private void sendCheckInfoCollectReqBO(CheckInfoBO recvBO, CheckInfoCollectMonitorEquipInfoGetBO equipInfo) {

        CheckInfoCollectReqBO reqBO = new CheckInfoCollectReqBO();

        // RE・UA 番号
        reqBO.setReUaNo(new REUANo((short) equipInfo.getXferuaNo()));
        // チャネル番号
        reqBO.setChNo(new ChNo(equipInfo.getSerialChNo()));
        // テキスト管理番号
        reqBO.setTextNo(recvBO.getTextNo());

        // センタ接続装置IDを取得
        String centerDivId = equipInfo.getCenterDivId();

        try {

            if (MHH.isDebug()) {
                MHH.debug("診断情報採取要求電文：" + reqBO);
            }

            // MURE/IMRE へ電文送信
            sendToMureIndirectly(centerDivId, reqBO);

        } catch (ComwareEisConnectionException connEx) {

            writeWarningLog(recvBO.getUserId(), ERR_COMMUNICATION,
                            new String[]{"通信サーバ～ＭＵＲＥ"}, connEx);
        }
    }

    /**
     * <p>[概 要] 診断情報をTimestamp型に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0000371 対応により削除</p>
     * @param sindanInfo 診断情報
     * @return 採取時刻
     * @throws ParseException 診断情報の解析に失敗した場合
     */
    //private Timestamp convertSindanInfo(String sindanInfo) throws ParseException {
    //
    //    // 現在の西暦年号の上２桁を取得
    //    String yearUpper = Integer.toString(Calendar.getInstance().get(Calendar.YEAR)).substring(0,
    //                    2);
    //
    //    // 時計データの組み立て
    //    StringBuffer time = new StringBuffer();
    //    time.append(yearUpper);
    //    time.append(sindanInfo);
    //    time.append(TIME_SS);
    //
    //    SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
    //    return new Timestamp(df.parse(time.toString()).getTime());
    //
    //}

    /**
     * <p>[概 要] 識別フラグを変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikibetuFlg 識別フラグ
     * @return 識別フラグ
     * @throws ParseException 識別フラグの解析に失敗した場合
     */
    private int convertSikibetuFlg(SikibetuFlg sikibetuFlg) throws ParseException {

        if (sikibetuFlg.isEnkaku()) {
            // 遠隔試験診断の場合
            return SikibetuFlgConstants.REMOTE_TEST_CHECK;
        }

        // 故障診断の場合
        return SikibetuFlgConstants.TROUBLE_CHECK;
    }

    /**
     * <p>[概 要] 発生中警報の更新です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param sindanG 診断グループ識別
     * @param sotiId 装置ID
     * @param diHasseiMdt DI発生日時
     * @param keihotime 警報発生日時
     * @param userId ユーザID
     * @return 更新件数
     * @throws SQLException SQL例外
     */
    // 故障管理ID:0000371 修正開始
    //private int updateKeiho(DBConnection conn, String sindanG, String sotiId, Timestamp keihotime)
    private int updateKeiho(DBConnection conn, String sindanG, String sotiId,
            Timestamp diHasseiMdt, Timestamp keihotime, String userId)
    // 故障管理ID:0000371 修正終了
                    throws SQLException {

        // 故障管理ID:0000371 修正開始
        //UpdateClause update = new UpdateClause();
        //WhereClause where = new WhereClause();
        //HintClause hint = new HintClause();
        //hint.setComment(HINT_UPD);
        //
        //update.stringColumn("A_SHINDAN_G").setValue(sindanG);
        //update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        //update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        //
        //where.stringColumn("A_SOTI_ID").equal(sotiId);
        //where.intColumn("A_KEIHO_SIBT_CD").equal(KeihoSibtCdConstants.CHANGE_GROUND);
        //where.stringColumn("A_SHINDAN_G").isNull();
        //where.intColumn("A_KEIHOUSBT_CD").lessThanEqual(KeihouSbtCdConstants.ST);
        //where.intColumn("A_KEIHOUSBT_CD").notEqual(KeihouSbtCdConstants.COMM_TROUBLE);
        //where.timestampColumn("A_KHATU_DT").greaterThanEqual(keihotime);
        //
        //return SimpleSQLExecuter.update(conn, "E_KEIHO", update, where, hint, true);

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        CheckInfoCollectKeihorUpdBO updBo = new CheckInfoCollectKeihorUpdBO();
        updBo.setKeihotime(dateFormat.format(keihotime));
        updBo.setDiHasseiMdt(dateFormat.format(diHasseiMdt));
        updBo.setSindanG(sindanG);
        updBo.setSotiId(sotiId);

        CheckInfoCollectKeihoUpdDAO updDao = new CheckInfoCollectKeihoUpdDAO(userId);
        return updDao.update(conn, updBo, true);
        // 故障管理ID:0000371 修正終了
    }

    /**
     * <p>[概 要] 警報履歴の更新です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param sindanG 診断グループ識別
     * @param sotiId 装置ID
     * @param diHasseiMdt DI発生日時
     * @param keihotime 警報発生日時
     * @param userId ユーザID
     * @return 更新件数
     * @throws SQLException SQL例外
     */
    // 故障管理ID:0000371 修正開始
    //private int updateKeihor(DBConnection conn, String sindanG, String sotiId, Timestamp keihotime, String userId)
    private int updateKeihor(DBConnection conn, String sindanG, String sotiId,
            Timestamp diHasseiMdt, Timestamp keihotime, String userId)
    // 故障管理ID:0000371 修正終了
                    throws SQLException {

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        CheckInfoCollectKeihorUpdBO updBo = new CheckInfoCollectKeihorUpdBO();
        updBo.setKeihotime(dateFormat.format(keihotime));
        // 故障管理ID:0000371 追加開始
        updBo.setDiHasseiMdt(dateFormat.format(diHasseiMdt));
        // 故障管理ID:0000371 追加終了
        updBo.setSindanG(sindanG);
        updBo.setSotiId(sotiId);

        CheckInfoCollectKeihorUpdDAO updDao = new CheckInfoCollectKeihorUpdDAO(userId);
        return updDao.update(conn, updBo, true);

    }

    /**
     * <p>[概 要] 前診断情報継続フラグの更新です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0013 MA 対応により追加。</p>
     * @param conn DBConnectionオブジェクト
     * @param sindanId 診断ID
     * @throws SQLException SQL例外
     */
    private void updateSindanOld(DBConnection conn, long sindanId) throws SQLException {

        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        update.intColumn("A_KIZOKU_FLG").setValue(KizokuFlgConstants.FLAG_OFF);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        where.longColumn("A_SINDAN_ID").equal(sindanId);
        SimpleSQLExecuter.update(conn, "E_SINDAN", update, where, hint, false);
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    public static void writeErrorLogMsg(String functionName, String userId, String msgCode,
                    Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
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

        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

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
 * $Log: CheckInfoCollectCheckInfoAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
