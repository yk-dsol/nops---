package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対象設定用個別区域外のビルを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/02/27 CWK2-0136SI3 対応により追加。
 *            2017/12/26 CWIII-0561SI 修正</p>
 * <p>Copyright(c) 2006,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/2/27 大藪 有理 初版
 * @author 2017/12/26 田頭 翼 CWIII-0561SI 修正
 * @see AbstractSelectDAO
 */
public final class SelectExceptTsKoareaBilDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectExceptTsKoareaBilDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "対象設定用個別区域外ビル検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectExceptTsKoareaBilDAO.class);

    /**
     * ヒント句です。
     */
    private static final String KIKIBILL_HINT =
        DBUtil.createSelHint("INDEX(BILL E_KIKIBILL_N8)", "SelectExceptTsKoareaBilDAO");

    /**
     * ヒント句です。
     */
    private static final String AREA_HINT =
        DBUtil.createSelHint("INDEX(KOAREA E_TS_KOAREA_U2)", "SelectExceptTsKoareaBilDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectExceptTsKoareaBilDAO(String newUserId) {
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
        sb.append(KIKIBILL_HINT + " ");
        sb.append("BILL.A_BILL_ID ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL ");

        sb.append("WHERE ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("NOT EXISTS ( ");

        sb.append("SELECT ");
        sb.append(AREA_HINT + " ");
        sb.append("BILL.A_BILL_ID ");
        sb.append("FROM ");
        // CWIII-0561 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_TS_KOAREA KOAREA ");
        sb.append("WHERE ");
        sb.append("BILL.A_BILL_ID = KOAREA.A_BILL_ID AND ");
        sb.append("KOAREA.A_TERM_ID = ? AND ");
        sb.append("KOAREA.A_USERKBN_CD = ? )");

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
        ps.setInt(index++, bo.getUserkbnCd());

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
 * $Log: SelectExceptTsKoareaBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */