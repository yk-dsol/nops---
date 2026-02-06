package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置ユニットに追加分を登録するクラスです。</p>
 * <p>[詳 細] ES_XFERUNITテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/15 CWK2-0292 対応。
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsXferunitInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsXferunitInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置ユニット追加分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsXferunitInsertReDAO");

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
    public EsXferunitInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_XFERUNIT "));
        bf.append("( ");
        bf.append   ("A_XFERUNIT_RID, ");            // 情報転送装置ユニット履歴ＩＤ
        bf.append   ("A_CENTER_DIV_ID, ");           // センタ接続装置ＩＤ
        bf.append   ("A_XFER_ID, ");                 // 情報転送装置ＩＤ
        bf.append   ("A_XFERUNIT_ID, ");             // 情報転送装置ユニットＩＤ
        bf.append   ("A_BILL_ID, ");                 // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");                // 設置フロアＣＤ
        bf.append   ("A_XFERUNIT_CNM, ");            // 情報転送装置ユニット名称（共様）
        bf.append   ("A_XFERUNIT_KNM, ");            // 情報転送装置ユニット名称（個別）
        bf.append   ("A_GOKI, ");                    // 号器
        bf.append   ("A_XFERUNIT_SBT, ");            // 情報転送装置ユニット種別
        bf.append   ("A_TAIOUBUNRUI_CD, ");          // 対応分類ＣＤ
        bf.append   ("A_HOST_NM, ");                 // ホスト名称
        bf.append   ("A_KIKI_CD, ");                 // 機器品名ＣＤ
        bf.append   ("A_SISNKAI_CD, ");              // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");             // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");             // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");             // 資産管理事業所ＣＤ
        bf.append   ("A_SETUBI_ID, ");               // 設備ＩＤ
        bf.append   ("A_GENYOU_FLG, ");              // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");            // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");             // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");          // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");           // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");           // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");              // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");           // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");             // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID ) ");        // データ作成要求管理ID
        bf.append("SELECT ");
        bf.append   ("A_XFERUNIT_RID_SEQ.NEXTVAL, ");
        bf.append   ("NVL((SELECT ");
        bf.append           ("RAWTOHEX(C.C_CENTER_SOTI_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_REKOUSEI C "));
        bf.append       ("WHERE ");
        bf.append           ("C.C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append           ("AND ");
        bf.append           ("A.C_RE_ID = C.C_RE_ID), ' ') A_CENTER_SOTI_ID, ");
        bf.append   ("RAWTOHEX(A.C_RE_ID), ");
        bf.append   ("RAWTOHEX(A.C_REC_ID), ");
        bf.append   ("RAWTOHEX(A.C_BILL_ID), ");
        bf.append   ("A.C_FLOOR_CD, ");
        bf.append   ("A.C_IFUNIT_NM1, ");
        bf.append   ("A.C_IFUNIT_NM2, ");
        bf.append   ("A.C_GOKI, ");
        bf.append   ("A.C_IFUNIT_SBT, ");
        bf.append   ("A.C_TAIOBUNRUI_CD , ");
        bf.append   ("A.C_HOST_NM, ");
        bf.append   ("A.C_KIKI_CD, ");
        bf.append   ("NVL((SELECT ");
        bf.append           ("C_SISNKAI_CD ");
        bf.append        ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append        ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append           ("AND ");
        bf.append           ("(C_REC_ID = A.C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT C_HONKIKI_ID ");
        bf.append                ("FROM " + concatWkSchemaNm("TW_SOTI_U "));
        bf.append                ("WHERE ");
        bf.append                    ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append                    ("AND ");
        bf.append                    ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append                ("UNION ");
        bf.append                ("SELECT C_HONKIKI_ID ");
        bf.append                ("FROM " + concatWkSchemaNm("TW_SOTI_K "));
        bf.append                ("WHERE ");
        bf.append                    ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append                    ("AND ");
        bf.append                    ("C_REC_ID = A.C_SETUBI_ID)) ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNKAI_CD).append(") A_SISNKAI_CD, ");    // 資産管理会社ＣＤ
        bf.append   ("NVL((SELECT ");
        bf.append           ("C_SISNJGHB_CD ");
        bf.append        ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append        ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append           ("AND ");
        bf.append           ("(C_REC_ID = A.C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT C_HONKIKI_ID ");
        bf.append                ("FROM " + concatWkSchemaNm("TW_SOTI_U "));
        bf.append                ("WHERE ");
        bf.append                    ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append                    ("AND ");
        bf.append                    ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append                ("UNION ");
        bf.append                ("SELECT C_HONKIKI_ID ");
        bf.append                ("FROM " + concatWkSchemaNm("TW_SOTI_K "));
        bf.append                ("WHERE ");
        bf.append                    ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append                    ("AND ");
        bf.append                    ("C_REC_ID = A.C_SETUBI_ID)) ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGHB_CD).append(") A_SISNJGHB_CD, ");    // 資産管理事業本部ＣＤ
        bf.append   ("NVL((SELECT ");
        bf.append           ("C_SISNJGBU_CD ");
        bf.append        ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append        ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append           ("AND ");
        bf.append           ("(C_REC_ID = A.C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT C_HONKIKI_ID ");
        bf.append                ("FROM " + concatWkSchemaNm("TW_SOTI_U "));
        bf.append                ("WHERE ");
        bf.append                    ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append                    ("AND ");
        bf.append                    ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append                ("UNION ");
        bf.append                ("SELECT C_HONKIKI_ID ");
        bf.append                ("FROM " + concatWkSchemaNm("TW_SOTI_K "));
        bf.append                ("WHERE ");
        bf.append                    ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append                    ("AND ");
        bf.append                    ("C_REC_ID = A.C_SETUBI_ID)) ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGBU_CD).append(") A_SISNJGBU_CD, ");    // 資産管理事業部ＣＤ
        bf.append   ("NVL((SELECT ");
        bf.append           ("C_SISNJGSH_CD ");
        bf.append        ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append        ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append           ("AND ");
        bf.append           ("(C_REC_ID = A.C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT C_HONKIKI_ID ");
        bf.append                ("FROM " + concatWkSchemaNm("TW_SOTI_U "));
        bf.append                ("WHERE ");
        bf.append                    ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append                    ("AND ");
        bf.append                    ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append                ("UNION ");
        bf.append                ("SELECT C_HONKIKI_ID ");
        bf.append                ("FROM " + concatWkSchemaNm("TW_SOTI_K "));
        bf.append                ("WHERE ");
        bf.append                    ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
        bf.append                    ("AND ");
        bf.append                    ("C_REC_ID = A.C_SETUBI_ID)) ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGSH_CD).append(") A_SISNJGSH_CD , ");    // 資産管理事業所ＣＤ
        bf.append   ("RAWTOHEX(A.C_SETUBI_ID), ");
        bf.append   (GenyouFlgConstants.FLAG_ON).append(", ");
        bf.append   ("?, ");
        bf.append   ("TO_DATE('").append(EquipConstants.END_BASIC_DATE).append("', '");
        bf.append       (OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP).append("'), ");
        bf.append   ("A.C_TIMESTAMP, ");
        bf.append   ("SYSDATE, ");
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   (DataSaFlgConstants.INSERT).append(", ");
        bf.append   ("? ");  // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_IFUNIT A "));
        bf.append("WHERE ");
        bf.append   ("A.C_REC_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? ");  // データ作成要求管理ID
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

        EsXferunitBO reqBO = (EsXferunitBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);

            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setTimestamp(++index, (Timestamp) reqBO.getKansiIraiDt());
            pstmt.setLong(++index, reqBO.getDataSaId());
            pstmt.setLong(++index, reqBO.getKansiIraiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setString(++index, reqBO.getXferunitId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());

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
 * $Log: EsXferunitInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
