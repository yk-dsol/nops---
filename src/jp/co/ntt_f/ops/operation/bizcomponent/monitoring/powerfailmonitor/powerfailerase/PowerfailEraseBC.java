package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailmonitor.powerfailerase;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailerase.PowerfailEraseDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailerase.PowerfailEraseReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailerase.PowerfailEraseRsltMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailmonitor.common.PowerfailMonitorDBUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電消去処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 停電消去処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/22 松宮 亜希 初版
 */
public final class PowerfailEraseBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailEraseBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名（処理名）：停電消去処理
     */
    private static final String FUNCTION_NAME = "停電消去処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(PowerfailEraseBC.class);

    /**
     * ログ用のエラーメッセージＩＤ（激甚状態取得できず）です。
     */
    private static final String NO_OPC_SVRE_FLAG_LOG = "LA01008";

    /**
     * ログ用のエラーメッセージＩＤ（激甚切替・切戻中）です。
     */
    private static final String OPC_SVRE_FLAG_LOG = "LA01009";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "PowerfailEraseBC";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * ビル停電管理の検索結果が 0、または排他取得エラーの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_NODATA = "CA01022";

    /**
     * イベント履歴登録共通処理の起動判定フラグを格納するKEYです。
     */
    private static final String EVENT_ADD_KEY = "EVENT_ADD_KEY";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public PowerfailEraseBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }

    /**
     * <p>[概 要] 停電消去処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 停電消去処理に失敗した場合
     * @throws EscapeBusinessComponentException 停電消去処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 停電消去要求電文取得
        PowerfailEraseReqMsgBO request = (PowerfailEraseReqMsgBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 停電消去応答電文を設定する。
        PowerfailEraseRsltMsgBO response =
                new PowerfailEraseRsltMsgBO(request);

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 激甚状態の取得
            boolean operationFlg = getGekijinFlg(context, conn, request, response);

            // 正常に取得出来た場合（激甚状態判定フラグがtrueの場合）のみ以下の処理を行う
            if (operationFlg) {

                List detailList = request.getPowerfailEraseDetailList();
                int size = detailList.size();
                String userId = request.getUserId();

                for (int i = 0; i < size; i++) {

                    PowerfailEraseDetailBO detailBO = (PowerfailEraseDetailBO) detailList.get(i);

                    // ビル停電管理の排他取得
                    BilTeidenMngEraseBO eraseBO = getBilTeidenMngNowait(conn, userId, detailBO);

                    if (eraseBO != null) {
                        if (detailBO.getSaiTkeihoHatId() == eraseBO.getSaiTkeihoHatId()) {
                            // ビル停電管理の排他取得に成功し、かつ要求電文の最新発生
                            // 警報ＩＤとビル停電管理の最新発生警報ＩＤが一致した場合
                            // のみビル停電管理を削除する
                            deleteBilTeidenMng(conn, detailBO);
                        } else {
                            // 要求電文の最新発生警報ＩＤとビル停電管理の最新発生警報
                            // ＩＤが一致しない場合はビル停電管理を削除できない
                            throw new EscapeBusinessComponentException();
                        }
                    }
                }
            }
            // 処理結果に「正常」を設定する
            response.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, response);

            // イベント履歴登録共通処理起動判定フラグをコンポーネントコンテキストに格納
            context.put(EVENT_ADD_KEY, new Boolean(operationFlg));

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (EscapeBusinessComponentException e) {

            // 警告情報を結果電文へ格納
            response.setDialogMessageId(MESSAGE_ID_NODATA);
            response.setDialogMessage(MessageHandlerUtil
                            .getMessage(MESSAGE_ID_NODATA));
            response.setProcessResult(ProcessResultConstants.ERROR);
            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, response);

            throw e;
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 激甚状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn ＤＢコネクション
     * @param request 停電消去要求電文
     * @param response 停電消去応答電文
     * @return 激甚状態判定フラグ
     * @throws BusinessComponentException 激甚状態が取得できなかった場合
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private boolean getGekijinFlg(
            BusinessComponentContext context,
            DBConnection conn,
            PowerfailEraseReqMsgBO request,
            PowerfailEraseRsltMsgBO response)
    throws BusinessComponentException, SQLException {

        // 激甚状態判定フラグ
        boolean operationFlg = true;

        // 激甚状態を取得
        int gekijinFlg = OpcStateManager.getGekijinFlg(conn, request.getOpcSbtCd());

        // 激甚状態が取得できなかった場合
        if (gekijinFlg == NullValueConstants.INT_NULL) {
            // ログ出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(request.getUserId());
            logHelper.setMessageId(NO_OPC_SVRE_FLAG_LOG);
            logHelper.writeLog();

            // コンポーネント実行例外処理で終了
            throw new BusinessComponentException(MessageHandlerUtil.getMessage(NO_OPC_SVRE_FLAG_LOG));
        }

        // 激甚状態が想定外（「通常運用中」「激甚運用中」以外）の場合
        if ((gekijinFlg != GekijinFlgConstants.USUALLY_OPERATION)
                && (gekijinFlg != GekijinFlgConstants.SEVERE_OPERATION)) {
            if (MHH.isDebug()) {
                MHH.debug("激甚状態 = " + gekijinFlg);
            }
            // ログ出力
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(request.getUserId());
            logHelper.setMessageId(OPC_SVRE_FLAG_LOG);
            logHelper.writeLog();

            // 激甚状態判定フラグにfalseを設定
            operationFlg = false;
        }
        return operationFlg;
    }

    /**
     * <p>[概 要] ビル停電管理消去情報を排他取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザＩＤ
     * @param detailBO 停電消去詳細情報
     * @return ビル停電管理消去情報
     * @throws SQLException ビル停電管理の取得に失敗した場合
     * @throws EscapeBusinessComponentException ビル停電管理の取得に失敗した場合
     */
    private BilTeidenMngEraseBO getBilTeidenMngNowait(
            DBConnection conn,
            String userId,
            PowerfailEraseDetailBO detailBO)
    throws SQLException, EscapeBusinessComponentException {

        BilTeidenMngEraseBO resultBO = null;

        try {
            // ビル停電管理消去情報取得条件格納クラス
            BilTeidenMngEraseBO eraseBO = new BilTeidenMngEraseBO();

            eraseBO.setBillId(detailBO.getBillId());                    // ビルＩＤ
            eraseBO.setSotiId(detailBO.getSotiId());                    // 監視装置ＩＤ

            BilTeidenMngEraseInfoGetDAO dao = new BilTeidenMngEraseInfoGetDAO(userId);

            List bilTeidenLst = (List) dao.select(conn, eraseBO);

            // ビル停電管理消去情報の取得件数は常に０か１となる
            if (!bilTeidenLst.isEmpty()) {
                resultBO = (BilTeidenMngEraseBO)bilTeidenLst.get(0);
            }
        } catch (SQLException e) {

            // リソースビジーの場合
            if (PowerfailMonitorDBUtil.isCauseDbLock(e)) {
                throw new EscapeBusinessComponentException();
            }
            throw e;
        }

        return resultBO;
    }

    /**
     * <p>[概 要] ビル停電管理を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param detailBO 停電消去詳細情報
     * @throws SQLException ビル停電管理の削除に失敗した場合
     */
    private void deleteBilTeidenMng(
            DBConnection conn,
            PowerfailEraseDetailBO detailBO)
    throws SQLException {

        HintClause hintClauseDel = new HintClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        hintClauseDel.setComment(HINT_DEL);
        // アクセスパスの設定
        hintClauseDel.setAccessPath("INDEX(E_BILTEIDEN_MNG E_BILTEIDEN_MNG_U1)");

        // 検索条件
        // ビルＩＤ
        where.stringColumn("A_BILL_ID").equal(detailBO.getBillId());
        // 監視装置ＩＤ
        where.stringColumn("A_SOTI_ID").equal(detailBO.getSotiId());

        // ビル停電管理Ｅｎ
        SimpleSQLExecuter.delete(conn, "E_BILTEIDEN_MNG", where, hintClauseDel);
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
 * $Log: PowerfailEraseBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
