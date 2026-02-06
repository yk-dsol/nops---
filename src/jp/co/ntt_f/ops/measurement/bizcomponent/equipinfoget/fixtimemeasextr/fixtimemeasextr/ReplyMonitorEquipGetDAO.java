package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置情報取得クラスです。</p>
 * <p>[詳 細] 定時計測採取応答処理で対象となる監視装置情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/28 CWK2-0130PT 対応。
 *            2006/4/14 CWK2-0010 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/4/14 野崎 啓史 CWK2-0010 SP 機能改善
 */
final class ReplyMonitorEquipGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReplyMonitorEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ReplyMonitorEquipGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "監視装置情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ReplyMonitorEquipGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ReplyMonitorEquipGetDAO(String userId) {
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

        ReplyMonitorEquipGetBO condBO = (ReplyMonitorEquipGetBO)bo;

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" S.A_BILL_ID");                         // ビルID
        sql.append(", S.A_SOTI_ID");                        // 監視装置ID
        sql.append(", S.A_FLOOR_CD");                         // 設置フロアCD
        sql.append(", S.A_SISNKAI_CD");                       // 資産管理会社ＣＤ
        sql.append(", S.A_KSOUCHI_RID");                     // 監視装置履歴ID
        sql.append(", S.A_SISNJGHB_CD");                     // 資産管理事業本部CD
        sql.append(", S.A_SISNJGBU_CD");                     // 資産管理事業部CD
        sql.append(", S.A_SISNJGSH_CD");                     // 資産管理事業所CD
        sql.append(", F.A_FLOOR_NM");                        // 設置フロア名称
        sql.append(", B.A_BILL_RID");                        // ビル履歴ID
        sql.append(", SKB.A_SISNKAI_RID SISNKAI_RID_BILL");  // 資産管理会社履歴ID(ビル)
        sql.append(", SKS.A_SISNKAI_RID SISNKAI_RID_SOTI");  // 資産管理会社履歴ID(装置)
        sql.append(", X.A_CENTER_DIV_ID");                   // センタ接続装置ID
        sql.append(", X.A_XFER_ID");                         // 情報転送装置ID
        sql.append(", X.A_XFERUA_NO");                       // 情報転送装置UA
        sql.append(", TS.A_TEIJI_SCHE_ID");                  // 定時計測スケジュールID
        sql.append(" FROM");
        if (condBO.getTeijiYoukyuId() != NullValueConstants.LONG_NULL) {
            // 定時計測採取情報の場合
            sql.append(" E_TEIIJ_REQ TR");                   // 定時計測要求管理
            sql.append(",");
        }
        sql.append(" E_TEIIJ_TIME_LINE_S TS");               // 定時計測スケジュール詳細
        sql.append(", E_TEIIJ_TIME_LINE T");                 // 定時計測スケジュール
        sql.append(", E_SOTI S");                            // 監視装置
        sql.append(", E_XFER X");                            // 情報転送装置
        sql.append(", E_KIKIBILL B");                        // ビル
        sql.append(", E_SISNKAI SKB");                       // 資産管理会社(ビル)
        sql.append(", E_SISNKAI SKS");                       // 資産管理会社(装置)
        sql.append(", E_STFOOR F");                          // 設置フロア
        sql.append(" WHERE");
        if (condBO.getTeijiYoukyuId() != NullValueConstants.LONG_NULL) {
            sql.append(" TR.A_TEIJI_YOUKYU_ID = ?");
            sql.append(" AND");
            sql.append(" TS.A_TEIJI_SCHE_ID = TR.A_TEIJI_SCHE_ID");
            sql.append(" AND");
        }
        sql.append(" TS.A_SOTI_ID = ?");
        sql.append(" AND");
        sql.append(" TS.A_YOKYU_POS_FLG = ?");
        sql.append(" AND");
        sql.append(" T.A_TEIJI_SCHE_ID = TS.A_TEIJI_SCHE_ID");
        // CWK2-0010 SP 追加開始
        if (condBO.getTeijiYoukyuId() == NullValueConstants.LONG_NULL) {
            // SNMP定時計測採取情報の場合
            sql.append(" AND");
            sql.append(" T.A_STATUS = ").append(StatusFlgConstants.MID);
        }
        // CWK2-0010 SP 追加終了
        sql.append(" AND");
        sql.append(" S.A_SOTI_ID = TS.A_SOTI_ID");
        sql.append(" AND");
        sql.append(" S.A_BILL_ID = T.A_BILL_ID");
        sql.append(" AND");
        sql.append(" S.A_GENYOU_FLG = ?");
        sql.append(" AND");
        sql.append(" X.A_XFER_ID(+) = S.A_XFER_ID");
        sql.append(" AND");
        sql.append(" X.A_GENYOU_FLG(+) = ?");
        sql.append(" AND");
        sql.append(" B.A_BILL_ID(+) = S.A_BILL_ID");
        sql.append(" AND");
        sql.append(" B.A_GENYOU_FLG(+) = ?");
        sql.append(" AND");
        sql.append(" SKB.A_SISNKAI_CD(+) = B.A_SISNKAI_CD");
        sql.append(" AND");
        sql.append(" SKB.A_GENYOU_FLG(+) = ?");
        sql.append(" AND");
        sql.append(" SKS.A_SISNKAI_CD(+) = S.A_SISNKAI_CD");
        sql.append(" AND");
        sql.append(" SKS.A_GENYOU_FLG(+) = ?");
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

        ReplyMonitorEquipGetBO condBO = (ReplyMonitorEquipGetBO)bo;

        int index = 1;
        if (condBO.getTeijiYoukyuId() != NullValueConstants.LONG_NULL) {
            ps.setLong(index++, condBO.getTeijiYoukyuId());
        }
        ps.setString(index++, condBO.getSotiId());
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

        // 取得件数は１件のみ
        if (rs.next()) {
            ReplyMonitorEquipGetBO record = new ReplyMonitorEquipGetBO();
            record.setBillId(rs.getString("A_BILL_ID"));
            record.setSotiId(rs.getString("A_SOTI_ID"));
            record.setFloorCd(rs.getInt("A_FLOOR_CD"));
            record.setSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            record.setKsouchiRid(rs.getLong("A_KSOUCHI_RID"));
            record.setSisnjghbCd(rs.getInt("A_SISNJGHB_CD"));
            record.setSisnjgbuCd(rs.getInt("A_SISNJGBU_CD"));
            record.setSisnjgshCd(rs.getInt("A_SISNJGSH_CD"));
            record.setFloorNm(rs.getString("A_FLOOR_NM"));
            record.setBillRid(rs.getLong("A_BILL_RID"));
            record.setSisnkaiRidBill(rs.getLong("SISNKAI_RID_BILL"));
            record.setSisnkaiRidSoti(rs.getLong("SISNKAI_RID_SOTI"));
            record.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));
            record.setXferId(rs.getString("A_XFER_ID"));
            record.setXferuaNo(rs.getInt("A_XFERUA_NO"));
            record.setTeijiScheId(rs.getLong("A_TEIJI_SCHE_ID"));
            list.add(record);
        }
        return list;
    }

}

/*
 * $Log: ReplyMonitorEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
