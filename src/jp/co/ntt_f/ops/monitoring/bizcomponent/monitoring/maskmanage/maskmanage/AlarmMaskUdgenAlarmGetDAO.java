package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスク終了対象となる警報マスク中の発生中警報情報を取得するクラスです。</p>
 * <p>[詳 細] 検索キーは(ビルID:BillId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class AlarmMaskUdgenAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskUdgenAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク中発生中警報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AlarmMaskUdgenAlarmGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
              + " E_KEIHO.A_KEIHO_ID,"            //  1 警報ID
              + " E_KEIHO.A_SITEN_CD,"            //  2 ブロック支店CD
              + " E_KEIHO.A_EIGYO_CD,"            //  3 県域支店CD
              + " E_KEIHO.A_SC_CD,"               //  4 サービスセンタCD
              + " E_KEIHO.A_BILL_ID,"             //  5 ビルID
              + " E_KEIHO.A_SOTI_ID,"             //  6 監視装置ID
              + " E_SOTI.A_SISNKAI_CD,"           //  7 資産管理会社CD
              + " E_KEIHO.A_KEIHOU_CD,"           //  8 警報内容CD
              + " E_KEIHO.A_KEIHOUSBT_CD,"        //  9 警報種別CD
              + " E_KEIHO.A_KEIHO_SIBT_CD,"       // 10 警報識別CD
              + " E_KEIHO.A_KEIHO_SIST_CD,"       // 11 警報識別詳細CD
              + " E_KEIHO.A_TIKITANSISBT_CD,"     // 12 地気端子種別CD
              + " E_KEIHO.A_ENSIKEN_FLG,"         // 13 遠隔試験中フラグ
              + " E_KEIHO.A_HOUDEN_FLG,"          // 14 放電マスク中フラグ
              + " E_KEIHO.A_TIDENMSKC_FLG,"       // 15 停電マスク中フラグ
              + " E_KEIHO.A_SINSETU_FLG"          // 16 新設中試験モードフラグ
         + " FROM E_KEIHO,"             // 発生中警報E
              + " E_SOTI,"              // 監視装置E
              + " E_KEIHO_MASK_MNG,"    // 警報マスク管理E
              + " E_SOTI_POS_MNG"       // 監視装置状態管理E
        + " WHERE E_SOTI.A_SOTI_ID = E_KEIHO.A_SOTI_ID"                      // 結合キー: 監視装置ID
          + " AND E_SOTI.A_SOTI_ID = E_KEIHO_MASK_MNG.A_SOTI_ID"             // 結合キー: 監視装置ID
          + " AND E_SOTI.A_SOTI_ID = E_SOTI_POS_MNG.A_SOTI_ID"               // 結合キー: 監視装置ID
          + " AND E_SOTI.A_BILL_ID = ?"                                      // パラメータ1: ビルID
          + " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON       // 現用フラグ = "現用データ"
          + " AND E_KEIHO.A_KEIHO_MSKC_FLG = " + KeihoMskcFlgConstants.MASK  // 警報マスク中フラグ = "マスク中"
          + " AND E_KEIHO_MASK_MNG.A_JYOTAI_KBN_CD = " + JyotaiKbnCdConstants.CANCEL  // 状態区分CD = "解除日時"
          + " AND E_KEIHO_MASK_MNG.A_SET_KAI_DT <= ?"                           // パラメータ2: 設定/解除日時
          + " AND E_SOTI_POS_MNG.A_KEIHO_MASK_POS_FLG = "
                      + KeihoMskPosFlgConstants.FLG_MSK;   // 監視装置状態フラグ = "マスク中"


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskUdgenAlarmGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public AlarmMaskUdgenAlarmGetDAO(String newFunctionName, String newUserId) {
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

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
        // 受け取るのはタイムアウト判定情報です。
        TimeoutJudgeInfoBO param = (TimeoutJudgeInfoBO)bo;

        psWrap.setString(1, param.getBillId());            // 1 ビルID
        psWrap.setTimestamp(2, param.getTimeoutSysDt());   // 2 設定/解除日時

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
            row.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));               //  2 ブロック支店CD
            row.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));               //  3 県域支店CD
            row.setScCd(rsWrap.getIntNull("A_SC_CD"));                     //  4 サービスセンタCD
            row.setBillId(rsWrap.getString("A_BILL_ID"));                  //  5 ビルID
            row.setSotiId(rsWrap.getString("A_SOTI_ID"));                  //  6 監視装置ID
            row.setSisnkaiCd(rsWrap.getIntNull("A_SISNKAI_CD"));           //  7 資産管理会社CD
            row.setKeihouCd(rsWrap.getIntNull("A_KEIHOU_CD"));             //  8 警報内容CD
            row.setKeihouSbtCd(rsWrap.getIntNull("A_KEIHOUSBT_CD"));       //  9 警報種別CD
            row.setKeihoSibtCd(rsWrap.getIntNull("A_KEIHO_SIBT_CD"));      // 10 警報識別CD
            row.setKeihoSistCd(rsWrap.getIntNull("A_KEIHO_SIST_CD"));      // 11 警報識別詳細CD
            row.setTikitansiSbtCd(rsWrap.getIntNull("A_TIKITANSISBT_CD")); // 12 地気端子種別CD
            row.setEnsikenFlg(rsWrap.getIntNull("A_ENSIKEN_FLG"));         // 13 遠隔試験中フラグ
            row.setHoudenFlg(rsWrap.getIntNull("A_HOUDEN_FLG"));           // 14 放電マスク中フラグ
            row.setTidenMskcFlg(rsWrap.getIntNull("A_TIDENMSKC_FLG"));     // 15 停電マスク中フラグ
            row.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));         // 16 新設中試験モードフラグ

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: AlarmMaskUdgenAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
