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
 * <p>[概 要] 自OPCの新設中設備監視設定の更新差分を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自スキーマのビルエンティティと内部結合することで、自OPC内のビルIDだけを取得します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/12/20 v2_2-20 変更
 *            2017/12/26 CWIII-0561SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/12/20 山田 直樹 v2_2-20変更
 * @author 2017/12/26 田頭 翼 CWIII-0561SI 修正
 * @see AbstractSelectDAO
 */
public final class SelectSinsetuPrimeOpcUpdBilDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSinsetuPrimeOpcUpdBilDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視端末用自OPC更新ビル検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectSinsetuPrimeOpcUpdBilDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectSinsetuPrimeOpcUpdBilDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectSinsetuPrimeOpcUpdBilDAO(String newUserId) {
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
        sb.append("DISTINCT rtrim(SINSETU.A_BILL_ID) A_BILL_ID ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL, ");
        //v2_2-20変更行
        //sb.append("E_SINSETU_KANSI SINSETU ");
        // CWIII-0561SI 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_SINSETU_KANSIS22 SINSETU ");

        sb.append("WHERE ");
        sb.append("SINSETU.A_BILL_ID = BILL.A_BILL_ID AND ");

        sb.append("0 = ( ");
        sb.append("SELECT COUNT(SNAP.A_SINSETU_KANSI_SNAP_ID) ");
        sb.append("FROM ");
        //v2_2-20変更行
        //sb.append("E_SINSETU_KANSI_SNAP SNAP ");
        sb.append("E_SINSETU_KANSI_SNAPS22 SNAP ");
        sb.append("WHERE ");
        sb.append("SINSETU.A_SOTI_ID = SNAP.A_SOTI_ID AND ");
        sb.append("SNAP.A_TERM_ID = ? ) ");

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("DISTINCT rtrim(SNAP.A_BILL_ID) A_BILL_ID ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL, ");
        //v2_2-20変更行
        //sb.append("E_SINSETU_KANSI_SNAP SNAP ");
        sb.append("E_SINSETU_KANSI_SNAPS22 SNAP ");

        sb.append("WHERE ");
        sb.append("SNAP.A_TERM_ID = ? AND ");
        sb.append("SNAP.A_BILL_ID = BILL.A_BILL_ID AND ");

        sb.append("0 = ( ");
        sb.append("SELECT COUNT(SINSETU.A_KOJI_KANSI_ID) ");
        sb.append("FROM ");
        //v2_2-20変更行
        //sb.append("E_SINSETU_KANSI SINSETU ");
        // CWIII-0561SI 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_SINSETU_KANSIS22 SINSETU ");
        sb.append("WHERE ");
        sb.append("SNAP.A_SOTI_ID = SINSETU.A_SOTI_ID  AND ");
        sb.append("SNAP.A_TERM_ID = ? ) ");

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
        ps.setString(index++, bo.getTermId());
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
 * $Log: SelectSinsetuPrimeOpcUpdBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */