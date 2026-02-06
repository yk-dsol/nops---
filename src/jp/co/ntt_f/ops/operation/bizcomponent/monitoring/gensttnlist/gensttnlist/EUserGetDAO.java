package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.gensttnlist.gensttnlist;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
// CWK2-0225 PT 削除行
//import java.util.Collection;
import java.util.List;
// CWK2-0225 PT 削除行
//import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0225 PT 削除開始
//import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0225 PT 削除終了
// CWK2-0225 PT 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ブロック支店CD取得クラスです。</p>
 * <p>[詳 細] ユーザEnよりブロック支店CDを取得します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/6 CWK2-0225 PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 */
// CWK2-0225 PT 修正開始
//public class EUserGetDAO implements ISelectDataAccessObject {
//
//    /**
//     * 履歴情報格納変数です。
//     */
//    private static final String rcsid = "$Id: EUserGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
//
//    /**
//     * 実行機能名です。
//     */
//    private static final String FUNCTION_NAME = "ブロック支店CD取得処理";
//
//    /**
//     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
//     */
//    private static final String RELEASE_ERROR = "LZ00110";
//
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT =
//                    DBUtil.createSelHint("", "EUserGetDAO");
//
//    /**
//     * 検索用の SQL 文です。
//     */
//    private static final String SELECT_SQL =
//          " select "
//        +       HINT
//        + "     distinct(A_SITEN_CD) "      // ブロック支店CD
//        + " from "
//        + "     E_USER "
//        + " where "
//        + "     A_USERKBN_CD = ? "
//        + "     and A_TERM_ID = ? ";
//
//
//    /**
//     * デバッグログの出力を行うための MessageHandlingHelper です。
//     */
//    private static final MessageHandlingHelper MHH
//        = MessageHandlerUtil.getMessageHandlingHelper(EUserGetDAO.class);
//
//    /**
//     * <p>[概 要] コンストラクタです。 </p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     */
//    public EUserGetDAO() {
//    }
//
//    /**
//     * <p>[概 要] 検索処理を行なうメソッドです。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn コネクション
//     * @param bo ビジネスオブジェクト
//     * @return 検索結果
//     * @throws SQLException SQL異常
//     */
//    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {
//
//        if (MHH.isDebug()) {
//            MHH.debug("EUserGetDAO.select Start:");
//        }
//
//        // 引継ぎ検索条件
//        EUserInfoSrchBO srchBO = (EUserInfoSrchBO) bo;
//        int userKbnCd = srchBO.getUserKbnCd();  // ユーザ区分CD取得
//        String termId = srchBO.getTermId();     // 端末管理ID取得
//
//        PreparedStatement pstmt = null;
//        ResultSet rs = null;
//
//        // 結果格納(返信)用Collection
//        List list = new ArrayList();
//
//        try {
//            if (MHH.isDebug()) {
//                MHH.debug("KEY: " + userKbnCd);
//                MHH.debug("KEY: " + termId);
//            }
//
//            // SQLのプリコンパイル
//            pstmt = conn.prepareStatement(SELECT_SQL);
//
//            // SQLのパラメータ設定
//            pstmt.setInt(1, userKbnCd);
//            pstmt.setString(2, termId);
//
//            // SQL発行
//            rs = pstmt.executeQuery();
//
//            if (MHH.isDebug()) {
//                MHH.debug("executeQuery success:");
//            }
//
//            // 取得結果数分ループ
//            EUserInfoBO resultBO;  //取得結果格納用BO
//            while (rs.next()) {
//
//                resultBO = new EUserInfoBO();
//                resultBO.setSitenCd(rs.getInt(1));
//                list.add(resultBO);
//
//                if (MHH.isDebug()) {
//                    MHH.debug("set Data: " + resultBO.toString());
//                }
//
//            }
//
//            if (MHH.isDebug()) {
//                MHH.debug("EUserGetDAO.select End:");
//            }
//
//            return list;
//
//        } finally {
//            if (rs != null) {
//                try {
//                    rs.close();
//                } catch (SQLException e) {
//                    writeWarningLog(srchBO.getUserId(), e);
//                }
//            }
//            if (pstmt != null) {
//                try {
//                    pstmt.close();
//                } catch (SQLException e) {
//                    writeWarningLog(srchBO.getUserId(), e);
//                }
//            }
//        }
//    }
//
//
//    /**
//     * <p>[概 要] 警告ログを出力します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param userId ユーザーＩＤ
//     * @param e 警告ログの出力原因となった例外
//     */
//    private void writeWarningLog(String userId, Exception e) {
//        WarningLogHelper logHelper = new WarningLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(userId);
//        logHelper.setMessageId(RELEASE_ERROR);
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
//}
public class EUserGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EUserGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ブロック支店CD取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EUserGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
          "select "
        +       HINT
        + "     distinct(A_SITEN_CD) as SITEN_CD"      // ブロック支店CD
        + " from "
        + "     E_USER "                    // ユーザEn
        + " where "
        + "     A_USERKBN_CD = ? "          // ユーザ区分ＣＤ
        + "     and A_TERM_ID = ? ";        // 端末管理ＩＤ

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EUserGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        EUserInfoSrchBO paramBO = (EUserInfoSrchBO) bo;
        int index = 0;

        // ユーザ区分ＣＤ
        ps.setInt(++index, paramBO.getUserKbnCd());
        // 端末管理ＩＤ
        ps.setString(++index, paramBO.getTermId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();
        // 取得結果格納用BO
        EUserInfoBO record;
        // 取得結果数分ループ
        while (rs.next()) {
            record = new EUserInfoBO();
            record.setSitenCd(rs.getInt("SITEN_CD"));
            lst.add(record);
        }
        return lst;
    }
}
// CWK2-0225 PT 修正終了

/*
 * $Log: EUserGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
