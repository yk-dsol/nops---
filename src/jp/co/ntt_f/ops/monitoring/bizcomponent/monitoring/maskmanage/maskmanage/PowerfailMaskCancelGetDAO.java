package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.TidenMskFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 該当ビルの停電解除警報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/03/06 CW22-0075SI 新規 </p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/03/06 小西仁志 初版
 */
final class PowerfailMaskCancelGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskCancelGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "該当ビルの停電解除警報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "PowerfailMaskCancelGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMaskCancelGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailMaskCancelGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        final int flagMask = TidenMskFlgConstants.FLG_RELEASE;  // 停電マスクフラグ = "解除"

        StringBuffer selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(" A_KEIHO_ID");         //  警報ID
        selectSQL.append(" FROM E_KEIHO");
        selectSQL.append(" WHERE E_KEIHO.A_BILL_ID = ?"); //1 ビルＩＤ
        selectSQL.append(" AND E_KEIHO.A_TIDENMSK_FLG = ").append(flagMask);   // "解除"

        return selectSQL.toString();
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

        //受け取るのはタイムアウト判定情報です。
        PowerfailStatBO param = (PowerfailStatBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getBillId());           // 1 ビルID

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

        List list = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        while (rsWrap.next()) {
            UdgenAlarmInfoBO row = new UdgenAlarmInfoBO();

            row.setGenId(rsWrap.getLongNull("A_KEIHO_ID"));                //  1 警報ID

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: PowerfailMaskCancelGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.1  2007/03/09 11:19:45  h-konishi
 * CW22-0075SI修正
 *
 */
