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
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SindanUmFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;

/**
 * <p>[概 要] 遠隔試験要求管理処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 遠隔試験要求管理処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/17 CWK2-0079 SI4 対応。
 *            2006/4/13 CWK2-0097 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/3/17 藤本 薫 CWK2-0079 SI4 バグ修正
 * @author 2006/4/13 藤本 薫 CWK2-0097 SI4 バグ修正
 */
final class RemoteTestReqManageBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestReqManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "遠隔試験要求管理処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestReqManageBC";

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
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteTestReqManageBC(BusinessComponentContext context) {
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
     * <p>[概 要] 遠隔試験要求管理処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 遠隔試験要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔試験要求管理処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractEquipStatManageBO req = (AbstractEquipStatManageBO) context.get(AbstractEquipStatManageBO.PARAM_KEY);

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            if (req.getProcSbt() == AbstractEquipStatManageBO.PROCSBT_ENTRY) {
                // 登録
                RemoteTestManageIdExpenReqBO reqBo = (RemoteTestManageIdExpenReqBO) req;
                RemoteTestManageIdExpenReplyBO replyBo = new RemoteTestManageIdExpenReplyBO(reqBo);

                entryDoMain(conn, context, reqBo, replyBo);

            } else if (req.getProcSbt() == AbstractEquipStatManageBO.PROCSBT_DELETE) {
                // 削除
                RemoteTestManageIdDeleteReqBO reqBo = (RemoteTestManageIdDeleteReqBO) req;
                RemoteTestManageIdDeleteReplyBO replyBo = new RemoteTestManageIdDeleteReplyBO(reqBo);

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
     * @param reqBo RemoteTestManageIdExpenReqBOオブジェクト
     * @param replyBo RemoteTestManageIdExpenReplyBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 遠隔試験要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔試験要求管理処理に失敗した場合
     */
    private void entryDoMain(DBConnection conn, BusinessComponentContext context, RemoteTestManageIdExpenReqBO reqBo,
                    RemoteTestManageIdExpenReplyBO replyBo) throws SQLException, BusinessComponentException,
                    EscapeBusinessComponentException {

        long ensknId = NullValueConstants.LONG_NULL;
        long youkyukId = NullValueConstants.LONG_NULL;
        // 監視装置情報取得
        EquipStatRemoteTestMonitorEquipInfoGetBO sotiBo = new EquipStatRemoteTestMonitorEquipInfoGetBO();
        EquipStatRemoteTestMonitorEquipInfoGetDAO sotiDao = new EquipStatRemoteTestMonitorEquipInfoGetDAO(
                        reqBo.getUserId());

        sotiBo.setSotiId(reqBo.getSotiId());
        sotiBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        sotiBo.setShoriNo(reqBo.getShoriNo());
        sotiBo.setUsKbn(UsKbnConstants.STATE_INFO);

        Iterator sotiIt = sotiDao.select(conn, sotiBo).iterator();
        if (sotiIt.hasNext()) {

            // CWK2-0079 SI4 追加開始
            // 排他制御有無取得
            int[] youkyuSbt;
            if (selectExclusCtrlExist(conn, reqBo)) {
                // 排他制御有りの場合
                youkyuSbt = new int[]{YoukyuSbtConstants.REMOTE_CONTROL,
                                       YoukyuSbtConstants.REMOTE_TEST,
                                       YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST,
                                       YoukyuSbtConstants.OPE_STATE_INFO_COLLECT};
            } else {
                // 排他制御無しの場合
                youkyuSbt = new int[]{YoukyuSbtConstants.REMOTE_CONTROL,
                                       YoukyuSbtConstants.REMOTE_TEST,
                                       YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST};
            }

            // 汎用コードマスタ排他取得
            EquipStatMultipurpCodeExclusGetBO paramBO = new EquipStatMultipurpCodeExclusGetBO();
            paramBO.setOpcSbtCd(reqBo.getOpcSbtCd());
            paramBO.setYoukyuSbt(youkyuSbt);
            new EquipStatMultipurpCodeExclusGetDAO(reqBo.getUserId()).select(conn, paramBO);
            // CWK2-0079 SI4 追加終了

            EquipStatRemoteTestMonitorEquipInfoGetBO row = (EquipStatRemoteTestMonitorEquipInfoGetBO) sotiIt.next();

            int chkRet = NullValueConstants.INT_NULL;

            String mode = "";

            // 同一監視装置チェック
            if (sameSotiCheck(conn, reqBo)) {
                mode = MODE_D;
            } else {
                // 同一IDチェック
                SameIdCheckParam param = new SameIdCheckParam();
                sameIdCheck(conn, reqBo, param);
                ensknId = param.getEnsknId();
                youkyukId = param.getYoukyukId();

                if (param.getResult()) {
                    // CWK2-0097 SI4 修正開始
                    // mode = MODE_A;
                    // 競合チェック
                    chkRet = cometeCheck(context, reqBo, row);
                    if (chkRet != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
                        mode = MODE_C;
                    } else {
                        mode = MODE_A;
                    }
                    // CWK2-0097 SI4 修正終了
                } else {
                    // 競合チェック
                    chkRet = cometeCheck(context, reqBo, row);
                    if (chkRet != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
                        mode = MODE_C;
                    } else {
                        mode = MODE_B;
                    }
                }
            }

            if (mode.equals(MODE_A)) {

                // 遠隔試験管理IDをシーケンスから取得
                ensknId = OracleSequenceGenerator.nextLongValue(conn, "A_ENSKN_ID_SEQ");

                // 要求管理の削除
                deleteRequest(conn, youkyukId);

                // 要求管理IDをシーケンスから取得
                youkyukId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYUK_ID_SEQ");

                // 要求管理の登録
                insertRequest(conn, reqBo, youkyukId, ensknId, row);

                // 遠隔試験管理の登録
                insertRemSiken(conn, reqBo, ensknId, ErrorCdConstants.NORMAL, row);

                // 応答内容の編集
                replyBo.setEnsknId(ensknId);
                replyBo.setProcResult(RemoteTestManageIdExpenReplyBO.PROCRESULT_NORMAL);

            } else if (mode.equals(MODE_B)) {

                // 遠隔試験管理IDをシーケンスから取得
                ensknId = OracleSequenceGenerator.nextLongValue(conn, "A_ENSKN_ID_SEQ");

                // 要求管理IDをシーケンスから取得
                youkyukId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYUK_ID_SEQ");

                // 要求管理の登録
                insertRequest(conn, reqBo, youkyukId, ensknId, row);

                // 遠隔試験管理の登録
                insertRemSiken(conn, reqBo, ensknId, changeToErrorCode(chkRet), row);

                // 応答内容の編集
                replyBo.setEnsknId(ensknId);
                replyBo.setProcResult(RemoteTestManageIdExpenReplyBO.PROCRESULT_NORMAL);

            } else if (mode.equals(MODE_C)) {

                // 遠隔試験管理IDをシーケンスから取得
                ensknId = OracleSequenceGenerator.nextLongValue(conn, "A_ENSKN_ID_SEQ");

                // 遠隔試験管理の登録
                insertRemSiken(conn, reqBo, ensknId, changeToErrorCode(chkRet), row);

                // 応答内容の編集
                replyBo.setEnsknId(ensknId);
                replyBo.setProcResult(chkRet);

            } else if (mode.equals(MODE_D)) {

                chkRet = RemoteTestManageIdExpenReplyBO.PROCRESULT_MANUAL_REMOTE_TEST;

                // 遠隔試験管理IDをシーケンスから取得
                ensknId = OracleSequenceGenerator.nextLongValue(conn, "A_ENSKN_ID_SEQ");

                // 遠隔試験管理の登録
                insertRemSiken(conn, reqBo, ensknId, changeToErrorCode(chkRet), row);

                // 応答内容の編集
                replyBo.setEnsknId(ensknId);
                replyBo.setProcResult(chkRet);

            }

        } else {
            // 応答内容の返却
            replyBo.setProcResult(RemoteTestManageIdExpenReplyBO.PROCRESULT_INCORRECT);
            EquipStatManageUtil.setInformation(replyBo, this);
            context.put(RemoteTestManageIdExpenReplyBO.PARAM_KEY, replyBo);
            return;
        }
        // 応答内容の返却
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(RemoteTestManageIdExpenReplyBO.PARAM_KEY, replyBo);

    }

    /**
     * <p>[概 要] 遠隔試験管理の登録です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteTestManageIdExpenReqBOオブジェクト
     * @param ensknId 遠隔試験管理ID
     * @param errorCd エラーCD
     * @param row EquipStatRemoteTestMonitorEquipInfoGetBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertRemSiken(DBConnection conn, RemoteTestManageIdExpenReqBO reqBo, long ensknId, String errorCd,
                    EquipStatRemoteTestMonitorEquipInfoGetBO row) throws SQLException {

        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = EquipStatManageConstants.FUNCTION_ID;
        }
        // CWK2-0079 SI4 修正行
        // int sknJisCd = (errorCd == ErrorCdConstants.NORMAL) ? SknJisCdConstants.REQ_ON : SknJisCdConstants.END;
        int sknJisCd = (ErrorCdConstants.NORMAL.equals(errorCd)) ? SknJisCdConstants.REQ_ON : SknJisCdConstants.END;

        insert.clear();
        insert.longColumn("A_ENSKN_ID").setValue(ensknId);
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
        insert.stringColumn("A_SHORI_NO").setValue(reqBo.getShoriNo());
        insert.stringColumn("A_SKNKOMOKU_NM").setValue(row.getSknkomokuNm());
        insert.timestampColumn("A_JIKKOU_DT").setSysdate();
        insert.intColumn("A_SKNJIS_CD").setValue(sknJisCd);
        insert.stringColumn("A_ERROR_CD").setValue(errorCd);
        insert.intColumn("A_SINDANUM_FLG").setValue(SindanUmFlgConstants.FLAG_OFF);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
        SimpleSQLExecuter.insert(conn, "E_REMSIKEN", insert, hint);
    }

    /**
     * <p>[概 要] 要求管理の登録です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteTestManageIdExpenReqBOオブジェクト
     * @param youkyukId 要求管理ID
     * @param ensknId 遠隔試験管理ID
     * @param row EquipStatRemoteTestMonitorEquipInfoGetBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertRequest(DBConnection conn, RemoteTestManageIdExpenReqBO reqBo, long youkyukId, long ensknId,
                    EquipStatRemoteTestMonitorEquipInfoGetBO row) throws SQLException {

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
        insBo.setEnkseId(EquipStatReqManageEntryBO.DEFAULT_ENKSEID);
        insBo.setAutoRemId(EquipStatReqManageEntryBO.DEFAULT_AUTOREMID);
        insBo.setUntngId(EquipStatReqManageEntryBO.DEFAULT_UNTNGID);
        insBo.setOndgId(EquipStatReqManageEntryBO.DEFAULT_ONDGID);
        insBo.setTeikanKid(EquipStatReqManageEntryBO.DEFAULT_TEIKANKID);
        insBo.setEnsknId(ensknId);
        insBo.setYoukyuId(EquipStatReqManageEntryBO.DEFAULT_YOUKYUID);
        insBo.setRecUpdateId(recUpdateId);
        insDao.insert(conn, insBo);
    }

    /**
     * <p>[概 要] 競合チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param reqBo RemoteTestManageIdExpenReqBOオブジェクト
     * @param row EquipStatRemoteTestMonitorEquipInfoGetBOオブジェクト
     * @return チェック結果
     * @throws BusinessComponentException 遠隔試験要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔試験要求管理処理に失敗した場合
     */
    private int cometeCheck(BusinessComponentContext context, RemoteTestManageIdExpenReqBO reqBo,
                    EquipStatRemoteTestMonitorEquipInfoGetBO row) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        EquipStatCompeteCheckBO chkBo = new EquipStatCompeteCheckBO(reqBo);

        chkBo.setReqContents(EquipStatCompeteCheckBO.REQCONTENTS_MANUALREMOTE_REQ);
        chkBo.setSotiId(reqBo.getSotiId());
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
     * @param reqBo RemoteTestManageIdExpenReqBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean sameSotiCheck(DBConnection conn, RemoteTestManageIdExpenReqBO reqBo) throws SQLException {

        EquipStatReqManageGetHwebBO requestBo = new EquipStatReqManageGetHwebBO();
        EquipStatReqManageGetHwebDAO requestDao = new EquipStatReqManageGetHwebDAO(reqBo
                        .getUserId());

        requestBo.setSotiId(reqBo.getSotiId());
        requestBo.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);
        requestBo.setSessionId(reqBo.getSessionId());
        requestBo.setGamenId(reqBo.getGamenId());

        Collection requestRet = requestDao.select(conn, requestBo);
        if (requestRet.size() > 0) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 同一IDチェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteTestManageIdExpenReqBOオブジェクト
     * @param param SameIdCheckParamオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void sameIdCheck(DBConnection conn, RemoteTestManageIdExpenReqBO reqBo, SameIdCheckParam param)
                    throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.column("A_ENSKN_ID");
        select.column("A_YOUKYUK_ID");
        where.stringColumn("A_SOTI_ID").equal(reqBo.getSotiId());
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_TEST);
        where.stringColumn("A_SESSION_ID").equal(reqBo.getSessionId());
        where.stringColumn("A_GAMEN_ID").equal(reqBo.getGamenId());

        Collection requestRet = SimpleSQLExecuter.select(conn, "E_REQUEST", select, where, order, hint);
        if (requestRet.size() > 0) {
            param.setResult(true);
            HashMap requestHash = (HashMap) requestRet.iterator().next();
            param.setEnsknId(SimpleSQLExecuterUtil.getLongNull(requestHash.get("A_ENSKN_ID")));
            param.setYoukyukId(SimpleSQLExecuterUtil.getLongNull(requestHash.get("A_YOUKYUK_ID")));
            return;
        }
        param.setResult(false);
    }

    /**
     * <p>[概 要] 排他制御有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0079 SI4 修正により追加。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo 遠隔試験管理ID払出要求電文
     * @return 排他制御有りの場合はtrue、排他制御無しの場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean selectExclusCtrlExist(DBConnection conn, RemoteTestManageIdExpenReqBO reqBo) throws SQLException {

        EquipStatExclusCtrlExistGetBO exclBo = new EquipStatExclusCtrlExistGetBO();
        EquipStatExclusCtrlExistGetDAO exclDao = new EquipStatExclusCtrlExistGetDAO(reqBo.getUserId());

        exclBo.setSotiId(reqBo.getSotiId());
        exclBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

        Collection exclRet = exclDao.select(conn, exclBo);
        Iterator exclIt = exclRet.iterator();
        if (exclIt.hasNext()) {
            EquipStatExclusCtrlExistGetBO row = (EquipStatExclusCtrlExistGetBO) exclIt.next();
            if (row.getExclFlg() == ExClFlgConstants.FLAG_ON) {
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
     * @param reqBo RemoteTestManageIdDeleteReqBOオブジェクト
     * @param replyBo RemoteTestManageIdDeleteReplyBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteDoMain(DBConnection conn, BusinessComponentContext context,
                    RemoteTestManageIdDeleteReqBO reqBo, RemoteTestManageIdDeleteReplyBO replyBo) throws SQLException {

        // 要求管理取得
        Iterator requestIt = selectRequest(conn, reqBo);
        if (requestIt.hasNext()) {

            long youkyukId = ((BigDecimal) ((HashMap) requestIt.next()).get("A_YOUKYUK_ID")).longValue();

            // 応答内容の編集
            replyBo.setProcResult(RemoteTestManageIdDeleteReplyBO.PROCRESULT_NORMAL);

            // 要求管理削除
            deleteRequest(conn, youkyukId);

        } else {

            // 応答内容の編集
            replyBo.setProcResult(RemoteTestManageIdDeleteReplyBO.PROCRESULT_INCORRECT);

        }
        // 応答内容の返却
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(RemoteTestManageIdDeleteReplyBO.PARAM_KEY, replyBo);

    }

    /**
     * <p>[概 要] 要求管理取得です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RemoteTestManageIdDeleteReqBOオブジェクト
     * @return Iteratorオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator selectRequest(DBConnection conn, RemoteTestManageIdDeleteReqBO reqBo) throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.column("A_YOUKYUK_ID");
        where.longColumn("A_ENSKN_ID").equal(reqBo.getEnsknId());
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_TEST);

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
        return null;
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
        private final String rcsid = "$Id: RemoteTestReqManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * 遠隔試験管理IDです。
         */
        private long ensknId = NullValueConstants.LONG_NULL;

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
         * <p>[概 要] 遠隔試験管理IDを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 遠隔試験管理ID
         */
        public long getEnsknId() {
            return ensknId;
        }

        /**
         * <p>[概 要] 遠隔試験管理IDを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEnsknId 遠隔試験管理ID
         */
        public void setEnsknId(long newEnsknId) {
            ensknId = newEnsknId;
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
            sb.append("ensknId = ");
            sb.append(ensknId);
            sb.append(", youkyukId = ");
            sb.append(youkyukId);
            sb.append(", result = ");
            sb.append(result);

            return sb.toString();
        }
    }
}

/*
 * $Log: RemoteTestReqManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
