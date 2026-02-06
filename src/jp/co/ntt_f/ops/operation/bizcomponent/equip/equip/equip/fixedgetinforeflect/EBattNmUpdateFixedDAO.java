package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 蓄電池名称テーブルの差分更新クラスです。</p>
 * <p>[詳 細] E_BATT_NMテーブル差分更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/16 CWK2-0036S後 対応。</p>
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 * @author 2007/03/22 中村 哲也 CWK2-0036S後 対応
 */
public final class EBattNmUpdateFixedDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EBattNmUpdateFixedDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池名称テーブル差分更新機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "EBattNmUpdateFixedDAO");

    /**
     * マージ用SQL文です。
     */
    private static final String SQL =
        "MERGE "
            + HINT + " "
            + "INTO "
            +    "E_BATT_NM S "
            + "USING "
            +    "ES_BATT_NM M "
            // CWK2-0036S後 修正開始
            + "ON (M.A_SOTI_ID || ',' || M.A_BATT_ID = S.A_SOTI_ID || ',' || S.A_BATT_ID ) "
            //+ "ON (M.A_BATT_NM_ID || ',' || M.A_BATT_ID = S.A_BATT_NM_ID || ',' || S.A_BATT_ID ) "
            // CWK2-0036S後 修正終了
            + "WHEN MATCHED THEN "
            + "UPDATE SET "
            // CWK2-0036S後 削除開始
            //+   "S.A_SOTI_ID = M.A_SOTI_ID, "
            // CWK2-0036S後 削除終了
            +   "S.A_BATT_NM = M.A_BATT_NM, "
            +   "S.A_BATT_GOKI = M.A_BATT_GOKI, "
            +   "S.A_REC_TIMESTAMP = M.A_REC_TIMESTAMP, "
            +   "S.A_REC_UPDATE_ID = M.A_REC_UPDATE_ID "
            + "WHEN NOT MATCHED THEN "
            + "INSERT( "
            +   "S.A_BATT_NM_ID, "
            +   "S.A_SOTI_ID, "
            +   "S.A_BATT_ID, "
            +   "S.A_BATT_NM, "
            +   "S.A_BATT_GOKI, "
            +   "S.A_REC_TIMESTAMP, "
            +   "S.A_REC_UPDATE_ID) "
            + "VALUES( "
            +   "M.A_BATT_NM_ID, "
            +   "M.A_SOTI_ID, "
            +   "M.A_BATT_ID, "
            +   "M.A_BATT_NM, "
            +   "M.A_BATT_GOKI, "
            +   "M.A_REC_TIMESTAMP, "
            +   "M.A_REC_UPDATE_ID) ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public EBattNmUpdateFixedDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用の SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return "";
    }

    /**
     * <p>[概 要] テーブルロック用の SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {
        return ps;
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {
        return ps;
    }
}

/*
 * $Log: EBattNmUpdateFixedDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
