package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置En.資産管理会社と資産管理会社En.業拡用組織フラグを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/3/7 CW22-0137SI 追加
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/3/7 大久保彰  初版
 */
public final class MdatSisnkaiSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MdatSisnkaiSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "資産管理CD・業拡フラグ情報検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("INDEX(E_SOTI E_SOTI_N1)"
                + "INDEX(E_SISNKAI E_SISNKAI_N1)", "MdatSisnkaiSrchDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        = "SELECT " + HINT
        +       " E_SOTI.A_SISNKAI_CD,"                          // 資産管理会社CD
        +       " E_SISNKAI.A_GYK_FLG"                           // 業拡組織用フラグ
        +  " FROM E_SOTI, "                                      // 監視装置E
        +  "      E_SISNKAI "                                    // 資産管理会社E
        + " WHERE E_SOTI.A_SOTI_ID = ?"                          // パラメータ1: 装置ID
        +   " AND E_SOTI.A_BILL_ID = ?"                          // パラメータ2: ビルID
        +   " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON     // パラメータ2: 現用フラグ
        +   " AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD"  // 監視装置En.資産管理CD=資産管理En.資産管理CD
        +   " AND E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON; // 現用フラグ=1

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MdatSisnkaiSrchDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MdatSisnkaiSrchDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        MdatSisnkaiSrchBO mdatTrblRqetSrchKeyBO = (MdatSisnkaiSrchBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, mdatTrblRqetSrchKeyBO.getSotiId());
        psWrap.setString(2, mdatTrblRqetSrchKeyBO.getBillId());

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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();

        while (rsWrap.next()) {

            MdatSisnkaiSrchBO mdatTrblRqetSrchBO = new MdatSisnkaiSrchBO();

            // 資産管理会社CD
            mdatTrblRqetSrchBO.setSisnkaiCD(rsWrap.getIntNull("A_SISNKAI_CD"));
            // 業拡組織フラグ
            mdatTrblRqetSrchBO.setGykFlg(rsWrap.getIntNull("A_GYK_FLG"));

            ret.add(mdatTrblRqetSrchBO);
        }

        return ret;
    }

}

