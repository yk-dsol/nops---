package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] 新設中設備監視設定より、配信必要有無を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/12/20 v2_2-20 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/12/20 山田 直樹 v2_2-20変更
 * @see AbstractSelectDAO
 */
public final class SelectSinsetuKansiDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSinsetuKansiDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "新設中設備監視設定検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectSinsetuKansiDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectSinsetuKansiDAO(String newFunctionName, String newUserId) {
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
        sb.append(DBUtil.createSelHint("", "SelectSinsetuKansiDAO"));
        sb.append("COUNT(A_KOJI_KANSI_ID) COUNT ");

        sb.append("FROM ( ");

        sb.append("SELECT ");
        sb.append("S.A_KOJI_KANSI_ID ");
        sb.append("FROM ");
        //v2_2-20変更行
        //sb.append("E_SINSETU_KANSI S ");
        sb.append("E_SINSETU_KANSIS22 S ");
        sb.append("WHERE ");
        sb.append("S.A_SOTI_ID = ? ");

        //v2_2-20削除開始
        //sb.append("UNION ");
        //
        //sb.append("SELECT ");
        //sb.append("S.A_KOJI_KANSI_ID ");
        //sb.append("FROM ");
        //sb.append("E_SINSETU_KANSI S ");
        //sb.append("WHERE ");
        //sb.append("S.A_SETTEI_CD = " + SetteiCdConstants.ALL);
        //v2_2-20削除終了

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

        PublisherParameterBO param = (PublisherParameterBO)ibo;

        int index = 1;
        ps.setString(index++, param.getSotiId());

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
                //v2_2-20変更行
                //MHH.debug("E_SINSETU_KANSI COUNT=" + rs.getInt("COUNT"));
                MHH.debug("E_SINSETU_KANSIS22 COUNT=" + rs.getInt("COUNT"));
            }
        }
        return list;
    }
}

/*
 * $Log: SelectSinsetuKansiDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */