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
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;

/**
 * <p>[概 要] 監視警報区分より、確認有無を検索します。（予備端末用）</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractSelectDAO
 */
public final class SelectKnsKeiKbnSpareDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKnsKeiKbnSpareDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視警報区分検索処理（予備端末用）";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectKnsKeiKbnSpareDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectKnsKeiKbnSpareDAO(String newFunctionName, String newUserId) {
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
        sb.append(DBUtil.createSelHint("", "SelectKnsKeiKbnSpareDAO"));
        sb.append("K.A_KEIHO_KAKUNIN_FLG ");

        sb.append("FROM ");
        sb.append("E_KANSI_AREA A, ");
        sb.append("E_KNS_KEI_KBN K, ");
        sb.append("E_TERM T ");

        sb.append("WHERE ");
        sb.append("K.A_KANSIP_CD = ? AND ");
        sb.append("A.A_SC_CD = ? AND ");
        sb.append("K.A_KANSIP_CD = A.A_KANSIP_CD AND ");
        sb.append("K.A_TERM_GID = A.A_TERM_GID AND ");
        sb.append("K.A_KEIHOU_KBN = ? AND ");
        sb.append("T.A_TERM_ID = K.A_TERM_ID AND ");
        sb.append("T.A_YOBI_TERM_ID = ? ");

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

        ps.setString(index++, PublishingConstants.NEWEST_KANSIP_CD);
        ps.setInt(index++, param.getScCd());
        ps.setInt(index++, param.getKeihouKbn());
        ps.setString(index++, param.getTermId());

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
            list.add(new Integer(rs.getInt("A_KEIHO_KAKUNIN_FLG")));

            if (MHH.isDebug()) {
                MHH.debug("A_KEIHO_KAKUNIN_FLG=" + rs.getInt("A_KEIHO_KAKUNIN_FLG"));
            }
        }
        return list;
    }
}

/*
 * $Log: SelectKnsKeiKbnSpareDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */