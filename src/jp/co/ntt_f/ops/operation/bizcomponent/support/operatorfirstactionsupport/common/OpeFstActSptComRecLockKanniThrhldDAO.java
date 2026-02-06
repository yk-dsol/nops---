package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値行ロック処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/04 CW32-0416SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 富永　賢士 初版
 * @author 2008/04/04 平山 剛士 CW32-0416SI修正
 */
public class OpeFstActSptComRecLockKanniThrhldDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComRecLockKanniThrhldDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値行ロックDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "INDEX(E_KANNITHRHLD E_KANNITHRHLD_P)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT =
        DBUtil.createSelHint(HINT_TMP, "OpeFstActSptComRecLockKanniThrhldDAO");

    /**
     * SQLです。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + HINT
        // CW32-0416 SI修正開始
        // + " A_KANNI_SHIKII_ID "
        + " A_KANNIN_STS_CD "
        // CW32-0416 SI修正終了
        + " FROM E_KANNI_THRHLD"
        + " WHERE A_KANNI_SHIKII_ID = ?"
        + " FOR UPDATE NOWAIT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public OpeFstActSptComRecLockKanniThrhldDAO(String userId) {

        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return LOCK_SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        OpeFstActSptComLockReqResBO paramBO = (OpeFstActSptComLockReqResBO) bo;

        ps.setLong(1, paramBO.getLockId());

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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        ArrayList lst = new ArrayList();

        if (rsWrap != null) {
            while (rsWrap.next()) {
                OpeFstActSptComLockReqResBO record = new OpeFstActSptComLockReqResBO();
                // CW32-0416 SI修正開始
                // record.setLockId(rsWrap.getLong("A_KANNI_SHIKII_ID"));
                record.setLockId(rsWrap.getLong("A_KANNIN_STS_CD"));
                // CW32-0416 SI修正終了
                lst.add(record);
            }
        }
        return lst;
    }
}

/*
 * $Log: OpeFstActSptComRecLockKanniThrhldDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
