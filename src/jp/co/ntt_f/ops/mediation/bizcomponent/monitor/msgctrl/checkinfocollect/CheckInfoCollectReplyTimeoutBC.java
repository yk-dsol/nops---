package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.KekkaConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.CheckInfoExtrEndBO;
import jp.co.ntt_f.ops.message.eis.node.TestCheckInfoGetCompBO;
import jp.co.ntt_f.ops.message.eis.node.items.EnsknId;
import jp.co.ntt_f.ops.message.eis.node.items.ShindanG;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報収集応答タイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/05/29 CWK2-0306 SI4 対応。
 *            2006/06/22 CWK2-0246 PT2 対応。
 *            2006/08/29 CWK2-0013 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/05/29 野崎 啓史 CWK2-0306 SI4 バグ修正
 * @author 2006/06/22 野崎 啓史 CWK2-0246 PT2 故障対応
 * @author 2006/08/29 野崎 啓史 CWK2-0013 MA 故障対応
 */
public final class CheckInfoCollectReplyTimeoutBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectReplyTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "診断情報収集応答タイムアウト処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CheckInfoCollectReplyTimeoutBC";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1858";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoCollectReplyTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectReplyTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckInfoCollectReplyTimeoutBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeStartLog(FUNCTION_NAME, message.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeEndLog(FUNCTION_NAME, message.getUserId());
    }

    /**
     * <p>[概 要] 診断情報収集応答タイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyRecvTimeoutNoticeBO timeoutBO = (ReplyRecvTimeoutNoticeBO)
                                              context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // DT/DIフラグ取得
            int dtDiFlg = getDtDiFlg(conn, timeoutBO.getTaskId());
            if (dtDiFlg != NullValueConstants.INT_NULL) {
                // 診断情報取得依頼が存在する場合

                // 最新の診断情報を取得
                CheckInfoGetBO condBO = new CheckInfoGetBO();
                condBO.setSotiId(timeoutBO.getSotiId());
                Iterator it = new CheckInfoGetDAO(timeoutBO.getUserId()).select(conn, condBO).iterator();

                CheckInfoGetBO checkBO = null;
                if (it.hasNext()) {
                    // 最新の診断情報が取得できた場合
                    // 診断情報取得
                    checkBO = (CheckInfoGetBO)it.next();
                }

                if (MHH.isDebug()) {
                    MHH.debug("診断情報：" + checkBO);
                }

                // 監視装置情報取得
                CheckInfoCollectMonitorEquipInfoGetBO condEquipBO = new CheckInfoCollectMonitorEquipInfoGetBO();
                condEquipBO.setShoriKbn(CheckInfoCollectMonitorEquipInfoGetBO.SQL_NGUPD);
                condEquipBO.setSotiId(timeoutBO.getSotiId());
                Iterator it2 = new CheckInfoCollectMonitorEquipInfoGetDAO
                                  (timeoutBO.getUserId()).select(conn, condEquipBO).iterator();

                if (!it2.hasNext()) {
                    // 監視装置情報が取得できない場合
                    // エラーログ出力
                    CheckInfoCollectLogUtil.writeDBErrorLog(timeoutBO.getUserId(),
                                    "E_SOTI, E_XFER, E_KIKIBILL, E_SITEN, E_EIGYO, E_SC F"
                                    + ", E_STFOOR, E_SISNKAI, E_SISNKAI, E_SISNJGSH",
                                    "A_SOTI_ID = " + condBO.getSotiId());
                    // 処理終了
                    return;
                }

                CheckInfoCollectMonitorEquipInfoGetBO equipBO
                                = (CheckInfoCollectMonitorEquipInfoGetBO)it2.next();

                if (MHH.isDebug()) {
                    MHH.debug("監視装置情報：" + equipBO);
                }

                // 診断テーブル異常登録
                String shindanG = insertCheckCommTrbl(conn, timeoutBO, checkBO, equipBO, dtDiFlg);

                // 診断情報取得依頼削除
                // CWK2-0246PT2 修正開始
                // deleteCheckInfoGetReq(conn, timeoutBO.getSotiId());
                deleteCheckInfoGetReq(conn, timeoutBO.getTaskId());
                // CWK2-0246PT2 修正終了

                //診断情報採取終了情報の作成
                CheckInfoExtrEndBO[] extrEndBO = new CheckInfoExtrEndBO[1];
                extrEndBO[0] = new CheckInfoExtrEndBO();
                //監視装置ID
                extrEndBO[0].setSotiId(new SotiId(equipBO.getSotiId()));
                //診断グループ識別
                extrEndBO[0].setShindanG(new ShindanG(shindanG));
                //東西OPC識別コード
                extrEndBO[0].setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));
                //送信元機能ID
                extrEndBO[0].setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                //送信元機能名
                extrEndBO[0].setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                if (MHH.isDebug()) {
                    MHH.debug("診断情報採取終了情報電文：" + extrEndBO[0]);
                }

                // 診断情報送信処理に電文を送信
                context.put(CheckInfoExtrEndBO.MESSAGE_ID.toString(), extrEndBO);

                // 遠隔試験管理ID取得
                long ensknId = NullValueConstants.LONG_NULL;
                CheckRemoteTestManageIdGetBO remotetestBO = new CheckRemoteTestManageIdGetBO();
                remotetestBO.setSotiId(equipBO.getSotiId());
                remotetestBO.setDtHasseiMdt((checkBO != null)
                                ? checkBO.getTime() : new Timestamp(System.currentTimeMillis()));
                Iterator it3 = new CheckRemoteTestManageIdGetDAO
                                   (timeoutBO.getUserId()).select(conn, remotetestBO).iterator();
                if (it3.hasNext()) {
                    ensknId = ((CheckRemoteTestManageIdGetBO)it3.next()).getEnsknId();
                }
                if (MHH.isDebug()) {
                    MHH.debug("遠隔試験管理ID：" + ensknId);
                }

                if (ensknId != NullValueConstants.LONG_NULL) {
                    // 遠隔試験管理IDが取得できた場合
                    // 試験診断情報取得完了電文作成
                    TestCheckInfoGetCompBO[] testCheckBO = new TestCheckInfoGetCompBO[1];
                    testCheckBO[0] = new TestCheckInfoGetCompBO();
                    testCheckBO[0].setEnsknId(new EnsknId(ensknId));
                    // ※診断グループ識別は設定なし
                    testCheckBO[0].setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));
                    testCheckBO[0].setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                    testCheckBO[0].setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                    if (MHH.isDebug()) {
                        MHH.debug("試験診断情報取得完了電文：" + testCheckBO[0]);
                    }

                    // 診断情報送信処理で電文を送信
                    context.put(TestCheckInfoGetCompBO.MESSAGE_ID.toString(), testCheckBO);
                }
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 診断情報取得依頼からDT/DIフラグを取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param taskId タスクID
     * @return 診断情報取得依頼が存在する場合はtrue、しない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getDtDiFlg(DBConnection conn, String taskId) throws SQLException {

        SelectClause select = new SelectClause();
        select.column("A_DT_DI_FLG");
        WhereClause where = new WhereClause();
        where.stringColumn("A_TASK_ID").equal(taskId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        int dtDiFlg = NullValueConstants.INT_NULL;
        Iterator it = SimpleSQLExecuter.select(conn, "E_SINDAN_REQ", select, where, hint).iterator();
        if (it.hasNext()) {
            dtDiFlg = ((BigDecimal)((Map)it.next()).get("A_DT_DI_FLG")).intValue();
        }

        return dtDiFlg;
    }

    /**
     * <p>[概 要] 診断テーブルに異常として登録します。</p>
     * <p>[詳 細] エラーCD「MURE無応答」として登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param checkBO 診断情報
     * @param equipBO 監視装置情報
     * @param dtDiFlg DT/DIフラグ
     * @return 診断グループ識別
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String insertCheckCommTrbl(DBConnection conn, ReplyRecvTimeoutNoticeBO timeoutBO,
                        CheckInfoGetBO checkBO, CheckInfoCollectMonitorEquipInfoGetBO equipBO,
                        int dtDiFlg) throws SQLException {

        CheckEntryBO entryBO = new CheckEntryBO();

        // 処理区分
        entryBO.setShoriKbn(CheckEntryBO.SQL_MURENGUPD);
        // 診断ＩＤ
        entryBO.setSindanId(OracleSequenceGenerator.nextLongValue(conn, "A_SINDAN_ID_SEQ"));
        // ブロック支店ＣＤ
        entryBO.setSitenCd(equipBO.getSitenCd());
        // ブロック支店履歴ＩＤ
        entryBO.setSitenRid(equipBO.getSitenRid());
        // 県域支店ＣＤ
        entryBO.setEigyoCd(equipBO.getEigyoCd());
        // 県域支店履歴ＩＤ
        entryBO.setEigyoRid(equipBO.getEigyoRid());
        // サービスセンタＣＤ
        entryBO.setScCd(equipBO.getScCd());
        // サービスセンタ履歴ＩＤ
        entryBO.setScRid(equipBO.getScRid());
        // ビルＩＤ
        entryBO.setBillId(equipBO.getBillId());
        // ビル履歴ＩＤ
        entryBO.setBillRid(equipBO.getBillRid());
        // 設置フロアＣＤ
        entryBO.setFloorCd(equipBO.getFloorCd());
        // 設置フロア名称
        entryBO.setFloorNm(equipBO.getFloorNm());
        // 監視装置ＩＤ
        entryBO.setSotiId(equipBO.getSotiId());
        // 監視装置履歴ＩＤ
        entryBO.setKsouchiRid(equipBO.getKsouchiRid());
        // 資産管理会社履歴ＩＤ（ビル）
        entryBO.setSisnkaiBkRid(equipBO.getSisnkaiBkRid());
        // 資産管理会社履歴ＩＤ（装置）
        entryBO.setSisnkaiSoRid(equipBO.getSisnkaiSoRid());
        // 資産管理事業所履歴ＩＤ
        entryBO.setSisnjgshRid(equipBO.getSisnjgshRid());
        // 診断情報取得日時
        //（SYSDATE）
        // 遠隔試験管理ＩＤ
        if (checkBO != null) {
            entryBO.setEnsknId(checkBO.getEnsknId());
        }
        // ＲＥ・ＵＡ番号
        entryBO.setReUaNo(equipBO.getXferuaNo());
        // シリアルチャネル番号
        entryBO.setSerialChNo(equipBO.getSerialChNo());
        // 予備
        //(未設定)
        // 時計情報
        if (checkBO != null) {
            entryBO.setTime(checkBO.getTime());
        }
        // 処理番号
        //（スペース）
        // テキスト管理番号
        entryBO.setTextNo(0);
        // 継続フラグ
        // CWK2-0013MA 修正行
        //entryBO.setKizokuFlg(KizokuFlgConstants.FLAG_ON);
        entryBO.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
        // 識別フラグ
        int sikibetuFlg;
        if (checkBO != null) {
            sikibetuFlg = checkBO.getSikibetuFlg();
        } else {
            // 診断情報が取得できていない場合
            sikibetuFlg = (dtDiFlg == CheckGetReqGroup.DTDI_FLG_ON
                 ? SikibetuFlgConstants.REMOTE_TEST_CHECK : SikibetuFlgConstants.TROUBLE_CHECK);
        }
        entryBO.setSikibetuFlg(sikibetuFlg);
        // 診断情報１
        //（未設定）
        // 診断情報２
        //（未設定）
        // 診断グループ識別
        String shindanG;
        if (checkBO != null) {
            shindanG = checkBO.getShindanG();
        } else {
            // 診断情報が取得できていない場合
            shindanG = OracleSequenceGenerator.nextStringValue(conn, "A_SHINDAN_G_SEQ", 12);
        }
        entryBO.setShindanG(shindanG);
        // 装置番号
        // CWK2-0306SI4 修正開始
        // entryBO.setSouchiNo("00");
        entryBO.setSouchiNo(checkBO != null ? checkBO.getSouchiNo() : "00");
        // CWK2-0306SI4 修正終了
        // 結果
        entryBO.setKekka(KekkaConstants.ERROR);
        // エラーＣＤ
        entryBO.setErrorCd(ErrorCdConstants.MURE_RES_NONE);
        // CWK2-0306SI4 修正開始
        // // 子監視装置ＩＤ
        // //（未設定）
        // // 子監視装置履歴ＩＤ
        // //（未設定）
        if (checkBO == null) {
            entryBO.setKoSotiId(equipBO.getSotiId());
            entryBO.setKoSotiRid(equipBO.getKsouchiRid());
        } else {
            entryBO.setKoSotiId(checkBO.getKoSotiId());
            entryBO.setKoSotiRid(checkBO.getKoSotiRid());
        }
        // CWK2-0306SI4 修正終了
        // レコード更新日時
        //（SYSDATE）
        // レコード更新者
        entryBO.setRecUpdateId(FUNCTION_ID);

        new CheckEntryDAO(timeoutBO.getUserId()).insert(conn, entryBO);

        return shindanG;
    }

// CWK2-0246PT2 修正開始
//    /**
//     * <p>[概 要] 診断情報取得依頼テーブルから削除します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn DBコネクション
//     * @param sotiId 監視装置ID
//     * @throws SQLException データベースアクセスエラーが発生した場合
//     */
//    private void deleteCheckInfoGetReq(DBConnection conn, String sotiId) throws SQLException {
//
//        WhereClause where = new WhereClause();
//        where.stringColumn("A_SOTI_ID").equal(sotiId);
//
//        HintClause hint = new HintClause();
//        hint.setComment(HINT_DEL);
//
//        SimpleSQLExecuter.delete(conn, "E_SINDAN_REQ", where, hint);
//
//    }
    /**
     * <p>[概 要] 診断情報取得依頼テーブルから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param taskId タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteCheckInfoGetReq(DBConnection conn, String taskId) throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_TASK_ID").equal(taskId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        SimpleSQLExecuter.delete(conn, "E_SINDAN_REQ", where, hint);

    }
// CWK2-0246PT2 修正終了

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
 * $Log: CheckInfoCollectReplyTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
