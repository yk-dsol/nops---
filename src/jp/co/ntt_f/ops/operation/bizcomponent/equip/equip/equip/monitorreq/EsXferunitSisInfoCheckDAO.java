package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置ユニットの資産管理情報有無をチェックするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public class EsXferunitSisInfoCheckDAO extends AbstractSchemaDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsXferunitSisInfoCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置ユニットの資産管理情報有無機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsXferunitSisInfoCheckDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsXferunitSisInfoCheckDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);
        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append    ("UNIT.C_REC_ID    UNIT_C_REC_ID, ");
        bf.append    ("UNIT.C_SETUBI_ID UNIT_C_SETUBI_ID, ");
        bf.append    ("SOTI_H.C_REC_ID  SOTI_H_C_REC_ID, ");
        bf.append    ("SOTI_U.C_REC_ID  SOTI_U_C_REC_ID, ");
        bf.append    ("SOTI_K.C_REC_ID  SOTI_K_C_REC_ID  ");
        bf.append("FROM ");
        bf.append(concatWkSchemaNm("TW_IFUNIT UNIT ") + ", ");
        bf.append ("(SELECT ");
        bf.append        ("UN.C_REC_ID C_REC_ID ");
        bf.append    ("FROM ");
        bf.append        (concatWkSchemaNm("TW_IFUNIT UN ") + ", ");
        bf.append        (concatWkSchemaNm("TW_SOTI_H_KS SH "));
        bf.append   ("WHERE ");
        bf.append        ("UN.C_RE_ID =HEXTORAW(?) AND ");
        bf.append        ("UN.C_SETUBI_ID = SH.C_REC_ID AND ");
        bf.append        ("UN.C_DATA_SAKUSEI_ID = ? AND ");
        bf.append        ("SH.C_DATA_SAKUSEI_ID = ? ) SOTI_H, ");
        bf.append("(SELECT ");
        bf.append        ("UN.C_REC_ID C_REC_ID ");
        bf.append   ("FROM ");
        bf.append        (concatWkSchemaNm("TW_IFUNIT UN ") + ", ");
        bf.append        ("(SELECT ");
        bf.append               ("SU.C_REC_ID ");
        bf.append           ("FROM ");
        bf.append               (concatWkSchemaNm("TW_SOTI_U SU,  "));
        bf.append               (concatWkSchemaNm("TW_SOTI_H_KS SH  "));
        bf.append          ("WHERE ");
        bf.append              ("SU.C_HONKIKI_ID = SH.C_REC_ID AND ");
        bf.append              ("SH.C_DATA_SAKUSEI_ID = ? ) UU ");
        bf.append  ("WHERE ");
        bf.append        ("UN.C_RE_ID =HEXTORAW(?) AND ");
        bf.append        ("UN.C_DATA_SAKUSEI_ID = ? AND ");
        bf.append        ("UN.C_SETUBI_ID = UU.C_REC_ID) SOTI_U, ");
        bf.append("(SELECT ");
        bf.append        ("UN.C_REC_ID C_REC_ID ");
        bf.append   ("FROM ");
        bf.append        (concatWkSchemaNm("TW_IFUNIT UN ") + ", ");
        bf.append        ("(SELECT ");
        bf.append               ("SK.C_REC_ID ");
        bf.append           ("FROM ");
        bf.append               (concatWkSchemaNm("TW_SOTI_K SK,  "));
        bf.append               (concatWkSchemaNm("TW_SOTI_H_KS SH  "));
        bf.append          ("WHERE ");
        bf.append              ("SK.C_HONKIKI_ID = SH.C_REC_ID AND ");
        bf.append              ("SH.C_DATA_SAKUSEI_ID = ? ) KK ");
        bf.append  ("WHERE ");
        bf.append        ("UN.C_RE_ID =HEXTORAW(?) AND ");
        bf.append        ("UN.C_DATA_SAKUSEI_ID = ? AND ");
        bf.append        ("UN.C_SETUBI_ID = KK.C_REC_ID) SOTI_K ");
        bf.append("WHERE ");
        bf.append    ("UNIT.C_REC_ID = SOTI_H.C_REC_ID(+) ");
        bf.append  ("AND ");
        bf.append    ("UNIT.C_REC_ID = SOTI_U.C_REC_ID(+) ");
        bf.append  ("AND ");
        bf.append    ("UNIT.C_REC_ID = SOTI_K.C_REC_ID(+) ");
        bf.append  ("AND ");
        bf.append  ("(SOTI_H.C_REC_ID IS NULL ");
        bf.append  ("AND ");
        bf.append  ("SOTI_U.C_REC_ID IS NULL ");
        bf.append  ("AND ");
        bf.append  ("SOTI_K.C_REC_ID IS NULL) ");
        bf.append  ("AND ");
        bf.append  ("UNIT.C_RE_ID = HEXTORAW(?) ");    // ＲＥＩＤ
        bf.append  ("AND ");
        bf.append  ("UNIT.C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        selectSQL = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 該当の資産管理情報がない場合、空のリストを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList list = new ArrayList();
        int index = 0;
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setString(++index, reqBo.getDataSatblId());    // ＲＥＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());    // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());    // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());    // データ作成要求管理ＩＤ
            pstmt.setString(++index, reqBo.getDataSatblId());    // ＲＥＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());    // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());    // データ作成要求管理ＩＤ
            pstmt.setString(++index, reqBo.getDataSatblId());    // ＲＥＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());    // データ作成要求管理ＩＤ
            pstmt.setString(++index, reqBo.getDataSatblId());    // ＲＥＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());    // データ作成要求管理ＩＤ
            rs = pstmt.executeQuery();

            while (rs.next()) {
                DataSakuseiBO dataSakuseiBO
                    = new DataSakuseiBO(reqBo.getUserId(), reqBo.getDataSakuseiId());
                EsXferunitBO row = new EsXferunitBO(dataSakuseiBO);
                row.setXferunitId(rs.getString("UNIT_C_REC_ID"));
                row.setSetubiId(rs.getString("UNIT_C_SETUBI_ID"));
                list.add(row);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return list;

    }
}


/*
 * $Log: EsXferunitSisInfoCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */