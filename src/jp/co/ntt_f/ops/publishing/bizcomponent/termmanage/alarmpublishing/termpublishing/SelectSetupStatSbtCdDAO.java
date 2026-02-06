package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWIII-0561SI 追加行
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
//CWIII-0561SI 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] 警報計測値履歴より、設定値状態識別CD情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2007/1/23 v2_2-28 新規<br>
 *            2007/3/30 CW22-0201 SIバグ修正<br>
 *            2017/12/26 CWIII-0561SI 対応。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2007/01/23 山田 直樹 初版
 * @author 2007/03/30 山田 直樹 CW22-0201 SIバグ修正
 * @author 2017/12/26 飯島 健一 CWIII-0561SI 対応
 * @see AbstractSelectDAO
 */
public final class SelectSetupStatSbtCdDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設定値状態識別CD検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectKiKeisokuRDAO.class);

    // CWIII-0561SI 追加開始
    /**
     * スキーマ名です。
     */
    private String schemaName = "";
    // CWIII-0561SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectSetupStatSbtCdDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

     // CWIII-0561SI 追加開始
     /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     * @param opcSbtCd 東西OPC識別CD
     */
     public SelectSetupStatSbtCdDAO(String newFunctionName, String newUserId, int opcSbtCd) {
         super(newFunctionName, newUserId);

         DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
         if (opcSbtCd == OpsSbtCdConstants.EAST) {
             schemaName = dscProxy.getPrimarySchema() + ".";
         } else if (opcSbtCd == OpsSbtCdConstants.WEST) {
             schemaName = dscProxy.getSecondarySchema() + ".";
         }
     }
     // CWIII-0561SI 追加終了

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
        sb.append(DBUtil.createSelHint("", "SelectSetupStatSbtCdDAO"));
        //CW22-0201 SI追加行
        sb.append("K.A_KEISOKU_RID, ");
        sb.append("K.A_SETTEI_JYOTAISBT_CD ");

        sb.append("FROM ");
        // CWIII-0561SI 修正行
        //sb.append("E_KIKEISOKUR K ");
        sb.append(schemaName + "E_KIKEISOKUR K ");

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
                //CW22-0201 SI変更開始
                //MHH.debug("A_SETTEI_JYOTAISBT_CD=" + rs.getLong("A_SETTEI_JYOTAISBT_CD"));
                MHH.debug("A_KEISOKU_RID=" + rs.getLong("A_KEISOKU_RID"));
                MHH.debug("A_SETTEI_JYOTAISBT_CD=" + rs.getInt("A_SETTEI_JYOTAISBT_CD"));
                //CW22-0201 SI変更終了
            }
        }
        return list;
    }
}

/*
 * $Log$
 */