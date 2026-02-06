package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorareaspareterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorareaspareterm.DispMonitorAreaSpareTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視区域表示(予備端末) の異常端末一覧情報取得DAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @see AbstractSelectDAO
 */
public final class SelectDispMonitorAreaSpareTermTrblTermListInfoDAO extends
        AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectDispMonitorAreaSpareTermTrblTermListInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_AREA_SPARE_TERM_ABNOMAL_TERM_LIST_INFO_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectDispMonitorAreaSpareTermTrblTermListInfoDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectDispMonitorAreaSpareTermTrblTermListInfoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectDispMonitorAreaSpareTermTrblTermListInfoDAO(String userId) {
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
        //取得項目
        sb.append("   TERM.A_TERM_NM              TERM_NAME, ");
        sb.append("   NVL(E_TERM_GRP.A_TERM_GNM, '？？？？？？？？？？？？？？？') TERM_GROUP_NAME, ");
        sb.append("   DECODE(KEIHO_1.A_KEIHO_KAKUNIN_FLG, ?, '○', '') KOSYO, ");      //故障
        sb.append("   DECODE(KEIHO_3.A_KEIHO_KAKUNIN_FLG, ?, '○', '') TEIDEN, ");     //停電
        sb.append("   DECODE(KEIHO_4.A_KEIHO_KAKUNIN_FLG, ?, '○', '') TUSIN_IJYO ");  //通信異常
        sb.append(" FROM ");
        sb.append("     (SELECT ");
        sb.append("         A_TERM_ID, ");
        sb.append("         A_TERM_NM, ");
        sb.append("         A_USERKBN_CD, ");
        sb.append("         A_YOBI_TERM_ID ");
        sb.append("     FROM ");
        sb.append("         E_TERM ");
        sb.append("     WHERE ");
        sb.append("         A_YOBI_TERM_ID IS NOT NULL AND ");
        sb.append("         A_YOBI_TERM_ID != ' ' ");
        sb.append("      ) TERM, ");
        sb.append("     (SELECT ");
        sb.append("         A_KEIHO_KAKUNIN_FLG,  ");
        sb.append("         A_TERM_ID,  ");
        sb.append("         A_TERM_GID ");
        sb.append("     FROM  ");
        sb.append("         E_KNS_KEI_KBN  ");
        sb.append("     WHERE  ");
        sb.append("         A_KEIHOU_KBN = ? AND ");
        sb.append("         A_KANSIP_CD = ?) KEIHO_1,  ");
        sb.append("     (SELECT ");
        sb.append("         A_KEIHO_KAKUNIN_FLG,  ");
        sb.append("         A_TERM_ID,  ");
        sb.append("         A_TERM_GID ");
        sb.append("     FROM  ");
        sb.append("         E_KNS_KEI_KBN  ");
        sb.append("     WHERE  ");
        sb.append("         A_KEIHOU_KBN = ? AND ");
        sb.append("         A_KANSIP_CD = ?) KEIHO_3,  ");
        sb.append("     (SELECT ");
        sb.append("         A_KEIHO_KAKUNIN_FLG,  ");
        sb.append("         A_TERM_ID,  ");
        sb.append("         A_TERM_GID ");
        sb.append("     FROM  ");
        sb.append("         E_KNS_KEI_KBN  ");
        sb.append("     WHERE  ");
        sb.append("         A_KEIHOU_KBN = ? AND ");
        sb.append("         A_KANSIP_CD = ?) KEIHO_4, ");
        sb.append("     E_TERM_GRP ");
        sb.append(" WHERE ");
        sb.append("     TERM.A_TERM_ID = KEIHO_1.A_TERM_ID AND ");
        sb.append("     TERM.A_TERM_ID = KEIHO_3.A_TERM_ID AND ");
        sb.append("     TERM.A_TERM_ID = KEIHO_4.A_TERM_ID AND ");
        sb.append("     KEIHO_1.A_TERM_GID = E_TERM_GRP.A_TERM_GID(+)  ");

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
            DispMonitorAreaSpareTermBO row = new DispMonitorAreaSpareTermBO();
            row.setTermName(rs.getString("TERM_NAME"));
            row.setTermGroupNm(rs.getString("TERM_GROUP_NAME"));
            row.setTrouble(rs.getString("KOSYO"));
            row.setPowerFailure(rs.getString("TEIDEN"));
            row.setComTrouble(rs.getString("TUSIN_IJYO"));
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
        //埋め込み文字設定
        ps.setInt(index++, KeihoKakuninFlgConstants.FLAG_ON);
        ps.setInt(index++, KeihoKakuninFlgConstants.FLAG_ON);
        ps.setInt(index++, KeihoKakuninFlgConstants.FLAG_ON);
        ps.setInt(index++, KeihouKbnConstants.TROUBLE);
        ps.setString(index++, KansipCdConstants.USINGPATTERN);
        ps.setInt(index++, KeihouKbnConstants.POWER_FAILURE);
        ps.setString(index++, KansipCdConstants.USINGPATTERN);
        ps.setInt(index++, KeihouKbnConstants.COMM_TROUBLE);
        ps.setString(index++, KansipCdConstants.USINGPATTERN);

        return ps;
    }
}

/*
 * $Log: SelectDispMonitorAreaSpareTermTrblTermListInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */