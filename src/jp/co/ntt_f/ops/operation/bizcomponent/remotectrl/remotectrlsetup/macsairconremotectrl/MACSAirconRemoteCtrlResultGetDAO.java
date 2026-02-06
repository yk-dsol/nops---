package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＭＡＣＳ空調遠隔制御結果の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/7 CWK2-0091 SI3 対応。
 *            2006/9/19 CWK2-0174 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/3/7 藤本 薫 CWK2-0091 SI3 SQL改善
 * @author 2006/9/19 瀧宮 善正 CWK2-0174P T2 故障対応
 */
public final class MACSAirconRemoteCtrlResultGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlResultGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御結果の取得";

    // CWK2-0091 SI3 修正開始
    // /**
    //  * ヒント句です。
    //  */
    // private static final String HINT = DBUtil.createSelHint("", "MACSAirconRemoteCtrlResultGetDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        ("ORDERED INDEX(f E_ERROR_P) INDEX(e E_MACS_REMCONTL_K_N1) INDEX(d E_MACS_REMCONTL_S_N2)"
        + " INDEX(c E_ONDOGROUP_P) INDEX(b E_REQUEST_N7) INDEX(a E_REMCONTL_N1) USE_NL(a b c d e f)"
        , "MACSAirconRemoteCtrlResultGetDAO");
    // CWK2-0091 SI3 修正終了

    /**
     * SQLです。
     */
    private static final String SQL
            = "SELECT"
            + HINT
            + " d.A_ZONE_NO AS COLUMN1"
            + ",d.A_UNIT_NO AS COLUMN2"
            + ",e.A_ERROR_CD AS COLUMN3"
            + ",e.A_ONDO_SET AS COLUMN4"
            + ",DECODE(f.A_MESSAGE_NYU , NULL , '？' , f.A_MESSAGE_NYU) AS COLUMN5"
            + " FROM"
            + " E_REMCONTL a"
            + ",E_REQUEST b"
            + ",E_ONDOGROUP c"
            + ",E_MACS_REMCONTL_S d"
            + ",E_MACS_REMCONTL_K e"
            + ",E_ERROR f"
            + " WHERE"
            + " a.A_SOTI_ID = ?"
            + " AND a.A_CONTL_KBN = ?"
            + " AND b.A_SOTI_ID = a.A_SOTI_ID"
            + " AND c.A_ONDG_ID = b.A_ONDG_ID"
            + " AND a.A_JIKKOU_DT > c.A_REC_TIMESTAMP"
            + " AND d.A_ENKSE_ID = a.A_ENKSE_ID"
            + " AND e.A_MACS_SEIGYOS_ID = d.A_MACS_SEIGYOS_ID"
            + " AND e.A_ERROR_CD <> ?"
            + " AND f.A_ERROR_CD(+) = e.A_ERROR_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MACSAirconRemoteCtrlResultGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        MACSAirconRemoteCtrlResultGetBO paramBO = (MACSAirconRemoteCtrlResultGetBO) bo;

        // SQL
        StringBuffer sql = new StringBuffer(SQL);

        // 制御区分
        if (paramBO.getContlKbn() == ContlKbnCdConstants.SERIAL_MACS) {
            // （シリアルＭＡＣＳ）の場合
            sql.append(" AND e.A_ERROR_CD <> ?");
            sql.append(" ORDER BY");
            //CWK2-0174PT2 追加開始
            sql.append(" COLUMN1");
            //CWK2-0174PT2 追加終了
            //CWK2-0174PT2 修正開始
//            sql.append(" COLUMN2");
            sql.append(" ,COLUMN2");
            //CWK2-0174PT2 修正終了
            sql.append(",a.A_JIKKOU_DT DESC");
        } else {
            // 上記以外（温度変更）の場合
            sql.append(" ORDER BY");
            //CWK2-0174PT2 追加開始
            sql.append(" COLUMN1");
            //CWK2-0174PT2 追加終了
            //CWK2-0174PT2 修正開始
//            sql.append(" COLUMN2");
            sql.append(" ,COLUMN2");
            //CWK2-0174PT2 修正終了
            sql.append(",a.A_JIKKOU_DT DESC");
        }

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {

        MACSAirconRemoteCtrlResultGetBO paramBO = (MACSAirconRemoteCtrlResultGetBO) bo;

        // パラメータインデックス
        int index = 0;
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // 制御区分
        ps.setInt(++index, paramBO.getContlKbn());
        // エラーCD（未設定）
        ps.setString(++index, ErrorCdConstants.ERROR_CD_UNSET);
        // エラーCD
        if (paramBO.getContlKbn() == ContlKbnCdConstants.SERIAL_MACS) {
            // 制御区分（シリアルＭＡＣＳ）の場合
            // （シリアル制御不可）
            ps.setString(++index, ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE);
        }

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs)
            throws SQLException {

        List list = new ArrayList();

        // 検索結果
        if (rs != null) {
            while (rs.next()) {
                MACSAirconRemoteCtrlResultGetBO resultBO = new MACSAirconRemoteCtrlResultGetBO();

                // ゾーン番号
                resultBO.setZoneNo(rs.getString("COLUMN1"));
                // MACS空調ユニット番号
                resultBO.setUnitNo(rs.getString("COLUMN2"));
                // エラーCD
                resultBO.setErrorCd(rs.getString("COLUMN3"));
                // 温度設定値
                resultBO.setOndoSet(rs.getString("COLUMN4"));
                // メッセージ内容
                resultBO.setMessageNyu(rs.getString("COLUMN5"));

                list.add(resultBO);
            }
        }

        return list;
    }
}
/*
 * $Log: MACSAirconRemoteCtrlResultGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
