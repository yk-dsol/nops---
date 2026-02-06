package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＲＥの設備管理のデータをＷＫにロードするビジネスコンポーネントです。</p>
 * <p>[詳 細] ＲＥテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwReInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwReInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥ設備管理データＷＫロード機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TwReInsertReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", "TwReInsertReDAO");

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
    public TwReInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("TW_RE "));
        bf.append("( ");
        bf.append   ("C_REC_ID, ");           // レコードID
        bf.append   ("C_TIMESTAMP, ");        // タイムスタンプ
        bf.append   ("C_DELETE_FLG, ");       // 削除済フラグ
        bf.append   ("C_EIGYO_CD, ");         // 県域支店コード
        bf.append   ("C_BILL_ID, ");          // ビルID
        bf.append   ("C_FLOOR_CD, ");         // フロアコード
        bf.append   ("C_RESBT_CD, ");         // RE種別コード
        bf.append   ("C_RE_NM1, ");           // RE名称（共有）
        bf.append   ("C_RE_NM2, ");           // RE名称（個別）
        bf.append   ("C_GOKI, ");             // 号器
        bf.append   ("C_REUA, ");             // REUA
        bf.append   ("C_CHANNEL_NO, ");       // 物理チャネル番号
        bf.append   ("C_IP_ADDRESS, ");       // IPアドレス
        bf.append   ("C_TAIOBUNRUI_CD, ");    // 対応分類コード
        bf.append   ("C_SETUBI_ID, ");        // 設備ID
        bf.append   ("C_KIKI_CD, ");          // 機器品名コード
        bf.append   ("C_CTALCE, ");           // CTALCE接続
        bf.append   ("C_STATUS, ");           // データ転送ステータス
        bf.append   ("C_TUTI_FLG, ");         // 通知対象フラグ
        bf.append   ("C_REGIST_FLG, ");       // 登録済フラグ
        bf.append   ("C_ADJUST_FLG, ");       // 整合性フラグ
        bf.append   ("C_KOKAI_FLG, ");        // 更改フラグ
        bf.append   ("C_INSERT_UID, ");       // 登録ユーザＩＤ
        bf.append   ("C_INSERT_DT, ");        // 登録日時
        bf.append   ("C_UPDATE_UID, ");       // 更新ユーザＩＤ
        bf.append   ("C_UPDATE_DT, ");        // 更新日時
        bf.append   ("C_DATA_SA_ID, ");       // データ作成要求ＩＤ
        bf.append   ("C_KANSI_IRAI_ID, ");    // 監視依頼ＩＤ
        bf.append   ("C_DATA_SA_FLG, ");      // データ作成フラグ
        bf.append   ("C_DATA_SAKUSEI_ID)");   // データ作成要求管理ID
        bf.append("VALUES( ");
        bf.append   ("HEXTORAW(?), ");                 // RAW(16)
        bf.append   ("TO_DATE(? ,'" + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), "); // DATE
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(1)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(3)
        bf.append   ("HEXTORAW(?), ");                 // RAW(16)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(3)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(2)
        bf.append   ("?, ");                           // VARCHAR2(30)
        bf.append   ("?, ");                           // VARCHAR2(30)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(4)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(2)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(2)
        bf.append   ("?, ");                           // VARCHAR2(39)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(3)
        bf.append   ("HEXTORAW(?), ");                 // RAW(16)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(10)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(1)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(2)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(1)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(1)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(1)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(1)
        bf.append   ("?, ");                           // VARCHAR2(15)
        bf.append   ("TO_DATE(? ,'YYYY-MM-DD'), ");    // DATE
        bf.append   ("?, ");                           // VARCHAR2(15)
        bf.append   ("TO_DATE(? ,'YYYY-MM-DD'), ");    // DATE
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(16)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(16)
        bf.append   ("TO_NUMBER(?), ");                // NUMBER(1)
        bf.append   ("? ");                            // NUMBER(16)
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
        if (MHH.isDebug()) {
            MHH.debug("<<RE>> End TwReInsertReDAO.rowSize <<RE>>" + row.length);
        }
        try {
            pstmt = conn.prepareStatement(insertSql);

            pstmt.setString(1 , row[i++]);
            pstmt.setString(2 , row[i++]);
            pstmt.setString(3 , row[i++]);
            pstmt.setString(4 , row[i++]);
            pstmt.setString(5 , row[i++]);
            pstmt.setString(6 , row[i++]);
            pstmt.setString(7 , row[i++]);
            pstmt.setString(8 , row[i++]);
            pstmt.setString(9 , row[i++]);
            pstmt.setString(10, row[i++]);
            pstmt.setString(11, row[i++]);
            pstmt.setString(12, row[i++]);
            pstmt.setString(13, row[i++]);
            pstmt.setString(14, row[i++]);
            pstmt.setString(15, row[i++]);
            pstmt.setString(16, row[i++]);
            pstmt.setString(17, row[i++]);
            pstmt.setString(18, row[i++]);
            pstmt.setString(19, row[i++]);
            pstmt.setString(20, row[i++]);
            pstmt.setString(21, row[i++]);
            pstmt.setString(22, row[i++]);
            pstmt.setString(23, row[i++]);
            pstmt.setString(24, row[i++]);
            pstmt.setString(25, row[i++]);
            pstmt.setString(26, row[i++]);
            pstmt.setString(27, row[i++]);
            pstmt.setString(28, row[i++]);
            pstmt.setString(29, row[i++]);
            pstmt.setLong(30, dataBo.getDataSakuseiId());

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
 * $Log: TwReInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
