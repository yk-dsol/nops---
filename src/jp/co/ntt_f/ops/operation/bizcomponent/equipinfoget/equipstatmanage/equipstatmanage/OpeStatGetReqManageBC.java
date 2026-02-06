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
import jp.co.ntt_f.ops.common.constants.ExClFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;

/**
 * <p>[概 要] 運転状態取得要求管理処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 運転状態取得要求管理処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/16 CWK2-0077 SI4 対応。
 *            2006/4/11 CWK2-0011 SP 対応。</p>
 *            2012/04/02 II-V1-5-3 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/3/16 山中 泉 CWK2-0077 SI4 バグ修正
 * @author 2006/4/11 野崎 啓史 CWK2-0011 SP 機能改善
 * @author 2012/04/02 京谷 和浩 II-V1-5-3 変更
 */
final class OpeStatGetReqManageBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGetReqManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "運転状態取得要求管理処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "OpeStatGetReqManageBC";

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
     * ORA-02292 「ORA-02292 整合性制約違反」のエラーコード値を示します。
     */
    public static final int ORA_02292 = 2292;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeStatGetReqManageBC(BusinessComponentContext context) {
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
     * <p>[概 要] 運転状態取得要求管理処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 運転状態取得要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 運転状態取得要求管理処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractEquipStatManageBO req = (AbstractEquipStatManageBO) context.get(AbstractEquipStatManageBO.PARAM_KEY);

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            if (req.getProcSbt() == AbstractEquipStatManageBO.PROCSBT_ENTRY) {
                // 登録
                OpeStatGroupIdExpenReqBO reqBo = (OpeStatGroupIdExpenReqBO) req;
                OpeStatGroupIdExpenReplyBO replyBo = new OpeStatGroupIdExpenReplyBO(reqBo);

                entryDoMain(conn, context, reqBo, replyBo);

            } else {
                // 削除
                OpeStatGroupIdDeleteReqBO reqBo = (OpeStatGroupIdDeleteReqBO) req;
                OpeStatGroupIdDeleteReplyBO replyBo = new OpeStatGroupIdDeleteReplyBO(reqBo);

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
     * @param reqBo 運転状態グループID払出要求電文オブジェクト
     * @param replyBo 運転状態グループID払出応答電文オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 運転状態取得要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 運転状態取得要求管理処理に失敗した場合
     */
    private void entryDoMain(DBConnection conn, BusinessComponentContext context, OpeStatGroupIdExpenReqBO reqBo,
                    OpeStatGroupIdExpenReplyBO replyBo) throws SQLException, BusinessComponentException,
                    EscapeBusinessComponentException {

        // 監視装置を取得
        Collection sotiRet = selectSoti(conn, reqBo);

        // 該当データ無し
        if (sotiRet.size() == 0) {
            // 応答内容の返却
            replyBo.setProcResult(OpeStatGroupIdExpenReplyBO.PROCRESULT_INCORRECT);
            EquipStatManageUtil.setInformation(replyBo, this);
            context.put(OpeStatGroupIdExpenReplyBO.PARAM_KEY, replyBo);
            return;
        }

        // CWK2-0077 SI4 修正開始
        // ロック指定有の場合
        if (reqBo.getLockFlg()) {

            // 排他制御有無取得
            boolean exclusCtrlExist = selectExclusCtrlExist(conn, reqBo);

            // 汎用コードマスタをレコードロック
            EquipStatMultipurpCodeExclusGetDAO lockDao =
                new EquipStatMultipurpCodeExclusGetDAO(reqBo.getUserId());
            EquipStatMultipurpCodeExclusGetBO param = new EquipStatMultipurpCodeExclusGetBO();
            param.setOpcSbtCd(reqBo.getOpcSbtCd());
            // 要求種別ＣＤをセット
            if (exclusCtrlExist) {
                int[] youkyuSbt = new int[3];
                youkyuSbt[0] = YoukyuSbtConstants.OPE_STATE_INFO_COLLECT;
                youkyuSbt[1] = YoukyuSbtConstants.REMOTE_TEST;
                youkyuSbt[2] = YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST;
                param.setYoukyuSbt(youkyuSbt);
            } else {
                int[] youkyuSbt = new int[1];
                youkyuSbt[0] = YoukyuSbtConstants.OPE_STATE_INFO_COLLECT;
                param.setYoukyuSbt(youkyuSbt);
            }
            lockDao.select(conn, param);

        }
        // CWK2-0077 SI4 修正終了

        // CWK2-0011 SP 追加開始
        // 同時実行要求数チェック処理結果格納フィールド
        int chkResult = NullValueConstants.INT_NULL;

        // 同時実行上限チェック
        if (reqBo.isLimitCheckFlg()) {

            // 同時実行要求数チェック
            SimExeReqCheckBO chkBo = new SimExeReqCheckBO();
            chkBo.setOpcSbtCd(reqBo.getOpcSbtCd());
            chkBo.setYoukyuSbt(reqBo.getYoukyuSbt());
            chkBo.setHwebFlg(reqBo.getHwebFlg());
            chkBo.setSotiId(reqBo.getSotiId());
            chkBo.setYoukyupId(reqBo.getYokyupId());
            context.put(SimExeReqCheckBO.PARAM_KEY, chkBo);
            new SimExeReqCheckBC(context).action();
            chkResult = chkBo.getChkResult();

            // 処理結果が ["正常"以外]
            if (chkResult != SimExeReqCheckBO.PROCRESULT_NORMAL) {

                // 運転グループID払出応答内容に同時実行数チェック応答の処理結果を設定して返却する
                replyBo.setProcResult(chkResult);
                EquipStatManageUtil.setInformation(replyBo, this);
                context.put(OpeStatGroupIdExpenReplyBO.PARAM_KEY, replyBo);

                // 処理終了
                return;
            }
        }
        // CWK2-0011 SP 追加終了

        String billId = null;
        String xferId = null;
        Iterator sotiIt = sotiRet.iterator();
        if (sotiIt.hasNext()) {
            HashMap data = (HashMap) sotiIt.next();
            billId = ((String) data.get("A_BILL_ID"));
            xferId = ((String) data.get("A_XFER_ID"));
        }

        int chkRet = NullValueConstants.INT_NULL;

        String mode = "";
        SameSotiCheckParam param = new SameSotiCheckParam();
        sameSotiCheck(conn, reqBo, param);
        if (param.getResult()) {
            mode = MODE_C;
        } else {
            if (!selectExclusCtrlExist(conn, reqBo)) {
                mode = MODE_A;
            } else {
                // 競合チェック
                chkRet = cometeCheck(context, reqBo);
                if (chkRet == EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
                    mode = MODE_A;
                } else {
                    mode = MODE_B;
                }
            }
        }

        if (mode.equals(MODE_A)) {

            // 要求管理IDをシーケンスから取得
            long youkyukId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYUK_ID_SEQ");

            // 運転状態グループIDをシーケンスから取得
            long untngId = OracleSequenceGenerator.nextLongValue(conn, "A_UNTNG_ID_SEQ");

            // 要求管理の追加
            insertRequest(conn, reqBo, youkyukId, untngId, billId, xferId, NullValueConstants.INT_NULL);

            // 運転状態グループの追加
            insertUntengroup(conn, reqBo, untngId);

            // 応答内容の編集
            replyBo.setProcResult(OpeStatGroupIdExpenReplyBO.PROCRESULT_NORMAL);
            replyBo.setUntngId(untngId);
            replyBo.setYoukyukId(youkyukId);

        } else if (mode.equals(MODE_B)) {

            // 応答内容の編集
            replyBo.setProcResult(chkRet);
            EquipStatManageUtil.setInformation(replyBo, this);
            context.put(OpeStatGroupIdExpenReplyBO.PARAM_KEY, replyBo);

        } else {

            // 要求管理IDをシーケンスから取得
            long youkyukId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYUK_ID_SEQ");

            // 運転状態グループIDを取得
            long untngId = param.getUntngId();

            // 要求管理の追加
            insertRequest(conn, reqBo, youkyukId, untngId, billId, xferId, JyotaiSbtFlgConstants.MID);

            // 応答内容の編集
            replyBo.setProcResult(OpeStatGroupIdExpenReplyBO.PROCRESULT_DEMANDING);
            replyBo.setUntngId(untngId);
            replyBo.setYoukyukId(youkyukId);
        }
        // 応答内容の返却
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(OpeStatGroupIdExpenReplyBO.PARAM_KEY, replyBo);

    }

    /**
     * <p>[概 要] 監視装置取得です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo 運転状態グループID払出要求電文オブジェクト
     * @return Collectionオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Collection selectSoti(DBConnection conn, OpeStatGroupIdExpenReqBO reqBo) throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.column("A_XFER_ID");
        select.column("A_BILL_ID");
        where.stringColumn("A_SOTI_ID").equal(reqBo.getSotiId());
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        return SimpleSQLExecuter.select(conn, "E_SOTI", select, where, order, hint);
    }

    /**
     * <p>[概 要] 同一監視装置チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo 運転状態グループID払出要求電文オブジェクト
     * @param param SameSotiCheckParamオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void sameSotiCheck(DBConnection conn, OpeStatGroupIdExpenReqBO reqBo, SameSotiCheckParam param)
                    throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        // 運転グループ取得
        select.column("A_UNTNG_ID");
        where.stringColumn("A_SOTI_ID").equal(reqBo.getSotiId());
        where.stringColumn("A_SHORI_NO").equal(reqBo.getShoriNo());

        Collection untengroupRet = SimpleSQLExecuter.select(conn, "E_UNTENGROUP", select, where, order, hint);
        if (untengroupRet.size() > 0) {
            param.setResult(true);
            Iterator untengroupIt = untengroupRet.iterator();
            param.setUntngId(((BigDecimal) ((HashMap) untengroupIt.next()).get("A_UNTNG_ID")).longValue());
            return;
        }
        param.setResult(false);
    }

    /**
     * <p>[概 要] 排他制御有無取得です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo 運転状態グループID払出要求電文オブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean selectExclusCtrlExist(DBConnection conn, OpeStatGroupIdExpenReqBO reqBo) throws SQLException {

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
     * <p>[概 要] 競合チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param reqBo 運転状態グループID払出要求電文オブジェクト
     * @return チェック結果
     * @throws BusinessComponentException 運転状態取得要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 運転状態取得要求管理処理に失敗した場合
     */
    private int cometeCheck(BusinessComponentContext context, OpeStatGroupIdExpenReqBO reqBo)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        EquipStatCompeteCheckBO chkBo = new EquipStatCompeteCheckBO(reqBo);

        chkBo.setReqContents(EquipStatCompeteCheckBO.REQCONTENTS_OPESTAT_REQ);
        chkBo.setSotiId(reqBo.getSotiId());
        chkBo.setExclFlg(true);

        EquipStatManageUtil.setInformation(chkBo, this);
        context.put(EquipStatCompeteCheckBO.PARAM_KEY, chkBo);
        EquipStatCompeteCheckBC chkBc = new EquipStatCompeteCheckBC(context);
        chkBc.action();

        return ((EquipStatCompeteCheckBO) context.get(EquipStatCompeteCheckBO.PARAM_KEY)).getProcResult();
    }

    /**
     * <p>[概 要] 要求管理の登録です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo 運転状態グループID払出要求電文オブジェクト
     * @param youkyukId 要求管理ID
     * @param untngId 運転状態グループID
     * @param billId ビルID
     * @param jyotaisbtFlg 状態種別フラグ
     * @param xferId 情報転送装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertRequest(DBConnection conn, OpeStatGroupIdExpenReqBO reqBo, long youkyukId, long untngId,
                    String billId, String xferId, int jyotaisbtFlg) throws SQLException {

        EquipStatReqManageEntryBO insBo = new EquipStatReqManageEntryBO();
        EquipStatReqManageEntryDAO insDao = new EquipStatReqManageEntryDAO(reqBo.getUserId());

        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = EquipStatManageConstants.FUNCTION_ID;
        }

        insBo.setYoukyukId(youkyukId);
        insBo.setYokyupId(reqBo.getYokyupId());
        insBo.setYoukyuSbt(reqBo.getYoukyuSbt());
        insBo.setJyotaisbtFlg(jyotaisbtFlg);
        insBo.setUserId(recUpdateId);
        insBo.setTermId(reqBo.getTermId());
        insBo.setIpAddress(reqBo.getSenderIpAddress());
        insBo.setGamenId(reqBo.getGamenId());
        insBo.setSessionId(reqBo.getSessionId());
        insBo.setHwebFlg(reqBo.getHwebFlg());
        insBo.setBillId(billId);
        insBo.setXferId(xferId);
        insBo.setSotiId(reqBo.getSotiId());
        insBo.setEnkseId(EquipStatReqManageEntryBO.DEFAULT_ENKSEID);
        insBo.setAutoRemId(EquipStatReqManageEntryBO.DEFAULT_AUTOREMID);
        insBo.setUntngId(untngId);
        insBo.setOndgId(EquipStatReqManageEntryBO.DEFAULT_ONDGID);
        insBo.setTeikanKid(EquipStatReqManageEntryBO.DEFAULT_TEIKANKID);
        insBo.setEnsknId(EquipStatReqManageEntryBO.DEFAULT_ENSKNID);
        insBo.setYoukyuId(EquipStatReqManageEntryBO.DEFAULT_YOUKYUID);
        insBo.setRecUpdateId(recUpdateId);
        insDao.insert(conn, insBo);
    }

    /**
     * <p>[概 要] 運転状態グループの追加です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo DBConnectionオブジェクト
     * @param untngId 運転状態グループID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertUntengroup(DBConnection conn, OpeStatGroupIdExpenReqBO reqBo, long untngId) throws SQLException {

        InsertClause insert = new InsertClause();
        HintClause hintIns = new HintClause();
        hintIns.setComment(HINT_INS);

        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = EquipStatManageConstants.FUNCTION_ID;
        }

        insert.longColumn("A_UNTNG_ID").setValue(untngId);
        insert.stringColumn("A_SOTI_ID").setValue(reqBo.getSotiId());
        insert.stringColumn("A_SHORI_NO").setValue(reqBo.getShoriNo());
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);

        SimpleSQLExecuter.insert(conn, "E_UNTENGROUP", insert, hintIns);
    }

    /**
     * <p>[概 要] 処理種別が削除時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param reqBo OpeStatGroupIdDeleteReqBOオブジェクト
     * @param replyBo OpeStatGroupIdDeleteReplyBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteDoMain(DBConnection conn, BusinessComponentContext context, OpeStatGroupIdDeleteReqBO reqBo,
                    OpeStatGroupIdDeleteReplyBO replyBo) throws SQLException {

        // II-V1-5-3 変更開始
        //// CWK2-0077 SI4 修正開始
        //// 汎用コードマスタより要求種別が“運転状態情報表示”をレコードロック
        //EquipStatMultipurpCodeExclusGetDAO lockDao =
        //    new EquipStatMultipurpCodeExclusGetDAO(reqBo.getUserId());
        //EquipStatMultipurpCodeExclusGetBO param = new EquipStatMultipurpCodeExclusGetBO();
        //param.setOpcSbtCd(reqBo.getOpcSbtCd());
        //// 要求種別ＣＤをセット
        //int[] youkyuSbt = new int[1];
        //youkyuSbt[0] = YoukyuSbtConstants.OPE_STATE_INFO_COLLECT;
        //param.setYoukyuSbt(youkyuSbt);
        //lockDao.select(conn, param);
        //// CWK2-0077 SI4 修正終了

        //WhereClause where = new WhereClause();
        //HintClause hintSel = new HintClause();
        //hintSel.setComment(HINT_SEL);
        //HintClause hintDel = new HintClause();
        //hintDel.setComment(HINT_DEL);

        //where.clear();
        //where.longColumn("A_UNTNG_ID").equal(reqBo.getUntngId());
        //where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);

        //int reqCnt = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hintSel);

        //if (reqCnt <= 0) {
        //    // 応答内容の編集
        //    replyBo.setProcResult(OpeStatGroupIdDeleteReplyBO.PROCRESULT_INCORRECT);
        //    EquipStatManageUtil.setInformation(replyBo, this);
        //    // 応答内容の返却
        //    context.put(OpeStatGroupIdDeleteReplyBO.PARAM_KEY, replyBo);
        //    return;
        //}

        //if (reqCnt > 1) {
        //    // 応答内容の編集
        //    replyBo.setProcResult(OpeStatGroupIdDeleteReplyBO.PROCRESULT_DEMANDING);

        //} else {
        //    // 応答内容の編集
        //    replyBo.setProcResult(OpeStatGroupIdDeleteReplyBO.PROCRESULT_NORMAL);

        //    // 運転状態削除
        //    OpeStatDeleteBO opeStatDeleteBo = new OpeStatDeleteBO();
        //    opeStatDeleteBo.setUntngId(reqBo.getUntngId());
        //    OpeStatDeleteDAO opeStatDeleteDao = new OpeStatDeleteDAO(reqBo.getUserId());
        //    opeStatDeleteDao.delete(conn, opeStatDeleteBo);

        //    // 運転状態グループ削除
        //    OpeStatGroupDeleteBO opeStatGroupDeleteBo = new OpeStatGroupDeleteBO();
        //    opeStatGroupDeleteBo.setUntngId(reqBo.getUntngId());
        //    OpeStatGroupDeleteDAO opeStatGroupDeleteDao = new OpeStatGroupDeleteDAO(reqBo.getUserId());
        //    opeStatGroupDeleteDao.delete(conn, opeStatGroupDeleteBo);

        //}

        WhereClause where = new WhereClause();
        HintClause hintSel = new HintClause();
        hintSel.setComment(HINT_SEL);
        HintClause hintDel = new HintClause();
        hintDel.setComment(HINT_DEL);

        // 運転状態グループ削除時に整合性制約違反が発生しなくなるまでループ
        while (true) {
            // CWK2-0077 SI4 修正開始
            // 汎用コードマスタより要求種別が“運転状態情報表示”をレコードロック
            EquipStatMultipurpCodeExclusGetDAO lockDao =
                new EquipStatMultipurpCodeExclusGetDAO(reqBo.getUserId());
            EquipStatMultipurpCodeExclusGetBO param = new EquipStatMultipurpCodeExclusGetBO();
            param.setOpcSbtCd(reqBo.getOpcSbtCd());
            // 要求種別ＣＤをセット
            int[] youkyuSbt = new int[1];
            youkyuSbt[0] = YoukyuSbtConstants.OPE_STATE_INFO_COLLECT;
            param.setYoukyuSbt(youkyuSbt);
            lockDao.select(conn, param);
            // CWK2-0077 SI4 修正終了

            where.clear();
            where.longColumn("A_UNTNG_ID").equal(reqBo.getUntngId());
            where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
            int reqCnt = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hintSel);

            if (reqCnt <= 0) {
                // 応答内容の編集
                replyBo.setProcResult(OpeStatGroupIdDeleteReplyBO.PROCRESULT_INCORRECT);
                EquipStatManageUtil.setInformation(replyBo, this);
                // 応答内容の返却
                context.put(OpeStatGroupIdDeleteReplyBO.PARAM_KEY, replyBo);
                return;
            }

            if (reqCnt > 1) {
                // 応答内容の編集
                replyBo.setProcResult(OpeStatGroupIdDeleteReplyBO.PROCRESULT_DEMANDING);

            } else {
                // 応答内容の編集
                replyBo.setProcResult(OpeStatGroupIdDeleteReplyBO.PROCRESULT_NORMAL);

                // 運転状態削除
                OpeStatDeleteBO opeStatDeleteBo = new OpeStatDeleteBO();
                opeStatDeleteBo.setUntngId(reqBo.getUntngId());
                OpeStatDeleteDAO opeStatDeleteDao = new OpeStatDeleteDAO(reqBo.getUserId());
                opeStatDeleteDao.delete(conn, opeStatDeleteBo);

                try {
                    // 運転状態グループ削除
                    OpeStatGroupDeleteBO opeStatGroupDeleteBo = new OpeStatGroupDeleteBO();
                    opeStatGroupDeleteBo.setUntngId(reqBo.getUntngId());
                    OpeStatGroupDeleteDAO opeStatGroupDeleteDao = new OpeStatGroupDeleteDAO(reqBo.getUserId());
                    opeStatGroupDeleteDao.delete(conn, opeStatGroupDeleteBo);

                } catch (SQLException e) {
                    // 整合性制約違反の場合、ロールバックし再度カウント取得
                    if (e.getErrorCode() == ORA_02292) {
                        conn.rollback();
                        continue;
                    }
                    // 整合性制約違反以外の場合は上位へスロー
                    throw e;
                }
            }
            // 処理がエラーなく最後まで流れた場合はbreak
            break;
        }
        // II-V1-5-3 変更終了

        // 要求管理の削除
        where.clear();
        where.longColumn("A_YOUKYUK_ID").equal(reqBo.getYoukyukId());
        SimpleSQLExecuter.delete(conn, "E_REQUEST", where, hintDel);

        // 応答内容の返却
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(OpeStatGroupIdDeleteReplyBO.PARAM_KEY, replyBo);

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
     * <p>[概 要] 同一監視装置チェックメソッド用引数クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 広瀬 直之
     */

    class SameSotiCheckParam {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: OpeStatGetReqManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * 運転状態グループIDです。
         */
        private long untngId = NullValueConstants.LONG_NULL;

        /**
         * チェック結果です。
         */
        private boolean result = false;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public SameSotiCheckParam() {
        }

        /**
         * <p>[概 要] 運転状態グループIDを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 運転状態グループID
         */
        public long getUntngId() {
            return untngId;
        }

        /**
         * <p>[概 要] 運転状態グループIDを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newUntngId 運転状態グループID
         */
        public void setUntngId(long newUntngId) {
            untngId = newUntngId;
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
            sb.append("untngId = ");
            sb.append(untngId);
            sb.append(", result = ");
            sb.append(result);

            return sb.toString();

        }
    }

}

/*
 * $Log: OpeStatGetReqManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
