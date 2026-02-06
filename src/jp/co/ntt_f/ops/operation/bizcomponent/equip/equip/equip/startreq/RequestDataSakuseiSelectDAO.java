package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq;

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
 * <p>[概 要] データ作成要求管理テーブルを検索するクラスです。</p>
 * <p>[詳 細] E_DATA_SAKUSEIテーブル検索(キー:A_DATA_SAKUSEI_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松村 康右
 * @author 2006/07/03 広瀬 直之 CWK2-0237PT2
 */
public final class RequestDataSakuseiSelectDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RequestDataSakuseiSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理テーブル検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(RequestDataSakuseiSelectDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
            DBUtil.createSelHint("", "RequestDataSakuseiSelectDAO");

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
    public RequestDataSakuseiSelectDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        // CWK2-0237PT2 修正開始
        bf.append   ("A_DATA_SAKUSEI_ID, ");
        //bf.append   ("A_DATA_SA_ID, ");
        // CWK2-0237PT2 修正終了
        bf.append   ("A_DATA_SA_STS ");
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_DATA_SAKUSEI "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SASBT_CD = ? ");
        bf.append   ("AND ");
        bf.append   ("A_DATA_SATBL_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A_DATA_SA_FLG = ? ");
        selectSQL = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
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

        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)bo;
        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setInt(1, dataSakuseiBO.getDataSasbtCd());
            pstmt.setString(2, dataSakuseiBO.getDataSatblId());
            pstmt.setInt(3, dataSakuseiBO.getDataSaFlg());
            rs = pstmt.executeQuery();
            while (rs.next()) {
                DataSakuseiBO row = new DataSakuseiBO();
                // CWK2-0237PT2 修正開始
                row.setDataSakuseiId(rs.getLong("A_DATA_SAKUSEI_ID"));
                //row.setDataSaId(rs.getInt("A_DATA_SA_ID"));
                // CWK2-0237PT2 修正終了
                row.setDataSaSts(rs.getInt("A_DATA_SA_STS"));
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
 * $Log: RequestDataSakuseiSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
