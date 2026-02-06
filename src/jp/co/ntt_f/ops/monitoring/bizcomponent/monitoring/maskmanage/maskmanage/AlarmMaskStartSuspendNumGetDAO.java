package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0116 MA 追加行
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskFlgConstants;
// CWK2-0116 MA 追加行
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスクの開始時に、対象ビルに警報マスク中断警報が発生しているかどうかを検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/10/25 CWK2-0116 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/10/25 鈴木 加奈 CWK2-0116 MA 故障対応
 */
final class AlarmMaskStartSuspendNumGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskStartSuspendNumGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク開始時中断警報発生件数取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "AlarmMaskStartSuspendNumGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
        +       " COUNT(*) AS CNT"
        +  " FROM ( SELECT ROWID FROM E_KEIHO"
        +         " WHERE A_BILL_ID = ?"
        +         " AND A_KEIHO_MSK_FLG = " + KeihoMskFlgConstants.SUSPEND   // "中断"
        // CWK2-0116 MA 追加開始
        +         " AND A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.COMM_TROUBLE
        +         " UNION ALL"
        +         " SELECT K.ROWID"
        +         " FROM E_KEIHO K,"
        +              " E_TUSHIN_MNG T"
        +         " WHERE K.A_BILL_ID = ?"
        +         " AND K.A_KEIHO_MSK_FLG = " + KeihoMskFlgConstants.SUSPEND
        +         " AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
        +         " AND K.A_KEIHO_ID = T.A_KEIHO_ID"
        +         " AND T.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING
        // CWK2-0116 MA 追加終了
        +      " UNION ALL"
        +         " SELECT ROWID FROM E_KEIHO_KANREN"
        +         " WHERE A_BILL_ID = ?"
        +         " AND A_KEIHO_MSK_FLG = " + KeihoMskFlgConstants.SUSPEND   // "中断"
        // CWK2-0116 MA 追加開始
        +         " AND A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.COMM_TROUBLE
        +         " UNION ALL"
        +         " SELECT K.ROWID"
        +         " FROM E_KEIHO_KANREN K,"
        +              " E_TUSHIN_MNG T"
        +         " WHERE K.A_BILL_ID = ?"
        +         " AND K.A_KEIHO_MSK_FLG = " + KeihoMskFlgConstants.SUSPEND
        +         " AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
        +         " AND K.A_KEIHO_ID = T.A_KEIHO_ID"
        +         " AND T.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING
        // CWK2-0116 MA 追加終了
        +       " )";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskStartSuspendNumGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public AlarmMaskStartSuspendNumGetDAO(String newFunctionName, String newUserId) {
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

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
        // 受け取るのはタイムアウト判定情報です。
        TimeoutJudgeInfoBO param = (TimeoutJudgeInfoBO)bo;

        psWrap.setString(1, param.getBillId());    // 1 ビルID
        psWrap.setString(2, param.getBillId());    // 2 ビルID
        // CWK2-0116 MA 追加開始
        psWrap.setString(3, param.getBillId());    // 3 ビルID
        psWrap.setString(4, param.getBillId());    // 4 ビルID
        // CWK2-0116 MA 追加終了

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

        // COUNT文なので必ず1行だけが返されます。
        rsWrap.next();
        list.add(rsWrap.getIntegerClass("CNT"));

        return list;
    }

}

/*
 * $Log: AlarmMaskStartSuspendNumGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
