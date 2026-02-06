package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ServerBO;

/**
 * <p>[概 要] 配信サーバ・接続端末管理の異常配信SVに接続している端末の情報を削除します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractDeleteDAO
 */
public final class DeleteConnectTermInfoDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteConnectTermInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "異常配信SV接続端末情報削除処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
            = DBUtil.createDelHint("", "DeleteConnectTermInfoDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(DeleteConnectTermInfoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public DeleteConnectTermInfoDAO(String newFunctionName, String newUserId) {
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

        sb.append("DELETE ");
        sb.append(HINT + " ");

        sb.append("FROM ");
        sb.append("E_DELY_TERM DELY ");

        sb.append("WHERE ");
        sb.append("0 <> ( ");
        sb.append("SELECT ");
        sb.append("COUNT(DELY.A_DELY_TERM_ID) ");
        sb.append("FROM ");
        sb.append("E_SERVER SERVER ");
        sb.append("WHERE ");
        sb.append("SERVER.A_IP_ADDRESS = ? AND ");
        sb.append("SERVER.A_SERVER_SBT = '" + ServerSbtConstants.PUBLISHING + "' AND ");
        sb.append("SERVER.A_SERVERM_ID = DELY.A_SERVERM_ID ");
        sb.append(") ");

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

        ServerBO param = (ServerBO)ibo;

        int index = 1;
        ps.setString(index++, param.getIpAdress());

        return ps;
    }
}

/*
 * $Log: DeleteConnectTermInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */