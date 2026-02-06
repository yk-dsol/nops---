package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置試験警報の発生・復旧により、状態変化の対象となる警報の情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/02/07 CWK2-0035 SI3 対応。
 *            2006/03/14 CWK2-0187 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class EquipTestStatChgInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipTestStatChgInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置試験状態変化警報情報取得クラス";

    /**
     * ヒント句です。
     */
    // CWK2-0187 SI3 修正開始
    //private static final String HINT
    //    = DBUtil.createSelHint("", "EquipTestStatChgInfoGetDAO");
    private static final String HINT
        = DBUtil.createSelHint("USE_NL(E_KEIHO E_XFER E_XFERUNIT E_SOTI) INDEX(E_KEIHO E_KEIHO_N2)"
                + " INDEX(E_XFER E_XFER_N2) INDEX(E_SOTI E_SOTI_N1) INDEX(E_XFERUNIT E_XFERUNIT_N1)",
                "EquipTestStatChgInfoGetDAO");
    // CWK2-0187 SI3 修正終了

    /**
     *  SQLの固定部です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
        +      " E_KEIHO.A_SITEN_CD,"         //  1 ブロック支店CD
        +      " E_KEIHO.A_EIGYO_CD,"         //  2 県域支店CD
        +      " E_KEIHO.A_SC_CD,"            //  3 サービスセンタCD
        +      " E_KEIHO.A_BILL_ID,"          //  4 ビルID
        +      " E_KEIHO.A_KEIHO_ID,"         //  5 警報ID
        +      " E_KEIHO.A_SOTI_ID,"          //  6 監視装置ID
        +      " DECODE(E_XFER.A_SISNKAI_CD,"
        +        " NULL, DECODE(E_XFERUNIT.A_SISNKAI_CD,"
        +                " NULL, E_SOTI.A_SISNKAI_CD,"
        +                " E_XFERUNIT.A_SISNKAI_CD),"
        +        " E_XFER.A_SISNKAI_CD) AS SISNKAI_CD," // 7 資産管理会社CD
        +      " E_KEIHO.A_SINSETU_FLG,"      //  8 新設試験中モードフラグ
        +      " E_KEIHO.A_KEIHO_SIBT_CD,"    //  9 警報識別CD
        +      " E_KEIHO.A_KEIHO_SIST_CD,"    // 10 警報識別詳細CD
        +      " E_KEIHO.A_KEIHOUSBT_CD,"     // 11 警報種別CD
        +      " E_KEIHO.A_KEIHOU_CD,"        // 12 警報内容CD
        +      " E_KEIHO.A_TIKITANSISBT_CD"   // 13 地気端子種別CD
        + " FROM E_KEIHO,"        // 発生中警報E
        +      " E_XFER,"         // 情報転送装置E
        +      " E_XFERUNIT,"     // 情報転送装置ユニットE
        +      " E_SOTI"          // 監視装置E
        + " WHERE E_KEIHO.A_SOTI_ID = E_XFER.A_XFER_ID(+)"
        +   " AND E_KEIHO.A_SOTI_ID = E_XFERUNIT.A_XFERUNIT_ID(+)"
        +   " AND E_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID(+)"
        +   " AND E_KEIHO.A_KEIHOUSBT_CD IN ("               // 警報種別CD
        +           KeihouSbtCdConstants.SMJ + ","           // "SMJ"
        +           KeihouSbtCdConstants.MJ + ","            // "MJ"
        +           KeihouSbtCdConstants.MN + ","            // "MN"
        +           KeihouSbtCdConstants.ST + ","            // "ST"
        +           KeihouSbtCdConstants.POWER_FAILURE + "," // "停電"
        +           KeihouSbtCdConstants.COMM_TROUBLE + ")"  // "通信異常"
        +   " AND E_XFER.A_GENYOU_FLG(+)     = " + GenyouFlgConstants.FLAG_ON
        +   " AND E_XFERUNIT.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        +   " AND E_SOTI.A_GENYOU_FLG(+)     = " + GenyouFlgConstants.FLAG_ON
        +   " AND (";

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipTestStatChgInfoGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public EquipTestStatChgInfoGetDAO(String newUserId) {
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

        // BOから検索対象となる監視装置の件数を取得します。
        int sotiNum = ((EquipStatSrchKeyBO)bo).getSotiIdSet().size();

        selectSQL = new StringBuffer();
        selectSQL.append(SELECT_SQL);

        for (int i = 0; i < sotiNum; i++) {
            if (i == 0) {
                selectSQL.append("E_KEIHO.A_SOTI_ID = ?");      // 1件目
            } else {
                selectSQL.append(" OR E_KEIHO.A_SOTI_ID = ?");  // 2件目以降
            }
        }

        selectSQL.append(")");

        return selectSQL.toString();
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

        // 受け取るのは設備状態検索キー情報です。
        HashSet sotiIdSet = ((EquipStatSrchKeyBO)bo).getSotiIdSet();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        int paramIndex = 1;
        Iterator it = sotiIdSet.iterator();
        while (it.hasNext()) {

            psWrap.setString(paramIndex, (String)it.next());
            paramIndex++;
        }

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

            group.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));  //  3 ブロック支店CD
            group.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));  //  4 県域支店CD
            group.setScCd(rsWrap.getIntNull("A_SC_CD"));        //  5 サービスセンタCD
            group.setBillId(rsWrap.getString("A_BILL_ID"));     //  6 ビルID
            group.setGenId(rsWrap.getLongNull("A_KEIHO_ID"));   //  7 発生警報ID
            group.setHeHuFlg(HeHuFlgConstants.GENERATING);      //  9 発生・復旧フラグ = "発生"
            group.setSotiId(rsWrap.getString("A_SOTI_ID"));     // 10 監視装置ID
            group.setSSisnkaiCd(rsWrap.getIntNull("SISNKAI_CD"));       // 11 監視設備資産管理会社CD
            group.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));    // 14 新設試験中モードフラグ
            group.setKeihoSibtCd(rsWrap.getIntNull("A_KEIHO_SIBT_CD")); // 25 警報識別CD
            group.setKeihoSistCd(rsWrap.getIntNull("A_KEIHO_SIST_CD")); // 26 警報識別詳細CD
            group.setKeihousbtCd(rsWrap.getIntNull("A_KEIHOUSBT_CD"));  // 27 警報種別CD
            group.setKeihouCd(rsWrap.getIntNull("A_KEIHOU_CD"));        // 28 警報内容CD
            group.setTikitansisbtCd(rsWrap.getIntNull("A_TIKITANSISBT_CD"));  // 29 地気端子種別CD

            ret.add(group);
        }

        return ret;
    }

}

/*
 * $Log: EquipTestStatChgInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
