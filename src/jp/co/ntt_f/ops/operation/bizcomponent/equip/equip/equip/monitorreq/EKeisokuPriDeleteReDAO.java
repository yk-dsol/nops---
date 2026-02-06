package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視の計測テーブルを削除するクラスです。</p>
 * <p>[詳 細] ＲＥの監視依頼時、監視の監視装置Enの該当装置で、すでに履歴化されている装置に紐づく
 *            計測端子の削除を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/10 CWK2-0386 対応。</p>
 * <p>        2006/04/13 CWK2-0139 SI4 対応。
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 * @author 2006/04/13 鈴木 加奈 CWK2-0139 SI4 故障対応
 */
public class EKeisokuPriDeleteReDAO extends AbstractSchemaDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EKeisokuPriDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視計測テーブル事前削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "EKeisokuPriDeleteReDAO");

    /**
     * 削除用の SQL 文です。
     */
    private String deleteSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EKeisokuPriDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("DELETE ");
        bf.append(HINT + " ");
        bf.append   (concatKanshiSchemaNm("E_KEISOKU "));
        bf.append("WHERE ");
        bf.append   ("A_SOTI_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("DISTINCT A_SOTI_ID ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_SOTI "));
        bf.append       ("WHERE ");
        bf.append           ("A_XFER_ID = ? ");     // ＲＥＩＤ
        bf.append       ("AND ");
        bf.append           ("A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_OFF + " ");
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("DISTINCT A_SOTI_ID ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_SOTI "));
        bf.append       ("WHERE ");
        // CWK2-0139 SI4 削除開始
//        bf.append           ("A_XFER_ID = ? ");     // ＲＥＩＤ
//        bf.append       ("AND ");
        // CWK2-0139 SI4 削除終了
        bf.append           ("A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")");

        deleteSql = bf.toString();

    }

    /**
     * <p>[概 要] 削除処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 削除件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(deleteSql);

            pstmt.setString(1, reqBo.getDataSatblId());             // データ作成対象ＩＤ
            // CWK2-0139 SI4 削除行
//            pstmt.setString(2, reqBo.getDataSatblId());             // データ作成対象ＩＤ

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
 * $Log: EKeisokuPriDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
