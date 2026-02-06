package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.MeasInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.MeasInfoGetReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 計測情報検索処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/03 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/03 原口 雅則 初版
 */
final class MeasInfoSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoSrchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：計測情報検索処理
     */
    private static final String FUNCTION_NAME = "計測情報検索処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(MeasInfoSrchBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MeasInfoSrchBC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public MeasInfoSrchBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }

    /**
     * <p>[概 要] 計測情報検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 計測情報検索処理に失敗した場合
     * @throws EscapeBusinessComponentException 計測情報検索処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 要求電文取得
        MeasInfoGetReqMsgBO request = (MeasInfoGetReqMsgBO) context
            .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 応答電文を設定
        MeasInfoGetReplyMsgBO response = (MeasInfoGetReplyMsgBO) request.getResponseMessage();

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            int count = getMeasInfoCount(conn, request);

            if (MHH.isDebug()) {
                MHH.debug("取得件数 = " + count);
            }

            // 取得結果を応答電文に設定
            response.setResult(count > 0);

            // 処理結果に「正常」を設定する
            response.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, response);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 計測情報件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 計測情報取得要求電文
     * @throws SQLException 計測情報の取得に失敗した場合
     * @return 計測情報の件数
     */
    private int getMeasInfoCount(DBConnection conn, MeasInfoGetReqMsgBO request)
    throws SQLException {

        HintClause hint = new HintClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        // アクセスパスの設定
        hint.setAccessPath("INDEX(E_KEISOKU E_KEISOKU_N1)");

        // 検索条件
        where.stringColumn("A_SOTI_ID").equal(request.getSotiId());

        // 処理実行
        return SimpleSQLExecuter.selectCount(conn, "E_KEISOKU", where, hint);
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
 * $Log: MeasInfoSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
