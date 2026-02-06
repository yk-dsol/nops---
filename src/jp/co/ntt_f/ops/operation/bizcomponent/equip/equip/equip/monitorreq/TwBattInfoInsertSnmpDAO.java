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
 * <p>[概 要] 蓄電池情報テーブルにデータを追加する永続化クラスです。</p>
 * <p>[詳 細] TW_BATT_INFOテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/01 CWK2-0036S後 対応。</p>
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2007/03/01 中村 哲也 CWK2-0036S後 対応
 */
public final class TwBattInfoInsertSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwBattInfoInsertSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池情報テーブルWK追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwBattInfoInsertSnmpDAO");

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
    public TwBattInfoInsertSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("TW_BATT_INFO_KS "));
        bf.append("( ");
        bf.append   ("C_REC_ID, ");                // レコードID
        bf.append   ("C_TIMESTAMP, ");             // タイムスタンプ
        bf.append   ("C_EIGYO_CD, ");              // 県域支店コード
        bf.append   ("C_SOTI_ID, ");               // 装置ID
        bf.append   ("C_REKKAKEISU, ");            // 劣化係数
        bf.append   ("C_STBSOTI_NM, ");            // 設備系装置名
        bf.append   ("C_STBGOKI, ");               // 設備系号器
        bf.append   ("C_SUK_KBN, ");               // 装置・内訳・構成区分
        bf.append   ("C_SETUBI_ID, ");             // 蓄電池設備ID
        bf.append   ("C_SETUBI_TMSTAMP, ");        // 設備系装置ﾀｲﾑｽﾀﾝﾌﾟ
        bf.append   ("C_KSKREC_ID, ");             // 計測収容管理レコードID
        bf.append   ("C_DATA_SA_ID, ");            // データ作成要求ＩＤ
        bf.append   ("C_KANSI_IRAI_ID, ");         // 監視依頼ＩＤ
        bf.append   ("C_DATA_SA_FLG, ");            // データ作成フラグ
        bf.append   ("C_DATA_SAKUSEI_ID) ");         // データ作成要求管理ID
        bf.append("VALUES( ");
        // CWK2-0036S後 修正開始
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("SYSDATE, ");
        bf.append   ("0, ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("0, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("0, ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("SYSDATE, ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?) ");
        bf.append   (")");
        //bf.append   ("HEXTORAW(?), ");
        //bf.append   ("SYSDATE, ");
        //bf.append   ("0, ");
        //bf.append   ("HEXTORAW(?), ");
        //bf.append   ("0, ");
        //bf.append   ("' ', ");
        //bf.append   ("0, ");
        //bf.append   ("0, ");
        //bf.append   ("HEXTORAW(?), ");
        //bf.append   ("SYSDATE, ");
        //bf.append   ("HEXTORAW(?), ");
        //bf.append   ("TO_NUMBER(?), ");
        //bf.append   ("TO_NUMBER(?), ");
        //bf.append   ("TO_NUMBER(?), ");
        //bf.append   ("TO_NUMBER(?) ");
        //bf.append   (")");
        // CWK2-0036S後 修正終了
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
            // CWK2-0036S後 修正開始
            pstmt.setString(8 , row[i++]);
            pstmt.setString(9, row[i++]);
            pstmt.setLong(10 , dataBo.getDataSakuseiId());
            //pstmt.setLong(8 , dataBo.getDataSakuseiId());
            // CWK2-0036S後 修正終了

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
 * $Log: TwBattInfoInsertSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
