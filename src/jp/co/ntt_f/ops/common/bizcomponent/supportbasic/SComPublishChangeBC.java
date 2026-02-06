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
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応基本テーブルの情報公開種別を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SComPublishChangeBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComPublishChangeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本テーブル情報公開種別変更BC";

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
        MessageHandlerUtil.getMessageHandlingHelper(SComPublishChangeBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("SComPublishChangeBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComPublishChangeBC(BusinessComponentContext componentContext) {
            super(componentContext);
    }

    /**
     * <p>[概 要] 情報公開種別の更新を行います。</p>
     * <p>[詳 細] リクエストが0件だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // BO定義
        SComPublishChangeBO bo = null;

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

            // 電文からリクエストBOを取得
            bo = (SComPublishChangeBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 対応基本ＩＤが存在するなら、ＤＢアクセスを行う。
            if (checkTaiouId(conn, bo)) {
                // メーカ公開テーブルを検索
                List result = select(conn, bo);

                // 検索結果により更新値を変える
                int publishKbn = result.size() != 0 ? 1 : 0;

                // 関連付けを表すフラグを設定
                bo.setJohoSbtFlg(publishKbn);

                update(conn, bo);
            }

            // BusinessComponentContextにBOを登録します。
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] メーカ公開テーブルを検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   DBコネクション
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラー
     */
    private List select(DBConnection conn, SComPublishChangeBO bo) throws SQLException {

        // SQL生成部品です。
        SelectClause select   = new SelectClause();
        WhereClause where     = new WhereClause();
        HintClause hint       = new HintClause();
        OrderByClause orderby = new OrderByClause();

        // 検索対象テーブル
        String table = getTargetTable(bo.getProcessDiv());

        // ヒント句
        hint.setComment(HINT);

        // 取得項目
        select.column("A_TAIOU_ID");

        // 検索条件
        where.longColumn("A_TAIOU_ID").equal(bo.getTaiouId());

        // 処理実行
        return (List)SimpleSQLExecuter.select(conn, table, select, where, orderby, hint);
    }

    /**
     * <p>[概 要] 対応基本テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   DBコネクション
     * @param bo ビジネスオブジェクト
     * @return 更新結果
     * @throws SQLException データベースアクセスエラー
     */
    private int update(DBConnection conn, SComPublishChangeBO bo) throws SQLException {

        // SQL生成部品
        UpdateClause updClause = new UpdateClause();
        WhereClause updWhere   = new WhereClause();
        HintClause hint        = new HintClause();

        // 検索項目
        String column = getTargetColumn(bo.getProcessDiv());

        // ヒント句
        hint.setComment(HINT);
        // 更新項目
        updClause.intColumn(column).setValue(bo.getJohoSbtFlg());
        updClause.timestampColumn("A_REC_TIMESTAMP").setValue(new Timestamp(new Date().getTime()));
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(bo.getUserId());

        // 更新条件
        updWhere.longColumn("A_TAIOU_ID").equal(bo.getTaiouId());

        // 処理実行
        return SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, updWhere, hint, false);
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
    private boolean checkTaiouId(DBConnection conn, SComPublishChangeBO bo)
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
     * <p>[概 要] 更新対象テーブルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param processDiv 処理区分
     * @return 更新対象テーブル
     */
    private String getTargetTable(int processDiv) {
        switch (processDiv) {
            case SComPublishChangeBO.PROCESS_MAKER_OPEN:
                return "E_MAKERKOUKAI";

            case SComPublishChangeBO.PROCESS_FDC:
                return "E_KOSYO";

            default:
                return null;
        }
    }

    /**
     * <p>[概 要] 更新項目を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param processDiv 処理区分
     * @return 更新項目
     */
    private String getTargetColumn(int processDiv) {
        switch (processDiv) {
            case SComPublishChangeBO.PROCESS_MAKER_OPEN:
                return "A_JOHOSBT_FLG";

            case SComPublishChangeBO.PROCESS_FDC:
                return "A_TCARD_UM_FLG";

            default:
                return null;
        }
    }
}

/*
 * $Log: SComPublishChangeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
