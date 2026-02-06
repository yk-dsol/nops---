package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//CW22-0245 追加開始
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//CW22-0245 追加終了

/**
 * <p>[概 要] MURE配下のユニット通信M系異常変化対象となる警報の情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/1/11 v2_2-18 新規
 * <p>[履 歴] 2007/3/29 CW22-0245SI　修正
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/11　大久保彰  初版
 * @author 2007/3/29　大久保彰  CW22-0245SI　修正
 */
final class UnitCommunicateMUREInfoGenDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitCommunicateMUREInfoGenDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユニット配下M系異常変化対象取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
    = DBUtil.createSelHint(" LEADING(UNIT_UNIT) INDEX(UNIT_TEIDEN E_BILTEIDEN_MNG_U1)"
            + " INDEX(UNIT_TRBL_KEIHOR E_KEIHOR_P)"
            + " INDEX(UNIT_UNIT E_XFERUNIT_N7)"
            + " INDEX(UNIT_SOTI E_SOTI_N11)"
            + " USE_NL(UNIT_TRBL_KEIHOR)  USE_NL(UNIT_SOTI) USE_NL(UNIT_TEIDEN)"
            , " UnitCommunicateMUREInfoGenDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT2
    = DBUtil.createSelHint(" INDEX(E_KEIHO E_KEIHO_N2)"
            , "UnitCommunicateMUREInfoGenDAO");

    //CW22-0245 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT3
        = DBUtil.createSelHint(" INDEX(E_KEIHO E_KEIHO_N2) INDEX(E_TUSHIN_MNG E_TUSHIN_MNG_P)"
                , "UnitCommunicateMUREInfoGenDAO");
     //CW22-0245 追加終了

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        // 対象MURE-UNIT配下の停電端子装置を取得します。
        = "SELECT " + HINT
        +       " UNIT_SOTI.A_BILL_ID,"                         // ビルID
        +       " UNIT_SOTI.A_SOTI_ID"                          // 監視装置ID
        +  " FROM E_KEIHOR    UNIT_TRBL_KEIHOR,"                // 警報履歴E
        +       " E_SOTI      UNIT_SOTI,"                       // 監視装置E
        +       " E_XFERUNIT  UNIT_UNIT,"                       // 情報転送装置ユニットE
        +       " E_BILTEIDEN_MNG UNIT_TEIDEN"                  // ビル停電管理E
        + " WHERE UNIT_UNIT.A_CENTER_DIV_ID = ?"                // パラメータ1
        +   " AND UNIT_SOTI.A_XFERUNIT_ID = UNIT_UNIT.A_XFERUNIT_ID"    // 情報転送装置ID=情報転送装置ID
        +   " AND UNIT_TEIDEN.A_SOTI_ID = UNIT_SOTI.A_SOTI_ID"  // 監視装置ID=監視装置ID
        +   " AND UNIT_TEIDEN.A_BILL_ID = UNIT_SOTI.A_BILL_ID"  // ビルID=ビルID
        +   " AND UNIT_TRBL_KEIHOR.A_KEIHO_ID = UNIT_TEIDEN.A_SAI_TKEIHO_HAT_ID"  // 最新発生警報ID=警報ID
        +   " AND UNIT_TRBL_KEIHOR.A_KEIHO_SIBT_CD IN ( "       // 警報識別CD
        +         KeihoSibtCd.GROUND.getValue() + ", "          // 1:"地気変化通知"
        +         KeihoSibtCd.TIME_THRHLD.getValue() + " ) "    // 3:"時間しきい値警報"
        +   " AND UNIT_UNIT.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON
        +   " AND UNIT_SOTI.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON
        // 2) 基盤にかかわる警報は発生・復旧共に取得しません。
        +   " AND NOT EXISTS"
        +        " (SELECT " + HINT2
        +                " E_KEIHO.A_SOTI_ID"                         // 装置ID
        +           " FROM E_KEIHO"                                   // 発生中警報E
        +          " WHERE E_KEIHO.A_SOTI_ID = UNIT_UNIT.A_CENTER_DIV_ID"
        +            " AND E_KEIHO.A_KEIHO_SIST_CD IN ( "             // 警報識別詳細
        +                  KeihoSistCdConstants.BASE_ERROR + " )) "  // 7:"基盤異常"
        //CW22-0245 追加開始
        //RE-U配下の警報は全て取得しません
        +   " AND NOT EXISTS"
        +       " (SELECT " + HINT3
        +               " E_KEIHO.A_SOTI_ID"                          // 装置ID
        +          " FROM E_KEIHO,"                                   // 発生中警報E
        +               " E_TUSHIN_MNG"                               // 通信異常管理E
        +       " WHERE E_KEIHO.A_SOTI_ID = UNIT_SOTI.A_SOTI_ID"      // 監視装置ID=監視装置ID(RE-U装置)
        +         " AND UNIT_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +         " AND E_KEIHO.A_KEIHO_SIBT_CD ="
        +                  KeihoSibtCd.GROUND.getValue()                // 1:"地気"
        +         " AND E_KEIHO.A_KEIHOUSBT_CD  = " + KeihouSbtCdConstants.COMM_TROUBLE  // 通信異常
        +         " AND E_KEIHO.A_KEIHO_SIST_CD IN ("                   // 警報識別詳細
        +               KeihoSistCdConstants.MLU_COMM_ERROR + ") "      // 11:"M/L-U"
        +         " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID)"; // 警報ID=警報ID
        //CW22-0245 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UnitCommunicateMUREInfoGenDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public UnitCommunicateMUREInfoGenDAO(String newUserId) {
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
            AlarmCommunicateInfoBO xferUnitEdit = new AlarmCommunicateInfoBO();

            xferUnitEdit.setBillId(rsWrap.getString("A_BILL_ID")); // ビルID
            xferUnitEdit.setSotiId(rsWrap.getString("A_SOTI_ID")); // 監視装置ID

            ret.add(xferUnitEdit);
        }

        return ret;
    }

}

/*
 * $Log: UnitCommunicateMUREInfoGenDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/02/26 05:45:02  a-ookubo
 * UT Complete(停電)
 *
 * Revision 1.1  2007/02/24 08:01:47  a-ookubo
 * UT　Complete(停電)
 *
 */
