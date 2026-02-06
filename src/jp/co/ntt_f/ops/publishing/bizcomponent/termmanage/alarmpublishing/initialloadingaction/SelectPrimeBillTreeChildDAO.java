package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル階層より、自OPCの子ビルを検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractSelectDAO
 */
public final class SelectPrimeBillTreeChildDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectPrimeBillTreeChildDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC子ビル検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectPrimeBillTreeChildDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectPrimeBillTreeChildDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectPrimeBillTreeChildDAO(String newUserId) {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        EngStrgbatInfoCollectBO bo = (EngStrgbatInfoCollectBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("RTRIM(A_BILL_KO_ID) A_BILL_KO_ID ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_BILL_TREE ");

        sb.append("WHERE ");
        sb.append("A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE +  " AND ");
        sb.append("A_BILL_OYA_ID = ? ");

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        EngStrgbatInfoCollectBO bo = (EngStrgbatInfoCollectBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getBillId());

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
            if (MHH.isDebug()) {
                MHH.debug("A_BILL_KO_ID = " + rs.getString("A_BILL_KO_ID"));
            }
            list.add(rs.getString("A_BILL_KO_ID"));
        }

        return list;
    }
}

/*
 * $Log: SelectPrimeBillTreeChildDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */