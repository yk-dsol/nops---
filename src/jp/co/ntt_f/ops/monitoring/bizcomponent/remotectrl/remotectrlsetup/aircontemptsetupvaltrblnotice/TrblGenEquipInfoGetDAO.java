package jp.co.ntt_f.ops.monitoring.bizcomponent.remotectrl.remotectrlsetup.aircontemptsetupvaltrblnotice;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 異常発生設備情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class TrblGenEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: TrblGenEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TrblGenEquipInfoGetDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "TrblGenEquipInfoGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
                    + " SOTI.A_SITEN_CD AS SOTI_SITEN_CD,"
                    + " SOTI.A_EIGYO_CD AS SOTI_EIGYO_CD,"
                    + " SOTI.A_SC_CD AS SOTI_SC_CD,"
                    + " SOTI.A_BILL_ID AS SOTI_BILL_ID,"
                    + " SOTI.A_SOT_NM1, SOTI.A_SOT_NM2, SOTI.A_GOKI,"
                    + " NVL(SITEN.A_SITEN_NM, '？？？？？') AS SITEN_NM,"
                    + " NVL(EIGYO.A_EIGYO_NM, '？？？？？') AS EIGYO_NM,"
                    + " NVL(SC.A_SC_NM, '？？？？？？？？？？') AS SC_NM,"
                    + " NVL(BILL.A_BILL_NM, '？？？？？？？？？？？？？') AS BILL_NM,"
                    + " NVL(MULTI.A_CODE_PROP_NM, '？') AS CODE_PROP_NM"
                    + " FROM"
                    + " E_SOTI SOTI,"
                    + " E_SITEN SITEN,"
                    + " E_EIGYO EIGYO,"
                    + " E_SC SC,"
                    + " E_KIKIBILL BILL,"
                    + " E_MULTIPURP_CODE MULTI"
                    + " WHERE"
                    + " SOTI.A_SOTI_ID = ?"
                    + " AND SOTI.A_GENYOU_FLG = ?"
                    + " AND SITEN.A_SITEN_CD (+) = SOTI.A_SITEN_CD"
                    + " AND SITEN.A_GENYOU_FLG (+) = ?"
                    + " AND EIGYO.A_SITEN_CD (+) = SOTI.A_SITEN_CD"
                    + " AND EIGYO.A_EIGYO_CD (+) = SOTI.A_EIGYO_CD"
                    + " AND EIGYO.A_GENYOU_FLG (+) = ?"
                    + " AND SC.A_SITEN_CD (+) = SOTI.A_SITEN_CD"
                    + " AND SC.A_EIGYO_CD (+) = SOTI.A_EIGYO_CD"
                    + " AND SC.A_SC_CD (+) = SOTI.A_SC_CD"
                    + " AND SC.A_GENYOU_FLG (+) = ?"
                    + " AND BILL.A_SITEN_CD (+) = SOTI.A_SITEN_CD"
                    + " AND BILL.A_EIGYO_CD (+) = SOTI.A_EIGYO_CD"
                    + " AND BILL.A_SC_CD (+) = SOTI.A_SC_CD"
                    + " AND BILL.A_BILL_ID (+) = SOTI.A_BILL_ID"
                    + " AND BILL.A_GENYOU_FLG (+) = ?"
                    + " AND MULTI.A_MULTCODE_ID (+) = ?"
                    + " AND MULTI.A_CODE_PROP (+) = BILL.A_BLRANK_CD"
                    + " AND MULTI.A_YUKO_FROM_DT (+) <= SYSDATE"
                    + " AND MULTI.A_YUKO_END_DT (+) >= SYSDATE";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param newUserId ユーザID
     */
    public TrblGenEquipInfoGetDAO(String functionName, String newUserId) {
        super(functionName, newUserId);
    }

    /**
     * <p>[概 要] 運転状態情報1を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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
        TrblGenEquipInfoGetBO paramBo = (TrblGenEquipInfoGetBO) bo;
        int index = 0;
        ps.setString(++index, paramBo.getSotiId());
        ps.setInt(++index, paramBo.getGenyouFlg());
        ps.setInt(++index, paramBo.getGenyouFlg());
        ps.setInt(++index, paramBo.getGenyouFlg());
        ps.setInt(++index, paramBo.getGenyouFlg());
        ps.setInt(++index, paramBo.getGenyouFlg());
        ps.setString(++index, paramBo.getMultcodeId());
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();
        while (rs.next()) {
            TrblGenEquipInfoGetBO row = new TrblGenEquipInfoGetBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            row.setSotiSitenCd(wrap.getIntNull("SOTI_SITEN_CD"));
            row.setSotiEigyoCd(wrap.getIntNull("SOTI_EIGYO_CD"));
            row.setSotiScCd(wrap.getIntNull("SOTI_SC_CD"));
            row.setSotiBillId(rs.getString("SOTI_BILL_ID"));
            row.setSotNm1(rs.getString("A_SOT_NM1"));
            row.setSotNm2(rs.getString("A_SOT_NM2"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setSitenNm(rs.getString("SITEN_NM"));
            row.setEigyoNm(rs.getString("EIGYO_NM"));
            row.setScNm(rs.getString("SC_NM"));
            row.setBillNm(rs.getString("BILL_NM"));
            row.setCodePropNm(rs.getString("CODE_PROP_NM"));
            list.add(row);
        }
        return list;
    }
}
/*
 * $Log: TrblGenEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
