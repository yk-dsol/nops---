package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分のセンタ接続装置テーブルに追加分（ＲＥ）を登録するクラスです。</p>
 * <p>[詳 細] ES_CENTERDIV_REテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsCenterDivInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsCenterDivInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置テーブル追加分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsCenterDivInsertReDAO");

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
    public EsCenterDivInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_CENTER_DIV "));
        bf.append("( ");
        bf.append   ("A_CENTER_DIV_RID, ");         // センタ接続装置履歴ＩＤ
        bf.append   ("A_CENTER_DIV_ID, ");          // センタ接続装置ＩＤ
        bf.append   ("A_RESBT_CD, ");               // ＲＥ種別ＣＤ
        bf.append   ("A_BILL_ID, ");                // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");               // 設置フロアＣＤ
        bf.append   ("A_CENTER_DIV_C_NM, ");        // センタ接続装置名称（共有）
        bf.append   ("A_CENTER_DIV_K_NM, ");        // センタ接続装置名称（個別）
        bf.append   ("A_GOKI, ");                   // 号器
        bf.append   ("A_TAIOUBUNRUI_CD, ");         // 対応分類ＣＤ
        bf.append   ("A_KIKI_CD, ");                // 機器品名ＣＤ
        bf.append   ("A_SISNKAI_CD, ");             // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");            // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");            // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");            // 資産管理事業所ＣＤ
        bf.append   ("A_IP_ADDRESS, ");             // ＩＰアドレス
        bf.append   ("A_SETUBI_ID, ");              // 設備ＩＤ
        bf.append   ("A_GENYOU_FLG, ");             // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");           // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");            // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");         // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");          // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");          // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");             // データ作成要求ID
        bf.append   ("A_KANSI_IRAI_ID, ");          // 監視依頼ID
        bf.append   ("A_DATA_SA_FLG, ");            // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID ) ");       // データ作成要求管理ID
        bf.append("VALUES ( ");
        bf.append   ("?, ");           // センタ接続装置履歴ＩＤ
        bf.append   ("?, ");           // センタ接続装置ＩＤ
        bf.append   ("?, ");           // ＲＥ種別ＣＤ
        bf.append   ("?, ");           // ビルＩＤ
        bf.append   ("?, ");           // 設置フロアＣＤ
        bf.append   ("?, ");           // センタ接続装置名称（共有）
        bf.append   ("?, ");           // センタ接続装置名称（個別）
        bf.append   ("?, ");           // 号器
        bf.append   ("?, ");           // 対応分類ＣＤ
        bf.append   ("?, ");           // 機器品名ＣＤ
        bf.append   ("?, ");           // 資産管理会社ＣＤ
        bf.append   ("?, ");           // 資産管理事業本部ＣＤ
        bf.append   ("?, ");           // 資産管理事業部ＣＤ
        bf.append   ("?, ");           // 資産管理事業所ＣＤ
        bf.append   ("?, ");           // ＩＰアドレス
        bf.append   ("?, ");           // 設備ＩＤ
        bf.append   ("?, ");           // 現用フラグ
        bf.append   ("?, ");           // 有効開始日時
        bf.append   ("?, ");           // 有効終了日時
        bf.append   ("?, ");           // データ作成日時
        bf.append   ("?, ");           // レコード更新日時
        bf.append   ("?, ");           // レコード更新者
        bf.append   ("?, ");           // データ作成要求ID
        bf.append   ("?, ");           // 監視依頼ID
        bf.append   ("?, ");           // データ作成フラグ
        bf.append   ("?) ");           // データ作成要求管理ID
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

        EsCenterDivBO reqBO = (EsCenterDivBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setBigDecimal(++index, reqBO.getCenterDivRid());                  // センタ接続装置履歴ＩＤ
            pstmt.setString(++index, reqBO.getCenterDivId());                       // センタ接続装置ＩＤ
            pstmt.setBigDecimal(++index, reqBO.getResbtCd());                       // ＲＥ種別ＣＤ
            pstmt.setString(++index, reqBO.getBillId());                            // ビルＩＤ
            pstmt.setBigDecimal(++index, reqBO.getFloorCd());                       // 設置フロアＣＤ
            pstmt.setString(++index, reqBO.getCenterDivCNm());                      // センタ接続装置名称（共有）
            pstmt.setString(++index, reqBO.getCenterDivKNm());                      // センタ接続装置名称（個別）
            pstmt.setBigDecimal(++index, reqBO.getGoki());                          // 号器
            pstmt.setBigDecimal(++index, reqBO.getTaioubunruiCd());                 // 対応分類ＣＤ
            pstmt.setBigDecimal(++index, reqBO.getKikiCd());                       // 機器品名ＣＤ
            pstmt.setBigDecimal(++index, reqBO.getSisnkaiCd());                    // 資産管理会社ＣＤ
            pstmt.setBigDecimal(++index, reqBO.getSisnjghbCd());                   // 資産管理事業本部ＣＤ
            pstmt.setBigDecimal(++index, reqBO.getSisnjgbuCd());                   // 資産管理事業部ＣＤ
            pstmt.setBigDecimal(++index, reqBO.getSisnjgshCd());                   // 資産管理事業所ＣＤ
            pstmt.setString(++index, reqBO.getIpAddress());                        // ＩＰアドレス
            pstmt.setString(++index, reqBO.getSetubiId());                         // 設備ＩＤ
            pstmt.setBigDecimal(++index, reqBO.getGenyouFlg());                    // 現用フラグ
            pstmt.setTimestamp(++index, (Timestamp) reqBO.getYukoFromDt());        // 有効開始日時
            pstmt.setTimestamp(++index, (Timestamp) reqBO.getYukoEndDt());         // 有効終了日時
            pstmt.setTimestamp(++index, (Timestamp) reqBO.getDataTimestanp());     // データ作成日時
            pstmt.setTimestamp(++index, (Timestamp) reqBO.getRecTimestamp());      // レコード更新日時
            pstmt.setString(++index, reqBO.getRecUpdateId());                      // レコード更新者
            pstmt.setLong(++index, reqBO.getDataSaId());                     // データ作成要求ID
            pstmt.setLong(++index, reqBO.getKansiIraiId());                  // 監視依頼ID
            pstmt.setInt(++index, reqBO.getDataSaFlg());                    // データ作成フラグ
            pstmt.setLong(++index , reqBO.getDataSakuseiId());                    // データ作成要求管理ID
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
 * $Log: EsCenterDivInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
