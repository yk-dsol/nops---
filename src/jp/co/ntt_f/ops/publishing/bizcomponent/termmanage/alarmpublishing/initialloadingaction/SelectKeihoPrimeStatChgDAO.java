package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;

/**
 * <p>[概 要] 自OPC内の発生中警報(状態変化)を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。<br>
 *            2006/06/22 CWK2-0124PT2 対応。<br>
 *            2017/09/14 CWIII-0070SI 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 笹本 雅也
 * @author 2006/06/22 上間 祐芳 CWK2-0124PT2 業拡組織フラグを取得する項目に追加、および性能改善
 * @author 2017/09/14 飯島 健一 CWIII-0070SI 変更
 * @see AbstractSelectDAO
 */
public final class SelectKeihoPrimeStatChgDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * ヒント句です。
     */
    // CWIII-0070SI 修正行
    //private static final String HINT =
    //    DBUtil.createSelHint("USE_NL(KEIHO) INDEX(KEIHO E_KEIHO_N5)", "SelectKeihoPrimeStatChgDAO");
    private static final String HINT =
            DBUtil.createSelHint(null, "SelectKeihoPrimeStatChgDAO");

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内発生中警報検索(状態変化)処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectKeihoPrimeStatChgDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SelectKeihoPrimeStatChgDAO(String userId) {
        super(FUNCTION_NAME, userId);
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

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("    DISTINCT ");

        sb.append("    KEIHO.A_KEIHO_ID, ");
        sb.append("    KEIHO.A_SOTI_ID, ");
        sb.append("    KEIHO.A_KEIHO_SIBT_CD, ");
        sb.append("    KEIHO.A_KEIHO_SIST_CD, ");
        sb.append("    KEIHO.A_KEIHOUSBT_CD, ");
        sb.append("    KEIHO.A_KEIHOU_CD, ");
        sb.append("    KEIHO.A_TIKITANSISBT_CD, ");
        sb.append("    KEIHO.A_SINSETU_FLG, ");
        //CWK2-0124PT2 修正開始
//        sb.append("    SOTI_KO.A_SISNKAI_CD ");
        sb.append("    SOTI_KO.A_SISNKAI_CD, ");
        sb.append("    SISNKAI.A_GYK_FLG ");
        //CWK2-0124PT2 修正終了

        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_KEIHO KEIHO, ");
        //CWK2-0124PT2 追加開始
        sb.append("    E_SISNKAI SISNKAI, ");
        //CWK2-0124PT2 追加終了

        sb.append("( ");
        // CWIII-0070SI 修正行
        //sb.append("WITH OYA AS (SELECT /*+ INDEX(OYA_KEIHO E_KEIHO_N6) */ ");
        sb.append("WITH OYA AS (SELECT ");
        sb.append("    OYA_KEIHO.A_KEIHO_ID, ");
        sb.append("    OYA_KEIHO.A_SOTI_ID, ");
        sb.append("    OYA_KEIHO.A_KEIHO_SIST_CD, ");
        sb.append("    OYA_KEIHO.A_KEIHO_SIBT_CD ");
        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_KEIHO OYA_KEIHO ");
        sb.append("WHERE ");
        sb.append("    OYA_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE + " ");
        sb.append(") ");

        sb.append("( ");

        // ＭＵＲＥ／ＲＥ／ユニット／監視装置
        sb.append("SELECT ");
        //CWK2-0124PT2 修正開始
//        sb.append("/*+ USE_NL(SOTI,UNIT,OYA ) INDEX(UNIT E_XFERUNIT_N1) "
//                + "INDEX(SOTI E_SOTI_N2) INDEX(MNG E_TUSHIN_MNG_U5) */ ");
        // CWIII-0070SI 削除行
        //sb.append("/*+ USE_NL(SOTI,UNIT,OYA) INDEX(UNIT E_XFERUNIT_N1) "
        //        + "INDEX(SOTI E_SOTI_N2) INDEX(MNG E_TUSHIN_MNG_P) */ ");
        //CWK2-0124PT2 修正終了
        sb.append("    SOTI.A_SOTI_ID, ");
        sb.append("    SOTI.A_SISNKAI_CD ");
        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_XFERUNIT UNIT, ");
        sb.append("    " + bo.getUseSchemaName() + "E_SOTI SOTI, ");
        sb.append("    OYA, ");
        sb.append("    " + bo.getUseSchemaName() + "E_TUSHIN_MNG MNG ");
        sb.append("WHERE ");
        sb.append("    ( ");
        sb.append("        UNIT.A_XFERUNIT_ID = SOTI.A_XFERUNIT_ID AND ");
        sb.append("        UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        SOTI.A_BILL_ID = ? ");
        sb.append("    ) AND ");
        sb.append("    ( ");

        sb.append("        ( ");
        sb.append("            UNIT.A_CENTER_DIV_ID = OYA.A_SOTI_ID AND ");
        sb.append("            OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + " ");
        sb.append("        ) OR ");

        sb.append("        ( ");
        sb.append("            UNIT.A_XFER_ID = OYA.A_SOTI_ID AND ");
        sb.append("            ( ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " OR ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + " ");
        sb.append("            ) ");
        sb.append("        )  OR ");

        sb.append("        ( ");
        sb.append("            UNIT.A_XFERUNIT_ID = OYA.A_SOTI_ID AND ");
        sb.append("            ( ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SLU_COMM_ERROR + " OR ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.FU_COMM_ERROR + " OR ");
        sb.append("                ( ");
        sb.append("                    OYA.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("                    OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " ");
        sb.append("                ) ");
        sb.append("            ) ");
        sb.append("        ) ");
        sb.append("    ) AND ");
        sb.append("    OYA.A_KEIHO_ID = MNG.A_KEIHO_ID AND ");
        sb.append("    MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + " ");


        //CWK2-0124PT2 修正開始
//        sb.append("UNION ALL ");
        sb.append("UNION ");
        //CWK2-0124PT2 修正開始


        // ＭＵＲＥ／ＲＥ／監視装置
        sb.append("SELECT ");
        //CWK2-0124PT2 修正開始
//        sb.append("/*+ USE_NL(SOTI,XFER,OYA ) INDEX(UNIT E_XFERUNIT_N1) "
//                + "INDEX(SOTI E_SOTI_N2) INDEX(MNG E_TUSHIN_MNG_U5) */ ");
        // CWIII-0070SI 削除行
        //sb.append("/*+ USE_NL(SOTI,XFER,OYA) INDEX(XFER E_XFER_N2) "
        //        + "INDEX(SOTI E_SOTI_N2) INDEX(MNG E_TUSHIN_MNG_P) */ ");
        //CWK2-0124PT2 修正終了
        sb.append("    SOTI.A_SOTI_ID, ");
        sb.append("    SOTI.A_SISNKAI_CD ");
        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_XFER XFER, ");
        sb.append("    " + bo.getUseSchemaName() + "E_SOTI SOTI, ");
        sb.append("    OYA, ");
        sb.append("    " + bo.getUseSchemaName() + "E_TUSHIN_MNG MNG ");
        sb.append("WHERE ");
        sb.append("    ( ");
        sb.append("        XFER.A_XFER_ID = SOTI.A_XFER_ID AND ");
        sb.append("        XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        SOTI.A_BILL_ID = ? ");
        sb.append("    ) AND ");
        sb.append("    ( ");

        sb.append("        ( ");
        sb.append("            XFER.A_CENTER_DIV_ID = OYA.A_SOTI_ID AND ");
        sb.append("            OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + " ");
        sb.append("        ) OR ");

        sb.append("        ( ");
        sb.append("            XFER.A_XFER_ID = OYA.A_SOTI_ID AND ");
        sb.append("            ( ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " OR ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + " ");
        sb.append("            ) ");
        sb.append("        ) ");
        sb.append("    ) AND ");
        sb.append("    OYA.A_KEIHO_ID = MNG.A_KEIHO_ID AND ");
        sb.append("    MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + " ");

        //CWK2-0124PT2 修正開始
//        sb.append("UNION ALL ");
        sb.append("UNION ");
        //CWK2-0124PT2 修正開始


        // 監視装置
        sb.append("SELECT ");
        //CWK2-0124PT2 修正開始
//        sb.append("/*+ USE_NL(SOTI,OYA) INDEX(SOTI E_SOTI_N2) INDEX(MNG E_TUSHIN_MNG_U5) */ ");
        // CWIII-0070SI 削除行
        //sb.append("/*+ USE_NL(SOTI,OYA) INDEX(SOTI E_SOTI_N2) INDEX(MNG E_TUSHIN_MNG_P) */ ");
        //CWK2-0124PT2 修正終了
        sb.append("    SOTI.A_SOTI_ID, ");
        sb.append("    SOTI.A_SISNKAI_CD ");
        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_SOTI SOTI, ");
        sb.append("    OYA, ");
        sb.append("    " + bo.getUseSchemaName() + "E_TUSHIN_MNG MNG ");
        sb.append("WHERE ");
        sb.append("    ( ");
        sb.append("        SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        SOTI.A_BILL_ID = ? ");
        sb.append("    ) AND ");

        sb.append("        ( ");
        sb.append("            SOTI.A_SOTI_ID = OYA.A_SOTI_ID AND ");
        sb.append("            ( ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SOTI_COMM_ERROR + " OR ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SNMP_COMM_ERROR + " OR ");
        sb.append("                ( ");
        sb.append("                    OYA.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " AND ");
        sb.append("                    OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " ");
        sb.append("                ) ");
        sb.append("            ) ");
        sb.append("        ) AND ");
        sb.append("    OYA.A_KEIHO_ID = MNG.A_KEIHO_ID AND ");
        sb.append("    MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + " ");

        //CWK2-0124PT2 修正開始
//        sb.append("UNION ALL ");
        sb.append("UNION ");
        //CWK2-0124PT2 修正開始


        // ＭＵＲＥ／ＲＥ／ユニット
        sb.append("SELECT ");
        //CWK2-0124PT2 修正開始
//        sb.append("/*+ USE_NL(UNIT,OYA ) INDEX(UNIT E_XFERUNIT_N2) INDEX(MNG E_TUSHIN_MNG_U5) */ ");
        // CWIII-0070SI 削除行
        //sb.append("/*+ USE_NL(UNIT,OYA) INDEX(UNIT E_XFERUNIT_N2) INDEX(MNG E_TUSHIN_MNG_P) */ ");
        //CWK2-0124PT2 修正終了
        sb.append("    UNIT.A_XFERUNIT_ID A_SOTI_ID, ");
        sb.append("    UNIT.A_SISNKAI_CD ");
        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_XFERUNIT UNIT, ");
        sb.append("    OYA, ");
        sb.append("    " + bo.getUseSchemaName() + "E_TUSHIN_MNG MNG ");
        sb.append("WHERE ");
        sb.append("    ( ");
        sb.append("        UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        UNIT.A_BILL_ID = ? ");
        sb.append("    ) AND ");
        sb.append("    ( ");

        sb.append("        ( ");
        sb.append("            UNIT.A_CENTER_DIV_ID = OYA.A_SOTI_ID AND ");
        sb.append("            OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + " ");
        sb.append("        ) OR ");

        sb.append("        ( ");
        sb.append("            UNIT.A_XFER_ID = OYA.A_SOTI_ID AND ");
        sb.append("            ( ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " OR ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + " ");
        sb.append("            ) ");
        sb.append("        )  OR ");

        sb.append("        ( ");
        sb.append("            UNIT.A_XFERUNIT_ID = OYA.A_SOTI_ID AND ");
        sb.append("            ( ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SLU_COMM_ERROR + " OR ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.FU_COMM_ERROR + " OR ");
        sb.append("                ( ");
        sb.append("                    OYA.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("                    OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " ");
        sb.append("                ) ");
        sb.append("            ) ");
        sb.append("        ) ");
        sb.append("    ) AND ");
        sb.append("    OYA.A_KEIHO_ID = MNG.A_KEIHO_ID AND ");
        sb.append("    MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + " ");

        //CWK2-0124PT2 修正開始
//        sb.append("UNION ALL ");
        sb.append("UNION ");
        //CWK2-0124PT2 修正開始


        // ＭＵＲＥ／ＲＥ
        sb.append("SELECT ");
        //CWK2-0124PT2 修正開始
//        sb.append("/*+ USE_NL(XEFR,OYA) INDEX(XFER E_XFER_N2) INDEX(MNG E_TUSHIN_MNG_U5) */ ");
        // CWIII-0070SI 削除行
        //sb.append("/*+ USE_NL(XEFR,OYA) INDEX(XFER E_XFER_N2) INDEX(MNG E_TUSHIN_MNG_P) */ ");
        //CWK2-0124PT2 修正終了
        sb.append("    XFER.A_XFER_ID A_XFER_ID, ");
        sb.append("    XFER.A_SISNKAI_CD ");
        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_XFER XFER, ");
        sb.append("    OYA, ");
        sb.append("    " + bo.getUseSchemaName() + "E_TUSHIN_MNG MNG ");
        sb.append("WHERE ");
        sb.append("    ( ");
        sb.append("        XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        XFER.A_BILL_ID = ? ");
        sb.append("    ) AND ");
        sb.append("    ( ");

        sb.append("        ( ");
        sb.append("            XFER.A_CENTER_DIV_ID = OYA.A_SOTI_ID AND ");
        sb.append("            OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + " ");
        sb.append("        ) OR ");

        sb.append("        ( ");
        sb.append("            XFER.A_XFER_ID = OYA.A_SOTI_ID AND ");
        sb.append("            ( ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " OR ");
        sb.append("                OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + " ");
        sb.append("            ) ");
        sb.append("        ) ");
        sb.append("    ) AND ");
        sb.append("    OYA.A_KEIHO_ID = MNG.A_KEIHO_ID AND ");
        sb.append("    MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + " ");

        //CWK2-0124PT2 修正開始
//        sb.append("UNION ALL ");
        sb.append("UNION ");
        //CWK2-0124PT2 修正開始


        // ＭＵＲＥ
        sb.append("SELECT ");
        // CWIII-0070SI 削除行
        //sb.append("/*+ USE_NL(CENTER,OYA) INDEX(CENTER E_CENTER_DIV_N4) */ ");
        sb.append("    CENTER.A_CENTER_DIV_ID A_SOTI_ID, ");
        sb.append("    CENTER.A_SISNKAI_CD ");
        sb.append("FROM ");
        sb.append("    " + bo.getUseSchemaName() + "E_CENTER_DIV CENTER, ");
        sb.append("    OYA ");
        sb.append("WHERE ");
        sb.append("    ( ");
        sb.append("        CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("        CENTER.A_BILL_ID = ? ");
        sb.append("    ) AND ");

        sb.append("        ( ");
        sb.append("            CENTER.A_CENTER_DIV_ID = OYA.A_SOTI_ID AND ");
        sb.append("            OYA.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + " ");
        sb.append("        ) ");


        sb.append(")) SOTI_KO ");

        sb.append("WHERE ");
        sb.append("    KEIHO.A_BILL_ID = ? AND ");
        sb.append("    KEIHO.A_SOTI_ID = SOTI_KO.A_SOTI_ID AND ");
        sb.append("    ( ");
        sb.append("        KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " OR ");
        sb.append("        KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.MJ + " OR ");
        sb.append("        KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE + " OR ");
        sb.append("        KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " OR ");
        sb.append("        KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.MN + " OR ");
        sb.append("        KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.ST + " ");
        //CWK2-0124PT2 修正開始
        //sb.append("    ) ");
        sb.append("    ) AND");
        sb.append("    SISNKAI.A_SISNKAI_CD = SOTI_KO.A_SISNKAI_CD ");
        //CWK2-0124PT2 修正終了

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
        ps.setString(index++, bo.getBillId());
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
            //CWK2-0124PT2 追加開始
            row.setGykFlg(rs.getInt("A_GYK_FLG"));
            //CWK2-0124PT2 追加終了

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log$
 */