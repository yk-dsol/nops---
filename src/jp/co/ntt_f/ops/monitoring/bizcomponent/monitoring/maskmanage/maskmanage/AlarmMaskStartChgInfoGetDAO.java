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
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスク開始時にフラグ状態変更通知情報編集処理で使用する情報を取得するクラスです。</p>
 * <p>[詳 細] 検索キーは(ビルID:BillId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/11/17 CWK2-0142 対応。
 *            2006/02/20 CWK2-0115SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/2/20 植田 篤 CWK2-0115SI3 バグ修正
 */
final class AlarmMaskStartChgInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskStartChgInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク開始フラグ状態変更情報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        //CWK2-0115SI3 修正開始
        //DBUtil.createSelHint("INDEX(E_KEIHO_MASK_MNG E_KEIHO_MASK_MNG_U1)"
        //       + " INDEX(E_SOTI_POS_MNG E_SOTI_POS_MNG_P)", "AlarmMaskStartChgInfoGetDAO");
        DBUtil.createSelHint("USE_NL(E_SOTI E_KEIHO_MASK_MNG E_SOTI_POS_MNG)"
               + " INDEX(E_SOTI E_SOTI_N2) INDEX(E_KEIHO_MASK_MNG E_KEIHO_MASK_MNG_U1)"
               + " INDEX(E_SOTI_POS_MNG E_SOTI_POS_MNG_P)", "AlarmMaskStartChgInfoGetDAO");
        //CWK2-0115SI3 修正終了

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
              + " E_SOTI.A_SOTI_ID,"         // 1 監視装置ID
              + " E_SOTI.A_SISNKAI_CD,"      // 2 監視装置E.資産管理会社CD(装置)
              + " E_SOTI.A_SITEN_CD,"        // 3 監視装置E.ブロック支店CD
              + " E_SOTI.A_EIGYO_CD,"        // 4 監視装置E.県域支店CD
              + " E_SOTI.A_SC_CD,"           // 5 監視装置E.サービスセンタCD
              + " E_SOTI.A_BILL_ID,"         // 6 監視装置E.ビルID
              + " E_SOTI.A_SINSETU_FLG"      // 7 監視装置E.新設中試験モードフラグ
         + " FROM E_SOTI,"                // 監視装置E
              + " E_KEIHO_MASK_MNG,"      // 警報マスク管理E
              + " E_SOTI_POS_MNG"         // 監視装置状態管理E
        + " WHERE E_SOTI.A_SOTI_ID = E_KEIHO_MASK_MNG.A_SOTI_ID"                      // 結合キー: 監視装置ID
          + " AND E_SOTI.A_SOTI_ID = E_SOTI_POS_MNG.A_SOTI_ID"                        // 結合キー: 監視装置ID
          + " AND E_SOTI.A_BILL_ID = ?"                                               // パラメータ1: ビルID
          + " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON                // "現用データ"
          + " AND E_KEIHO_MASK_MNG.A_JYOTAI_KBN_CD = " + JyotaiKbnCdConstants.SETUP   // 状態区分CD = "設定日時"
          + " AND E_KEIHO_MASK_MNG.A_SET_KAI_DT <= ?"                                 // パラメータ2: 設定/解除日時
          + " AND E_SOTI_POS_MNG.A_KEIHO_MASK_POS_FLG = "
                      + KeihoMskPosFlgConstants.FLG_NOT_MSK;     // 監視装置状態フラグ = "マスクなし"


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskStartChgInfoGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public AlarmMaskStartChgInfoGetDAO(String newFunctionName, String newUserId) {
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
            FlagStatChgEquipInfoBO row = new FlagStatChgEquipInfoBO();

            row.setSotiId(rsWrap.getString("A_SOTI_ID"));           // 1 監視装置ID
            row.setSisnkaiCd(rsWrap.getIntNull("A_SISNKAI_CD"));    // 2 資産管理会社CD
            row.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));        // 3 ブロック支店CD
            row.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));        // 4 県域支店CD
            row.setScCd(rsWrap.getIntNull("A_SC_CD"));              // 5 サービスセンタCD
            row.setBillId(rsWrap.getString("A_BILL_ID"));           // 6 ビルID
            row.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));  // 7 新設中試験モードフラグ

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: AlarmMaskStartChgInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
