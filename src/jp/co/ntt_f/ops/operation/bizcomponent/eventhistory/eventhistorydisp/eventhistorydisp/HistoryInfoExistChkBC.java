package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorydisp.eventhistorydisp;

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
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorydisp.eventhistorydisp.HistoryInfoExistChkBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴情報表示のビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2005/07/31 H0102-0014 対応。</P>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class HistoryInfoExistChkBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HistoryInfoExistChkBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴情報表示ビジネスコンポーネント";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "HistoryInfoExistChkBC";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(HistoryInfoExistChkBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("EventDispBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public HistoryInfoExistChkBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        // リクエストBOです。
        HistoryInfoExistChkBO req = (HistoryInfoExistChkBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBOです。
        HistoryInfoExistChkBO res = req;
        // ユーザIDを取得します。
        String userId = req.getUserId();

        // 開始ログを出力します。
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

        try {
            // 関連ファイル情報取得
            boolean fileFailureFlg = chkRelatedFileExist((DBConnection)context.get(DB_CONNECTION_KEY), req);
            boolean idFailureFlg = chkTaiouRirekiExist((DBConnection)context.get(DB_CONNECTION_KEY), req);

            // 処理結果を判定
            if (fileFailureFlg && idFailureFlg) {
                // チェック結果が正常の場合
                res.setProcessResult(ProcessResultConstants.NORMAL);
            } else {
                // チェック結果が異常の場合
                res.setProcessResult(ProcessResultConstants.ERROR);
                res.setDialogMessageId("CH00008");
                res.setMessageKind(AbstractSupportRequestMsgBO.MESSAGE_KIND_QUESTION);
                res.setButtonKind(AbstractSupportRequestMsgBO.BUTTON_KIND_YESNO);
                throw new EscapeBusinessComponentException();
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);

        } finally {

            //コンテキストに登録します。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            //終了ログを出力します。
            writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);
        }
    }

    /**
     * <p>[概 要] 関連ファイルの存在チェックを行います。</p>
     * <p>[詳 細] 関連付けされているファイルが、DBに存在するかをチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 対応基本ビジネスオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセス異常
     */
    private boolean chkRelatedFileExist(DBConnection conn, HistoryInfoExistChkBO reqBo)
        throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("■■■■■関連ファイル存在チェック処理 開始■■■■■");
        }

        // 処理結果
        boolean checkResult = true;
        // SQL生成部品
        WhereClause where     = new WhereClause();
        HintClause hint       = new HintClause();

        // ヒント句
        hint.setComment(HINT);
        for (int i = 0; i < reqBo.getCount(); i++) {

            // 対応履歴ID
            long taiouRId = reqBo.getTaiouRId()[i];
            // 連絡・配信履歴ID
            long renHaisnSId = reqBo.getRenHaisnSId()[i];
            // 関連付け有無フラグ
            boolean fileExistFlg = reqBo.getRelatedFileExistFlg()[i];

            // 関連ファイルの関連付けが無い場合は無視
            if (!fileExistFlg) {
                continue;
            }

            // WHERE句の作成
            where.clear();
            if (taiouRId != NullValueConstants.LONG_NULL) {
                // 対応履歴ＩＤを条件に追加
                where.longColumn("A_TAIOU_RID").equal(taiouRId);
            }
            if (renHaisnSId != NullValueConstants.LONG_NULL) {
                // 連絡・情報配信履歴ＩＤを条件に追加
                where.longColumn("A_REN_HAISN_S_ID").equal(renHaisnSId);
            }

            // SQL実行して件数をチェック
            if (SimpleSQLExecuter.selectCount(conn, "E_TAIO_TENP", where, hint) == 0) {
                checkResult = false;
                break;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("チェック結果:" + (checkResult ? "正常" : "異常"));
            MHH.debug("■■■■■関連ファイル存在チェック処理 終了■■■■■");
        }

        return checkResult;
    }

    /**
     * <p>[概 要] 対応履歴IDが存在するかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 対応基本ビジネスオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセス異常
     */
    private boolean chkTaiouRirekiExist(DBConnection conn, HistoryInfoExistChkBO reqBo)
        throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("■■■■■対応履歴存在チェック処理 開始■■■■■");
        }

        // 処理結果
        boolean checkResult = true;
        // SQL生成部品
        WhereClause where     = new WhereClause();
        HintClause hint       = new HintClause();

        // ヒント句
        hint.setComment(HINT);
        for (int i = 0; i < reqBo.getCount(); i++) {

            // 対応履歴ID
            long taiouRId = reqBo.getTaiouRId()[i];

            // 対応履歴IDが無い場合は無視
            if (taiouRId == NullValueConstants.LONG_NULL || taiouRId <= 0) {
                continue;
            }

            // WHERE句の作成
            where.clear();
            where.longColumn("A_TAIOU_RID").equal(taiouRId);

            // SQL実行して件数をチェック
            if (SimpleSQLExecuter.selectCount(conn, "E_TAIOUR", where, hint) == 0) {
                checkResult = false;
                break;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("チェック結果:" + (checkResult ? "正常" : "異常"));
            MHH.debug("■■■■■対応履歴存在チェック処理 終了■■■■■");
        }

        return checkResult;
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
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
     * @param userId    ユーザID
     */
    public void writeLog(BusinessComponentContext context, String functionName,
            String messageId, String className, String userId) {
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param userId    ユーザID
     */
    public void writeErrorLog(Exception e,  String functionName,
            String messageId, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }
}

/*
 * $Log: HistoryInfoExistChkBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */