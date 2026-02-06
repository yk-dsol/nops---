package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.YokusiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 待ちタイマ中警報管理Eから、停電待ちレコードを削除するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class PowerfailWaitingDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailWaitingDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電待ちタイマ中情報削除クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "PowerfailWaitingDeleteDAO");

    /**
     * 削除用のSQL文です。
     */
    private StringBuffer deleteSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailWaitingDeleteDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailWaitingDeleteDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // BOから削除対象となる発生警報IDの件数を取得します。
        int genNum = ((SrchKeyListBO)bo).getKeyList().size();

        int sbt = YokusiSbtCdConstants.TIDEN_MATI;   // 待ち種別CD = "停電待ち"

        deleteSQL = new StringBuffer();
        deleteSQL.append("DELETE ").append(HINT).append(" FROM E_MATI_TIMER");
        deleteSQL.append(" WHERE A_YOKUSISBT_CD = ").append(sbt);   // 待ち種別CD
        deleteSQL.append(  " AND (");
        // 検索キー(発生警報ID)を追加していきます。
        for (int i = 0; i < genNum; i++) {
            if (i == 0) {
                deleteSQL.append("A_GEN_ID = ?");      // 1件目
            } else {
                deleteSQL.append(" OR A_GEN_ID = ?");  // 2件目以降
            }
        }
        deleteSQL.append(       ")");

        return deleteSQL.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // BOから発生警報IDのリストを取得します。
        ArrayList genList = ((SrchKeyListBO)bo).getKeyList();

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // パラメータをセットする際のインデックスです。
        int paramIndex = 0;

        while (paramIndex < genList.size()) {
            // リストから発生警報IDを取得してセットします。
            psWrap.setLongClass(paramIndex + 1, (Long)genList.get(paramIndex));
            paramIndex++;
        }

        return ps;
    }

}

/*
 * $Log: PowerfailWaitingDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
