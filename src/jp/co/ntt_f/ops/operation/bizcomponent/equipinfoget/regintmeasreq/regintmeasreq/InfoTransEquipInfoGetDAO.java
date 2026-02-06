package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置情報取得クラスです。</p>
 * <p>[詳 細] 情報転送装置情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/09 CWK2-0114PT 対応。
 *            2005/12/15 CWK2-0326PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class InfoTransEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InfoTransEquipInfoGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "情報転送装置情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("USE_NL(C) INDEX(C E_XFER_N7)", "InfoTransEquipInfoGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public InfoTransEquipInfoGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 情報転送装置情報として、ビル跨りの有無も取得します。</p>
     * <p>[備 考] センタ接続装置ID、情報転送装置IDの順でソートします。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        int equipCnt = ((InfoTransEquipInfoGetBO)bo).getXferList().size();

        StringBuffer sql = new StringBuffer();

        // ビル跨りがある情報転送装置情報を取得
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" C.A_CENTER_DIV_ID");       // センタ接続装置ID
        sql.append(", C.A_XFERUA_NO");          // 情報転送装置UA
        sql.append(", C.A_XFER_ID");            // 情報転送装置ID
        sql.append(", '" + InfoTransEquipInfoGetBO.UMFLG_ON + "' UMFLG");  // ビル跨り有無フラグ
        sql.append(" FROM");
        sql.append(" E_XFER C");
        sql.append(", (SELECT /*+ INDEX(B E_SOTI_N14) */");
        sql.append(" DISTINCT");
        sql.append(" B.A_XFER_ID");
        sql.append(" FROM");
        sql.append(" (SELECT /*+ INDEX(E_SOTI E_SOTI_N2) */");
        sql.append(" A_XFER_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI");
        sql.append(" WHERE");
        sql.append(" A_BILL_ID = ?");
        sql.append(" AND A_GENYOU_FLG = ?) A");
        sql.append(", E_SOTI B");
        sql.append(" WHERE");
        sql.append(" A.A_XFER_ID = B.A_XFER_ID");
        sql.append(" AND B.A_BILL_ID <> ?");
        sql.append(" AND B.A_GENYOU_FLG = ?) DD");
        sql.append(" WHERE");
        sql.append(" C.A_GENYOU_FLG = ?");
        sql.append(" AND C.A_XFER_ID = DD.A_XFER_ID");

        sql.append(" UNION ALL");

        // ビル跨りがない情報転送装置情報を取得
        sql.append(" SELECT");
        sql.append(" D.A_CENTER_DIV_ID");         // センタ接続装置ID
        sql.append(", D.A_XFERUA_NO");            // 情報転送装置UA
        sql.append(", D.A_XFER_ID");              // 情報転送装置ID
        sql.append(", D.UMFLG");                  // ビル跨り有無フラグ
        sql.append(" FROM");
        sql.append(" (SELECT /*+ INDEX(E_XFER E_XFER_N7) */");
        sql.append(" A_CENTER_DIV_ID");         // センタ接続装置ID
        sql.append(", A_XFERUA_NO");            // 情報転送装置UA
        sql.append(", A_XFER_ID");              // 情報転送装置ID
        sql.append(", '" + InfoTransEquipInfoGetBO.UMFLG_OFF + "' UMFLG");  // ビル跨り有無フラグ
        sql.append(" FROM");
        sql.append(" E_XFER");
        sql.append(" WHERE");
        sql.append(" A_GENYOU_FLG = ?");
        sql.append(" AND");
        sql.append(" (");
        for (int i = 1; i <= equipCnt; i++) {
            sql.append(" A_XFER_ID = ?");
            if (i < equipCnt) {
                sql.append(" OR");
            }
        }
        sql.append(")");
        sql.append(") D");
        sql.append(" WHERE");
        sql.append(" NOT EXISTS (SELECT /*+ INDEX(B E_SOTI_N14) */");
        sql.append(" 'X'");
        sql.append(" FROM");
        sql.append(" (SELECT /*+ INDEX(E_SOTI E_SOTI_N2) */");
        sql.append(" A_XFER_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI");
        sql.append(" WHERE");
        sql.append(" A_BILL_ID = ?");
        sql.append(" AND A_GENYOU_FLG = ?) A");
        sql.append(", E_SOTI B");
        sql.append(" WHERE");
        sql.append(" A.A_XFER_ID = B.A_XFER_ID");
        sql.append(" AND B.A_BILL_ID <> ?");
        sql.append(" AND B.A_GENYOU_FLG = ?");
        sql.append(" AND D.A_XFER_ID = B.A_XFER_ID)");
        sql.append(" ORDER BY A_CENTER_DIV_ID, A_XFER_ID");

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

        InfoTransEquipInfoGetBO condBO = (InfoTransEquipInfoGetBO)bo;

        int index = 1;
        // ビル跨りありの検索条件
        ps.setString(index++, condBO.getBillId());
        ps.setInt(index++, condBO.getGenyouFlg());
        ps.setString(index++, condBO.getBillId());
        ps.setInt(index++, condBO.getGenyouFlg());
        ps.setInt(index++, condBO.getGenyouFlg());
        // ビル跨りなしの検索条件
        ps.setInt(index++, condBO.getGenyouFlg());
        for (int i = 0; i < condBO.getXferList().size(); i++) {
             ps.setString(index++, (String)condBO.getXferList().get(i));
        }
        ps.setString(index++, condBO.getBillId());
        ps.setInt(index++, condBO.getGenyouFlg());
        ps.setString(index++, condBO.getBillId());
        ps.setInt(index++, condBO.getGenyouFlg());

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
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        while (rs.next()) {
            InfoTransEquipInfoGetBO record = new InfoTransEquipInfoGetBO();
            record.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));
            record.setXferuaNo(rs.getInt("A_XFERUA_NO"));
            record.setXferId(rs.getString("A_XFER_ID"));
            record.setUmFlg(rs.getInt("UMFLG"));
            list.add(record);
        }
        return list;
    }

}

/*
 * $Log: InfoTransEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
