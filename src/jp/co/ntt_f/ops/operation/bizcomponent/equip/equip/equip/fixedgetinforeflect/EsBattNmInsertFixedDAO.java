package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分蓄電池名称テーブルの追加クラスです。</p>
 * <p>[詳 細] ES_BATT_NMテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/28 CWK2-0036S後 対応。</p>
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 * @author 2007/02/28 中村 哲也 CWK2-0036S後 対応
 */
public final class EsBattNmInsertFixedDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsBattNmInsertFixedDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分蓄電池名称テーブル追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsBattNmInsertFixedDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +     "ES_BATT_NM ("
            +         "A_BATT_NM_ID, "                      // 蓄電池名称ＩＤ
            +         "A_SOTI_ID, "                         // 監視装置ＩＤ
            +         "A_BATT_ID, "                         // 蓄電池設備ＩＤ
            +         "A_BATT_NM, "                         // 蓄電池名称
            +         "A_BATT_GOKI, "                       // 蓄電池号器
            +         "A_REC_TIMESTAMP, "                   // レコード更新日時
            +         "A_REC_UPDATE_ID, "                   // レコード更新者
            +         "A_DATA_SA_ID, "                      // データ作成要求ＩＤ
            +         "A_KANSI_IRAI_ID, "                   // 監視依頼ＩＤ
            +         "A_DATA_SA_FLG) "                     // データ作成フラグ
            // CWK2-0036S後 修正開始
            +         "SELECT "
            +             "A_BATT_NM_ID_SEQ.NEXTVAL, "        // 蓄電池名称ＩＤ
            +             "RAWTOHEX(C.C_REC_ID), "            // 監視装置ＩＤ
            +             "RAWTOHEX( A.C_SETUBI_ID), "        // 蓄電池設備ＩＤ
            +             "A.C_STBSOTI_NM, "                  // 蓄電池名称
            +             "A.C_STBGOKI, "                     // 蓄電池号器
            +             "SYSDATE, "                         // レコード更新日時
            +             "?, "                               // レコード更新者
            +             "C.C_DATA_SA_ID, "                  // データ作成要求ＩＤ
            +             "C.C_KANSI_IRAI_ID, "               // 監視依頼ＩＤ
            +             "C.C_DATA_SA_FLG "                  // データ作成フラグ
            +         "FROM "
            +             "TW_BATT_INFO A, "                  // 蓄電池情報
            +             "TW_HOJI_KANRI B, "                 // 耐用保持時間管理
            +             "TW_KANSI C "                       // 監視設備
            +         "WHERE "
            +             "A.C_SOTI_ID = B.C_SOTI_ID "
            +             "AND "
            +             "A.C_KSKREC_ID = B.C_KSKREC_ID "
            +             "AND "
            +             "B.C_SOTI_ID = C.C_REC_ID ";
            //+     "SELECT "
            //+         "A_BATT_NM_ID_SEQ.NEXTVAL, "          // 蓄電池名称ＩＤ
            //+         "RAWTOHEX(SUB.C_REC_ID), "            // 監視装置ＩＤ
            //+         "RAWTOHEX(SOT.C_REC_ID), "            // 蓄電池設備ＩＤ
            //+         "C_KIKI_NM, "                         // 蓄電池名称
            //+         "C_GOKI, "                            // 蓄電池号器
            //+         "SYSDATE, "                           // レコード更新日時
            //+         "?, "                                 // レコード更新者
            //+         "C_DATA_SA_ID, "                      // データ作成要求ＩＤ
            //+         "C_KANSI_IRAI_ID, "                   // 監視依頼ＩＤ
            //+         "C_DATA_SA_FLG "                      // データ作成フラグ
            //+     "FROM "
            //+         "TW_SOTI_H SOT, "
            //+         "(SELECT "
            //+             "A.C_SETUBI_ID AS C_SETUBI_ID, "  // 監視設備ID
            //+             "C.C_REC_ID AS C_REC_ID "         // レコードID
            //+         "FROM "
            //+             "TW_BATT_INFO A, "                // 蓄電池情報
            //+             "TW_HOJI_KANRI B, "               // 耐用保持時間管理
            //+             "TW_KANSI C "                     // 監視設備
            //+         "WHERE "
            //+             "A.C_SOTI_ID = B.C_SOTI_ID "
            //+             "AND "
            //+             "B.C_SOTI_ID = C.C_REC_ID "
            //+         "UNION "
            //+         "SELECT "
            //+             "A.C_SETUBI_ID AS C_SETUBI_ID, " // 監視設備ID
            //+             "C.C_REC_ID AS C_REC_ID "                 // レコードID
            //+         "FROM "
            //+             "TW_BATT_INFO A, "                // 蓄電池情報
            //+             "TW_KSK_SETTEI B, "               // 計測対象収容管理
            //+             "TW_KANSI C "                     // 監視設備
            //+         "WHERE "
            //+             "A.C_KSKREC_ID = B.C_REC_ID "
            //+             "AND "
            //+             "B.C_SOTI_ID = C.C_REC_ID "
            //+         ") SUB "
            //+     "WHERE "
            //+         "SOT.C_REC_ID = SUB.C_SETUBI_ID ";
            // CWK2-0036S後 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EsBattNmInsertFixedDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {
        int index = 0;
        ps.setString(++index, EquipConstants.REC_UPDATE_ID);
        return ps;
    }
}

/*
 * $Log: EsBattNmInsertFixedDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
