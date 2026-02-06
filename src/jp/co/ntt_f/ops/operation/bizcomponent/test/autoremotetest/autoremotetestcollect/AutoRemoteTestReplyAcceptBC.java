package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.AutoRemoteTestCollectReplyBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0113MA 追加開始
import java.util.HashMap;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
// CWK2-0113MA 追加終了


/**
 * <p>[概 要] 自動遠隔試験応答受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動遠隔試験応答受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/04 CWK2-0113 MA 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/09/04 野崎 啓史 CWK2-0113 MA 故障対応
 */
final class AutoRemoteTestReplyAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestReplyAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験応答受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "E0201";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestReplyAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestReplyAcceptBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestReplyAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestReplyAcceptBC(BusinessComponentContext context) {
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
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 自動遠隔試験応答受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験応答受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験応答受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 自動遠隔試験収集応答電文取得
        AutoRemoteTestCollectReplyBO recvBO = (AutoRemoteTestCollectReplyBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験収集応答電文：" + recvBO.toString());
        }
        try {
            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 自動遠隔試験スケジュール更新
            AutoRemoteTestScdulUpdBO updBO = new AutoRemoteTestScdulUpdBO();
            updBO.setXferId(recvBO.getXferId().getValue());
            updBO.setSerialChNo(recvBO.getSerialChNo().getValue());
            updBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            updBO.setErrorCd(ErrorCdConstants.MURE_COMM_ERROR);
            updBO.setUpdPrevSknjisCd(SknJisCdConstants.REQ_ON);

            if (recvBO.getErrCd().isNormal()) {
                // 自動遠隔試験収集応答・エラーコード＝"0000"の場合
                updBO.setUpdAftrSknjisCd(SknJisCdConstants.TEST_ON);
            } else {
                // 自動遠隔試験収集応答・エラーコード≠"0000"の場合
                updBO.setUpdAftrSknjisCd(SknJisCdConstants.TEST_ERROR);
            }
            updBO.setErrorCd(recvBO.getErrCd().toDBValue());
            updBO.setRecUpdateId(FUNCTION_ID);

            AutoRemoteTestScdulUpdDAO updDAO = new AutoRemoteTestScdulUpdDAO(recvBO
                            .getPersonalUserId().getValue());

            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験スケジュール更新条件：" + updBO.toString());
            }
            updDAO.update(conn, updBO, true);

            // CWK2-0113MA 追加開始
            if (recvBO.getErrCd().isNormal()) {
                // 自動遠隔試験収集応答・エラーコード＝"0000"の場合
                // 要求管理更新
                updateRequest(conn, recvBO);
            }
            // CWK2-0113MA 追加終了

            if (!recvBO.getErrCd().isNormal()) {
                // 自動遠隔試験収集応答・エラーコード≠"0000"の場合
                // 要求管理削除
                ReqManageDeleteBO delBO = new ReqManageDeleteBO();
                delBO.setXferId(recvBO.getXferId().getValue());
                delBO.setSerialChNo(recvBO.getSerialChNo().getValue());
                delBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                delBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
                ReqManageDeleteDAO delDAO = new ReqManageDeleteDAO(recvBO.getPersonalUserId().getValue());
                delDAO.delete(conn, delBO);
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 要求管理更新です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0113 MA 対応により追加。</p>
     * @param conn コネクション
     * @param recvBO 自動遠隔試験収集応答電文取得
     * @return 更新件数
     * @throws SQLException DBアクセスエラーの場合
     */
    private int updateRequest(DBConnection conn, AutoRemoteTestCollectReplyBO recvBO) throws SQLException {

        int updCnt = 0;

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();

        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        select.column("A_SOTI_ID");
        where.stringColumn("A_XFER_ID").equal(recvBO.getXferId().getValue());
        where.shortColumn("A_SERIAL_CH_NO").equal(recvBO.getSerialChNo().getValue());
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        Iterator it = SimpleSQLExecuter.select(conn, "E_SOTI", select, where, hint).iterator();

        if (it.hasNext()) {
            UpdateClause update = new UpdateClause();
            hint.clear();
            where.clear();

            update.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
            update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
            hint.setComment(DBUtil.createUpdHintComment(PG_NAME));
            where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
            where.stringColumn("A_SOTI_ID").equal((String)((HashMap)it.next()).get("A_SOTI_ID"));

            updCnt = SimpleSQLExecuter.update(conn, "E_REQUEST", update, where, hint, false);
        }

        if (MHH.isDebug()) {
            MHH.debug("要求管理更新件数 : " + updCnt);
        }

        return updCnt;
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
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
 * $Log: AutoRemoteTestReplyAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
