package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態テーブルに追加するクラスBです。</p>
 * <p>[詳 細] ES_UNTEN_TMテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsUntenTmInsertBSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsUntenTmInsertBSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転状態テーブル追加機能B";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsUntenTmInsertBSnmpDAO");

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
    public EsUntenTmInsertBSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_UNTEN_TM_KS "));
        bf.append("( ");
        bf.append   ("A_SOTI_ID, ");                       // 監視装置ＩＤ
        bf.append   ("A_BILL_ID, ");                       // ビルＩＤ
        bf.append   ("A_ENGBATSBT_CD, ");                  // エンジン・蓄電池ＣＤ
        bf.append   ("A_SOUCHI_COND, ");                   // 装置状態
        bf.append   ("A_UNTEN_DT, ");                      // 運転可能日時
        bf.append   ("A_UNTEN_IM_TM, ");                   // 運転可能初期時間（分）
        bf.append   ("A_REC_TIMESTAMP, ");                 // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");                 // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");                    // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");                 // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("VALUES( ");
        bf.append   ("?, ");                               // 監視装置ＩＤ
        bf.append   ("?, ");                               // ビルＩＤ
        bf.append   ("?, ");                               // エンジン・蓄電池ＣＤ
        bf.append   (SouchiCondConstants.STOP).append(", ");    // 装置状態
        bf.append   ("NULL, ");                            // 運転可能日時
        bf.append   (EquipConstants.DEFAULT.UNTEN_IM_TM).append(", ");    // 運転可能初期時間（分）
        bf.append   ("SYSDATE, ");                         // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', ");    // レコード更新者
        bf.append   ("?, ");                               // データ作成要求ＩＤ
        bf.append   ("?, ");                               // 監視依頼ＩＤ
        bf.append   ("?, ");                               // データ作成フラグ
        bf.append   ("?) ");                               // データ作成要求管理ＩＤ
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
        EsUntenTmBO esUntenTmBo = (EsUntenTmBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);

            pstmt.setString(++index, esUntenTmBo.getDataSatblId());   // データ作成要求ＩＤ
            pstmt.setString(++index, esUntenTmBo.getCBillId());       // ビルＩＤ
            pstmt.setString(++index, esUntenTmBo.getAEngbatsbtCd());  // エンジン・蓄電池ＣＤ
            pstmt.setLong(++index, esUntenTmBo.getDataSaId());        // データ作成要求ＩＤ
            pstmt.setLong(++index, esUntenTmBo.getKansiIraiId());     // 監視依頼ＩＤ
            pstmt.setInt(++index, esUntenTmBo.getDataSaFlg());        // データ作成フラグ
            pstmt.setLong(++index, esUntenTmBo.getDataSakuseiId());   // データ作成要求管理ＩＤ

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
 * $Log: EsUntenTmInsertBSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
