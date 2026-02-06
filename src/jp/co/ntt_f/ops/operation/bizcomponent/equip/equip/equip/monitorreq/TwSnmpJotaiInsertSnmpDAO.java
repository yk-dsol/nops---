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
 * <p>[概 要] ＳＮＭＰ状態テーブルにデータを追加する永続化クラスです。</p>
 * <p>[詳 細] TW_SNMP_JOTAIテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwSnmpJotaiInsertSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwSnmpJotaiInsertSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ状態テーブルWK追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwSnmpJotaiInsertSnmpDAO");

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
    public TwSnmpJotaiInsertSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("TW_SNMP_JOTAI "));
        bf.append("( ");
        bf.append   ("C_REC_ID, ");                   // レコードID
        bf.append   ("C_SNMP_MNG_ID, ");              // SNMP-MIB管理レコードＩＤ
        bf.append   ("C_OID, ");                      // オブジェクトＩＤ
        bf.append   ("C_OID_NM_E, ");                 // オブジェクト名称（英名）
        bf.append   ("C_OID_NM_J, ");                 // オブジェクト名称（和名）
        bf.append   ("C_KIJI, ");                     // 記事
        bf.append   ("C_DELETE, ");                   // 削除フラグ
        bf.append   ("C_TIMESTAMP, ");                // 更新日時
        bf.append   ("C_DATA_SA_ID, ");               // データ作成要求ＩＤ
        bf.append   ("C_KANSI_IRAI_ID, ");            // 監視依頼ＩＤ
        bf.append   ("C_DATA_SA_FLG, ");            // データ作成フラグ
        bf.append   ("C_DATA_SAKUSEI_ID) ");         // データ作成要求管理ID
        bf.append("VALUES( ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_DATE(? ,'" + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), ");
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
            pstmt.setString(8 , row[i++]);
            pstmt.setString(9 , row[i++]);
            pstmt.setString(10 , row[i++]);
            pstmt.setString(11 , row[i++]);
            pstmt.setLong(12 , dataBo.getDataSakuseiId());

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
 * $Log: TwSnmpJotaiInsertSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
