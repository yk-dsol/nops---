package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報(B系状態変化)を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/11/21 v3_1-43 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/21 阿部 雄太 初版
 */
public final class SelectBkupKeihoPrimeStatChgDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectBkupKeihoPrimeStatChgDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 基板異常、MURE通信異常検索部のヒント句です。
     */
    private static final String HINT_1 =
        DBUtil.createSelHint("ORDERD"
                + " INDEX(KEIHO_A E_KEIHO_N5)"
                + " INDEX(KEIHO_SYUU E_KANNI_SYUU_N1)"
                + " INDEX(KEIHO_XFER E_XFER_N7)"
                + " INDEX(KEIHO_B E_KEIHO_N8)"
                + " INDEX(KEIHO_KANNIRE E_KANNIRE_N1)"
                + " INDEX(KEIHO_SISNKAI E_SISNKAI_N1)"
                + " USE_NL(KEIHO_SYUU KEIHO_XFER KEIHO_B KEIHO_KANNIRE KEIHO_SISNKAI)"
                + "", "SelectBkupKeihoPrimeStatChgDAO");

    /**
     * 業務規制、RE通信異常、S/LU通信異常、M/LU通信異常、FU通信異常、装置通信異常、RE-U異常検索部のヒント句です。
     */
    private static final String HINT_2 =
        DBUtil.createSelHint("ORDERD"
                + " INDEX(KEIHO_A E_KEIHO_N5)"
                + " INDEX(KEIHO_SYUU E_KANNI_SYUU_N1)"
                + " INDEX(KEIHO_B E_KEIHO_N3)"
                + " INDEX(KEIHO_KANNIRE E_KANNIRE_N1)"
                + " INDEX(KEIHO_SISNKAI E_SISNKAI_N1)"
                + " USE_NL(KEIHO_SYUU KEIHO_B KEIHO_KANNIRE KEIHO_SISNKAI)", "SelectBkupKeihoPrimeStatChgDAO");

    /**
     * SNMP通信異常検索部のヒント句です。
     */
    private static final String HINT_3 =
        DBUtil.createSelHint("ORDERD"
                + " INDEX(KEIHO_A E_KEIHO_N5)"
                + " INDEX(KEIHO_SYUU E_KANNI_SYUU_N1)"
                + " INDEX(KEIHO_B E_KEIHO_N8)"
                + " INDEX(KEIHO_KANNIRE E_KANNIRE_N1)"
                + " INDEX(KEIHO_SISNKAI E_SISNKAI_N1)"
                + " USE_NL(KEIHO_SYUU KEIHO_B KEIHO_KANNIRE KEIHO_SISNKAI)", "SelectBkupKeihoPrimeStatChgDAO");

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報検索(B系状態変化)";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
         MessageHandlerUtil.getMessageHandlingHelper(SelectBkupKeihoPrimeStatChgDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
      public SelectBkupKeihoPrimeStatChgDAO() {
           super(FUNCTION_NAME, null);
      }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        StringBuffer sb = new StringBuffer();

        // 基板異常、MURE通信異常を取得する。
        sb.append("SELECT ");
        sb.append(HINT_1 + " ");
        sb.append("    KEIHO_A.A_KEIHO_ID, ");            //  1 警報ID
        sb.append("    KEIHO_A.A_SOTI_ID, ");             //  2 監視装置ID
        sb.append("    KEIHO_A.A_KEIHO_SIBT_CD, ");       //  3 警報識別CD
        sb.append("    KEIHO_A.A_KEIHO_SIST_CD, ");       //  4 警報識別詳細CD
        sb.append("    KEIHO_A.A_KEIHOUSBT_CD, ");        //  5 警報種別CD
        sb.append("    KEIHO_A.A_KEIHOU_CD, ");           //  6 警報内容CD
        sb.append("    KEIHO_A.A_TIKITANSISBT_CD, ");     //  7 地気端子種別CD
        sb.append("    KEIHO_A.A_SINSETU_FLG, ");         //  8 新設中試験モードフラグ
        sb.append("    KEIHO_KANNIRE.A_SISNKAI_CD, ");    //  9 資産管理会社CD
        sb.append("    KEIHO_SISNKAI.A_GYK_FLG ");        // 10 業拡用組織フラグ
        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_KEIHO      KEIHO_A, ");          // 発生中警報(A)
        sb.append("    " + bo.getUseSchemaName() + "E_KANNI_SYUU KEIHO_SYUU, ");
        sb.append("    " + bo.getUseSchemaName() + "E_XFER       KEIHO_XFER, ");
        sb.append("    " + bo.getUseSchemaName() + "E_KEIHO      KEIHO_B, ");          // 発生中警報(B)
        sb.append("    " + bo.getUseSchemaName() + "E_KANNIRE    KEIHO_KANNIRE, ");
        sb.append("                                 E_SISNKAI    KEIHO_SISNKAI ");
        sb.append("WHERE ");
        sb.append("        KEIHO_A.A_BILL_ID = ? AND ");    // パラメータ.ビルID
        sb.append("        KEIHO_A.A_KEIHOUSBT_CD IN (");              // 警報種別CD
        sb.append("            " + KeihouSbtCdConstants.MJ + ", ");        // MJ
        sb.append("            " + KeihouSbtCdConstants.MN + ") AND ");    // MN
        sb.append("        KEIHO_SYUU.A_BILL_ID = KEIHO_A.A_BILL_ID AND ");    //INDEX、E_KANNI_SYUU_N1を利かせる為に追加
        sb.append("        KEIHO_SYUU.A_KANNIRE_ID = KEIHO_A.A_SOTI_ID AND ");
        sb.append("        KEIHO_XFER.A_XFER_ID = KEIHO_SYUU.A_XFER_ID AND ");
        sb.append("        KEIHO_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        KEIHO_B.A_SOTI_ID = KEIHO_XFER.A_CENTER_DIV_ID AND ");
        sb.append("        KEIHO_B.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE + " AND ");    //警報種別CD = 通信異常
        sb.append("        KEIHO_KANNIRE.A_KANNIRE_ID = KEIHO_SYUU.A_KANNIRE_ID AND ");
        sb.append("        KEIHO_KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        KEIHO_SISNKAI.A_SISNKAI_CD = KEIHO_KANNIRE.A_SISNKAI_CD AND ");
        sb.append("        KEIHO_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        // 2) 業務規制、RE通信異常、S/LU通信異常、M/LU通信異常、FU通信異常、装置通信異常、RE-U異常を取得する。
        sb.append("UNION ALL ");
        sb.append("SELECT ");
        sb.append(HINT_2 + " ");
        sb.append("    KEIHO_A.A_KEIHO_ID, ");            //  1 警報ID
        sb.append("    KEIHO_A.A_SOTI_ID, ");             //  2 監視装置ID
        sb.append("    KEIHO_A.A_KEIHO_SIBT_CD, ");       //  3 警報識別CD
        sb.append("    KEIHO_A.A_KEIHO_SIST_CD, ");       //  4 警報識別詳細CD
        sb.append("    KEIHO_A.A_KEIHOUSBT_CD, ");        //  5 警報種別CD
        sb.append("    KEIHO_A.A_KEIHOU_CD, ");           //  6 警報内容CD
        sb.append("    KEIHO_A.A_TIKITANSISBT_CD, ");     //  7 地気端子種別CD
        sb.append("    KEIHO_A.A_SINSETU_FLG, ");         //  8 新設中試験モードフラグ
        sb.append("    KEIHO_KANNIRE.A_SISNKAI_CD, ");    //  9 資産管理会社CD
        sb.append("    KEIHO_SISNKAI.A_GYK_FLG ");        // 10 業拡用組織フラグ
        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_KEIHO      KEIHO_A, ");          // 発生中警報(A)
        sb.append("    " + bo.getUseSchemaName() + "E_KANNI_SYUU KEIHO_SYUU, ");
        sb.append("    " + bo.getUseSchemaName() + "E_KEIHO      KEIHO_B, ");          // 発生中警報(B)
        sb.append("    " + bo.getUseSchemaName() + "E_KANNIRE    KEIHO_KANNIRE, ");
        sb.append("                                 E_SISNKAI    KEIHO_SISNKAI ");
        sb.append("WHERE ");
        sb.append("        KEIHO_A.A_BILL_ID = ? AND ");    // パラメータ.ビルID
        sb.append("        KEIHO_A.A_KEIHOUSBT_CD IN (");              // 警報種別CD
        sb.append("            " + KeihouSbtCdConstants.MJ + ", ");        // MJ
        sb.append("            " + KeihouSbtCdConstants.MN + ") AND ");    // MN
        sb.append("        KEIHO_SYUU.A_BILL_ID = KEIHO_A.A_BILL_ID AND ");    //INDEX、E_KANNI_SYUU_N1を利かせる為に追加
        sb.append("        KEIHO_SYUU.A_KANNIRE_ID = KEIHO_A.A_SOTI_ID AND ");
        sb.append("        KEIHO_B.A_XFER_ID = KEIHO_SYUU.A_XFER_ID AND ");
        sb.append("        KEIHO_B.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE + " AND ");    //警報種別CD = 通信異常
        sb.append("        KEIHO_KANNIRE.A_KANNIRE_ID = KEIHO_SYUU.A_KANNIRE_ID AND ");
        sb.append("        KEIHO_KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        KEIHO_SISNKAI.A_SISNKAI_CD = KEIHO_KANNIRE.A_SISNKAI_CD AND ");
        sb.append("        KEIHO_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        // 3) SNMP通信異常を取得する。
        sb.append("UNION ALL ");
        sb.append("SELECT ");
        sb.append(HINT_3 + " ");
        sb.append("    KEIHO_A.A_KEIHO_ID, ");            //  1 警報ID
        sb.append("    KEIHO_A.A_SOTI_ID, ");             //  2 監視装置ID
        sb.append("    KEIHO_A.A_KEIHO_SIBT_CD, ");       //  3 警報識別CD
        sb.append("    KEIHO_A.A_KEIHO_SIST_CD, ");       //  4 警報識別詳細CD
        sb.append("    KEIHO_A.A_KEIHOUSBT_CD, ");        //  5 警報種別CD
        sb.append("    KEIHO_A.A_KEIHOU_CD, ");           //  6 警報内容CD
        sb.append("    KEIHO_A.A_TIKITANSISBT_CD, ");     //  7 地気端子種別CD
        sb.append("    KEIHO_A.A_SINSETU_FLG, ");         //  8 新設中試験モードフラグ
        sb.append("    KEIHO_KANNIRE.A_SISNKAI_CD, ");    //  9 資産管理会社CD
        sb.append("    KEIHO_SISNKAI.A_GYK_FLG ");        // 10 業拡用組織フラグ
        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_KEIHO      KEIHO_A, ");          // 発生中警報(A)
        sb.append("    " + bo.getUseSchemaName() + "E_KANNI_SYUU KEIHO_SYUU, ");
        sb.append("    " + bo.getUseSchemaName() + "E_KEIHO      KEIHO_B, ");          // 発生中警報(B)
        sb.append("    " + bo.getUseSchemaName() + "E_KANNIRE    KEIHO_KANNIRE, ");
        sb.append("                                 E_SISNKAI    KEIHO_SISNKAI ");
        sb.append("WHERE ");
        sb.append("        KEIHO_A.A_BILL_ID = ? AND ");    // パラメータ.ビルID
        sb.append("        KEIHO_A.A_KEIHOUSBT_CD IN (");              // 警報種別CD
        sb.append("            " + KeihouSbtCdConstants.MJ + ", ");        // MJ
        sb.append("            " + KeihouSbtCdConstants.MN + ") AND ");    // MN
        sb.append("        KEIHO_SYUU.A_BILL_ID = KEIHO_A.A_BILL_ID AND ");    //INDEX、E_KANNI_SYUU_N1を利かせる為に追加
        sb.append("        KEIHO_SYUU.A_KANNIRE_ID = KEIHO_A.A_SOTI_ID AND ");
        sb.append("        KEIHO_B.A_SOTI_ID = KEIHO_SYUU.A_SNMP_SOTI_ID AND ");
        sb.append("        KEIHO_B.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE + " AND ");    //警報種別CD = 通信異常
        sb.append("        KEIHO_KANNIRE.A_KANNIRE_ID = KEIHO_SYUU.A_KANNIRE_ID AND ");
        sb.append("        KEIHO_KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        KEIHO_SISNKAI.A_SISNKAI_CD = KEIHO_KANNIRE.A_SISNKAI_CD AND ");
        sb.append("        KEIHO_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        int index = 1;

        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());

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

            StatChgBO row = new StatChgBO();

            row.setGenId(rs.getLong("A_KEIHO_ID"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
            row.setKeihousbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            row.setKeihouCd(rs.getInt("A_KEIHOU_CD"));
            row.setTikitansisbtCd(rs.getInt("A_TIKITANSISBT_CD"));
            row.setSinsetuFlg(rs.getInt("A_SINSETU_FLG"));
            row.setSSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            row.setGykFlg(rs.getInt("A_GYK_FLG"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: SelectBkupKeihoPrimeStatChgDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */