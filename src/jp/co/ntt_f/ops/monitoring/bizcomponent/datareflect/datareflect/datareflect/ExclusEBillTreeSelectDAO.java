package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
//v2_2-8追加行
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 排他テーブル－ビル階層取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2007/02/09 v2_2-8変更
 * <p>Copyright(c) 2006, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/03 広瀬 直之 初版
 * @author 2007/02/09 増子 涼介 v2_2-8変更
 */
final class ExclusEBillTreeSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ExclusEBillTreeSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル階層取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("INDEX(TR PK_ES_BILL_TREE) INDEX(BG E_BILLGRP_MNG_P)",
            "ExclusEBillTreeSelectDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT + " "
        +     "BG.A_HAITAGRP_ID "
        + "FROM "
        +     "ES_BILL_TREE TR, "
        +     "E_BILLGRP_MNG BG "
        + "WHERE "
        +     "TR.A_DATA_SAKUSEI_ID = ? "
        + "AND "
        +     "TR.A_BILL_OYA_ID = ? "
        //v2_2-8変更開始
        + "AND "
        +     "TR.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " "
        //v2_2-8変更終了
        + "AND "
        +     "TR.A_BILL_KO_ID = BG.A_BILL_ID "
        + "AND "
        +     "("
        +         "TR.A_DATA_SA_FLG = " + DataSaFlgConstants.INSERT + " "
        +     "OR "
        +         "TR.A_DATA_SA_FLG = " + DataSaFlgConstants.AFTER_UPDATE + " "
        +     ")"
        + "UNION "
        + "SELECT "
        +     "BG.A_HAITAGRP_ID "
        + "FROM "
        +     "ES_BILL_TREE TR, "
        +     "E_BILLGRP_MNG BG "
        + "WHERE "
        +     "TR.A_DATA_SAKUSEI_ID = ? "
        + "AND "
        +     "TR.A_BILL_KO_ID = ? "
        //v2_2-8変更開始
        + "AND "
        +         "TR.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " "
        //v2_2-8変更終了
        + "AND "
        +     "TR.A_BILL_OYA_ID = BG.A_BILL_ID "
        + "AND "
        +     "("
        +         "TR.A_DATA_SA_FLG = " + DataSaFlgConstants.INSERT + " "
        +     "OR "
        +         "TR.A_DATA_SA_FLG = " + DataSaFlgConstants.AFTER_UPDATE + " "
        +     ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    ExclusEBillTreeSelectDAO(String userId) {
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

                rec.setHaitagrpId(rs.getString("A_HAITAGRP_ID")); // 排他グループID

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
        ps.setString(++index, paramBO.getDataSatblId()); // データ作成対象ID
        ps.setLong(++index, paramBO.getDataSakuseiId()); // データ作成要求管理ID
        ps.setString(++index, paramBO.getDataSatblId()); // データ作成対象ID
        return ps;
    }
}

/*
 * $Log: ExclusEBillTreeSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
