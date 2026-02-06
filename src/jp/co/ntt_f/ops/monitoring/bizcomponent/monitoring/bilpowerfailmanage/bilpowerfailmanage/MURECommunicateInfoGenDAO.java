package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] MURE通信異常のM系異常対象となる警報の情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/1/11 v2_2-18 新規
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/11　大久保彰  初版
 */
final class MURECommunicateInfoGenDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURECommunicateInfoGenDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE配下M系異常変化対象取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint(" LEADING(MURE_XFER) INDEX(MURE_TEIDEN E_BILTEIDEN_MNG_U1)"
                + " INDEX(MURE_XFER E_XFER_N1) INDEX(MURE_TRBL_KEIHOR E_KEIHOR_P)"
                + " INDEX(MURE_SOTI E_SOTI_N14)"
                + " USE_NL(MURE_TRBL_KEIHOR)  USE_NL(MURE_XFER) USE_NL(MURE_TEIDEN)"
                , " MURECommunicateInfoGetDAO");
    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        // 1) 対象MURE配下の停電端子装置を取得します。
        = "SELECT " + HINT
        +       " MURE_SOTI.A_BILL_ID,"                         // ビルID
        +       " MURE_SOTI.A_SOTI_ID"                          // 装置ID
        +  " FROM E_KEIHOR    MURE_TRBL_KEIHOR,"                // 警報履歴E
        +       " E_XFER      MURE_XFER,"                       // 情報転送装置E
        +       " E_SOTI      MURE_SOTI,"                       // 監視装置E
        +       " E_BILTEIDEN_MNG MURE_TEIDEN"                  // ビル停電管理E
        + " WHERE MURE_XFER.A_CENTER_DIV_ID = ?"                // パラメータ1
        +   " AND MURE_XFER.A_XFER_ID = MURE_SOTI.A_XFER_ID"    //装置ID=装置ID
        +   " AND MURE_SOTI.A_SOTI_ID = MURE_TEIDEN.A_SOTI_ID"  //装置ID=装置ID
        +   " AND MURE_SOTI.A_BILL_ID = MURE_TEIDEN.A_BILL_ID"  //ビルID=ビルID
        +   " AND MURE_TEIDEN.A_SAI_TKEIHO_HAT_ID = MURE_TRBL_KEIHOR.A_KEIHO_ID" //最新発生警報ID=警報ID
        +   " AND MURE_TRBL_KEIHOR.A_KEIHO_SIBT_CD IN ( "       // 警報識別CD
        +         KeihoSibtCd.GROUND.getValue() + ", "          // 1:"地気変化通知"
        +         KeihoSibtCd.TIME_THRHLD.getValue() + " ) "    // 3:"時間しきい値警報"
        +   " AND MURE_SOTI.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON + " "
        +   " AND MURE_XFER.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON + " "
        // 2) 基盤にかかわる警報は発生・復旧共に取得しません。
        +   " AND NOT EXISTS"
        +        " (SELECT "
        +                " E_KEIHO.A_SOTI_ID"                         // 装置ID
        +           " FROM E_KEIHO"                                   // 発生中警報E
        +          " WHERE E_KEIHO.A_SOTI_ID = MURE_XFER.A_CENTER_DIV_ID"
        +            " AND E_KEIHO.A_KEIHO_SIST_CD IN ( "             // 警報識別詳細
        +                  KeihoSistCdConstants.BASE_ERROR + " )) ";  // 7:"基盤異常"


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MURECommunicateInfoGenDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MURECommunicateInfoGenDAO(String newUserId) {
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
        AbstractAlarmInfoGroup param
            = ((AbstractEditAlarmInfoGroup)bo).getAlarmInfoGroup();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // MURE通信異常の場合、電文の監視装置IDがセンタ接続装置IDになります。
        psWrap.setString(1, param.getSotiId().getValue());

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

        while (rsWrap.next()) {

            // 状態変化通知のグループに直接取得値をセットします。
            // ここでセットしていない項目はnullのままです。
            AlarmCommunicateInfoBO group = new AlarmCommunicateInfoBO();

            group.setBillId(rsWrap.getString("A_BILL_ID")); //  ビルID
            group.setSotiId(rsWrap.getString("A_SOTI_ID")); //  監視装置ID

            ret.add(group);
        }

        return ret;
    }

}

/*
 * $Log: MURECommunicateInfoGenDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/02/26 05:45:46  a-ookubo
 * UT Complete(停電)
 *
 * Revision 1.1  2007/02/24 08:01:47  a-ookubo
 * UT　Complete(停電)
 *
 */
