package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdatePublishingParameterBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// CWK2-0130SI4 追加開始
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
// CWK2-0130SI4 追加終了
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ChatteringCancelInfoBO;

/**
 * <p>[概 要] 監視端末の新設中多発警報設定解除情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/11 CWK2-0130SI4 対応。</p>
 * <p>[履 歴] 2006/12/27 v2_2-20 変更<br>
 *            2017/06/08 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 上田 直樹
 * @author 2006/04/11 瀧宮 善正 CWK2-0130SI4 バグ修正
 * @author 2006/12/27 田中 壮一 v2_2-20 変更
 * @author 2017/06/08 陳 ろ III-V1-5-1 変更
 * @see AbstractSelectDAO
 */
public final class SelectChatteringCancelKtermNewEquipDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectChatteringCancelKtermNewEquipDAO.java,v 1.2 2017/06/08 07:22:48 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視端末用新設中多発警報解除対象検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectChatteringCancelKtermNewEquipDAO.class);

    /**
     * ヒント句です。
     */
    //v2_2-20 変更行
    //private static final String HINT = DBUtil.createSelHint("", "SelectChatteringCancelKtermNewEquipDAO");
    private static final String HINT = DBUtil.createSelHint(" LEADING(TERM) USE_NL(CHAT KEIR RSOTI RUSER KOJINUSER) INDEX(TERM E_TERM_P) INDEX(CHAT E_CHATTERING_N2) INDEX(KEIR E_KEIHOR_P) INDEX(RSOTI E_SOTI_N1) ", "SelectChatteringCancelKtermNewEquipDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectChatteringCancelKtermNewEquipDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/08 III-V1-5-1 変更。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // III-V1-5-1 削除行
        //UpdatePublishingParameterBO param = (UpdatePublishingParameterBO)bo;

        StringBuffer sb = new StringBuffer();
        //v2_2-20変更開始
        //sb.append("SELECT ");
        //sb.append(HINT + " ");
        //sb.append("  CHAT.A_CHATTERING_ID ");
        //sb.append(" ,CHAT.A_CHATT_SET_MDT ");
        //sb.append(" ,CHAT.A_KEIHOU_CD ");
        //sb.append(" ,CHAT.A_KEIHOU_NM ");
        //sb.append(" ,CHAT.A_KEIHOUSBT_CD ");
        //sb.append(" ,CHAT.A_KEIHO_SIBT_CD ");
        //sb.append(" ,CHAT.A_KEIHO_SIST_CD ");
        //sb.append(" ,CHAT.A_SOTI_ID ");
        //sb.append(" ,CHAT.A_GEN_ID ");
        //sb.append(" ,CHAT.A_TERM_ID ");
        //sb.append(" ,CHAT.A_SETTEI_COMP_NM ");
        //sb.append(" ,CHAT.A_SETTEI_BUMN_NM ");
        //sb.append(" ,CHAT.A_SETTEI_NM ");
        //sb.append(" ,RUSER.A_SITEN_CD ");
        //sb.append(" ,RUSER.A_USERKBN_CD ");
        //sb.append(" ,NVL(KOJINUSER.A_KOJIN_USER_ID, RUSER.A_USER_ID) A_USER_ID");
        //sb.append(" ,KEIR.A_BILL_ID ");
        //sb.append("FROM ");
        //sb.append("  E_CHATTERING CHAT ");
        //sb.append("  INNER JOIN E_TERM TERM ");
        //sb.append("  ON  CHAT.A_TERM_ID = TERM.A_TERM_ID ");
        //sb.append("  AND ((TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " ");
        //sb.append("  AND (TERM.A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " ");
        //sb.append("  OR   TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ")) ");
        //sb.append("  OR  (TERM.A_TERM_POS_CD = " + TermPosCdConstants.BASIC + " ");
        //sb.append("  AND  TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ")) ");
        //sb.append("  INNER JOIN " + param.getUseSchemaName() + "E_KEIHOR KEIR ");
        //sb.append("  ON CHAT.A_GEN_ID = KEIR.A_KEIHO_ID ");
        //
        //// 監視装置En
        //sb.append("INNER JOIN " + param.getUseSchemaName() + "E_SOTI RSOTI ");
        //sb.append("ON CHAT.A_SOTI_ID = RSOTI.A_SOTI_ID ");
        //sb.append("AND RSOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("AND RSOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " ");
        //
        //// ユーザEn
        //sb.append("LEFT JOIN ( ");
        //sb.append("  SELECT DISTINCT ");
        //sb.append("    A_SITEN_CD ");
        //sb.append("   ,A_USER_ID ");
        //sb.append("   ,A_TERM_ID ");
        //sb.append("   ,A_USERKBN_CD ");
        //sb.append("  FROM E_USER ");
        //sb.append("  WHERE A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " ");
        //sb.append("  AND   A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") RUSER ");
        //sb.append("ON CHAT.A_TERM_ID = RUSER.A_TERM_ID ");
        //sb.append("AND TERM.A_USERKBN_CD =RUSER.A_USERKBN_CD ");
        //
        //// 個人ユーザEn
        //sb.append("LEFT JOIN  ( ");
        //sb.append("  SELECT DISTINCT ");
        //sb.append("    A_TERM_ID ");
        //sb.append("   ,A_KOJIN_USER_ID ");
        //sb.append("  FROM E_KOJIN_USER) KOJINUSER ");
        //sb.append("ON CHAT.A_TERM_ID = KOJINUSER.A_TERM_ID ");
        //
        // 新設中設定からの抽出条件
        // CWK2-0130SI4 修正開始
        //        sb.append("    SELECT ");
        //        sb.append("      A_SOTI_ID ");
        //        sb.append("    FROM E_SINSETU_KANSI SSKAN) SSKAN ");
        //        sb.append("  WHERE CHAT.A_SOTI_ID = SSKAN.A_SOTI_ID) ");
        //sb.append("    SELECT ");
        //sb.append("      A_SOTI_ID, ");
        //sb.append("      A_SETTEI_CD ");
        //sb.append("    FROM E_SINSETU_KANSI SSKAN) SSKAN ");
        //sb.append("  WHERE ");
        //sb.append("    SSKAN.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
        //sb.append("    AND CHAT.A_SOTI_ID = SSKAN.A_SOTI_ID ");
        //sb.append("    OR SSKAN.A_SETTEI_CD = " + SetteiCdConstants.ALL + ") ");
        // CWK2-0130SI4 修正終了

        sb.append(" SELECT ");
        sb.append( HINT + " ");
        sb.append("    CHAT.A_CHATTERING_ID  , ");
        sb.append("    CHAT.A_CHATT_SET_MDT  , ");
        sb.append("    CHAT.A_KEIHOU_CD  , ");
        sb.append("    CHAT.A_KEIHOU_NM  , ");
        sb.append("    CHAT.A_KEIHOUSBT_CD  , ");
        sb.append("    CHAT.A_KEIHO_SIBT_CD  , ");
        sb.append("    CHAT.A_KEIHO_SIST_CD  , ");
        sb.append("    CHAT.A_SOTI_ID  , ");
        sb.append("    CHAT.A_GEN_ID  , ");
        sb.append("    CHAT.A_TERM_ID  , ");
        sb.append("    CHAT.A_SETTEI_COMP_NM  , ");
        sb.append("    CHAT.A_SETTEI_BUMN_NM  , ");
        sb.append("    CHAT.A_SETTEI_NM  , ");
        sb.append("    RUSER.A_SITEN_CD  , ");
        sb.append("    RUSER.A_USERKBN_CD  , ");
        sb.append("    NVL(KOJINUSER.A_KOJIN_USER_ID,RUSER.A_USER_ID) A_USER_ID , ");
        sb.append("    KEIR.A_BILL_ID ");
        sb.append(" FROM   E_CHATTERING CHAT ");
        sb.append(" INNER JOIN E_TERM TERM ");
        sb.append(" ON  CHAT.A_TERM_ID = TERM.A_TERM_ID ");
        sb.append("  AND ((TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " ");
        sb.append("  AND  (TERM.A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " ");
        sb.append("  OR TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ")) ");
        sb.append("  OR (TERM.A_TERM_POS_CD = " + TermPosCdConstants.BASIC + " ");
        sb.append("  AND TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ")) ");
        // III-V1-5-1 変更行
        //sb.append(" INNER  JOIN  " + param.getUseSchemaName() + "E_KEIHOR KEIR ");
        sb.append(" INNER JOIN E_KEIHOR KEIR ");
        sb.append("  ON  CHAT.A_GEN_ID = KEIR.A_KEIHO_ID ");

        // 監視装置En
        // III-V1-5-1 変更行
        //sb.append(" INNER  JOIN " + param.getUseSchemaName() + "E_SOTI RSOTI ");
        sb.append(" INNER JOIN E_SOTI RSOTI ");
        sb.append("  ON  CHAT.A_SOTI_ID = RSOTI.A_SOTI_ID ");
        sb.append("     AND RSOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("     AND RSOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " ");

        // ユーザEn
        sb.append(" LEFT JOIN ");
        sb.append("   ( SELECT  ");
        sb.append(" /*+  INDEX_SS(E_USER E_USER_N1)  */ ");
        sb.append("  DISTINCT ");
        sb.append("            A_SITEN_CD , ");
        sb.append("            A_USER_ID    , ");
        sb.append("            A_TERM_ID    , ");
        sb.append("            A_USERKBN_CD ");
        sb.append("     FROM E_USER ");
        sb.append("     WHERE A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " ");
        sb.append("       AND A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") RUSER ");
        sb.append(" ON  CHAT.A_TERM_ID = RUSER.A_TERM_ID ");
        sb.append(" AND TERM.A_USERKBN_CD = RUSER.A_USERKBN_CD ");
        // 個人ユーザEn
        sb.append(" LEFT JOIN  ( SELECT  ");
        sb.append(" /*+  INDEX(E_KOJIN_USER E_KOJIN_USER_N1)  */ ");
        sb.append(" DISTINCT ");
        sb.append("  A_TERM_ID, ");
        sb.append("  A_KOJIN_USER_ID ");
        sb.append("              FROM E_KOJIN_USER ) KOJINUSER ");
        sb.append("   ON CHAT.A_TERM_ID = KOJINUSER.A_TERM_ID ");
        sb.append(" WHERE EXISTS( ");
        sb.append("  SELECT  ");
        sb.append(" /*+  INDEX(SSKAN E_SINSETU_KANSIS22_N2)  */ ");
        sb.append(" A_SOTI_ID, A_SETTEI_CD ");
        sb.append(" FROM E_SINSETU_KANSIS22 SSKAN ");
        sb.append(" WHERE SSKAN.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
        sb.append(" AND CHAT.A_SOTI_ID = SSKAN.A_SOTI_ID ) ");
        //v2_2-20変更終了

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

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

        while (rs.next()) {

            ChatteringCancelInfoBO row = new ChatteringCancelInfoBO();

            row.setChatteringId(rs.getLong("A_CHATTERING_ID"));
            row.setSetMdt(rs.getTimestamp("A_CHATT_SET_MDT"));
            row.setKeihouCd(rs.getInt("A_KEIHOU_CD"));
            row.setKeihouNm(rs.getString("A_KEIHOU_NM"));
            row.setKeihouSbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setHaKeihoId(rs.getLong("A_GEN_ID"));
            row.setTermId(rs.getString("A_TERM_ID"));
            row.setSetteiCompNm(rs.getString("A_SETTEI_COMP_NM"));
            row.setSetteiBumnNm(rs.getString("A_SETTEI_BUMN_NM"));
            row.setSetteiNm(rs.getString("A_SETTEI_NM"));
            row.setSetKaiFlg(0);

            row.setHaSitenCd(rs.getInt("A_SITEN_CD"));
            row.setUserKbnCd(rs.getInt("A_USERKBN_CD"));
            row.setUserId(rs.getString("A_USER_ID"));
            row.setBillId(rs.getString("A_BILL_ID"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: SelectChatteringCancelKtermNewEquipDAO.java,v $
 * Revision 1.2  2017/06/08 07:22:48  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */