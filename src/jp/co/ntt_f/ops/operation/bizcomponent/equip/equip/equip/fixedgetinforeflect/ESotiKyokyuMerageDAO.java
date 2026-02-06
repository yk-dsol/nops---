package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置・供給先対応比較反映クラスです。</p>
 * <p>[詳 細] 装置・供給先対応を比較し、差分データを設備監視テーブルへ反映です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */

public final class ESotiKyokyuMerageDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESotiKyokyuMerageDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置供給先対応比較反映機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "ESotiKyokyuMerageDAO");

    /**
     * マージ用SQL文です。
     */
    private static final String SQL =
        "MERGE "
            + HINT + " "
            + "INTO "
            +    "E_SOTI_KYOKYU S "
            + "USING "
            +    "TW_SOTI_KYOKYU M "
            + "ON (M.C_REC_ID = HEXTORAW(S.A_SOTI_KYOKYU)) "
            + "WHEN MATCHED THEN "
            + "UPDATE SET "
            +   "S.A_HONKIKI_ID = RAWTOHEX(M.C_HONKIKI_ID), "
            +   "S.A_KYOKYU_CD = M.C_KYOKYU_CD, "
            +   "S.A_KYOKYUGA = M.C_KYOKYUGA, "
            +   "S.A_BASYO = M.C_BASYO, "
            +   "S.A_DATA_TIMESTANP = M.C_TIMESTAMP, "
            +   "S.A_REC_TIMESTAMP = SYSDATE, "
            +   "S.A_REC_UPDATE_ID = ? "
            + "WHEN NOT MATCHED THEN "
            + "INSERT ( "
            +   "S.A_SOTI_KYOKYU, "
            +   "S.A_HONKIKI_ID, "
            +   "S.A_KYOKYU_CD, "
            +   "S.A_KYOKYUGA, "
            +   "S.A_BASYO, "
            +   "S.A_DATA_TIMESTANP, "
            +   "S.A_REC_TIMESTAMP, "
            +   "S.A_REC_UPDATE_ID "
            + ")VALUES( "
            +   "RAWTOHEX(M.C_REC_ID), "
            +   "RAWTOHEX(M.C_HONKIKI_ID), "
            +   "M.C_KYOKYU_CD, "
            +   "M.C_KYOKYUGA, "
            +   "M.C_BASYO, "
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
    public ESotiKyokyuMerageDAO(String userId) {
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
 * $Log: ESotiKyokyuMerageDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
