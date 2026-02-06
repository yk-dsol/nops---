package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報関連テーブルからＢ系共有警報を削除するクラスです。</p>
 * <p>[詳 細] 発生中警報Ｅｎに紐づかないＢ系共有警報を、発生中関連警報Ｅｎから削除する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2011/06/27 故障管理ID:0001205 新規</p>
 * <p>Copyright(c) 2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2011/06/27 方 頴慧  初版
 */
public final class ComAlarmBkRestDeleteDAO  extends AbstractDeleteDAO  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComAlarmBkRestDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createDelHint("INDEX_SS(KANREN E_KEIHO_KANREN_N1)", "ComAlarmBkRestDeleteDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT1 =
        DBUtil.createDelHint("INDEX(KEIHO E_KEIHO_P", "ComAlarmBkRestDeleteDAO");

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "Ｂ警報共有警報削除";

    /**
     * SQLです。
     */
    private static final String SQL =

        "DELETE "
        + HINT + " "
        + "FROM "
        +    "E_KEIHO_KANREN  KANREN "
        + "WHERE "
        +    "KANREN.A_MB_FLG = " + MbFlgConstants.BKUPRE + " "
        + "AND "
        + "NOT EXISTS(  "
        +       "SELECT "
        + HINT1 + " "
        +           "'X' "
        +       "FROM "
        +           "E_KEIHO  KEIHO "
        +       "WHERE "
        +           "KANREN.A_KEIHO_ID = KEIHO.A_KEIHO_ID "
        +       ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ComAlarmBkRestDeleteDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {
        return ps;
    }

}

/*
 * $Log: ComAlarmBkRestDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
