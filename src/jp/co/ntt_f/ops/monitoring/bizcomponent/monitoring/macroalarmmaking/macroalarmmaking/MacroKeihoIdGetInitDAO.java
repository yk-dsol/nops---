package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HzDnMacroFlgConstants;
import jp.co.ntt_f.ops.common.constants.KnDnMacroFlgConstants;
import jp.co.ntt_f.ops.common.constants.KnUpMacroFlgConstants;
import jp.co.ntt_f.ops.common.constants.MacroFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikikhKbnConstants;
import jp.co.ntt_f.ops.common.constants.Tm1MacroFlgConstants;
import jp.co.ntt_f.ops.common.constants.Tm2MacroFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報ＩＤ取得(時間しきい値逸脱初期情報取得)処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/15 CWK2-0108 FC 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/15 鈴木 加奈 初版
 */
final class MacroKeihoIdGetInitDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroKeihoIdGetInitDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報ＩＤ取得(時間しきい値逸脱初期情報取得)処理";

    /**
     * 時間しきい値１対象を表す時間しきい値１対象フラグです。
     */
    public static final int TM1_FLAG_ON = 1;

    /**
     * 時間しきい値２対象を表す時間しきい値２対象フラグです。
     */
    public static final int TM2_FLAG_ON = 1;

    /**
     * 監視上限しきい値対象を表す監視上限しきい値対象フラグです。
     */
    public static final int KN_UP_FLAG_ON = 1;

    /**
     * 監視下限しきい値対象を表す監視下限しきい値対象フラグです。
     */
    public static final int KN_DN_FLAG_ON = 1;

    /**
     * 保全上限しきい値対象を表す保全上限しきい値対象フラグです。
     */
    public static final int HZ_UP_FLAG_ON = 1;

    /**
     * 保全下限しきい値対象を表す保全下限しきい値対象フラグです。
     */
    public static final int HZ_DN_FLAG_ON = 1;

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MacroKeihoIdGetInitDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        "SELECT " + HINT
        + " KEIHJ.A_MACRO_KEIHC_ID AS A_MACRO_KEIHC_ID,"
        + " KEIHJ.A_MACRO_KEIHO_ID AS A_MACRO_KEIHO_ID,"
        + " KEIHJ.A_SOTI_ID AS A_SOTI_ID,"
        + " KEIHJ.A_KEIHOU_CD AS A_KEIHOU_CD,"
        + " KEIHJ.A_KEIHOUSBT_CD AS A_KEIHOUSBT_CD,"
        + " KEIHJ.A_SIKIKH_KBN AS A_SIKIKH_KBN"
        + " FROM E_MACRO_KEIHJ KEIHJ,"
        + "      E_CHIKI CHIKI"
        + " WHERE KEIHJ.A_SOTI_ID = CHIKI.A_SOTI_ID"
        + " AND KEIHJ.A_KEIHOU_CD = CHIKI.A_KEIHOU_CD"
        + " AND KEIHJ.A_SIKIKH_KBN = " + SikikhKbnConstants.GROUND
        + " AND CHIKI.A_XFER_ID = ?"
        + " AND CHIKI.A_MACRO_FLG = " + MacroFlgConstants.FLAG_ON
        + " UNION"
        + " SELECT"
        + " KEIHJ.A_MACRO_KEIHC_ID,"
        + " KEIHJ.A_MACRO_KEIHO_ID,"
        + " KEIHJ.A_SOTI_ID,"
        + " KEIHJ.A_KEIHOU_CD,"
        + " KEIHJ.A_KEIHOUSBT_CD,"
        + " KEIHJ.A_SIKIKH_KBN"
        + " FROM E_MACRO_KEIHJ KEIHJ,"
        + "      E_CHIKI CHIKI"
        + " WHERE KEIHJ.A_SOTI_ID = CHIKI.A_SOTI_ID"
        + " AND KEIHJ.A_KEIHOU_CD = CHIKI.A_KEIHOU_CD"
        + " AND KEIHJ.A_SIKIKH_KBN = " + SikikhKbnConstants.TIME_THRHID1
        + " AND CHIKI.A_XFER_ID = ?"
        + " AND CHIKI.A_TM1_FLG = " + TM1_FLAG_ON
        + " AND CHIKI.A_TM1_MACRO_FLG = " + Tm1MacroFlgConstants.FLAG_ON
        + " UNION"
        + " SELECT"
        + " KEIHJ.A_MACRO_KEIHC_ID,"
        + " KEIHJ.A_MACRO_KEIHO_ID,"
        + " KEIHJ.A_SOTI_ID,"
        + " KEIHJ.A_KEIHOU_CD,"
        + " KEIHJ.A_KEIHOUSBT_CD,"
        + " KEIHJ.A_SIKIKH_KBN"
        + " FROM E_MACRO_KEIHJ KEIHJ,"
        + "      E_CHIKI CHIKI"
        + " WHERE KEIHJ.A_SOTI_ID = CHIKI.A_SOTI_ID"
        + " AND KEIHJ.A_KEIHOU_CD = CHIKI.A_KEIHOU_CD"
        + " AND KEIHJ.A_SIKIKH_KBN = " + SikikhKbnConstants.TIME_THRHID2
        + " AND CHIKI.A_XFER_ID = ?"
        + " AND CHIKI.A_TM2_FLG = " + TM2_FLAG_ON
        + " AND CHIKI.A_TM2_MACRO_FLG = " + Tm2MacroFlgConstants.FLAG_ON
        + " UNION"
        + " SELECT"
        + " KEIHJ.A_MACRO_KEIHC_ID,"
        + " KEIHJ.A_MACRO_KEIHO_ID,"
        + " KEIHJ.A_SOTI_ID,"
        + " KEIHJ.A_KEIHOU_CD,"
        + " KEIHJ.A_KEIHOUSBT_CD,"
        + " KEIHJ.A_SIKIKH_KBN"
        + " FROM E_MACRO_KEIHJ KEIHJ,"
        + "      E_KEISOKU KEISOKU"
        + " WHERE KEIHJ.A_SOTI_ID = KEISOKU.A_SOTI_ID"
        + " AND KEIHJ.A_KEIHOU_CD = KEISOKU.A_KEISOKU_CD"
        + " AND KEIHJ.A_SIKIKH_KBN = " + SikikhKbnConstants.MONITOR_MAX
        + " AND KEISOKU.A_XFER_ID = ?"
        + " AND KEISOKU.A_KN_UP_FLG = " + KN_UP_FLAG_ON
        + " AND KEISOKU.A_KN_UP_MACRO_FLG = " + KnUpMacroFlgConstants.FLAG_ON
        + " UNION"
        + " SELECT"
        + " KEIHJ.A_MACRO_KEIHC_ID,"
        + " KEIHJ.A_MACRO_KEIHO_ID,"
        + " KEIHJ.A_SOTI_ID,"
        + " KEIHJ.A_KEIHOU_CD,"
        + " KEIHJ.A_KEIHOUSBT_CD,"
        + " KEIHJ.A_SIKIKH_KBN"
        + " FROM E_MACRO_KEIHJ KEIHJ,"
        + "      E_KEISOKU KEISOKU"
        + " WHERE KEIHJ.A_SOTI_ID = KEISOKU.A_SOTI_ID"
        + " AND KEIHJ.A_KEIHOU_CD = KEISOKU.A_KEISOKU_CD"
        + " AND KEIHJ.A_SIKIKH_KBN = " + SikikhKbnConstants.MONITOR_MIN
        + " AND KEISOKU.A_XFER_ID = ?"
        + " AND KEISOKU.A_KN_DN_FLG = " + KN_DN_FLAG_ON
        + " AND KEISOKU.A_KN_DN_MACRO_FLG = " + KnDnMacroFlgConstants.FLAG_ON
        + " UNION"
        + " SELECT"
        + " KEIHJ.A_MACRO_KEIHC_ID,"
        + " KEIHJ.A_MACRO_KEIHO_ID,"
        + " KEIHJ.A_SOTI_ID,"
        + " KEIHJ.A_KEIHOU_CD,"
        + " KEIHJ.A_KEIHOUSBT_CD,"
        + " KEIHJ.A_SIKIKH_KBN"
        + " FROM E_MACRO_KEIHJ KEIHJ,"
        + "      E_KEISOKU KEISOKU"
        + " WHERE KEIHJ.A_SOTI_ID = KEISOKU.A_SOTI_ID"
        + " AND KEIHJ.A_KEIHOU_CD = KEISOKU.A_KEISOKU_CD"
        + " AND KEIHJ.A_SIKIKH_KBN = " + SikikhKbnConstants.MAINTENANCE_MAX
        + " AND KEISOKU.A_XFER_ID = ?"
        + " AND KEISOKU.A_HZ_UP_FLG = " + HZ_UP_FLAG_ON
        + " AND KEISOKU.A_HZ_UP_MACRO_FLG = " + HzDnMacroFlgConstants.FLAG_ON
        + " UNION"
        + " SELECT"
        + " KEIHJ.A_MACRO_KEIHC_ID,"
        + " KEIHJ.A_MACRO_KEIHO_ID,"
        + " KEIHJ.A_SOTI_ID,"
        + " KEIHJ.A_KEIHOU_CD,"
        + " KEIHJ.A_KEIHOUSBT_CD,"
        + " KEIHJ.A_SIKIKH_KBN"
        + " FROM E_MACRO_KEIHJ KEIHJ,"
        + "      E_KEISOKU KEISOKU"
        + " WHERE KEIHJ.A_SOTI_ID = KEISOKU.A_SOTI_ID"
        + " AND KEIHJ.A_KEIHOU_CD = KEISOKU.A_KEISOKU_CD"
        + " AND KEIHJ.A_SIKIKH_KBN = " + SikikhKbnConstants.MAINTENANCE_MIN
        + " AND KEISOKU.A_XFER_ID = ?"
        + " AND KEISOKU.A_HZ_DN_FLG = " + HZ_DN_FLAG_ON
        + " AND KEISOKU.A_HZ_DN_MACRO_FLG = " + HzDnMacroFlgConstants.FLAG_ON
        + " UNION"
        + " SELECT"
        + " KEIHJ.A_MACRO_KEIHC_ID,"
        + " KEIHJ.A_MACRO_KEIHO_ID,"
        + " KEIHJ.A_SOTI_ID,"
        + " KEIHJ.A_KEIHOU_CD,"
        + " KEIHJ.A_KEIHOUSBT_CD,"
        + " KEIHJ.A_SIKIKH_KBN"
        + " FROM E_MACRO_KEIHJ KEIHJ"
        + " WHERE KEIHJ.A_MACRO_KEIHO_ID IN ("
        +       " SELECT KEIHO.A_MACRO_KEIHO_ID"
        +       " FROM E_MACRO_KEIHO KEIHO,"
        +       "      E_SOTI SOTI"
        +       " WHERE KEIHO.A_SOTI_ID = SOTI.A_SOTI_ID"
        +       " AND SOTI.A_XFER_ID = ?"
        +       " AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MacroKeihoIdGetInitDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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
    protected PreparedStatement setParameter(
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        PreparedStatementWrap psw = new PreparedStatementWrap(ps);
        MacroKeihjBO selectBo = (MacroKeihjBO)bo;

        int index = 0;
        psw.setString(++index, selectBo.getXferId());   // 情報転送装置ＩＤ
        psw.setString(++index, selectBo.getXferId());   // 情報転送装置ＩＤ
        psw.setString(++index, selectBo.getXferId());   // 情報転送装置ＩＤ
        psw.setString(++index, selectBo.getXferId());   // 情報転送装置ＩＤ
        psw.setString(++index, selectBo.getXferId());   // 情報転送装置ＩＤ
        psw.setString(++index, selectBo.getXferId());   // 情報転送装置ＩＤ
        psw.setString(++index, selectBo.getXferId());   // 情報転送装置ＩＤ
        psw.setString(++index, selectBo.getXferId());   // 情報転送装置ＩＤ

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            MacroKeihjBO row = new MacroKeihjBO();

            row.setMacroKeihcId(rsW.getString("A_MACRO_KEIHC_ID"));
            row.setMacroKeihoId(rsW.getString("A_MACRO_KEIHO_ID"));
            row.setSotiId(rsW.getString("A_SOTI_ID"));
            row.setKeihouCd(rsW.getIntNull("A_KEIHOU_CD"));
            row.setKeihousbtCd(rsW.getIntNull("A_KEIHOUSBT_CD"));
            row.setSikikhKbn(rsW.getInt("A_SIKIKH_KBN"));

            lst.add(row);
        }

        return lst;
    }

}

/*
 * $Log: MacroKeihoIdGetInitDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
