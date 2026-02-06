package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備監視ＤＢの装置・供給先対応テーブルからレコードをを削除するクラスです。</p>
 * <p>[詳 細] 設備管理ＤＢの装置・供給先対応テーブルからレコードが削除された場合、
 *            設備管理と設備監視のデータが同じになるよう設備監視ＤＢの装置・供給先対応
 *            テーブルからレコードを削除する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2010/12/10 故障管理ID:0001231 新規</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/12/10 方 頴慧  初版
 */
public final class ESotiKyokyuDeleteDAO  extends AbstractDeleteDAO  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESotiKyokyuDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createDelHint("INDEX(TARGET_TABLE E_SOTI_KYOKYU_P)", "ESotiKyokyuDeleteDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT1 =
        DBUtil.createDelHint("INDEX(SK E_SOTI_KYOKYU_N2) INDEX_FFS(SE E_SOTI_SETUBI_N3)", "ESotiKyokyuDeleteDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT2 =
        DBUtil.createDelHint("INDEX_SS(SO E_SOTI_N17)", "ESotiKyokyuDeleteDAO");

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置供給先対応比較反映機能（削除）";

    /**
     * SQLです。
     */
    private static final String SQL =
        "DELETE "
            + HINT + " "
            + "FROM "
            +    "E_SOTI_KYOKYU  TARGET_TABLE "
            + "WHERE "
            +   "EXISTS(  "
            +       "SELECT "
            +           "'X' "
            +       "FROM "
            +           "(SELECT "
            + HINT1 + " "
            +               "DISTINCT SK.A_SOTI_KYOKYU "
            +            "FROM "
            +               "(SELECT "
            + HINT2 + " "
            +                    "A_SOTI_ID "
            +                "FROM "
            +                    "E_SOTI SO "
            +                "WHERE "
            +                    "SO.A_EIGYO_CD = ? "
            +                "GROUP BY "
            +                "SO.A_SOTI_ID ) ST, "
            +                "E_SOTI_KYOKYU SK,  "
            +                "E_SOTI_SETUBI SE  "
            +             "WHERE "
            +                "ST.A_SOTI_ID = SE.A_SOTI_ID  "
            +                "AND SE.A_HONKIKI_ID = SK.A_HONKIKI_ID  "
            +              "MINUS "
            +              "SELECT "
            +                   "RAWTOHEX(TW.C_REC_ID) "
            +              "FROM "
            +                   "TW_SOTI_KYOKYU TW "
            +           " ) DELLIST "
            +       "WHERE "
            +           "DELLIST.A_SOTI_KYOKYU = TARGET_TABLE.A_SOTI_KYOKYU "
            +   "      )  ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ESotiKyokyuDeleteDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {

        GetDataReflectMdbMessageBO paramBO = (GetDataReflectMdbMessageBO) bo;
        int index = 0;

        ps.setLong(++index, paramBO.getEigyoCd());              // 県域支店ＣＤ

        return ps;

    }

}

/*
 * $Log: ESotiKyokyuDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
