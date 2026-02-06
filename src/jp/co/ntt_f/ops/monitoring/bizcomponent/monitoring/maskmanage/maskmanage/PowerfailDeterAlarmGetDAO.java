package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電マスク中の抑止対象警報を取得するクラスです。</p>
 * <p>[詳 細] 検索キーは <li>ビルＩＤ</li> です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class PowerfailDeterAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailDeterAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電マスク中抑止対象警報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "PowerfailDeterAlarmGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
              + " E_KEIHO.A_KEIHO_ID,"            //  1 警報ID
              + " E_KEIHO.A_SOTI_ID,"             //  2 監視装置ID
              + " E_SOTI.A_SISNKAI_CD,"           //  3 資産管理会社CD
              + " E_KEIHO.A_KEIHOU_CD,"           //  4 警報内容CD
              + " E_KEIHO.A_KEIHOUSBT_CD,"        //  5 警報種別CD
              + " E_KEIHO.A_KEIHO_SIBT_CD,"       //  6 警報識別CD
              + " E_KEIHO.A_KEIHO_SIST_CD,"       //  7 警報識別詳細CD
              + " E_KEIHO.A_TIKITANSISBT_CD,"     //  8 地気端子種別CD
              + " E_KEIHO.A_ENSIKEN_FLG,"         //  9 遠隔試験中フラグ
              + " E_KEIHO.A_HOUDEN_FLG,"          // 10 放電マスク中フラグ
              + " E_KEIHO.A_KEIHO_MSKC_FLG,"      // 11 警報マスク中フラグ
              + " E_KEIHO.A_SITEN_CD,"            // 12 ブロック支店CD
              + " E_KEIHO.A_EIGYO_CD,"            // 13 県域支店CD
              + " E_KEIHO.A_SC_CD,"               // 14 サービスセンタCD
              + " E_KEIHO.A_BILL_ID,"             // 15 ビルID
              + " E_KEIHO.A_SINSETU_FLG"          // 16 新設中試験モードフラグ
         + " FROM E_KEIHO,"       // 発生中警報E
              + " E_SOTI"         // 監視装置E
        + " WHERE E_KEIHO.A_SOTI_ID  = E_SOTI.A_SOTI_ID"
          + " AND E_KEIHO.A_BILL_ID = ?"                   // パラメータ1: ビルID
          + " AND E_KEIHO.A_TIDENMSKC_FLG = " + TidenMskPosFlgConstants.FLAG_ON   // "マスク中"
          + " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;           // "現用データ"


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailDeterAlarmGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailDeterAlarmGetDAO(String newFunctionName, String newUserId) {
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

        while (rsWrap.next()) {
            UdgenAlarmInfoBO row = new UdgenAlarmInfoBO();

            row.setGenId(rsWrap.getLongNull("A_KEIHO_ID"));                //  1 警報ID
            row.setSotiId(rsWrap.getString("A_SOTI_ID"));                  //  2 監視装置ID
            row.setSisnkaiCd(rsWrap.getIntNull("A_SISNKAI_CD"));           //  3 監視設備資産管理会社CD
            row.setKeihouCd(rsWrap.getIntNull("A_KEIHOU_CD"));             //  4 警報内容CD
            row.setKeihouSbtCd(rsWrap.getIntNull("A_KEIHOUSBT_CD"));       //  5 警報種別CD
            row.setKeihoSibtCd(rsWrap.getIntNull("A_KEIHO_SIBT_CD"));      //  6 警報識別CD
            row.setKeihoSistCd(rsWrap.getIntNull("A_KEIHO_SIST_CD"));      //  7 警報識別詳細CD
            row.setTikitansiSbtCd(rsWrap.getIntNull("A_TIKITANSISBT_CD")); //  8 地気端子種別CD
            row.setEnsikenFlg(rsWrap.getIntNull("A_ENSIKEN_FLG"));         //  9 遠隔試験中フラグ
            row.setHoudenFlg(rsWrap.getIntNull("A_HOUDEN_FLG"));           // 10 放電マスク中フラグ
            row.setKeihoMskcFlg(rsWrap.getIntNull("A_KEIHO_MSKC_FLG"));    // 11 警報マスク中フラグ
            row.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));               // 12 ブロック支店CD
            row.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));               // 13 県域支店CD
            row.setScCd(rsWrap.getIntNull("A_SC_CD"));                     // 14 サービスセンタCD
            row.setBillId(rsWrap.getString("A_BILL_ID"));                  // 15 ビルID
            row.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));         // 16 新設試験中モードフラグ

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: PowerfailDeterAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
