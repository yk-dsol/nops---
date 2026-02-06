package jp.co.ntt_f.ops.common.util.db;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OperatingSiteFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

/**
 * <p>[概 要] 運用中サイト状態を取得するためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 2017/05/09 陳 ろ 初版
 */
public final class OperatingSiteStateManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OperatingSiteStateManager.java,v 1.7 2017/06/07 08:15:59 chin Exp $";

    /**
     * ヒント句(コメントのみ)です。
     */
    private static final String HINT = DBUtil.createSelHintComment("OperatingSiteStateManager");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OperatingSiteStateManager() {
    }

    /**
     * <p>[概 要] 運用中サイトフラグを取得して返します。</p>
     * <p>[詳 細] 運用中サイト情報テーブルを検索し、運用中サイトフラグの値
     *           を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @return 運用中サイトフラグ。取得できなかった場合は、int型の論理的NULL値
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static int getOperatingSiteFlg(DBConnection conn)throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_OPERATING_SITE_FLG");

        HintClause hint = new HintClause();
        hint.setComment(HINT);

        Iterator it = SimpleSQLExecuter.select(conn, "E_OPERATING_SITE", selClause,
                hint).iterator();

        int operatingSiteFlg = NullValueConstants.INT_NULL;
        if (it.hasNext()) {
            operatingSiteFlg =
                    (((BigDecimal)((HashMap)it.next()).get("A_OPERATING_SITE_FLG")).intValue());
        }
        return operatingSiteFlg;
    }

    /**
     * <p>[概 要] 自サーバの東西OPC識別CDを取得して返します。</p>
     * <p>[詳 細] 自サーバＩＰアドレス、自サーバホスト名でサーバ管理テーブルを検索し、
     *           自サーバの東西OPC識別CDを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @return 自サーバの東西OPC識別CD。取得できなかった場合は、int型の論理的NULL値
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static int getSiteSbtCd(DBConnection conn)
            throws SQLException {

        // 自サーバＩＰアドレスとホスト名を取得
        String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        String hostName = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_NAME);
        
        SelectClause selClause = new SelectClause();
        selClause.column("A_OPSSBT_CD");

        WhereClause where = new WhereClause();
        where.stringColumn("A_IP_ADDRESS").equal(ipAddress);
        where.stringColumn("A_HOST_NM").equal(hostName);
        
        HintClause hint = new HintClause();
        hint.setComment(HINT);

        Iterator it = SimpleSQLExecuter.select(conn, "E_SERVER", selClause,
                where, hint).iterator();
        // 自サーバの東西OPC識別CDを取得
        int siteSbtCd = NullValueConstants.INT_NULL;
        if (it.hasNext()) {
            siteSbtCd =
                    (((BigDecimal)((HashMap)it.next()).get("A_OPSSBT_CD")).intValue());
        }
        return siteSbtCd;
    }

    /**
     * <p>[概 要] 自サーバは運用中サイトのサーバかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @return true:自サーバは運用中サイトのサーバ
     *         false:自サーバは運用中サイトのサーバではない
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static boolean isOperatingSite(DBConnection conn)
            throws SQLException {

        // 運用中サイトフラグを取得
        int operatingSiteFlg = getOperatingSiteFlg(conn);
        // 自サーバの東西OPC識別CDを取得
        int siteSbtCd = getSiteSbtCd(conn);

        // 自サーバは運用中サイトのサーバの場合
        if(siteSbtCd == OpsSbtCdConstants.EAST && 
                operatingSiteFlg == OperatingSiteFlgConstants.GENYOU_SITE_OPERATING) {
            return true;
        } else if(siteSbtCd == OpsSbtCdConstants.WEST && 
                operatingSiteFlg == OperatingSiteFlgConstants.YOBI_SITE_OPERATING) {
            return true;
        }
        return false;
    }
}

/*
 * $Log: OperatingSiteStateManager.java,v $
 * Revision 1.7  2017/06/07 08:15:59  chin
 * III-V1-5-1 変更 CDレビュー反映（サーバ管理のホスト名称のカラム名を修正）
 *
 */
