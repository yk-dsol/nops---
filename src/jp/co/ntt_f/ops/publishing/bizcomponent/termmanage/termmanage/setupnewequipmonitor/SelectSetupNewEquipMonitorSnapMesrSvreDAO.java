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

/**
 * <p>[概 要] 現在の新設中設備監視設定内容を取得するための DAO です。</p>
 * <p>[詳 細] 対象設定用新設中設備監視設定テーブルから現在の登録内容を取得します。</p>
 * <p>[備 考] 新設中設備監視設定画面の遷移元が監視区域表示（災対・情報表示・
 *            お客様監視）画面、かつ激甚状態が激甚運用中の場合に使用されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0135MA 対応により追加。</p>
 * <p>[履 歴] 2007/01/17 v2_2-20 変更 </p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/07 重井 真 初版
 * @author 2007/01/17 小西仁志 v2_2-20変更
 */
public final class SelectSetupNewEquipMonitorSnapMesrSvreDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupNewEquipMonitorSnapMesrSvreDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_NEW_EQUIP_MONITOR_SNAP_MESR_SVRE_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "SelectSetupNewEquipMonitorSnapMesrSvreDAO");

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
        //+ "E_TS_SIN_SET_KAN "
        + "E_TS_SIN_SET_KANS22 "
        + "WHERE "
        + "A_TERM_ID = ? "
        + "AND "
        + "A_USERKBN_CD = ? "
        + "AND "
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
        //+ "E_TS_SIN_SET_KAN A, "
        + "E_TS_SIN_SET_KANS22 A, "
        + "V_KIKIBILL B "
        + "WHERE "
        + "A.A_TERM_ID = ? "
        + "AND "
        + "A.A_USERKBN_CD = ? "
        + "AND "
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
    public SelectSetupNewEquipMonitorSnapMesrSvreDAO(String userId) {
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
        return SQL;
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
        ps.setString(index++, termId);
        ps.setInt(index++, userKbnCd);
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
 * $Log: SelectSetupNewEquipMonitorSnapMesrSvreDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
