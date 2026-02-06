package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置・設備対応クラスです。</p>
 * <p>[詳 細] 監視装置・設備対応を比較し、差分データを設備監視テーブルへ反映です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/11 CWK2-0112 対応。
 * <p>[履 歴] 2006/02/16 CWK2-0052 対応。
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */

public final class ESotiSetubiMerageDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESotiSetubiMerageDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置設備対応比較反映機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createUpdHint("USE_NL(S M) INDEX(M TW_KANSIKOSEI_R2) INDEX(S E_SOTI_SETUBI_P)", "ESotiSetubiMerageDAO");

    /**
     * マージ用SQL文です。
     */
    private static final String SQL =
        "MERGE "
            + HINT + " "
            + "INTO "
            +    "E_SOTI_SETUBI S "
            + "USING "
            +    "TW_KANSIKOSEI M "
            + "ON (RAWTOHEX(M.C_REC_ID) = S.A_SOTI_SETUBI_ID) "
            + "WHEN MATCHED THEN "
            + "UPDATE SET "
            +   "S.A_SOTI_ID = RAWTOHEX(M.C_KANSI_ID), "
            +   "S.A_HONKIKI_ID = RAWTOHEX(M.C_HONKIKI_ID), "
            +   "S.A_UCHIWAKE_ID = RAWTOHEX(M.C_UTIKIKI_ID), "
            +   "S.A_KOSKIKI_ID = RAWTOHEX(M.C_KOSKIKI_ID), "
            +   "S.A_DATA_TIMESTANP = M.C_TIMESTAMP, "
            +   "S.A_REC_TIMESTAMP = SYSDATE, "
            +   "S.A_REC_UPDATE_ID = ? "
            + "WHEN NOT MATCHED THEN "
            + "INSERT ( "
            +   "S.A_SOTI_SETUBI_ID, "
            +   "S.A_SOTI_ID, "
            +   "S.A_HONKIKI_ID, "
            +   "S.A_UCHIWAKE_ID, "
            +   "S.A_KOSKIKI_ID, "
            +   "S.A_DATA_TIMESTANP, "
            +   "S.A_REC_TIMESTAMP, "
            +   "S.A_REC_UPDATE_ID "
            + ")VALUES( "
            +   "RAWTOHEX(M.C_REC_ID), "
            +   "RAWTOHEX(M.C_KANSI_ID), "
            +   "RAWTOHEX(M.C_HONKIKI_ID), "
            +   "RAWTOHEX(M.C_UTIKIKI_ID), "
            +   "RAWTOHEX(M.C_KOSKIKI_ID), "
            +   "M.C_TIMESTAMP, "
            +   "SYSDATE, "
            +   "? "
            + ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public ESotiSetubiMerageDAO(String userId) {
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
        int index = 0;
        ps.setString(++index, EquipConstants.REC_UPDATE_ID);
        ps.setString(++index, EquipConstants.REC_UPDATE_ID);
        return ps;
    }
}

/*
 * $Log: ESotiSetubiMerageDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
