package jp.co.ntt_f.ops.common.bizcomponent.eventhistory;

import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
// CWK2-0023S後 追加行
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0079FC2 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴管理機能のコンポーネントクラスです。</p>
 * <p>[詳 細] イベント履歴情報を編集し、操作履歴に登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/02 CWK2-0079FC2 対応。
 *            2006/09/11 CWK2-0092FC2 対応。
 *            2006/09/15 CWK2-0095FC2 対応。
 *            2006/12/01 CWK2-0023S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 山崎 晃 初版
 * @author 2006/08/02 山口 優 CWK2-0079FC2 ログ出力対応
 * @author 2006/09/11 山口 優 CWK2-0092FC2 ログ出力対応
 * @author 2006/09/15 山口 優 CWK2-0095FC2 ログ出力対応
 * @author 2006/12/01 山口 優 CWK2-0023S後 配信DBLINK対応
 */
public final class EventHistoryManageBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryManageBC.java,v 1.5 2017/06/26 09:36:28 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴管理機能";

    // CWK2-0092FC2 削除開始
//    /**
//     * 各処理の開始時に出力するログのメッセージIDです。
//     */
//    private static final String INFO_START = "LZ00106";
//
//    /**
//     * 各処理の終了時に出力するログのメッセージIDです。
//     */
//    private static final String INFO_END = "LZ00107";
    // CWK2-0092FC2 削除終了

    /**
     * 必須項目設定エラー時に出力するログのメッセージIDです。
     */
    private static final String ERROR_MSG_ID1 = "LZ00111";

    /**
     * データ取得エラー時に出力するログのメッセージIDです。
     */
    private static final String ERROR_MSG_ID2 = "LZ00108";

    /**
     * DBLINKフラグのキーです。
     */
    public static final String DBLINK_FLG = "DBLINK_FLG";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EventHistoryManageBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("EventHistoryManageBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public EventHistoryManageBC(BusinessComponentContext componentContext) {
        super(componentContext);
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

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 初期処理を行います。</p>
//     * <p>[詳 細] 開始ログを出力します。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @throws BusinessComponentException 初期処理実行に失敗した場合
//     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
//     */
//    protected void init(BusinessComponentContext context)
//            throws BusinessComponentException, EscapeBusinessComponentException {
//
//        AbstractCsMessage req = (AbstractCsMessage) context
//            .get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);
//
//        // 開始ログ
//        InformationLogHelper infoLogHelper = new InformationLogHelper();
//        infoLogHelper.setExecutorName(FUNCTION_NAME);
//        infoLogHelper.setUserId(req.getUserId());
//        infoLogHelper.setMessageId(INFO_START);
//        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
//        infoLogHelper.writeLog();
//
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] イベント操作履歴要求電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 操作履歴登録パラメータ取得
        EventHistoryManageBO reqBO =
            (EventHistoryManageBO) context.get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);

        // メッセージ置換文字列
        String[] msgStr = null;

        if (reqBO.getMessageId() == null) {
            msgStr = new String[]{"messageId", reqBO.getMessageId()};
        } else if (reqBO.getItemNumId() == null) {
            msgStr = new String[]{"itemNumId", reqBO.getItemNumId()};
        } else if (reqBO.getPersonalUserName() == null) {
            msgStr = new String[]{"personalUserName", reqBO.getPersonalUserName()};
        } else if (reqBO.getSenderIpAddress() == null) {
            msgStr = new String[]{"senderIpAddress", reqBO.getSenderIpAddress()};
        } else if (reqBO.getUserId() == null) {
            msgStr = new String[]{"userId", reqBO.getUserId()};
        }
        if (msgStr != null) {
            // 必須入力項目に設定されていない項目が存在する場合
            // CWK2-0079FC2 修正開始
//            writeWarningLog(context, ERROR_MSG_ID1, msgStr);
            writeErrorLog(context, ERROR_MSG_ID1, msgStr);
            // CWK2-0079FC2 修正終了
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] イベント履歴管理機能を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // イベント内容
        String eventContents = null;

        // イベント種別
        int eventSbt = 0;

        // メッセージ置換文字列
        String[] msgStr = null;

        // DBLink名称
        String dbLink = null;

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // 操作履歴登録パラメータ取得
        EventHistoryManageBO reqBO =
            (EventHistoryManageBO) context.get(
                    EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);

        // DBLink名称取得
        dbLink = reqBO.getDblinkNm();

        if (MHH.isDebug()) {
            MHH.debug("DBLink名称 = " + dbLink);
        }

        // イベント内容検索キー取得(電文ＩＤ＋項番ＩＤ)
        String eventContentsKey = reqBO.getMessageId().concat(reqBO.getItemNumId());

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // イベント内容の取得
            // 汎用コードマスタよりイベント内容を取得し、
            // 指定された置換パラメータより値の設定を行なう。
            Iterator eventInfo = MultipurpCodeManager.getMultipurpCodeIt(
                                conn,
                                MultipurpCodeManager.EVENT_HISTORY,
                                eventContentsKey);
            HashMap map = null;
            if (eventInfo != null) {
                map = (HashMap)eventInfo.next();
                // イベント内容検索キーを使用しイベント内容検索情報の取得を行なう
                eventContents = (String)map.get("A_CODE_PROP_NM");
                eventSbt = Integer.parseInt((String)map.get("A_CODE_PROP3"));
            } else {
                // イベント履歴管理情報がデータなしの場合、処理を終了する。

                // ログメッセージ置換文字列を取得
                msgStr = new String[]{
                        "E_MULTIPURP_CODE",
                        "A_MULTCODE_ID = " + MultipurpCodeManager.EVENT_HISTORY
                            + ", A_CODE_PROP = " + eventContentsKey};

                // CWK2-0095FC2 修正行
//                writeWarningLog(context, ERROR_MSG_ID2, msgStr);
                writeErrorLog(context, ERROR_MSG_ID2, msgStr);
                throw new EscapeBusinessComponentException();
            }

            // 置換処理実行
            eventContents = MessageFormat.format(eventContents, reqBO.getEventContentsValues());

            // イベント内容の再設定
            reqBO.setEventNaiyo(eventContents);

            // イベント種別の再設定
            reqBO.setEventSbt(eventSbt);

            // ＤＢリンク設定がある場合、DBLINK_FLGを設定する
            if (dbLink != null) {
                // DBLinkフラグ
                context.put(DBLINK_FLG, Boolean.valueOf(true));
            }

            if (MHH.isDebug()) {
                MHH.debug("DBLinkフラグ =" + context.get(DBLINK_FLG));
            }

            // ユーザ区分名称を設定します。
            setUserkbnNm(conn, reqBO);

            // 操作履歴登録処理を行なう。
            insertEventHistoryManage(conn, reqBO);

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 終了処理を行います。</p>
//     * <p>[詳 細] 終了ログを出力します。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @throws BusinessComponentException 終了処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
//     */
//    protected void fin(BusinessComponentContext context)
//            throws BusinessComponentException, EscapeBusinessComponentException {
//
//        AbstractCsMessage req = (AbstractCsMessage) context
//                        .get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);
//
//        // 終了ログ
//        InformationLogHelper infoLogHelper = new InformationLogHelper();
//        infoLogHelper.setExecutorName(FUNCTION_NAME);
//        infoLogHelper.setUserId(req.getUserId());
//        infoLogHelper.setMessageId(INFO_END);
//        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
//        infoLogHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] ユーザ区分名称設定処理です。</p>
     * <p>[詳 細] ユーザ区分名称が未設定、ユーザ区分CDが設定の場合、ユーザ区分名称を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 操作履歴登録パラメータ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void setUserkbnNm(
            DBConnection conn,
            EventHistoryManageBO recvBO)
            throws SQLException {

        // ユーザ区分名称が未設定、ユーザ区分CDが設定の場合、ユーザ区分名称を取得します。
        if (recvBO.getUserkbnNm() == null
                && recvBO.getUserKbnCd() != NullValueConstants.INT_NULL) {
            SelectClause selClause = new SelectClause();
            WhereClause where = new WhereClause();
            OrderByClause ordClause = new OrderByClause();
            HintClause hintClauseSel = new HintClause();

            // ヒント句です。
            hintClauseSel.clear();
            hintClauseSel.setComment(HINT);

            // 簡易SELECT文を発行します。
            selClause.clear();
            where.clear();
            ordClause.clear();
            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_USERKBN_NM");
            // 検索条件です。
            where.intColumn("A_USERKBN_CD").equal(recvBO.getUserKbnCd());

            // SQL文を発行します。
            Iterator it = SimpleSQLExecuter.select(
                    conn, "E_USERKBN", selClause, where, ordClause, hintClauseSel).iterator();

            while (it.hasNext()) {
                // SQL実行結果をHashMapにキャストし格納します。
                HashMap data = (HashMap)it.next();
                // 実行結果からユーザ区分名称を取得します。
                String userkbnNm = String.valueOf(data.get("A_USERKBN_NM"));
                // ユーザ区分名称を設定します。
                recvBO.setUserkbnNm(userkbnNm);
            }
        }
    }

    /**
     * <p>[概 要] 操作履歴情報登録処理機能です。</p>
     * <p>[詳 細] 操作情報テーブルにイベント履歴管理情報の登録処理を行なう。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 操作履歴登録パラメータ
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    private int insertEventHistoryManage(
            DBConnection conn,
            EventHistoryManageBO recvBO)
            throws SQLException {

        // CWK2-0023S後 修正開始
//        InsertEventDAO dao =
//                new InsertEventDAO(recvBO.getUserId());
        IInsertDataAccessObject dao = null;
        if (recvBO.getDblinkNm() != null) {
            dao = new NonCacheInsertEventDAO(recvBO.getUserId());
        } else {
            dao = new InsertEventDAO(recvBO.getUserId());
        }
        // CWK2-0023S後 修正終了

        return dao.insert(conn, recvBO);
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param msgID 警告メッセージＩＤ
     * @param msgStr メッセージ置換文字列
     */
    private void writeWarningLog(BusinessComponentContext context, String msgID, String[] msgStr) {

        AbstractCsMessage req =
            (AbstractCsMessage) context.get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgID);
        logHelper.setMessageValues(msgStr);
        logHelper.writeLog();
    }

    // CWK2-0079FC2 追加開始
    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0079FC2 対応により追加。</p>
     * @param context コンテキスト
     * @param msgID 警告メッセージＩＤ
     * @param msgStr メッセージ置換文字列
     */
    private void writeErrorLog(BusinessComponentContext context, String msgID, String[] msgStr) {

        AbstractCsMessage req =
            (AbstractCsMessage) context.get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgID);
        logHelper.setMessageValues(msgStr);
        logHelper.writeLog();
    }
    // CWK2-0079FC2 追加終了
}

/*
 * $Log: EventHistoryManageBC.java,v $
 * Revision 1.5  2017/06/26 09:36:28  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
