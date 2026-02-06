package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 激甚時に、警報計測値履歴より、設定値状態識別CD情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/1/23 v2_2-28 新規
 *            2007/3/30 CW22-0201 SIバグ修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/23 山田 直樹 初版
 * @author 2007/3/30 山田 直樹 CW22-0201 SIバグ修正
 * @see AbstractSelectDAO
 */
public final class SelectSetupStatSbtCdSevereDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupStatSbtCdSevereDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚時設定値状態識別CD検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectSetupStatSbtCdSevereDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectSetupStatSbtCdSevereDAO(String newFunctionName, String newUserId) {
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

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        String primarySchemeName = dscProxy.getPrimarySchema() + ".";
        String secondarySchemeName = dscProxy.getSecondarySchema() + ".";

        StringBuffer sb = new StringBuffer();

        // プライマリスキーマ
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(K E_KIKEISOKUR_N1)", "SelectSetupStatSbtCdSevereDAO") + " ");
        //CW22-0201 SI追加行
        sb.append("K.A_KEISOKU_RID, ");
        sb.append("K.A_SETTEI_JYOTAISBT_CD ");

        sb.append("FROM ");
        sb.append(primarySchemeName + "E_KIKEISOKUR K ");

        sb.append("WHERE ");
        sb.append("K.A_KEISOKU_GID = ? ");

        sb.append("UNION ");

        // セカンダリスキーマ
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(K E_KIKEISOKUR_N1)", "SelectSetupStatSbtCdSevereDAO") + " ");
        //CW22-0201 SI追加行
        sb.append("K.A_KEISOKU_RID, ");
        sb.append("K.A_SETTEI_JYOTAISBT_CD ");

        sb.append("FROM ");
        sb.append(secondarySchemeName + "E_KIKEISOKUR K ");

        sb.append("WHERE ");
        sb.append("K.A_KEISOKU_GID = ? ");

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

        AlarmDetailBO param = (AlarmDetailBO)ibo;

        int index = 1;
        ps.setLong(index++, param.getKeisokuGid());
        ps.setLong(index++, param.getKeisokuGid());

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
            ResultSetupStatSbtCdBO setupStatSbtCdBO = new ResultSetupStatSbtCdBO();

            //CW22-0201 SI追加行
            setupStatSbtCdBO.setKeisokuRid(rs.getLong("A_KEISOKU_RID"));
            setupStatSbtCdBO.setSetupStatSbtCd(rs.getInt("A_SETTEI_JYOTAISBT_CD"));

            list.add(setupStatSbtCdBO);

            if (MHH.isDebug()) {
                //CW22-0201 SI追加行
            	MHH.debug("A_KEISOKU_RID=" + rs.getLong("A_KEISOKU_RID"));
                MHH.debug("A_SETTEI_JYOTAISBT_CD=" + rs.getInt("A_SETTEI_JYOTAISBT_CD"));
            }
        }
        return list;
    }
}

/*
 * $Log: SelectSetupStatSbtCdSevereDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/02/24 11:05:07  n-yamada
 * SI修正(SQL改善)
 *
 * Revision 1.1  2007/01/23 09:47:38  n-yamada
 * UT Complete
 *
 */
