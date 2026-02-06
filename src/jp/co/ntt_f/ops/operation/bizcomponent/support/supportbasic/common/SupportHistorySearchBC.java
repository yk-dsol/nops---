package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0180 PT2 修正開始
//import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0180 PT2 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportHistoryOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応履歴検索のビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] CWK2-0164 SP,CWK2-0165 SP 対応により追加。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/29 CWK2-0180 PT2 対応。
 * 　  　　　 2008/05/21 故障管理ID:0000425 対応。</p>
 * <p>Copyright(c) 2006,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山口 優 初版
 * @author 2006/06/29 山口 優 CWK2-0180 PT2 ＤＢタイムアウト値
 * @author 2008/05/21 阿部 雄太 故障管理ID:0000425 対応
 */
public class SupportHistorySearchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportHistorySearchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応履歴情報取得共通処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportHistorySearchBC.class);

    /**
     * コード値です。
     */
    private static final String CODE_PROP = "1";

    /**
     * 汎用コードマスタが不正のエラーです。
     */
    private static final String MULTI_ERROR = "LZ00120";

    /**
     * デフォルト件数制限値です。
     */
    private static final int DEFAULT_LIMIT = 5000;

    // CWK2-0180 PT2 追加開始
    /**
     * タイムアウト時のダイアログメッセージIDです。
     */
    private static final String QUERY_TIMEOUT_MSG = "CZ00128";

    /**
     * タイムアウト時のログメッセージIDです。
     */
    private static final String QUERY_TIMEOUT_LOG = "LZ00121";

    /**
     * クエリタイムアウト取得キーです。
     */
    private static final String QUERY_TIMEOUT_KEY = "QUERY_TIMEOUT";
    // CWK2-0180 PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportHistorySearchBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug("=> 対応履歴検索処理 start");
        }

        // リクエストBOです。
        SupportInfoReqBO req = (SupportInfoReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBOです。
        SupportInfoResBO res = new SupportInfoResBO(req);

        // Connection
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // CWK2-0180 PT2 追加開始
        // QueryTimeOut
        int queryTimeOut = ((Integer)context.get(QUERY_TIMEOUT_KEY)).intValue();
        // CWK2-0180 PT2 追加終了

        try {

            // 検索モードから件数取得かデータ取得か判断する
            if (req.getSearchMode() == SupportInfoReqBO.SEARCH_COUNT_BASIC
                    || req.getSearchMode() == SupportInfoReqBO.SEARCH_COUNT_SERACH) {

                // 監視エリア外の場合は帳票印刷がないため
                // 対応情報一覧及び対応情報検索一覧の時のみ件数取得処理を行う

                // 汎用コードマスタから画面表示制限件数取得
                res.setLimitCount(getLimitCount(conn, req));

                // 対応履歴の件数を取得
                SupportHistoryCountDAO dao = new SupportHistoryCountDAO();
                // CWK2-0180 PT2 追加行
                dao.setQueryTimeOut(queryTimeOut);
                int historyCnt = dao.selectCount(conn, req);

                // 対応基本の件数
                int baseCnt = req.getTaiouIdList().length;

                // 対応履歴件数と対応基本件数を加算した値を設定
                res.setInfoListCount(historyCnt + baseCnt);

                if (MHH.isDebug()) {
                    MHH.debug("検索モード：" + req.getSearchMode());
                    MHH.debug("画面表示制限件数取得：" + res.getLimitCount());
                    MHH.debug("対応基本件数：" + baseCnt);
                    MHH.debug("対応履歴件数：" + historyCnt);
                    MHH.debug("合計件数：" + res.getInfoListCount());
                }

            } else {
                // 対応履歴一覧を取得
                res.setTaiouRirekiMap(getHistoryList(conn, req, queryTimeOut));
            }

            // 正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            // コンテキストに登録します。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        } catch (SQLException sqle) {
            // CWK2-0180 PT2 追加開始
            if (sqle.getErrorCode() == 1013) {
                // エラーログ出力
                // 故障管理ID:0000425 変更開始
                //ErrorLogHelper logHelper = new ErrorLogHelper();
                WarningLogHelper logHelper = new WarningLogHelper();
                // 故障管理ID:0000425 変更終了
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(QUERY_TIMEOUT_LOG);
                logHelper.writeLog();
                // エラー電文
                res.setDialogMessageId(QUERY_TIMEOUT_MSG);
                res.setDialogMessage(MessageHandlerUtil.getMessage(QUERY_TIMEOUT_MSG));
                res.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
            // CWK2-0180 PT2 追加完了
            throw new BusinessComponentException(sqle.getMessage(), sqle);

        }

        if (MHH.isDebug()) {
            MHH.debug("=> 対応履歴検索処理 end");

        }
    }

    /**
     * <p>[概 要] 画面表示制限件数取得処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 画面表示制限件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    private int getLimitCount(DBConnection conn, IBusinessObject bo) throws SQLException {

        int limitCount = NullValueConstants.INT_NULL;

        SupportInfoReqBO req = (SupportInfoReqBO) bo;

        try {

            limitCount = Integer.parseInt(MultipurpCodeManager.getMultipurpCode(
                    conn, MultipurpCodeManager.DISP_LIMIT_COUNT, CODE_PROP, MultipurpCodeManager.CODE_PROP1));

            // 汎用コードマスタから取得した値が0以下ならばエラーログを出力し、デフォルト値を代入
            if (limitCount <= 0) {
                // エラーログ出力
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(MULTI_ERROR);
                logHelper.setMessageValues(new Object[] {MultipurpCodeManager.DISP_LIMIT_COUNT });
                logHelper.writeLog();

                // デフォルトで5000を入れる
                limitCount = DEFAULT_LIMIT;
            }

        } catch (NumberFormatException e) {
            // 不正値の場合
            // エラーログ出力
            WarningLogHelper logHelper = new WarningLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(req.getUserId());
            logHelper.setMessageId(MULTI_ERROR);
            logHelper.setMessageValues(new Object[] {MultipurpCodeManager.DISP_LIMIT_COUNT });
            logHelper.writeLog();
            // デフォルトで5000を入れる
            limitCount = DEFAULT_LIMIT;
        }
        return limitCount;

    }

    /**
     * <p>[概 要] 対応履歴一覧取得処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @param queryTimeOut DBタイムアウト値
     * @return 対応履歴一覧
     * @throws SQLException データベースアクセスエラーの場合
     */
    // CWK2-0180 PT2 修正行
//    private Map getHistoryList(DBConnection conn, IBusinessObject bo) throws SQLException {
    private Map getHistoryList(DBConnection conn, IBusinessObject bo, int queryTimeOut) throws SQLException {

        SupportInfoReqBO req = (SupportInfoReqBO) bo;

        // CWK2-0180 PT2 修正開始
//        ISelectDataAccessObject dao = new SupportHistoryListDAO();
        SupportHistoryListDAO dao = new SupportHistoryListDAO();
        dao.setQueryTimeOut(queryTimeOut);
        // CWK2-0180 PT2 修正終了

        List historyList = (List) dao.select(conn, req);
        Map wkMap = new HashMap();

        if (historyList != null) {
            long taiouId = NullValueConstants.LONG_NULL;
            List list = null;
            for (int i = 0; i < historyList.size(); i++) {
                SupportHistoryOutputBO historyBO = (SupportHistoryOutputBO) historyList.get(i);
                if (historyBO.getTaiouId() != taiouId) {
                    if (list != null) {
                        wkMap.put(new Long(taiouId), list);
                    }

                    taiouId = historyBO.getTaiouId();
                    list = new ArrayList();
                }
                list.add(historyBO);
            }
            if (list != null) {
                wkMap.put(new Long(taiouId), list);
            }
        }
        return wkMap;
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
 * $Log: SupportHistorySearchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
