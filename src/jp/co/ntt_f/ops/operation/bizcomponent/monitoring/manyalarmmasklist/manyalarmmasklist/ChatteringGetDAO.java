package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.manyalarmmasklist.manyalarmmasklist;
//CW22-7001SI 削除行
//import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 多発警報設定取得永続化クラスです。</p>
 * <p>[詳 細] 多発警報設定取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2007/04/23 CW22-7001SI 変更。
 *            2017/01/10 故障票2505 対応。</p>
 * <p>Copyright(c) 2005, 2016 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2007/04/23 方 頴慧 CW22-7001SI 変更
 * @author 2017/01/10 李 恵真 故障票2505 対応
 */
public final class ChatteringGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChatteringGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報設定処理";

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "ChatteringGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        //故障票2505 修正開始
        //"SELECT "
        //+ HINT
        //+ " TO_CHAR(A_CHATT_SET_MDT, 'MM/DD HH24:MI') A_CHATT_SET_MDT_STR_1" // 設定日時
        //+ ", A_KEIHOU_CD" // 警報内容ＣＤ
        //+ ", A_KEIHOUSBT_CD" // 警報種別ＣＤ
        //+ ", A_KEIHO_SIBT_CD" // 警報識別ＣＤ
        //+ ", A_KEIHO_SIST_CD" // 警報識別詳細ＣＤ
        //+ ", RTRIM(A_SOTI_ID) A_SOTI_ID" // 監視装置ＩＤ
        //+ ", NVL(A_SETTEI_COMP_NM, '"
        //+ PaddingCharConstants.DOUBLE_HYPHEN
        //+ "') A_SETTEI_COMP_NM" // 設定者会社名称
        //+ ", NVL(A_SETTEI_BUMN_NM, '"
        //+ PaddingCharConstants.DOUBLE_HYPHEN
        //+ "') A_SETTEI_BUMN_NM" // 設定者部署名称
        //+ ", NVL(A_SETTEI_NM, '"
        //+ PaddingCharConstants.DOUBLE_HYPHEN
        //+ "') A_SETTEI_NM" // 設定者名称
        //+ ", TO_CHAR(A_CHATT_SET_MDT, 'YYYY/MM/DD HH24:MI:SS') A_CHATT_SET_MDT_STR_2" // 設定日時
        //+ ", A_GEN_ID" // 発生警報ＩＤ
        //+ ", A_CHATT_SET_MDT " // 対応履歴追加処理用設定日時
        //+ " FROM E_CHATTERING" // FROM句 エンティティ名：多発警報設定 En
        //+ " WHERE A_TERM_ID = ?" // WHERE句 端末管理ＩＤ
        //+ " ORDER BY A_CHATT_SET_MDT"; // 設定日時
        "SELECT "
        + HINT
        + " TO_CHAR(CHAT.A_CHATT_SET_MDT, 'MM/DD HH24:MI') A_CHATT_SET_MDT_STR_1" // 設定日時
        + ", CHAT.A_KEIHOU_CD" // 警報内容ＣＤ
        + ", CHAT.A_KEIHOUSBT_CD" // 警報種別ＣＤ
        + ", CHAT.A_KEIHO_SIBT_CD" // 警報識別ＣＤ
        + ", CHAT.A_KEIHO_SIST_CD" // 警報識別詳細ＣＤ
        + ", RTRIM(CHAT.A_SOTI_ID) A_SOTI_ID" // 監視装置ＩＤ
        + ", NVL(CHAT.A_SETTEI_COMP_NM, '"
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "') A_SETTEI_COMP_NM" // 設定者会社名称
        + ", NVL(CHAT.A_SETTEI_BUMN_NM, '"
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "') A_SETTEI_BUMN_NM" // 設定者部署名称
        + ", NVL(CHAT.A_SETTEI_NM, '"
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "') A_SETTEI_NM" // 設定者名称
        + ", TO_CHAR(CHAT.A_CHATT_SET_MDT, 'YYYY/MM/DD HH24:MI:SS') A_CHATT_SET_MDT_STR_2" // 設定日時
        + ", CHAT.A_GEN_ID" // 発生警報ＩＤ
        + ", CHAT.A_CHATT_SET_MDT" // 対応履歴追加処理用設定日時
        + ", TO_CHAR(KEIHOR.A_KHAFU_DT, 'YYYY/MM/DD HH24:MI:SS') CHAR_A_KHAFU_DT" // 警報履歴Enの警報発生・復旧日時
        + " FROM "
        + " E_CHATTERING CHAT," // 多発警報設定 En
        + " E_KEIHOR KEIHOR " // 警報履歴 En
        + " WHERE CHAT.A_TERM_ID = ?" // WHERE句 端末管理ＩＤ
        + " AND CHAT.A_GEN_ID = KEIHOR.A_KEIHO_ID" // 警報ＩＤ
        + " ORDER BY CHAT.A_CHATT_SET_MDT"; // 設定日時
        //故障票2505 修正終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ChatteringGetDAO(String userId) {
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
        return SELECT_SQL;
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

        InfoSrchChatteringBO paramBO = (InfoSrchChatteringBO) bo;
        int index = 0;

        // 端末ＩＤ
        ps.setString(++index, paramBO.getTermId());
        opcSbtCd = paramBO.getOpcSbtCd();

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

        ArrayList lst = new ArrayList();
        while (rs.next()) {

            ManyAlarmMaskListBO record = new ManyAlarmMaskListBO();

            // 設定日時
            record.setChattSetMdt(rs.getString("A_CHATT_SET_MDT_STR_1"));
            // 警報内容ＣＤ
            record.setKeihouCd(rs.getInt("A_KEIHOU_CD"));
            // 警報種別ＣＤ
            record.setKeihousbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            // 警報識別ＣＤ
            record.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            // 警報識別詳細ＣＤ
            record.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
            // 監視装置ＩＤ
            record.setSotiId(rs.getString("A_SOTI_ID"));
            // 設定者会社名称
            record.setSetteiCompNm(rs.getString("A_SETTEI_COMP_NM"));
            // 設定者部署名称
            record.setSetteiBumnNm(rs.getString("A_SETTEI_BUMN_NM"));
            // 設定者名称
            record.setSetteiNm(rs.getString("A_SETTEI_NM"));
            // 設定日時
            record.setChattSetMdtCancel(rs.getString("A_CHATT_SET_MDT_STR_2"));
            //CW22-7001SI 修正開始
            // 発生警報ＩＤ
            //record.setGenId(new BigDecimal(rs.getLong("A_GEN_ID")).toString());
            record.setGenId(String.valueOf(rs.getLong("A_GEN_ID")));
            //CW22-7001SI 修正終了
            // 対応履歴追加処理用設定日時
            record.setChattSetMdtInfo(rs.getTimestamp("A_CHATT_SET_MDT"));
            // 東西ＯＰＣ識別ＣＤ
            record.setOpcSbtCd(opcSbtCd);
            //故障票2505 追加行
            // 警報履歴Enの警報発生・復旧日時
            record.setKhafuDt(rs.getString("CHAR_A_KHAFU_DT"));

            lst.add(record);
        }

        return lst;
    }
}

/*
 * $Log: ChatteringGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
