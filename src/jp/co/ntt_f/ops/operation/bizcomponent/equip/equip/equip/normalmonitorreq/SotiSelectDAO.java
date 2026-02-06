package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.normalmonitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/09/28 CWII-1655 SIバグ修正
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中谷 崇浩
 * @author 2012/09/28 水野 陽一 CWII-1655 SIバグ修正
 */
public final class SotiSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SotiSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(SotiSelectDAO.class);


    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SotiSelectDAO");



    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SotiSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * SQL文を作成します。
     * @param bo 検索条件オブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        EwOpcBO req = (EwOpcBO)bo;

        StringBuffer sb = new StringBuffer(128);
        sb.append("SELECT ").append(HINT).append(" ");
        sb.append("A_KSOUCHI_RID ");
        sb.append("FROM ");
        if (req.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
            sb.append("EAST.E_SOTI ");
        } else {
            sb.append("WEST.E_SOTI ");
        }
        sb.append("WHERE ");
        sb.append("A_SOTI_ID = ? ");
        sb.append("AND ");
        sb.append("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");

        return sb.toString();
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
        EwOpcBO paramBo = (EwOpcBO) bo;
        ps.setString(++index, paramBo.getSotiId());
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
            EwOpcBO row = new EwOpcBO();
            // CWII-1655 SI 修正行
            // row.setGekijinFlg(rs.getInt("A_KSOUCHI_RID"));
            row.setSotiNoRecord(false);
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: SotiSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
