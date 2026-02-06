package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CW32-0414SI 追加行
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.NoticeInfoPublishGetInfoBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報配信先取得DAOです。</p>
 * <p>[詳 細]ビルＩＤよりアラームの配信先を取得する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規
 *            2008/03/29 CW32-0414SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 井堀 亮佑 初版
 * @author 2008/03/29 阿部 雄太 CW32-0414SI 修正
 */
public final class SelectNoticeInfoPublishGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectNoticeInfoPublishGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報配信先取得DAO";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectNoticeInfoPublishGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectNoticeInfoPublishGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * ヒント句１です。
     */
    private static final String HINT1 =
        DBUtil.createSelHint("LEADING(KOAREA) USE_NL(KNS TAISYO) INDEX(KOAREA E_KTERM_KOAREA_N3) "
                // CW32-0414SI 変更開始
                //+ "INDEX(TAISYO E_ALM_TAISYO_MGT_N2) INDEX(KNS E_KNS_KEI_KBN_N1) ",
                + "INDEX(TAISYO E_ALM_TAISYO_MGT_N2) INDEX(KNS E_KNS_KEI_KBN_N2) ",
                // CW32-0414SI 変更終了
                "SelectNoticeInfoPublishGetDAO");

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
            + HINT1 + " "
            + "DISTINCT "
                + "KNS.A_TERM_GID "             //端末グループＩＤ
            + "FROM "
                + "E_KTERM_KOAREA KOAREA, "
                + "E_ALM_TAISYO_MGT TAISYO, "
                + "E_KNS_KEI_KBN KNS "
            + "WHERE "
                + "KOAREA.A_BILL_ID = ? AND "
                + "TAISYO.A_BILL_ID = KOAREA.A_BILL_ID AND "
                // CW32-0414SI 変更開始
                //+ "KNS.A_TERM_ID = KOAREA.A_TERM_ID ";
                + "KNS.A_TERM_ID = KOAREA.A_TERM_ID AND "
                + "KNS.A_KANSIP_CD = "
                +     "'" + KansipCdConstants.USINGPATTERN + "'";
                // CW32-0414SI 変更終了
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

        EditInfoAlarmBO alarmBo = (EditInfoAlarmBO)ibo;
        ps.setString(1, alarmBo.getBillId());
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
        ResultSetWrap wrap = new ResultSetWrap(rs);

        while (wrap.next()) {
            NoticeInfoPublishGetInfoBO row = new NoticeInfoPublishGetInfoBO();
            row.setTermGid(rs.getLong("A_TERM_GID"));
            list.add(row);
        }
        return list;
    }
}
