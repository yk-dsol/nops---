package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;

/**
 * <p>[概 要] 現在の新設中設備監視設定内容を取得するための DAO です。</p>
 * <p>[詳 細] 対象設定用新設中設備監視設定テーブルから現在の登録内容を取得します。</p>
 * <p>[備 考] 新設中設備監視設定画面の遷移元が監視区域表示（災対・情報表示・
 *            お客様監視）画面、かつ激甚状態が通常運用中の場合に使用されます。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] CWK2-0135MA 対応により追加。<br>
 *            2007/01/17 v2_2-20 変更<br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2006/09/14 重井 真 初版
 * @author 2007/01/17 小西仁志 v2_2-20変更
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 */
public final class SelectSetupNewEquipMonitorSnapMesrNormalDAO
    extends AbstractDblinkSelectDAO
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * マスタ検索パターン：自センタのみ検索
     */
    public static final int PATTERN_SELF_SITE = 1;

    /**
     * マスタ検索パターン：対向センタのみ検索
     */
    public static final int PATTERN_OTHER_SITE = 2;

    /**
     * マスタ検索パターン：東西両センタ検索
     */
    public static final int PATTERN_BOTH_SITE = 3;

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_NEW_EQUIP_MONITOR_SNAP_MESR_NORMAL_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "SelectSetupNewEquipMonitorSnapMesrNormalDAO");

    /**
     * 全表示のレコードを検索するための SELECT 文です。
     */
    private static final String SELECT_WHOLE
        = "SELECT "
        + HINT + " "
        + "0 AS A_SITEN_CD, "
        + "0 AS A_EIGYO_CD, "
        + "0 AS A_SC_CD, "
        + "NULL AS A_BILL_ID, "
        + "NULL AS A_SOTI_ID, "
        + "A_SETTEI_CD, "
        + "NULL AS A_BILL_NM "
        + "FROM "
        //v2_2-20変更行
        //+ "E_TS_SIN_SET_KAN "
        + "E_TS_SIN_SET_KANS22 "
        + "WHERE "
        + "A_TERM_ID = ? "
        + "AND "
        + "A_USERKBN_CD = ? "
        + "AND "
        + "A_SETTEI_CD = ? ";

    /**
     * 個別表示のレコードを検索するための SELECT 文です。
     */
    private static final String SELECT_INDIV
        = "SELECT "
        + HINT + " "
        + "A.A_SITEN_CD, "
        + "A.A_EIGYO_CD, "
        + "A.A_SC_CD, "
        + "RTRIM(A.A_BILL_ID) AS A_BILL_ID, "
        + "RTRIM(A.A_SOTI_ID) AS A_SOTI_ID, "
        + "A.A_SETTEI_CD, "
        + "NVL(RTRIM(B.A_BILL_NM), '？？？？？？？？？？？？') AS A_BILL_NM "
        + "FROM "
        //v2_2-20変更行
        //+ "E_TS_SIN_SET_KAN A, "
        + "E_TS_SIN_SET_KANS22 A, "
        + "E_KIKIBILL{0} B "
        + "WHERE "
        + "A.A_TERM_ID = ? "
        + "AND "
        + "A.A_USERKBN_CD = ? "
        + "AND "
        + "A.A_SETTEI_CD = ? "
        + "AND "
        + "B.A_BILL_ID = A.A_BILL_ID "
        + "AND "
        + "B.A_GENYOU_FLG = ? ";

    /**
     * マスタ検索パターンです。
     */
    private final int masterSearchPattern;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param newMasterSearchPattern 検索パターン
     */
    public SelectSetupNewEquipMonitorSnapMesrNormalDAO(String userId, int newMasterSearchPattern) {
        super(FUNCTION_NAME, userId);
        masterSearchPattern = newMasterSearchPattern;
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        sb.append(SELECT_WHOLE);
        sb.append("UNION ALL ");

        if ((masterSearchPattern & PATTERN_SELF_SITE) != 0) {
            sb.append(SELECT_INDIV.replaceFirst("\\{0\\}", ""));
        }

        if (masterSearchPattern == PATTERN_BOTH_SITE) {
            sb.append("UNION ALL ");
        }

        if ((masterSearchPattern & PATTERN_OTHER_SITE) != 0) {
            sb.append(SELECT_INDIV.replaceFirst("\\{0\\}", getDblinkName()));
        }

        sb.append("ORDER BY ");
        sb.append("A_SOTI_ID ASC");

        return sb.toString();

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
    )   throws SQLException
    {

        SetupNewEquipMonitorBO param = (SetupNewEquipMonitorBO)bo;
        String termId = param.getTermId();
        int userKbnCd = param.getUserKbnCd();

        int index = 1;
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);
        ps.setInt(index++, SetteiCdConstants.ALL);

        int loopCount = (masterSearchPattern == PATTERN_BOTH_SITE) ? 2 : 1;

        for (int i = 0; i < loopCount; i++) {
            ps.setString(index++, termId);
            ps.setInt(index++, userKbnCd);
            ps.setInt(index++, SetteiCdConstants.INDIVIDUAL);
            ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        }

        return ps;

    }

    /**
     * <p>[概 要] SQL 実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List result = new ArrayList();

        while (rs.next()) {
            SetupNewEquipMonitorBO row = new SetupNewEquipMonitorBO();
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSetteiCd(rs.getInt("A_SETTEI_CD"));
            row.setBillName(rs.getString("A_BILL_NM"));
            result.add(row);
        }

        return result;

    }

}

/*
 * $Log$
 */