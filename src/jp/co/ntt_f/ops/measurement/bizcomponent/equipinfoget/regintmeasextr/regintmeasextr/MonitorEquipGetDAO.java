package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.regintmeasextr.regintmeasextr;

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
 * <p>[詳 細] 監視装置情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/15 CWK2-0267PT 対応。</p>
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
    private static final String HINT = DBUtil.createSelHint("USE_NL(S,SK,SJ,B,SG,F)", "MonitorEquipGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
        + HINT
        +   " S.A_BILL_ID"          // ビルID
        +   ", S.A_FLOOR_CD"        // 設置フロアCD
        +   ", S.A_SOTI_ID"         // 監視装置ID
        +   ", S.A_GOKI"            // 号器
        +   ", S.A_SOT_NM1"         // 監視装置名称(共有）
        +   ", S.A_SOT_NM2"         // 監視装置名称(個別）
        +   ", S.A_SISNKAI_CD"      // 資産管理会社CD
        +   ", S.A_SISNJGSH_CD"     // 資産管理事業所CD
        +   ", S.A_SOTIGN_CD"       // 装置群CD
        +   ", SK.A_SISNKAI_NM"     // 資産管理会社名称
        +   ", SJ.A_SISNJGSH_NM"    // 資産管理事業所名称
        +   ", B.A_BILL_NM"         // ビル名称
        +   ", SG.A_SOTIGN_NM"      // 装置群名称
        +   ", F.A_FLOOR_NM"         // 設置フロア名称
        + " FROM"
        +   " E_SOTI S"            // 監視装置
        +   ", E_SISNKAI SK"       // 資産管理会社
        +   ", E_SISNJGSH SJ"      // 資産管理事業所
        +   ", E_KIKIBILL B"       // ビル
        +   ", E_SOTIGN SG"        // 装置群
        +   ", E_STFOOR F"         // 設置フロア
        + " WHERE"
        +   " S.A_SOTI_ID = ?"
        +   " AND"
        +   " S.A_GENYOU_FLG = ?"
        +   " AND"
        +   " SK.A_SISNKAI_CD(+) = S.A_SISNKAI_CD"
        +   " AND"
        +   " SK.A_GENYOU_FLG(+) = ?"
        +   " AND"
        +   " SJ.A_SISNJGSH_CD(+) = S.A_SISNJGSH_CD"
        +   " AND"
        +   " SJ.A_GENYOU_FLG(+) = ?"
        +   " AND"
        +   " B.A_BILL_ID(+) = S.A_BILL_ID"
        +   " AND"
        +   " B.A_GENYOU_FLG(+) = ?"
        +   " AND"
        +   " SG.A_SOTIGN_CD(+) = S.A_SOTIGN_CD"
        +   " AND"
        +   " F.A_FLOOR_CD(+) = S.A_FLOOR_CD";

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
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        MonitorEquipGetBO equipBO = (MonitorEquipGetBO)bo;

        int i = 1;
        ps.setString(i++, equipBO.getSotiId());
        ps.setInt(i++, equipBO.getGenyouFlg());
        ps.setInt(i++, equipBO.getGenyouFlg());
        ps.setInt(i++, equipBO.getGenyouFlg());
        ps.setInt(i++, equipBO.getGenyouFlg());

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
        // 取得件数は1件のみ
        if (rs.next()) {
            MonitorEquipGetBO record = new MonitorEquipGetBO();
            record.setBillId(rs.getString("A_BILL_ID"));
            record.setFloorCd(rs.getInt("A_FLOOR_CD"));
            record.setSotiId(rs.getString("A_SOTI_ID"));
            record.setGoki(rs.getInt("A_GOKI"));
            record.setSotNm1(rs.getString("A_SOT_NM1"));
            record.setSotNm2(rs.getString("A_SOT_NM2"));
            record.setSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            record.setSisnjgshCd(rs.getInt("A_SISNJGSH_CD"));
            record.setSotignCd(rsWrap.getIntNull("A_SOTIGN_CD"));    // NULL許可項目
            record.setSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            record.setSisnjgshNm(rs.getString("A_SISNJGSH_NM"));
            record.setBillNm(rs.getString("A_BILL_NM"));
            record.setSotignNm(rs.getString("A_SOTIGN_NM"));
            record.setFloorNm(rs.getString("A_FLOOR_NM"));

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
