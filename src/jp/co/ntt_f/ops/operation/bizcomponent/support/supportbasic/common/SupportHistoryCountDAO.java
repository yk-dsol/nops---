package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
// CWK2-0180 PT2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応履歴情報件数検索のDAOクラスです。</p>
 * <p>[詳 細] 指定対応基本IDの対応履歴情報件数を検索します。</p>
 * <p>[備 考] CWK2-0164 SP,CWK2-0165 SP 対応により追加。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/05 CWK2-0180 PT2 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山口 優 初版
 * @author 2006/06/28 山口 優 CWK2-0180 PT2 ＤＢタイムアウト値
 */
public class SupportHistoryCountDAO extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportHistoryCountDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応履歴情報件数検索DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SupportHistoryCountDAO";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportHistoryCountDAO.class);

    /**
     * 置換え用文字列です。
     */
    private static final String REPLACE_STRING = "@@@TAIOU_ID_LIST@@@";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", CLASS_NAME);

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT + "COUNT(*) AS COUNT FROM E_TAIOUR WHERE " + REPLACE_STRING;

    // CWK2-0180 PT2 追加開始
    /**
     * DBタイムアウト値です。
     */
    private int queryTimeOut = NullValueConstants.INT_NULL;
    // CWK2-0180 PT2 追加終了

    /**
     * <p>[概 要] 対応履歴件数取得処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 対応履歴件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int selectCount(DBConnection conn, IBusinessObject bo) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("bo:" + bo);
        }

        // リクエストを取得
        SupportInfoReqBO req = (SupportInfoReqBO)bo;
        String sql = SELECT_SQL.replaceAll(
                REPLACE_STRING, appendListCondition("A_TAIOU_ID", req.getTaiouIdList()));

        SComDBAccessBO sbo = new SComDBAccessBO();
        sbo.setSql(sql);
        // CWK2-0180 PT2 修正開始
//        select(conn, sbo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select(conn, sbo);
        } else {
            select(conn, sbo, queryTimeOut);
        }
        // CWK2-0180 PT2 修正終了

        List result = sbo.getResultList();
        int count = 0;

        if (result != null && !result.isEmpty()) {
            count = Integer.parseInt(((Map)result.get(0)).get("COUNT").toString());
        }

        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        // 取得した対応履歴件数
        return count;
    }

    // CWK2-0180 PT2 追加開始
    /**
     * <p>[概 要] DBタイムアウト値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0180 PT2対応により追加。</p>
     * @param newQueryTimeOut DBタイムアウト値
     */
    public void setQueryTimeOut(int newQueryTimeOut) {
        queryTimeOut = newQueryTimeOut;
    }
    // CWK2-0180 PT2 追加終了

    /**
     * <p>[概 要] リストで渡って来た条件をIN句の中に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 条件をセットするカラム名
     * @param list 追加する条件
     * @return リストに追加する条件
     */
    private String appendListCondition(String columnName, long[] list) {

        if (list == null || list.length < 1) {
            return "";
        }

        // リストの内容が250件以上あった場合はORでつなぎます。
        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " IN (");

        for (int i = 0; i < list.length; i++) {

            buf.append(list[i]);

            if (i != 0 && i % 248 == 0 && i != (list.length - 1)) {
                buf.append(") OR " + columnName + " IN (");
            } else if (i == (list.length - 1)) {
                buf.append(")");
            } else {
                buf.append(", ");
            }
        }

        return buf.toString();
    }

}

/*
 * $Log: SupportHistoryCountDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
