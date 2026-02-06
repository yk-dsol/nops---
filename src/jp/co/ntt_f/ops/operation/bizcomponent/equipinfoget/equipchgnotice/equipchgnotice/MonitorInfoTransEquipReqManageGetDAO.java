package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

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
 * <p>[概 要] 監視情報転送装置要求管理取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class MonitorInfoTransEquipReqManageGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorInfoTransEquipReqManageGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "MonitorInfoTransEquipReqManageGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonitorInfoTransEquipReqManageGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "監視情報転送装置要求管理取得";

    /**
     * SQL です。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + "RA.A_BILL_ID"                // ビル ID
                    + ", RA.A_USER_ID"              // ユーザ ID
                    + ", RA.A_TERM_ID"              // 端末管理 ID
                    + ", RA.A_IP_ADDRESS"           // IP アドレス
                    + ", RA.A_GAMEN_ID"             // 画面 ID
                    + ", RA.A_SESSION_ID"           // セッション ID
                    + ", RA.A_HWEB_FLG"             // 保守 Web 識別フラグ
                    + " FROM"
                    + " E_REQUEST RA"               // 要求管理
                    + " WHERE"
                    // 要求管理 ID が最小
                    + " RA.A_YOUKYUK_ID IN"
                    + " ("
                        + " SELECT"
                        + " MIN( RB.A_YOUKYUK_ID)"
                        + " FROM"
                        + " E_SOTI S"               // 監視装置
                        + ", E_XFER XA"             // 情報転送装置
                        + ", E_CENTER_DIV C"        // センタ接続装置
                        + ", E_XFER XB"             // 情報転送装置
                        + ", E_REQUEST RB"          // 要求管理
                        + " WHERE"
                        + " S.A_KSOUCHI_RID = ?"    // 監視装置履歴 ID
                        + " AND"
                        // 情報転送装置 A と監視装置を結合
                        + " XA.A_XFER_ID = S.A_XFER_ID"
                        + " AND"
                        + " XA.A_GENYOU_FLG = ?"    // 現用フラグ 「現用」
                        + " AND"
                        // センタ接続装置と情報転送装置 A を結合
                        + " C.A_CENTER_DIV_ID  = XA.A_CENTER_DIV_ID"
                        + " AND"
                        + " C.A_GENYOU_FLG = ?"     // 現用フラグ 「現用」
                        + " AND"
                        // 情報転送装置 B とセンタ接続装置を結合
                        + " XB.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID"
                        + " AND"
                        + " XB.A_GENYOU_FLG = ?"    // 現用フラグ 「現用」
                        + " AND"
                        + " XB.A_XFER_ID <> XA.A_XFER_ID"
                        + " AND"
                        // 要求管理と情報転送装置 B を結合
                        + " RB.A_XFER_ID = XB.A_XFER_ID"
                        + " AND"
                        + " RB.A_YOUKYU_SBT = ?"    // 要求種別 CD 「定間隔計測」
                        + " AND"
                        + " RB.A_SOTI_ID IS NULL"
                    + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MonitorInfoTransEquipReqManageGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        MonitorInfoTransEquipReqManageGetBO paramBO = (MonitorInfoTransEquipReqManageGetBO) bo;

        ps.setLong(1, paramBO.getKsouchiRid());
        ps.setInt(2, paramBO.getGenyouFlg());
        ps.setInt(3, paramBO.getGenyouFlg());
        ps.setInt(4, paramBO.getGenyouFlg());
        ps.setInt(5, paramBO.getYoukyuSbt());

        return ps;
    }

    /**
     * <p>[概 要] SQL 実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List lst = new ArrayList();
        // 検索結果は1レコードのみ
        if (rs.next()) {
            MonitorInfoTransEquipReqManageGetBO record = new MonitorInfoTransEquipReqManageGetBO();
            record.setBillId(rs.getString("A_BILL_ID"));
            record.setUserId(rs.getString("A_USER_ID"));
            record.setTermId(rs.getString("A_TERM_ID"));
            record.setIpAddress(rs.getString("A_IP_ADDRESS"));
            record.setGamenId(rs.getString("A_GAMEN_ID"));
            record.setSessionId(rs.getString("A_SESSION_ID"));
            record.setHwebFlg(rs.getInt("A_HWEB_FLG"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: MonitorInfoTransEquipReqManageGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
