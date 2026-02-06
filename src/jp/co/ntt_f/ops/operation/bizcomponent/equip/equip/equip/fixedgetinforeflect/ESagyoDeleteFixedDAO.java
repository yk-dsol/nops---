package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 作業計画テーブルを削除するクラスです。</p>
 * <p>[詳 細] E_SAGYOテーブル削除クラスです。
 *            E_KIKIBILLを県域支店コードを条件として取得できた
 *            ビルIDで削除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石川 知恵子
 */
public final class ESagyoDeleteFixedDAO  extends AbstractDeleteDAO  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESagyoDeleteFixedDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "ESagyoDeleteFixedDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "作業計画テーブルの削除機能";

    /**
     * SQLです。
     */
    private static final String SQL =
        "DELETE "
            + HINT + " "
            +    "E_SAGYO "
            + "WHERE "
            +   "A_BILL_ID IN ( "
            +       "SELECT "
            +           "DISTINCT A_BILL_ID "
            +       "FROM "
            +           "E_KIKIBILL "
            +       "WHERE "
            +           "A_EIGYO_CD = ? )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ESagyoDeleteFixedDAO(String userId) {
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

        GetDataReflectMdbMessageBO paramBO = (GetDataReflectMdbMessageBO) bo;
        int index = 0;

        ps.setLong(++index, paramBO.getEigyoCd());              // 県域支店ＣＤ

        return ps;

    }

}

/*
 * $Log: ESagyoDeleteFixedDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
