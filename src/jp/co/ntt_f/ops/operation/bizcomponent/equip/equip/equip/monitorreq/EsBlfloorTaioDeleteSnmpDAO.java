package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;
//CW22-7001SI 削除行
//import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分のビル・フロア対応テーブルに削除分（ＳＮＭＰ）を登録するクラスです。</p>
 * <p>[詳 細] ES_BLFLOOR_TAIOテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/04/23 CW22-7001SI 変更。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2007/04/23 方 頴慧 CW22-7001SI 変更
 */
public final class EsBlfloorTaioDeleteSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsBlfloorTaioDeleteSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分ビルフロア対応テーブル削除分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsBlfloorTaioDeleteSnmpDAO");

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
    public EsBlfloorTaioDeleteSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_BLFLOOR_TAIO "));
        bf.append("( ");
        bf.append   ("A_BLFL_TAIO_ID, ");       // ビル・フロア対応ＩＤ
        bf.append   ("A_EIGYO_CD, ");           // 県域支店ＣＤ
        bf.append   ("A_BILL_ID, ");            // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");           // 設置フロアＣＤ
        bf.append   ("A_DATA_TIMESTANP, ");     // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");      // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");      // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");         // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");      // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("A_BLFL_TAIO_ID, ");       // レコードID
        bf.append   ("A_EIGYO_CD, ");           // 県域支店コード
        bf.append   ("A_BILL_ID, ");            // ビルID(レコードID)
        bf.append   ("A_FLOOR_CD, ");           // 設置フロアコード
        bf.append   ("A_DATA_TIMESTANP, ");     // タイムスタンプ
        bf.append   ("A_REC_TIMESTAMP, ");      // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");      // レコード更新者
        bf.append   ("?, ");                    // データ作成要求ＩＤ
        bf.append   ("?, ");                    // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.DELETE).append(", "); // データ作成フラグ
        bf.append   ("? ");                  // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_BLFLOOR_TAIO "));
        bf.append("WHERE ");
        bf.append   (" A_BILL_ID = ( ");
        bf.append       ("SELECT ");
        bf.append           ("RAWTOHEX(A.C_BILL_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KANSI_KS A "));
        bf.append       ("WHERE ");
        bf.append           ("A.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append           ("A.C_REC_ID = HEXTORAW(?)) ");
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

        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            //CW22-7001SI修正開始
            //pstmt.setBigDecimal(++index, new BigDecimal(dataSakuseiBO.getDataSaId()));     // データ作成要求ＩＤ
            //pstmt.setBigDecimal(++index, new BigDecimal(dataSakuseiBO.getKansiIraiId()));  // 監視依頼ＩＤ
            pstmt.setLong(++index, dataSakuseiBO.getDataSaId());     // データ作成要求ＩＤ
            pstmt.setLong(++index, dataSakuseiBO.getKansiIraiId());  // 監視依頼ＩＤ
            //CW22-7001SI修正終了
            pstmt.setLong(++index, dataSakuseiBO.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, dataSakuseiBO.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, dataSakuseiBO.getDataSatblId());  // データ作成対象ＩＤ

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
 * $Log: EsBlfloorTaioDeleteSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
