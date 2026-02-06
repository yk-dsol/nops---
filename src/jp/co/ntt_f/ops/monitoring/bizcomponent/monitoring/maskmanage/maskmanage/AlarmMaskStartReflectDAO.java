package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスクの開始を監視装置状態管理Enに反映するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/11/17 CWK2-0143 対応。
 *            2006/02/20 CWK2-0116SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/2/20 植田 篤 CWK2-0116SI3 バグ修正
 */
final class AlarmMaskStartReflectDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskStartReflectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク開始状態反映クラス";

    /**
     * ヒント句です。
     */
    //CWK2-0116SI3 修正行
    // private static final String HINT = DBUtil.createUpdHint("", "AlarmMaskStartReflectDAO");
    private static final String HINT =
        DBUtil.createUpdHint("INDEX(E_SOTI_POS_MNG E_SOTI_POS_MNG_P)", "AlarmMaskStartReflectDAO");

    /**
     * 更新用のSQL文です。
     */
    private static final String UPDATE_SQL =
        "UPDATE " + HINT + " E_SOTI_POS_MNG"
          + " SET A_KEIHO_MASK_POS_FLG = ?"     // 1 警報マスク状態フラグ
             + ", A_REC_TIMESTAMP = SYSDATE"    // レコード更新日時
             + ", A_REC_UPDATE_ID = '" + FunctionConstants.MSK_MANAGE_ID + "'"  // レコード更新者 = 機能ID
        + " WHERE A_SOTI_ID"

              //CWK2-0116SI3 修正開始
              //+ " IN ( SELECT /*+ INDEX(E_SOTI_POS_MNG E_SOTI_POS_MNG_P)*/"
              + " IN ( SELECT /*+ INDEX(E_SOTI_POS_MNG E_SOTI_POS_MNG_P)"
                              + " INDEX(E_KEIHO_MASK_MNG E_KEIHO_MASK_MNG_U1)"
                              + " INDEX(E_SOTI E_SOTI_N2)"
                              + " USE_NL(E_SOTI E_KEIHO_MASK_MNG E_SOTI_POS_MNG) */"
              //CWK2-0116SI3 修正終了

                          + " E_KEIHO_MASK_MNG.A_SOTI_ID"           // 監視装置ID
                     + " FROM E_SOTI,"                // 監視装置E
                          + " E_KEIHO_MASK_MNG,"      // 警報マスク管理E
                          + " E_SOTI_POS_MNG"         // 監視装置状態管理E
                    + " WHERE E_SOTI.A_SOTI_ID = E_KEIHO_MASK_MNG.A_SOTI_ID"   // 結合キー: 監視装置ID
                      + " AND E_SOTI.A_SOTI_ID = E_SOTI_POS_MNG.A_SOTI_ID"     // 結合キー: 監視装置ID
                      + " AND E_SOTI.A_BILL_ID = ?"        // 2 ビルID
                      + " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON               // "現用データ"
                      + " AND E_KEIHO_MASK_MNG.A_JYOTAI_KBN_CD = " + JyotaiKbnCdConstants.SETUP  // 状態区分CD = "設定日時"
                      + " AND E_KEIHO_MASK_MNG.A_SET_KAI_DT <= ?"       // 3 設定/解除日時
                      + " AND E_SOTI_POS_MNG.A_KEIHO_MASK_POS_FLG"
                            + " = " + KeihoMskPosFlgConstants.FLG_NOT_MSK    // 警報マスク状態フラグ = "マスクなし"
                 + " )";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskStartReflectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public AlarmMaskStartReflectDAO(String newFunctionName, String newUserId) {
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
        return UPDATE_SQL;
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
        // 受け取るの警報マスク開始更新情報です。
        AlarmMaskStartReflectBO param = (AlarmMaskStartReflectBO)bo;

        psWrap.setIntNull(1, param.getKeihoMskPosFlg());   // 1 警報マスク状態フラグ
        psWrap.setString(2, param.getBillId());            // 2 ビルID
        psWrap.setTimestamp(3, param.getTimeoutSysDt());   // 3 設定/解除日時

        return ps;
    }

}

/*
 * $Log: AlarmMaskStartReflectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
