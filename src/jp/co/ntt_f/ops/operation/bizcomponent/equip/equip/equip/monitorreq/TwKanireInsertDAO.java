package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;

/**
 * <p>[概 要] 簡易ＲＥテーブルにデータを追加する永続化クラスです。</p>
 * <p>[詳 細] TW_KANIREテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwKanireInsertDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKanireInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥテーブルデータ追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwKanireInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public TwKanireInsertDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("TW_KANIRE "));
        bf.append("( ");
        bf.append   ("C_REC_ID, ");                  // レコードID
        bf.append   ("C_TIMESTAMP, ");               // タイムスタンプ
        bf.append   ("C_DELETE_FLG, ");              // 削除済フラグ
        bf.append   ("C_EIGYO_CD, ");                // 県域支店コード
        bf.append   ("C_BILL_ID, ");                 // ビルID
        bf.append   ("C_FLOOR_CD, ");                // フロアコード
        bf.append   ("C_KANRE_NM1, ");               // 簡易RE名称（共有）
        bf.append   ("C_KANRE_NM2, ");               // 簡易RE名称（個別）
        bf.append   ("C_GOKI, ");                    // 号器
        bf.append   ("C_IP_ADDRESS, ");              // IPアドレス
        bf.append   ("C_SETUBI_ID, ");               // 設備ID
        bf.append   ("C_KIKI_CD, ");                 // 機器品名コード
        bf.append   ("C_TUTI_FLG, ");                // 通知対象フラグ
        bf.append   ("C_REGIST_FLG, ");              // 登録済フラグ
        bf.append   ("C_INSERT_UID, ");              // 登録ユーザＩＤ
        bf.append   ("C_INSERT_DT, ");               // 登録日時
        bf.append   ("C_UPDATE_UID, ");              // 更新ユーザＩＤ
        bf.append   ("C_UPDATE_DT, ");               // 更新日時
        bf.append   ("C_DATA_SA_ID, ");              // データ作成要求ＩＤ
        bf.append   ("C_KANSI_IRAI_ID, ");           // 監視依頼ＩＤ
        bf.append   ("C_DATA_SA_FLG, ");             // データ作成フラグ
        bf.append   ("C_DATA_SAKUSEI_ID ");          // データ作成要求管理ID
        bf.append(")VALUES( ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("TO_DATE(? ,'" + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("?, ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("?, ");
        bf.append   ("TO_DATE(? ,'YYYY-MM-DD'), ");
        bf.append   ("?, ");
        bf.append   ("TO_DATE(? ,'YYYY-MM-DD'), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?) ");
        bf.append(") ");
        insertSql = bf.toString();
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

        TwKanireBO kanireBo = (TwKanireBO)bo;
        try {
            pstmt = conn.prepareStatement(insertSql);

            pstmt.setString(1 , kanireBo.getRecId());               // レコードID
            pstmt.setString(2 , kanireBo.getTimestamp());           // タイムスタンプ
            pstmt.setString(3 , kanireBo.getDeleteFlg());           // 削除済フラグ
            pstmt.setString(4 , kanireBo.getEigyoCd());             // 県域支店コード
            pstmt.setString(5 , kanireBo.getBillId());              // ビルID
            pstmt.setString(6 , kanireBo.getFloorCd());             // フロアコード
            pstmt.setString(7 , kanireBo.getKanreNm1());            // 簡易RE名称（共有）
            pstmt.setString(8 , kanireBo.getKanreNm2());            // 簡易RE名称（個別）
            pstmt.setString(9 , kanireBo.getGoki());                // 号器
            pstmt.setString(10, kanireBo.getIpAddress());           // IPアドレス
            pstmt.setString(11, kanireBo.getSetubiId());            // 設備ID
            pstmt.setString(12, kanireBo.getKikiCd());              // 機器品名コード
            pstmt.setString(13, kanireBo.getTutiFlg());             // 通知対象フラグ
            pstmt.setString(14, kanireBo.getRegistFlg());           // 登録済フラグ
            pstmt.setString(15, kanireBo.getInsertUid());           // 登録ユーザＩＤ
            pstmt.setString(16, kanireBo.getInsertDt());            // 登録日時
            pstmt.setString(17, kanireBo.getUpdateUid());           // 更新ユーザＩＤ
            pstmt.setString(18, kanireBo.getUpdateDt());            // 更新日時
            pstmt.setLong(19, kanireBo.getDataSaId());            // データ作成要求ＩＤ
            pstmt.setLong(20, kanireBo.getKansiIraiId());         // 監視依頼ＩＤ
            pstmt.setLong(21, kanireBo.getDataSaFlg());           // データ作成フラグ
            pstmt.setLong(22, kanireBo.getDataSakuseiId());       // データ作成要求管理ID

            // 追加処理実行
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
 * $Log: TwKanireInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
