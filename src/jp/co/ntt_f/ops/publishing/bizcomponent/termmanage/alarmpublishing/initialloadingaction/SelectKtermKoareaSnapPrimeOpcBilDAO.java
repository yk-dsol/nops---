package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視端末用個別区域スナップエンティティから自OPC内のビルIDを取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自スキーマのビルエンティティと内部結合することで、自OPC内のビルIDだけを取得します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/3/31 CWK2-0205SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大藪 有理
 * @author 2006/3/31 戸谷 孝太郎 CWK2-0205SI3 性能改善
 * @see AbstractSelectDAO
 */
public final class SelectKtermKoareaSnapPrimeOpcBilDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視端末用個別区域スナップ自OPCビル検索処理";

    /**
     * ヒント句です。
     */
    //CWK2-0205SI3 修正開始
    //private static final String HINT = DBUtil.createSelHint("", "SelectKtermKoareaSnapPrimeOpcBilDAO");
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(SNAP E_KTERM_KOAREA_SNAP_N1) INDEX(BILL E_KIKIBILL_N1) USE_NL(BILL SNAP)",
            "SelectKtermKoareaSnapPrimeOpcBilDAO");
    //CWK2-0205SI3 修正終了

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectKtermKoareaSnapPrimeOpcBilDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectKtermKoareaSnapPrimeOpcBilDAO(String newUserId) {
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

        InitialLoadingBO bo = (InitialLoadingBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        //CWK2-0205SI3 修正開始
        //sb.append("DISTINCT rtrim(SNAP.A_BILL_ID) A_BILL_ID ");
        sb.append("DISTINCT SNAP.A_BILL_ID A_BILL_ID ");
        //CWK2-0205SI3 修正終了

        sb.append("FROM ");
        sb.append("E_KTERM_KOAREA_SNAP SNAP, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL ");

        sb.append("WHERE ");
        sb.append("SNAP.A_TERM_ID = ? AND ");
        sb.append("SNAP.A_BILL_ID = BILL.A_BILL_ID ");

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

        InitialLoadingBO bo = (InitialLoadingBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getTermId());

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
                MHH.debug("A_BILL_ID=" + rs.getString("A_BILL_ID"));
            }
            list.add(rs.getString("A_BILL_ID"));
        }

        return list;
    }

}

/*
 * $Log$
 */