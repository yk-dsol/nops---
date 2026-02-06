package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.dispmonitorareamesrinfocustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.dispmonitorareamesrinfocustterm.DispMonitorAreaMesrInfoCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視区域表示(災対・情報表示・お客様監視)画面の情報取得DAOクラスです。</p>
 * <p>[詳 細] 個別監視区域が割り振られていない場合に、対象に基本監視区域が割り振られているかチェックする為の情報を取得します。</p>
 * <p>[備 考] OR句を使用するためSimpleSQLExecuterクラスを使用できないため、DAOで情報を取得します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 */
public final class SelectDispMonitorAreaMesrInfoCustTermNmlBasicCheckDAO extends
        AbstractSelectDAO {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectDispMonitorAreaMesrInfoCustTermNmlBasicCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_AREA_MESR_INFO_CUST_TERM_BASIC_CHECK_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectDispMonitorAreaMesrInfoCustTermNmlBasicCheckDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectDispMonitorAreaMesrInfoCustTermNmlBasicCheckDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectDispMonitorAreaMesrInfoCustTermNmlBasicCheckDAO(String userId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append(" SELECT ");
        sb.append(HINT); //ヒント句
        sb.append("     E_USER.A_SITEN_CD, ");
        sb.append("     E_USER.A_EIGYO_CD, ");
        sb.append("     E_USER.A_SC_CD, ");
        sb.append("     E_SITEN.A_OPSSBT_CD ");
        sb.append(" FROM ");
        sb.append("     E_USER, ");
        sb.append("     (SELECT  A_OPSSBT_CD ");
        sb.append("             ,A_SITEN_CD  ");
        sb.append("        FROM  E_SITEN  ");
        sb.append("       WHERE A_GENYOU_FLG = ? ) E_SITEN ");
        sb.append(" WHERE ");
        sb.append("     E_USER.A_SITEN_CD = E_SITEN.A_SITEN_CD(+) AND ");
        sb.append("     E_USER.A_TERM_ID = ? AND ");
        sb.append("     E_USER.A_USERKBN_CD = ?  ");
        sb.append(" ORDER BY ");
        sb.append("     A_SITEN_CD, ");
        sb.append("     A_EIGYO_CD, ");
        sb.append("     A_SC_CD ");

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
            DispMonitorAreaMesrInfoCustTermBO row = new DispMonitorAreaMesrInfoCustTermBO();
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setOpcCd(rs.getInt("A_OPSSBT_CD"));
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
        DispMonitorAreaMesrInfoCustTermBO param = (DispMonitorAreaMesrInfoCustTermBO)ibo;

        //埋め込み文字設定
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getUserKbnCd());
        return ps;
    }
}

/*
 * $Log: SelectDispMonitorAreaMesrInfoCustTermNmlBasicCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */