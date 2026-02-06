package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 発生中関連警報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 */
public class UdgenRelatedAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: UdgenRelatedAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(UdgenRelatedAlarmGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "発生中関連警報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "UdgenRelatedAlarmGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
                      "SELECT "
                    + HINT
                    + " A_BILL_ID"
                    + " FROM"
                    + " E_KEIHO_KANREN"
                    + " WHERE"
                    + " A_KEIHO_ID = ?"
                    + " AND"
                    + " ( A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
                    + " OR A_MB_FLG = " + MbFlgConstants.BKUPRE + ')';

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public UdgenRelatedAlarmGetDAO(String userId) {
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

        UdgenRelatedAlarmGetBO paramBo = (UdgenRelatedAlarmGetBO) bo;
        // 警報ID
        ps.setLong(1, paramBo.getKeihoId());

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
            UdgenRelatedAlarmGetBO row = new UdgenRelatedAlarmGetBO();
            // ビルID
            row.setBilId(rs.getString("A_BILL_ID"));
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: UdgenRelatedAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
