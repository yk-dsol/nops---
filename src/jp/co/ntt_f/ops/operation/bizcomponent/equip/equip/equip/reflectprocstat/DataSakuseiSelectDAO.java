package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.reflectprocstat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ反映処理状態取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/08/20 CWII-1532SIバグ修正</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 智明
 * @author 2012/08/20 水野 陽一 CWII-1532SI修正
 */
public final class DataSakuseiSelectDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映処理状態取得機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataSakuseiSelectDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "DataSakuseiSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public DataSakuseiSelectDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_DATA_SASBT_CD, ");
        bf.append   ("A_DATA_SATBL_ID, ");
        bf.append   ("A_DATA_SA_STS, ");
        bf.append   ("A_ERROR_NAIYO ");
        bf.append("FROM ");
        bf.append   ("EAST.E_DATA_SAKUSEI ");
        bf.append("WHERE ");
        bf.append   ("A_KANSI_IRAI_ID = ? ");
        bf.append("UNION ALL ");
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_DATA_SASBT_CD, ");
        bf.append   ("A_DATA_SATBL_ID, ");
        bf.append   ("A_DATA_SA_STS, ");
        bf.append   ("A_ERROR_NAIYO ");
        bf.append("FROM ");
        bf.append   ("WEST.E_DATA_SAKUSEI ");
        bf.append("WHERE ");
        bf.append   ("A_KANSI_IRAI_ID = ? ");
        selectSQL = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/08/20 CWII-1532SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        DataSakuseiBO dataSakBO = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            // CWII-1532 SI 修正開始
            // pstmt.setInt(1, Integer.parseInt(dataSakBO.getDataCreateId()));
            pstmt.setLong(1, Long.parseLong(dataSakBO.getDataCreateId()));
            // pstmt.setInt(2, Integer.parseInt(dataSakBO.getDataCreateId()));
            pstmt.setLong(2, Long.parseLong(dataSakBO.getDataCreateId()));
            // CWII-1532 SI 修正終了
            rs = pstmt.executeQuery();
            while (rs.next()) {
                DataSakuseiBO row = new DataSakuseiBO();
                row.setDataDistingCd(rs.getString("A_DATA_SASBT_CD"));
                row.setDataTargetId(rs.getString("A_DATA_SATBL_ID"));
                row.setDataReflectState(rs.getString("A_DATA_SA_STS"));
                row.setErrorNaiyo(rs.getString("A_ERROR_NAIYO"));
                lst.add(row);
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

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }

        return lst;
    }

}

/*
 * $Log: DataSakuseiSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
