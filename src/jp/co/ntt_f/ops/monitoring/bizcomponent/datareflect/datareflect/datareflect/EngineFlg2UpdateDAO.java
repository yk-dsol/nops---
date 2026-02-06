package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EngineFlgTargetUtil;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//CWK2-0035PT2 追加行
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;

/**
 * <p>[概 要] エンジン有無フラグの更新2クラスです。</p>
 * <p>[詳 細] E_KIKIBILLテーブル更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/15 CWK2-0086SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/06/19 広瀬 直之 CWK2-0035PT2
 */
public final class EngineFlg2UpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngineFlg2UpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "エンジン有無フラグ更新2機能";

    /**
     * ヒント句（LOCK）です。
     */
    //  CWK2-0035PT2 修正行
    private static final String HINT_LOCK =
        DBUtil.createSelHint("INDEX(E_KIKIBILL E_KIKIBILL_P)", "EngineFlg2UpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "EngineFlg2UpdateDAO");

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL = "SELECT "
        + HINT_LOCK + " "
        +    "A_BILL_RID "
        + "FROM "
        +    "E_KIKIBILL "
        + "WHERE "
        +    "ROWID IN ("
        +       "SELECT "
        +          "DISTINCT(BL.ROWID) "
        +       "FROM "
        +          "E_UNTEN_TM UN, "
        +          "E_BILL_TREE BT, "
        +          "E_KIKIBILL BL "
        +       "WHERE "
        +          "BL.A_BILL_ID IN (BT.A_BILL_OYA_ID,BT.A_BILL_KO_ID) "
        +          "AND "
        +          "BL.A_BILL_ID = UN.A_BILL_ID "
        +          "AND "
        +          "BL.A_GENYOU_FLG = ? "
        +          "AND "
        +          "BL.A_ENGINE_FLG = ? "
        +          "AND "
        +          "UN.A_ENGBATSBT_CD = ? "
        // CWK2-0035PT2 追加開始
        +          "AND "
        +          "BT.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " "
        // CWK2-0035PT2 追加終了
        +    ") "
        + "FOR UPDATE NOWAIT ";

    /**
     * 更新用SQL文です。
     */
    private static final String SQL =  "UPDATE "
        + HINT + " "
        +     "E_KIKIBILL "
        + "SET "
        +    "A_REC_TIMESTAMP = SYSDATE , "
        +    "A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID +  "' , "
        +     "A_ENGINE_FLG =  ? "
        + "WHERE  "
        +     "ROWID IN ( "
        +         "SELECT "
        +             "DISTINCT(BL.ROWID) "
        +         "FROM "
        +             "E_UNTEN_TM UN, "
        +             "E_BILL_TREE BT, "
        +             "E_KIKIBILL BL "
        +         "WHERE "
        +             "BL.A_BILL_ID IN (BT.A_BILL_OYA_ID,BT.A_BILL_KO_ID) "
        +             "AND "
        +             "BL.A_BILL_ID = UN.A_BILL_ID "
        +             "AND "
        +             "BL.A_GENYOU_FLG = ? "
        +             "AND "
        +             "BL.A_ENGINE_FLG = ? "
        +             "AND "
        +             "UN.A_ENGBATSBT_CD = ? "
        // CWK2-0035PT2 追加開始
        +             "AND "
        +             "BT.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " "
        // CWK2-0035PT2 追加終了
        +     ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public EngineFlg2UpdateDAO(String userId) {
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
        int index = 0;
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, EngineFlgTargetUtil.DUMMY_ENGINE_FLG);
        ps.setString(++index, EngBatSbtCdConstants.ENGINE);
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
        int index = 0;
        ps.setInt(++index, (EngineFlgConstants.EXIST_COMMON * (-1)));
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, EngineFlgTargetUtil.DUMMY_ENGINE_FLG);
        ps.setString(++index, EngBatSbtCdConstants.ENGINE);
        return ps;
    }
}

/*
 * $Log: EngineFlg2UpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
