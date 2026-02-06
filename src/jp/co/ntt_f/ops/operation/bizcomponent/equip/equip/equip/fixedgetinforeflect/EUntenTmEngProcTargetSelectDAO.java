package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態（エンジン）処理対象検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/27 CWK2-0271PT2 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/27 広瀬 直之 初版
 */
public final class EUntenTmEngProcTargetSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EUntenTmEngProcTargetSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転状態（エンジン）処理対象検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "EUntenTmEngProcTargetSelectDAO");

    /**
     * SQL文です。
     */
    private static final String SQL =
        "SELECT "
        + HINT + " "
        + "DISTINCT "
        +     "SOT.A_SOTI_ID, "
        +     "ST1.A_UNTEN_IM_TM A_UNTEN_IM_TM "
        + "FROM "
        +     "E_SOTI SOT, "
        +     "E_CHIKI CKI, "
        +     "("
        +         "SELECT "
        +             "KKO.C_KANSI_ID, "
        +             "MIN(TO_NUMBER(SUBSTR(LPAD(RTRIM(ENG.C_RUN_TM), 6, ' '), 1, 3)) * 60 "
        +             " + TO_NUMBER(SUBSTR(RTRIM(ENG.C_RUN_TM), -2, 2))) A_UNTEN_IM_TM "
        +         "FROM "
        +             "TW_KANSIKOSEI KKO, "
        +             "TW_SOTI_ENGINE ENG "
        +         "WHERE "
        +             "KKO.C_HONKIKI_ID = ENG.C_HONKIKI_ID "
        +         "GROUP BY "
        +             "KKO.C_KANSI_ID "
        +     ") ST1 "
        + "WHERE "
        +     "SOT.A_EIGYO_CD = ? "
        +     "AND "
        +     "SOT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +     "AND "
        +     "CKI.A_SOTI_ID = SOT.A_SOTI_ID "
        +     "AND "
        +     "CKI.A_TIKITANSISBT_CD = " + TikiTansiSbtCdConstants.ENGINE_OPERATION + " "
        +     "AND "
        +     "ST1.C_KANSI_ID(+) = HEXTORAW(CKI.A_SOTI_ID) ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EUntenTmEngProcTargetSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        if (rs != null) {
            ResultSetWrap rsw = new ResultSetWrap(rs);
            while (rs.next()) {
                EUntenTmBO row = new EUntenTmBO();
                row.setSotiId(rsw.getString("A_SOTI_ID"));
                row.setUntenImTm(rsw.getIntNull("A_UNTEN_IM_TM"));

                list.add(row);
            }
        }
        return list;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
        IBusinessObject bo) throws SQLException {

        GetDataReflectMdbMessageBO mbo = (GetDataReflectMdbMessageBO) bo;
        int index = 0;
        ps.setInt(++index, mbo.getEigyoCd());
        return ps;
    }
}

/*
 * $Log: EUntenTmEngProcTargetSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
