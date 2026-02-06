package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報の上位の装置にて発生している、通信異常数を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/4/25 CW22-0342SI　修正
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2007/4/25　大久保彰  CW22-0342SI　修正
 */
//CW22-0342SI 変更 開始
//final class UpperEquipCommTrblGetDAO extends AbstractSelectDAO {
public final class UpperEquipCommTrblGetDAO extends AbstractSelectDAO {
//CW22-0342SI 変更 終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpperEquipCommTrblGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "上位装置通信異常取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "UpperEquipCommTrblGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        = "SELECT " + HINT + " SUM(ALL_TRBL.CNT) AS CNT FROM ("

        // 1) 監視装置
        +   "SELECT COUNT(*) AS CNT FROM E_KEIHO"
        +   " INNER JOIN E_TUSHIN_MNG ON"
        +           " E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID"
        +       " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING    // 発生
        +   " WHERE"
        +           " E_KEIHO.A_SOTI_ID = ?"    // パラメータ1: 監視装置ID
        +       " AND E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE    // 3:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND  // 1:地気変化通知
        +       " AND E_KEIHO.A_KEIHO_SIST_CD IN ("
        +               KeihoSistCdConstants.SOTI_COMM_ERROR + ", "     //13:装置通信異常
        +               KeihoSistCdConstants.MLU_COMM_ERROR + ")"       //11:M/L-U通信異常(RE-U)

        + " UNION ALL"

        // 2) 監視装置⇒情報転送装置
        +   " SELECT COUNT(*) AS CNT FROM E_SOTI"
        +   " INNER JOIN E_KEIHO ON"
        +           " E_KEIHO.A_SOTI_ID = E_SOTI.A_XFER_ID"
        +       " AND E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE    // 3:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE   // 5:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR  // 9:RE通信異常
        +   " INNER JOIN E_TUSHIN_MNG ON"
        +           " E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID"
        +       " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING    // 発生
        +   " WHERE"
        +           " E_SOTI.A_SOTI_ID = ?"     // パラメータ2: 監視装置ID
        +       " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON

        + " UNION ALL"

        // 3) 監視装置⇒情報転送装置ユニット
        +   " SELECT COUNT(*) AS CNT FROM E_SOTI"
        +   " INNER JOIN E_KEIHO ON"
        +           " E_KEIHO.A_SOTI_ID = E_SOTI.A_XFERUNIT_ID"
        +       " AND E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE    // 3:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE   // 5:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIST_CD IN ("
        +               KeihoSistCdConstants.SLU_COMM_ERROR + ", "     //10:S/L-U通信異常
        +               KeihoSistCdConstants.MLU_COMM_ERROR + ", "     //11:M/L-U通信異常
        +               KeihoSistCdConstants.FU_COMM_ERROR + ")"       //12:FU通信異常
        +   " INNER JOIN E_TUSHIN_MNG ON"
        +           " E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID"
        +       " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING    // 発生
        +   " WHERE"
        +           " E_SOTI.A_SOTI_ID = ?"     // パラメータ3: 監視装置ID
        +       " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON

        + " UNION ALL"

        // 4) 監視装置⇒情報転送装置⇒センタ接続装置
        +   " SELECT COUNT(*) AS CNT FROM E_SOTI"
        +   " INNER JOIN E_XFER ON"
        +           " E_XFER.A_XFER_ID = E_SOTI.A_XFER_ID"
        +       " AND E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +   " INNER JOIN E_KEIHO ON"
        +           " E_KEIHO.A_SOTI_ID = E_XFER.A_CENTER_DIV_ID"
        +       " AND E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE    // 3:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE   // 5:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR    // 8:MURE/IMRE通信異常
        +   " WHERE"
        +           " E_SOTI.A_SOTI_ID = ?"     // パラメータ4: 監視装置ID
        +       " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON

        + ") ALL_TRBL";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UpperEquipCommTrblGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public UpperEquipCommTrblGetDAO(String newUserId) {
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

        // 受け取るのは警報情報です。
        AbstractAlarmInfoGroup param = ((AbstractEditAlarmInfoGroup)bo).getAlarmInfoGroup();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getSotiId().getValue());           // パラメータ1: 監視装置ID
        psWrap.setString(2, param.getSotiId().getValue());           // パラメータ2: 監視装置ID
        psWrap.setString(3, param.getSotiId().getValue());           // パラメータ3: 監視装置ID
        psWrap.setString(4, param.getSotiId().getValue());           // パラメータ4: 監視装置ID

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

        if (rsWrap.next()) {
            ret.add(rsWrap.getIntegerClass("CNT"));
        }

        return ret;
    }

}

/*
 * $Log: UpperEquipCommTrblGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
