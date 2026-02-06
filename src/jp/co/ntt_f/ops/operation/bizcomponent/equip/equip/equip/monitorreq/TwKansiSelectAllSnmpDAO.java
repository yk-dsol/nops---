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
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視設備ＷＫを取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/09 CWK2-0279 対応。
 *            2005/12/09 CWK2-0280 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瓦葺 圭介
 */
public class TwKansiSelectAllSnmpDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKansiSelectAllSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視設備ＷＫを取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "TwKansiSelectAllSnmpDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String sql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public TwKansiSelectAllSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("C_REC_ID ");
        bf.append("FROM ");
        bf.append   ("TW_KANSI_KS ");
        bf.append("WHERE ");
        bf.append    ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append    ("AND ");
        bf.append    ("C_REC_ID = ? ");
        sql = bf.toString();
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
            pstmt = conn.prepareStatement(sql);
            int index = 0;

            pstmt.setLong(++index, paramBo.getDataSakuseiId());
            pstmt.setString(++index, paramBo.getDataSatblId());

            rs = pstmt.executeQuery();

            while (rs.next()) {
                EsSotiBO sotiBo = new EsSotiBO(paramBo);

                sotiBo.setSotiId(rs.getString("C_REC_ID"));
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
 * $Log: TwKansiSelectAllSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
