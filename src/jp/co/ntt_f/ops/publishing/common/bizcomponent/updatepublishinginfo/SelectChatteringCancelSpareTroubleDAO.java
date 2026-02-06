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
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdatePublishingParameterBO;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ChatteringCancelInfoBO;

/**
 * <p>[概 要] 予備端末の故障警報の多発警報設定解除情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/9/7 CWK2-0169MA 機能改善。<br>
 *            2007/7/6 故障管理ID:0000375 対応。<br>
 *            2017/06/08 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/9/7 西田 淳 CWK2-0169MA 機能改善
 * @author 2007/7/6 山田 直樹 故障管理ID:0000375 対応
 * @author 2017/06/08 陳 ろ III-V1-5-1 変更
 * @see AbstractSelectDAO
 */
public final class SelectChatteringCancelSpareTroubleDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectChatteringCancelSpareTroubleDAO.java,v 1.2 2017/06/08 07:30:15 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "予備端末故障警報多発警報設定解除情報検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectChatteringCancelSpareTroubleDAO.class);

    // 故障管理ID:0000375削除開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT = DBUtil.createSelHint("", "SelectChatteringCancelSpareTroubleDAO");
    // 故障管理ID:0000375削除終了
    
    // 故障管理ID:0000375追加開始
    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectChatteringCancelSpareTroubleDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_SOTI = 
        DBUtil.createSelHint("LEADING(TERM) USE_NL(CHATTERING KOJIN SOTI) INDEX(CHATTERING E_CHATTERING_N2) FULL(TERM) " +
                "INDEX(KOJIN E_KOJIN_USER_N1) INDEX(SOTI E_SOTI_N1) ", CLASS_NAME);
    
    /**
     * ヒント句です。
     */
    private static final String HINT_KNRE = 
        DBUtil.createSelHint("LEADING(TERM) USE_NL(CHATTERING KOJIN KNRE) INDEX(CHATTERING E_CHATTERING_N2) FULL(TERM) " +
                "INDEX(KOJIN E_KOJIN_USER_N1) INDEX(KNRE E_KANNIRE_N1) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_USER = 
        DBUtil.createSelHint("INDEX(E_USER E_USER_N1)",CLASS_NAME);
    
    /**
     * ヒント句です。
     */
    private static final String HINT_KOAREA = 
        DBUtil.createSelHint("INDEX(KOAREA E_KTERM_KOAREA_N3)",CLASS_NAME);
    
    /**
     * ヒント句です。
     */
    private static final String HINT_KEIKBN = 
        DBUtil.createSelHint("INDEX(KEIKBN E_KNS_KEI_KBN_N2) INDEX(TROUBLE_TERM E_TERM_U1)",CLASS_NAME);
    
    /**
     * ヒント句です。
     */
    private static final String HINT_KEISBT = 
        DBUtil.createSelHint("INDEX(KEISBT E_KANSI_KEIHOSBT_U1)",CLASS_NAME);
    // 故障管理ID:0000375追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectChatteringCancelSpareTroubleDAO(String newFunctionName, String newUserId) {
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

        sb.append("SELECT ");
        // 故障管理ID:0000375変更行
        //sb.append(HINT + " ");
        sb.append(HINT_SOTI + " ");
        sb.append("CHATTERING.A_CHATTERING_ID, ");
        sb.append("CHATTERING.A_CHATT_SET_MDT, ");
        sb.append("CHATTERING.A_KEIHOU_CD, ");
        sb.append("CHATTERING.A_KEIHOU_NM, ");
        sb.append("CHATTERING.A_KEIHOUSBT_CD, ");
        sb.append("CHATTERING.A_KEIHO_SIBT_CD, ");
        sb.append("CHATTERING.A_KEIHO_SIST_CD, ");
        sb.append("CHATTERING.A_SOTI_ID, ");
        sb.append("CHATTERING.A_GEN_ID, ");
        sb.append("CHATTERING.A_TERM_ID, ");
        sb.append("CHATTERING.A_SETTEI_COMP_NM, ");
        sb.append("CHATTERING.A_SETTEI_BUMN_NM, ");
        sb.append("CHATTERING.A_SETTEI_NM, ");
        sb.append("TERM.A_USERKBN_CD, ");
        sb.append("DECODE(KOJIN.A_KOJIN_USER_ID, NULL, TERM.A_USER_ID, KOJIN.A_KOJIN_USER_ID) A_USER_ID, ");
        sb.append("SOTI.A_BILL_ID, ");

        sb.append("( ");
        sb.append("SELECT ");
        // 故障管理ID:0000375追加行
        sb.append(HINT_USER + " ");
        sb.append("MIN(A_SITEN_CD) ");
        sb.append("FROM ");
        sb.append("E_USER ");
        sb.append("WHERE ");
        sb.append("A_TERM_ID = CHATTERING.A_TERM_ID AND ");
        sb.append("A_USERKBN_CD = TERM.A_USERKBN_CD ");
        sb.append(") A_SITEN_CD ");

        sb.append("FROM ");
        sb.append("E_CHATTERING CHATTERING, ");
        sb.append("E_TERM TERM, ");
        sb.append("E_KOJIN_USER KOJIN, ");
        // III-V1-5-1 変更行
        //sb.append(param.getUseSchemaName() + "E_SOTI SOTI ");
        sb.append("E_SOTI SOTI ");

        sb.append("WHERE ");
        sb.append("CHATTERING.A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.POWER_FAILURE + " AND ");
        sb.append("TERM.A_TERM_ID = CHATTERING.A_TERM_ID AND ");
        sb.append("TERM.A_KTERM_SBT = " + KTermSbtConstants.SPARE + " AND ");
        sb.append("TERM.A_TERM_POS_CD IN (" + TermPosCdConstants.INDIVIDUAL + ", ");
        sb.append(TermPosCdConstants.BASIC + ") AND ");
        sb.append("KOJIN.A_TERM_ID(+) = CHATTERING.A_TERM_ID AND ");
        sb.append("SOTI.A_SOTI_ID = CHATTERING.A_SOTI_ID AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");

        sb.append("(");

        sb.append("0 = ( ");
        sb.append("SELECT ");
        // 故障管理ID:0000375追加行
        sb.append(HINT_KOAREA + " ");
        sb.append("COUNT(KOAREA.A_KTERM_KOAREA_ID) ");
        sb.append("FROM ");
        sb.append("E_KTERM_KOAREA KOAREA ");
        sb.append("WHERE ");
        sb.append("KOAREA.A_TERM_ID = CHATTERING.A_TERM_ID AND ");
        sb.append("KOAREA.A_BILL_ID = SOTI.A_BILL_ID ");
        sb.append(") OR ");

        sb.append("0 = ( ");
        sb.append("SELECT ");
        // 故障管理ID:0000375追加行
        sb.append(HINT_KEIKBN + " ");
        sb.append("COUNT(KEIKBN.A_K_KEIHO_KBN_ID) ");
        sb.append("FROM ");
        sb.append("E_KNS_KEI_KBN KEIKBN, ");
        sb.append("E_TERM TROUBLE_TERM ");
        sb.append("WHERE ");
        sb.append("TROUBLE_TERM.A_YOBI_TERM_ID = CHATTERING.A_TERM_ID AND ");
        sb.append("KEIKBN.A_KANSIP_CD = " + KansipCdConstants.USINGPATTERN + " AND ");
        sb.append("KEIKBN.A_TERM_ID = TROUBLE_TERM.A_TERM_ID AND ");
        sb.append("KEIKBN.A_KEIHOU_KBN = " + KeihouKbnConstants.TROUBLE + " AND ");
        sb.append("KEIKBN.A_KEIHO_KAKUNIN_FLG = " + KeihoKakuninFlgConstants.FLAG_ON + " ");
        sb.append(")) AND ");

        sb.append("0 = ( ");
        sb.append("SELECT ");
        // 故障管理ID:0000375追加行
        sb.append(HINT_KEISBT + " ");
        sb.append("COUNT(KEISBT.A_KANSI_KEIHOSBT_ID) ");
        sb.append("FROM ");
        sb.append("E_KANSI_KEIHOSBT KEISBT ");
        sb.append("WHERE ");
        sb.append("TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + " AND ");
        sb.append("TERM.A_KANSI_FLG = " + KansiFlagConstants.BASIC + " AND ");
        sb.append("KEISBT.A_TERM_ID = TERM.A_TERM_ID AND ");
        sb.append("KEISBT.A_USERKBN_CD = TERM.A_USERKBN_CD AND ");
        sb.append("KEISBT.A_KEIHOUSBT_CD = CHATTERING.A_KEIHOUSBT_CD ");
        sb.append(")");
// CWK2-0169MA 削除行
//        sb.append("FOR UPDATE ");
        
        // 故障管理ID:0000375追加開始
        sb.append(" UNION ALL ");
        
        sb.append("SELECT ");
        sb.append(HINT_KNRE + " ");
        sb.append("CHATTERING.A_CHATTERING_ID, ");
        sb.append("CHATTERING.A_CHATT_SET_MDT, ");
        sb.append("CHATTERING.A_KEIHOU_CD, ");
        sb.append("CHATTERING.A_KEIHOU_NM, ");
        sb.append("CHATTERING.A_KEIHOUSBT_CD, ");
        sb.append("CHATTERING.A_KEIHO_SIBT_CD, ");
        sb.append("CHATTERING.A_KEIHO_SIST_CD, ");
        sb.append("CHATTERING.A_SOTI_ID, ");
        sb.append("CHATTERING.A_GEN_ID, ");
        sb.append("CHATTERING.A_TERM_ID, ");
        sb.append("CHATTERING.A_SETTEI_COMP_NM, ");
        sb.append("CHATTERING.A_SETTEI_BUMN_NM, ");
        sb.append("CHATTERING.A_SETTEI_NM, ");
        sb.append("TERM.A_USERKBN_CD, ");
        sb.append("DECODE(KOJIN.A_KOJIN_USER_ID, NULL, TERM.A_USER_ID, KOJIN.A_KOJIN_USER_ID) A_USER_ID, ");
        sb.append("KNRE.A_BILL_ID, ");

        sb.append("( ");
        sb.append("SELECT ");
        sb.append(HINT_USER + " ");
        sb.append("MIN(A_SITEN_CD) ");
        sb.append("FROM ");
        sb.append("E_USER ");
        sb.append("WHERE ");
        sb.append("A_TERM_ID = CHATTERING.A_TERM_ID AND ");
        sb.append("A_USERKBN_CD = TERM.A_USERKBN_CD ");
        sb.append(") A_SITEN_CD ");

        sb.append("FROM ");
        sb.append("E_CHATTERING CHATTERING, ");
        sb.append("E_TERM TERM, ");
        sb.append("E_KOJIN_USER KOJIN, ");
        // III-V1-5-1 変更行
        //sb.append(param.getUseSchemaName() + "E_KANNIRE KNRE ");
        sb.append("E_KANNIRE KNRE ");

        sb.append("WHERE ");
        sb.append("CHATTERING.A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.POWER_FAILURE + " AND ");
        sb.append("TERM.A_TERM_ID = CHATTERING.A_TERM_ID AND ");
        sb.append("TERM.A_KTERM_SBT = " + KTermSbtConstants.SPARE + " AND ");
        sb.append("TERM.A_TERM_POS_CD IN (" + TermPosCdConstants.INDIVIDUAL + ", ");
        sb.append(TermPosCdConstants.BASIC + ") AND ");
        sb.append("KOJIN.A_TERM_ID(+) = CHATTERING.A_TERM_ID AND ");
        sb.append("KNRE.A_KANNIRE_ID = CHATTERING.A_SOTI_ID AND ");
        sb.append("KNRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");

        sb.append("(");

        sb.append("0 = ( ");
        sb.append("SELECT ");
        sb.append(HINT_KOAREA + " ");
        sb.append("COUNT(KOAREA.A_KTERM_KOAREA_ID) ");
        sb.append("FROM ");
        sb.append("E_KTERM_KOAREA KOAREA ");
        sb.append("WHERE ");
        sb.append("KOAREA.A_TERM_ID = CHATTERING.A_TERM_ID AND ");
        sb.append("KOAREA.A_BILL_ID = KNRE.A_BILL_ID ");
        sb.append(") OR ");

        sb.append("0 = ( ");
        sb.append("SELECT ");
        sb.append(HINT_KEIKBN + " ");
        sb.append("COUNT(KEIKBN.A_K_KEIHO_KBN_ID) ");
        sb.append("FROM ");
        sb.append("E_KNS_KEI_KBN KEIKBN, ");
        sb.append("E_TERM TROUBLE_TERM ");
        sb.append("WHERE ");
        sb.append("TROUBLE_TERM.A_YOBI_TERM_ID = CHATTERING.A_TERM_ID AND ");
        sb.append("KEIKBN.A_KANSIP_CD = " + KansipCdConstants.USINGPATTERN + " AND ");
        sb.append("KEIKBN.A_TERM_ID = TROUBLE_TERM.A_TERM_ID AND ");
        sb.append("KEIKBN.A_KEIHOU_KBN = " + KeihouKbnConstants.TROUBLE + " AND ");
        sb.append("KEIKBN.A_KEIHO_KAKUNIN_FLG = " + KeihoKakuninFlgConstants.FLAG_ON + " ");
        sb.append(")) AND ");

        sb.append("0 = ( ");
        sb.append("SELECT ");
        sb.append(HINT_KEISBT + " ");
        sb.append("COUNT(KEISBT.A_KANSI_KEIHOSBT_ID) ");
        sb.append("FROM ");
        sb.append("E_KANSI_KEIHOSBT KEISBT ");
        sb.append("WHERE ");
        sb.append("TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + " AND ");
        sb.append("TERM.A_KANSI_FLG = " + KansiFlagConstants.BASIC + " AND ");
        sb.append("KEISBT.A_TERM_ID = TERM.A_TERM_ID AND ");
        sb.append("KEISBT.A_USERKBN_CD = TERM.A_USERKBN_CD AND ");
        sb.append("KEISBT.A_KEIHOUSBT_CD = CHATTERING.A_KEIHOUSBT_CD ");
        sb.append(")");
        // 故障管理ID:0000375追加終了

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
 * $Log: SelectChatteringCancelSpareTroubleDAO.java,v $
 * Revision 1.2  2017/06/08 07:30:15  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */