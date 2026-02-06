package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報変換にて使用される個別警報の項目を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0152 対応。
 *            2005/12/27 CWK2-0255 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @see AbstractSelectDAO
 */
public final class SelectSotiDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSotiDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報変換個別警報検索";

    /**
     * センタ接続装置用のヒント句です。
     */
    private static final String HINT_CENTER_DIV = DBUtil.createSelHint(
            "USE_NL(E_SISNKAI E_CENTER_DIV E_SISNJGSH) INDEX(E_SISNKAI E_SISNKAI_N2)"
            + " INDEX(E_CENTER_DIV E_CENTER_DIV_N1) INDEX(E_SISNJGSH E_SISNJGSH_N1)", "SelectSotiDAO");

    /**
     * 情報転送装置用のヒント句です。
     */
    private static final String HINT_XFER = DBUtil.createSelHint(
            "INDEX(E_SISNKAI E_SISNKAI_N2) INDEX(E_XFER E_XFER_N2) INDEX(E_SISNJGSH E_SISNJGSH_N1)", "SelectSotiDAO");

    /**
     * 情報転送装置ユニット用のヒント句です。
     */
    private static final String HINT_XFERUNIT = DBUtil.createSelHint(
            "USE_NL(E_SISNJGSH E_XFERUNIT E_SISNKAI) INDEX(E_SISNKAI E_SISNKAI_N2)"
            + " INDEX(E_XFERUNIT E_XFERUNIT_N1) INDEX(E_SISNJGSH E_SISNJGSH_N1)", "SelectSotiDAO");

    /**
     * 監視装置用のヒント句です。
     */
    private static final String HINT_SOTI = DBUtil.createSelHint(
            "USE_NL(E_SISNKAI E_SOTI E_SISNJGSH) INDEX(E_SISNKAI E_SISNKAI_N2) INDEX(E_SOTI E_SOTI_N13)"
            + " INDEX(E_SISNJGSH E_SISNJGSH_N1)", "SelectSotiDAO");

    /**
     * 簡易ＲＥ用のヒント句です。
     */
    private static final String HINT_KANNIRE = DBUtil.createSelHint(
            "USE_NL(E_SISNJGSH E_SISNKAI E_KANNIRE) INDEX(E_KANNIRE E_KANNIRE_N1) INDEX(E_SISNKAI E_SISNKAI_N2)"
            + " INDEX(E_SISNJGSH E_SISNJGSH_N1)", "SelectSotiDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectSotiDAO() {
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
        AlarmDetailBO sbo = (AlarmDetailBO)bo;

        String[] fields;

        // 通信異常警報判定
        if (sbo.getKeihoSibtCd() == KeihoSibtCdConstants.COMM_TROUBLE) {
            // センタ接続装置
            if (sbo.getKeihoSistCd() == KeihoSistCdConstants.BASE_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.MURE_COMM_ERROR) {
                fields = new String[]{
                        "E_CENTER_DIV.A_CENTER_DIV_C_NM", "E_CENTER_DIV.A_CENTER_DIV_K_NM",
                        "E_CENTER_DIV.A_KIKI_CD", "1", "E_CENTER_DIV.A_GOKI", "E_CENTER_DIV",
                        "E_CENTER_DIV.A_CENTER_DIV_ID", HINT_CENTER_DIV};
            // 情報転送装置
            } else if (sbo.getKeihoSistCd() == KeihoSistCdConstants.RE_COMM_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT) {
                fields = new String[]{
                        "E_XFER.A_XFER_CNM", "E_XFER.A_XFER_KNM",
                        "E_XFER.A_KIKI_CD", "1", "E_XFER.A_GOKI", "E_XFER",
                        "E_XFER.A_XFER_ID", HINT_XFER};
            // 情報転送装置ユニット
            } else if (sbo.getKeihoSistCd() == KeihoSistCdConstants.SLU_COMM_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.FU_COMM_ERROR) {
                fields = new String[]{
                        "E_XFERUNIT.A_XFERUNIT_CNM", "E_XFERUNIT.A_XFERUNIT_KNM",
                        "E_XFERUNIT.A_KIKI_CD", "1", "E_XFERUNIT.A_GOKI", "E_XFERUNIT",
                        "E_XFERUNIT.A_XFERUNIT_ID", HINT_XFERUNIT};
            // 簡易RE
            } else if (sbo.getKeihoSistCd() == KeihoSistCdConstants.BKUPRE_COMM_ERROR) {
                fields = new String[]{
                        "E_KANNIRE.A_KANNIRE_CNM", "E_KANNIRE.A_KANNIRE_KNM",
                        "E_KANNIRE.A_KIKI_CD", "1", "E_KANNIRE.A_GOKI", "E_KANNIRE",
                        "E_KANNIRE.A_KANNIRE_ID", HINT_KANNIRE};
            // 監視装置
            } else {
                fields = new String[]{
                        "E_SOTI.A_SOT_NM1", "E_SOTI.A_SOT_NM2",
                        "E_SOTI.A_KIKI_CD", "E_SOTI.A_SOTI_IF_CD", "E_SOTI.A_GOKI", "E_SOTI",
                        "E_SOTI.A_SOTI_ID", HINT_SOTI};
            }
        } else {

            // 情報転送装置
            if (sbo.getKeihousbtCd() == KeihouSbtCdConstants.RE_TESTING) {
                fields = new String[]{
                        "E_XFER.A_XFER_CNM", "E_XFER.A_XFER_KNM",
                        "E_XFER.A_KIKI_CD", "1", "E_XFER.A_GOKI", "E_XFER",
                        "E_XFER.A_XFER_ID", HINT_XFER};
            // 簡易RE
            } else if (sbo.getMbFlg() == MbFlgConstants.BKUPRE) {
                fields = new String[]{
                        "E_KANNIRE.A_KANNIRE_CNM", "E_KANNIRE.A_KANNIRE_KNM",
                        "E_KANNIRE.A_KIKI_CD", "1", "E_KANNIRE.A_GOKI", "E_KANNIRE",
                        "E_KANNIRE.A_KANNIRE_ID", HINT_KANNIRE};
            // 監視装置
            } else {
                fields = new String[]{
                        "E_SOTI.A_SOT_NM1", "E_SOTI.A_SOT_NM2",
                        "E_SOTI.A_KIKI_CD", "E_SOTI.A_SOTI_IF_CD", "E_SOTI.A_GOKI", "E_SOTI",
                        "E_SOTI.A_SOTI_ID", HINT_SOTI};
            }
        }

        sb.append("SELECT ");
        sb.append(fields[7]).append(" ");
        sb.append(fields[0]).append(" A_SOT_NM1, ");
        sb.append(fields[1]).append(" A_SOT_NM2, ");
        sb.append("E_SISNKAI.A_SISNKAI_NM A_SISNKAI_NM, ");
        sb.append("E_SISNJGSH.A_SISNJGSH_NM A_SISNJGSH_NM, ");
        sb.append(fields[2]).append(" A_KIKI_CD, ");
        sb.append(fields[3]).append(" A_SOTI_IF_CD, ");
        sb.append(fields[4]).append(" A_GOKI, ");
        sb.append("E_SISNKAI.A_GYK_FLG A_GYK_FLG ");
        sb.append("FROM ");
        sb.append("(").append(fields[5]);
        sb.append(" INNER JOIN E_SISNJGSH ON ").append(fields[5]).append(".A_SISNJGSH_CD = E_SISNJGSH.A_SISNJGSH_CD)");
        sb.append(" INNER JOIN E_SISNKAI ON ").append(fields[5]).append(".A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD ");
        sb.append("WHERE ");
        sb.append(fields[5]).append(".A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" AND ");
        sb.append("E_SISNKAI.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" AND ");
        sb.append("E_SISNJGSH.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" AND ");
        sb.append(fields[6]).append(" = ? ");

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

        AlarmDetailBO bo = (AlarmDetailBO)ibo;

        ps.setString(1, bo.getSotiId());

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
        AlarmDetailBO row = new AlarmDetailBO();

        while (rs.next()) {

            row.setSotNm1(rs.getString("A_SOT_NM1"));
            row.setSotNm2(rs.getString("A_SOT_NM2"));
            row.setSSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            row.setSisnjgshNm(rs.getString("A_SISNJGSH_NM"));
            row.setKikiCd(rs.getLong("A_KIKI_CD"));
            row.setSotiIfCd(rs.getInt("A_SOTI_IF_CD"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setGykFlg(rs.getInt("A_GYK_FLG"));

            list.add(row);
        }
        return list;
    }

}

/*
 * $Log: SelectSotiDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
