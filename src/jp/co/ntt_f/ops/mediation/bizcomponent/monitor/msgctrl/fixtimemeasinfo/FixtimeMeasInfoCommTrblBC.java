package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時計測情報MURE通信異常処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定時計測情報MURE通信異常処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/26 CWK2-0247PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/4/26 藤本 薫 CWK2-0247PT バグ修正
 */
public final class FixtimeMeasInfoCommTrblBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasInfoCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測情報MURE通信異常処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    // CWK2-0247PT 追加開始
    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasInfoCommTrblBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
          = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasInfoCommTrblBC.class);
    // CWK2-0247PT 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasInfoCommTrblBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FixtimeMeasInfoCommTrblBC(BusinessComponentContext context) {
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

        AbstractNodeMessage req = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 定時計測情報MURE通信異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定時計測情報MURE通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 定時計測情報MURE通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        IEisMessage eisMessage = (IEisMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        String messageId = eisMessage.getMessageId();

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (messageId.equals(MureCommTrblNoticeBO.MESSAGE_ID.getValue())) {

                // MURE装置を処理
                executeMure(conn, context);

            } else if (messageId.equals(SnmpCommTrblNoticeBO.MESSAGE_ID.getValue())) {

                // SNMP装置を処理
                executeSnmp(conn, context);

            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] MURE装置に対する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeMure(DBConnection conn, BusinessComponentContext context) throws SQLException {

        // MURE通信異常通知電文取得
        MureCommTrblNoticeBO recvBo = (MureCommTrblNoticeBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        String recUpdateId = recvBo.getPersonalUserId().getValue();
        if (recUpdateId == null) {
            recUpdateId = FixtimeMeasInfoConstants.FUNCTION_ID;
        }

        // 定時計測値通信異常更新
        FixtimeMeasValCommTrblEntryBO param = new FixtimeMeasValCommTrblEntryBO();
        FixtimeMeasValCommTrblEntryDAO insDao =
            new FixtimeMeasValCommTrblEntryDAO(recvBo.getUserId());
        FixtimeMeasValCommTrblGetDAO getDao = new FixtimeMeasValCommTrblGetDAO(recvBo.getUserId());

        param.setCenterDivId(recvBo.getCenterDivId().getValue());
        param.setRecUpdateId(recUpdateId);

        Collection result = null;
        result = getDao.select(conn, param);
        Iterator it = result.iterator();

        // CWK2-0247PT 修正開始
        // while (it.hasNext()) {
        //     FixtimeMeasValCommTrblEntryBO row = (FixtimeMeasValCommTrblEntryBO) it.next();
        //     param.setTeijiScheId(row.getTeijiScheId());
        //     insDao.insert(conn, param);
        // }
        while (it.hasNext()) {
            FixtimeMeasValCommTrblEntryBO row = (FixtimeMeasValCommTrblEntryBO) it.next();
            // 定時計測要求管理取得
            int jyotaisbtFlg = NullValueConstants.INT_NULL;
            FixtimeMeasReqManageGetBO paramBO = new FixtimeMeasReqManageGetBO();
            paramBO.setTeijiScheId(row.getTeijiScheId());
            paramBO.setCenterDivId(recvBo.getCenterDivId().getValue());
            List list = (List)new FixtimeMeasReqManageGetDAO(recvBo.getUserId()).select(conn, paramBO);
            if (!list.isEmpty()) {
                jyotaisbtFlg = ((FixtimeMeasReqManageGetBO)list.get(0)).getJyotaisbtFlg();
            }
            if (MHH.isDebug()) {
                MHH.debug("状態種別フラグ：" + jyotaisbtFlg);
            }
            if (jyotaisbtFlg == JyotaiSbtFlgConstants.MID) {
                // 状態種別フラグが「要求中」の場合
                // 定時計測要求管理テーブル更新
                updateFixtimeMeasReqManage(conn, row.getTeijiScheId(),
                                recvBo.getCenterDivId().getValue(), recUpdateId);
                param.setTeijiScheId(row.getTeijiScheId());
                insDao.insert(conn, param);
            }
        }
        // CWK2-0247PT 修正終了
    }

    /**
     * <p>[概 要] 定時計測要求管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0247PT対応により追加。</p>
     * @param conn DBコネクション
     * @param teijiScheId 定時計測スケジュールID
     * @param centerDivId センタ接続装置ID
     * @param recUpdateId レコード更新者
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasReqManage(DBConnection conn, long teijiScheId,
                                String centerDivId, String recUpdateId) throws SQLException {

        UpdateClause updClause = new UpdateClause();
        updClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);
        where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        // ロックしない
        SimpleSQLExecuter.update(conn, "E_TEIIJ_REQ", updClause, where, hint, false);
    }

    /**
     * <p>[概 要] SNMP装置に対する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeSnmp(DBConnection conn, BusinessComponentContext context) throws SQLException {

        // SNMP通信異常通知電文取得
        SnmpCommTrblNoticeBO recvBo = (SnmpCommTrblNoticeBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        String recUpdateId = recvBo.getPersonalUserId().getValue();
        if (recUpdateId == null) {
            recUpdateId = FixtimeMeasInfoConstants.FUNCTION_ID;
        }

        // 定時計測値通信異常更新
        FixtimeMeasValCommTrblEntryBO param = new FixtimeMeasValCommTrblEntryBO();
        FixtimeMeasValCommTrblEntryDAO insDao =
            new FixtimeMeasValCommTrblEntryDAO(recvBo.getUserId());
        FixtimeMeasValCommTrblGetDAO getDao = new FixtimeMeasValCommTrblGetDAO(recvBo.getUserId());

        param.setSotiId(recvBo.getSotiId().getValue());
        param.setRecUpdateId(recUpdateId);

        Collection result = null;
        result = getDao.select(conn, param);
        Iterator it = result.iterator();
        while (it.hasNext()) {
            FixtimeMeasValCommTrblEntryBO row = (FixtimeMeasValCommTrblEntryBO) it.next();
            param.setTeijiScheId(row.getTeijiScheId());
            insDao.insert(conn, param);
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

        AbstractNodeMessage req = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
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
 * $Log: FixtimeMeasInfoCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
