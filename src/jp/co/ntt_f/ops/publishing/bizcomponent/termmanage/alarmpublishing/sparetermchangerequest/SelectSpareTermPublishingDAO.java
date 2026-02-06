package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.sparetermchangerequest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ServerBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 予備端末が接続されている配信サーバを検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see AbstractSelectDAO
 */
public final class SelectSpareTermPublishingDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSpareTermPublishingDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "予備端末接続配信サーバ検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectSpareTermPublishingDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectSpareTermPublishingDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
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
        sb.append(DBUtil.createSelHint("", "SelectSpareTermPublishing"));

        sb.append("SERVER.A_IP_ADDRESS ");

        sb.append("FROM ");
        sb.append("E_SERVER SERVER, ");
        sb.append("E_DELY_TERM DELY ");

        sb.append("WHERE ");
        sb.append("DELY.A_TERM_ID  = ?  AND ");
        sb.append("DELY.A_SERVERM_ID  = SERVER.A_SERVERM_ID ");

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

        TerminalBO bo = (TerminalBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getTermId());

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
            ServerBO serverInfo = new ServerBO();
            serverInfo.setIpAdress(rs.getString("A_IP_ADDRESS"));

            list.add(serverInfo);

            if (MHH.isDebug()) {
                MHH.debug("A_IP_ADDRESS=" + rs.getString("A_IP_ADDRESS"));
            }
        }

        return list;
    }

}

/*
 * $Log: SelectSpareTermPublishingDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */