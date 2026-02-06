package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分の情報転送装置テーブルに更新前分（ＲＥ）を登録するクラスです。</p>
 * <p>[詳 細] ES_XFERテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/25 CWK2-0178 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/09/25 鈴木 加奈 CWK2-0178 MA 故障対応
 */
public final class EsXferUpdateBeforeReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsXferUpdateBeforeReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置更新前機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsXferUpdateBeforeReDAO");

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
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsXferUpdateBeforeReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_XFER "));
        bf.append("( ");
        bf.append   ("A_XFER_RID, ");               // 情報転送装置履歴ＩＤ
        bf.append   ("A_CENTER_DIV_ID, ");          // センタ接続装置ＩＤ
        bf.append   ("A_XFERUA_NO, ");              // 情報転送装置ＵＡ
        bf.append   ("A_XFER_ID, ");                // 情報転送装置ＩＤ
        bf.append   ("A_BILL_ID, ");                // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");               // 設置フロアＣＤ
        bf.append   ("A_XFER_CNM, ");               // 情報転送装置名称（共有）
        bf.append   ("A_XFER_KNM, ");               // 情報転送装置名称（個別）
        bf.append   ("A_GOKI, ");                   // 号器
        bf.append   ("A_RESBT_CD, ");               // ＲＥ種別ＣＤ
        bf.append   ("A_TAIOUBUNRUI_CD, ");         // 対応分類ＣＤ
        bf.append   ("A_KIKI_CD, ");                // 機器品名ＣＤ
        bf.append   ("A_SISNKAI_CD, ");             // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");            // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");            // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");            // 資産管理事業所ＣＤ
        bf.append   ("A_OBLINE_FLG, ");             // 旧Ｂ系接続有無
        bf.append   ("A_SETUBI_ID, ");              // 設備ＩＤ
        bf.append   ("A_GENYOU_FLG, ");             // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");           // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");            // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");         // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");          // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");          // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");             // データ作成要求ID
        bf.append   ("A_KANSI_IRAI_ID, ");          // 監視依頼ID
        bf.append   ("A_DATA_SA_FLG, ");           // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID )");       // データ作成要求管理ID
        bf.append("SELECT ");
        bf.append   ("B.A_XFER_RID, ");             // 情報転送装置履歴ＩＤ
        bf.append   ("B.A_CENTER_DIV_ID, ");        // センタ接続装置ＩＤ
        bf.append   ("B.A_XFERUA_NO , ");           // 情報転送装置ＵＡ
        bf.append   ("B.A_XFER_ID, ");              // 情報転送装置ＩＤ
        bf.append   ("B.A_BILL_ID, ");              // ビルＩＤ
        bf.append   ("B.A_FLOOR_CD, ");             // 設置フロアＣＤ
        bf.append   ("B.A_XFER_CNM, ");             // 情報転送装置名称（共有）
        bf.append   ("B.A_XFER_KNM, ");             // 情報転送装置名称（個別）
        bf.append   ("B.A_GOKI, ");                 // 号器
        bf.append   ("B.A_RESBT_CD, ");             // ＲＥ種別ＣＤ
        bf.append   ("B.A_TAIOUBUNRUI_CD, ");       // 対応分類ＣＤ
        bf.append   ("B.A_KIKI_CD, ");              // 機器品名ＣＤ
        bf.append   ("B.A_SISNKAI_CD, ");           // 資産管理会社ＣＤ
        bf.append   ("B.A_SISNJGHB_CD, ");          // 資産管理事業本部ＣＤ
        bf.append   ("B.A_SISNJGBU_CD, ");          // 資産管理事業部ＣＤ
        bf.append   ("B.A_SISNJGSH_CD, ");          // 資産管理事業所ＣＤ
        bf.append   ("B.A_OBLINE_FLG, ");           // 旧Ｂ系接続有無
        bf.append   ("B.A_SETUBI_ID, ");            // 設備ＩＤ
        bf.append   ("B.A_GENYOU_FLG, ");           // 現用フラグ
        bf.append   ("B.A_YUKO_FROM_DT, ");         // 有効開始日時
        bf.append   ("B.A_YUKO_END_DT, ");          // 有効終了日時
        bf.append   ("B.A_DATA_TIMESTANP, ");       // データ作成日時
        bf.append   ("SYSDATE , ");
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   (DataSaFlgConstants.BEFORE_UPDATE).append(", ");
        bf.append   ("? ");                         // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_RE A, "));
        bf.append   (concatKanshiSchemaNm("E_XFER B, "));
        // CWK2-0178 MA 修正開始
        //bf.append   (concatWkSchemaNm("TW_SOTI_H_KS C "));
        bf.append   (concatWkSchemaNm("TW_SOTI_H_KS C, "));
        bf.append   (concatWkSchemaNm("TW_REKOUSEI D "));
        // CWK2-0178 MA 修正終了
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("C.C_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A.C_REC_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("B.A_XFER_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ");
        bf.append   ("B.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        // CWK2-0178 MA 追加開始
        bf.append   ("AND ");
        bf.append   ("A.C_REC_ID = D.C_RE_ID(+) ");
        bf.append   ("AND ");
        bf.append   ("D.C_DATA_SAKUSEI_ID(+) = ? ");
        // CWK2-0178 MA 追加終了
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append       ("C.C_REC_ID = A.C_SETUBI_ID ");
        bf.append       ("OR ");
        bf.append       ("C.C_REC_ID = ");
        bf.append           ("(SELECT ");
        bf.append               ("C_HONKIKI_ID ");
        bf.append           ("FROM ");
        bf.append               (concatWkSchemaNm("TW_SOTI_U D "));
        bf.append           ("WHERE ");
        bf.append               ("D.C_DATA_SAKUSEI_ID = ? ");
        bf.append               ("AND ");
        bf.append               ("D.C_REC_ID = A.C_SETUBI_ID ");
        bf.append           ("UNION ");
        bf.append           ("SELECT ");
        bf.append               ("C_HONKIKI_ID ");
        bf.append           ("FROM ");
        bf.append               (concatWkSchemaNm("TW_SOTI_K E "));
        bf.append           ("WHERE ");
        bf.append               ("E.C_DATA_SAKUSEI_ID = ? ");
        bf.append               ("AND ");
        bf.append               ("E.C_REC_ID = A.C_SETUBI_ID) ");
        bf.append   (") ");
        bf.append   ("AND ");
        bf.append   ("( ");
        // CWK2-0178 MA 追加開始
        bf.append       ("B.A_CENTER_DIV_ID <> NVL(RAWTOHEX(D.C_CENTER_SOTI_ID), RPAD(' ', 32)) ").append("OR ");
        // CWK2-0178 MA 追加終了
        bf.append       ("B.A_FLOOR_CD <> A.C_FLOOR_CD ").append("OR ");
        bf.append       ("B.A_RESBT_CD <> A.C_RESBT_CD ").append("OR ");
        bf.append       ("B.A_XFER_CNM <> A.C_RE_NM1 ").append("OR ");
        bf.append       ("B.A_XFER_KNM IS NOT NULL AND A.C_RE_NM2 IS NULL ").append("OR ");
        bf.append       ("B.A_XFER_KNM IS NULL AND A.C_RE_NM2 IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_XFER_KNM IS NOT NULL AND A.C_RE_NM2 IS NOT NULL AND ");
        bf.append           ("B.A_XFER_KNM <> A.C_RE_NM2) ").append("OR ");
        bf.append       ("B.A_GOKI <> A.C_GOKI ").append("OR ");
        bf.append       ("(B.A_XFERUA_NO <> A.C_REUA OR A.C_REUA IS NULL)").append("OR ");
        bf.append       ("B.A_TAIOUBUNRUI_CD IS NOT NULL AND A.C_TAIOBUNRUI_CD IS NULL ").append("OR ");
        bf.append       ("B.A_TAIOUBUNRUI_CD IS NULL AND A.C_TAIOBUNRUI_CD IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TAIOUBUNRUI_CD IS NOT NULL AND A.C_TAIOBUNRUI_CD IS NOT NULL AND ");
        bf.append           ("B.A_TAIOUBUNRUI_CD <> A.C_TAIOBUNRUI_CD) ").append("OR ");
        bf.append       ("B.A_KIKI_CD <> A.C_KIKI_CD ").append("OR ");
        bf.append       ("B.A_OBLINE_FLG <> A.C_CTALCE ").append("OR ");
        bf.append       ("B.A_SISNKAI_CD <> C.C_SISNKAI_CD ").append("OR ");
        bf.append       ("B.A_SISNJGHB_CD <> C.C_SISNJGHB_CD ").append("OR ");
        bf.append       ("B.A_SISNJGBU_CD <> C.C_SISNJGBU_CD ").append("OR ");
        bf.append       ("B.A_SISNJGSH_CD <> C.C_SISNJGSH_CD ");
        bf.append   (") ");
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
        DataSakuseiBO reqBO = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(++index, reqBO.getDataSaId());
            pstmt.setLong(++index, reqBO.getKansiIraiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setString(++index, reqBO.getDataSatblId());
            // CWK2-0?? 追加行
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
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
 * $Log: EsXferUpdateBeforeReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
