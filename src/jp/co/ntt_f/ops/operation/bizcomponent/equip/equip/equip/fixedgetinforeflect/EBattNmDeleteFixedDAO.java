package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//CWK2-0060S後 追加開始
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
//CWK2-0060S後 追加終了

/**
 * <p>[概 要] 蓄電池名称テーブルを削除するクラスです。</p>
 * <p>[詳 細] E_BATT_NMテーブル削除クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/28 CWK2-0060S後 対応。</p>
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 和樹
 * @author 2007/03/22 中村 哲也 CWK2-0060S後 対応
 */
public class EBattNmDeleteFixedDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EBattNmDeleteFixedDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池名称テーブル削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "EBattNmDeleteFixedDAO");

    /**
     * 削除用SQL文です。
     */
    private static final String SQL =
        "DELETE "
        + HINT + " "
        +    "E_BATT_NM "
        + "WHERE "
        // CWK2-0060S後 修正開始
        +   "A_SOTI_ID IN ( "
        +       "SELECT "
        +           "A_SOTI_ID "
        +        "FROM "
        +           "E_SOTI "
        +        "WHERE "
        +           "A_EIGYO_CD = ? "
        +   ") ";
        //+   "A_BATT_NM_ID IN ( "
        //+       "SELECT "
        //+           "A.A_BATT_NM_ID "
        //+        "FROM "
        //+           "E_BATT_NM A, "
        //+           "ES_BATT_NM B "
        //+        "WHERE "
        //+           "A.A_SOTI_ID = B.A_SOTI_ID "
        //+           "AND "
        //+           "A.A_BATT_ID = B.A_BATT_ID "
        //+   ") ";
        // CWK2-0060S後 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EBattNmDeleteFixedDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {
        // CWK2-0060S後 追加開始
        GetDataReflectMdbMessageBO selectBo = (GetDataReflectMdbMessageBO)bo;
        ps.setInt(1, selectBo.getEigyoCd());
        // CWK2-0060S後 追加終了
        return ps;
    }
}

/*
 * $Log: EBattNmDeleteFixedDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

