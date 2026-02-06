package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 故障カード情報削除クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/15 CWK2-0154 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/06/15 武正 貴嗣 CWK2-0154 PT2 処理結果の設定修正
 */
public class SComTroubleCardCancelBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComTroubleCardCancelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "故障カード情報削除クラス";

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
        MessageHandlerUtil.getMessageHandlingHelper(SComTroubleCardCancelBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("SComTroubleCardCancelBC");

    /**
     * 対応基本ＩＤが存在しない状態で登録・更新しようとした場合のメッセージＩＤ
     */
    // CWK2-0154 PT2 修正開始
//    private static final String NO_TAIOUID_ERR_MESSAGE = "CF31004";
    private static final String NO_TAIOUID_ERR_MESSAGE = "CZ00121";
    // CWK2-0154 PT2 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComTroubleCardCancelBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 故障カード情報の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // BO定義
        SComTroubleCardCancelBO bo = null;

        try {
            // 処理結果
            int iResult = 0;

            // コネクションの取得
            DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

            // 電文からリクエストBOを取得
            bo = (SComTroubleCardCancelBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 対応基本ＩＤの存在チェックフラグ
            boolean taiouIdFlg = true;
            // 対応基本ＩＤの存在チェック
            taiouIdFlg = checkTaiouId(conn, bo);
            // 対応基本ＩＤが存在するなら、ＤＢアクセスを行う。
            if (taiouIdFlg) {
                // 故障カードテーブル削除
                iResult = delete(conn, bo);

                // 対応基本テーブルを更新
                SComPublishChangeBO changeBo = new SComPublishChangeBO(bo);
                changeBo.setTaiouId(bo.getTaiouId());
                changeBo.setProcessDiv(SComPublishChangeBO.PROCESS_FDC);
                componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, changeBo);
                SComPublishChangeBC changeBc = new SComPublishChangeBC(componentContext);
                changeBc.action();
            } else {
                // 対応基本ＩＤがないならエラーとする。
                bo.setDialogMessageId(NO_TAIOUID_ERR_MESSAGE);
                // CWK2-0154 PT2 修正開始
//                bo.setDialogMessage(
//                        MessageHandlerUtil.getMessage(NO_TAIOUID_ERR_MESSAGE, new String[]{"関連削除"}));
                bo.setDialogMessage(MessageHandlerUtil.getMessage(NO_TAIOUID_ERR_MESSAGE));
                // CWK2-0154 PT2 修正終了
                bo.setProcessResult(ProcessResultConstants.ERROR);
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);
                // 終了
                return;
            }

            // 正常終了の場合
            bo.setResultCount(iResult);

            // BusinessComponentContextにBOを登録します。
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 故障カードテーブルから削除するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   DBコネクション
     * @param reqbo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラー
     */
    private int delete(DBConnection conn, SComTroubleCardCancelBO reqbo) throws SQLException {

        // 登録件数
        int count = 0;

        //ヒント句の設定
        HintClause hintClause = new HintClause();
        hintClause.setComment(HINT);

        WhereClause where = new WhereClause();

        List lst = reqbo.getRecordList();
        for (int i = 0; i < lst.size(); i++) {
            Map record = (Map)lst.get(i);
            where.clear();

            // 削除キーの判定
            if (record.containsKey(SComTroubleCardCancelBO.REC_ID_KEY)) {
                // レコードIDをキーに削除を行う。
                long fdcId = Long.parseLong((String)record.get(SComTroubleCardCancelBO.REC_ID_KEY));
                where.longColumn("A_FDC_ID").equal(fdcId);

            } else {
                // 対応基本IDとカード番号をキーに削除を行う。
                String cardNo = (String)record.get(SComTroubleCardCancelBO.CARD_NO_KEY);
                where.longColumn("A_TAIOU_ID").equal(reqbo.getTaiouId());
                where.stringColumn("A_CARD_NO").equal(cardNo);
            }

            count += SimpleSQLExecuter.delete(conn, "E_KOSYO", where, hintClause);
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
    public boolean checkTaiouId(DBConnection conn, SComTroubleCardCancelBO bo)
            throws SQLException {

        SupportBasicJudgeDAO dao = new SupportBasicJudgeDAO();
        SupportBasicJudgeBO judgeBo = new SupportBasicJudgeBO();

        // リクエストに設定されている対応基本ＩＤをチェック用ＢＯに設定
        judgeBo.setTaiouId(bo.getTaiouId());
        judgeBo.setUserId(bo.getUserId());

        ArrayList lst = new ArrayList();
        lst = (ArrayList)dao.select(conn, judgeBo);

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
 * $Log: SComTroubleCardCancelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
