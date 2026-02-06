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
 * <p>[概 要] 排他テーブル－ビルグループ管理一括ロック(RE)クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/03 広瀬 直之 初版
 */
final class ExclusLockReDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ExclusLockReDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビルグループ管理一括ロック(RE)";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ExclusLockReDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT + " "
        +     "A_BILL_ID "
        + "FROM "
        +     "E_BILLGRP_MNG "
        + "WHERE "
        +     "ROWID IN ( "
        +         "SELECT "
        +             "GM.ROWID "
        +         "FROM "
        +             "E_BILLGRP_MNG GM, "
        +             "( "
        +                 "SELECT "
        +                     "BGO.A_HAITAGRP_ID AS A_HAITAGRP_ID_OWN, " // (設備)
        +                     "BGH.A_HAITAGRP_ID AS A_HAITAGRP_ID_HIGH " // (上位)
        +                 "FROM "
        +                     "ES_XFER XF, "
        +                     "E_CENTER_DIV CD, "
        +                     "E_BILLGRP_MNG BGH, "
        +                     "E_BILLGRP_MNG BGO "
        +                 "WHERE "
        +                     "XF.A_DATA_SAKUSEI_ID = ? "
        +                 "AND "
        +                     "XF.A_CENTER_DIV_ID = CD.A_CENTER_DIV_ID "
        +                 "AND "
        +                     "XF.A_BILL_ID = BGO.A_BILL_ID "
        +                 "AND "
        +                     "("
        +                         "XF.A_DATA_SA_FLG = " + DataSaFlgConstants.INSERT + " "
        +                     "OR "
        +                         "XF.A_DATA_SA_FLG = " + DataSaFlgConstants.AFTER_UPDATE + " "
        +                     ") "
        +                 "AND "
        +                     "CD.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +                 "AND "
        +                     "CD.A_BILL_ID = BGH.A_BILL_ID "
        +                 "UNION "
        +                 "SELECT "
        +                     "BGO.A_HAITAGRP_ID AS A_HAITAGRP_ID_OWN, "
        +                     "BGH.A_HAITAGRP_ID AS A_HAITAGRP_ID_HIGH "
        +                 "FROM "
        +                     "ES_XFERUNIT UN, "
        +                     "E_XFER XF, "
        +                     "E_BILLGRP_MNG BGH, "
        +                     "E_BILLGRP_MNG BGO "
        +                 "WHERE "
        +                     "UN.A_DATA_SAKUSEI_ID = ? "
        +                 "AND "
        +                     "UN.A_XFER_ID = XF.A_XFER_ID "
        +                 "AND "
        +                     "UN.A_BILL_ID = BGO.A_BILL_ID "
        +                 "AND "
        +                     "("
        +                         "UN.A_DATA_SA_FLG = " + DataSaFlgConstants.INSERT + " "
        +                     "OR "
        +                         "UN.A_DATA_SA_FLG = " + DataSaFlgConstants.AFTER_UPDATE + " "
        +                     ") "
        +                 "AND "
        +                     "XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +                 "AND "
        +                     "XF.A_BILL_ID = BGH.A_BILL_ID "
        +                 "UNION "
        +                 "SELECT "
        +                     "BGO.A_HAITAGRP_ID AS A_HAITAGRP_ID_OWN, "
        +                     "BGH.A_HAITAGRP_ID AS A_HAITAGRP_ID_HIGH "
        +                 "FROM "
        +                     "ES_SOTI SO, "
        +                     "E_XFER XF, "
        +                     "E_BILLGRP_MNG BGH, "
        +                     "E_BILLGRP_MNG BGO "
        +                 "WHERE "
        +                     "SO.A_DATA_SAKUSEI_ID = ? "
        +                 "AND "
        +                     "SO.A_XFER_ID = XF.A_XFER_ID "
        +                 "AND "
        +                     "SO.A_BILL_ID = BGO.A_BILL_ID "
        +                 "AND "
        +                     "("
        +                         "SO.A_DATA_SA_FLG = " + DataSaFlgConstants.INSERT + " "
        +                     "OR "
        +                         "SO.A_DATA_SA_FLG = " + DataSaFlgConstants.AFTER_UPDATE + " "
        +                     ") "
        +                 "AND "
        +                     "XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +                 "AND "
        +                     "XF.A_BILL_ID = BGH.A_BILL_ID "
        +             ") RE "
        +         "WHERE "
        +             "( "
        +                 "GM.A_HAITAGRP_ID = RE.A_HAITAGRP_ID_OWN "
        +             "OR "
        +                 "GM.A_HAITAGRP_ID = RE.A_HAITAGRP_ID_HIGH "
        +             ") "
        +     ") "
        + "FOR UPDATE ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    ExclusLockReDAO(String userId) {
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
        ps.setLong(++index, paramBO.getDataSakuseiId()); // データ作成要求管理ID
        ps.setLong(++index, paramBO.getDataSakuseiId()); // データ作成要求管理ID
        ps.setLong(++index, paramBO.getDataSakuseiId()); // データ作成要求管理ID
        return ps;
    }
}

/*
 * $Log: ExclusLockReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
