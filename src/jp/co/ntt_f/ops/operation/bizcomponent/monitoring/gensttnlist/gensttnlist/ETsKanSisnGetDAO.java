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
// CWK2-0225 PT 削除終了
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
// CWK2-0225 PT 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0225 PT 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対象設定用監視設備資産管理会社情報取得永続化クラスです。</p>
 * <p>[詳 細] 対象設定用監視設備資産管理会社Enの設定状況CD取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/6 CWK2-0225 PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 */
// CWK2-0225 PT 修正開始
//public class ETsKanSisnGetDAO implements ISelectDataAccessObject {
//
//    /**
//     * 履歴情報格納変数です。
//     */
//    private static final String rcsid = "$Id: ETsKanSisnGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
//
//    /**
//     * 実行機能名です。
//     */
//    private static final String FUNCTION_NAME = "対象設定用設定状況CD取得処理";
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
//                    DBUtil.createSelHint("", "ETsKanSisnGetDAO");
//
//    /**
//     * 検索用の SQL 文です。
//     */
//    private static final String SELECT_SQL = " select "
//                                              + HINT
//                                              + "     count(A_TS_KAN_SET_SISN_ID)     "
//                                              + " from "
//                                              + "     E_TS_KAN_SET_SISN "
//                                              + " where "
//                                              + "     A_TERM_ID = ? "
//                                              + "     and A_USERKBN_CD = ? "
//                                              + "     and A_SETTEI_CD = " + SetteiCdConstants.ALL;
//
//
//    /**
//     * デバッグログの出力を行うための MessageHandlingHelper です。
//     */
//    private static final MessageHandlingHelper MHH
//        = MessageHandlerUtil.getMessageHandlingHelper(ETsKanSisnGetDAO.class);
//
//    /**
//     * <p>[概 要] コンストラクタです。 </p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     */
//    public ETsKanSisnGetDAO() {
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
//
//        if (MHH.isDebug()) {
//            MHH.debug("ETsKanSisnGetDAO.select Start:");
//        }
//
//        // 引継ぎ検索条件
//        SetteiCdSrchBO srchBO = (SetteiCdSrchBO) bo;
//        String termId = srchBO.getTermId(); // 端末管理ID取得
//        int userKbnCd = srchBO.getUserKbnCd(); // ユーザ区分コード
//
//        PreparedStatement pstmt = null;
//        ResultSet rs = null;
//
//        // 結果格納(返信)用Collection
//        List list = new ArrayList();
//
//        try {
//            if (MHH.isDebug()) {
//                MHH.debug("KEY: " + termId);
//                MHH.debug("KEY: " + userKbnCd);
//            }
//
//            // SQLのプリコンパイル
//            pstmt = conn.prepareStatement(SELECT_SQL);
//
//            // SQLのパラメータ設定
//            pstmt.setString(1, termId);
//            pstmt.setInt(2, userKbnCd);
//
//            // SQL発行
//            rs = pstmt.executeQuery();
//
//            if (MHH.isDebug()) {
//                MHH.debug("executeQuery success:");
//            }
//
//            // 取得結果数分ループ
//            SetteiCdBO resultBO;   // 取得結果格納用BO
//            while (rs.next()) {
//
//                resultBO = new SetteiCdBO();
//                resultBO.setcountSetteiCd(rs.getInt(1));
//                list.add(resultBO);
//
//                if (MHH.isDebug()) {
//                    MHH.debug("set Data: " + resultBO.toString());
//                }
//            }
//
//            if (MHH.isDebug()) {
//                MHH.debug("ETsKanSisnGetDAO.select End:");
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
public class ETsKanSisnGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ETsKanSisnGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対象設定用設定状況CD取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "ETsKanSisnGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "select "
        + HINT
        + " count(A_TS_KAN_SET_SISN_ID) as TS_KAN_SET_SISN_ID " // 対象設定用監視設備資産管理会社ＩＤ
        + " from "
        + " E_TS_KAN_SET_SISN " // 対象設定用監視設備資産管理会社
        + " where "
        + " A_TERM_ID = ? " // 端末管理ＩＤ
        + " and A_USERKBN_CD = ? " // ユーザ区分ＣＤ
        + " and A_SETTEI_CD = " + SetteiCdConstants.ALL; // 設定状況ＣＤ = 6(全表示)

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ETsKanSisnGetDAO(String userId) {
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
        SetteiCdSrchBO paramBO = (SetteiCdSrchBO) bo;
        int index = 0;

        // 端末管理ＩＤ
        ps.setString(++index, paramBO.getTermId());
        // ユーザ区分ＣＤ
        ps.setInt(++index, paramBO.getUserKbnCd());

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
        SetteiCdBO record;
        // 取得結果数分ループ
        while (rs.next()) {
            record = new SetteiCdBO();
            record.setcountSetteiCd(rs.getInt("TS_KAN_SET_SISN_ID"));
            lst.add(record);
        }
        return lst;
    }
}
// CWK2-0225 PT 修正終了

/*
 * $Log: ETsKanSisnGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
