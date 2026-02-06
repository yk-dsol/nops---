package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokusiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 放電待ち中警報(発生中/復旧済)の情報を警報履歴Eから取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/02/07 CWK2-0040 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class DischargeWaitingAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DischargeWaitingAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "放電待ち中警報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("USE_NL(E_MATI_TIMER E_KEIHOR) INDEX(E_MATI_TIMER E_MATI_TIMER_N1)"
                + " INDEX(E_KEIHOR E_KEIHOR_P)", "DischargeWaitingAlarmGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
        +       " E_MATI_TIMER.A_GEN_ID,"         //  1 発生警報ID
        +       " NULL AS A_RECV_ID,"             //  2 復旧警報ID(=NULL)
        +       " " + HeHuFlgConstants.GENERATING + " AS HEHU_FLG,"  // 3 "発生"
        +       " E_KEIHOR.A_SOTI_ID,"            //  4 監視装置ID
        +       " E_KEIHOR.A_SISNKAI_SO_CD,"      //  5 資産管理会社CD(装置)
        +       " E_KEIHOR.A_KEIHOU_CD,"          //  6 警報内容CD
        +       " E_KEIHOR.A_KEIHOUSBT_CD,"       //  7 警報種別CD
        +       " E_KEIHOR.A_KEIHO_SIBT_CD,"      //  8 警報識別CD
        +       " E_KEIHOR.A_KEIHO_SIST_CD,"      //  9 警報識別詳細CD
        +       " E_KEIHOR.A_TIKITANSISBT_CD,"    // 10 地気端子種別CD
        +       " E_KEIHOR.A_ENSIKEN_FLG,"        // 11 遠隔試験中フラグ
        +       " E_KEIHOR.A_HOUDEN_FLG,"         // 12 放電マスク中フラグ
        +       " E_KEIHOR.A_TIDENMSKC_FLG,"      // 13 停電マスク中フラグ
        +       " E_KEIHOR.A_KEIHO_MSKC_FLG,"     // 14 警報マスク中フラグ
        +       " E_KEIHOR.A_SINSETU_FLG,"        // 15 新設試験中モードフラグ
        +       " E_KEIHOR.A_SITEN_CD,"           // 16 ブロック支店CD
        +       " E_KEIHOR.A_EIGYO_CD,"           // 17 県域支店CD
        +       " E_KEIHOR.A_SC_CD,"              // 18 サービスセンタCD
        +       " E_KEIHOR.A_BILL_ID"             // 19 ビルID
        +  " FROM E_KEIHOR,"
        +       " E_MATI_TIMER"
        + " WHERE E_KEIHOR.A_KEIHO_ID = E_MATI_TIMER.A_GEN_ID"   // 結合キー: 発生警報ID
        +   " AND E_KEIHOR.A_SOTI_ID = ?"              // パラメータ1: 監視装置ID
        +   " AND E_MATI_TIMER.A_YOKUSISBT_CD = " + YokusiSbtCdConstants.HOUDEN_MATI  // "放電待ち警報"
        +   " AND E_MATI_TIMER.A_BILL_ID = ?"          // パラメータ2: ビルID

        + " UNION ALL"

        + " SELECT /*+ USE_NL(E_MATI_TIMER E_KEIHOR) INDEX(E_MATI_TIMER E_MATI_TIMER_N1)"
        +        " INDEX(E_KEIHOR E_KEIHOR_P) */"
        +        " E_MATI_TIMER.A_GEN_ID,"         //  1 発生警報ID
        +        " E_MATI_TIMER.A_RECV_ID,"        //  2 復旧警報ID
        +        " " + HeHuFlgConstants.RESTORATION + " AS HEHU_FLG,"  // 3 "復旧"
        +        " E_KEIHOR.A_SOTI_ID,"            //  4 監視装置ID
        +        " E_KEIHOR.A_SISNKAI_SO_CD,"      //  5 資産管理会社CD(装置)
        +        " E_KEIHOR.A_KEIHOU_CD,"          //  6 警報内容CD
        +        " E_KEIHOR.A_KEIHOUSBT_CD,"       //  7 警報種別CD
        +        " E_KEIHOR.A_KEIHO_SIBT_CD,"      //  8 警報識別CD
        +        " E_KEIHOR.A_KEIHO_SIST_CD,"      //  9 警報識別詳細CD
        +        " E_KEIHOR.A_TIKITANSISBT_CD,"    // 10 地気端子種別CD
        +        " E_KEIHOR.A_ENSIKEN_FLG,"        // 11 遠隔試験中フラグ
        +        " E_KEIHOR.A_HOUDEN_FLG,"         // 12 放電マスク中フラグ
        +        " E_KEIHOR.A_TIDENMSKC_FLG,"      // 13 停電マスク中フラグ
        +        " E_KEIHOR.A_KEIHO_MSKC_FLG,"     // 14 警報マスク中フラグ
        +        " E_KEIHOR.A_SINSETU_FLG,"        // 15 新設試験中モードフラグ
        +        " E_KEIHOR.A_SITEN_CD,"           // 16 ブロック支店CD
        +        " E_KEIHOR.A_EIGYO_CD,"           // 17 県域支店CD
        +        " E_KEIHOR.A_SC_CD,"              // 18 サービスセンタCD
        +        " E_KEIHOR.A_BILL_ID"             // 19 ビルID
        +   " FROM E_KEIHOR,"
        +        " E_MATI_TIMER"
        +  " WHERE E_KEIHOR.A_KEIHO_ID = E_MATI_TIMER.A_RECV_ID"   // 結合キー: 復旧警報ID
        +    " AND E_KEIHOR.A_SOTI_ID = ?"              // パラメータ3: 監視装置ID
        +    " AND E_MATI_TIMER.A_RECV_ID IS NOT NULL"
        +    " AND E_MATI_TIMER.A_YOKUSISBT_CD = " + YokusiSbtCdConstants.HOUDEN_MATI  // "放電待ち警報"
        +    " AND E_MATI_TIMER.A_BILL_ID = ?";         // パラメータ4: ビルID


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DischargeWaitingAlarmGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public DischargeWaitingAlarmGetDAO(String newFunctionName, String newUserId) {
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
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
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
        AbstractEditAlarmInfoGroup edit = (AbstractEditAlarmInfoGroup)bo;
        String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();
        String bilId = edit.getAlarmInfoGroup().getBillId().getValue();

        ps.setString(1, sotiId);   // 1 監視装置ID
        ps.setString(2, bilId);    // 2 ビルID
        ps.setString(3, sotiId);   // 3 監視装置ID
        ps.setString(4, bilId);    // 4 ビルID

        return ps;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(rs);

        while (wrap.next()) {
            UdgenAlarmInfoBO row = new UdgenAlarmInfoBO();

            row.setGenId(wrap.getLongNull("A_GEN_ID"));                   //  1 発生警報ID
            row.setRecvId(wrap.getLongNull("A_RECV_ID"));                 //  2 復旧警報ID
            row.setHehuFlg(wrap.getIntNull("HEHU_FLG"));                  //  3 発生・復旧フラグ
            row.setSotiId(wrap.getString("A_SOTI_ID"));                   //  4 監視装置ID
            row.setSisnkaiCd(wrap.getIntNull("A_SISNKAI_SO_CD"));         //  5 監視設備資産管理会社CD
            row.setKeihouCd(wrap.getIntNull("A_KEIHOU_CD"));              //  6 警報内容CD
            row.setKeihouSbtCd(wrap.getIntNull("A_KEIHOUSBT_CD"));        //  7 警報種別CD
            row.setKeihoSibtCd(wrap.getIntNull("A_KEIHO_SIBT_CD"));       //  8 警報識別CD
            row.setKeihoSistCd(wrap.getIntNull("A_KEIHO_SIST_CD"));       //  9 警報識別詳細CD
            row.setTikitansiSbtCd(wrap.getIntNull("A_TIKITANSISBT_CD"));  // 10 地気端子種別CD
            row.setEnsikenFlg(wrap.getIntNull("A_ENSIKEN_FLG"));          // 11 遠隔試験中フラグ
            row.setHoudenFlg(wrap.getIntNull("A_HOUDEN_FLG"));            // 12 放電マスク中フラグ
            row.setTidenMskcFlg(wrap.getIntNull("A_TIDENMSKC_FLG"));      // 13 停電マスク中フラグ
            row.setKeihoMskcFlg(wrap.getIntNull("A_KEIHO_MSKC_FLG"));     // 14 警報マスク中フラグ
            row.setSinsetuFlg(wrap.getIntNull("A_SINSETU_FLG"));          // 15 新設試験中モードフラグ
            row.setSitenCd(wrap.getIntNull("A_SITEN_CD"));                // 16 ブロック支店CD
            row.setEigyoCd(wrap.getIntNull("A_EIGYO_CD"));                // 17 県域支店CD
            row.setScCd(wrap.getIntNull("A_SC_CD"));                      // 18 サービスセンタCD
            row.setBillId(wrap.getString("A_BILL_ID"));                   // 19 ビルID

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: DischargeWaitingAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
