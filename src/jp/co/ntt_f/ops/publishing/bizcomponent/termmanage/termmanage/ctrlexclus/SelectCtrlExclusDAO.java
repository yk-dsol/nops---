package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.ctrlexclus;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//CWK2-0126PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
//CWK2-0126PT2 修正終了

/**
 * <p>[概 要] 統制排他制御ロック取得DAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/6/13 CWK2-0126PT2 対応。<br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 笹本 雅也
 * @author 2006/06/13 戸谷 孝太郎 CWK2-0126PT2 バグ修正
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDblinkSelectDAO
 */
//CWK2-0126PT2 修正開始
//public final class SelectCtrlExclusDAO extends AbstractSelectDAO {
public final class SelectCtrlExclusDAO extends AbstractDblinkSelectDAO {
//CWK2-0126PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "統制排他制御ロック取得処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     public SelectCtrlExclusDAO() {
         super(FUNCTION_NAME, null);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 検索結果を取得するのではなく、行ロックを掛ける事と
     * 端末管理IDが未設定かどうかを見る為だけのSQLです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        CtrlExclusBO sbo = (CtrlExclusBO)bo;

        //CWK2-0126PT2 修正開始
//        sb.append("SELECT ");
//        sb.append(DBUtil.createSelHint("", this.getClass().getName()) + " ");
//        sb.append("A_TERM_ID ");
//        sb.append("FROM E_TOUSEI_HAITA" + sbo.getDblinkNm());
//        sb.append(" WHERE A_GAMEN_KINOU_CD = ? ");
//        sb.append(" AND A_TERM_ID IS NULL");
//        sb.append(" OR A_TERM_ID = ? ");
//        sb.append(" FOR UPDATE NOWAIT");               //排他制御

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", this.getClass().getName()) + " ");
        sb.append("A_TERM_ID ");

        sb.append("FROM ");
        sb.append("E_TOUSEI_HAITA");
        if (sbo.getReverseOpcAccessFlg()) {
            sb.append(getDblinkName());
        }

        sb.append(" WHERE ");
        sb.append("A_GAMEN_KINOU_CD = ? AND ");
        // 統制権限の取得である場合
        if (sbo.getProcCd() == CtrlExclusBO.GETPROC) {
            sb.append("(A_TERM_ID IS NULL OR ");
            sb.append("A_TERM_ID = ?) ");

        // 統制権限の返却である場合
        } else {
            sb.append("A_TERM_ID = ? ");
        }
        sb.append("FOR UPDATE NOWAIT ");
        //CWK2-0126PT2 修正終了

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
        CtrlExclusBO bo = (CtrlExclusBO)ibo;

        int index = 1;
        ps.setInt(index++, bo.getGamenCd());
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
            String termId = new String();
            // 検索結果有無の判定の為、検索結果を返却
            termId = rs.getString("A_TERM_ID");
            list.add(termId);
        }

        return list;
    }
}

/*
 * $Log$
 */