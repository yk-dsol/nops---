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
 * <p>[概 要] 差分の簡易ＲＥ収容情報テーブルに更新後分（ビル）を登録するクラスです。</p>
 * <p>[詳 細] ES_KANNI_SYUUテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsKanniSyuuUpdateAfterBilDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKanniSyuuUpdateAfterBilDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ収容情報テーブル更新後機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsKanniSyuuUpdateAfterBilDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsKanniSyuuUpdateAfterBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_KANNI_SYUU "));
        bf.append("( ");
        bf.append   ("A_KNNNI_SYUU_ID, ");                  // 簡易ＲＥ収容情報ＩＤ
        bf.append   ("A_BILL_ID, ");                        // ビルＩＤ
        bf.append   ("A_KANNIRE_ID, ");                     // 簡易ＲＥＩＤ
        bf.append   ("A_XFER_ID, ");                        // 情報転送装置ＩＤ
        bf.append   ("A_SNMP_SOTI_ID, ");                   // ＳＮＭＰ監視装置ＩＤ
        bf.append   ("A_DATA_TIMESTANP, ");                 // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");                  // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");                  // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");                     // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");                  // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("RAWTOHEX(A.C_REC_ID), ");             // 簡易ＲＥ収容情報ＩＤ
        bf.append   ("RAWTOHEX(A.C_BILL_ID), ");            // ビルＩＤ
        bf.append   ("RAWTOHEX(A.C_KANIRE_ID), ");          // 簡易ＲＥＩＤ
        bf.append   ("RAWTOHEX(A.C_RE_ID), ");              // 情報転送装置ＩＤ
        bf.append   ("RAWTOHEX(A.C_SNMP_ID), ");            // ＳＮＭＰ監視装置ＩＤ
        bf.append   ("A.C_TIMESTAMP, ");                    // データ作成日時
        bf.append   ("SYSDATE, ");                          // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', "); // レコード更新者
        bf.append   ("A.C_DATA_SA_ID, ");                   // データ作成要求ＩＤ
        bf.append   ("A.C_KANSI_IRAI_ID, ");                // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.AFTER_UPDATE).append(", "); // データ作成フラグ（更新後）
        bf.append   ("A.C_DATA_SAKUSEI_ID ");                  // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANIRESYUYO A, "));
        bf.append   (concatKanshiSchemaNm("E_KANNI_SYUU B "));
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("A.C_BILL_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("B.A_KNNNI_SYUU_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append       ("B.A_BILL_ID <> RAWTOHEX(A.C_BILL_ID) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KANNIRE_ID <> RAWTOHEX(A.C_KANIRE_ID) ");
        bf.append       ("OR ");
        bf.append       ("B.A_SNMP_SOTI_ID IS NOT NULL AND RAWTOHEX(A.C_SNMP_ID) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_SNMP_SOTI_ID IS NULL AND RAWTOHEX(A.C_SNMP_ID) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SNMP_SOTI_ID IS NOT NULL AND RAWTOHEX(A.C_SNMP_ID) IS NOT NULL AND ");
        bf.append           ("B.A_SNMP_SOTI_ID <> RAWTOHEX(A.C_SNMP_ID)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_XFER_ID IS NOT NULL AND RAWTOHEX(A.C_RE_ID) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_XFER_ID IS NULL AND RAWTOHEX(A.C_RE_ID) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_XFER_ID IS NOT NULL AND RAWTOHEX(A.C_RE_ID) IS NOT NULL AND ");
        bf.append           ("B.A_XFER_ID <> RAWTOHEX(A.C_RE_ID)) ");
        bf.append   (") ");
        insertSql = bf.toString();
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
        int index = 0;
        int count = 0;

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSql);

            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, reqBo.getDataSatblId());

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
 * $Log: EsKanniSyuuUpdateAfterBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
