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
 * <p>[概 要] 情報転送装置差分削除分のデータ検索クラスです。</p>
 * <p>[詳 細] E_XFERテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsXferDeleteSelectReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsXferDeleteSelectReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "RE情報転送装置差分削除分データ取得機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsXferDeleteSelectReDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String selectSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsXferDeleteSelectReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_XFER_RID, ");                     // 情報転送装置履歴ＩＤ
        bf.append   ("A_CENTER_DIV_ID, ");                // センタ接続装置ＩＤ
        bf.append   ("A_XFERUA_NO, ");                    // 情報転送装置ＵＡ
        bf.append   ("A_XFER_ID, ");                      // 情報転送装置ＩＤ
        bf.append   ("A_BILL_ID, ");                      // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");                     // 設置フロアＣＤ
        bf.append   ("A_XFER_CNM, ");                     // 情報転送装置名称（共有）
        bf.append   ("A_XFER_KNM, ");                     // 情報転送装置名称（個別）
        bf.append   ("A_GOKI, ");                         // 号器
        bf.append   ("A_RESBT_CD, ");                     // ＲＥ種別ＣＤ
        bf.append   ("A_TAIOUBUNRUI_CD, ");               // 対応分類ＣＤ
        bf.append   ("A_KIKI_CD, ");                      // 機器品名ＣＤ
        bf.append   ("A_SISNKAI_CD, ");                   // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");                  // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");                  // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");                  // 資産管理事業所ＣＤ
        bf.append   ("A_OBLINE_FLG, ");                   // 旧Ｂ系接続有無
        bf.append   ("A_SETUBI_ID, ");                    // 設備ＩＤ
        bf.append   ("A_GENYOU_FLG, ");                   // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");                 // 有効開始日時
        bf.append   ("SYSDATE A_YUKO_END_DT, ");          // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");               // データ作成日時
        bf.append   ("SYSDATE A_REC_TIMESTAMP, ");        // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("' A_REC_UPDATE_ID, ");    // レコード更新者
        bf.append   ("? A_DATA_SA_ID, ");                 // データ作成要求ID
        bf.append   ("? A_KANSI_IRAI_ID, ");              // 監視依頼ID
        bf.append   (DataSaFlgConstants.BEFORE_UPDATE).append(" A_DATA_SA_FLG, ");    // データ作成フラグ
        bf.append   ("? ");                               // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_XFER "));
        bf.append("WHERE ");
        bf.append   ("A_XFER_ID IN ( ");
        bf.append      ("SELECT ");
        bf.append          ("A_XFER_ID ");
        bf.append      ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_XFER "));
        bf.append      ("WHERE ");
        bf.append          ("A_XFER_ID = ? ");
        bf.append          ("AND ");
        bf.append          ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append      ("MINUS ");
        bf.append      ("SELECT ");
        bf.append          ("RAWTOHEX(C_REC_ID) ");
        bf.append      ("FROM ");
        bf.append           (concatWkSchemaNm("TW_RE "));
        bf.append      ("WHERE ");
        bf.append          ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append          ("AND ");
        bf.append          ("C_REC_ID = HEXTORAW(?) ");
        bf.append   (") ");
        bf.append   ("AND ");
        bf.append   ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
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
            pstmt.setLong(++index, reqBO.getDataSaId());
            pstmt.setLong(++index, reqBO.getKansiIraiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, reqBO.getDataSatblId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, reqBO.getDataSatblId());

            rs = pstmt.executeQuery();
            while (rs.next()) {
                EsXferBO row = new EsXferBO(reqBO);
                row.setXferRid(rs.getLong("A_XFER_RID"));                   // 情報転送装置履歴ＩＤ
                row.setXferuaNo(rs.getBigDecimal("A_XFERUA_NO"));           // 情報転送装置ＵＡ
                row.setXferId(rs.getString("A_XFER_ID"));                   // 情報転送装置ＩＤ
                row.setBillId(rs.getString("A_BILL_ID"));                   // ビルＩＤ
                row.setFloorCd(rs.getBigDecimal("A_FLOOR_CD"));             // 設置フロアＣＤ
                row.setXferCnm(rs.getString("A_XFER_CNM"));                 // 情報転送装置名称（共有）
                row.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));        // センタ接続装置ＩＤr2
                row.setXferKnm(rs.getString("A_XFER_KNM"));                 // 情報転送装置名称（個別）
                row.setGoki(rs.getBigDecimal("A_GOKI"));                    // 号器
                row.setResbtCd(rs.getBigDecimal("A_RESBT_CD"));             // ＲＥ種別ＣＤ
                row.setTaioubunruiCd(rs.getBigDecimal("A_TAIOUBUNRUI_CD")); // 対応分類ＣＤ
                row.setKikiCd(rs.getBigDecimal("A_KIKI_CD"));               // 機器品名ＣＤ
                row.setSisnkaiCd(rs.getBigDecimal("A_SISNKAI_CD"));         // 資産管理会社ＣＤ
                row.setSisnjghbCd(rs.getBigDecimal("A_SISNJGHB_CD"));       // 資産管理事業本部ＣＤ
                row.setSisnjgbuCd(rs.getBigDecimal("A_SISNJGBU_CD"));       // 資産管理事業部ＣＤ
                row.setSisnjgshCd(rs.getBigDecimal("A_SISNJGSH_CD"));       // 資産管理事業所ＣＤ
                row.setOblineFlg(rs.getBigDecimal("A_OBLINE_FLG"));         // 旧Ｂ系接続有無
                row.setSetubiId(rs.getString("A_SETUBI_ID"));               // 設備ＩＤ
                row.setGenyouFlg(rs.getBigDecimal("A_GENYOU_FLG"));         // 現用フラグ
                row.setYukoFromDt(rs.getTimestamp("A_YUKO_FROM_DT"));       // 有効開始日時
                row.setYukoEndDt(rs.getTimestamp("A_YUKO_END_DT"));         // 有効終了日時
                row.setDataTimestanp(rs.getTimestamp("A_DATA_TIMESTANP"));  // データ作成日時
                row.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));    // レコード更新日時
                row.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));        // レコード更新者
                row.setDataSaId(rs.getLong("A_DATA_SA_ID"));          // データ作成要求ID
                row.setKansiIraiId(rs.getLong("A_KANSI_IRAI_ID"));    // 監視依頼ID
                row.setDataSaFlg(rs.getInt("A_DATA_SA_FLG"));        // データ作成フラグ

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
 * $Log: EsXferDeleteSelectReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
