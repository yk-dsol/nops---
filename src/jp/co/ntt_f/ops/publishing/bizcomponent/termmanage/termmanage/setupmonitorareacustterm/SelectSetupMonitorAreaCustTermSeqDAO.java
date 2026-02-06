package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareacustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
//CWK2-0312PT2 修正終了
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;

/**
 * <p>[概 要] シーケンスのNEXTVALを取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/7/13 CWK2-0312PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 木下 章子
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @see AbstractDisableStatementCacheSelectDAO
 */
//CWK2-0312PT2 修正開始
//public final class SelectSetupMonitorAreaCustTermSeqDAO extends AbstractSelectDAO {
public final class SelectSetupMonitorAreaCustTermSeqDAO extends AbstractDisableStatementCacheSelectDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorAreaCustTermSeqDAO.java,v 1.3 2017/06/26 09:34:57 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_MONITOR_AREA_CUST_TERM_SEQ_DAO";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupMonitorAreaCustTermSeqDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        SetupMonitorAreaCustTermBO bo2 = (SetupMonitorAreaCustTermBO)bo;

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectSetupMonitorAreaCustTermSeqDAO"));
        sb.append(bo2.getSeq()); //シーケンス.NEXTVAL
        sb.append(".NEXTVAL");
        if (bo2.getDbLinkNm() != null) {
            sb.append(bo2.getDbLinkNm() + " NEXTVAL "); //DBリンク名
        } else {
            sb.append("  NEXTVAL ");
        }
        sb.append("FROM    DUAL             ");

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
            list.add(rs.getString("NEXTVAL"));
        }

        return list;
    }
}

/*
 * $Log: SelectSetupMonitorAreaCustTermSeqDAO.java,v $
 * Revision 1.3  2017/06/26 09:34:57  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
