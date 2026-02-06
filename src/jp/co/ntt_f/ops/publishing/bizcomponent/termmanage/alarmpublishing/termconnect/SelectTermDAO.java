package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;

/**
 * <p>[概 要] 端末管理より、端末を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0063PT 対応。<br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 戸谷 孝太郎
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDblinkSelectDAO
 */
public final class SelectTermDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末管理検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectTermDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectTermDAO(String newFunctionName, String newUserId) {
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
        sb.append(DBUtil.createSelHint("", "SelectTermDAO"));

        sb.append("A_TERM_ID, ");
        sb.append("A_TERM_NM, ");
        sb.append("A_USERKBN_CD, ");
        sb.append("A_KTERM_SBT, ");
        sb.append("A_IP_ADDRESS, ");
        sb.append("A_YOBI_TERM_ID, ");
        sb.append("A_YOBI_TERM_SW_CD, ");
        sb.append("A_INIT_LOAD_KBN_CD, ");
        sb.append("A_KANSI_FLG, ");
        sb.append("A_TERM_POS_CD, ");
        sb.append("A_USER_ID, ");
        sb.append("A_REC_TIMESTAMP ");

        sb.append("FROM ");
        sb.append("E_TERM");

        if (param.getReverseOpcAccessFlg()) {
            sb.append(getDblinkName());
        }

        sb.append(" WHERE ");
        sb.append("A_IP_ADDRESS = ? AND ");

        // 監視端末、もしくは統制端末の場合
        if (param.getTermSbt() == UserDivCdConstants.MONITORING_TERMINAL_USER
                || param.getTermSbt() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            sb.append("(A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " OR ");
            sb.append("A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") ");

        } else {
            sb.append("A_USERKBN_CD = " + param.getTermSbt());
        }

        sb.append(" FOR UPDATE ");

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
        ps.setString(index++, param.getIpAddress());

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
            termInfo.setYobiTermId(rs.getString("A_YOBI_TERM_ID"));
            termInfo.setYobiTermSwId(rs.getInt("A_YOBI_TERM_SW_CD"));
            termInfo.setInitLoadKbnCd(rs.getInt("A_INIT_LOAD_KBN_CD"));
            termInfo.setKansiFlg(rs.getInt("A_KANSI_FLG"));
            termInfo.setTermPosCd(rs.getInt("A_TERM_POS_CD"));
            termInfo.setUserId(rs.getString("A_USER_ID"));
            termInfo.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));

            list.add(termInfo);

            if (MHH.isDebug()) {
                MHH.debug(termInfo.toString());
            }
        }
        return list;
    }
}

/*
 * $Log$
 */