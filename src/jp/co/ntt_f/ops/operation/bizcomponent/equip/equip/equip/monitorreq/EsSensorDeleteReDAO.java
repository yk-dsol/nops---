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
 * <p>[概 要] 差分のセンサー情報テーブルに削除分（RE）を登録するクラスです。</p>
 * <p>[詳 細] ES_SENSORテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSensorDeleteReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSensorDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センサー情報削除分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsSensorDeleteReDAO");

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
    public EsSensorDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_SENSOR "));
        bf.append("( ");
        bf.append   ("A_SENSOR_ID, ");               // センサー情報ＩＤ
        bf.append   ("A_SOTI_ID, ");                 // 監視装置ＩＤ
        bf.append   ("A_SENSOR_CH_NO, ");            // センサーチャネル番号
        bf.append   ("A_POINT_NM, ");                // 計測ポイント名称
        bf.append   ("A_KEISOKU_BUNRUI, ");          // 計測分類
        bf.append   ("A_BAIRITU, ");                 // 倍率
        bf.append   ("A_KEISOKUTANI_CD, ");          // 計測単位ＣＤ
        bf.append   ("A_DATA_TIMESTANP, ");          // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");           // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");           // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");
        bf.append   ("A_KANSI_IRAI_ID, ");
        bf.append   ("A_DATA_SA_FLG, ");               // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID ) ");          // データ作成要求管理ID
        bf.append("SELECT ");
        bf.append   ("A_SENSOR_ID , ");               // センサー情報ＩＤ
        bf.append   ("A_SOTI_ID, ");                  // 監視装置ＩＤ
        bf.append   ("A_SENSOR_CH_NO, ");             // センサーチャネル番号
        bf.append   ("A_POINT_NM , ");                // 計測ポイント名
        bf.append   ("A_KEISOKU_BUNRUI, ");           // 計測分類
        bf.append   ("A_BAIRITU, ");                  // 倍率
        bf.append   ("A_KEISOKUTANI_CD, ");           // 計測単位コード
        bf.append   ("A_DATA_TIMESTANP, ");           // データ作成日時
        bf.append   ("SYSDATE , ");                   // SYSDATE
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("' , ");    // レコード更新者
        bf.append   ("?, ");                          // データ作成要求ID
        bf.append   ("?, ");                          // 監視依頼ID
        bf.append   (DataSaFlgConstants.DELETE).append(", ");    // データ作成フラグ
        bf.append   ("? ");                           // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_SENSOR "));
        bf.append("WHERE ");
        bf.append   ("A_SOTI_ID = ? ");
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
            pstmt.setLong(++index, esSotiBO.getDataSaId());
            pstmt.setLong(++index, esSotiBO.getKansiIraiId());
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());
            pstmt.setString(++index, esSotiBO.getSotiId());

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
 * $Log: EsSensorDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
