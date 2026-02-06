package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成対象ＩＤより、装置情報を取得する検索クラスです。</p>
 * <p>[詳 細] データ作成対象ＩＤより抽出した装置情報（複数件）より
 *            事業所コードがMINIMUMなレコードの情報を検索するクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/01 CWK2-0195 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坪井 誠
 */
public final class EsSotiSelectUniqeReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiSelectUniqeReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置情報絞込み検索機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsSotiSelectUniqeReDAO");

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
    public EsSotiSelectUniqeReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("NVL(A.C_SISNKAI_CD, ").append(EquipConstants.DEFAULT.SISNKAI_CD);
        bf.append       (") C_SISNKAI_CD, ");     // 装置情報・資産管理会社コード
        bf.append   ("NVL(A.C_SISNJGHB_CD, ").append(EquipConstants.DEFAULT.SISNJGHB_CD);
        bf.append       (") C_SISNJGHB_CD, ");    // 装置情報・資産管理事業本部コード
        bf.append   ("NVL(A.C_SISNJGBU_CD, ").append(EquipConstants.DEFAULT.SISNJGBU_CD);
        bf.append       (") C_SISNJGBU_CD, ");    // 装置情報・資産管理事業部コード
        bf.append   ("NVL(A.C_SISNJGSH_CD, ").append(EquipConstants.DEFAULT.SISNJGSH_CD);
        bf.append       (") C_SISNJGSH_CD ");     // 装置情報・資産管理事業所コード
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_SOTI_H_KS A "));
        bf.append("WHERE ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append   ("A.C_KANSI_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("C_REC_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KANSI_KS "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("C_REC_ID = HEXTORAW(?) ");    // 監視装置ID
        bf.append   (") ");
        bf.append   ("OR ");
        bf.append   ("A.C_REC_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("C_HONKIKI_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KANSIKOSEI_KS "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("C_KANSI_ID = HEXTORAW(?) ");  // 監視装置ID
        bf.append   (") ");
        bf.append   (") ");
        bf.append("ORDER BY A.C_SISNJGSH_CD ");             // 装置情報・資産管理事業所コード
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
        EsSotiBO sotiBo = (EsSotiBO)bo;
        ResultSet rs = null;
        List resultList = new ArrayList();
        int index = 0;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setLong(++index, sotiBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, sotiBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, sotiBo.getSotiId()); // 監視装置ＩＤ
            pstmt.setLong(++index, sotiBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, sotiBo.getSotiId()); // 監視装置ＩＤ
            rs = pstmt.executeQuery();

            DataSakuseiBO dataSakuseiBo = new DataSakuseiBO(sotiBo.getUserId(), sotiBo.getDataSakuseiId());
            EsSotiBO row = new EsSotiBO(dataSakuseiBo);
            if (rs.next()) {
                row.setSisnkaiCd(rs.getBigDecimal("C_SISNKAI_CD"));             // 資産管理会社ＣＤ
                row.setSisnjghbCd(rs.getBigDecimal("C_SISNJGHB_CD"));           // 資産管理事業本部ＣＤ
                row.setSisnjgbuCd(rs.getBigDecimal("C_SISNJGBU_CD"));           // 資産管理事業部ＣＤ
                row.setSisnjgshCd(rs.getBigDecimal("C_SISNJGSH_CD"));           // 資産管理事業所ＣＤ
                resultList.add(row);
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
        return resultList;
    }

}

/*
 * $Log: EsSotiSelectUniqeReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
