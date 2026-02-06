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
 * <p>[概 要] RE通信異常の発生・復旧により、M系異常態変化の対象となる警報の情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class RETrblStatChgInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RETrblStatChgInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "RE配下M系異常状態変化警報情報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "RETrblStatChgInfoGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        // 1) 対象RE配下の装置で発生している警報を取得します。
        = "SELECT " + HINT
        +       " RE_TRBL_KEIHO.A_SITEN_CD,"        //  1 ブロック支店CD
        +       " RE_TRBL_KEIHO.A_EIGYO_CD,"        //  2 県域支店CD
        +       " RE_TRBL_KEIHO.A_SC_CD,"           //  3 サービスセンタCD
        +       " RE_TRBL_KEIHO.A_BILL_ID,"         //  4 ビルID
        +       " RE_TRBL_KEIHO.A_KEIHO_ID,"        //  5 警報ID
        +       " RE_TRBL_KEIHO.A_SOTI_ID,"         //  6 監視装置ID
        +       " DECODE(RE_UNIT.A_SISNKAI_CD,"
        +                " NULL, RE_SOTI.A_SISNKAI_CD,"
        +                " RE_UNIT.A_SISNKAI_CD)"
        +         " AS SISNKAI_CD,"                 //  7 資産管理会社CD
        +       " RE_TRBL_KEIHO.A_SINSETU_FLG,"     //  8 新設試験中モードフラグ
        +       " RE_TRBL_KEIHO.A_KEIHO_SIBT_CD,"   //  9 警報識別CD
        +       " RE_TRBL_KEIHO.A_KEIHO_SIST_CD,"   // 10 警報識別詳細CD
        +       " RE_TRBL_KEIHO.A_KEIHOUSBT_CD,"    // 11 警報種別CD
        +       " RE_TRBL_KEIHO.A_KEIHOU_CD,"       // 12 警報内容CD
        +       " RE_TRBL_KEIHO.A_TIKITANSISBT_CD"  // 13 地気端子種別CD
        +  " FROM E_KEIHO    RE_TRBL_KEIHO,"  // 発生中警報E
        +       " E_XFERUNIT RE_UNIT,"        // 情報転送装置ユニットE
        +       " E_SOTI     RE_SOTI"         // 監視装置E
        + " WHERE RE_TRBL_KEIHO.A_SOTI_ID = RE_UNIT.A_XFERUNIT_ID(+)"
        +   " AND RE_TRBL_KEIHO.A_SOTI_ID = RE_SOTI.A_SOTI_ID(+)"
        +   " AND RE_TRBL_KEIHO.A_KEIHOUSBT_CD IN ("             // 警報種別CD
        +           KeihouSbtCdConstants.SMJ + ", "           // 1:"SMJ"
        +           KeihouSbtCdConstants.MJ + ", "            // 2:"MJ"
        +           KeihouSbtCdConstants.POWER_FAILURE + ", " // 4:"停電"
        +           KeihouSbtCdConstants.MN + ")"             // 5:"MN"
        +   " AND RE_UNIT.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        +   " AND RE_SOTI.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        +   " AND RE_TRBL_KEIHO.A_XFER_ID = ?"      // パラメータ1: 情報転送装置ID

        // 2) 対象RE配下で通信異常が発生しているユニット・監視装置の警報は取得しません。
        +   " AND NOT EXISTS"
        +       " (SELECT UNIT_SOTI_TRBL_KEIHO.ROWID"
        +          " FROM E_KEIHO UNIT_SOTI_TRBL_KEIHO,"  // 発生中警報E
        +               " E_TUSHIN_MNG"                   // 通信異常管理E
        +         " WHERE UNIT_SOTI_TRBL_KEIHO.A_SOTI_ID  = RE_TRBL_KEIHO.A_SOTI_ID"
        +           " AND UNIT_SOTI_TRBL_KEIHO.A_KEIHO_ID = E_TUSHIN_MNG.A_KEIHO_ID"
        +           " AND UNIT_SOTI_TRBL_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE  // "通信異常"
        +           " AND UNIT_SOTI_TRBL_KEIHO.A_KEIHO_SIST_CD IN ("       // 警報識別詳細CD
        +                   KeihoSistCdConstants.SLU_COMM_ERROR + ", "  // "S/L-U通信異常"
        +                   KeihoSistCdConstants.MLU_COMM_ERROR + ", "  // "M/L-U通信異常"
        +                   KeihoSistCdConstants.FU_COMM_ERROR + ", "   // "FU通信異常"
        +                   KeihoSistCdConstants.SOTI_COMM_ERROR + ")"  // "装置通信異常"
        +           " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING         // "発生"
        +        ")"

        // 3) 対象RE配下で通信異常が発生しているユニットの配下にある監視装置の警報は取得しません。
        +   " AND NOT EXISTS"
        +       " (SELECT UNIT_SOTI.ROWID"
        +          " FROM E_KEIHO UNIT_TRBL_SOTI_KEIHO,"  // 発生中警報E
        +               " E_SOTI  UNIT_SOTI,"             // 監視装置E
        +               " E_TUSHIN_MNG"                   // 通信異常管理E
        +         " WHERE UNIT_SOTI.A_SOTI_ID = RE_TRBL_KEIHO.A_SOTI_ID"
        +           " AND UNIT_TRBL_SOTI_KEIHO.A_SOTI_ID  = UNIT_SOTI.A_XFERUNIT_ID"
        +           " AND UNIT_TRBL_SOTI_KEIHO.A_KEIHO_ID = E_TUSHIN_MNG.A_KEIHO_ID"
        +           " AND UNIT_TRBL_SOTI_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE  // "通信異常"
        +           " AND UNIT_TRBL_SOTI_KEIHO.A_KEIHO_SIST_CD IN ("       // 警報識別詳細CD
        +                   KeihoSistCdConstants.SLU_COMM_ERROR + ", "  // "S/L-U通信異常"
        +                   KeihoSistCdConstants.MLU_COMM_ERROR + ", "  // "M/L-U通信異常"
        +                   KeihoSistCdConstants.FU_COMM_ERROR + ")"    // "FU通信異常"
        +           " AND UNIT_SOTI.A_GENYOU_FLG   = " + GenyouFlgConstants.FLAG_ON
        +           " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING         // "発生"
        +        ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RETrblStatChgInfoGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public RETrblStatChgInfoGetDAO(String newUserId) {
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

        // RE通信異常の場合、電文の監視装置IDが情報転送装置IDになります。
        psWrap.setString(1, param.getSotiId().getValue());          // パラメータ1: 情報転送装置ID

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
 * $Log: RETrblStatChgInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
