package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視の監視装置状態管理テーブルに追加するクラスです。</p>
 * <p>[詳 細] E_SOTI_POS_MNGテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坪井 誠
 */
public final class ESotiPosMngInsertSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESotiPosMngInsertSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置状態管理テーブル追加分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "ESotiPosMngInsertSnmpDAO");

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
    public ESotiPosMngInsertSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_SOTI_POS_MNG "));
        bf.append("( ");
        bf.append   ("A_SOTI_ID, ");             // 監視装置ＩＤ
        bf.append   ("A_BILL_ID, ");             // ビルＩＤ
        bf.append   ("A_KEIHO_MASK_POS_FLG, ");  // 警報マスク状態フラグ
        bf.append   ("A_REC_TIMESTAMP, ");       // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID) ");       // レコード更新者
        bf.append("SELECT ");
        bf.append   ("A_SOTI_ID, ");             // 監視装置ＩＤ
        bf.append   ("A_BILL_ID, ");             // ビルＩＤ
        bf.append   ("0, ");                     // 警報マスク状態フラグ
        bf.append   ("SYSDATE, ");               // レコード更新日時
        bf.append   (" '").append(FunctionConstants.DATA_REFLECT_ID).append("' "); // レコード更新者
        bf.append("FROM ");
        bf.append    ("(SELECT ");
        bf.append        ("A_SOTI_ID, ");
        bf.append        ("A_BILL_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("ES_SOTI "));
        bf.append       ("WHERE ");
        bf.append           ("A_DATA_SAKUSEI_ID = ? "); // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("A_DATA_SA_FLG = 4 ");     // データ作成フラグ
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("A_SOTI_ID, ");
        bf.append           ("A_BILL_ID ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_SOTI_POS_MNG) "));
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

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(1, reqBo.getDataSakuseiId());      // データ作成要求管理ＩＤ

            // 処理実行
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
 * $Log: ESotiPosMngInsertSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
