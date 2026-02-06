package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrloutsdconnect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] シリアル制御項目名称取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class SerialCtrlItemNameGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SerialCtrlItemNameGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "シリアル制御項目名称取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "SerialCtrlItemNameGetDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SerialCtrlItemNameGetDAO(String userId) {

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
        sql.append(" C.A_SEIGYOKOMOKU_NM AS COLUMN1 ");
        sql.append("FROM ");
        sql.append(" E_REQUEST A ");
        sql.append(",E_SOTI B ");
        sql.append(",E_SEIGYOKOMOKU C ");
        sql.append(",E_SERIAL D ");
        sql.append("WHERE ");
        sql.append(" A.A_YOUKYUK_ID = ? ");
        sql.append(" AND A.A_YOUKYU_SBT = ? ");
        sql.append(" AND B.A_SOTI_ID = A.A_SOTI_ID ");
        sql.append(" AND B.A_GENYOU_FLG = ? ");
        sql.append(" AND C.A_SEIGYOGRP_CD = B.A_SEIGYOGRP_CD ");
        sql.append(" AND C.A_SEIGYO_NO = ? ");
        sql.append(" AND D.A_SEIGYOGRP_CD = B.A_SEIGYOGRP_CD ");
        sql.append(" AND D.A_SOTI_ID = B.A_SOTI_ID ");
        sql.append(" AND D.A_SEIGYOGRP_CD = C.A_SEIGYOGRP_CD ");
        sql.append(" AND D.A_SEIGYOKOMOKU_CD = C.A_SEIGYOKOMOKU_CD ");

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

        // 引継ぎ検索条件
        CtrlItemSrchBO paramBO = (CtrlItemSrchBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getYoukyukId());
        ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, paramBO.getSeigyoRelayNo());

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
            if (rs.next()) {
                list.add(rs.getString("COLUMN1"));
            }
        }
        return list;
    }

}

/*
 * $Log: SerialCtrlItemNameGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
