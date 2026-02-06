package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.regintmeasextr.regintmeasextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測値ロック実行クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0023 SP 対応により追加。</p>
 * <p>[履 歴] 2010/02/12 故障管理ID:0001086 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2010/02/12 原口 雅則 故障管理ID:0001086 故障対応
 */

final class RegIntMeasValLockDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValLockDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
     private static final String HINT = DBUtil.createSelHint("", "RegIntMeasValLockDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値ロック実行";

    /**
     * SQLです。
     */
    private static final String SQL =
            "SELECT "
            + HINT
            + " A_TEIKAN_KID"
            + " FROM"
            + " E_TEIKAN"
            + " WHERE"
            + " A_TEIKAN_KID = ?"
            // 故障管理ID:0001086 修正行
            //+ " FOR UPDATE";
            + " FOR UPDATE NOWAIT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RegIntMeasValLockDAO(String userId) {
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
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        RegIntMeasValLockBO paramBO = (RegIntMeasValLockBO) bo;

        int i = 1;
        ps.setLong(i++ , paramBO.getTeikanKid());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        while (rs.next()) {
            RegIntMeasValLockBO record = new RegIntMeasValLockBO();
            record.setTeikanKid(rs.getLong("A_TEIKAN_KID"));
            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: RegIntMeasValLockDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */