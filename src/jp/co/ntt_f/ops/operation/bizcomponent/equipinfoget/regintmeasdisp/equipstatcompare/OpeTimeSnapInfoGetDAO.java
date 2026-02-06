package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatcompare;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.OpeTimeSnapInfoGetRsltBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転時間スナップ情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class OpeTimeSnapInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeTimeSnapInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = " 運転時間スナップ情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "OpeTimeSnapInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeTimeSnapInfoGetDAO.class);

    /**
     * SQL（パターン１）です。
     */
    private static final String SQL_1 = "SELECT "
        + HINT
        + " A1.A_SOTI_ID SOTI_ID"
        + ", A1.A_ENGBATSBT_CD MOT_ENGBATSBT_CD"
        + ", A1.A_SOUCHI_COND MOT_SOUCHI_COND"
        + ", A1.A_UNTEN_TM MOT_UNTEN_TM"
        + ", A1.A_UNTEN_IM_TM MOT_UNTEN_IM_TM"
        + ", C1.A_CODE_PROP1 MOT_UNTEN_TM_NM"
        + ", C1.A_CODE_PROP2 MOT_CALC_FUNO_NM"
        + ", A2.A_ENGBATSBT_CD SAK_ENGBATSBT_CD"
        + ", A2.A_SOUCHI_COND SAK_SOUCHI_COND"
        + ", A2.A_UNTEN_TM SAK_UNTEN_TM"
        + ", A2.A_UNTEN_IM_TM SAK_UNTEN_IM_TM"
        + ", C2.A_CODE_PROP1 SAK_UNTEN_TM_NM"
        + ", C2.A_CODE_PROP2 SAK_CALC_FUNO_NM"
        + " FROM E_UNTEN_TM_SNAP A1"
        + ", E_MULTIPURP_CODE C1"
        + ", E_UNTEN_TM_SNAP A2"
        + ", E_MULTIPURP_CODE C2"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A2.A_SNAP_GID = ?"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_ENGBATSBT_CD = A1.A_ENGBATSBT_CD"
        + " AND C1.A_MULTCODE_ID(+) = ?"
        + " AND C1.A_CODE_PROP(+) = SUBSTR(A1.A_ENGBATSBT_CD, 1, 1)"
        + " AND C1.A_YUKO_FROM_DT(+) <= ?"
        + " AND C1.A_YUKO_END_DT(+) > ?"
        + " AND C2.A_MULTCODE_ID(+) = ?"
        + " AND C2.A_CODE_PROP(+) = SUBSTR(A2.A_ENGBATSBT_CD, 1, 1)"
        + " AND C2.A_YUKO_FROM_DT(+) <= ?"
        + " AND C2.A_YUKO_END_DT(+) > ?";

    /**
     * SQL（パターン２）です。
     */
    private static final String SQL_2 = "SELECT "
        + HINT
        + " A1.A_SOTI_ID SOTI_ID"
        + ", A1.A_ENGBATSBT_CD MOT_ENGBATSBT_CD"
        + ", A1.A_SOUCHI_COND MOT_SOUCHI_COND"
        + ", A1.A_UNTEN_TM MOT_UNTEN_TM"
        + ", A1.A_UNTEN_IM_TM MOT_UNTEN_IM_TM"
        + ", C1.A_CODE_PROP1 MOT_UNTEN_TM_NM"
        + ", C1.A_CODE_PROP2 MOT_CALC_FUNO_NM"
        + ", NULL SAK_ENGBATSBT_CD"
        + ", NULL SAK_SOUCHI_COND"
        + ", NULL SAK_UNTEN_TM"
        + ", NULL SAK_UNTEN_IM_TM"
        + ", NULL SAK_UNTEN_TM_NM"
        + ", NULL SAK_CALC_FUNO_NM"
        + " FROM E_UNTEN_TM_SNAP A1"
        + ", E_MULTIPURP_CODE C1"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND NOT EXISTS("
        + " SELECT A_SNAP_GID"
        + " FROM E_UNTEN_TM_SNAP A2"
        + " WHERE A2.A_SNAP_GID = ?"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_ENGBATSBT_CD = A1.A_ENGBATSBT_CD )"
        + " AND C1.A_MULTCODE_ID(+) = ?"
        + " AND C1.A_CODE_PROP(+) = SUBSTR(A1.A_ENGBATSBT_CD, 1, 1)"
        + " AND C1.A_YUKO_FROM_DT(+) <= ?"
        + " AND C1.A_YUKO_END_DT(+) > ?";

    /**
     * SQL（パターン３）です。
     */
    private static final String SQL_3 = "SELECT "
        + HINT
        + " A2.A_SOTI_ID SOTI_ID"
        + ", NULL MOT_ENGBATSBT_CD"
        + ", NULL MOT_SOUCHI_COND"
        + ", NULL MOT_UNTEN_TM"
        + ", NULL MOT_UNTEN_IM_TM"
        + ", NULL MOT_UNTEN_TM_NM"
        + ", NULL MOT_CALC_FUNO_NM"
        + ", A2.A_ENGBATSBT_CD SAK_ENGBATSBT_CD"
        + ", A2.A_SOUCHI_COND SAK_SOUCHI_COND"
        + ", A2.A_UNTEN_TM SAK_UNTEN_TM"
        + ", A2.A_UNTEN_IM_TM SAK_UNTEN_IM_TM"
        + ", C2.A_CODE_PROP1 SAK_UNTEN_TM_NM"
        + ", C2.A_CODE_PROP2 SAK_CALC_FUNO_NM"
        + " FROM E_UNTEN_TM_SNAP A2"
        + ", E_MULTIPURP_CODE C2"
        + " WHERE NOT EXISTS ("
        + " SELECT A_SNAP_GID"
        + " FROM E_UNTEN_TM_SNAP A1"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A1.A_SOTI_ID = A2.A_SOTI_ID"
        + " AND A1.A_ENGBATSBT_CD = A2.A_ENGBATSBT_CD )"
        + " AND A2.A_SNAP_GID = ?"
        + " AND C2.A_MULTCODE_ID(+) = ?"
        + " AND C2.A_CODE_PROP(+) = SUBSTR(A2.A_ENGBATSBT_CD, 1, 1)"
        + " AND C2.A_YUKO_FROM_DT(+) <= ?"
        + " AND C2.A_YUKO_END_DT(+) > ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeTimeSnapInfoGetDAO(String userId) {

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
        sb.append(", MOT_ENGBATSBT_CD DESC");
        sb.append(", SAK_ENGBATSBT_CD DESC");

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
        ps.setLong(++index, paramBO.getSnapGid2());                     // スナップグループ管理ID2
        ps.setString(++index, MultipurpCodeManager.ENGINE_BATTERY_TIME);    // "002027"
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());              // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());              // 記録日時１
        ps.setString(++index, MultipurpCodeManager.ENGINE_BATTERY_TIME);   // "002027"
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());              // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());              // 記録日時２

        // パターン２
        ps.setLong(++index, paramBO.getSnapGid1());                     // スナップグループ管理ID1
        ps.setLong(++index, paramBO.getSnapGid2());                     // スナップグループ管理ID2
        ps.setString(++index, MultipurpCodeManager.ENGINE_BATTERY_TIME);   // "001002"
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());              // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());              // 記録日時１

        // パターン３
        ps.setLong(++index, paramBO.getSnapGid1());                     // スナップグループ管理ID1
        ps.setLong(++index, paramBO.getSnapGid2());                     // スナップグループ管理ID2
        ps.setString(++index, MultipurpCodeManager.ENGINE_BATTERY_TIME);   // "001002"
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

            OpeTimeSnapInfoGetRsltBO record = new OpeTimeSnapInfoGetRsltBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            record.setSotiId(rs.getString("SOTI_ID"));
            record.setMotEngbatsbtCd(rs.getString("MOT_ENGBATSBT_CD"));
            record.setMotSouchiCond(wrap.getIntNull("MOT_SOUCHI_COND"));
            record.setMotUntenTm(wrap.getIntNull("MOT_UNTEN_TM"));
            record.setMotUntenImTm(wrap.getIntNull("MOT_UNTEN_IM_TM"));
            record.setMotUntenTmNm(rs.getString("MOT_UNTEN_TM_NM"));
            record.setMotCalcFunoNm(rs.getString("MOT_CALC_FUNO_NM"));
            record.setSakEngbatsbtCd(rs.getString("SAK_ENGBATSBT_CD"));
            record.setSakSouchiCond(wrap.getIntNull("SAK_SOUCHI_COND"));
            record.setSakUntenTm(wrap.getIntNull("SAK_UNTEN_TM"));
            record.setSakUntenImTm(wrap.getIntNull("SAK_UNTEN_IM_TM"));
            record.setSakUntenTmNm(rs.getString("SAK_UNTEN_TM_NM"));
            record.setSakCalcFunoNm(rs.getString("SAK_CALC_FUNO_NM"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: OpeTimeSnapInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
