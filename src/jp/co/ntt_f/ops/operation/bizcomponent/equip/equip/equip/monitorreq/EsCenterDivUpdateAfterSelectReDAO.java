package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置差分更新後のデータ取得（ＲＥ）のクラスです。</p>
 * <p>[詳 細] センタ接続装置差分検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/27 CWK2-0232SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/04/27 前田 淳子 CWK2-0232SI4 故障対応
 */
public final class EsCenterDivUpdateAfterSelectReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsCenterDivUpdateAfterSelectReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置差分更新後データ取得機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsCenterDivUpdateAfterSelectReDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsCenterDivUpdateAfterSelectReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_CENTER_DIV_RID_SEQ.NEXTVAL A_CENTER_DIV_RID, ");    // センタ接続装置履歴ＩＤ
        bf.append   ("RAWTOHEX(A.C_REC_ID) A_CENTER_DIV_ID, ");             // センタ接続装置ＩＤ
        bf.append   ("A.C_RESBT_CD A_RESBT_CD, ");                          // ＲＥ種別ＣＤ
        bf.append   ("RAWTOHEX(A.C_BILL_ID) A_BILL_ID, ");                  // ビルＩＤ
        bf.append   ("A.C_FLOOR_CD A_FLOOR_CD, ");                          // 設置フロアＣＤ
        bf.append   ("A.C_RE_NM1 A_CENTER_DIV_C_NM, ");                     // センタ接続装置名称（共有）
        // CWK2-0232SI4 修正開始
        //bf.append   ("NVL(A.C_RE_NM2,' ') A_CENTER_DIV_K_NM, ");            // センタ接続装置名称（個別）
        bf.append   ("A.C_RE_NM2 A_CENTER_DIV_K_NM, ");                     // センタ接続装置名称（個別）
        // CWK2-0232SI4 修正終了
        bf.append   ("A.C_GOKI A_GOKI, ");                                  // 号器
        bf.append   ("A.C_TAIOBUNRUI_CD A_TAIOUBUNRUI_CD, ");               // 対応分類ＣＤ
        bf.append   ("A.C_KIKI_CD A_KIKI_CD, ");                            // 機器品名ＣＤ
        bf.append   ("NVL((SELECT ");
        bf.append           ("C_SISNKAI_CD ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("( ");
        bf.append           ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT ");
        bf.append                   ("C_HONKIKI_ID ");
        bf.append                ("FROM ");
        bf.append                    (concatWkSchemaNm("TW_SOTI_U "));
        bf.append                ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append                   ("AND ");
        bf.append                   ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append                ("UNION ");
        bf.append                ("SELECT ");
        bf.append                   ("C_HONKIKI_ID ");
        bf.append                ("FROM ");
        bf.append                    (concatWkSchemaNm("TW_SOTI_K "));
        bf.append                ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append                   ("AND ");
        bf.append                   ("C_REC_ID = A.C_SETUBI_ID) ");
        bf.append           (") ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNKAI_CD).append(") A_SISNKAI_CD, "); // 資産管理会社ＣＤ
        bf.append   ("NVL((SELECT ");
        bf.append           ("C_SISNJGHB_CD ");
        bf.append        ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append        ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("( ");
        bf.append           ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT ");
        bf.append                   ("C_HONKIKI_ID ");
        bf.append                ("FROM ");
        bf.append                   (concatWkSchemaNm("TW_SOTI_U "));
        bf.append                ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append                   ("AND ");
        bf.append                   ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append                ("UNION ");
        bf.append                ("SELECT ");
        bf.append                   ("C_HONKIKI_ID ");
        bf.append                ("FROM ");
        bf.append                   (concatWkSchemaNm("TW_SOTI_K "));
        bf.append                ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append                   ("AND ");
        bf.append                   ("C_REC_ID = A.C_SETUBI_ID) ");
        bf.append           (") ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGHB_CD).append(") A_SISNJGHB_CD, "); // 資産管理事業本部ＣＤ
        bf.append   ("NVL((SELECT ");
        bf.append           ("C_SISNJGBU_CD ");
        bf.append        ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append        ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("( ");
        bf.append           ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT ");
        bf.append                   ("C_HONKIKI_ID ");
        bf.append                ("FROM ");
        bf.append                   (concatWkSchemaNm("TW_SOTI_U "));
        bf.append                ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append                   ("AND ");
        bf.append                   ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append                ("UNION ");
        bf.append                ("SELECT ");
        bf.append                   ("C_HONKIKI_ID ");
        bf.append                ("FROM ");
        bf.append                   (concatWkSchemaNm("TW_SOTI_K "));
        bf.append                ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append                   ("AND ");
        bf.append                   ("C_REC_ID = A.C_SETUBI_ID) ");
        bf.append           (") ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGBU_CD).append(") A_SISNJGBU_CD, "); // 資産管理事業部ＣＤ
        bf.append   ("NVL((SELECT ");
        bf.append           ("C_SISNJGSH_CD ");
        bf.append        ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append        ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("( ");
        bf.append           ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT ");
        bf.append                   ("C_HONKIKI_ID ");
        bf.append                ("FROM ");
        bf.append                    (concatWkSchemaNm("TW_SOTI_U "));
        bf.append                ("WHERE ");
        bf.append                   ("C_REC_ID = A.C_SETUBI_ID ");
        bf.append                   ("AND ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append                ("UNION ");
        bf.append                ("SELECT ");
        bf.append                   ("C_HONKIKI_ID ");
        bf.append                ("FROM ");
        bf.append                    (concatWkSchemaNm("TW_SOTI_K "));
        bf.append                ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append                   ("AND ");
        bf.append                   ("C_REC_ID = A.C_SETUBI_ID) ");
        bf.append               (") ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGSH_CD).append(") A_SISNJGSH_CD, "); // 資産管理事業所ＣＤ
        bf.append   ("NVL(A.C_IP_ADDRESS,' ') A_IP_ADDRESS, ");             // ＩＰアドレス
        bf.append   ("RAWTOHEX(A.C_SETUBI_ID) A_SETUBI_ID, ");              // 設備ＩＤ
        bf.append   ("B.A_GENYOU_FLG A_GENYOU_FLG, ");                      // 現用フラグ
        bf.append   ("B.A_YUKO_FROM_DT A_YUKO_FROM_DT, ");                  // 有効開始日時
        bf.append   ("B.A_YUKO_END_DT A_YUKO_END_DT, ");                    // 有効終了日時
        bf.append   ("A.C_TIMESTAMP A_DATA_TIMESTANP, ");                   // データ作成日時
        bf.append   ("SYSDATE A_REC_TIMESTAMP, ");                          // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("' A_REC_UPDATE_ID, ");  // レコード更新者
        bf.append   ("A.C_DATA_SA_ID A_DATA_SA_ID, ");                      // データ作成要求ID
        bf.append   ("A.C_KANSI_IRAI_ID A_KANSI_IRAI_ID, ");                // 監視依頼ID
        bf.append   (DataSaFlgConstants.AFTER_UPDATE).append(" A_DATA_SA_FLG ");  // データ作成フラグ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_RE A, "));
        bf.append   (concatKanshiSchemaNm("E_CENTER_DIV B, "));
        bf.append   (concatWkSchemaNm("TW_SOTI_H_KS C "));
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append   ("AND ");
        bf.append   ("C.C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append   ("AND ");
        bf.append   ("A.C_REC_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("B.A_CENTER_DIV_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ");
        bf.append   ("B.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append     ("C.C_REC_ID = A.C_SETUBI_ID ");
        bf.append     ("OR ");
        bf.append     ("C.C_REC_ID = ");
        bf.append       ("(SELECT C_HONKIKI_ID ");
        bf.append       ("FROM " + concatWkSchemaNm("TW_SOTI_U D "));
        bf.append       ("WHERE ");
        bf.append           ("D.C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("D.C_REC_ID = A.C_SETUBI_ID ");
        bf.append       ("UNION ");
        bf.append       ("SELECT C_HONKIKI_ID ");
        bf.append       ("FROM " + concatWkSchemaNm("TW_SOTI_K E "));
        bf.append       ("WHERE ");
        bf.append           ("E.C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("E.C_REC_ID = A.C_SETUBI_ID) ");
        bf.append   (") AND ( ");
        bf.append       ("B.A_FLOOR_CD <> A.C_FLOOR_CD ").append("OR ");
        bf.append       ("B.A_RESBT_CD <> A.C_RESBT_CD ").append("OR ");
        bf.append       ("B.A_CENTER_DIV_C_NM <> A.C_RE_NM1 ").append("OR ");
        // CWK2-0232SI4 修正開始
        //bf.append       ("B.A_CENTER_DIV_K_NM <> NVL(A.C_RE_NM2,' ') ").append("OR ");
        bf.append       ("B.A_CENTER_DIV_K_NM IS NOT NULL AND A.C_RE_NM2 IS NULL ").append("OR ");
        bf.append       ("B.A_CENTER_DIV_K_NM IS NULL AND A.C_RE_NM2 IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_CENTER_DIV_K_NM IS NOT NULL AND A.C_RE_NM2 IS NOT NULL AND ");
        bf.append           ("B.A_CENTER_DIV_K_NM <> A.C_RE_NM2) ").append("OR ");
        // CWK2-0232SI4 修正終了
        bf.append       ("B.A_GOKI <> A.C_GOKI ").append("OR ");
        bf.append       ("B.A_IP_ADDRESS <> NVL(A.C_IP_ADDRESS,' ') ").append("OR ");
        bf.append       ("B.A_TAIOUBUNRUI_CD IS NOT NULL AND A.C_TAIOBUNRUI_CD IS NULL ").append("OR ");
        bf.append       ("B.A_TAIOUBUNRUI_CD IS NULL AND A.C_TAIOBUNRUI_CD IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TAIOUBUNRUI_CD IS NOT NULL AND A.C_TAIOBUNRUI_CD IS NOT NULL AND ");
        bf.append           ("B.A_TAIOUBUNRUI_CD <> A.C_TAIOBUNRUI_CD) ").append("OR ");
        bf.append       ("B.A_KIKI_CD <> A.C_KIKI_CD ").append("OR ");
        bf.append       ("B.A_SISNKAI_CD <> C.C_SISNKAI_CD ").append("OR ");
        bf.append       ("B.A_SISNJGHB_CD <> C.C_SISNJGHB_CD ").append("OR ");
        bf.append       ("B.A_SISNJGBU_CD <> C.C_SISNJGBU_CD ").append("OR ");
        bf.append       ("B.A_SISNJGSH_CD <> C.C_SISNJGSH_CD ) ");
        selectSQL = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        int index = 0;

        DataSakuseiBO reqBO = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, reqBO.getDataSatblId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID

            rs = pstmt.executeQuery();

            while (rs.next()) {
                EsCenterDivBO row = new EsCenterDivBO(reqBO);
                row.setCenterDivRid(rs.getBigDecimal("A_CENTER_DIV_RID"));      // センタ接続装置履歴ＩＤ
                row.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));            // センタ接続装置ＩＤ
                row.setResbtCd(rs.getBigDecimal("A_RESBT_CD"));                 // ＲＥ種別ＣＤ
                row.setBillId(rs.getString("A_BILL_ID"));                       // ビルＩＤ
                row.setFloorCd(rs.getBigDecimal("A_FLOOR_CD"));                 // 設置フロアＣＤ
                row.setCenterDivCNm(rs.getString("A_CENTER_DIV_C_NM"));         // センタ接続装置名称（共有）
                row.setCenterDivKNm(rs.getString("A_CENTER_DIV_K_NM"));         // センタ接続装置名称（個別）
                row.setGoki(rs.getBigDecimal("A_GOKI"));                        // 号器
                row.setTaioubunruiCd(rs.getBigDecimal("A_TAIOUBUNRUI_CD"));     // 対応分類ＣＤ
                row.setKikiCd(rs.getBigDecimal("A_KIKI_CD"));                   // 機器品名ＣＤ
                row.setSisnkaiCd(rs.getBigDecimal("A_SISNKAI_CD"));             // 資産管理会社ＣＤ
                row.setSisnjghbCd(rs.getBigDecimal("A_SISNJGHB_CD"));           // 資産管理事業本部ＣＤ
                row.setSisnjgbuCd(rs.getBigDecimal("A_SISNJGBU_CD"));           // 資産管理事業部ＣＤ
                row.setSisnjgshCd(rs.getBigDecimal("A_SISNJGSH_CD"));           // 資産管理事業所ＣＤ
                row.setIpAddress(rs.getString("A_IP_ADDRESS"));                 // ＩＰアドレス
                row.setSetubiId(rs.getString("A_SETUBI_ID"));                   // 設備ＩＤ
                row.setGenyouFlg(rs.getBigDecimal("A_GENYOU_FLG"));             // 現用フラグ
                row.setYukoFromDt(reqBO.getKansiIraiDt());                      // 有効開始日時
                row.setYukoEndDt(rs.getTimestamp("A_YUKO_END_DT"));             // 有効終了日時
                row.setDataTimestanp(rs.getTimestamp("A_DATA_TIMESTANP"));      // データ作成日時
                row.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));        // レコード更新日時
                row.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));            // レコード更新者
                row.setDataSaId(rs.getLong("A_DATA_SA_ID"));              // データ作成要求ID
                row.setKansiIraiId(rs.getLong("A_KANSI_IRAI_ID"));        // 監視依頼ID
                row.setDataSaFlg(rs.getInt("A_DATA_SA_FLG"));            // データ作成フラグ

                lst.add(row);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }

        return lst;
    }

}

/*
 * $Log: EsCenterDivUpdateAfterSelectReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
