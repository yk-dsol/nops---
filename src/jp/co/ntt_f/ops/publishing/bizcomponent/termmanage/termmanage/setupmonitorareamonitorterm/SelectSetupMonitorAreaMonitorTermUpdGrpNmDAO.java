package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareamonitorterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareamonitorterm.SetupMonitorAreaMonitorTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 区域更新対象の端末グループ名称取得DAOクラスです。</p>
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
public final class SelectSetupMonitorAreaMonitorTermUpdGrpNmDAO
extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorAreaMonitorTermUpdGrpNmDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_MONITOR_AREA_TERM_UPD_GRP_NM_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectSetupMonitorAreaMonitorTermUpdGrpNmDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupMonitorAreaMonitorTermUpdGrpNmDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupMonitorAreaMonitorTermUpdGrpNmDAO(String userId) {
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

        //値取得
        StringBuffer sb = new StringBuffer();

        // 引抜元の端末グループ名称
        sb.append("SELECT ");
        sb.append("  A_TERM_GNM ");
        sb.append("FROM       E_TERM_GRP GRP ");
        sb.append("INNER JOIN E_KANSI_AREA AREA ");
        sb.append("ON  AREA.A_KANSIP_CD = ? ");
        sb.append("AND AREA.A_SITEN_CD = ? ");
        sb.append("AND AREA.A_EIGYO_CD = ? ");
        sb.append("AND AREA.A_SC_CD = ? ");
        sb.append("AND AREA.A_TERM_GID = GRP.A_TERM_GID ");

        // 割当先の端末グループ名称
        sb.append("UNION ");
        sb.append("SELECT ");
        sb.append("  A_TERM_GNM ");
        sb.append("FROM       E_TERM_GRP GRP ");
        sb.append("WHERE GRP.A_TERM_GID = ?   ");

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

        // 結果格納用コレクション
        List result = new ArrayList();

        while (rs.next()) {
            result.add(rs.getString("A_TERM_GNM"));  // 端末グループ名称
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

        SetupMonitorAreaMonitorTermBO bo = (SetupMonitorAreaMonitorTermBO)ibo;
        int index = 1;

        ps.setString(index++, bo.getMonitorPtnCd()); // 監視パターンCDの設定
        ps.setInt   (index++, bo.getBlockCd());      // ブロック支店CDの設定
        ps.setInt   (index++, bo.getPrefCd());       // 県域支店CDの設定
        ps.setInt   (index++, bo.getScCd());         // サービスセンタCDの設定
        ps.setLong  (index++, bo.getTermGroupId());  // 端末グループIDの設定

        return ps;

    }
}

/*
 * $Log: SelectSetupMonitorAreaMonitorTermUpdGrpNmDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
