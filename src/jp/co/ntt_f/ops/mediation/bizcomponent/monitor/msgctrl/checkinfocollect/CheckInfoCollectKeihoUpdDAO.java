package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/06/14 故障管理ID:0000371 対応により追加。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/06/14 原口 雅則 初版
 */
final class CheckInfoCollectKeihoUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectKeihoUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1856";

    /**
     * SELECT文のヒント句です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHint("INDEX(E_KEIHO E_KEIHO_N2)", "CheckInfoCollectKeihoUpdDAO");

    /**
     * UPDATE文のヒント句です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHint("INDEX(E_KEIHO E_KEIHO_N2)", "CheckInfoCollectKeihoUpdDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "発生中警報更新処理";

    /**
     * SQLのWHERE句です。
     */
    private static final String WHERE =
                    " WHERE"
                    + " A_SOTI_ID = ?"
                    + " AND"
                    + " A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND
                    + " AND"
                    + " A_SHINDAN_G IS NULL"
                    + " AND"
                    + " A_KEIHOUSBT_CD <= " + KeihouSbtCdConstants.ST
                    + " AND"
                    + " A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.COMM_TROUBLE
                    + " AND"
                    + " A_KHATU_DT >= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')"
                    + " AND"
                    + " A_KHATU_DT <= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')";

    /**
     * UPDATE文です。
     */
    private static final String SQL =
                    "UPDATE "
                    + HINT_UPD
                    + " E_KEIHO"
                    + " SET"
                    + " A_SHINDAN_G = ?"
                    + ", A_REC_TIMESTAMP = SYSDATE"
                    + ", A_REC_UPDATE_ID = '" + FUNCTION_ID + "'"
                    + WHERE;

    /**
     * ロック用SELECT文です。
     */
    private static final String LOCK_SQL =
                    "SELECT "
                    + HINT_SEL
                    + " A_KEIHO_ID"
                    + " FROM"
                    + " E_KEIHO"
                    + WHERE
                    + " FOR UPDATE NOWAIT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CheckInfoCollectKeihoUpdDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);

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
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        CheckInfoCollectKeihorUpdBO paramBO = (CheckInfoCollectKeihorUpdBO) bo;

        int index = 0;

        ps.setString(++index, paramBO.getSindanG());
        ps.setString(++index, paramBO.getSotiId());
        ps.setString(++index, paramBO.getKeihotime());
        ps.setString(++index, paramBO.getDiHasseiMdt());
        return ps;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        CheckInfoCollectKeihorUpdBO paramBO = (CheckInfoCollectKeihorUpdBO) bo;

        int index = 0;

        ps.setString(++index, paramBO.getSotiId());
        ps.setString(++index, paramBO.getKeihotime());
        ps.setString(++index, paramBO.getDiHasseiMdt());
        return ps;
    }
}

/*
 * $Log: CheckInfoCollectKeihoUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
