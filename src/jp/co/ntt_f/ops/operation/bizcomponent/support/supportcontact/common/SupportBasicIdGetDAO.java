package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本存在チェックデータアクセスオブジェクトです。</p>
 * <p>[詳 細] 対応基本が存在する場合、対応基本ＩＤを返します</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SupportBasicIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本存在チェックDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SupportBasicIdGetDAO");

    /**
     * 対応IDのインデックスを使用したヒント句です。
     */
    private static final String HINT_E_TAIOU1 =
                    DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N5)", "SupportBasicIdGetDAO");

    /**
     * 対応IDのインデックスを使用したヒント句です。
     */
    private static final String HINT_E_TAIOU2 =
                    DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N2)", "SupportBasicIdGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SupportBasicIdGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sql = new StringBuffer();
        SupportBasicIdGetBO original = (SupportBasicIdGetBO)bo;

        sql.append("SELECT ");
        // ヒント区の設定。
        if (original.getTaiouYusendo() == TaiouYusenCdConstants.PRESERVATION) {
            sql.append(HINT_E_TAIOU2);
        } else if (original.getTaiouYusendo() == TaiouYusenCdConstants.GENERAL
                || original.getTaiouYusendo() == TaiouYusenCdConstants.IMPORTANT) {
            if (original.getKeihoSbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                sql.append(HINT_E_TAIOU1);
            } else {
                sql.append(HINT_E_TAIOU2);
            }
        } else {
            // 優先度が設定されていない場合のヒント句を設定する。(念のため)
            sql.append(HINT);
        }
        sql.append(" A_TAIOU_ID")     // 対応基本ID
            .append(" FROM E_TAIOU")
            .append(" WHERE TO_CHAR(A_HATU_DT, 'YYYY/MM/DD') = ?")
            .append(" AND A_TAIOU_JYOUTAI <> ").append(TaiouJyoutaiCdConstants.FIN)
            .append(" AND A_JOHOKBN_CD IN(")
               .append(JohoKbnCdConstants.BL_MONITOR_ON)
               .append(", ")
               .append(JohoKbnCdConstants.EXBIZ_MONITOR_ON)
               .append(")");

        if (original.getTaiouYusendo() == TaiouYusenCdConstants.PRESERVATION) {
            sql.append(" AND A_TAIOU_YUSEN_CD = ").append(TaiouYusenCdConstants.PRESERVATION);
            // 保全の場合は装置を条件にいれる
            sql.append(" AND A_SOTI_ID = ?");
        } else if (original.getTaiouYusendo() == TaiouYusenCdConstants.GENERAL
                || original.getTaiouYusendo() == TaiouYusenCdConstants.IMPORTANT) {
            // 一般、重要の場合はどちらかが設定されているかを条件とする。
            sql.append(" AND A_TAIOU_YUSEN_CD IN (")
                    .append(TaiouYusenCdConstants.GENERAL)
                    .append(", ")
                    .append(TaiouYusenCdConstants.IMPORTANT)
                    .append(")");
            if (original.getKeihoSbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                // 停電情報のみ
                sql.append(" AND A_KEIHOUSBT_CD = ")
                    .append(KeihouSbtCdConstants.POWER_FAILURE);
                // 停電の場合はビルを条件にいれる
                sql.append(" AND A_BILL_ID = ?");
            } else {
                // 警報種別が停電以外
                sql.append(" AND (A_KEIHOUSBT_CD <> ")
                    .append(KeihouSbtCdConstants.POWER_FAILURE)
                    .append(" OR A_KEIHOUSBT_CD IS NULL)");
                // 停電でない存在する場合は装置を条件にいれる
                sql.append(" AND A_SOTI_ID = ?");
            }
        }

        return sql.toString();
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

        SupportBasicIdGetBO original = (SupportBasicIdGetBO)bo;
        int bind = 0;
        // 発生日
        ps.setString(++bind, new SimpleDateFormat("yyyy/MM/dd").format(original.getHatuDt()));

        // ビルＩＤまたは装置ＩＤ
        if (original.getTaiouYusendo() == TaiouYusenCdConstants.PRESERVATION) {
            // 保全の場合は装置を条件にいれる
            ps.setString(++bind, original.getSotiId());
        } else if (original.getTaiouYusendo() == TaiouYusenCdConstants.GENERAL
                || original.getTaiouYusendo() == TaiouYusenCdConstants.IMPORTANT) {
            if (original.getKeihoSbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                // 停電の場合はビルを条件にいれる
                ps.setString(++bind, original.getBillId());
            } else {
                // 停電でない場合は装置を条件にいれる
                ps.setString(++bind, original.getSotiId());
            }
        }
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
        // ラッパーオブジェクトを作成
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        // 検索結果格納リスト
        List result = new ArrayList();
        // 検索結果を取得
        if (rs != null && rsWrap.next()) {
            result.add(new Long(rsWrap.getLongNull("A_TAIOU_ID")));
        }
        return result;
    }
}

/*
 * $Log: SupportBasicIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
