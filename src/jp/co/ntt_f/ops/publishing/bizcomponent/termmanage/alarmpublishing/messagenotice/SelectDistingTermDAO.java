package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;

/**
 * <p>[概 要] 対象サーバに接続されているエンティティから指定端末
 *            のIPアドレスを取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @see AbstractSelectDAO
 */
public final class SelectDistingTermDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectDistingTermDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUCTION_NAME = "指定端末検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectDistingTermDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectDistingTermDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectDistingTermDAO() {
        super(FUCTION_NAME, null);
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
        sb.append("rtrim(C.A_TERM_ID) A_TERM_ID ");
        sb.append("FROM ");
        sb.append("E_SERVER A, ");
        sb.append("E_DELY_TERM B, ");
        sb.append("E_TERM C ");
        sb.append("WHERE ");
        sb.append("A.A_SERVERM_ID = B.A_SERVERM_ID AND ");
        sb.append("B.A_TERM_ID = C.A_TERM_ID AND ");
        sb.append("( C.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " OR ");
        sb.append("C.A_TERM_POS_CD = " + TermPosCdConstants.BASIC + " ) AND ");
        sb.append("A.A_IP_ADDRESS = '" + AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS) + "' AND ");
        sb.append("C.A_USERKBN_CD = ? ");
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        TerminalBO bo = (TerminalBO)ibo;

        int index = 1;
        ps.setInt(index++, bo.getTermSbt());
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
            TerminalBO row = new TerminalBO();
            row.setTermId(rs.getString("A_TERM_ID"));
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: SelectDistingTermDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */