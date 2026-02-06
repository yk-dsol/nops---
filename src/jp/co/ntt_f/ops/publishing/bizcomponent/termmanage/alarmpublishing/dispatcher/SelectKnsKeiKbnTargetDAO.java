package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.dispatcher;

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
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] 監視警報区分より、確認権限有無を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 * @see AbstractSelectDAO
 */
public final class SelectKnsKeiKbnTargetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視警報区分確認権限検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectKnsKeiKbnTargetDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
            DBUtil.createSelHint("", "SelectKnsKeiKbnTargetDAO");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectKnsKeiKbnTargetDAO() {
        super(FUNCTION_NAME, null);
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
        sb.append(HINT + " ");
        sb.append("COUNT(*) COUNT ");

        sb.append("FROM ");
        sb.append("E_KNS_KEI_KBN ");

        sb.append("WHERE ");
        sb.append("A_KANSIP_CD = ? AND ");
        sb.append("A_TERM_ID = ? AND ");
        sb.append("( A_KEIHOU_KBN = ? OR ");
        sb.append("A_KEIHOU_KBN = ? ) AND ");
        sb.append("A_KEIHO_KAKUNIN_FLG = ?");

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

        ps.setString(index++, KansipCdConstants.USINGPATTERN);
        ps.setString(index++, param.getTermId());
        ps.setInt(index++, KeihouKbnConstants.TROUBLE);
        ps.setInt(index++, KeihouKbnConstants.COMM_TROUBLE);
        ps.setInt(index++, KeihoKakuninFlgConstants.FLAG_ON);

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
            list.add(new Integer(rs.getInt("COUNT")));

            if (MHH.isDebug()) {
                MHH.debug("E_KNS_KEI_KBN COUNT=" + rs.getInt("COUNT"));
            }
        }
        return list;
    }
}

/*
 * $Log$
 */