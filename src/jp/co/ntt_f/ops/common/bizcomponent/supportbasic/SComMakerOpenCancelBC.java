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
 * <p>[概 要] メーカ公開テーブル削除クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/15 CWK2-0154 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/06/15 武正 貴嗣 CWK2-0154 PT2 処理結果の設定修正
 */
public class SComMakerOpenCancelBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComMakerOpenCancelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "メーカ公開テーブル削除";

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
        MessageHandlerUtil.getMessageHandlingHelper(SComMakerOpenCancelBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("SComMakerOpenCancelBC");

    /**
     * 対応基本ＩＤが存在しない状態で登録・更新しようとした場合のメッセージＩＤ
     */
    // CWK2-0154 PT2 修正開始
//  private static final String NO_TAIOUID_ERR_MESSAGE = "CF33003";
  private static final String NO_TAIOUID_ERR_MESSAGE = "CZ00121";
  // CWK2-0154 PT2 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComMakerOpenCancelBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] メーカ公開テーブルの削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // BO定義
        SComMakerOpenCancelReqBO reqBO = null;
        SComMakerOpenCancelResBO resBO = null;

        try {
            // 処理結果
            int iResult = 0;

            // コネクションの取得
            DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

            // 電文からリクエストBOを取得
            reqBO = (SComMakerOpenCancelReqBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // レスポンスBOのインスタンスを作成
            resBO = new SComMakerOpenCancelResBO(reqBO);

            // 対応基本ＩＤの存在チェックフラグ
            boolean taiouIdFlg = true;
            // 対応基本ＩＤの存在チェック
            taiouIdFlg = checkTaiouId(conn, reqBO);
            // 対応基本ＩＤが存在するなら、ＤＢアクセスを行う。
            if (taiouIdFlg) {
                // メーカ公開テーブル削除
                iResult = delete(conn, reqBO);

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
//                        MessageHandlerUtil.getMessage(NO_TAIOUID_ERR_MESSAGE, new String[]{"解除"}));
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
     * <p>[概 要] メーカ公開テーブルから削除するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   DBコネクション
     * @param reqbo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラー
     */
    private int delete(DBConnection conn, SComMakerOpenCancelReqBO reqbo) throws SQLException {

        // 登録件数
        int count = 0;

        // ヒント句の設定
        HintClause hintClause = new HintClause();
        hintClause.setComment(HINT);

        WhereClause where = new WhereClause();

        List lst = reqbo.getRecordList();
        for (int i = 0; i < lst.size(); i++) {
            Map record = (Map)lst.get(i);
            String cd = (String)record.get(SComMakerOpenCancelReqBO.MAKER_CD_KEY);
            where.clear();

            where.longColumn("A_TAIOU_ID").equal(reqbo.getTaiouId());
            where.intColumn("A_MAKER_CD").equal(Integer.parseInt(cd));
            count += SimpleSQLExecuter.delete(conn, "E_MAKERKOUKAI", where, hintClause);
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
    public boolean checkTaiouId(DBConnection conn, SComMakerOpenCancelReqBO bo)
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
 * $Log: SComMakerOpenCancelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
