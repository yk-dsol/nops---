package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 上位センタ接続装置情報取得処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/27 CWK2-0048 MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class WkXferInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WkXferInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "上位センタ接続装置情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "WkXferInfoGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public WkXferInfoGetDAO(String newUserId) {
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
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ").append(HINT)
          .append    (" XF.A_CENTER_DIV_ID")
          .append    (", XF.A_XFER_ID")
          .append(" FROM")
          .append    (" E_XFER XF")
          .append    (", E_DATA_SA_EVENT EV")
          .append(" WHERE")
          .append    (" XF.A_XFER_ID = EV.A_XFER_ID")
          .append    (" AND")
          .append    (" XF.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON)
          .append    (" AND")
          .append    (" EV.A_DATA_SAKUSEI_ID = ?")
          .append    (" AND")
          .append    (" EV.A_XFER_ID IS NOT NULL");
        return sb.toString();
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
        DataSakuseiBO param = (DataSakuseiBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
        psWrap.setLong(1, param.getDataSakuseiId());
        return null;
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
        WkXferInfoBO resBo = new WkXferInfoBO();

        while (rs.next()) {
            String[] wkXferInfo = new String[2];
            wkXferInfo[0] = rs.getString("A_CENTER_DIV_ID");
            wkXferInfo[1] = rs.getString("A_XFER_ID");
            ret.add(wkXferInfo);
        }
        resBo.setWkXferInfoList(ret);
        return ret;
    }

}

/*
 * $Log: WkXferInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */