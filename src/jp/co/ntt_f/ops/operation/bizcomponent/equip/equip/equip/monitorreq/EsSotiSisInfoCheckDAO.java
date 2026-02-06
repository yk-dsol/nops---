package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置の資産管理情報有無をチェックするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public class EsSotiSisInfoCheckDAO extends AbstractSchemaDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiSisInfoCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置の資産管理情報有無機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsSotiSisInfoCheckDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String selectSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsSotiSisInfoCheckDAO (BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);
        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append    ("TW_KANSI_KS.C_REC_ID C_REC_ID, ");
        bf.append    ("KANSI.C_REC_ID    KANSI_C_REC_ID, ");
        bf.append    ("KANSIKOUSEI.C_KANSI_ID  C_KANSI_ID ");
        bf.append("FROM ");
        bf.append(concatWkSchemaNm("TW_KANSI_KS ") + ", ");
        bf.append ("(SELECT ");
        bf.append        ("K.C_REC_ID C_REC_ID ");
        bf.append    ("FROM ");
        bf.append        (concatWkSchemaNm("TW_KANSI_KS K ") + ", ");
        bf.append        (concatWkSchemaNm("TW_SOTI_H_KS H "));
        bf.append   ("WHERE ");
        bf.append        ("K.C_REC_ID = H.C_KANSI_ID AND ");
        bf.append        ("K.C_REC_ID = HEXTORAW(?) AND ");
        bf.append        ("K.C_DATA_SAKUSEI_ID = ? AND ");
        bf.append        ("H.C_DATA_SAKUSEI_ID = ? ) KANSI, ");
        bf.append("(SELECT ");
        bf.append        ("DISTINCT KO.C_KANSI_ID C_KANSI_ID ");
        bf.append   ("FROM ");
        bf.append        (concatWkSchemaNm("TW_KANSIKOSEI_KS KO ") + ", ");
        bf.append        (concatWkSchemaNm("TW_SOTI_H_KS H "));
        bf.append  ("WHERE ");
        bf.append        ("KO.C_HONKIKI_ID = H.C_REC_ID AND ");
        bf.append        ("KO.C_KANSI_ID =HEXTORAW(?) AND ");
        bf.append        ("KO.C_DATA_SAKUSEI_ID = ? AND ");
        bf.append        ("H.C_DATA_SAKUSEI_ID = ? ) KANSIKOUSEI ");
        bf.append("WHERE ");
        bf.append    ("TW_KANSI_KS.C_REC_ID = KANSI.C_REC_ID(+) ");
        bf.append  ("AND ");
        bf.append    ("TW_KANSI_KS.C_REC_ID = KANSIKOUSEI.C_KANSI_ID(+) ");
        bf.append  ("AND ");
        bf.append    ("(KANSI.C_REC_ID IS NULL ");
        bf.append        ("AND ");
        bf.append    ("KANSIKOUSEI.C_KANSI_ID IS NULL)");
        bf.append  ("AND ");
        bf.append  ("TW_KANSI_KS.C_REC_ID = HEXTORAW(?) ");
        bf.append  ("AND ");
        bf.append  ("TW_KANSI_KS.C_DATA_SAKUSEI_ID = ? ");

        selectSQL = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 該当の資産管理情報がない場合、１件以上のリストを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList list = new ArrayList();
        int index = 0;
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setString(++index, reqBo.getDataSatblId());          // データ作成対象ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());          // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());          // データ作成要求管理ＩＤ
            pstmt.setString(++index, reqBo.getDataSatblId());          // データ作成対象ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());          // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());          // データ作成要求管理ＩＤ
            pstmt.setString(++index, reqBo.getDataSatblId());          // データ作成対象ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());          // データ作成要求管理ＩＤ
            rs = pstmt.executeQuery();

            while (rs.next()) {
                DataSakuseiBO dataSakuseiBo
                    = new DataSakuseiBO(reqBo.getUserId(), reqBo.getDataSakuseiId());
                EsSotiBO row = new EsSotiBO(dataSakuseiBo);
                row.setSotiId(rs.getString("C_REC_ID"));
                list.add(row);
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
 * $Log: EsSotiSisInfoCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */