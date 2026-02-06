package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqDoGeneralEquipRemoteCtrl;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔制御項目番号存在チェッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class SeigyoKomokuCheckDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeigyoKomokuCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔制御項目番号存在チェック処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SeigyoKomokuCheckDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SeigyoKomokuCheckDAO(String userId) {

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

        SeigyoKomokuCheckBO paramBO = (SeigyoKomokuCheckBO) bo;
        String reCountFlag = paramBO.getReConctFlag();

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        if (reCountFlag.equals(ReqDoGeneralEquipRemoteCtrl.RECONCTFLAG_RELAY)) {
            // リレー制御の場合
            sql.append(" COUNT(c.A_RELAY_ID) AS COUNT ");
            sql.append("FROM ");
            sql.append(" E_REQUEST a ");
            sql.append(",E_SOTI b ");
            sql.append(",E_RELAY c ");
            sql.append("WHERE ");
            sql.append(" a.A_YOUKYUK_ID = ? ");
            sql.append(" AND a.A_YOUKYU_SBT = " + YoukyuSbtConstants.REMOTE_CONTROL);
            sql.append(" AND b.A_SOTI_ID = a.A_SOTI_ID ");
            sql.append(" AND b.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
            sql.append(" AND c.A_SOTI_ID = b.A_SOTI_ID ");
            sql.append(" AND c.A_RELAY_NO = ? ");
        } else if (reCountFlag.equals(ReqDoGeneralEquipRemoteCtrl.RECONCTFLAG_SERIAL)) {
            // シリアル制御の場合
            sql.append(" COUNT(c.A_SEIGYOKOMOKU_CD) AS COUNT ");
            sql.append("FROM ");
            sql.append(" E_REQUEST a ");
            sql.append(",E_SOTI b ");
            sql.append(",E_SEIGYOKOMOKU c ");
            sql.append(",E_SERIAL d ");
            sql.append("WHERE ");
            sql.append(" a.A_YOUKYUK_ID = ? ");
            sql.append(" AND a.A_YOUKYU_SBT = " + YoukyuSbtConstants.REMOTE_CONTROL);
            sql.append(" AND b.A_SOTI_ID = a.A_SOTI_ID ");
            sql.append(" AND b.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
            sql.append(" AND c.A_SEIGYOGRP_CD = b.A_SEIGYOGRP_CD ");
            sql.append(" AND c.A_SEIGYO_NO = ? ");
            sql.append(" AND d.A_SOTI_ID = b.A_SOTI_ID ");
        }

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

        SeigyoKomokuCheckBO paramBO = (SeigyoKomokuCheckBO) bo;

        int index = 0;
        ps.setLong(++index, Long.parseLong(paramBO.getYoukyukId()));
        ps.setInt(++index, Integer.parseInt(paramBO.getSeigyoKomoku()));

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
                list.add(rs.getBigDecimal("COUNT"));
            }
        }
        return list;
    }

}

/*
 * $Log: SeigyoKomokuCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
