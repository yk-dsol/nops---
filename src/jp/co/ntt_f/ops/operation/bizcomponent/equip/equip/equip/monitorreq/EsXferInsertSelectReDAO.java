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
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置追加分のデータを取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsXferInsertSelectReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsXferInsertSelectReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置追加分データ取得機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsXferInsertSelectReDAO");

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
    public EsXferInsertSelectReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_XFER_RID_SEQ.NEXTVAL A_XFER_RID, ");       // 情報転送装置履歴ＩＤ
        bf.append   ("NVL((SELECT ");
        bf.append           ("RAWTOHEX(B.C_CENTER_SOTI_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_REKOUSEI B "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("A.C_REC_ID = B.C_RE_ID), ' ') A_CENTER_DIV_ID, ");  // センタ接続装置ＩＤ
        bf.append   ("NVL(A.C_REUA,0) A_XFERUA_NO, ");             // 情報転送装置ＵＡ
        bf.append   ("RAWTOHEX(A.C_REC_ID) A_XFER_ID, ");          // 情報転送装置ＩＤ
        bf.append   ("RAWTOHEX(A.C_BILL_ID) A_BILL_ID, ");         // ビルＩＤ
        bf.append   ("A.C_FLOOR_CD A_FLOOR_CD, ");                 // 設置フロアＣＤ
        bf.append   ("A.C_RE_NM1 A_XFER_CNM, ");                   // 情報転送装置名称（共有）
        bf.append   ("A.C_RE_NM2 A_XFER_KNM, ");                   // 情報転送装置名称（個別）
        bf.append   ("A.C_GOKI A_GOKI, ");                         // 号器
        bf.append   ("A.C_RESBT_CD A_RESBT_CD, ");                 // ＲＥ種別ＣＤ
        bf.append   ("A.C_TAIOBUNRUI_CD A_TAIOUBUNRUI_CD, ");      // 対応分類ＣＤ
        bf.append   ("A.C_KIKI_CD A_KIKI_CD, ");                   // 機器品名ＣＤ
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
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNKAI_CD).append(") A_SISNKAI_CD, ");    // 資産管理会社ＣＤ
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
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGHB_CD).append(") A_SISNJGHB_CD, ");    // 資産管理事業本部ＣＤ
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
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGBU_CD).append(") A_SISNJGBU_CD, ");    // 資産管理事業部ＣＤ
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
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGSH_CD).append(") A_SISNJGSH_CD, ");    // 資産管理事業所ＣＤ
        bf.append   ("A.C_CTALCE A_OBLINE_FLG, ");                   // 旧Ｂ系接続有無
        bf.append   ("RAWTOHEX(A.C_SETUBI_ID) A_SETUBI_ID, ");       // 設備ＩＤ
        bf.append   (GenyouFlgConstants.FLAG_ON).append(" A_GENYOU_FLG, ");    // 現用フラグ
        bf.append   ("SYSDATE A_YUKO_FROM_DT, ");                    // 有効開始日時
        bf.append   ("TO_DATE('").append(EquipConstants.END_BASIC_DATE).append("', '");
        bf.append       (OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP);
        bf.append       ("') A_YUKO_END_DT, ");                      // 有効終了日時
        bf.append   ("A.C_TIMESTAMP A_DATA_TIMESTANP, ");            // データ作成日時
        bf.append   ("SYSDATE A_REC_TIMESTAMP, ");                   // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("' A_REC_UPDATE_ID, ");    // レコード更新者
        bf.append   ("A.C_DATA_SA_ID A_DATA_SA_ID, ");               // データ作成要求ID
        bf.append   ("A.C_KANSI_IRAI_ID A_KANSI_IRAI_ID, ");         // 監視依頼ID
        bf.append   (DataSaFlgConstants.INSERT).append(" A_DATA_SA_FLG, ");    // データ作成フラグ
        bf.append   ("A.C_DATA_SAKUSEI_ID A_DATA_SAKUSEI_ID ");        // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_RE A "));
        bf.append("WHERE ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append   ("AND ");
        bf.append   ("A.C_REC_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("C_REC_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_RE "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("C_REC_ID = HEXTORAW(?) ");
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("HEXTORAW(A_XFER_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_XFER "));
        bf.append       ("WHERE ");
        bf.append           ("A_XFER_ID = ? ");
        bf.append           ("AND ");
        bf.append           ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ) ");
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
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, reqBo.getDataSatblId());
            pstmt.setString(++index, reqBo.getDataSatblId());

            rs = pstmt.executeQuery();

            while (rs.next()) {
                EsXferBO row = new EsXferBO(reqBo);
                row.setXferRid(rs.getLong("A_XFER_RID"));                    // 情報転送装置履歴ＩＤ
                row.setXferuaNo(rs.getBigDecimal("A_XFERUA_NO"));            // 情報転送装置ＵＡ
                row.setXferId(rs.getString("A_XFER_ID"));                    // 情報転送装置ＩＤ
                row.setBillId(rs.getString("A_BILL_ID"));                    // ビルＩＤ
                row.setFloorCd(rs.getBigDecimal("A_FLOOR_CD"));              // 設置フロアＣＤ
                row.setXferCnm(rs.getString("A_XFER_CNM"));                  // 情報転送装置名称（共有）
                row.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));         // センタ接続装置ＩＤr2
                row.setXferKnm(rs.getString("A_XFER_KNM"));                  // 情報転送装置名称（個別）
                row.setGoki(rs.getBigDecimal("A_GOKI"));                     // 号器
                row.setResbtCd(rs.getBigDecimal("A_RESBT_CD"));              // ＲＥ種別ＣＤ
                row.setTaioubunruiCd(rs.getBigDecimal("A_TAIOUBUNRUI_CD"));  // 対応分類ＣＤ
                row.setKikiCd(rs.getBigDecimal("A_KIKI_CD"));                // 機器品名ＣＤ
                row.setSisnkaiCd(rs.getBigDecimal("A_SISNKAI_CD"));          // 資産管理会社ＣＤ
                row.setSisnjghbCd(rs.getBigDecimal("A_SISNJGHB_CD"));        // 資産管理事業本部ＣＤ
                row.setSisnjgbuCd(rs.getBigDecimal("A_SISNJGBU_CD"));        // 資産管理事業部ＣＤ
                row.setSisnjgshCd(rs.getBigDecimal("A_SISNJGSH_CD"));        // 資産管理事業所ＣＤ
                row.setOblineFlg(rs.getBigDecimal("A_OBLINE_FLG"));          // 旧Ｂ系接続有無
                row.setSetubiId(rs.getString("A_SETUBI_ID"));                // 設備ＩＤ
                row.setGenyouFlg(rs.getBigDecimal("A_GENYOU_FLG"));          // 現用フラグ
                row.setYukoFromDt(reqBo.getKansiIraiDt());                   // 有効開始日時
                row.setYukoEndDt(rs.getTimestamp("A_YUKO_END_DT"));          // 有効終了日時
                row.setDataTimestanp(rs.getTimestamp("A_DATA_TIMESTANP"));   // データ作成日時
                row.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));     // レコード更新日時
                row.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));         // レコード更新者
                row.setDataSaId(rs.getLong("A_DATA_SA_ID"));           // データ作成要求ID
                row.setKansiIraiId(rs.getLong("A_KANSI_IRAI_ID"));     // 監視依頼ID
                row.setDataSaFlg(rs.getInt("A_DATA_SA_FLG"));         // データ作成フラグ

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
 * $Log: EsXferInsertSelectReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
