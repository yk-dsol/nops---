package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値監視設備逸脱状態更新クラスです。</p>
 * <p>[詳 細] 簡易しきい値監視設備の逸脱状態を更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 米谷 幸城 初版
 */
final class UpdateSelectKanniThrhldEquipStatDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateSelectKanniThrhldEquipStatDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値監視設備逸脱状態更新処理";

    /**
     * 簡易しきい値Enの上限逸脱開始日時を更新することを表すキーです。
     */
    public static final String COLUMN_KANNIN_UP_TIME = "A_KANNIN_UP_TIME";

    /**
     * 簡易しきい値Enの下限逸脱開始日時を更新することを表すキーです。
     */
    public static final String COLUMN_KANNIN_DOWN_TIME = "A_KANNIN_DOWN_TIME";

    /**
     * 簡易しきい値Enの逸脱フラグを更新することを表すキーです。
     */
    public static final String COLUMN_ITSUDATSU_FLG = "A_ITSUDATSU_FLG";

    /**
     * 簡易しきい値Enの簡易しきい値逸脱値を更新することを表すキーです。
     */
    public static final String COLUMN_KANNI_ITSUDATSU_VALUE = "A_KANNI_ITSUDATSU_VALUE";

    /**
     * ロック用SELECT文のヒント句です。
     */
    private static final String SELECT_HINT
        = DBUtil.createSelHint("INDEX(KANNI E_KANNI_THRHLD_P)", "UpdateSelectKanniThrhldEquipStatDAO");

    /**
     * ロック用UPDATE文のヒント句です。
     */
    private static final String UPDATE_HINT
        = DBUtil.createUpdHint("INDEX(KANNI E_KANNI_THRHLD_P)", "UpdateSelectKanniThrhldEquipStatDAO");

    /**
     * ロック用の SQL 文です。
     */
    private static final String SELECT_SQL =
        " SELECT " + SELECT_HINT
        + "   KANNI.A_KANNI_SHIKII_ID "     // 簡易しきい値・簡易しきい値管理ＩＤ
        + " FROM "
        + "   E_KANNI_THRHLD KANNI "        // 簡易しきい値En
        + " WHERE "
        // 簡易しきい値・簡易しきい値管理ＩＤ　＝　バインド変数（簡易しきい値監視設備の簡易しきい値管理ＩＤ）
        + "   KANNI.A_KANNI_SHIKII_ID = ? "
        + " FOR UPDATE ";

    /**
     * UPDATE句の SQL 文です。
     */
    private static final String UPDATE_SQL =
        " UPDATE " + UPDATE_HINT
        + "   E_KANNI_THRHLD KANNI ";  // 簡易しきい値En

    /**
     * UPDATE文のWHERE句の SQL 文です。
     */
    private static final String UPDATE_WHERE_SQL =
        " WHERE "
        // 簡易しきい値・簡易しきい値管理ＩＤ　＝　バインド変数（簡易しきい値監視設備の簡易しきい値管理ＩＤ）
        + "   KANNI.A_KANNI_SHIKII_ID = ?  ";

    /**
     * <p>簡易しきい値Enの更新項目を格納したキー情報。</p>
     * <p>簡易しきい値Enの更新はこのマップに該当項目名が登録されているかどうかで判断する。</p>
     */
    private Map updateColumnMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public UpdateSelectKanniThrhldEquipStatDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UpdateSelectKanniThrhldEquipStatDAO() {
        super (FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo 簡易しきい値管理入力情報
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        // カンマ出力判定フラグ
        boolean outCanmaFlg = false;

        // UPDATE文のSET句のSQL文です。
        StringBuffer updateSetSql = new StringBuffer(" SET ");

        // 簡易しきい値Enの上限逸脱開始日時が更新対象の場合、更新項目に追加
        if (updateColumnMap.containsKey(COLUMN_KANNIN_UP_TIME)) {
            // システム時間設定指定の場合、sysdateをSQL文に出力
            if (updateColumnMap.get(COLUMN_KANNIN_UP_TIME) != null) {
                updateSetSql.append("   KANNI.A_KANNIN_UP_TIME = SYSDATE");
            // システム時間指定以外の場合はPreparedの値を出力
            } else {
                updateSetSql.append("   KANNI.A_KANNIN_UP_TIME = ?");
            }
            outCanmaFlg = true;
        }

        // 簡易しきい値Enの下限逸脱開始日時が更新対象の場合、更新項目に追加
        if (updateColumnMap.containsKey(COLUMN_KANNIN_DOWN_TIME)) {
            if (outCanmaFlg) {
                updateSetSql.append(", ");
            }
            // システム時間設定指定の場合、sysdateをSQL文に出力
            if (updateColumnMap.get(COLUMN_KANNIN_DOWN_TIME) != null) {
                updateSetSql.append("   KANNI.A_KANNIN_DOWN_TIME = SYSDATE");
            // システム時間指定以外の場合はPreparedの値を出力
            } else {
                updateSetSql.append("   KANNI.A_KANNIN_DOWN_TIME = ?");
            }
            outCanmaFlg = true;
        }

        // 簡易しきい値Enの逸脱フラグが更新対象の場合、更新項目に追加
        if (updateColumnMap.containsKey(COLUMN_ITSUDATSU_FLG)) {
            if (outCanmaFlg) {
                updateSetSql.append(", ");
            }
            updateSetSql.append("   KANNI.A_ITSUDATSU_FLG = ?");
            outCanmaFlg = true;
        }

        // 簡易しきい値Enの簡易しきい値逸脱値が更新対象の場合、更新項目に追加
        if (updateColumnMap.containsKey(COLUMN_KANNI_ITSUDATSU_VALUE)) {
            if (outCanmaFlg) {
                updateSetSql.append(", ");
            }
            updateSetSql.append("   KANNI.A_KANNI_ITSUDATSU_VALUE = ?");
            outCanmaFlg = true;
        }

        // 簡易しきい値Enのレコード更新日時、レコード更新者を設定する。
        if (outCanmaFlg) {
            updateSetSql.append(", ");
        }
        updateSetSql.append("   KANNI.A_REC_TIMESTAMP = SYSDATE, "); // システム日時
        updateSetSql.append("   KANNI.A_REC_UPDATE_ID = '" + FunctionConstants.KANNI_THRHLD_TIMER_MANAGE_ID
            + "'"); // M0601(簡易しきい値管理機能)

        return UPDATE_SQL + updateSetSql.toString() + UPDATE_WHERE_SQL;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {

        // 簡易しきい値管理入力情報を取得する
        KanniThrhldTimerManageInputBO manageInputInfo = (KanniThrhldTimerManageInputBO)bo;

        // 簡易しきい値・簡易しきい値管理ＩＤ　＝　バインド変数（簡易しきい値監視設備の簡易しきい値管理ＩＤ）
        ps.setLong(1, manageInputInfo.getKanniShikiiId());

        return ps;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {

        // preparedの現在の位置
        int preparedIndex = 1;

        // 簡易しきい値管理入力情報を取得する
        KanniThrhldTimerManageInputBO manageInputInfo = (KanniThrhldTimerManageInputBO)bo;

        // 簡易しきい値Enの上限逸脱開始日時が更新対象、かつ、システム日付更新指定でない場合、
        // 簡易しきい値管理入力情報の同項目設定値で更新する。
        if (updateColumnMap.containsKey(COLUMN_KANNIN_UP_TIME)
                && updateColumnMap.get(COLUMN_KANNIN_UP_TIME) == null) {
            ps.setTimestamp(preparedIndex++, manageInputInfo.getKanninUpTime());
        }

        // 簡易しきい値Enの下限逸脱開始日時が更新対象の場合、かつ、システム日付更新指定でない場合、
        // 簡易しきい値管理入力情報の同項目設定値で更新する。
        if (updateColumnMap.containsKey(COLUMN_KANNIN_DOWN_TIME)
                && updateColumnMap.get(COLUMN_KANNIN_DOWN_TIME) == null) {
            ps.setTimestamp(preparedIndex++, manageInputInfo.getKanninDownTime());
        }

        // 簡易しきい値Enの逸脱フラグが更新対象の場合、
        // 簡易しきい値管理入力情報の同項目設定値で更新する。
        if (updateColumnMap.containsKey(COLUMN_ITSUDATSU_FLG)) {
            if (manageInputInfo.getItsudatsuFlg() == null) {
                ps.setNull(preparedIndex++, Types.INTEGER);
            } else {
                ps.setString(preparedIndex++, manageInputInfo.getItsudatsuFlg());
            }
        }

        // 簡易しきい値Enの簡易しきい値逸脱値が更新対象の場合、
        // 簡易しきい値管理入力情報の同項目設定値で更新する。
        if (updateColumnMap.containsKey(COLUMN_KANNI_ITSUDATSU_VALUE)) {
            ps.setBigDecimal(preparedIndex++, manageInputInfo.getKeisoku());
        }

        // 簡易しきい値・簡易しきい値管理ＩＤ　＝　バインド変数（簡易しきい値監視設備の簡易しきい値管理ＩＤ）
        ps.setLong(preparedIndex++, manageInputInfo.getKanniShikiiId());

        return ps;
    }

    /**
     * <p>[概 要] 簡易しきい値Enの更新項目名を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 簡易しきい値Enの更新項目名
     */
    public void addUpdateColumn(String columnName) {
        updateColumnMap.put(columnName, null);
    }

    /**
     * <p>[概 要] 簡易しきい値Enの更新項目名を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 簡易しきい値Enの更新項目名
     * @param value キーに対応する設定値
     */
    public void addUpdateColumn(String columnName, String value) {
        updateColumnMap.put(columnName, value);
    }
}

/*
 * $Log: UpdateSelectKanniThrhldEquipStatDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
