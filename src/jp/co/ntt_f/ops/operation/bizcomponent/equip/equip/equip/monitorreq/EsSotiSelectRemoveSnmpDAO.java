package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置差分削除分のデータを取得するクラスです。</p>
 * <p>[詳 細] E_SOTIテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSotiSelectRemoveSnmpDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiSelectRemoveSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分監視装置テーブル削除分検索機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsSotiSelectRemoveSnmpDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSQL;

    /**
     * 検索結果用のListです。
     */
    private List list;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     * @param removeList  削除分List
     */
    public EsSotiSelectRemoveSnmpDAO(BusinessComponentContext context, String userId, List removeList) {
        super(context, FUNCTION_NAME, userId);
        this.list = removeList;

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_SOTI_ID AS SOTI_ID, ");    // 監視設備レコードID
        bf.append   ("A_BILL_ID AS BILL_ID ");     // ビルＩＤ
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_SOTI "));
        bf.append("WHERE ");
        bf.append   ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append   ("AND ");
        bf.append   ("A_SOTI_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("A_SOTI_ID ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_SOTI "));
        bf.append       ("WHERE ");
        bf.append           ("A_SOTI_ID = ? ");    // データ作成対象ID
        bf.append           ("AND ");
        bf.append           ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("RAWTOHEX(C_REC_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KANSI_KS "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append           ("C_REC_ID = HEXTORAW(?)) ");  // データ作成対象ID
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
        PreparedStatement pstmt = null;

        DataSakuseiBO dbo = (DataSakuseiBO)bo;
        ResultSet rs = null;
        int index = 0;
        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setString(++index, dbo.getDataSatblId());   // データ作成対象ID
            pstmt.setLong(++index, dbo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, dbo.getDataSatblId());   // データ作成対象ID

            // 処理実行
            rs = pstmt.executeQuery();

            while (rs.next()) {
                EsSotiBO row = new EsSotiBO(dbo.getUserId(), dbo.getDataSakuseiId());
                row.setSotiId(rs.getString("SOTI_ID"));     // 監視設備レコードID
                row.setBillId(rs.getString("BILL_ID"));     // ビルＩＤ
                row.setDataSakuseiId(dbo.getDataSakuseiId());
                this.list.add(row);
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
 * $Log: EsSotiSelectRemoveSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
