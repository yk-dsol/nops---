package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 比較判定情報取得クラスです。</p>
 * <p>[詳 細] 日報／月報情報索引情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0144PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
final class CompareJudgeInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: CompareJudgeInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CompareJudgeInfoGetDAO.class);

    /**
     * 比較判定情報取得処理の実行処理名です。
     */
    private static final String FUNCTION_NAME = "比較判定情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(IDX E_NIP_GEP_IDX_N2)", "CompareJudgeInfoGetDAO");

    /**
     * SQL文です。
     */
    private static final String SQL = "SELECT "
                + HINT
                + " IDX.A_NIGE_SAKUIN_ID,"
                + " IDX.A_NIPPO_SAKUIN_ID,"
                + " IDX.A_SITEN_CD,"
                + " IDX.A_EIGYO_CD,"
                + " IDX.A_SC_CD,"
                + " IDX.A_BILL_ID,"
                + " IDX.A_BILL_RID,"
                + " IDX.A_FLOOR_CD,"
                + " IDX.A_FLOOR_NM,"
                + " IDX.A_SOTI_ID,"
                + " IDX.A_KSOUCHI_RID,"
                + " IDX.A_SISNKAI_BK_RID,"
                + " IDX.A_SISNKAI_SO_CD,"
                + " IDX.A_SISNKAI_SO_RID,"
                + " IDX.A_SISNJGHB_CD,"
                + " IDX.A_SISNJGBU_CD,"
                + " IDX.A_SISNJGSH_CD,"
                + " IDX.A_KEISOKU_NO,"
                + " IDX.A_KEISOKU_CD,"
                + " IDX.A_KEISOKU_NM,"
                + " NVL(IDX.A_KEISOKUTANSISBT_CD, 1) A_KEISOKUTANSISBT_CD,"
                + " IDX.A_KEISOKUTANI_CD,"
                + " IDX.A_KEISOKUTANI_NM,"
                + " NVL(IDX.A_KYOKUSEI, '0') A_KYOKUSEI,"
                + " IDX.A_BAIRITU,"
                + " NVL(IDX.A_HOSEI, 0) A_HOSEI,"
                + " IDX.A_TEIKAKU,"
                + " NIP.A_NIPPO_KIROKU_ID"
                + " FROM E_NIP_GEP_IDX IDX, E_NIPPO NIP";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CompareJudgeInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 比較判定情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {

        CompareJudgeInfoGetBO compareBO = (CompareJudgeInfoGetBO)bo;

        StringBuffer sql = new StringBuffer(SQL);

        sql.append(" WHERE");
        sql.append(" IDX.A_SITEN_CD = ?");                // ブロック支店CD
        sql.append(" AND IDX.A_EIGYO_CD = ?");            // 県域支店CD
        sql.append(" AND IDX.A_SC_CD = ?");               // サービスセンタCD
        sql.append(" AND IDX.A_BILL_ID = ?");             // ビルID
        sql.append(" AND IDX.A_SOTI_ID = ?");             // 監視装置ID
        sql.append(" AND IDX.A_KEISOKU_NO = ?");          // 計測端子番号

        if (compareBO.isNeededSNMPEquip()) {
            // SNMP装置の場合
            sql.append(" AND IDX.A_KEISOKU_CD = ?");          // 計測内容CD
        }
        sql.append(" AND NIP.A_NIPPO_SAKUIN_ID ( + ) = IDX.A_NIPPO_SAKUIN_ID");
                                                          // 日報・月報記録索引ID
        sql.append(" AND NIP.A_KEISOKU_DT ( + ) = TO_DATE(? ,'YYYYMMDD')");
                                                          // 計測日
        sql.append(" ORDER BY IDX.A_NIGE_SAKUIN_ID DESC, NIP.A_NIPPO_SAKUIN_ID DESC");

        return sql.toString();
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

        PreparedStatementWrap psw = new PreparedStatementWrap(ps);
        CompareJudgeInfoGetBO compareBO = (CompareJudgeInfoGetBO)bo;
        int index = 0;

        psw.setInt(++index, compareBO.getSitenCd());         // ブロック支店CD
        psw.setInt(++index, compareBO.getEigyoCd());         // 県域支店CD
        psw.setInt(++index, compareBO.getScCd());            // サービスセンタCD
        psw.setString(++index, compareBO.getBillId());       // ビルID
        psw.setString(++index, compareBO.getSotiId());       // 監視装置ID
        psw.setIntNull(++index, compareBO.getKeisokuNo());   // 計測端子番号

        if (compareBO.isNeededSNMPEquip()) {
            // SNMP装置の場合
            psw.setInt(++index, compareBO.getKeisokuCd());     // 計測内容CD
        }
        psw.setString(++index, compareBO.getClockInfoDate());  // 時計情報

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

        ArrayList list = new ArrayList();

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            CompareJudgeInfoGetBO rec;
            while (rsWrap.next()) {
                rec = new CompareJudgeInfoGetBO();

                rec.setNigeSakuinId(rsWrap.getLong("A_NIGE_SAKUIN_ID"));
                rec.setNippoSakuinId(rsWrap.getLong("A_NIPPO_SAKUIN_ID"));
                rec.setSitenCd(rsWrap.getInt("A_SITEN_CD"));
                rec.setEigyoCd(rsWrap.getInt("A_EIGYO_CD"));
                rec.setScCd(rsWrap.getInt("A_SC_CD"));
                rec.setBillId(rsWrap.getString("A_BILL_ID"));
                rec.setBillRid(rsWrap.getLong("A_BILL_RID"));
                rec.setFloorCd(rsWrap.getInt("A_FLOOR_CD"));
                rec.setFloorNm(rsWrap.getString("A_FLOOR_NM"));
                rec.setSotiId(rsWrap.getString("A_SOTI_ID"));
                rec.setKsouchiRid(rsWrap.getLong("A_KSOUCHI_RID"));
                rec.setSisnkaiBkRid(rsWrap.getLongNull("A_SISNKAI_BK_RID"));
                rec.setSisnkaiSoCd(rsWrap.getInt("A_SISNKAI_SO_CD"));
                rec.setSisnkaiSoRid(rsWrap.getLong("A_SISNKAI_SO_RID"));
                rec.setSisnjghbCd(rsWrap.getIntNull("A_SISNJGHB_CD"));
                rec.setSisnjgbuCd(rsWrap.getIntNull("A_SISNJGBU_CD"));
                rec.setSisnjgshCd(rsWrap.getInt("A_SISNJGSH_CD"));
                rec.setKeisokuNo(rsWrap.getIntNull("A_KEISOKU_NO"));
                rec.setKeisokuCd(rsWrap.getInt("A_KEISOKU_CD"));
                rec.setKeisokuNm(rsWrap.getString("A_KEISOKU_NM"));
                rec.setKeisokutansisbtCd(rsWrap.getIntNull("A_KEISOKUTANSISBT_CD"));
                rec.setKeisokutaniCd(rsWrap.getIntNull("A_KEISOKUTANI_CD"));
                rec.setKeisokutaniNm(rsWrap.getString("A_KEISOKUTANI_NM"));
                rec.setKyokusei(rsWrap.getString("A_KYOKUSEI"));
                rec.setBairitu(rsWrap.getBigDecimal("A_BAIRITU"));
                rec.setHosei(rsWrap.getBigDecimal("A_HOSEI"));
                rec.setTeikaku(rsWrap.getBigDecimal("A_TEIKAKU"));
                rec.setNippoKirokuId(rsWrap.getLongNull("A_NIPPO_KIROKU_ID"));
                list.add(rec);
            }
        }
        return list;
    }

}
/*
 * $Log: CompareJudgeInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */