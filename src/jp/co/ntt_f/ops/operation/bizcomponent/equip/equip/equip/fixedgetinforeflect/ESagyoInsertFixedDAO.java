package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 作業計画テーブルの差分更新クラスです。</p>
 * <p>[詳 細] E_SAGYOテーブル差分更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石川 知恵子
 */
public final class ESagyoInsertFixedDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESagyoInsertFixedDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "作業計画テーブル差分更新機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "ESagyoInsertFixedDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +    "E_SAGYO "
            +  "(A_SGU_ID, "
            +   "A_BILL_ID, "
            +   "A_SOTI_ID, "
            +   "A_SAGYO_KBN,"
            +   "A_SGU_JISI_S_YMD, "
            +   "A_SGU_JISI_E_YMD, "
            +   "A_REC_TIMESTAMP, "
            +   "A_REC_UPDATE_ID ) "
            + "SELECT "
            +   "A_SGU_ID, "
            +   "A_BILL_ID, "
            +   "A_SOTI_ID, "
            +   "A_SAGYO_KBN, "
            +   "A_SGU_JISI_S_YMD, "
            +   "A_SGU_JISI_E_YMD, "
            +   "A_REC_TIMESTAMP, "
            +   "A_REC_UPDATE_ID "
            + "FROM "
            +    "ES_SAGYO ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ESagyoInsertFixedDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {
        return ps;
    }
}

/*
 * $Log: ESagyoInsertFixedDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
