package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 排他テーブル－ビルグループ管理一括ロック(ビル)クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/03 広瀬 直之 初版
 */
final class ExclusLockBillDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ExclusLockBillDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビルグループ管理ロック(ビル)";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ExclusLockBillDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT + " "
        +     "A_BILL_ID "
        + "FROM "
        +     "E_BILLGRP_MNG "
        + "WHERE "
        +     "A_HAITAGRP_ID IN ("
        +         "SELECT "
        +             "A_HAITAGRP_ID "
        +         "FROM "
        +             "E_BILLGRP_MNG "
        +         "WHERE "
        +             "A_BILL_ID IN ("
        +                 "SELECT "
        +                     "A_BILL_ID "
        +                 "FROM "
        +                     "E_KIKIBILL "
        +                 "WHERE "
        +                     "A_BILL_ID = ? "
        +                 "AND "
        +                     "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +                 "UNION "
        +                 "SELECT "
        +                     "A_BILL_KO_ID "
        +                 "FROM "
        +                     "ES_BILL_TREE "
        +                 "WHERE "
        +                     "A_DATA_SAKUSEI_ID = ? "
        +                 "AND "
        +                     "A_BILL_OYA_ID = ? "
        +                 "AND "
        +                     "("
        +                         "A_DATA_SA_FLG = " + DataSaFlgConstants.INSERT + " "
        +                     "OR "
        +                         "A_DATA_SA_FLG = " + DataSaFlgConstants.AFTER_UPDATE + " "
        +                     ") "
        +                 "UNION "
        +                 "SELECT "
        +                     "A_BILL_OYA_ID "
        +                 "FROM "
        +                     "ES_BILL_TREE "
        +                 "WHERE "
        +                     "A_DATA_SAKUSEI_ID = ? "
        +                 "AND "
        +                     "A_BILL_KO_ID = ? "
        +                 "AND "
        +                     "("
        +                         "A_DATA_SA_FLG = " + DataSaFlgConstants.INSERT + " "
        +                     "OR "
        +                         "A_DATA_SA_FLG = " + DataSaFlgConstants.AFTER_UPDATE + " "
        +                     ") "
        +                 ") "
        +         ") "
        + "FOR UPDATE ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    ExclusLockBillDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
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

                ExclusBO rec = new ExclusBO();

                rec.setBillId(rs.getString("A_BILL_ID")); // ビルID

                list.add(rec);
            }
        }
        return list;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {
        ExclusBO paramBO = (ExclusBO)bo;
        int index = 0;
        ps.setString(++index, paramBO.getDataSatblId()); // データ作成対象ID
        ps.setLong(++index, paramBO.getDataSakuseiId()); // データ作成要求管理ID
        ps.setString(++index, paramBO.getDataSatblId()); // データ作成対象ID
        ps.setLong(++index, paramBO.getDataSakuseiId()); // データ作成要求管理ID
        ps.setString(++index, paramBO.getDataSatblId()); // データ作成対象ID
        return ps;
    }
}

/*
 * $Log: ExclusLockBillDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
