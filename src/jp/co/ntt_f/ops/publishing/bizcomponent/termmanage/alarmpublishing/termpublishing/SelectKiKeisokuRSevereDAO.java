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
import jp.co.ntt_f.ops.message.cs.common.AlarmMeasBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 激甚時に、警報計測値履歴より、計測値情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/1 CWK2-0227PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see AbstractSelectDAO
 */
public final class SelectKiKeisokuRSevereDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKiKeisokuRSevereDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚時警報計測値履歴検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectKiKeisokuRSevereDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectKiKeisokuRSevereDAO(String newFunctionName, String newUserId) {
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
        sb.append(DBUtil.createSelHint("", "SelectKiKeisokuRSevereDAO") + " ");
        sb.append("K.A_KEISOKU_RID, ");
        sb.append("K.A_KEISOKU_CD, ");
        sb.append("K.A_KEISOKU_NM, ");
        sb.append("K.A_KEISOKUTANSISBT_CD, ");
        sb.append("K.A_KEISOKUTANI_CD, ");
        sb.append("K.A_KEISOKUTANI_NM, ");
        sb.append("K.A_KYOKUSEI, ");
        sb.append("K.A_KEISOKU, ");
        sb.append("K.A_KEISOKU_ERR_CD, ");
        sb.append("K.A_SIKI_VALUE, ");

        sb.append("S.A_SETTEISBT_CD, ");
        sb.append("S.A_SETTEISBT_NM ");

        sb.append("FROM ");
        sb.append(primarySchemeName + "E_KIKEISOKUR K, ");
        sb.append("E_SETTEI_SBT S ");

        sb.append("WHERE ");
        sb.append("K.A_KEISOKU_GID = ? AND ");
        sb.append("S.A_SETTEISBT_CD = K.A_SETTEISBT_CD ");

        sb.append("UNION ");

        // セカンダリスキーマ
        sb.append("SELECT ");
        sb.append("K.A_KEISOKU_RID, ");
        sb.append("K.A_KEISOKU_CD, ");
        sb.append("K.A_KEISOKU_NM, ");
        sb.append("K.A_KEISOKUTANSISBT_CD, ");
        sb.append("K.A_KEISOKUTANI_CD, ");
        sb.append("K.A_KEISOKUTANI_NM, ");
        sb.append("K.A_KYOKUSEI, ");
        sb.append("K.A_KEISOKU, ");
        sb.append("K.A_KEISOKU_ERR_CD, ");
        sb.append("K.A_SIKI_VALUE, ");

        sb.append("S.A_SETTEISBT_CD, ");
        sb.append("S.A_SETTEISBT_NM ");

        sb.append("FROM ");
        sb.append(secondarySchemeName + "E_KIKEISOKUR K, ");
        sb.append("E_SETTEI_SBT S ");

        sb.append("WHERE ");
        sb.append("K.A_KEISOKU_GID = ? AND ");
        sb.append("S.A_SETTEISBT_CD = K.A_SETTEISBT_CD");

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

        PublisherParameterBO param = (PublisherParameterBO)ibo;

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
            AlarmMeasBO measInfo = new AlarmMeasBO();

            measInfo.setKeisokuRid(rs.getLong("A_KEISOKU_RID"));
            measInfo.setKeisokuCd(rs.getInt("A_KEISOKU_CD"));
            measInfo.setKeisokuNm(rs.getString("A_KEISOKU_NM"));
            measInfo.setKeisokutansisbtCd(rs.getInt("A_KEISOKUTANSISBT_CD"));
            measInfo.setKeisokutaniCd(rs.getInt("A_KEISOKUTANI_CD"));
            measInfo.setKeisokutaniNm(rs.getString("A_KEISOKUTANI_NM"));
            measInfo.setKyokusei(rs.getString("A_KYOKUSEI"));
            measInfo.setKeisoku(rs.getBigDecimal("A_KEISOKU"));
            measInfo.setKeisokuErrCd(rs.getInt("A_KEISOKU_ERR_CD"));
            measInfo.setSikiValue(rs.getBigDecimal("A_SIKI_VALUE"));

            measInfo.setSetteisbtCd(rs.getInt("A_SETTEISBT_CD"));
            measInfo.setSetteisbtNm(rs.getString("A_SETTEISBT_NM"));

            list.add(measInfo);

            if (MHH.isDebug()) {
                MHH.debug("A_KEISOKU_RID" + rs.getLong("A_KEISOKU_RID")
                        + ", A_KEISOKU_CD" + rs.getInt("A_KEISOKU_CD")
                        + ", A_KEISOKU_NM" + rs.getString("A_KEISOKU_NM")
                        + ", A_KEISOKUTANSISBT_CD" + rs.getInt("A_KEISOKUTANSISBT_CD")
                        + ", A_KEISOKUTANI_CD" + rs.getInt("A_KEISOKUTANI_CD")
                        + ", A_KEISOKUTANI_NM" + rs.getString("A_KEISOKUTANI_NM")
                        + ", A_KYOKUSEI" + rs.getString("A_KYOKUSEI")
                        + ", A_KEISOKU" + rs.getBigDecimal("A_KEISOKU")
                        + ", A_KEISOKU_ERR_CD" + rs.getInt("A_KEISOKU_ERR_CD")
                        + ", A_SIKI_VALUE" + rs.getBigDecimal("A_SIKI_VALUE")

                        + ", A_SETTEISBT_CD" + rs.getInt("A_SETTEISBT_CD")
                        + ", A_SETTEISBT_NM" + rs.getString("A_SETTEISBT_NM"));
            }
        }
        return list;
    }
}

/*
 * $Log: SelectKiKeisokuRSevereDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
