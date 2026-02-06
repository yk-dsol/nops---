package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備状態警報マスク中情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
class EquipStatKeihoMaskcGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatKeihoMaskcGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EquipStatKeihoMaskcGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "設備状態警報マスク中情報取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " COUNT(B.A_SOTI_ID) AS COUNT"
                    + " FROM"
                    + " E_SOTI A, E_SOTI_POS_MNG B"
                    + " WHERE"
                    + " A.A_SOTI_ID = ?"
                    + " AND A.A_GENYOU_FLG = ?"
                    + " AND A.A_BILL_ID = B.A_BILL_ID"
                    + " AND (B.A_KEIHO_MASK_POS_FLG = ?"
                    + " OR B.A_KEIHO_MASK_POS_FLG = ?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipStatKeihoMaskcGetDAO(String userId) {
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
     * <p>[概 要] SQL実行結果を返します。</p>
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

                EquipStatKeihoMaskcGetBO rec = new EquipStatKeihoMaskcGetBO();
                rec.setCount(rs.getInt("COUNT"));
                list.add(rec);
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        EquipStatKeihoMaskcGetBO paramBO = (EquipStatKeihoMaskcGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId()); // 監視装置ID
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用フラグ
        ps.setInt(++index, KeihoMskPosFlgConstants.FLG_MSK); // 警報マスク状態フラグ（マスク中）
        ps.setInt(++index, KeihoMskPosFlgConstants.FLG_SUSPEND); // 警報マスク状態フラグ（中断）
        return ps;
    }
}

/*
 * $Log: EquipStatKeihoMaskcGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */