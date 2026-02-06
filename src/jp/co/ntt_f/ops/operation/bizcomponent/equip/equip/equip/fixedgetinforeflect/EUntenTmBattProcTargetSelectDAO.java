package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態（蓄電池）処理対象検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/27 CWK2-0271PT2 対応。
 *            2006/12/21 CWK2-0029S後 対応。
 *            2012/10/11 CWII-1688 SIバグ修正</p>
 * <p>Copyright(c) 2006, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/27 広瀬 直之 初版
 * @author 2006/12/21 広瀬 直之 CWK2-0029S後
 * @author 2012/10/11 水野 陽一 CWII-1688 SIバグ修正
 * @author 2012/11/27 林 範そく CWII-1688 SIバグ修正
 */
public final class EUntenTmBattProcTargetSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EUntenTmBattProcTargetSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転状態（蓄電池）処理対象検索処理";

    // CWII-1688 SI 追加開始
    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "EUntenTmBattProcTargetSelectDAO";
    // CWII-1688 SI 追加終了

    /**
     * ヒント句です。
     */
    private static final String HINT =
    // CWII-1688 SI 修正行
        // DBUtil.createSelHint("", "EUntenTmBattProcTargetSelectDAO");
        DBUtil.createSelHint("LEADING(HOJ) INDEX_SS(SOT E_SOTI_N12) USE_NL(KSK) USE_HASH(SOT)", CLASS_NAME);

    // CWII-1688 SI 追加開始
    /**
     * ヒント句２です。
     */
    private static final String HINT2 =
        DBUtil.createSelHint("ORDERED INDEX_SS(SOT E_SOTI_N12) INDEX(UNT E_UNTEN_TM_P) USE_NL(UNT)",
                             CLASS_NAME);
    // CWII-1688 SI 追加終了

    /**
     * SQL文です。
     */
    private static final String SQL =
        // CWK2-0029S後 修正開始
        //"SELECT "
        //+ HINT + " "
        //+     "SOT.A_SOTI_ID, "
        //+     "SOT.A_BILL_ID "
        //+ "FROM "
        //+     "E_SOTI SOT, "
        //+     "TW_KSK_SETTEI KSK "
        //+ "WHERE "
        //+     "SOT.A_EIGYO_CD = ? "
        //+     "AND "
        //+     "SOT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        //+     "AND "
        //+     "KSK.C_SOTI_ID = HEXTORAW(SOT.A_SOTI_ID) "
        "SELECT "
        + HINT + " "
        +     "SOT.A_SOTI_ID, "
        +     "SOT.A_BILL_ID "
        + "FROM "
        +     "E_SOTI SOT, "
        +     "TW_KSK_SETTEI KSK, "
        +     "TW_HOJI_KANRI HOJ "
        + "WHERE "
        +     "SOT.A_EIGYO_CD = ? "
        +     "AND "
        +     "SOT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +     "AND "
        +     "KSK.C_SOTI_ID = HEXTORAW(SOT.A_SOTI_ID) "
        +     "AND "
        +     "KSK.C_REC_ID = HOJ.C_KSKREC_ID "
        // CWK2-0029S後 修正終了
        + "UNION "
        + "SELECT "
        // CWII-1688 SI 追加行
        + HINT2 + " "
        +     "SOT.A_SOTI_ID, "
        +     "SOT.A_BILL_ID "
        + "FROM "
        +     "E_SOTI SOT, "
        +     "E_UNTEN_TM UNT "
        + "WHERE "
        +     "SOT.A_EIGYO_CD = ? "
        +     "AND "
        +     "SOT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +     "AND "
        +     "UNT.A_SOTI_ID = SOT.A_SOTI_ID "
        +     "AND "
        +     "UNT.A_ENGBATSBT_CD IN ('"
        +           EngBatSbtCdConstants.BAT_48V + "', '"
        +           EngBatSbtCdConstants.BAT_OTHER + "') ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EUntenTmBattProcTargetSelectDAO(String userId) {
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
            while (rs.next()) {
                EUntenTmBO row = new EUntenTmBO();
                row.setSotiId(rs.getString("A_SOTI_ID"));
                row.setBillId(rs.getString("A_BILL_ID"));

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
        ps.setInt(++index, mbo.getEigyoCd());
        return ps;
    }
}

/*
 * $Log: EUntenTmBattProcTargetSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
