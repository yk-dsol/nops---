package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] WK_KANSI取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class TwKansiSelectAllReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKansiSelectAllReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "WK_KANSI取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "TwKansiSelectAllReDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public TwKansiSelectAllReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("RAWTOHEX(C_REC_ID) A_SOTI_ID ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSI_KS "));
        bf.append("WHERE ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append("UNION ");
        bf.append("SELECT ");
        bf.append    ("A_SOTI_ID ");
        bf.append("FROM ");
        bf.append    ("E_SOTI ");
        bf.append("WHERE ");
        bf.append    ("A_XFER_ID = ? ");
        bf.append    ("AND ");
        bf.append    ("A_GENYOU_FLG = ? ");
        selectSql = bf.toString();
    }

    /**
     * <p>[概 要] SQL文を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return SQL実行結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList list = new ArrayList();

        DataSakuseiBO paramBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(selectSql);
            int index = 0;
            pstmt.setLong(++index, paramBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, paramBo.getDataSatblId());
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);

            rs = pstmt.executeQuery();

            while (rs.next()) {
                EsSotiBO sotiBo = new EsSotiBO(paramBo);
                sotiBo.setSotiId(rs.getString("A_SOTI_ID"));

                sotiBo.setKansiIraiId(paramBo.getKansiIraiId());
                sotiBo.setDataSatblId(paramBo.getDataSatblId());
                sotiBo.setDataSaId(paramBo.getDataSaId());
                sotiBo.setUserId(paramBo.getDataYoukyuId());

                list.add(sotiBo);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return list;
    }

}

/*
 * $Log: TwKansiSelectAllReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
