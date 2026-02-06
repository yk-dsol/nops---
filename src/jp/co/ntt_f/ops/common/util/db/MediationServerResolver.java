package jp.co.ntt_f.ops.common.util.db;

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

/**
 * <p>[概 要] 通信サーバの IP アドレスを取得するためのユーティリティメソッド
 *            コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class MediationServerResolver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MediationServerResolver.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MediationServerResolver() {
    }

    /**
     * <p>[概 要] センタ接続装置 ID から通信サーバの IP アドレスを取得します。</p>
     * <p>[詳 細] 指定されたセンタ接続装置 ID をもとにセンタ接続装置・通信サーバ管理
     *            テーブルを検索し、得られた通信サーバの IP アドレスを返します。</p>
     * <p>[備 考] 通信サーバの IP アドレスを取得できなかった場合は null を返します。</p>
     * @param conn データベースコネクション
     * @param centerDivId センタ接続装置 ID
     * @return 通信サーバの IP アドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String resolveByCenterDivId(DBConnection conn, String centerDivId)
        throws SQLException
    {

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        // 検索列名
        selClause.column("A_IP_ADDRESS");
        // 検索条件
        where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment("MediationServerResolver"));

        Iterator it = SimpleSQLExecuter.select(conn, "E_CENT_TUSIN", selClause, where,
                                                new OrderByClause(), hint).iterator();

        String ipAddress = null;

        if (it.hasNext()) {
            // 検索結果は１件のみ
            ipAddress = ((String)((HashMap)it.next()).get("A_IP_ADDRESS")).trim();
        }

        return ipAddress;

    }

    /**
     * <p>[概 要] センタ接続装置ID と パス状態フラグ から通信サーバの IP アドレスを取得します。</p>
     * <p>[詳 細] 指定されたセンタ接続装置 ID をもとにセンタ接続装置・通信サーバ管理
     *            テーブルを検索し、得られた通信サーバの IP アドレスを返します。</p>
     * <p>[備 考] 通信サーバの IP アドレスを取得できなかった場合は null を返します。</p>
     * @param conn データベースコネクション
     * @param centerDivId センタ接続装置 ID
     * @param pathFlg パス状態フラグ
     * @return 通信サーバの IP アドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String resolveByCenterDivId(DBConnection conn, String centerDivId, int pathFlg)
        throws SQLException
    {

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        // 検索列名
        selClause.column("A_IP_ADDRESS");
        // 検索条件
        where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
        where.intColumn("A_PATH_FLG").equal(pathFlg);
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment("MediationServerResolver"));

        Iterator it = SimpleSQLExecuter.select(conn, "E_CENT_TUSIN", selClause, where,
                                                new OrderByClause(), hint).iterator();

        String ipAddress = null;

        if (it.hasNext()) {
            // 検索結果は１件のみ
            ipAddress = ((String)((HashMap)it.next()).get("A_IP_ADDRESS")).trim();
        }

        return ipAddress;

    }
}

/*
 * $Log: MediationServerResolver.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
