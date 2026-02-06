package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatcompare;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.MeasSnapInfoGetRsltBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測スナップ情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/12/16 CWK2-0356 PT 対応。</p>
 * <p>        2006/04/27 CWK2-0273 SI3 対応。</p>
 * <p>        2018/02/09 CWIII-0689 PT修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/04/27 鈴木 加奈 CWK2-0273 SI3 SQL改善
 * @author 2018/02/09 陳 ろ CWIII-0689 PT修正
 */
public class MeasSnapInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasSnapInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = " 定間隔計測スナップ情報取得";

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint(
            // CWK2-0273 SI3 修正行
//            "INDEX(A1 E_TEIKAN_SNAP_U1) INDEX(A2 E_TEIKAN_SNAP_U1)", "MeasSnapInfoGetDAO");
            // CWIII-0689 PT 修正行
            //"INDEX(A1 E_TEIKAN_SNAP_U1) INDEX(A2 E_TEIKAN_SNAP_U1) INDEX(M1 E_TEIKAN_VAL_SNAP_P) INDEX(M2 E_TEIKAN_VAL_SNAP_N1) INDEX(C1 E_MULTIPURP_CODE_N1) INDEX(C2 E_MULTIPURP_CODE_N1) USE_NL(M1 M2 C1 C2)", "MeasSnapInfoGetDAO");
            "", "MeasSnapInfoGetDAO");

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint(
            // CWK2-0273 SI3 修正行
//            "INDEX(A1 E_TEIKAN_SNAP_U1)", "MeasSnapInfoGetDAO");
            // CWIII-0689 PT 修正行
            //"INDEX(A1 E_TEIKAN_SNAP_U1) INDEX(M1 E_TEIKAN_VAL_SNAP_P) INDEX(C1 E_MULTIPURP_CODE_N1) USE_NL(A1 M1 C1)", "MeasSnapInfoGetDAO");
            "", "MeasSnapInfoGetDAO");

    /**
     * ヒント句3です。
     */
    private static final String HINT3 = DBUtil.createSelHint(
            // CWK2-0273 SI3 修正行
//            "INDEX(A2 E_TEIKAN_SNAP_U1)", "MeasSnapInfoGetDAO");
            // CWIII-0689 PT 修正行
            //"INDEX(A2 E_TEIKAN_SNAP_U1) INDEX(M2 E_TEIKAN_VAL_SNAP_N1) INDEX(C2 E_MULTIPURP_CODE_N1) USE_NL(A2 M2 C2)", "MeasSnapInfoGetDAO");
            "", "MeasSnapInfoGetDAO");

    /**
     * ヒント句4です。
     */
    private static final String HINT4 = DBUtil.createSelHint(
            // CWK2-0273 SI3 修正行
//            "INDEX(A2 E_TEIKAN_SNAP_U1)", "MeasSnapInfoGetDAO");
            // CWIII-0689 PT 修正行
            //"INDEX(A2 E_TEIKAN_SNAP_U1) INDEX(M2 E_TEIKAN_VAL_SNAP_P) INDEX(C2 E_MULTIPURP_CODE_N1) USE_NL(A2 M2 C2)", "MeasSnapInfoGetDAO");
            "", "MeasSnapInfoGetDAO");

    /**
     * ヒント句5です。
     */
    private static final String HINT5 = DBUtil.createSelHint(
            // CWK2-0273 SI3 修正行
//            "INDEX(A1 E_TEIKAN_SNAP_U1)", "MeasSnapInfoGetDAO");
            // CWIII-0689 PT 修正行
            //"INDEX(A1 E_TEIKAN_SNAP_U1) INDEX(M1 E_TEIKAN_VAL_SNAP_N1) USE_NL(A1 M1)", "MeasSnapInfoGetDAO");
            "", "MeasSnapInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MeasSnapInfoGetDAO.class);

    /**
     * SQL（パターン１）です。
     */
    private static final String SQL_1 = "SELECT "
        + HINT1
        + " M1.A_SOTI_ID SOTI_ID"
        + ", M1.A_KEISOKU_CD MOT_KEISOKU_CD"
        + ", CASE"
        + " WHEN M1.A_KEISOKU_NM IS NULL AND M1.A_KEISOKU_CD IS NOT NULL THEN '？？？？？？？？'"
        + " WHEN M1.A_KEISOKU_CD IS NULL THEN '－'"
        + " ELSE M1.A_KEISOKU_NM"
        + " END MOT_KEISOKU_NM"
        + ", M1.A_KEISOKUTANSISBT_CD MOT_KEISOKUTANSISBT_CD"
        + ", M1.A_KEISOKUTANI_CD MOT_KEISOKUTANI_CD"
        + ", CASE"
        + " WHEN M1.A_KEISOKUTANI_NM IS NULL AND M1.A_KEISOKUTANI_CD IS NOT NULL THEN '？？？？'"
        + " ELSE M1.A_KEISOKUTANI_NM"
        + " END MOT_KEISOKUTANI_NM"
        + ", DECODE(M1.A_KYOKUSEI, 1, '-', ' ') MOT_KYOKUSEI"
        + ", M1.A_KEISOKU MOT_KEISOKU"
        + ", M1.A_KEISOKU_ERR_CD MOT_KEISOKU_ERR_CD"
        + ", NVL(C1.A_CODE_PROP1, '？？？？？') MOT_KEISOKU_ERR_NM"
        + ", M2.A_KEISOKU_CD SAK_KEISOKU_CD"
        + ", CASE"
        + " WHEN M2.A_KEISOKU_NM IS NULL AND M2.A_KEISOKU_CD IS NOT NULL THEN '？？？？？？？？'"
        + " WHEN M2.A_KEISOKU_CD IS NULL THEN '－'"
        + " ELSE M2.A_KEISOKU_NM"
        + " END SAK_KEISOKU_NM"
        + ", M2.A_KEISOKUTANSISBT_CD SAK_KEISOKUTANSISBT_CD"
        + ", M2.A_KEISOKUTANI_CD SAK_KEISOKUTANI_CD"
        + ", CASE"
        + " WHEN M2.A_KEISOKUTANI_NM IS NULL AND M2.A_KEISOKUTANI_CD IS NOT NULL THEN '？？？？'"
        + " ELSE M2.A_KEISOKUTANI_NM"
        + " END SAK_KEISOKUTANI_NM"
        + ", DECODE(M2.A_KYOKUSEI, 1, '-', ' ') SAK_KYOKUSEI"
        + ", M2.A_KEISOKU SAK_KEISOKU"
        + ", M2.A_KEISOKU_ERR_CD SAK_KEISOKU_ERR_CD"
        + ", NVL(C2.A_CODE_PROP1, '？？？？？') SAK_KEISOKU_ERR_NM"
        + " FROM E_TEIKAN_SNAP A1"
        + ", E_TEIKAN_VAL_SNAP M1"
        + ", E_MULTIPURP_CODE C1"
        + ", E_TEIKAN_SNAP A2"
        + ", E_TEIKAN_VAL_SNAP M2"
        + ", E_MULTIPURP_CODE C2"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND M1.A_TEIKAN_SNAP_ID = A1.A_TEIKAN_SNAP_ID"
        + " AND C1.A_MULTCODE_ID(+) = ?"
        + " AND C1.A_CODE_PROP(+) = M1.A_KEISOKU_ERR_CD"
        + " AND C1.A_YUKO_FROM_DT(+) <= ?"
        + " AND C1.A_YUKO_END_DT(+) > ?"
        + " AND A2.A_SNAP_GID = ?"
        + " AND M2.A_TEIKAN_SNAP_ID = A2.A_TEIKAN_SNAP_ID"
        + " AND M2.A_SOTI_ID = M1.A_SOTI_ID"
        + " AND ((M2.A_KEISOKU_CD = M1.A_KEISOKU_CD)"
        + " OR (M2.A_KEISOKU_CD IS NULL"
        + " AND M2.A_KEISOKU_ERR_CD = ?"
        + " AND M1.A_KEISOKU_CD IS NULL"
        + " AND M1.A_KEISOKU_ERR_CD = ?))"
        + " AND C2.A_MULTCODE_ID(+) = ?"
        + " AND C2.A_CODE_PROP(+) = M2.A_KEISOKU_ERR_CD"
        + " AND C2.A_YUKO_FROM_DT(+) <= ?"
        + " AND C2.A_YUKO_END_DT(+) > ?";

    /**
     * SQL（パターン２）です。
     */
    private static final String SQL_2 = "SELECT "
        + HINT2
        + " M1.A_SOTI_ID SOTI_ID"
        + ", M1.A_KEISOKU_CD MOT_KEISOKU_CD"
        + ", CASE"
        + " WHEN M1.A_KEISOKU_NM IS NULL AND M1.A_KEISOKU_CD IS NOT NULL THEN '？？？？？？？？'"
        + " WHEN M1.A_KEISOKU_CD IS NULL THEN '－'"
        + " ELSE M1.A_KEISOKU_NM"
        + " END MOT_KEISOKU_NM"
        + ", M1.A_KEISOKUTANSISBT_CD MOT_KEISOKUTANSISBT_CD"
        + ", M1.A_KEISOKUTANI_CD MOT_KEISOKUTANI_CD"
        + ", CASE"
        + " WHEN M1.A_KEISOKUTANI_NM IS NULL AND M1.A_KEISOKUTANI_CD IS NOT NULL THEN '？？？？'"
        + " ELSE M1.A_KEISOKUTANI_NM"
        + " END MOT_KEISOKUTANI_NM"
        + ", DECODE(M1.A_KYOKUSEI, 1, '-', ' ') MOT_KYOKUSEI"
        + ", M1.A_KEISOKU MOT_KEISOKU"
        + ", M1.A_KEISOKU_ERR_CD MOT_KEISOKU_ERR_CD"
        + ", NVL(C1.A_CODE_PROP1, '？？？？？') MOT_KEISOKU_ERR_NM"
        + ", NULL SAK_KEISOKU_CD"
        + ", NULL SAK_KEISOKU_NM"
        + ", NULL SAK_KEISOKUTANSISBT_CD"
        + ", NULL SAK_KEISOKUTANI_CD"
        + ", NULL SAK_KEISOKUTANI_NM"
        + ", NULL SAK_KYOKUSEI"
        + ", NULL SAK_KEISOKU"
        + ", NULL SAK_KEISOKU_ERR_CD"
        + ", NULL SAK_KEISOKU_ERR_NM"
        + " FROM E_TEIKAN_SNAP A1"
        + ", E_TEIKAN_VAL_SNAP M1"
        + ", E_MULTIPURP_CODE C1"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND M1.A_TEIKAN_SNAP_ID = A1.A_TEIKAN_SNAP_ID"
        + " AND NOT (M1.A_KEISOKU_ERR_CD = ? "
        + " AND M1.A_KEISOKU_CD IS NULL )"
        + " AND C1.A_MULTCODE_ID(+) = ?"
        + " AND C1.A_CODE_PROP(+) = M1.A_KEISOKU_ERR_CD"
        + " AND C1.A_YUKO_FROM_DT(+) <= ?"
        + " AND C1.A_YUKO_END_DT(+) > ?"
        + " AND NOT EXISTS ("
        + " SELECT "
        + HINT3
        + " A2.A_TEIKAN_SNAP_ID"
        + " FROM E_TEIKAN_SNAP A2"
        + ", E_TEIKAN_VAL_SNAP M2"
        + " WHERE A2.A_SNAP_GID = ?"
        + " AND M2.A_TEIKAN_SNAP_ID = A2.A_TEIKAN_SNAP_ID"
        + " AND M2.A_SOTI_ID = M1.A_SOTI_ID"
        + " AND ((M2.A_KEISOKU_CD = M1.A_KEISOKU_CD)"
        + " OR (M2.A_KEISOKU_CD IS NULL"
        + " AND M2.A_KEISOKU_ERR_CD = ?"
        + " AND M1.A_KEISOKU_CD IS NULL"
        + " AND M1.A_KEISOKU_ERR_CD = ?)))";

    /**
     * SQL（パターン３）です。
     */
    private static final String SQL_3 = "SELECT "
        + HINT4
        + " M2.A_SOTI_ID SOTI_ID"
        + ", NULL MOT_KEISOKU_CD"
        + ", NULL MOT_KEISOKU_NM"
        + ", NULL MOT_KEISOKUTANSISBT_CD"
        + ", NULL MOT_KEISOKUTANI_CD"
        + ", NULL MOT_KEISOKUTANI_NM"
        + ", NULL MOT_KYOKUSEI"
        + ", NULL MOT_KEISOKU"
        + ", NULL MOT_KEISOKU_ERR_CD"
        + ", NULL MOT_KEISOKU_ERR_NM"
        + ", M2.A_KEISOKU_CD SAK_KEISOKU_CD"
        + ", CASE"
        + " WHEN M2.A_KEISOKU_NM IS NULL AND M2.A_KEISOKU_CD IS NOT NULL THEN '？？？？？？？？'"
        + " WHEN M2.A_KEISOKU_CD IS NULL THEN '－'"
        + " ELSE M2.A_KEISOKU_NM"
        + " END SAK_KEISOKU_NM"
        + ", M2.A_KEISOKUTANSISBT_CD SAK_KEISOKUTANSISBT_CD"
        + ", M2.A_KEISOKUTANI_CD SAK_KEISOKUTANI_CD"
        + ", CASE"
        + " WHEN M2.A_KEISOKUTANI_NM IS NULL AND M2.A_KEISOKUTANI_CD IS NOT NULL THEN '？？？？'"
        + " ELSE M2.A_KEISOKUTANI_NM"
        + " END SAK_KEISOKUTANI_NM"
        + ", DECODE(M2.A_KYOKUSEI, 1, '-', ' ') SAK_KYOKUSEI"
        + ", M2.A_KEISOKU SAK_KEISOKU"
        + ", M2.A_KEISOKU_ERR_CD SAK_KEISOKU_ERR_CD"
        + ", NVL(C2.A_CODE_PROP1, '？？？？？') SAK_KEISOKU_ERR_NM"
        + " FROM E_TEIKAN_SNAP A2"
        + ", E_TEIKAN_VAL_SNAP M2"
        + ", E_MULTIPURP_CODE C2"
        + " WHERE NOT EXISTS ("
        + " SELECT "
        + HINT5
        + "A1.A_TEIKAN_SNAP_ID"
        + " FROM E_TEIKAN_SNAP A1"
        + ", E_TEIKAN_VAL_SNAP M1"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND M1.A_TEIKAN_SNAP_ID = A1.A_TEIKAN_SNAP_ID"
        + " AND M1.A_SOTI_ID = M2.A_SOTI_ID"
        + " AND ((M2.A_KEISOKU_CD = M1.A_KEISOKU_CD)"
        + " OR (M2.A_KEISOKU_CD IS NULL"
        + " AND M2.A_KEISOKU_ERR_CD = ?"
        + " AND M1.A_KEISOKU_CD IS NULL"
        + " AND M1.A_KEISOKU_ERR_CD = ?)))"
        + " AND A2.A_SNAP_GID = ?"
        + " AND M2.A_TEIKAN_SNAP_ID = A2.A_TEIKAN_SNAP_ID"
        + " AND NOT (M2.A_KEISOKU_ERR_CD = ? "
        + " AND M2.A_KEISOKU_CD IS NULL )"
        + " AND C2.A_MULTCODE_ID(+) = ?"
        + " AND C2.A_CODE_PROP(+) = M2.A_KEISOKU_ERR_CD"
        + " AND C2.A_YUKO_FROM_DT(+) <= ?"
        + " AND C2.A_YUKO_END_DT(+) > ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MeasSnapInfoGetDAO(String userId) {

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

        StringBuffer sb = new StringBuffer();

        sb.append(SQL_1);
        sb.append(" UNION ");
        sb.append(SQL_2);
        sb.append(" UNION ");
        sb.append(SQL_3);
        sb.append(" ORDER BY SOTI_ID");
        sb.append(", MOT_KEISOKU_CD");
        sb.append(", MOT_KEISOKU_ERR_CD");
        sb.append(", SAK_KEISOKU_CD");
        sb.append(", SAK_KEISOKU_ERR_CD");

        return sb.toString();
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

        SnapInfoGetReqBO paramBO = (SnapInfoGetReqBO) bo;
        int index = 0;

        // パターン１
        ps.setLong(++index, paramBO.getSnapGid1());                     // スナップグループ管理ID1
        ps.setString(++index, MultipurpCodeManager.MEAS_VALUE_ERROR);   // "001002"
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());              // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());              // 記録日時１
        ps.setLong(++index, paramBO.getSnapGid2());                     // スナップグループ管理ID2
        ps.setInt(++index, KeisokuErrCdConstants.INITIAL_VALUE);        // 計測値エラーコード
        ps.setInt(++index, KeisokuErrCdConstants.INITIAL_VALUE);        // 計測値エラーコード
        ps.setString(++index, MultipurpCodeManager.MEAS_VALUE_ERROR);   // "001002"
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());              // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());              // 記録日時２

        // パターン２
        ps.setLong(++index, paramBO.getSnapGid1());                     // スナップグループ管理ID1
        ps.setInt(++index, KeisokuErrCdConstants.COMMUNICATION_TROUBLE);   // "4"
        ps.setString(++index, MultipurpCodeManager.MEAS_VALUE_ERROR);   // "001002"
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());              // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());              // 記録日時１
        ps.setLong(++index, paramBO.getSnapGid2());                     // スナップグループ管理ID2
        ps.setInt(++index, KeisokuErrCdConstants.INITIAL_VALUE);        // 計測値エラーコード
        ps.setInt(++index, KeisokuErrCdConstants.INITIAL_VALUE);        // 計測値エラーコード

        // パターン３
        ps.setLong(++index, paramBO.getSnapGid1());                     // スナップグループ管理ID1
        ps.setInt(++index, KeisokuErrCdConstants.INITIAL_VALUE);        // 計測値エラーコード
        ps.setInt(++index, KeisokuErrCdConstants.INITIAL_VALUE);        // 計測値エラーコード
        ps.setLong(++index, paramBO.getSnapGid2());                     // スナップグループ管理ID2
        ps.setInt(++index, KeisokuErrCdConstants.COMMUNICATION_TROUBLE);   // "4"
        ps.setString(++index, MultipurpCodeManager.MEAS_VALUE_ERROR);   // "001002"
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());              // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());              // 記録日時２

        return ps;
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

        ArrayList lst = new ArrayList();
        while (rs.next()) {

            MeasSnapInfoGetRsltBO record = new MeasSnapInfoGetRsltBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            record.setSotiId(rs.getString("SOTI_ID"));
            record.setMotKeisokuCd(wrap.getIntNull("MOT_KEISOKU_CD"));
            record.setMotKeisokuNm(rs.getString("MOT_KEISOKU_NM"));
            record.setMotKeisokutansisbtCd(wrap.getIntNull("MOT_KEISOKUTANSISBT_CD"));
            record.setMotKeisokutaniCd(wrap.getIntNull("MOT_KEISOKUTANI_CD"));
            record.setMotKeisokutaniNm(rs.getString("MOT_KEISOKUTANI_NM"));
            record.setMotKyokusei(rs.getString("MOT_KYOKUSEI"));
            record.setMotKeisoku(rs.getBigDecimal("MOT_KEISOKU"));
            record.setMotKeisokuErrCd(wrap.getIntNull("MOT_KEISOKU_ERR_CD"));
            record.setMotKeisokuErrNm(rs.getString("MOT_KEISOKU_ERR_NM"));
            record.setSakKeisokuCd(wrap.getIntNull("SAK_KEISOKU_CD"));
            record.setSakKeisokuNm(rs.getString("SAK_KEISOKU_NM"));
            record.setSakKeisokutansisbtCd(wrap.getIntNull("SAK_KEISOKUTANSISBT_CD"));
            record.setSakKeisokutaniCd(wrap.getIntNull("SAK_KEISOKUTANI_CD"));
            record.setSakKeisokutaniNm(rs.getString("SAK_KEISOKUTANI_NM"));
            record.setSakKyokusei(rs.getString("SAK_KYOKUSEI"));
            record.setSakKeisoku(rs.getBigDecimal("SAK_KEISOKU"));
            record.setSakKeisokuErrCd(wrap.getIntNull("SAK_KEISOKU_ERR_CD"));
            record.setSakKeisokuErrNm(rs.getString("SAK_KEISOKU_ERR_NM"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: MeasSnapInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
