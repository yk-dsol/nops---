package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.sql.SQLException;
// CWK2-0030 MA 追加行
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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム設定一覧削除機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] アラーム設定一覧の削除を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/14 CWK2-0030 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連 初版
 * @author 2006/08/14 山口 優   CWK2-0030 MA 対応
 */
public class SComAlarmDelBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComAlarmDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "アラーム設定一覧削除機能";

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
        MessageHandlerUtil.getMessageHandlingHelper(SComAlarmDelBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment("SComAlarmDelBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComAlarmDelBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] アラーム設定テーブルの登録、更新を行います。</p>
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
        SComAlarmDelBO bo = null;

        // コネクションの取得
        DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

        // 電文からリクエストBOを取得
        bo = (SComAlarmDelBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            // 検索結果保持リスト
            int resultCount = 0;
            // CWK2-0030 MA 修正開始
//            // 削除を実行
//            resultCount = delete(conn, bo);
            List resultDelList = null;

            if (bo.getAlarmDelInfoList() == null) {
                // 削除を実行
                resultCount = delete(conn, bo);
            } else {
                // 削除を実行
                resultDelList = deleteAlmList(conn, bo);
            }
            bo.setResultDelList(resultDelList);
            // CWK2-0030 MA 修正終了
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
     * @return 削除件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, SComAlarmDelBO reqBO)
            throws SQLException {

        // 削除件数
        int resultCount = 0;

        // ヒント句の設定
        HintClause hintClauseDel = new HintClause();
        hintClauseDel.setComment(HINT_DEL);

        WhereClause where = new WhereClause();

        // 削除するレコードのリスト
        List list = reqBO.getAlmIdList();

        if (reqBO.getAlmIdList() != null) {
            for (int i = 0; i < list.size(); i++) {
                String almRid = (String)list.get(i);
                // Where句を初期化します。
                where = new WhereClause();
                // レコード更新日時を設定
                where.longColumn("A_ALMS_ID").equal(new Long(almRid).longValue());
                resultCount += SimpleSQLExecuter.delete(conn, "E_ALM", where, hintClauseDel);
            }
        }
        if (reqBO.getAlmId() != NullValueConstants.LONG_NULL) {
            String almRid = String.valueOf(reqBO.getAlmId());
            // Where句を初期化します。
            where = new WhereClause();

            // レコード更新日時を設定
            where.longColumn("A_ALMS_ID").equal(new Long(almRid).longValue());
            resultCount = SimpleSQLExecuter.delete(conn, "E_ALM", where, hintClauseDel);
        }
        if (MHH.isDebug()) {
            MHH.debug("** 削除結果カウント** " + resultCount);
        }
        return resultCount;
    }

    // CWK2-0030 MA 追加開始
    /**
     * <p>[概 要] DELETE 文を発行します（アラーム設定一覧用）。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0030 MA 対応により追加。</p>
     * @param conn DBConnection オブジェクト
     * @param reqBO 要求電文
     * @return 削除情報のリスト
     * @throws SQLException データベースアクセスエラーの場合
     */
    private List deleteAlmList(DBConnection conn, SComAlarmDelBO reqBO)
            throws SQLException {

        // ヒント句の設定
        HintClause hintClauseDel = new HintClause();
        hintClauseDel.setComment(HINT_DEL);

        WhereClause where = new WhereClause();

        // 削除するレコードのリスト
        List list = reqBO.getAlarmDelInfoList();
        // 削除結果
        List resultAlmDelList = resultAlmDelList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            SComAlarmDelInfoBO delInfo = (SComAlarmDelInfoBO) list.get(i);
            String almId = delInfo.getAlmId();

            // Where句を初期化します。
            where = new WhereClause();
            // アラーム設定IDを設定します。
            where.longColumn("A_ALMS_ID").equal(new Long(almId).longValue());

            // 削除処理を実行します。※ 処理件数が 0件の場合は削除結果への設定は行いません。
            if (SimpleSQLExecuter.delete(conn, "E_ALM", where, hintClauseDel) != 0) {
                resultAlmDelList.add(delInfo);
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("** 削除結果カウント** " + resultAlmDelList.size());
        }
        return resultAlmDelList;
    }
    // CWK2-0030 MA 追加終了

}

/*
 * $Log: SComAlarmDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
