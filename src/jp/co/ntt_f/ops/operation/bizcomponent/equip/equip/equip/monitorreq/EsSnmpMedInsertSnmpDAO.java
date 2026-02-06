package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分のＳＮＭＰ装置・通信サーバ管理テーブルに追加分（SNMP）を登録するクラスです。</p>
 * <p>[詳 細] ES_SNMP_MEDテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSnmpMedInsertSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSnmpMedInsertSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分ＳＮＭＰ装置通信サーバ管理テーブル追加分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsSnmpMedInsertSnmpDAO");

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
    public EsSnmpMedInsertSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_SNMP_MED "));
        bf.append("( ");
        bf.append   ("A_SNMP_MED_ID, ");       // ＳＮＭＰ装置・通信サーバ管理ＩＤ
        bf.append   ("A_SOTI_ID, ");           // 監視装置ＩＤ
        bf.append   ("A_SERVERM_ID, ");        // サーバ管理ＩＤ
        bf.append   ("A_REC_TIMESTAMP, ");     // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");     // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");        // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");     // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG,  ");      // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");   // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("A_SNMP_MED_ID_SEQ.NEXTVAL, ");  // ＳＮＭＰ装置・通信サーバ管理ＩＤ
        bf.append   ("A_SOTI_ID, ");                  // 監視装置ＩＤ
        bf.append   ("?, ");                          // サーバ管理ＩＤ
        bf.append   ("SYSDATE, ");                    // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("' , ");    // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");               // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");            // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID ");                    // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_SOTI , "));        // 監視装置
        bf.append   (concatWkSchemaNm("TW_KANSI_KS  "));        // 監視設備
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("C_REC_ID = HEXTORAW(?) ");            // データ作成対象ＩＤ
        bf.append   ("AND ");
        bf.append   ("A_DATA_SA_FLG = ").append(DataSaFlgConstants.INSERT).append(" ");    // データ作成フラグ
        bf.append   ("AND ");
        bf.append   ("C_REC_ID = HEXTORAW(A_SOTI_ID) ");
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
        EsSotiBO esSotiBO = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);

            pstmt.setBigDecimal(++index, esSotiBO.getServerManageId());   // サーバ管理ＩＤ
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());          // データ作成要求管理ＩＤ
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());          // データ作成要求管理ＩＤ
            pstmt.setString(++index, esSotiBO.getDataSatblId());          // データ作成対象ＩＤ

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
 * $Log: EsSnmpMedInsertSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
