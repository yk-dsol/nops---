package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測対象収容管理のデータをＷＫにロードするビジネスコンポーネントです。</p>
 * <p>[詳 細] 計測対象収容管理テーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwKskSetteiInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKskSetteiInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測対象収容管理データＷＫロード機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TwKskSetteiInsertReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", "TwKskSetteiInsertReDAO");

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
    public TwKskSetteiInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("TW_KSK_SETTEI_KS "));
        bf.append("( ");
        bf.append   ("C_REC_ID, ");
        bf.append   ("C_SOTI_ID, ");
        bf.append   ("C_SYUKEI_KBN_CD, ");
        bf.append   ("C_DATA_SA_ID, ");
        bf.append   ("C_KANSI_IRAI_ID, ");
        bf.append   ("C_DATA_SA_FLG, ");
        bf.append   ("C_SC_CD, ");
        bf.append   ("C_TIMESTAMP, ");
        bf.append   ("C_SITEN_CD, ");
        bf.append   ("C_EIGYO_CD, ");
        bf.append   ("C_KANSI_TMSTAMP, ");
        bf.append   ("C_KNSSOTI_NM1, ");
        bf.append   ("C_KNSGOKI, ");
        bf.append   ("C_KEISOKU_CD, ");
        bf.append   ("C_KNSTANI_CD, ");
        bf.append   ("C_DENRYU_FLG, ");
        bf.append   ("C_KEISOKU_PR, ");
        bf.append   ("C_STBTEKYO_FLG, ");
        bf.append   ("C_UNIT_FLG, ");
        bf.append   ("C_TIKUDENTI_FLG, ");
        bf.append   ("C_TEIKAKU_FLG, ");
        bf.append   ("C_YOSOKU_FLG, ");
        bf.append   ("C_DATA_SAKUSEI_ID) ");   // データ作成要求管理ID
        bf.append("VALUES( ");
        bf.append   ("HEXTORAW(?), ");      // RAW(16)
        bf.append   ("HEXTORAW(?), ");      // RAW(16)
        bf.append   ("?, ");                // NUMBER(1)
        bf.append   ("?, ");                // NUMBER(16)
        bf.append   ("?, ");                // NUMBER(16)
        bf.append   ("?, ");                // NUMBER(1)
        bf.append   ("0, ");
        bf.append   ("SYSDATE, ");          // DATE
        bf.append   ("0, ");                // NUMBER(2)
        bf.append   ("0, ");                // NUMBER(3)
        bf.append   ("SYSDATE, ");          // DATE
        bf.append   ("' ', ");              // VARCHAR2(30)
        bf.append   ("0, ");                // NUMBER(4)
        bf.append   ("0, ");                // NUMBER(5)
        bf.append   ("0, ");                // NUMBER(3)
        bf.append   ("0, ");                // NUMBER(1)
        bf.append   ("0, ");                // NUMBER(3)
        bf.append   ("0, ");                // NUMBER(1)
        bf.append   ("0, ");                // NUMBER(1)
        bf.append   ("0, ");                // NUMBER(1)
        bf.append   ("0, ");                // NUMBER(1)
        bf.append   ("0, ");                // NUMBER(1)
        bf.append   ("?) ");                // NUMBER(16)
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
            MHH.debug("<<RE>> End TwKskSetteiInsertReDAO.rowSize <<RE>>" + row.length);
        }
        try {
            pstmt = conn.prepareStatement(insertSql);

            pstmt.setString(1 , row[i++]);
            pstmt.setString(2 , row[i++]);
            pstmt.setString(3 , row[i++]);
            pstmt.setString(4 , row[i++]);
            pstmt.setString(5 , row[i++]);
            pstmt.setString(6 , row[i++]);
            pstmt.setLong(7 , dataBo.getDataSakuseiId());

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
 * $Log: TwKskSetteiInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
