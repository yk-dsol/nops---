package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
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
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] システムアラーム設定一覧削除機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] システムアラーム設定一覧の削除を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/17 CWK2-0030MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 * @author 2005/08/17 藤本 勇人 CWK2-0030MA 対応
 */
public class SComAlarmSetDelBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComAlarmSetDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "システムアラーム設定一覧削除機能";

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
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComAlarmSetDelBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("SComAlarmSetDelBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComAlarmSetDelBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] システムアラーム設定テーブルの削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @see SComAlarmSetReqBO SComAlarmSetResBO
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // BO定義
        SComAlarmSetDelBO bo = null;

        // コネクションの取得
        DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

        // 電文からリクエストBOを取得
        bo = (SComAlarmSetDelBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            // 検索結果保持リスト
            int resultCount = 0;
            // 削除を実行
            resultCount = delete(conn, bo);
            // レスポンスBO
            bo.setResultCount(resultCount);
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] DELETE 文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param reqBO 要求電文
     * @return 削除結果件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, SComAlarmSetDelBO reqBO)
        throws SQLException {

        // 削除するレコードのリスト
        List list = reqBO.getSysAlmRidList();

        // CWK2-0030MA 削除開始
        // 削除するシステムアラームＩＤ
        //long sysAlmRid = reqBO.getSysAlmRid();
        // CWK2-0030MA 削除終了

        // CWK2-0030MA 修正開始
        // 登録件数
        //int resultCount = 0;
        //
        //// システムアラームＩＤ生成
        //String sysRid = null;
        //
        //// ヒント句の設定
        //HintClause hintClauseIns = new HintClause();
        //hintClauseIns.setComment(HINT);
        //WhereClause where = new WhereClause();
        //
        //if (list.size() > 0) {
        //    for (int i = 0; i < list.size(); i++) {
        //        sysRid = (String)list.get(i);
        //        // レコード更新日時を設定
        //        where.longColumn("A_SYS_ALM_RID").equal(new Long(sysRid).longValue());
        //        resultCount += SimpleSQLExecuter.delete(conn, "E_SYSALM", where, hintClauseIns);
        //        sysRid = null;
        //        where.clear();
        //    }
        //}
        // 登録件数
        int resultCount = 0;

        // システムアラームＩＤ生成
        SComSystemAlarmDelBO delBo = null;

        // ヒント句の設定
        HintClause hintClauseIns = new HintClause();
        hintClauseIns.setComment(HINT);
        WhereClause where = new WhereClause();

        if (list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                delBo = (SComSystemAlarmDelBO)list.get(i);
                where.longColumn("A_SYS_ALM_RID").equal(delBo.getSysAlmRid());
                if (SimpleSQLExecuter.delete(conn, "E_SYSALM", where, hintClauseIns) > 0) {
                    delBo.setDelFlg(true);
                    resultCount++;
                }
                where.clear();
            }
        }
        // CWK2-0030MA 修正終了
        // CWK2-0030MA 削除開始
        //if (sysAlmRid != NullValueConstants.LONG_NULL) {
        //    // レコード更新日時を設定
        //    where.longColumn("A_SYS_ALM_RID").equal(sysAlmRid);
        //    resultCount += SimpleSQLExecuter.delete(conn, "E_SYSALM", where, hintClauseIns);
        //    sysRid = null;
        //}
        // CWK2-0030MA 削除終了
        return resultCount;
    }
}

/*
 * $Log: SComAlarmSetDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
