package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 待ちタイムアウト対象警報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/05/02 CWK2-0187 PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/05/02 伴 宏瑛 CWK2-0187 PT バグ修正
 */
final class WaitingTimeoutAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WaitingTimeoutAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "待ちタイムアウト対象警報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "WaitingTimeoutAlarmGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL =
    // CWK2-0187 PT 修正開始
    //    "SELECT " + HINT
    //    +       " E_MATI_TIMER.A_YOKUSISBT_CD,"     //  1 待ち種別CD
    //    +       " E_MATI_TIMER.A_MATI_TIMEOUT_DT,"  //  2 待ちタイムアウト日時
    //    +       " E_MATI_TIMER.A_GEN_ID,"           //  3 発生警報ID
    //    +       " NULL AS A_RECV_ID,"               //  4 復旧警報ID(=NULL)
    //    +       " " + HeHuFlgConstants.GENERATING + " AS HEHU_FLG,"  // 5 "発生"
    //    +       " E_KEIHOR.A_SOTI_ID,"              //  6 監視装置ID
    //    +       " E_KEIHOR.A_SISNKAI_SO_CD,"        //  7 資産管理会社CD(装置)
    //    +       " E_KEIHOR.A_KEIHOU_CD,"            //  8 警報内容CD
    //    +       " E_KEIHOR.A_KEIHOUSBT_CD,"         //  9 警報種別CD
    //    +       " E_KEIHOR.A_KEIHO_SIBT_CD,"        // 10 警報識別CD
    //    +       " E_KEIHOR.A_KEIHO_SIST_CD,"        // 11 警報識別詳細CD
    //    +       " E_KEIHOR.A_TIKITANSISBT_CD,"      // 12 地気端子種別CD
    //    +       " E_KEIHOR.A_ENSIKEN_FLG,"          // 13 遠隔試験中フラグ
    //    +       " E_KEIHOR.A_HOUDEN_FLG,"           // 14 放電マスク中フラグ
    //    +       " E_KEIHOR.A_TIDENMSKC_FLG,"        // 15 停電マスク中フラグ
    //    +       " E_KEIHOR.A_KEIHO_MSKC_FLG,"       // 16 警報マスク中フラグ
    //    +       " E_KEIHOR.A_SINSETU_FLG,"          // 17 新設試験中モードフラグ
    //    +       " E_KEIHOR.A_SITEN_CD,"             // 18 ブロック支店CD
    //    +       " E_KEIHOR.A_EIGYO_CD,"             // 19 県域支店CD
    //    +       " E_KEIHOR.A_SC_CD,"                // 20 サービスセンタCD
    //    +       " E_KEIHOR.A_BILL_ID"               // 21 ビルID
    //    +  " FROM E_KEIHOR,"
    //    +       " E_MATI_TIMER"
    //    + " WHERE E_KEIHOR.A_KEIHO_ID = E_MATI_TIMER.A_GEN_ID"   // 結合キー: 発生警報ID
    //    +   " AND E_MATI_TIMER.A_BILL_ID = ?"            // パラメータ1: ビルID
    //    +   " AND E_MATI_TIMER.A_MATI_TIMEOUT_DT <= ?"   // パラメータ2: 待ちタイムアウト日時
    //
    //    + " UNION ALL"
    //
    //    + " SELECT E_MATI_TIMER.A_YOKUSISBT_CD,"     //  1 待ち種別CD
    //    +        " E_MATI_TIMER.A_MATI_TIMEOUT_DT,"  //  2 待ちタイムアウト日時
    //    +        " E_MATI_TIMER.A_GEN_ID,"           //  3 発生警報ID
    //    +        " E_MATI_TIMER.A_RECV_ID,"          //  4 復旧警報ID
    //    +        " " + HeHuFlgConstants.RESTORATION + " AS HEHU_FLG,"  // 5 "復旧"
    //    +        " E_KEIHOR.A_SOTI_ID,"              //  6 監視装置ID
    //    +        " E_KEIHOR.A_SISNKAI_SO_CD,"        //  7 資産管理会社CD(装置)
    //    +        " E_KEIHOR.A_KEIHOU_CD,"            //  8 警報内容CD
    //    +        " E_KEIHOR.A_KEIHOUSBT_CD,"         //  9 警報種別CD
    //    +        " E_KEIHOR.A_KEIHO_SIBT_CD,"        // 10 警報識別CD
    //    +        " E_KEIHOR.A_KEIHO_SIST_CD,"        // 11 警報識別詳細CD
    //    +        " E_KEIHOR.A_TIKITANSISBT_CD,"      // 12 地気端子種別CD
    //    +        " E_KEIHOR.A_ENSIKEN_FLG,"          // 13 遠隔試験中フラグ
    //    +        " E_KEIHOR.A_HOUDEN_FLG,"           // 14 放電マスク中フラグ
    //    +        " E_KEIHOR.A_TIDENMSKC_FLG,"        // 15 停電マスク中フラグ
    //    +        " E_KEIHOR.A_KEIHO_MSKC_FLG,"       // 16 警報マスク中フラグ
    //    +        " E_KEIHOR.A_SINSETU_FLG,"          // 17 新設試験中モードフラグ
    //    +        " E_KEIHOR.A_SITEN_CD,"             // 18 ブロック支店CD
    //    +        " E_KEIHOR.A_EIGYO_CD,"             // 19 県域支店CD
    //    +        " E_KEIHOR.A_SC_CD,"                // 20 サービスセンタCD
    //    +        " E_KEIHOR.A_BILL_ID"               // 21 ビルID
    //    +   " FROM E_KEIHOR,"
    //    +        " E_MATI_TIMER"
    //    +  " WHERE E_KEIHOR.A_KEIHO_ID = E_MATI_TIMER.A_RECV_ID"   // 結合キー: 復旧警報ID
    //    +    " AND E_MATI_TIMER.A_RECV_ID IS NOT NULL"
    //    +    " AND E_MATI_TIMER.A_BILL_ID = ?"             // パラメータ3: ビルID
    //    +    " AND E_MATI_TIMER.A_MATI_TIMEOUT_DT <= ?";   // パラメータ4: 待ちタイムアウト日時
    // CWK2-0187 PT 修正終了
           "SELECT " + HINT
        +        " E_MATI_TIMER.A_YOKUSISBT_CD,"     //  1 待ち種別CD
        +        " E_MATI_TIMER.A_MATI_TIMEOUT_DT,"  //  2 待ちタイムアウト日時
        +        " E_MATI_TIMER.A_GEN_ID,"           //  3 発生警報ID
        +        " NULL AS A_RECV_ID,"               //  4 復旧警報ID(=NULL)
        +        " " + HeHuFlgConstants.GENERATING + " AS HEHU_FLG,"    // 5 "発生"
        +        " E_KEIHO.A_SOTI_ID,"               //  6 監視装置ID
        +        " E_KEIHOR.A_SISNKAI_SO_CD,"        //  7 資産管理会社CD(装置)
        +        " E_KEIHO.A_KEIHOU_CD,"             //  8 警報内容CD
        +        " E_KEIHO.A_KEIHOUSBT_CD,"          //  9 警報種別CD
        +        " E_KEIHO.A_KEIHO_SIBT_CD,"         // 10 警報識別CD
        +        " E_KEIHO.A_KEIHO_SIST_CD,"         // 11 警報識別詳細CD
        +        " E_KEIHO.A_TIKITANSISBT_CD,"       // 12 地気端子種別CD
        +        " E_KEIHO.A_ENSIKEN_FLG,"           // 13 遠隔試験中フラグ
        +        " E_KEIHO.A_HOUDEN_FLG,"            // 14 放電マスク中フラグ
        +        " E_KEIHO.A_TIDENMSKC_FLG,"         // 15 停電マスク中フラグ
        +        " E_KEIHO.A_KEIHO_MSKC_FLG,"        // 16 警報マスク中フラグ
        +        " E_KEIHO.A_SINSETU_FLG,"           // 17 新設試験中モードフラグ
        +        " E_KEIHO.A_SITEN_CD,"              // 18 ブロック支店CD
        +        " E_KEIHO.A_EIGYO_CD,"              // 19 県域支店CD
        +        " E_KEIHO.A_SC_CD,"                 // 20 サービスセンタCD
        +        " E_KEIHO.A_BILL_ID"                // 21 ビルID
        +   " FROM E_KEIHOR,"
        +        " E_KEIHO,"
        +        " E_MATI_TIMER"
        +  " WHERE E_KEIHOR.A_KEIHO_ID = E_MATI_TIMER.A_GEN_ID"     // 結合キー: 発生警報ID
        +    " AND E_KEIHO.A_KEIHO_ID = E_MATI_TIMER.A_GEN_ID"
        +    " AND E_MATI_TIMER.A_RECV_ID IS NULL"
        +    " AND E_MATI_TIMER.A_BILL_ID = ?"            // パラメータ1: ビルID
        +    " AND E_MATI_TIMER.A_MATI_TIMEOUT_DT <= ?"   // パラメータ2: 待ちタイムアウト日時

        + " UNION ALL"

        + " SELECT"
        +        " E_MATI_TIMER.A_YOKUSISBT_CD,"     //  1 待ち種別CD
        +        " E_MATI_TIMER.A_MATI_TIMEOUT_DT,"  //  2 待ちタイムアウト日時
        +        " E_MATI_TIMER.A_GEN_ID,"           //  3 発生警報ID
        +        " NULL AS A_RECV_ID,"               //  4 復旧警報ID(=NULL)
        +        " " + HeHuFlgConstants.GENERATING + " AS HEHU_FLG,"    // 5 "発生"
        +        " E_KEIHOR.A_SOTI_ID,"              //  6 監視装置ID
        +        " E_KEIHOR.A_SISNKAI_SO_CD,"        //  7 資産管理会社CD(装置)
        +        " E_KEIHOR.A_KEIHOU_CD,"            //  8 警報内容CD
        +        " E_KEIHOR.A_KEIHOUSBT_CD,"         //  9 警報種別CD
        +        " E_KEIHOR.A_KEIHO_SIBT_CD,"        // 10 警報識別CD
        +        " E_KEIHOR.A_KEIHO_SIST_CD,"        // 11 警報識別詳細CD
        +        " E_KEIHOR.A_TIKITANSISBT_CD,"      // 12 地気端子種別CD
        +        " E_KEIHOR.A_ENSIKEN_FLG,"          // 13 遠隔試験中フラグ
        +        " E_KEIHOR.A_HOUDEN_FLG,"           // 14 放電マスク中フラグ
        +        " E_KEIHOR.A_TIDENMSKC_FLG,"        // 15 停電マスク中フラグ
        +        " E_KEIHOR.A_KEIHO_MSKC_FLG,"       // 16 警報マスク中フラグ
        +        " E_KEIHOR.A_SINSETU_FLG,"          // 17 新設試験中モードフラグ
        +        " E_KEIHOR.A_SITEN_CD,"             // 18 ブロック支店CD
        +        " E_KEIHOR.A_EIGYO_CD,"             // 19 県域支店CD
        +        " E_KEIHOR.A_SC_CD,"                // 20 サービスセンタCD
        +        " E_KEIHOR.A_BILL_ID"               // 21 ビルID
        +   " FROM E_KEIHOR,"
        +        " E_MATI_TIMER"
        +  " WHERE E_KEIHOR.A_KEIHO_ID = E_MATI_TIMER.A_RECV_ID"    // 結合キー: 復旧警報ID
        +    " AND E_MATI_TIMER.A_RECV_ID IS NOT NULL"
        +    " AND E_MATI_TIMER.A_BILL_ID = ?"            // パラメータ3: ビルID
        +    " AND E_MATI_TIMER.A_MATI_TIMEOUT_DT <= ?"   // パラメータ4: 待ちタイムアウト日時

        + " UNION ALL"

        + " SELECT"
        +        " E_MATI_TIMER.A_YOKUSISBT_CD,"     //  1 待ち種別CD
        +        " E_MATI_TIMER.A_MATI_TIMEOUT_DT,"  //  2 待ちタイムアウト日時
        +        " E_MATI_TIMER.A_GEN_ID,"           //  3 発生警報ID
        +        " E_MATI_TIMER.A_RECV_ID,"          //  4 復旧警報ID
        +        " " + HeHuFlgConstants.RESTORATION + " AS HEHU_FLG,"   // 5 "復旧"
        +        " E_KEIHOR.A_SOTI_ID,"              //  6 監視装置ID
        +        " E_KEIHOR.A_SISNKAI_SO_CD,"        //  7 資産管理会社CD(装置)
        +        " E_KEIHOR.A_KEIHOU_CD,"            //  8 警報内容CD
        +        " E_KEIHOR.A_KEIHOUSBT_CD,"         //  9 警報種別CD
        +        " E_KEIHOR.A_KEIHO_SIBT_CD,"        // 10 警報識別CD
        +        " E_KEIHOR.A_KEIHO_SIST_CD,"        // 11 警報識別詳細CD
        +        " E_KEIHOR.A_TIKITANSISBT_CD,"      // 12 地気端子種別CD
        +        " E_KEIHOR.A_ENSIKEN_FLG,"          // 13 遠隔試験中フラグ
        +        " E_KEIHOR.A_HOUDEN_FLG,"           // 14 放電マスク中フラグ
        +        " E_KEIHOR.A_TIDENMSKC_FLG,"        // 15 停電マスク中フラグ
        +        " E_KEIHOR.A_KEIHO_MSKC_FLG,"       // 16 警報マスク中フラグ
        +        " E_KEIHOR.A_SINSETU_FLG,"          // 17 新設試験中モードフラグ
        +        " E_KEIHOR.A_SITEN_CD,"             // 18 ブロック支店CD
        +        " E_KEIHOR.A_EIGYO_CD,"             // 19 県域支店CD
        +        " E_KEIHOR.A_SC_CD,"                // 20 サービスセンタCD
        +        " E_KEIHOR.A_BILL_ID"               // 21 ビルID
        +   " FROM E_KEIHOR,"
        +        " E_MATI_TIMER"
        +  " WHERE E_KEIHOR.A_KEIHO_ID = E_MATI_TIMER.A_RECV_ID"    // 結合キー: 復旧警報ID
        +    " AND E_MATI_TIMER.A_RECV_ID IS NOT NULL"
        +    " AND E_MATI_TIMER.A_BILL_ID = ?"             // パラメータ5: ビルID
        +    " AND E_MATI_TIMER.A_MATI_TIMEOUT_DT <= ?";   // パラメータ6: 待ちタイムアウト日時


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WaitingTimeoutAlarmGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public WaitingTimeoutAlarmGetDAO(String newFunctionName, String newUserId) {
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

        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        // 受け取るのはタイムアウト判定情報です。
        TimeoutJudgeInfoBO param = (TimeoutJudgeInfoBO)bo;

        wrap.setString(1, param.getBillId());            // 1 ビルID
        wrap.setTimestamp(2, param.getTimeoutSysDt());   // 2 待ちタイムアウト日時
        wrap.setString(3, param.getBillId());            // 3 ビルID
        wrap.setTimestamp(4, param.getTimeoutSysDt());   // 4 待ちタイムアウト日時
        // CWK2-0187 PT 追加開始
        wrap.setString(5, param.getBillId());            // 5 ビルID
        wrap.setTimestamp(6, param.getTimeoutSysDt());   // 6 待ちタイムアウト日時
        // CWK2-0187 PT 追加終了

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

        List ret = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        while (rsWrap.next()) {

            WaitingTimeoutAlarmInfoBO row = new WaitingTimeoutAlarmInfoBO();
            row.setYokusiSbtCd(rsWrap.getIntNull("A_YOKUSISBT_CD"));         //  1 待ち種別CD
            row.setMatiTimeoutDt(rsWrap.getTimestamp("A_MATI_TIMEOUT_DT"));  //  2 待ちタイムアウト日時

            UdgenAlarmInfoBO udgen = new UdgenAlarmInfoBO();
            udgen.setGenId(rsWrap.getLongNull("A_GEN_ID"));                  //  3 発生警報ID
            udgen.setRecvId(rsWrap.getLongNull("A_RECV_ID"));                //  4 復旧警報ID
            udgen.setHehuFlg(rsWrap.getIntNull("HEHU_FLG"));                 //  5 発生・復旧フラグ
            udgen.setSotiId(rsWrap.getString("A_SOTI_ID"));                  //  6 監視装置ID
            udgen.setSisnkaiCd(rsWrap.getIntNull("A_SISNKAI_SO_CD"));        //  7 資産管理会社CD(装置)
            udgen.setKeihouCd(rsWrap.getIntNull("A_KEIHOU_CD"));             //  8 警報内容CD
            udgen.setKeihouSbtCd(rsWrap.getIntNull("A_KEIHOUSBT_CD"));       //  9 警報種別CD
            udgen.setKeihoSibtCd(rsWrap.getIntNull("A_KEIHO_SIBT_CD"));      // 10 警報識別CD
            udgen.setKeihoSistCd(rsWrap.getIntNull("A_KEIHO_SIST_CD"));      // 11 警報識別詳細CD
            udgen.setTikitansiSbtCd(rsWrap.getIntNull("A_TIKITANSISBT_CD")); // 12 地気端子種別CD
            udgen.setEnsikenFlg(rsWrap.getIntNull("A_ENSIKEN_FLG"));         // 13 遠隔試験中フラグ
            udgen.setHoudenFlg(rsWrap.getIntNull("A_HOUDEN_FLG"));           // 14 放電マスク中フラグ
            udgen.setTidenMskcFlg(rsWrap.getIntNull("A_TIDENMSKC_FLG"));     // 15 停電マスク中フラグ
            udgen.setKeihoMskcFlg(rsWrap.getIntNull("A_KEIHO_MSKC_FLG"));    // 16 警報マスク中フラグ
            udgen.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));         // 17 新設試験中モードフラグ
            udgen.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));               // 18 ブロック支店CD
            udgen.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));               // 19 県域支店CD
            udgen.setScCd(rsWrap.getIntNull("A_SC_CD"));                     // 20 サービスセンタCD
            udgen.setBillId(rsWrap.getString("A_BILL_ID"));                  // 21 ビルID

            row.setUdgenAlarm(udgen);
            ret.add(row);
        }

        return ret;
    }

}

/*
 * $Log: WaitingTimeoutAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
