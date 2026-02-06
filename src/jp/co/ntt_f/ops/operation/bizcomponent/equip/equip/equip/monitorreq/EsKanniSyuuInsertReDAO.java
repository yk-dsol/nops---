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
 * <p>[概 要] 差分の簡易ＲＥ収容情報テーブルに追加分（ＲＥ）を登録するクラスです。</p>
 * <p>[詳 細] ES_KANNI_SYUUテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsKanniSyuuInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKanniSyuuInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易RE収容情報追加分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsKanniSyuuInsertReDAO");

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
    public EsKanniSyuuInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_KANNI_SYUU "));
        bf.append("( ");
        bf.append   ("A_KNNNI_SYUU_ID, ");          // 簡易RE収容情報ID
        bf.append   ("A_BILL_ID, ");                // ビルID
        bf.append   ("A_KANNIRE_ID, ");             // 簡易REID
        bf.append   ("A_XFER_ID, ");                // 情報転送装置ID
        bf.append   ("A_SNMP_SOTI_ID, ");           // SNMP監視装置ID
        bf.append   ("A_DATA_TIMESTANP, ");         // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");          // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");          // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");             // データ作成要求ID
        bf.append   ("A_KANSI_IRAI_ID, ");          // 監視依頼ID
        bf.append   ("A_DATA_SA_FLG, ");            // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");        // データ作成要求管理ID
        bf.append("SELECT ");
        bf.append   ("RAWTOHEX(C_REC_ID), ");       // レコードID
        bf.append   ("RAWTOHEX(C_BILL_ID), ");      // ビルID
        bf.append   ("RAWTOHEX(C_KANIRE_ID), ");    // 簡易REID
        bf.append   ("RAWTOHEX(C_RE_ID), ");        // REID
        bf.append   ("RAWTOHEX(C_SNMP_ID), ");      // SNMP設備ID
        bf.append   ("C_TIMESTAMP, ");              // タイムスタンプ
        bf.append   ("SYSDATE, ");                  // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', "); // レコード更新者
        bf.append   ("C_DATA_SA_ID, ");             // データ作成要求ID
        bf.append   ("C_KANSI_IRAI_ID, ");          // 監視依頼ID
        bf.append   (DataSaFlgConstants.INSERT).append(", "); // データ作成フラグ
        bf.append   ("C_DATA_SAKUSEI_ID ");         // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANIRESYUYO "));
        bf.append("WHERE ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append   ("AND ");
        bf.append   ("C_REC_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("C_REC_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KANIRESYUYO "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("C_RE_ID = HEXTORAW(?) ");
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("HEXTORAW(A_KNNNI_SYUU_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_KANNI_SYUU "));
        bf.append       ("WHERE ");
        bf.append           ("A_XFER_ID = ?) ");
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
        int index = 0;
        int count = 0;

        DataSakuseiBO dataBO = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(++index, dataBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, dataBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, dataBO.getDataSatblId());
            pstmt.setString(++index, dataBO.getDataSatblId());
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
 * $Log: EsKanniSyuuInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
