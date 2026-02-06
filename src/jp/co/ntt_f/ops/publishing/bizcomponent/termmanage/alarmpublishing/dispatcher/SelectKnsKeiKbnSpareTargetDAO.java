package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.dispatcher;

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
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] 監視警報区分より、確認権限有無を検索します。（予備端末用）</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 * @see AbstractSelectDAO
 */
public final class SelectKnsKeiKbnSpareTargetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視警報区分確認権限検索処理（予備端末用）";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectKnsKeiKbnSpareTargetDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
            DBUtil.createSelHint("", "SelectKnsKeiKbnSpareTargetDAO");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectKnsKeiKbnSpareTargetDAO() {
        super(FUNCTION_NAME, null);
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
        sb.append(HINT + " ");
        sb.append("COUNT(*) COUNT ");

        sb.append("FROM ");
        sb.append("E_KIKIBILL B, ");
        sb.append("E_KANSI_AREA A, ");
        sb.append("E_KNS_KEI_KBN K, ");
        sb.append("E_TERM T ");

        sb.append("WHERE ");
        sb.append("B.A_BILL_ID = ? AND ");
        sb.append("B.A_GENYOU_FLG = ? AND ");
        sb.append("A.A_SC_CD = B.A_SC_CD AND ");
        sb.append("A.A_EIGYO_CD = B.A_EIGYO_CD AND ");
        sb.append("A.A_SITEN_CD = B.A_SITEN_CD AND ");
        sb.append("K.A_KANSIP_CD = A.A_KANSIP_CD AND ");
        sb.append("K.A_TERM_GID = A.A_TERM_GID AND ");
        sb.append("K.A_KANSIP_CD = ? AND ");
        sb.append("K.A_KEIHO_KAKUNIN_FLG = ? AND ");
        sb.append("( K.A_KEIHOU_KBN = ? OR ");
        sb.append("K.A_KEIHOU_KBN = ? ) AND ");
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo)
            throws SQLException {

        PublisherParameterBO param = (PublisherParameterBO) ibo;

        int index = 1;

        ps.setString(index++, param.getBillId());
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, KansipCdConstants.USINGPATTERN);
        ps.setInt(index++, KeihoKakuninFlgConstants.FLAG_ON);
        ps.setInt(index++, KeihouKbnConstants.TROUBLE);
        ps.setInt(index++, KeihouKbnConstants.COMM_TROUBLE);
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
            list.add(new Integer(rs.getInt("COUNT")));

            if (MHH.isDebug()) {
                MHH.debug("E_KNS_KEI_KBN COUNT=" + rs.getInt("COUNT"));
            }
        }
        return list;
    }
}

/*
 * $Log$
 */
