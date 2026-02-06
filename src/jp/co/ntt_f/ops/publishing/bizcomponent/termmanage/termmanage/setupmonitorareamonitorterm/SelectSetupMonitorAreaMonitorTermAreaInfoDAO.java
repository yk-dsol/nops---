package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareamonitorterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareamonitorterm.SetupMonitorAreaMonitorTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視区域設定機能の監視区域情報取得DAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 * @see AbstractSelectDAO
 */
public final class SelectSetupMonitorAreaMonitorTermAreaInfoDAO
extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorAreaMonitorTermAreaInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_MONITOR_AREA_MONITOR_TERM_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectSetupMonitorAreaMonitorTermAreaInfoDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupMonitorAreaMonitorTermAreaInfoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupMonitorAreaMonitorTermAreaInfoDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        SetupMonitorAreaMonitorTermBO param = (SetupMonitorAreaMonitorTermBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append(" SELECT ");
        //取得項目
        sb.append(HINT); //ヒント句
        sb.append("  RTRIM(EKA.A_SITEN_CD)  AS A_SITEN_CD");
        sb.append(", NVL(RTRIM(ESI.A_SITEN_NM), '？？？？？')  AS A_SITEN_NM");
        sb.append(", RTRIM(EKA.A_EIGYO_CD)  AS A_EIGYO_CD");
        sb.append(", NVL(RTRIM(EE.A_EIGYO_NM), '？？？？？')   AS A_EIGYO_NM");
        sb.append(", RTRIM(EKA.A_SC_CD)     AS A_SC_CD");
        sb.append(", NVL(RTRIM(ES.A_SC_NM), '？？？？？？？？？？')      AS A_SC_NM");
        sb.append(", RTRIM(EKA.A_TERM_GID)  AS A_TERM_GID");
        sb.append(", NVL(RTRIM(ETG.A_TERM_GNM), '？？？？？？？？？？？？')  AS A_TERM_GNM");
        //結合エンティティ
        sb.append(" FROM E_KANSI_AREA     EKA");

        sb.append(" INNER JOIN E_SITEN    ESI");
        sb.append("  ON  EKA.A_SITEN_CD = ESI.A_SITEN_CD");
        sb.append("  AND ESI.A_GENYOU_FLG = ?");

        sb.append(" INNER JOIN E_EIGYO    EE");
        sb.append("  ON  EKA.A_EIGYO_CD = EE.A_EIGYO_CD");
        sb.append("  AND EE.A_GENYOU_FLG = ?");

        sb.append(" INNER JOIN E_SC       ES");
        sb.append("  ON  EKA.A_SC_CD = ES.A_SC_CD");
        sb.append("  AND ES.A_GENYOU_FLG = ?");
        sb.append("  AND ES.A_GYKKNS_FLG = ?");

        sb.append(" INNER JOIN E_TERM_GRP ETG");
        sb.append("  ON  EKA.A_TERM_GID = ETG.A_TERM_GID");
        //抽出条件
        sb.append(" WHERE");
        sb.append("  EKA.A_KANSIP_CD = ?");
        //動的な抽出条件
        if (param.getTermGroupId() != 0) {
            sb.append(" AND EKA.A_TERM_GID  = " + param.getTermGroupId());
        }
        //ソート条件
        sb.append(" ORDER BY");
        sb.append("  EKA.A_SITEN_CD");
        sb.append(", EKA.A_EIGYO_CD");
        sb.append(", EKA.A_SC_CD");

        return sb.toString();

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

        List result = new ArrayList();

        while (rs.next()) {
            SetupMonitorAreaMonitorTermBO row = new SetupMonitorAreaMonitorTermBO();
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setBlockName(rs.getString("A_SITEN_NM"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setPrefName(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScName(rs.getString("A_SC_NM"));
            row.setTermGroupId(rs.getLong("A_TERM_GID"));
            row.setTermGroupName(rs.getString("A_TERM_GNM"));
            result.add(row);
        }
        return result;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo)
    throws SQLException {

        int index = 1;
        SetupMonitorAreaMonitorTermBO param = (SetupMonitorAreaMonitorTermBO)ibo;

        //現用フラグ設定
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt(index++, GykknsFlgConstants.FLAG_OFF);
        ps.setString(index++, param.getMonitorPtnCd());

        return ps;
    }
}

/*
 * $Log: SelectSetupMonitorAreaMonitorTermAreaInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
