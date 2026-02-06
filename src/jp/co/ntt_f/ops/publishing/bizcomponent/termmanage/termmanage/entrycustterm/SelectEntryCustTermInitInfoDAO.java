package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrycustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrycustterm.EntryCustTermBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] お客様端末登録通常時初期表示情報取得DAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 服部 真一
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 */
public final class SelectEntryCustTermInitInfoDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_ENTRY_CUST_TERM_INIT_INFO_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectEntryCustTermInitInfoDAO ");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectEntryCustTermInitInfoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectEntryCustTermInitInfoDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject newBo) {

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(HINT);
        sb.append("RTRIM(ETM.A_TERM_ID) A_TERM_ID ");       // 端末管理ID
        sb.append(", RTRIM(ETM.A_TERM_NM) A_TERM_NM ");     // 端末管理名称
        sb.append(", RTRIM(ETM.A_USERKBN_CD) A_USERKBN_CD ");       // ユーザ区分CD
        sb.append(", RTRIM(ETM.A_KTERM_SBT) A_KTERM_SBT ");     // 監視端末種別
        sb.append(", RTRIM(ETM.A_IP_ADDRESS) A_IP_ADDRESS ");       // IPアドレス
        sb.append(", RTRIM(ETM.A_YOBI_TERM_ID) A_YOBI_TERM_ID ");       // 予備端末ID
        sb.append(", RTRIM(ETM.A_KANSI_FLG) A_KANSI_FLG ");     // 監視フラグ
        sb.append(", RTRIM(ETM.A_USER_ID) A_USER_ID ");     // ユーザID

        // 通常
        if (!PublishingUtil.isSvreOpretion()) {

            // 自サイトの端末状態 <> 対向サイトの端末状態の場合、異常を表示
            sb.append(", CASE  ");
            sb.append("   WHEN ");
            sb.append("    ETM.A_TERM_POS_CD IS NOT NULL ");
            sb.append("    AND ETM_S.A_TERM_POS_CD IS NOT NULL ");
            sb.append("    AND ETM.A_TERM_POS_CD = ETM_S.A_TERM_POS_CD ");
            sb.append("    THEN NVL(ETP.A_TERM_POS_NM, '？？？？') ");
            sb.append("    ELSE NVL(ETP_TRBL.A_TERM_POS_NM, '？？？？') ");
            sb.append("   END A_TERM_POS_NM ");

        // 激甚運用中
        } else {
            sb.append(", NVL(ETP.A_TERM_POS_NM, '？？？？') A_TERM_POS_NM ");       // 端末状態名称
        }

        sb.append(", ETM.A_REC_TIMESTAMP A_REC_TIMESTAMP ");        // レコード更新日時
        sb.append("FROM  ");

        sb.append("E_TERM ETM ");       // 端末管理En
        sb.append("LEFT JOIN E_TERM_POS ETP ON ");
        sb.append("    ETM.A_TERM_POS_CD = ETP.A_TERM_POS_CD ");

        // 通常
        if (!PublishingUtil.isSvreOpretion()) {
            sb.append("LEFT JOIN E_TERM" + getDblinkName() + " ETM_S ON ");     // 端末管理En
            sb.append("    ETM.A_TERM_ID = ETM_S.A_TERM_ID ");
            sb.append("    AND ETM.A_USERKBN_CD = ETM_S.A_USERKBN_CD ");
            sb.append(", ( ");
            sb.append("    SELECT ");
            sb.append("     A_TERM_POS_NM ");
            sb.append("    FROM ");
            sb.append("     E_TERM_POS ");
            sb.append("    WHERE ");
            sb.append("     E_TERM_POS.A_TERM_POS_CD = " + TermPosCdConstants.TROUBLE + ")ETP_TRBL ");      // 端末状態En
        }
        sb.append("WHERE ");
        sb.append("ETM.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER + " ");
        sb.append("ORDER BY ETM.A_TERM_ID ");

        return sb.toString();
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

        while (rs.next()) {
            EntryCustTermBO row = new EntryCustTermBO();
            // 端末管理ＩＤの取得
            row.setTermManageId(rs.getString("A_TERM_ID"));
            // 端末名称の取得
            row.setTermName(rs.getString("A_TERM_NM"));
            // ユーザ区分ＣＤの取得
            row.setUserKbCd(new Integer(rs.getInt("A_USERKBN_CD")));
            // 監視端末種別ＣＤの取得
            row.setMonitorTermKindCd(new Integer(rs.getInt("A_KTERM_SBT")));
            // ＩＰアドレスの取得
            row.setIpAddress(rs.getString("A_IP_ADDRESS"));
            // 予備端末管理ＩＤの取得
            row.setSpareTermId(rs.getString("A_YOBI_TERM_ID"));
            // 個別監視フラグの取得
            row.setIndvMonitorFlag(new Integer(rs.getInt("A_KANSI_FLG")));
            // ユーザＩＤの取得
            row.setUserId(rs.getString("A_USER_ID"));
            // 端末状態名称の取得
            row.setTermStateName(rs.getString("A_TERM_POS_NM"));
            // レコード更新日時の取得
            row.setUpdateTime(rs.getTimestamp("A_REC_TIMESTAMP"));
            list.add(row);
        }
        return list;
    }

}

/*
 * $Log$
 */