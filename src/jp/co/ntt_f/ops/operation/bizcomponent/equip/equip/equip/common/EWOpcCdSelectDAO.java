package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 東西OPC状態取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中谷 崇浩
 */
public final class EWOpcCdSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EWOpcCdSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "接続対象東西OPC識別CD取得機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(EWOpcCdSelectDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EWOpcCdSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
        + HINT
        + " A_OPSSBT_CD"
        + " FROM WEST.E_DATA_SAKUSEI"
        + " WHERE A_DATA_SA_ID = ? "
        + " AND   A_DATA_SASBT_CD = ? "
        + " AND   A_DATA_SATBL_ID = ? "
        + " UNION"
        + " SELECT "
        + HINT
        + " A_OPSSBT_CD"
        + " FROM EAST.E_DATA_SAKUSEI"
        + " WHERE A_DATA_SA_ID = ? "
        + " AND   A_DATA_SASBT_CD = ? "
        + " AND   A_DATA_SATBL_ID = ? ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EWOpcCdSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * SQL文を作成します。
     * @param bo 検索条件オブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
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
        int index = 0;
        EWOpcCdGetBO paramBo = (EWOpcCdGetBO) bo;
        ps.setLong(++index, paramBo.getDataSaId());
        ps.setInt(++index, paramBo.getDataSasbtCd());
        ps.setString(++index, paramBo.getDataSatblId());
        ps.setLong(++index, paramBo.getDataSaId());
        ps.setInt(++index, paramBo.getDataSasbtCd());
        ps.setString(++index, paramBo.getDataSatblId());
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
            EWOpcCdGetBO row = new EWOpcCdGetBO();
            row.setOpcSbtCd(rs.getInt("A_OPSSBT_CD"));
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: EWOpcCdSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
