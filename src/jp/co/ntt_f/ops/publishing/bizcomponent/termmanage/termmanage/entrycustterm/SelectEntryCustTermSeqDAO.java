package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrycustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
// III-V1-5-1 修正行
//import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
//CWK2-0312PT2 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] お客様端末登録対向センタ連番取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/7/13 CWK2-0312PT2 対応。<br>
 *            2017/06/23 III-V1-5-1 変更<br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 服部 真一
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDblinkSelectDAO
 */
//CWK2-0312PT2 修正開始
//public final class SelectEntryCustTermSeqDAO extends AbstractSelectDAO {
// III-V1-5-1 修正行
//public final class SelectEntryCustTermSeqDAO extends AbstractDisableStatementCacheSelectDAO {
public final class SelectEntryCustTermSeqDAO extends AbstractDblinkSelectDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_ENTRY_CUST_TERM_SEQ_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectEntryCustTermSeqDAO ");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectEntryCustTermSeqDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザＩＤ
     */
    public SelectEntryCustTermSeqDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject newBo) {
        StringBuffer sb = new StringBuffer();
        // III-V1-5-1 修正開始
        // DBLINK名の設定
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // DBLINK名
        //String dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        String dbLinkNm = getDblinkName();
        // III-V1-5-1 修正終了
        sb.append("SELECT ");
        sb.append(HINT);
        // III-V1-5-1 修正行
        //sb.append(" A_TERM_SBT_ID_SEQ.nextval@");
        sb.append(" A_TERM_SBT_ID_SEQ.nextval");
        sb.append(dbLinkNm);
        sb.append(" FROM");
        sb.append(" dual");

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
        // パラメータが無いため、設定しない。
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
        if (rs.next()) {
            // 連番の取得
            list.add(rs.getString(1));
        }

        return list;
    }
}

/*
 * $Log$
 */
