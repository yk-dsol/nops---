package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq.RegIntMeasEndReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測要求管理処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定間隔計測要求管理処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/13 CWK2-0297 PT 対応。</p>
 * <p>[履 歴] 2006/02/24 CWK2-0089 SI3 対応。</p>
 * <p>[履 歴] 2006/03/16 CWK2-0076 SI4 対応。</p>
 * <p>[履 歴] 2006/04/11 CWK2-0057 SI4,CWK2-0058 SI4,CWK2-0137 SI4 対応。</p>
 * <p>[履 歴] 2006/04/13 CWK2-0011 SP 対応。</p>
 * <p>[履 歴] 2006/04/18 CWK2-0023 SP 対応。</p>
 * <p>[履 歴] 2006/05/11 CWK2-0024 SP 対応。</p>
 * <p>[履 歴] 2006/06/02 CWK2-0097 PT2 対応。</p>
 * <p>[履 歴] 2007/11/05 v3_2-35 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之 初版
 * @author 2006/02/24 藤本 薫 CWK2-0089 SI3 JTEST改善
 * @author 2006/03/16 藤本 薫 CWK2-0076 SI4 バグ修正
 * @author 2006/04/11 藤本 薫 CWK2-0057 SI4,CWK2-0058 SI4,CWK2-0137 SI4 バグ修正
 * @author 2006/04/13 野崎 啓史 CWK2-0011 SP 機能改善
 * @author 2006/04/18 野崎 啓史 CWK2-0023 SP 機能改善
 * @author 2006/05/11 野崎 啓史 CWK2-0024 SP 機能改善
 * @author 2006/06/02 野崎 啓史 CWK2-0097 PT2 故障対応
 * @author 2007/11/05 野崎 啓史 v3_2-35 変更
 */
final class RegIntMeasReqManageBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasReqManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測要求管理処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasReqManageBC";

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
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasReqManageBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasReqManageBC(BusinessComponentContext context) {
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
     * <p>[概 要] 定間隔計測要求管理処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測要求管理処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractEquipStatManageBO req = (AbstractEquipStatManageBO) context.get(AbstractEquipStatManageBO.PARAM_KEY);

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            if (req.getProcSbt() == AbstractEquipStatManageBO.PROCSBT_ENTRY) {
                // 登録
                RegIntMeasManageIdExpenReqBO reqBo = (RegIntMeasManageIdExpenReqBO) req;
                RegIntMeasManageIdExpenReplyBO replyBo = new RegIntMeasManageIdExpenReplyBO(reqBo);

                entryDoMain(conn, context, reqBo, replyBo);

            } else {
                // 削除
                RegIntMeasManageIdDeleteReqBO reqBo = (RegIntMeasManageIdDeleteReqBO) req;
                RegIntMeasManageIdDeleteReplyBO replyBo = new RegIntMeasManageIdDeleteReplyBO(reqBo);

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
     * @param reqBo 定間隔計測管理ID払出要求電文オブジェクト
     * @param replyBo 定間隔計測管理ID払出応答電文オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 自動遠隔試験要求管理処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験要求管理処理に失敗した場合
     */
    private void entryDoMain(DBConnection conn, BusinessComponentContext context, RegIntMeasManageIdExpenReqBO reqBo,
                    RegIntMeasManageIdExpenReplyBO replyBo) throws SQLException, BusinessComponentException,
                    EscapeBusinessComponentException {

        ArrayList groupList = new ArrayList();

        // 対象情報転送装置を取得
        EquipStatInfoTransEquipGetBO xferBo = new EquipStatInfoTransEquipGetBO();
        EquipStatInfoTransEquipGetDAO xferDao = new EquipStatInfoTransEquipGetDAO(reqBo.getUserId());

        xferBo.setBillId(reqBo.getBillId());
        xferBo.setSotiIfCd(SotiIfCdConstants.SNMP);
        xferBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

        Collection xferRet = xferDao.select(conn, xferBo);

        // 対象SNMP監視装置を取得
        EquipStatMonitorEquipGetBO snmpBo = new EquipStatMonitorEquipGetBO();
        EquipStatMonitorEquipGetDAO snmpDao = new EquipStatMonitorEquipGetDAO(reqBo.getUserId());

        snmpBo.setBillId(reqBo.getBillId());
        snmpBo.setSotiIfCd(SotiIfCdConstants.SNMP);
        snmpBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

        Collection snmpRet = snmpDao.select(conn, snmpBo);

        // 該当データ無し
        if (xferRet.size() == 0 && snmpRet.size() == 0) {
            // 応答内容の返却
            RegIntMeasManageIdExpenReplyGroup replyGrp = new RegIntMeasManageIdExpenReplyGroup();
            replyGrp.setProcResult(RegIntMeasManageIdExpenReplyBO.PROCRESULT_NODATA);
            groupList.add(replyGrp);
            replyBo.setGroup((RegIntMeasManageIdExpenReplyGroup[]) groupList
                            .toArray(new RegIntMeasManageIdExpenReplyGroup[groupList.size()]));
            EquipStatManageUtil.setInformation(replyBo, this);
            context.put(RegIntMeasManageIdExpenReplyBO.PARAM_KEY, replyBo);
            return;
        }

        // 汎用コードマスタ排他取得
        EquipStatMultipurpCodeExclusGetBO paramBO = new EquipStatMultipurpCodeExclusGetBO();
        paramBO.setOpcSbtCd(reqBo.getOpcSbtCd());
        paramBO.setYoukyuSbt(new int[]{YoukyuSbtConstants.REG_INT_MEASUREMENT});
        new EquipStatMultipurpCodeExclusGetDAO(reqBo.getUserId()).select(conn, paramBO);

        // 同時実行要求数チェック処理結果格納フィールド
        // v3_2-35 変更行
        //int chkResult = NullValueConstants.INT_NULL;
        int chkResult = SimExeReqCheckBO.PROCRESULT_NORMAL;

        // 同時実行上限チェック
        if (reqBo.isLimitCheckFlg()) {

            // 同時実行要求数チェック
            SimExeReqCheckBO chkBo = new SimExeReqCheckBO();
            chkBo.setOpcSbtCd(reqBo.getOpcSbtCd());
            chkBo.setYoukyuSbt(reqBo.getYoukyuSbt());
            chkBo.setHwebFlg(reqBo.getHwebFlg());
            chkBo.setBillId(reqBo.getBillId());
            chkBo.setYoukyupId(reqBo.getYokyupId());
            // v3_2-35 追加行
            chkBo.setDispLimChkFlg(reqBo.getDispLimChkFlg());

            context.put(SimExeReqCheckBO.PARAM_KEY, chkBo);
            new SimExeReqCheckBC(context).action();
            chkResult = chkBo.getChkResult();

            // 処理結果が ["正常"以外] かつ ["要求数制限エラー"以外]
            if (chkResult != SimExeReqCheckBO.PROCRESULT_NORMAL
                    && chkResult != SimExeReqCheckBO.REQUEST_LIMIT_ERROR) {

                // 定間隔計測管理ID払出応答内容に同時実行数チェック応答の処理結果を設定して返却する
                RegIntMeasManageIdExpenReplyGroup replyGrp = new RegIntMeasManageIdExpenReplyGroup();
                replyGrp.setProcResult(chkResult);
                groupList.add(replyGrp);
                replyBo.setGroup((RegIntMeasManageIdExpenReplyGroup[]) groupList
                                .toArray(new RegIntMeasManageIdExpenReplyGroup[groupList.size()]));
                EquipStatManageUtil.setInformation(replyBo, this);
                context.put(RegIntMeasManageIdExpenReplyBO.PARAM_KEY, replyBo);

                // 処理終了
                return;
            }
        }

        // 対象情報転送装置分の要求管理レコードチェック
        xferDoMain(conn, reqBo, groupList, xferRet, chkResult);

        // 対象SNMP監視装置分の要求管理レコードチェック
        snmpDoMain(conn, reqBo, groupList, snmpRet, chkResult);

        // 応答内容の返却
        replyBo.setGroup((RegIntMeasManageIdExpenReplyGroup[]) groupList
                        .toArray(new RegIntMeasManageIdExpenReplyGroup[groupList.size()]));
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(RegIntMeasManageIdExpenReplyBO.PARAM_KEY, replyBo);

    }

    /**
     * <p>[概 要] 情報転送装置分の要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/4/11 CWK2-0011 SP 対応。</p>
     * @param conn DBConnection オブジェクト
     * @param reqBo 定間隔計測管理ID払出要求電文オブジェクト
     * @param groupList 定間隔計測管理ID払出応答電文の繰り返し部の集合体
     * @param xferRet 情報転送装置のコレクション
     * @param chkResult 同時実行要求数チェック処理結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void xferDoMain(DBConnection conn, RegIntMeasManageIdExpenReqBO reqBo, ArrayList groupList,
                    Collection xferRet, int chkResult) throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setAccessPath("INDEX_SS(E_REQUEST E_REQUEST_N2)");
        hint.setComment(HINT_SEL);

        select.clear();
        order.clear();
        select.column("A_TEIKAN_KID");
        Iterator xferIt = xferRet.iterator();
        while (xferIt.hasNext()) {

            EquipStatInfoTransEquipGetBO row = (EquipStatInfoTransEquipGetBO) xferIt.next();
            RegIntMeasManageIdExpenReplyGroup replyGrp = new RegIntMeasManageIdExpenReplyGroup();

            // 定間隔計測管理IDの取得
            where.clear();
            where.stringColumn("A_XFER_ID").equal(row.getXferId());
            where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REG_INT_MEASUREMENT);
            where.longColumn("A_TEIKAN_KID").isNotNull();

            Collection requestRet = SimpleSQLExecuter.select(conn, "E_REQUEST", select, where, order, hint);
            long teikanKid;

            if (chkResult == SimExeReqCheckBO.REQUEST_LIMIT_ERROR) {

                teikanKid = NullValueConstants.LONG_NULL;
                // 応答内容の編集
                replyGrp.setProcResult(RegIntMeasManageIdExpenReplyBO.PROCRESULT_NORMAL);
            } else if (requestRet.size() > 0) {

                Iterator requestIt = requestRet.iterator();
                teikanKid = SimpleSQLExecuterUtil.getLongNull(((HashMap) requestIt.next()).get("A_TEIKAN_KID"));

                // 応答内容の編集
                replyGrp.setProcResult(RegIntMeasManageIdExpenReplyBO.PROCRESULT_DEMANDING);

            } else {

                // 定間隔計測管理IDをシーケンスから取得
                teikanKid = OracleSequenceGenerator.nextLongValue(conn, "A_TEIKAN_KID_SEQ");

                // 応答内容の編集
                replyGrp.setProcResult(RegIntMeasManageIdExpenReplyBO.PROCRESULT_NORMAL);

            }

            // v3_2-35 追加開始
            if (chkResult == SimExeReqCheckBO.PROCRESULT_NORMAL
                    || (reqBo.getDispLimChkFlg() == SimExeReqCheckBO.DISPLAY_LIMIT_CHECK
                            && chkResult == SimExeReqCheckBO.REQUEST_LIMIT_ERROR)) {
            // v3_2-35 追加終了
                // 要求管理IDをシーケンスから取得
                long youkyukId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYUK_ID_SEQ");

                // 要求管理の登録
                insertRequestRe(conn, reqBo, youkyukId, teikanKid, row);
            // v3_2-35 追加行
            }

            if (chkResult == SimExeReqCheckBO.REQUEST_LIMIT_ERROR) {
                replyGrp.setProcResult(SimExeReqCheckBO.REQUEST_LIMIT_ERROR);
            }

            // 応答内容の編集
            replyGrp.setTeikanKid(teikanKid);
            replyGrp.setXferId(row.getXferId());
            groupList.add(replyGrp);
        }
    }

    /**
     * <p>[概 要] SNMP監視装置分の要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/4/11 CWK2-0011 SP 対応。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo  定間隔計測管理ID払出要求電文オブジェクト
     * @param groupList 定間隔計測管理ID払出応答電文の繰り返し部の集合体
     * @param snmpRet SNMP監視装置のコレクション
     * @param chkResult 同時実行要求数チェック処理結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void snmpDoMain(DBConnection conn, RegIntMeasManageIdExpenReqBO reqBo, ArrayList groupList,
                    Collection snmpRet, int chkResult) throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.clear();
        order.clear();
        select.column("A_TEIKAN_KID");
        Iterator snmpIt = snmpRet.iterator();
        while (snmpIt.hasNext()) {

            EquipStatMonitorEquipGetBO row = (EquipStatMonitorEquipGetBO) snmpIt.next();
            RegIntMeasManageIdExpenReplyGroup replyGrp = new RegIntMeasManageIdExpenReplyGroup();

            // 定間隔計測管理IDの取得
            where.clear();
            where.stringColumn("A_SOTI_ID").equal(row.getSotiId());
            where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REG_INT_MEASUREMENT);
            where.longColumn("A_TEIKAN_KID").isNotNull();

            Collection requestRet = SimpleSQLExecuter.select(conn, "E_REQUEST", select, where, order, hint);
            long teikanKid;

            if (chkResult == SimExeReqCheckBO.REQUEST_LIMIT_ERROR) {

                teikanKid = NullValueConstants.LONG_NULL;
                // 応答内容の編集
                replyGrp.setProcResult(RegIntMeasManageIdExpenReplyBO.PROCRESULT_NORMAL);
            } else if (requestRet.size() > 0) {

                Iterator requestIt = requestRet.iterator();
                teikanKid = SimpleSQLExecuterUtil.getLongNull(((HashMap) requestIt.next()).get("A_TEIKAN_KID"));

                // 応答内容の編集
                replyGrp.setProcResult(RegIntMeasManageIdExpenReplyBO.PROCRESULT_DEMANDING);

            } else {

                // 定間隔計測管理IDをシーケンスから取得
                teikanKid = OracleSequenceGenerator.nextLongValue(conn, "A_TEIKAN_KID_SEQ");

                // 応答内容の編集
                replyGrp.setProcResult(RegIntMeasManageIdExpenReplyBO.PROCRESULT_NORMAL);

            }

            // v3_2-35 追加開始
            if (chkResult == SimExeReqCheckBO.PROCRESULT_NORMAL
                    || (reqBo.getDispLimChkFlg() == SimExeReqCheckBO.DISPLAY_LIMIT_CHECK
                            && chkResult == SimExeReqCheckBO.REQUEST_LIMIT_ERROR)) {
            // v3_2-35 追加終了
                // 要求管理IDをシーケンスから取得
                long youkyukId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYUK_ID_SEQ");

                // 要求管理の登録
                insertRequestSnmp(conn, reqBo, youkyukId, teikanKid, row);
            // v3_2-35 追加行
            }

            if (chkResult == SimExeReqCheckBO.REQUEST_LIMIT_ERROR) {
                replyGrp.setProcResult(SimExeReqCheckBO.REQUEST_LIMIT_ERROR);
            }

            // 応答内容の編集
            replyGrp.setTeikanKid(teikanKid);
            replyGrp.setSotiId(row.getSotiId());
            groupList.add(replyGrp);
        }
    }

    /**
     * <p>[概 要] 要求管理の登録です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo RegIntMeasManageIdExpenReqBOオブジェクト
     * @param youkyukId 要求管理ID
     * @param teikanKid 定間隔計測管理ID
     * @param row EquipStatInfoTransEquipGetBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertRequestRe(DBConnection conn, RegIntMeasManageIdExpenReqBO reqBo, long youkyukId,
                    long teikanKid, EquipStatInfoTransEquipGetBO row) throws SQLException {

        EquipStatReqManageEntryBO insBo = new EquipStatReqManageEntryBO();
        EquipStatReqManageEntryDAO insDao = new EquipStatReqManageEntryDAO(reqBo.getUserId());

        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = EquipStatManageConstants.FUNCTION_ID;
        }

        insBo.setYoukyukId(youkyukId);
        insBo.setYokyupId(reqBo.getYokyupId());
        insBo.setYoukyuSbt(reqBo.getYoukyuSbt());
        insBo.setJyotaisbtFlg(JyotaiSbtFlgConstants.MID);
        insBo.setUserId(recUpdateId);
        insBo.setTermId(reqBo.getTermId());
        insBo.setIpAddress(reqBo.getSenderIpAddress());
        insBo.setGamenId(reqBo.getGamenId());
        insBo.setSessionId(reqBo.getSessionId());
        insBo.setHwebFlg(reqBo.getHwebFlg());
        insBo.setBillId(reqBo.getBillId());
        insBo.setXferId(row.getXferId());
        insBo.setSotiId(EquipStatReqManageEntryBO.DEFAULT_SOTIID);
        insBo.setEnkseId(EquipStatReqManageEntryBO.DEFAULT_ENKSEID);
        insBo.setAutoRemId(EquipStatReqManageEntryBO.DEFAULT_AUTOREMID);
        insBo.setUntngId(EquipStatReqManageEntryBO.DEFAULT_UNTNGID);
        insBo.setOndgId(EquipStatReqManageEntryBO.DEFAULT_ONDGID);
        insBo.setTeikanKid(teikanKid);
        insBo.setEnsknId(EquipStatReqManageEntryBO.DEFAULT_ENSKNID);
        insBo.setYoukyuId(EquipStatReqManageEntryBO.DEFAULT_YOUKYUID);
        insBo.setRecUpdateId(recUpdateId);
        insDao.insert(conn, insBo);

    }

    /**
     * <p>[概 要] 要求管理の登録です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo 定間隔計測管理ID払出要求電文オブジェクト
     * @param youkyukId 要求管理ID
     * @param teikanKid 定間隔計測管理ID
     * @param row EquipStatMonitorEquipGetBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertRequestSnmp(DBConnection conn, RegIntMeasManageIdExpenReqBO reqBo, long youkyukId,
                    long teikanKid, EquipStatMonitorEquipGetBO row) throws SQLException {

        EquipStatReqManageEntryBO insBo = new EquipStatReqManageEntryBO();
        EquipStatReqManageEntryDAO insDao = new EquipStatReqManageEntryDAO(reqBo.getUserId());

        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = EquipStatManageConstants.FUNCTION_ID;
        }

        insBo.setYoukyukId(youkyukId);
        insBo.setYokyupId(reqBo.getYokyupId());
        insBo.setYoukyuSbt(reqBo.getYoukyuSbt());
        insBo.setJyotaisbtFlg(JyotaiSbtFlgConstants.MID);
        insBo.setUserId(recUpdateId);
        insBo.setTermId(reqBo.getTermId());
        insBo.setIpAddress(reqBo.getSenderIpAddress());
        insBo.setGamenId(reqBo.getGamenId());
        insBo.setSessionId(reqBo.getSessionId());
        insBo.setHwebFlg(reqBo.getHwebFlg());
        insBo.setBillId(reqBo.getBillId());
        insBo.setXferId(EquipStatReqManageEntryBO.DEFAULT_XFERID);
        insBo.setSotiId(row.getSotiId());
        insBo.setEnkseId(EquipStatReqManageEntryBO.DEFAULT_ENKSEID);
        insBo.setAutoRemId(EquipStatReqManageEntryBO.DEFAULT_AUTOREMID);
        insBo.setUntngId(EquipStatReqManageEntryBO.DEFAULT_UNTNGID);
        insBo.setOndgId(EquipStatReqManageEntryBO.DEFAULT_ONDGID);
        insBo.setTeikanKid(teikanKid);
        insBo.setEnsknId(EquipStatReqManageEntryBO.DEFAULT_ENSKNID);
        insBo.setYoukyuId(EquipStatReqManageEntryBO.DEFAULT_YOUKYUID);
        insBo.setRecUpdateId(recUpdateId);
        insDao.insert(conn, insBo);

    }

    /**
     * <p>[概 要] 定間隔計測管理ID分の削除要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param reqBo 定間隔計測管理ID削除要求電文オブジェクト
     * @param replyBo RegIntMeasManageIdDeleteReplyBOオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 定間隔計測要求管理処理に失敗した場合
     */
    private void deleteDoMain(DBConnection conn, BusinessComponentContext context,
                    RegIntMeasManageIdDeleteReqBO reqBo, RegIntMeasManageIdDeleteReplyBO replyBo) throws SQLException,
                    BusinessComponentException {

        ArrayList groupList = new ArrayList();
        ArrayList sentYoukyuIdList = new ArrayList();
        ArrayList sentEndReqList = new ArrayList();
        ArrayList teikanKidList = new ArrayList();

        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        RegIntMeasManageIdDeleteReqGroup[] reqGrp = reqBo.getGroupList();

        // 排他処理実行(汎用コードマスタをレコードロックで取得)
        EquipStatMultipurpCodeExclusGetBO paramBO = new EquipStatMultipurpCodeExclusGetBO();
        paramBO.setOpcSbtCd(reqBo.getOpcSbtCd());
        paramBO.setYoukyuSbt(new int[]{YoukyuSbtConstants.REG_INT_MEASUREMENT});
        new EquipStatMultipurpCodeExclusGetDAO(reqBo.getUserId()).select(conn, paramBO);

        try {

            for (int i = 0; i < reqGrp.length; i++) {

                RegIntMeasManageIdDeleteReplyGroup replyGrp = new RegIntMeasManageIdDeleteReplyGroup();

                // 定間隔計測管理ID=nullの場合
                if (reqGrp[i].getTeikanKid() == NullValueConstants.LONG_NULL) {

                    if (MHH.isDebug()) {
                        MHH.debug("＊ " + (i + 1) + " 件目");
                        MHH.debug("＊定間隔計測管理ID：null");
                    }
                    // 要求管理を削除
                    int cnt = new RegIntMeasManageReqNullDeleteDAO(reqBo.getUserId()).delete(conn, reqBo);
                    if (MHH.isDebug()) {
                        MHH.debug("＊要求管理En削除：" + cnt + "件");
                    }

                    // 応答内容に"0:正常"を設定
                    // 次を処理する
                    replyGrp.setProcResult(RegIntMeasManageIdDeleteReplyBO.PROCRESULT_NORMAL);
                    groupList.add(replyGrp);
                    continue;
                }

                // 削除対象を取得
                EquipStatRegIntMeasDeleteTargetBO targetBo = new EquipStatRegIntMeasDeleteTargetBO();
                EquipStatRegIntMeasDeleteTargetDAO targetDao
                                            = new EquipStatRegIntMeasDeleteTargetDAO(reqBo.getUserId());

                targetBo.setTeikanKid(reqGrp[i].getTeikanKid());
                targetBo.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
                targetBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

                Collection targetRet = targetDao.select(conn, targetBo);

                // 応答内容の編集
                replyGrp.setTeikanKid(reqGrp[i].getTeikanKid());

                if (targetRet.size() > 1) {

                    // 応答内容の編集
                    replyGrp.setProcResult(RegIntMeasManageIdDeleteReplyBO.PROCRESULT_DEMANDING);

                } else if (targetRet.size() == 1) {

                    Iterator targetIt = targetRet.iterator();
                    EquipStatRegIntMeasDeleteTargetBO row = (EquipStatRegIntMeasDeleteTargetBO) targetIt.next();
                    if (row.getSotiId() == null || row.getSotiId().equals("")) {

                        // 要求IDを判定
                        if (row.getYoukyuId() == NullValueConstants.LONG_NULL
                         || !judgeYoukyuId(sentYoukyuIdList, row.getYoukyuId())) {

                            sentYoukyuIdList.add(new Long(row.getYoukyuId()));

                            // 定間隔計測終了要求編集
                            RegIntMeasEndReqBO regIntMeasEndReqBO = new RegIntMeasEndReqBO(reqBo);
                            regIntMeasEndReqBO.setYoukyuId(row.getYoukyuId());
                            regIntMeasEndReqBO.setCenterDivId(row.getCenterDivId());
                            regIntMeasEndReqBO.setSenderFunctionId(EquipStatManageConstants.FUNCTION_ID);
                            regIntMeasEndReqBO.setSenderFunctionName(FUNCTION_NAME);

                            // 送信する定間隔計測終了要求電文と定間隔計測管理IDを保持
                            sentEndReqList.add(regIntMeasEndReqBO);
                            teikanKidList.add(new Long(reqGrp[i].getTeikanKid()));
                        }
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("＊SNMP装置");
                        }
                        long teikanKid = reqGrp[i].getTeikanKid();
                        RegIntMeasValLockBO lockBO = new RegIntMeasValLockBO();
                        lockBO.setTeikanKid(teikanKid);
                        new RegIntMeasValLockDAO(reqBo.getUserId()).select(conn, lockBO);

                        // 定間隔計測値削除
                        where.clear();
                        where.longColumn("A_TEIKAN_KID").equal(teikanKid);
                        int delCnt = SimpleSQLExecuter.delete(conn, "E_TEIKAN", where, hint);
                        if (MHH.isDebug()) {
                            MHH.debug("◇定間隔計測値削除◇件数 = " + delCnt);
                        }
                    }
                    // 応答内容の編集
                    replyGrp.setProcResult(RegIntMeasManageIdDeleteReplyBO.PROCRESULT_NORMAL);

                } else {

                    // 応答内容の編集
                    replyGrp.setProcResult(RegIntMeasManageIdDeleteReplyBO.PROCRESULT_INCORRECT);
                    groupList.add(replyGrp);
                    continue;
                }

                // 要求管理削除
                RegIntMeasManageRequestDeleteBO reqDelBo = new RegIntMeasManageRequestDeleteBO();
                RegIntMeasManageRequestDeleteDAO reqDelDao = new RegIntMeasManageRequestDeleteDAO(reqBo.getUserId());
                reqDelBo.setTeikanKid(reqGrp[i].getTeikanKid());
                reqDelBo.setGamenId(reqBo.getGamenId());
                reqDelBo.setTermId(reqBo.getTermId());
                reqDelBo.setSessionId(reqBo.getTermId());
                int delCnt = reqDelDao.delete(conn, reqDelBo);
                if (MHH.isDebug()) {
                    MHH.debug("◇要求管理削除◇件数 = " + delCnt);
                }

                // 応答内容の編集
                groupList.add(replyGrp);

            }

            for (int i = 0, size = sentEndReqList.size(); i < size; i++) {
                RegIntMeasEndReqBO endReqBO = (RegIntMeasEndReqBO)sentEndReqList.get(i);

                    if (endReqBO.getYoukyuId() != NullValueConstants.LONG_NULL) {
                        // JMS Queue にメッセージを送信
                        sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                                            RegIntMeasEndReqBO.QUEUE, endReqBO);
                    }

                        // 定間隔計測値をレコードロック
                        long teikanKid = ((Long)teikanKidList.get(i)).longValue();
                        RegIntMeasValLockBO lockBO = new RegIntMeasValLockBO();
                        lockBO.setTeikanKid(teikanKid);
                        new RegIntMeasValLockDAO(reqBo.getUserId()).select(conn, lockBO);

                        // 定間隔計測値削除
                        where.clear();
                        where.longColumn("A_TEIKAN_KID").equal(teikanKid);

                        int delCnt = SimpleSQLExecuter.delete(conn, "E_TEIKAN", where, hint);
                        if (MHH.isDebug()) {
                            MHH.debug("◇定間隔計測値削除◇件数 = " + delCnt);
                        }
            }

        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 応答内容の返却
        replyBo.setGroup((RegIntMeasManageIdDeleteReplyGroup[]) groupList
                        .toArray(new RegIntMeasManageIdDeleteReplyGroup[groupList.size()]));
        EquipStatManageUtil.setInformation(replyBo, this);
        context.put(RegIntMeasManageIdDeleteReplyBO.PARAM_KEY, replyBo);

    }

    /**
     * <p>[概 要] 要求ID判定処理を行います。</p>
     * <p>[詳 細] 定間隔計測要求機能へ送信する要求が
     *            すでに送信されているかを判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sentYoukyuIdList 送信済要求IDリスト
     * @param youkyuId 要求ID
     * @return 判定結果 true:一致あり false:一致なし
     */
    private boolean judgeYoukyuId(ArrayList sentYoukyuIdList, long youkyuId) {

        for (int i = 0; i < sentYoukyuIdList.size(); i++) {
            long sentYoukyuId = ((Long)sentYoukyuIdList.get(i)).longValue();

            // 送信済要求IDと要求IDが一致する場合
            if (sentYoukyuId == youkyuId) {
                return true;
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 要求管理から定間隔計測中の件数を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0137 SI4対応により追加。</p>
     * @param conn DBコネクション
     * @param centerDivId センタ接続装置ID
     * @param userId ユーザID
     * @return 定間隔計測中の件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int countRequestManage(DBConnection conn, String centerDivId, String userId) throws SQLException {

        RequestManageCountGetBO paramBO = new RequestManageCountGetBO();
        paramBO.setCenterDivId(centerDivId);
        paramBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        paramBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);

        int count = ((RequestManageCountGetBO)((List)
                     new RequestManageCountGetDAO(userId).select(conn, paramBO)).get(0)).getCount();

        if (MHH.isDebug()) {
           MHH.debug("定間隔計測中の件数：" + count);
        }

        return count;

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
 * $Log: RegIntMeasReqManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
