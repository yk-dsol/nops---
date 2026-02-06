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
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] 現在の新設中設備監視設定内容を取得するための DAO です。</p>
 * <p>[詳 細] 新設中設備監視設定テーブルから現在の登録内容を取得します。</p>
 * <p>[備 考] 新設中設備監視設定画面の遷移元が監視状況表示（監視端末）画面の
 *            場合に使用されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0135MA 対応により追加。</p>
 * <p>[履 歴] 2007/01/17 v2_2-20 変更 </p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/07 重井 真 初版
 * @author 2007/01/17 小西仁志 v2_2-20変更
 */
public final class SelectSetupNewEquipMonitorSnapSttnDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupNewEquipMonitorSnapSttnDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_NEW_EQUIP_MONITOR_SNAP_STTN_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "SelectSetupNewEquipMonitorSnapSttnDAO");

    /**
     * この DAO で実行する SQL 文です。
     */
    private static final String SQL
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
        //+ "E_SINSETU_KANSI "
        + "E_SINSETU_KANSIS22 "
        + "WHERE "
        + "A_SETTEI_CD = ? "
        + "UNION ALL "
        + "SELECT "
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
        //+ "E_SINSETU_KANSI A, "
        + "E_SINSETU_KANSIS22 A, "
        + "{0} B "
        + "WHERE "
        + "A.A_SETTEI_CD = ? "
        + "AND "
        + "B.A_BILL_ID = A.A_BILL_ID "
        + "AND "
        + "B.A_GENYOU_FLG = ? "
        + "ORDER BY "
        + "A_SOTI_ID ASC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupNewEquipMonitorSnapSttnDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {

        String billTable = null;

        if (PublishingUtil.isSvreOpretion()) {
            // 激甚運用中はビューからビル名を取得する
            billTable = "V_KIKIBILL";
        } else {
            // 通常運用中はテーブルからビル名を取得する
            billTable = "E_KIKIBILL";
        }

        return SQL.replaceFirst("\\{0\\}", billTable);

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

        int index = 1;
        ps.setInt(index++, SetteiCdConstants.ALL);
        ps.setInt(index++, SetteiCdConstants.INDIVIDUAL);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);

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
 * $Log: SelectSetupNewEquipMonitorSnapSttnDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
