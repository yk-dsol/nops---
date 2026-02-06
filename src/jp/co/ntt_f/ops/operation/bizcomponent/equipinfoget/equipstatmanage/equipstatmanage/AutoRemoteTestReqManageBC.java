package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.math.BigDecimal;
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
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.ExClFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SindanUmFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;

/**
 * <p>[概 要] 自動遠隔試験要求管理処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動遠隔試験要求管理処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/22 CWK2-0392PT 対応。
 *            2006/03/17 CWK2-0080 SI4 対応。
 *            2006/08/07 CWK2-0088 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/03/17 藤本 薫 CWK2-0080 SI4 バグ修正
 * @author 2006/08/07 野崎 啓史 CWK2-0088 MA 対応
 */
final class AutoRemoteTestReqManageBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestReqManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験要求管理処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestReqManageBC";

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
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestReqManageBC(BusinessComponentContext context) {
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
     * <p>[概 要] 自動遠隔試験要求管理処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験要求管理処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractEquipStatManageBO req = (AbstractEquipStatManageBO) context.get(AbstractEquipStatManageBO.PARAM_KEY);

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            if (req.getProcSbt() == AbstractEquipStatManageBO.PROCSBT_ENTRY) {
                // 登録
                AutoRemoteTestScdulIdExpenReqBO reqBo = (AutoRemoteTestScdulIdExpenReqBO) req;
                AutoRemoteTestScdulIdExpenReplyBO replyBo = new AutoRemoteTestScdulIdExpenReplyBO(reqBo);

                entryDoMain(conn, context, reqBo, replyBo);

            } else if (req.getProcSbt() == AbstractEquipStatManageBO.PROCSBT_DELETE) {
                // 削除
                AutoRemoteTestScdulIdDeleteReqBO reqBo = (AutoRemoteTestScdulIdDeleteReqBO) req;
                AutoRemoteTestScdulIdDeleteReplyBO replyBo = new AutoRemoteTestScdulIdDeleteReplyBO(reqBo);

                deleteDoMain(conn, context, reqBo, replyBo);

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
     * @param reqBo AutoRemoteTestScdulIdExpenReqBOオブジェクト
     * @param replyBo AutoRemoteTestScdulIdExpenReplyBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 自動遠隔試験要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験要求管理処理に失敗した場合
     */
    private void entryDoMain(DBConnection conn, BusinessComponentContext context,
                    AutoRemoteTestScdulIdExpenReqBO reqBo, AutoRemoteTestScdulIdExpenReplyBO replyBo)
                    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 監視装置情報取得
        EquipStatAutoRemoteTestMonitorEquipInfoGetBO sotiBo = new EquipStatAutoRemoteTestMonitorEquipInfoGetBO();
        EquipStatAutoRemoteTestMonitorEquipInfoGetDAO sotiDao = new EquipStatAutoRemoteTestMonitorEquipInfoGetDAO(
                        reqBo.getUserId());

        sotiBo.setSotiId(reqBo.getSotiId());
        sotiBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

        Iterator sotiIt = sotiDao.select(conn, sotiBo).iterator();
        if (sotiIt.hasNext()) {

            // CWK2-0080 SI4 追加開始
            if (reqBo.isLock()) {
                // ロック指定有の場合
                // 汎用コードマスタ排他取得
                EquipStatMultipurpCodeExclusGetBO paramBO = new EquipStatMultipurpCodeExclusGetBO();
                paramBO.setOpcSbtCd(reqBo.getOpcSbtCd());
                paramBO.setYoukyuSbt(new int[]{YoukyuSbtConstants.REMOTE_CONTROL,
                                       YoukyuSbtConstants.REMOTE_TEST,
                                       YoukyuSbtConstants.OPE_STATE_INFO_COLLECT});
                new EquipStatMultipurpCodeExclusGetDAO(reqBo.getUserId()).select(conn, paramBO);
            }
            // CWK2-0080 SI4 追加終了

            EquipStatAutoRemoteTestMonitorEquipInfoGetBO row = (EquipStatAutoRemoteTestMonitorEquipInfoGetBO) sotiIt
                            .next();

            int chkRet = NullValueConstants.INT_NULL;

            String mode = "";

            // 同一監視装置チェック
            if (sameSotiCheck(conn, reqBo)) {
                mode = MODE_C;
            } else {
                // 競合チェック
                chkRet = cometeCheck(context, reqBo, row);
                if (chkRet != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
                    mode = MODE_B;
                } else {
                    mode = MODE_A;
                }
            }

            if (mode.equals(MODE_A)) {

                // 要求管理IDをシーケンスから取得
                long youkyukId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYUK_ID_SEQ");

                // 要求管理の登録
                insertRequest(conn, reqBo, youkyukId, row);

                // 自動遠隔試験スケジュールの登録
                insertAutoRemSiken(conn, reqBo, changeToErrorCode(chkRet), row);

                // 応答内容の編集
                replyBo.setProcResult(AutoRemoteTestScdulIdExpenReplyBO.PROCRESULT_NORMAL);

            } else if (mode.equals(MODE_B)) {

                // 自動遠隔試験スケジュールの登録
                insertAutoRemSiken(conn, reqBo, changeToErrorCode(chkRet), row);

                // 応答内容の編集
                replyBo.setProcResult(chkRet);

            } else if (mode.equals(MODE_C)) {

                // CWK2-0088MA 追加開始
                // 自動遠隔試験スケジュールの登録
                insertAutoRemSiken(conn, reqBo, ErrorCdConstants.AUTO_REMOTE_TEST, row);
                // CWK2-0088MA 追加終了

                // 応答内容の編集
                replyBo.setProcResult(AutoRemoteTestScdulIdExpenReplyBO.PROCRESULT_AUTO_REMOTE_TEST);

            }

        } else {
            // 応答内容の返却
            replyBo.setProcResult(AutoRemoteTestScdulIdExpenReplyBO.PROCRESULT_INCORRECT);
            EquipStatManageUtil.setInformation(replyBo, this);
            context.put(AutoRemoteTestScdulIdExpenReplyBO.PARAM_KEY, replyBo);
            return;
        }
        // 応答内容の返却
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(AutoRemoteTestScdulIdExpenReplyBO.PARAM_KEY, replyBo);

    }

    /**
     * <p>[概 要] 遠隔試験管理の登録です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo AutoRemoteTestScdulIdExpenReqBOオブジェクト
     * @param errorCd エラーCD
     * @param row EquipStatAutoRemoteTestMonitorEquipInfoGetBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertAutoRemSiken(DBConnection conn, AutoRemoteTestScdulIdExpenReqBO reqBo, String errorCd,
                    EquipStatAutoRemoteTestMonitorEquipInfoGetBO row) throws SQLException {

        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = EquipStatManageConstants.FUNCTION_ID;
        }

        insert.clear();
        insert.stringColumn("A_AUTO_REM_ID").setValue(reqBo.getAutoRemId());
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
        insert.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());
        insert.longColumn("A_SISNKAI_RID").setValue(row.getSisnkaiRid());
        insert.timestampColumn("A_KIDO_MDT").setValue(reqBo.getKidoMdt());
        insert.intColumn("A_SKNJIS_CD").setValue(SknJisCdConstants.REQ_ON);
        insert.intColumn("A_SINDANUM_FLG").setValue(SindanUmFlgConstants.FLAG_OFF);
        insert.stringColumn("A_ERROR_CD").setValue(errorCd);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
        SimpleSQLExecuter.insert(conn, "E_AUTO_REMSIKEN", insert, hint);
    }

    /**
     * <p>[概 要] 要求管理の登録です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo AutoRemoteTestScdulIdExpenReqBOオブジェクト
     * @param youkyukId 要求管理ID
     * @param row EquipStatAutoRemoteTestMonitorEquipInfoGetBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertRequest(DBConnection conn, AutoRemoteTestScdulIdExpenReqBO reqBo, long youkyukId,
                    EquipStatAutoRemoteTestMonitorEquipInfoGetBO row) throws SQLException {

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
        insBo.setUserId(EquipStatReqManageEntryBO.DEFAULT_USERID);
        insBo.setTermId(EquipStatReqManageEntryBO.DEFAULT_TERMID);
        insBo.setIpAddress(reqBo.getSenderIpAddress());
        insBo.setGamenId(EquipStatManageConstants.GAMENID);
        insBo.setSessionId(EquipStatReqManageEntryBO.DEFAULT_SESSIONID);
        insBo.setHwebFlg(HWebFlgConstants.FLAG_OFF);
        insBo.setBillId(row.getBillId());
        insBo.setXferId(row.getXferId());
        insBo.setSotiId(reqBo.getSotiId());
        insBo.setEnsknId(EquipStatReqManageEntryBO.DEFAULT_ENSKNID);
        insBo.setAutoRemId(reqBo.getAutoRemId());
        insBo.setUntngId(EquipStatReqManageEntryBO.DEFAULT_UNTNGID);
        insBo.setOndgId(EquipStatReqManageEntryBO.DEFAULT_ONDGID);
        insBo.setTeikanKid(EquipStatReqManageEntryBO.DEFAULT_TEIKANKID);
        insBo.setEnsknId(EquipStatReqManageEntryBO.DEFAULT_ENSKNID);
        insBo.setYoukyuId(EquipStatReqManageEntryBO.DEFAULT_YOUKYUID);
        insBo.setRecUpdateId(recUpdateId);
        insDao.insert(conn, insBo);
    }

    /**
     * <p>[概 要] 競合チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param reqBo AutoRemoteTestScdulIdExpenReqBOオブジェクト
     * @param row EquipStatAutoRemoteTestMonitorEquipInfoGetBOオブジェクト
     * @return チェック結果
     * @throws BusinessComponentException 自動遠隔試験要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験要求管理処理に失敗した場合
     */
    private int cometeCheck(BusinessComponentContext context, AutoRemoteTestScdulIdExpenReqBO reqBo,
                    EquipStatAutoRemoteTestMonitorEquipInfoGetBO row) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        EquipStatCompeteCheckBO chkBo = new EquipStatCompeteCheckBO(reqBo);

        chkBo.setReqContents(EquipStatCompeteCheckBO.REQCONTENTS_AUTOREMOTE_REQ);
        chkBo.setSotiId(reqBo.getSotiId());
        chkBo.setXferId(row.getXferId());
        chkBo.setExclFlg(row.getExclFlg() == ExClFlgConstants.FLAG_ON);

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
     * @param reqBo AutoRemoteTestScdulIdExpenReqBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean sameSotiCheck(DBConnection conn, AutoRemoteTestScdulIdExpenReqBO reqBo) throws SQLException {

        EquipStatReqManageCountGetBO requestBo = new EquipStatReqManageCountGetBO();
        EquipStatReqManageCountGetDAO requestDao = new EquipStatReqManageCountGetDAO(reqBo.getUserId());

        requestBo.setSotiId(reqBo.getSotiId());
        requestBo.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);

        Iterator requestIt = requestDao.select(conn, requestBo).iterator();
        if (requestIt.hasNext()) {
            EquipStatReqManageCountGetBO row = (EquipStatReqManageCountGetBO) requestIt.next();
            if (row.getCount() > 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 処理種別が削除時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param reqBo AutoRemoteTestScdulIdDeleteReqBOオブジェクト
     * @param replyBo AutoRemoteTestScdulIdDeleteReplyBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteDoMain(DBConnection conn, BusinessComponentContext context,
                    AutoRemoteTestScdulIdDeleteReqBO reqBo, AutoRemoteTestScdulIdDeleteReplyBO replyBo)
                    throws SQLException {

        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        // 要求管理取得
        Iterator requestIt = selectRequest(conn, reqBo);
        if (requestIt.hasNext()) {
            long youkyukId = ((BigDecimal) ((HashMap) requestIt.next()).get("A_YOUKYUK_ID")).longValue();

            // 応答内容の編集
            replyBo.setProcResult(AutoRemoteTestScdulIdDeleteReplyBO.PROCRESULT_NORMAL);

            // 要求管理削除
            where.clear();
            where.longColumn("A_YOUKYUK_ID").equal(youkyukId);
            SimpleSQLExecuter.delete(conn, "E_REQUEST", where, hint);

        } else {
            // 応答内容の編集
            replyBo.setProcResult(AutoRemoteTestScdulIdDeleteReplyBO.PROCRESULT_INCORRECT);

        }
        // 応答内容の返却
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(AutoRemoteTestScdulIdDeleteReplyBO.PARAM_KEY, replyBo);

    }

    /**
     * <p>[概 要] 要求管理取得です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo AutoRemoteTestScdulIdDeleteReqBOオブジェクト
     * @return Iteratorオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator selectRequest(DBConnection conn, AutoRemoteTestScdulIdDeleteReqBO reqBo) throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setAccessPath("INDEX(E_REQUEST E_REQUEST_N1)");
        hint.setComment(HINT_SEL);

        select.column("A_YOUKYUK_ID");
        where.stringColumn("A_AUTO_REM_ID").equal(reqBo.getAutoRemId());
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);

        Collection requestRet = SimpleSQLExecuter.select(conn, "E_REQUEST", select, where, order, hint);
        return requestRet.iterator();
    }

    /**
     * <p>[概 要] 競合チェック結果をエラーCDに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comete 競合チェック結果
     * @return エラーCD
     */
    private String changeToErrorCode(int comete) {

        if (comete == EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ErrorCdConstants.NORMAL;
        }
        if (comete == EquipStatCompeteCheckBO.PROCRESULT_DI_UDGEN) {
            return ErrorCdConstants.DI_GENERATE;
        }
        if (comete == EquipStatCompeteCheckBO.PROCRESULT_OPE_STAT_INFO_GET) {
            return ErrorCdConstants.STATE_GET;
        }
        if (comete == EquipStatCompeteCheckBO.PROCRESULT_MANUAL_REMOTE_TEST) {
            return ErrorCdConstants.MANU_REMOTE_TEST;
        }
        if (comete == EquipStatCompeteCheckBO.PROCRESULT_HAND_TEST) {
            return ErrorCdConstants.LOCAL_TEST;
        }
        if (comete == EquipStatCompeteCheckBO.PROCRESULT_AUTO_REMOTE_TEST) {
            return ErrorCdConstants.AUTO_REMOTE_TEST;
        }
        if (comete == EquipStatCompeteCheckBO.PROCRESULT_REMOTE_CTRL) {
            return ErrorCdConstants.REMOTE_CTRL;
        }
        if (comete == EquipStatCompeteCheckBO.PROCRESULT_RE_TEST) {
            return ErrorCdConstants.RE_TEST;
        }
        return null;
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

}

/*
 * $Log: AutoRemoteTestReqManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
