package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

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

/**
 * <p>[概 要] 端末管理エンティティのレコードをロックします。</p>
 * <p>[詳 細] ロック対象が監視、統制措置者端末の場合は、端末管理に登録されている全ての監視、統制措置者端末を、
 *            災害対策用、情報表示、お客様監視、お客様端末の場合は、対象端末のみをロックします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0063PT 対応。
 *            2006/9/25  CWK2-0169MA 機能改善。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/9/25 上間 祐芳 CWK2-0169MA 機能改善
 * @see AbstractSelectDAO
 */
public final class SelectMonitorTermForUpdateDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectMonitorTermForUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末管理ロック処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectMonitorTermForUpdateDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectMonitorTermForUpdateDAO(String newFunctionName, String newUserId) {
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
         sb.append(DBUtil.createSelHint("", "SelectMonitorTermForUpdateDAO"));

         sb.append("A_TERM_SBT_ID ");

         sb.append("FROM ");
         sb.append("E_TERM ");

         sb.append("WHERE ");

         sb.append("A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " OR ");
         sb.append("A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + " ");

         sb.append(" FOR UPDATE ");
//       CWK2-0169MA 追加行
         sb.append("ORDER BY A_TERM_SBT_ID ");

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
            list.add(new Long(rs.getLong("A_TERM_SBT_ID")));

            if (MHH.isDebug()) {
                MHH.debug("A_TERM_SBT_ID=" + rs.getLong("A_TERM_SBT_ID"));
            }
        }
        return list;
     }

}

/*
 * $Log: SelectMonitorTermForUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */