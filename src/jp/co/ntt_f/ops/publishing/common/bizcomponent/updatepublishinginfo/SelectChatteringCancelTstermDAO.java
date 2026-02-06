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
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdatePublishingParameterBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
// CWK2-0048SI4 修正開始
//import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CWK2-0048SI4 修正終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ChatteringCancelInfoBO;

/**
 * <p>[概 要] 災対系端末の多発警報設定解除情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/10 CWK2-0048 SI4 対応。 </p>
 * <p>[履 歴] 2006/12/27 v2_2-20 変更
 *           2017/12/26 CWIII-0561SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 上田 直樹
 * @author 2006/04/10 上間 祐芳 CWK2-0048 SI4 多発警報マスクが解除されないバグの対応
 * @author 2006/12/27 田中 壮一 v2_2-20 変更
 * @author 2017/12/26 田頭 翼 CWIII-0561SI 修正
 * @see AbstractSelectDAO
 */
public final class SelectChatteringCancelTstermDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectChatteringCancelTstermDAO.java,v 1.3 2017/06/28 04:41:09 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "災対系多発警報設定解除対象検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectChatteringCancelTstermDAO.class);

    /**
     * ヒント句です。
     */
    //v2_2-20 変更行
    //private static final String HINT = DBUtil.createSelHint("", "SelectChatteringCancelTstermDAO");
    private static final String HINT = DBUtil.createSelHint(" LEADING(TERM) INDEX(TERM E_TERM_U1) INDEX(CHAT E_CHATTERING_N2) INDEX(KEIR E_KEIHOR_P) USE_NL(CHAT KEIR RUSER KOJINUSER) ", "SelectChatteringCancelTstermDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectChatteringCancelTstermDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        UpdatePublishingParameterBO param = (UpdatePublishingParameterBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("  CHAT.A_CHATTERING_ID ");
        sb.append(" ,CHAT.A_CHATT_SET_MDT ");
        sb.append(" ,CHAT.A_KEIHOU_CD ");
        sb.append(" ,CHAT.A_KEIHOU_NM ");
        sb.append(" ,CHAT.A_KEIHOUSBT_CD ");
        sb.append(" ,CHAT.A_KEIHO_SIBT_CD ");
        sb.append(" ,CHAT.A_KEIHO_SIST_CD ");
        sb.append(" ,CHAT.A_SOTI_ID ");
        sb.append(" ,CHAT.A_GEN_ID ");
        sb.append(" ,CHAT.A_TERM_ID ");
        sb.append(" ,CHAT.A_SETTEI_COMP_NM ");
        sb.append(" ,CHAT.A_SETTEI_BUMN_NM ");
        sb.append(" ,CHAT.A_SETTEI_NM ");
        sb.append(" ,RUSER.A_SITEN_CD ");
        sb.append(" ,RUSER.A_USERKBN_CD ");
        sb.append(" ,NVL(KOJINUSER.A_KOJIN_USER_ID, RUSER.A_USER_ID) A_USER_ID ");
        sb.append(" ,KEIR.A_BILL_ID ");
        sb.append("FROM ");
        // CWIII-0561SI 修正開始
        //sb.append("  E_CHATTERING CHAT ");
        //sb.append("  INNER JOIN E_TERM TERM ");
        sb.append("  " + param.getUseSchemaName() + "E_CHATTERING CHAT ");
        sb.append("  INNER JOIN " + param.getUseSchemaName() + "E_TERM TERM ");
        // CWIII-0561SI 修正終了
        sb.append("  ON  CHAT.A_TERM_ID = TERM.A_TERM_ID ");
        sb.append("  AND TERM.A_TERM_ID = ? ");
        sb.append("  AND TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " ");
        // CWK2-0048SI4 修正開始
        //sb.append("  AND TERM.A_USERKBN_CD = " + UserDivCdConstants.RESCUE_TERMINAL_USER + " ");
        sb.append("  AND TERM.A_USERKBN_CD = ? ");
        // CWK2-0048SI4 修正終了
        sb.append("  INNER JOIN " + param.getUseSchemaName() + "E_KEIHOR KEIR ");
        sb.append("  ON CHAT.A_GEN_ID = KEIR.A_KEIHO_ID ");

        // ユーザEn
        sb.append("LEFT JOIN ( ");
        //v2_2-20 変更行
        //sb.append("  SELECT DISTINCT ");
        sb.append("  SELECT /*+ INDEX(E_USER E_USER_N1) */ DISTINCT ");
        sb.append("    A_SITEN_CD ");
        sb.append("   ,A_USER_ID ");
        sb.append("   ,A_TERM_ID ");
        sb.append("   ,A_USERKBN_CD ");
        // CWIII-0561SI 修正開始
        //sb.append("  FROM E_USER ");
        sb.append("  FROM " + param.getUseSchemaName() + "E_USER ");
        // CWIII-0561SI 修正終了
        sb.append("  WHERE A_TERM_ID = ? ");
        sb.append("  AND   A_USERKBN_CD = ?) RUSER ");
        sb.append("ON CHAT.A_TERM_ID = RUSER.A_TERM_ID ");
        sb.append("AND TERM.A_USERKBN_CD = RUSER.A_USERKBN_CD ");

        // 個人ユーザEn
        sb.append("LEFT JOIN  ( ");
        //v2_2-20 変更行
        //sb.append("  SELECT DISTINCT ");
        sb.append("  SELECT /*+ INDEX(E_KOJIN_USER E_KOJIN_USER_N1) */ DISTINCT ");
        sb.append("    A_TERM_ID ");
        sb.append("   ,A_KOJIN_USER_ID ");
        // CWIII-0561SI 修正開始
        //sb.append("  FROM E_KOJIN_USER ");
        sb.append("  FROM " + param.getUseSchemaName() + "E_KOJIN_USER ");
        // CWIII-0561SI 修正終了
        sb.append("  WHERE A_TERM_ID = ?) KOJINUSER ");
        sb.append("ON CHAT.A_TERM_ID = KOJINUSER.A_TERM_ID ");

        // 区域からの抽出条件
        sb.append("WHERE 1 > ( ");
        //v2_2-20 変更開始
        //sb.append("  SELECT ");
        //sb.append("    COUNT(*) ");
        sb.append("  SELECT /*+ INDEX(KAAREA E_TS_KAAREA_N1) INDEX(TSISN E_TS_KAN_SET_SISN_U2 ) INDEX(KSISN E_TS_KAKU_SET_SISN_N1) USE_NL(TSISN KSISN KAAREA) */ ");
        sb.append("    COUNT(A_SOTI_ID ) ");
        //v2_2-20 変更終了
        sb.append("  FROM ( ");
        // 新設中以外の装置情報
        //v2_2-20 変更行
        //sb.append("    SELECT ");
        sb.append("    SELECT /*+ INDEX(SOTI E_SOTI_N13 )  */");
        sb.append("      A_SOTI_ID ");
        sb.append("     ,A_BILL_ID ");
        sb.append("     ,A_SISNKAI_CD ");
        sb.append("    FROM " + param.getUseSchemaName() + "E_SOTI ");
        sb.append("    WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("    AND A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_OFF + " ");
        sb.append("    UNION ");
        // 新設中装置情報
        //v2_2-20変更開始
        //sb.append("    SELECT ");
        //sb.append("      SOTI.A_SOTI_ID ");
        //sb.append("     ,SOTI.A_BILL_ID ");
        //sb.append("     ,SOTI.A_SISNKAI_CD ");
        //sb.append("    FROM " + param.getUseSchemaName() + "E_SOTI SOTI ");
        //sb.append("    INNER JOIN E_TS_SIN_SET_KAN SSKAN ");
        //sb.append("    ON  SSKAN.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
        //sb.append("    AND SSKAN.A_TERM_ID = ? ");
        //sb.append("    AND SSKAN.A_USERKBN_CD = ? ");
        //sb.append("    AND SSKAN.A_SOTI_ID = SOTI.A_SOTI_ID ");
        //sb.append("    OR  SSKAN.A_SETTEI_CD = " + SetteiCdConstants.ALL + " ");
        //sb.append("    AND SSKAN.A_TERM_ID = ? ");
        //sb.append("    AND SSKAN.A_USERKBN_CD = ? ");
        //sb.append("    WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") SOTI ");
        sb.append("    SELECT /*+ INDEX(SSKAN E_TS_SIN_SET_KANS22_N1) INDEX(SOTI E_SOTI_N13 ) USE_NL(SSKAN) */");
        sb.append("      SOTI.A_SOTI_ID ");
        sb.append("     ,SOTI.A_BILL_ID ");
        sb.append("     ,SOTI.A_SISNKAI_CD ");
        sb.append("    FROM " + param.getUseSchemaName() + "E_SOTI SOTI ");
        // CWIII-0561SI 修正開始
        //sb.append("    LEFT JOIN E_TS_SIN_SET_KANS22 SSKAN ");
        sb.append("    LEFT JOIN " + param.getUseSchemaName() + "E_TS_SIN_SET_KANS22 SSKAN ");
        // CWIII-0561SI 修正終了
        sb.append("    ON  SSKAN.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
        sb.append("    AND SSKAN.A_TERM_ID = ? ");
        sb.append("    AND SSKAN.A_USERKBN_CD = ? ");
        sb.append("    AND SSKAN.A_SOTI_ID = SOTI.A_SOTI_ID ");
        sb.append("    WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("    AND A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " ");
        sb.append("    AND SSKAN.A_SOTI_ID IS NULL " + ") SOTI ");
        //v2_2-20変更終了
        
        // 対象設定用個別確認区域
        // CWIII-0561SI 修正開始
        //sb.append("  INNER JOIN E_TS_KAAREA KAAREA ");
        sb.append("  INNER JOIN " + param.getUseSchemaName() + "E_TS_KAAREA KAAREA ");
        // CWIII-0561SI 修正終了
        sb.append("  ON  KAAREA.A_BILL_ID = SOTI.A_BILL_ID ");
        sb.append("  AND KAAREA.A_TERM_ID = ? ");
        sb.append("  AND KAAREA.A_USERKBN_CD = ? ");

        // 対象設定用監視設備資産管理会社
        // CWIII-0561SI 修正開始
        //sb.append("  INNER JOIN E_TS_KAN_SET_SISN TSISN ");
        sb.append("  INNER JOIN " + param.getUseSchemaName() + "E_TS_KAN_SET_SISN TSISN ");
        // CWIII-0561SI 修正終了
        sb.append("  ON  TSISN.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
        sb.append("  AND TSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  AND TSISN.A_TERM_ID = ? ");
        sb.append("  AND TSISN.A_USERKBN_CD = ? ");
        sb.append("  OR  TSISN.A_SETTEI_CD = " + SetteiCdConstants.ALL + " ");
        sb.append("  AND TSISN.A_TERM_ID = ? ");
        sb.append("  AND TSISN.A_USERKBN_CD = ? ");

        // 対象設定用確認設備資産管理会社
        // CWIII-0561SI 修正開始
        //sb.append("  INNER JOIN E_TS_KAKU_SET_SISN KSISN ");
        sb.append("  INNER JOIN " + param.getUseSchemaName() + "E_TS_KAKU_SET_SISN KSISN ");
        // CWIII-0561SI 修正終了
        sb.append("  ON  KSISN.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
        sb.append("  AND KSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  AND KSISN.A_TERM_ID = ? ");
        sb.append("  AND KSISN.A_USERKBN_CD = ? ");
        sb.append("  OR  KSISN.A_SETTEI_CD = " + SetteiCdConstants.ALL + " ");
        sb.append("  AND KSISN.A_TERM_ID = ? ");
        sb.append("  AND KSISN.A_USERKBN_CD = ? ");

        sb.append("  WHERE CHAT.A_SOTI_ID = SOTI.A_SOTI_ID) ");

        // 警報区分からの抽出条件
        sb.append("OR 1 > ( ");
        sb.append("  SELECT ");
        //v2_2-20 変更行
        //sb.append("    COUNT(*) ");
        sb.append("    COUNT(A_KEIHOUSBT_CD) ");
        sb.append("  FROM ( ");
        sb.append("    SELECT ");
        sb.append("      KKEI.A_KEIHOUSBT_CD ");
        sb.append("     ,KTIKI.A_TIKITANSISBT_CD ");
        sb.append("    FROM ( ");
        //v2_2-20 変更開始
        //sb.append("      SELECT ");
        //sb.append(" * ");
        sb.append("      SELECT /*+ INDEX(E_KANSI_KEIHOSBT E_KANSI_KEIHOSBT_U1) */ ");
        sb.append(" A_KEIHOUSBT_CD, ");
        sb.append(" A_TERM_ID ");
        //v2_2-20 変更終了
        // CWIII-0561SI 修正開始
        //sb.append("      FROM E_KANSI_KEIHOSBT ");
        sb.append("      FROM " + param.getUseSchemaName() + "E_KANSI_KEIHOSBT ");
        // CWIII-0561SI 修正開始
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ?) KKEI ");
        sb.append("    FULL OUTER JOIN ( ");
        //v2_2-20 変更開始
        //sb.append("      SELECT ");
        //sb.append(" * ");
        sb.append("      SELECT /*+ INDEX(E_KANSI_TIKISBT E_KANSI_TIKISBT_U1) */ ");
        sb.append(" A_KANSI_TIKISBT_ID, ");
        sb.append(" A_TERM_ID, ");
        sb.append(" A_TIKITANSISBT_CD ");
        //v2_2-20 変更終了
        // CWIII-0561SI 修正開始
        //sb.append("      FROM E_KANSI_TIKISBT ");
        sb.append("      FROM " + param.getUseSchemaName() + "E_KANSI_TIKISBT ");
        // CWIII-0561SI 修正終了
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ?) KTIKI ");
        sb.append("    ON KKEI.A_TERM_ID = KTIKI.A_TERM_ID) SBT ");
        sb.append("    WHERE CHAT.A_KEIHOUSBT_CD = SBT.A_KEIHOUSBT_CD ");
        sb.append("    OR    KEIR.A_TIKITANSISBT_CD = SBT.A_TIKITANSISBT_CD) ");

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

        UpdatePublishingParameterBO bo = (UpdatePublishingParameterBO)ibo;
        String termId = bo.getTermId();
        int userKbnCd = bo.getUserKbnCd();
        int index = 1;

        ps.setString(index++, termId);
        // CWK2-0048SI4 修正開始
        ps.setInt(index++, userKbnCd);
        // CWK2-0048SI4 修正終了
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);
        ps.setString(index++, termId);
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);
        //v2_2-20削除開始
        //ps.setString(index++, termId);
        //ps.setInt(index++, userKbnCd);
        //v2_2-20削除終了
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);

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
 * $Log: SelectChatteringCancelTstermDAO.java,v $
 * Revision 1.3  2017/06/28 04:41:09  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 全国端末区域設定.xls No13の対応
 *
 */