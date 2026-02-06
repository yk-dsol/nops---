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
 * <p>[概 要] センタ接続装置要求管理取得アクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class CenterConnectEquipReqManageGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CenterConnectEquipReqManageGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "CenterConnectEquipReqManageGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CenterConnectEquipReqManageGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置要求管理取得";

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
                        + " E_CENTER_DIV C"             // センタ接続装置
                        + ", E_REQUEST RB"              // 要求管理
                        + " WHERE"
                        + " C.A_CENTER_DIV_RID = ?"     // センタ接続装置履歴 ID
                        + " AND"
                        // 要求管理とセンタ接続装置を結合
                        + " RB.A_BILL_ID = C.A_BILL_ID"
                        + " AND"
                        + " RB.A_SOTI_ID IS NOT NULL"   // 監視装置 ID が設定されている
                        + " AND"
                        + " RB.A_YOUKYU_SBT = ?"        // 要求種別 CD 「定間隔計測」
                    + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CenterConnectEquipReqManageGetDAO(String userId) {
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

        CenterConnectEquipReqManageGetBO paramBO = (CenterConnectEquipReqManageGetBO) bo;

        ps.setLong(1, paramBO.getCenterDivRid());
        ps.setInt(2, paramBO.getYoukyuSbt());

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
            CenterConnectEquipReqManageGetBO record = new CenterConnectEquipReqManageGetBO();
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
 * $Log: CenterConnectEquipReqManageGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
