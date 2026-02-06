package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;

/**
 * <p>[概 要] DBコピーする際に、排他制御するために端末管理の該当レコードをロックします。</p>
 * <p>[詳 細] 監視端末、統制措置者端末で基本監視の場合です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/9/25  CWK2-0169MA 機能改善。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2006/9/25 上間 祐芳 CWK2-0169MA 機能改善
 * @see AbstractSelectDAO
 */
public final class SelectSevereDestructionTermForUpdateDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSevereDestructionTermForUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末管理レコードロック処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectSevereDestructionTermForUpdateDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectSevereDestructionTermForUpdateDAO(String newUserId) {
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

        sb.append(" SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectSevereDestructionTermForUpdateDAO"));
        sb.append("   T.A_TERM_ID, ");
        sb.append("   T.A_TERM_NM, ");
        sb.append("   T.A_USERKBN_CD, ");
        sb.append("   T.A_KTERM_SBT, ");
        sb.append("   T.A_IP_ADDRESS, ");
        sb.append("   T.A_YOBI_TERM_ID, ");
        sb.append("   T.A_YOBI_TERM_SW_CD, ");
        sb.append("   T.A_KANSI_FLG, ");
        sb.append("   T.A_TERM_POS_CD, ");
        sb.append("   T.A_USER_ID ");
        sb.append(" FROM  ");
        sb.append("   E_TERM T, ");
        sb.append("   E_USER U ");
        sb.append(" WHERE ");
        sb.append("       (   T.A_USERKBN_CD = ?  ");
        sb.append("        OR T.A_USERKBN_CD = ?  ");
        sb.append("        OR T.A_USERKBN_CD = ?  ");
        sb.append("        OR T.A_USERKBN_CD = ?  ");
        sb.append("       )  ");
        sb.append("   AND T.A_USERKBN_CD = U.A_USERKBN_CD ");
        sb.append("   AND T.A_TERM_ID    = U.A_TERM_ID ");
        sb.append("   AND U.A_SITEN_CD = ? ");
        sb.append(" FOR UPDATE ");
//      CWK2-0169MA 追加行
        sb.append("ORDER BY T.A_TERM_SBT_ID ");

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

        int index = 1;
        ps.setInt(index++, UserDivCdConstants.RESCUE_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.INFO_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.CUSTOMER_USER);
        ps.setInt(index++, PublishingConstants.DB_INT_NULL);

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

        return list;
    }
}

/*
 * $Log: SelectSevereDestructionTermForUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */