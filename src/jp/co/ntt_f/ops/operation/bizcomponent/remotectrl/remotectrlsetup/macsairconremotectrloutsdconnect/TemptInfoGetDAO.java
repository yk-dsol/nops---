package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect;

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
 * <p>[概 要] 温度情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class TemptInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: TemptInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TemptInfoGetDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "TemptInfoGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
                    + HINT
                    + " REQ.A_ENKSE_ID, ONDO.A_UNTN_CD, ONDO.A_ONDO, ONDO.A_ONDO_SET_S, ONDO.A_ONDO_SET_H"
                    + " FROM E_REQUEST REQ, E_ONDO ONDO"
                    + " WHERE REQ.A_YOUKYUK_ID = ?"
                    + " AND REQ.A_YOUKYU_SBT = ?"
                    + " AND ONDO.A_ONDG_ID = REQ.A_ONDG_ID"
                    + " AND ONDO.A_ZONE_NO = ?"
                    + " AND ONDO.A_UNIT_NO = ?"
                    + " AND ONDO.A_SOTI_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param newUserId ユーザID
     */
    public TemptInfoGetDAO(String functionName, String newUserId) {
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
        TemptInfoGetBO paramBo = (TemptInfoGetBO) bo;
        int index = 0;
        ps.setLong(++index, paramBo.getYoukyukId());
        ps.setInt(++index, paramBo.getYoukyuSbt());
        ps.setString(++index, paramBo.getZoneNo());
        ps.setString(++index, paramBo.getUnitNo());
        ps.setString(++index, paramBo.getSotiId());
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
            TemptInfoGetBO row = new TemptInfoGetBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            row.setEnkseId(wrap.getLongNull("A_ENKSE_ID"));
            row.setUntnCd(rs.getInt("A_UNTN_CD"));
            row.setOndo(rs.getString("A_ONDO"));
            row.setOndoSetS(rs.getString("A_ONDO_SET_S"));
            row.setOndoSetH(rs.getString("A_ONDO_SET_H"));
            list.add(row);
        }
        return list;
    }
}
/*
 * $Log: TemptInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
