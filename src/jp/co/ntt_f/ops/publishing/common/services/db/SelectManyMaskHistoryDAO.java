package jp.co.ntt_f.ops.publishing.common.services.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoBO;

/**
 * <p>[概 要] 多発警報設定解除情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/01/23 CWK2-0007SI3 対応。
 *            2006/9/25 CWK2-0169MA 機能改善。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/9/25 上間 祐芳 CWK2-0169MA 機能改善
 * @see AbstractSelectDAO
 */
public final class SelectManyMaskHistoryDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectManyMaskHistoryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報設定解除情報検索処理";

    /**
     * 多発警報設定検索用ヒント句です。
     */
    private static final String CHATTERING_HINT =
        DBUtil.createSelHint("INDEX(E_CHATTERING E_CHATTERING_N2)", "SelectManyMaskHistoryDAO");

    /**
     * ユーザ検索用ヒント句です。
     */
    private static final String USER_HINT =
        DBUtil.createSelHint("INDEX(E_USER E_USER_N1)", "SelectManyMaskHistoryDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectManyMaskHistoryDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectManyMaskHistoryDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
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

        sb.append("SELECT ");
        sb.append(CHATTERING_HINT + " ");
        sb.append("A_CHATT_SET_MDT, ");
        sb.append("A_KEIHOU_CD, ");
        sb.append("A_KEIHOU_NM, ");
        sb.append("A_KEIHOUSBT_CD, ");
        sb.append("A_KEIHO_SIBT_CD, ");
        sb.append("A_KEIHO_SIST_CD, ");
        sb.append("A_SOTI_ID, ");
        sb.append("A_GEN_ID, ");
        sb.append("A_SETTEI_COMP_NM, ");
        sb.append("A_SETTEI_BUMN_NM, ");
        sb.append("A_SETTEI_NM, ");

        sb.append("(SELECT ");
        sb.append(USER_HINT + " ");
        sb.append("MIN(A_SITEN_CD) ");
        sb.append("FROM ");
        sb.append("E_USER ");
        sb.append("WHERE ");
        sb.append("A_TERM_ID = ? AND ");
        sb.append("A_USERKBN_CD = ?) A_SITEN_CD ");

        sb.append("FROM ");
        sb.append("E_CHATTERING ");

        sb.append("WHERE ");
        sb.append("A_TERM_ID = ? ");

//      CWK2-0169MA 削除行
//      sb.append("FOR UPDATE ");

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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        TerminalBO param = (TerminalBO)ibo;

        int index = 1;

        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getTermSbt());
        ps.setString(index++, param.getTermId());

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

            ManyMaskInfoBO row = new ManyMaskInfoBO();

            row.setHaSitenCd(rs.getInt("A_SITEN_CD"));
            row.setSetMdt(rs.getTimestamp("A_CHATT_SET_MDT"));
            row.setKeihouCd(rs.getInt("A_KEIHOU_CD"));
            row.setKeihouNm(rs.getString("A_KEIHOU_NM"));
            row.setKeihouSbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setHaKeihoId(rs.getLong("A_GEN_ID"));
            row.setSetteiCompNm(rs.getString("A_SETTEI_COMP_NM"));
            row.setSetteiBumnNm(rs.getString("A_SETTEI_BUMN_NM"));
            row.setSetteiNm(rs.getString("A_SETTEI_NM"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectManyMaskHistoryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */