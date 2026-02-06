package jp.co.ntt_f.ops.publishing.common.services.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 端末管理より、端末情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 検索行のロックは行いません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/XX/XX 初版。
 *            2006/12/28 v2_2-31 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/12/28 山田 直樹 v2_2-31変更
 * @see AbstractSelectDAO
 */
public final class SelectTermNoLockDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectTermNoLockDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末管理検索（ロック無）処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectTermNoLockDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectTermNoLockDAO(String newFunctionName, String newUserId) {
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

        TerminalBO param = (TerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(E_TERM E_TERM_U1) ", "SelectTermNoLockDAO"));

        sb.append("A_TERM_ID, ");
        sb.append("A_TERM_NM, ");
        sb.append("A_USERKBN_CD, ");
        sb.append("A_KTERM_SBT, ");
        sb.append("A_IP_ADDRESS, ");
        sb.append("A_INIT_LOAD_KBN_CD, ");
        //v2_2-31変更行
        //sb.append("A_KANSI_FLG ");
        sb.append("A_KANSI_FLG, ");
        //v2_2-31追加行
        sb.append("A_TERM_POS_CD ");

        sb.append("FROM ");
        sb.append("E_TERM ");

        sb.append("WHERE ");
        sb.append("A_TERM_ID = ? AND ");

        // 監視端末、もしくは統制端末の場合
        if (param.getTermSbt() == UserDivCdConstants.MONITORING_TERMINAL_USER
                || param.getTermSbt() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            sb.append("(A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " OR ");
            sb.append("A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") ");

        } else {
            sb.append("A_USERKBN_CD = " + param.getTermSbt());
        }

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
            TerminalBO termInfo = new TerminalBO();

            termInfo.setTermId(rs.getString("A_TERM_ID"));
            termInfo.setTermNm(rs.getString("A_TERM_NM"));
            termInfo.setTermSbt(rs.getInt("A_USERKBN_CD"));
            termInfo.setKtermSbt(rs.getInt("A_KTERM_SBT"));
            termInfo.setIpAddress(rs.getString("A_IP_ADDRESS"));
            termInfo.setInitLoadKbnCd(rs.getInt("A_INIT_LOAD_KBN_CD"));
            termInfo.setKansiFlg(rs.getInt("A_KANSI_FLG"));
            //v2_2-31追加行
            termInfo.setTermPosCd(rs.getInt("A_TERM_POS_CD"));

            list.add(termInfo);

            if (MHH.isDebug()) {
                MHH.debug("termInfo = " + termInfo.toString());
            }
        }

        return list;
    }
}

/*
 * $Log: SelectTermNoLockDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
