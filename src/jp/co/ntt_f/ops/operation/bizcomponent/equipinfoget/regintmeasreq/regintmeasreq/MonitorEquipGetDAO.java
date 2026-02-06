package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置情報取得クラスです。</p>
 * <p>[詳 細] 監視装置情報を取得するSQLを発行します。SNMP装置またはSNMP装置以外かで、
 *            取得項目と検索条件が異なります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/15 CWK2-0327PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class MonitorEquipGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorEquipGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "監視装置情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
           ("LEADING(S) USE_NL(S,X,SK,SJ,B,SG,F)", "MonitorEquipGetDAO");

    /**
     * SNMP装置の検索かどうかを表すフラグです。
     */
    private boolean isSnmp = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MonitorEquipGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 検索条件には情報転送装置IDまたは監視装置IDが１つ以上設定されているとします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        isSnmp = ((MonitorEquipGetBO)bo).getIsSnmp();

        // 対象の装置数
        int equipCnt = ((MonitorEquipGetBO)bo).getEquipList().size();

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" S.A_BILL_ID");         // ビルID
        sql.append(", S.A_FLOOR_CD");       // 設置フロアCD
        sql.append(", S.A_SOTI_ID");        // 監視装置ID
        sql.append(", S.A_GOKI");           // 号器
        sql.append(", S.A_SOT_NM1");        // 監視装置名称(共有）
        sql.append(", S.A_SOT_NM2");        // 監視装置名称(個別）
        sql.append(", S.A_XFER_ID");        // 情報転送装置ID
        sql.append(", S.A_SISNKAI_CD");     // 資産管理会社CD
        sql.append(", S.A_SISNJGSH_CD");    // 資産管理事業所CD
        sql.append(", S.A_SOTIGN_CD");      // 装置群CD
        sql.append(", SK.A_SISNKAI_NM");    // 資産管理会社名称
        sql.append(", SJ.A_SISNJGSH_NM");   // 資産管理事業所名称
        sql.append(", B.A_BILL_NM");        // ビル名称
        if (!isSnmp) {
            sql.append(", X.A_CENTER_DIV_ID");  // センタ接続装置ID
            sql.append(", X.A_XFERUA_NO");      // 情報転送装置UA
        }
        sql.append(", SG.A_SOTIGN_NM");     // 装置群名称
        sql.append(", F.A_FLOOR_NM");       // 設置フロア名称
        sql.append(" FROM");
        sql.append(" E_SOTI S");            // 監視装置
        sql.append(", E_SISNKAI SK");       // 資産管理会社
        sql.append(", E_SISNJGSH SJ");      // 資産管理事業所
        sql.append(", E_KIKIBILL B");       // ビル
        if (!isSnmp) {
            sql.append(", E_XFER X");           // 情報転送装置
        }
        sql.append(", E_SOTIGN SG");        // 装置群
        sql.append(", E_STFOOR F");         // 設置フロア
        sql.append(" WHERE");
        sql.append(" (");
        for (int i = 1; i <= equipCnt; i++) {
            if (!isSnmp) {
                sql.append(" S.A_XFER_ID = ?");
            } else {
                sql.append(" S.A_SOTI_ID = ?");
            }
            if (i < equipCnt) {
                sql.append(" OR");
            }
        }
        sql.append(" )");
        sql.append(" AND");
        sql.append(" S.A_GENYOU_FLG = ?");
        if (!isSnmp) {
            sql.append(" AND");
            sql.append(" X.A_XFER_ID = S.A_XFER_ID");
            sql.append(" AND");
            sql.append(" X.A_GENYOU_FLG = ?");
        }
        sql.append(" AND");
        sql.append(" SK.A_SISNKAI_CD(+) = S.A_SISNKAI_CD");
        sql.append(" AND");
        sql.append(" SK.A_GENYOU_FLG(+) = ?");
        sql.append(" AND");
        sql.append(" SJ.A_SISNJGSH_CD(+) = S.A_SISNJGSH_CD");
        sql.append(" AND");
        sql.append(" SJ.A_GENYOU_FLG(+) = ?");
        sql.append(" AND");
        sql.append(" B.A_BILL_ID(+) = S.A_BILL_ID");
        sql.append(" AND");
        sql.append(" B.A_GENYOU_FLG(+) = ?");
        sql.append(" AND");
        sql.append(" SG.A_SOTIGN_CD(+) = S.A_SOTIGN_CD");
        sql.append(" AND");
        sql.append(" F.A_FLOOR_CD(+) = S.A_FLOOR_CD");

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

        MonitorEquipGetBO condBO = (MonitorEquipGetBO)bo;

        int index = 1;
        // パラメータを設定
        for (int i = 0; i < condBO.getEquipList().size(); i++) {
             ps.setString(index++, (String)condBO.getEquipList().get(i));
        }
        ps.setInt(index++, condBO.getGenyouFlg());
        if (!isSnmp) {
            // RE装置の場合
            ps.setInt(index++, condBO.getGenyouFlg());
        }
        ps.setInt(index++, condBO.getGenyouFlg());
        ps.setInt(index++, condBO.getGenyouFlg());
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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List list = new ArrayList();

        while (rs.next()) {
            MonitorEquipGetBO record = new MonitorEquipGetBO();
            record.setBillId(rs.getString("A_BILL_ID"));
            record.setFloorCd(rs.getInt("A_FLOOR_CD"));
            record.setSotiId(rs.getString("A_SOTI_ID"));
            record.setGoki(rs.getInt("A_GOKI"));
            record.setSotNm1(rs.getString("A_SOT_NM1"));
            record.setSotNm2(rs.getString("A_SOT_NM2"));
            record.setSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            record.setSisnjgshCd(rs.getInt("A_SISNJGSH_CD"));
            record.setSotignCd(rsWrap.getIntNull("A_SOTIGN_CD"));       // NULL許可項目
            record.setSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            record.setSisnjgshNm(rs.getString("A_SISNJGSH_NM"));
            record.setBillNm(rs.getString("A_BILL_NM"));
            if (!isSnmp) {
                record.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));
                record.setXferuaNo(rs.getInt("A_XFERUA_NO"));
            }
            record.setSotignNm(rs.getString("A_SOTIGN_NM"));
            record.setFloorNm(rs.getString("A_FLOOR_NM"));
            record.setXferId(rs.getString("A_XFER_ID"));

            list.add(record);
        }
        return list;
    }

}

/*
 * $Log: MonitorEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
