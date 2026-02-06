package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
//CWK2-0042MA 追加開始
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
//CWK2-0042MA 追加終了
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] シリアル制御結果の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/14 CWK2-0055SI3 対応。
 *            2006/5/09 CWK2-0168SI4 対応。
 *            2006/08/08 CWK2-0042MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/2/14 山中 泉 CWK2-0055SI3修正
 * @author 2006/5/09 梅崎 聡 CWK2-0168SI4修正
 * @author 2006/08/08 伊藤 正顕 CWK2-0042MA修正
 */
public final class MACSAirconRemoteCtrlResultSerialCtrlGetDAO
        extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlResultSerialCtrlGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "シリアル制御結果の取得";

//  CWK2-0055SI3 修正
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT = DBUtil.createSelHint("", "MACSAirconRemoteCtrlResultSerialCtrlGetDAO");
    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("USE_NL(A B C D E F G)"
        + " INDEX(A E_REMCONTL_N1) INDEX(B E_MACS_REMCONTL_S_N2) INDEX(C E_MACS_REMCONTL_K_N1)"
        + " INDEX(D  E_UNREMCONTL_P ) INDEX(E E_ERROR_P) INDEX(F E_REQUEST_N6)"
        + "INDEX(G E_ONDOGROUP_P) ", "MACSAirconRemoteCtrlResultSerialCtrlGetDAO");

    // CWK2-0168 SI4 修正開始
//  /**
//   * SQLです。
//   */
//  private static final String SQL
//                      = "SELECT"
//                          + HINT
//                          + " B.A_ZONE_NO AS COLUMN1"
//                          + ",B.A_UNIT_NO AS COLUMN2"
//                          + ",C.A_MACS_SEIGYOK_ID AS COLUMN3"
//                          + ",C.A_TIME AS COLUMN4"
//                          + ",C.A_ERROR_CD AS COLUMN5"
//                          + ",NVL(D.A_SEIGYOFUKAINFO_NM, '？？？？？？？？？？') AS COLUMN6"
//                          + ",NVL(E.A_MESSAGE_NYU, '？？？？？？？？？？') AS COLUMN7"
//                          + " FROM"
//                          + " E_REMCONTL A"
//                          + ",E_MACS_REMCONTL_S B"
//                          + ",E_MACS_REMCONTL_K C"
//                          + ",E_UNREMCONTL D"
//                          + ",E_ERROR E"
//                          + ",E_REQUEST F"
//                          + ",E_ONDOGROUP G"
//                          + " WHERE"
//                          + " A.A_SOTI_ID = ?"
//                          + " AND A.A_CONTL_KBN = ?"
//                          + " AND B.A_ENKSE_ID = A.A_ENKSE_ID"
//                          + " AND C.A_MACS_SEIGYOS_ID = B.A_MACS_SEIGYOS_ID"
//                          + " AND D.A_SEIGYOFUKAINFO_CD(+) = C.A_SEIGYOFUKAINFO_CD"
//                          + " AND E.A_ERROR_CD(+) = C.A_ERROR_CD"
//                          + " AND F.A_SOTI_ID = A.A_SOTI_ID"
//                          + " AND F.A_YOUKYU_SBT = ?"
//                          + " AND G.A_ONDG_ID = F.A_ONDG_ID"
//                          + " AND A.A_JIKKOU_DT > G.A_REC_TIMESTAMP"
//                          + " ORDER BY"
//                          + " COLUMN2"
//                          + ",A.A_JIKKOU_DT DESC";
    /**
     * SQL1です。
     */
    private static final String SQL1
                        = "SELECT"
                            + HINT
                            + " B.A_ZONE_NO AS COLUMN1"
                            + ",B.A_UNIT_NO AS COLUMN2"
                            + ",C.A_MACS_SEIGYOK_ID AS COLUMN3"
                            + ",C.A_TIME AS COLUMN4"
                            + ",C.A_ERROR_CD AS COLUMN5"
                            + ",NVL(D.A_SEIGYOFUKAINFO_NM, '？？？？？？？？？？') AS COLUMN6"
                            + ",NVL(E.A_MESSAGE_NYU, '？？？？？？？？？？') AS COLUMN7"
                            + " FROM"
                            + " E_REMCONTL A"
                            + ",E_MACS_REMCONTL_S B"
                            + ",E_MACS_REMCONTL_K C"
                            + ",E_UNREMCONTL D"
                            + ",E_ERROR E"
                            + ",E_REQUEST F"
                            + ",E_ONDOGROUP G"
                            + " WHERE"
                            + " A.A_SOTI_ID = ?"
                            // CWK2-0042MA 追加開始
                            + " AND A.A_ENKSE_ID <= F.A_ENKSE_ID"
                            // CWK2-0042MA 追加終了                            
                            + " AND A.A_CONTL_KBN = ?"
                            //CWK2-0042MA 修正開始
//                            + " AND B.A_ENKSE_ID = A.A_ENKSE_ID"
                            + " AND B.A_ENKSE_ID = A.A_ENKSE_ID"
                            //CWK2-0042MA 修正終了
                            + " AND C.A_MACS_SEIGYOS_ID = B.A_MACS_SEIGYOS_ID";

    /**
     * SQL2です。
     */
    private static final String SQL2
                        = " AND C.A_TIME > ?";

    /**
     * SQL3です。
     */
    private static final String SQL3
                        = " AND C.A_TIME > G.A_REC_TIMESTAMP";

    /**
     * SQL4です。
     */
    private static final String SQL4
                        //CWK2-0042MA 修正開始
//                        = " AND D.A_SEIGYOFUKAINFO_CD(+) = C.A_SEIGYOFUKAINFO_CD"
//                            + " AND E.A_ERROR_CD(+) = C.A_ERROR_CD"
//                            + " AND F.A_SOTI_ID = A.A_SOTI_ID"
//                            + " AND F.A_YOUKYU_SBT = ?"
//                            + " AND G.A_ONDG_ID = F.A_ONDG_ID"
//                            + " ORDER BY"
//                            + " COLUMN2"
//                            + ",A.A_JIKKOU_DT DESC";

                        = " AND C.A_ERROR_CD(+) = ?"
                            + " AND D.A_SEIGYOFUKAINFO_CD(+) = C.A_SEIGYOFUKAINFO_CD"
                            + " AND E.A_ERROR_CD(+) = C.A_ERROR_CD"
                            + " AND F.A_SOTI_ID = A.A_SOTI_ID"
                            + " AND F.A_YOUKYU_SBT = ?"
                            + " AND G.A_ONDG_ID = F.A_ONDG_ID";
                        //CWK2-0042MA 修正終了
// CWK2-0168 SI4 修正終了

    //CWK2-0042MA 追加開始
    /**
     * SQL5です。
     */
    private static final String SQL5
                        = "SELECT"
                            + HINT
                            + " B.A_ZONE_NO AS COLUMN1"
                            + ",B.A_UNIT_NO AS COLUMN2"
                            + ",C.A_MACS_SEIGYOK_ID AS COLUMN3"
                            + ",C.A_TIME AS COLUMN4"
                            + ",C.A_ERROR_CD AS COLUMN5"
                            + ",null AS COLUMN6"
                            + ",NVL(E.A_MESSAGE_NYU, '？？？？？？？？？？') AS COLUMN7"
                            + " FROM"
                            + " E_REMCONTL A"
                            + ",E_MACS_REMCONTL_S B"
                            + ",E_MACS_REMCONTL_K C"
                            + ",E_ERROR E"
                            + ",E_REQUEST F"
                            + ",E_ONDOGROUP G"
                            + " WHERE"
                            + " A.A_SOTI_ID = ?"
                            + " AND A.A_CONTL_KBN = ?"
                            + " AND B.A_ENKSE_ID = A.A_ENKSE_ID"
                            + " AND C.A_MACS_SEIGYOS_ID = B.A_MACS_SEIGYOS_ID"
                            + " AND C.A_TIME = ("
                            + " SELECT MAX(MRK.A_TIME) "
                            + " FROM"
                            + " E_REMCONTL REM"
                            + ",E_MACS_REMCONTL_S MRS"
                            + ",E_MACS_REMCONTL_K MRK"
                            + ",E_REQUEST REQ"
                            + ",E_ONDOGROUP OND"
                            + " WHERE"
                            + " REM.A_SOTI_ID = ?"
                            + " AND REM.A_CONTL_KBN = ?"
                            + " AND MRS.A_ENKSE_ID = REM.A_ENKSE_ID"
                            + " AND MRK.A_MACS_SEIGYOS_ID = MRS.A_MACS_SEIGYOS_ID"
                            + " AND MRK.A_TIME >= OND.A_REC_TIMESTAMP"
                            + " AND MRK.A_ERROR_CD <> ?"
                            + " AND MRK.A_ERROR_CD <> ?"
                            + " AND REQ.A_SOTI_ID = REM.A_SOTI_ID"
                            + " AND REQ.A_YOUKYU_SBT = ?"
                            + " AND OND.A_ONDG_ID = REQ.A_ONDG_ID"
                            + " )"
                            + " AND C.A_ERROR_CD <> ?"
                            + " AND C.A_ERROR_CD <> ?"
                            + " AND E.A_ERROR_CD(+) = C.A_ERROR_CD"
                            + " AND F.A_SOTI_ID = A.A_SOTI_ID"
                            + " AND F.A_YOUKYU_SBT = ?"
                            + " AND G.A_ONDG_ID = F.A_ONDG_ID";

    /**
     * SQL6です。
     */
    private static final String SQL6
                        = " ORDER BY"
                            + " COLUMN2"
                            + ",COLUMN4 DESC";
    //CWK2-0042MA 追加終了

    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MACSAirconRemoteCtrlResultSerialCtrlGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // SQL
        // CWK2-0168 SI4 修正開始
//      StringBuffer sql = new StringBuffer(SQL);

        MACSAirconRemoteCtrlResultSerialCtrlGetBO paramBO = (MACSAirconRemoteCtrlResultSerialCtrlGetBO) bo;

        StringBuffer sql = new StringBuffer();
        sql.append(SQL1);
        if (paramBO.getBeforeGetTime() != null) {
            sql.append(SQL2);
        } else {
            sql.append(SQL3);
        }
        sql.append(SQL4);
        // CWK2-0168 SI4 修正終了

        //CWK2-0042MA 追加開始
        sql.append(" UNION ");
        sql.append(SQL5);
        sql.append(SQL6);
        //CWK2-0042MA 追加終了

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

        MACSAirconRemoteCtrlResultSerialCtrlGetBO paramBO = (MACSAirconRemoteCtrlResultSerialCtrlGetBO) bo;

        // パラメータインデックス
        int index = 0;
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // 制御区分（シリアルMACS）
        ps.setInt(++index, ContlKbnCdConstants.SERIAL_MACS);
        // CWK2-0168 SI4 追加開始
        // 前回取得日時
        if (paramBO.getBeforeGetTime() != null) {
            ps.setTimestamp(++index, paramBO.getBeforeGetTime());
        }
        //CWK2-0042MA 追加開始
        // エラーコード
        ps.setString(++index, ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE);

        //CWK2-0042MA 追加終了
        // CWK2-0168 SI4 追加終了
        // 要求種別ＣＤ
        ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);
        //CWK2-0042MA 追加開始
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // 制御区分（シリアルMACS）
        ps.setInt(++index, ContlKbnCdConstants.SERIAL_MACS);
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // 制御区分（シリアルMACS）
        ps.setInt(++index, ContlKbnCdConstants.SERIAL_MACS);
        // エラーコード
        ps.setString(++index, ErrorCdConstants.ERROR_CD_UNSET);
        // エラーコード
        ps.setString(++index, ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE);
        // 要求種別ＣＤ
        ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);
        //CWK2-0042MA 追加終了
        // 要求種別ＣＤ
        // エラーコード
        ps.setString(++index, ErrorCdConstants.ERROR_CD_UNSET);
        // エラーコード
        ps.setString(++index, ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE);
        //CWK2-0042MA 追加終了
        // 要求種別ＣＤ
        ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);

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
                MACSAirconRemoteCtrlResultSerialCtrlGetBO resultBO = new MACSAirconRemoteCtrlResultSerialCtrlGetBO();

                // ゾーン番号
                resultBO.setZoneNo(rs.getString("COLUMN1"));
                // MACS空調ユニット番号
                resultBO.setUnitNo(rs.getString("COLUMN2"));
                // MACS空調遠隔制御結果ID
                resultBO.setMacsSeigyokId(rs.getLong("COLUMN3"));
                // 時計情報
                resultBO.setTime(rs.getTimestamp("COLUMN4"));
                // エラーCD
                resultBO.setErrorCd(rs.getString("COLUMN5"));
                // 制御不可情報名称
                resultBO.setSeigyofukainfoNm(rs.getString("COLUMN6"));
                // メッセージ内容
                resultBO.setMessageNyu(rs.getString("COLUMN7"));

                list.add(resultBO);
            }
        }

        return list;
    }
}
/*
 * $Log: MACSAirconRemoteCtrlResultSerialCtrlGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
