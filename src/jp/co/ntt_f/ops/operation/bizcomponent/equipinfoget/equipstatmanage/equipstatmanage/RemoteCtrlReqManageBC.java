package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.SQLException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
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
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 遠隔制御要求管理処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 遠隔制御要求管理処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/20 CWK2-0078 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/3/20 山中 泉 CWK2-0078 SI4 バグ修正
 */
final class RemoteCtrlReqManageBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlReqManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "遠隔制御要求管理処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteCtrlReqManageBC";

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
     * 処理パターンA です。
     */
    private static final String MODE_A = "A";

    /**
     * 処理パターンB です。
     */
    private static final String MODE_B = "B";

    /**
     * 処理パターンC です。
     */
    private static final String MODE_C = "C";

    /**
     * 処理パターンD です。
     */
    private static final String MODE_D = "D";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteCtrlReqManageBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteCtrlReqManageBC(BusinessComponentContext context) {
        super(context);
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

        AbstractCsMessage req = (AbstractCsMessage) context.get(AbstractEquipStatManageBO.PARAM_KEY);
        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(EquipStatManageLogUtil.INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 遠隔制御要求管理処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 遠隔制御要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔制御要求管理処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractEquipStatManageBO req = (AbstractEquipStatManageBO) context.get(AbstractEquipStatManageBO.PARAM_KEY);

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            if (req.getProcSbt() == AbstractEquipStatManageBO.PROCSBT_ENTRY) {
                RemoteCtrlSetupIdExpenReqBO reqBo = (RemoteCtrlSetupIdExpenReqBO) req;
                RemoteCtrlSetupIdExpenReplyBO replyBo = new RemoteCtrlSetupIdExpenReplyBO(reqBo);

                if (MHH.isDebug()) {
                    MHH.debug("◇登録◇");
                    MHH.debug("◇RemoteCtrlSetupIdExpenReqBO◇" + reqBo.toString());
                }
                entryDoMain(conn, context, reqBo, replyBo);

            } else if (req.getProcSbt() == AbstractEquipStatManageBO.PROCSBT_DELETE) {
                RemoteCtrlSetupIdDeleteReqBO reqBo = (RemoteCtrlSetupIdDeleteReqBO) req;
                RemoteCtrlSetupIdDeleteReplyBO replyBo = new RemoteCtrlSetupIdDeleteReplyBO(reqBo);

                if (MHH.isDebug()) {
                    MHH.debug("◇削除◇");
                    MHH.debug("◇RemoteCtrlSetupIdDeleteReqBO◇" + reqBo.toString());
                }
                deleteDoMain(conn, context, reqBo, replyBo);

            } else if (req.getProcSbt() == AbstractEquipStatManageBO.PROCSBT_STATGET) {
                RemoteCtrlSetupStatGetReqBO reqBo = (RemoteCtrlSetupStatGetReqBO) req;
                RemoteCtrlSetupStatGetReplyBO replyBo = new RemoteCtrlSetupStatGetReplyBO(reqBo);

                if (MHH.isDebug()) {
                    MHH.debug("◇状態取得◇");
                    MHH.debug("◇RemoteCtrlSetupStatGetReqBO◇" + reqBo.toString());
                }
                statGetDoMain(conn, context, reqBo, replyBo);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 処理種別が登録時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param reqBo RemoteCtrlSetupIdExpenReqBOオブジェクト
     * @param replyBo RemoteCtrlSetupIdExpenReplyBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 遠隔制御要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔制御要求管理処理に失敗した場合
     */
    private void entryDoMain(DBConnection conn, BusinessComponentContext context, RemoteCtrlSetupIdExpenReqBO reqBo,
                    RemoteCtrlSetupIdExpenReplyBO replyBo) throws SQLException, BusinessComponentException,
                    EscapeBusinessComponentException {

        long enkseId = NullValueConstants.LONG_NULL;
        long youkyukId = NullValueConstants.LONG_NULL;

        // 監視装置情報取得
        EquipStatRemoteCtrlMonitorEquipInfoGetBO sotiBo = new EquipStatRemoteCtrlMonitorEquipInfoGetBO();
        EquipStatRemoteCtrlMonitorEquipInfoGetDAO sotiDao = new EquipStatRemoteCtrlMonitorEquipInfoGetDAO(reqBo
                        .getUserId());

        sotiBo.setSotiId(reqBo.getSotiId());
        sotiBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

        Collection ret = sotiDao.select(conn, sotiBo);
        Iterator sotiIt = ret.iterator();
        if (MHH.isDebug()) {
            MHH.debug("◇監視装置情報取得◇件数 = " + ret.size());
        }
        if (sotiIt.hasNext()) {

            // CWK2-0078 SI4 修正開始
            // 汎用コードマスタより要求種別が“運転状態情報表示”をレコードロック
            EquipStatMultipurpCodeExclusGetDAO lockDao =
                new EquipStatMultipurpCodeExclusGetDAO(reqBo.getUserId());
            EquipStatMultipurpCodeExclusGetBO lockBo = new EquipStatMultipurpCodeExclusGetBO();
            lockBo.setOpcSbtCd(reqBo.getOpcSbtCd());
            // 要求種別ＣＤをセット
            int[] youkyuSbt = new int[3];
            youkyuSbt[0] = YoukyuSbtConstants.REMOTE_CONTROL;
            youkyuSbt[1] = YoukyuSbtConstants.REMOTE_TEST;
            youkyuSbt[2] = YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST;
            lockBo.setYoukyuSbt(youkyuSbt);
            lockDao.select(conn, lockBo);
            // CWK2-0078 SI4 修正終了

            EquipStatRemoteCtrlMonitorEquipInfoGetBO row = (EquipStatRemoteCtrlMonitorEquipInfoGetBO) sotiIt.next();

            int chkRet = NullValueConstants.INT_NULL;

            String mode = "";

            // 同一監視装置チェック
            if (sameSotiCheck(conn, reqBo)) {
                mode = MODE_D;
            } else {
                // 同一IDチェック
                SameIdCheckParam param = new SameIdCheckParam();
                sameIdCheck(conn, reqBo, param);
                enkseId = param.getEnkseId();
                youkyukId = param.getYoukyukId();
                if (param.result) {
                    mode = MODE_A;
                } else {
                    // 競合チェック
                    chkRet = cometeCheck(context, reqBo);
                    if (chkRet != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
                        mode = MODE_C;
                    } else {
                        mode = MODE_B;
                    }
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("◇処理モード◇mode = " + mode);
            }
            if (mode.equals(MODE_A)) {

                // 遠隔制御設定IDをシーケンスから取得
                enkseId = OracleSequenceGenerator.nextLongValue(conn, "A_ENKSE_ID_SEQ");

                // 要求管理の更新
                updateRequest(conn, enkseId, reqBo);

                // 遠隔制御設定の登録
                insertRemContl(conn, reqBo, enkseId, row);

                // 応答内容の編集
                replyBo.setEnkseId(enkseId);
                replyBo.setProcResult(RemoteCtrlSetupIdExpenReplyBO.PROCRESULT_NORMAL);

            } else if (mode.equals(MODE_B)) {

                // 遠隔制御設定IDをシーケンスから取得
                enkseId = OracleSequenceGenerator.nextLongValue(conn, "A_ENKSE_ID_SEQ");

                // 要求管理IDをシーケンスから取得
                youkyukId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYUK_ID_SEQ");

                // 要求管理の登録
                insertRequest(conn, reqBo, youkyukId, enkseId, row);

                // 遠隔制御設定の登録
                insertRemContl(conn, reqBo, enkseId, row);

                // 応答内容の編集
                replyBo.setEnkseId(enkseId);
                replyBo.setProcResult(RemoteCtrlSetupIdExpenReplyBO.PROCRESULT_NORMAL);

            } else if (mode.equals(MODE_C)) {

                // 応答内容の編集
                replyBo.setProcResult(chkRet);

            } else if (mode.equals(MODE_D)) {

                // 応答内容の編集
                replyBo.setProcResult(RemoteCtrlSetupIdExpenReplyBO.PROCRESULT_REMOTE_CTRL);

            }

        } else {
            // 応答内容の返却
            replyBo.setProcResult(RemoteCtrlSetupIdExpenReplyBO.PROCRESULT_INCORRECT);
            EquipStatManageUtil.setInformation(replyBo, this);
            context.put(RemoteCtrlSetupIdExpenReplyBO.PARAM_KEY, replyBo);
            return;
        }
        // 応答内容の返却
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(RemoteCtrlSetupIdExpenReplyBO.PARAM_KEY, replyBo);

    }

    /**
     * <p>[概 要] 遠隔制御設定の登録です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteCtrlSetupIdExpenReqBOオブジェクト
     * @param enkseId 遠隔制御設定ID
     * @param row EquipStatRemoteCtrlMonitorEquipInfoGetBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertRemContl(DBConnection conn, RemoteCtrlSetupIdExpenReqBO reqBo, long enkseId,
                    EquipStatRemoteCtrlMonitorEquipInfoGetBO row) throws SQLException {

        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = EquipStatManageConstants.FUNCTION_ID;
        }

        insert.longColumn("A_ENKSE_ID").setValue(enkseId);
        insert.intColumn("A_SITEN_CD").setValue(row.getSitenCd());
        insert.longColumn("A_SITEN_RID").setValue(row.getSitenRid());
        insert.intColumn("A_EIGYO_CD").setValue(row.getEigyoCd());
        insert.longColumn("A_EIGYO_RID").setValue(row.getEigyoRid());
        insert.intColumn("A_SC_CD").setValue(row.getScCd());
        insert.longColumn("A_SC_RID").setValue(row.getScRid());
        insert.stringColumn("A_BILL_ID").setValue(row.getBillId());
        insert.longColumn("A_BILL_RID").setValue(row.getBillRid());
        insert.intColumn("A_FLOOR_CD").setValue(row.getFloorCd());
        insert.stringColumn("A_FLOOR_NM").setValue(row.getFloorNm());
        insert.stringColumn("A_SOTI_ID").setValue(row.getSotiId());
        insert.longColumn("A_KSOUCHI_RID").setValue(row.getKsouchiRid());
        SimpleSQLExecuterUtil.setIntNull(insert, "A_SOTIGN_CD", row.getSotignCd());
        insert.stringColumn("A_SOTIGN_NM").setValue(row.getSotignNm());
        SimpleSQLExecuterUtil.setIntNull(insert, "A_SOTISBT_CD", row.getSotisbtCd());
        insert.stringColumn("A_SOTISBT_NM").setValue(row.getSotisbtNm());
        SimpleSQLExecuterUtil.setIntNull(insert, "A_SISNKAI_BI_CD", row.getSisnkaiBiCd());
        SimpleSQLExecuterUtil.setLongNull(insert, "A_SISNKAI_BK_RID", row.getSisnkaiBkRid());
        insert.intColumn("A_SISNKAI_SO_CD").setValue(row.getSisnkaiSoCd());
        insert.longColumn("A_SISNKAI_SO_RID").setValue(row.getSisnkaiSoRid());
        insert.longColumn("A_SISNJGSH_RID").setValue(row.getSisnjgshRid());
        insert.intColumn("A_CONTL_KBN").setValue(reqBo.getContlKbn());
        insert.intColumn("A_SEIGYO_RELAY_NO").setValue(reqBo.getSeigyoRelayNo());
        insert.stringColumn("A_SEIGYOKOMOKU").setValue(reqBo.getSeigyokomoku());
        insert.stringColumn("A_JISSI_KAI_NM").setValue(reqBo.getJissiKaiNm());
        insert.stringColumn("A_JISSI_BUMN_NM").setValue(reqBo.getJissiBunmNm());
        insert.stringColumn("A_JISSI_NM").setValue(reqBo.getJissiNm());
        insert.intColumn("A_DIV_SBT_FLG").setValue(reqBo.getDivSbtFlg());
        insert.stringColumn("A_USERKBN_NM").setValue(reqBo.getUserkbnNm());
        insert.stringColumn("A_IP_ADDRESS").setValue(reqBo.getSenderIpAddress());
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
        SimpleSQLExecuter.insert(conn, "E_REMCONTL", insert, hint);
    }

    /**
     * <p>[概 要] 要求管理の登録です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteCtrlSetupIdExpenReqBOオブジェクト
     * @param youkyukId 要求管理ID
     * @param enkseId 遠隔制御設定ID
     * @param row EquipStatRemoteCtrlMonitorEquipInfoGetBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertRequest(DBConnection conn, RemoteCtrlSetupIdExpenReqBO reqBo, long youkyukId, long enkseId,
                    EquipStatRemoteCtrlMonitorEquipInfoGetBO row) throws SQLException {

        EquipStatReqManageEntryBO insBo = new EquipStatReqManageEntryBO();
        EquipStatReqManageEntryDAO insDao = new EquipStatReqManageEntryDAO(reqBo.getUserId());

        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = EquipStatManageConstants.FUNCTION_ID;
        }

        insBo.setYoukyukId(youkyukId);
        insBo.setYokyupId(EquipStatReqManageEntryBO.DEFAULT_YOKYUPID);
        insBo.setYoukyuSbt(reqBo.getYoukyuSbt());
        insBo.setJyotaisbtFlg(JyotaiSbtFlgConstants.MID);
        insBo.setUserId(recUpdateId);
        insBo.setTermId(reqBo.getTermId());
        insBo.setIpAddress(reqBo.getSenderIpAddress());
        insBo.setGamenId(reqBo.getGamenId());
        insBo.setSessionId(reqBo.getSessionId());
        insBo.setHwebFlg(reqBo.getHwebFlg());
        insBo.setBillId(row.getBillId());
        insBo.setXferId(row.getXferId());
        insBo.setSotiId(reqBo.getSotiId());
        insBo.setEnkseId(enkseId);
        insBo.setAutoRemId(EquipStatReqManageEntryBO.DEFAULT_AUTOREMID);
        insBo.setUntngId(EquipStatReqManageEntryBO.DEFAULT_UNTNGID);
        insBo.setOndgId(EquipStatReqManageEntryBO.DEFAULT_ONDGID);
        insBo.setTeikanKid(EquipStatReqManageEntryBO.DEFAULT_TEIKANKID);
        insBo.setEnsknId(EquipStatReqManageEntryBO.DEFAULT_ENSKNID);
        insBo.setYoukyuId(EquipStatReqManageEntryBO.DEFAULT_YOUKYUID);
        insBo.setRecUpdateId(recUpdateId);
        insDao.insert(conn, insBo);
    }

    /**
     * <p>[概 要] 遠隔制御設定の更新です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteCtrlSetupIdExpenReqBOオブジェクト
     * @param enkseId 遠隔制御設定ID
     * @param row EquipStatRemoteCtrlMonitorEquipInfoGetBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateRemContl(DBConnection conn, RemoteCtrlSetupIdExpenReqBO reqBo, long enkseId,
                    EquipStatRemoteCtrlMonitorEquipInfoGetBO row) throws SQLException {

        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = EquipStatManageConstants.FUNCTION_ID;
        }

        update.intColumn("A_SITEN_CD").setValue(row.getSitenCd());
        update.longColumn("A_SITEN_RID").setValue(row.getSitenRid());
        update.intColumn("A_EIGYO_CD").setValue(row.getEigyoCd());
        update.longColumn("A_EIGYO_RID").setValue(row.getEigyoRid());
        update.intColumn("A_SC_CD").setValue(row.getScCd());
        update.longColumn("A_SC_RID").setValue(row.getScRid());
        update.stringColumn("A_BILL_ID").setValue(row.getBillId());
        update.longColumn("A_BILL_RID").setValue(row.getBillRid());
        update.intColumn("A_FLOOR_CD").setValue(row.getFloorCd());
        update.stringColumn("A_FLOOR_NM").setValue(row.getFloorNm());
        update.stringColumn("A_SOTI_ID").setValue(row.getSotiId());
        update.longColumn("A_KSOUCHI_RID").setValue(row.getKsouchiRid());
        SimpleSQLExecuterUtil.setIntNull(update, "A_SOTIGN_CD", row.getSotignCd());
        update.stringColumn("A_SOTIGN_NM").setValue(row.getSotignNm());
        SimpleSQLExecuterUtil.setIntNull(update, "A_SOTISBT_CD", row.getSotisbtCd());
        update.stringColumn("A_SOTISBT_NM").setValue(row.getSotisbtNm());
        SimpleSQLExecuterUtil.setIntNull(update, "A_SISNKAI_BI_CD", row.getSisnkaiBiCd());
        SimpleSQLExecuterUtil.setLongNull(update, "A_SISNKAI_BK_RID", row.getSisnkaiBkRid());
        update.intColumn("A_SISNKAI_SO_CD").setValue(row.getSisnkaiSoCd());
        update.longColumn("A_SISNKAI_SO_RID").setValue(row.getSisnkaiSoRid());
        update.longColumn("A_SISNJGSH_RID").setValue(row.getSisnjgshRid());
        update.intColumn("A_CONTL_KBN").setValue(reqBo.getContlKbn());
        update.intColumn("A_SEIGYO_RELAY_NO").setValue(reqBo.getSeigyoRelayNo());
        update.stringColumn("A_SEIGYOKOMOKU").setValue(reqBo.getSeigyokomoku());
        update.stringColumn("A_JISSI_KAI_NM").setValue(reqBo.getJissiKaiNm());
        update.stringColumn("A_JISSI_BUMN_NM").setValue(reqBo.getJissiBunmNm());
        update.stringColumn("A_JISSI_NM").setValue(reqBo.getJissiNm());
        update.intColumn("A_DIV_SBT_FLG").setValue(reqBo.getDivSbtFlg());
        update.stringColumn("A_USERKBN_NM").setValue(reqBo.getUserkbnNm());
        update.stringColumn("A_IP_ADDRESS").setValue(reqBo.getSenderIpAddress());
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
        where.longColumn("A_ENKSE_ID").equal(enkseId);
        SimpleSQLExecuter.update(conn, "E_REMCONTL", update, where, hint, true);
    }

    /**
     * <p>[概 要] 競合チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param reqBo RemoteCtrlSetupIdExpenReqBOオブジェクト
     * @return チェック結果
     * @throws BusinessComponentException 遠隔制御要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔制御要求管理処理に失敗した場合
     */
    private int cometeCheck(BusinessComponentContext context, RemoteCtrlSetupIdExpenReqBO reqBo)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        EquipStatCompeteCheckBO chkBo = new EquipStatCompeteCheckBO(reqBo);

        chkBo.setReqContents(EquipStatCompeteCheckBO.REQCONTENTS_REMOTECTRL_REQ);
        chkBo.setSotiId(reqBo.getSotiId());

        EquipStatManageUtil.setInformation(chkBo, this);
        context.put(EquipStatCompeteCheckBO.PARAM_KEY, chkBo);
        EquipStatCompeteCheckBC chkBc = new EquipStatCompeteCheckBC(context);
        chkBc.action();

        return ((EquipStatCompeteCheckBO) context.get(EquipStatCompeteCheckBO.PARAM_KEY)).getProcResult();
    }

    /**
     * <p>[概 要] 同一監視装置チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteCtrlSetupIdExpenReqBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean sameSotiCheck(DBConnection conn, RemoteCtrlSetupIdExpenReqBO reqBo) throws SQLException {

        if (reqBo.getHwebFlg() == HWebFlgConstants.FLAG_OFF) {
            EquipStatReqManageGetTermBO requestBo = new EquipStatReqManageGetTermBO();
            EquipStatReqManageGetTermDAO requestDao = new EquipStatReqManageGetTermDAO(reqBo.getUserId());

            requestBo.setSotiId(reqBo.getSotiId());
            requestBo.setYoukyuSbt(YoukyuSbtConstants.REMOTE_CONTROL);
            requestBo.setTermId(reqBo.getTermId());
            requestBo.setGamenId(reqBo.getGamenId());

            Collection requestRet = requestDao.select(conn, requestBo);
            if (requestRet.size() > 0) {
                return true;
            }

        } else if (reqBo.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
            EquipStatReqManageGetHwebBO requestBo = new EquipStatReqManageGetHwebBO();
            EquipStatReqManageGetHwebDAO requestDao = new EquipStatReqManageGetHwebDAO(reqBo.getUserId());

            requestBo.setSotiId(reqBo.getSotiId());
            requestBo.setYoukyuSbt(YoukyuSbtConstants.REMOTE_CONTROL);
            requestBo.setSessionId(reqBo.getSessionId());
            requestBo.setGamenId(reqBo.getGamenId());

            Collection requestRet = requestDao.select(conn, requestBo);
            if (requestRet.size() > 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 同一IDチェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteCtrlSetupIdExpenReqBOオブジェクト
     * @param param SameIdCheckParamオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void sameIdCheck(DBConnection conn, RemoteCtrlSetupIdExpenReqBO reqBo, SameIdCheckParam param)
                    throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        // 同一端末管理ID・画面IDチェック
        if (reqBo.getHwebFlg() == HWebFlgConstants.FLAG_OFF) {

            select.column("A_ENKSE_ID");
            select.column("A_YOUKYUK_ID");
            where.stringColumn("A_SOTI_ID").equal(reqBo.getSotiId());
            where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
            where.stringColumn("A_TERM_ID").equal(reqBo.getTermId());
            where.stringColumn("A_GAMEN_ID").equal(reqBo.getGamenId());

            Collection requestRet = SimpleSQLExecuter.select(conn, "E_REQUEST", select, where, order, hint);
            if (requestRet.size() > 0) {
                param.setResult(true);
                HashMap requestHash = (HashMap) requestRet.iterator().next();
                param.setEnkseId(SimpleSQLExecuterUtil.getLongNull(requestHash.get("A_ENKSE_ID")));
                param.setYoukyukId(SimpleSQLExecuterUtil.getLongNull(requestHash.get("A_YOUKYUK_ID")));
                return;
            }
        } else if (reqBo.getHwebFlg() == HWebFlgConstants.FLAG_ON) {

            select.column("A_ENKSE_ID");
            select.column("A_YOUKYUK_ID");
            where.stringColumn("A_SOTI_ID").equal(reqBo.getSotiId());
            where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
            where.stringColumn("A_SESSION_ID").equal(reqBo.getSessionId());
            where.stringColumn("A_GAMEN_ID").equal(reqBo.getGamenId());

            Collection requestRet = SimpleSQLExecuter.select(conn, "E_REQUEST", select, where, order, hint);
            if (requestRet.size() > 0) {
                param.setResult(true);
                HashMap requestHash = (HashMap) requestRet.iterator().next();
                param.setEnkseId(SimpleSQLExecuterUtil.getLongNull(requestHash.get("A_ENKSE_ID")));
                param.setYoukyukId(SimpleSQLExecuterUtil.getLongNull(requestHash.get("A_YOUKYUK_ID")));
                return;
            }
        }
        param.setResult(false);
    }

    /**
     * <p>[概 要] 処理種別が削除時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param reqBo RemoteCtrlSetupIdDeleteReqBOオブジェクト
     * @param replyBo RemoteCtrlSetupIdDeleteReplyBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteDoMain(DBConnection conn, BusinessComponentContext context, RemoteCtrlSetupIdDeleteReqBO reqBo,
                    RemoteCtrlSetupIdDeleteReplyBO replyBo) throws SQLException {

        // 要求管理取得
        Iterator requestIt = selectRequest(conn, reqBo);
        if (requestIt.hasNext()) {

            long youkyukId = SimpleSQLExecuterUtil.getLongNull(((HashMap) requestIt.next()).get("A_YOUKYUK_ID"));

            // 応答内容の編集
            replyBo.setProcResult(RemoteCtrlSetupIdDeleteReplyBO.PROCRESULT_NORMAL);

            // 要求管理の削除
            deleteRequest(conn, youkyukId);

        } else {

            // 応答内容の編集
            replyBo.setProcResult(RemoteCtrlSetupIdDeleteReplyBO.PROCRESULT_INCORRECT);

        }
        // 応答内容の返却
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(RemoteCtrlSetupIdDeleteReplyBO.PARAM_KEY, replyBo);

    }

    /**
     * <p>[概 要] 要求管理取得です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteCtrlSetupIdDeleteReqBOオブジェクト
     * @return Iteratorオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator selectRequest(DBConnection conn, RemoteCtrlSetupIdDeleteReqBO reqBo) throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.column("A_YOUKYUK_ID");
        where.longColumn("A_ENKSE_ID").equal(reqBo.getEnkseId());
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);

        Collection requestRet = SimpleSQLExecuter.select(conn, "E_REQUEST", select, where, order, hint);
        return requestRet.iterator();
    }

    /**
     * <p>[概 要] 要求管理の削除です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param youkyukId 要求管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteRequest(DBConnection conn, long youkyukId) throws SQLException {

        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);
        // 要求管理削除
        where.clear();
        where.longColumn("A_YOUKYUK_ID").equal(youkyukId);
        SimpleSQLExecuter.delete(conn, "E_REQUEST", where, hint);
    }

    /**
     * <p>[概 要] 要求管理の更新です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 遠隔制御設定IDを更新します。</p>
     * @param conn DBConnectionオブジェクト
     * @param youkyukId 要求管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    /**
     * <p>[概 要] 要求管理の更新です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 遠隔制御設定IDを更新します。</p>
     * @param conn DBConnectionオブジェクト
     * @param enkseId 遠隔制御設定ID
     * @param reqBo  EquipStatRemoteCtrlMonitorEquipInfoGetBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateRequest(DBConnection conn, long enkseId, RemoteCtrlSetupIdExpenReqBO reqBo)
                    throws SQLException {
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        long youkyukId = reqBo.getYoukyukId();
        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = EquipStatManageConstants.FUNCTION_ID;
        }

        // 要求管理更新
        where.clear();
        update.longColumn("A_ENKSE_ID").setValue(enkseId);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
        where.longColumn("A_YOUKYUK_ID").equal(youkyukId);
        SimpleSQLExecuter.update(conn, "E_REQUEST", update, where, hint, true);
    }

    /**
     * <p>[概 要] 処理種別が状態取得時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param reqBo RemoteCtrlSetupStatGetReqBOオブジェクト
     * @param replyBo RemoteCtrlSetupStatGetReplyBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void statGetDoMain(DBConnection conn, BusinessComponentContext context, RemoteCtrlSetupStatGetReqBO reqBo,
                    RemoteCtrlSetupStatGetReplyBO replyBo) throws SQLException {

        // 監視装置情報取得
        EquipStatRemoteCtrlMonitorEquipInfoGetBO sotiBo = new EquipStatRemoteCtrlMonitorEquipInfoGetBO();
        EquipStatRemoteCtrlMonitorEquipInfoGetDAO sotiDao = new EquipStatRemoteCtrlMonitorEquipInfoGetDAO(reqBo
                        .getUserId());
        sotiBo.setSotiId(reqBo.getSotiId());
        sotiBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        Collection ret = sotiDao.select(conn, sotiBo);
        if (ret.size() == 0) {
            replyBo.setProcResult(RemoteCtrlSetupStatGetReplyBO.PROCRESULT_INCORRECT);
        } else {
            // 作業警報マスク中チェック
            if (selectUdgenAlarm(conn, reqBo, replyBo) <= 0) {
                // ビル入局中チェック
                if (selectBilInfo(conn, reqBo, replyBo) <= 0) {
                    // 特定作業チェック
                    if (selectWorkPlan(conn, reqBo, replyBo) <= 0) {
                        // RE試験中チェック
                        if (selectReTest(conn, reqBo, replyBo) <= 0) {
                            // 応答内容の編集
                            replyBo.setProcResult(RemoteCtrlSetupStatGetReplyBO.PROCRESULT_NORMAL);
                        }
                    }
                }
            }
        }

        // 応答内容の返却
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(RemoteCtrlSetupStatGetReplyBO.PARAM_KEY, replyBo);

    }

    /**
     * <p>[概 要] 作業警報マスク中チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteCtrlSetupStatGetReqBOオブジェクト
     * @param replyBo RemoteCtrlSetupStatGetReplyBOオブジェクト
     * @return レコード件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int selectUdgenAlarm(DBConnection conn, RemoteCtrlSetupStatGetReqBO reqBo,
                    RemoteCtrlSetupStatGetReplyBO replyBo) throws SQLException {


        EquipStatKeihoMaskcGetBO mskBo = new EquipStatKeihoMaskcGetBO();
        EquipStatKeihoMaskcGetDAO mskDao = new EquipStatKeihoMaskcGetDAO(reqBo.getUserId());

        mskBo.setSotiId(reqBo.getSotiId());

        Iterator mskIt = mskDao.select(conn, mskBo).iterator();
        if (mskIt.hasNext()) {
            EquipStatKeihoMaskcGetBO row = (EquipStatKeihoMaskcGetBO) mskIt.next();
            if (row.getCount() > 0) {
                // 応答内容の編集
                replyBo.setProcResult(RemoteCtrlSetupStatGetReplyBO.PROCRESULT_UDGEN_ALARM);
                return row.getCount();
            }
        }
        return 0;
    }

    /**
     * <p>[概 要] ビル入局中チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteCtrlSetupStatGetReqBOオブジェクト
     * @param replyBo RemoteCtrlSetupStatGetReplyBOオブジェクト
     * @return レコード件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int selectBilInfo(DBConnection conn, RemoteCtrlSetupStatGetReqBO reqBo,
                    RemoteCtrlSetupStatGetReplyBO replyBo) throws SQLException {

        EquipStatBilInfoGetBO bilBo = new EquipStatBilInfoGetBO();
        EquipStatBilInfoGetDAO bilDao = new EquipStatBilInfoGetDAO(reqBo.getUserId());

        bilBo.setSotiId(reqBo.getSotiId());
        bilBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        bilBo.setKeihousbtCd(KeihouSbtCdConstants.RE_TESTING);

        Iterator bilIt = bilDao.select(conn, bilBo).iterator();
        if (bilIt.hasNext()) {
            EquipStatBilInfoGetBO row = (EquipStatBilInfoGetBO) bilIt.next();
            if (row.getCount() > 0) {
                // 応答内容の編集
                replyBo.setProcResult(RemoteCtrlSetupStatGetReplyBO.PROCRESULT_BIL_ENTER);
                return row.getCount();
            }
        }
        return 0;
    }

    /**
     * <p>[概 要] 特定作業チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteCtrlSetupStatGetReqBOオブジェクト
     * @param replyBo RemoteCtrlSetupStatGetReplyBOオブジェクト
     * @return レコード件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int selectWorkPlan(DBConnection conn, RemoteCtrlSetupStatGetReqBO reqBo,
                    RemoteCtrlSetupStatGetReplyBO replyBo) throws SQLException {

        EquipStatWorkPlanGetBO workBo = new EquipStatWorkPlanGetBO();
        EquipStatWorkPlanGetDAO workDao = new EquipStatWorkPlanGetDAO(reqBo.getUserId());

        workBo.setSotiId(reqBo.getSotiId());
        workBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

        Iterator workIt = workDao.select(conn, workBo).iterator();
        if (workIt.hasNext()) {
            EquipStatWorkPlanGetBO row = (EquipStatWorkPlanGetBO) workIt.next();
            if (row.getCount() > 0) {
                // 応答内容の編集
                replyBo.setProcResult(RemoteCtrlSetupStatGetReplyBO.PROCRESULT_SPECIFY_WORK);
                return row.getCount();
            }
        }
        return 0;
    }

    /**
     * <p>[概 要] RE試験中チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteCtrlSetupStatGetReqBOオブジェクト
     * @param replyBo RemoteCtrlSetupStatGetReplyBOオブジェクト
     * @return レコード件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int selectReTest(DBConnection conn, RemoteCtrlSetupStatGetReqBO reqBo,
                    RemoteCtrlSetupStatGetReplyBO replyBo) throws SQLException {

        EquipStatRETestDuringGetBO retestBo = new EquipStatRETestDuringGetBO();
        EquipStatRETestDuringGetDAO retestDao = new EquipStatRETestDuringGetDAO(reqBo.getUserId());

        retestBo.setSotiId(reqBo.getSotiId());
        retestBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        retestBo.setKeihousbtCd(KeihouSbtCdConstants.RE_TESTING);

        Iterator retestIt = retestDao.select(conn, retestBo).iterator();
        if (retestIt.hasNext()) {
            EquipStatRETestDuringGetBO row = (EquipStatRETestDuringGetBO) retestIt.next();
            if (row.getCount() > 0) {
                // 応答内容の編集
                replyBo.setProcResult(RemoteCtrlSetupStatGetReplyBO.PROCRESULT_RE_TEST);
                return row.getCount();
            }
        }
        return 0;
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

        AbstractCsMessage req = (AbstractCsMessage) context.get(AbstractEquipStatManageBO.PARAM_KEY);
        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(EquipStatManageLogUtil.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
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
     * <p>[概 要] 同一端末管理ID・画面IDチェックメソッド用引数クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 広瀬 直之
     */

    class SameIdCheckParam {

        /**
         * 履歴情報格納変数です。
         */
        private final String rcsid = "$Id: RemoteCtrlReqManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * 遠隔制御設定IDです。
         */
        private long enkseId = NullValueConstants.LONG_NULL;

        /**
         * 要求管理IDです。
         */
        private long youkyukId = NullValueConstants.LONG_NULL;

        /**
         * チェック結果です。
         */
        private boolean result = false;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public SameIdCheckParam() {
        }

        /**
         * <p>[概 要] 遠隔制御設定IDを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 遠隔制御設定ID
         */
        public long getEnkseId() {
            return enkseId;
        }

        /**
         * <p>[概 要] 遠隔制御設定IDを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEnkseId 遠隔制御設定ID
         */
        public void setEnkseId(long newEnkseId) {
            enkseId = newEnkseId;
        }

        /**
         * <p>[概 要] 要求管理IDを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 要求管理ID
         */
        public long getYoukyukId() {
            return youkyukId;
        }

        /**
         * <p>[概 要] 要求管理IDを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newYoukyukId 要求管理ID
         */
        public void setYoukyukId(long newYoukyukId) {
            youkyukId = newYoukyukId;
        }

        /**
         * <p>[概 要] チェック結果を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return チェック結果
         */
        public boolean getResult() {
            return result;
        }

        /**
         * <p>[概 要] チェック結果を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newResult チェック結果
         */
        public void setResult(boolean newResult) {
            result = newResult;
        }

        /**
         * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
         * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 文字列
         */
        public String toString() {

            StringBuffer sb = new StringBuffer();
            sb.append("enkseId = ");
            sb.append(enkseId);
            sb.append(", youkyukId = ");
            sb.append(youkyukId);
            sb.append(", result = ");
            sb.append(result);

            return sb.toString();

        }
    }

}

/*
 * $Log: RemoteCtrlReqManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
