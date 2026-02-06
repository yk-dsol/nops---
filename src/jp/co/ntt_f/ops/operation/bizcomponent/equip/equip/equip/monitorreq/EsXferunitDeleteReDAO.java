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
 * <p>[概 要] 情報転送装置ユニットに削除（履歴）分を登録するクラスです。</p>
 * <p>[詳 細] ES_XFERUNITテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsXferunitDeleteReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsXferunitDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置ユニット削除履歴分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsXferunitDeleteReDAO");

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
    public EsXferunitDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_XFERUNIT "));
        bf.append("( ");
        bf.append   ("A_XFERUNIT_RID, ");          // 情報転送装置ユニット履歴ＩＤ
        bf.append   ("A_CENTER_DIV_ID, ");         // センタ接続装置ＩＤ
        bf.append   ("A_XFER_ID, ");               // 情報転送装置ＩＤ
        bf.append   ("A_XFERUNIT_ID, ");           // 情報転送装置ユニットＩＤ
        bf.append   ("A_BILL_ID, ");               // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");              // 設置フロアＣＤ
        bf.append   ("A_XFERUNIT_CNM, ");          // 情報転送装置ユニット名称（共様）
        bf.append   ("A_XFERUNIT_KNM, ");          // 情報転送装置ユニット名称（個別）
        bf.append   ("A_GOKI, ");                  // 号器
        bf.append   ("A_XFERUNIT_SBT, ");          // 情報転送装置ユニット種別
        bf.append   ("A_TAIOUBUNRUI_CD, ");        // 対応分類ＣＤ
        bf.append   ("A_HOST_NM, ");               // ホスト名称
        bf.append   ("A_KIKI_CD, ");               // 機器品名ＣＤ
        bf.append   ("A_SISNKAI_CD, ");            // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");           // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");           // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");           // 資産管理事業所ＣＤ
        bf.append   ("A_SETUBI_ID, ");             // 設備ＩＤ
        bf.append   ("A_GENYOU_FLG, ");            // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");          // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");           // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");        // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");         // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");         // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");            // データ作成要求ID
        bf.append   ("A_KANSI_IRAI_ID, ");         // 監視依頼ID
        bf.append   ("A_DATA_SA_FLG, ");           // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID ) ");      // データ作成要求管理ID
        bf.append("SELECT ");
        bf.append   ("A_XFERUNIT_RID, ");          // 情報転送装置ユニット履歴ＩＤ
        bf.append   ("A_CENTER_DIV_ID, ");         // センタ接続装置ＩＤ
        bf.append   ("A_XFER_ID, ");               // 情報転送装置ＩＤ
        bf.append   ("A_XFERUNIT_ID, ");           // 情報転送装置ユニットＩＤ
        bf.append   ("A_BILL_ID , ");              // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");              // 設置フロアＣＤ
        bf.append   ("A_XFERUNIT_CNM, ");          // 情報転送装置ユニット名称（共有）
        bf.append   ("A_XFERUNIT_KNM, ");          // 情報転送装置ユニット名称（個別）
        bf.append   ("A_GOKI, ");                  // 号器
        bf.append   ("A_XFERUNIT_SBT , ");         // 情報転送装置ユニット種別
        bf.append   ("A_TAIOUBUNRUI_CD, ");        // 対応分類ＣＤ
        bf.append   ("A_HOST_NM, ");               // ホスト名称
        bf.append   ("A_KIKI_CD , ");              // 機器品名ＣＤ
        bf.append   ("A_SISNKAI_CD, ");            // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");           // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");           // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");           // 資産管理事業所ＣＤ
        bf.append   ("A_SETUBI_ID, ");             // 設備ＩＤ
        bf.append   ("A_GENYOU_FLG, ");            // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");          // 有効開始日時
        bf.append   ("A_YUKO_END_DT , ");          // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");        // データ作成日時
        bf.append   ("SYSDATE, ");                 // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', ");    // レコード更新者
        bf.append   ("?, ");                       // データ作成要求ID
        bf.append   ("?, ");                       // 監視依頼ID
        bf.append   (DataSaFlgConstants.BEFORE_UPDATE).append(", ");
        bf.append   ("? ");     // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_XFERUNIT "));
        bf.append("WHERE ");
        bf.append   ("A_XFERUNIT_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("A_XFERUNIT_ID ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_XFERUNIT "));
        bf.append       ("WHERE ");
        bf.append           ("A_XFER_ID = ? ");
        bf.append           ("AND ");
        bf.append           ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("RAWTOHEX(C_REC_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_IFUNIT "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");
        bf.append           ("AND ");
        bf.append           ("C_RE_ID = HEXTORAW(?) ");
        bf.append   (") ");
        bf.append   ("AND ");
        bf.append   ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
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
            pstmt.setString(++index, reqBO.getDataSatblId());
            pstmt.setLong(++index, reqBO.getDataSakuseiId());
            pstmt.setString(++index, reqBO.getDataSatblId());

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
 * $Log: EsXferunitDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
