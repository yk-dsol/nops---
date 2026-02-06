package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common;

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
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ユニット配下のM系異常状態変化対象警報検索（B系監視中）</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/11/09 v3_1-43 新規
 *            2008/03/14 CW31-0363SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 阿部 雄太 初版
 * @author 2008/03/14 阿部 雄太 CW31-0363SI 修正
 */
public final class BkupUnitTrblStatChgInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupUnitTrblStatChgInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユニット配下のM系異常状態変化対象警報検索（B系監視中）";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("LEADING(UNIT_UNIT)"
                              + " INDEX(UNIT_UNIT E_XFERUNIT_N1)"
                              + " INDEX(UNIT_SYUU E_KANNI_SYUU_N2)"
                              + " INDEX(UNIT_KEIHO E_KEIHO_N8)"
                              + " INDEX(UNIT_KANNIRE E_KANNIRE_N1)"
                              + " USE_NL(UNIT_SYUU UNIT_KEIHO UNIT_KANNIRE)"
                              , "UNITTrblStatChgInfoGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        // 1) 発生中警報、監視装置を検索し、ユニットが紐づく情報転送装置配下のB系発生中警報を取得する。
        = "SELECT " + HINT
        +       " UNIT_KEIHO.A_KEIHO_ID,"           //  1 警報ID
        +       " UNIT_KEIHO.A_SITEN_CD,"           //  2 ブロック支店CD
        +       " UNIT_KEIHO.A_EIGYO_CD,"           //  3 県域支店CD
        +       " UNIT_KEIHO.A_SC_CD,"              //  4 サービスセンタCD
        +       " UNIT_KEIHO.A_BILL_ID,"            //  5 ビルID
        +       " UNIT_KEIHO.A_SOTI_ID,"            //  6 監視装置ID
        +       " UNIT_KEIHO.A_KEIHOU_CD,"          //  7 警報内容CD
        +       " UNIT_KEIHO.A_KEIHOUSBT_CD,"       //  8 警報種別CD
        +       " UNIT_KEIHO.A_TIKITANSISBT_CD,"    //  9 地気端子種別CD
        +       " UNIT_KEIHO.A_KEIHO_SIBT_CD,"      // 10 警報識別CD
        +       " UNIT_KEIHO.A_KEIHO_SIST_CD,"      // 11 警報識別詳細CD
        +       " UNIT_KEIHO.A_SINSETU_FLG,"        // 12 新設中試験モードフラグ
        +       " UNIT_KANNIRE.A_SISNKAI_CD"        // 13 簡易RE.資産管理会社CD
        +  " FROM E_XFERUNIT   UNIT_UNIT,"      // 情報転送装置ユニット(1)
        +       " E_KANNI_SYUU UNIT_SYUU,"      // 簡易RE収容情報(1)
        +       " E_KEIHO      UNIT_KEIHO,"     // 発生中警報(1)
        +       " E_KANNIRE    UNIT_KANNIRE"    // 簡易RE(1)
        + " WHERE UNIT_UNIT.A_XFERUNIT_ID = ?"
        +   " AND UNIT_UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +   " AND UNIT_SYUU.A_XFER_ID = UNIT_UNIT.A_XFER_ID"
        +   " AND UNIT_KEIHO.A_SOTI_ID = UNIT_SYUU.A_KANNIRE_ID"
        +   " AND UNIT_KEIHO.A_KEIHOUSBT_CD IN ("    // 警報種別CD
        +           KeihouSbtCdConstants.MJ + ", "       // MJ
        +           KeihouSbtCdConstants.MN + ")"        // MN
        +   " AND UNIT_KANNIRE.A_KANNIRE_ID = UNIT_SYUU.A_KANNIRE_ID"
        +   " AND UNIT_KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON

        // 2) SIRUが収容している情報転送装置配下の発生中通信異常警報を検索する。
        +   " AND NOT EXISTS"
        +        " (SELECT /*+ LEADING(SIRU2_SYUU)"
        +                      " INDEX(SIRU2_SYUU E_KANNI_SYUU_N1)"
        +                      " INDEX(SIRU2_KEIHO E_KEIHO_N3)"
        +                      " USE_NL(SIRU2_KEIHO) */"
        +                " SIRU2_KEIHO.ROWID"
        +           " FROM E_KANNI_SYUU SIRU2_SYUU,"    // 簡易RE収容情報(2)
        +                " E_KEIHO      SIRU2_KEIHO"    // 発生中警報(2)
        +          " WHERE SIRU2_SYUU.A_BILL_ID = UNIT_KANNIRE.A_BILL_ID"
        +            " AND SIRU2_SYUU.A_KANNIRE_ID = UNIT_KANNIRE.A_KANNIRE_ID"
        +            " AND SIRU2_KEIHO.A_XFER_ID = SIRU2_SYUU.A_XFER_ID"
        +            " AND SIRU2_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE    // 警報種別CD = 通信異常
        +            " AND SIRU2_KEIHO.A_KEIHO_SIST_CD IN ("            // 警報識別詳細CD
        +                    KeihoSistCdConstants.RE_COMM_ERROR + ", "      // RE通信異常
        +                    KeihoSistCdConstants.SLU_COMM_ERROR + ", "     // S/L-U通信異常
        +                    KeihoSistCdConstants.MLU_COMM_ERROR + ", "     // M/L-U通信異常
        +                    KeihoSistCdConstants.FU_COMM_ERROR + ", "      // FU通信異常
        +                    KeihoSistCdConstants.SOTI_COMM_ERROR + ", "    // 装置通信異常
        +                    KeihoSistCdConstants.BIZ_RGLT + ")"            // 業務規制
        // 2-2) 2)の除外条件
        // CW31-0363SI 修正開始
        //+            " AND NOT EXISTS"
        //+                 " (SELECT /*+ INDEX(SIRU2_2_KEIHO E_KEIHO_N8) */"
        +            " MINUS"
        +                 " SELECT /*+ INDEX(SIRU2_2_KEIHO E_KEIHO_N8) */"
        // CW31-0363SI 修正終了
        +                         " SIRU2_2_KEIHO.ROWID"
        +                    " FROM E_KEIHO SIRU2_2_KEIHO"    // 発生中警報(2-2)
        +                   " WHERE SIRU2_2_KEIHO.A_SOTI_ID = UNIT_UNIT.A_XFERUNIT_ID"
        +                     " AND SIRU2_2_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE // 警報種別CD=通信異常
        +                     " AND SIRU2_2_KEIHO.A_KEIHO_SIST_CD = ?"    // 電文・警報識別詳細CD
        // CW31-0363SI 削除開始
        //+                  ")"
        // CW31-0363SI 削除終了
        +         ")"

        // 3) SIRUが収容する情報転送装置の上位装置の発生中通信異常警報を検索する。
        +   " AND NOT EXISTS"
        +        " (SELECT /*+ LEADING(SIRU3_SYUU)"
        +                      " INDEX(SIRU3_SYUU E_KANNI_SYUU_N1)"
        +                      " INDEX(SIRU3_XFER E_XFER_N7)"
        +                      " INDEX(SIRU3_KEIHO E_KEIHO_N8)"
        +                      " USE_NL(SIRU3_XFER SIRU3_KEIHO) */"
        +                " SIRU3_KEIHO.ROWID"
        +           " FROM E_KANNI_SYUU SIRU3_SYUU,"    // 簡易RE収容情報(3)
        +                " E_XFER       SIRU3_XFER,"    // 情報転送装置(3)
        +                " E_KEIHO      SIRU3_KEIHO"    // 発生中警報(3)
        +          " WHERE SIRU3_SYUU.A_BILL_ID = UNIT_KANNIRE.A_BILL_ID"
        +            " AND SIRU3_SYUU.A_KANNIRE_ID = UNIT_KANNIRE.A_KANNIRE_ID"
        +            " AND SIRU3_XFER.A_XFER_ID = SIRU3_SYUU.A_XFER_ID"
        +            " AND SIRU3_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +            " AND SIRU3_KEIHO.A_SOTI_ID = SIRU3_XFER.A_CENTER_DIV_ID"
        +            " AND SIRU3_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE    // 警報種別CD = 通信異常
        +            " AND SIRU3_KEIHO.A_KEIHO_SIST_CD IN ("            // 警報識別詳細CD
        +                    KeihoSistCdConstants.MURE_COMM_ERROR + ", "    // MURE/IMRE通信異常
        +                    KeihoSistCdConstants.BASE_ERROR + ")"          // 基板異常
        +         ")"

        // 4) SIRUが収容するSNMP装置の発生中通信異常警報を検索する。
        +   " AND NOT EXISTS"
        +        " (SELECT /*+ LEADING(SIRU4_SYUU)"
        +                      " INDEX(SIRU4_SYUU E_KANNI_SYUU_N1)"
        +                      " INDEX(SIRU4_KEIHO E_KEIHO_N8)"
        +                      " USE_NL(SIRU4_KEIHO) */"
        +                " SIRU4_KEIHO.ROWID"
        +           " FROM E_KANNI_SYUU SIRU4_SYUU,"    // 簡易RE収容情報(4)
        +                " E_KEIHO      SIRU4_KEIHO"    // 発生中警報(4)
        +          " WHERE SIRU4_SYUU.A_BILL_ID = UNIT_KANNIRE.A_BILL_ID"
        +            " AND SIRU4_SYUU.A_KANNIRE_ID = UNIT_KANNIRE.A_KANNIRE_ID"
        +            " AND SIRU4_KEIHO.A_SOTI_ID = SIRU4_SYUU.A_SNMP_SOTI_ID"
        +            " AND SIRU4_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE     // 警報種別CD = 通信異常
        +            " AND SIRU4_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SNMP_COMM_ERROR // 警報識別詳細CD = SNMP通信異常
        +         ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BkupUnitTrblStatChgInfoGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BkupUnitTrblStatChgInfoGetDAO(String newUserId) {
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

        // 電文の監視装置IDが情報転送装置ユニットIDになります。
        ps.setString(1, param.getSotiId().getValue());
        // 電文の警報識別詳細CDが警報識別詳細CDになります。
        ps.setLong(2, param.getKeihoSistCd().getValue());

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

            // 返却領域に設定する。
            // 状態変化通知のグループに直接取得値をセットします。
            // ここでセットしていない項目はnullのままです。
            AlarmStatChgGroup group = new AlarmStatChgGroup();

            group.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));                // ブロック支店CD
            group.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));                // 県域支店CD
            group.setScCd(rsWrap.getIntNull("A_SC_CD"));                      // サービスセンタCD
            group.setBillId(rsWrap.getString("A_BILL_ID"));                   // ビルID
            group.setGenId(rsWrap.getLongNull("A_KEIHO_ID"));                 // 発生警報ID
            group.setHeHuFlg(HeHuFlgConstants.GENERATING);                    // 発生・復旧フラグ = "発生"
            group.setSotiId(rsWrap.getString("A_SOTI_ID"));                   // 監視装置ID
            group.setSSisnkaiCd(rsWrap.getIntNull("A_SISNKAI_CD"));           // 監視設備資産管理会社CD
            group.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));          // 新設試験中モードフラグ
            group.setKeihoSibtCd(rsWrap.getIntNull("A_KEIHO_SIBT_CD"));       // 警報識別CD
            group.setKeihoSistCd(rsWrap.getIntNull("A_KEIHO_SIST_CD"));       // 警報識別詳細CD
            group.setKeihousbtCd(rsWrap.getIntNull("A_KEIHOUSBT_CD"));        // 警報種別CD
            group.setKeihouCd(rsWrap.getIntNull("A_KEIHOU_CD"));              // 警報内容CD
            group.setTikitansisbtCd(rsWrap.getIntNull("A_TIKITANSISBT_CD"));  // 地気端子種別CD

            ret.add(group);
        }

        return ret;
    }

}

/*
 * $Log: BkupUnitTrblStatChgInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
