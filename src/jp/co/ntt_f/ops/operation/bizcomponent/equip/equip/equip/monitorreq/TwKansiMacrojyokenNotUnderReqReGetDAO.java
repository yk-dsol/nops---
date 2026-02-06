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
 * <p>[概 要] 情報転送装置(監視依頼)配下以外のマクロ警報条件テーブルの監視装置ID取得永続化クラスです。</p>
 * <p>[詳 細] WKマクロ警報条件テーブルの監視装置IDから監視依頼のあった情報転送装置配下の監視依頼IDを除いた
 *            監視装置IDを取得するDAOです。
 *            この取得結果はマクロ警報条件取得用のループ処理に使用します。
 *            </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/05/16 CWK2-0108SI4 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/16 広瀬 直之 初版
 */
public final class TwKansiMacrojyokenNotUnderReqReGetDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKansiMacrojyokenNotUnderReqReGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "WKマクロ警報条件の監視装置ID(監視依頼された情報転送装置配下以外)取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "TwKansiMacrojyokenNotUnderReqReGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSql = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public TwKansiMacrojyokenNotUnderReqReGetDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("DISTINCT RAWTOHEX(MJ.C_KANSI_ID) A_SOTI_ID ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_MACROJYOKEN") + " MJ, ");
        bf.append   (concatWkSchemaNm("TW_KANSI_KS KA "));
        bf.append("WHERE ");
        bf.append   ("MJ.C_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("MJ.C_KANSI_ID = KA.C_REC_ID(+) ");
        bf.append   ("AND ");
        bf.append   ("KA.C_DATA_SAKUSEI_ID(+) = ? ");
        bf.append   ("AND ");
        bf.append   ("KA.C_REC_ID IS NULL ");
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
            pstmt.setLong(++index, paramBo.getDataSakuseiId());
            pstmt.setLong(++index, paramBo.getDataSakuseiId());
            rs = pstmt.executeQuery();
            while (rs.next()) {
                EsSotiBO sotiBo = new EsSotiBO(paramBo);
                sotiBo.setSotiId(rs.getString("A_SOTI_ID"));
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
 * $Log: TwKansiMacrojyokenNotUnderReqReGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
