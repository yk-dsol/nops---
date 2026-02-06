package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 子装置ID取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class ChildEquipIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: ChildEquipIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ChildEquipIdGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "子装置ID取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ChildEquipIdGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
                    + HINT
                    + " SOTI.A_SOTI_ID, SOTI.A_SOT_NM1, SOTI.A_SOT_NM2, SOTI.A_GOKI, SOTI.A_KSOUCHI_RID"
                    + " FROM E_SOTI SOTI, E_SOUCI_TREE TREE"
                    + " WHERE TREE.A_SOTI_ID = ?"
                    + " AND TREE.A_SOUCHI_NO = ?"
                    + " AND SOTI.A_SOTI_ID = TREE.A_KO_SOTI_ID"
                    + " AND SOTI.A_GENYOU_FLG = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ChildEquipIdGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 子装置ID取得を取得します。</p>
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
        // 子装置ID取得情報格納クラスを取得
        ChildEquipIdGetBO paramBo = (ChildEquipIdGetBO) bo;
        int index = 0;
        // SQLのパラメータ
        ps.setString(++index, paramBo.getSotiId());
        ps.setString(++index, paramBo.getSouchiNo());
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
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
            ChildEquipIdGetBO row = new ChildEquipIdGetBO();

            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSotNm1(rs.getString("A_SOT_NM1"));
            row.setSotNm2(rs.getString("A_SOT_NM2"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setKsouchiRid(rs.getLong("A_KSOUCHI_RID"));

            list.add(row);
        }
        return list;
    }
}
/*
 * $Log: ChildEquipIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
