package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtestctrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/4/14 CWK2-0105 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/4/14 野崎 啓史 CWK2-0105 SI4 バグ修正
 */
final class InfoTransEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "InfoTransEquipInfoGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置情報取得";

    /**
     * SQLです。
     */
    private static final String SQL =
                    "SELECT "
                    + HINT
                    + " X.A_XFER_RID"
                    + ", SI.A_SITEN_RID"
                    + ", SC.A_SC_RID"
                    + ", E.A_EIGYO_RID"
                    + ", B.A_BILL_RID"
                    + ", SKB.A_SISNKAI_RID A_SISNKAI_BK_RID"
                    + ", SKA.A_SISNKAI_RID A_SISNKAI_SO_RID"
                    + ", SJ.A_SISNJGSH_RID"
                    + ", F.A_FLOOR_NM"
                    + " FROM "
                    + " E_XFER X"
                    + ", E_SITEN SI"
                    + ", E_SC SC"
                    + ", E_EIGYO E"
                    + ", E_KIKIBILL B"
                    + ", E_SISNKAI SKA"
                    + ", E_SISNKAI SKB"
                    + ", E_SISNJGSH SJ"
                    + ", E_STFOOR F"
                    + " WHERE"
                    + " X.A_XFER_ID = ?"
                    + " AND"
                    + " X.A_GENYOU_FLG = ?"
                    + " AND"
                    + " B.A_BILL_ID(+) = X.A_BILL_ID"
                    + " AND"
                    + " B.A_GENYOU_FLG(+) = ?"
                    + " AND"
                    + " SKA.A_SISNKAI_CD(+) = X.A_SISNKAI_CD"
                    + " AND"
                    + " SKA.A_GENYOU_FLG(+) = ?"
                    + " AND"
                    + " SKB.A_SISNKAI_CD(+) = B.A_SISNKAI_CD"
                    + " AND"
                    + " SKB.A_GENYOU_FLG(+) = ?"
                    + " AND"
                    + " SI.A_SITEN_CD = B.A_SITEN_CD"
                    + " AND"
                    + " SI.A_GENYOU_FLG(+) = ?"
                    + " AND"
                    + " E.A_EIGYO_CD(+) = B.A_EIGYO_CD"
                    + " AND"
                    + " E.A_GENYOU_FLG(+) = ?"
                    + " AND"
                    // CWK2-0105 SI4 修正行
                    // + " SJ.A_SISNJGSH_CD = B.A_SISNJGSH_CD"
                    + " SJ.A_SISNJGSH_CD = X.A_SISNJGSH_CD"
                    + " AND"
                    + " SJ.A_GENYOU_FLG(+) = ?"
                    + " AND"
                    + " SC.A_SC_CD(+) = B.A_SC_CD"
                    + " AND"
                    + " SC.A_GENYOU_FLG(+) = ?"
                    + " AND"
                    + " F.A_FLOOR_CD(+) = X.A_FLOOR_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public InfoTransEquipInfoGetDAO(String userId) {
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
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        InfoTransEquipInfoGetBO paramBO = (InfoTransEquipInfoGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getXferId());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());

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

        ArrayList list = new ArrayList();

        ResultSetWrap wrap = new ResultSetWrap(rs);

        while (rs.next()) {

            InfoTransEquipInfoGetBO rec = new InfoTransEquipInfoGetBO();

            rec.setXferRid(rs.getLong("A_XFER_RID"));                  // 情報転送装置履歴ID
            rec.setSitenRid(wrap.getLongNull("A_SITEN_RID"));          // ブロック支店履歴ID
            rec.setScRid(wrap.getLongNull("A_SC_RID"));                // サービスセンタ履歴ID
            rec.setEigyoRid(wrap.getLongNull("A_EIGYO_RID"));          // 県域支店履歴ID
            rec.setBillRid(wrap.getLongNull("A_BILL_RID"));            // ビル履歴ID
            rec.setSisnkaiBkRid(wrap.getLongNull("A_SISNKAI_BK_RID")); // 資産管理会社履歴ID(ビル)
            rec.setSisnkaiSoRid(wrap.getLongNull("A_SISNKAI_SO_RID")); // 資産管理会社履歴ID(装置)
            rec.setSisnjgshRid(wrap.getLongNull("A_SISNJGSH_RID"));    // 資産管理事業所履歴ID
            rec.setFloorNm(rs.getString("A_FLOOR_NM"));                // 設置フロア名称

            list.add(rec);
        }

        return list;
    }


}

/*
 * $Log: InfoTransEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */