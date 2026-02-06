package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] M系異常復旧の対象となる情報を取得します。</p>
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
final class CommunicateResDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommunicateResDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常復旧警報判定処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
    = DBUtil.createSelHint(" LEADING(E_SOTI) INDEX(E_SOTI E_SOTI_N13) INDEX(E_KEIHO E_KEIHO_N2)"
            + " INDEX(E_TUSHIN_MNG E_TUSHIN_MNG_P)"
            + " USE_NL(E_KEIHO) USE_NL(E_TUSHIN_MNG)", "CommunicateResDAO");

    //CW22-0245 削除開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT2
    //    = DBUtil.createSelHint(" INDEX(E_KEIHO E_KEIHO_N2)", "CommunicateResDAO");
    //CW22-0245 削除終了

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        // MURE配下の装置で発生している警報がないか検索し、あった場合は取得します。
        = "SELECT " + HINT
        +       " E_SOTI.A_BILL_ID,"                                   // ビルID
        +       " E_SOTI.A_SOTI_ID"                                    // 装置ID
        +  " FROM E_KEIHO,"                                            // 発生中警報E
        +       " E_SOTI,"                                             // 監視装置E
        +       " E_TUSHIN_MNG"                                        // 通信異常管理E
        + " WHERE E_SOTI.A_SOTI_ID = ? "                               // パラメータ1: 監視装置ID
        +   " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ
        +   " AND ((E_KEIHO.A_SOTI_ID = E_SOTI.A_XFER_ID"              // 転送装置ID=転送装置ID
        +          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
        +          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 警報ID=警報ID
        +          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING
        +          " AND E_KEIHO.A_KEIHO_SIST_CD IN ("                 // 警報識別詳細CD
        +            KeihoSistCdConstants.RE_COMM_ERROR + ", "         // 9:"RE通信異常"
        +            KeihoSistCdConstants.BIZ_RGLT + ")) "             // 16:"業務規制"
        +   " OR   (E_KEIHO.A_SOTI_ID = E_SOTI.A_XFERUNIT_ID"          // ユニット装置ID=ユニット装置ID
        +          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
        +          " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCd.COMM_TRBL.getValue()
        +          " AND E_KEIHO.A_KEIHO_SIST_CD IN ("                 // 警報識別詳細CD
        +            KeihoSistCdConstants.SLU_COMM_ERROR + ", "        // 10:"S/L-U通信異常"
        +            KeihoSistCdConstants.MLU_COMM_ERROR + ", "        // 11:"M/L-U通信異常"
        +            KeihoSistCdConstants.FU_COMM_ERROR + ") "         // 12:"FU通信異常"
        +          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 警報ID=警報ID
        +          " AND E_TUSHIN_MNG.A_HE_HU_FLG = "
        +                      HeHuFlgConstants.GENERATING + ") "
        +   " OR   (E_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID"              // 監視装置ID=監視装置ID
        +          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
        +          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 警報ID=警報ID
        //CW22-0245 変更開始
        +          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + "))";
        //+          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING
        // 2) 下記条件に当てはまる時は取得しません。
        //+          " AND NOT EXISTS"
        //+          " (SELECT " + HINT2
        //+            " E_KEIHO.A_SOTI_ID"                              // 装置ID
        //+          " FROM E_KEIHO"                                     // 発生中警報E
        //+          " WHERE E_KEIHO.A_KEIHO_SIBT_CD ="
        //+                  KeihoSibtCd.GROUND.getValue()               // 1:"地気"
        //+          " AND E_KEIHO.A_KEIHO_SIST_CD IN ("                 // 警報識別詳細
        //+                KeihoSistCdConstants.SOTI_COMM_ERROR + ", "   // 13:"装置通信異常"
        //+                KeihoSistCdConstants.MLU_COMM_ERROR + ") "    // 11:"M/L-U"
        //+          " AND E_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID)))";     // 警報識別詳細
        //CW22-0245 変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommunicateResDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CommunicateResDAO(String newUserId) {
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
        String resgetSoti
            = ((AlarmCommunicateInfoBO)bo).getSotiId();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        //装置IDをセットします
        psWrap.setString(1, resgetSoti);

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

            group.setBillId(rsWrap.getString("A_BILL_ID"));      //  ビルID
            group.setSotiId(rsWrap.getString("A_SOTI_ID"));      //  監視装置ID

            ret.add(group);
        }

        return ret;
    }

}

/*
 * $Log: CommunicateResDAO.java,v $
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
