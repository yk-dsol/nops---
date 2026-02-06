package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測対象収容管理テーブルにデータを追加する永続化クラスです。</p>
 * <p>[詳 細] TW_KSK_SETTEIテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwKskSetteiInsertSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKskSetteiInsertSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測対象収容管理テーブルWK追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwKskSetteiInsertSnmpDAO");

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
    public TwKskSetteiInsertSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("TW_KSK_SETTEI_KS "));
        bf.append("( ");
        bf.append   ("C_REC_ID, ");                 // レコードID
        bf.append   ("C_TIMESTAMP, ");              // タイムスタンプ
        bf.append   ("C_SITEN_CD, ");               // ブロック支店コード
        bf.append   ("C_EIGYO_CD, ");               // 県域支店コード
        bf.append   ("C_SC_CD, ");                  // サービスセンタコード
        bf.append   ("C_BILL_ID, ");                // ビルID
        bf.append   ("C_SOTI_ID, ");                // 監視設備ID
        bf.append   ("C_KANSI_TMSTAMP, ");          // 監視設備ﾀｲﾑｽﾀﾝﾌﾟ
        bf.append   ("C_KNSSOTI_NM1, ");            // 監視設備名（共有）
        bf.append   ("C_KNSGOKI, ");                // 監視号器
        bf.append   ("C_KEISOKU_CD, ");             // 計測内容ｺｰﾄﾞ
        bf.append   ("C_KNSTANI_CD, ");             // 監視設備計測単位コード
        bf.append   ("C_DENRYU_FLG, ");             // 電流値フラグ
        bf.append   ("C_KEISOKU_PR, ");             // 計測内容プライオリティ
        bf.append   ("C_STBTEKYO_FLG, ");           // 設備撤去フラグ
        bf.append   ("C_UNIT_FLG, ");               // ユニット管理フラグ
        bf.append   ("C_TIKUDENTI_FLG, ");          // 蓄電池管理フラグ
        bf.append   ("C_SYUKEI_KBN_CD, ");          // 集計区分コード
        bf.append   ("C_TEIKAKU_FLG, ");            // 定格容量フラグ
        bf.append   ("C_YOSOKU_FLG, ");             // 予測値フラグ
        bf.append   ("C_DATA_SA_ID, ");             // データ作成要求ＩＤ
        bf.append   ("C_KANSI_IRAI_ID, ");          // 監視依頼ＩＤ
        bf.append   ("C_DATA_SA_FLG, ");            // データ作成フラグ
        bf.append   ("C_DATA_SAKUSEI_ID) ");         // データ作成要求管理ID
        bf.append("VALUES( ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("SYSDATE, ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("SYSDATE, ");
        bf.append   ("' ', ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?) ");
        bf.append   (") ");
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
        int i = 0;

        TwDataSakuseiBO dataBo = (TwDataSakuseiBO)bo;
        String[] row = dataBo.getCsvRowData();

        try {
            pstmt = conn.prepareStatement(insertSql);

            pstmt.setString(1 , row[i++]);
            pstmt.setString(2 , row[i++]);
            pstmt.setString(3 , row[i++]);
            pstmt.setString(4 , row[i++]);
            pstmt.setString(5 , row[i++]);
            pstmt.setString(6 , row[i++]);
            pstmt.setString(7 , row[i++]);
            pstmt.setLong(8 , dataBo.getDataSakuseiId());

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
 * $Log: TwKskSetteiInsertSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
