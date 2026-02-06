package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分のＳＮＭＰ装置運転状態テーブルに削除分（SNMP）を登録するクラスです。</p>
 * <p>[詳 細] ES_SNMP_OPEテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSnmpOpeDeleteSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSnmpOpeDeleteSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分ＳＮＭＰ装置運転状態テーブル削除分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsSnmpOpeDeleteSnmpDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsSnmpOpeDeleteSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_SNMP_OPE "));
        bf.append("( ");
        bf.append   ("A_SNMP_UNTEN_ID, ");             // ＳＮＭＰ装置運転状態ＩＤ
        bf.append   ("A_BILL_ID, ");                   // ビルＩＤ
        bf.append   ("A_SOTI_ID, ");                   // 監視装置ＩＤ
        bf.append   ("A_OID, ");                       // ＯＩＤ
        bf.append   ("A_DATA_TIMESTANP, ");            // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");             // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");             // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");                // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");             // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("A_SNMP_UNTEN_ID_SEQ.NEXTVAL, "); // ＳＮＭＰ装置運転状態ＩＤ
        bf.append   ("A.A_BILL_ID, ");                 // ビルＩＤ
        bf.append   ("A.A_SOTI_ID, ");                 // 監視装置ＩＤ
        bf.append   ("NVL(A.A_OID, ' '), ");           // ＯＩＤ
        bf.append   ("A.A_DATA_TIMESTANP, ");          // データ作成日時
        bf.append   ("SYSDATE, ");                     // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("' , ");    // レコード更新者
        bf.append   ("?, ");                           // データ作成要求ＩＤ
        bf.append   ("?, ");                           // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.DELETE).append(", ");    // データ作成フラグ
        bf.append   ("? ");                                      // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   ("( ");
        bf.append       ("SELECT ");
        bf.append           ("A_BILL_ID, ");                           // ＳＮＭＰ運転状態・ビルＩＤ
        bf.append           ("A_SOTI_ID, ");                           // ＳＮＭＰ運転状態・監視装置ＩＤ
        bf.append           ("A_SOTI_ID || '.' || ");                  // ＳＮＭＰ運転状態・監視装置ＩＤ＋
        bf.append           ("RTRIM(A_OID) , ");                       // ＳＮＭＰ運転状態・オブジェクトＩＤ
        bf.append           ("RTRIM(A_OID) A_OID, ");                  // ＳＮＭＰ運転状態・オブジェクトＩＤ
        bf.append           ("A_DATA_TIMESTANP ");                     // ＳＮＭＰ運転状態・データ作成日時
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_SNMP_OPE "));
        bf.append       ("WHERE ");
        bf.append           ("A_SOTI_ID = ? ");
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("RAWTOHEX(B.C_BILL_ID) , ");              // 監視設備・ビルＩＤ
        bf.append           ("RAWTOHEX(B.C_REC_ID) , ");               // 監視設備・レコードＩＤ
        bf.append           ("RAWTOHEX(B.C_REC_ID) || '.' || ");       // 監視設備・レコードＩＤ＋
        bf.append           ("RTRIM(D.C_ENTERPRISE_OID) || '.' || ");  // ＭＩＢエンタープライズＯＩＤ＋
        bf.append           ("RTRIM(D.C_VENDOR_OID) || '.' || ");      // ＭＩＢベンダＯＩＤ＋
        bf.append           ("RTRIM(C.C_OID), ");                      // ＯＩＤ
        bf.append           ("RTRIM(D.C_ENTERPRISE_OID) || '.' || ");  // ＭＩＢエンタープライズＯＩＤ＋
        bf.append           ("RTRIM(D.C_VENDOR_OID) || '.' || ");      // ＭＩＢベンダＯＩＤ＋
        bf.append           ("RTRIM(C.C_OID), ");                      // ＯＩＤ
        bf.append           ("C.C_TIMESTAMP ");                        // ＳＮＭＰ状態・更新日時
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KANSI_KS B, "));
        bf.append           (concatWkSchemaNm("TW_SNMP_JOTAI C, "));
        bf.append           (concatWkSchemaNm("TW_SNMP_MNG D "));
        bf.append       ("WHERE ");
        bf.append           ("B.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append           ("C.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append           ("D.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append           ("B.C_SNMP_MIB_ID = C.C_SNMP_MNG_ID ");
        bf.append           ("AND ");
        bf.append           ("B.C_SNMP_MIB_ID = D.C_REC_ID ");
        bf.append           ("AND ");
        bf.append           ("B.C_REC_ID = HEXTORAW(?) ");
        bf.append   (") A ");
        insertSQL = bf.toString();
    }

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int insert(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;
        int index = 0;
        DataSakuseiBO dbo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);

            pstmt.setLong(++index, dbo.getDataSaId());       // データ作成要求ＩＤ
            pstmt.setLong(++index, dbo.getKansiIraiId());    // 監視依頼ＩＤ
            pstmt.setLong(++index, dbo.getDataSakuseiId());        // データ作成要求管理ＩＤ
            pstmt.setString(++index, dbo.getDataSatblId());        // データ作成対象ＩＤ
            pstmt.setLong(++index, dbo.getDataSakuseiId());        // データ作成要求管理ＩＤ
            pstmt.setLong(++index, dbo.getDataSakuseiId());        // データ作成要求管理ＩＤ
            pstmt.setLong(++index, dbo.getDataSakuseiId());        // データ作成要求管理ＩＤ
            pstmt.setString(++index, dbo.getDataSatblId());        // データ作成対象ＩＤ

            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

}

/*
 * $Log: EsSnmpOpeDeleteSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
