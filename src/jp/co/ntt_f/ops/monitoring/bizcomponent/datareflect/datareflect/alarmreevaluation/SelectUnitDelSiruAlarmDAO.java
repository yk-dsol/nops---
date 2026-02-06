package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置ユニット削除に関連するＳＩＲＵ警報検索です。</p>
 * <p>[詳 細] 削除された情報転送装置ユニットに紐づく情報転送装置が紐づいている
 *            ＳＩＲＵにＭＪ、ＭＮ警報が発生しているかを検索し、
 *            警報が存在していた場合ＳＩＲＵが設置されている
 *            ビルのビルＩＤを取得する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/18 v3_1-43 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/18 井堀 亮佑 初版
 */
public class SelectUnitDelSiruAlarmDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SelectUnitDelSiruAlarmDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SelectUnitDelSiruAlarmDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "情報転送装置ユニット削除ＳＩＲＵ警報検索";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("LEADING(UNIT) "
                + "INDEX(KANNI E_KANNI_SYUU_N2) INDEX(UNIT E_XFERUNIT_N1) INDEX(KEIHO E_KEIHO_N2) USE_NL(KANNI KEIHO)",
                "SelectUnitDelSiruAlarmDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
                    "SELECT "
                    + HINT
                        + " KANNI.A_BILL_ID "
                    + " FROM "
                        + " E_KANNI_SYUU KANNI, "
                        + " E_XFERUNIT UNIT, "
                        + " E_KEIHO KEIHO "
                    + " WHERE "
                        + " UNIT.A_XFERUNIT_ID = ? "
                        + " AND UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                        + " AND KANNI.A_XFER_ID = UNIT.A_XFER_ID "
                        + " AND KEIHO.A_SOTI_ID = KANNI.A_KANNIRE_ID "
                        + " AND KEIHO.A_KEIHOUSBT_CD IN ("
                            + KeihouSbtCdConstants.MJ + ","
                            + KeihouSbtCdConstants.MN + ") ";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SelectUnitDelSiruAlarmDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    public String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        UdgenAlarmGetBO paramBo = (UdgenAlarmGetBO) bo;
        // 装置ID
        ps.setString(1, paramBo.getSotiId());
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();
        while (rs.next()) {
            UdgenAlarmGetBO row = new UdgenAlarmGetBO();
            // ビルID
            row.setBilId(rs.getString("A_BILL_ID"));
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: SelectUnitDelSiruAlarmDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
