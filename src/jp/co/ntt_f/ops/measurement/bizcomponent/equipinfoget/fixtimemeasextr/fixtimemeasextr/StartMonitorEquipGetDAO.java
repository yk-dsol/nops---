package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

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
 * <p>[概 要] 監視装置情報取得クラスです。</p>
 * <p>[詳 細] 定時計測採取開始処理で対象となる監視装置情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/15 CWK2-0351PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class StartMonitorEquipGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StartMonitorEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(StartMonitorEquipGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "監視装置情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        ("INDEX(X E_XFER_N7) INDEX(F E_STFOOR_P) INDEX(B E_KIKIBILL_N1)", "StartMonitorEquipGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
        + HINT
        +   " T.A_SCHE_EXE"                          // スケジュール実行間隔
        +   ", TS.A_SOTI_ID"                         // 監視装置ID
        +   ", S.A_BILL_ID"                          // ビルID
        +   ", S.A_FLOOR_CD"                         // 設置フロアCD
        +   ", S.A_XFER_ID"                          // 情報転送装置ID
        +   ", S.A_SISNKAI_CD"                       // 資産管理会社CD
        +   ", S.A_KSOUCHI_RID"                      // 監視装置履歴ID
        +   ", S.A_SISNJGHB_CD"                      // 資産管理事業本部CD
        +   ", S.A_SISNJGBU_CD"                      // 資産管理事業部CD
        +   ", S.A_SISNJGSH_CD"                      // 資産管理事業所CD
        +   ", S.A_SOTI_IF_CD"                       // 設備I/F種別
        +   ", F.A_FLOOR_NM"                         // 設置フロア名称
        +   ", B.A_BILL_RID"                         // ビル履歴ID
        +   ", SKB.A_SISNKAI_RID SISNKAI_RID_BILL"   // 資産管理会社履歴ID(ビル)
        +   ", SKS.A_SISNKAI_RID SISNKAI_RID_SOTI"   // 資産管理会社履歴ID(装置)
        +   ", X.A_CENTER_DIV_ID"                    // センタ接続装置ID
        +   ", X.A_XFERUA_NO"                        // 情報転送装置UA
        + " FROM"
        +   " E_TEIIJ_TIME_LINE T"                   // 定時計測スケジュール
        +   ", E_TEIIJ_TIME_LINE_S TS"               // 定時計測スケジュール詳細
        +   ", E_SOTI S"                             // 監視装置
        +   ", E_XFER X"                             // 情報転送装置
        +   ", E_KIKIBILL B"                         // ビル
        +   ", E_SISNKAI SKB"                        // 資産管理会社(ビル)
        +   ", E_SISNKAI SKS"                        // 資産管理会社(装置)
        +   ", E_STFOOR F"                           // 設置フロア
        + " WHERE"
        +   " T.A_TEIJI_SCHE_ID = ?"
        +   " AND"
        +   " TS.A_TEIJI_SCHE_ID = ?"
        +   " AND"
        +   " TS.A_YOKYU_POS_FLG = ?"
        +   " AND"
        +   " S.A_SOTI_ID = TS.A_SOTI_ID"
        +   " AND"
        +   " S.A_GENYOU_FLG = ?"
        +   " AND"
        +   " X.A_XFER_ID(+) = S.A_XFER_ID"
        +   " AND"
        +   " X.A_GENYOU_FLG(+) = ?"
        +   " AND"
        +   " B.A_BILL_ID(+) = S.A_BILL_ID"
        +   " AND"
        +   " B.A_GENYOU_FLG(+) = ?"
        +   " AND"
        +   " SKB.A_SISNKAI_CD(+) = B.A_SISNKAI_CD"
        +   " AND"
        +   " SKB.A_GENYOU_FLG(+) = ?"
        +   " AND"
        +   " SKS.A_SISNKAI_CD(+) = S.A_SISNKAI_CD"
        +   " AND"
        +   " SKS.A_GENYOU_FLG(+) = ?"
        +   " AND"
        +   " F.A_FLOOR_CD(+) = S.A_FLOOR_CD"
        +   " ORDER BY X.A_CENTER_DIV_ID, S.A_XFER_ID"; // センタ接続ID、情報転送装置ID

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public StartMonitorEquipGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 電文送信処理で、センタ接続装置、情報転送装置ごとに処理を行うため、
     *            センタ接続装置、情報転送装置の順でソートします。</p>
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

        // 監視装置情報
        StartMonitorEquipGetBO condBO = (StartMonitorEquipGetBO)bo;

        int index = 1;
        ps.setLong(index++, condBO.getTeijiScheId());
        ps.setLong(index++, condBO.getTeijiScheId());
        ps.setInt(index++, condBO.getYokyuPosFlg());
        ps.setInt(index++, condBO.getGenyouFlg());
        ps.setInt(index++, condBO.getGenyouFlg());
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

        List list = new ArrayList();

        while (rs.next()) {
            StartMonitorEquipGetBO record = new StartMonitorEquipGetBO();
            record.setScheExe(rs.getInt("A_SCHE_EXE"));
            record.setSotiId(rs.getString("A_SOTI_ID"));
            record.setBillId(rs.getString("A_BILL_ID"));
            record.setFloorCd(rs.getInt("A_FLOOR_CD"));
            record.setXferId(rs.getString("A_XFER_ID"));
            record.setSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            record.setKsouchiRid(rs.getLong("A_KSOUCHI_RID"));
            record.setSisnjghbCd(rs.getInt("A_SISNJGHB_CD"));
            record.setSisnjgbuCd(rs.getInt("A_SISNJGBU_CD"));
            record.setSisnjgshCd(rs.getInt("A_SISNJGSH_CD"));
            record.setSotiIfCd(rs.getInt("A_SOTI_IF_CD"));
            record.setFloorNm(rs.getString("A_FLOOR_NM"));
            record.setBillRid(rs.getLong("A_BILL_RID"));
            record.setSisnkaiRidBill(rs.getLong("SISNKAI_RID_BILL"));
            record.setSisnkaiRidSoti(rs.getLong("SISNKAI_RID_SOTI"));
            record.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));
            record.setXferuaNo(rs.getInt("A_XFERUA_NO"));

            list.add(record);
        }
        return list;
    }

}

/*
 * $Log: StartMonitorEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
