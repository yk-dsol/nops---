package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メーカ公開テーブル登録クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/15 CWK2-0154 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/06/15 武正 貴嗣 CWK2-0154 PT2 処理結果の設定修正
 */
public class SComMakerOpenEntryBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComMakerOpenEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "メーカ公開テーブル登録";

    /**
     * 対応基本ＩＤが存在しない状態で登録・更新しようとした場合のメッセージＩＤ
     */
    // CWK2-0154 PT2 修正開始
//    private static final String NO_TAIOUID_ERR_MESSAGE = "CF33003";
    private static final String NO_TAIOUID_ERR_MESSAGE = "CZ00121";
    // CWK2-0154 PT2 修正終了

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComMakerOpenEntryBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("SComMakerOpenEntryBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComMakerOpenEntryBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] メーカ公開テーブルの登録、更新を行います。</p>
     * <p>[詳 細] リクエストが0件だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // BO定義
        SComMakerOpenEntryReqBO reqBO = null;
        SComMakerOpenEntryResBO resBO = null;

        try {
            // 処理結果
            int iResult = 0;

            // コネクションの取得
            DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

            // 電文からリクエストBOを取得
            reqBO = (SComMakerOpenEntryReqBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // レスポンスBOのインスタンスを作成
            resBO = new SComMakerOpenEntryResBO(reqBO);

            // 対応基本ＩＤの存在チェックフラグ
            boolean taiouIdFlg = true;
            // 対応基本ＩＤの存在チェック
            taiouIdFlg = checkTaiouId(conn, reqBO);
            // 対応基本ＩＤが存在するなら、ＤＢアクセスを行う。
            if (taiouIdFlg) {
                // メーカ公開テーブルに登録
                iResult = insert(conn, reqBO);

                // 対応基本テーブルを更新
                SComPublishChangeBO changeBo = new SComPublishChangeBO(reqBO);
                changeBo.setTaiouId(reqBO.getTaiouId());
                changeBo.setProcessDiv(SComPublishChangeBO.PROCESS_MAKER_OPEN);
                componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, changeBo);
                SComPublishChangeBC changeBc = new SComPublishChangeBC(componentContext);
                changeBc.action();

            } else {
                // 対応基本ＩＤがないならエラーとする。
                resBO.setDialogMessageId(NO_TAIOUID_ERR_MESSAGE);
                // CWK2-0154 PT2 修正開始
//                resBO.setDialogMessage(
//                        MessageHandlerUtil.getMessage(NO_TAIOUID_ERR_MESSAGE, new String[]{"公開"}));
                resBO.setDialogMessage(MessageHandlerUtil.getMessage(NO_TAIOUID_ERR_MESSAGE));
                // CWK2-0154 PT2 修正終了
                resBO.setProcessResult(ProcessResultConstants.ERROR);
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
                // 終了
                return;
            }

            // 正常終了の場合
            resBO.setResult(iResult);
            // CWK2-0154 PT2 追加行
            resBO.setProcessResult(ProcessResultConstants.NORMAL);

            // BusinessComponentContextにBOを登録します。
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] メーカがすでに公開済みであるかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   DBコネクション
     * @param makerCd メーカコード
     * @param taiouId 対応基本ID
     * @return 登録件数
     * @throws SQLException データベースアクセスエラー
     */
    private boolean checkMakerPublished(DBConnection conn, int makerCd, long taiouId) throws SQLException {

        HintClause hintClause = new HintClause();
        hintClause.setComment(HINT);
        SelectClause select = new SelectClause();
        WhereClause where     = new WhereClause();

        // SELECT文の項目です。
        select.column("A_MAKER_ID");

        // 検索条件です。
        where.intColumn("A_MAKER_CD").equal(makerCd);
        where.longColumn("A_TAIOU_ID").equal(taiouId);

        // SQL文を発行し検索結果リストに追加します。
        List result = (List)SimpleSQLExecuter.select(conn, "E_MAKERKOUKAI", select, where, hintClause);

        // 公開済みであるならtrue 未公開であるならfalseを返す
        return result.size() != 0 ? true : false;
    }

    /**
     * <p>[概 要] メーカ公開テーブルに登録するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   DBコネクション
     * @param reqbo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラー
     */
    private int insert(DBConnection conn, SComMakerOpenEntryReqBO reqbo) throws SQLException {

        // 登録するレコードのリスト
        List list = reqbo.getRecordList();

        // 1レコードを表すMAP
        HashMap record = null;

        // 登録件数
        int count = 0;

        // ヒント句の設定
        HintClause hintClauseIns = new HintClause();
        hintClauseIns.setComment(HINT);

        // insert
        InsertClause insClause = new InsertClause();

        for (int i = 0; i < list.size(); i++) {
            // 情報をクリア
            insClause.clear();

            // レコードを取得
            record = (HashMap)list.get(i);

            String makerCd = (String)record.get(SComMakerOpenEntryReqBO.MAKER_CD_KEY);
            String makerNm = (String)record.get(SComMakerOpenEntryReqBO.MAKER_NM_KEY);

            // メーカが既に公開済みであるかどうかをチェックする
            if (checkMakerPublished(conn, Integer.parseInt(makerCd), reqbo.getTaiouId())) {
                // 公開済みであるなら登録は行わない
                continue;
            }

            insClause.longColumn("A_MAKER_ID").setValue(OracleSequenceGenerator.nextLongValue(conn, "A_MAKER_ID_SEQ"));
            if (reqbo.getTaiouId() != NullValueConstants.LONG_NULL) {
                insClause.longColumn("A_TAIOU_ID").setValue(reqbo.getTaiouId());
            } else {
                insClause.longColumn("A_TAIOU_ID").setNull();
            }
            if (makerCd != null) {
                insClause.intColumn("A_MAKER_CD").setValue(Integer.parseInt(makerCd));
            } else {
                insClause.intColumn("A_MAKER_CD").setNull();
            }
            if (makerNm != null) {
                insClause.stringColumn("A_MAKER_NM").setValue(makerNm);
            } else {
                insClause.stringColumn("A_MAKER_NM").setNull();
            }
            insClause.timestampColumn("A_REC_TIMESTAMP").setValue(new Timestamp((new Date()).getTime()));
            if (reqbo.getUserId() != null) {
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqbo.getUserId());
            } else {
                insClause.stringColumn("A_REC_UPDATE_ID").setNull();
            }
            count += SimpleSQLExecuter.insert(conn, "E_MAKERKOUKAI", insClause, hintClauseIns);
        }

        return count;
    }

    /**
     * <p>[概 要] 対応基本ID の存在チェックを行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 存在チェック結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public boolean checkTaiouId(DBConnection conn, SComMakerOpenEntryReqBO bo)
            throws SQLException {

        SupportBasicJudgeDAO dao = new SupportBasicJudgeDAO();
        SupportBasicJudgeBO judgeBo = new SupportBasicJudgeBO();

        // リクエストに設定されている対応基本ＩＤをチェック用ＢＯに設定
        judgeBo.setTaiouId(bo.getTaiouId());
        judgeBo.setUserId(bo.getUserId());

        List lst = new ArrayList();
        lst = (List)dao.select(conn, judgeBo);

        return lst.size() == 0 ? false : true;
    }

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     * @param msgValues ログ出力編集パラメータ
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        AbstractLogHelper logHelper = null;
        if (logLevel == MessageHandler.FATAL) {
            logHelper = new FatalErrorLogHelper();
        } else if (logLevel == MessageHandler.ERROR) {
            logHelper = new ErrorLogHelper();
        } else if (logLevel == MessageHandler.WARNING) {
            logHelper = new WarningLogHelper();
        } else if (logLevel == MessageHandler.INFO) {
            logHelper = new InformationLogHelper();
        } else {
            return;
        }
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        if (msgValues != null) {
            logHelper.setMessageValues(msgValues);
        }
        logHelper.writeLog();
    }
    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId) {
        writeLog(context, logLevel, msgId, null);
    }
}

/*
 * $Log: SComMakerOpenEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
