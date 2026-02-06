package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.EquipinfoGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置情報取得DAOです。</p>
 * <p>[詳 細] 警報の発生している装置の情報を取得する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規
 *            2008/04/15 CW32-0473SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 井堀 亮佑 初版
 * @author 2008/04/15 井堀 亮佑 CW32-0473SI 修正
 */
public final class SelectNoticeInfoSotiInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectNoticeInfoSotiInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置情報取得DAO";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectNoticeInfoSotiInfoDAO.class);

    /**
     * 監視装置を表す定数です。
     */
    private static int E_SOTI = 1;

    /**
     * 情報転送装置を表す定数です。
     */
    private static final int E_XFER = 2;

    /**
     * 情報転送装置ユニットを表す定数です。
     */
    private static final int E_XFERUNIT = 3;

    /**
     * センタ接続装置を表す定数です。
     */
    private static final int E_CENTER_DIV = 4;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectNoticeInfoSotiInfoDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * ヒント句１です。（監視装置用）
     */
    private static final String HINT_SOTI =
        DBUtil.createSelHint("USE_NL(SINSNKAI FOOR) LEADING(SOTI) "
                + "INDEX(SOTI E_SOTI_N13) "
                + "INDEX(FOOR E_STFOOR_P) "
                + "INDEX(SINSNKAI E_SISNKAI_N1)",
                "SelectNoticeInfoSotiInfoDAO");

    /**
     * ヒント句１です。（情報転送装置用）
     */
    private static final String HINT_XFER =
        DBUtil.createSelHint("USE_NL(SINSNKAI FOOR) LEADING(SOTI) "
                + "INDEX(SOTI E_XFER_N7) "
                + "INDEX(FOOR E_STFOOR_P) "
                + "INDEX(SINSNKAI E_SISNKAI_N1)",
                "SelectNoticeInfoSotiInfoDAO");

    /**
     * ヒント句１です。（情報転送装置ユニット用）
     */
    private static final String HINT_UNIT =
        DBUtil.createSelHint("USE_NL(SINSNKAI FOOR) LEADING(SOTI) "
                + "INDEX(SOTI E_XFERUNIT_N1) "
                + "INDEX(FOOR E_STFOOR_P) "
                + "INDEX(SINSNKAI E_SISNKAI_N1)",
                "SelectNoticeInfoSotiInfoDAO");

    /**
     * ヒント句１です。（センタ接続装置用）
     */
    private static final String HINT_CENTER =
        DBUtil.createSelHint("USE_NL(SINSNKAI FOOR) LEADING(SOTI) "
                + "INDEX(SOTI E_CENTER_DIV_N1) "
                + "INDEX(FOOR E_STFOOR_P) "
                + "INDEX(SINSNKAI E_SISNKAI_N1)",
                "SelectNoticeInfoSotiInfoDAO");

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {
        EquipinfoGetBO alarmBo = (EquipinfoGetBO)ibo;
        String hint1 = null;    // HINT指定
        String select = null;   // SELECT結果
        String enName = null;   // En名
        String colName = null;  // 項目名

        if (alarmBo.getNoticeInfoFlg() == E_SOTI) {
            hint1 = HINT_SOTI;
            select =
                "SOTI.A_SOT_NM1 AS SOTI_NM1, "
              + "SOTI.A_SOT_NM2 AS SOTI_NM2, ";
            enName = "E_SOTI SOTI, ";
            colName = "SOTI.A_SOTI_ID ";
        } else if (alarmBo.getNoticeInfoFlg() == E_XFER) {
            hint1 = HINT_XFER;
            select =
                "SOTI.A_XFER_CNM AS SOTI_NM1, "
              + "SOTI.A_XFER_KNM AS SOTI_NM2, ";
            enName = "E_XFER SOTI, ";
            colName = "SOTI.A_XFER_ID ";
        } else if (alarmBo.getNoticeInfoFlg() == E_XFERUNIT) {
            hint1 = HINT_UNIT;
            select =
                "SOTI.A_XFERUNIT_CNM AS SOTI_NM1, "
              + "SOTI.A_XFERUNIT_KNM AS SOTI_NM2, ";
            enName = "E_XFERUNIT SOTI, ";
            colName = "SOTI.A_XFERUNIT_ID ";
        } else if (alarmBo.getNoticeInfoFlg() == E_CENTER_DIV) {
            hint1 = HINT_CENTER;
            select =
                "SOTI.A_CENTER_DIV_C_NM AS SOTI_NM1, "
              + "SOTI.A_CENTER_DIV_K_NM AS SOTI_NM2, ";
            enName = "E_CENTER_DIV SOTI, ";
            colName = "SOTI.A_CENTER_DIV_ID ";
        }

        String selectSql =
            "SELECT "
            + hint1 + " "
                + "FOOR.A_FLOOR_CD,"
                + "FOOR.A_FLOOR_NM,"
                + "SOTI.A_KIKI_CD,"
                + select
                + "SOTI.A_GOKI,"
                + "SINSNKAI.A_SISNKAI_NM "
            + "FROM "
                + enName
                + "E_SISNKAI  SINSNKAI, "
                + "E_STFOOR   FOOR "
            + "WHERE "
                + colName + "= ? AND "
                + "SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND "
                + "FOOR.A_FLOOR_CD = SOTI.A_FLOOR_CD AND "
                + "SINSNKAI.A_SISNKAI_CD =  SOTI.A_SISNKAI_CD AND "
                + "SINSNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;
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

        EquipinfoGetBO alarmBo = (EquipinfoGetBO)ibo;
        ps.setString(1, alarmBo.getSotiId());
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
            EquipinfoGetBO row = new EquipinfoGetBO();
            row.setKikiCd(rs.getLong("A_KIKI_CD"));
            row.setFloorCd(rs.getInt("A_FLOOR_CD"));
            row.setFloorNm(rs.getString("A_FLOOR_NM"));
            row.setSotinmKyoyu(rs.getString("SOTI_NM1"));
            // CW32-0473SI 修正開始
            // row.setSotinmKobetu(rs.getString("SOTI_NM2"));
            // 装置名称（個別）がnullの場合は空文字を設定する。
            if (rs.getString("SOTI_NM2") == null) {
                row.setSotinmKobetu("");
            } else {
                row.setSotinmKobetu(rs.getString("SOTI_NM2"));
            }
            // CW32-0473SI 修正終了
            row.setSotiGoki(rs.getString("A_GOKI"));
            row.setSisannmSoti(rs.getString("A_SISNKAI_NM"));
            list.add(row);
        }
        return list;
    }
}
