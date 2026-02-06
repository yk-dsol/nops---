package jp.co.ntt_f.ops.common.util.db;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 東西OPC状態を取得するためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class OpcStateManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpcStateManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句(コメントのみ)です。
     */
    private static final String HINT = DBUtil.createSelHintComment("OpcStateManager");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OpcStateManager() {
    }

    /**
     * <p>[概 要] 激甚状態を取得して返します。</p>
     * <p>[詳 細] 東西OPC識別CDをキーに東西OPC状態テーブルを検索し、激甚状態の値
     *            を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @return 激甚状態。取得できなかった場合は、int型の論理的NULL値
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static int getGekijinFlg(DBConnection conn, int opcSbtCd)
                                                            throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_GEKIJIN_FLG");

        WhereClause where = new WhereClause();
        where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);

        HintClause hint = new HintClause();
        hint.setComment(HINT);

        Iterator it = SimpleSQLExecuter.select(conn, "E_EW_OPC", selClause,
                                    where, new OrderByClause(), hint).iterator();

        int gekijinFlg = NullValueConstants.INT_NULL;
        if (it.hasNext()) {
            gekijinFlg =
                    (((BigDecimal)((HashMap)it.next()).get("A_GEKIJIN_FLG")).intValue());
        }
        return gekijinFlg;
    }

    /**
     * <p>[概 要] 切替・切戻処理中フラグを取得して返します。</p>
     * <p>[詳 細] 東西OPC識別CDをキーに東西OPC状態テーブルを検索し、切替・切戻処理中
     *            フラグの値を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @return 切替・切戻処理中フラグ。取得できなかった場合は、int型の論理的NULL値
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static int getKirikaeFlg(DBConnection conn, int opcSbtCd)
                                                            throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_KIRIKAE_FLG");

        WhereClause where = new WhereClause();
        where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);

        HintClause hint = new HintClause();
        hint.setComment(HINT);

        Iterator it = SimpleSQLExecuter.select(conn, "E_EW_OPC", selClause,
                                    where, new OrderByClause(), hint).iterator();

        int kirikaeFlg = NullValueConstants.INT_NULL;
        if (it.hasNext()) {
            kirikaeFlg =
                    (((BigDecimal)((HashMap)it.next()).get("A_KIRIKAE_FLG")).intValue());
        }
        return kirikaeFlg;
    }

    /**
     * <p>[概 要] 高負荷フラグを取得して返します。</p>
     * <p>[詳 細] 東西OPC識別CDをキーに東西OPC状態テーブルを検索し、高負荷フラグ
     *            の値を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @return 高負荷フラグ。取得できなかった場合は、int型の論理的NULL値
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static int getKouhukaFlg(DBConnection conn, int opcSbtCd)
                                                            throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_KOUHUKA_FLG");

        WhereClause where = new WhereClause();
        where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);

        HintClause hint = new HintClause();
        hint.setComment(HINT);

        Iterator it = SimpleSQLExecuter.select(conn, "E_EW_OPC", selClause,
                                    where, new OrderByClause(), hint).iterator();

        int kouhukaFlg = NullValueConstants.INT_NULL;
        if (it.hasNext()) {
            kouhukaFlg =
                    (((BigDecimal)((HashMap)it.next()).get("A_KOUHUKA_FLG")).intValue());
        }
        return kouhukaFlg;
    }
}

/*
 * $Log: OpcStateManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
