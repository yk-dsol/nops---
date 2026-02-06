package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] MURE/基盤通信異常の発生・復旧により、M系異常状態変化の対象となる警報の情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/11/17 CWK2-0379 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class MURETrblStatChgInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURETrblStatChgInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE配下M系異常状態変化警報情報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("INDEX(MURE_XFER E_XFER_N1) INDEX(MURE_XFER_SIS E_XFER_N2)"
                + " INDEX(MURE_UNIT E_XFERUNIT_N1) INDEX(MURE_TRBL_KEIHO KEIHO_N2)", "MURETrblStatChgInfoGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        // 1) 対象MURE配下の装置で発生している警報を取得します。
        = "SELECT " + HINT
        +       " MURE_TRBL_KEIHO.A_SITEN_CD,"        //  1 ブロック支店CD
        +       " MURE_TRBL_KEIHO.A_EIGYO_CD,"        //  2 県域支店CD
        +       " MURE_TRBL_KEIHO.A_SC_CD,"           //  3 サービスセンタCD
        +       " MURE_TRBL_KEIHO.A_BILL_ID,"         //  4 ビルID
        +       " MURE_TRBL_KEIHO.A_KEIHO_ID,"        //  5 警報ID
        +       " MURE_TRBL_KEIHO.A_SOTI_ID,"         //  6 監視装置ID
        +       " DECODE(MURE_XFER_SIS.A_SISNKAI_CD,"
        +                " NULL, DECODE(MURE_UNIT.A_SISNKAI_CD,"
        +                               " NULL, MURE_SOTI.A_SISNKAI_CD,"
        +                               " MURE_UNIT.A_SISNKAI_CD),"
        +                " MURE_XFER_SIS.A_SISNKAI_CD)"
        +         " AS SISNKAI_CD,"                   //  7 資産管理会社CD
        +       " MURE_TRBL_KEIHO.A_SINSETU_FLG,"     //  8 新設試験中モードフラグ
        +       " MURE_TRBL_KEIHO.A_KEIHO_SIBT_CD,"   //  9 警報識別CD
        +       " MURE_TRBL_KEIHO.A_KEIHO_SIST_CD,"   // 10 警報識別詳細CD
        +       " MURE_TRBL_KEIHO.A_KEIHOUSBT_CD,"    // 11 警報種別CD
        +       " MURE_TRBL_KEIHO.A_KEIHOU_CD,"       // 12 警報内容CD
        +       " MURE_TRBL_KEIHO.A_TIKITANSISBT_CD"  // 13 地気端子種別CD
        +  " FROM E_KEIHO    MURE_TRBL_KEIHO,"   // 発生中警報E
        +       " E_XFER     MURE_XFER,"         // 情報転送装置E(RE特定用)
        +       " E_XFER     MURE_XFER_SIS,"     // 情報転送装置E(資産管理会社取得用)
        +       " E_XFERUNIT MURE_UNIT,"         // 情報転送装置ユニットE
        +       " E_SOTI     MURE_SOTI"          // 監視装置E
        + " WHERE MURE_TRBL_KEIHO.A_XFER_ID = MURE_XFER.A_XFER_ID"
        +   " AND MURE_TRBL_KEIHO.A_SOTI_ID = MURE_XFER_SIS.A_XFER_ID(+)"
        +   " AND MURE_TRBL_KEIHO.A_SOTI_ID = MURE_UNIT.A_XFERUNIT_ID(+)"
        +   " AND MURE_TRBL_KEIHO.A_SOTI_ID = MURE_SOTI.A_SOTI_ID(+)"
        +   " AND MURE_TRBL_KEIHO.A_KEIHOUSBT_CD IN ("      // 警報種別CD
        +           KeihouSbtCdConstants.SMJ + ", "           // 1:"SMJ"
        +           KeihouSbtCdConstants.MJ + ", "            // 2:"MJ"
        +           KeihouSbtCdConstants.POWER_FAILURE + ", " // 4:"停電"
        +           KeihouSbtCdConstants.MN + ")"             // 5:"MN"
        +   " AND MURE_XFER_SIS.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        +   " AND MURE_UNIT.A_GENYOU_FLG(+)     = " + GenyouFlgConstants.FLAG_ON
        +   " AND MURE_SOTI.A_GENYOU_FLG(+)     = " + GenyouFlgConstants.FLAG_ON
        +   " AND MURE_XFER.A_CENTER_DIV_ID = ?"   // パラメータ1: センタ接続装置ID
        +   " AND MURE_XFER.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON

        // 2) 対象MURE配下で通信異常が発生しているREと、その配下のすべての装置の警報は取得しません。
        +   " AND NOT EXISTS"
        +        " (SELECT /*+ INDEX(E_TUSHIN_MNG E_TUSHIN_MNG_N1) INDEX(RE_TRBL_KEIHO E_KEIHO_N2) */"
        +                " RE_TRBL_KEIHO.ROWID"
        +           " FROM E_KEIHO RE_TRBL_KEIHO,"   // 発生中警報E
        +                " E_TUSHIN_MNG"             // 通信異常管理E
        +          " WHERE E_TUSHIN_MNG.A_SOTI_ID   = MURE_TRBL_KEIHO.A_XFER_ID"
        +            " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING               // "発生"
        +            " AND RE_TRBL_KEIHO.A_KEIHO_ID = E_TUSHIN_MNG.A_KEIHO_ID"
        +            " AND RE_TRBL_KEIHO.A_KEIHOUSBT_CD  = " + KeihouSbtCdConstants.COMM_TROUBLE    // "通信異常"
        +            " AND RE_TRBL_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR   // "RE通信異常"
        +         ")"

        // 3) 対象MURE配下で業務規制が発生しているREと、その配下のすべての装置の警報は取得しません。
        +   " AND NOT EXISTS"
        +        " (SELECT /*+ INDEX(RGLT_KEIHO E_KEIHO_N2) */"
        +                " RGLT_KEIHO.ROWID"
        +           " FROM E_KEIHO RGLT_KEIHO"   // 発生中警報E
        +          " WHERE RGLT_KEIHO.A_SOTI_ID = MURE_TRBL_KEIHO.A_XFER_ID"
        +            " AND RGLT_KEIHO.A_KEIHOUSBT_CD  = " + KeihouSbtCdConstants.COMM_TROUBLE  // "通信異常"
        +            " AND RGLT_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT      // "業務規制"
        +         ")"

        // 4) 対象MURE配下で通信異常が発生しているユニット・監視装置の警報は取得しません。
        +   " AND NOT EXISTS"
        +        " (SELECT /*+ INDEX(E_TUSHIN_MNG E_TUSHIN_MNG_N1) INDEX(UNIT_SOTI_TRBL_KEIHO E_KEIHO_N2) */"
        +                " UNIT_SOTI_TRBL_KEIHO.ROWID"
        +           " FROM E_KEIHO UNIT_SOTI_TRBL_KEIHO,"  // 発生中警報E
        +                " E_TUSHIN_MNG"                   // 通信異常管理E
        +          " WHERE E_TUSHIN_MNG.A_SOTI_ID   = MURE_TRBL_KEIHO.A_SOTI_ID"
        +            " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING                   // "発生"
        +            " AND UNIT_SOTI_TRBL_KEIHO.A_KEIHO_ID = E_TUSHIN_MNG.A_KEIHO_ID"
        +            " AND UNIT_SOTI_TRBL_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE  // "通信異常"
        +            " AND UNIT_SOTI_TRBL_KEIHO.A_KEIHO_SIST_CD IN ("   // 警報識別詳細CD
        +                    KeihoSistCdConstants.SLU_COMM_ERROR + ", "     // "S/L-U通信異常"
        +                    KeihoSistCdConstants.MLU_COMM_ERROR + ", "     // "M/L-U通信異常"
        +                    KeihoSistCdConstants.FU_COMM_ERROR + ", "      // "FU通信異常"
        +                    KeihoSistCdConstants.SOTI_COMM_ERROR + ")"     // "装置通信異常"
        +         ")"

        // 5) 対象MURE配下で通信異常が発生しているユニットの配下にある監視装置の警報は取得しません。
        +   " AND NOT EXISTS"
        +        " (SELECT /*+ INDEX(E_TUSHIN_MNG E_TUSHIN_MNG_N1) INDEX(UNIT_TRBL_SOTI_KEIHO E_KEIHO_P) */"
        +                " UNIT_TRBL_SOTI_KEIHO.ROWID"
        +           " FROM E_KEIHO UNIT_TRBL_SOTI_KEIHO,"  // 発生中警報E
        +                " E_TUSHIN_MNG"                   // 通信異常管理E
        +          " WHERE E_TUSHIN_MNG.A_SOTI_ID   = MURE_SOTI.A_XFERUNIT_ID"
        +            " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING                   // "発生"
        +            " AND UNIT_TRBL_SOTI_KEIHO.A_KEIHO_ID = E_TUSHIN_MNG.A_KEIHO_ID"
        +            " AND UNIT_TRBL_SOTI_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE  // "通信異常"
        +            " AND UNIT_TRBL_SOTI_KEIHO.A_KEIHO_SIST_CD IN ("   // 警報識別詳細CD
        +                    KeihoSistCdConstants.SLU_COMM_ERROR + ", "     // "S/L-U通信異常"
        +                    KeihoSistCdConstants.MLU_COMM_ERROR + ", "     // "M/L-U通信異常"
        +                    KeihoSistCdConstants.FU_COMM_ERROR + ")"       // "FU通信異常"
        +        ")"

        // 6) ただし同MUREの基板異常警報は取得する必要があります。
        + " UNION ALL"
        + " SELECT /*+ INDEX(E_CENTER_DIV E_TUSHIN_MNG_N1) INDEX(SUBSTRT_TRBL_KEIHO E_KEIHO_N2) */"
        +        " SUBSTRT_TRBL_KEIHO.A_SITEN_CD,"              //  1 ブロック支店CD
        +        " SUBSTRT_TRBL_KEIHO.A_EIGYO_CD,"              //  2 県域支店CD
        +        " SUBSTRT_TRBL_KEIHO.A_SC_CD,"                 //  3 サービスセンタCD
        +        " SUBSTRT_TRBL_KEIHO.A_BILL_ID,"               //  4 ビルID
        +        " SUBSTRT_TRBL_KEIHO.A_KEIHO_ID,"              //  5 警報ID
        +        " SUBSTRT_TRBL_KEIHO.A_SOTI_ID,"               //  6 監視装置ID
        +        " E_CENTER_DIV.A_SISNKAI_CD AS SISNKAI_CD,"    //  7 資産管理会社CD
        +        " SUBSTRT_TRBL_KEIHO.A_SINSETU_FLG,"           //  8 新設試験中モードフラグ
        +        " SUBSTRT_TRBL_KEIHO.A_KEIHO_SIBT_CD,"         //  9 警報識別CD
        +        " SUBSTRT_TRBL_KEIHO.A_KEIHO_SIST_CD,"         // 10 警報識別詳細CD
        +        " SUBSTRT_TRBL_KEIHO.A_KEIHOUSBT_CD,"          // 11 警報種別CD
        +        " SUBSTRT_TRBL_KEIHO.A_KEIHOU_CD,"             // 12 警報内容CD
        +        " SUBSTRT_TRBL_KEIHO.A_TIKITANSISBT_CD"        // 13 地気端子種別CD
        +   " FROM E_KEIHO SUBSTRT_TRBL_KEIHO,"     // 発生中警報E
        +        " E_CENTER_DIV"                    // センタ接続装置E
        +  " WHERE SUBSTRT_TRBL_KEIHO.A_SOTI_ID = ?"    // パラメータ2: センタ接続装置ID
        +    " AND SUBSTRT_TRBL_KEIHO.A_KEIHOUSBT_CD IN ("         // 警報種別CD
        +           KeihouSbtCdConstants.MN + ", "            // "MN"
        +           KeihouSbtCdConstants.COMM_TROUBLE + ")"   // "通信異常"
        +    " AND SUBSTRT_TRBL_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BASE_ERROR    // "基板異常"
        +    " AND E_CENTER_DIV.A_CENTER_DIV_ID = SUBSTRT_TRBL_KEIHO.A_SOTI_ID"
        +    " AND E_CENTER_DIV.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MURETrblStatChgInfoGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MURETrblStatChgInfoGetDAO(String newUserId) {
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
        psWrap.setString(2, param.getSotiId().getValue());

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
            AlarmStatChgGroup group = new AlarmStatChgGroup();

            group.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));                //  3 ブロック支店CD
            group.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));                //  4 県域支店CD
            group.setScCd(rsWrap.getIntNull("A_SC_CD"));                      //  5 サービスセンタCD
            group.setBillId(rsWrap.getString("A_BILL_ID"));                   //  6 ビルID
            group.setGenId(rsWrap.getLongNull("A_KEIHO_ID"));                 //  7 発生警報ID
            group.setHeHuFlg(HeHuFlgConstants.GENERATING);                    //  9 発生・復旧フラグ = "発生"
            group.setSotiId(rsWrap.getString("A_SOTI_ID"));                   // 10 監視装置ID
            group.setSSisnkaiCd(rsWrap.getIntNull("SISNKAI_CD"));             // 11 監視設備資産管理会社CD
            group.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));          // 14 新設試験中モードフラグ
            group.setKeihoSibtCd(rsWrap.getIntNull("A_KEIHO_SIBT_CD"));       // 25 警報識別CD
            group.setKeihoSistCd(rsWrap.getIntNull("A_KEIHO_SIST_CD"));       // 26 警報識別詳細CD
            group.setKeihousbtCd(rsWrap.getIntNull("A_KEIHOUSBT_CD"));        // 27 警報種別CD
            group.setKeihouCd(rsWrap.getIntNull("A_KEIHOU_CD"));              // 28 警報内容CD
            group.setTikitansisbtCd(rsWrap.getIntNull("A_TIKITANSISBT_CD"));  // 29 地気端子種別CD

            ret.add(group);
        }

        return ret;
    }

}

/*
 * $Log: MURETrblStatChgInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
