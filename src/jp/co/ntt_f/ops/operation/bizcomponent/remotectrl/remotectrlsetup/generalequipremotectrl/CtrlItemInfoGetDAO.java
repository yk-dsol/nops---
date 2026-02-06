package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.SeigyoKomokuInfo;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 制御項目情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class CtrlItemInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlItemInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "制御項目情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CtrlItemInfoGetDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CtrlItemInfoGetDAO(String userId) {

        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" A.A_SEIGYO_NO AS COLUMN1 ");
        sql.append(",A.A_SEIGYOKOMOKU_NM AS COLUMN2 ");
        sql.append("FROM ");
        sql.append(" E_SEIGYOKOMOKU A ");
        sql.append(",E_SOTI B ");
        sql.append(",E_SERIAL C ");
        sql.append("WHERE ");
        sql.append("    B.A_SOTI_ID = ? ");
        sql.append("AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sql.append("AND B.A_SEIGYOGRP_CD = C.A_SEIGYOGRP_CD ");
        sql.append("AND B.A_SOTI_ID = C.A_SOTI_ID ");
        sql.append("AND C.A_SEIGYOGRP_CD = A.A_SEIGYOGRP_CD ");
        sql.append("AND C.A_SEIGYOKOMOKU_CD = A.A_SEIGYOKOMOKU_CD ");
        sql.append("ORDER BY ");
        sql.append(" COLUMN1 ");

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

        CtrlItemInfoGetBO paramBO = (CtrlItemInfoGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId());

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
        if (rs != null) {
            while (rs.next()) {
                SeigyoKomokuInfo rec = new SeigyoKomokuInfo();
                rec.setContlKbn(ContlKbnCdConstants.SERIAL);
                rec.setSeigyoRelayNo((rs.getBigDecimal("COLUMN1")).intValue());
                rec.setSeigyoKomokuNm(rs.getString("COLUMN2"));
                list.add(rec);
            }
        }
        return list;
    }

}

/*
 * $Log: CtrlItemInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
