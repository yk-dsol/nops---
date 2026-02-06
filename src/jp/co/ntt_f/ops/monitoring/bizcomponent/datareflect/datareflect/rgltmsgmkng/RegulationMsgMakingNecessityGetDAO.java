package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 業務規制電文生成要否取得処理です。</p>
 * <p>[詳 細] データ反映イベントテーブルを検索し、業務規制電文生成要否を判定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/07/27 CWK2-0048 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西田 淳
 * @author 2006/07/27 野崎 啓史 CWK2-0048 MA 故障対応
 */
public class RegulationMsgMakingNecessityGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegulationMsgMakingNecessityGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業務規制電文生成要否取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "RegulationMsgMakingNecessityGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SQL =
          "SELECT " + HINT + " COUNT(A_DATA_SAKUSEI_ID) A_DATA_SAKUSEI_ID_COUNT"
        + "  FROM E_DATA_SA_EVENT A "
        + " WHERE A.A_DATA_SAKUSEI_ID = ? "
        // CWK2-0048MA 追加開始
        + "   AND A.A_DATA_SATBL_ID = ?"
        // CWK2-0048MA 追加終了
        + "   AND A.A_DATA_SAKBN_CD IN ("
            + DataSakbnCdConstants.ADD_CENTERCONNECTEQUIP + ", "
            + DataSakbnCdConstants.DEL_CENTERCONNECTEQUIP + ", "
            + DataSakbnCdConstants.ADD_INFOTRANSEQUIP + ", "
            + DataSakbnCdConstants.DEL_INFOTRANSEQUIP + ") "
        + "";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegulationMsgMakingNecessityGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public RegulationMsgMakingNecessityGetDAO(String newUserId) {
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
        return SQL;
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
            PreparedStatement ps, IBusinessObject bo) throws SQLException {
        DataSakuseiBO param = (DataSakuseiBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
        psWrap.setLong(1, param.getDataSakuseiId());    // 1) データ作成要求管理ID
        // CWK2-0048MA 追加開始
        psWrap.setString(2, param.getDataSatblId());    // 2) データ作成対象ID
        // CWK2-0048MA 追加終了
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
        List ret = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        while (rsWrap.next()) {
            ret.add(rsWrap.getIntegerClass("A_DATA_SAKUSEI_ID_COUNT"));
        }
        return ret;
    }

}

/*
 * $Log: RegulationMsgMakingNecessityGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
