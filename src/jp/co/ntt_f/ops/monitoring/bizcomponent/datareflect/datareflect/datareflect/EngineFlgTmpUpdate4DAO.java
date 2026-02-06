package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EngineFlgTargetUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビルのエンジン有無フラグを一時的に更新するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class EngineFlgTmpUpdate4DAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngineFlgTmpUpdate4DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "エンジン有無フラグ一時更新機能-No.4";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "EngineFlgTmpUpdate4DAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "EngineFlgTmpUpdate4DAO");

    /**
     * LOCK用のSQL文です。
     */
    private static final String LOCK_SQL = "SELECT "
        + HINT_LOCK + " "
        +    "A_BILL_RID "
        + "FROM "
        +    "E_KIKIBILL "
        + "WHERE "
        +    "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +    "AND "
        +    "A_BILL_ID IN( "
        +        "SELECT "
        +            "DISTINCT MIX.A_BILL_ID "
        +        "FROM ("
        +            EngineFlgTargetUtil.SQL_4
        +            ") MIX, "
        +            "ES_KIKIBILL_KS KBL "
        +        "WHERE "
        +            "A_DATA_SAKUSEI_ID = ? AND "
        +            "MIX.A_BILL_ID = KBL.A_BILL_ID "
        +    ") "
        + "FOR UPDATE NOWAIT ";


    /**
     * 更新用の SQL 文です。
     */
    private static final  String SQL = "UPDATE "
        + HINT + " "
        +    "E_KIKIBILL "
        + "SET "
        +    "A_ENGINE_FLG =  " + EngineFlgTargetUtil.DUMMY_ENGINE_FLG + " , "
        +    "A_REC_TIMESTAMP = SYSDATE , "
        +    "A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID +  "' "
        + "WHERE "
        +    "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +    "AND "
        +    "A_BILL_ID IN( "
        +        "SELECT "
        +            "DISTINCT MIX.A_BILL_ID "
        +        "FROM ("
        +                EngineFlgTargetUtil.SQL_4
        +            ") MIX, "
        +            "ES_KIKIBILL_KS KBL "
        +        "WHERE "
        +            "A_DATA_SAKUSEI_ID = ? AND "
        +            "MIX.A_BILL_ID = KBL.A_BILL_ID "
        +    ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public EngineFlgTmpUpdate4DAO(String userId) {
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

        DataSakuseiBO dbo = (DataSakuseiBO)bo;
        int index = 0;
        ps.setLong(++index, dbo.getDataSakuseiId());      // データ要求管理ＩＤ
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

        DataSakuseiBO dbo = (DataSakuseiBO)bo;
        int index = 0;
        ps.setLong(++index, dbo.getDataSakuseiId());      // データ要求管理ＩＤ
        return ps;
    }
}

/*
 * $Log: EngineFlgTmpUpdate4DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
