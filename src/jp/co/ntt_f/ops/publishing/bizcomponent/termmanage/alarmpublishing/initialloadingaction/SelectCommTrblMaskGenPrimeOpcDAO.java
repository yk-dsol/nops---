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
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
//CWK2-0313PT2 追加開始
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
//CWK2-0313PT2 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;

/**
 * <p>[概 要] 自OPC内の発生中から通信異常マスク警報を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/3/31 CWK2-0199SI3 対応。
 *            2006/3/31 CWK2-0200SI3 対応。
 *            2006/3/31 CWK2-0201SI3 対応。
 *            2006/3/31 CWK2-0202SI3 対応。
 *            2006/3/31 CWK2-0203SI3 対応。
 *            2006/07/06 CWK2-0313PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/3/31 戸谷 孝太郎 CWK2-0199SI3 性能改善
 * @author 2006/3/31 戸谷 孝太郎 CWK2-0200SI3 性能改善
 * @author 2006/3/31 戸谷 孝太郎 CWK2-0201SI3 性能改善
 * @author 2006/3/31 戸谷 孝太郎 CWK2-0202SI3 性能改善
 * @author 2006/3/31 戸谷 孝太郎 CWK2-0203SI3 性能改善
 * @author 2006/07/06 上間 祐芳 CWK2-0313PT2 バグ修正
 * @see AbstractSelectDAO
 */
public final class SelectCommTrblMaskGenPrimeOpcDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectCommTrblMaskGenPrimeOpcDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内発生中通信異常マスク警報検索処理";


    //CWK2-0200SI3 修正開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT = DBUtil.createSelHint("", "SelectCommTrblMaskGenPrimeOpcDAO");
    //CWK2-0200SI3 修正終了

    //CWK2-0200SI3 修正開始
    /**
     * ヒント句（情報転送装置）です。
     */
    private static final String HINT_XFER = DBUtil.createSelHint(
            "ORDERED INDEX(KEIHO E_KEIHO_N2 ) INDEX(KAI E_SISNKAI_N1) INDEX(JGSH E_SISNJGSH_N1) "
            + "INDEX(XFER  E_XFER_N2) USE_NL(KEIHO KAI JGSH XFER)", "SelectCommTrblMaskGenPrimeOpcDAO");
    //CWK2-0200SI3 修正終了

    //CWK2-0201SI3 修正開始
    /**
     * ヒント句（情報転送装置ユニット）です。
     */
    private static final String HINT_XFERUNIT = DBUtil.createSelHint(
            "ORDERED INDEX(KEIHO E_KEIHO_N2 ) INDEX(KAI E_SISNKAI_N1) INDEX(JGSH E_SISNJGSH_N1) "
            + "INDEX(XFERUNIT  E_XFERUNIT_N1) USE_NL(KEIHO KAI JGSH XFERUNIT)", "SelectCommTrblMaskGenPrimeOpcDAO");
    //CWK2-0201SI3 修正終了

    //CWK2-0202SI3 修正開始
    /**
     * ヒント句（監視装置）です。
     */
    private static final String HINT_SOTI = DBUtil.createSelHint(
            "ORDERED INDEX(KEIHO E_KEIHO_N2 ) INDEX(KAI E_SISNKAI_N1) INDEX(JGSH E_SISNJGSH_N1) "
            + "INDEX(SOTI E_SOTI_N13) USE_NL(KEIHO KAI JGSH SOTI)", "SelectCommTrblMaskGenPrimeOpcDAO");
    //CWK2-0202SI3 修正終了

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectCommTrblMaskGenPrimeOpcDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectCommTrblMaskGenPrimeOpcDAO(String newUserId) {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        PublisherParameterBO sbo = (PublisherParameterBO)bo;
        boolean sotiFlg = false;
        String[] fields;
        //CWK2-0200SI3 修正開始
        String hint;
        //CWK2-0200SI3 修正終了

        //CWK2-0199SI3 修正開始
//        if (sbo.getKeihoSibtCd() == KeihoSibtCdConstants.COMM_TROUBLE) {
//            // センタ接続装置を検索
//            if (sbo.getKeihoSistCd() == KeihoSistCdConstants.BASE_ERROR
//                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.MURE_COMM_ERROR) {
//                fields = new String[]{"CENTER.A_CENTER_DIV_C_NM", "CENTER.A_CENTER_DIV_K_NM",
//                        "CENTER.A_SISNKAI_CD", "CENTER.A_SISNJGSH_CD",
//                        "CENTER.A_KIKI_CD", Integer.toString(SotiIfCdConstants.METALLIC),
//                        "CENTER.A_GOKI", Integer.toString(SinsetuFlgConstants.FLAG_OFF),
//                        sbo.getUseSchemaName() + "E_CENTER_DIV", "CENTER", "CENTER.A_CENTER_DIV_ID"};
//            // 情報転送装置を検索
//            } else if (sbo.getKeihoSistCd() == KeihoSistCdConstants.RE_COMM_ERROR
//                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT) {
//                fields = new String[]{"XFER.A_XFER_CNM", "XFER.A_XFER_KNM",
//                        "XFER.A_SISNKAI_CD", "XFER.A_SISNJGSH_CD",
//                        "XFER.A_KIKI_CD", Integer.toString(SotiIfCdConstants.METALLIC),
//                        "XFER.A_GOKI", Integer.toString(SinsetuFlgConstants.FLAG_OFF),
//                        sbo.getUseSchemaName() + "E_XFER", "XFER", "XFER.A_XFER_ID"};
//            // 情報転送装置ユニットを検索
//            } else if (sbo.getKeihoSistCd() == KeihoSistCdConstants.SLU_COMM_ERROR
//                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR
//                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.FU_COMM_ERROR) {
//                fields = new String[]{"XFERUNIT.A_XFERUNIT_CNM", "XFERUNIT.A_XFERUNIT_KNM",
//                        "XFERUNIT.A_SISNKAI_CD", "XFERUNIT.A_SISNJGSH_CD",
//                        "XFERUNIT.A_KIKI_CD", Integer.toString(SotiIfCdConstants.METALLIC),
//                        "XFERUNIT.A_GOKI", Integer.toString(SinsetuFlgConstants.FLAG_OFF),
//                        sbo.getUseSchemaName() + "E_XFERUNIT", "XFERUNIT", "XFERUNIT.A_XFERUNIT_ID"};
//            // 簡易REを検索
//            } else if (sbo.getKeihoSistCd() == KeihoSistCdConstants.BKUPRE_COMM_ERROR) {
//                fields = new String[]{"KANNIRE.A_KANNIRE_CNM", "KANNIRE.A_KANNIRE_KNM",
//                        "KANNIRE.A_SISNKAI_CD", "KANNIRE.A_SISNJGSH_CD",
//                        "KANNIRE.A_KIKI_CD", Integer.toString(SotiIfCdConstants.METALLIC),
//                        "KANNIRE.A_GOKI", Integer.toString(SinsetuFlgConstants.FLAG_OFF),
//                        sbo.getUseSchemaName() + "E_KANNIRE", "KANNIRE", "KANNIRE.A_KANNIRE_ID"};
//            // 監視装置を検索
//            } else {
//                fields = new String[]{"SOTI.A_SOT_NM1", "SOTI.A_SOT_NM2",
//                        "SOTI.A_SISNKAI_CD", "SOTI.A_SISNJGSH_CD",
//                        "SOTI.A_KIKI_CD", "SOTI.A_SOTI_IF_CD",
//                        "SOTI.A_GOKI", "SOTI.A_SINSETU_FLG",
//                        sbo.getUseSchemaName() + "E_SOTI", "SOTI", "SOTI.A_SOTI_ID"};
//                sotiFlg = true;
//            }
//        // 監視装置を検索
//        } else {
//            fields = new String[]{"SOTI.A_SOT_NM1", "SOTI.A_SOT_NM2",
//                    "SOTI.A_SISNKAI_CD", "SOTI.A_SISNJGSH_CD",
//                    "SOTI.A_KIKI_CD", "SOTI.A_SOTI_IF_CD",
//                    "SOTI.A_GOKI", "SOTI.A_SINSETU_FLG",
//                    sbo.getUseSchemaName() + "E_SOTI", "SOTI", "SOTI.A_SOTI_ID"};
//            sotiFlg = true;
//        }

        if (sbo.getKeihoSibtCd() == KeihoSibtCdConstants.COMM_TROUBLE) {
            // 情報転送装置を検索
            if (sbo.getKeihoSistCd() == KeihoSistCdConstants.RE_COMM_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT) {
                //CWK2-0200SI3 修正開始
                hint = HINT_XFER;
                //CWK2-0200SI3 修正終了
                fields = new String[]{"XFER.A_XFER_CNM", "XFER.A_XFER_KNM",
                        "XFER.A_SISNKAI_CD", "XFER.A_SISNJGSH_CD",
                        "XFER.A_KIKI_CD", Integer.toString(SotiIfCdConstants.METALLIC),
                        "XFER.A_GOKI", Integer.toString(SinsetuFlgConstants.FLAG_OFF),
                        sbo.getUseSchemaName() + "E_XFER", "XFER", "XFER.A_XFER_ID"};
            // 情報転送装置ユニットを検索
            } else if (sbo.getKeihoSistCd() == KeihoSistCdConstants.SLU_COMM_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.FU_COMM_ERROR) {
                //CWK2-0201SI3 修正開始
                hint = HINT_XFERUNIT;
                //CWK2-0201SI3 修正終了
                fields = new String[]{"XFERUNIT.A_XFERUNIT_CNM", "XFERUNIT.A_XFERUNIT_KNM",
                        "XFERUNIT.A_SISNKAI_CD", "XFERUNIT.A_SISNJGSH_CD",
                        "XFERUNIT.A_KIKI_CD", Integer.toString(SotiIfCdConstants.METALLIC),
                        "XFERUNIT.A_GOKI", Integer.toString(SinsetuFlgConstants.FLAG_OFF),
                        sbo.getUseSchemaName() + "E_XFERUNIT", "XFERUNIT", "XFERUNIT.A_XFERUNIT_ID"};
            // 監視装置を検索
            } else {
                //CWK2-0202SI3 修正開始
                hint = HINT_SOTI;
                //CWK2-0202SI3 修正終了
                fields = new String[]{"SOTI.A_SOT_NM1", "SOTI.A_SOT_NM2",
                        "SOTI.A_SISNKAI_CD", "SOTI.A_SISNJGSH_CD",
                        "SOTI.A_KIKI_CD", "SOTI.A_SOTI_IF_CD",
                        "SOTI.A_GOKI", "SOTI.A_SINSETU_FLG",
                        sbo.getUseSchemaName() + "E_SOTI", "SOTI", "SOTI.A_SOTI_ID"};
                sotiFlg = true;
            }
        // 監視装置を検索
        } else {
            //CWK2-0202SI3 修正開始
            hint = HINT_SOTI;
            //CWK2-0202SI3 修正終了
            fields = new String[]{"SOTI.A_SOT_NM1", "SOTI.A_SOT_NM2",
                    "SOTI.A_SISNKAI_CD", "SOTI.A_SISNJGSH_CD",
                    "SOTI.A_KIKI_CD", "SOTI.A_SOTI_IF_CD",
                    "SOTI.A_GOKI", "SOTI.A_SINSETU_FLG",
                    sbo.getUseSchemaName() + "E_SOTI", "SOTI", "SOTI.A_SOTI_ID"};
            sotiFlg = true;
        }
        //CWK2-0199SI3 修正終了

        sb.append("SELECT ");
        //CWK2-0200SI3 修正開始
        //sb.append(HINT + " ");
        sb.append(hint + " ");
        //CWK2-0200SI3 修正終了
        sb.append("KEIHO.A_KEIHO_ID, ");
        sb.append("KEIHO.A_KHATU_DT, ");
        sb.append("KEIHO.A_MB_FLG, ");
        sb.append("KEIHO.A_SOTI_ID, ");
        sb.append(fields[0] + " A_SOT_NM1, ");
        sb.append(fields[1] + " A_SOT_NM2, ");
        sb.append(fields[2] + " A_SISNKAI_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append(fields[3] + " A_SISNJGSH_CD, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append(fields[4] + " A_KIKI_CD, ");

        sb.append("DECODE( ");
        sb.append("(SELECT ");
        //CWK2-0200SI3 修正開始
        sb.append("/*+ INDEX(KEIHO_RE E_KEIHO_N2) INDEX(XFER E_XFER_N2) */ ");
        //CWK2-0200SI3 修正終了
        sb.append("COUNT (KEIHO.A_KEIHO_ID) ");
        sb.append("FROM ");
        sb.append(sbo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO_RE, ");
        sb.append(sbo.getUseSchemaName());
        sb.append("E_XFER XFER ");
        sb.append("WHERE ");
        sb.append("KEIHO.A_XFER_ID = XFER.A_XFER_ID AND ");
        sb.append("XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("XFER.A_XFER_ID = KEIHO_RE.A_SOTI_ID AND ");
        sb.append("KEIHO_RE.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.RE_TESTING + "), ");
        sb.append("0, 0, 1) A_RESIKEN_FLG, ");

        sb.append("KEIHO.A_FLOOR_CD, ");
        sb.append("KEIHO.A_FLOOR_NM, ");
        sb.append(fields[5] + " A_SOTI_IF_CD, ");
        sb.append(fields[6] + " A_GOKI, ");
        if (!sotiFlg) {
            sb.append(NullValueConstants.INT_NULL + " A_UNIT_SU, ");
        } else {
            sb.append("DECODE(SOTI.A_UNIT_SYU_MDT, NULL, "
                   + NullValueConstants.INT_NULL + ", SOTI.A_UNIT_SU) A_UNIT_SU, ");
        }
        sb.append("KEIHO.A_KEIHODT_SBT, ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHO.A_KEIHO_SIST_CD, ");
        sb.append("KEIHO.A_KEIHOUSBT_CD, ");
        sb.append("KEIHO.A_KEIHOUSBT_NM, ");
        sb.append("KEIHO.A_KYOYU_FLG, ");
        sb.append("KEIHO.A_KEIHOU_CD, ");
        sb.append("KEIHO.A_KEIHOU_NM, ");
        sb.append("KEIHO.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHO.A_TAIOUBUNRUI_NM, ");

        sb.append("DECODE( ");
        sb.append("(SELECT ");
        //CWK2-0200SI3 修正開始
        sb.append("/*+ INDEX(KEIHO_DT E_KEIHO_N2) */ ");
        //CWK2-0200SI3 修正終了
        sb.append("COUNT(KEIHO.A_KEIHO_ID) ");
        sb.append("FROM ");
        sb.append(sbo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO_DT ");
        sb.append("WHERE ");
        sb.append("KEIHO_DT.A_SOTI_ID = KEIHO.A_SOTI_ID AND ");
        sb.append("KEIHO_DT.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.DT + "), ");
        sb.append("0, 0, 1) A_SIKEN_FLG, ");

        sb.append(fields[7] + " A_SINSETU_FLG, ");
        sb.append("KEIHO.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHO.A_TIDENMSKC_FLG, ");
        sb.append("KEIHO.A_ENSIKEN_FLG, ");
        sb.append("KEIHO.A_TUSHINC_FLG, ");
        sb.append("KEIHO.A_HOUDEN_FLG, ");
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHO.A_TIKITANSISBT_CD, ");
        sb.append("KEIHO.A_KEISOKU_GID, ");
        sb.append("KEIHO.A_SHINDAN_G ");

        //CWK2-0200SI3 修正開始
        //sb.append("FROM ");
        //sb.append(sbo.getUseSchemaName());
        //sb.append("E_KEIHO KEIHO, ");
        //sb.append("E_SISNKAI KAI, ");
        //sb.append("E_SISNJGSH JGSH, ");
        //sb.append(fields[8] + " " + fields[9] + " ");

        sb.append("FROM ");
        sb.append(sbo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO, ");
        sb.append(fields[8] + " " + fields[9] + ", ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");
        //CWK2-0200SI3 修正終了


        sb.append("WHERE ");
        sb.append("KEIHO.A_BILL_ID = ? AND ");
        sb.append("KEIHO.A_KEIHOU_CD = ? AND ");
        sb.append("KEIHO.A_KEIHOUSBT_CD = ? AND ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD = ? AND ");
        sb.append("KEIHO.A_KEIHO_SIST_CD = ? AND ");
        sb.append("KEIHO.A_SOTI_ID = ? AND ");
        sb.append("KEIHO.A_SOTI_ID = " + fields[10] + " AND ");
        sb.append(fields[9] + ".A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append(fields[9] + ".A_SISNKAI_CD = KAI.A_SISNKAI_CD AND ");
        sb.append("KAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append(fields[9] + ".A_SISNJGSH_CD = JGSH.A_SISNJGSH_CD AND ");
        sb.append("JGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);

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

        PublisherParameterBO pbo = (PublisherParameterBO)ibo;

        int index = 1;
        ps.setString(index++, pbo.getBillId());
        ps.setInt(index++, pbo.getKeihouCd());
        ps.setInt(index++, pbo.getKeihousbtCd());
        ps.setInt(index++, pbo.getKeihoSibtCd());
        ps.setInt(index++, pbo.getKeihoSistCd());
        ps.setString(index++, pbo.getSotiId());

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
        //CWK2-0313PT2 追加開始
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        //CWK2-0313PT2 追加終了

        while (rs.next()) {

            AlarmDetailBO row = new AlarmDetailBO();

            row.setGenId(rs.getLong("A_KEIHO_ID"));
            row.setKhafuDt(rs.getTimestamp("A_KHATU_DT"));
            row.setMbFlg(rs.getInt("A_MB_FLG"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSotNm1(rs.getString("A_SOT_NM1"));
            row.setSotNm2(rs.getString("A_SOT_NM2"));
            row.setSSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            row.setSSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            row.setSisnjgshCd(rs.getInt("A_SISNJGSH_CD"));
            row.setSisnjgshNm(rs.getString("A_SISNJGSH_NM"));
            row.setKikiCd(rs.getLong("A_KIKI_CD"));
            row.setResikenFlg(rs.getInt("A_RESIKEN_FLG"));
            row.setFloorCd(rs.getInt("A_FLOOR_CD"));
            row.setFloorNm(rs.getString("A_FLOOR_NM"));
            row.setSotiIfCd(rs.getInt("A_SOTI_IF_CD"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setUnitSu(rs.getInt("A_UNIT_SU"));
            row.setKeihodtSbt(rs.getInt("A_KEIHODT_SBT"));
            row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
            row.setKeihousbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            row.setKeihousbtNm(rs.getString("A_KEIHOUSBT_NM"));
            row.setKyoyuFlg(rs.getInt("A_KYOYU_FLG"));
            row.setKeihouCd(rs.getInt("A_KEIHOU_CD"));
            row.setKeihouNm(rs.getString("A_KEIHOU_NM"));
            //CWK2-0313PT2 修正開始
//          row.setTaioubunruiCd(rs.getInt("A_TAIOUBUNRUI_CD"));
            row.setTaioubunruiCd(rsWrap.getIntNull("A_TAIOUBUNRUI_CD"));
            //CWK2-0313PT2 修正終了
            row.setTaioubunruiNm(rs.getString("A_TAIOUBUNRUI_NM"));
            row.setSikenFlg(rs.getInt("A_SIKEN_FLG"));
            row.setSinsetuFlg(rs.getInt("A_SINSETU_FLG"));
            row.setKeihoMskcFlg(rs.getInt("A_KEIHO_MSKC_FLG"));
            row.setTidenmskcFlg(rs.getInt("A_TIDENMSKC_FLG"));
            row.setEnsikenFlg(rs.getInt("A_ENSIKEN_FLG"));
            row.setTushincFlg(rs.getInt("A_TUSHINC_FLG"));
            row.setHoudenFlg(rs.getInt("A_HOUDEN_FLG"));
            row.setGykFlg(rs.getInt("A_GYK_FLG"));
            row.setTikitansisbtCd(rs.getInt("A_TIKITANSISBT_CD"));
            row.setKeisokuGid(rs.getLong("A_KEISOKU_GID"));
            row.setShindanG(rs.getString("A_SHINDAN_G"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: SelectCommTrblMaskGenPrimeOpcDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */