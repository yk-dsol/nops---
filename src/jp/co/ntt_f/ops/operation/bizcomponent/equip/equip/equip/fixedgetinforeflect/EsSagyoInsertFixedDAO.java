package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 作業計画テーブルの追加クラスです。</p>
 * <p>[詳 細] ES_SAGYOテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石川 知恵子
 */
public final class EsSagyoInsertFixedDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSagyoInsertFixedDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "作業計画テーブル追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsSagyoInsertFixedDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +    "ES_SAGYO "
            +  "(A_SGU_ID, "                     // 作業計画ID
            +   "A_BILL_ID, "                    // ビルID
            +   "A_SOTI_ID, "                    // 監視装置ＩＤ
            +   "A_SAGYO_KBN, "                  // 作業区分
            +   "A_SGU_JISI_S_YMD, "             // 作業開始日時
            +   "A_SGU_JISI_E_YMD, "             // 作業終了日時
            +   "A_REC_TIMESTAMP, "              // レコード更新日時
            +   "A_REC_UPDATE_ID, "              // レコード更新者
            +   "A_DATA_SA_ID, "                 // データ作成要求ＩＤ
            +   "A_KANSI_IRAI_ID, "              // 監視依頼ＩＤ
            +   "A_DATA_SA_FLG) "                // データ作成フラグ
            + "SELECT "
            +   "A_SGU_ID_SEQ.NEXTVAL A_SGU_ID, "
            +   "C_SGUBILL_ID, "
            +   "C_SGUSETUBI_ID, "
            +   "C_TOKUTEISGU_CD, "
            +   "C_SGU_JISI_S_YMD, "
            +   "C_SGU_JISI_E_YMD, "
            +   "SYSDATE, "
            +   "'" + EquipConstants.REC_UPDATE_ID + "', "
            +   "C_DATA_SA_ID, "
            +   "C_KANSI_IRAI_ID, "
            +   DataSaFlgConstants.INSERT + " "
            + "FROM "
            +   "(SELECT "
            +       "RAWTOHEX(C_SGUBILL_ID) C_SGUBILL_ID, "
            +       "RAWTOHEX(C_SGUSETUBI_ID) C_SGUSETUBI_ID, "
            +       "C_TOKUTEISGU_CD, "
            +       "TO_DATE(TO_CHAR(C_SGU_S_YMD,'YYYY-MM-DD') "
            +         "|| DECODE(LENGTH(C_SGU_S_TM), 4 ,C_SGU_S_TM, "
            +       "NVL(RPAD('0',4,C_SGU_S_TM),'0000')),'YYYY-MM-DD HH24MI') C_SGU_JISI_S_YMD, "
            +       "TO_DATE(TO_CHAR(C_SGU_E_YMD,'YYYY-MM-DD') "
            +         "|| DECODE(LENGTH(C_SGU_E_TM), 4 ,C_SGU_E_TM,"
            +       "NVL(RPAD('0',4,C_SGU_E_TM),'2359')),'YYYY-MM-DD HH24MI') C_SGU_JISI_E_YMD, "
            +       "S.C_DATA_SA_ID, "
            +       "S.C_KANSI_IRAI_ID "
            +   "FROM "
            +        "TW_TOKUTEISAGYO T, "
            +        "TW_SGUYOTEI S "
            +   "WHERE "
            +       "T.C_SGUKMK_ID = S.C_SGUKMK_ID) ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EsSagyoInsertFixedDAO(String userId) {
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
        return ps;
    }
}

/*
 * $Log: EsSagyoInsertFixedDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
