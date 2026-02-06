package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 故障カードテーブル登録クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/15 CWK2-0154 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/06/15 武正 貴嗣 CWK2-0154 PT2 処理結果の設定修正
 */
public class SComTroubleCardEntryBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComTroubleCardEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "故障カードテーブル登録";

    /**
     * 対応基本ＩＤが存在しない状態で登録・更新しようとした場合のメッセージＩＤ
     */
    // CWK2-0154 PT2 修正開始
//    private static final String NO_TAIOUID_ERR_MESSAGE = "CF31004";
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
        MessageHandlerUtil.getMessageHandlingHelper(SComTroubleCardEntryBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("SComTroubleCardEntryBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComTroubleCardEntryBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 故障カードテーブルに登録するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // BO定義
        SComTroubleCardEntryReqBO reqBO = null;
        SComTroubleCardEntryResBO resBO = null;

        try {
            // 処理結果
            int iResult = 0;

            // コネクションの取得
            DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

            // 電文からリクエストBOを取得
            reqBO = (SComTroubleCardEntryReqBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // レスポンスBOのインスタンスを作成
            resBO = new SComTroubleCardEntryResBO(reqBO);

            // 対応基本ＩＤの存在チェックフラグ
            boolean taiouIdFlg = true;
            // 対応基本ＩＤの存在チェック
            taiouIdFlg = checkTaiouId(conn, reqBO);
            // 対応基本ＩＤが存在するなら、ＤＢアクセスを行う。
            if (taiouIdFlg) {
                // 故障カードテーブルに登録
                iResult = insert(conn, reqBO);

                // 対応基本テーブルを更新
                SComPublishChangeBO changeBo = new SComPublishChangeBO(reqBO);
                changeBo.setTaiouId(reqBO.getTaiouId());
                changeBo.setProcessDiv(SComPublishChangeBO.PROCESS_FDC);
                componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, changeBo);
                SComPublishChangeBC changeBc = new SComPublishChangeBC(componentContext);
                changeBc.action();

            } else {
                // 対応基本ＩＤがないならエラーとする。
                resBO.setDialogMessageId(NO_TAIOUID_ERR_MESSAGE);
                // CWK2-0154 PT2 修正開始
//                resBO.setDialogMessage(
//                        MessageHandlerUtil.getMessage(NO_TAIOUID_ERR_MESSAGE, new String[]{"関連付け"}));
                resBO.setDialogMessage(MessageHandlerUtil.getMessage(NO_TAIOUID_ERR_MESSAGE));
                // CWK2-0154 PT2 修正終了
                resBO.setProcessResult(ProcessResultConstants.ERROR);
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
                // 終了
                return;
            }

            // 正常終了の場合
            resBO.setResult(iResult);

            // BusinessComponentContextにBOを登録します。
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 故障カードテーブルに登録するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   DBコネクション
     * @param reqbo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラー
     */
    private int insert(DBConnection conn, SComTroubleCardEntryReqBO reqbo) throws SQLException {

        // 登録件数
        int count = 0;

        // ヒント句の設定
        HintClause hintClauseIns = new HintClause();
        hintClauseIns.setComment(HINT);

        // デバッグログ出力
        if (MHH.isDebug()) {
            MHH.debug("SQL PARAM");
            MHH.debug("PARAM=[A_FDC_ID:" + reqbo.getFdcId() + "]");
            MHH.debug("PARAM=[A_TAIOU_ID:" + reqbo.getTaiouId() + "]");
            MHH.debug("PARAM=[A_CARD_NO:" + reqbo.getCardNo() + "]");
            MHH.debug("PARAM=[A_SOPHIA_CARD_NO:" + reqbo.getSophiaCardNo() + "]");
            MHH.debug("PARAM=[A_REC_UPDATE_ID:" + reqbo.getUserId() + "]");
        }

        // FDCが既に公開済みであるかどうかをチェックする
        if (!checkFdcPublished(conn, reqbo.getSophiaCardNo(), reqbo.getTaiouId())) {
            // 公開済みでない場合

            // insert
            InsertClause insClause = new InsertClause();
            // 故障カードIDを設定
            insClause.longColumn("A_FDC_ID").setValue(OracleSequenceGenerator.nextLongValue(conn, "A_FDC_ID_SEQ"));
            // 対応基本ＩＤを設定
            if (reqbo.getTaiouId() != NullValueConstants.LONG_NULL) {
                insClause.longColumn("A_TAIOU_ID").setValue(reqbo.getTaiouId());
            } else {
                insClause.longColumn("A_TAIOU_ID").setNull();
            }
            // カード番号を設定
            if (reqbo.getCardNo() != null) {
                insClause.stringColumn("A_CARD_NO").setValue(reqbo.getCardNo());
            } else {
                insClause.stringColumn("A_CARD_NO").setNull();
            }
            // ＳＯＰＨＩＡ故障カードＩＤを設定
            if (reqbo.getSophiaCardNo() != null) {
                insClause.stringColumn("A_SOPHIA_CARD_NO").setValue(reqbo.getSophiaCardNo());
            } else {
                insClause.stringColumn("A_SOPHIA_CARD_NO").setNull();
            }
            // レコード更新日時を設定
            insClause.timestampColumn("A_REC_TIMESTAMP").setValue(new Timestamp((new Date()).getTime()));
            // レコード更新者を設定
            if (reqbo.getUserId() != null) {
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqbo.getUserId());
            } else {
                insClause.stringColumn("A_REC_UPDATE_ID").setNull();
            }

            // 登録を実行
            count = SimpleSQLExecuter.insert(conn, "E_KOSYO", insClause, hintClauseIns);
        }

        return count;
    }

    /**
     * <p>[概 要] メーカがすでに公開済みであるかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   DBコネクション
     * @param sophiaCardNo SOPHIA故障カードID
     * @param taiouId 対応基本ID
     * @return 登録件数
     * @throws SQLException データベースアクセスエラー
     */
    private boolean checkFdcPublished(DBConnection conn, String sophiaCardNo, long taiouId) throws SQLException {

        HintClause hintClause = new HintClause();
        hintClause.setComment(HINT);
        SelectClause select = new SelectClause();
        WhereClause where     = new WhereClause();

        // SELECT文の項目です。
        select.column("A_FDC_ID");

        // 検索条件です。
        where.stringColumn("A_SOPHIA_CARD_NO").equal(sophiaCardNo);
        where.longColumn("A_TAIOU_ID").equal(taiouId);

        // SQL文を発行し検索結果リストに追加します。
        List result = (List)SimpleSQLExecuter.select(conn, "E_KOSYO", select, where, hintClause);

        // 公開済みであるならtrue 未公開であるならfalseを返す
        return result.size() != 0 ? true : false;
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
    public boolean checkTaiouId(DBConnection conn, SComTroubleCardEntryReqBO bo)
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
}

/*
 * $Log: SComTroubleCardEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
