package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置・通信サーバ管理 検索処理です。</p>
 * <p>[詳 細] 情報転送装置状態管理テーブル更新の為の排他制御を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class CentTusinSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CentTusinSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置・通信サーバ管理検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CentTusinSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CentTusinSelectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public CentTusinSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);

    }

    /**
     * <p>[概 要] 実行するSQL文を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 生成されたSQL文
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append ("SELECT ").append (HINT)
          .append     (" A_CENTER_DIV_ID")
          .append (" FROM")
          .append     (" E_CENT_TUSIN")
          .append (" WHERE")
          .append     (" A_CENTER_DIV_ID = ?")
          .append (" FOR UPDATE ");
        return sb.toString();
    }

    /**
     * <p>[概 要] SQL文にパラメタを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo パラメタ設定用のビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException DBアクセスエラー
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        CenterDivId centId = (CenterDivId)bo;

        ps.setString(1, centId.getValue());    // センタ接続装置ID
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs SQL実行結果
     * @return 検索結果
     * @throws SQLException DBアクセスエラー発生時
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();
        while (rsWrap.next()) {
            ret.add(rsWrap.getString("A_CENTER_DIV_ID"));
        }
        return ret;
    }

}

/*
 * $Log: CentTusinSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */