package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報特異情報有無取得DAOです。</p>
 * <p>[詳 細] 警報の発生しているビルの情報を取得する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 井堀 亮佑 初版
 */
public final class SelectKeihoTokuiInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKeihoTokuiInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置特異情報有無取得DAO";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectKeihoTokuiInfoGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectKeihoTokuiInfoGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * ヒント句１です。
     */
    private static final String HINT =
        DBUtil.createSelHint("INDEX(BT E_TOKUI_N4)",
                "SelectKeihoTokuiInfoGetDAO");

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {
        String selectSql =
            "SELECT "
            + HINT + " "
                + "COUNT(BT.A_TOKUI_NO) AS CNT "
            + "FROM "
                + "E_TOKUI BT "
            + "WHERE "
                + "BT.A_LINK_FLG = " + TokuiFlgConstants.TOKUI_LINK_KEIHO + " AND "
                + "BT.A_SOTI_ID = ? AND "
                + "BT.A_KEIHO_SIBT_CD = ? AND "
                + "BT.A_KEIHO_SIST_CD = ? AND "
                + "BT.A_KEIHOUSBT_CD  = ? AND "
                + "BT.A_KEIHOU_CD = ?";
        return selectSql;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        TokuiInfoUmuInputBO alarmBo = (TokuiInfoUmuInputBO)ibo;
        ps.setString(1, alarmBo.getSotiId());
        ps.setInt(2, alarmBo.getKeihoSibtCd());
        ps.setInt(3, alarmBo.getKeihoSistCd());
        ps.setInt(4, alarmBo.getKeihousbtCd());
        ps.setInt(5, alarmBo.getKeihouCd());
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
        ArrayList list = new ArrayList();

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        rsWrap.next();
        // 件数
        list.add(rsWrap.getIntegerClass("CNT"));
        return list;
    }
}
