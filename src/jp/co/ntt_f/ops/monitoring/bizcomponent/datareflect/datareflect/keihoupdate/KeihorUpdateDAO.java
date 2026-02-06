package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報履歴（発生）の更新処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Weblogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中谷 崇浩
 */
public final class KeihorUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴(発生)更新機能";

    /**
     * ヒント句です。
     */
    private static final String HINT_LOCK =
        DBUtil.createSelHint("", "KeihorUpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createUpdHint("", "KeihorUpdateDAO");


    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + HINT_LOCK + " "
        +     "A_KEIHO_ID "
        + "FROM "
        +     "E_KEIHOR "
        + "WHERE "
        +     "A_KEIHO_ID = ? "
        + "FOR UPDATE NOWAIT ";

    /**
     * 更新用SQL文です。
     */
    private static final String SQL =
        "UPDATE "
        + HINT + " "
        +     "E_KEIHOR "
        + "SET "
        +     "A_RECV_ID = ?, "
        +     "A_TIDENMSKC_FLG = DECODE(A_TIDENMSKC_FLG, "
        +                               TidenMskcFlgConstants.BEFORE_JUDGE + ", "
        +                               TidenMskcFlgConstants.FLG_MASK + ", "
        +                               "A_TIDENMSKC_FLG), "
        +     "A_HOUDEN_FLG    = DECODE(A_HOUDEN_FLG, "
        +                               HoudenFlgConstants.BEFORE_JUDGE + ", "
        +                               HoudenFlgConstants.MASK + ", "
        +                               "A_HOUDEN_FLG), "
        +     "A_MIKAKU_FLG    = ?, "
        +     "A_REC_TIMESTAMP = SYSDATE, "
        +     "A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID + "' "
        + "WHERE "
        +     "A_KEIHO_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public KeihorUpdateDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用の SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return LOCK_SQL;
    }

    /**
     * <p>[概 要] テーブルロック用の SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {
        KeihorBO reqBo = (KeihorBO)bo;

        int index = 0;
        ps.setLong(++index, reqBo.getKeihorKeihoId());

        return ps;
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        KeihorBO reqBo = (KeihorBO)bo;

        int index = 0;
        wrap.setLongNull(++index, reqBo.getFukkyuKeihoId());
        if (isMask(reqBo)) {
            wrap.setInt(++index, MikakuFlgConstants.CONFIRMED);
        } else {
            wrap.setInt(++index, reqBo.getMikakuFlg());
        }
        ps.setLong(++index, reqBo.getKeihorKeihoId());
        return ps;
    }

    /**
     * <p>[概 要] マスク中判定を行います。</p>
     * <p>[詳 細] 以下のいずれかに当てはまる場合、マスク中とみなします。
     * <ul><li>停電マスク中フラグ = 判定前</li>
     * <li>停電マスク中フラグ = マスク中</li>
     * <li>放電マスク中フラグ = 判定前</li>
     * <li>放電マスク中フラグ = マスク中</li>
     * <li>警報マスク中フラグ = マスク中</li>
     * <li>遠隔試験中フラグ = 遠隔試験中</li></ul></p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 発生中警報・警報履歴情報格納クラス
     * @return 判定結果(true: マスク中 / false: マスク中以外)
     */
    private boolean isMask(KeihorBO bo) {
        return bo.getTidenmskcFlg() == TidenMskcFlgConstants.BEFORE_JUDGE 
        || bo.getTidenmskcFlg() == TidenMskcFlgConstants.FLG_MASK
        || bo.getHoudenFlg() == HoudenFlgConstants.BEFORE_JUDGE
        || bo.getHoudenFlg() == HoudenFlgConstants.MASK
        || bo.getKeihoMskcFlg() == KeihoMskcFlgConstants.MASK
        || bo.getEnsikenFlg() == EnsikenFlgConstants.FLG_TEST;
    }
}

/*
 * $Log: KeihorUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
