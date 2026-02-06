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
 * <p>[概 要] 対象設定用新設中設備監視設定より、配信必要有無を検索します。</p>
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
public final class SelectTsSinSetKanDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectTsSinSetKanDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対象設定用新設中設備監視設定検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectTsSinSetKanDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectTsSinSetKanDAO(String newFunctionName, String newUserId) {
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
        sb.append(DBUtil.createSelHint("", "SelectTsSinSetKanDAO"));
        sb.append("T.A_SETTEI_CD ");
        sb.append("FROM ");
        //v2_2-20変更行
        //sb.append("E_TS_SIN_SET_KAN T ");
        sb.append("E_TS_SIN_SET_KANS22 T ");
        sb.append("WHERE ");
        sb.append("T.A_TERM_ID = ? AND ");
        sb.append("T.A_USERKBN_CD = ? AND ");
        sb.append("T.A_SOTI_ID = ? ");

        //v2_2-20削除開始
        //sb.append("UNION ");
        //
        //sb.append("SELECT ");
        //sb.append("T.A_SETTEI_CD ");
        //sb.append("FROM ");
        //sb.append("E_TS_SIN_SET_KAN T ");
        //sb.append("WHERE ");
        //sb.append("T.A_TERM_ID = ? AND ");
        //sb.append("T.A_USERKBN_CD = ? AND ");
        //sb.append("T.A_SETTEI_CD = " + SetteiCdConstants.ALL);
        //v2_2-20削除終了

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

        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getTermSbt());
        ps.setString(index++, param.getSotiId());

        //v2_2-20削除開始
        //ps.setString(index++, param.getTermId());
        //ps.setInt(index++, param.getTermSbt());
        //v2_2-20削除終了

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
            list.add(new Integer(rs.getInt("A_SETTEI_CD")));

            if (MHH.isDebug()) {
                MHH.debug("A_SETTEI_CD=" + rs.getInt("A_SETTEI_CD"));
            }
        }
        return list;
    }
}

/*
 * $Log: SelectTsSinSetKanDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */