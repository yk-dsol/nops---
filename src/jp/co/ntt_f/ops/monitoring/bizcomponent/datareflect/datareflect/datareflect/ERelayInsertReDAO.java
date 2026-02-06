package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] リレー制御に追加クラスです。</p>
 * <p>[詳 細] テーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class ERelayInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ERelayInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "リレー制御追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "ERelayInsertReDAO");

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
    public ERelayInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_RELAY "));
        bf.append("( ");
        bf.append   ("A_RELAY_ID, ");               // リレー制御ＩＤ
        bf.append   ("A_RELAY_NM, ");               // リレー制御名称
        bf.append   ("A_RELAY_NO, ");               // リレー番号
        bf.append   ("A_XFER_ID, ");                // 情報転送装置ＩＤ
        bf.append   ("A_SOTI_ID, ");                // 監視装置ＩＤ
        bf.append   ("A_PC_FLG, ");                 // ＰＣ規制フラグ
        bf.append   ("A_MOBILE_FLG, ");             // 携帯規制フラグ
        bf.append   ("A_DATA_TIMESTANP, ");         // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");          // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID) ");          // レコード更新者
        bf.append("SELECT ");
        bf.append   ("A_RELAY_ID, ");               // リレー制御ＩＤ
        bf.append   ("A_RELAY_NM, ");               // リレー制御名称
        bf.append   ("A_RELAY_NO, ");               // リレー番号
        bf.append   ("A_XFER_ID, ");                // 情報転送装置ＩＤ
        bf.append   ("A_SOTI_ID, ");                // 監視装置ＩＤ
        bf.append   ("A_PC_FLG, ");                 // ＰＣ規制フラグ
        bf.append   ("A_MOBILE_FLG, ");             // 携帯規制フラグ
        bf.append   ("A_DATA_TIMESTANP, ");         // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");          // レコード更新日時
        bf.append   ("'" + FunctionConstants.DATA_REFLECT_ID + "' ");             // レコード更新者
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_RELAY "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? ");     // データ作成要求管理ＩＤ
        bf.append   ("AND ");
        bf.append   ("A_DATA_SA_FLG = ").append(DataSaFlgConstants.INSERT);  // データ作成フラグ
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

            pstmt.setLong(1, reqBo.getDataSakuseiId());     // データ作成要求管理ＩＤ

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
 * $Log: ERelayInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
